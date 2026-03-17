package br.com.xpinc.mobile.commons.useragent.di;

import br.com.xpinc.mobile.commons.useragent.data.UserAgentRepository;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsUserAgentModule_ProvideUserAgentFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final Provider<UserAgentRepository> ColorUtilsCompanion;
    private final CommonsUserAgentModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strFlutterError = FlutterError();
        int i4 = ColorUtils + 119;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strFlutterError;
    }

    private CommonsUserAgentModule_ProvideUserAgentFactory(CommonsUserAgentModule commonsUserAgentModule, Provider<UserAgentRepository> provider) {
        this.IsEnabledMessage = commonsUserAgentModule;
        this.ColorUtilsCompanion = provider;
    }

    private String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessage, this.ColorUtilsCompanion.get());
        int i4 = ColorUtils + 19;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return strIsEnabledMessageCompanion;
    }

    public static CommonsUserAgentModule_ProvideUserAgentFactory ColorUtils(CommonsUserAgentModule commonsUserAgentModule, Provider<UserAgentRepository> provider) {
        int i = 2 % 2;
        CommonsUserAgentModule_ProvideUserAgentFactory commonsUserAgentModule_ProvideUserAgentFactory = new CommonsUserAgentModule_ProvideUserAgentFactory(commonsUserAgentModule, provider);
        int i2 = ColorUtils + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return commonsUserAgentModule_ProvideUserAgentFactory;
    }

    private static String IsEnabledMessageCompanion(CommonsUserAgentModule commonsUserAgentModule, UserAgentRepository userAgentRepository) {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(commonsUserAgentModule.IsEnabledMessageCompanion(userAgentRepository), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (String) objIsEnabledMessage;
        }
        int i4 = 83 / 0;
        return (String) objIsEnabledMessage;
    }
}
