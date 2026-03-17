package br.com.xp.productoperations.flow.bankSelector.domain;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class BankSelectorAnalytics_Factory implements Factory<BankSelectorAnalytics> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<IAnalytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BankSelectorAnalytics bankSelectorAnalyticsColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 119;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return bankSelectorAnalyticsColorUtilsCompanion;
    }

    private BankSelectorAnalytics ColorUtilsCompanion() {
        int i = 2 % 2;
        BankSelectorAnalytics bankSelectorAnalytics = new BankSelectorAnalytics(this.FlutterError.get());
        int i2 = IsEnabledMessage + 93;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return bankSelectorAnalytics;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
