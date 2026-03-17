package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.appsamurai.storyly.util.ui.STRCardView;
import com.dynatrace.android.callback.Callback;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class c3 extends b3 {
    public com.appsamurai.storyly.data.s0 A;
    public final Lazy B;
    public final STRConfig h;
    public final com.appsamurai.storyly.localization.a i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;
    public FrameLayout m;
    public View n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f81o;
    public Button p;
    public TextView q;
    public int r;
    public int s;
    public int t;
    public final float u;
    public final float v;
    public final List<Float> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final List<Integer> f82x;
    public final int y;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> z;

    public enum a {
        ALL,
        ONLY_LEFT,
        ONLY_RIGHT
    }

    public enum b {
        ALL_LEFT,
        ALL_RIGHT,
        BOTH
    }

    public static final class d implements Animator.AnimatorListener {
        public final /* synthetic */ PropertyValuesHolder b;
        public final /* synthetic */ Ref.ObjectRef c;
        public final /* synthetic */ Pair d;

        public d(PropertyValuesHolder propertyValuesHolder, long j, Ref.ObjectRef objectRef, Pair pair) {
            this.b = propertyValuesHolder;
            this.c = objectRef;
            this.d = pair;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            animatorSet.addListener(new i(this.c, c3.this, this.d));
            ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(c3.this.f81o, this.b).setDuration(100L);
            Intrinsics.checkNotNullExpressionValue(duration, "");
            ObjectAnimator duration2 = ObjectAnimator.ofPropertyValuesHolder(c3.this.p, this.b).setDuration(100L);
            Intrinsics.checkNotNullExpressionValue(duration2, "");
            arrayList.addAll(CollectionsKt.listOf((Object[]) new ObjectAnimator[]{duration, duration2}));
            animatorSet.playTogether(arrayList);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.start();
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static final class e implements Animator.AnimatorListener {
        public final /* synthetic */ boolean b;
        public final /* synthetic */ int c;

        public e(boolean z, int i) {
            this.b = z;
            this.c = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            c3 c3Var = c3.this;
            View view = c3Var.n;
            a aVar = this.b ? a.ONLY_RIGHT : a.ONLY_LEFT;
            float f = this.c / 10.0f;
            com.appsamurai.storyly.data.s0 s0Var = c3Var.A;
            if (s0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var = null;
            }
            view.setBackground(c3Var.a(aVar, f, s0Var.b().a));
        }
    }

    public static final class f implements Animator.AnimatorListener {
        public final /* synthetic */ Ref.ObjectRef b;
        public final /* synthetic */ int c;

        public f(Ref.ObjectRef objectRef, int i) {
            this.b = objectRef;
            this.c = i;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            c3.this.f81o.setOnClickListener(g.a);
            c3.this.p.setOnClickListener(h.a);
            int iOrdinal = ((b) this.b.element).ordinal();
            com.appsamurai.storyly.data.s0 s0Var = null;
            if (iOrdinal == 0 || iOrdinal == 1) {
                c3 c3Var = c3.this;
                View view = c3Var.n;
                a aVar = a.ALL;
                float f = this.c / 10.0f;
                com.appsamurai.storyly.data.s0 s0Var2 = c3Var.A;
                if (s0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    s0Var = s0Var2;
                }
                view.setBackground(c3Var.a(aVar, f, s0Var.b().a));
                return;
            }
            if (iOrdinal == 2) {
                c3 c3Var2 = c3.this;
                int i = c3Var2.y;
                c3Var2.f81o.setPadding(i, 0, 0, 0);
                c3.this.p.setPadding(0, 0, i, 0);
                c3 c3Var3 = c3.this;
                View view2 = c3Var3.n;
                a aVar2 = a.ONLY_LEFT;
                float f2 = this.c / 10.0f;
                com.appsamurai.storyly.data.s0 s0Var3 = c3Var3.A;
                if (s0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    s0Var = s0Var3;
                }
                view2.setBackground(c3Var3.a(aVar2, f2, s0Var.b().a));
            }
        }
    }

    public static final class i implements Animator.AnimatorListener {
        public final /* synthetic */ Ref.ObjectRef a;
        public final /* synthetic */ c3 b;
        public final /* synthetic */ Pair c;

        public i(Ref.ObjectRef objectRef, c3 c3Var, Pair pair) {
            this.a = objectRef;
            this.b = c3Var;
            this.c = pair;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int iOrdinal = ((b) this.a.element).ordinal();
            if (iOrdinal == 0) {
                this.b.n.setVisibility(4);
                this.b.p.setVisibility(4);
                this.b.f81o.setGravity(3);
                this.b.f81o.setGravity(17);
                Button button = this.b.f81o;
                int right = button.getRight();
                int i = this.b.r;
                button.setRight(right + (i - (i / 2)));
                this.b.f81o.setText((CharSequence) this.c.getFirst());
                return;
            }
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    this.b.f81o.setGravity(19);
                    this.b.f81o.setText((CharSequence) this.c.getFirst());
                    this.b.p.setGravity(21);
                    this.b.p.setText((CharSequence) this.c.getSecond());
                    return;
                }
                return;
            }
            this.b.n.setVisibility(4);
            this.b.f81o.setVisibility(4);
            Button button2 = this.b.p;
            button2.setLeft(button2.getLeft() - (this.b.r / 2));
            this.b.p.setGravity(3);
            this.b.p.setGravity(17);
            this.b.p.setText((CharSequence) this.c.getSecond());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(Context context, STRConfig sTRConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.h = sTRConfig;
        this.i = aVar;
        this.j = LazyKt.lazy(new k(context));
        this.k = LazyKt.lazy(new j(context));
        this.l = LazyKt.lazy(new m(context));
        this.n = new View(context);
        this.f81o = new Button(context);
        this.p = new Button(context);
        this.q = new TextView(context);
        this.t = 8;
        this.u = 1.5f;
        this.v = 1.2f;
        this.w = CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(14.0f), Float.valueOf(18.0f), Float.valueOf(22.0f)});
        this.f82x = CollectionsKt.listOf((Object[]) new Integer[]{4, 4, 5});
        this.y = 40;
        this.B = LazyKt.lazy(new l(context));
        setImportantForAccessibility(2);
        setLayoutDirection(0);
        this.f81o.setEllipsize(TextUtils.TruncateAt.END);
        this.f81o.setMaxLines(2);
        this.f81o.setPadding(20, 0, 20, 0);
        this.f81o.setAllCaps(false);
        this.p.setEllipsize(TextUtils.TruncateAt.END);
        this.p.setMaxLines(2);
        this.p.setPadding(20, 0, 20, 0);
        this.p.setAllCaps(false);
        this.q.setEllipsize(TextUtils.TruncateAt.END);
        com.appsamurai.storyly.util.e.a(this.q);
        this.q.setMaxLines(2);
        this.q.setHorizontallyScrolling(false);
    }

    public static final void a(View view) {
    }

    public static final void b(View view) {
    }

    public static final void b(c3 c3Var, View view) {
        Intrinsics.checkNotNullParameter(c3Var, "");
        String str = c3Var.getStorylyLayerItem$storyly_release().i;
        SharedPreferences pollSharedPreferences = c3Var.getPollSharedPreferences();
        Intrinsics.checkNotNullExpressionValue(pollSharedPreferences, "");
        SharedPreferences.Editor editorEdit = pollSharedPreferences.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        editorEdit.putBoolean(str, false);
        editorEdit.apply();
        c3Var.a(false, c3Var.s, view);
    }

    private final STRCardView getCardView() {
        return (STRCardView) this.k.getValue();
    }

    private final SharedPreferences getPollSharedPreferences() {
        return (SharedPreferences) this.j.getValue();
    }

    private final LinearLayout getPollView() {
        return (LinearLayout) this.B.getValue();
    }

    private final View getStrokeView() {
        return (View) this.l.getValue();
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.s0 s0Var = null;
        com.appsamurai.storyly.data.s0 s0Var2 = p0Var instanceof com.appsamurai.storyly.data.s0 ? (com.appsamurai.storyly.data.s0) p0Var : null;
        if (s0Var2 == null) {
            return;
        }
        this.A = s0Var2;
        setStorylyLayerItem$storyly_release(q0Var);
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            frameLayout.setBackgroundColor(0);
        }
        View view = this.n;
        com.appsamurai.storyly.data.s0 s0Var3 = this.A;
        if (s0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var3 = null;
        }
        view.setBackgroundColor(s0Var3.b().a);
        this.p.setBackgroundColor(0);
        this.f81o.setBackgroundColor(0);
        TextView textView = this.q;
        com.appsamurai.storyly.data.s0 s0Var4 = this.A;
        if (s0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var4 = null;
        }
        com.appsamurai.storyly.data.f fVar = s0Var4.n;
        if (fVar == null && (fVar = s0Var4.j) == null) {
            fVar = s0Var4.z;
        }
        textView.setTextColor(fVar.a);
        TextView textView2 = this.q;
        com.appsamurai.storyly.data.s0 s0Var5 = this.A;
        if (s0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var5 = null;
        }
        textView2.setText(s0Var5.e);
        TextView textView3 = this.q;
        List<Float> list = this.w;
        com.appsamurai.storyly.data.s0 s0Var6 = this.A;
        if (s0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var6 = null;
        }
        textView3.setTextSize(1, list.get(s0Var6.h).floatValue());
        this.q.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        TextView textView4 = this.q;
        com.appsamurai.storyly.data.s0 s0Var7 = this.A;
        if (s0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var7 = null;
        }
        boolean z = s0Var7.t;
        com.appsamurai.storyly.data.s0 s0Var8 = this.A;
        if (s0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var8 = null;
        }
        com.appsamurai.storyly.util.d.a(textView4, z, s0Var8.u);
        this.f81o.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        Button button = this.f81o;
        com.appsamurai.storyly.data.s0 s0Var9 = this.A;
        if (s0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var9 = null;
        }
        boolean z2 = s0Var9.v;
        com.appsamurai.storyly.data.s0 s0Var10 = this.A;
        if (s0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var10 = null;
        }
        com.appsamurai.storyly.util.d.a(button, z2, s0Var10.w);
        this.p.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        Button button2 = this.p;
        com.appsamurai.storyly.data.s0 s0Var11 = this.A;
        if (s0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var11 = null;
        }
        boolean z3 = s0Var11.v;
        com.appsamurai.storyly.data.s0 s0Var12 = this.A;
        if (s0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            s0Var = s0Var12;
        }
        com.appsamurai.storyly.util.d.a(button2, z3, s0Var.w);
        setRotation(q0Var.h);
        getOnLayerLoad$storyly_release().invoke();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        super.e();
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
        }
        getCardView().removeAllViews();
        getPollView().removeAllViews();
        removeAllViews();
        this.n.setVisibility(0);
        this.f81o.setVisibility(0);
        this.p.setVisibility(0);
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.z;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f fVar) {
        String strA;
        com.appsamurai.storyly.data.s0 s0Var;
        com.appsamurai.storyly.data.s0 s0Var2;
        Intrinsics.checkNotNullParameter(fVar, "");
        e();
        float fB = fVar.b();
        float fA = fVar.a();
        com.appsamurai.storyly.data.s0 s0Var3 = this.A;
        com.appsamurai.storyly.data.s0 s0Var4 = null;
        if (s0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var3 = null;
        }
        if (!s0Var3.i) {
            strA = this.i.a(R.string.st_desc_poll_without_title, (2 & 2) != 0 ? new Object[0] : null);
        } else {
            com.appsamurai.storyly.localization.a aVar = this.i;
            int i2 = R.string.st_desc_poll_with_title;
            Object[] objArr = new Object[1];
            com.appsamurai.storyly.data.s0 s0Var5 = this.A;
            if (s0Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var5 = null;
            }
            objArr[0] = s0Var5.e;
            strA = aVar.a(i2, objArr);
        }
        a(strA);
        addView(getPollView(), new FrameLayout.LayoutParams(-1, -1));
        int iRoundToInt = MathKt.roundToInt((getStorylyLayerItem$storyly_release().e / 100.0f) * fA);
        this.r = MathKt.roundToInt(fB * (getStorylyLayerItem$storyly_release().d / 100.0f));
        com.appsamurai.storyly.data.s0 s0Var6 = this.A;
        if (s0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var6 = null;
        }
        int iRoundToInt2 = MathKt.roundToInt(fA * (s0Var6.f / 100.0f));
        this.s = iRoundToInt2;
        setLayoutParams(a(new FrameLayout.LayoutParams(this.r, iRoundToInt), getStorylyLayerItem$storyly_release().a().x, getStorylyLayerItem$storyly_release().a().y, fVar.c(), fVar.d()));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.r, iRoundToInt - iRoundToInt2);
        this.q.setImportantForAccessibility(2);
        this.q.setLayoutDirection(0);
        this.q.setGravity(81);
        this.q.setTextAlignment(1);
        this.q.setPadding(5, 0, 5, 15);
        TextView textView = this.q;
        com.appsamurai.storyly.data.s0 s0Var7 = this.A;
        if (s0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var7 = null;
        }
        com.appsamurai.storyly.data.f fVar2 = s0Var7.f51o;
        if (fVar2 == null) {
            fVar2 = new com.appsamurai.storyly.data.f(com.appsamurai.storyly.util.g.a(-16777216, 0.32f));
        }
        textView.setShadowLayer(2.0f, 0.0f, 1.0f, fVar2.a);
        com.appsamurai.storyly.data.s0 s0Var8 = this.A;
        if (s0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var8 = null;
        }
        if (s0Var8.i) {
            getPollView().addView(this.q, layoutParams);
        }
        this.m = new FrameLayout(getContext());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(this.r, this.s);
        layoutParams2.gravity = 0;
        getCardView().setRadius(TypedValue.applyDimension(1, this.s / 10.0f, getContext().getResources().getDisplayMetrics()));
        FrameLayout frameLayout = this.m;
        if (frameLayout != null) {
            a aVar2 = a.ALL;
            float f2 = this.s / 10.0f;
            com.appsamurai.storyly.data.s0 s0Var9 = this.A;
            if (s0Var9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var9 = null;
            }
            com.appsamurai.storyly.data.f fVar3 = s0Var9.s;
            if (fVar3 == null && (fVar3 = s0Var9.j) == null) {
                fVar3 = s0Var9.z;
            }
            frameLayout.setBackground((GradientDrawable) a(aVar2, f2, fVar3.a));
        }
        View strokeView = getStrokeView();
        GradientDrawable gradientDrawable = (GradientDrawable) a(a.ALL, this.s / 10.0f, 0);
        List<Integer> list = this.f82x;
        com.appsamurai.storyly.data.s0 s0Var10 = this.A;
        if (s0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var10 = null;
        }
        int iIntValue = list.get(s0Var10.h).intValue();
        com.appsamurai.storyly.data.s0 s0Var11 = this.A;
        if (s0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var11 = null;
        }
        com.appsamurai.storyly.data.f fVar4 = s0Var11.m;
        if (fVar4 == null) {
            fVar4 = new com.appsamurai.storyly.data.f(com.appsamurai.storyly.util.g.a(s0Var11.d().a, 0.166f));
        }
        gradientDrawable.setStroke(iIntValue, fVar4.a);
        Unit unit = Unit.INSTANCE;
        strokeView.setBackground(gradientDrawable);
        getPollView().addView(getCardView(), layoutParams2);
        getCardView().addView(this.m, new FrameLayout.LayoutParams(-1, -1));
        getCardView().addView(getStrokeView(), new FrameLayout.LayoutParams(-1, -1));
        String str = getStorylyLayerItem$storyly_release().i;
        Boolean boolValueOf = getPollSharedPreferences().contains(str) ? Boolean.valueOf(getPollSharedPreferences().getBoolean(str, false)) : null;
        com.appsamurai.storyly.data.s0 s0Var12 = this.A;
        if (s0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var12 = null;
        }
        if (!s0Var12.f52x && boolValueOf == null) {
            int i3 = this.r;
            int i4 = i3 / 2;
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(this.t, this.s - 4);
            layoutParams3.gravity = 16;
            layoutParams3.leftMargin = i4 - (this.t / 2);
            Unit unit2 = Unit.INSTANCE;
            FrameLayout frameLayout2 = this.m;
            if (frameLayout2 != null) {
                frameLayout2.addView(this.n, layoutParams3);
                Unit unit3 = Unit.INSTANCE;
            }
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(i4, this.s);
            this.f81o.setBackgroundColor(0);
            FrameLayout frameLayout3 = this.m;
            if (frameLayout3 != null) {
                frameLayout3.addView(this.f81o, layoutParams4);
                Unit unit4 = Unit.INSTANCE;
            }
            this.f81o.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.c3$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c3.m665xaf88987c(this.f$0, view);
                }
            });
            this.f81o.setGravity(17);
            this.f81o.setTextAlignment(1);
            Button button = this.f81o;
            com.appsamurai.storyly.data.s0 s0Var13 = this.A;
            if (s0Var13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var13 = null;
            }
            button.setText(s0Var13.c);
            Button button2 = this.f81o;
            com.appsamurai.storyly.data.s0 s0Var14 = this.A;
            if (s0Var14 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var14 = null;
            }
            button2.setTextColor(s0Var14.a().a);
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(i3 - i4, this.s);
            layoutParams5.leftMargin = i4;
            this.p.setBackgroundColor(0);
            FrameLayout frameLayout4 = this.m;
            if (frameLayout4 != null) {
                frameLayout4.addView(this.p, layoutParams5);
                Unit unit5 = Unit.INSTANCE;
            }
            this.p.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.c3$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    c3.m666xa3181cbd(this.f$0, view);
                }
            });
            this.p.setGravity(17);
            this.p.setTextAlignment(1);
            Button button3 = this.p;
            com.appsamurai.storyly.data.s0 s0Var15 = this.A;
            if (s0Var15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var15 = null;
            }
            button3.setText(s0Var15.d);
            Button button4 = this.p;
            com.appsamurai.storyly.data.s0 s0Var16 = this.A;
            if (s0Var16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                s0Var4 = s0Var16;
            }
            button4.setTextColor(s0Var4.c().a);
            return;
        }
        b bVar = b.BOTH;
        Pair<Integer, Integer> pairA = a(boolValueOf);
        int iIntValue2 = pairA.component1().intValue();
        int iIntValue3 = pairA.component2().intValue();
        if (iIntValue3 == 100) {
            bVar = b.ALL_RIGHT;
        }
        if (iIntValue2 == 100) {
            bVar = b.ALL_LEFT;
        }
        this.f81o.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.c3$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c3.m667x96a7a0fe(view);
            }
        });
        this.p.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.c3$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                c3.m668x8a37253f(view);
            }
        });
        FrameLayout accessibilityLayerView$storyly_release = getAccessibilityLayerView$storyly_release();
        if (accessibilityLayerView$storyly_release != null) {
            accessibilityLayerView$storyly_release.addChildrenForAccessibility(CollectionsKt.arrayListOf(this.f81o, this.p));
            Unit unit6 = Unit.INSTANCE;
        }
        this.f81o.setImportantForAccessibility(1);
        Button button5 = this.f81o;
        com.appsamurai.storyly.localization.a aVar3 = this.i;
        int i5 = R.string.st_desc_poll_after_selection;
        Object[] objArr2 = new Object[2];
        com.appsamurai.storyly.data.s0 s0Var17 = this.A;
        if (s0Var17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var17 = null;
        }
        objArr2[0] = s0Var17.c;
        objArr2[1] = Integer.valueOf(iIntValue2);
        button5.setContentDescription(aVar3.a(i5, objArr2));
        this.p.setImportantForAccessibility(1);
        Button button6 = this.p;
        com.appsamurai.storyly.localization.a aVar4 = this.i;
        int i6 = R.string.st_desc_poll_after_selection;
        Object[] objArr3 = new Object[2];
        com.appsamurai.storyly.data.s0 s0Var18 = this.A;
        if (s0Var18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var18 = null;
        }
        objArr3[0] = s0Var18.d;
        objArr3[1] = Integer.valueOf(iIntValue3);
        button6.setContentDescription(aVar4.a(i6, objArr3));
        com.appsamurai.storyly.data.s0 s0Var19 = this.A;
        if (s0Var19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var19 = null;
        }
        if (!s0Var19.y) {
            int i7 = this.r / 2;
            FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(i7, this.s);
            int i8 = this.r / 2;
            int i9 = this.t / 2;
            Boolean bool = Boolean.FALSE;
            layoutParams6.leftMargin = (i8 + i9) - (!Intrinsics.areEqual(boolValueOf, bool) ? i7 : 0);
            layoutParams6.rightMargin = ((this.r / 2) - (this.t / 2)) - (!Intrinsics.areEqual(boolValueOf, bool) ? 0 : i7);
            Unit unit7 = Unit.INSTANCE;
            View view = this.n;
            a aVar5 = !Intrinsics.areEqual(boolValueOf, bool) ? a.ONLY_RIGHT : a.ONLY_LEFT;
            float height = getHeight() / 10.0f;
            com.appsamurai.storyly.data.s0 s0Var20 = this.A;
            if (s0Var20 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var20 = null;
            }
            view.setBackground(a(aVar5, height, s0Var20.b().a));
            FrameLayout frameLayout5 = this.m;
            if (frameLayout5 != null) {
                frameLayout5.addView(this.n, layoutParams6);
                Unit unit8 = Unit.INSTANCE;
            }
            FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(i7, this.s);
            FrameLayout frameLayout6 = this.m;
            if (frameLayout6 != null) {
                frameLayout6.addView(this.f81o, layoutParams7);
                Unit unit9 = Unit.INSTANCE;
            }
            Button button7 = this.f81o;
            button7.setBackgroundColor(0);
            button7.setGravity(17);
            button7.setTextAlignment(1);
            com.appsamurai.storyly.data.s0 s0Var21 = this.A;
            if (s0Var21 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var21 = null;
            }
            button7.setText(s0Var21.c);
            com.appsamurai.storyly.data.s0 s0Var22 = this.A;
            if (s0Var22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var22 = null;
            }
            button7.setTextColor(s0Var22.a().a);
            Unit unit10 = Unit.INSTANCE;
            FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(i7, this.s);
            layoutParams8.leftMargin = i7;
            Unit unit11 = Unit.INSTANCE;
            FrameLayout frameLayout7 = this.m;
            if (frameLayout7 != null) {
                frameLayout7.addView(this.p, layoutParams8);
                Unit unit12 = Unit.INSTANCE;
            }
            Button button8 = this.p;
            button8.setBackgroundColor(0);
            button8.setGravity(17);
            button8.setTextAlignment(1);
            com.appsamurai.storyly.data.s0 s0Var23 = this.A;
            if (s0Var23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var23 = null;
            }
            button8.setText(s0Var23.d);
            com.appsamurai.storyly.data.s0 s0Var24 = this.A;
            if (s0Var24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var2 = null;
            } else {
                s0Var2 = s0Var24;
            }
            button8.setTextColor(s0Var2.c().a);
            Unit unit13 = Unit.INSTANCE;
            return;
        }
        Pair<Spannable, Spannable> pairA2 = a(iIntValue2, iIntValue3);
        Spannable spannableComponent1 = pairA2.component1();
        Spannable spannableComponent2 = pairA2.component2();
        this.f81o.setText(spannableComponent1);
        this.p.setText(spannableComponent2);
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            this.n.setVisibility(4);
            this.p.setVisibility(4);
            this.f81o.setGravity(17);
            this.f81o.setTextAlignment(1);
            FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(this.r, this.s);
            FrameLayout frameLayout8 = this.m;
            if (frameLayout8 != null) {
                frameLayout8.addView(this.f81o, layoutParams9);
                Unit unit14 = Unit.INSTANCE;
                return;
            }
            return;
        }
        if (iOrdinal == 1) {
            this.n.setVisibility(4);
            this.f81o.setVisibility(4);
            this.p.setGravity(17);
            this.p.setTextAlignment(1);
            FrameLayout.LayoutParams layoutParams10 = new FrameLayout.LayoutParams(this.r, this.s);
            FrameLayout frameLayout9 = this.m;
            if (frameLayout9 != null) {
                frameLayout9.addView(this.p, layoutParams10);
                Unit unit15 = Unit.INSTANCE;
                return;
            }
            return;
        }
        if (iOrdinal == 2) {
            int i10 = this.s / 4;
            int i11 = this.r;
            int iMax = Math.max(i10, Math.min(i11 - i10, (int) (i11 * (iIntValue2 / 100.0f))));
            int iMax2 = (int) ((this.r * Math.max(25, Math.min(75, iIntValue2))) / 100.0f);
            int i12 = this.r;
            FrameLayout.LayoutParams layoutParams11 = new FrameLayout.LayoutParams(iMax, this.s);
            View view2 = this.n;
            a aVar6 = a.ONLY_LEFT;
            float f3 = this.s / 10.0f;
            com.appsamurai.storyly.data.s0 s0Var25 = this.A;
            if (s0Var25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var = null;
            } else {
                s0Var = s0Var25;
            }
            view2.setBackground(a(aVar6, f3, s0Var.b().a));
            FrameLayout frameLayout10 = this.m;
            if (frameLayout10 != null) {
                frameLayout10.addView(this.n, layoutParams11);
                Unit unit16 = Unit.INSTANCE;
            }
            FrameLayout.LayoutParams layoutParams12 = new FrameLayout.LayoutParams(iMax2, this.s);
            FrameLayout frameLayout11 = this.m;
            if (frameLayout11 != null) {
                frameLayout11.addView(this.f81o, layoutParams12);
                Unit unit17 = Unit.INSTANCE;
            }
            this.f81o.setGravity(17);
            this.f81o.setTextAlignment(1);
            FrameLayout.LayoutParams layoutParams13 = new FrameLayout.LayoutParams(i12 - iMax2, this.s);
            layoutParams13.leftMargin = iMax2;
            FrameLayout frameLayout12 = this.m;
            if (frameLayout12 != null) {
                frameLayout12.addView(this.p, layoutParams13);
                Unit unit18 = Unit.INSTANCE;
            }
            this.p.setGravity(17);
            this.p.setTextAlignment(1);
        }
    }

    public static final void a(c3 c3Var, View view) {
        Intrinsics.checkNotNullParameter(c3Var, "");
        String str = c3Var.getStorylyLayerItem$storyly_release().i;
        SharedPreferences pollSharedPreferences = c3Var.getPollSharedPreferences();
        Intrinsics.checkNotNullExpressionValue(pollSharedPreferences, "");
        SharedPreferences.Editor editorEdit = pollSharedPreferences.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        editorEdit.putBoolean(str, true);
        editorEdit.apply();
        c3Var.a(true, c3Var.s, view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, com.appsamurai.storyly.storylypresenter.storylylayer.c3$b] */
    /* JADX WARN: Type inference failed for: r4v4, types: [T, com.appsamurai.storyly.storylypresenter.storylylayer.c3$b] */
    /* JADX WARN: Type inference failed for: r6v29, types: [T, com.appsamurai.storyly.storylypresenter.storylylayer.c3$b] */
    public final void a(boolean z, int i2, View view) {
        Pair<Spannable, Spannable> pair;
        PropertyValuesHolder propertyValuesHolder;
        int i3;
        char c2;
        Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release = getOnUserReaction$storyly_release();
        com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.v;
        com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release = getStorylyLayerItem$storyly_release();
        com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release2 = getStorylyLayerItem$storyly_release();
        StoryComponent storyComponentA = storylyLayerItem$storyly_release2.j.a(storylyLayerItem$storyly_release2, !z ? 1 : 0);
        JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
        JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "activity", z ? "L" : CoreConstants.Wrapper.Type.REACT_NATIVE);
        Unit unit = Unit.INSTANCE;
        onUserReaction$storyly_release.invoke(aVar, storylyLayerItem$storyly_release, storyComponentA, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = b.BOTH;
        Pair<Integer, Integer> pairA = a(Boolean.valueOf(z));
        int iIntValue = pairA.component1().intValue();
        int iIntValue2 = pairA.component2().intValue();
        if (iIntValue2 == 100) {
            objectRef.element = b.ALL_RIGHT;
        }
        if (iIntValue == 100) {
            objectRef.element = b.ALL_LEFT;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        Pair<Spannable, Spannable> pairA2 = a(iIntValue, iIntValue2);
        this.f81o.setImportantForAccessibility(1);
        Button button = this.f81o;
        com.appsamurai.storyly.localization.a aVar2 = this.i;
        int i4 = R.string.st_desc_poll_after_selection;
        Object[] objArr = new Object[2];
        com.appsamurai.storyly.data.s0 s0Var = this.A;
        if (s0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var = null;
        }
        objArr[0] = s0Var.c;
        objArr[1] = Integer.valueOf(iIntValue);
        button.setContentDescription(aVar2.a(i4, objArr));
        this.p.setImportantForAccessibility(1);
        Button button2 = this.p;
        com.appsamurai.storyly.localization.a aVar3 = this.i;
        int i5 = R.string.st_desc_poll_after_selection;
        Object[] objArr2 = new Object[2];
        com.appsamurai.storyly.data.s0 s0Var2 = this.A;
        if (s0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var2 = null;
        }
        objArr2[0] = s0Var2.d;
        objArr2[1] = Integer.valueOf(iIntValue2);
        button2.setContentDescription(aVar3.a(i5, objArr2));
        if (view != null) {
            com.appsamurai.storyly.util.ui.n.a(view);
        }
        com.appsamurai.storyly.data.s0 s0Var3 = this.A;
        if (s0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var3 = null;
        }
        if (!s0Var3.y) {
            int i6 = -((int) Math.ceil(this.r * 0.5f));
            int[] iArr = new int[1];
            iArr[0] = this.n.getLeft() - (((this.r / 2) - (this.t / 2)) + (z ? i6 : 0));
            PropertyValuesHolder propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(TtmlNode.LEFT, iArr);
            int[] iArr2 = new int[1];
            int right = this.n.getRight();
            int i7 = this.r / 2;
            int i8 = this.t / 2;
            if (z) {
                i6 = 0;
            }
            iArr2[0] = ((right + i7) - i8) + i6;
            ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(this.n, propertyValuesHolderOfInt, PropertyValuesHolder.ofInt(TtmlNode.RIGHT, iArr2)).setDuration(400L);
            Intrinsics.checkNotNullExpressionValue(duration, "");
            arrayList.add(duration);
            animatorSet.addListener(new e(z, i2));
            animatorSet.playTogether(arrayList);
            animatorSet.setInterpolator(new DecelerateInterpolator());
            animatorSet.start();
            return;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("alpha", 1.0f, 0.0f);
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
        ObjectAnimator duration2 = ObjectAnimator.ofPropertyValuesHolder(this.f81o, propertyValuesHolderOfFloat).setDuration(400L);
        Intrinsics.checkNotNullExpressionValue(duration2, "");
        ObjectAnimator duration3 = ObjectAnimator.ofPropertyValuesHolder(this.p, propertyValuesHolderOfFloat).setDuration(400L);
        Intrinsics.checkNotNullExpressionValue(duration3, "");
        int iOrdinal = ((b) objectRef.element).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            pair = pairA2;
            propertyValuesHolder = propertyValuesHolderOfFloat2;
            i3 = 2;
            c2 = 1;
            ObjectAnimator duration4 = ObjectAnimator.ofPropertyValuesHolder(this.n, PropertyValuesHolder.ofInt(TtmlNode.LEFT, this.n.getLeft() - ((this.r / 2) - (this.t / 2))), PropertyValuesHolder.ofInt(TtmlNode.RIGHT, (this.n.getRight() + (this.r / 2)) - (this.t / 2))).setDuration(400L);
            Intrinsics.checkNotNullExpressionValue(duration4, "");
            arrayList.add(duration4);
        } else if (iOrdinal == 2) {
            PropertyValuesHolder propertyValuesHolderOfInt2 = PropertyValuesHolder.ofInt(TtmlNode.LEFT, this.n.getLeft() - ((this.r / 2) - (this.t / 2)));
            int i9 = this.s / 4;
            pair = pairA2;
            propertyValuesHolder = propertyValuesHolderOfFloat2;
            ObjectAnimator duration5 = ObjectAnimator.ofPropertyValuesHolder(this.n, propertyValuesHolderOfInt2, PropertyValuesHolder.ofInt(TtmlNode.RIGHT, Math.max(i9, Math.min(this.r - i9, ((this.n.getRight() + (this.r / 2)) - (this.t / 2)) + (-((int) Math.ceil((this.r * iIntValue2) / 100.0f))))))).setDuration(400L);
            Intrinsics.checkNotNullExpressionValue(duration5, "");
            arrayList.add(duration5);
            c2 = 1;
            i3 = 2;
        } else {
            pair = pairA2;
            propertyValuesHolder = propertyValuesHolderOfFloat2;
            c2 = 1;
            i3 = 2;
        }
        ObjectAnimator[] objectAnimatorArr = new ObjectAnimator[i3];
        objectAnimatorArr[0] = duration2;
        objectAnimatorArr[c2] = duration3;
        arrayList.addAll(CollectionsKt.listOf((Object[]) objectAnimatorArr));
        animatorSet.addListener(new f(objectRef, i2));
        animatorSet.playTogether(arrayList);
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.start();
        animatorSet.addListener(new d(propertyValuesHolder, 100L, objectRef, pair));
    }

    public final Pair<Spannable, Spannable> a(int i2, int i3) {
        float f2 = this.s;
        Lazy lazy = com.appsamurai.storyly.util.o.a;
        float f3 = f2 / (Resources.getSystem().getDisplayMetrics().densityDpi / 160.0f);
        float f4 = (f3 - (f3 / 10.0f)) / 4.0f;
        this.p.setTextSize(1, f4);
        this.f81o.setTextSize(1, f4);
        StringBuilder sb = new StringBuilder();
        com.appsamurai.storyly.data.s0 s0Var = this.A;
        com.appsamurai.storyly.data.s0 s0Var2 = null;
        if (s0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var = null;
        }
        sb.append(s0Var.c);
        sb.append('\n');
        sb.append(i2);
        sb.append('%');
        SpannableString spannableString = new SpannableString(sb.toString());
        RelativeSizeSpan relativeSizeSpan = new RelativeSizeSpan(this.u);
        com.appsamurai.storyly.data.s0 s0Var3 = this.A;
        if (s0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var3 = null;
        }
        spannableString.setSpan(relativeSizeSpan, s0Var3.c.length() + 1, spannableString.length() - 1, 0);
        spannableString.setSpan(new RelativeSizeSpan(this.v), spannableString.length() - 1, spannableString.length(), 0);
        com.appsamurai.storyly.data.s0 s0Var4 = this.A;
        if (s0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var4 = null;
        }
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(s0Var4.a().a);
        com.appsamurai.storyly.data.s0 s0Var5 = this.A;
        if (s0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var5 = null;
        }
        spannableString.setSpan(foregroundColorSpan, 0, s0Var5.c.length(), 0);
        com.appsamurai.storyly.data.s0 s0Var6 = this.A;
        if (s0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var6 = null;
        }
        com.appsamurai.storyly.data.f fVarD = s0Var6.r;
        if (fVarD == null) {
            fVarD = s0Var6.d();
        }
        ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(fVarD.a);
        com.appsamurai.storyly.data.s0 s0Var7 = this.A;
        if (s0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var7 = null;
        }
        spannableString.setSpan(foregroundColorSpan2, s0Var7.c.length() + 1, spannableString.length(), 0);
        StringBuilder sb2 = new StringBuilder();
        com.appsamurai.storyly.data.s0 s0Var8 = this.A;
        if (s0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var8 = null;
        }
        sb2.append(s0Var8.d);
        sb2.append('\n');
        sb2.append(i3);
        sb2.append('%');
        SpannableString spannableString2 = new SpannableString(sb2.toString());
        RelativeSizeSpan relativeSizeSpan2 = new RelativeSizeSpan(this.u);
        com.appsamurai.storyly.data.s0 s0Var9 = this.A;
        if (s0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var9 = null;
        }
        spannableString2.setSpan(relativeSizeSpan2, s0Var9.d.length() + 1, spannableString2.length() - 1, 0);
        spannableString2.setSpan(new RelativeSizeSpan(this.v), spannableString2.length() - 1, spannableString2.length(), 0);
        com.appsamurai.storyly.data.s0 s0Var10 = this.A;
        if (s0Var10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var10 = null;
        }
        ForegroundColorSpan foregroundColorSpan3 = new ForegroundColorSpan(s0Var10.c().a);
        com.appsamurai.storyly.data.s0 s0Var11 = this.A;
        if (s0Var11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var11 = null;
        }
        spannableString2.setSpan(foregroundColorSpan3, 0, s0Var11.d.length(), 0);
        com.appsamurai.storyly.data.s0 s0Var12 = this.A;
        if (s0Var12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            s0Var12 = null;
        }
        com.appsamurai.storyly.data.f fVarD2 = s0Var12.r;
        if (fVarD2 == null) {
            fVarD2 = s0Var12.d();
        }
        ForegroundColorSpan foregroundColorSpan4 = new ForegroundColorSpan(fVarD2.a);
        com.appsamurai.storyly.data.s0 s0Var13 = this.A;
        if (s0Var13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            s0Var2 = s0Var13;
        }
        spannableString2.setSpan(foregroundColorSpan4, s0Var2.d.length() + 1, spannableString2.length(), 0);
        return new Pair<>(spannableString, spannableString2);
    }

    public final Pair<Integer, Integer> a(Boolean bool) {
        int i2;
        int i3;
        com.appsamurai.storyly.data.s0 s0Var = null;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            com.appsamurai.storyly.data.s0 s0Var2 = this.A;
            if (s0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var2 = null;
            }
            i2 = s0Var2.a + 1;
        } else {
            com.appsamurai.storyly.data.s0 s0Var3 = this.A;
            if (s0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                s0Var3 = null;
            }
            i2 = s0Var3.a;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            com.appsamurai.storyly.data.s0 s0Var4 = this.A;
            if (s0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                s0Var = s0Var4;
            }
            i3 = s0Var.b + 1;
        } else {
            com.appsamurai.storyly.data.s0 s0Var5 = this.A;
            if (s0Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                s0Var = s0Var5;
            }
            i3 = s0Var.b;
        }
        int i4 = i2 + i3;
        if (i4 == 0) {
            return new Pair<>(50, 50);
        }
        float f2 = i4;
        int iCeil = (int) Math.ceil((i2 / f2) * 100.0f);
        int iCeil2 = (int) Math.ceil((i3 / f2) * 100.0f);
        if (iCeil < iCeil2) {
            iCeil2 = 100 - iCeil;
        } else {
            iCeil = 100 - iCeil2;
        }
        return new Pair<>(Integer.valueOf(iCeil), Integer.valueOf(iCeil2));
    }

    public final Drawable a(a aVar, float f2, int i2) {
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.st_rectangle_shape_drawable);
        if (drawableColorUtilsCompanion != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) ((GradientDrawable) drawableColorUtilsCompanion).mutate();
            gradientDrawable.setColor(i2);
            float fApplyDimension = TypedValue.applyDimension(1, f2, getContext().getResources().getDisplayMetrics());
            int i3 = c.$EnumSwitchMapping$1[aVar.ordinal()];
            if (i3 == 1) {
                gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
            } else if (i3 == 2) {
                gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, 0.0f, 0.0f, 0.0f, 0.0f, fApplyDimension, fApplyDimension});
            } else if (i3 == 3) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, 0.0f, 0.0f});
            }
            return gradientDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.z = function5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$3$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m668x8a37253f(View view) {
        Callback.onClick_enter(view);
        try {
            b(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$2$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m667x96a7a0fe(View view) {
        Callback.onClick_enter(view);
        try {
            a(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$1$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m666xa3181cbd(c3 c3Var, View view) {
        Callback.onClick_enter(view);
        try {
            b(c3Var, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m665xaf88987c(c3 c3Var, View view) {
        Callback.onClick_enter(view);
        try {
            a(c3Var, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    public static final class g implements View.OnClickListener {
        public static final g a = new g();

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Callback.onClick_enter(view);
            try {
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public static final class h implements View.OnClickListener {
        public static final h a = new h();

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Callback.onClick_enter(view);
            try {
            } finally {
                Callback.onClick_exit();
            }
        }
    }

    public final /* synthetic */ class c {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[b.values().length];
            iArr[0] = 1;
            iArr[2] = 2;
            iArr[1] = 3;
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[a.values().length];
            iArr2[0] = 1;
            iArr2[1] = 2;
            iArr2[2] = 3;
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final class j extends Lambda implements Function0<STRCardView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final STRCardView invoke() {
            STRCardView sTRCardView = new STRCardView(this.a, null, 2, null);
            sTRCardView.setCardBackgroundColor(0);
            sTRCardView.setCardElevation(0.0f);
            return sTRCardView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class k extends Lambda implements Function0<SharedPreferences> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.a.getSharedPreferences("stryly-poll-results", 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class l extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class m extends Lambda implements Function0<View> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return new View(this.a);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(Context context) {
            super(0);
            this.a = context;
        }
    }
}
