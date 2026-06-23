package sms;

import jakarta.ws.rs.core.MultivaluedMap;
import org.keycloak.authentication.AuthenticationFlowContext;
import org.keycloak.authentication.AuthenticationFlowError;
import org.keycloak.authentication.Authenticator;
import org.keycloak.models.UserModel;
import org.jboss.logging.Logger;

public class SmsCodeAuthenticator implements Authenticator {

    private static final Logger LOG = Logger.getLogger(SmsCodeAuthenticator.class);

    @Override
    public void authenticate(AuthenticationFlowContext context) {
        LOG.info("SmsCodeAuthenticator: authenticate called");
        context.challenge(context.form().createForm("sms-code.ftl"));
    }

    @Override
    public void action(AuthenticationFlowContext context) {
        LOG.info("SmsCodeAuthenticator: action called");
        MultivaluedMap<String, String> formData = context.getHttpRequest().getDecodedFormParameters();
        String enteredCode = formData.getFirst("sms_code");

        String expectedCode = context.getAuthenticationSession().getAuthNote("expected_sms_code");
        String phoneNumber = context.getAuthenticationSession().getAuthNote("phone_number");

        LOG.info("SmsCodeAuthenticator: SMS code submitted");

        if (enteredCode == null || expectedCode == null || !enteredCode.equals(expectedCode)) {
            LOG.warn("SmsCodeAuthenticator: Invalid SMS code entered");
            context.failureChallenge(AuthenticationFlowError.INVALID_CREDENTIALS,
                    context.form().setError("invalidSmsCode").createForm("sms-code.ftl")
            );
            return;
        }

        if (phoneNumber == null || phoneNumber.isBlank()) {
            LOG.error("SmsCodeAuthenticator: Phone number missing in session");
            context.failureChallenge(AuthenticationFlowError.INVALID_USER,
                    context.form().setError("missingPhoneNumber").createForm("phone-number.ftl")
            );
            return;
        }

        UserModel user = context.getSession().users().searchForUserByUserAttributeStream(context.getRealm(), "mobile", phoneNumber)
                .findFirst()
                .orElse(null);

        if (user == null) {
            LOG.warn("SmsCodeAuthenticator: User with phone number not found");
            context.failureChallenge(AuthenticationFlowError.INVALID_USER,
                    context.form().setError("userNotFound").createForm("phone-number.ftl")
            );
            return;
        }

        context.setUser(user);
        context.success();
    }

    @Override public boolean requiresUser() { return false; }
    @Override public boolean configuredFor(org.keycloak.models.KeycloakSession session, org.keycloak.models.RealmModel realm, UserModel user) { return true; }
    @Override public void setRequiredActions(org.keycloak.models.KeycloakSession session, org.keycloak.models.RealmModel realm, UserModel user) {}
    @Override public void close() {}
}
