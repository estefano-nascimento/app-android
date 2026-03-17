package x;

import br.com.xpinc.xmd.common.crypto.model.CipherModel;
import br.com.xpinc.xmd.external.exception.XmdException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l1 implements k1 {
    public final z4 ColorUtilsCompanion;

    @Override // x.x4
    public final j1 IsEnabledMessageCompanion(i1 i1Var) throws XmdException {
        i1 i1Var2 = i1Var;
        Intrinsics.checkNotNullParameter(i1Var2, "");
        String str = i1Var2.ColorUtilsCompanion;
        if (str == null || str.length() == 0 || i1Var2.IsEnabledMessage.length() != 0) {
            CipherModel cipherModelFlutterError = this.ColorUtilsCompanion.FlutterError(i1Var2.FlutterError, i1Var2.ColorUtils, i1Var2.IsEnabledMessage, i1Var2.ColorUtilsCompanion);
            return new j1(cipherModelFlutterError.b(), cipherModelFlutterError.c(), cipherModelFlutterError.a());
        }
        Pair pairColorUtils = y4.ColorUtils(i1Var2.FlutterError);
        CipherModel cipherModelFlutterError2 = this.ColorUtilsCompanion.FlutterError((String) pairColorUtils.getSecond(), i1Var2.ColorUtils, (String) pairColorUtils.getFirst(), i1Var2.ColorUtilsCompanion);
        return new j1(cipherModelFlutterError2.b(), cipherModelFlutterError2.c(), cipherModelFlutterError2.a());
    }

    public l1(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        this.ColorUtilsCompanion = aVar;
    }
}
