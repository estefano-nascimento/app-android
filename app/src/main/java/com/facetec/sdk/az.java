package com.facetec.sdk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.au;
import com.facetec.sdk.cn;
import com.facetec.sdk.cy;
import com.facetec.sdk.eb;
import com.facetec.sdk.gj;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes4.dex */
public final class az extends au {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static char C;
    private static int E;
    private static char F;
    private static char G;
    private static int H;
    private static char I;
    private static int L;
    private static int N;
    public static boolean e;
    private TextView a;
    public ImageView b;
    ct c;
    private LinearLayout d;
    private e f;
    private View g;
    private dc i;
    private cy j;
    private Handler l;
    private Handler m;
    private Handler n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private FrameLayout f133o;
    private Semaphore v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Handler f134x;
    private boolean h = false;
    private boolean k = false;
    private boolean s = false;
    private boolean r = false;
    private boolean p = false;
    private boolean t = false;
    private cm q = null;
    private boolean u = false;
    private final int y = (int) ay.d(12);
    private boolean w = false;
    private boolean A = false;
    private final ViewTreeObserver.OnGlobalLayoutListener B = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.facetec.sdk.az.3
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            az.e(az.this);
            if (az.b(az.this)) {
                return;
            }
            az.d(az.this);
            float fA = dm.a();
            float fB = dm.b();
            int iD = dm.d();
            int iD2 = (int) (ay.d(35) * fB * fA);
            float f = iD / 2.0f;
            int iRound = Math.round(f);
            int iRound2 = Math.round(f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) az.this.b.getLayoutParams();
            layoutParams.setMargins(iRound, iRound, 0, 0);
            layoutParams.setMarginStart(iRound);
            layoutParams.setMarginEnd(iRound);
            az.this.b.setLayoutParams(layoutParams);
            az.this.b.setPadding(iRound2, iRound2, iRound2, iRound2);
            az.this.b.getLayoutParams().height = iD2;
            az.this.b.getLayoutParams().width = iD2;
            az.this.b.requestLayout();
        }
    };
    private final Runnable z = new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.k();
        }
    };
    private final cn.e D = new cn.e() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda2
        @Override // com.facetec.sdk.cn.e
        public final void onPreSessionProgress(cs csVar, cr crVar, ct ctVar, cv cvVar) {
            this.f$0.b(csVar, crVar, ctVar, cvVar);
        }
    };

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r5, short r6, int r7) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 112
            int r7 = r7 * 3
            int r7 = 4 - r7
            byte[] r0 = com.facetec.sdk.az.$$c
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            r4 = r0[r7]
            int r3 = r3 + 1
        L26:
            int r5 = r5 + r4
            int r7 = r7 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.az.$$e(byte, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void J(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.facetec.sdk.az.$$a
            int r8 = r8 * 3
            int r6 = r6 + 97
            int r7 = r7 + 4
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L15
            r3 = r7
            r7 = r8
            r4 = r2
            goto L2e
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            r4 = r0[r7]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2e:
            int r6 = -r6
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.az.J(short, int, short, java.lang.Object[]):void");
    }

    public static /* synthetic */ Object a(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = (~i5) | i7;
        int i9 = (~i3) | (~i8);
        int i10 = i5 | i7;
        int i11 = ~(i8 | i3);
        int i12 = i + i3 + i6 + (1075552530 * i2) + ((-1519595880) * i4);
        int i13 = i12 * i12;
        int i14 = (251836610 * i) + 257048825 + (251838484 * i3) + (i9 * 937) + (i10 * (-937)) + (i11 * 937) + (251837547 * i6) + (1710852742 * i2) + ((-1855850104) * i4) + ((-1244921856) * i13);
        switch (((i * (-1050772794)) - 1639710720) + (i3 * (-2116975300)) + (i9 * (-533101253)) + (i10 * 533101253) + (i11 * (-533101253)) + (i6 * (-1583874048)) + (i2 * (-189792256)) + (i4 * 1111490560) + (i13 * 1415839744) + (i14 * i14 * (-1300496384))) {
            case 1:
                return b(objArr);
            case 2:
                return e(objArr);
            case 3:
                return c(objArr);
            case 4:
                return a(objArr);
            case 5:
                return i(objArr);
            case 6:
                return f(objArr);
            case 7:
                az azVar = (az) objArr[0];
                E = (H + 125) % 128;
                azVar.e();
                E = (H + 89) % 128;
                return null;
            case 8:
                final az azVar2 = (az) objArr[0];
                bl blVar = (bl) azVar2.getActivity();
                if (blVar != null) {
                    blVar.N.e();
                }
                final bf bfVarH = azVar2.h();
                if (azVar2.c()) {
                    E = (H + 105) % 128;
                    if (bfVarH != null) {
                        azVar2.f();
                        cg.d(bfVarH);
                        if (azVar2.s) {
                            E = (H + 73) % 128;
                            ap.e(bfVarH, ar.FT_EVENT_FACESCAN_SESSION_FAIL);
                        }
                        a(-1443584754, ob.c(), 1443584754, new Object[]{azVar2, new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda16
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.e(bfVarH);
                            }
                        }), false}, ob.c(), ob.c(), ob.c());
                        H = (E + 99) % 128;
                    }
                }
                return null;
            default:
                return d(objArr);
        }
    }

    static void d() {
        C = (char) 13757;
        F = (char) 63303;
        G = (char) 3946;
        I = (char) 17332;
    }

    static void init$0() {
        $$a = new byte[]{2, 98, -91, -34};
        $$b = 220;
    }

    static void init$1() {
        $$c = new byte[]{74, -4, 35, -5};
        $$d = 63;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$1$onViewCreated$-Landroid-view-View-Landroid-os-Bundle--V, reason: not valid java name */
    public static /* synthetic */ void m771x1be12ce7(az azVar, bf bfVar, View view) {
        Callback.onClick_enter(view);
        try {
            azVar.b(bfVar, view);
        } finally {
            Callback.onClick_exit();
        }
    }

    static /* synthetic */ void a(az azVar) {
        dc dcVar;
        int i = H + 77;
        E = i % 128;
        int i2 = 2;
        if (i % 2 != 0) {
            eb.b();
            dcVar = azVar.i;
            i2 = 5;
        } else {
            eb.b();
            dcVar = azVar.i;
        }
        dcVar.setImportantForAccessibility(i2);
        azVar.i.setOnTouchListener(null);
    }

    static /* synthetic */ boolean b(az azVar) {
        int i = (H + 11) % 128;
        E = i;
        boolean z = azVar.t;
        H = (i + 69) % 128;
        return z;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        az azVar = (az) objArr[0];
        int i = (H + 111) % 128;
        E = i;
        azVar.t = true;
        int i2 = i + 63;
        H = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 58 / 0;
        }
        return true;
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        L = 0;
        N = 1;
        E = 0;
        H = 1;
        d();
        e = false;
        L = (N + 17) % 128;
    }

    static az a() {
        az azVar = new az();
        E = (H + 73) % 128;
        return azVar;
    }

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.s = false;
        this.r = false;
        this.p = false;
        this.v = new Semaphore(1);
        E = (H + 57) % 128;
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        E = (H + 55) % 128;
        View viewInflate = layoutInflater.inflate(R.layout.facetec_facescan_fragment, viewGroup, false);
        E = (H + 121) % 128;
        return viewInflate;
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        String str;
        dc dcVar;
        View.OnTouchListener onTouchListener;
        super.onViewCreated(view, bundle);
        final bf bfVarH = h();
        cn cnVarJ = j();
        if (cnVarJ == null) {
            return;
        }
        t.e = as.f130o;
        e eVar = new e();
        this.f = eVar;
        cnVarJ.d(eVar);
        cs csVarO = cnVarJ.o();
        ct ctVarM = cnVarJ.m();
        cl clVarS = cnVarJ.s();
        if (csVarO != cs.READY_TO_START_FACESCAN_SESSION) {
            cnVarJ.c(this.D);
        }
        this.d = (LinearLayout) view.findViewById(R.id.zoomLogoContainer);
        this.a = (TextView) view.findViewById(R.id.zoomLogoText);
        String packageName = bfVarH.getPackageName();
        ImageView imageView = (ImageView) view.findViewById(R.id.securityWatermark);
        int i = AnonymousClass1.a[FaceTecSDK.a.securityWatermarkImage.ordinal()];
        if (i == 1) {
            imageView.setImageDrawable(ContextCompat.getDrawable(getActivity(), R.drawable.facetec_internal_zoom_watermark));
        } else if (i == 2) {
            imageView.setImageDrawable(ContextCompat.getDrawable(getActivity(), R.drawable.facetec_internal_facetec_watermark));
        } else if (i == 3) {
            imageView.setImageDrawable(ContextCompat.getDrawable(getActivity(), R.drawable.facetec_internal_facetec_powered_by_watermark));
        }
        float fA = dm.a();
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, (int) (dp.d().heightPixels * dm.b() * 0.15f * fA)));
        this.a.setVisibility(0);
        this.a.setTextSize(dm.b() * 8.0f * fA);
        if (packageName.contains("com.facetec.zoomlogin")) {
            this.a.setText("v9.7.108");
        } else {
            TextView textView = this.a;
            if (Build.CPU_ABI.equals("arm64-v8a")) {
                H = (E + 17) % 128;
                str = " 64-bit";
            } else {
                str = "";
            }
            textView.setText("v9.7.108".concat(str));
        }
        this.d.setPadding(0, 0, 0, 12);
        this.i = (dc) view.findViewById(R.id.zoomOval);
        this.g = view.findViewById(R.id.instructionsBackground);
        this.b = (ImageView) view.findViewById(R.id.backButton);
        cy cyVar = (cy) view.findViewById(R.id.zoomProgressBar);
        this.j = cyVar;
        cyVar.setVisibility(4);
        cyVar.a = (TextView) cyVar.findViewById(R.id.feedbackText);
        cyVar.a.setImportantForAccessibility(2);
        TextViewCompat.ColorUtils(cyVar.a, 1);
        TextViewCompat.ColorUtilsCompanion(cyVar.a, 5, 50, 1, 2);
        int iA = cy.a(clVarS);
        cyVar.b = clVarS;
        if (csVarO != cs.READY_TO_START_FACESCAN_SESSION) {
            switch (cy.AnonymousClass3.b[ctVarM.ordinal()]) {
                case 1:
                    cyVar.e = ct.FRAME_YOUR_FACE;
                    break;
                case 2:
                    cyVar.e = ct.FRAME_YOUR_FACE;
                    break;
                case 3:
                    cyVar.e = ct.WEARING_SUNGLASSES;
                    break;
                case 4:
                    cyVar.e = ct.BAD_POSE;
                    break;
                case 5:
                    cyVar.e = ct.TOO_BRIGHT;
                    break;
                case 6:
                    cyVar.e = ct.TOO_DARK;
                    break;
                case 7:
                    cyVar.e = ct.MAKING_FACE;
                    break;
                case 8:
                    cyVar.e = ct.HOLD_STEADY_3;
                    break;
                case 9:
                    cyVar.e = ct.HOLD_STEADY_2;
                    break;
                case 10:
                    cyVar.e = ct.HOLD_STEADY_1;
                    break;
                case 11:
                    cyVar.e = ct.MOVE_CLOSER;
                    break;
                case 12:
                    cyVar.e = ct.MOVE_AWAY;
                    break;
            }
            iA = cy.a(cyVar.e);
        }
        eb.d(iA);
        dl.d(cyVar.a, iA);
        cyVar.a.setTypeface(FaceTecSDK.a.l.textFont);
        dm.a(cyVar.a);
        GradientDrawable gradientDrawableX = dm.x(cyVar.getContext());
        cyVar.c = cyVar.findViewById(R.id.zoomFeedbackContainer);
        cyVar.c.setBackground(gradientDrawableX);
        cyVar.setPadding(10, 10, 10, 15);
        cyVar.c.setElevation(ay.d(FaceTecSDK.a.l.elevation));
        cyVar.c.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        cyVar.c.setClipToOutline(false);
        cyVar.c.requestLayout();
        cyVar.f = ObjectAnimator.ofFloat(cyVar.a, (Property<TextView, Float>) View.ALPHA, 0.0f);
        cyVar.f.setDuration(500L);
        cyVar.f.addListener(cyVar.h);
        cyVar.j = ObjectAnimator.ofFloat(cyVar.a, (Property<TextView, Float>) View.ALPHA, 1.0f);
        cyVar.j.setDuration(500L);
        float fD = ay.d(dm.g().height);
        float fB = dm.b();
        float fD2 = ay.d(dm.g().width);
        float fB2 = dm.b();
        cyVar.a.getLayoutParams().height = (int) (fD * fB);
        cyVar.a.getLayoutParams().width = (int) (fD2 * fB2);
        int iRound = Math.round(ay.d(10) * dm.b() * dm.a());
        cyVar.a.setPadding(iRound, Math.round(iRound * 1.1f), iRound, iRound);
        cyVar.a.requestLayout();
        cy cyVar2 = this.j;
        if (cyVar2.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) cyVar2.getLayoutParams();
            ((Integer) dm.b(gj.AnonymousClass19.a(), 212228493, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -212228465)).intValue();
            layoutParams.addRule(13, -1);
            layoutParams.setMargins(0, 0, 0, 0);
            cyVar2.requestLayout();
        }
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.transitionView);
        this.f133o = frameLayout;
        dm.e(frameLayout);
        this.n = new Handler(Looper.getMainLooper());
        this.l = new Handler();
        if (csVarO == cs.READY_TO_START_FACESCAN_SESSION) {
            int i2 = E + 17;
            H = i2 % 128;
            if (i2 % 2 != 0) {
                d((Context) bfVarH);
            } else {
                d((Context) bfVarH);
                throw null;
            }
        }
        if (eb.d()) {
            int i3 = H + 27;
            E = i3 % 128;
            if (i3 % 2 != 0) {
                ((FaceTecSessionActivity) bfVarH).setTitle(" ");
                this.i.setImportantForAccessibility(0);
                this.i.setContentDescription(bfVarH.getString(R.string.FaceTec_accessibility_tap_guidance));
                dcVar = this.i;
                onTouchListener = new View.OnTouchListener() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return az.e(bfVarH, view2, motionEvent);
                    }
                };
            } else {
                ((FaceTecSessionActivity) bfVarH).setTitle(" ");
                this.i.setImportantForAccessibility(1);
                this.i.setContentDescription(bfVarH.getString(R.string.FaceTec_accessibility_tap_guidance));
                dcVar = this.i;
                onTouchListener = new View.OnTouchListener() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                        return az.e(bfVarH, view2, motionEvent);
                    }
                };
            }
            dcVar.setOnTouchListener(onTouchListener);
        }
        this.b.setEnabled(true);
        if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            E = (H + 41) % 128;
            int iIntValue = ((Integer) dm.b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue();
            if (iIntValue == 0) {
                iIntValue = R.drawable.facetec_cancel;
                t.c(bfVarH, c.CANCEL_BUTTON_RESOURCE_ID_ERROR, (String) null, (Throwable) null);
            }
            this.b.setImageDrawable(ContextCompat.getDrawable(bfVarH, iIntValue));
        }
        int i4 = AnonymousClass1.e[FaceTecSDK.a.f123o.d.ordinal()];
        if (i4 == 2) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams2.removeRule(20);
            layoutParams2.addRule(21);
            this.b.setLayoutParams(layoutParams2);
        } else if (i4 == 3 || i4 == 4) {
            this.b.setVisibility(8);
        }
        this.b.getViewTreeObserver().addOnGlobalLayoutListener(this.B);
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                az.m771x1be12ce7(this.f$0, bfVarH, view2);
            }
        });
        this.b.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda13
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.a(view2, motionEvent);
            }
        });
        bf bfVarH2 = h();
        if (bfVarH2 != null) {
            H = (E + 37) % 128;
            bfVarH2.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.n();
                }
            });
        }
        this.k = false;
        this.i.setVisibility(0);
        this.i.setAlpha(1.0f);
        this.f133o.setAlpha(0.0f);
        this.b.setAlpha(0.0f);
        new Handler().postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.p();
            }
        }), 0L);
    }

    private static void K(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 53) % 128;
            charArray = str.toCharArray();
            $11 = ($10 + 73) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        ho hoVar = new ho();
        char[] cArr2 = new char[cArr.length];
        hoVar.b = 0;
        char[] cArr3 = new char[2];
        while (hoVar.b < cArr.length) {
            cArr3[0] = cArr[hoVar.b];
            cArr3[1] = cArr[hoVar.b + 1];
            int i2 = 58224;
            int i3 = 0;
            while (i3 < 16) {
                char c = cArr3[1];
                char c2 = cArr3[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i2) ^ ((c2 << 4) + ((char) (((long) G) ^ 2174069992062419062L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(I)};
                    Object objD = al.d(1497828241);
                    if (objD == null) {
                        objD = al.c((char) TextUtils.indexOf("", "", 0), (ViewConfiguration.getTouchSlop() >> 8) + Primes.SMALL_FACTOR_LIMIT, 22 - ExpandableListView.getPackedPositionChild(0L), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) C) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(F)};
                    int i4 = cCharValue + i2;
                    Object objD2 = al.d(1497828241);
                    if (objD2 == null) {
                        objD2 = al.c((char) View.MeasureSpec.makeMeasureSpec(0, 0), 211 - KeyEvent.normalizeMetaState(0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i2 -= 40503;
                    i3++;
                    $10 = ($11 + 87) % 128;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2[hoVar.b] = cArr3[0];
            cArr2[hoVar.b + 1] = cArr3[1];
            Object[] objArr4 = {hoVar, hoVar};
            Object objD3 = al.d(-2113314280);
            if (objD3 == null) {
                byte b = (byte) 0;
                objD3 = al.c((char) (View.MeasureSpec.getSize(0) + 31541), 1912 - ImageFormat.getBitsPerPixel(0), 24 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), 635836640, false, $$e(b, b, b), new Class[]{Object.class, Object.class});
            }
            ((Method) objD3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.az$1, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[FaceTecCancelButtonCustomization.ButtonLocation.values().length];
            e = iArr;
            try {
                iArr[FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                e[FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                e[FaceTecCancelButtonCustomization.ButtonLocation.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[FaceTecSecurityWatermarkImage.values().length];
            a = iArr2;
            try {
                iArr2[FaceTecSecurityWatermarkImage.FACETEC_ZOOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[FaceTecSecurityWatermarkImage.FACETEC.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[FaceTecSecurityWatermarkImage.FACETEC_POWERED_BY.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private /* synthetic */ void b(bf bfVar, View view) {
        int i = H + 95;
        E = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        if (this.s) {
            ap.e(bfVar, ar.FT_EVENT_FACESCAN_SESSION_FAIL);
            E = (H + 59) % 128;
        }
        bfVar.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ boolean a(android.view.View r7, android.view.MotionEvent r8) {
        /*
            r6 = this;
            int r7 = com.facetec.sdk.az.E
            r0 = 1
            int r7 = r7 + r0
            int r1 = r7 % 128
            com.facetec.sdk.az.H = r1
            int r7 = r7 % 2
            r1 = 0
            if (r7 == 0) goto Lb1
            int r7 = r8.getAction()
            if (r7 != 0) goto L1d
            android.widget.ImageView r7 = r6.b
            r8 = 1053609165(0x3ecccccd, float:0.4)
            r7.setAlpha(r8)
            goto La0
        L1d:
            int r7 = r8.getAction()
            r2 = 3
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r7 == r2) goto L9b
            float r7 = r8.getX()
            r2 = 0
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 < 0) goto L9b
            float r7 = r8.getX()
            android.widget.ImageView r4 = r6.b
            int r4 = r4.getWidth()
            android.widget.ImageView r5 = r6.b
            int r5 = r5.getLeft()
            int r4 = r4 + r5
            int r4 = r4 + 10
            float r4 = (float) r4
            int r7 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r7 > 0) goto L9b
            int r7 = com.facetec.sdk.az.E
            int r7 = r7 + 91
            int r4 = r7 % 128
            com.facetec.sdk.az.H = r4
            int r7 = r7 % 2
            if (r7 != 0) goto L5c
            float r7 = r8.getY()
            int r7 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r7 < 0) goto L9b
            goto L64
        L5c:
            float r7 = r8.getY()
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 < 0) goto L9b
        L64:
            float r7 = r8.getY()
            android.widget.ImageView r2 = r6.b
            int r2 = r2.getHeight()
            android.widget.ImageView r4 = r6.b
            int r4 = r4.getTop()
            int r2 = r2 + r4
            int r2 = r2 + 10
            float r2 = (float) r2
            int r7 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r7 <= 0) goto L7d
            goto L9b
        L7d:
            int r7 = r8.getAction()
            if (r7 != r0) goto La0
            android.widget.ImageView r7 = r6.b
            r7.setAlpha(r3)
            android.widget.ImageView r7 = r6.b
            r8 = 0
            r7.setEnabled(r8)
            com.facetec.sdk.bf r7 = r6.h()
            if (r7 != 0) goto L95
            return r8
        L95:
            android.widget.ImageView r7 = r6.b
            r7.performClick()
            goto La0
        L9b:
            android.widget.ImageView r7 = r6.b
            r7.setAlpha(r3)
        La0:
            int r7 = com.facetec.sdk.az.H
            int r7 = r7 + 51
            int r8 = r7 % 128
            com.facetec.sdk.az.E = r8
            int r7 = r7 % 2
            if (r7 != 0) goto Lad
            return r0
        Lad:
            r1.hashCode()
            throw r1
        Lb1:
            r8.getAction()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.az.a(android.view.View, android.view.MotionEvent):boolean");
    }

    private void e() {
        int i = E + 15;
        H = i % 128;
        if (i % 2 == 0) {
            int i2 = 32 / 0;
            if (this.b == null) {
                return;
            }
        } else if (this.b == null) {
            return;
        }
        this.b.getViewTreeObserver().removeOnGlobalLayoutListener(this.B);
        E = (H + 113) % 128;
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        E = (H + 85) % 128;
        super.onDestroy();
        e();
        int i = H + 19;
        E = i % 128;
        if (i % 2 != 0) {
            int i2 = 87 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
    
        return super.onCreateAnimator(r3, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0011, code lost:
    
        if (r4 != true) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0014, code lost:
    
        if (r4 == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        r3 = android.animation.ObjectAnimator.ofFloat((java.lang.Object) null, "alpha", 1.0f, 0.0f).setDuration(400L);
        com.facetec.sdk.az.E = (com.facetec.sdk.az.H + 61) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        return r3;
     */
    @Override // android.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.animation.Animator onCreateAnimator(int r3, boolean r4, int r5) {
        /*
            r2 = this;
            int r0 = com.facetec.sdk.az.E
            int r0 = r0 + 29
            int r1 = r0 % 128
            com.facetec.sdk.az.H = r1
            r1 = 2
            int r0 = r0 % r1
            if (r0 != 0) goto L14
            r0 = 10
            int r0 = r0 / 0
            r0 = 1
            if (r4 == r0) goto L31
            goto L16
        L14:
            if (r4 != 0) goto L31
        L16:
            float[] r3 = new float[r1]
            r3 = {x0036: FILL_ARRAY_DATA , data: [1065353216, 0} // fill-array
            r4 = 0
            java.lang.String r5 = "alpha"
            android.animation.ObjectAnimator r3 = android.animation.ObjectAnimator.ofFloat(r4, r5, r3)
            r4 = 400(0x190, double:1.976E-321)
            android.animation.ObjectAnimator r3 = r3.setDuration(r4)
            int r4 = com.facetec.sdk.az.H
            int r4 = r4 + 61
            int r4 = r4 % 128
            com.facetec.sdk.az.E = r4
            return r3
        L31:
            android.animation.Animator r3 = super.onCreateAnimator(r3, r4, r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.az.onCreateAnimator(int, boolean, int):android.animation.Animator");
    }

    private bf h() {
        int i = H + 113;
        E = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        bf bfVar = (bf) getActivity();
        int i2 = H + 93;
        E = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 0 / 0;
        }
        return bfVar;
    }

    private cn j() {
        H = (E + 43) % 128;
        bf bfVarH = h();
        if (bfVarH == null) {
            return null;
        }
        E = (H + 51) % 128;
        return bfVarH.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void p() {
        /*
            r8 = this;
            com.facetec.sdk.dc r0 = r8.i
            r1 = 0
            r0.setVisibility(r1)
            com.facetec.sdk.cy r0 = r8.j
            r0.a()
            com.facetec.sdk.dc r0 = r8.i
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r2 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r0 = r0.alpha(r2)
            r3 = 200(0xc8, double:9.9E-322)
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r3)
            r3 = 0
            android.view.ViewPropertyAnimator r0 = r0.setListener(r3)
            r0.start()
            android.widget.FrameLayout r0 = r8.f133o
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r4 = 0
            android.view.ViewPropertyAnimator r0 = r0.alpha(r4)
            r5 = 500(0x1f4, double:2.47E-321)
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r5)
            android.view.ViewPropertyAnimator r0 = r0.setListener(r3)
            r0.start()
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.a
            com.facetec.sdk.FaceTecCancelButtonCustomization r0 = r0.f123o
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r0 = r0.d
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r7 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT
            if (r0 == r7) goto L59
            int r0 = com.facetec.sdk.az.H
            int r0 = r0 + 75
            int r0 = r0 % 128
            com.facetec.sdk.az.E = r0
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.a
            com.facetec.sdk.FaceTecCancelButtonCustomization r0 = r0.f123o
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r0 = r0.d
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r7 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT
            if (r0 != r7) goto L81
        L59:
            android.widget.ImageView r0 = r8.b
            r0.setVisibility(r1)
            android.widget.ImageView r0 = r8.b
            android.view.ViewPropertyAnimator r0 = r0.animate()
            android.view.ViewPropertyAnimator r0 = r0.alpha(r2)
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r5)
            r1 = 50
            android.view.ViewPropertyAnimator r0 = r0.setStartDelay(r1)
            android.view.ViewPropertyAnimator r0 = r0.setListener(r3)
            r0.start()
            int r0 = com.facetec.sdk.az.H
            int r0 = r0 + 19
            int r0 = r0 % 128
            com.facetec.sdk.az.E = r0
        L81:
            com.facetec.sdk.bf r0 = r8.h()
            if (r0 != 0) goto L88
            return
        L88:
            android.view.View r0 = r0.c
            android.view.ViewPropertyAnimator r0 = r0.animate()
            android.view.ViewPropertyAnimator r0 = r0.alpha(r4)
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r5)
            r1 = 0
            android.view.ViewPropertyAnimator r0 = r0.setStartDelay(r1)
            android.view.ViewPropertyAnimator r0 = r0.setListener(r3)
            r0.start()
            android.os.Handler r0 = r8.n
            com.facetec.sdk.au$b r1 = new com.facetec.sdk.au$b
            com.facetec.sdk.az$$ExternalSyntheticLambda3 r2 = new com.facetec.sdk.az$$ExternalSyntheticLambda3
            r2.<init>()
            r1.<init>(r2)
            r0.postDelayed(r1, r5)
            android.os.Handler r0 = r8.n
            com.facetec.sdk.au$b r1 = new com.facetec.sdk.au$b
            com.facetec.sdk.az$$ExternalSyntheticLambda4 r2 = new com.facetec.sdk.az$$ExternalSyntheticLambda4
            r2.<init>()
            r1.<init>(r2)
            r2 = 1150(0x47e, double:5.68E-321)
            r0.postDelayed(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.az.p():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        int i = E + 39;
        H = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this.h) {
            return;
        }
        this.d.setAlpha(0.0f);
        if (bd.h) {
            this.d.setVisibility(4);
        } else {
            E = (H + 47) % 128;
            this.d.setVisibility(0);
            E = (H + 61) % 128;
        }
        this.a.setAlpha(0.0f);
        this.w = false;
        this.i.d(false);
        int iG = this.i.g() - (this.y << 1);
        if ((((int) this.i.b.bottom) - this.d.getHeight()) - (this.y << 1) >= iG) {
            H = (E + 125) % 128;
            if (dm.c() < 1.4d) {
                this.d.setY(iG);
            }
        }
        this.d.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        az azVar = (az) objArr[0];
        int i = H;
        E = (i + 21) % 128;
        azVar.k = true;
        int i2 = i + 99;
        E = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(Context context, bl blVar) {
        int i = H + 105;
        E = i % 128;
        Object obj = null;
        if (i % 2 != 0) {
            j();
            throw null;
        }
        cn cnVarJ = j();
        if (cnVarJ != null) {
            int i2 = H + 23;
            E = i2 % 128;
            if (i2 % 2 != 0) {
                cnVarJ.e(context, blVar.h);
                obj.hashCode();
                throw null;
            }
            if (!cnVarJ.e(context, blVar.h)) {
                H = (E + 89) % 128;
                bf bfVarH = h();
                if (bfVarH != null) {
                    E = (H + 57) % 128;
                    bfVarH.d(as.q);
                }
            }
        }
        int i3 = E + 101;
        H = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 18 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[PHI: r0
      0x002b: PHI (r0v7 com.facetec.sdk.bl) = (r0v6 com.facetec.sdk.bl), (r0v12 com.facetec.sdk.bl) binds: [B:8:0x0029, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void d(final android.content.Context r6) {
        /*
            r5 = this;
            int r0 = com.facetec.sdk.az.E
            int r0 = r0 + 41
            int r1 = r0 % 128
            com.facetec.sdk.az.H = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L1c
            java.lang.String r0 = com.facetec.sdk.as.k
            com.facetec.sdk.t.e = r0
            r0 = 1
            r5.h = r0
            android.app.Activity r0 = r5.getActivity()
            com.facetec.sdk.bl r0 = (com.facetec.sdk.bl) r0
            if (r0 == 0) goto L2f
            goto L2b
        L1c:
            java.lang.String r0 = com.facetec.sdk.as.k
            com.facetec.sdk.t.e = r0
            r0 = 0
            r5.h = r0
            android.app.Activity r0 = r5.getActivity()
            com.facetec.sdk.bl r0 = (com.facetec.sdk.bl) r0
            if (r0 == 0) goto L2f
        L2b:
            com.facetec.sdk.bl$d r1 = com.facetec.sdk.bl.d.FACESCAN_SESSION_STARTED
            r0.H = r1
        L2f:
            android.os.Handler r1 = r5.n
            com.facetec.sdk.au$b r2 = new com.facetec.sdk.au$b
            com.facetec.sdk.az$$ExternalSyntheticLambda7 r3 = new com.facetec.sdk.az$$ExternalSyntheticLambda7
            r3.<init>()
            r2.<init>(r3)
            r3 = 20
            r1.postDelayed(r2, r3)
            com.facetec.sdk.de r6 = com.facetec.sdk.de.FACE_SCAN_UNZOOMED
            com.facetec.sdk.t.c(r6)
            int r6 = com.facetec.sdk.az.E
            int r6 = r6 + 77
            int r6 = r6 % 128
            com.facetec.sdk.az.H = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.az.d(android.content.Context):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        H = (E + 51) % 128;
        this.b.setImageResource(((Integer) dm.b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue());
        this.i.c();
        E = (H + 83) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        E = (H + 105) % 128;
        this.v.release();
        int i = E + 41;
        H = i % 128;
        if (i % 2 == 0) {
            int i2 = 1 / 0;
        }
    }

    @Override // android.app.Fragment
    public final void onPause() {
        int i = H + 3;
        E = i % 128;
        if (i % 2 == 0) {
            super.onPause();
            Handler handler = this.n;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            Handler handler2 = this.l;
            if (handler2 != null) {
                E = (H + 55) % 128;
                handler2.removeCallbacksAndMessages(null);
            }
            Handler handler3 = this.m;
            if (handler3 != null) {
                handler3.removeCallbacksAndMessages(null);
            }
            cy cyVar = this.j;
            if (cyVar != null) {
                H = (E + 125) % 128;
                if (cyVar.i != null) {
                    cyVar.i.removeCallbacksAndMessages(null);
                    cyVar.i = null;
                }
            }
            Handler handler4 = this.f134x;
            if (handler4 != null) {
                handler4.removeCallbacksAndMessages(null);
                this.f134x = null;
                return;
            }
            return;
        }
        super.onPause();
        throw null;
    }

    private static /* synthetic */ Object f(Object[] objArr) {
        Context context = (Context) objArr[0];
        if (((MotionEvent) objArr[2]).getAction() == 1) {
            eb.b(context, eb.c.BLIND_USER_ASSIST_FACESCAN_FEEDBACK);
            H = (E + 117) % 128;
        }
        int i = E + 93;
        H = i % 128;
        if (i % 2 != 0) {
            return true;
        }
        throw null;
    }

    protected final class e implements cn.d {
        protected e() {
        }

        @Override // com.facetec.sdk.cn.d
        public final void d(cm cmVar, cl clVar) {
            az.a(az.this, cmVar, clVar);
        }

        @Override // com.facetec.sdk.cn.d
        public final void d() {
            az.a(az.this);
            az.c(az.this);
        }

        @Override // com.facetec.sdk.cn.d
        public final void a() {
            az.a(az.this);
            az.f(az.this);
        }

        @Override // com.facetec.sdk.cn.d
        public final void b() {
            az.a(az.this);
            az.j(az.this);
        }

        @Override // com.facetec.sdk.cn.d
        public final void e() {
            az.a(az.this);
            az.i(az.this);
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        az azVar = (az) objArr[0];
        final bf bfVar = (bf) objArr[1];
        azVar.n.post(new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                az.g(bfVar);
            }
        }));
        int i = H + 15;
        E = i % 128;
        if (i % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(bf bfVar) {
        int i = E + 85;
        H = i % 128;
        bfVar.f();
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(bf bfVar) {
        H = (E + 1) % 128;
        bfVar.e();
        H = (E + 23) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(final bf bfVar) {
        this.n.post(new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                az.b(bfVar);
            }
        }));
        H = (E + 117) % 128;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        bf bfVar = (bf) objArr[0];
        int i = H + 29;
        E = i % 128;
        bfVar.c();
        Object obj = null;
        if (i % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(bf bfVar) {
        E = (H + 51) % 128;
        bfVar.i();
        int i = E + 55;
        H = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(final bf bfVar) {
        this.n.post(new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                az.a(bfVar);
            }
        }));
        int i = E + 57;
        H = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void f() {
        H = (E + 51) % 128;
        cn cnVarJ = j();
        if (cnVarJ != null) {
            cnVarJ.e(this.f);
            this.f = null;
            H = (E + 113) % 128;
        }
    }

    private void i() {
        if (!(!this.u)) {
            return;
        }
        int i = H + 117;
        E = i % 128;
        if (i % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.s) {
            this.i.a();
            this.u = true;
            H = (E + 63) % 128;
        }
    }

    private void d(cm cmVar, cl clVar) {
        synchronized (this) {
            if (cmVar == cm.ZOOM_FAR) {
                g();
            }
            if (clVar == cl.HOLD_STEADY) {
                E = (H + 99) % 128;
                this.i.a();
                this.u = true;
            }
            cy cyVar = this.j;
            if (clVar != cyVar.b) {
                H = (E + 109) % 128;
                if (!cyVar.g) {
                    cyVar.b = clVar;
                    cyVar.e(cy.a(clVar));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[Catch: all -> 0x005a, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:5:0x0012, B:8:0x0017, B:10:0x0023, B:12:0x0030, B:21:0x003e, B:18:0x0039, B:19:0x003a, B:14:0x0034), top: B:31:0x0001, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e(com.facetec.sdk.ct r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = com.facetec.sdk.az.H     // Catch: java.lang.Throwable -> L5a
            int r0 = r0 + 117
            int r0 = r0 % 128
            com.facetec.sdk.az.E = r0     // Catch: java.lang.Throwable -> L5a
            r4.g()     // Catch: java.lang.Throwable -> L5a
            com.facetec.sdk.cy r0 = r4.j     // Catch: java.lang.Throwable -> L5a
            com.facetec.sdk.ct r1 = r0.e     // Catch: java.lang.Throwable -> L5a
            if (r5 == r1) goto L58
            boolean r1 = r0.g     // Catch: java.lang.Throwable -> L5a
            if (r1 == 0) goto L17
            goto L58
        L17:
            r0.e = r5     // Catch: java.lang.Throwable -> L5a
            int r5 = com.facetec.sdk.cy.a(r5)     // Catch: java.lang.Throwable -> L5a
            boolean r1 = r0.g     // Catch: java.lang.Throwable -> L5a
            r1 = r1 ^ 1
            if (r1 == 0) goto L56
            int r1 = com.facetec.sdk.az.H     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 + 37
            int r2 = r1 % 128
            com.facetec.sdk.az.E = r2     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 % 2
            r2 = 0
            if (r1 == 0) goto L3a
            int r1 = r0.d     // Catch: java.lang.Throwable -> L5a
            r3 = 12
            int r3 = r3 / r2
            if (r5 == r1) goto L56
            goto L3e
        L38:
            r5 = move-exception
            throw r5     // Catch: java.lang.Throwable -> L5a
        L3a:
            int r1 = r0.d     // Catch: java.lang.Throwable -> L5a
            if (r5 == r1) goto L56
        L3e:
            int r1 = com.facetec.sdk.az.E     // Catch: java.lang.Throwable -> L5a
            int r1 = r1 + 69
            int r1 = r1 % 128
            com.facetec.sdk.az.H = r1     // Catch: java.lang.Throwable -> L5a
            r0.d = r5     // Catch: java.lang.Throwable -> L5a
            r0.g = r2     // Catch: java.lang.Throwable -> L5a
            int r5 = r0.d     // Catch: java.lang.Throwable -> L5a
            com.facetec.sdk.eb.d(r5)     // Catch: java.lang.Throwable -> L5a
            android.widget.TextView r5 = r0.a     // Catch: java.lang.Throwable -> L5a
            int r0 = r0.d     // Catch: java.lang.Throwable -> L5a
            com.facetec.sdk.dl.d(r5, r0)     // Catch: java.lang.Throwable -> L5a
        L56:
            monitor-exit(r4)
            return
        L58:
            monitor-exit(r4)
            return
        L5a:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.az.e(com.facetec.sdk.ct):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void g() {
        /*
            r2 = this;
            int r0 = com.facetec.sdk.az.E
            int r0 = r0 + 67
            int r1 = r0 % 128
            com.facetec.sdk.az.H = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L19
            com.facetec.sdk.dc r0 = r2.i
            boolean r0 = r0.h()
            r1 = 90
            int r1 = r1 / 0
            if (r0 == 0) goto L2e
            goto L21
        L19:
            com.facetec.sdk.dc r0 = r2.i
            boolean r0 = r0.h()
            if (r0 == 0) goto L2e
        L21:
            com.facetec.sdk.dc r0 = r2.i
            r0.f()
            int r0 = com.facetec.sdk.az.E
            int r0 = r0 + 43
            int r0 = r0 % 128
            com.facetec.sdk.az.H = r0
        L2e:
            int r0 = com.facetec.sdk.az.E
            int r0 = r0 + 73
            int r1 = r0 % 128
            com.facetec.sdk.az.H = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L3b
            return
        L3b:
            r0 = 0
            r0.hashCode()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.az.g():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() throws Throwable {
        Object[] objArr;
        char c;
        Object[] objArr2;
        Object objD = al.d(-1876633077);
        if (objD == null) {
            char maximumDrawingCacheSize = (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 1537);
            int size = View.MeasureSpec.getSize(0);
            int size2 = View.MeasureSpec.getSize(0);
            byte b = (byte) ($$a[0] - 1);
            byte b2 = (byte) (-b);
            Object[] objArr3 = new Object[1];
            J(b, b2, (byte) (b2 + 1), objArr3);
            objD = al.c(maximumDrawingCacheSize, size + 708, 22 - size2, 936091891, false, (String) objArr3[0], null);
        }
        long j = ((Field) objD).getLong(null);
        Object[] objArr4 = new Object[1];
        K("톋ᗆ許갮谕㢙풉膊텘ﲕ肒\ude46䲶冿べ骕희꧃쌋嬚ଭ\u0ad9", 22 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        K("䟽곎Ứ튟⺼衦蠬郉쀆뢲\u0bdf泜ⵟꪶ횒\uf268", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 14, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(-1877556598);
        if (objD2 == null) {
            char packedPositionType = (char) (ExpandableListView.getPackedPositionType(0L) + 1537);
            int iNormalizeMetaState = KeyEvent.normalizeMetaState(0);
            int iBlue = Color.blue(0);
            byte b3 = (byte) 0;
            byte b4 = (byte) (b3 - 1);
            Object[] objArr6 = new Object[1];
            J(b3, b4, (byte) (b4 + 1), objArr6);
            objD2 = al.c(packedPositionType, iNormalizeMetaState + 708, 22 - iBlue, 939112562, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD3 = al.d(-1874786035);
            if (objD3 == null) {
                char cRgb = (char) (Color.rgb(0, 0, 0) + 16778753);
                long packedPositionForGroup = ExpandableListView.getPackedPositionForGroup(0);
                long jUptimeMillis = SystemClock.uptimeMillis();
                byte b5 = (byte) ($$a[0] + 1);
                byte b6 = (byte) (b5 - 4);
                Object[] objArr7 = new Object[1];
                J(b5, b6, (byte) (b6 + 1), objArr7);
                objD3 = al.c(cRgb, 708 - (packedPositionForGroup > 0L ? 1 : (packedPositionForGroup == 0L ? 0 : -1)), (jUptimeMillis > 0L ? 1 : (jUptimeMillis == 0L ? 0 : -1)) + 21, 934179829, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objD3).get(null);
            objArr = new Object[]{new int[1], new int[]{((int[]) objArr8[1])[0]}, (String[]) objArr8[2], new int[]{((int[]) objArr8[3])[0]}};
            int iIdentityHashCode = System.identityHashCode(this);
            int i = ~iIdentityHashCode;
            int i2 = (~((-630516963) | i)) | 68455584 | (~(965305158 | i));
            int i3 = (((~(iIdentityHashCode | (-403243781))) | i2) * 590) + 1639282096 + (i2 * (-1180)) + (((~(i | 630516962)) | (~((-965305159) | i))) * 590) + 962455294;
            int i4 = i3 ^ (i3 << 13);
            int i5 = i4 ^ (i4 >>> 17);
            ((int[]) objArr[0])[0] = i5 ^ (i5 << 5);
            c = 3;
        } else {
            Object[] objArr9 = new Object[1];
            K("\ue0f1瀫괢甎\ue90f凘톋ᗆ彮ㄺ蚧蒘獂➆\ue0ee黬", 16 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            K("蛷澋旻什\uaad5⫏麚\ueea5풙㨼衈ߌ㉼ᴒ楗\uf781", (ViewConfiguration.getKeyRepeatDelay() >> 16) + 16, objArr10);
            try {
                Object[] objArr11 = {Integer.valueOf(((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue()), 0, 962455294};
                Object objD4 = al.d(1329445289);
                if (objD4 == null) {
                    char cLastIndexOf = (char) (1536 - TextUtils.lastIndexOf("", '0', 0, 0));
                    float fComplexToFloat = TypedValue.complexToFloat(0);
                    int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
                    byte b7 = (byte) ($$a[0] + 1);
                    byte b8 = (byte) (b7 - 4);
                    Object[] objArr12 = new Object[1];
                    J(b7, b8, (byte) (b8 + 1), objArr12);
                    objD4 = al.c(cLastIndexOf, (fComplexToFloat > 0.0f ? 1 : (fComplexToFloat == 0.0f ? 0 : -1)) + 708, (keyRepeatTimeout >> 16) + 22, -388840623, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
                }
                objArr = (Object[]) ((Method) objD4).invoke(null, objArr11);
                Object objD5 = al.d(-1874786035);
                if (objD5 == null) {
                    char cRed = (char) (1537 - Color.red(0));
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    byte b9 = (byte) ($$a[0] + 1);
                    byte b10 = (byte) (b9 - 4);
                    Object[] objArr13 = new Object[1];
                    J(b9, b10, (byte) (b10 + 1), objArr13);
                    objD5 = al.c(cRed, (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1)) + 707, 21 - iIndexOf, 934179829, false, (String) objArr13[0], null);
                }
                ((Field) objD5).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    K("톋ᗆ許갮谕㢙풉膊텘ﲕ肒\ude46䲶冿べ骕희꧃쌋嬚ଭ\u0ad9", 22 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    K("䟽곎Ứ튟⺼衦蠬郉쀆뢲\u0bdf泜ⵟꪶ횒\uf268", 15 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(-1877556598);
                    if (objD6 == null) {
                        char cBlue = (char) (Color.blue(0) + 1537);
                        int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                        int iCombineMeasuredStates = View.combineMeasuredStates(0, 0);
                        byte b11 = (byte) 0;
                        byte b12 = (byte) (b11 - 1);
                        Object[] objArr16 = new Object[1];
                        J(b11, b12, (byte) (b12 + 1), objArr16);
                        objD6 = al.c(cBlue, 707 - bitsPerPixel, 22 - iCombineMeasuredStates, 939112562, false, (String) objArr16[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(-1876633077);
                    if (objD7 == null) {
                        char c2 = (char) (1537 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0);
                        int iRgb = Color.rgb(0, 0, 0);
                        byte b13 = (byte) ($$a[0] - 1);
                        byte b14 = (byte) (-b13);
                        Object[] objArr17 = new Object[1];
                        J(b13, b14, (byte) (b14 + 1), objArr17);
                        objD7 = al.c(c2, 707 - iLastIndexOf, (-16777194) - iRgb, 936091891, false, (String) objArr17[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
                    c = 3;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        Object obj = objArr[c];
        int i6 = ((int[]) obj)[0];
        Object obj2 = objArr[1];
        int i7 = ((int[]) obj2)[0];
        if (i7 != i6) {
            ArrayList arrayList = new ArrayList();
            String[] strArr = (String[]) objArr[2];
            if (strArr != null) {
                for (String str : strArr) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i7));
        }
        int i8 = ((int[]) objArr[0])[0];
        Object[] objArr18 = {new int[1], new int[]{((int[]) obj2)[0]}, (String[]) objArr[2], new int[]{((int[]) obj)[0]}};
        int i9 = ~((int) Runtime.getRuntime().maxMemory());
        int i10 = i8 + (((r0 | 1589653288) * 614) - 1619976680) + (((~((-518987433) | i9)) | 515903016 | (~(1076834688 | i9))) * (-1228)) + (((~(i9 | (-3084417))) | (~(1592737704 | i9))) * 614);
        int i11 = (i10 << 13) ^ i10;
        int i12 = i11 ^ (i11 >>> 17);
        ((int[]) objArr18[0])[0] = i12 ^ (i12 << 5);
        H = (E + 87) % 128;
        Object objD8 = al.d(-1876633077);
        if (objD8 == null) {
            char cCombineMeasuredStates = (char) (View.combineMeasuredStates(0, 0) + 1537);
            int iArgb = Color.argb(0, 0, 0, 0);
            int iLastIndexOf2 = TextUtils.lastIndexOf("", '0', 0, 0);
            byte b15 = (byte) ($$a[0] - 1);
            byte b16 = (byte) (-b15);
            Object[] objArr19 = new Object[1];
            J(b15, b16, (byte) (b16 + 1), objArr19);
            objD8 = al.c(cCombineMeasuredStates, 708 - iArgb, 21 - iLastIndexOf2, 936091891, false, (String) objArr19[0], null);
        }
        long j2 = ((Field) objD8).getLong(null);
        Object[] objArr20 = new Object[1];
        K("톋ᗆ許갮谕㢙풉膊텘ﲕ肒\ude46䲶冿べ骕희꧃쌋嬚ଭ\u0ad9", TextUtils.getCapsMode("", 0, 0) + 22, objArr20);
        Class<?> cls4 = Class.forName((String) objArr20[0]);
        Object[] objArr21 = new Object[1];
        K("䟽곎Ứ튟⺼衦蠬郉쀆뢲\u0bdf泜ⵟꪶ횒\uf268", (ViewConfiguration.getTapTimeout() >> 16) + 15, objArr21);
        long jLongValue3 = ((Long) cls4.getDeclaredMethod((String) objArr21[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD9 = al.d(-1877556598);
        if (objD9 == null) {
            char c3 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 1536);
            float minVolume = AudioTrack.getMinVolume();
            char mirror = AndroidCharacter.getMirror('0');
            byte b17 = (byte) 0;
            byte b18 = (byte) (b17 - 1);
            Object[] objArr22 = new Object[1];
            J(b17, b18, (byte) (b18 + 1), objArr22);
            objD9 = al.c(c3, 708 - (minVolume > 0.0f ? 1 : (minVolume == 0.0f ? 0 : -1)), 'F' - mirror, 939112562, false, (String) objArr22[0], null);
        }
        if (j2 == ((jLongValue3 - ((((Field) objD9).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD10 = al.d(-1874786035);
            if (objD10 == null) {
                char c4 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 1537);
                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                int maxKeyCode = KeyEvent.getMaxKeyCode();
                byte b19 = (byte) ($$a[0] + 1);
                byte b20 = (byte) (b19 - 4);
                Object[] objArr23 = new Object[1];
                J(b19, b20, (byte) (b20 + 1), objArr23);
                objD10 = al.c(c4, 708 - packedPositionGroup, (maxKeyCode >> 16) + 22, 934179829, false, (String) objArr23[0], null);
            }
            Object[] objArr24 = (Object[]) ((Field) objD10).get(null);
            objArr2 = new Object[]{new int[1], new int[]{((int[]) objArr24[1])[0]}, (String[]) objArr24[2], new int[]{((int[]) objArr24[3])[0]}};
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i13 = ((((~((-816068081) | iIdentityHashCode2)) | (-1056849913)) * AppToAppConstants.ERROR_INVALID_CARD) - 1649366280) + ((~((~iIdentityHashCode2) | (-277095873))) * AppToAppConstants.ERROR_INVALID_CARD) + (((~(iIdentityHashCode2 | (-779754041))) | (-816068081)) * 502) + 1084119892;
            int i14 = (i13 << 13) ^ i13;
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr2[0])[0] = i15 ^ (i15 << 5);
        } else {
            Object[] objArr25 = new Object[1];
            K("\ue0f1瀫괢甎\ue90f凘톋ᗆ彮ㄺ蚧蒘獂➆\ue0ee黬", Gravity.getAbsoluteGravity(0, 0) + 16, objArr25);
            Class<?> cls5 = Class.forName((String) objArr25[0]);
            Object[] objArr26 = new Object[1];
            K("蛷澋旻什\uaad5⫏麚\ueea5풙㨼衈ߌ㉼ᴒ楗\uf781", ((byte) KeyEvent.getModifierMetaStateMask()) + 17, objArr26);
            Object[] objArr27 = {Integer.valueOf(((Integer) cls5.getMethod((String) objArr26[0], Object.class).invoke(null, this)).intValue()), 0, 1084119892};
            Object objD11 = al.d(1329445289);
            if (objD11 == null) {
                char keyRepeatDelay = (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 1537);
                int scrollBarSize = ViewConfiguration.getScrollBarSize();
                int iBlue2 = Color.blue(0);
                byte b21 = (byte) ($$a[0] + 1);
                byte b22 = (byte) (b21 - 4);
                Object[] objArr28 = new Object[1];
                J(b21, b22, (byte) (b22 + 1), objArr28);
                objD11 = al.c(keyRepeatDelay, 708 - (scrollBarSize >> 8), 22 - iBlue2, -388840623, false, (String) objArr28[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
            }
            objArr2 = (Object[]) ((Method) objD11).invoke(null, objArr27);
            Object objD12 = al.d(-1874786035);
            if (objD12 == null) {
                char c5 = (char) (1538 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)));
                int maxKeyCode2 = KeyEvent.getMaxKeyCode();
                int scrollBarSize2 = ViewConfiguration.getScrollBarSize();
                byte b23 = (byte) ($$a[0] + 1);
                byte b24 = (byte) (b23 - 4);
                Object[] objArr29 = new Object[1];
                J(b23, b24, (byte) (b24 + 1), objArr29);
                objD12 = al.c(c5, 708 - (maxKeyCode2 >> 16), 22 - (scrollBarSize2 >> 8), 934179829, false, (String) objArr29[0], null);
            }
            ((Field) objD12).set(null, objArr2);
            try {
                Object[] objArr30 = new Object[1];
                K("톋ᗆ許갮谕㢙풉膊텘ﲕ肒\ude46䲶冿べ骕희꧃쌋嬚ଭ\u0ad9", ExpandableListView.getPackedPositionGroup(0L) + 22, objArr30);
                Class<?> cls6 = Class.forName((String) objArr30[0]);
                Object[] objArr31 = new Object[1];
                K("䟽곎Ứ튟⺼衦蠬郉쀆뢲\u0bdf泜ⵟꪶ횒\uf268", 15 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), objArr31);
                long jLongValue4 = ((Long) cls6.getDeclaredMethod((String) objArr31[0], new Class[0]).invoke(null, new Object[0])).longValue();
                Object objD13 = al.d(-1877556598);
                if (objD13 == null) {
                    char c6 = (char) (1538 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)));
                    double dConvertQuartSecToDecDegrees = CdmaCellLocation.convertQuartSecToDecDegrees(0);
                    float minVolume2 = AudioTrack.getMinVolume();
                    byte b25 = (byte) 0;
                    byte b26 = (byte) (b25 - 1);
                    Object[] objArr32 = new Object[1];
                    J(b25, b26, (byte) (b26 + 1), objArr32);
                    objD13 = al.c(c6, 708 - (dConvertQuartSecToDecDegrees > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (dConvertQuartSecToDecDegrees == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 22 - (minVolume2 > 0.0f ? 1 : (minVolume2 == 0.0f ? 0 : -1)), 939112562, false, (String) objArr32[0], null);
                }
                ((Field) objD13).set(null, Long.valueOf(jLongValue4));
                Object objD14 = al.d(-1876633077);
                if (objD14 == null) {
                    char gidForName = (char) (1536 - Process.getGidForName(""));
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    byte b27 = (byte) ($$a[0] - 1);
                    byte b28 = (byte) (-b27);
                    Object[] objArr33 = new Object[1];
                    J(b27, b28, (byte) (b28 + 1), objArr33);
                    objD14 = al.c(gidForName, 708 - iMakeMeasureSpec, (jElapsedRealtimeNanos > 0L ? 1 : (jElapsedRealtimeNanos == 0L ? 0 : -1)) + 21, 936091891, false, (String) objArr33[0], null);
                }
                ((Field) objD14).set(null, Long.valueOf(jLongValue4 >> 11));
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        }
        Object obj3 = objArr2[3];
        int i16 = ((int[]) obj3)[0];
        Object obj4 = objArr2[1];
        int i17 = ((int[]) obj4)[0];
        if (i17 == i16) {
            E = (H + 39) % 128;
            int i18 = ((int[]) objArr2[0])[0];
            Object[] objArr34 = {new int[1], new int[]{((int[]) obj4)[0]}, (String[]) objArr2[2], new int[]{((int[]) obj3)[0]}};
            int iIdentityHashCode3 = System.identityHashCode(this);
            int i19 = ~iIdentityHashCode3;
            int i20 = i18 + (((~((-320567071) | iIdentityHashCode3)) | (~(1275255050 | i19))) * (-1808)) + 1846314696 + (((~((-151819) | iIdentityHashCode3)) | (~(1595670302 | i19))) * 904) + (((~(iIdentityHashCode3 | (-1275255051))) | 320415252 | (~(i19 | 320567070))) * 904);
            int i21 = (i20 << 13) ^ i20;
            int i22 = i21 ^ (i21 >>> 17);
            ((int[]) objArr34[0])[0] = i22 ^ (i22 << 5);
            return;
        }
        int i23 = 0;
        ArrayList arrayList2 = new ArrayList();
        String[] strArr2 = (String[]) objArr2[2];
        if (strArr2 != null) {
            while (i23 < strArr2.length) {
                int i24 = H + 59;
                E = i24 % 128;
                if (i24 % 2 != 0) {
                    arrayList2.add(strArr2[i23]);
                    i23 += 3;
                } else {
                    arrayList2.add(strArr2[i23]);
                    i23++;
                }
                E = (H + 83) % 128;
            }
        }
        throw new RuntimeException(String.valueOf(i17));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        H = (E + 33) % 128;
        this.j.d();
        H = (E + 5) % 128;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        H = (E + 113) % 128;
        if (cq.j() == cm.ZOOM_CLOSE) {
            int i = H + 47;
            E = i % 128;
            if (i % 2 != 0) {
                eb.b(h(), eb.c.FACE_CAPTURE_MOVE_CLOSER_DELAYED);
                int i2 = 46 / 0;
            } else {
                eb.b(h(), eb.c.FACE_CAPTURE_MOVE_CLOSER_DELAYED);
            }
        }
        int i3 = H + 117;
        E = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    final void b() {
        Semaphore semaphore;
        if (c() && (semaphore = this.v) != null) {
            H = (E + 73) % 128;
            try {
                if (semaphore.tryAcquire(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, TimeUnit.MILLISECONDS)) {
                    int i = H + 39;
                    E = i % 128;
                    if (i % 2 == 0) {
                        this.v.release();
                    } else {
                        this.v.release();
                        throw null;
                    }
                }
            } catch (InterruptedException e2) {
                e2.printStackTrace();
            }
        }
    }

    private static /* synthetic */ Object i(Object[] objArr) {
        az azVar = (az) objArr[0];
        cs csVar = (cs) objArr[1];
        ct ctVar = (ct) objArr[3];
        if (csVar == cs.TIMEOUT_GO_TO_RETRY) {
            cn cnVarJ = azVar.j();
            if (cnVarJ != null) {
                cnVarJ.i();
                cnVarJ.b(azVar.D);
            }
            bf bfVarH = azVar.h();
            if (bfVarH != null) {
                int i = H + 45;
                E = i % 128;
                if (i % 2 != 0) {
                    bfVarH.h();
                    int i2 = 81 / 0;
                } else {
                    bfVarH.h();
                }
            }
            return null;
        }
        if (azVar.k && csVar != cs.DETECTING_LIGHT_MODE) {
            if (csVar == cs.DETECTING_FACE_FEEDBACK) {
                if (azVar.c()) {
                    E = (H + 39) % 128;
                    if (!azVar.h) {
                        azVar.c = ctVar;
                        azVar.e(ctVar);
                        H = (E + 5) % 128;
                        return null;
                    }
                }
            } else {
                cn cnVarJ2 = azVar.j();
                if (cnVarJ2 != null) {
                    cnVarJ2.i();
                    cnVarJ2.b(azVar.D);
                    H = (E + 47) % 128;
                }
                azVar.d((Context) azVar.h());
            }
        }
        return null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        int i;
        final az azVar = (az) objArr[0];
        Runnable runnable = (Runnable) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        E = (H + 11) % 128;
        azVar.i();
        if (!zBooleanValue) {
            E = (H + 75) % 128;
            i = 300;
        } else {
            i = 400;
        }
        dc dcVar = azVar.i;
        if (dcVar.m != null) {
            int i2 = E + 73;
            H = i2 % 128;
            if (i2 % 2 == 0) {
                dcVar.m.cancel();
                throw null;
            }
            dcVar.m.cancel();
        }
        if (dcVar.i != null) {
            int i3 = E + 13;
            H = i3 % 128;
            if (i3 % 2 == 0) {
                dcVar.i.cancel();
                int i4 = 83 / 0;
            } else {
                dcVar.i.cancel();
            }
        }
        if (dcVar.n != null) {
            dcVar.n.cancel();
        }
        azVar.i.a(new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.l();
            }
        }), zBooleanValue);
        try {
            azVar.v.acquire();
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        azVar.b.setVisibility(4);
        azVar.g.setVisibility(4);
        dm.i(azVar.f133o);
        azVar.f133o.animate().alpha(1.0f).setDuration(i + 100).setStartDelay(0L).setListener(null).start();
        AnimatorSet duration = new AnimatorSet().setDuration(i);
        duration.playTogether(ObjectAnimator.ofFloat(azVar.d, (Property<LinearLayout, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(azVar.j, (Property<cy, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(azVar.b, (Property<ImageView, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(azVar.j, (Property<cy, Float>) View.TRANSLATION_Y, (-azVar.j.getHeight()) / 2));
        duration.start();
        runnable.run();
        return null;
    }

    static /* synthetic */ void a(final az azVar, cm cmVar, cl clVar) {
        bf bfVarH = azVar.h();
        if (azVar.c()) {
            int i = H + 73;
            E = i % 128;
            if (i % 2 != 0) {
                int i2 = 72 / 0;
                if (bfVarH == null) {
                    return;
                }
            } else if (bfVarH == null) {
                return;
            }
            Object obj = null;
            if (azVar.i.h()) {
                int i3 = E + 51;
                H = i3 % 128;
                if (i3 % 2 == 0) {
                    cl clVar2 = cl.HOLD_STEADY;
                    obj.hashCode();
                    throw null;
                }
                if (clVar == cl.HOLD_STEADY && !azVar.w) {
                    int i4 = H + 51;
                    E = i4 % 128;
                    if (i4 % 2 != 0) {
                        azVar.a.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setListener(null).start();
                        azVar.w = false;
                    } else {
                        azVar.a.animate().alpha(1.0f).setDuration(500L).setStartDelay(0L).setListener(null).start();
                        azVar.w = true;
                    }
                }
            }
            if (!azVar.s && clVar != cl.FACE_NOT_FOUND) {
                azVar.s = true;
                if (!azVar.r) {
                    H = (E + 111) % 128;
                    azVar.r = true;
                    cg.a(bfVarH);
                }
                bfVarH.g();
            }
            if (azVar.c()) {
                int i5 = H;
                int i6 = i5 + 59;
                E = i6 % 128;
                if (i6 % 2 != 0) {
                    boolean z = azVar.h;
                    obj.hashCode();
                    throw null;
                }
                if (azVar.h) {
                    return;
                }
                E = (i5 + 73) % 128;
                cm cmVar2 = azVar.q;
                if (cmVar2 != cmVar) {
                    E = (i5 + 99) % 128;
                    if (cmVar2 != null) {
                        azVar.i();
                    }
                    azVar.q = cmVar;
                    azVar.u = false;
                }
                if (cmVar == cm.ZOOM_CLOSE) {
                    t.e = as.n;
                    if (!azVar.i.h()) {
                        dk.e(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda18
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                this.f$0.o();
                            }
                        });
                        dc dcVar = azVar.i;
                        dcVar.setOvalHasExpanded(true);
                        dcVar.a(dcVar.m);
                        if (eb.d()) {
                            H = (E + 97) % 128;
                            eb.a(azVar.h(), azVar.getString(R.string.FaceTec_accessibility_feedback_move_phone_closer));
                        }
                        if (FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
                            eb.b(azVar.h(), eb.c.FACE_CAPTURE_MOVE_CLOSER_AUTOMATIC);
                            Handler handler = new Handler();
                            azVar.f134x = handler;
                            handler.postDelayed(azVar.z, 4500L);
                        }
                        if (FaceTecSDK.a.l.enablePulsatingText) {
                            Handler handler2 = new Handler();
                            azVar.m = handler2;
                            handler2.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda19
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.m();
                                }
                            }), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                        }
                        t.c(de.FACE_SCAN_ZOOMED);
                    }
                }
                azVar.d(cmVar, clVar);
            }
        }
    }

    static /* synthetic */ void f(az azVar) {
        H = (E + 33) % 128;
        azVar.A = false;
        bl blVar = (bl) azVar.getActivity();
        if (blVar != null) {
            blVar.N.e();
        }
        final bf bfVarH = azVar.h();
        if (bfVarH != null) {
            azVar.f();
            if (azVar.r) {
                int i = E + 55;
                H = i % 128;
                if (i % 2 == 0) {
                    cg.b(bfVarH);
                    azVar.r = true;
                } else {
                    cg.b(bfVarH);
                    azVar.r = false;
                }
            }
            if (azVar.p) {
                try {
                    azVar.p = false;
                    H = (E + 37) % 128;
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            ap.e(bfVarH, ar.FT_EVENT_FACESCAN_SESSION_SUCCESS);
            azVar.n.post(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    az.c(bfVarH);
                }
            });
        }
    }

    static /* synthetic */ void j(final az azVar) {
        bl blVar = (bl) azVar.getActivity();
        if (blVar != null) {
            H = (E + 59) % 128;
            blVar.N.e();
        }
        final bf bfVarH = azVar.h();
        if (!azVar.c()) {
            return;
        }
        E = (H + 103) % 128;
        if (bfVarH == null) {
            return;
        }
        azVar.f();
        cg.d(bfVarH);
        if (azVar.s) {
            int i = H + 59;
            E = i % 128;
            if (i % 2 == 0) {
                ap.e(bfVarH, ar.FT_EVENT_FACESCAN_SESSION_FAIL);
            } else {
                ap.e(bfVarH, ar.FT_EVENT_FACESCAN_SESSION_FAIL);
                throw null;
            }
        }
        a(-1443584754, ob.c(), 1443584754, new Object[]{azVar, new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.j(bfVarH);
            }
        }), false}, ob.c(), ob.c(), ob.c());
    }

    static /* synthetic */ void i(final az azVar) {
        final bf bfVarH;
        if (!azVar.A) {
            int i = E + 71;
            H = i % 128;
            if (i % 2 == 0) {
                azVar.A = false;
                bfVarH = azVar.h();
                if (!azVar.c()) {
                    return;
                }
            } else {
                azVar.A = true;
                bfVarH = azVar.h();
                if (!azVar.c()) {
                    return;
                }
            }
            int i2 = E + 69;
            H = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (bfVarH == null) {
                return;
            } else {
                a(-1443584754, ob.c(), 1443584754, new Object[]{azVar, new au.b(new Runnable() { // from class: com.facetec.sdk.az$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.d(bfVarH);
                    }
                }), true}, ob.c(), ob.c(), ob.c());
            }
        }
        E = (H + 53) % 128;
    }

    static /* synthetic */ void c(az azVar) {
        a(1519787320, ob.c(), -1519787312, new Object[]{azVar}, ob.c(), ob.c(), ob.c());
    }

    static /* synthetic */ boolean d(az azVar) {
        return ((Boolean) a(197541708, ob.c(), -197541705, new Object[]{azVar}, ob.c(), ob.c(), ob.c())).booleanValue();
    }

    static /* synthetic */ void e(az azVar) {
        a(1651130749, ob.c(), -1651130742, new Object[]{azVar}, ob.c(), ob.c(), ob.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        a(-338406226, ob.c(), 338406228, new Object[]{this}, ob.c(), ob.c(), ob.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean e(Context context, View view, MotionEvent motionEvent) {
        return ((Boolean) a(-1832005620, ob.c(), 1832005626, new Object[]{context, view, motionEvent}, ob.c(), ob.c(), ob.c())).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(bf bfVar) {
        a(1017276920, ob.c(), -1017276916, new Object[]{this, bfVar}, ob.c(), ob.c(), ob.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(bf bfVar) {
        a(812653919, ob.c(), -812653918, new Object[]{bfVar}, ob.c(), ob.c(), ob.c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(cs csVar, cr crVar, ct ctVar, cv cvVar) {
        a(1713583306, ob.c(), -1713583301, new Object[]{this, csVar, crVar, ctVar, cvVar}, ob.c(), ob.c(), ob.c());
    }

    private void e(Runnable runnable, boolean z) {
        a(-1443584754, ob.c(), 1443584754, new Object[]{this, runnable, Boolean.valueOf(z)}, ob.c(), ob.c(), ob.c());
    }
}
