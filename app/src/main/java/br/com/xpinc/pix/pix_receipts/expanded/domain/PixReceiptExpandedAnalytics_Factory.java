package br.com.xpinc.pix.pix_receipts.expanded.domain;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.pix.pix_receipts.expanded.presentation.PixReceiptExpandedActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixReceiptExpandedAnalytics_Factory implements Factory<PixReceiptExpandedAnalytics> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<Analytics> ColorUtilsCompanion;
    private final Provider<PixReceiptExpandedActivity> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixReceiptExpandedAnalytics pixReceiptExpandedAnalyticsColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 55;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixReceiptExpandedAnalyticsColorUtilsCompanion;
    }

    private PixReceiptExpandedAnalytics_Factory(Provider<Analytics> provider, Provider<PixReceiptExpandedActivity> provider2) {
        this.ColorUtilsCompanion = provider;
        this.IsEnabledMessage = provider2;
    }

    private PixReceiptExpandedAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        PixReceiptExpandedAnalytics pixReceiptExpandedAnalytics = new PixReceiptExpandedAnalytics(this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptExpandedAnalytics;
    }

    public static PixReceiptExpandedAnalytics_Factory ColorUtilsCompanion(Provider<Analytics> provider, Provider<PixReceiptExpandedActivity> provider2) {
        int i = 2 % 2;
        PixReceiptExpandedAnalytics_Factory pixReceiptExpandedAnalytics_Factory = new PixReceiptExpandedAnalytics_Factory(provider, provider2);
        int i2 = FlutterError + 41;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixReceiptExpandedAnalytics_Factory;
    }
}
