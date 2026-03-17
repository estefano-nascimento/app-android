package br.com.xpinc.finance.financecomponents.resultlistener.model;

import br.com.xpinc.finance.financecomponents.resultlistener.ActivityResult;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/resultlistener/model/PixHomeResult;", "Lbr/com/xpinc/finance/financecomponents/resultlistener/ActivityResult;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixHomeResult implements ActivityResult {
    private static int ColorUtilsCompanion = 1;
    public static final PixHomeResult INSTANCE = new PixHomeResult();
    private static int IsEnabledMessageCompanion;

    private PixHomeResult() {
    }

    static {
        int i = IsEnabledMessageCompanion + 15;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
