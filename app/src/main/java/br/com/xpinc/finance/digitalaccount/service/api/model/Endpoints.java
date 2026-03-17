package br.com.xpinc.finance.digitalaccount.service.api.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0006R\u0014\u0010\f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0006R\u0014\u0010\u0010\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/service/api/model/Endpoints;", "", "<init>", "()V", "", "GET_LAST_TRANSACTIONS", "Ljava/lang/String;", "GET_BANNERS_ACCOUNT_IN_WAIT_LIST", "GET_DOES_USER_HAVE_CREDIT_CARD", "DIGITAL_ACCOUNT_HOME_V3", "GET_FINANCE_NAVIGATION", "GET_IS_FLUTTER_HOME_AVAILABLE", "GET_DIGITAL_ACCOUNT_BALANCE", "GET_INSURANCE_ACCOUNT_AND_CARD_AVAILABLE", "GET_PORTABILITY_WIDGET_INFO", "GET_CAN_REACTIVE_DIGITAL_ACCOUNT", "GET_OVERDRAFT"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Endpoints {
    private static int ColorUtils = 1;
    public static final String DIGITAL_ACCOUNT_HOME_V3 = "bff-mobile-digitalaccount/v4/home/financeposition";
    public static final String GET_BANNERS_ACCOUNT_IN_WAIT_LIST = "corporate-digitalaccounts-home-bff/v3/banners/activation";
    public static final String GET_CAN_REACTIVE_DIGITAL_ACCOUNT = "corporate-digitalaccounts-activation-bff/v1/digital-account/can-reactive";
    public static final String GET_DIGITAL_ACCOUNT_BALANCE = "bff-mobile-digitalaccount/v1/digital-account/balance";
    public static final String GET_DOES_USER_HAVE_CREDIT_CARD = "bff-mobile-payments/v1/credit-card/me";
    public static final String GET_FINANCE_NAVIGATION = "corporate-digitalaccounts-activation-bff/v1/digital-account/status-navigation";
    public static final String GET_INSURANCE_ACCOUNT_AND_CARD_AVAILABLE = "bff-mobile-digitalaccount/v1/digital-account/insurance/available";
    public static final String GET_IS_FLUTTER_HOME_AVAILABLE = "checkingaccount/api/v1/checking-account/available";
    public static final String GET_LAST_TRANSACTIONS = "corporate-digitalaccounts-home-bff/v1/statements/last-entries";
    public static final String GET_OVERDRAFT = "digital-account/overdraft/api/v1/customers/me/status";
    public static final String GET_PORTABILITY_WIDGET_INFO = "digitalaccount-salport-mobile-bff/v1/salary-portability/salport-widget";
    public static final Endpoints INSTANCE = new Endpoints();
    private static int IsEnabledMessageCompanion;

    private Endpoints() {
    }

    static {
        int i = ColorUtils + 123;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
