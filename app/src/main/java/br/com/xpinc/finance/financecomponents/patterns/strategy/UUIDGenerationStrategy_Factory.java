package br.com.xpinc.finance.financecomponents.patterns.strategy;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes3.dex */
public final class UUIDGenerationStrategy_Factory implements Factory<UUIDGenerationStrategy> {
    private static final UUIDGenerationStrategy_Factory ColorUtils = new UUIDGenerationStrategy_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        UUIDGenerationStrategy uUIDGenerationStrategyColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            uUIDGenerationStrategyColorUtilsCompanion = ColorUtilsCompanion();
            int i3 = 90 / 0;
        } else {
            uUIDGenerationStrategyColorUtilsCompanion = ColorUtilsCompanion();
        }
        int i4 = FlutterError + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return uUIDGenerationStrategyColorUtilsCompanion;
    }

    static {
        int i = ColorUtilsCompanion + 115;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static UUIDGenerationStrategy ColorUtilsCompanion() {
        int i = 2 % 2;
        UUIDGenerationStrategy uUIDGenerationStrategy = new UUIDGenerationStrategy();
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return uUIDGenerationStrategy;
    }

    public static UUIDGenerationStrategy_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 13;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UUIDGenerationStrategy_Factory uUIDGenerationStrategy_Factory = ColorUtils;
        int i4 = i2 + 113;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return uUIDGenerationStrategy_Factory;
    }
}
