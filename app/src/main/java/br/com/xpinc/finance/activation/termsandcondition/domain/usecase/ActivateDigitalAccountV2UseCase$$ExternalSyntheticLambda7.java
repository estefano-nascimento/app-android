package br.com.xpinc.finance.activation.termsandcondition.domain.usecase;

import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.signers.Ed25519ctxSigner;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ActivateDigitalAccountV2UseCase$$ExternalSyntheticLambda7 implements Function {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return (Boolean) ActivateDigitalAccountV2UseCase.FlutterError(-1435052336, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), 1435052338, Ed25519ctxSigner.AnonymousClass1.IsEnabledMessage(), new Object[]{this.IsEnabledMessage, obj});
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
