package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class f4 extends Lambda implements Function0<u4> {
    public final /* synthetic */ i4 ColorUtils;

    @Override // kotlin.jvm.functions.Function0
    public final u4 invoke() {
        i4 i4Var = this.ColorUtils;
        return new u4((b5) i4Var.FlutterError("provideXMDService", new g4(i4Var)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(i4 i4Var) {
        super(0);
        this.ColorUtils = i4Var;
    }
}
