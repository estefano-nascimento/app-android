package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class c4 extends Lambda implements Function0<u2> {
    public final /* synthetic */ i4 ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final u2 invoke() {
        i4 i4Var = this.ColorUtilsCompanion;
        return new u2((d1) i4Var.FlutterError("provideDataStorePref", new a4(i4Var)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(i4 i4Var) {
        super(0);
        this.ColorUtilsCompanion = i4Var;
    }
}
