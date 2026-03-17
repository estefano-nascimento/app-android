package br.com.xpinc.finance.activation.advertisement.domain.model;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/finance/activation/advertisement/domain/model/DigitalAccountAdvertisementFlowException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountAdvertisementFlowException extends Exception {
    private static int ColorUtils = 1;
    public static final DigitalAccountAdvertisementFlowException INSTANCE = new DigitalAccountAdvertisementFlowException();
    private static int IsEnabledMessage;

    private DigitalAccountAdvertisementFlowException() {
        super("You shall not pass! You must set digitalAccountAdvertisementFlow in DigitalAccountAdvertisementFeedbackBuilder");
    }

    static {
        int i = ColorUtils + 97;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
