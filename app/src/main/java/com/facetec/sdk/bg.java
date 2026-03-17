package com.facetec.sdk;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.au;
import com.facetec.sdk.b;
import com.facetec.sdk.bf;
import com.facetec.sdk.bl;
import com.facetec.sdk.bz;
import com.facetec.sdk.cn;
import com.facetec.sdk.gj;

/* JADX INFO: loaded from: classes4.dex */
abstract class bg extends au {
    private bz A;
    private cn.e D;
    protected ImageView a;
    protected RelativeLayout b;
    protected ViewGroup c;
    protected bh d;
    protected e e;
    protected View f;
    protected Animator g;
    protected ViewGroup i;
    private ImageView l;
    private TextView n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f135o;
    private TextView p;
    private TextView q;
    private ImageView r;
    private TextView s;
    private TextView t;
    private View u;
    private Animator v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Handler f136x;
    private AnimatorSet y;
    private Runnable z;
    private boolean w = false;
    protected boolean j = false;
    protected boolean h = false;
    protected boolean m = false;
    boolean k = false;
    private Handler C = new Handler(Looper.getMainLooper());
    private au.b B = null;
    private final bz.d H = new bz.d() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda7
        @Override // com.facetec.sdk.bz.d
        public final void onDarkLightDetected() {
            this.f$0.H();
        }
    };
    private final ViewTreeObserver.OnGlobalLayoutListener I = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.facetec.sdk.bg.3
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (bg.this.k) {
                return;
            }
            bg.this.k = true;
            float fA = dm.a() * dm.b();
            int iD = (int) (ay.d(50) * fA);
            int iD2 = (int) (ay.d(35) * fA);
            int iD3 = dm.d();
            float f = iD3 / 2.0f;
            int iRound = Math.round(f);
            int iRound2 = Math.round(f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bg.this.i.getLayoutParams();
            layoutParams.setMargins(0, 0, 0, iD3);
            bg.this.i.setLayoutParams(layoutParams);
            bg.this.e.setLayoutParams(new LinearLayout.LayoutParams((int) ((dp.b().width * dm.b()) - (iD3 << 1)), iD));
            bg.this.e.requestLayout();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bg.this.a.getLayoutParams();
            layoutParams2.setMargins(iRound, iRound, 0, 0);
            layoutParams2.setMarginStart(iRound);
            layoutParams2.setMarginEnd(iRound);
            bg.this.a.setLayoutParams(layoutParams2);
            bg.this.a.setPadding(iRound2, iRound2, iRound2, iRound2);
            bg.this.a.getLayoutParams().height = iD2;
            bg.this.a.getLayoutParams().width = iD2;
            bg.this.a.requestLayout();
            bg.this.f.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$o$--V, reason: not valid java name */
    public static /* synthetic */ void m778instrumented$0$o$V(bg bgVar, View view) {
        Callback.onClick_enter(view);
        try {
            bgVar.c(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    protected abstract void a();

    protected abstract void b();

    protected abstract void d();

    protected abstract void e();

    protected abstract boolean f();

    protected abstract void i();

    protected final void m() {
        this.w = false;
    }

    protected bg() {
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        x();
        e eVar = this.e;
        if (eVar != null) {
            eVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.I);
        }
    }

    final bf h() {
        return (bf) getActivity();
    }

    final bl g() {
        return (bl) getActivity();
    }

    private cn r() {
        bl blVarG = g();
        if (blVarG != null) {
            return blVarG.a;
        }
        return null;
    }

    @Override // com.facetec.sdk.au, android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public void onPause() {
        Runnable runnable;
        super.onPause();
        this.u.removeCallbacks(null);
        AnimatorSet animatorSet = this.y;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        Handler handler = this.f136x;
        if (handler == null || (runnable = this.z) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    @Override // android.app.Fragment
    public Animator onCreateAnimator(int i, boolean z, int i2) {
        Animator animator;
        Animator animator2;
        return (!z || (animator2 = this.v) == null) ? (z || (animator = this.g) == null) ? super.onCreateAnimator(i, z, i2) : animator : animator2;
    }

    @Override // android.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.facetec_guidance_fragment, viewGroup, false);
        this.u = viewInflate;
        return viewInflate;
    }

    @Override // android.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        az.e = false;
        this.f = view.findViewById(R.id.centerContentView);
        this.d = (bh) view.findViewById(R.id.zoomDialogBackground);
        this.i = (ViewGroup) view.findViewById(R.id.bottomLayout);
        this.c = (ViewGroup) view.findViewById(R.id.zoomDialogForeground);
        this.a = (ImageView) view.findViewById(R.id.backButton);
        this.f135o = (TextView) view.findViewById(R.id.zoomDialogIconSubtext);
        this.l = (ImageView) view.findViewById(R.id.iconImageView);
        this.n = (TextView) view.findViewById(R.id.zoomDialogHeader);
        this.q = (TextView) view.findViewById(R.id.messageView1);
        this.p = (TextView) view.findViewById(R.id.messageView2);
        this.t = (TextView) view.findViewById(R.id.zoomDialogText3);
        this.s = (TextView) view.findViewById(R.id.zoomDialogText4);
        this.e = (e) view.findViewById(R.id.zoomDialogActionButton);
        this.b = (RelativeLayout) view.findViewById(R.id.guidanceTransitionView);
        bl blVarG = g();
        if (r() != null && blVarG != null && blVarG.a() == bf.e.GRANTED && !this.h) {
            e(blVarG, this.m);
        }
        this.r = blVarG.f141x;
        o();
    }

    final ImageView j() {
        if (FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            return this.r;
        }
        if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            return this.a;
        }
        return null;
    }

    final void c(boolean z) {
        if (c() && FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            this.r.setEnabled(z);
        }
    }

    final void b(final boolean z, int i, int i2) {
        final ImageView imageViewJ;
        if (c() && (imageViewJ = j()) != null) {
            float f = z ? 1.0f : 0.0f;
            if (i == 0 && i2 == 0) {
                imageViewJ.setAlpha(f);
                imageViewJ.setVisibility(z ? 0 : 8);
            } else {
                if (z) {
                    imageViewJ.setVisibility(0);
                }
                imageViewJ.animate().alpha(f).setDuration(i).setStartDelay(i2).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(z, imageViewJ);
                    }
                })).start();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, ImageView imageView) {
        if (c() && !z) {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        bl blVarG = g();
        if (blVarG != null) {
            blVarG.N.a(Boolean.TRUE);
        }
    }

    private void b(cv cvVar) {
        if (f()) {
            if (eb.d()) {
                if (this.e.isEnabled()) {
                    return;
                }
                this.e.a(true, true);
                return;
            }
            int i = AnonymousClass1.b[cvVar.ordinal()];
            if (i == 1) {
                if (this.e.isEnabled()) {
                    return;
                }
                this.e.a(true, true);
            } else if (i == 2 && this.e.isEnabled() && !this.j) {
                this.e.a(false, true);
            }
        }
    }

    private void s() {
        x();
        cn cnVarR = r();
        if (cnVarR != null) {
            cnVarR.b(this.D);
            this.D = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(cs csVar, cr crVar, ct ctVar, cv cvVar) {
        bl blVarG;
        if (this.w || !c() || (blVarG = g()) == null) {
            return;
        }
        if (csVar == cs.TIMEOUT_GO_TO_RETRY) {
            if (blVarG.a != null) {
                cn cnVar = blVarG.a;
                if (cn.k() && f()) {
                    s();
                    q().run();
                    return;
                }
            }
            b(cvVar);
            s();
            blVarG.h();
            return;
        }
        if (csVar == cs.DETECTING_LIGHT_MODE) {
            b(cvVar);
            int i = AnonymousClass1.c[crVar.ordinal()];
            if (i == 2) {
                blVarG.N.b();
            } else if (i == 3) {
                blVarG.N.a(Boolean.FALSE);
            }
            if (cvVar == cv.ENABLE) {
                boolean zF = f();
                boolean z = this.j;
                boolean zIsEnabled = this.e.isEnabled();
                boolean z2 = this.B != null;
                if (zF && z && zIsEnabled && !z2) {
                    t();
                    au.b bVarQ = q();
                    this.B = bVarQ;
                    this.C.postDelayed(bVarQ, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
                    return;
                }
                return;
            }
            t();
            return;
        }
        s();
    }

    private au.b q() {
        return new au.b(new Runnable() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.z();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        t();
        if (g() == null || g().G) {
            return;
        }
        boolean zF = f();
        boolean z = this.j || eb.d();
        boolean zIsEnabled = this.e.isEnabled();
        if (zF && z && zIsEnabled) {
            D();
        }
    }

    private void t() {
        this.C.removeCallbacksAndMessages(null);
        this.B = null;
    }

    private void y() {
        this.f136x = new Handler();
        Runnable runnable = new Runnable() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.C();
            }
        };
        this.z = runnable;
        this.f136x.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void C() {
        if (c() && !this.e.d && !this.w && this.e.isEnabled()) {
            this.e.a(true, false);
        }
        this.f136x.postDelayed(this.z, 5000L);
    }

    protected final void e(final Context context, final boolean z) {
        bl blVarG = g();
        if (blVarG != null) {
            blVarG.H = bl.d.PRE_SESSION_STARTED;
        }
        a(new Runnable() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(context, z);
            }
        }, 20L);
        y();
        if (FaceTecSDK.e == FaceTecSDK.b.NORMAL) {
            if (r() != null) {
                v();
            }
            a(new Runnable() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.B();
                }
            }, 185L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Context context, boolean z) {
        cn cnVarR = r();
        if (cnVarR != null) {
            cn.e eVar = new cn.e() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda3
                @Override // com.facetec.sdk.cn.e
                public final void onPreSessionProgress(cs csVar, cr crVar, ct ctVar, cv cvVar) {
                    this.f$0.e(csVar, crVar, ctVar, cvVar);
                }
            };
            this.D = eVar;
            cnVarR.c(eVar);
            if (cnVarR.b(context, z) || g() == null) {
                return;
            }
            g().d(as.y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        cn cnVarR = r();
        bz bzVar = this.A;
        if (bzVar == null || cnVarR == null) {
            return;
        }
        bzVar.d(this.H, cnVarR);
    }

    private void v() {
        if (g() == null) {
            return;
        }
        dk.e(new Runnable() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.A();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A() {
        this.A = bz.a(g());
    }

    private void x() {
        bz bzVar = this.A;
        if (bzVar != null) {
            bzVar.c();
            this.A = null;
        }
    }

    final void n() {
        if (this.a == null || FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            return;
        }
        this.a.setImageResource(((Integer) dm.b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue());
    }

    final void k() {
        if (c()) {
            e eVar = this.e;
            if (eVar == null || this.a == null) {
                t.c(g(), c.NON_FATAL_ERROR, "XML views are null unexpectedly. [0]", (Throwable) null);
            } else {
                eVar.b();
            }
            a();
        }
    }

    protected void o() {
        this.a.setEnabled(false);
        c(false);
        if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            this.a.setImageResource(((Integer) dm.b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue());
        }
        int i = AnonymousClass1.d[FaceTecSDK.a.f123o.d.ordinal()];
        if (i == 2) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.a.getLayoutParams();
            layoutParams.removeRule(20);
            layoutParams.addRule(21);
            this.a.setLayoutParams(layoutParams);
        } else if (i == 3 || i == 4) {
            this.a.setVisibility(8);
        }
        float fA = dm.a() * dm.b();
        dm.d(this.b);
        this.f135o.setTypeface(bo.c);
        float f = 20.0f * fA;
        this.f135o.setTextSize(2, f);
        dm.c(this.f135o);
        this.f135o.setLineSpacing(0.0f, 1.1f);
        this.n.setTypeface(bo.b);
        dm.c(this.n);
        this.n.setTypeface(bo.b);
        this.n.setTextSize(2, fA * 28.0f);
        this.n.setLineSpacing(0.0f, 1.1f);
        this.q.setTypeface(bo.c);
        this.p.setTypeface(bo.c);
        this.t.setTypeface(bo.c);
        this.s.setTypeface(bo.c);
        this.q.setTextSize(2, f);
        this.p.setTextSize(2, f);
        this.t.setTextSize(2, f);
        this.s.setTextSize(2, f);
        this.q.setLineSpacing(0.0f, 1.1f);
        this.p.setLineSpacing(0.0f, 1.1f);
        this.t.setLineSpacing(0.0f, 1.1f);
        this.s.setLineSpacing(0.0f, 1.1f);
        dm.c(this.q);
        dm.c(this.p);
        dm.c(this.t);
        dm.c(this.s);
        this.e.setEnabled(false);
        this.e.a();
        this.e.setAlpha(0.0f);
        this.f.setAlpha(0.0f);
        b(false, 0, 0);
        this.e.getViewTreeObserver().addOnGlobalLayoutListener(this.I);
        ay.c(getActivity());
        this.a.setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bg.m778instrumented$0$o$V(this.f$0, view);
            }
        });
        this.a.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda10
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.c(view, motionEvent);
            }
        });
        this.e.b(new au.b(new Runnable() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.D();
            }
        }));
        this.u.post(new au.b(new Runnable() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.u();
            }
        }));
    }

    /* JADX INFO: renamed from: com.facetec.sdk.bg$1, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[FaceTecCancelButtonCustomization.ButtonLocation.values().length];
            d = iArr;
            try {
                iArr[FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[FaceTecCancelButtonCustomization.ButtonLocation.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[cr.values().length];
            c = iArr2;
            try {
                iArr2[cr.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[cr.DARK_AS_POSSIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                c[cr.BRIGHT_AS_POSSIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[cv.values().length];
            b = iArr3;
            try {
                iArr3[cv.ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[cv.DISABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    private /* synthetic */ void c(View view) {
        this.a.setAlpha(1.0f);
        this.a.setEnabled(false);
        c(false);
        this.e.a(false, true);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean c(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.a.setAlpha(0.4f);
        } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > this.a.getWidth() + this.a.getLeft() + 10 || motionEvent.getY() < 0.0f || motionEvent.getY() > this.a.getHeight() + this.a.getTop() + 10) {
            this.a.setAlpha(1.0f);
        } else if (motionEvent.getAction() == 1) {
            this.a.performClick();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        if (getActivity() != null) {
            c(true);
            this.a.setEnabled(true);
            this.e.setEnabled(true);
            e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void D() {
        this.w = true;
        this.a.setEnabled(false);
        c(false);
        this.e.a(false, true);
        this.g = ObjectAnimator.ofFloat((Object) null, "alpha", 1.0f, 0.0f).setDuration(1000L);
        l();
    }

    protected final void a(final Runnable runnable, int i) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.y = animatorSet;
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.c, (Property<ViewGroup, Float>) View.ALPHA, 1.0f, 0.0f));
        this.y.setDuration(i);
        this.y.addListener(new b() { // from class: com.facetec.sdk.bg$$ExternalSyntheticLambda6
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                runnable.run();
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
        this.y.start();
    }

    protected void l() {
        d();
    }

    protected static void p() {
        cf.b = false;
        cq.z(false);
    }
}
