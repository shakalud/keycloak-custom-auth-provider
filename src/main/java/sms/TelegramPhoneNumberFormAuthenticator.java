package sms;

import jakarta.ws.rs.core.MultivaluedMap;
import org.keycloak.authentication.AuthenticationFlowContext;
import org.keycloak.authentication.Authenticator;
import org.keycloak.authentication.AuthenticationFlowError;
import org.keycloak.models.UserModel;
import org.jboss.logging.Logger;

import java.security.SecureRandom;

public class TelegramPhoneNumberFormAuthenticator implements Authenticator {

    private static final Logger LOG = Logger.getLogger(TelegramPhoneNumberFormAuthenticator.class);

    @Override
    public void authenticate(AuthenticationFlowContext context) {
        LOG.info("TelegramPhoneNumberFormAuthenticator: authenticate called");
        context.challenge(context.form().createForm("phone-number.ftl"));
    }

    @Override
    public void action(AuthenticationFlowContext context) {
        LOG.info("TelegramPhoneNumberFormAuthenticator: action called");

        MultivaluedMap<String, String> formData = context.getHttpRequest().getDecodedFormParameters();
        String phoneNumber = formData.getFirst("phone_number");

        if (phoneNumber == null || phoneNumber.isBlank()) {
            LOG.warn("TelegramPhoneNumberFormAuthenticator: Phone number is missing");
            context.failureChallenge(
                    AuthenticationFlowError.INVALID_CREDENTIALS,
                    context.form().setError("missingPhoneNumber").createForm("phone-number.ftl")
            );
            return;
        }

        LOG.info("TelegramPhoneNumberFormAuthenticator: Phone number received");

        UserModel user = context.getSession().users()
                .searchForUserByUserAttributeStream(context.getRealm(), "mobile", phoneNumber)
                .findFirst()
                .orElse(null);

        if (user == null) {
            LOG.warn("TelegramPhoneNumberFormAuthenticator: User with phone number not found");
            context.failureChallenge(
                    AuthenticationFlowError.INVALID_USER,
                    context.form().setError("userNotFound").createForm("phone-number.ftl")
            );
            return;
        }

        String telegramChatIdAttribute = context.getAuthenticatorConfig().getConfig().get("telegramChatIdAttribute");
        if (telegramChatIdAttribute == null || telegramChatIdAttribute.isBlank()) {
            telegramChatIdAttribute = "telegram_chat_id"; // По умолчанию
        }

        String chatId = user.getFirstAttribute(telegramChatIdAttribute);

        if (chatId == null || chatId.isBlank()) {
            LOG.warn("TelegramPhoneNumberFormAuthenticator: Telegram chat ID not found for user");
            context.failureChallenge(
                    AuthenticationFlowError.INVALID_USER,
                    context.form().setError("telegramChatIdNotFound").createForm("phone-number.ftl")
            );
            return;
        }

        String botToken = context.getAuthenticatorConfig().getConfig().get("telegramBotToken");

        if (botToken == null || botToken.isBlank()) {
            LOG.error("TelegramPhoneNumberFormAuthenticator: Telegram bot token not configured");
            context.failure(AuthenticationFlowError.INTERNAL_ERROR);
            return;
        }

        String code = generateRandomCode(6);

        context.getAuthenticationSession().setAuthNote("expected_sms_code", code);
        context.getAuthenticationSession().setAuthNote("phone_number", phoneNumber);

        // 🔥 ВАЖНО: установить пользователя в сессию!
        context.getAuthenticationSession().setAuthenticatedUser(user);

        // Отправляем сообщение в Телеграм
        TelegramSender.sendTelegramMessage(botToken, chatId, "Ваш код подтверждения: " + code);

        context.success();
    }

    private String generateRandomCode(int length) {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(random.nextInt(10));
        }
        return sb.toString();
    }

    @Override
    public boolean requiresUser() {
        return false;
    }

    @Override
    public boolean configuredFor(org.keycloak.models.KeycloakSession session, org.keycloak.models.RealmModel realm, UserModel user) {
        return true;
    }

    @Override
    public void setRequiredActions(org.keycloak.models.KeycloakSession session, org.keycloak.models.RealmModel realm, UserModel user) {
        // No required actions
    }

    @Override
    public void close() {
    }
}
