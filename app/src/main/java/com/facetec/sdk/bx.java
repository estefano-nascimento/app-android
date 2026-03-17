package com.facetec.sdk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.au;
import com.facetec.sdk.bf;
import com.facetec.sdk.bp;
import com.facetec.sdk.eb;

/* JADX INFO: loaded from: classes4.dex */
public final class bx extends bg {
    static boolean n = false;
    private bf.e l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Handler f148o;
    private bp q;
    private Handler s;
    private bp t;
    private int r = 0;
    private final Runnable p = new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda13
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.E();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void v() {
    }

    @Override // com.facetec.sdk.bg
    protected final boolean f() {
        return true;
    }

    @Override // com.facetec.sdk.bg
    protected final void i() {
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
    public final /* bridge */ /* synthetic */ void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    static bx e(bf.e eVar, boolean z) {
        bx bxVar = new bx();
        Bundle bundle = new Bundle();
        bundle.putInt("PERMISSION_STATUS", eVar.ordinal());
        bundle.putBoolean("IDSCAN_ONLY_MODE", z);
        bxVar.setArguments(bundle);
        n = false;
        return bxVar;
    }

    @Override // com.facetec.sdk.bg, com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.l = bf.e.values()[getArguments().getInt("PERMISSION_STATUS")];
        this.h = getArguments().getBoolean("IDSCAN_ONLY_MODE");
        r();
        boolean z = this.l == bf.e.NOT_GRANTED;
        bp bpVar = new bp();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("screenType", bp.b.GENERIC);
        bundle2.putSerializable("isCameraPermissionsShowing", Boolean.valueOf(z));
        if (z) {
            bundle2.putInt("header", R.string.FaceTec_camera_permission_header);
        }
        bpVar.setArguments(bundle2);
        this.t = bpVar;
        int i = R.string.FaceTec_instructions_header_ready_1;
        int i2 = R.string.FaceTec_instructions_message_ready_2;
        bp.b bVar = bp.b.READY_OVAL;
        bp bpVar2 = new bp();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("header", i);
        bundle3.putInt("message", i2);
        bundle3.putSerializable("screenType", bVar);
        bpVar2.setArguments(bundle3);
        this.q = bpVar2;
    }

    @Override // com.facetec.sdk.bg
    protected final void o() {
        super.o();
        this.c.setVisibility(4);
    }

    @Override // com.facetec.sdk.bg
    protected final void e() {
        t.e = as.m;
        this.f.setVisibility(8);
        e(this.t);
        if (this.f148o == null) {
            this.f148o = new Handler();
        }
        this.f148o.post(new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.I();
            }
        }));
    }

    private void s() {
        Handler handler = this.s;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.s = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void E() {
        eb.b(h(), eb.c.GET_READY_PRESS_BUTTON_DELAYED);
    }

    private void t() {
        Handler handler = this.f148o;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f148o = null;
        }
    }

    private void r() {
        if (this.f148o == null) {
            this.f148o = new Handler();
        }
        this.f148o.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.G();
            }
        }), 600000L);
    }

    private void e(boolean z) {
        this.d.d(dm.aW(), 500, 500);
        if (z) {
            this.b.animate().alpha(1.0f).setDuration(500L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.D();
                }
            })).start();
            this.r++;
        } else {
            dl.d(this.e, R.string.FaceTec_action_im_ready);
        }
        this.a.setEnabled(true);
        c(true);
        b(true, 500, 0);
        if (eb.d()) {
            this.e.a(true, false);
        } else {
            this.e.a(false, true);
            new Handler().postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.z();
                }
            }), 4500L);
        }
        if (FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            eb.b(h(), eb.c.GET_READY_FRAME_YOUR_FACE_AUTOMATIC);
            Handler handler = new Handler();
            this.s = handler;
            handler.postDelayed(this.p, 4500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void D() {
        if (this.q == null || !c()) {
            return;
        }
        e(this.q);
        this.d.e();
        dl.d(this.e, R.string.FaceTec_action_im_ready);
        this.b.animate().alpha(0.0f).setDuration(500L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        this.j = true;
        if (this.e.isEnabled()) {
            return;
        }
        this.e.a(true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        this.a.setImportantForAccessibility(1);
    }

    final void q() {
        if (c()) {
            r();
            this.l = bf.e.GRANTED;
            final bl blVarG = g();
            if (blVarG != null && this.h) {
                final au.b bVar = new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        blVarG.y();
                    }
                });
                e(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda12
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.d(bVar);
                    }
                });
            } else {
                d(true);
            }
        }
    }

    private void d(boolean z) {
        this.q = bp.e(R.string.FaceTec_instructions_header_ready_1, R.string.FaceTec_instructions_message_ready_2, bp.b.READY_OVAL, this.d.j().top, this.d.j().bottom, 0);
        if (z) {
            e((Context) getActivity(), false);
            dp.d(this.e, FaceTecSDK.a.g.buttonTextNormalColor);
        } else {
            this.e.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
            this.e.setEnabled(false);
            e(this.q);
            this.d.c.setAlpha(255);
            this.d.e();
            a(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.A();
                }
            }, 1000L);
        }
        this.r = 2;
        e(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        if (this.d != null) {
            this.d.c(1000);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Runnable runnable) {
        a(runnable, 500);
    }

    private boolean x() {
        return this.l != bf.e.GRANTED;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        dl.d(this.e, R.string.FaceTec_action_im_ready);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        this.a.setEnabled(true);
        c(true);
        this.e.a(true, true);
    }

    private void e(bp bpVar) {
        getFragmentManager().beginTransaction().setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).replace(R.id.centerContentFrameLayout, bpVar).commitAllowingStateLoss();
    }

    @Override // com.facetec.sdk.bg, android.app.Fragment
    public final void onPause() {
        super.onPause();
        t();
        s();
    }

    @Override // com.facetec.sdk.bg, android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.t = null;
        this.q = null;
    }

    @Override // com.facetec.sdk.bg
    protected final void b() {
        t();
        s();
        this.g = null;
        bf bfVarH = h();
        if (bfVarH == null) {
            return;
        }
        if (x()) {
            bfVarH.p();
        } else {
            bfVarH.m();
        }
    }

    @Override // com.facetec.sdk.bg
    protected final void d() {
        this.a.setImportantForAccessibility(2);
        if ((this.q != null) & c()) {
            bp bpVar = this.q;
            if (bpVar.d != null) {
                bpVar.d.setImportantForAccessibility(2);
            }
            if (bpVar.j != null) {
                bpVar.j.setImportantForAccessibility(2);
            }
        }
        bf bfVarH = h();
        if (bfVarH == null) {
            return;
        }
        if (x()) {
            bfVarH.d();
        } else {
            this.e.a(false, true);
            this.e.setVisibility(4);
            n = true;
            t();
            s();
            a((Runnable) new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.y();
                }
            }), 300);
        }
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        bf bfVarH = h();
        if (bfVarH != null) {
            bfVarH.k();
            t.c(bfVarH, c.GET_READY_IM_READY_PRESSED, (String) null, (Throwable) null);
        }
    }

    @Override // com.facetec.sdk.bg
    protected final void l() {
        bf bfVarH = h();
        if (bfVarH == null) {
            return;
        }
        if (!x()) {
            if (this.r >= 2) {
                super.l();
            } else {
                Handler handler = new Handler();
                int i = this.r;
                if (i == 0) {
                    this.r = i + 1;
                }
                if (this.r == 1) {
                    getFragmentManager().beginTransaction().setCustomAnimations(R.anim.facetec_slide_in_left, R.anim.facetec_slide_out_left).replace(R.id.centerContentFrameLayout, this.q, "centerContentFrameLayout").commitAllowingStateLoss();
                    this.d.d();
                    handler.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.C();
                        }
                    }), 900L);
                }
                handler.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.w();
                    }
                }), 900L);
            }
            this.r++;
        } else if (this.l == bf.e.NOT_GRANTED) {
            t();
            bfVarH.d();
        } else {
            Intent intent = new Intent();
            intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", bfVarH.getPackageName(), null));
            bfVarH.startActivity(intent);
            bfVarH.p();
        }
        m();
    }

    @Override // com.facetec.sdk.bg
    protected final void a() {
        new Handler().post(new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.u();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.d.b();
        bp bpVar = this.q;
        if (bpVar != null) {
            bpVar.c(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.e.a(false, true);
        this.a.setEnabled(false);
        c(false);
        bf bfVarH = h();
        if (bfVarH != null) {
            if (x()) {
                bfVarH.p();
            } else {
                bfVarH.f();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void I() {
        bl blVarG = g();
        if (blVarG != null) {
            if (!x()) {
                if (!this.h) {
                    d(false);
                    blVarG.v();
                } else {
                    t();
                    s();
                    a(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            bx.v();
                        }
                    }, 300);
                    blVarG.y();
                    return;
                }
            } else {
                this.a.setImportantForAccessibility(2);
                t.c(g(), c.CAMERA_PERMISSION_SHOWN, (String) null, (Throwable) null);
                getActivity();
                if (dm.aS() != 0) {
                    ImageView imageView = this.t.e;
                    Activity activity = getActivity();
                    getActivity();
                    imageView.setImageDrawable(ContextCompat.getDrawable(activity, dm.aS()));
                    this.t.e.setVisibility(0);
                } else {
                    this.t.e.setVisibility(8);
                }
                this.t.a.setVisibility(0);
                dl.d(this.t.b, R.string.FaceTec_camera_permission_header);
                if (this.l == bf.e.NOT_GRANTED) {
                    dl.d(this.e, R.string.FaceTec_camera_permission_enable_camera);
                    this.t.b(R.string.FaceTec_camera_permission_message_enroll);
                } else {
                    dl.d(this.e, R.string.FaceTec_camera_permission_launch_settings);
                    this.t.b(R.string.FaceTec_camera_permission_message_auth);
                }
                this.t.b.setVisibility(0);
                this.t.c.setVisibility(0);
                this.e.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
                this.e.setEnabled(true);
                if (!FaceTecSDK.a.f123o.hideForCameraPermissions) {
                    b(true, 500, 0);
                }
                bl blVarG2 = g();
                if (blVarG2 != null) {
                    blVarG2.n = true;
                    cq.M(as.ag, true);
                }
                new Handler().postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.bx$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.B();
                    }
                }), 1000L);
                t.c(de.CAMERA_PERMISSION);
                blVarG.v();
            }
            this.c.setVisibility(0);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.c, (Property<ViewGroup, Float>) View.ALPHA, 0.0f, 1.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(500L);
            animatorSet.play(objectAnimatorOfFloat);
            animatorSet.start();
            t.c(de.INITIAL_FACE_SCAN_GET_READY);
            t.c(h(), c.GET_READY_IM_READY_SHOWN_AND_READY, (String) null, (Throwable) null);
        }
    }
}
