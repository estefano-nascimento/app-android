package br.com.xpinc.commons.privacysecurity.di;

import br.com.xpinc.commons.privacysecurity.data.service.PrivacySecurityService;
import br.com.xpinc.commons.privacysecurity.di.CommonsPrivacySecurityModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class CommonsPrivacySecurityModule_Companion_ProvidesPrivacySecurityAPIServiceFactory implements Factory<PrivacySecurityService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final CommonsPrivacySecurityModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            throw null;
        }
        PrivacySecurityService privacySecurityServiceIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessageCompanion + 85;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return privacySecurityServiceIsEnabledMessage;
    }

    private PrivacySecurityService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
            throw null;
        }
        PrivacySecurityService privacySecurityServiceFlutterError = FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
        int i3 = ColorUtils + 57;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return privacySecurityServiceFlutterError;
        }
        throw null;
    }

    private static PrivacySecurityService FlutterError(CommonsPrivacySecurityModule.Companion companion, Retrofit retrofit) {
        PrivacySecurityService privacySecurityService;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            privacySecurityService = (PrivacySecurityService) objIsEnabledMessage;
            int i4 = 48 / 0;
        } else {
            privacySecurityService = (PrivacySecurityService) objIsEnabledMessage;
        }
        int i5 = IsEnabledMessageCompanion + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return privacySecurityService;
    }
}
