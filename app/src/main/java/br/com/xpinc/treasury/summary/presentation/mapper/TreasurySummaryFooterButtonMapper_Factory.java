package br.com.xpinc.treasury.summary.presentation.mapper;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes9.dex */
public final class TreasurySummaryFooterButtonMapper_Factory implements Factory<TreasurySummaryFooterButtonMapper> {
    private static int ColorUtils = 0;
    private static final TreasurySummaryFooterButtonMapper_Factory ColorUtilsCompanion = new TreasurySummaryFooterButtonMapper_Factory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        TreasurySummaryFooterButtonMapper treasurySummaryFooterButtonMapperFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            treasurySummaryFooterButtonMapperFlutterError = FlutterError();
            int i3 = 21 / 0;
        } else {
            treasurySummaryFooterButtonMapperFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessageCompanion + 9;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return treasurySummaryFooterButtonMapperFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessage + 29;
        FlutterError = i % 128;
        int i2 = i % 2;
    }

    private static TreasurySummaryFooterButtonMapper FlutterError() {
        int i = 2 % 2;
        TreasurySummaryFooterButtonMapper treasurySummaryFooterButtonMapper = new TreasurySummaryFooterButtonMapper();
        int i2 = ColorUtils + 19;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return treasurySummaryFooterButtonMapper;
    }
}
