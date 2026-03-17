package br.com.xpinc.pix.withdraw.search.domain.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.pix.withdraw.search.domain.presentation.PixWithdrawSearchActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixWithdrawSearchAnalytics_Factory implements Factory<PixWithdrawSearchAnalytics> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<IAnalytics> IsEnabledMessage;
    private final Provider<PixWithdrawSearchActivity> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 57;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        PixWithdrawSearchAnalytics pixWithdrawSearchAnalyticsFlutterError = FlutterError();
        int i3 = FlutterError + 67;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return pixWithdrawSearchAnalyticsFlutterError;
    }

    private PixWithdrawSearchAnalytics_Factory(Provider<PixWithdrawSearchActivity> provider, Provider<IAnalytics> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private PixWithdrawSearchAnalytics FlutterError() {
        int i = 2 % 2;
        PixWithdrawSearchAnalytics pixWithdrawSearchAnalytics = new PixWithdrawSearchAnalytics(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 61;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 99 / 0;
        }
        return pixWithdrawSearchAnalytics;
    }

    public static PixWithdrawSearchAnalytics_Factory ColorUtils(Provider<PixWithdrawSearchActivity> provider, Provider<IAnalytics> provider2) {
        int i = 2 % 2;
        PixWithdrawSearchAnalytics_Factory pixWithdrawSearchAnalytics_Factory = new PixWithdrawSearchAnalytics_Factory(provider, provider2);
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixWithdrawSearchAnalytics_Factory;
    }
}
