package br.com.xpinc.mobile.commons.context;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsContextModule_ProvideLocalePtBrFactory implements Factory<Locale> {
    private static int ColorUtils = 1;
    private static final CommonsContextModule_ProvideLocalePtBrFactory ColorUtilsCompanion = new CommonsContextModule_ProvideLocalePtBrFactory();
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Locale localeColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 25;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return localeColorUtils;
    }

    static {
        int i = IsEnabledMessageCompanion + 63;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static Locale ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Locale localeIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 51;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return localeIsEnabledMessageCompanion;
    }

    private static Locale IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Locale locale = (Locale) Preconditions.IsEnabledMessage(CommonsContextModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 91;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return locale;
    }

    public static CommonsContextModule_ProvideLocalePtBrFactory IsEnabledMessage() {
        CommonsContextModule_ProvideLocalePtBrFactory commonsContextModule_ProvideLocalePtBrFactory;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            commonsContextModule_ProvideLocalePtBrFactory = ColorUtilsCompanion;
            int i4 = 51 / 0;
        } else {
            commonsContextModule_ProvideLocalePtBrFactory = ColorUtilsCompanion;
        }
        int i5 = i3 + 7;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return commonsContextModule_ProvideLocalePtBrFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
