package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.app.NotificationCompat;
import androidx.core.graphics.drawable.DrawableKt;
import com.appsamurai.storyly.R;
import com.appsamurai.storyly.StoryComponent;
import com.appsamurai.storyly.config.STRConfig;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.util.animation.models.b;
import com.appsamurai.storyly.util.notification.StorylyNotificationReceiver;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlinx.serialization.json.JsonObject;

/* JADX INFO: loaded from: classes4.dex */
public final class n extends b3 {
    public final Lazy A;
    public final Lazy B;
    public final List<String> C;
    public final float D;
    public float E;
    public float F;
    public int G;
    public int H;
    public int I;
    public int J;
    public boolean K;
    public Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> L;
    public com.appsamurai.storyly.data.e0 M;
    public com.appsamurai.storyly.util.notification.a N;
    public final com.appsamurai.storyly.data.m0 h;
    public final String i;
    public final STRConfig j;
    public final com.appsamurai.storyly.localization.a k;
    public final RelativeLayout l;
    public final RelativeLayout m;
    public final TextView n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Button f93o;
    public final RelativeLayout p;
    public final RelativeLayout q;
    public List<RelativeLayout> r;
    public final com.appsamurai.storyly.util.animation.b s;
    public com.appsamurai.storyly.util.animation.c t;
    public final Lazy u;
    public final long v;
    public final long w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f94x;
    public final RelativeLayout y;
    public final ImageView z;

    public enum a {
        LEFT,
        RIGHT,
        ALL,
        NONE
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, com.appsamurai.storyly.data.m0 m0Var, String str, STRConfig sTRConfig, com.appsamurai.storyly.localization.a aVar) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(m0Var, "");
        Intrinsics.checkNotNullParameter(sTRConfig, "");
        Intrinsics.checkNotNullParameter(aVar, "");
        this.h = m0Var;
        this.i = str;
        this.j = sTRConfig;
        this.k = aVar;
        this.l = new RelativeLayout(context);
        this.m = new RelativeLayout(context);
        TextView textView = new TextView(context);
        this.n = textView;
        this.f93o = new Button(context);
        this.p = new RelativeLayout(context);
        this.q = new RelativeLayout(context);
        this.r = new ArrayList();
        this.s = new com.appsamurai.storyly.util.animation.b(context);
        this.u = LazyKt.lazy(new c(context));
        this.v = 600L;
        this.w = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        this.f94x = 300L;
        this.y = new RelativeLayout(context);
        this.z = new ImageView(context);
        this.A = LazyKt.lazy(new e(context));
        this.B = LazyKt.lazy(d.a);
        this.C = CollectionsKt.listOf((Object[]) new String[]{aVar.a(R.string.days_text, (2 & 2) != 0 ? new Object[0] : null), aVar.a(R.string.hours_text, (2 & 2) != 0 ? new Object[0] : null), aVar.a(R.string.minutes_text, (2 & 2) != 0 ? new Object[0] : null)});
        this.D = 15.0f;
        this.N = new com.appsamurai.storyly.util.notification.a(context);
        textView.setId(View.generateViewId());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setMaxLines(2);
        textView.setMinLines(2);
        com.appsamurai.storyly.util.e.a(textView);
        textView.setHorizontallyScrolling(false);
        setClipChildren(false);
        setClipToPadding(false);
        com.appsamurai.storyly.util.ui.n.b(this);
    }

    private final int getAlarmImage() {
        if (i()) {
            return R.drawable.st_alarm_on;
        }
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        return Intrinsics.areEqual(e0Var.b, "Dark") ? R.drawable.st_alarm_dark_off : R.drawable.st_alarm_light_off;
    }

    private final RelativeLayout.LayoutParams getCountDownItemParams() {
        Pair<Float, Float> countDownItemSizes = getCountDownItemSizes();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.width = (int) countDownItemSizes.getFirst().floatValue();
        layoutParams.height = (int) countDownItemSizes.getSecond().floatValue();
        layoutParams.addRule(10);
        layoutParams.addRule(12);
        return layoutParams;
    }

    private final RelativeLayout.LayoutParams getCountDownUnitParams() {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (getCountDownUnitSize() - getSeperatorSpaceSize()), -2);
        layoutParams.addRule(9);
        return layoutParams;
    }

    private final float getCountDownUnitSize() {
        return (getCountDownItemSizes().getFirst().floatValue() * 2.0f) + getItemSpaceSize() + getSeperatorSpaceSize();
    }

    private final float getItemSpaceSize() {
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        return (e0Var.g * 3.0f) + 8.0f;
    }

    private final Handler getKonfettiHandler() {
        return (Handler) this.u.getValue();
    }

    private final float getNumberFontSize() {
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        return (e0Var.g * 1.75f) + 24.0f;
    }

    private final TextView getSeparatorView() {
        TextView textView = new TextView(getContext());
        textView.setText(Global.COLON);
        textView.setTypeface(this.j.getStory().getInteractiveTypeface$storyly_release());
        textView.setGravity(17);
        textView.setTextAlignment(1);
        textView.setTextSize(getNumberFontSize());
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        textView.setTextColor(e0Var.b().a);
        return textView;
    }

    private final float getSeperatorSpaceSize() {
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        return (e0Var.g * 3.0f) + 24.0f;
    }

    private final long getTimestamp() {
        return new Date().getTime() / 1000;
    }

    private final float getTitleFontSize() {
        float f = k() ? 14.0f : 16.0f;
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        return f + (e0Var.g * 1.75f);
    }

    private final Handler getToastHandler() {
        return (Handler) this.B.getValue();
    }

    private final TextView getToastMessage() {
        return (TextView) this.A.getValue();
    }

    private final float getUnitFontSize() {
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        return (e0Var.g * 1.5f) + 12.0f;
    }

    public final void a(com.appsamurai.storyly.data.q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "");
        com.appsamurai.storyly.data.p0 p0Var = q0Var.j;
        com.appsamurai.storyly.data.e0 e0Var = null;
        com.appsamurai.storyly.data.e0 e0Var2 = p0Var instanceof com.appsamurai.storyly.data.e0 ? (com.appsamurai.storyly.data.e0) p0Var : null;
        if (e0Var2 == null) {
            return;
        }
        this.M = e0Var2;
        setStorylyLayerItem$storyly_release(q0Var);
        RelativeLayout relativeLayout = this.l;
        com.appsamurai.storyly.data.e0 e0Var3 = this.M;
        if (e0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var3 = null;
        }
        relativeLayout.setBackgroundColor(e0Var3.a().a);
        this.m.setId(View.generateViewId());
        TextView textView = this.n;
        com.appsamurai.storyly.data.e0 e0Var4 = this.M;
        if (e0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var4 = null;
        }
        textView.setTextColor(e0Var4.b().a);
        TextView textView2 = this.n;
        com.appsamurai.storyly.data.e0 e0Var5 = this.M;
        if (e0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var5 = null;
        }
        textView2.setText(e0Var5.a);
        this.n.setEllipsize(TextUtils.TruncateAt.END);
        this.n.setTextSize(2, getTitleFontSize());
        this.n.setTypeface(this.j.getStory().getInteractiveTypeface$storyly_release());
        TextView textView3 = this.n;
        com.appsamurai.storyly.data.e0 e0Var6 = this.M;
        if (e0Var6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var6 = null;
        }
        boolean z = e0Var6.n;
        com.appsamurai.storyly.data.e0 e0Var7 = this.M;
        if (e0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var7 = null;
        }
        com.appsamurai.storyly.util.d.a(textView3, z, e0Var7.f42o);
        this.f93o.setId(View.generateViewId());
        this.f93o.setBackgroundResource(getAlarmImage());
        this.f93o.setVisibility(j() ? 0 : 4);
        this.p.setId(View.generateViewId());
        this.p.setBackgroundColor(0);
        this.y.setId(View.generateViewId());
        this.y.setAlpha(0.0f);
        RelativeLayout relativeLayout2 = this.y;
        a aVar = a.ALL;
        com.appsamurai.storyly.data.e0 e0Var8 = this.M;
        if (e0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var8 = null;
        }
        relativeLayout2.setBackground(a(aVar, e0Var8.a().a, 15.0f));
        this.z.setId(View.generateViewId());
        this.z.setBackgroundResource(getAlarmImage());
        getToastMessage().setId(View.generateViewId());
        getToastMessage().setTextSize(2, this.D);
        TextView toastMessage = getToastMessage();
        com.appsamurai.storyly.data.e0 e0Var9 = this.M;
        if (e0Var9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            e0Var = e0Var9;
        }
        toastMessage.setTextColor(e0Var.b().a);
        this.l.setRotation(q0Var.h);
        getOnLayerLoad$storyly_release().invoke();
    }

    public final RelativeLayout b(String str) {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setId(View.generateViewId());
        a aVar = a.ALL;
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        com.appsamurai.storyly.data.e0 e0Var2 = null;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        relativeLayout.setBackground(a(aVar, (Intrinsics.areEqual(e0Var.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_434343 : com.appsamurai.storyly.config.styling.a.COLOR_EFEFEF).b().a, 7.0f));
        TextView textView = new TextView(getContext());
        textView.setId(View.generateViewId());
        textView.setText(str);
        textView.setTypeface(this.j.getStory().getInteractiveTypeface$storyly_release());
        textView.setGravity(1);
        textView.setTextAlignment(1);
        textView.setTextSize(getNumberFontSize());
        com.appsamurai.storyly.data.e0 e0Var3 = this.M;
        if (e0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            e0Var2 = e0Var3;
        }
        textView.setTextColor(e0Var2.b().a);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        textView.setLayoutParams(layoutParams);
        relativeLayout.addView(textView);
        return relativeLayout;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void d() {
        com.appsamurai.storyly.util.animation.c cVar = this.t;
        if (cVar != null) {
            cVar.b();
        }
        this.t = null;
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void e() {
        com.appsamurai.storyly.util.animation.c cVar = this.t;
        if (cVar != null) {
            cVar.b();
        }
        this.t = null;
        this.l.removeAllViews();
        this.m.removeAllViews();
        this.p.removeAllViews();
        this.q.removeAllViews();
        getKonfettiHandler().removeCallbacksAndMessages(null);
        removeView(this.y);
        this.y.removeAllViews();
        removeAllViews();
    }

    public final Function5<com.appsamurai.storyly.analytics.a, com.appsamurai.storyly.data.q0, StoryComponent, JsonObject, Function1<? super Boolean, Unit>, Unit> getOnUserReaction$storyly_release() {
        Function5 function5 = this.L;
        if (function5 != null) {
            return function5;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        return null;
    }

    public final boolean j() {
        int timestamp = (int) getTimestamp();
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        Long l = e0Var.d;
        return l != null && ((long) timestamp) <= l.longValue();
    }

    public final boolean k() {
        if (j()) {
            com.appsamurai.storyly.data.e0 e0Var = this.M;
            if (e0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                e0Var = null;
            }
            if (!e0Var.h) {
                return true;
            }
        }
        return false;
    }

    public final void l() {
        getKonfettiHandler().removeCallbacksAndMessages(null);
        removeView(this.s);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        layoutParams.addRule(12);
        layoutParams.addRule(9);
        layoutParams.addRule(11);
        addView(this.s, layoutParams);
        getKonfettiHandler().postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.n$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                n.a(this.f$0);
            }
        }, this.v);
    }

    private final Pair<Float, Float> getCountDownItemSizes() {
        float itemSpaceSize = (this.G - (this.H * 2)) - ((getItemSpaceSize() * 3.0f) + (getSeperatorSpaceSize() * 2.0f));
        if (k()) {
            itemSpaceSize -= (this.H / 2) + this.J;
        }
        float f = itemSpaceSize / 6.0f;
        return new Pair<>(Float.valueOf(f), Float.valueOf((f / 3.0f) * 4.0f));
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void h() {
        if (this.K) {
            this.r.get(6).animate().withLayer().rotationX(180.0f).alpha(0.0f).setDuration(300L).setStartDelay(300L).start();
            this.r.get(5).setAlpha(0.0f);
            this.r.get(5).setRotationX(-180.0f);
            this.r.get(5).animate().withLayer().rotationX(0.0f).alpha(1.0f).setDuration(300L).setStartDelay(300L).start();
            l();
        }
    }

    public final boolean i() {
        com.appsamurai.storyly.util.notification.a aVar = this.N;
        String str = this.h.a;
        Intrinsics.checkNotNullParameter(str, "");
        return aVar.a(str, 536870912) != null;
    }

    public static final void b(n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "");
        ViewPropertyAnimator viewPropertyAnimatorAnimate = nVar.y.animate();
        viewPropertyAnimatorAnimate.setInterpolator(new DecelerateInterpolator());
        viewPropertyAnimatorAnimate.setDuration(nVar.f94x / 2);
        viewPropertyAnimatorAnimate.alpha(0.0f);
        viewPropertyAnimatorAnimate.start();
    }

    public final void a(boolean z) {
        com.appsamurai.storyly.localization.a aVar;
        int i;
        removeView(this.y);
        this.y.removeAllViews();
        getToastHandler().removeCallbacksAndMessages(null);
        int dimension = (int) getContext().getResources().getDimension(R.dimen.st_story_toast_width);
        int dimension2 = (int) getContext().getResources().getDimension(R.dimen.st_story_toast_height);
        int dimension3 = (int) getContext().getResources().getDimension(R.dimen.st_story_toast_margin);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension2);
        layoutParams.gravity = 0;
        layoutParams.topMargin = MathKt.roundToInt(this.F - dimension3);
        layoutParams.leftMargin = MathKt.roundToInt((this.E - dimension) / 2.0f);
        addView(this.y, layoutParams);
        this.y.bringToFront();
        int dimension4 = (int) getContext().getResources().getDimension(R.dimen.st_story_toast_button_size);
        int dimension5 = (int) getContext().getResources().getDimension(R.dimen.st_story_toast_inline_margin);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(dimension4, dimension4);
        layoutParams2.addRule(20);
        layoutParams2.addRule(15);
        layoutParams2.setMarginStart(dimension5);
        this.y.addView(this.z, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams3.addRule(17, this.z.getId());
        layoutParams3.addRule(21);
        layoutParams3.addRule(10);
        layoutParams3.addRule(12);
        TextView toastMessage = getToastMessage();
        if (z) {
            aVar = this.k;
            i = R.string.reminder_on_text;
        } else {
            aVar = this.k;
            i = R.string.reminder_off_text;
        }
        toastMessage.setText(aVar.a(i, (2 & 2) != 0 ? new Object[0] : null));
        getToastMessage().setGravity(16);
        getToastMessage().setTextAlignment(4);
        getToastMessage().setPadding((int) getContext().getResources().getDimension(R.dimen.st_cd_toast_message_padding_start), 0, (int) getContext().getResources().getDimension(R.dimen.st_cd_toast_message_padding_end), 0);
        this.y.addView(getToastMessage(), layoutParams3);
        this.z.setBackgroundResource(getAlarmImage());
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.y.animate();
        viewPropertyAnimatorAnimate.setInterpolator(new LinearInterpolator());
        viewPropertyAnimatorAnimate.setDuration(this.f94x);
        viewPropertyAnimatorAnimate.alpha(1.0f);
        viewPropertyAnimatorAnimate.start();
        getToastHandler().postDelayed(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.n$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                n.b(this.f$0);
            }
        }, this.w);
    }

    @Override // com.appsamurai.storyly.storylypresenter.storylylayer.b3
    public final void a(f fVar) {
        char[] cArrPlus;
        Unit unit;
        Intrinsics.checkNotNullParameter(fVar, "");
        e();
        this.E = fVar.b();
        this.F = fVar.a();
        float f = this.E;
        com.appsamurai.storyly.data.e0 e0Var = this.M;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var = null;
        }
        this.G = MathKt.roundToInt(f * (((e0Var.g * 4.0f) + 55.0f) / 100.0f));
        this.H = (int) getContext().getResources().getDimension(R.dimen.st_story_cd_horizontal_margin);
        this.I = (int) getContext().getResources().getDimension(R.dimen.st_story_cd_vertical_margin);
        this.J = (int) getContext().getResources().getDimension(R.dimen.st_story_cd_alarm_size);
        if (k()) {
            this.G += this.J + this.H;
        }
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        FrameLayout.LayoutParams layoutParamsA = a(new FrameLayout.LayoutParams(this.G, -2), getStorylyLayerItem$storyly_release().a().x, getStorylyLayerItem$storyly_release().a().y, fVar.c(), fVar.d());
        RelativeLayout relativeLayout = this.l;
        a aVar = a.ALL;
        com.appsamurai.storyly.data.e0 e0Var2 = this.M;
        if (e0Var2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var2 = null;
        }
        GradientDrawable gradientDrawable = (GradientDrawable) a(aVar, e0Var2.a().a, 15.0f);
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.st_cd_background_border_initial_thickness);
        com.appsamurai.storyly.data.e0 e0Var3 = this.M;
        if (e0Var3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var3 = null;
        }
        com.appsamurai.storyly.data.f fVarB = e0Var3.m;
        if (fVarB == null) {
            fVarB = (Intrinsics.areEqual(e0Var3.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_3D3D3D : com.appsamurai.storyly.config.styling.a.COLOR_E0E0E0).b();
        }
        gradientDrawable.setStroke(dimensionPixelSize, fVarB.a);
        Unit unit2 = Unit.INSTANCE;
        relativeLayout.setBackground(gradientDrawable);
        addView(this.l, layoutParamsA);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = this.I;
        int i = this.H;
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        this.m.setBackgroundColor(0);
        com.appsamurai.storyly.data.e0 e0Var4 = this.M;
        if (e0Var4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var4 = null;
        }
        if (e0Var4.h) {
            this.l.addView(this.m, layoutParams);
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.setMarginEnd(j() ? this.H + this.J : 0);
        com.appsamurai.storyly.data.e0 e0Var5 = this.M;
        if (e0Var5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var5 = null;
        }
        if (e0Var5.h) {
            this.m.addView(this.n, layoutParams2);
        }
        this.n.setGravity((b() ? 3 : 5) | 16);
        this.n.setTextAlignment(1);
        int i2 = this.J;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams3.addRule(21);
        float fAbs = Math.abs((this.J - getCountDownItemSizes().getSecond().floatValue()) / 2.0f);
        if (k()) {
            layoutParams3.addRule(10);
            layoutParams3.topMargin = MathKt.roundToInt(this.H + fAbs);
            layoutParams3.setMarginEnd(this.H);
            this.l.addView(this.f93o, layoutParams3);
        } else {
            layoutParams3.addRule(15);
            this.m.addView(this.f93o, layoutParams3);
        }
        this.f93o.setOnClickListener(new View.OnClickListener() { // from class: com.appsamurai.storyly.storylypresenter.storylylayer.n$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                n.m689xaf88987c(this.f$0, view);
            }
        });
        float fFloatValue = getCountDownItemSizes().getSecond().floatValue();
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams4.setMarginStart(this.H);
        layoutParams4.setMarginEnd(k() ? this.H + this.J : this.H);
        layoutParams4.topMargin = this.H;
        layoutParams4.height = (int) fFloatValue;
        if (!k()) {
            com.appsamurai.storyly.data.e0 e0Var6 = this.M;
            if (e0Var6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                e0Var6 = null;
            }
            if (e0Var6.h) {
                layoutParams4.addRule(3, this.m.getId());
            }
        }
        if (k() && !b()) {
            this.p.setPadding(this.H, 0, 0, 0);
        }
        this.l.addView(this.p, layoutParams4);
        this.r = new ArrayList();
        com.appsamurai.storyly.data.e0 e0Var7 = this.M;
        if (e0Var7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var7 = null;
        }
        int i3 = (int) e0Var7.c;
        int timestamp = (int) getTimestamp();
        int i4 = i3 - timestamp;
        if (i3 < timestamp) {
            cArrPlus = "000000".toCharArray();
            Intrinsics.checkNotNullExpressionValue(cArrPlus, "");
        } else {
            String strA = a(i4 / 86400);
            int i5 = i4 % 86400;
            String strA2 = a(i5 / 3600);
            String strA3 = a((i5 % 3600) / 60);
            char[] charArray = strA.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray, "");
            char[] charArray2 = strA2.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray2, "");
            char[] charArray3 = strA3.toCharArray();
            Intrinsics.checkNotNullExpressionValue(charArray3, "");
            cArrPlus = ArraysKt.plus(ArraysKt.plus(charArray, charArray2), charArray3);
        }
        int length = cArrPlus.length;
        int i6 = 0;
        int i7 = 0;
        while (i6 < length) {
            RelativeLayout relativeLayoutB = b(String.valueOf(cArrPlus[i6]));
            RelativeLayout.LayoutParams countDownItemParams = getCountDownItemParams();
            if (((RelativeLayout) CollectionsKt.lastOrNull((List) this.r)) == null) {
                unit = null;
            } else {
                float seperatorSpaceSize = i7 % 2 == 0 ? getSeperatorSpaceSize() : getItemSpaceSize();
                countDownItemParams.addRule(1, this.r.get(i7 - 1).getId());
                countDownItemParams.leftMargin = (int) seperatorSpaceSize;
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                countDownItemParams.addRule(9);
                Unit unit3 = Unit.INSTANCE;
            }
            this.p.addView(relativeLayoutB, countDownItemParams);
            this.r.add(relativeLayoutB);
            i6++;
            i7++;
        }
        if (ArraysKt.toHashSet(cArrPlus).size() == 1) {
            RelativeLayout relativeLayoutB2 = b("1");
            RelativeLayout.LayoutParams countDownItemParams2 = getCountDownItemParams();
            float itemSpaceSize = getItemSpaceSize();
            countDownItemParams2.addRule(1, this.r.get(4).getId());
            countDownItemParams2.leftMargin = (int) itemSpaceSize;
            this.p.addView(relativeLayoutB2, countDownItemParams2);
            this.r.add(relativeLayoutB2);
        }
        this.K = ArraysKt.toHashSet(cArrPlus).size() == 1;
        TextView separatorView = getSeparatorView();
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) getSeperatorSpaceSize(), -2);
        layoutParams5.addRule(1, this.r.get(1).getId());
        layoutParams5.addRule(10);
        layoutParams5.addRule(12);
        this.p.addView(separatorView, layoutParams5);
        TextView separatorView2 = getSeparatorView();
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams((int) getSeperatorSpaceSize(), -2);
        layoutParams6.addRule(1, this.r.get(3).getId());
        layoutParams6.addRule(10);
        layoutParams6.addRule(12);
        this.p.addView(separatorView2, layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(5, this.p.getId());
        layoutParams7.addRule(7, this.p.getId());
        layoutParams7.addRule(3, this.p.getId());
        com.appsamurai.storyly.data.e0 e0Var8 = this.M;
        if (e0Var8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            e0Var8 = null;
        }
        layoutParams7.bottomMargin = e0Var8.h ? this.I : this.H;
        this.l.addView(this.q, layoutParams7);
        int i8 = 0;
        for (Object obj : this.C) {
            if (i8 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RelativeLayout.LayoutParams countDownUnitParams = getCountDownUnitParams();
            TextView textView = new TextView(getContext());
            textView.setTextAlignment(4);
            textView.setText((String) obj);
            textView.setTypeface(this.j.getStory().getInteractiveTypeface$storyly_release());
            textView.setMaxLines(1);
            textView.setTextSize(getUnitFontSize());
            com.appsamurai.storyly.data.e0 e0Var9 = this.M;
            if (e0Var9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                e0Var9 = null;
            }
            textView.setTextColor((Intrinsics.areEqual(e0Var9.b, "Dark") ? com.appsamurai.storyly.config.styling.a.COLOR_ADADAD : com.appsamurai.storyly.config.styling.a.COLOR_262626).b().a);
            if (i8 == 0) {
                this.q.addView(textView, countDownUnitParams);
            } else {
                countDownUnitParams.leftMargin = (int) (getCountDownUnitSize() * i8);
                this.q.addView(textView, countDownUnitParams);
            }
            i8++;
        }
    }

    public final Drawable a(a aVar, int i, float f) {
        Drawable drawableColorUtilsCompanion = AppCompatResources.ColorUtilsCompanion(getContext(), R.drawable.st_rectangle_shape_drawable);
        if (drawableColorUtilsCompanion != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) ((GradientDrawable) drawableColorUtilsCompanion).mutate();
            gradientDrawable.setColor(i);
            float fApplyDimension = TypedValue.applyDimension(1, f, getContext().getResources().getDisplayMetrics());
            int i2 = b.$EnumSwitchMapping$0[aVar.ordinal()];
            if (i2 == 1) {
                gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, 0.0f, 0.0f, 0.0f, 0.0f, fApplyDimension, fApplyDimension});
            } else if (i2 == 2) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, 0.0f, 0.0f});
            } else if (i2 == 3) {
                gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
            }
            return gradientDrawable;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
    }

    public static final String a(int i) {
        return i < 10 ? Intrinsics.stringPlus(AdkSettings.PLATFORM_TYPE_MOBILE, Integer.valueOf(i)) : String.valueOf(i);
    }

    public static final void a(n nVar, View view) throws PackageManager.NameNotFoundException {
        String string;
        long jLongValue;
        String string2;
        Intrinsics.checkNotNullParameter(nVar, "");
        Intent intent = null;
        if (nVar.i()) {
            com.appsamurai.storyly.util.notification.a aVar = nVar.N;
            String str = nVar.h.a;
            Intrinsics.checkNotNullParameter(str, "");
            PendingIntent pendingIntentA = aVar.a(str, 536870912);
            if (pendingIntentA != null) {
                Object systemService = aVar.a.getSystemService("alarm");
                AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
                if (alarmManager != null) {
                    alarmManager.cancel(pendingIntentA);
                    pendingIntentA.cancel();
                }
            }
            nVar.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.z, nVar.getStorylyLayerItem$storyly_release(), null, null, null);
            nVar.a(false);
        } else {
            com.appsamurai.storyly.data.e0 e0Var = nVar.M;
            if (e0Var == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                e0Var = null;
            }
            String str2 = e0Var.f;
            if (str2 != null && str2.length() != 0) {
                com.appsamurai.storyly.data.e0 e0Var2 = nVar.M;
                if (e0Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    e0Var2 = null;
                }
                string = e0Var2.f;
            } else {
                String str3 = nVar.h.a;
                String str4 = nVar.i;
                Uri.Builder builder = new Uri.Builder();
                builder.scheme("storyly").authority("storyly").appendQueryParameter("g", str4).appendQueryParameter("s", str3);
                string = builder.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "");
            }
            com.appsamurai.storyly.util.notification.a aVar2 = nVar.N;
            String str5 = nVar.h.a;
            com.appsamurai.storyly.data.e0 e0Var3 = nVar.M;
            if (e0Var3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                e0Var3 = null;
            }
            String str6 = e0Var3.e;
            if (str6 == null) {
                com.appsamurai.storyly.data.e0 e0Var4 = nVar.M;
                if (e0Var4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    e0Var4 = null;
                }
                str6 = e0Var4.a;
            }
            com.appsamurai.storyly.data.e0 e0Var5 = nVar.M;
            if (e0Var5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                e0Var5 = null;
            }
            Long l = e0Var5.d;
            if (l == null) {
                com.appsamurai.storyly.data.e0 e0Var6 = nVar.M;
                if (e0Var6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    e0Var6 = null;
                }
                jLongValue = e0Var6.c;
            } else {
                jLongValue = l.longValue();
            }
            Intrinsics.checkNotNullParameter(str5, "");
            Intrinsics.checkNotNullParameter(str6, "");
            Context context = aVar2.a;
            Intrinsics.checkNotNullParameter(context, "");
            ApplicationInfo applicationInfo = context.getApplicationInfo();
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "");
            int i = applicationInfo.labelRes;
            if (i == 0) {
                string2 = applicationInfo.nonLocalizedLabel.toString();
            } else {
                string2 = context.getString(i);
                Intrinsics.checkNotNullExpressionValue(string2, "");
            }
            if (string2 == null) {
                string2 = "";
            }
            NotificationCompat.Builder builder2 = new NotificationCompat.Builder(aVar2.a, "storyly-notification-channel-id");
            builder2.ColorUtils((CharSequence) string2);
            builder2.FlutterError((CharSequence) str6);
            builder2.ColorUtils(R.drawable.st_ic_countdown_small_notification_icon);
            Context context2 = aVar2.a;
            Drawable applicationIcon = context2.getPackageManager().getApplicationIcon(context2.getPackageName());
            Intrinsics.checkNotNullExpressionValue(applicationIcon, "");
            builder2.IsEnabledMessage(DrawableKt.ColorUtils(applicationIcon, 0, 0, 7));
            builder2.FlutterError(true);
            builder2.ColorUtils("storyly-notification-channel-id");
            builder2.IsEnabledMessage(true);
            builder2.FlutterError(1);
            builder2.FlutterError("event");
            Notification notificationFlutterError = builder2.FlutterError();
            Intrinsics.checkNotNullExpressionValue(notificationFlutterError, "");
            if (string != null) {
                intent = new Intent(aVar2.a, (Class<?>) StorylyNotificationReceiver.class);
                intent.setPackage(aVar2.a.getPackageName());
                intent.setAction("com.appsamurai.storyly.ACTION_COUNTDOWN_NOTIFICATION");
                intent.putExtra("notification", notificationFlutterError);
                intent.putExtra("storyly-notification-outlink", string);
                intent.setFlags(intent.getFlags() | 32);
            }
            if (intent != null) {
                PendingIntent broadcast = PendingIntent.getBroadcast(aVar2.a, Integer.parseInt(str5), intent, com.appsamurai.storyly.util.notification.b.a(C.BUFFER_FLAG_FIRST_SAMPLE));
                Object systemService2 = aVar2.a.getSystemService("alarm");
                if (systemService2 != null) {
                    ((AlarmManager) systemService2).setAndAllowWhileIdle(0, jLongValue * 1000, broadcast);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.app.AlarmManager");
                }
            }
            nVar.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.y, nVar.getStorylyLayerItem$storyly_release(), null, null, null);
            nVar.a(true);
        }
        nVar.f93o.setBackgroundResource(nVar.getAlarmImage());
    }

    public static final void a(n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "");
        Rect rect = new Rect();
        nVar.l.getGlobalVisibleRect(rect);
        int i = rect.left;
        int iWidth = rect.width() / 2;
        int i2 = rect.top;
        int iHeight = rect.height() / 2;
        com.appsamurai.storyly.util.animation.c cVar = new com.appsamurai.storyly.util.animation.c(nVar.s);
        List listListOf = CollectionsKt.listOf((Object[]) new com.appsamurai.storyly.config.styling.a[]{com.appsamurai.storyly.config.styling.a.COLOR_F26645, com.appsamurai.storyly.config.styling.a.COLOR_FFC75C, com.appsamurai.storyly.config.styling.a.COLOR_7AC7A3, com.appsamurai.storyly.config.styling.a.COLOR_4DC2D9, com.appsamurai.storyly.config.styling.a.COLOR_94638C});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor(((com.appsamurai.storyly.config.styling.a) it.next()).a)));
        }
        Intrinsics.checkNotNullParameter(arrayList, "");
        cVar.d = CollectionsKt.toIntArray(arrayList);
        cVar.c.b = Math.toRadians(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        cVar.c.c = Double.valueOf(Math.toRadians(359.0d));
        com.appsamurai.storyly.util.animation.modules.b bVar = cVar.c;
        bVar.d = 4.0f;
        Float fValueOf = Float.valueOf(7.0f);
        Intrinsics.checkNotNull(fValueOf);
        if (fValueOf.floatValue() < 0.0f) {
            fValueOf = Float.valueOf(0.0f);
        }
        bVar.e = fValueOf;
        com.appsamurai.storyly.util.animation.models.a aVar = cVar.g;
        aVar.a = true;
        aVar.b = ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS;
        com.appsamurai.storyly.util.animation.models.b[] bVarArr = {b.C0204b.a, b.a.a};
        Intrinsics.checkNotNullParameter(bVarArr, "");
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < 2; i3++) {
            com.appsamurai.storyly.util.animation.models.b bVar2 = bVarArr[i3];
            if (bVar2 instanceof com.appsamurai.storyly.util.animation.models.b) {
                arrayList2.add(bVar2);
            }
        }
        Object[] array = arrayList2.toArray(new com.appsamurai.storyly.util.animation.models.b[0]);
        if (array != null) {
            cVar.f = (com.appsamurai.storyly.util.animation.models.b[]) array;
            com.appsamurai.storyly.util.animation.models.c[] cVarArr = {new com.appsamurai.storyly.util.animation.models.c(10, 5.0f), new com.appsamurai.storyly.util.animation.models.c(12, 6.0f)};
            Intrinsics.checkNotNullParameter(cVarArr, "");
            ArrayList arrayList3 = new ArrayList();
            for (int i4 = 0; i4 < 2; i4++) {
                com.appsamurai.storyly.util.animation.models.c cVar2 = cVarArr[i4];
                if (cVar2 instanceof com.appsamurai.storyly.util.animation.models.c) {
                    arrayList3.add(cVar2);
                }
            }
            Object[] array2 = arrayList3.toArray(new com.appsamurai.storyly.util.animation.models.c[0]);
            if (array2 != null) {
                com.appsamurai.storyly.util.animation.models.c[] cVarArr2 = (com.appsamurai.storyly.util.animation.models.c[]) array2;
                cVar.e = cVarArr2;
                com.appsamurai.storyly.util.animation.modules.a aVar2 = cVar.b;
                aVar2.a = i + iWidth;
                aVar2.b = i2 + iHeight;
                com.appsamurai.storyly.util.animation.emitters.a aVar3 = new com.appsamurai.storyly.util.animation.emitters.a();
                aVar3.b = 120;
                aVar3.c = false;
                com.appsamurai.storyly.util.animation.emitters.c cVar3 = new com.appsamurai.storyly.util.animation.emitters.c(aVar2, cVar.c, cVarArr2, cVar.f, cVar.d, cVar.g, aVar3);
                Intrinsics.checkNotNullParameter(cVar3, "");
                cVar.h = cVar3;
                com.appsamurai.storyly.util.animation.b bVar3 = cVar.a;
                Intrinsics.checkNotNullParameter(cVar, "");
                bVar3.a.add(cVar);
                com.appsamurai.storyly.util.animation.listeners.a aVar4 = bVar3.c;
                if (aVar4 != null) {
                    aVar4.a(bVar3, cVar, bVar3.a.size());
                }
                bVar3.invalidate();
                Unit unit = Unit.INSTANCE;
                nVar.t = cVar;
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final class d extends Lambda implements Function0<Handler> {
        public static final d a = new d();

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }

        public d() {
            super(0);
        }
    }

    public final void setOnUserReaction$storyly_release(Function5<? super com.appsamurai.storyly.analytics.a, ? super com.appsamurai.storyly.data.q0, ? super StoryComponent, ? super JsonObject, ? super Function1<? super Boolean, Unit>, Unit> function5) {
        Intrinsics.checkNotNullParameter(function5, "");
        this.L = function5;
    }

    public final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[a.values().length];
            iArr[0] = 1;
            iArr[1] = 2;
            iArr[2] = 3;
            iArr[3] = 4;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class c extends Lambda implements Function0<Handler> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(this.a.getMainLooper());
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }
    }

    public static final class e extends Lambda implements Function0<TextView> {
        public final /* synthetic */ Context a;

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            TextView textView = new TextView(this.a);
            textView.setMaxLines(1);
            textView.setMinLines(1);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            return textView;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Context context) {
            super(0);
            this.a = context;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$a$-Lcom-appsamurai-storyly-storylypresenter-storylylayer-f--V, reason: not valid java name */
    public static /* synthetic */ void m689xaf88987c(n nVar, View view) {
        Callback.onClick_enter(view);
        try {
            a(nVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }
}
