package br.com.xp.carteira.di;

import br.com.xp.signature.modal.presentation.SignatureView;
import br.com.xpinc.mobile.commons.signatureprovider.SignatureProvider;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/carteira/di/ElectronicSignatureProviderModule;", "", "<init>", "()V", "Lbr/com/xp/signature/modal/presentation/SignatureView;", "p0", "Lbr/com/xpinc/mobile/commons/signatureprovider/SignatureProvider;", "IsEnabledMessageCompanion", "(Lbr/com/xp/signature/modal/presentation/SignatureView;)Lbr/com/xpinc/mobile/commons/signatureprovider/SignatureProvider;"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public final class ElectronicSignatureProviderModule {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    @Provides
    public final SignatureProvider IsEnabledMessageCompanion(SignatureView p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ElectronicSignatureProviderModule$provideAuthTokenProvider$1 electronicSignatureProviderModule$provideAuthTokenProvider$1 = new ElectronicSignatureProviderModule$provideAuthTokenProvider$1(p0);
        int i2 = FlutterError + 95;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 7 / 0;
        }
        return electronicSignatureProviderModule$provideAuthTokenProvider$1;
    }
}
