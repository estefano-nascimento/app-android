package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatButton;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.storylypresenter.storylylayer.a;
import com.appsamurai.storyly.storylypresenter.storylylayer.i;
import com.dynatrace.android.callback.Callback;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends b3 implements com.appsamurai.storyly.storylypresenter.storylylayer.a {
    public final STRConfig h;
    public final List<Integer> i;
    public Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> j;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> k;
    public com.appsamurai.storyly.data.c0 l;
    public final Lazy m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context, STRConfig sTRConfig) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        this.h = sTRConfig;
        this.i = CollectionsKt.listOf((Object[]) new Integer[]{8388611, 17, 8388613});
        this.m = LazyKt.lazy(new a(context, this));
    }

    private final AppCompatButton getActionButton() {
        return (AppCompatButton) this.m.getValue();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final void a(com.appsamurai.storyly.data.q0 q0Var, String str, List<STRProductItem> list) {
        a.C0196a.a(this, q0Var, str, list);
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        removeAllViews();
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.a
    public final Function3<com.appsamurai.storyly.data.q0, String, List<STRProductItem>, Unit> getOnUserActionClicked() {
        Function3 function3 = this.j;
        if (function3 != null) {
            return function3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.k;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.c0 c0Var = null;
        com.appsamurai.storyly.data.c0 c0Var2 = p0Var instanceof com.appsamurai.storyly.data.c0 ? (com.appsamurai.storyly.data.c0) p0Var : null;
        if (c0Var2 == null) {
            return;
        }
        this.l = c0Var2;
        setStorylyLayerItem$storyly_release(q0Var);
        getActionButton().setTypeface(this.h.getStory().getInteractiveTypeface$storyly_release());
        AppCompatButton actionButton = getActionButton();
        com.appsamurai.storyly.data.c0 c0Var3 = this.l;
        if (c0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c0Var3 = null;
        }
        boolean z = c0Var3.j;
        com.appsamurai.storyly.data.c0 c0Var4 = this.l;
        if (c0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c0Var4 = null;
        }
        com.appsamurai.storyly.util.d.a(actionButton, z, c0Var4.k);
        AppCompatButton actionButton2 = getActionButton();
        com.appsamurai.storyly.data.c0 c0Var5 = this.l;
        if (c0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c0Var5 = null;
        }
        actionButton2.setTextColor(c0Var5.c.a);
        AppCompatButton actionButton3 = getActionButton();
        float dimension = getContext().getResources().getDimension(R.dimen.st_button_action_initial_text_size);
        com.appsamurai.storyly.data.c0 c0Var6 = this.l;
        if (c0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c0Var6 = null;
        }
        actionButton3.setTextSize(0, dimension + (c0Var6.d * getContext().getResources().getDimension(R.dimen.st_button_action_text_size_step)));
        AppCompatButton actionButton4 = getActionButton();
        com.appsamurai.storyly.data.c0 c0Var7 = this.l;
        if (c0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c0Var7 = null;
        }
        actionButton4.setText(c0Var7.a);
        setRotation(q0Var.h);
        AppCompatButton actionButton5 = getActionButton();
        List<Integer> list = this.i;
        com.appsamurai.storyly.data.c0 c0Var8 = this.l;
        if (c0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            c0Var = c0Var8;
        }
        actionButton5.setGravity(list.get(c0Var.b).intValue() | 16);
        getActionButton().setEllipsize(TextUtils.TruncateAt.END);
        getActionButton().setElevation(0.0f);
        getOnLayerLoad$storyly_release().invoke();
    }

    public static final class a extends Lambda implements Function0<AppCompatButton> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ i b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppCompatButton invoke() {
            AppCompatButton appCompatButton = new AppCompatButton(this.a);
            final i iVar = this.b;
            appCompatButton.setAllCaps(false);
            appCompatButton.setSingleLine(true);
            appCompatButton.setTextAlignment(1);
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.i$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i.a.m675instrumented$0$a$LandroidxappcompatwidgetAppCompatButton(iVar, view);
                }
            });
            return appCompatButton;
        }

        public static final void a(i iVar, View view) {
            Intrinsics.checkNotNullParameter(iVar, "");
            iVar.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.C, iVar.getStorylyLayerItem$storyly_release(), null, null, null);
            a.C0196a.a(iVar, iVar.getStorylyLayerItem$storyly_release(), null, null, 6, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatButton-, reason: not valid java name */
        public static /* synthetic */ void m675instrumented$0$a$LandroidxappcompatwidgetAppCompatButton(i iVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(iVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, i iVar) {
            super(0);
            this.a = context;
            this.b = iVar;
        }
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "");
        float fB = fVar.b();
        float fA = fVar.a();
        addView(getActionButton(), new FrameLayout.LayoutParams(-2, -2));
        measure(0, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt.roundToInt(fB * (getStorylyLayerItem$storyly_release().d / 100.0f)), MathKt.roundToInt(fA * (getStorylyLayerItem$storyly_release().e / 100.0f)));
        getActionButton().setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setLayoutParams(a(layoutParams, getStorylyLayerItem$storyly_release().a().x, getStorylyLayerItem$storyly_release().a().y, fVar.c(), fVar.d()));
        float measuredHeight = getMeasuredHeight();
        com.appsamurai.storyly.data.c0 c0Var = this.l;
        com.appsamurai.storyly.data.c0 c0Var2 = null;
        if (c0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            c0Var = null;
        }
        float f = c0Var.h / 100.0f;
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.st_button_action_bg);
        if (drawableColorUtilsCompanion != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawableColorUtilsCompanion;
            gradientDrawable.mutate();
            com.appsamurai.storyly.data.c0 c0Var3 = this.l;
            if (c0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                c0Var3 = null;
            }
            gradientDrawable.setColor(c0Var3.e.a);
            int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.st_button_action_border_initial_thickness);
            com.appsamurai.storyly.data.c0 c0Var4 = this.l;
            if (c0Var4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                c0Var4 = null;
            }
            int i = c0Var4.g;
            int dimensionPixelSize2 = getContext().getResources().getDimensionPixelSize(R.dimen.st_button_action_border_thickness_step);
            com.appsamurai.storyly.data.c0 c0Var5 = this.l;
            if (c0Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                c0Var2 = c0Var5;
            }
            gradientDrawable.setStroke(dimensionPixelSize + (i * dimensionPixelSize2), c0Var2.f.a);
            gradientDrawable.setCornerRadius(measuredHeight * f);
            getActionButton().setBackground(gradientDrawable);
            getActionButton().setPadding(0, 0, 0, 0);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.k = function5;
    }

    public final void setOnUserActionClicked(Function3<? super com.appsamurai.storyly.data.q0, ? super String, ? super List<STRProductItem>, Unit> function3) {
        Intrinsics.checkNotNullParameter(function3, "");
        this.j = function3;
    }
}
