package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class x3 extends Lambda implements Function0<z> {
    public final /* synthetic */ i4 ColorUtils;

    @Override // kotlin.jvm.functions.Function0
    public final z invoke() {
        i4 i4Var = this.ColorUtils;
        return new z((e0) i4Var.FlutterError("provideCdnService", new z3(i4Var)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(i4 i4Var) {
        super(0);
        this.ColorUtils = i4Var;
    }
}
