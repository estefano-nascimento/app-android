package br.com.xpinc.mobile.commons.useragent.di;

import android.content.Context;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsUserAgentModule_ProvideVersionCodeFactory implements Factory<String> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Context> FlutterError;
    private final CommonsUserAgentModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String strColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = IsEnabledMessage + 41;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 6 / 0;
        }
        return strColorUtilsCompanion;
    }

    private CommonsUserAgentModule_ProvideVersionCodeFactory(CommonsUserAgentModule commonsUserAgentModule, Provider<Context> provider) {
        this.IsEnabledMessageCompanion = commonsUserAgentModule;
        this.FlutterError = provider;
    }

    private String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 97;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
            throw null;
        }
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.FlutterError.get());
        int i3 = IsEnabledMessage + 115;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return strIsEnabledMessageCompanion;
    }

    public static CommonsUserAgentModule_ProvideVersionCodeFactory ColorUtils(CommonsUserAgentModule commonsUserAgentModule, Provider<Context> provider) {
        int i = 2 % 2;
        CommonsUserAgentModule_ProvideVersionCodeFactory commonsUserAgentModule_ProvideVersionCodeFactory = new CommonsUserAgentModule_ProvideVersionCodeFactory(commonsUserAgentModule, provider);
        int i2 = IsEnabledMessage + 87;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return commonsUserAgentModule_ProvideVersionCodeFactory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String IsEnabledMessageCompanion(CommonsUserAgentModule commonsUserAgentModule, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(commonsUserAgentModule.ColorUtilsCompanion(context), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = IsEnabledMessage + 89;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }
}
