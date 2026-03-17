package br.com.xp.signature.modal.presentation;

import br.com.xp.signature.modal.data.service.SignatureService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes3.dex */
public final class SignatureViewModule_ProvideServiceFactory implements Factory<SignatureService> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<Retrofit> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 29;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        SignatureService signatureServiceIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 125;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return signatureServiceIsEnabledMessage;
    }

    private SignatureService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(this.FlutterError.get());
        }
        IsEnabledMessageCompanion(this.FlutterError.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static SignatureService IsEnabledMessageCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SignatureService signatureService = (SignatureService) Preconditions.IsEnabledMessage(SignatureViewModule.ColorUtilsCompanion(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 47 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 57;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return signatureService;
    }
}
