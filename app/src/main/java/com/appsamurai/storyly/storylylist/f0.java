package com.appsamurai.storyly.storylylist;

import com.appsamurai.storyly.exoplayer2.common.C;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
public final class f0 implements Runnable {
    public final /* synthetic */ e0 a;

    public f0(e0 e0Var) {
        this.a = e0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e0 e0Var = this.a;
        if (e0Var.c) {
            return;
        }
        long currentPosition = e0Var.a.getCurrentPosition();
        Long lValueOf = Long.valueOf(this.a.a.getDuration());
        if (lValueOf.longValue() == C.TIME_UNSET) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            e0 e0Var2 = this.a;
            Long l = 0 != currentPosition ? lValueOf : null;
            if (l != null) {
                long jLongValue = l.longValue();
                Function2<? super Long, ? super Long, Unit> function2 = e0Var2.b;
                if (function2 != null) {
                    function2.invoke(Long.valueOf(currentPosition), Long.valueOf(jLongValue));
                }
            }
        }
        this.a.a().postDelayed(this.a.b(), 200L);
    }
}
