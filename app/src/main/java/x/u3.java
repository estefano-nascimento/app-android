package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class u3 extends Lambda implements Function0<h> {
    public final /* synthetic */ i4 IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final h invoke() {
        return new h(this.IsEnabledMessage.FlutterError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u3(i4 i4Var) {
        super(0);
        this.IsEnabledMessage = i4Var;
    }
}
