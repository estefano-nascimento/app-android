package br.com.xp.signature.screen.data;

import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class ElectronicSignatureAnalytics_Factory implements Factory<ElectronicSignatureAnalytics> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Analytics> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ElectronicSignatureAnalytics electronicSignatureAnalyticsColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 109;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return electronicSignatureAnalyticsColorUtilsCompanion;
    }

    private ElectronicSignatureAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        ElectronicSignatureAnalytics electronicSignatureAnalytics = new ElectronicSignatureAnalytics(this.ColorUtilsCompanion.get());
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 92 / 0;
        }
        return electronicSignatureAnalytics;
    }
}
