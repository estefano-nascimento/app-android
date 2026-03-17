package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewGroupKt;
import androidx.emoji2.text.EmojiCompat;
import androidx.emoji2.widget.EmojiTextView;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.badge.BadgeDrawable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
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
import kotlin.random.Random;
import kotlin.sequences.SequencesKt;
import kotlinx.serialization.json.JsonElementBuildersKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectBuilder;

/* JADX INFO: loaded from: classes4.dex */
public final class q extends b3 {
    public final STRConfig h;
    public final List<EmojiTextView> i;
    public float j;
    public String k;
    public List<TextView> l;
    public List<AppCompatTextView> m;
    public AnimatorSet n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.appsamurai.storyly.data.g0 f97o;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> p;
    public final Lazy q;
    public final Lazy r;

    public static final class c implements Animator.AnimatorListener {
        public c() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            q.this.setEmojisClickable(true);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static final class d implements Animator.AnimatorListener {
        public d() {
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
            q.this.setEmojisClickable(false);
        }
    }

    public static final class e implements Animator.AnimatorListener {
        public final /* synthetic */ EmojiTextView a;
        public final /* synthetic */ q b;

        public e(EmojiTextView emojiTextView, q qVar) {
            this.a = emojiTextView;
            this.b = qVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            this.a.setScaleX(1.0f);
            this.a.setScaleY(1.0f);
            this.a.setY(this.b.getSafeFrame$storyly_release().a());
            this.a.setAlpha(1.0f);
            this.a.setVisibility(4);
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
        }
    }

    public static final class f implements Animator.AnimatorListener {
        public final /* synthetic */ EmojiTextView a;

        public f(EmojiTextView emojiTextView) {
            this.a = emojiTextView;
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
            float fNextDouble = (float) Random.INSTANCE.nextDouble(1.0d, 3.0d);
            this.a.setScaleX(fNextDouble);
            this.a.setScaleY(fNextDouble);
            this.a.setVisibility(0);
        }
    }

    public static final class g implements Animator.AnimatorListener {
        public final /* synthetic */ GradientDrawable a;
        public final /* synthetic */ int b;
        public final /* synthetic */ q c;

        public g(GradientDrawable gradientDrawable, int i, q qVar) {
            this.a = gradientDrawable;
            this.b = i;
            this.c = qVar;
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
            GradientDrawable gradientDrawable = this.a;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(this.b);
            }
            GradientDrawable gradientDrawable2 = this.a;
            if (gradientDrawable2 != null) {
                int iCeil = (int) Math.ceil(this.c.getButtonBorderSize());
                com.appsamurai.storyly.data.g0 g0Var = this.c.f97o;
                if (g0Var == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var = null;
                }
                gradientDrawable2.setStroke(iCeil, g0Var.b().a);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, STRConfig sTRConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.h = sTRConfig;
        this.i = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.q = LazyKt.lazy(new a(context));
        this.r = LazyKt.lazy(new b(context));
        com.appsamurai.storyly.util.ui.n.b(this);
        setClipChildren(false);
        setClipToPadding(false);
    }

    public static final void b(ArgbEvaluator argbEvaluator, int i, int i2, GradientDrawable gradientDrawable, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(argbEvaluator, "");
        Object objEvaluate = argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(i), Integer.valueOf(i2));
        if (objEvaluate == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        int iIntValue = ((Integer) objEvaluate).intValue();
        if (gradientDrawable != null) {
            gradientDrawable.setColor(iIntValue);
        }
    }

    private final float getButtonAnimatedHeight() {
        com.appsamurai.storyly.data.g0 g0Var = this.f97o;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var = null;
        }
        return this.j * (g0Var.i ? 1.25f : 1.0f);
    }

    private final SharedPreferences getEmojiSelectionSharedPreferences() {
        return (SharedPreferences) this.q.getValue();
    }

    private final LinearLayout getEmojiView() {
        return (LinearLayout) this.r.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setEmojisClickable(boolean z) {
        Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(getEmojiView()).iterator();
        while (it.hasNext()) {
            it.next().setClickable(z);
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void d() {
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.n;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        if (this.k == null) {
            setVisibility(4);
            Iterator<View> it = ViewGroupKt.IsEnabledMessageCompanion(getEmojiView()).iterator();
            while (it.hasNext()) {
                Drawable background = it.next().getBackground();
                GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
                if (gradientDrawable != null) {
                    gradientDrawable.setColor(0);
                }
                if (gradientDrawable != null) {
                    gradientDrawable.setStroke(0, 0);
                }
            }
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        getEmojiView().removeAllViews();
        removeAllViews();
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            removeView((EmojiTextView) it.next());
        }
        this.i.clear();
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.p;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void h() {
        setVisibility(0);
        if (this.k == null) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            for (View view : ViewGroupKt.IsEnabledMessageCompanion(getEmojiView())) {
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                View view2 = view;
                AnimatorSet animatorSetA = a(view2, i);
                animatorSetA.addListener(new r(this, view2));
                arrayList.add(animatorSetA);
                i++;
            }
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList2.add((Animator) arrayList.get(i2 % 2 == 0 ? i2 / 2 : (arrayList.size() - (i2 / 2)) - 1));
            }
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setStartDelay(200L);
            Unit unit = Unit.INSTANCE;
            this.n = animatorSet;
            animatorSet.playSequentially(arrayList2);
            AnimatorSet animatorSet2 = this.n;
            if (animatorSet2 != null) {
                animatorSet2.start();
            }
        }
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.g0 g0Var = p0Var instanceof com.appsamurai.storyly.data.g0 ? (com.appsamurai.storyly.data.g0) p0Var : null;
        if (g0Var == null) {
            return;
        }
        this.f97o = g0Var;
        setStorylyLayerItem$storyly_release(q0Var);
        setRotation(q0Var.h);
        getOnLayerLoad$storyly_release().invoke();
    }

    public final List<Integer> b(String str) {
        Unit unit;
        Integer num;
        com.appsamurai.storyly.data.g0 g0Var = this.f97o;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var = null;
        }
        Map<String, Integer> map = g0Var.g;
        if (map == null) {
            return null;
        }
        com.appsamurai.storyly.data.g0 g0Var2 = this.f97o;
        if (g0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var2 = null;
        }
        Map<String, Integer> map2 = g0Var2.g;
        if (map2 != null) {
            int size = map2.size();
            com.appsamurai.storyly.data.g0 g0Var3 = this.f97o;
            if (g0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var3 = null;
            }
            if (size == g0Var3.a.size()) {
                ArrayList arrayList = new ArrayList();
                com.appsamurai.storyly.data.g0 g0Var4 = this.f97o;
                if (g0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var4 = null;
                }
                int iSumOfInt = !g0Var4.h ? CollectionsKt.sumOfInt(map.values()) + 1 : CollectionsKt.sumOfInt(map.values());
                com.appsamurai.storyly.data.g0 g0Var5 = this.f97o;
                if (g0Var5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var5 = null;
                }
                for (String str2 : g0Var5.a) {
                    com.appsamurai.storyly.data.g0 g0Var6 = this.f97o;
                    if (g0Var6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        g0Var6 = null;
                    }
                    Map<String, Integer> map3 = g0Var6.g;
                    if (map3 == null) {
                        num = null;
                    } else {
                        Integer num2 = map3.get(str2);
                        if (num2 == null) {
                            return null;
                        }
                        num = num2;
                    }
                    if (num != null) {
                        int iIntValue = num.intValue();
                        if (iSumOfInt == 0) {
                            arrayList.add(Integer.valueOf((int) Math.ceil(100.0d / ((double) map.size()))));
                        } else {
                            if (Intrinsics.areEqual(str, str2)) {
                                iIntValue++;
                            }
                            arrayList.add(Integer.valueOf((int) Math.ceil((iIntValue / iSumOfInt) * 100.0f)));
                        }
                    }
                }
                while (CollectionsKt.sumOfInt(arrayList) != 100) {
                    Integer num3 = (Integer) CollectionsKt.maxOrNull((Iterable) arrayList);
                    if (num3 == null) {
                        unit = null;
                    } else {
                        int iIntValue2 = num3.intValue();
                        arrayList.set(arrayList.indexOf(Integer.valueOf(iIntValue2)), Integer.valueOf(100 - (CollectionsKt.sumOfInt(arrayList) - iIntValue2)));
                        unit = Unit.INSTANCE;
                    }
                    if (unit == null) {
                        return null;
                    }
                }
                return arrayList;
            }
        }
        return null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(com.appsamurai.storyly.storylypresenter.storylylayer.f fVar) {
        List<Integer> listB;
        Intrinsics.checkNotNullParameter(fVar, "");
        e();
        float fB = fVar.b();
        float fA = fVar.a();
        this.j = (getStorylyLayerItem$storyly_release().e * fA) / 100.0f;
        com.appsamurai.storyly.data.g0 g0Var = this.f97o;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var = null;
        }
        float size = g0Var.a.size() * (getButtonAnimatedHeight() + getSpacingForButtons());
        float f2 = this.j * 1.1428f;
        float buttonAnimatedHeight = getButtonAnimatedHeight();
        com.appsamurai.storyly.data.g0 g0Var2 = this.f97o;
        if (g0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var2 = null;
        }
        float size2 = g0Var2.a.size();
        float f3 = this.j;
        float spacingForButtons = getSpacingForButtons();
        boolean z = getStorylyLayerItem$storyly_release().h == 0.0f;
        if (z) {
            size = size2 * (f3 + spacingForButtons);
        }
        if (z) {
            f2 = buttonAnimatedHeight * 1.1428f;
        }
        float buttonBorderSize = (this.j * 0.07139999f) + getButtonBorderSize();
        float buttonAnimatedHeight2 = getButtonAnimatedHeight();
        if (!z) {
            buttonBorderSize = buttonAnimatedHeight2 * 0.07139999f;
        }
        float buttonAnimatedHeight3 = getButtonAnimatedHeight() * 0.07139999f;
        float buttonBorderSize2 = -buttonBorderSize;
        if (!z) {
            buttonBorderSize2 = (buttonBorderSize2 + (buttonAnimatedHeight3 * 2.0f)) - getButtonBorderSize();
        }
        float f4 = z ? -buttonAnimatedHeight3 : buttonAnimatedHeight3 - (buttonBorderSize * 2.0f);
        getEmojiView().setGravity(z ? 48 : 16);
        String str = getStorylyLayerItem$storyly_release().i;
        this.k = getEmojiSelectionSharedPreferences().contains(str) ? getEmojiSelectionSharedPreferences().getString(str, "") : null;
        com.appsamurai.storyly.data.g0 g0Var3 = this.f97o;
        if (g0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var3 = null;
        }
        int i = 4;
        if (g0Var3.i && (listB = b((String) null)) != null) {
            int i2 = 0;
            for (Object obj : listB) {
                if (i2 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) this.j, (int) getClickedNumberFontSize());
                layoutParams.topMargin = (int) getSpacing();
                TextView textView = new TextView(getContext());
                textView.setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
                textView.setTextAlignment(i);
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                com.appsamurai.storyly.data.g0 g0Var4 = this.f97o;
                if (g0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var4 = null;
                }
                textView.setTextColor(g0Var4.e().a);
                textView.setTextSize(0, getClickedNumberFontSize());
                textView.setLayoutParams(layoutParams);
                StringBuilder sb = new StringBuilder();
                Integer num = (Integer) com.appsamurai.storyly.util.f.a(listB, Integer.valueOf(i2));
                sb.append(num == null ? 0 : num.intValue());
                sb.append('%');
                textView.setText(sb.toString());
                this.l.add(textView);
                i2++;
                i = 4;
            }
        }
        int iRoundToInt = MathKt.roundToInt(fB);
        int iRoundToInt2 = MathKt.roundToInt(fA);
        float f5 = iRoundToInt / 20.0f;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 0;
            EmojiTextView emojiTextView = new EmojiTextView(getContext());
            emojiTextView.setTextColor(-16777216);
            emojiTextView.setLayoutParams(layoutParams2);
            emojiTextView.setBackgroundColor(0);
            emojiTextView.setY(iRoundToInt2);
            emojiTextView.setX(i3 * f5);
            emojiTextView.setVisibility(4);
            emojiTextView.setZ(getZ());
            this.i.add(emojiTextView);
            emojiTextView.setElevation(1.0f);
            ViewParent parent = getParent();
            FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (frameLayout != null) {
                frameLayout.addView(emojiTextView);
            }
            if (i4 >= 20) {
                break;
            } else {
                i3 = i4;
            }
        }
        a(getStorylyLayerItem$storyly_release().h);
        LinearLayout emojiView = getEmojiView();
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (size - (buttonBorderSize * 2.0f)), (int) (f2 - (2.0f * buttonAnimatedHeight3)));
        layoutParams3.topMargin = (int) buttonAnimatedHeight3;
        layoutParams3.setMarginStart((int) buttonBorderSize);
        layoutParams3.gravity = BadgeDrawable.TOP_START;
        Unit unit = Unit.INSTANCE;
        addView(emojiView, layoutParams3);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) size, (int) f2);
        a(layoutParams4, getStorylyLayerItem$storyly_release().a().x, getStorylyLayerItem$storyly_release().a().y, fVar.c() + buttonBorderSize2, fVar.d() + f4);
        setLayoutParams(layoutParams4);
        setClickable(true);
        com.appsamurai.storyly.data.g0 g0Var5 = this.f97o;
        if (g0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var5 = null;
        }
        if (g0Var5.h || this.k != null) {
            com.appsamurai.storyly.data.g0 g0Var6 = this.f97o;
            if (g0Var6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var6 = null;
            }
            a(g0Var6.h ? null : this.k, true);
        }
    }

    public final ValueAnimator b(final View view, float f2, long j) {
        int[] iArr = new int[2];
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        iArr[0] = marginLayoutParams != null ? marginLayoutParams.rightMargin : 0;
        iArr[1] = (int) f2;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.q$$ExternalSyntheticLambda6
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q.b(view, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    public static final void b(View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(view, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            int iIntValue = ((Integer) animatedValue).intValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.rightMargin = iIntValue;
            }
            view.requestLayout();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public final void c(String str) {
        Iterator<T> it = this.i.iterator();
        while (it.hasNext()) {
            ((EmojiTextView) it.next()).setText(EmojiCompat.IsEnabledMessageCompanion().ColorUtilsCompanion(str));
        }
        ArrayList arrayList = new ArrayList(20);
        for (int i = 0; i < 20; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        Collections.shuffle(arrayList);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new DecelerateInterpolator());
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (it2.hasNext()) {
            EmojiTextView emojiTextView = this.i.get(((Number) it2.next()).intValue());
            ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(emojiTextView, PropertyValuesHolder.ofFloat((Property<?, Float>) FrameLayout.TRANSLATION_Y, getSafeFrame$storyly_release().a() / 2.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) FrameLayout.ALPHA, 0.0f)).setDuration(1500L);
            Intrinsics.checkNotNullExpressionValue(duration, "");
            duration.addListener(new e(emojiTextView, this));
            duration.addListener(new f(emojiTextView));
            duration.setStartDelay(i2 * 75);
            arrayList2.add(duration);
            i2++;
        }
        animatorSet.addListener(new d());
        animatorSet.addListener(new c());
        animatorSet.playTogether(arrayList2);
        animatorSet.start();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(float r12) {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsamurai.storyly.storylypresenter.storylylayer.q.a(float):void");
    }

    public final void a(String str, String str2) {
        SharedPreferences emojiSelectionSharedPreferences = getEmojiSelectionSharedPreferences();
        Intrinsics.checkNotNullExpressionValue(emojiSelectionSharedPreferences, "");
        SharedPreferences.Editor editorEdit = emojiSelectionSharedPreferences.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "");
        if (str2 != null) {
            editorEdit.putString(str, str2);
        } else {
            editorEdit.remove(str);
        }
        editorEdit.apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(q qVar, String str, View view) {
        long j;
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        ObjectAnimator objectAnimator3;
        ObjectAnimator objectAnimator4;
        Integer num;
        AnimatorSet animatorSet;
        long j2;
        ArrayList arrayList;
        int i;
        TextView textView;
        Intrinsics.checkNotNullParameter(qVar, "");
        Intrinsics.checkNotNullParameter(str, "");
        String str2 = qVar.k;
        char c2 = 0;
        com.appsamurai.storyly.data.g0 g0Var = null;
        if (str2 == null) {
            Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release = qVar.getOnUserReaction$storyly_release();
            com.appsamurai.storyly.analytics.a aVar = com.appsamurai.storyly.analytics.a.u;
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release = qVar.getStorylyLayerItem$storyly_release();
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release2 = qVar.getStorylyLayerItem$storyly_release();
            com.appsamurai.storyly.data.g0 g0Var2 = qVar.f97o;
            if (g0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                g0Var = g0Var2;
            }
            StoryComponent storyComponentA = storylyLayerItem$storyly_release2.j.a(storylyLayerItem$storyly_release2, g0Var.a.indexOf(str));
            JsonObjectBuilder jsonObjectBuilder = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder, "activity", str);
            Unit unit = Unit.INSTANCE;
            onUserReaction$storyly_release.invoke(aVar, storylyLayerItem$storyly_release, storyComponentA, new JsonObject(jsonObjectBuilder.IsEnabledMessageCompanion), null);
            qVar.a(str, false);
        } else {
            if (Intrinsics.areEqual(str2, str)) {
                Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release2 = qVar.getOnUserReaction$storyly_release();
                com.appsamurai.storyly.analytics.a aVar2 = com.appsamurai.storyly.analytics.a.u;
                com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release3 = qVar.getStorylyLayerItem$storyly_release();
                com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release4 = qVar.getStorylyLayerItem$storyly_release();
                com.appsamurai.storyly.data.g0 g0Var3 = qVar.f97o;
                if (g0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var3 = null;
                }
                StoryComponent storyComponentA2 = storylyLayerItem$storyly_release4.j.a(storylyLayerItem$storyly_release4, g0Var3.a.indexOf(str));
                JsonObjectBuilder jsonObjectBuilder2 = new JsonObjectBuilder();
                JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder2, "activity", null);
                Unit unit2 = Unit.INSTANCE;
                onUserReaction$storyly_release2.invoke(aVar2, storylyLayerItem$storyly_release3, storyComponentA2, new JsonObject(jsonObjectBuilder2.IsEnabledMessageCompanion), null);
                com.appsamurai.storyly.data.g0 g0Var4 = qVar.f97o;
                if (g0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var4 = null;
                }
                int i2 = g0Var4.a().a;
                com.appsamurai.storyly.data.g0 g0Var5 = qVar.f97o;
                if (g0Var5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var5 = null;
                }
                int i3 = g0Var5.c().a;
                com.appsamurai.storyly.data.g0 g0Var6 = qVar.f97o;
                if (g0Var6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var6 = null;
                }
                int iIndexOf = CollectionsKt.indexOf((List<? extends String>) g0Var6.a, qVar.k);
                qVar.a(qVar.getStorylyLayerItem$storyly_release().i, (String) null);
                for (View view2 : ViewGroupKt.IsEnabledMessageCompanion(qVar.getEmojiView())) {
                    int iIndexOf2 = SequencesKt.indexOf(ViewGroupKt.IsEnabledMessageCompanion(qVar.getEmojiView()), view2);
                    com.appsamurai.storyly.data.g0 g0Var7 = qVar.f97o;
                    if (g0Var7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("storylyLayer");
                        g0Var7 = g0Var;
                    }
                    if (g0Var7.i && (textView = (TextView) com.appsamurai.storyly.util.f.a(qVar.l, Integer.valueOf(iIndexOf2))) != null) {
                        ((LinearLayout) view2).removeView(textView);
                    }
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.setInterpolator(new DecelerateInterpolator());
                    ArrayList arrayList2 = new ArrayList();
                    float[] fArr = new float[2];
                    fArr[c2] = view2.getScaleY();
                    fArr[1] = 1.0f;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "scaleY", fArr);
                    if (objectAnimatorOfFloat == null) {
                        animatorSet = animatorSet2;
                        objectAnimatorOfFloat = null;
                    } else {
                        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                        animatorSet = animatorSet2;
                        objectAnimatorOfFloat.setDuration(300L);
                    }
                    if (objectAnimatorOfFloat != null) {
                        arrayList2.add(objectAnimatorOfFloat);
                    }
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "scaleX", view2.getScaleX(), 1.0f);
                    if (objectAnimatorOfFloat2 == null) {
                        objectAnimatorOfFloat2 = null;
                        j2 = 300;
                    } else {
                        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                        j2 = 300;
                        objectAnimatorOfFloat2.setDuration(300L);
                    }
                    if (objectAnimatorOfFloat2 != null) {
                        arrayList2.add(objectAnimatorOfFloat2);
                    }
                    arrayList2.add(qVar.a(view2, qVar.j, j2));
                    if (qVar.getStorylyLayerItem$storyly_release().h != 0.0f) {
                        arrayList2.add(qVar.b(view2, qVar.getSpacingForButtons(), j2));
                        if (Intrinsics.areEqual(view2, SequencesKt.first(ViewGroupKt.IsEnabledMessageCompanion(qVar.getEmojiView())))) {
                            arrayList2.add(qVar.c(view2, qVar.j, j2));
                        }
                    }
                    if (iIndexOf2 == iIndexOf) {
                        arrayList = arrayList2;
                        i = i3;
                        arrayList.add(qVar.a(view2, i3, i2, 300L));
                    } else {
                        arrayList = arrayList2;
                        i = i3;
                    }
                    AnimatorSet animatorSet3 = animatorSet;
                    animatorSet3.addListener(new p(qVar));
                    animatorSet3.addListener(new o(qVar));
                    animatorSet3.playTogether(arrayList);
                    animatorSet3.start();
                    i3 = i;
                    c2 = 0;
                    g0Var = null;
                }
                qVar.k = g0Var;
                return;
            }
            Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> onUserReaction$storyly_release3 = qVar.getOnUserReaction$storyly_release();
            com.appsamurai.storyly.analytics.a aVar3 = com.appsamurai.storyly.analytics.a.u;
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release5 = qVar.getStorylyLayerItem$storyly_release();
            com.appsamurai.storyly.data.q0 storylyLayerItem$storyly_release6 = qVar.getStorylyLayerItem$storyly_release();
            com.appsamurai.storyly.data.g0 g0Var8 = qVar.f97o;
            if (g0Var8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var8 = null;
            }
            StoryComponent storyComponentA3 = storylyLayerItem$storyly_release6.j.a(storylyLayerItem$storyly_release6, g0Var8.a.indexOf(str));
            JsonObjectBuilder jsonObjectBuilder3 = new JsonObjectBuilder();
            JsonElementBuildersKt.IsEnabledMessageCompanion(jsonObjectBuilder3, "activity", str);
            Unit unit3 = Unit.INSTANCE;
            onUserReaction$storyly_release3.invoke(aVar3, storylyLayerItem$storyly_release5, storyComponentA3, new JsonObject(jsonObjectBuilder3.IsEnabledMessageCompanion), null);
            com.appsamurai.storyly.data.g0 g0Var9 = qVar.f97o;
            if (g0Var9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var9 = null;
            }
            int i4 = g0Var9.a().a;
            com.appsamurai.storyly.data.g0 g0Var10 = qVar.f97o;
            if (g0Var10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var10 = null;
            }
            int i5 = g0Var10.c().a;
            com.appsamurai.storyly.data.g0 g0Var11 = qVar.f97o;
            if (g0Var11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var11 = null;
            }
            int iIndexOf3 = CollectionsKt.indexOf((List<? extends String>) g0Var11.a, qVar.k);
            List<Integer> listB = qVar.b(str);
            com.appsamurai.storyly.data.g0 g0Var12 = qVar.f97o;
            if (g0Var12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var12 = null;
            }
            if (g0Var12.i) {
                int i6 = 0;
                for (Object obj : qVar.l) {
                    if (i6 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    TextView textView2 = (TextView) obj;
                    StringBuilder sb = new StringBuilder();
                    sb.append((listB == null || (num = (Integer) com.appsamurai.storyly.util.f.a(listB, Integer.valueOf(i6))) == null) ? 0 : num.intValue());
                    sb.append('%');
                    textView2.setText(sb.toString());
                    i6++;
                }
            }
            qVar.a(qVar.getStorylyLayerItem$storyly_release().i, str);
            qVar.c(str);
            for (View view3 : ViewGroupKt.IsEnabledMessageCompanion(qVar.getEmojiView())) {
                int iIndexOf4 = SequencesKt.indexOf(ViewGroupKt.IsEnabledMessageCompanion(qVar.getEmojiView()), view3);
                AnimatorSet animatorSet4 = new AnimatorSet();
                animatorSet4.setInterpolator(new DecelerateInterpolator());
                com.appsamurai.storyly.data.g0 g0Var13 = qVar.f97o;
                if (g0Var13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var13 = null;
                }
                if (iIndexOf4 == g0Var13.a.indexOf(str)) {
                    int i7 = i5;
                    int i8 = iIndexOf3;
                    ValueAnimator valueAnimatorA = qVar.a(view3, i4, i5, 300L);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view3, "scaleY", view3.getScaleY(), 1.1428f);
                    if (objectAnimatorOfFloat3 == null) {
                        j = 300;
                        objectAnimator = null;
                    } else {
                        objectAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
                        j = 300;
                        objectAnimatorOfFloat3.setDuration(300L);
                        objectAnimator = objectAnimatorOfFloat3;
                    }
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view3, "scaleX", view3.getScaleX(), 1.1428f);
                    if (objectAnimatorOfFloat4 == null) {
                        objectAnimator2 = null;
                    } else {
                        objectAnimatorOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
                        objectAnimatorOfFloat4.setDuration(j);
                        objectAnimator2 = objectAnimatorOfFloat4;
                    }
                    View view4 = (View) SequencesKt.elementAt(ViewGroupKt.IsEnabledMessageCompanion(qVar.getEmojiView()), i8);
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view4, "scaleY", view4.getScaleY(), 1.0f);
                    if (objectAnimatorOfFloat5 == null) {
                        objectAnimator3 = null;
                    } else {
                        objectAnimatorOfFloat5.setInterpolator(new AccelerateDecelerateInterpolator());
                        objectAnimatorOfFloat5.setDuration(j);
                        objectAnimator3 = objectAnimatorOfFloat5;
                    }
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view4, "scaleX", view4.getScaleX(), 1.0f);
                    if (objectAnimatorOfFloat6 == null) {
                        objectAnimator4 = null;
                    } else {
                        objectAnimatorOfFloat6.setInterpolator(new AccelerateDecelerateInterpolator());
                        objectAnimatorOfFloat6.setDuration(j);
                        objectAnimator4 = objectAnimatorOfFloat6;
                    }
                    animatorSet4.playTogether(objectAnimator, objectAnimator2, objectAnimator3, objectAnimator4, qVar.a(view4, i7, i4, 300L), valueAnimatorA);
                    animatorSet4.start();
                    i5 = i7;
                    iIndexOf3 = i8;
                }
            }
        }
        qVar.k = str;
    }

    public static final void c(ArgbEvaluator argbEvaluator, int i, int i2, GradientDrawable gradientDrawable, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(argbEvaluator, "");
        Object objEvaluate = argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(i), Integer.valueOf(i2));
        if (objEvaluate == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        int iIntValue = ((Integer) objEvaluate).intValue();
        if (gradientDrawable != null) {
            gradientDrawable.setColor(iIntValue);
        }
    }

    public final ValueAnimator c(final View view, float f2, long j) {
        int[] iArr = new int[2];
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            layoutParams = null;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        iArr[0] = marginLayoutParams != null ? marginLayoutParams.leftMargin : 0;
        iArr[1] = (int) ((f2 - this.j) / 2.0f);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iArr);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.q$$ExternalSyntheticLambda1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q.c(view, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    public static final void c(View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(view, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            int iIntValue = ((Integer) animatedValue).intValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = iIntValue;
            }
            view.requestLayout();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public final void a(String str, boolean z) {
        AnimatorSet animatorSet;
        Iterator<View> it;
        ArrayList arrayList;
        Integer num;
        TextView textView;
        String str2 = str;
        float buttonAnimatedHeight = getButtonAnimatedHeight();
        float spacingForButtons = getSpacingForButtons();
        float f2 = this.j;
        long j = z ? 0L : 300L;
        if (!z && str2 != null) {
            c(str);
        }
        a(getStorylyLayerItem$storyly_release().i, str2);
        for (Iterator<View> it2 = ViewGroupKt.IsEnabledMessageCompanion(getEmojiView()).iterator(); it2.hasNext(); it2 = it) {
            View next = it2.next();
            int iIndexOf = SequencesKt.indexOf(ViewGroupKt.IsEnabledMessageCompanion(getEmojiView()), next);
            com.appsamurai.storyly.data.g0 g0Var = this.f97o;
            if (g0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var = null;
            }
            if (g0Var.i && (textView = (TextView) com.appsamurai.storyly.util.f.a(this.l, Integer.valueOf(iIndexOf))) != null) {
                LinearLayout linearLayout = next instanceof LinearLayout ? (LinearLayout) next : null;
                if (linearLayout != null) {
                    linearLayout.addView(textView);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setInterpolator(new DecelerateInterpolator());
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(a(next, buttonAnimatedHeight, j));
            com.appsamurai.storyly.data.g0 g0Var2 = this.f97o;
            if (g0Var2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                g0Var2 = null;
            }
            if (iIndexOf == CollectionsKt.indexOf((List<? extends String>) g0Var2.a, str2)) {
                com.appsamurai.storyly.data.g0 g0Var3 = this.f97o;
                if (g0Var3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var3 = null;
                }
                int i = g0Var3.a().a;
                com.appsamurai.storyly.data.g0 g0Var4 = this.f97o;
                if (g0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var4 = null;
                }
                animatorSet = animatorSet2;
                it = it2;
                arrayList = arrayList2;
                arrayList.add(a(next, i, g0Var4.c().a, j));
                List<Integer> listB = b(str);
                com.appsamurai.storyly.data.g0 g0Var5 = this.f97o;
                if (g0Var5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    g0Var5 = null;
                }
                if (g0Var5.i) {
                    int i2 = 0;
                    for (Object obj : this.l) {
                        if (i2 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        TextView textView2 = (TextView) obj;
                        StringBuilder sb = new StringBuilder();
                        sb.append((listB == null || (num = (Integer) com.appsamurai.storyly.util.f.a(listB, Integer.valueOf(i2))) == null) ? 0 : num.intValue());
                        sb.append('%');
                        textView2.setText(sb.toString());
                        i2++;
                    }
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(next, "scaleY", next.getScaleY(), 1.1428f);
                if (objectAnimatorOfFloat == null) {
                    objectAnimatorOfFloat = null;
                } else {
                    objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
                    objectAnimatorOfFloat.setDuration(j);
                }
                if (objectAnimatorOfFloat != null) {
                    arrayList.add(objectAnimatorOfFloat);
                }
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(next, "scaleX", next.getScaleX(), 1.1428f);
                if (objectAnimatorOfFloat2 == null) {
                    objectAnimatorOfFloat2 = null;
                } else {
                    objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
                    objectAnimatorOfFloat2.setDuration(j);
                }
                if (objectAnimatorOfFloat2 != null) {
                    arrayList.add(objectAnimatorOfFloat2);
                }
            } else {
                animatorSet = animatorSet2;
                it = it2;
                arrayList = arrayList2;
            }
            if (getStorylyLayerItem$storyly_release().h != 0.0f) {
                arrayList.add(b(next, (buttonAnimatedHeight - f2) + spacingForButtons, j));
                if (Intrinsics.areEqual(next, SequencesKt.first(ViewGroupKt.IsEnabledMessageCompanion(getEmojiView())))) {
                    arrayList.add(c(next, buttonAnimatedHeight, j));
                }
            }
            animatorSet.playTogether(arrayList);
            animatorSet.start();
            str2 = str;
        }
    }

    public final AnimatorSet a(View view, int i) {
        com.appsamurai.storyly.data.g0 g0Var = this.f97o;
        ValueAnimator valueAnimator = null;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var = null;
        }
        final int i2 = g0Var.a().a;
        com.appsamurai.storyly.data.g0 g0Var2 = this.f97o;
        if (g0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var2 = null;
        }
        final int i3 = g0Var2.c().a;
        Drawable background = view.getBackground();
        final GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(200L);
        final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.q$$ExternalSyntheticLambda2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    q.c(argbEvaluator, i2, i3, gradientDrawable, valueAnimator2);
                }
            });
            valueAnimatorOfFloat.addListener(new g(gradientDrawable, i2, this));
            valueAnimator = valueAnimatorOfFloat;
        }
        animatorSet.playTogether(valueAnimator, ObjectAnimator.ofFloat(this.m.get(i), "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", view.getScaleY(), 1.1428f), ObjectAnimator.ofFloat(view, "scaleX", view.getScaleX(), 1.1428f));
        return animatorSet;
    }

    public final AnimatorSet a(View view) {
        com.appsamurai.storyly.data.g0 g0Var = this.f97o;
        ValueAnimator valueAnimator = null;
        if (g0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var = null;
        }
        final int i = g0Var.a().a;
        com.appsamurai.storyly.data.g0 g0Var2 = this.f97o;
        if (g0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            g0Var2 = null;
        }
        final int i2 = g0Var2.c().a;
        Drawable background = view.getBackground();
        final GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new DecelerateInterpolator());
        animatorSet.setDuration(200L);
        final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.q$$ExternalSyntheticLambda5
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    q.b(argbEvaluator, i2, i, gradientDrawable, valueAnimator2);
                }
            });
            valueAnimator = valueAnimatorOfFloat;
        }
        animatorSet.playTogether(valueAnimator, ObjectAnimator.ofFloat(view, "scaleY", view.getScaleY(), 1.0f), ObjectAnimator.ofFloat(view, "scaleX", view.getScaleX(), 1.0f));
        return animatorSet;
    }

    public final ValueAnimator a(View view, final int i, final int i2, long j) {
        Drawable background = view.getBackground();
        final GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        final ArgbEvaluator argbEvaluator = new ArgbEvaluator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.q$$ExternalSyntheticLambda4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q.a(argbEvaluator, i, i2, gradientDrawable, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    public static final void a(ArgbEvaluator argbEvaluator, int i, int i2, GradientDrawable gradientDrawable, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(argbEvaluator, "");
        Object objEvaluate = argbEvaluator.evaluate(valueAnimator.getAnimatedFraction(), Integer.valueOf(i), Integer.valueOf(i2));
        if (objEvaluate == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        }
        int iIntValue = ((Integer) objEvaluate).intValue();
        if (gradientDrawable != null) {
            gradientDrawable.setColor(iIntValue);
        }
    }

    public final ValueAnimator a(final View view, float f2, long j) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), (int) f2);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.q$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                q.a(view, valueAnimator);
            }
        });
        return valueAnimatorOfInt;
    }

    public static final void a(View view, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(view, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        if (animatedValue != null) {
            view.getLayoutParams().height = ((Integer) animatedValue).intValue();
            view.requestLayout();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.p = function5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-F-V, reason: not valid java name */
    public static /* synthetic */ void m691instrumented$0$a$FV(q qVar, String str, View view) {
        Callback.onClick_enter(view);
        try {
            a(qVar, str, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    private final float getSpacingForButtons() {
        return this.j * 0.2142f;
    }

    private final float getSpacing() {
        return this.j * (-0.1782f);
    }

    private final float getIconFontSize() {
        return this.j * 0.5f;
    }

    private final float getClickedNumberFontSize() {
        return this.j * 0.25f;
    }

    public static final class a extends Lambda implements Function0<SharedPreferences> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final SharedPreferences invoke() {
            return this.a.getSharedPreferences("stryly-emoji-selections", 0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class b extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(0);
            linearLayout.setClickable(true);
            linearLayout.setClipChildren(false);
            linearLayout.setClipToPadding(false);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float getButtonBorderSize() {
        return this.j * 0.017857144f;
    }
}
