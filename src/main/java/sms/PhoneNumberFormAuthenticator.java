package sms;

import jakarta.ws.rs.core.MultivaluedMap;
import org.keycloak.authentication.AuthenticationFlowContext;
import org.keycloak.authentication.Authenticator;
import org.keycloak.models.UserModel;
import org.jboss.logging.Logger;

import java.security.SecureRandom;

public class PhoneNumberFormAuthenticator implements Authenticator {

    private static final Logger LOG = Logger.getLogger(PhoneNumberFormAuthenticator.class);

    @Override
    public void authenticate(AuthenticationFlowContext context) {
        LOG.info("PhoneNumberFormAuthenticator: authenticate called");
        context.challenge(context.form().createForm("phone-number.ftl"));
    }

    @Override
    public void action(AuthenticationFlowContext context) {
        LOG.info("PhoneNumberFormAuthenticator: action called");

        MultivaluedMap<String, String> formData = context.getHttpRequest().getDecodedFormParameters();
        String phoneNumber = formData.getFirst("phone_number");

        if (phoneNumber == null || phoneNumber.isBlank()) {
            LOG.warn("PhoneNumberFormAuthenticator: Phone number is missing");
            context.failureChallenge(
                    org.keycloak.authentication.AuthenticationFlowError.INVALID_CREDENTIALS,
                    context.form().setError("missingPhoneNumber").createForm("phone-number.ftl")
            );
            return;
        }

        LOG.info("PhoneNumberFormAuthenticator: Phone number received");

        // 🛠 Найти пользователя по номеру телефона
        UserModel user = context.getSession().users()
                .searchForUserByUserAttributeStream(context.getRealm(), "mobile", phoneNumber)
                .findFirst()
                .orElse(null);

        if (user == null) {
            LOG.warn("PhoneNumberFormAuthenticator: User with phone number not found");
            context.failureChallenge(
                    org.keycloak.authentication.AuthenticationFlowError.INVALID_USER,
                    context.form().setError("userNotFound").createForm("phone-number.ftl")
            );
            return;
        }

        // 🛠 Установить пользователя в сессию и в текущий контекст
        context.getAuthenticationSession().setAuthenticatedUser(user);
        context.setUser(user); // <--- вот это суперважно!

        context.getAuthenticationSession().setAuthNote("phone_number", phoneNumber);

        String code = generateRandomCode(6);
        context.getAuthenticationSession().setAuthNote("expected_sms_code", code);

        String login = context.getAuthenticatorConfig().getConfig().get("smsLogin");
        String password = context.getAuthenticatorConfig().getConfig().get("smsPassword");
        String sender = context.getAuthenticatorConfig().getConfig().get("smsSender");
        String apiUrl = context.getAuthenticatorConfig().getConfig().get("smsApiUrl");

        SmsSender.sendSms(apiUrl, login, password, sender, phoneNumber, "Ваш код подтверждения: " + code);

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

    @Override public boolean requiresUser() { return false; }
    @Override public boolean configuredFor(org.keycloak.models.KeycloakSession session, org.keycloak.models.RealmModel realm, UserModel user) { return true; }
    @Override public void setRequiredActions(org.keycloak.models.KeycloakSession session, org.keycloak.models.RealmModel realm, UserModel user) {}
    @Override public void close() {}
}
