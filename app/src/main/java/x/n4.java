package x;

import br.com.xpinc.xmd.common.crypto.model.CipherModel;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n4 implements m4 {
    public final b1 FlutterError;
    public final z4 IsEnabledMessage;
    public final m2 IsEnabledMessageCompanion;

    @Override // x.x4
    public final /* synthetic */ Unit IsEnabledMessageCompanion(w2 w2Var) {
        w2 w2Var2 = w2Var;
        Intrinsics.checkNotNullParameter(w2Var2, "");
        String str = (String) MapsKt.getOrImplicitDefaultNullable(w2Var2.ColorUtilsCompanion, w2.IsEnabledMessageCompanion[0].getName());
        String str2 = (String) MapsKt.getOrImplicitDefaultNullable(w2Var2.ToggleMessage, w2.IsEnabledMessageCompanion[1].getName());
        String str3 = (String) MapsKt.getOrImplicitDefaultNullable(w2Var2.WakelockPlusApiCodec, w2.IsEnabledMessageCompanion[8].getName());
        String str4 = (String) MapsKt.getOrImplicitDefaultNullable(w2Var2.ArtificialStackFrames, w2.IsEnabledMessageCompanion[10].getName());
        String str5 = (String) MapsKt.getOrImplicitDefaultNullable(w2Var2.ICustomTabsCallback, w2.IsEnabledMessageCompanion[12].getName());
        String str6 = (String) MapsKt.getOrImplicitDefaultNullable(w2Var2._CREATION, w2.IsEnabledMessageCompanion[11].getName());
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("|");
        sb.append(str2);
        sb.append("|");
        sb.append(str3);
        sb.append("|");
        sb.append(str4);
        sb.append("|");
        sb.append(str5);
        sb.append("|");
        sb.append(str6);
        String string = sb.toString();
        m2 m2Var = this.IsEnabledMessageCompanion;
        CipherModel cipherModelColorUtilsCompanion = this.IsEnabledMessage.ColorUtilsCompanion(string, this.FlutterError.IsEnabledMessageCompanion(), null, this.FlutterError.ColorUtils());
        m2Var.ColorUtilsCompanion("x-rdp", y4.FlutterError(cipherModelColorUtilsCompanion.c(), cipherModelColorUtilsCompanion.b()));
        return Unit.INSTANCE;
    }

    public n4(m2 m2Var, a aVar, c1 c1Var) {
        Intrinsics.checkNotNullParameter(m2Var, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(c1Var, "");
        this.IsEnabledMessageCompanion = m2Var;
        this.IsEnabledMessage = aVar;
        this.FlutterError = c1Var;
    }
}
