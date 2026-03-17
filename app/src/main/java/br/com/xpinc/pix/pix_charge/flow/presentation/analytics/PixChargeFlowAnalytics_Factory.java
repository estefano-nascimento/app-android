package br.com.xpinc.pix.pix_charge.flow.presentation.analytics;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class PixChargeFlowAnalytics_Factory implements Factory<PixChargeFlowAnalytics> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<PixChargeFlowActivity> ColorUtilsCompanion;
    private final Provider<IAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PixChargeFlowAnalytics pixChargeFlowAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = FlutterError + 117;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return pixChargeFlowAnalyticsIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private PixChargeFlowAnalytics_Factory(Provider<IAnalytics> provider, Provider<PixChargeFlowActivity> provider2) {
        this.IsEnabledMessageCompanion = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private PixChargeFlowAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        PixChargeFlowAnalytics pixChargeFlowAnalytics = new PixChargeFlowAnalytics(this.IsEnabledMessageCompanion.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 97;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return pixChargeFlowAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static PixChargeFlowAnalytics_Factory ColorUtilsCompanion(Provider<IAnalytics> provider, Provider<PixChargeFlowActivity> provider2) {
        int i = 2 % 2;
        PixChargeFlowAnalytics_Factory pixChargeFlowAnalytics_Factory = new PixChargeFlowAnalytics_Factory(provider, provider2);
        int i2 = FlutterError + 93;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return pixChargeFlowAnalytics_Factory;
    }
}
