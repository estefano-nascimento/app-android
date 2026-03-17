package br.com.xpinc.mobile.commons.useragent.di;

import android.content.Context;
import br.com.xpinc.mobile.commons.useragent.data.UserAgentRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsUserAgentModule_ProvidesUserAgentRepositoryFactory implements Factory<UserAgentRepository> {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final Provider<Context> ColorUtils;
    private final Provider<String> ColorUtilsCompanion;
    private final Provider<String> FlutterError;
    private final CommonsUserAgentModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        UserAgentRepository userAgentRepositoryFlutterError;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            userAgentRepositoryFlutterError = FlutterError();
            int i3 = 10 / 0;
        } else {
            userAgentRepositoryFlutterError = FlutterError();
        }
        int i4 = IsEnabledMessage + 97;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 53 / 0;
        }
        return userAgentRepositoryFlutterError;
    }

    private CommonsUserAgentModule_ProvidesUserAgentRepositoryFactory(CommonsUserAgentModule commonsUserAgentModule, Provider<String> provider, Provider<String> provider2, Provider<Context> provider3) {
        this.IsEnabledMessageCompanion = commonsUserAgentModule;
        this.ColorUtilsCompanion = provider;
        this.FlutterError = provider2;
        this.ColorUtils = provider3;
    }

    private UserAgentRepository FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get(), this.FlutterError.get(), this.ColorUtils.get());
        throw null;
    }

    public static CommonsUserAgentModule_ProvidesUserAgentRepositoryFactory ColorUtils(CommonsUserAgentModule commonsUserAgentModule, Provider<String> provider, Provider<String> provider2, Provider<Context> provider3) {
        int i = 2 % 2;
        CommonsUserAgentModule_ProvidesUserAgentRepositoryFactory commonsUserAgentModule_ProvidesUserAgentRepositoryFactory = new CommonsUserAgentModule_ProvidesUserAgentRepositoryFactory(commonsUserAgentModule, provider, provider2, provider3);
        int i2 = ToggleMessageCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return commonsUserAgentModule_ProvidesUserAgentRepositoryFactory;
    }

    private static UserAgentRepository ColorUtilsCompanion(CommonsUserAgentModule commonsUserAgentModule, String str, String str2, Context context) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 17;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        UserAgentRepository userAgentRepository = (UserAgentRepository) Preconditions.IsEnabledMessage(commonsUserAgentModule.IsEnabledMessage(str, str2, context), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = ToggleMessageCompanion + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return userAgentRepository;
    }
}
