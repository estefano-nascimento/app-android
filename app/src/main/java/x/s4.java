package x;

import android.content.Context;
import br.com.xpinc.xmd.domain.core.model.CollectModel;
import br.com.xpinc.xmd.domain.usecase.model.XMDSendOutputData;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class s4 implements r4 {
    public final t4 IsEnabledMessage;

    @Override // x.x4
    public final Unit IsEnabledMessageCompanion(q4 q4Var) {
        q4 q4Var2 = q4Var;
        Intrinsics.checkNotNullParameter(q4Var2, "");
        String str = q4Var2.ColorUtilsCompanion;
        if (str != null && str.length() != 0) {
            this.IsEnabledMessage.ColorUtils(new XMDSendOutputData(new CollectModel(q4Var2.IsEnabledMessageCompanion, q4Var2.FlutterError, q4Var2.ColorUtils), q4Var2.IsEnabledMessage, q4Var2.ToggleMessage).a(), str);
        }
        return Unit.INSTANCE;
    }

    public s4(Context context, t4 t4Var) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(t4Var, "");
        this.IsEnabledMessage = t4Var;
    }
}
