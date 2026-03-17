package x;

import br.com.xpinc.xmd.common.crypto.model.CipherModel;
import br.com.xpinc.xmd.domain.usecase.model.ExternalEncryptDataOutput;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z1 implements y1 {
    public final z4 ColorUtilsCompanion;

    @Override // x.x4
    public final ExternalEncryptDataOutput IsEnabledMessageCompanion(x1 x1Var) {
        x1 x1Var2 = x1Var;
        Intrinsics.checkNotNullParameter(x1Var2, "");
        CipherModel cipherModelColorUtilsCompanion = this.ColorUtilsCompanion.ColorUtilsCompanion(x1Var2.IsEnabledMessageCompanion, x1Var2.IsEnabledMessage, x1Var2.ColorUtils, x1Var2.ColorUtilsCompanion);
        return new ExternalEncryptDataOutput(cipherModelColorUtilsCompanion.b(), cipherModelColorUtilsCompanion.c(), cipherModelColorUtilsCompanion.a());
    }

    public z1(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        this.ColorUtilsCompanion = aVar;
    }
}
