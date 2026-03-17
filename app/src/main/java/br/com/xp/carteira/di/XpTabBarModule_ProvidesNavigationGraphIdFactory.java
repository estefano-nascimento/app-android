package br.com.xp.carteira.di;

import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class XpTabBarModule_ProvidesNavigationGraphIdFactory implements Factory<Integer> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 0;
    private static final XpTabBarModule_ProvidesNavigationGraphIdFactory IsEnabledMessage = new XpTabBarModule_ProvidesNavigationGraphIdFactory();
    private static int IsEnabledMessageCompanion = 1;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtilsCompanion + 21;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private static Integer ColorUtilsCompanion() {
        Integer numValueOf;
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            numValueOf = Integer.valueOf(FlutterError());
            int i3 = 26 / 0;
        } else {
            numValueOf = Integer.valueOf(FlutterError());
        }
        int i4 = ColorUtils + 41;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    private static int FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iFlutterError = XpTabBarModule.FlutterError();
        int i4 = ColorUtils + 53;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 26 / 0;
        }
        return iFlutterError;
    }
}
