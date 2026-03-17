package com.facetec.sdk;

import android.animation.Animator;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.au;
import com.facetec.sdk.bp;
import com.facetec.sdk.eb;
import com.facetec.sdk.gj;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public final class cx extends bg {
    static boolean n = false;
    dd l;
    private bp p;
    private Handler s;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    int f160o = 0;
    private int q = 500;
    private int r = 300;

    @Override // com.facetec.sdk.bg
    protected final boolean f() {
        return this.f160o == 1;
    }

    public final boolean s() {
        return this.f160o == 1;
    }

    @Override // com.facetec.sdk.bg, android.app.Fragment
    public final /* bridge */ /* synthetic */ Animator onCreateAnimator(int i, boolean z, int i2) {
        return super.onCreateAnimator(i, z, i2);
    }

    @Override // com.facetec.sdk.bg, android.app.Fragment
    public final /* bridge */ /* synthetic */ View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.facetec.sdk.bg, android.app.Fragment
    public final /* bridge */ /* synthetic */ void onDestroy() {
        super.onDestroy();
    }

    @Override // com.facetec.sdk.bg, android.app.Fragment
    public final /* bridge */ /* synthetic */ void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    static cx q() {
        cx cxVar = new cx();
        cxVar.setArguments(new Bundle());
        n = false;
        cxVar.m = true;
        return cxVar;
    }

    @Override // com.facetec.sdk.bg, com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Handler handler = new Handler();
        this.s = handler;
        handler.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.O();
            }
        }), 600000L);
        if (cq.e(h(), false).length != 0) {
            t.e = as.l;
            this.l = new dd();
            getFragmentManager().beginTransaction().setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(R.id.centerContentFrameLayout, this.l).commitAllowingStateLoss();
            t.c(de.RETRY_SIDE_BY_SIDE);
            cf.b = true;
            cq.z(true);
            return;
        }
        t.e = as.m;
        this.f160o = 1;
        t.c(de.RETRY_GET_READY);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O() {
        bf bfVarH = h();
        if (bfVarH != null) {
            bfVarH.n();
        }
    }

    @Override // com.facetec.sdk.bg, android.app.Fragment
    public final void onPause() {
        super.onPause();
        x();
        v();
    }

    @Override // com.facetec.sdk.bg
    protected final void e() {
        bf bfVarH = h();
        if (bfVarH != null && FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            eb.b(bfVarH, eb.c.RETRY);
        }
        dd ddVar = this.l;
        if (ddVar != null) {
            ddVar.i.setAlpha(0.0f);
            ddVar.h.setAlpha(0.0f);
            ddVar.j.setAlpha(0.0f);
            ddVar.e.setAlpha(0.0f);
            ddVar.g.setAlpha(0.0f);
            ddVar.f.setAlpha(0.0f);
            this.e.setVisibility(4);
            this.e.setAlpha(0.0f);
        }
        this.f.setVisibility(8);
        this.e.setEnabled(false);
        this.a.setEnabled(false);
        c(false);
        this.d.d(dm.aW(), 0, 0);
        if (this.s == null) {
            Handler handler = new Handler();
            this.s = handler;
            handler.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.S();
                }
            }), 600000L);
        }
        e(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.E();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S() {
        bf bfVarH = h();
        if (bfVarH != null) {
            bfVarH.n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        bl blVarG = g();
        if (blVarG != null) {
            blVarG.v();
        }
        RectF rectFJ = this.d.j();
        this.p = bp.e(R.string.FaceTec_instructions_header_ready_1, R.string.FaceTec_instructions_message_ready_2, bp.b.READY_OVAL, rectFJ.top, rectFJ.bottom, this.e.getId());
        if (this.f160o != 1) {
            if (this.l == null) {
                return;
            }
            dl.d(this.e, R.string.FaceTec_action_try_again);
            this.l.d(new au.b(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.F();
                }
            }));
            return;
        }
        getFragmentManager().beginTransaction().setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).replace(R.id.centerContentFrameLayout, this.p).commitAllowingStateLoss();
        dl.d(this.e, R.string.FaceTec_action_im_ready);
        this.d.c.setAlpha(255);
        this.d.e();
        a(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.N();
            }
        }, 500L);
        this.e.setAlpha(0.0f);
        this.e.setVisibility(0);
        this.e.animate().alpha(1.0f).setDuration(500L).setStartDelay(300L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.L();
            }
        })).start();
        b(true, 500, 300);
        if (eb.d()) {
            this.e.setEnabled(true);
        } else {
            y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void N() {
        this.d.c(500);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void L() {
        d(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.J();
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void J() {
        if (g() != null) {
            D();
            this.a.setEnabled(true);
            c(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        if (((int[]) dm.b(gj.AnonymousClass19.a(), -230834020, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 230834030)).length != 0) {
            d(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.M();
                }
            }, 10L);
        }
        d(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.K();
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M() {
        di diVar = this.l.k;
        if (diVar.a.length != 0) {
            diVar.c = 0;
            diVar.e = true;
            diVar.a();
            diVar.i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void K() {
        if (g() != null) {
            this.e.a(true, true);
            this.a.setEnabled(true);
            c(true);
        }
    }

    @Override // com.facetec.sdk.bg
    protected final void b() {
        if (this.f160o == 0) {
            u();
            cq.V();
            this.f160o++;
        } else {
            bf bfVarH = h();
            if (bfVarH != null) {
                bfVarH.l();
            }
            x();
            v();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public void D() {
        this.e.setImportantForAccessibility(1);
        this.a.setImportantForAccessibility(1);
    }

    private void u() {
        if (eb.d()) {
            this.e.a(true, false);
        } else {
            y();
        }
        b(false, 500, 0);
        this.e.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setListener(null).start();
        d(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.I();
            }
        }, 800L);
        t.e = as.m;
        a(this.p);
        a(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.D();
            }
        }, 1000L);
        this.d.d();
        t.c(h(), c.GET_READY_IM_READY_SHOWN_AND_READY_RETRY, (String) null, (Throwable) null);
        t.c(de.RETRY_GET_READY);
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        dl.d(this.e, R.string.FaceTec_action_im_ready);
        this.e.animate().alpha(1.0f).setDuration(500L).setStartDelay(0L).setListener(null).start();
        b(true, 500, 0);
        d(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.G();
            }
        }, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.a.setEnabled(true);
        c(true);
    }

    private void y() {
        new Handler().postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.A();
            }
        }), 4500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.j = true;
        if (this.e.isEnabled()) {
            return;
        }
        this.e.a(true, true);
    }

    @Override // com.facetec.sdk.bg
    protected final void d() {
        v();
        if (this.f160o == 0) {
            u();
            cq.V();
            if (FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
                eb.b(h(), eb.c.GET_READY_FRAME_YOUR_FACE_AUTOMATIC);
            }
            d(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.C();
                }
            }, 1000L);
        } else {
            n = true;
            x();
            a((Runnable) new au.b(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.B();
                }
            }), 500);
        }
        this.f160o++;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        bf bfVarH = h();
        if (bfVarH != null) {
            bfVarH.j();
            t.c(bfVarH, c.GET_READY_IM_READY_PRESSED_RETRY, (String) null, (Throwable) null);
        }
        m();
    }

    public final void r() {
        if (this.s == null) {
            this.s = new Handler();
        }
        this.s.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.z();
            }
        }), 600000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        bf bfVarH = h();
        if (bfVarH != null) {
            bfVarH.n();
        }
    }

    private void x() {
        Handler handler = this.s;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.s = null;
        }
    }

    private void v() {
        dd ddVar = this.l;
        if (ddVar == null || ddVar.k == null) {
            return;
        }
        this.l.k.e();
    }

    private void a(bp bpVar) {
        if (bpVar == null) {
            return;
        }
        getFragmentManager().beginTransaction().setCustomAnimations(R.anim.facetec_slide_in_left, R.anim.facetec_slide_out_left).replace(R.id.centerContentFrameLayout, bpVar, "centerContentFrameLayout").commitAllowingStateLoss();
    }

    @Override // com.facetec.sdk.bg
    protected final void a() {
        e(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.w();
            }
        });
        this.d.b();
    }

    @Override // com.facetec.sdk.bg
    protected final void i() {
        ImageView imageViewJ = j();
        if (imageViewJ == null || !imageViewJ.isEnabled() || n) {
            return;
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        dd ddVar = this.l;
        if (ddVar == null) {
            bp bpVar = this.p;
            if (bpVar != null) {
                bpVar.c(false);
                return;
            }
            return;
        }
        if (ddVar.c()) {
            ay.d(new ArrayList(Arrays.asList(ddVar.i)), Integer.valueOf(ddVar.i.getCurrentTextColor()).intValue(), Integer.valueOf(dm.j(ddVar.getActivity())).intValue()).start();
            ay.d(new ArrayList(Arrays.asList(ddVar.h, ddVar.g, ddVar.f, ddVar.m, ddVar.n)), Integer.valueOf(ddVar.h.getCurrentTextColor()).intValue(), Integer.valueOf(dm.i(ddVar.getActivity())).intValue()).start();
            ay.d(new ArrayList(Arrays.asList(ddVar.a, ddVar.b)), ddVar.l, dm.k(), Integer.valueOf(dp.e(ddVar.getActivity(), FaceTecSDK.a.g.retryScreenImageBorderColor)).intValue(), Integer.valueOf(dm.r(ddVar.getActivity())).intValue()).start();
            ay.e(ddVar.d, Integer.valueOf(dp.e(ddVar.getActivity(), FaceTecSDK.a.g.retryScreenOvalStrokeColor)).intValue(), Integer.valueOf(dm.t(ddVar.getActivity())).intValue()).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        this.l.e().setImportantForAccessibility(1);
        if (Build.VERSION.SDK_INT >= 28) {
            this.l.e().setAccessibilityHeading(true);
        }
        this.e.setImportantForAccessibility(1);
        this.a.setImportantForAccessibility(1);
        if (Build.VERSION.SDK_INT >= 28) {
            this.l.e().setScreenReaderFocusable(true);
        }
        this.l.e().sendAccessibilityEvent(8);
        this.e.setAlpha(0.0f);
        this.e.setVisibility(0);
        this.e.animate().alpha(1.0f).setDuration(500L).setStartDelay(300L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.cx$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.H();
            }
        })).start();
        b(true, 500, 300);
    }
}
