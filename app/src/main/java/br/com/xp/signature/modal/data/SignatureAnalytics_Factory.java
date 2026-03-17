package br.com.xp.signature.modal.data;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.analytics.IAnalyticsCache;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SignatureAnalytics_Factory implements Factory<SignatureAnalytics> {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IAnalytics> ColorUtilsCompanion;
    private final Provider<IAnalyticsCache> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        SignatureAnalytics signatureAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = IsEnabledMessage + 113;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 11 / 0;
        }
        return signatureAnalyticsIsEnabledMessageCompanion;
    }

    private SignatureAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        SignatureAnalytics signatureAnalytics = new SignatureAnalytics(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 84 / 0;
        }
        return signatureAnalytics;
    }
}
