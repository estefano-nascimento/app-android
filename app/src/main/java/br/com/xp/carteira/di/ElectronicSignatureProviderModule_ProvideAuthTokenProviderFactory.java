package br.com.xp.carteira.di;

import br.com.xp.signature.modal.presentation.SignatureView;
import br.com.xpinc.mobile.commons.signatureprovider.SignatureProvider;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class ElectronicSignatureProviderModule_ProvideAuthTokenProviderFactory implements Factory<SignatureProvider> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final ElectronicSignatureProviderModule FlutterError;
    private final Provider<SignatureView> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SignatureProvider signatureProviderIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return signatureProviderIsEnabledMessageCompanion;
    }

    private SignatureProvider IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 71;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        SignatureProvider signatureProviderIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.FlutterError, this.IsEnabledMessageCompanion.get());
        int i4 = ColorUtilsCompanion + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return signatureProviderIsEnabledMessageCompanion;
    }

    public static SignatureProvider IsEnabledMessageCompanion(ElectronicSignatureProviderModule electronicSignatureProviderModule, SignatureView signatureView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        SignatureProvider signatureProvider = (SignatureProvider) Preconditions.IsEnabledMessage(electronicSignatureProviderModule.IsEnabledMessageCompanion(signatureView), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return signatureProvider;
    }
}
