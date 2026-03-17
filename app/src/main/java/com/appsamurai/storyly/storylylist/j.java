package com.appsamurai.storyly.storylylist;

import android.graphics.PointF;
import android.graphics.Typeface;
import com.appsamurai.storyly.StoryGroupAnimation;
import com.appsamurai.storyly.StoryGroupSize;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.storylylist.a;
import com.appsamurai.storyly.storylylist.b;
import com.appsamurai.storyly.storylylist.d0;
import com.appsamurai.storyly.storylylist.e;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j {
    public final g0 a;
    public final l b;
    public final com.appsamurai.storyly.storylylist.a c;
    public final b d;
    public final e e;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends m {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(StorylyConfig storylyConfig, b1 b1Var, g0 g0Var) {
            super(storylyConfig, b1Var, g0Var);
            Intrinsics.checkNotNullParameter(storylyConfig, "");
        }

        public final j d() {
            g0 g0Var = this.c;
            l lVarC = c();
            a.C0151a c0151a = new a.C0151a(this.a, this.b, this.c);
            com.appsamurai.storyly.storylylist.a aVar = new com.appsamurai.storyly.storylylist.a(c0151a.a(), ((Number) c0151a.g.getValue()).intValue(), ((Number) c0151a.h.getValue()).intValue(), ((Number) c0151a.i.getValue()).intValue(), ((Number) c0151a.j.getValue()).intValue(), ((Number) c0151a.k.getValue()).intValue(), ((Number) c0151a.l.getValue()).intValue(), ((Number) c0151a.m.getValue()).intValue(), ((Number) c0151a.n.getValue()).intValue());
            b.a aVar2 = new b.a(this.a, this.b, this.c);
            StoryGroupSize storyGroupSizeB = aVar2.b();
            int iIntValue = aVar2.d().getFirst().intValue();
            int iIntValue2 = aVar2.d().getSecond().intValue();
            Map map = (Map) aVar2.h.getValue();
            int iIntValue3 = ((Number) aVar2.i.getValue()).intValue();
            int iIntValue4 = ((Number) aVar2.j.getValue()).intValue();
            int iIntValue5 = ((Number) aVar2.k.getValue()).intValue();
            int iIntValue6 = ((Number) aVar2.l.getValue()).intValue();
            int iIntValue7 = ((Number) aVar2.m.getValue()).intValue();
            String str = (String) aVar2.n.getValue();
            int iIntValue8 = ((Number) aVar2.f63o.getValue()).intValue();
            int iIntValue9 = ((Number) aVar2.p.getValue()).intValue();
            List list = (List) aVar2.q.getValue();
            List list2 = (List) aVar2.r.getValue();
            StoryGroupAnimation storyGroupAnimation = (StoryGroupAnimation) aVar2.s.getValue();
            boolean zBooleanValue = ((Boolean) aVar2.t.getValue()).booleanValue();
            com.appsamurai.storyly.data.s sVar = (com.appsamurai.storyly.data.s) aVar2.u.getValue();
            int iIntValue10 = ((Number) aVar2.v.getValue()).intValue();
            int iIntValue11 = ((Number) aVar2.w.getValue()).intValue();
            PointF pointF = (PointF) aVar2.y.getValue();
            int iIntValue12 = ((Number) aVar2.A.getValue()).intValue();
            int iIntValue13 = ((Number) aVar2.z.getValue()).intValue();
            com.appsamurai.storyly.data.t tVar = (com.appsamurai.storyly.data.t) aVar2.f64x.getValue();
            float fFloatValue = ((Number) aVar2.B.getValue()).floatValue();
            Object value = aVar2.C.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "");
            Typeface typeface = (Typeface) value;
            com.appsamurai.storyly.data.t tVar2 = (com.appsamurai.storyly.data.t) aVar2.D.getValue();
            PointF pointF2 = (PointF) aVar2.E.getValue();
            d0.a aVar3 = new d0.a(aVar2.a, aVar2.b, aVar2.c);
            Object value2 = aVar3.g.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "");
            b bVar = new b(storyGroupSizeB, iIntValue, iIntValue2, map, iIntValue3, iIntValue4, iIntValue5, iIntValue6, iIntValue7, str, iIntValue8, iIntValue9, list, list2, storyGroupAnimation, zBooleanValue, sVar, iIntValue10, iIntValue11, pointF, iIntValue12, iIntValue13, tVar, fFloatValue, typeface, tVar2, pointF2, new d0((Typeface) value2, ((Boolean) aVar3.h.getValue()).booleanValue(), ((Number) aVar3.i.getValue()).intValue(), ((Number) aVar3.j.getValue()).floatValue(), ((Number) aVar3.n.getValue()).floatValue(), ((Number) aVar3.k.getValue()).intValue(), ((Number) aVar3.l.getValue()).intValue(), ((Number) aVar3.m.getValue()).intValue()));
            e.a aVar4 = new e.a(this.a, this.b, this.c);
            return new j(g0Var, lVarC, aVar, bVar, new e(((Number) aVar4.g.getValue()).intValue(), ((Number) aVar4.h.getValue()).intValue(), ((Number) aVar4.i.getValue()).intValue(), (com.appsamurai.storyly.data.x) aVar4.j.getValue(), ((Boolean) aVar4.k.getValue()).booleanValue(), ((Number) aVar4.l.getValue()).intValue()));
        }
    }

    public j(g0 g0Var, l lVar, com.appsamurai.storyly.storylylist.a aVar, b bVar, e eVar) {
        Intrinsics.checkNotNullParameter(lVar, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        Intrinsics.checkNotNullParameter(bVar, "");
        Intrinsics.checkNotNullParameter(eVar, "");
        this.a = g0Var;
        this.b = lVar;
        this.c = aVar;
        this.d = bVar;
        this.e = eVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstanceSetting(view=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(this.b);
        sb.append(", bar=");
        sb.append(this.c);
        sb.append(", baseCover=");
        sb.append(this.d);
        sb.append(", energized=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        g0 g0Var = this.a;
        return ((((((((g0Var == null ? 0 : g0Var.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.areEqual(this.a, jVar.a) && this.b == jVar.b && Intrinsics.areEqual(this.c, jVar.c) && Intrinsics.areEqual(this.d, jVar.d) && Intrinsics.areEqual(this.e, jVar.e);
    }

    public final l d() {
        return this.b;
    }

    public final e c() {
        return this.e;
    }

    public final b b() {
        return this.d;
    }

    public final com.appsamurai.storyly.storylylist.a a() {
        return this.c;
    }
}
