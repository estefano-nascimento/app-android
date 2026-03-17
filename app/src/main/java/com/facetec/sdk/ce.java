package com.facetec.sdk;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewPropertyAnimator;
import androidx.core.content.ContextCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.au;
import com.facetec.sdk.ea;
import com.facetec.sdk.gj;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class ce {
    private final da b;
    ea c;
    private final WeakReference<bf> e;
    private final boolean j;
    private final Handler a = new Handler(Looper.getMainLooper());
    private boolean g = false;
    private boolean h = false;
    final ea.d d = new ea.d() { // from class: com.facetec.sdk.ce.3
        @Override // com.facetec.sdk.ea.d
        public final void d(ea.b bVar) throws Throwable {
            ce.b(ce.this, bVar.c.optString("debug", ""));
        }

        @Override // com.facetec.sdk.ea.d
        public final void b(eh ehVar, String str) throws Throwable {
            ce.c(ce.this, ehVar, str);
        }
    };

    ce(da daVar, boolean z, Activity activity) {
        this.b = daVar;
        this.j = z;
        this.e = new WeakReference<>((bf) activity);
    }

    private void d(final boolean z) {
        d();
        this.b.e(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.j(z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(boolean z) {
        int iBh;
        int iIntValue;
        int i = 0;
        if (this.j) {
            iBh = dm.bi();
            iIntValue = dm.bk();
        } else {
            iBh = dm.bh();
            iIntValue = ((Integer) dm.b(gj.AnonymousClass19.a(), 397802709, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -397802690)).intValue();
        }
        Activity activity = this.b.getActivity();
        if (z && iIntValue != 0) {
            i = iIntValue;
        } else if (!z && iBh != 0) {
            i = iBh;
        }
        if (i != 0) {
            dp.d(this.b.a, i, new AnonymousClass2(), true);
            return;
        }
        this.b.a.getLayoutParams().width = (int) (this.b.a.getLayoutParams().height * 0.875f);
        this.b.a.requestLayout();
        Drawable drawable = ContextCompat.getDrawable(activity, R.drawable.facetec_internal_nfc);
        if (drawable != null) {
            this.b.a.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ce$2, reason: invalid class name */
    final class AnonymousClass2 extends Animatable2Compat.AnimationCallback {
        AnonymousClass2() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            ce.this.b.e(new Runnable() { // from class: com.facetec.sdk.ce$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            dp.a(ce.this.b.a);
        }
    }

    private void d() {
        this.b.a.setImageDrawable(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(boolean z) {
        g();
        if (z) {
            ViewPropertyAnimator listener = this.b.c.animate().alpha(0.0f).setDuration(500L).setListener(null);
            da daVar = this.b;
            Objects.requireNonNull(daVar);
            listener.withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.u();
                }
            })).start();
            return;
        }
        this.b.j(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.y();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        c((String) dm.b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{cc.STARTING, Boolean.valueOf(this.j)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748));
        this.b.c.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.b.getActivity();
        if (faceTecSessionActivity == null) {
            return;
        }
        if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM && FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            this.b.g.setVisibility(0);
        } else if (FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            faceTecSessionActivity.f141x.setVisibility(0);
            faceTecSessionActivity.f141x.setAlpha(0.0f);
        }
        if (ea.e(this.b.getActivity()) && !ea.b(faceTecSessionActivity)) {
            e(true);
            faceTecSessionActivity.B();
            c((String) dm.b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{cc.DISABLED, Boolean.valueOf(this.j)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748));
        } else {
            c((String) dm.b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{cc.STARTING, Boolean.valueOf(this.j)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748));
        }
        this.b.d.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        this.b.a().animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        c(true);
        this.b.a(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.w();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void w() {
        d(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        g();
        this.b.a.animate().alpha(0.0f).setDuration(500L).setListener(null).start();
        ViewPropertyAnimator listener = this.b.c.animate().alpha(0.0f).setDuration(500L).setListener(null);
        da daVar = this.b;
        Objects.requireNonNull(daVar);
        listener.withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.s();
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        c((String) dm.b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{cc.WEAK_CONNECTION, Boolean.valueOf(this.j)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748));
        this.b.a.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        this.b.c.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        c(true);
        this.b.a(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.p();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        d(false);
    }

    final void a() {
        this.b.e(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.o();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        e(true);
        c(false);
        this.b.a.animate().alpha(0.0f).setDuration(500L).setListener(null).start();
        ViewPropertyAnimator listener = this.b.c.animate().alpha(0.0f).setDuration(500L).setListener(null);
        da daVar = this.b;
        Objects.requireNonNull(daVar);
        listener.withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.t();
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        c((String) dm.b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{cc.SCANNING, Boolean.valueOf(this.j)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748));
        this.b.a.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        this.b.c.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        this.b.a(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.q();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        d(true);
    }

    private void b() {
        this.b.e(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.l();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        e(true);
        c(false);
        ViewPropertyAnimator listener = this.b.d.animate().alpha(0.0f).setDuration(500L).setListener(null);
        da daVar = this.b;
        Objects.requireNonNull(daVar);
        listener.withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m();
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        d();
        this.b.a().setVisibility(8);
        this.b.b.setVisibility(0);
    }

    private void c(boolean z) {
        float f = z ? 1.0f : 0.0f;
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.b.getActivity();
        if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            this.b.g.animate().alpha(f).setDuration(500L).setListener(null).start();
            this.b.g.setEnabled(z);
        } else {
            faceTecSessionActivity.f141x.animate().alpha(f).setDuration(500L).setListener(null).start();
            faceTecSessionActivity.f141x.setEnabled(z);
        }
    }

    private void c(final String str) {
        if (this.b.getActivity() == null) {
            return;
        }
        this.b.e(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(String str) {
        this.b.c.setText(str);
    }

    private void e(boolean z) {
        this.g = z;
        if (z) {
            j();
            b(true);
            this.b.e(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.k();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.b.j.animate().alpha(0.0f).setDuration(500L).setListener(null).start();
    }

    private void b(boolean z) {
        this.h = z;
        if (z) {
            j();
            this.b.e(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.n();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.b.j.a(false, this.b.j.getAlpha() > 0.0f);
    }

    private void j() {
        Handler handler = this.a;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        if (this.h || this.b.j.getAlpha() != 1.0f || this.b.j.isEnabled()) {
            return;
        }
        this.b.j.a(true, this.b.j.getAlpha() > 0.0f);
    }

    private void g() {
        int i;
        if (((FaceTecSessionActivity) this.e.get()).r) {
            return;
        }
        if (this.b.j.getAlpha() == 1.0f) {
            i = 0;
        } else {
            i = bd.b ? 30000 : PlaybackException.ERROR_CODE_DRM_UNSPECIFIED;
        }
        j();
        e(false);
        b(false);
        Handler handler = this.a;
        da daVar = this.b;
        Objects.requireNonNull(daVar);
        handler.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h();
            }
        }), i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        if (this.g) {
            return;
        }
        ViewPropertyAnimator listener = this.b.j.animate().alpha(1.0f).setDuration(this.b.j.getAlpha() == 1.0f ? 0 : 500).setListener(null);
        da daVar = this.b;
        Objects.requireNonNull(daVar);
        listener.withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f();
            }
        }));
    }

    final void d(boolean z, final boolean z2) {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.e.get();
        if (faceTecSessionActivity.s || faceTecSessionActivity.t) {
            return;
        }
        if (this.c == null) {
            this.c = ea.b(faceTecSessionActivity, faceTecSessionActivity.A, bd.j);
        }
        if (this.c == null) {
            a(false);
            return;
        }
        if (faceTecSessionActivity.G) {
            return;
        }
        try {
            ea eaVar = this.c;
            Class<?> cls = faceTecSessionActivity.getClass();
            String str = faceTecSessionActivity.l;
            Activity activity = eaVar.e.get();
            if (activity == null) {
                t.a(faceTecSessionActivity, eh.Unknown, "did not start");
                a(false);
                return;
            }
            eaVar.d = str;
            Intent intent = new Intent(activity, cls);
            intent.addFlags(536870912);
            eaVar.a.enableForegroundDispatch(activity, PendingIntent.getActivity(activity, 0, intent, ea.e()), null, new String[][]{new String[]{"android.nfc.tech.IsoDep"}});
            if (z || this.b.getActivity() == null) {
                return;
            }
            this.b.e(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.i(z2);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            t.a(faceTecSessionActivity, eh.Unknown, e.getMessage());
            a(false);
        }
    }

    final void e() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.e.get();
        c();
        b();
        faceTecSessionActivity.s = true;
        faceTecSessionActivity.I = true;
        faceTecSessionActivity.D();
    }

    private void a(boolean z) {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.e.get();
        b();
        faceTecSessionActivity.s = true;
        faceTecSessionActivity.d(z);
    }

    final void c() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.e.get();
        if (this.c != null) {
            if (!faceTecSessionActivity.G) {
                try {
                    this.c.c();
                } catch (Exception unused) {
                }
            }
            this.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        if (this.h) {
            return;
        }
        int i = (this.b.j.getAlpha() == 1.0f && this.b.j.isEnabled()) ? 0 : 4000;
        b(false);
        Handler handler = this.a;
        da daVar = this.b;
        Objects.requireNonNull(daVar);
        handler.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.ce$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i();
            }
        }), i);
    }

    static /* synthetic */ void b(ce ceVar, String str) throws Throwable {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) ceVar.e.get();
        faceTecSessionActivity.t = false;
        ceVar.c();
        if (!str.isEmpty()) {
            t.a(faceTecSessionActivity, eh.Unknown, str);
        }
        ceVar.a(true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0032, code lost:
    
        if (r3.p > 5) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ void c(final com.facetec.sdk.ce r2, com.facetec.sdk.eh r3, java.lang.String r4) throws java.lang.Throwable {
        /*
            java.lang.ref.WeakReference<com.facetec.sdk.bf> r0 = r2.e
            java.lang.Object r0 = r0.get()
            com.facetec.sdk.FaceTecSessionActivity r0 = (com.facetec.sdk.FaceTecSessionActivity) r0
            r1 = 0
            r0.t = r1
            r2.c()
            com.facetec.sdk.t.a(r0, r3, r4)
            com.facetec.sdk.eh r4 = com.facetec.sdk.eh.ConnectionError
            if (r3 == r4) goto L19
            com.facetec.sdk.eh r4 = com.facetec.sdk.eh.UnknownRetry
            if (r3 != r4) goto L35
        L19:
            java.lang.ref.WeakReference<com.facetec.sdk.bf> r3 = r2.e
            java.lang.Object r3 = r3.get()
            com.facetec.sdk.FaceTecSessionActivity r3 = (com.facetec.sdk.FaceTecSessionActivity) r3
            boolean r4 = r3.r
            r0 = 1
            if (r4 != 0) goto L39
            int r4 = r3.p
            int r4 = r4 + r0
            r3.p = r4
            com.facetec.sdk.da r4 = r2.b
            if (r4 == 0) goto L39
            int r3 = r3.p
            r4 = 5
            if (r3 > r4) goto L35
            goto L39
        L35:
            r2.a(r1)
            return
        L39:
            r2.d(r0, r1)
            com.facetec.sdk.da r3 = r2.b
            com.facetec.sdk.ce$$ExternalSyntheticLambda0 r4 = new com.facetec.sdk.ce$$ExternalSyntheticLambda0
            r4.<init>()
            r3.e(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ce.c(com.facetec.sdk.ce, com.facetec.sdk.eh, java.lang.String):void");
    }
}
