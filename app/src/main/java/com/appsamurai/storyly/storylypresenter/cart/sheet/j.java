package com.appsamurai.storyly.storylypresenter.cart.sheet;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.storylypresenter.cart.sheet.j;
import com.appsamurai.storyly.util.o;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class j extends BottomSheetDialog {
    public final STRConfig a;
    public final String b;
    public Function0<Unit> c;
    public final com.appsamurai.storyly.localization.a d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, STRConfig sTRConfig, String str, Function0<Unit> function0, com.appsamurai.storyly.localization.a aVar) {
        super(context, R.style.StorylySuccessSheetTheme);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.a = sTRConfig;
        this.b = str;
        this.c = function0;
        this.d = aVar;
        this.e = LazyKt.lazy(new b(context));
        this.f = LazyKt.lazy(new c(context));
        this.g = LazyKt.lazy(new d(context));
        this.h = LazyKt.lazy(new e(context));
        this.i = LazyKt.lazy(new a(context, this));
        c();
        LinearLayout linearLayoutA = a();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        ((LinearLayout.LayoutParams) layoutParams).gravity = 80;
        Unit unit = Unit.INSTANCE;
        setContentView(linearLayoutA, layoutParams);
    }

    public final LinearLayout a() {
        return (LinearLayout) this.e.getValue();
    }

    public final LinearLayout b() {
        return (LinearLayout) this.f.getValue();
    }

    public final void c() {
        int iWidth = (int) (((double) o.b().width()) * 0.388d);
        int iWidth2 = (int) (((double) o.b().width()) * 0.0445d);
        int iWidth3 = (int) (((double) o.b().width()) * 0.07d);
        double d2 = iWidth;
        float f = (float) (0.1d * d2);
        double d3 = 0.135d * d2;
        int i = (int) (d2 * 0.28d);
        int iWidth4 = (int) (((double) o.b().width()) * 0.07d);
        int iWidth5 = (int) (((double) o.b().width()) * 0.0445d);
        int iWidth6 = (int) (((double) o.b().width()) * 0.11388888888d);
        int iWidth7 = (int) (((double) o.b().width()) * 0.027265d);
        double d4 = iWidth6;
        int i2 = (int) (d4 * 0.024d);
        LinearLayout linearLayoutA = a();
        LinearLayout linearLayoutB = b();
        Class cls = Integer.TYPE;
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(iWidth));
        Intrinsics.checkNotNullExpressionValue(layoutParams, "");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = iWidth3;
        layoutParams2.bottomMargin = iWidth3;
        layoutParams2.leftMargin = iWidth2;
        layoutParams2.rightMargin = iWidth2;
        Unit unit = Unit.INSTANCE;
        linearLayoutA.addView(linearLayoutB, layoutParams);
        LinearLayout linearLayoutA2 = a();
        AppCompatButton appCompatButton = (AppCompatButton) this.i.getValue();
        ViewGroup.LayoutParams layoutParams3 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, Integer.valueOf(iWidth6));
        Intrinsics.checkNotNullExpressionValue(layoutParams3, "");
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
        layoutParams4.bottomMargin = iWidth4;
        layoutParams4.topMargin = iWidth7;
        layoutParams4.leftMargin = iWidth5;
        layoutParams4.rightMargin = iWidth5;
        Unit unit2 = Unit.INSTANCE;
        linearLayoutA2.addView(appCompatButton, layoutParams3);
        LinearLayout linearLayoutB2 = b();
        AppCompatImageView appCompatImageView = (AppCompatImageView) this.g.getValue();
        ViewGroup.LayoutParams layoutParams5 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(Integer.valueOf(i), Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(layoutParams5, "");
        ((LinearLayout.LayoutParams) layoutParams5).topMargin = (int) (((double) i) * 0.3d);
        Unit unit3 = Unit.INSTANCE;
        linearLayoutB2.addView(appCompatImageView, layoutParams5);
        AppCompatTextView appCompatTextView = (AppCompatTextView) this.h.getValue();
        ViewGroup.LayoutParams layoutParams6 = (ViewGroup.LayoutParams) LinearLayout.LayoutParams.class.getConstructor(cls, cls).newInstance(-1, -2);
        Intrinsics.checkNotNullExpressionValue(layoutParams6, "");
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams6;
        layoutParams7.weight = 1.0f;
        int i3 = iWidth2 * 2;
        layoutParams7.leftMargin = i3;
        layoutParams7.rightMargin = i3;
        Unit unit4 = Unit.INSTANCE;
        linearLayoutB2.addView(appCompatTextView, layoutParams6);
        LinearLayout linearLayoutB3 = b();
        linearLayoutB3.setBackground(com.appsamurai.storyly.util.ui.b.a(linearLayoutB3, Color.parseColor("#F5F5F5"), f, Integer.valueOf(Color.parseColor("#F5F5F5")), 0));
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) this.h.getValue();
        appCompatTextView2.setText(this.d.a(R.string.st_empty_sheet_desc, (2 & 2) != 0 ? new Object[0] : null));
        appCompatTextView2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        appCompatTextView2.setLineHeight((int) d3);
        appCompatTextView2.setTextSize(0, (float) (d3 * 0.85d));
        AppCompatButton appCompatButton2 = (AppCompatButton) this.i.getValue();
        appCompatButton2.setText(this.b);
        appCompatButton2.setTypeface(this.a.getStory().getInteractiveTypeface$storyly_release());
        appCompatButton2.setTextSize(0, (float) (d4 * 0.414d * 0.85d));
        appCompatButton2.setBackground(com.appsamurai.storyly.util.ui.b.a(appCompatButton2, -16777216, iWidth6 / 2, Integer.valueOf(Color.parseColor("#E0E0E0")), i2));
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        this.c.invoke();
        b().removeAllViews();
        a().removeAllViews();
    }

    public static final class a extends Lambda implements Function0<AppCompatButton> {
        public final /* synthetic */ Context a;
        public final /* synthetic */ j b;

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppCompatButton invoke() {
            AppCompatButton appCompatButton = new AppCompatButton(this.a);
            final j jVar = this.b;
            appCompatButton.setAllCaps(false);
            appCompatButton.setMaxLines(1);
            appCompatButton.setMinLines(1);
            appCompatButton.setEllipsize(TextUtils.TruncateAt.END);
            appCompatButton.setIncludeFontPadding(false);
            appCompatButton.setHorizontallyScrolling(false);
            appCompatButton.setGravity(17);
            appCompatButton.setTextColor(-1);
            appCompatButton.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(appCompatButton);
            appCompatButton.setStateListAnimator(null);
            appCompatButton.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.cart.sheet.j$a$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    j.a.m631instrumented$0$a$LandroidxappcompatwidgetAppCompatButton(jVar, view);
                }
            });
            return appCompatButton;
        }

        public static final void a(j jVar, View view) {
            Intrinsics.checkNotNullParameter(jVar, "");
            jVar.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$0$a$--Landroidx-appcompat-widget-AppCompatButton-, reason: not valid java name */
        public static /* synthetic */ void m631instrumented$0$a$LandroidxappcompatwidgetAppCompatButton(j jVar, View view) {
            Callback.onClick_enter(view);
            try {
                a(jVar, view);
            } finally {
                Callback.onClick_exit();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context, j jVar) {
            super(0);
            this.a = context;
            this.b = jVar;
        }
    }

    public static final class b extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class c extends Lambda implements Function0<LinearLayout> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final LinearLayout invoke() {
            LinearLayout linearLayout = new LinearLayout(this.a);
            linearLayout.setOrientation(1);
            linearLayout.setGravity(17);
            return linearLayout;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class d extends Lambda implements Function0<AppCompatImageView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatImageView invoke() {
            AppCompatImageView appCompatImageView = new AppCompatImageView(this.a);
            appCompatImageView.setImageResource(R.drawable.st_basket);
            appCompatImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            appCompatImageView.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
            return appCompatImageView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<AppCompatTextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final AppCompatTextView invoke() {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.a);
            appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
            appCompatTextView.setMaxLines(3);
            appCompatTextView.setMinLines(1);
            appCompatTextView.setIncludeFontPadding(false);
            appCompatTextView.setHorizontallyScrolling(false);
            appCompatTextView.setGravity(17);
            appCompatTextView.setTextColor(Color.parseColor("#212121"));
            appCompatTextView.setTextAlignment(1);
            com.appsamurai.storyly.util.e.a(appCompatTextView);
            return appCompatTextView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }
}
