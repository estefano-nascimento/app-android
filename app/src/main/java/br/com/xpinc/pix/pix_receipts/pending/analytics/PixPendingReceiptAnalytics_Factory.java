package br.com.xpinc.pix.pix_receipts.pending.analytics;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixPendingReceiptAnalytics_Factory implements Factory<PixPendingReceiptAnalytics> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Analytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PixPendingReceiptAnalytics pixPendingReceiptAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return pixPendingReceiptAnalyticsIsEnabledMessageCompanion;
    }

    private PixPendingReceiptAnalytics_Factory(Provider<Analytics> provider) {
        this.FlutterError = provider;
    }

    private PixPendingReceiptAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixPendingReceiptAnalytics pixPendingReceiptAnalytics = new PixPendingReceiptAnalytics(this.FlutterError.get());
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixPendingReceiptAnalytics;
    }

    public static PixPendingReceiptAnalytics_Factory ColorUtilsCompanion(Provider<Analytics> provider) {
        int i = 2 % 2;
        PixPendingReceiptAnalytics_Factory pixPendingReceiptAnalytics_Factory = new PixPendingReceiptAnalytics_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return pixPendingReceiptAnalytics_Factory;
    }
}
