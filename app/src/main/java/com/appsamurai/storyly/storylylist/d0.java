package com.appsamurai.storyly.storylylist;

import android.graphics.Typeface;
import com.appsamurai.storyly.StoryGroupSize;
import com.appsamurai.storyly.config.StorylyConfig;
import com.appsamurai.storyly.data.b1;
import com.google.android.material.badge.BadgeDrawable;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class d0 {
    public final Typeface a;
    public final boolean b;
    public final int c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;

    public d0(Typeface typeface, boolean z, int i, float f, float f2, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(typeface, "");
        this.a = typeface;
        this.b = z;
        this.c = i;
        this.d = f;
        this.e = f2;
        this.f = i2;
        this.g = i3;
        this.h = i4;
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends m {
        public final Lazy g;
        public final Lazy h;
        public final Lazy i;
        public final Lazy j;
        public final Lazy k;
        public final Lazy l;
        public final Lazy m;
        public final Lazy n;

        public static final class d extends Lambda implements Function0<Float> {
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(((Number) a.this.j.getValue()).floatValue() * 1.25f);
            }

            public d() {
                super(0);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(StorylyConfig storylyConfig, b1 b1Var, g0 g0Var) {
            super(storylyConfig, b1Var, g0Var);
            Intrinsics.checkNotNullParameter(storylyConfig, "");
            this.g = LazyKt.lazy(new b(storylyConfig, this, b1Var));
            this.h = LazyKt.lazy(new h(storylyConfig, this, b1Var));
            this.i = LazyKt.lazy(new C0164a(b1Var));
            this.j = LazyKt.lazy(new g(storylyConfig, g0Var, b1Var, this));
            this.k = LazyKt.lazy(new c(storylyConfig, this, b1Var));
            this.l = LazyKt.lazy(new f(storylyConfig, this));
            this.m = LazyKt.lazy(new e(storylyConfig, this));
            this.n = LazyKt.lazy(new d());
        }

        public static final int a(a aVar) {
            return ((Number) aVar.k.getValue()).intValue();
        }

        /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.d0$a$a, reason: collision with other inner class name */
        public static final class C0164a extends Lambda implements Function0<Integer> {
            public final /* synthetic */ b1 b;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                int i = 49;
                if (a.this.c() != l.None) {
                    b1 b1Var = this.b;
                    com.appsamurai.storyly.data.w wVar = b1Var == null ? null : b1Var.z;
                    int i2 = wVar == null ? -1 : C0165a.$EnumSwitchMapping$0[wVar.ordinal()];
                    if (i2 != -1) {
                        if (i2 == 1) {
                            i = BadgeDrawable.TOP_START;
                        } else if (i2 != 2) {
                            if (i2 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i = BadgeDrawable.TOP_END;
                        }
                    }
                }
                return Integer.valueOf(i);
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.d0$a$a$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0165a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[com.appsamurai.storyly.data.w.values().length];
                    com.appsamurai.storyly.data.w wVar = com.appsamurai.storyly.data.w.Start;
                    iArr[0] = 1;
                    com.appsamurai.storyly.data.w wVar2 = com.appsamurai.storyly.data.w.Center;
                    iArr[1] = 2;
                    com.appsamurai.storyly.data.w wVar3 = com.appsamurai.storyly.data.w.End;
                    iArr[2] = 3;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0164a(b1 b1Var) {
                super(0);
                this.b = b1Var;
            }
        }

        public static final class g extends Lambda implements Function0<Float> {
            public final /* synthetic */ StorylyConfig a;
            public final /* synthetic */ g0 b;
            public final /* synthetic */ b1 c;
            public final /* synthetic */ a d;

            /* JADX WARN: Removed duplicated region for block: B:8:0x0032  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final java.lang.Float invoke() {
                /*
                    r4 = this;
                    com.appsamurai.storyly.config.StorylyConfig r0 = r4.a
                    com.appsamurai.storyly.config.styling.group.StorylyStoryGroupStyling r0 = r0.getGroup()
                    kotlin.Pair r0 = r0.getTitleTextSize$storyly_release()
                    r1 = 0
                    if (r0 == 0) goto L32
                    java.lang.Object r2 = r0.component1()
                    java.lang.Number r2 = (java.lang.Number) r2
                    int r2 = r2.intValue()
                    java.lang.Object r0 = r0.component2()
                    java.lang.Integer r0 = (java.lang.Integer) r0
                    if (r0 != 0) goto L20
                    goto L32
                L20:
                    int r0 = r0.intValue()
                    float r0 = (float) r0
                    android.util.DisplayMetrics r3 = com.appsamurai.storyly.util.o.a()
                    float r0 = android.util.TypedValue.applyDimension(r2, r0, r3)
                    java.lang.Float r0 = java.lang.Float.valueOf(r0)
                    goto L33
                L32:
                    r0 = r1
                L33:
                    if (r0 != 0) goto L63
                    com.appsamurai.storyly.config.StorylyConfig r0 = r4.a
                    com.appsamurai.storyly.config.styling.group.StorylyStoryGroupStyling r0 = r0.getGroup()
                    com.appsamurai.storyly.StoryGroupSize r0 = r0.getSize$storyly_release()
                    if (r0 == 0) goto L57
                    int[] r2 = com.appsamurai.storyly.storylylist.d0.a.g.C0166a.$EnumSwitchMapping$0
                    int r0 = r0.ordinal()
                    r0 = r2[r0]
                    r2 = 1
                    if (r0 != r2) goto L57
                    r0 = 1093664768(0x41300000, float:11.0)
                    java.lang.Float r0 = java.lang.Float.valueOf(r0)
                    int r0 = com.appsamurai.storyly.util.o.a(r0)
                    goto L61
                L57:
                    r0 = 1094713344(0x41400000, float:12.0)
                    java.lang.Float r0 = java.lang.Float.valueOf(r0)
                    int r0 = com.appsamurai.storyly.util.o.a(r0)
                L61:
                    float r0 = (float) r0
                    goto L67
                L63:
                    float r0 = r0.floatValue()
                L67:
                    com.appsamurai.storyly.storylylist.g0 r2 = r4.b
                    if (r2 == 0) goto L86
                    com.appsamurai.storyly.data.b1 r0 = r4.c
                    com.appsamurai.storyly.storylylist.d0$a r3 = r4.d
                    if (r0 != 0) goto L72
                    goto L74
                L72:
                    java.lang.Float r1 = r0.f39x
                L74:
                    if (r1 != 0) goto L7f
                    r0 = 1088421888(0x40e00000, float:7.0)
                    r1 = 1091567616(0x41100000, float:9.0)
                    float r0 = r3.a(r0, r1)
                    goto L83
                L7f:
                    float r0 = r1.floatValue()
                L83:
                    float r1 = r2.b
                    float r0 = r0 * r1
                L86:
                    java.lang.Float r0 = java.lang.Float.valueOf(r0)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylylist.d0.a.g.invoke():java.lang.Object");
            }

            /* JADX INFO: renamed from: com.appsamurai.storyly.storylylist.d0$a$g$a, reason: collision with other inner class name */
            public final /* synthetic */ class C0166a {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[StoryGroupSize.values().length];
                    iArr[StoryGroupSize.Small.ordinal()] = 1;
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(StorylyConfig storylyConfig, g0 g0Var, b1 b1Var, a aVar) {
                super(0);
                this.a = storylyConfig;
                this.b = g0Var;
                this.c = b1Var;
                this.d = aVar;
            }
        }

        public static final class b extends Lambda implements Function0<Typeface> {
            public final /* synthetic */ StorylyConfig a;
            public final /* synthetic */ a b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Typeface invoke() {
                Typeface titleTypeface$storyly_release = this.a.getGroup().getTitleTypeface$storyly_release();
                if (titleTypeface$storyly_release == null) {
                    titleTypeface$storyly_release = Typeface.DEFAULT;
                }
                if (this.b.c() == l.None) {
                    return titleTypeface$storyly_release;
                }
                b1 b1Var = this.c;
                Typeface typeface = b1Var == null ? null : b1Var.U;
                return typeface == null ? Typeface.DEFAULT : typeface;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(StorylyConfig storylyConfig, a aVar, b1 b1Var) {
                super(0);
                this.a = storylyConfig;
                this.b = aVar;
                this.c = b1Var;
            }
        }

        public static final class c extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig a;
            public final /* synthetic */ a b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Integer titleLineCount$storyly_release = this.a.getGroup().getTitleLineCount$storyly_release();
                int iIntValue = titleLineCount$storyly_release == null ? 2 : titleLineCount$storyly_release.intValue();
                if (this.b.c() != l.None) {
                    b1 b1Var = this.c;
                    Integer num = b1Var == null ? null : b1Var.y;
                    iIntValue = num == null ? this.b.a(2, 1) : num.intValue();
                }
                return Integer.valueOf(iIntValue);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(StorylyConfig storylyConfig, a aVar, b1 b1Var) {
                super(0);
                this.a = storylyConfig;
                this.b = aVar;
                this.c = b1Var;
            }
        }

        public static final class e extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig a;
            public final /* synthetic */ a b;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Integer titleMaxLineCount$storyly_release = this.a.getGroup().getTitleMaxLineCount$storyly_release();
                int iA = titleMaxLineCount$storyly_release == null ? a.a(this.b) : titleMaxLineCount$storyly_release.intValue();
                if (this.b.c() != l.None) {
                    iA = a.a(this.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = storylyConfig;
                this.b = aVar;
            }
        }

        public static final class f extends Lambda implements Function0<Integer> {
            public final /* synthetic */ StorylyConfig a;
            public final /* synthetic */ a b;

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                Integer titleMinLineCount$storyly_release = this.a.getGroup().getTitleMinLineCount$storyly_release();
                int iA = titleMinLineCount$storyly_release == null ? a.a(this.b) : titleMinLineCount$storyly_release.intValue();
                if (this.b.c() != l.None) {
                    iA = a.a(this.b);
                }
                return Integer.valueOf(iA);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(StorylyConfig storylyConfig, a aVar) {
                super(0);
                this.a = storylyConfig;
                this.b = aVar;
            }
        }

        public static final class h extends Lambda implements Function0<Boolean> {
            public final /* synthetic */ StorylyConfig a;
            public final /* synthetic */ a b;
            public final /* synthetic */ b1 c;

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                Boolean bool;
                Boolean boolIsTitleVisible$storyly_release = this.a.getGroup().isTitleVisible$storyly_release();
                boolean zBooleanValue = true;
                boolean zBooleanValue2 = boolIsTitleVisible$storyly_release == null ? true : boolIsTitleVisible$storyly_release.booleanValue();
                if (this.b.c() != l.None) {
                    b1 b1Var = this.c;
                    if (b1Var != null && (bool = b1Var.v) != null) {
                        zBooleanValue = bool.booleanValue();
                    }
                } else {
                    zBooleanValue = zBooleanValue2;
                }
                return Boolean.valueOf(zBooleanValue);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(StorylyConfig storylyConfig, a aVar, b1 b1Var) {
                super(0);
                this.a = storylyConfig;
                this.b = aVar;
                this.c = b1Var;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextSetting(font=");
        sb.append(this.a);
        sb.append(", isVisible=");
        sb.append(this.b);
        sb.append(", alignment=");
        sb.append(this.c);
        sb.append(", size=");
        sb.append(this.d);
        sb.append(", lineHeight=");
        sb.append(this.e);
        sb.append(", lineCount=");
        sb.append(this.f);
        sb.append(", minLineCount=");
        sb.append(this.g);
        sb.append(", maxLineCount=");
        sb.append(this.h);
        sb.append(')');
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return (((((((((((((iHashCode * 31) + r1) * 31) + this.c) * 31) + Float.floatToIntBits(this.d)) * 31) + Float.floatToIntBits(this.e)) * 31) + this.f) * 31) + this.g) * 31) + this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.areEqual(this.a, d0Var.a) && this.b == d0Var.b && this.c == d0Var.c && Intrinsics.areEqual((Object) Float.valueOf(this.d), (Object) Float.valueOf(d0Var.d)) && Intrinsics.areEqual((Object) Float.valueOf(this.e), (Object) Float.valueOf(d0Var.e)) && this.f == d0Var.f && this.g == d0Var.g && this.h == d0Var.h;
    }
}
