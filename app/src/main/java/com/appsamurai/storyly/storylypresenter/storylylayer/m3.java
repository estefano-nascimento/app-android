package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.util.ui.STRCardView;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class m3 extends b3 {
    public final List<Integer> A;
    public final List<Integer> B;
    public int C;
    public int D;
    public int E;
    public int F;
    public final Lazy G;
    public final STRConfig h;
    public final com.appsamurai.storyly.localization.a i;
    public final Lazy j;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> k;
    public com.appsamurai.storyly.data.z0 l;
    public final List<Float> m;
    public final List<Float> n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final List<Float> f91o;
    public final List<Float> p;
    public final List<Float> q;
    public final List<Float> r;
    public final int s;
    public List<RelativeLayout> t;
    public List<View> u;
    public List<View> v;
    public List<ImageView> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public List<TextView> f92x;
    public TextView y;
    public final List<Integer> z;

    public enum a {
        ALL,
        NONE,
        TOP,
        BOTTOM
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(Context context, STRConfig sTRConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.h = sTRConfig;
        this.i = aVar;
        this.j = LazyKt.lazy(new c(context));
        this.m = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(11.0f), Float.valueOf(15.0f), Float.valueOf(19.0f)});
        this.n = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(9.0f), Float.valueOf(12.0f), Float.valueOf(16.0f)});
        this.f91o = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(1.2f), Float.valueOf(1.8f), Float.valueOf(2.4f)});
        Float fValueOf = Float.valueOf(2.5f);
        this.p = CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf});
        this.q = CollectionsKt.listOf((Object[]) new Float[]{fValueOf, Float.valueOf(3.5f), Float.valueOf(4.5f)});
        this.r = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(3.3f), Float.valueOf(4.4f), Float.valueOf(5.5f)});
        this.s = com.appsamurai.storyly.util.o.a((Number) 2);
        this.t = new ArrayList();
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.w = new ArrayList();
        this.f92x = new ArrayList();
        this.y = new TextView(context);
        this.z = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.st_quiz_light_a), Integer.valueOf(R.drawable.st_quiz_light_b), Integer.valueOf(R.drawable.st_quiz_light_c), Integer.valueOf(R.drawable.st_quiz_light_d)});
        this.A = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.drawable.st_quiz_dark_a), Integer.valueOf(R.drawable.st_quiz_dark_b), Integer.valueOf(R.drawable.st_quiz_dark_c), Integer.valueOf(R.drawable.st_quiz_dark_d)});
        this.B = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.string.st_desc_option_a), Integer.valueOf(R.string.st_desc_option_b), Integer.valueOf(R.string.st_desc_option_c), Integer.valueOf(R.string.st_desc_option_d)});
        this.G = LazyKt.lazy(new d(context));
        setImportantForAccessibility(2);
    }

    private final SharedPreferences getQuizSharedPreferences() {
        return (SharedPreferences) this.j.getValue();
    }

    private final LinearLayout getQuizView() {
        return (LinearLayout) this.G.getValue();
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.z0 z0Var = null;
        com.appsamurai.storyly.data.z0 z0Var2 = p0Var instanceof com.appsamurai.storyly.data.z0 ? (com.appsamurai.storyly.data.z0) p0Var : null;
        if (z0Var2 == null) {
            return;
        }
        this.l = z0Var2;
        setStorylyLayerItem$storyly_release(q0Var);
        TextView textView = this.y;
        com.appsamurai.storyly.data.z0 z0Var3 = this.l;
        if (z0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            z0Var = z0Var3;
        }
        textView.setText(z0Var.c);
        setRotation(q0Var.h);
        getOnLayerLoad$storyly_release().invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View$OnClickListener, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v30 */
    public final void b(Integer num, boolean z) {
        int i;
        Unit unit;
        com.appsamurai.storyly.data.z0 z0Var = this.l;
        ?? r5 = 0;
        if (z0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var = null;
        }
        Integer num2 = z0Var.f;
        if (num2 == null) {
            unit = null;
        } else {
            int iIntValue = num2.intValue();
            com.appsamurai.storyly.data.z0 z0Var2 = this.l;
            if (z0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var2 = null;
            }
            if (z0Var2.a()) {
                a(num, iIntValue, z);
            } else if (num != null) {
                int i2 = 0;
                for (Object obj : this.t) {
                    if (i2 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    RelativeLayout relativeLayout = (RelativeLayout) obj;
                    relativeLayout.setOnClickListener(r5);
                    String strA = this.i.a(this.B.get(i2).intValue(), (2 & 2) != 0 ? new Object[0] : null);
                    relativeLayout.setImportantForAccessibility(1);
                    com.appsamurai.storyly.localization.a aVar = this.i;
                    int i3 = i2 == iIntValue ? R.string.st_desc_quiz_after_sngl_true : R.string.st_desc_quiz_after_sngl_false;
                    Object[] objArr = new Object[2];
                    objArr[0] = strA;
                    com.appsamurai.storyly.data.z0 z0Var3 = this.l;
                    if (z0Var3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        z0Var3 = null;
                    }
                    objArr[1] = z0Var3.d.get(i2);
                    relativeLayout.setContentDescription(aVar.a(i3, objArr));
                    if (i2 != num.intValue()) {
                        relativeLayout.setAlpha(0.5f);
                        if (i2 == iIntValue) {
                            TextView textView = this.f92x.get(i2);
                            com.appsamurai.storyly.data.z0 z0Var4 = this.l;
                            if (z0Var4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                z0Var4 = null;
                            }
                            textView.setTextColor(z0Var4.e().a);
                            long j = z ? 400L : 0L;
                            com.appsamurai.storyly.data.z0 z0Var5 = this.l;
                            if (z0Var5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                z0Var5 = null;
                            }
                            a(relativeLayout, j, z0Var5.g().a);
                            this.w.get(i2).setImageResource(R.drawable.st_quiz_right_answer);
                        } else {
                            this.w.get(i2).setImageResource(R.drawable.st_quiz_wrong_answer);
                        }
                    } else {
                        if (i2 == iIntValue) {
                            TextView textView2 = this.f92x.get(i2);
                            com.appsamurai.storyly.data.z0 z0Var6 = this.l;
                            if (z0Var6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                z0Var6 = null;
                            }
                            textView2.setTextColor(z0Var6.e().a);
                            long j2 = z ? 400L : 0L;
                            com.appsamurai.storyly.data.z0 z0Var7 = this.l;
                            if (z0Var7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                z0Var7 = null;
                            }
                            a(relativeLayout, j2, z0Var7.g().a);
                            this.w.get(i2).setImageResource(R.drawable.st_quiz_right_answer);
                        } else {
                            TextView textView3 = this.f92x.get(i2);
                            com.appsamurai.storyly.data.z0 z0Var8 = this.l;
                            if (z0Var8 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                z0Var8 = null;
                            }
                            textView3.setTextColor(z0Var8.e().a);
                            long j3 = z ? 400L : 0L;
                            com.appsamurai.storyly.data.z0 z0Var9 = this.l;
                            if (z0Var9 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                z0Var9 = null;
                            }
                            a(relativeLayout, j3, z0Var9.h().a);
                            this.w.get(i2).setImageResource(R.drawable.st_quiz_wrong_answer);
                        }
                        View view = this.u.get(i2);
                        GradientDrawable gradientDrawable = (GradientDrawable) a(a.ALL, this.F / 2.0f, 0);
                        int i4 = this.s;
                        if (i2 == iIntValue) {
                            com.appsamurai.storyly.data.z0 z0Var10 = this.l;
                            if (z0Var10 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                z0Var10 = null;
                            }
                            i = z0Var10.g().a;
                        } else {
                            com.appsamurai.storyly.data.z0 z0Var11 = this.l;
                            if (z0Var11 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("");
                                z0Var11 = null;
                            }
                            i = z0Var11.h().a;
                        }
                        gradientDrawable.setStroke(i4, i);
                        Unit unit2 = Unit.INSTANCE;
                        view.setBackground(gradientDrawable);
                    }
                    if (z && i2 == num.intValue()) {
                        com.appsamurai.storyly.util.ui.n.a(relativeLayout);
                    }
                    i2++;
                    r5 = 0;
                }
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            com.appsamurai.storyly.data.z0 z0Var12 = this.l;
            if (z0Var12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var12 = null;
            }
            if (z0Var12.a()) {
                a(num, z);
                return;
            }
            if (num == null) {
                com.appsamurai.storyly.data.z0 z0Var13 = this.l;
                if (z0Var13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    z0Var13 = null;
                }
                if (!z0Var13.f59x) {
                    return;
                }
            }
            int i5 = 0;
            for (Object obj2 : this.t) {
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                RelativeLayout relativeLayout2 = (RelativeLayout) obj2;
                relativeLayout2.setOnClickListener(null);
                String strA2 = this.i.a(this.B.get(i5).intValue(), (2 & 2) != 0 ? new Object[0] : null);
                relativeLayout2.setImportantForAccessibility(1);
                com.appsamurai.storyly.localization.a aVar2 = this.i;
                int i6 = R.string.st_desc_quiz_after_poll;
                Object[] objArr2 = new Object[3];
                objArr2[0] = strA2;
                com.appsamurai.storyly.data.z0 z0Var14 = this.l;
                if (z0Var14 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    z0Var14 = null;
                }
                objArr2[1] = z0Var14.d.get(i5);
                objArr2[2] = 0;
                relativeLayout2.setContentDescription(aVar2.a(i6, objArr2));
                if (num != null && i5 == num.intValue()) {
                    View view2 = this.u.get(i5);
                    GradientDrawable gradientDrawable2 = (GradientDrawable) a(a.ALL, this.F / 2.0f, 0);
                    int i7 = this.s;
                    com.appsamurai.storyly.data.z0 z0Var15 = this.l;
                    if (z0Var15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        z0Var15 = null;
                    }
                    gradientDrawable2.setStroke(i7, z0Var15.f().a);
                    Unit unit3 = Unit.INSTANCE;
                    view2.setBackground(gradientDrawable2);
                    long j4 = z ? 400L : 0L;
                    com.appsamurai.storyly.data.z0 z0Var16 = this.l;
                    if (z0Var16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        z0Var16 = null;
                    }
                    a(relativeLayout2, j4, z0Var16.b().a);
                }
                if (z && num != null && i5 == num.intValue()) {
                    com.appsamurai.storyly.util.ui.n.a(relativeLayout2);
                }
                i5++;
            }
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        super.e();
        Iterator<T> it = this.t.iterator();
        while (it.hasNext()) {
            ((RelativeLayout) it.next()).removeAllViews();
        }
        this.u.clear();
        this.t.clear();
        this.v.clear();
        this.w.clear();
        this.f92x.clear();
        getQuizView().removeAllViews();
        removeAllViews();
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.k;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(f fVar) {
        String strA;
        Integer numValueOf;
        Integer num;
        Intrinsics.checkNotNullParameter(fVar, "");
        e();
        float fB = fVar.b();
        float fA = fVar.a();
        com.appsamurai.storyly.data.z0 z0Var = this.l;
        if (z0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var = null;
        }
        int i = 1;
        if (!z0Var.h) {
            strA = this.i.a(R.string.st_desc_quiz_without_title, (2 & 2) != 0 ? new Object[0] : null);
        } else {
            com.appsamurai.storyly.localization.a aVar = this.i;
            int i2 = R.string.st_desc_quiz_with_title;
            Object[] objArr = new Object[1];
            com.appsamurai.storyly.data.z0 z0Var2 = this.l;
            if (z0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var2 = null;
            }
            objArr[0] = z0Var2.c;
            strA = aVar.a(i2, objArr);
        }
        a(strA);
        addView(getQuizView(), new FrameLayout.LayoutParams(-1, -1));
        com.appsamurai.storyly.data.z0 z0Var3 = this.l;
        if (z0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var3 = null;
        }
        List<Integer> list = Intrinsics.areEqual(z0Var3.a, "Dark") ? this.A : this.z;
        int iRoundToInt = MathKt.roundToInt((getStorylyLayerItem$storyly_release().e / 100.0f) * fA);
        this.E = MathKt.roundToInt((getStorylyLayerItem$storyly_release().d / 100.0f) * fB);
        com.appsamurai.storyly.data.z0 z0Var4 = this.l;
        if (z0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var4 = null;
        }
        this.F = MathKt.roundToInt((z0Var4.b / 100.0f) * fA);
        List<Float> list2 = this.f91o;
        com.appsamurai.storyly.data.z0 z0Var5 = this.l;
        if (z0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var5 = null;
        }
        int iFloatValue = (int) ((fA * list2.get(z0Var5.g).floatValue()) / 100.0f);
        List<Float> list3 = this.q;
        com.appsamurai.storyly.data.z0 z0Var6 = this.l;
        if (z0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var6 = null;
        }
        this.D = (int) ((list3.get(z0Var6.g).floatValue() * fB) / 100.0f);
        int i3 = this.F;
        com.appsamurai.storyly.data.z0 z0Var7 = this.l;
        if (z0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var7 = null;
        }
        int size = (iRoundToInt - ((i3 + iFloatValue) * z0Var7.d.size())) - iFloatValue;
        List<Float> list4 = this.p;
        com.appsamurai.storyly.data.z0 z0Var8 = this.l;
        if (z0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var8 = null;
        }
        this.C = (int) ((list4.get(z0Var8.g).floatValue() * fB) / 100.0f);
        List<Float> list5 = this.r;
        com.appsamurai.storyly.data.z0 z0Var9 = this.l;
        if (z0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var9 = null;
        }
        int iFloatValue2 = (int) ((fB * list5.get(z0Var9.g).floatValue()) / 100.0f);
        com.appsamurai.storyly.data.z0 z0Var10 = this.l;
        if (z0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var10 = null;
        }
        if (!z0Var10.h) {
            iRoundToInt -= size;
        }
        setLayoutParams(a(new FrameLayout.LayoutParams(this.E, iRoundToInt), getStorylyLayerItem$storyly_release().a().x, getStorylyLayerItem$storyly_release().a().y, fVar.c(), fVar.d()));
        a aVar2 = a.ALL;
        com.appsamurai.storyly.data.z0 z0Var11 = this.l;
        if (z0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var11 = null;
        }
        com.appsamurai.storyly.data.f fVarB = z0Var11.i;
        if (fVarB == null) {
            fVarB = Intrinsics.areEqual(z0Var11.a, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_141414.b() : new com.appsamurai.storyly.data.f(-1);
        }
        GradientDrawable gradientDrawable = (GradientDrawable) a(aVar2, 15.0f, fVarB.a);
        com.appsamurai.storyly.data.z0 z0Var12 = this.l;
        if (z0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var12 = null;
        }
        com.appsamurai.storyly.data.f fVarB2 = z0Var12.s;
        if (fVarB2 == null) {
            fVarB2 = (Intrinsics.areEqual(z0Var12.a, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_3D3D3D : com.appsamurai.storyly.config.styling.a.COLOR_E0E0E0).b();
        }
        gradientDrawable.setStroke(1, fVarB2.a);
        Unit unit = Unit.INSTANCE;
        setBackground(gradientDrawable);
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.E, size);
        com.appsamurai.storyly.data.z0 z0Var13 = this.l;
        if (z0Var13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var13 = null;
        }
        if (z0Var13.h) {
            getQuizView().addView(this.y, layoutParams);
        }
        this.y.setPadding(iFloatValue2, 0, iFloatValue2, 0);
        TextView textView = this.y;
        a aVar3 = a.TOP;
        com.appsamurai.storyly.data.z0 z0Var14 = this.l;
        if (z0Var14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var14 = null;
        }
        com.appsamurai.storyly.data.f fVar2 = z0Var14.k;
        if (fVar2 == null) {
            fVar2 = Intrinsics.areEqual(z0Var14.a, "Dark") ? new com.appsamurai.storyly.data.f(-1) : com.appsamurai.storyly.config.styling.a.COLOR_141414.b();
        }
        textView.setBackground(a(aVar3, 15.0f, fVar2.a));
        this.y.setMaxLines(2);
        this.y.setEllipsize(TextUtils.TruncateAt.END);
        this.y.setGravity(17);
        this.y.setTextAlignment(1);
        TextView textView2 = this.y;
        com.appsamurai.storyly.data.z0 z0Var15 = this.l;
        if (z0Var15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var15 = null;
        }
        com.appsamurai.storyly.data.f fVarB3 = z0Var15.j;
        if (fVarB3 == null) {
            fVarB3 = Intrinsics.areEqual(z0Var15.a, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_141414.b() : new com.appsamurai.storyly.data.f(-1);
        }
        textView2.setTextColor(fVarB3.a);
        TextView textView3 = this.y;
        com.appsamurai.storyly.data.z0 z0Var16 = this.l;
        if (z0Var16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var16 = null;
        }
        textView3.setText(z0Var16.c);
        this.y.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        TextView textView4 = this.y;
        com.appsamurai.storyly.data.z0 z0Var17 = this.l;
        if (z0Var17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var17 = null;
        }
        boolean z = z0Var17.t;
        com.appsamurai.storyly.data.z0 z0Var18 = this.l;
        if (z0Var18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var18 = null;
        }
        com.appsamurai.storyly.util.d.a(textView4, z, z0Var18.u);
        this.y.setImportantForAccessibility(2);
        TextView textView5 = this.y;
        List<Float> list6 = this.m;
        com.appsamurai.storyly.data.z0 z0Var19 = this.l;
        if (z0Var19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var19 = null;
        }
        textView5.setTextSize(1, list6.get(z0Var19.g).floatValue());
        com.appsamurai.storyly.data.z0 z0Var20 = this.l;
        if (z0Var20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var20 = null;
        }
        Iterator it = z0Var20.d.iterator();
        final int i4 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String str = (String) next;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            STRCardView sTRCardView = new STRCardView(context, null, 2, null);
            com.appsamurai.storyly.data.z0 z0Var21 = this.l;
            if (z0Var21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var21 = null;
            }
            sTRCardView.setCardBackgroundColor(z0Var21.c().a);
            sTRCardView.setElevation(0.0f);
            Unit unit2 = Unit.INSTANCE;
            View view = new View(getContext());
            String strA2 = this.i.a(this.B.get(i4).intValue(), (2 & 2) != 0 ? new Object[0] : null);
            RelativeLayout relativeLayout = new RelativeLayout(getContext());
            relativeLayout.setImportantForAccessibility(i);
            Iterator it2 = it;
            relativeLayout.setContentDescription(this.i.a(R.string.st_desc_quiz_before, strA2, str));
            Unit unit3 = Unit.INSTANCE;
            a aVar4 = a.ALL;
            float f = this.F / 2.0f;
            com.appsamurai.storyly.data.z0 z0Var22 = this.l;
            if (z0Var22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var22 = null;
            }
            relativeLayout.setBackground((GradientDrawable) a(aVar4, f, z0Var22.c().a));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.E - (this.D * 2), this.F);
            layoutParams2.topMargin = iFloatValue;
            layoutParams2.setMarginStart(this.D);
            getQuizView().addView(sTRCardView, layoutParams2);
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.m3$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    m3.m687xaf88987c(this.f$0, i4, view2);
                }
            });
            sTRCardView.addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
            sTRCardView.addView(view, new FrameLayout.LayoutParams(-1, -1));
            sTRCardView.setRadius(this.F / 2.0f);
            com.appsamurai.storyly.util.ui.n.a(relativeLayout, new com.appsamurai.storyly.util.ui.c(null));
            GradientDrawable gradientDrawable2 = (GradientDrawable) a(aVar4, this.F / 2.0f, 0);
            int i6 = this.s;
            com.appsamurai.storyly.data.z0 z0Var23 = this.l;
            if (z0Var23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var23 = null;
            }
            gradientDrawable2.setStroke(i6, z0Var23.d().a);
            Unit unit4 = Unit.INSTANCE;
            view.setBackground(gradientDrawable2);
            View view2 = new View(getContext());
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams3.addRule(20);
            view2.setVisibility(8);
            relativeLayout.addView(view2, layoutParams3);
            ImageView imageView = new ImageView(getContext());
            imageView.setId(i5);
            imageView.setAdjustViewBounds(true);
            imageView.setImageResource(list.get(i4).intValue());
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
            int i7 = this.F / 5;
            layoutParams4.topMargin = i7;
            layoutParams4.bottomMargin = i7;
            layoutParams4.addRule(15);
            layoutParams4.setMarginStart(this.C);
            relativeLayout.addView(imageView, layoutParams4);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            TextView textView6 = new TextView(getContext());
            textView6.setId(i5 * 4);
            RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams5.addRule(17, imageView.getId());
            layoutParams5.setMarginStart(this.C);
            layoutParams5.setMarginEnd(this.C * 2);
            textView6.setEllipsize(TextUtils.TruncateAt.END);
            com.appsamurai.storyly.util.e.a(textView6);
            textView6.setMaxLines(2);
            textView6.setGravity(8388627);
            textView6.setTextAlignment(1);
            textView6.setText(str);
            relativeLayout.addView(textView6, layoutParams5);
            textView6.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
            com.appsamurai.storyly.data.z0 z0Var24 = this.l;
            if (z0Var24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var24 = null;
            }
            boolean z2 = z0Var24.v;
            com.appsamurai.storyly.data.z0 z0Var25 = this.l;
            if (z0Var25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var25 = null;
            }
            com.appsamurai.storyly.util.d.a(textView6, z2, z0Var25.w);
            com.appsamurai.storyly.data.z0 z0Var26 = this.l;
            if (z0Var26 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var26 = null;
            }
            textView6.setTextColor(z0Var26.e().a);
            List<Float> list7 = this.n;
            com.appsamurai.storyly.data.z0 z0Var27 = this.l;
            if (z0Var27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var27 = null;
            }
            textView6.setTextSize(1, list7.get(z0Var27.g).floatValue());
            this.t.add(relativeLayout);
            this.u.add(view);
            this.w.add(imageView);
            this.f92x.add(textView6);
            this.v.add(view2);
            i4 = i5;
            i = 1;
            it = it2;
        }
        FrameLayout accessibilityLayerView$storyly_release = getAccessibilityLayerView$storyly_release();
        if (accessibilityLayerView$storyly_release != null) {
            accessibilityLayerView$storyly_release.addChildrenForAccessibility(new ArrayList<>(this.t));
            Unit unit5 = Unit.INSTANCE;
        }
        String str2 = getStorylyLayerItem$storyly_release().i;
        Integer numValueOf2 = getQuizSharedPreferences().contains(str2) ? Integer.valueOf(getQuizSharedPreferences().getInt(str2, -1)) : null;
        com.appsamurai.storyly.data.z0 z0Var28 = this.l;
        if (z0Var28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var28 = null;
        }
        if (z0Var28.f59x || numValueOf2 != null) {
            com.appsamurai.storyly.data.z0 z0Var29 = this.l;
            if (z0Var29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var29 = null;
            }
            Integer num2 = z0Var29.f;
            if (num2 == null) {
                numValueOf = null;
            } else {
                int iIntValue = num2.intValue();
                com.appsamurai.storyly.data.z0 z0Var30 = this.l;
                if (z0Var30 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    z0Var30 = null;
                }
                numValueOf = !z0Var30.f59x ? numValueOf2 : Integer.valueOf(iIntValue);
            }
            if (numValueOf == null) {
                com.appsamurai.storyly.data.z0 z0Var31 = this.l;
                if (z0Var31 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    z0Var31 = null;
                }
                num = z0Var31.f59x ? null : numValueOf2;
            } else {
                num = numValueOf;
            }
            b(num, false);
        }
    }

    public static final void b(m3 m3Var, View view, int i, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(m3Var, "");
        Intrinsics.checkNotNullParameter(view, "");
        if (m3Var.b()) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            view.setRight(((Integer) animatedValue).intValue());
            return;
        }
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        if (animatedValue2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        view.setLeft(i - ((Integer) animatedValue2).intValue());
    }

    public static final void a(m3 m3Var, int i, View view) {
        Intrinsics.checkNotNullParameter(m3Var, "");
        Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release = m3Var.getOnUserReaction$storyly_release();
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.w;
        com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release = m3Var.getStorylyLayerItem$storyly_release();
        com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release2 = m3Var.getStorylyLayerItem$storyly_release();
        StoryComponent storyComponentA = storylyLayerItem$storyly_release2.j.a(storylyLayerItem$storyly_release2, i);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "activity", String.valueOf(i));
        Unit unit = Unit.INSTANCE;
        onUserReaction$storyly_release.invoke(aVar, storylyLayerItem$storyly_release, storyComponentA, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null);
        String str = m3Var.getStorylyLayerItem$storyly_release().i;
        SharedPreferences quizSharedPreferences = m3Var.getQuizSharedPreferences();
        Intrinsics.checkNotNullExpressionValue(quizSharedPreferences, "");
        SharedPreferences.Editor editorEdit = quizSharedPreferences.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        editorEdit.putInt(str, i);
        editorEdit.apply();
        Iterator<T> it = m3Var.t.iterator();
        while (it.hasNext()) {
            ((RelativeLayout) it.next()).setOnClickListener(null);
        }
        m3Var.b(Integer.valueOf(i), true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View$OnClickListener, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v10 */
    public final void a(Integer num, boolean z) {
        com.appsamurai.storyly.data.f fVarD;
        ?? r2 = 0;
        if (num == null) {
            com.appsamurai.storyly.data.z0 z0Var = this.l;
            if (z0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var = null;
            }
            if (!z0Var.f59x) {
                return;
            }
        }
        List<Integer> listA = a(num);
        if (listA == null) {
            return;
        }
        int i = 0;
        int i2 = 0;
        for (Object obj : this.t) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RelativeLayout relativeLayout = (RelativeLayout) obj;
            relativeLayout.setOnClickListener(r2);
            String strA = this.i.a(this.B.get(i2).intValue(), (2 & 2) != 0 ? new Object[0] : null);
            relativeLayout.removeView(this.w.get(i2));
            relativeLayout.setImportantForAccessibility(1);
            com.appsamurai.storyly.localization.a aVar = this.i;
            int i4 = R.string.st_desc_quiz_after_poll;
            Object[] objArr = new Object[3];
            objArr[i] = strA;
            com.appsamurai.storyly.data.z0 z0Var2 = this.l;
            com.appsamurai.storyly.data.z0 z0Var3 = z0Var2;
            if (z0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var3 = r2;
            }
            objArr[1] = z0Var3.d.get(i2);
            objArr[2] = listA.get(i2);
            relativeLayout.setContentDescription(aVar.a(i4, objArr));
            int iIntValue = listA.get(i2).intValue();
            TextView textView = new TextView(getContext());
            textView.setId(i3);
            textView.setText("100%");
            textView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
            List<Float> list = this.n;
            com.appsamurai.storyly.data.z0 z0Var4 = this.l;
            com.appsamurai.storyly.data.z0 z0Var5 = z0Var4;
            if (z0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var5 = r2;
            }
            textView.setTextSize(1, list.get(z0Var5.g).floatValue());
            textView.setTextColor(i);
            textView.setGravity(17);
            textView.setTextAlignment(1);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams.setMarginStart(this.C);
            relativeLayout.addView(textView, layoutParams);
            TextView textView2 = new TextView(getContext());
            StringBuilder sb = new StringBuilder();
            sb.append(iIntValue);
            sb.append('%');
            textView2.setText(sb.toString());
            textView2.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
            List<Float> list2 = this.n;
            com.appsamurai.storyly.data.z0 z0Var6 = this.l;
            if (z0Var6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var6 = null;
            }
            textView2.setTextSize(1, list2.get(z0Var6.g).floatValue());
            com.appsamurai.storyly.data.z0 z0Var7 = this.l;
            if (z0Var7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var7 = null;
            }
            textView2.setTextColor(z0Var7.e().a);
            textView2.setGravity(8388627);
            textView2.setTextAlignment(1);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
            layoutParams2.addRule(18, textView.getId());
            layoutParams2.addRule(19, textView.getId());
            relativeLayout.addView(textView2, layoutParams2);
            final View view = this.v.get(i2);
            if (iIntValue > 0) {
                final int i5 = this.E - (this.D * 2);
                int iCeil = (int) Math.ceil((i5 * iIntValue) / 100.0f);
                a aVar2 = a.ALL;
                com.appsamurai.storyly.data.z0 z0Var8 = this.l;
                if (z0Var8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    z0Var8 = null;
                }
                view.setBackground(a(aVar2, 0.0f, z0Var8.b().a));
                view.setVisibility(0);
                ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                if (z) {
                    view.setLayoutParams(layoutParams4);
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.setIntValues(0, iCeil);
                    valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.m3$$ExternalSyntheticLambda1
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            m3.a(this.f$0, view, i5, valueAnimator2);
                        }
                    });
                    valueAnimator.setInterpolator(new DecelerateInterpolator());
                    valueAnimator.setDuration(400L);
                    valueAnimator.start();
                } else {
                    layoutParams4.width = iCeil;
                    view.setLayoutParams(layoutParams4);
                }
            }
            View view2 = this.u.get(i2);
            GradientDrawable gradientDrawable = (GradientDrawable) a(a.ALL, this.F / 2.0f, 0);
            int i6 = this.s;
            if (num == null || i2 != num.intValue()) {
                com.appsamurai.storyly.data.z0 z0Var9 = this.l;
                if (z0Var9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    z0Var9 = null;
                }
                fVarD = z0Var9.d();
            } else {
                com.appsamurai.storyly.data.z0 z0Var10 = this.l;
                if (z0Var10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    z0Var10 = null;
                }
                fVarD = z0Var10.f();
            }
            gradientDrawable.setStroke(i6, fVarD.a);
            Unit unit = Unit.INSTANCE;
            view2.setBackground(gradientDrawable);
            if (z && num != null && i2 == num.intValue()) {
                com.appsamurai.storyly.util.ui.n.a(relativeLayout);
            }
            i2 = i3;
            i = 0;
            r2 = 0;
        }
    }

    public static final void a(m3 m3Var, View view, int i, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(m3Var, "");
        Intrinsics.checkNotNullParameter(view, "");
        if (m3Var.b()) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            view.setRight(((Integer) animatedValue).intValue());
            return;
        }
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        if (animatedValue2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        view.setLeft(i - ((Integer) animatedValue2).intValue());
    }

    public final void a(Integer num, int i, boolean z) {
        List<Integer> listA;
        int i2;
        int iA;
        if (num == null || (listA = a(num)) == null) {
            return;
        }
        int i3 = 0;
        for (Object obj : this.t) {
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RelativeLayout relativeLayout = (RelativeLayout) obj;
            com.appsamurai.storyly.data.z0 z0Var = null;
            relativeLayout.setOnClickListener(null);
            String strA = this.i.a(this.B.get(i3).intValue(), (2 & 2) != 0 ? new Object[0] : null);
            StringBuilder sb = new StringBuilder();
            sb.append(listA.get(i3).intValue());
            sb.append("% ");
            sb.append(strA);
            String string = sb.toString();
            relativeLayout.setImportantForAccessibility(1);
            com.appsamurai.storyly.localization.a aVar = this.i;
            int i4 = i3 == i ? R.string.st_desc_quiz_after_sngl_true : R.string.st_desc_quiz_after_sngl_false;
            Object[] objArr = new Object[2];
            objArr[0] = strA;
            com.appsamurai.storyly.data.z0 z0Var2 = this.l;
            if (z0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var2 = null;
            }
            objArr[1] = z0Var2.d.get(i3);
            relativeLayout.setContentDescription(aVar.a(i4, objArr));
            this.f92x.get(i3).setText(string);
            TextView textView = this.f92x.get(i3);
            com.appsamurai.storyly.data.z0 z0Var3 = this.l;
            if (z0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                z0Var3 = null;
            }
            textView.setTextColor(z0Var3.e().a);
            if (i3 == i) {
                this.w.get(i3).setImageResource(R.drawable.st_quiz_right_answer);
            } else {
                this.w.get(i3).setImageResource(R.drawable.st_quiz_wrong_answer);
            }
            if (i3 != num.intValue()) {
                this.w.get(i3).setAlpha(0.5f);
            } else {
                View view = this.u.get(i3);
                GradientDrawable gradientDrawable = (GradientDrawable) a(a.ALL, this.F / 2.0f, 0);
                int i5 = this.s;
                if (i3 == i) {
                    com.appsamurai.storyly.data.z0 z0Var4 = this.l;
                    if (z0Var4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        z0Var4 = null;
                    }
                    i2 = z0Var4.g().a;
                } else {
                    com.appsamurai.storyly.data.z0 z0Var5 = this.l;
                    if (z0Var5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        z0Var5 = null;
                    }
                    i2 = z0Var5.h().a;
                }
                gradientDrawable.setStroke(i5, i2);
                Unit unit = Unit.INSTANCE;
                view.setBackground(gradientDrawable);
            }
            int iIntValue = listA.get(i3).intValue();
            final View view2 = this.v.get(i3);
            if (iIntValue > 0) {
                final int i6 = this.E - (this.D * 2);
                int iCeil = (int) Math.ceil((i6 * iIntValue) / 100.0f);
                if (i3 == i) {
                    com.appsamurai.storyly.data.z0 z0Var6 = this.l;
                    if (z0Var6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        z0Var = z0Var6;
                    }
                    iA = com.appsamurai.storyly.util.g.a(z0Var.g().a, 0.3f);
                } else {
                    com.appsamurai.storyly.data.z0 z0Var7 = this.l;
                    if (z0Var7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                    } else {
                        z0Var = z0Var7;
                    }
                    iA = com.appsamurai.storyly.util.g.a(z0Var.h().a, 0.3f);
                }
                view2.setBackground(a(a.ALL, 0.0f, iA));
                view2.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
                }
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
                if (z) {
                    view2.setLayoutParams(layoutParams2);
                    ValueAnimator valueAnimator = new ValueAnimator();
                    valueAnimator.setIntValues(0, iCeil);
                    valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.m3$$ExternalSyntheticLambda2
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            m3.b(this.f$0, view2, i6, valueAnimator2);
                        }
                    });
                    valueAnimator.setInterpolator(new DecelerateInterpolator());
                    valueAnimator.setDuration(400L);
                    valueAnimator.start();
                } else {
                    layoutParams2.width = iCeil;
                    view2.setLayoutParams(layoutParams2);
                }
            }
            if (z && i3 == num.intValue()) {
                com.appsamurai.storyly.util.ui.n.a(relativeLayout);
            }
            i3++;
        }
    }

    public final Drawable a(a aVar, float f, int i) {
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.st_rectangle_shape_drawable);
        if (drawableColorUtilsCompanion != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) ((GradientDrawable) drawableColorUtilsCompanion).mutate();
            gradientDrawable.setColor(i);
            float fApplyDimension = TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
            int i2 = b.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i2 == 1) {
                gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, 0.0f, 0.0f, 0.0f, 0.0f});
            } else if (i2 == 2) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
            } else if (i2 == 3) {
                gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
            }
            return gradientDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }

    public final List<Integer> a(Integer num) {
        Unit unit;
        com.appsamurai.storyly.data.z0 z0Var = this.l;
        if (z0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var = null;
        }
        List<Integer> list = z0Var.e;
        if (list == null) {
            return null;
        }
        int size = list.size();
        com.appsamurai.storyly.data.z0 z0Var2 = this.l;
        if (z0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var2 = null;
        }
        if (size != z0Var2.d.size()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        com.appsamurai.storyly.data.z0 z0Var3 = this.l;
        if (z0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            z0Var3 = null;
        }
        int iSumOfInt = !z0Var3.f59x ? CollectionsKt.sumOfInt(list) + 1 : CollectionsKt.sumOfInt(list);
        int i = 0;
        if (iSumOfInt != 0) {
            for (Object obj : list) {
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                int iIntValue = ((Number) obj).intValue();
                if (num != null && num.intValue() == i) {
                    iIntValue++;
                }
                arrayList.add(Integer.valueOf((int) Math.ceil((iIntValue / iSumOfInt) * 100.0f)));
                i++;
            }
        } else {
            int size2 = list.size();
            while (i < size2) {
                arrayList.add(Integer.valueOf((int) Math.ceil(100.0d / ((double) list.size()))));
                i++;
            }
        }
        while (CollectionsKt.sumOfInt(arrayList) != 100) {
            Integer num2 = (Integer) CollectionsKt.maxOrNull((Iterable) arrayList);
            if (num2 == null) {
                unit = null;
            } else {
                int iIntValue2 = num2.intValue();
                arrayList.set(arrayList.indexOf(Integer.valueOf(iIntValue2)), Integer.valueOf(100 - (CollectionsKt.sumOfInt(arrayList) - iIntValue2)));
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                return null;
            }
        }
        return arrayList;
    }

    public final void a(RelativeLayout relativeLayout, long j, int i) {
        Drawable background = relativeLayout.getBackground();
        com.appsamurai.storyly.data.z0 z0Var = null;
        final GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        ValueAnimator valueAnimator = new ValueAnimator();
        int[] iArr = new int[2];
        com.appsamurai.storyly.data.z0 z0Var2 = this.l;
        if (z0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            z0Var = z0Var2;
        }
        iArr[0] = z0Var.c().a;
        iArr[1] = i;
        valueAnimator.setIntValues(iArr);
        valueAnimator.setEvaluator(new ArgbEvaluator());
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.m3$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                m3.a(gradientDrawable, valueAnimator2);
            }
        });
        valueAnimator.setInterpolator(new DecelerateInterpolator());
        valueAnimator.setDuration(j);
        valueAnimator.start();
    }

    public static final void a(GradientDrawable gradientDrawable, ValueAnimator valueAnimator) {
        if (gradientDrawable != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            if (animatedValue == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
            }
            gradientDrawable.setColor(((Integer) animatedValue).intValue());
        }
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.k = function5;
    }

    public final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            iArr[2] = 1;
            iArr[3] = 2;
            iArr[0] = 3;
            iArr[1] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class c extends Lambda implements Function0<SharedPreferences> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.a.getSharedPreferences("stryly-quiz-results", 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m687xaf88987c(m3 m3Var, int i, View view) {
        Callback.onClick_enter(view);
        try {
            a(m3Var, i, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
