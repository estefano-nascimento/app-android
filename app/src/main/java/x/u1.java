package x;

import br.com.xpinc.xmd.common.crypto.model.CipherModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class u1 implements t1 {
    public final z4 ColorUtils;

    @Override // x.x4
    public final s1 IsEnabledMessageCompanion(r1 r1Var) {
        String str;
        r1 r1Var2 = r1Var;
        Intrinsics.checkNotNullParameter(r1Var2, "");
        String str2 = r1Var2.IsEnabledMessage;
        if (str2 == null || str2.length() == 0 || (str = r1Var2.FlutterError) == null || str.length() == 0) {
            CipherModel cipherModelIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion(r1Var2.IsEnabledMessageCompanion);
            return new s1(cipherModelIsEnabledMessageCompanion.b(), cipherModelIsEnabledMessageCompanion.c(), cipherModelIsEnabledMessageCompanion.a());
        }
        CipherModel cipherModelColorUtilsCompanion = this.ColorUtils.ColorUtilsCompanion(r1Var2.IsEnabledMessageCompanion, r1Var2.FlutterError, null, r1Var2.IsEnabledMessage);
        return new s1(null, y4.FlutterError(cipherModelColorUtilsCompanion.c(), cipherModelColorUtilsCompanion.b()), cipherModelColorUtilsCompanion.a());
    }

    public u1(a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "");
        this.ColorUtils = aVar;
    }
}
