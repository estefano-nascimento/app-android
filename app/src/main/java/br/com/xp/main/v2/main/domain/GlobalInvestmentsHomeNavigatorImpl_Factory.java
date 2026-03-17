package br.com.xp.main.v2.main.domain;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes2.dex */
public final class GlobalInvestmentsHomeNavigatorImpl_Factory implements Factory<GlobalInvestmentsHomeNavigatorImpl> {
    private static final GlobalInvestmentsHomeNavigatorImpl_Factory ColorUtils = new GlobalInvestmentsHomeNavigatorImpl_Factory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        GlobalInvestmentsHomeNavigatorImpl globalInvestmentsHomeNavigatorImplColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 == 0) {
            int i4 = 99 / 0;
        }
        return globalInvestmentsHomeNavigatorImplColorUtilsCompanion;
    }

    static {
        int i = IsEnabledMessage + 103;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static GlobalInvestmentsHomeNavigatorImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        GlobalInvestmentsHomeNavigatorImpl globalInvestmentsHomeNavigatorImpl = new GlobalInvestmentsHomeNavigatorImpl();
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return globalInvestmentsHomeNavigatorImpl;
    }

    public static GlobalInvestmentsHomeNavigatorImpl_Factory IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 35;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        GlobalInvestmentsHomeNavigatorImpl_Factory globalInvestmentsHomeNavigatorImpl_Factory = ColorUtils;
        int i5 = i2 + 47;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return globalInvestmentsHomeNavigatorImpl_Factory;
    }
}
