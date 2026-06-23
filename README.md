# Keycloak Custom Auth Provider

Multi-channel Keycloak authentication provider using SMS and Telegram verification.

## Overview

This project extends Keycloak authentication capabilities by implementing custom authentication flows, phone-based identity verification, SMS confirmation codes, Telegram-based verification, and custom login interfaces.

The provider is implemented as a Keycloak SPI extension and packaged as a deployable Java provider module.

This repository is a portfolio-safe version. Private credentials, production configuration, API keys, real phone numbers and customer-specific data are not included.

## Features

- Custom Keycloak Authentication Flow
- Keycloak SPI implementation
- Phone number based authentication
- SMS verification workflow
- Telegram verification workflow
- One-time verification codes (OTP)
- Custom login pages and FreeMarker forms
- User identity mapping
- User account linking
- Keycloak Admin API integration concept
- Deployable Keycloak provider module

## Technologies

- Java
- Keycloak SPI
- Keycloak Authentication Flow API
- Keycloak Admin API
- OAuth2
- OpenID Connect (OIDC)
- Maven
- Telegram Bot API
- REST API

## Architecture

The solution extends Keycloak using custom `Authenticator` and `AuthenticatorFactory` implementations.

Authentication can be performed through alternative verification channels, including phone number validation, SMS-based verification codes and Telegram-based verification.

Custom FreeMarker templates are used to provide user-facing authentication pages and verification forms.

The provider integrates with Keycloak's authentication pipeline while preserving compatibility with standard OAuth2 and OpenID Connect workflows.

## Repository Structure

```text
.
├── pom.xml
├── src/main/java/...
├── src/main/resources/...
├── screenshots/
├── config.example.py
└── README.md
```

## Screenshots

### Phone Number Login Screen

Custom login page allowing authentication using a phone number.

![Phone Login](screenshots/phone-number-login.png)

---

### SMS Verification Screen

User interface for entering the one-time verification code received via SMS.

![SMS Verification](screenshots/sms-code-verification.png)

---

### Custom SMS Authentication Flow

Demonstrates the custom Keycloak authentication flow used for phone number verification and SMS-based login.

![SMS Flow](screenshots/01-sms-login-flow.png)

---

### Custom Telegram Authentication Flow

Alternative authentication flow allowing user verification through Telegram integration.

![Telegram Flow](screenshots/02-telegram-login-flow.png)

---

### Telegram Authenticator Configuration

Configuration page for the custom Telegram authenticator provider integrated into Keycloak.

![Telegram Config](screenshots/03-telegram-config-redacted.png)

---

### SMS Phone Verification Configuration

Configuration of the phone number verification step within the authentication flow.

![SMS Phone Config](screenshots/04-sms-phone-config-redacted.png)

---

### SMS OTP Verification Configuration

Configuration of one-time password validation used during SMS authentication.

![SMS Code Config](screenshots/05-sms-code-config-redacted.png)

---

### User Identity Mapping

Custom user attributes used for phone number and Telegram account association.

![User Attributes](screenshots/06-user-attributes-redacted.png)

---

### Telegram Account Linking

Example of linking a Keycloak user account with a Telegram account.

![Telegram Linking](screenshots/07-telegram-bot-linking-redacted.jpg)

---

### Telegram Binding Process

Example of Telegram account binding workflow used during authentication.

![Telegram Binding](screenshots/telegram-binding-redacted.png)

---

### Account Attributes Overview

Overview of account attributes used for identity mapping and verification workflows.

![Account Attributes](screenshots/keycloak-account-redacted.png)

## My Role

I participated in the design, development and integration of the custom authentication provider.

Responsibilities included:

- Development of custom Keycloak SPI components
- Implementation of authentication flows
- Integration with Telegram verification services
- SMS verification workflow implementation
- Development of custom login and verification forms
- User identity mapping and account association
- Integration with Keycloak APIs
- Provider packaging and deployment

## Security Note

This repository does not include private credentials, production configuration, secrets, API keys, real phone numbers or customer-specific data.

If this project is adapted for real usage, all secrets must be stored outside the repository using environment variables or a secrets manager.

## Status

Portfolio project.
