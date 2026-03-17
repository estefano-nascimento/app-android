package br.com.xpinc.finance.investmentaccount.service.api.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/finance/investmentaccount/service/api/model/Endpoints;", "", "<init>", "()V", "", "DIGITAL_ACCOUNT_HOME_V3", "Ljava/lang/String;", "GET_DIGITAL_ACCOUNT_BALANCE"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class Endpoints {
    public static final String DIGITAL_ACCOUNT_HOME_V3 = "bff-mobile-digitalaccount/v4/home/financeposition";
    private static int FlutterError = 1;
    public static final String GET_DIGITAL_ACCOUNT_BALANCE = "bff-mobile-digitalaccount/v1/digital-account/balance";
    public static final Endpoints INSTANCE = new Endpoints();
    private static int IsEnabledMessage;

    private Endpoints() {
    }

    static {
        int i = IsEnabledMessage + 29;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            int i2 = 45 / 0;
        }
    }
}
