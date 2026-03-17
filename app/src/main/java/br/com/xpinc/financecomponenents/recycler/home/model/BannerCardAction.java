package br.com.xpinc.financecomponenents.recycler.home.model;

import br.com.xpinc.financecomponenents.patterns.IHomeAction;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/recycler/home/model/BannerCardAction;", "Lbr/com/xpinc/financecomponenents/patterns/IHomeAction;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BannerCardAction implements IHomeAction {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    public static final BannerCardAction INSTANCE = new BannerCardAction();

    private BannerCardAction() {
    }

    static {
        int i = ColorUtils + 23;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
