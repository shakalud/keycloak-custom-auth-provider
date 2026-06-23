package sms;

import org.keycloak.authentication.Authenticator;
import org.keycloak.authentication.AuthenticatorFactory;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.AuthenticationExecutionModel;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.provider.ProviderConfigProperty;
import org.keycloak.provider.ServerInfoAwareProviderFactory;
import org.jboss.logging.Logger;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

public class PhoneNumberFormAuthenticatorFactory implements AuthenticatorFactory, ServerInfoAwareProviderFactory {

    private static final Logger LOG = Logger.getLogger(PhoneNumberFormAuthenticatorFactory.class);

    @Override
    public String getDisplayType() {
        return "Phone Number Form";
    }

    @Override
    public String getReferenceCategory() {
        return "phone-authentication";
    }

    @Override
    public AuthenticationExecutionModel.Requirement[] getRequirementChoices() {
        return new AuthenticationExecutionModel.Requirement[] {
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
        LOG.info("PhoneNumberFormAuthenticatorFactory: create called");
        return new PhoneNumberFormAuthenticator();
    }

    @Override
    public void init(org.keycloak.Config.Scope config) { }

    @Override
    public void postInit(KeycloakSessionFactory factory) { }

    @Override
    public void close() { }

    @Override
    public String getHelpText() {
        return "Форма ввода номера телефона для получения кода через SMS.";
    }
    @Override
    public String getId() {
        return "phone-number-form-authenticator";
    }

    @Override
    public Map<String, String> getOperationalInfo() {
        return Collections.emptyMap();
    }

    @Override
    public List<ProviderConfigProperty> getConfigProperties() {
        List<ProviderConfigProperty> configProperties = new ArrayList<>();

        ProviderConfigProperty login = new ProviderConfigProperty();
        login.setName("smsLogin");
        login.setLabel("SMS Service Login");
        login.setHelpText("Логин от SMS сервиса.");
        login.setType(ProviderConfigProperty.STRING_TYPE);

        ProviderConfigProperty password = new ProviderConfigProperty();
        password.setName("smsPassword");
        password.setLabel("SMS Service Password");
        password.setHelpText("Пароль от SMS сервиса.");
        password.setType(ProviderConfigProperty.PASSWORD);

        ProviderConfigProperty sender = new ProviderConfigProperty();
        sender.setName("smsSender");
        sender.setLabel("SMS Sender Name");
        sender.setHelpText("Имя отправителя SMS.");
        sender.setType(ProviderConfigProperty.STRING_TYPE);

        ProviderConfigProperty apiUrl = new ProviderConfigProperty();
        apiUrl.setName("smsApiUrl");
        apiUrl.setLabel("SMS API URL");
        apiUrl.setHelpText("Полный URL API для отправки SMS.");
        apiUrl.setType(ProviderConfigProperty.STRING_TYPE);

        configProperties.add(login);
        configProperties.add(password);
        configProperties.add(sender);
        configProperties.add(apiUrl);

        return configProperties;
    }
}
