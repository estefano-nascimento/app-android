package br.com.xpinc.credit.servicecore.model.exceptions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/credit/servicecore/model/exceptions/NotInitializedException;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NotInitializedException extends Throwable {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    public static final NotInitializedException INSTANCE = new NotInitializedException();

    private NotInitializedException() {
        super("FinancialServicesSDK.init() must to be called first!");
    }

    static {
        int i = ColorUtilsCompanion + 67;
        ColorUtils = i % 128;
        int i2 = i % 2;
    }
}
