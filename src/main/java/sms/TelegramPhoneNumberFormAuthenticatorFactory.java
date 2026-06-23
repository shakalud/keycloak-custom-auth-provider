package sms;

import org.keycloak.authentication.Authenticator;
import org.keycloak.authentication.AuthenticatorFactory;
import org.keycloak.models.AuthenticationExecutionModel;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.provider.ProviderConfigProperty;
import org.keycloak.provider.ServerInfoAwareProviderFactory;
import org.jboss.logging.Logger;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class TelegramPhoneNumberFormAuthenticatorFactory implements AuthenticatorFactory, ServerInfoAwareProviderFactory {

    private static final Logger LOG = Logger.getLogger(TelegramPhoneNumberFormAuthenticatorFactory.class);

    @Override
    public String getDisplayType() {
        return "Telegram Phone Number Form";
    }

    @Override
    public String getReferenceCategory() {
        return "phone-authentication";
    }

    @Override
    public AuthenticationExecutionModel.Requirement[] getRequirementChoices() {
        return new AuthenticationExecutionModel.Requirement[]{
                AuthenticationExecutionModel.Requirement.REQUIRED,
                AuthenticationExecutionModel.Requirement.DISABLED
        };
    }

    @Override
    public boolean isConfigurable() {
        return true;
    }

    @Override
    public boolean isUserSetupAllowed() {
        return false;
    }

    @Override
    public Authenticator create(KeycloakSession session) {
        LOG.info("TelegramPhoneNumberFormAuthenticatorFactory: create called");
        return new TelegramPhoneNumberFormAuthenticator();
    }

    @Override
    public void init(org.keycloak.Config.Scope config) {
    }

    @Override
    public void postInit(KeycloakSessionFactory factory) {
    }

    @Override
    public void close() {
    }

    @Override
    public String getHelpText() {
        return "Форма для ввода номера телефона и отправка кода через Telegram.";
    }

    @Override
    public String getId() {
        return "telegram-phone-auth";
    }

    @Override
    public Map<String, String> getOperationalInfo() {
        return Collections.emptyMap();
    }

    @Override
    public List<ProviderConfigProperty> getConfigProperties() {
        List<ProviderConfigProperty> configProperties = new ArrayList<>();

        ProviderConfigProperty botToken = new ProviderConfigProperty();
        botToken.setName("telegramBotToken");
        botToken.setLabel("Telegram Bot Token");
        botToken.setHelpText("Токен Telegram бота.");
        botToken.setType(ProviderConfigProperty.STRING_TYPE);

        ProviderConfigProperty chatIdAttr = new ProviderConfigProperty();
        chatIdAttr.setName("telegramChatIdAttribute");
        chatIdAttr.setLabel("Telegram Chat ID Attribute");
        chatIdAttr.setHelpText("Название атрибута у пользователя, где хранится его chat_id в Telegram.");
        chatIdAttr.setType(ProviderConfigProperty.STRING_TYPE);

        configProperties.add(botToken);
        configProperties.add(chatIdAttr);

        return configProperties;
    }
}
