package br.com.xpinc.mobile.widgets.pulltorefresh;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/widgets/pulltorefresh/SomaPullToRefreshDatabindingAdapter;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaPullToRefreshDatabindingAdapter {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    public static final SomaPullToRefreshDatabindingAdapter INSTANCE = new SomaPullToRefreshDatabindingAdapter();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private SomaPullToRefreshDatabindingAdapter() {
    }

    private static final void ColorUtilsCompanion(SomaXpPullToRefreshView somaXpPullToRefreshView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 57;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaXpPullToRefreshView, "");
            somaXpPullToRefreshView.IsEnabledMessage();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaXpPullToRefreshView, "");
        somaXpPullToRefreshView.IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 109;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 76 / 0;
        }
    }

    static {
        int i = IsEnabledMessage + 59;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 20 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(SomaXpPullToRefreshView somaXpPullToRefreshView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(somaXpPullToRefreshView);
        if (i3 != 0) {
            throw null;
        }
    }
}
