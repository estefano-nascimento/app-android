package br.com.xp.main.v2.main.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes6.dex */
public final class MainModule_ProvideWidgetsAnalyticsKeyFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;
    private static final MainModule_ProvideWidgetsAnalyticsKeyFactory FlutterError = new MainModule_ProvideWidgetsAnalyticsKeyFactory();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = ColorUtils + 5;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 25 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    static {
        int i = IsEnabledMessageCompanion + 119;
        IsEnabledMessage = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(MainModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ColorUtilsCompanion + 79;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 36 / 0;
        }
        return str;
    }
}
