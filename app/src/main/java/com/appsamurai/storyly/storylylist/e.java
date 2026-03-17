package com.appsamurai.storyly.storylylist;

import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.b1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    public final int a;
    public final int b;
    public final int c;
    public final com.appsamurai.storyly.data.x d;
    public final boolean e;
    public final int f;

    public e(int i, int i2, int i3, com.appsamurai.storyly.data.x xVar, boolean z, int i4) {
        Intrinsics.checkNotNullParameter(xVar, "");
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = xVar;
        this.e = z;
        this.f = i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EnergizedSetting(thumbnailWidth=");
        sb.append(this.a);
        sb.append(", thumbnailHeight=");
        sb.append(this.b);
        sb.append(", thumbnailRadius=");
        sb.append(this.c);
        sb.append(", coverPosition=");
        sb.append(this.d);
        sb.append(", coverVisible=");
        sb.append(this.e);
        sb.append(", contentInset=");
        sb.append(this.f);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    public final int hashCode() {
        int i = this.a;
        int i2 = this.b;
        int i3 = this.c;
        int iHashCode = this.d.hashCode();
        boolean z = this.e;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        return (((((((((i * 31) + i2) * 31) + i3) * 31) + iHashCode) * 31) + r4) * 31) + this.f;
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends m {
        public final Lazy g;
        public final Lazy h;
        public final Lazy i;
        public final Lazy j;
        public final Lazy k;
        public final Lazy l;

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.e$a$a, reason: collision with other inner class name */
        public static final class C0167a extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 a;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                g0 g0Var = this.a;
                return Integer.valueOf(g0Var == null ? 0 : (int) (g0Var.b * 9.0f));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0167a(g0 g0Var) {
                super(0);
                this.a = g0Var;
            }
        }

        public static final class b extends Lambda implements Function0<com.appsamurai.storyly.data.x> {
            public final /* synthetic */ b1 a;

            @Override // kotlin.jvm.functions.Function0
            public final com.appsamurai.storyly.data.x invoke() {
                com.appsamurai.storyly.data.i iVar;
                b1 b1Var = this.a;
                com.appsamurai.storyly.data.x xVar = (b1Var == null || (iVar = b1Var.n) == null) ? null : iVar.d;
                return xVar == null ? k.k : xVar;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(b1 b1Var) {
                super(0);
                this.a = b1Var;
            }
        }

        public static final class c extends Lambda implements Function0<Boolean> {
            public final /* synthetic */ b1 a;

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                com.appsamurai.storyly.data.i iVar;
                Boolean bool;
                b1 b1Var = this.a;
                return Boolean.valueOf((b1Var == null || (iVar = b1Var.n) == null || (bool = iVar.e) == null) ? true : bool.booleanValue());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(b1 b1Var) {
                super(0);
                this.a = b1Var;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(StorylyConfig storylyConfig, b1 b1Var, g0 g0Var) {
            super(storylyConfig, b1Var, g0Var);
            Intrinsics.checkNotNullParameter(storylyConfig, "");
            this.g = LazyKt.lazy(new f(g0Var, b1Var));
            this.h = LazyKt.lazy(new d(g0Var, b1Var));
            this.i = LazyKt.lazy(new C0168e(g0Var, this, b1Var));
            this.j = LazyKt.lazy(new b(b1Var));
            this.k = LazyKt.lazy(new c(b1Var));
            this.l = LazyKt.lazy(new C0167a(g0Var));
        }

        public static final class d extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 a;
            public final /* synthetic */ b1 b;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                com.appsamurai.storyly.data.i iVar;
                Float f;
                float fFloatValue = 150.0f;
                int iA = com.appsamurai.storyly.util.o.a(Float.valueOf(150.0f));
                g0 g0Var = this.a;
                if (g0Var != null) {
                    float f2 = g0Var.b;
                    b1 b1Var = this.b;
                    if (b1Var != null && (iVar = b1Var.n) != null && (f = iVar.b) != null) {
                        fFloatValue = f.floatValue();
                    }
                    iA = (int) (fFloatValue * f2);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(g0 g0Var, b1 b1Var) {
                super(0);
                this.a = g0Var;
                this.b = b1Var;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.e$a$e, reason: collision with other inner class name */
        public static final class C0168e extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 a;
            public final /* synthetic */ a b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                com.appsamurai.storyly.data.i iVar;
                Float f;
                float fFloatValue = 6.0f;
                int iA = com.appsamurai.storyly.util.o.a(Float.valueOf(6.0f));
                g0 g0Var = this.a;
                if (g0Var != null) {
                    float f2 = g0Var.b;
                    b1 b1Var = this.c;
                    if (b1Var != null && (iVar = b1Var.n) != null && (f = iVar.c) != null) {
                        fFloatValue = f.floatValue();
                    }
                    iA = (int) (fFloatValue * f2);
                }
                return Integer.valueOf(Math.min(iA, Math.min((int) (((Number) this.b.g.getValue()).intValue() * 0.5f), (int) (((Number) this.b.h.getValue()).intValue() * 0.5f))));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0168e(g0 g0Var, a aVar, b1 b1Var) {
                super(0);
                this.a = g0Var;
                this.b = aVar;
                this.c = b1Var;
            }
        }

        public static final class f extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 a;
            public final /* synthetic */ b1 b;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                com.appsamurai.storyly.data.i iVar;
                Float f;
                float fFloatValue = 84.0f;
                int iA = com.appsamurai.storyly.util.o.a(Float.valueOf(84.0f));
                g0 g0Var = this.a;
                if (g0Var != null) {
                    float f2 = g0Var.b;
                    b1 b1Var = this.b;
                    if (b1Var != null && (iVar = b1Var.n) != null && (f = iVar.a) != null) {
                        fFloatValue = f.floatValue();
                    }
                    iA = (int) (fFloatValue * f2);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(g0 g0Var, b1 b1Var) {
                super(0);
                this.a = g0Var;
                this.b = b1Var;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && this.c == eVar.c && this.d == eVar.d && this.e == eVar.e && this.f == eVar.f;
    }

    public final int b() {
        return this.a;
    }

    public final int a() {
        return this.b;
    }
}
