package com.facetec.sdk;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.au;
import com.facetec.sdk.b;
import com.facetec.sdk.gj;
import com.tencent.could.component.common.ai.clipphoto.ClipPhotoHolder;
import java.lang.reflect.Method;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes4.dex */
public final class da extends au {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static char E;
    private static char F;
    private static char G;
    private static char J;
    ImageView a;
    RelativeLayout b;
    TextView c;
    RelativeLayout d;
    ImageView e;
    private View f;
    ImageView g;
    private TextView h;
    e j;
    private ProgressBar k;
    private ImageView l;
    private ImageView m;
    private TextView n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private RelativeLayout f163o;
    private ImageView p;
    private ObjectAnimator q;
    private TextView r;
    private LinearLayout s;
    private RelativeLayout t;
    private Handler v;
    boolean i = false;
    private boolean u = false;
    private boolean w = false;
    private boolean y = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f164x = false;
    private long C = -1;
    private b A = b.UPLOAD_STARTED;
    private c D = c.DEFAULT;
    private final Handler z = new Handler(Looper.getMainLooper());
    private boolean B = false;
    private final au.b I = new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda31
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.s();
        }
    });
    private ViewTreeObserver.OnGlobalLayoutListener H = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.facetec.sdk.da.2
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (da.this.i) {
                return;
            }
            da.this.i = true;
            da.this.b();
            float fA = dm.a();
            float fB = dm.b();
            int iD = dm.d();
            int iD2 = (int) (ay.d(35) * fB * fA);
            float f = iD / 2.0f;
            int iRound = Math.round(f);
            int iRound2 = Math.round(f);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) da.this.g.getLayoutParams();
            layoutParams.setMargins(iRound, iRound, 0, 0);
            layoutParams.setMarginStart(iRound);
            layoutParams.setMarginEnd(iRound);
            da.this.g.setLayoutParams(layoutParams);
            da.this.g.setPadding(iRound2, iRound2, iRound2, iRound2);
            da.this.g.getLayoutParams().height = iD2;
            da.this.g.getLayoutParams().width = iD2;
            da.this.g.requestLayout();
        }
    };

    enum b {
        UPLOAD_STARTED,
        STILL_UPLOADING,
        UPLOAD_COMPLETE_AWAITING_RESPONSE,
        UPLOAD_COMPLETE_AWAITING_PROCESSING
    }

    enum c {
        DEFAULT,
        FRONT_SIDE,
        BACK_SIDE,
        USER_CONFIRMED_INFO,
        NFC,
        SKIPPED_NFC
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r7, byte r8, short r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r9 = r9 * 3
            int r9 = 112 - r9
            byte[] r0 = com.facetec.sdk.da.$$a
            int r7 = r7 * 4
            int r7 = r7 + 4
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L17
            r9 = r7
            r3 = r8
            r5 = r2
            goto L2a
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r6
        L2a:
            int r7 = r7 + r3
            int r9 = r9 + 1
            r3 = r5
            r6 = r9
            r9 = r7
            r7 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.da.$$c(byte, byte, short):java.lang.String");
    }

    static {
        init$0();
        G = (char) 23063;
        F = (char) 42458;
        E = (char) 25574;
        J = (char) 13788;
    }

    static void init$0() {
        $$a = new byte[]{90, -25, 39, -86};
        $$b = 89;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$0$onViewCreated$-Landroid-view-View-Landroid-os-Bundle--V, reason: not valid java name */
    public static /* synthetic */ void m878xf64d23e6(da daVar, View view) {
        Callback.onClick_enter(view);
        try {
            daVar.e(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: instrumented$2$onViewCreated$-Landroid-view-View-Landroid-os-Bundle--V, reason: not valid java name */
    public static /* synthetic */ void m879x417535e8(da daVar, View view) {
        Callback.onClick_enter(view);
        try {
            daVar.b(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    final RelativeLayout a() {
        return this.t;
    }

    private static void K(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        ho hoVar = new ho();
        char[] cArr = new char[charArray.length];
        hoVar.b = 0;
        char[] cArr2 = new char[2];
        while (hoVar.b < charArray.length) {
            cArr2[0] = charArray[hoVar.b];
            cArr2[1] = charArray[hoVar.b + 1];
            int i2 = 58224;
            for (int i3 = 0; i3 < 16; i3++) {
                char c2 = cArr2[1];
                char c3 = cArr2[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf((c3 + i2) ^ ((c3 << 4) + ((char) (((long) E) ^ 2174069992062419062L)))), Integer.valueOf(c3 >>> 5), Integer.valueOf(J)};
                    Object objD = al.d(1497828241);
                    if (objD == null) {
                        objD = al.c((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), (ViewConfiguration.getLongPressTimeout() >> 16) + Primes.SMALL_FACTOR_LIMIT, View.MeasureSpec.makeMeasureSpec(0, 0) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    cArr2[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr2[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) G) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(F)};
                    int i4 = cCharValue + i2;
                    Object objD2 = al.d(1497828241);
                    if (objD2 == null) {
                        objD2 = al.c((char) View.MeasureSpec.getSize(0), 211 - Color.blue(0), 22 - TextUtils.lastIndexOf("", '0', 0), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr2[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i2 -= 40503;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr[hoVar.b] = cArr2[0];
            cArr[hoVar.b + 1] = cArr2[1];
            Object[] objArr4 = {hoVar, hoVar};
            Object objD3 = al.d(-2113314280);
            if (objD3 == null) {
                byte b2 = (byte) 0;
                objD3 = al.c((char) (ImageFormat.getBitsPerPixel(0) + 31542), ExpandableListView.getPackedPositionType(0L) + 1913, 24 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 635836640, false, $$c(b2, b2, b2), new Class[]{Object.class, Object.class});
            }
            ((Method) objD3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr, 0, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        bf bfVar = (bf) getActivity();
        if (bfVar != null) {
            bfVar.q();
        }
    }

    static da a(boolean z, c cVar) {
        da daVar = new da();
        Bundle bundle = new Bundle();
        bundle.putBoolean("isIDScan", z);
        bundle.putSerializable("uploadType", cVar);
        daVar.setArguments(bundle);
        return daVar;
    }

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Handler handler = new Handler();
        this.v = handler;
        handler.postDelayed(this.I, 600000L);
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.facetec_results_fragment, viewGroup, false);
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.u = getArguments().getBoolean("isIDScan");
        this.D = (c) getArguments().get("uploadType");
        this.A = b.UPLOAD_STARTED;
        this.e = (ImageView) view.findViewById(R.id.activityIndicatorImageView);
        this.k = (ProgressBar) view.findViewById(R.id.uploadProgressBar);
        this.h = (TextView) view.findViewById(R.id.progressTextView);
        this.n = (TextView) view.findViewById(R.id.resultTextView);
        this.f = view.findViewById(R.id.zoomResultBackground);
        this.t = (RelativeLayout) view.findViewById(R.id.progressBarLayout);
        this.b = (RelativeLayout) view.findViewById(R.id.zoomResultLayout);
        this.f163o = (RelativeLayout) view.findViewById(R.id.zoomResultContainer);
        this.l = (ImageView) view.findViewById(R.id.resultAnimationBackground);
        this.m = (ImageView) view.findViewById(R.id.resultAnimationForeground);
        this.s = (LinearLayout) view.findViewById(R.id.devModeTagLayout);
        this.r = (TextView) view.findViewById(R.id.devModeTagTextView);
        this.p = (ImageView) view.findViewById(R.id.devModeTagImageView);
        this.a = (ImageView) view.findViewById(R.id.nfcIcon);
        this.c = (TextView) view.findViewById(R.id.nfcStatus);
        this.d = (RelativeLayout) view.findViewById(R.id.nfcLayout);
        this.g = (ImageView) view.findViewById(R.id.nfcBackButton);
        t.a(getActivity(), com.facetec.sdk.c.RESULT_SCREEN_SHOWN, this.D);
        if (c()) {
            this.g.setEnabled(true);
            if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
                this.g.setImageDrawable(ContextCompat.getDrawable(getActivity(), ((Integer) dm.b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue()));
            }
            int i = AnonymousClass5.a[FaceTecSDK.a.f123o.d.ordinal()];
            if (i == 2) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.g.getLayoutParams();
                layoutParams.removeRule(20);
                layoutParams.addRule(21);
                this.g.setLayoutParams(layoutParams);
            } else if (i == 3 || i == 4) {
                this.g.setVisibility(8);
            }
            this.g.getViewTreeObserver().addOnGlobalLayoutListener(this.H);
            this.g.setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    da.m878xf64d23e6(this.f$0, view2);
                }
            });
            this.g.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda13
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f$0.b(view2, motionEvent);
                }
            });
        }
        if (bj.c() && FaceTecSDK.a.c && !getActivity().getPackageName().contains("com.facetec.zoomlogin") && !getActivity().getPackageName().contains("om.facetec.photoidmatchtester")) {
            float fA = dm.a() * dm.b();
            this.r.setTypeface(FaceTecSDK.a.h.messageFont);
            this.r.setTextSize(2, 14.0f * fA);
            dm.d(this.r);
            this.p.setColorFilter(dm.S(), PorterDuff.Mode.SRC_IN);
            this.p.getLayoutParams().height = (int) (ay.d(18) * fA);
            this.p.getLayoutParams().width = (int) (ay.d(18) * fA);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.s.getLayoutParams();
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = dm.d();
            ((ViewGroup.LayoutParams) layoutParams2).height = (int) (ay.d(26) * fA);
            this.s.setLayoutParams(layoutParams2);
            this.s.requestLayout();
            this.s.setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda14
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    da.m879x417535e8(this.f$0, view2);
                }
            });
            this.s.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda15
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f$0.e(view2, motionEvent);
                }
            });
            this.s.setVisibility(0);
        }
        dm.i(this.f);
        if (!this.u) {
            this.f.getBackground().setAlpha(dm.aW());
        }
        float fA2 = dm.a() * dm.b();
        float fBp = dm.bp();
        int iD = dm.d();
        int iRound = Math.round(ay.d(80) * fBp * fA2);
        int iRound2 = Math.round(ay.d(TsExtractor.TS_STREAM_TYPE_HDMV_DTS) * fA2);
        int iRound3 = Math.round(ay.d(-55) * fA2);
        int iRound4 = Math.round(ay.d(6) * fA2);
        int iRound5 = Math.round(ay.d(50) * fA2);
        e eVar = (e) view.findViewById(R.id.nfcSkipButton);
        this.j = eVar;
        eVar.c();
        this.j.setText(dl.d(R.string.FaceTec_action_skip_nfc));
        this.j.setEnabled(false);
        this.j.b(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.q();
            }
        }));
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams3).height = iRound5;
        layoutParams3.setMargins(iD, 0, iD, iD);
        this.j.setLayoutParams(layoutParams3);
        this.f163o.setTranslationY(iRound3);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.resultFrame);
        frameLayout.getLayoutParams().height = iRound;
        frameLayout.getLayoutParams().width = iRound;
        this.a.getLayoutParams().height = iRound2;
        LayerDrawable layerDrawable = (LayerDrawable) getResources().getDrawable(R.drawable.facetec_progress_bar);
        layerDrawable.mutate();
        Drawable drawable = layerDrawable.getDrawable(0);
        LayerDrawable layerDrawable2 = (LayerDrawable) ((ScaleDrawable) layerDrawable.getDrawable(1)).getDrawable();
        Drawable drawableFindDrawableByLayerId = layerDrawable2.findDrawableByLayerId(R.id.progressFill);
        Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.progressGlow);
        float f = iRound4 / 2.0f;
        ((GradientDrawable) drawable).setCornerRadius(f);
        ((GradientDrawable) drawableFindDrawableByLayerId).setCornerRadius(f);
        ((GradientDrawable) drawableFindDrawableByLayerId2).setCornerRadius(f);
        dm.b(this.k, drawable);
        dm.b(this.k, drawableFindDrawableByLayerId, drawableFindDrawableByLayerId2);
        this.k.setProgressDrawable(layerDrawable);
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.k.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams4).height = iRound4;
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = iD;
        this.k.setLayoutParams(layoutParams4);
        this.k.setVisibility(0);
        dm.d(this.h);
        dm.d(this.n);
        dm.d(this.c);
        this.h.setTypeface(FaceTecSDK.a.h.messageFont);
        this.n.setTypeface(FaceTecSDK.a.h.messageFont);
        this.c.setTypeface(FaceTecSDK.a.h.messageFont);
        if (this.u) {
            this.h.setText(a(this.A, this.D));
        } else {
            dl.d(this.h, R.string.FaceTec_result_facescan_upload_message);
            this.n.setImportantForAccessibility(1);
            this.h.setImportantForAccessibility(1);
            TextView textView = this.h;
            textView.setContentDescription(textView.getText().toString());
            this.h.performAccessibilityAction(64, null);
            this.h.sendAccessibilityEvent(8);
        }
        float f2 = fA2 * 24.0f;
        this.h.setTextSize(2, f2);
        this.c.setTextSize(2, f2);
        this.n.setTextSize(2, f2);
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams5).leftMargin = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin = iD;
        this.h.setLayoutParams(layoutParams5);
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) this.n.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams6).topMargin = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams6).leftMargin = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams6).rightMargin = iD;
        this.n.setLayoutParams(layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams7).topMargin = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams7).leftMargin = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams7).rightMargin = iD;
        this.c.setLayoutParams(layoutParams7);
        ViewGroup.LayoutParams layoutParams8 = this.e.getLayoutParams();
        layoutParams8.height = iRound;
        layoutParams8.width = iRound;
        this.e.setLayoutParams(layoutParams8);
        int iIntValue = ((Integer) dm.b(gj.AnonymousClass19.a(), 1593082181, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1593082147)).intValue();
        final int iBl = dm.bl();
        if (iBl != 0) {
            e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.d(iBl);
                }
            });
            this.e.setVisibility(0);
        } else if (iIntValue != 0) {
            this.e.setImageResource(iIntValue);
            this.e.clearAnimation();
            this.e.setVisibility(0);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration(FaceTecSDK.a.h.customActivityIndicatorRotationInterval);
            rotateAnimation.setRepeatCount(-1);
            this.e.startAnimation(rotateAnimation);
        } else {
            e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda18
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.f();
                }
            });
        }
        boolean z = this.u && FaceTecCustomization.q != null;
        this.w = z;
        if (z) {
            this.z.post(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda19
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    this.f$0.r();
                }
            }));
        }
        if (FaceTecSDK.a.h.showUploadProgressBar) {
            this.k.setVisibility(0);
            e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.p();
                }
            });
        } else {
            this.k.setVisibility(4);
        }
        e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.t();
            }
        });
        t.c(de.RESULT_UPLOAD);
        this.B = ((FaceTecSessionActivity) getActivity()).r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) getActivity();
        if (faceTecSessionActivity != null) {
            faceTecSessionActivity.q.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        ProgressBar progressBar = this.k;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressBar, "progress", progressBar.getProgress(), ClipPhotoHolder.REQUEST_CODE_CLIP_PHOTO);
        this.q = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        this.q.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.f163o.animate().alpha(1.0f).setDuration(500L).setStartDelay(0L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
        this.s.animate().alpha(1.0f).setDuration(500L).setStartDelay(0L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
    }

    private /* synthetic */ void e(View view) {
        ((FaceTecSessionActivity) getActivity()).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean b(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.g.setAlpha(0.4f);
        } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > this.g.getWidth() + this.g.getLeft() + 10 || motionEvent.getY() < 0.0f || motionEvent.getY() > this.g.getHeight() + this.g.getTop() + 10) {
            this.g.setAlpha(1.0f);
        } else if (motionEvent.getAction() == 1) {
            this.g.setAlpha(1.0f);
            this.g.performClick();
        }
        return true;
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        b();
    }

    final void b() {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this.H);
        }
        this.H = null;
    }

    private /* synthetic */ void b(View view) {
        this.s.setEnabled(false);
        this.s.setClickable(false);
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse("https://dev.facetec.com/removing-development-mode-watermark")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean e(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.s.setAlpha(0.4f);
        } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > this.s.getWidth() + this.s.getLeft() + 10 || motionEvent.getY() < 0.0f || motionEvent.getY() > this.s.getHeight() + 10) {
            this.s.setAlpha(1.0f);
        } else if (motionEvent.getAction() == 1) {
            this.s.performClick();
        }
        return true;
    }

    final void e(final String str) {
        if (!c() || this.w) {
            return;
        }
        b(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.a(str);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str) throws Throwable {
        if (this.f164x) {
            return;
        }
        if (this.k == null || r0.getProgress() / this.k.getMax() < 0.9d) {
            this.h.setText(str);
            try {
                Object[] objArr = new Object[1];
                K("⟧\uea23䫒㨔륗핈ꆁ큎ற宩뾻峇痊镨Ⓝ뾬", TextUtils.getOffsetAfter("", 0) + 16, objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                K("㖃쒻ꜛ븳岇̛ॄଜ", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 9, objArr2);
                this.C = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() / 1000000;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    final void d(float f) {
        if (c()) {
            float progress = this.k.getProgress() / this.k.getMax();
            if (f > 1.0f || progress >= f) {
                return;
            }
            if (f == 1.0f && !this.y) {
                this.y = true;
                if (this.w) {
                    this.z.post(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.k();
                        }
                    }));
                }
            }
            float f2 = (f * 10000.0f) - 1000.0f;
            if (f2 > this.k.getProgress()) {
                ObjectAnimator objectAnimator = this.q;
                if (objectAnimator != null) {
                    objectAnimator.end();
                    this.q = null;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    this.k.setProgress(Math.round(f2), true);
                } else {
                    this.k.setProgress(Math.round(f2));
                }
            }
            this.v.removeCallbacks(this.I);
            this.v.postDelayed(this.I, 600000L);
        }
    }

    private long e() throws Throwable {
        if (this.C != -1) {
            try {
                Object[] objArr = new Object[1];
                K("⟧\uea23䫒㨔륗핈ꆁ큎ற宩뾻峇痊镨Ⓝ뾬", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 15, objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                K("㖃쒻ꜛ븳岇̛ॄଜ", 8 - Drawable.resolveOpacity(0, 0), objArr2);
                long jLongValue = (((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() / 1000000) - this.C;
                if (jLongValue < 1000) {
                    return 1000 - jLongValue;
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        return 0L;
    }

    private void b(au.b bVar) throws Throwable {
        this.z.postDelayed(bVar, e());
    }

    private void c(final boolean z) throws Throwable {
        this.z.removeCallbacksAndMessages(null);
        b(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.a(z);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z) throws Throwable {
        if (this.h != null) {
            String strA = a(this.A, this.D);
            if (strA.equals(this.h.getText().toString())) {
                return;
            }
            try {
                if (!z) {
                    this.h.setText(strA);
                    Object[] objArr = new Object[1];
                    K("⟧\uea23䫒㨔륗핈ꆁ큎ற宩뾻峇痊镨Ⓝ뾬", AndroidCharacter.getMirror('0') - ' ', objArr);
                    Class<?> cls = Class.forName((String) objArr[0]);
                    Object[] objArr2 = new Object[1];
                    K("㖃쒻ꜛ븳岇̛ॄଜ", MotionEvent.axisFromString("") + 9, objArr2);
                    this.C = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() / 1000000;
                    return;
                }
                Object[] objArr3 = new Object[1];
                K("⟧\uea23䫒㨔륗핈ꆁ큎ற宩뾻峇痊镨Ⓝ뾬", 16 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr3);
                Class<?> cls2 = Class.forName((String) objArr3[0]);
                Object[] objArr4 = new Object[1];
                K("㖃쒻ꜛ븳岇̛ॄଜ", 8 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr4);
                this.C = (((Long) cls2.getMethod((String) objArr4[0], null).invoke(null, null)).longValue() / 1000000) + 1000;
                this.h.animate().alpha(0.0f).setDuration(500L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda27
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.n();
                    }
                })).start();
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.h.setText(a(this.A, this.D));
        this.h.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h() {
        if (this.f164x) {
            return;
        }
        this.z.removeCallbacksAndMessages(null);
        this.z.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.g();
            }
        }), 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() throws Throwable {
        this.A = b.UPLOAD_COMPLETE_AWAITING_RESPONSE;
        b(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.o();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() throws Throwable {
        if (this.z == null || this.f164x) {
            return;
        }
        c(true);
        d();
        this.z.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.m();
            }
        }), C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
    }

    private String a(b bVar, c cVar) {
        if (!this.u) {
            return dl.d(R.string.FaceTec_result_facescan_upload_message);
        }
        if (FaceTecCustomization.q == null) {
            return dl.d(R.string.FaceTec_result_idscan_upload_message);
        }
        dt dtVar = dt.UNKNOWN;
        int i = AnonymousClass5.e[cVar.ordinal()];
        if (i == 2) {
            int i2 = AnonymousClass5.c[bVar.ordinal()];
            if (i2 == 1) {
                dtVar = dt.IDSCAN_FRONT_SIDE_UPLOAD_STARTED;
            } else if (i2 == 2) {
                dtVar = dt.IDSCAN_FRONT_SIDE_STILL_UPLOADING;
            } else if (i2 == 3) {
                dtVar = dt.IDSCAN_FRONT_SIDE_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i2 == 4) {
                dtVar = dt.IDSCAN_FRONT_SIDE_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        } else if (i == 3) {
            int i3 = AnonymousClass5.c[bVar.ordinal()];
            if (i3 == 1) {
                dtVar = dt.IDSCAN_BACK_SIDE_UPLOAD_STARTED;
            } else if (i3 == 2) {
                dtVar = dt.IDSCAN_BACK_SIDE_STILL_UPLOADING;
            } else if (i3 == 3) {
                dtVar = dt.IDSCAN_BACK_SIDE_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i3 == 4) {
                dtVar = dt.IDSCAN_BACK_SIDE_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        } else if (i == 4) {
            int i4 = AnonymousClass5.c[bVar.ordinal()];
            if (i4 == 1) {
                dtVar = dt.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_STARTED;
            } else if (i4 == 2) {
                dtVar = dt.IDSCAN_USER_CONFIRMED_INFO_STILL_UPLOADING;
            } else if (i4 == 3) {
                dtVar = dt.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i4 == 4) {
                dtVar = dt.IDSCAN_USER_CONFIRMED_INFO_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        } else if (i == 5) {
            int i5 = AnonymousClass5.c[bVar.ordinal()];
            if (i5 == 1) {
                dtVar = dt.NFC_UPLOAD_STARTED;
            } else if (i5 == 2) {
                dtVar = dt.NFC_STILL_UPLOADING;
            } else if (i5 == 3) {
                dtVar = dt.NFC_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i5 == 4) {
                dtVar = dt.NFC_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        } else if (i == 6) {
            int i6 = AnonymousClass5.c[bVar.ordinal()];
            if (i6 == 1) {
                dtVar = dt.SKIPPED_NFC_UPLOAD_STARTED;
            } else if (i6 == 2) {
                dtVar = dt.SKIPPED_NFC_STILL_UPLOADING;
            } else if (i6 == 3) {
                dtVar = dt.SKIPPED_NFC_UPLOAD_COMPLETE_AWAITING_RESPONSE;
            } else if (i6 == 4) {
                dtVar = dt.SKIPPED_NFC_UPLOAD_COMPLETE_AWAITING_PROCESSING;
            }
        }
        String strD = dm.d(dtVar);
        if (strD != null) {
            return strD;
        }
        if (bVar == b.UPLOAD_COMPLETE_AWAITING_PROCESSING) {
            return a(b.UPLOAD_COMPLETE_AWAITING_RESPONSE, cVar);
        }
        if (bVar == b.UPLOAD_COMPLETE_AWAITING_RESPONSE || bVar == b.STILL_UPLOADING) {
            return a(b.UPLOAD_STARTED, cVar);
        }
        if (this.u) {
            if (cVar == c.NFC) {
                return dl.d(R.string.FaceTec_result_nfc_upload_message);
            }
            return dl.d(R.string.FaceTec_result_idscan_upload_message);
        }
        return dl.d(R.string.FaceTec_result_facescan_upload_message);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.da$5, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] c;
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[c.values().length];
            e = iArr;
            try {
                iArr[c.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[c.FRONT_SIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                e[c.BACK_SIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                e[c.USER_CONFIRMED_INFO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                e[c.NFC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                e[c.SKIPPED_NFC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[b.values().length];
            c = iArr2;
            try {
                iArr2[b.UPLOAD_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                c[b.STILL_UPLOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                c[b.UPLOAD_COMPLETE_AWAITING_RESPONSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                c[b.UPLOAD_COMPLETE_AWAITING_PROCESSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr3 = new int[FaceTecCancelButtonCustomization.ButtonLocation.values().length];
            a = iArr3;
            try {
                iArr3[FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[FaceTecCancelButtonCustomization.ButtonLocation.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    private void d(final au.b bVar) {
        if (!c() || this.k.getProgress() == this.k.getMax() || !FaceTecSDK.a.h.showUploadProgressBar) {
            bVar.run();
        } else {
            e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.g(bVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(final au.b bVar) {
        ObjectAnimator objectAnimator = this.q;
        if (objectAnimator != null) {
            objectAnimator.end();
            this.q = null;
        }
        ProgressBar progressBar = this.k;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressBar, "progress", progressBar.getProgress(), this.k.getMax());
        objectAnimatorOfInt.setDuration(500L);
        objectAnimatorOfInt.addListener(new com.facetec.sdk.b() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda2
            @Override // com.facetec.sdk.b, android.animation.Animator.AnimatorListener
            public final /* synthetic */ void onAnimationCancel(Animator animator) {
                b.CC.$default$onAnimationCancel(this, animator);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                da.d(bVar, animator);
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
        objectAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(au.b bVar, Animator animator) {
        if (bVar != null) {
            bVar.run();
        }
    }

    private void d() {
        if (c() && FaceTecSDK.a.h.showUploadProgressBar) {
            final au.b bVar = null;
            e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(bVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(au.b bVar) {
        this.k.animate().alpha(0.0f).setDuration(500L).setListener(null).withEndAction(bVar).start();
    }

    final void a(boolean z, String str, Runnable runnable) {
        e(z, false, str, runnable);
    }

    final void e(final boolean z, final boolean z2, String str, final Runnable runnable) {
        if (getActivity() == null || !c()) {
            return;
        }
        TextView textView = this.h;
        if (textView != null) {
            textView.setImportantForAccessibility(2);
        }
        i();
        if (!this.u) {
            if (str == null) {
                str = dl.d(R.string.FaceTec_result_success_message);
            }
            this.n.setText(str);
            if (z) {
                this.n.setContentDescription(str);
                this.n.performAccessibilityAction(64, null);
                this.n.sendAccessibilityEvent(8);
                this.n.announceForAccessibility(str);
            }
        } else if (z) {
            if (str == null) {
                str = dl.d(R.string.FaceTec_result_success_message);
            }
            this.n.setText(str);
        } else {
            if (str == null) {
                str = dl.d(R.string.FaceTec_result_idscan_unsuccess_message);
            }
            this.n.setText(str);
        }
        this.f164x = true;
        d((Runnable) new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(z, runnable, z2);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(boolean z, Runnable runnable, boolean z2) {
        d();
        if (z) {
            d(true, new au.b(runnable));
            return;
        }
        if (!z2) {
            if (this.u) {
                d(false, new au.b(runnable));
                return;
            } else {
                a((Runnable) new au.b(runnable));
                return;
            }
        }
        final au.b bVar = new au.b(runnable);
        if (getActivity() == null || !c()) {
            return;
        }
        final int iBg = dm.bg();
        final int i = R.drawable.facetec_internal_warning;
        e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(iBg, i, bVar);
            }
        });
    }

    private void i() {
        this.v.removeCallbacks(this.I);
        this.z.removeCallbacksAndMessages(null);
    }

    public final void d(final Runnable runnable) {
        if (c()) {
            i();
            this.f164x = true;
            b(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.o(runnable);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o(Runnable runnable) {
        d(new au.b(runnable));
    }

    /* JADX INFO: renamed from: com.facetec.sdk.da$4, reason: invalid class name */
    final class AnonymousClass4 extends Animatable2Compat.AnimationCallback {
        AnonymousClass4() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            da.this.e(new Runnable() { // from class: com.facetec.sdk.da$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            dp.a(da.this.e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(int i) {
        dp.d(this.e, i, new AnonymousClass4(), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        dp.d(this.e, R.drawable.facetec_animated_activity_indicator_vector_drawable, null, true);
        this.e.setColorFilter(((Integer) dm.b(gj.AnonymousClass19.a(), 1666036405, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1666036366)).intValue(), PorterDuff.Mode.SRC_IN);
        this.e.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(int i, int i2, final au.b bVar) {
        this.b.setVisibility(0);
        this.l.setImageDrawable(null);
        this.l.clearColorFilter();
        this.l.invalidate();
        this.m.clearColorFilter();
        this.m.invalidate();
        if (i != 0) {
            dp.d(this.m, i, null, true);
        } else {
            Drawable drawable = ContextCompat.getDrawable(getActivity(), i2);
            this.m.setColorFilter(dp.e(getActivity(), dm.S()), PorterDuff.Mode.SRC_IN);
            this.m.setImageDrawable(drawable);
        }
        dp.d(this.t, 0.0f, null);
        dp.d(this.b, 1.0f, new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(au.b bVar) {
        this.n.animate().alpha(1.0f).setDuration(((Integer) dm.b(gj.AnonymousClass19.a(), 1907064309, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1907064277)).intValue()).setStartDelay(0L).setListener(null).start();
        a(bVar, ((Integer) dm.b(gj.AnonymousClass19.a(), 1907064309, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1907064277)).intValue());
    }

    private void d(final boolean z, final au.b bVar) {
        if (getActivity() == null || !c()) {
            return;
        }
        final int iAV = z ? dm.aV() : dm.aT();
        final boolean z2 = iAV != 0;
        final int iBo = z ? dm.bo() : ((Integer) dm.b(gj.AnonymousClass19.a(), 2112962249, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -2112962211)).intValue();
        final boolean z3 = iBo != 0;
        e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(z2, z3, iBo, iAV, z, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(boolean z, boolean z2, int i, int i2, boolean z3, final au.b bVar) {
        this.b.setVisibility(0);
        if (z || z2) {
            this.l.setImageDrawable(null);
            this.l.clearColorFilter();
            this.l.invalidate();
        }
        this.m.clearColorFilter();
        this.m.invalidate();
        if (z2) {
            dp.d(this.m, i, null, false);
        } else {
            if (z) {
                this.l.setImageResource(i2);
                this.l.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(0L).setStartDelay(0L).setListener(null).start();
                this.l.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(500L).setStartDelay(0L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
            } else {
                this.l.setColorFilter(((Integer) dm.b(gj.AnonymousClass19.a(), -672508872, gj.AnonymousClass19.a(), new Object[]{getActivity()}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 672508915)).intValue(), PorterDuff.Mode.SRC_IN);
                dp.d(this.l, R.drawable.facetec_animated_result_background, null, true);
            }
            int i3 = z3 ? R.drawable.facetec_animated_success_foreground : R.drawable.facetec_animated_unsuccess_foreground;
            this.m.setColorFilter(dm.o(getActivity()), PorterDuff.Mode.SRC_IN);
            dp.d(this.m, i3, null, false);
        }
        dp.a(this.m);
        dp.d(this.t, 0.0f, null);
        dp.d(this.b, 1.0f, new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda26
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(au.b bVar) {
        this.e.setImageDrawable(null);
        this.n.animate().alpha(1.0f).setDuration(500L).setStartDelay(0L).setListener(null).start();
        a(bVar, ((Integer) dm.b(gj.AnonymousClass19.a(), -519311050, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 519311076)).intValue());
    }

    final void a(final Runnable runnable) {
        if (getActivity() == null) {
            return;
        }
        e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f(final Runnable runnable) {
        this.s.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
        dp.d(this.f163o, 0.0f, new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g(final Runnable runnable) {
        e(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.k(runnable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(Runnable runnable) {
        RelativeLayout relativeLayout = this.f163o;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    final void c(Runnable runnable) {
        if (c()) {
            this.b.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setListener(null).withEndAction(new au.b(runnable)).start();
        }
    }

    final void b(final Runnable runnable) {
        if (c()) {
            a(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda22
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.h(runnable);
                }
            }), 500L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h(Runnable runnable) {
        this.f.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setListener(null).withEndAction(runnable).start();
    }

    final void j(final Runnable runnable) {
        if (c()) {
            this.s.animate().alpha(0.0f).setDuration(500L).setListener(null).start();
            this.b.animate().alpha(0.0f).setDuration(500L).setListener(null).start();
            this.h.animate().alpha(0.0f).setDuration(500L).setListener(null).start();
            this.e.animate().alpha(0.0f).setDuration(500L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.i(runnable);
                }
            })).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(Runnable runnable) {
        this.s.setVisibility(8);
        this.b.setVisibility(8);
        this.h.setVisibility(8);
        this.e.setVisibility(4);
        this.d.setAlpha(0.0f);
        this.t.setAlpha(0.0f);
        this.t.setVisibility(0);
        this.d.setVisibility(0);
        if (!this.B) {
            this.j.setVisibility(0);
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.z.removeCallbacksAndMessages(null);
        this.f164x = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() throws Throwable {
        this.z.removeCallbacksAndMessages(null);
        if (this.f164x) {
            return;
        }
        this.A = b.UPLOAD_COMPLETE_AWAITING_PROCESSING;
        c(true);
        this.z.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.j();
            }
        }), 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() throws Throwable {
        if (this.f164x) {
            return;
        }
        this.z.removeCallbacksAndMessages(null);
        this.A = b.STILL_UPLOADING;
        c(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        if (this.f164x) {
            return;
        }
        this.z.removeCallbacksAndMessages(null);
        d(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h();
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() throws Throwable {
        if (this.f164x) {
            return;
        }
        this.z.removeCallbacksAndMessages(null);
        this.A = b.UPLOAD_STARTED;
        c(false);
        this.z.postDelayed(new au.b(new Runnable() { // from class: com.facetec.sdk.da$$ExternalSyntheticLambda35
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.l();
            }
        }), this.u ? 8000L : 6000L);
    }
}
