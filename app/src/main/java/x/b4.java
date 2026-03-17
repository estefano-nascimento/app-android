package x;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import x.n2;

/* JADX INFO: loaded from: classes6.dex */
public final class b4 extends Lambda implements Function0<n2> {
    public static final b4 ColorUtilsCompanion = new b4();

    @Override // kotlin.jvm.functions.Function0
    public final n2 invoke() {
        n2.a aVar = n2.IsEnabledMessage;
        n2 n2Var = n2.ColorUtilsCompanion;
        if (n2Var == null) {
            synchronized (aVar) {
                n2Var = n2.ColorUtilsCompanion;
                if (n2Var == null) {
                    n2Var = new n2();
                    n2.ColorUtilsCompanion = n2Var;
                }
            }
        }
        return n2Var;
    }

    public b4() {
        super(0);
    }
}
