package br.com.xpinc.login.tokenlegacy.registration.dinamo.di;

import br.com.xpinc.login.tokenlegacy.registration.dinamo.domain.service.DinamoRegistrationService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
public final class DinamoRegistrationModule_ProvideDinamoRegistrationServiceFactory implements Factory<DinamoRegistrationService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<Retrofit> ColorUtils;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        DinamoRegistrationService dinamoRegistrationServiceColorUtils = ColorUtils();
        int i3 = FlutterError + 37;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return dinamoRegistrationServiceColorUtils;
        }
        obj.hashCode();
        throw null;
    }

    private DinamoRegistrationService ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DinamoRegistrationService dinamoRegistrationServiceColorUtils = ColorUtils(this.ColorUtils.get());
        int i4 = IsEnabledMessageCompanion + 67;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return dinamoRegistrationServiceColorUtils;
        }
        throw null;
    }

    private static DinamoRegistrationService ColorUtils(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        DinamoRegistrationService dinamoRegistrationService = (DinamoRegistrationService) Preconditions.IsEnabledMessage(DinamoRegistrationModule.IsEnabledMessage(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 121;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return dinamoRegistrationService;
        }
        throw null;
    }
}
