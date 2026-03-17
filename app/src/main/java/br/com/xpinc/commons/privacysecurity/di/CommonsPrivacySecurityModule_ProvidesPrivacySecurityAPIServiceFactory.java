package br.com.xpinc.commons.privacysecurity.di;

import br.com.xpinc.commons.privacysecurity.data.service.PrivacySecurityService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes.dex */
public final class CommonsPrivacySecurityModule_ProvidesPrivacySecurityAPIServiceFactory implements Factory<PrivacySecurityService> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private CommonsPrivacySecurityModule_ProvidesPrivacySecurityAPIServiceFactory(Provider<Retrofit> provider) {
        this.IsEnabledMessageCompanion = provider;
    }

    private PrivacySecurityService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 53;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtils(this.IsEnabledMessageCompanion.get());
            throw null;
        }
        PrivacySecurityService privacySecurityServiceColorUtils = ColorUtils(this.IsEnabledMessageCompanion.get());
        int i3 = ColorUtilsCompanion + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return privacySecurityServiceColorUtils;
    }

    public static CommonsPrivacySecurityModule_ProvidesPrivacySecurityAPIServiceFactory ColorUtils(Provider<Retrofit> provider) {
        int i = 2 % 2;
        CommonsPrivacySecurityModule_ProvidesPrivacySecurityAPIServiceFactory commonsPrivacySecurityModule_ProvidesPrivacySecurityAPIServiceFactory = new CommonsPrivacySecurityModule_ProvidesPrivacySecurityAPIServiceFactory(provider);
        int i2 = ColorUtilsCompanion + 85;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 1 / 0;
        }
        return commonsPrivacySecurityModule_ProvidesPrivacySecurityAPIServiceFactory;
    }

    private static PrivacySecurityService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        PrivacySecurityService privacySecurityService = (PrivacySecurityService) Preconditions.IsEnabledMessage(CommonsPrivacySecurityModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 30 / 0;
        }
        return privacySecurityService;
    }
}
