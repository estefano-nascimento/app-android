package br.com.xp.carteira.di;

import br.com.xp.carteira.di.XpTabBarModule;
import dagger.internal.Factory;

/* JADX INFO: loaded from: classes6.dex */
public final class XpTabBarModule_Companion_ProvidesNavigationGraphIdFactory implements Factory<Integer> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final XpTabBarModule.Companion ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Integer numColorUtils = ColorUtils();
        int i4 = FlutterError + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return numColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private Integer ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Integer numValueOf = Integer.valueOf(FlutterError(this.ColorUtils));
        int i4 = IsEnabledMessageCompanion + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return numValueOf;
    }

    private static int FlutterError(XpTabBarModule.Companion companion) {
        int i = 2 % 2;
        int i2 = FlutterError + 77;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iColorUtilsCompanion = companion.ColorUtilsCompanion();
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return iColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
