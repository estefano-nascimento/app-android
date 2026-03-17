package com.appsamurai.storyly.data.managers.processing;

import com.appsamurai.storyly.data.i0;
import com.appsamurai.storyly.data.r0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class q {
    public final r0 a;
    public final List<i0> b;

    public q(r0 r0Var, List<i0> list) {
        Intrinsics.checkNotNullParameter(list, "");
        this.a = r0Var;
        this.b = list;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorylyNudgeData(settings=");
        sb.append(this.a);
        sb.append(", groups=");
        sb.append(this.b);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        r0 r0Var = this.a;
        return ((r0Var == null ? 0 : r0Var.hashCode()) * 31) + this.b.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(this.a, qVar.a) && Intrinsics.areEqual(this.b, qVar.b);
    }
}
