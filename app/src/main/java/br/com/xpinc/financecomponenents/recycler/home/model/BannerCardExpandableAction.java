package br.com.xpinc.financecomponenents.recycler.home.model;

import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardExpandableAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerCardExpandableAction implements IHomeAction {
    private static int ColorUtilsCompanion = 1;
    public static final BannerCardExpandableAction INSTANCE = new BannerCardExpandableAction();
    private static int IsEnabledMessageCompanion;

    private BannerCardExpandableAction() {
    }

    static {
        int i = ColorUtilsCompanion + 33;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 30 / 0;
        }
    }
}
