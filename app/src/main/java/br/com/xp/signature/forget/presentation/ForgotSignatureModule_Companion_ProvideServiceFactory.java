package br.com.xp.signature.forget.presentation;

import br.com.xp.signature.forget.data.service.ForgotSignatureService;
import br.com.xp.signature.forget.presentation.ForgotSignatureModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class ForgotSignatureModule_Companion_ProvideServiceFactory implements Factory<ForgotSignatureService> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final ForgotSignatureModule.Companion ColorUtilsCompanion;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ForgotSignatureService ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
        }
        FlutterError(this.ColorUtilsCompanion, this.FlutterError.get());
        throw null;
    }

    private static ForgotSignatureService FlutterError(ForgotSignatureModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = ColorUtils + 35;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ForgotSignatureService forgotSignatureService = (ForgotSignatureService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            throw null;
        }
        int i4 = ColorUtils + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return forgotSignatureService;
    }
}
