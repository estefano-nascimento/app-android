package com.appsamurai.storyly.util;

import android.graphics.Point;
import com.appsamurai.storyly.data.q0;
import com.appsamurai.storyly.data.t;
import com.appsamurai.storyly.data.v;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class n {
    public final q0 a;
    public final v b;
    public final t c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public final Point m;
    public final Lazy n;

    public static final class b extends Lambda implements Function0<Float> {
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(n.this.b() / n.this.a());
        }

        public b() {
            super(0);
        }
    }

    public static final class f extends Lambda implements Function0<Float> {
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(((Number) n.this.j.getValue()).floatValue() / ((Number) n.this.k.getValue()).floatValue());
        }

        public f() {
            super(0);
        }
    }

    public static final class h extends Lambda implements Function0<Float> {
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(n.this.e() / n.this.d());
        }

        public h() {
            super(0);
        }
    }

    public n(q0 q0Var, v vVar, t tVar) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        Intrinsics.checkNotNullParameter(vVar, "");
        Intrinsics.checkNotNullParameter(tVar, "");
        this.a = q0Var;
        this.b = vVar;
        this.c = tVar;
        this.d = LazyKt.lazy(j.a);
        this.e = LazyKt.lazy(i.a);
        this.f = LazyKt.lazy(new h());
        this.g = LazyKt.lazy(d.a);
        this.h = LazyKt.lazy(c.a);
        this.i = LazyKt.lazy(new b());
        this.j = LazyKt.lazy(new g());
        this.k = LazyKt.lazy(new e());
        this.l = LazyKt.lazy(new f());
        this.m = new Point(0, 0);
        this.n = LazyKt.lazy(new a());
    }

    public final float a() {
        return ((Number) this.h.getValue()).floatValue();
    }

    public final float b() {
        return ((Number) this.g.getValue()).floatValue();
    }

    public final float c() {
        return ((Number) this.l.getValue()).floatValue();
    }

    public final float d() {
        return ((Number) this.e.getValue()).floatValue();
    }

    public final float e() {
        return ((Number) this.d.getValue()).floatValue();
    }

    public static final class c extends Lambda implements Function0<Float> {
        public static final c a = new c();

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(o.c().height());
        }

        public c() {
            super(0);
        }
    }

    public static final class d extends Lambda implements Function0<Float> {
        public static final d a = new d();

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(o.c().width());
        }

        public d() {
            super(0);
        }
    }

    public static final class i extends Lambda implements Function0<Float> {
        public static final i a = new i();

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(o.b().height());
        }

        public i() {
            super(0);
        }
    }

    public static final class j extends Lambda implements Function0<Float> {
        public static final j a = new j();

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(o.c().width());
        }

        public j() {
            super(0);
        }
    }

    public static final class a extends Lambda implements Function0<Point> {
        @Override // kotlin.jvm.functions.Function0
        public final Point invoke() {
            return new Point((int) n.this.e(), (int) n.this.d());
        }

        public a() {
            super(0);
        }
    }

    public static final class e extends Lambda implements Function0<Float> {
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(o.c().height() * (n.this.a.e / 100.0f));
        }

        public e() {
            super(0);
        }
    }

    public static final class g extends Lambda implements Function0<Float> {
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(o.c().width() * (n.this.a.d / 100.0f));
        }

        public g() {
            super(0);
        }
    }
}
