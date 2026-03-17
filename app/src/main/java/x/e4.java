package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class e4 extends Lambda implements Function0<n3> {
    public final /* synthetic */ i4 ColorUtilsCompanion;

    @Override // kotlin.jvm.functions.Function0
    public final n3 invoke() {
        return new n3(this.ColorUtilsCompanion.FlutterError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(i4 i4Var) {
        super(0);
        this.ColorUtilsCompanion = i4Var;
    }
}
