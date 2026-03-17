package br.com.xpinc.stock.home.data.model;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0017\u0010\u0001\u001a\u00020\u00008\u0007¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/stock/home/data/model/Home;", "DEFAULT_HOME", "Lbr/com/xpinc/stock/home/data/model/Home;", "getDEFAULT_HOME", "()Lbr/com/xpinc/stock/home/data/model/Home;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DefaultHomeResponseKt {
    private static int ColorUtils = 0;
    private static final Home DEFAULT_HOME = new Home(CollectionsKt.listOf((Object[]) new Widget[]{new Widget(WidgetKeys.SERVICES, null), new Widget(WidgetKeys.SELECTED_CONTENT, null), new Widget(WidgetKeys.ADVISOR, null), new Widget(WidgetKeys.FOOTER_LINKS, null)}));
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    static {
        int i = IsEnabledMessage + 51;
        ColorUtils = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
    }

    public static final Home getDEFAULT_HOME() {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Home home = DEFAULT_HOME;
        if (i3 != 0) {
            int i4 = 92 / 0;
        }
        return home;
    }
}
