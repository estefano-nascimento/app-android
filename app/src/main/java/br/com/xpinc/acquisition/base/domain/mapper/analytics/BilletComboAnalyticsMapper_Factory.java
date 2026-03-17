package br.com.xpinc.acquisition.base.domain.mapper.analytics;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes7.dex */
public final class BilletComboAnalyticsMapper_Factory implements Factory<BilletComboAnalyticsMapper> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final BilletComboAnalyticsMapper_Factory IsEnabledMessage = new BilletComboAnalyticsMapper_Factory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        BilletComboAnalyticsMapper billetComboAnalyticsMapperIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 95;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return billetComboAnalyticsMapperIsEnabledMessage;
        }
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 55;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static BilletComboAnalyticsMapper IsEnabledMessage() {
        int i = 2 % 2;
        BilletComboAnalyticsMapper billetComboAnalyticsMapper = new BilletComboAnalyticsMapper();
        int i2 = IsEnabledMessageCompanion + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return billetComboAnalyticsMapper;
    }
}
