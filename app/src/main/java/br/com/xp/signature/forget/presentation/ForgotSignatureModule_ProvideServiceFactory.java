package br.com.xp.signature.forget.presentation;

import br.com.xp.signature.forget.data.service.ForgotSignatureService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class ForgotSignatureModule_ProvideServiceFactory implements Factory<ForgotSignatureService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<Retrofit> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ForgotSignatureService forgotSignatureServiceColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtils + 31;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 15 / 0;
        }
        return forgotSignatureServiceColorUtilsCompanion;
    }

    private ForgotSignatureService ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ForgotSignatureService forgotSignatureServiceFlutterError = FlutterError(this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtils + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return forgotSignatureServiceFlutterError;
    }

    public static ForgotSignatureService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ForgotSignatureService forgotSignatureService = (ForgotSignatureService) Preconditions.IsEnabledMessage(ForgotSignatureModule.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 117;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return forgotSignatureService;
    }
}
