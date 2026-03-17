package br.com.xpinc.mobile.commons.useragent.di;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsUserAgentModule_ProvideVersionNameFactory implements Factory<String> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final CommonsUserAgentModule ColorUtils;
    private final Provider<Context> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 77;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return strColorUtils;
    }

    private CommonsUserAgentModule_ProvideVersionNameFactory(CommonsUserAgentModule commonsUserAgentModule, Provider<Context> provider) {
        this.ColorUtils = commonsUserAgentModule;
        this.FlutterError = provider;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.ColorUtils, this.FlutterError.get());
            throw null;
        }
        String strColorUtils = ColorUtils(this.ColorUtils, this.FlutterError.get());
        int i3 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return strColorUtils;
        }
        throw null;
    }

    public static CommonsUserAgentModule_ProvideVersionNameFactory IsEnabledMessage(CommonsUserAgentModule commonsUserAgentModule, Provider<Context> provider) {
        int i = 2 % 2;
        CommonsUserAgentModule_ProvideVersionNameFactory commonsUserAgentModule_ProvideVersionNameFactory = new CommonsUserAgentModule_ProvideVersionNameFactory(commonsUserAgentModule, provider);
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 81 / 0;
        }
        return commonsUserAgentModule_ProvideVersionNameFactory;
    }

    private static String ColorUtils(CommonsUserAgentModule commonsUserAgentModule, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 81;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(commonsUserAgentModule.FlutterError(context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 63;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
