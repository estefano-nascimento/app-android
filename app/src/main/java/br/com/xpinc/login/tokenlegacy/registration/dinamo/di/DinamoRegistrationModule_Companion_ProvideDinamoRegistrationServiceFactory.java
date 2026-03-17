package br.com.xpinc.login.tokenlegacy.registration.dinamo.di;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.di.DinamoRegistrationModule;
import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.service.DinamoRegistrationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class DinamoRegistrationModule_Companion_ProvideDinamoRegistrationServiceFactory implements Factory<DinamoRegistrationService> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final DinamoRegistrationModule.Companion FlutterError;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 113;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        DinamoRegistrationService dinamoRegistrationServiceColorUtils = ColorUtils();
        int i4 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return dinamoRegistrationServiceColorUtils;
    }

    private DinamoRegistrationService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        DinamoRegistrationService dinamoRegistrationServiceColorUtils = ColorUtils(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 9;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return dinamoRegistrationServiceColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static DinamoRegistrationService ColorUtils(DinamoRegistrationModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(companion.ColorUtils(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (DinamoRegistrationService) objIsEnabledMessage;
        }
        throw null;
    }
}
