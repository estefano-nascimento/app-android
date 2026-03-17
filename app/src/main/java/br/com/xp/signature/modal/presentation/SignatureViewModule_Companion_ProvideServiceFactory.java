package br.com.xp.signature.modal.presentation;

import br.com.xp.signature.modal.data.service.SignatureService;
import br.com.xp.signature.modal.presentation.SignatureViewModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes6.dex */
public final class SignatureViewModule_Companion_ProvideServiceFactory implements Factory<SignatureService> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private final Provider<Retrofit> ColorUtilsCompanion;
    private final SignatureViewModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        SignatureService signatureServiceIsEnabledMessage = IsEnabledMessage();
        int i3 = IsEnabledMessage + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 16 / 0;
        }
        return signatureServiceIsEnabledMessage;
    }

    private SignatureService IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SignatureService signatureServiceIsEnabledMessage = IsEnabledMessage(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.get());
        int i4 = IsEnabledMessage + 71;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return signatureServiceIsEnabledMessage;
    }

    private static SignatureService IsEnabledMessage(SignatureViewModule.Companion companion, Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        SignatureService signatureService = (SignatureService) Preconditions.IsEnabledMessage(companion.FlutterError(retrofit), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 53;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return signatureService;
        }
        throw null;
    }
}
