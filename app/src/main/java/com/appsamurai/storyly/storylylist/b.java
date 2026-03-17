package com.appsamurai.storyly.storylylist;

import android.graphics.PointF;
import android.graphics.Typeface;
import com.appsamurai.storyly.StoryGroupAnimation;
import com.appsamurai.storyly.StoryGroupCustomIconSize;
import com.appsamurai.storyly.StoryGroupCustomIconType;
import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.StoryGroupSize;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.b1;
import com.appsamurai.storyly.data.i0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class b {
    public final PointF A;
    public final d0 B;
    public final StoryGroupSize a;
    public final int b;
    public final int c;
    public final Map<StoryGroupCustomIconType, n> d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final String j;
    public final int k;
    public final int l;
    public final List<Integer> m;
    public final List<Integer> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final StoryGroupAnimation f61o;
    public final boolean p;
    public final com.appsamurai.storyly.data.s q;
    public final int r;
    public final int s;
    public final PointF t;
    public final int u;
    public final int v;
    public final com.appsamurai.storyly.data.t w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f62x;
    public final Typeface y;
    public final com.appsamurai.storyly.data.t z;

    public b(StoryGroupSize storyGroupSize, int i, int i2, Map<StoryGroupCustomIconType, n> map, int i3, int i4, int i5, int i6, int i7, String str, int i8, int i9, List<Integer> list, List<Integer> list2, StoryGroupAnimation storyGroupAnimation, boolean z, com.appsamurai.storyly.data.s sVar, int i10, int i11, PointF pointF, int i12, int i13, com.appsamurai.storyly.data.t tVar, float f, Typeface typeface, com.appsamurai.storyly.data.t tVar2, PointF pointF2, d0 d0Var) {
        Intrinsics.checkNotNullParameter(storyGroupSize, "");
        Intrinsics.checkNotNullParameter(map, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        Intrinsics.checkNotNullParameter(storyGroupAnimation, "");
        Intrinsics.checkNotNullParameter(sVar, "");
        Intrinsics.checkNotNullParameter(pointF, "");
        Intrinsics.checkNotNullParameter(tVar, "");
        Intrinsics.checkNotNullParameter(typeface, "");
        Intrinsics.checkNotNullParameter(tVar2, "");
        Intrinsics.checkNotNullParameter(pointF2, "");
        Intrinsics.checkNotNullParameter(d0Var, "");
        this.a = storyGroupSize;
        this.b = i;
        this.c = i2;
        this.d = map;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = i6;
        this.i = i7;
        this.j = str;
        this.k = i8;
        this.l = i9;
        this.m = list;
        this.n = list2;
        this.f61o = storyGroupAnimation;
        this.p = z;
        this.q = sVar;
        this.r = i10;
        this.s = i11;
        this.t = pointF;
        this.u = i12;
        this.v = i13;
        this.w = tVar;
        this.f62x = f;
        this.y = typeface;
        this.z = tVar2;
        this.A = pointF2;
        this.B = d0Var;
    }

    public final n a(i0 i0Var) {
        n nVar = (i0Var == null || !i0Var.h) ? null : this.d.get(StoryGroupCustomIconType.Pinned);
        return nVar == null ? new n(this.b, this.c) : nVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseCoverSetting(size=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(", customIconSizeMap=");
        sb.append(this.d);
        sb.append(", borderRadius=");
        sb.append(this.e);
        sb.append(", borderWidth=");
        sb.append(this.f);
        sb.append(", borderSpace=");
        sb.append(this.g);
        sb.append(", titleTopMargin=");
        sb.append(this.h);
        sb.append(", backgroundColor=");
        sb.append(this.i);
        sb.append(", thematicIconLabel=");
        sb.append((Object) this.j);
        sb.append(", textSeenColor=");
        sb.append(this.k);
        sb.append(", textUnseenColor=");
        sb.append(this.l);
        sb.append(", borderSeenColors=");
        sb.append(this.m);
        sb.append(", borderUnseenColors=");
        sb.append(this.n);
        sb.append(", borderAnimation=");
        sb.append(this.f61o);
        sb.append(", pinIconVisible=");
        sb.append(this.p);
        sb.append(", pinIcon=");
        sb.append(this.q);
        sb.append(", pinBackgroundColor=");
        sb.append(this.r);
        sb.append(", pinColor=");
        sb.append(this.s);
        sb.append(", pinOffset=");
        sb.append(this.t);
        sb.append(", pinSize=");
        sb.append(this.u);
        sb.append(", pinRadius=");
        sb.append(this.v);
        sb.append(", pinPosition=");
        sb.append(this.w);
        sb.append(", badgeTextSize=");
        sb.append(this.f62x);
        sb.append(", badgeFont=");
        sb.append(this.y);
        sb.append(", badgePosition=");
        sb.append(this.z);
        sb.append(", badgeOffset=");
        sb.append(this.A);
        sb.append(", text=");
        sb.append(this.B);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v3, types: [int] */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r15v5 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        int i = this.b;
        int i2 = this.c;
        int iHashCode2 = this.d.hashCode();
        int i3 = this.e;
        int i4 = this.f;
        int i5 = this.g;
        int i6 = this.h;
        int i7 = this.i;
        String str = this.j;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        int i8 = this.k;
        int i9 = this.l;
        int iHashCode4 = this.m.hashCode();
        int iHashCode5 = this.n.hashCode();
        int iHashCode6 = this.f61o.hashCode();
        boolean z = this.p;
        ?? r15 = z;
        if (z) {
            r15 = 1;
        }
        return (((((((((((((((((((((((((((((((((((((((((((((((((((((iHashCode * 31) + i) * 31) + i2) * 31) + iHashCode2) * 31) + i3) * 31) + i4) * 31) + i5) * 31) + i6) * 31) + i7) * 31) + iHashCode3) * 31) + i8) * 31) + i9) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + r15) * 31) + this.q.hashCode()) * 31) + this.r) * 31) + this.s) * 31) + this.t.hashCode()) * 31) + this.u) * 31) + this.v) * 31) + this.w.hashCode()) * 31) + Float.floatToIntBits(this.f62x)) * 31) + this.y.hashCode()) * 31) + this.z.hashCode()) * 31) + this.A.hashCode()) * 31) + this.B.hashCode();
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends com.appsamurai.storyly.storylylist.m {
        public final Lazy A;
        public final Lazy B;
        public final Lazy C;
        public final Lazy D;
        public final Lazy E;
        public final Lazy g;
        public final Lazy h;
        public final Lazy i;
        public final Lazy j;
        public final Lazy k;
        public final Lazy l;
        public final Lazy m;
        public final Lazy n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final Lazy f63o;
        public final Lazy p;
        public final Lazy q;
        public final Lazy r;
        public final Lazy s;
        public final Lazy t;
        public final Lazy u;
        public final Lazy v;
        public final Lazy w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public final Lazy f64x;
        public final Lazy y;
        public final Lazy z;

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.b$a$a, reason: collision with other inner class name */
        public static final class C0155a extends Lambda implements Function0<Integer> {
            public final /* synthetic */ b1 a;
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ a c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                b1 b1Var = this.a;
                Integer iconBackgroundColor$storyly_release = b1Var == null ? null : b1Var.q;
                int iIntValue = (iconBackgroundColor$storyly_release == null && (iconBackgroundColor$storyly_release = this.b.getGroup().getIconBackgroundColor$storyly_release()) == null) ? com.appsamurai.storyly.storylylist.k.b : iconBackgroundColor$storyly_release.intValue();
                if (this.c.c() != com.appsamurai.storyly.storylylist.l.None) {
                    b1 b1Var2 = this.a;
                    Integer num = b1Var2 != null ? b1Var2.q : null;
                    iIntValue = num == null ? com.appsamurai.storyly.storylylist.k.b : num.intValue();
                }
                return Integer.valueOf(iIntValue);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0155a(b1 b1Var, StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = b1Var;
                this.b = storylyConfig;
                this.c = aVar;
            }
        }

        public static final class f extends Lambda implements Function0<StoryGroupAnimation> {
            public final /* synthetic */ b1 a;
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ a c;

            @Override // kotlin.jvm.functions.Function0
            public final StoryGroupAnimation invoke() {
                b1 b1Var = this.a;
                StoryGroupAnimation iconBorderAnimation$storyly_release = b1Var == null ? null : b1Var.N;
                if (iconBorderAnimation$storyly_release == null && (iconBorderAnimation$storyly_release = this.b.getGroup().getIconBorderAnimation$storyly_release()) == null) {
                    iconBorderAnimation$storyly_release = com.appsamurai.storyly.storylylist.k.e;
                }
                if (this.c.c() != com.appsamurai.storyly.storylylist.l.None) {
                    b1 b1Var2 = this.a;
                    StoryGroupAnimation storyGroupAnimation = b1Var2 != null ? b1Var2.N : null;
                    iconBorderAnimation$storyly_release = storyGroupAnimation == null ? com.appsamurai.storyly.storylylist.k.e : storyGroupAnimation;
                }
                return (this.c.d().getFirst().intValue() == this.c.d().getSecond().intValue() && ((Number) this.c.i.getValue()).intValue() == ((int) (this.c.d().getFirst().floatValue() * 0.5f))) ? iconBorderAnimation$storyly_release : StoryGroupAnimation.Disabled;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(b1 b1Var, StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = b1Var;
                this.b = storylyConfig;
                this.c = aVar;
            }
        }

        public static final class g extends Lambda implements Function0<List<? extends Integer>> {
            public final /* synthetic */ b1 a;
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ a c;

            @Override // kotlin.jvm.functions.Function0
            public final List<? extends Integer> invoke() {
                b1 b1Var = this.a;
                List<Integer> iconBorderColorSeen$storyly_release = b1Var == null ? null : b1Var.B;
                if (iconBorderColorSeen$storyly_release == null && (iconBorderColorSeen$storyly_release = this.b.getGroup().getIconBorderColorSeen$storyly_release()) == null) {
                    iconBorderColorSeen$storyly_release = com.appsamurai.storyly.storylylist.k.c;
                }
                if (this.c.c() == com.appsamurai.storyly.storylylist.l.None) {
                    return iconBorderColorSeen$storyly_release;
                }
                b1 b1Var2 = this.a;
                List<Integer> list = b1Var2 != null ? b1Var2.B : null;
                return list == null ? com.appsamurai.storyly.storylylist.k.c : list;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(b1 b1Var, StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = b1Var;
                this.b = storylyConfig;
                this.c = aVar;
            }
        }

        public static final class h extends Lambda implements Function0<List<? extends Integer>> {
            public final /* synthetic */ b1 a;
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ a c;

            @Override // kotlin.jvm.functions.Function0
            public final List<? extends Integer> invoke() {
                b1 b1Var = this.a;
                List<Integer> iconBorderColorNotSeen$storyly_release = b1Var == null ? null : b1Var.A;
                if (iconBorderColorNotSeen$storyly_release == null && (iconBorderColorNotSeen$storyly_release = this.b.getGroup().getIconBorderColorNotSeen$storyly_release()) == null) {
                    iconBorderColorNotSeen$storyly_release = com.appsamurai.storyly.storylylist.k.d;
                }
                if (this.c.c() == com.appsamurai.storyly.storylylist.l.None) {
                    return iconBorderColorNotSeen$storyly_release;
                }
                b1 b1Var2 = this.a;
                List<Integer> list = b1Var2 != null ? b1Var2.A : null;
                return list == null ? com.appsamurai.storyly.storylylist.k.d : list;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(b1 b1Var, StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = b1Var;
                this.b = storylyConfig;
                this.c = aVar;
            }
        }

        public static final class n extends Lambda implements Function0<Integer> {
            public final /* synthetic */ b1 a;
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ a c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                b1 b1Var = this.a;
                Integer pinIconColor$storyly_release = b1Var == null ? null : b1Var.G;
                int iIntValue = (pinIconColor$storyly_release == null && (pinIconColor$storyly_release = this.b.getGroup().getPinIconColor$storyly_release()) == null) ? com.appsamurai.storyly.storylylist.k.f : pinIconColor$storyly_release.intValue();
                if (this.c.c() != com.appsamurai.storyly.storylylist.l.None) {
                    b1 b1Var2 = this.a;
                    Integer num = b1Var2 != null ? b1Var2.G : null;
                    iIntValue = num == null ? this.c.a(com.appsamurai.storyly.storylylist.k.g, com.appsamurai.storyly.storylylist.k.i) : num.intValue();
                }
                return Integer.valueOf(iIntValue);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public n(b1 b1Var, StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = b1Var;
                this.b = storylyConfig;
                this.c = aVar;
            }
        }

        public static final class q extends Lambda implements Function0<Boolean> {
            public final /* synthetic */ b1 a;
            public final /* synthetic */ StorylyConfig b;

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                b1 b1Var = this.a;
                Boolean pinIconVisible$storyly_release = b1Var == null ? null : b1Var.E;
                return Boolean.valueOf((pinIconVisible$storyly_release == null && (pinIconVisible$storyly_release = this.b.getGroup().getPinIconVisible$storyly_release()) == null) ? true : pinIconVisible$storyly_release.booleanValue());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(b1 b1Var, StorylyConfig storylyConfig) {
                super(0);
                this.a = b1Var;
                this.b = storylyConfig;
            }
        }

        public static final class r extends Lambda implements Function0<PointF> {
            @Override // kotlin.jvm.functions.Function0
            public final PointF invoke() {
                PointF pointF;
                int iOrdinal = ((com.appsamurai.storyly.data.t) a.this.f64x.getValue()).ordinal();
                float fIntValue = (iOrdinal == 0 || iOrdinal == 2 || iOrdinal == 6 || iOrdinal == 8) ? ((Number) a.this.i.getValue()).intValue() * 0.14909647f : 0.0f;
                int i = C0161a.$EnumSwitchMapping$1[a.this.b().ordinal()];
                if (i == 1) {
                    pointF = new PointF(fIntValue, fIntValue);
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            return new PointF(com.appsamurai.storyly.util.o.a((Number) 2), com.appsamurai.storyly.util.o.a((Number) 2));
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    pointF = new PointF(com.appsamurai.storyly.util.o.a((Number) 3), com.appsamurai.storyly.util.o.a((Number) 3));
                }
                return pointF;
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.b$a$r$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0161a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[com.appsamurai.storyly.data.t.values().length];
                    com.appsamurai.storyly.data.t tVar = com.appsamurai.storyly.data.t.TopLeft;
                    iArr[0] = 1;
                    com.appsamurai.storyly.data.t tVar2 = com.appsamurai.storyly.data.t.TopRight;
                    iArr[2] = 2;
                    com.appsamurai.storyly.data.t tVar3 = com.appsamurai.storyly.data.t.BottomLeft;
                    iArr[6] = 3;
                    com.appsamurai.storyly.data.t tVar4 = com.appsamurai.storyly.data.t.BottomRight;
                    iArr[8] = 4;
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[StoryGroupSize.values().length];
                    iArr2[StoryGroupSize.Custom.ordinal()] = 1;
                    iArr2[StoryGroupSize.Large.ordinal()] = 2;
                    iArr2[StoryGroupSize.Small.ordinal()] = 3;
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            public r() {
                super(0);
            }
        }

        public static final class t extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iIntValue = (int) (((Number) a.this.A.getValue()).intValue() * 0.5f);
                if (this.b != null) {
                    b1 b1Var = this.c;
                    Float f = b1Var == null ? null : b1Var.J;
                    iIntValue = (int) ((f == null ? a.this.a(5.5f, 6.0f) : f.floatValue()) * this.b.b);
                }
                return Integer.valueOf(iIntValue);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(g0 g0Var, b1 b1Var) {
                super(0);
                this.b = g0Var;
                this.c = b1Var;
            }
        }

        public static final class v extends Lambda implements Function0<Integer> {
            public final /* synthetic */ b1 a;
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ a c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Integer num;
                b1 b1Var = this.a;
                Integer titleSeenColor$storyly_release = b1Var == null ? null : b1Var.D;
                int iIntValue = -16777216;
                int iIntValue2 = (titleSeenColor$storyly_release == null && (titleSeenColor$storyly_release = this.b.getGroup().getTitleSeenColor$storyly_release()) == null) ? -16777216 : titleSeenColor$storyly_release.intValue();
                if (this.c.c() != com.appsamurai.storyly.storylylist.l.None) {
                    b1 b1Var2 = this.a;
                    if (b1Var2 != null && (num = b1Var2.D) != null) {
                        iIntValue = num.intValue();
                    }
                } else {
                    iIntValue = iIntValue2;
                }
                return Integer.valueOf(iIntValue);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public v(b1 b1Var, StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = b1Var;
                this.b = storylyConfig;
                this.c = aVar;
            }
        }

        public static final class w extends Lambda implements Function0<Integer> {
            public final /* synthetic */ b1 a;
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ a c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Integer num;
                b1 b1Var = this.a;
                Integer titleNotSeenColor$storyly_release = b1Var == null ? null : b1Var.C;
                int iIntValue = -16777216;
                int iIntValue2 = (titleNotSeenColor$storyly_release == null && (titleNotSeenColor$storyly_release = this.b.getGroup().getTitleNotSeenColor$storyly_release()) == null) ? -16777216 : titleNotSeenColor$storyly_release.intValue();
                if (this.c.c() != com.appsamurai.storyly.storylylist.l.None) {
                    b1 b1Var2 = this.a;
                    if (b1Var2 != null && (num = b1Var2.C) != null) {
                        iIntValue = num.intValue();
                    }
                } else {
                    iIntValue = iIntValue2;
                }
                return Integer.valueOf(iIntValue);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public w(b1 b1Var, StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = b1Var;
                this.b = storylyConfig;
                this.c = aVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(StorylyConfig storylyConfig, b1 b1Var, g0 g0Var) {
            super(storylyConfig, b1Var, g0Var);
            Intrinsics.checkNotNullParameter(storylyConfig, "");
            this.g = LazyKt.lazy(new l(storylyConfig, g0Var, b1Var));
            this.h = LazyKt.lazy(new m(storylyConfig));
            this.i = LazyKt.lazy(new i(storylyConfig, g0Var, b1Var));
            this.j = LazyKt.lazy(new k(g0Var, b1Var, this));
            this.k = LazyKt.lazy(new j(g0Var, b1Var));
            this.l = LazyKt.lazy(new y(g0Var, b1Var));
            this.m = LazyKt.lazy(new C0155a(b1Var, storylyConfig, this));
            this.n = LazyKt.lazy(new x(storylyConfig));
            this.f63o = LazyKt.lazy(new v(b1Var, storylyConfig, this));
            this.p = LazyKt.lazy(new w(b1Var, storylyConfig, this));
            this.q = LazyKt.lazy(new g(b1Var, storylyConfig, this));
            this.r = LazyKt.lazy(new h(b1Var, storylyConfig, this));
            this.s = LazyKt.lazy(new f(b1Var, storylyConfig, this));
            this.t = LazyKt.lazy(new q(b1Var, storylyConfig));
            this.u = LazyKt.lazy(new p(b1Var));
            this.v = LazyKt.lazy(new n(b1Var, storylyConfig, this));
            this.w = LazyKt.lazy(new o(b1Var));
            this.f64x = LazyKt.lazy(new s(b1Var));
            this.y = LazyKt.lazy(new r());
            this.z = LazyKt.lazy(new t(g0Var, b1Var));
            this.A = LazyKt.lazy(new u(g0Var, b1Var));
            this.B = LazyKt.lazy(new e(g0Var, b1Var));
            this.C = LazyKt.lazy(new C0156b(storylyConfig, this, b1Var));
            this.D = LazyKt.lazy(new d(b1Var));
            this.E = LazyKt.lazy(c.a);
        }

        public final Pair<Integer, Integer> d() {
            return (Pair) this.g.getValue();
        }

        public static final class c extends Lambda implements Function0<PointF> {
            public static final c a = new c();

            @Override // kotlin.jvm.functions.Function0
            public final PointF invoke() {
                return new PointF(0.0f, 0.0f);
            }

            public c() {
                super(0);
            }
        }

        public static final class e extends Lambda implements Function0<Float> {
            public final /* synthetic */ g0 b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                float fA = C0157a.$EnumSwitchMapping$0[a.this.b().ordinal()] == 1 ? com.appsamurai.storyly.util.o.a(Float.valueOf(11.0f)) : com.appsamurai.storyly.util.o.a(Float.valueOf(12.0f));
                g0 g0Var = this.b;
                if (g0Var != null) {
                    b1 b1Var = this.c;
                    a aVar = a.this;
                    Float f = b1Var == null ? null : b1Var.L;
                    fA = (f == null ? aVar.a(7.0f, 7.0f) : f.floatValue()) * g0Var.b;
                }
                return Float.valueOf(fA);
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.b$a$e$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0157a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryGroupSize.values().length];
                    iArr[StoryGroupSize.Small.ordinal()] = 1;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(g0 g0Var, b1 b1Var) {
                super(0);
                this.b = g0Var;
                this.c = b1Var;
            }
        }

        public static final class i extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ g0 c;
            public final /* synthetic */ b1 d;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iFloatValue;
                if (C0158a.$EnumSwitchMapping$0[a.this.b().ordinal()] == 1) {
                    Integer iconCornerRadius$storyly_release = this.b.getGroup().getIconCornerRadius$storyly_release();
                    iFloatValue = iconCornerRadius$storyly_release == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(40.0f)) : iconCornerRadius$storyly_release.intValue();
                } else {
                    iFloatValue = (int) (a.this.d().getFirst().floatValue() * 0.5f);
                }
                if (this.c != null) {
                    b1 b1Var = this.d;
                    Float f = b1Var == null ? null : b1Var.r;
                    iFloatValue = (int) ((f == null ? a.this.a(23.5f, 22.5f) : f.floatValue()) * this.c.b);
                }
                return Integer.valueOf(Math.min(iFloatValue, Math.min((int) (a.this.d().getFirst().floatValue() * 0.5f), (int) (a.this.d().getSecond().floatValue() * 0.5f))));
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.b$a$i$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0158a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryGroupSize.values().length];
                    iArr[StoryGroupSize.Custom.ordinal()] = 1;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(StorylyConfig storylyConfig, g0 g0Var, b1 b1Var) {
                super(0);
                this.b = storylyConfig;
                this.c = g0Var;
                this.d = b1Var;
            }
        }

        public static final class l extends Lambda implements Function0<Pair<? extends Integer, ? extends Integer>> {
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ g0 c;
            public final /* synthetic */ b1 d;

            @Override // kotlin.jvm.functions.Function0
            public final Pair<? extends Integer, ? extends Integer> invoke() {
                int iA;
                int iA2;
                int i = C0159a.$EnumSwitchMapping$0[a.this.b().ordinal()];
                Float fValueOf = Float.valueOf(80.0f);
                if (i == 1) {
                    Integer iconHeight$storyly_release = this.b.getGroup().getIconHeight$storyly_release();
                    iA = iconHeight$storyly_release == null ? com.appsamurai.storyly.util.o.a(fValueOf) : iconHeight$storyly_release.intValue();
                    Integer iconWidth$storyly_release = this.b.getGroup().getIconWidth$storyly_release();
                    iA2 = iconWidth$storyly_release == null ? com.appsamurai.storyly.util.o.a(fValueOf) : iconWidth$storyly_release.intValue();
                } else if (i != 2) {
                    iA = com.appsamurai.storyly.util.o.a(fValueOf);
                    iA2 = com.appsamurai.storyly.util.o.a(fValueOf);
                } else {
                    int iA3 = com.appsamurai.storyly.util.o.a(Float.valueOf(60.0f));
                    iA2 = com.appsamurai.storyly.util.o.a(Float.valueOf(60.0f));
                    iA = iA3;
                }
                if (this.c != null) {
                    b1 b1Var = this.d;
                    Float f = b1Var == null ? null : b1Var.f38o;
                    float fA = f == null ? a.this.a(47.0f, 45.0f) : f.floatValue();
                    b1 b1Var2 = this.d;
                    Float f2 = b1Var2 != null ? b1Var2.p : null;
                    float fA2 = f2 == null ? a.this.a(47.0f, 45.0f) : f2.floatValue();
                    float f3 = this.c.b;
                    int i2 = (int) (fA2 * f3);
                    iA2 = (int) (fA * f3);
                    iA = i2;
                }
                return new Pair<>(Integer.valueOf(iA2), Integer.valueOf(iA));
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.b$a$l$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0159a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryGroupSize.values().length];
                    iArr[StoryGroupSize.Custom.ordinal()] = 1;
                    iArr[StoryGroupSize.Small.ordinal()] = 2;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(StorylyConfig storylyConfig, g0 g0Var, b1 b1Var) {
                super(0);
                this.b = storylyConfig;
                this.c = g0Var;
                this.d = b1Var;
            }
        }

        public static final class m extends Lambda implements Function0<Map<StoryGroupCustomIconType, ? extends com.appsamurai.storyly.storylylist.n>> {
            public final /* synthetic */ StorylyConfig b;

            @Override // kotlin.jvm.functions.Function0
            public final Map<StoryGroupCustomIconType, ? extends com.appsamurai.storyly.storylylist.n> invoke() {
                LinkedHashMap linkedHashMap;
                if (a.this.c() != com.appsamurai.storyly.storylylist.l.None) {
                    return MapsKt.emptyMap();
                }
                List<StoryGroupCustomIconSize> customIconSizeList$storyly_release = this.b.getGroup().getCustomIconSizeList$storyly_release();
                if (customIconSizeList$storyly_release == null) {
                    linkedHashMap = null;
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    a aVar = a.this;
                    for (StoryGroupCustomIconSize storyGroupCustomIconSize : customIconSizeList$storyly_release) {
                        int i = C0160a.$EnumSwitchMapping$0[aVar.a().ordinal()];
                        if (i == 1) {
                            linkedHashMap2.put(storyGroupCustomIconSize.getType(), new com.appsamurai.storyly.storylylist.n(storyGroupCustomIconSize.getSize(), aVar.d().getSecond().intValue()));
                        } else if (i == 2) {
                            linkedHashMap2.put(storyGroupCustomIconSize.getType(), new com.appsamurai.storyly.storylylist.n(aVar.d().getFirst().intValue(), storyGroupCustomIconSize.getSize()));
                        }
                    }
                    linkedHashMap = linkedHashMap2;
                }
                return linkedHashMap == null ? MapsKt.emptyMap() : linkedHashMap;
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.b$a$m$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0160a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryGroupListOrientation.values().length];
                    iArr[StoryGroupListOrientation.Horizontal.ordinal()] = 1;
                    iArr[StoryGroupListOrientation.Vertical.ordinal()] = 2;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(StorylyConfig storylyConfig) {
                super(0);
                this.b = storylyConfig;
            }
        }

        public static final class y extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA = C0162a.$EnumSwitchMapping$0[a.this.b().ordinal()] == 1 ? com.appsamurai.storyly.util.o.a(Float.valueOf(3.0f)) : com.appsamurai.storyly.util.o.a(Float.valueOf(6.0f));
                if (this.b != null) {
                    b1 b1Var = this.c;
                    Float f = b1Var == null ? null : b1Var.u;
                    iA = (int) ((f == null ? a.this.a(3.0f, 3.0f) : f.floatValue()) * this.b.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.b$a$y$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0162a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryGroupSize.values().length];
                    iArr[StoryGroupSize.Small.ordinal()] = 1;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public y(g0 g0Var, b1 b1Var) {
                super(0);
                this.b = g0Var;
                this.c = b1Var;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.b$a$b, reason: collision with other inner class name */
        public static final class C0156b extends Lambda implements Function0<Typeface> {
            public final /* synthetic */ StorylyConfig a;
            public final /* synthetic */ a b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Typeface invoke() {
                Typeface titleTypeface$storyly_release = this.a.getGroup().getTitleTypeface$storyly_release();
                if (titleTypeface$storyly_release == null) {
                    titleTypeface$storyly_release = Typeface.DEFAULT;
                }
                if (this.b.c() == com.appsamurai.storyly.storylylist.l.None) {
                    return titleTypeface$storyly_release;
                }
                b1 b1Var = this.c;
                Typeface typeface = b1Var == null ? null : b1Var.U;
                return typeface == null ? Typeface.DEFAULT : typeface;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0156b(StorylyConfig storylyConfig, a aVar, b1 b1Var) {
                super(0);
                this.a = storylyConfig;
                this.b = aVar;
                this.c = b1Var;
            }
        }

        public static final class d extends Lambda implements Function0<com.appsamurai.storyly.data.t> {
            public final /* synthetic */ b1 b;

            @Override // kotlin.jvm.functions.Function0
            public final com.appsamurai.storyly.data.t invoke() {
                com.appsamurai.storyly.data.t tVar = com.appsamurai.storyly.data.t.BottomCenter;
                if (a.this.c() == com.appsamurai.storyly.storylylist.l.None) {
                    return tVar;
                }
                b1 b1Var = this.b;
                com.appsamurai.storyly.data.t tVar2 = b1Var == null ? null : b1Var.M;
                return tVar2 == null ? tVar : tVar2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(b1 b1Var) {
                super(0);
                this.b = b1Var;
            }
        }

        public static final class j extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA = (int) (com.appsamurai.storyly.util.o.a(Float.valueOf(2.0f)) + (((Number) a.this.j.getValue()).intValue() * 0.5f));
                if (this.b != null) {
                    b1 b1Var = this.c;
                    Float f = b1Var == null ? null : b1Var.t;
                    iA = (int) (((f == null ? a.this.a(1.5f, 1.0f) : f.floatValue()) * this.b.b) + (((Number) a.this.j.getValue()).intValue() * 0.5f));
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(g0 g0Var, b1 b1Var) {
                super(0);
                this.b = g0Var;
                this.c = b1Var;
            }
        }

        public static final class k extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 a;
            public final /* synthetic */ b1 b;
            public final /* synthetic */ a c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA = com.appsamurai.storyly.util.o.a(Float.valueOf(3.0f));
                if (this.a != null) {
                    b1 b1Var = this.b;
                    Float f = b1Var == null ? null : b1Var.s;
                    iA = (int) ((f == null ? this.c.a(1.5f, 1.5f) : f.floatValue()) * this.a.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(g0 g0Var, b1 b1Var, a aVar) {
                super(0);
                this.a = g0Var;
                this.b = b1Var;
                this.c = aVar;
            }
        }

        public static final class o extends Lambda implements Function0<Integer> {
            public final /* synthetic */ b1 b;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA;
                if (a.this.c() != com.appsamurai.storyly.storylylist.l.None) {
                    b1 b1Var = this.b;
                    Integer num = b1Var == null ? null : b1Var.H;
                    iA = num == null ? a.this.a(com.appsamurai.storyly.storylylist.k.h, com.appsamurai.storyly.storylylist.k.j) : num.intValue();
                } else {
                    iA = -1;
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(b1 b1Var) {
                super(0);
                this.b = b1Var;
            }
        }

        public static final class p extends Lambda implements Function0<com.appsamurai.storyly.data.s> {
            public final /* synthetic */ b1 b;

            @Override // kotlin.jvm.functions.Function0
            public final com.appsamurai.storyly.data.s invoke() {
                com.appsamurai.storyly.data.s sVar = com.appsamurai.storyly.data.s.Star;
                if (a.this.c() == com.appsamurai.storyly.storylylist.l.None) {
                    return sVar;
                }
                b1 b1Var = this.b;
                com.appsamurai.storyly.data.s sVar2 = b1Var == null ? null : b1Var.F;
                return sVar2 == null ? sVar : sVar2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(b1 b1Var) {
                super(0);
                this.b = b1Var;
            }
        }

        public static final class s extends Lambda implements Function0<com.appsamurai.storyly.data.t> {
            public final /* synthetic */ b1 b;

            @Override // kotlin.jvm.functions.Function0
            public final com.appsamurai.storyly.data.t invoke() {
                com.appsamurai.storyly.data.t tVar = com.appsamurai.storyly.data.t.BottomRight;
                if (a.this.c() == com.appsamurai.storyly.storylylist.l.None) {
                    return tVar;
                }
                b1 b1Var = this.b;
                com.appsamurai.storyly.data.t tVar2 = b1Var == null ? null : b1Var.K;
                return tVar2 == null ? tVar : tVar2;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public s(b1 b1Var) {
                super(0);
                this.b = b1Var;
            }
        }

        public static final class u extends Lambda implements Function0<Integer> {
            public final /* synthetic */ g0 b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA = com.appsamurai.storyly.util.o.a(Float.valueOf(a.this.b() == StoryGroupSize.Small ? 18.0f : 21.0f));
                if (this.b != null) {
                    b1 b1Var = this.c;
                    Float f = b1Var == null ? null : b1Var.I;
                    iA = (int) ((f == null ? a.this.a(11.0f, 12.0f) : f.floatValue()) * this.b.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public u(g0 g0Var, b1 b1Var) {
                super(0);
                this.b = g0Var;
                this.c = b1Var;
            }
        }

        public static final class x extends Lambda implements Function0<String> {
            public final /* synthetic */ StorylyConfig a;

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return this.a.getGroup().getIconThematicImageLabel$storyly_release();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public x(StorylyConfig storylyConfig) {
                super(0);
                this.a = storylyConfig;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && Intrinsics.areEqual(this.d, bVar.d) && this.e == bVar.e && this.f == bVar.f && this.g == bVar.g && this.h == bVar.h && this.i == bVar.i && Intrinsics.areEqual(this.j, bVar.j) && this.k == bVar.k && this.l == bVar.l && Intrinsics.areEqual(this.m, bVar.m) && Intrinsics.areEqual(this.n, bVar.n) && this.f61o == bVar.f61o && this.p == bVar.p && this.q == bVar.q && this.r == bVar.r && this.s == bVar.s && Intrinsics.areEqual(this.t, bVar.t) && this.u == bVar.u && this.v == bVar.v && this.w == bVar.w && Intrinsics.areEqual((Object) Float.valueOf(this.f62x), (Object) Float.valueOf(bVar.f62x)) && Intrinsics.areEqual(this.y, bVar.y) && this.z == bVar.z && Intrinsics.areEqual(this.A, bVar.A) && Intrinsics.areEqual(this.B, bVar.B);
    }

    public final int c() {
        return this.f;
    }

    public final int b() {
        return this.g;
    }

    public final int a() {
        return this.e;
    }
}
