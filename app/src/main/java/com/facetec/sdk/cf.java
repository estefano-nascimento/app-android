package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import androidx.core.content.ContextCompat;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.b;
import com.facetec.sdk.gj;
import com.google.android.gms.common.ConnectionResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class cf {
    static boolean b = false;
    private ValueAnimator h;
    private Integer i;
    private Integer k;
    private final WeakReference<bf> m;
    private Integer n;
    boolean a = false;
    private boolean j = false;
    boolean d = false;
    boolean c = false;
    float e = 0.0f;
    private boolean f = false;
    final df g = new df();

    cf(Activity activity) {
        this.m = new WeakReference<>((bf) activity);
    }

    final void a(Boolean bool) {
        if (FaceTecSDK.b()) {
            return;
        }
        if (this.f && bool.booleanValue()) {
            return;
        }
        if (b && bool.booleanValue()) {
            return;
        }
        if (bool.booleanValue()) {
            FaceTecSDK.e = FaceTecSDK.b.LOW_LIGHT_FROM_SENSOR;
        } else {
            if (cq.A()) {
                FaceTecSDK.e = FaceTecSDK.b.LOW_LIGHT_FROM_PHX_ENV;
            } else {
                FaceTecSDK.e = FaceTecSDK.b.LOW_LIGHT_FROM_PHX_FACE;
            }
            this.f = true;
        }
        cq.M(as.ac, bool.booleanValue());
        cq.u();
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.m.get();
        if (faceTecSessionActivity != null) {
            faceTecSessionActivity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.j();
                }
            });
        }
    }

    final void b() {
        if (FaceTecSDK.e == FaceTecSDK.b.BRIGHT_LIGHT) {
            return;
        }
        FaceTecSDK.e = FaceTecSDK.b.BRIGHT_LIGHT;
        this.f = true;
        cq.x();
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.m.get();
        if (faceTecSessionActivity != null) {
            faceTecSessionActivity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.i();
                }
            });
        }
    }

    final void c() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.m.get();
        if (faceTecSessionActivity == null) {
            return;
        }
        if (FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM && FaceTecSDK.a.f123o.b != null) {
            int iIntValue = ((Integer) dm.b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue();
            if (faceTecSessionActivity.f141x != null && iIntValue != 0) {
                faceTecSessionActivity.f141x.setImageDrawable(ContextCompat.getDrawable(faceTecSessionActivity, iIntValue));
            }
        }
        int iAI = dm.aI();
        if (FaceTecSDK.a.j.showBrandingImage && iAI != 0) {
            faceTecSessionActivity.K.setImageDrawable(ContextCompat.getDrawable(faceTecSessionActivity, iAI));
        }
        faceTecSessionActivity.y.setBackground(dm.s(faceTecSessionActivity));
        if (faceTecSessionActivity.j != null) {
            faceTecSessionActivity.j.n();
        }
        if (faceTecSessionActivity.f != null) {
            faceTecSessionActivity.f.n();
        }
    }

    private void h() {
        final FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.m.get();
        if (this.i == null) {
            this.i = Integer.valueOf(dp.e(faceTecSessionActivity, FaceTecSDK.a.j.backgroundColor));
        }
        if (this.k == null) {
            this.k = Integer.valueOf(dp.e(faceTecSessionActivity, FaceTecSDK.a.g.backgroundColors));
        }
        if (this.n == null) {
            this.n = Integer.valueOf(dp.e(faceTecSessionActivity, FaceTecSDK.a.n.borderColor));
        }
        faceTecSessionActivity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(faceTecSessionActivity);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(final FaceTecSessionActivity faceTecSessionActivity) {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c();
            }
        }, 500L);
        ValueAnimator valueAnimatorC = ay.c(faceTecSessionActivity.y, this.k.intValue(), Integer.valueOf(dp.e(faceTecSessionActivity, dm.X())).intValue());
        valueAnimatorC.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.c(valueAnimator);
            }
        });
        valueAnimatorC.start();
        ValueAnimator valueAnimatorC2 = ay.c(faceTecSessionActivity.M, this.i.intValue(), Integer.valueOf(dp.e(faceTecSessionActivity, dm.U())).intValue());
        valueAnimatorC2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.a(valueAnimator);
            }
        });
        valueAnimatorC2.start();
        ValueAnimator valueAnimatorD = ay.d(new ArrayList(Arrays.asList(faceTecSessionActivity.u, faceTecSessionActivity.w, faceTecSessionActivity.v)), (GradientDrawable) faceTecSessionActivity.u.getBackground(), (int) (ay.d(dm.o()) * dm.b()), this.n.intValue(), Integer.valueOf(((Integer) dm.b(gj.AnonymousClass19.a(), 817839405, gj.AnonymousClass19.a(), new Object[]{faceTecSessionActivity}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -817839365)).intValue()).intValue());
        valueAnimatorD.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f$0.d(faceTecSessionActivity, valueAnimator);
            }
        });
        valueAnimatorD.start();
        if (faceTecSessionActivity.j != null) {
            faceTecSessionActivity.j.k();
        }
        if (faceTecSessionActivity.f != null) {
            faceTecSessionActivity.f.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(ValueAnimator valueAnimator) {
        this.k = (Integer) valueAnimator.getAnimatedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ValueAnimator valueAnimator) {
        this.i = (Integer) valueAnimator.getAnimatedValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(FaceTecSessionActivity faceTecSessionActivity, ValueAnimator valueAnimator) {
        this.n = (Integer) valueAnimator.getAnimatedValue();
        faceTecSessionActivity.u.invalidate();
        faceTecSessionActivity.w.invalidate();
        faceTecSessionActivity.v.invalidate();
    }

    final void e() {
        this.a = false;
        this.j = false;
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.h.removeAllUpdateListeners();
        }
    }

    final float a() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.m.get();
        float f = 0.5f;
        if (faceTecSessionActivity == null) {
            return 0.5f;
        }
        float f2 = faceTecSessionActivity.getWindow().getAttributes().screenBrightness;
        if (f2 >= 0.0f) {
            return f2;
        }
        try {
            if (Settings.System.getInt(faceTecSessionActivity.getContentResolver(), "screen_brightness_mode") == 1) {
                try {
                    f = Settings.System.getFloat(faceTecSessionActivity.getContentResolver(), "screen_auto_brightness_adj");
                } catch (Settings.SettingNotFoundException unused) {
                    f = f();
                }
            } else {
                f = f();
            }
            return f;
        } catch (Settings.SettingNotFoundException unused2) {
            return f;
        }
    }

    final void d(final float f, final float f2, int i) {
        final FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.m.get();
        int i2 = this.c ? 750 : ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.h.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.h = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(i2);
        this.h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                cf.e(faceTecSessionActivity, valueAnimator2);
            }
        });
        this.h.setInterpolator(new LinearInterpolator());
        this.h.setStartDelay(i);
        this.h.addListener(new b() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda3
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.f$0.b(f2, f, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationRepeat(Animator animator) {
                b.CC.$default$onAnimationRepeat(this, animator);
            }

            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationStart(Animator animator) {
                b.CC.$default$onAnimationStart(this, animator);
            }
        });
        this.h.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(FaceTecSessionActivity faceTecSessionActivity, ValueAnimator valueAnimator) {
        if (faceTecSessionActivity == null) {
            return;
        }
        WindowManager.LayoutParams attributes = faceTecSessionActivity.getWindow().getAttributes();
        attributes.screenBrightness = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        faceTecSessionActivity.getWindow().setAttributes(attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(float f, float f2, Animator animator) {
        if (this.d || this.c) {
            this.d = false;
            this.c = false;
        } else if (this.a && cq.j() == cm.ZOOM_CLOSE && !this.j && f == this.g.a()) {
            this.j = true;
            d(this.g.c(), this.g.e ? 0.5f : 0.8f, 1000);
        } else if (this.a) {
            d(f, f2, 1000);
        }
    }

    final void d() {
        if (this.h == null || a() == this.e) {
            return;
        }
        this.c = true;
        d(a(), this.e, 0);
        new Handler().postDelayed(new Runnable() { // from class: com.facetec.sdk.cf$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g();
            }
        }, 800L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.h.removeAllUpdateListeners();
        }
    }

    private float f() throws Settings.SettingNotFoundException {
        return Settings.System.getInt(((FaceTecSessionActivity) this.m.get()).getContentResolver(), "screen_brightness") / 255.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        this.a = false;
        this.d = true;
        d(a(), this.g.c(), 0);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.a = false;
        this.d = true;
        d(a(), this.g.a(), 0);
        h();
    }
}
