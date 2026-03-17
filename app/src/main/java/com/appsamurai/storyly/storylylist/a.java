package com.appsamurai.storyly.storylylist;

import com.appsamurai.storyly.StoryGroupListOrientation;
import com.appsamurai.storyly.StoryGroupSize;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.b1;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public final StoryGroupListOrientation a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public a(StoryGroupListOrientation storyGroupListOrientation, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Intrinsics.checkNotNullParameter(storyGroupListOrientation, "");
        this.a = storyGroupListOrientation;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
        this.g = i6;
        this.h = i7;
        this.i = i8;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BarSetting(orientation=");
        sb.append(this.a);
        sb.append(", sections=");
        sb.append(this.b);
        sb.append(", horizontalItemPadding=");
        sb.append(this.c);
        sb.append(", verticalItemPadding=");
        sb.append(this.d);
        sb.append(", backgroundColor=");
        sb.append(this.e);
        sb.append(", marginTop=");
        sb.append(this.f);
        sb.append(", marginBottom=");
        sb.append(this.g);
        sb.append(", marginStart=");
        sb.append(this.h);
        sb.append(", marginEnd=");
        sb.append(this.i);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        return (((((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i;
    }

    public final int f() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c && this.d == aVar.d && this.e == aVar.e && this.f == aVar.f && this.g == aVar.g && this.h == aVar.h && this.i == aVar.i;
    }

    public final StoryGroupListOrientation e() {
        return this.a;
    }

    /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a, reason: collision with other inner class name */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class C0151a extends m {
        public final Lazy g;
        public final Lazy h;
        public final Lazy i;
        public final Lazy j;
        public final Lazy k;
        public final Lazy l;
        public final Lazy m;
        public final Lazy n;

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$a, reason: collision with other inner class name */
        public static final class C0152a extends Lambda implements Function0<Integer> {
            public final /* synthetic */ b1 a;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Integer num;
                b1 b1Var = this.a;
                return Integer.valueOf((b1Var == null || (num = b1Var.i) == null) ? 0 : num.intValue());
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0152a(b1 b1Var) {
                super(0);
                this.a = b1Var;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0151a(StorylyConfig storylyConfig, b1 b1Var, g0 g0Var) {
            super(storylyConfig, b1Var, g0Var);
            Intrinsics.checkNotNullParameter(storylyConfig, "");
            this.g = LazyKt.lazy(new g(storylyConfig, this, b1Var));
            this.h = LazyKt.lazy(new b(storylyConfig, b1Var, g0Var));
            this.i = LazyKt.lazy(new h(storylyConfig, b1Var, g0Var));
            this.j = LazyKt.lazy(new C0152a(b1Var));
            this.k = LazyKt.lazy(new f(storylyConfig, g0Var, b1Var));
            this.l = LazyKt.lazy(new c(storylyConfig, g0Var, b1Var));
            this.m = LazyKt.lazy(new e(storylyConfig, g0Var, b1Var));
            this.n = LazyKt.lazy(new d(storylyConfig, g0Var, b1Var));
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$b */
        public static final class b extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ b1 c;
            public final /* synthetic */ g0 d;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA;
                if (C0153a.$EnumSwitchMapping$0[C0151a.this.b().ordinal()] == 1) {
                    Integer horizontalPaddingBetweenItems$storyly_release = this.b.getBar().getHorizontalPaddingBetweenItems$storyly_release();
                    iA = horizontalPaddingBetweenItems$storyly_release == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(15.0f)) : horizontalPaddingBetweenItems$storyly_release.intValue();
                } else {
                    Integer horizontalPaddingBetweenItems$storyly_release2 = this.b.getBar().getHorizontalPaddingBetweenItems$storyly_release();
                    iA = horizontalPaddingBetweenItems$storyly_release2 == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(10.0f)) : horizontalPaddingBetweenItems$storyly_release2.intValue();
                }
                b1 b1Var = this.c;
                Float f = b1Var == null ? null : b1Var.g;
                float fA = f == null ? C0151a.this.a(6.0f, 13.0f) : f.floatValue();
                g0 g0Var = this.d;
                if (g0Var != null) {
                    iA = (int) (fA * g0Var.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$b$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0153a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryGroupSize.values().length];
                    iArr[StoryGroupSize.Small.ordinal()] = 1;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(StorylyConfig storylyConfig, b1 b1Var, g0 g0Var) {
                super(0);
                this.b = storylyConfig;
                this.c = b1Var;
                this.d = g0Var;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$h */
        public static final class h extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ b1 c;
            public final /* synthetic */ g0 d;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA;
                if (C0154a.$EnumSwitchMapping$0[C0151a.this.b().ordinal()] == 1) {
                    Integer verticalPaddingBetweenItems$storyly_release = this.b.getBar().getVerticalPaddingBetweenItems$storyly_release();
                    iA = verticalPaddingBetweenItems$storyly_release == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(15.0f)) : verticalPaddingBetweenItems$storyly_release.intValue();
                } else {
                    Integer verticalPaddingBetweenItems$storyly_release2 = this.b.getBar().getVerticalPaddingBetweenItems$storyly_release();
                    iA = verticalPaddingBetweenItems$storyly_release2 == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(10.0f)) : verticalPaddingBetweenItems$storyly_release2.intValue();
                }
                b1 b1Var = this.c;
                Float f = b1Var == null ? null : b1Var.h;
                float fA = f == null ? C0151a.this.a(6.0f, 13.0f) : f.floatValue();
                g0 g0Var = this.d;
                if (g0Var != null) {
                    iA = (int) (fA * g0Var.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$h$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0154a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryGroupSize.values().length];
                    iArr[StoryGroupSize.Small.ordinal()] = 1;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(StorylyConfig storylyConfig, b1 b1Var, g0 g0Var) {
                super(0);
                this.b = storylyConfig;
                this.c = b1Var;
                this.d = g0Var;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$c */
        public static final class c extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ g0 c;
            public final /* synthetic */ b1 d;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA;
                if (C0151a.this.a() == StoryGroupListOrientation.Vertical) {
                    Integer verticalEdgePadding$storyly_release = this.b.getBar().getVerticalEdgePadding$storyly_release();
                    iA = verticalEdgePadding$storyly_release == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(8.0f)) : verticalEdgePadding$storyly_release.intValue();
                } else {
                    iA = 0;
                }
                g0 g0Var = this.c;
                if (g0Var != null) {
                    b1 b1Var = this.d;
                    C0151a c0151a = C0151a.this;
                    Float f = b1Var == null ? null : b1Var.k;
                    iA = (int) ((f == null ? c0151a.a(5.0f, 12.0f) : f.floatValue()) * g0Var.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(StorylyConfig storylyConfig, g0 g0Var, b1 b1Var) {
                super(0);
                this.b = storylyConfig;
                this.c = g0Var;
                this.d = b1Var;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$d */
        public static final class d extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ g0 c;
            public final /* synthetic */ b1 d;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA;
                if (C0151a.this.a() == StoryGroupListOrientation.Horizontal) {
                    Integer horizontalEdgePadding$storyly_release = this.b.getBar().getHorizontalEdgePadding$storyly_release();
                    iA = horizontalEdgePadding$storyly_release == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(8.0f)) : horizontalEdgePadding$storyly_release.intValue();
                } else {
                    iA = 0;
                }
                g0 g0Var = this.c;
                if (g0Var != null) {
                    b1 b1Var = this.d;
                    C0151a c0151a = C0151a.this;
                    Float f = b1Var == null ? null : b1Var.m;
                    iA = (int) ((f == null ? c0151a.a(10.0f, 12.0f) : f.floatValue()) * g0Var.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(StorylyConfig storylyConfig, g0 g0Var, b1 b1Var) {
                super(0);
                this.b = storylyConfig;
                this.c = g0Var;
                this.d = b1Var;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$e */
        public static final class e extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ g0 c;
            public final /* synthetic */ b1 d;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA;
                if (C0151a.this.a() == StoryGroupListOrientation.Horizontal) {
                    Integer horizontalEdgePadding$storyly_release = this.b.getBar().getHorizontalEdgePadding$storyly_release();
                    iA = horizontalEdgePadding$storyly_release == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(8.0f)) : horizontalEdgePadding$storyly_release.intValue();
                } else {
                    iA = 0;
                }
                g0 g0Var = this.c;
                if (g0Var != null) {
                    b1 b1Var = this.d;
                    C0151a c0151a = C0151a.this;
                    Float f = b1Var == null ? null : b1Var.l;
                    iA = (int) ((f == null ? c0151a.a(10.0f, 12.0f) : f.floatValue()) * g0Var.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(StorylyConfig storylyConfig, g0 g0Var, b1 b1Var) {
                super(0);
                this.b = storylyConfig;
                this.c = g0Var;
                this.d = b1Var;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$f */
        public static final class f extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig b;
            public final /* synthetic */ g0 c;
            public final /* synthetic */ b1 d;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int iA;
                if (C0151a.this.a() == StoryGroupListOrientation.Vertical) {
                    Integer verticalEdgePadding$storyly_release = this.b.getBar().getVerticalEdgePadding$storyly_release();
                    iA = verticalEdgePadding$storyly_release == null ? com.appsamurai.storyly.util.o.a(Float.valueOf(8.0f)) : verticalEdgePadding$storyly_release.intValue();
                } else {
                    iA = 0;
                }
                g0 g0Var = this.c;
                if (g0Var != null) {
                    b1 b1Var = this.d;
                    C0151a c0151a = C0151a.this;
                    Float f = b1Var == null ? null : b1Var.j;
                    iA = (int) ((f == null ? c0151a.a(5.0f, 12.0f) : f.floatValue()) * g0Var.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(StorylyConfig storylyConfig, g0 g0Var, b1 b1Var) {
                super(0);
                this.b = storylyConfig;
                this.c = g0Var;
                this.d = b1Var;
            }
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.a$a$g */
        public static final class g extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig a;
            public final /* synthetic */ C0151a b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Integer num;
                Integer section$storyly_release = this.a.getBar().getSection$storyly_release();
                int iIntValue = 1;
                int iIntValue2 = section$storyly_release == null ? 1 : section$storyly_release.intValue();
                if (this.b.c() != l.None) {
                    b1 b1Var = this.c;
                    if (b1Var != null && (num = b1Var.e) != null) {
                        iIntValue = num.intValue();
                    }
                } else {
                    iIntValue = iIntValue2;
                }
                return Integer.valueOf(iIntValue);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(StorylyConfig storylyConfig, C0151a c0151a, b1 b1Var) {
                super(0);
                this.a = storylyConfig;
                this.b = c0151a;
                this.c = b1Var;
            }
        }
    }

    public final int d() {
        return this.f;
    }

    public final int c() {
        return this.h;
    }

    public final int b() {
        return this.i;
    }

    public final int a() {
        return this.g;
    }
}
