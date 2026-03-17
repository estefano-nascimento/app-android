package com.facetec.sdk;

import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.vectordrawable.graphics.drawable.Animatable2Compat;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.au;
import com.facetec.sdk.ck;
import com.facetec.sdk.gj;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class ck extends au {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int[] C;
    private EditText D;
    JSONObject a;
    RelativeLayout b;
    LinearLayout c;
    ScrollView d;
    e e;
    ImageView f;
    int g;
    LinearLayout h;
    Drawable i;
    TextView j;
    int m;
    final float n;
    final int p;
    private View q;
    private LinearLayout r;
    private View s;
    final float t;
    private RelativeLayout v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private View f155x;
    private TextView y;
    boolean k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f154o = true;
    boolean l = true;
    private boolean u = true;
    private boolean w = false;
    private boolean z = false;
    private final ViewTreeObserver.OnGlobalLayoutListener A = new AnonymousClass2();
    private float B = dm.a();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, int r7, short r8) {
        /*
            int r7 = r7 * 3
            int r7 = 73 - r7
            int r8 = r8 * 4
            byte[] r0 = com.facetec.sdk.ck.$$a
            int r6 = r6 * 3
            int r6 = 4 - r6
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L18
            r3 = r8
            r4 = r2
            goto L2c
        L18:
            r3 = r2
        L19:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2c:
            int r7 = -r7
            int r7 = r7 + r3
            int r6 = r6 + 1
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ck.$$c(int, int, short):java.lang.String");
    }

    static {
        init$0();
        C = new int[]{-1158965129, 1484443302, 1552536623, 1225293829, 951817779, 119179766, 1684164893, 126805517, -1456442220, 1719769088, 401887192, 1005056868, 1720955276, 1170399493, -136641323, -618244246, -1014317735, 1591297596};
    }

    static void init$0() {
        $$a = new byte[]{89, 125, 6, 47};
        $$b = 162;
    }

    public ck() {
        float fB = dm.b();
        this.n = fB;
        this.t = this.B * fB;
        this.p = dm.d();
    }

    private static void E(int[] iArr, int i, Object[] objArr) throws Throwable {
        hl hlVar = new hl();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = C;
        int i2 = -915298838;
        int i3 = 1;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i4 = 0;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i4])};
                    Object objD = al.d(i2);
                    if (objD == null) {
                        objD = al.c((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 28976), KeyEvent.keyCodeFromString("") + 1693, 24 - Color.argb(0, 0, 0, 0), 1855905554, false, "H", new Class[]{Integer.TYPE});
                    }
                    iArr3[i4] = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                    i4++;
                    i2 = -915298838;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = C;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i5 = 0;
            while (i5 < length3) {
                Object[] objArr3 = new Object[i3];
                objArr3[0] = Integer.valueOf(iArr5[i5]);
                Object objD2 = al.d(-915298838);
                if (objD2 == null) {
                    char scrollBarSize = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 28976);
                    float fComplexToFloat = TypedValue.complexToFloat(0);
                    int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
                    Class[] clsArr = new Class[i3];
                    clsArr[0] = Integer.TYPE;
                    objD2 = al.c(scrollBarSize, (fComplexToFloat > 0.0f ? 1 : (fComplexToFloat == 0.0f ? 0 : -1)) + 1693, (keyRepeatTimeout >> 16) + 24, 1855905554, false, "H", clsArr);
                }
                iArr6[i5] = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                i5++;
                i3 = 1;
            }
            iArr5 = iArr6;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        hlVar.d = 0;
        while (hlVar.d < iArr.length) {
            int i6 = 16;
            cArr[0] = (char) (iArr[hlVar.d] >> 16);
            cArr[1] = (char) iArr[hlVar.d];
            cArr[2] = (char) (iArr[hlVar.d + 1] >> 16);
            char c = 3;
            cArr[3] = (char) iArr[hlVar.d + 1];
            hlVar.c = (cArr[0] << 16) + cArr[1];
            hlVar.e = (cArr[2] << 16) + cArr[3];
            hl.d(iArr4);
            int i7 = 0;
            while (i7 < i6) {
                hlVar.c ^= iArr4[i7];
                int iC = hl.c(hlVar.c);
                Object[] objArr4 = new Object[4];
                objArr4[c] = hlVar;
                objArr4[2] = hlVar;
                objArr4[1] = Integer.valueOf(iC);
                objArr4[0] = hlVar;
                Object objD3 = al.d(-1807501612);
                if (objD3 == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    objD3 = al.c((char) TextUtils.indexOf("", "", 0), View.MeasureSpec.getSize(0) + 407, 25 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 866962476, false, $$c(b, b2, (byte) (b2 - 1)), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objD3).invoke(null, objArr4)).intValue();
                hlVar.c = hlVar.e;
                hlVar.e = iIntValue;
                i7++;
                i6 = 16;
                c = 3;
            }
            int i8 = hlVar.c;
            hlVar.c = hlVar.e;
            hlVar.e = i8;
            hlVar.e ^= iArr4[16];
            hlVar.c ^= iArr4[17];
            int i9 = hlVar.c;
            int i10 = hlVar.e;
            cArr[0] = (char) (hlVar.c >>> 16);
            cArr[1] = (char) hlVar.c;
            cArr[2] = (char) (hlVar.e >>> 16);
            cArr[3] = (char) hlVar.e;
            hl.d(iArr4);
            cArr2[hlVar.d * 2] = cArr[0];
            cArr2[(hlVar.d * 2) + 1] = cArr[1];
            cArr2[(hlVar.d * 2) + 2] = cArr[2];
            cArr2[(hlVar.d * 2) + 3] = cArr[3];
            Object[] objArr5 = {hlVar, hlVar};
            Object objD4 = al.d(-260749244);
            if (objD4 == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objD4 = al.c((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 18698), Color.green(0) + 1787, TextUtils.lastIndexOf("", '0', 0) + 25, 1469723324, false, $$c(b3, b4, b4), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    static ck e(JSONObject jSONObject) {
        ck ckVar = new ck();
        Bundle bundle = new Bundle();
        bundle.putString("ocrDataJSONString", jSONObject.toString());
        ckVar.setArguments(bundle);
        return ckVar;
    }

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.facetec_ocr_confirmation_fragment, viewGroup, false);
        this.s = viewInflate;
        return viewInflate;
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String string;
        super.onViewCreated(view, bundle);
        Activity activity = getActivity();
        try {
            if (getArguments() != null && (string = getArguments().getString("ocrDataJSONString")) != null) {
                this.a = new JSONObject(string);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        this.q = view.findViewById(R.id.backgroundView);
        this.e = (e) view.findViewById(R.id.confirmButton);
        this.d = (ScrollView) view.findViewById(R.id.mainContentScrollView);
        this.c = (LinearLayout) view.findViewById(R.id.scrollableContentLayout);
        this.r = (LinearLayout) view.findViewById(R.id.dynamicContentLayout);
        this.y = (TextView) view.findViewById(R.id.mainHeaderTextView);
        this.f155x = view.findViewById(R.id.mainHeaderDividerLineView);
        this.b = (RelativeLayout) view.findViewById(R.id.scrollDownIndicatorLayout);
        this.h = (LinearLayout) view.findViewById(R.id.scrollDownIndicatorContentLayout);
        this.j = (TextView) view.findViewById(R.id.scrollDownIndicatorTextView);
        this.f = (ImageView) view.findViewById(R.id.scrollDownIndicatorImageView);
        this.v = (RelativeLayout) view.findViewById(R.id.outsetActionButtonLayout);
        this.f154o = FaceTecSDK.a.f.enableFixedConfirmButton;
        this.u = FaceTecSDK.a.f.enableScrollIndicatorTextAnimation;
        this.l = FaceTecSDK.a.f.enableScrollIndicator;
        this.w = FaceTecSDK.a.f.customScrollIndicatorAnimation == 0;
        this.m = dp.e(getActivity(), dm.aC());
        this.g = dp.e(getActivity(), dm.ay());
        int iRound = Math.round(this.t * 20.0f);
        Typeface typeface = FaceTecSDK.a.f.mainHeaderFont;
        int iE = dp.e(activity, ((Integer) dm.b(gj.AnonymousClass19.a(), -1308371391, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1308371412)).intValue());
        int iRound2 = Math.round(ay.d(((Integer) dm.b(gj.AnonymousClass19.a(), 731013102, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -731013079)).intValue()));
        int iMax = Math.max(iRound2 == 0 ? 0 : 1, Math.round(iRound2 * this.n));
        int iE2 = dp.e(activity, dm.au());
        dl.d(this.y, R.string.FaceTec_idscan_ocr_confirmation_main_header);
        this.y.setTextColor(iE);
        this.y.setTypeface(typeface);
        this.y.setTextSize(iRound);
        ((LinearLayout.LayoutParams) this.y.getLayoutParams()).setMargins(0, 0, 0, this.p);
        this.f155x.getLayoutParams().height = iMax;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f155x.getLayoutParams();
        int i = this.p;
        layoutParams.setMargins(i, 0, i, 0);
        this.f155x.setBackgroundColor(iE2);
        int iRound3 = Math.round(ay.d(50) * this.t);
        this.e.getLayoutParams().height = iRound3;
        if (this.f154o) {
            this.c.removeView(this.e);
            this.v.addView(this.e);
            this.v.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.e.getLayoutParams();
            int i2 = this.p;
            layoutParams2.setMargins(i2, 0, i2, i2);
        } else {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.e.getLayoutParams();
            int i3 = this.p;
            layoutParams3.setMargins(i3, i3 << 1, i3, 0);
        }
        dl.d(this.e, R.string.FaceTec_action_confirm);
        this.e.setEnabled(true);
        this.e.e();
        this.e.b(new au.b(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g();
            }
        }));
        if (this.f154o) {
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
            int i4 = this.p;
            layoutParams4.setMargins(0, i4, 0, (i4 << 1) + iRound3);
        } else {
            RelativeLayout.LayoutParams layoutParams5 = (RelativeLayout.LayoutParams) this.d.getLayoutParams();
            int i5 = this.p;
            layoutParams5.setMargins(0, i5, 0, i5);
        }
        dm.c(this.q);
        this.q.getBackground().setAlpha(dm.aW());
        Drawable drawable = ContextCompat.getDrawable(activity, R.drawable.facetec_scrollbar_vertical_track);
        Drawable drawable2 = ContextCompat.getDrawable(activity, R.drawable.facetec_scrollbar_vertical_thumb);
        int iD = dp.d(iE, 128);
        int iRound4 = Math.round(ay.d(10) * this.t);
        int iRound5 = Math.round(ay.d(5) * this.t);
        if (drawable != null) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            gradientDrawable.setColor(0);
            gradientDrawable.setCornerRadius(iRound5);
        }
        if (drawable2 != null) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawable2;
            gradientDrawable2.setColor(iD);
            gradientDrawable2.setCornerRadius(iRound5);
        }
        this.c.setScrollBarSize(iRound4);
        if (Build.VERSION.SDK_INT >= 29) {
            this.c.setVerticalScrollbarTrackDrawable(drawable);
            this.c.setVerticalScrollbarThumbDrawable(drawable2);
        }
        this.c.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f$0.a(view2, motionEvent);
            }
        });
        final JSONObject jSONObject = this.a;
        final Activity activity2 = getActivity();
        e(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.b(activity2, jSONObject);
            }
        });
        e(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void g() {
        this.e.a(false, true);
        final au.b bVar = new au.b(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.k();
            }
        });
        e(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        bl blVar = (bl) getActivity();
        if (blVar != null) {
            blVar.a(this.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        EditText editText;
        if (motionEvent.getAction() == 0 && (editText = this.D) != null && editText.isFocused()) {
            Rect rect = new Rect();
            this.D.getGlobalVisibleRect(rect);
            if (!rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                this.D.clearFocus();
                e(view);
            }
        }
        return false;
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ScrollView scrollView = this.d;
        if (scrollView != null) {
            scrollView.getViewTreeObserver().removeOnGlobalLayoutListener(this.A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        this.v.animate().alpha(1.0f).setDuration(500L).setStartDelay(1000L).setListener(null).start();
        this.e.animate().alpha(1.0f).setDuration(500L).setStartDelay(1000L).setListener(null).start();
        this.d.animate().alpha(1.0f).setDuration(500L).setStartDelay(1000L).setListener(null).withEndAction(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i() {
        if (this.b.getVisibility() == 0) {
            this.b.animate().alpha(1.0f).setDuration(500L).setListener(null).withEndAction(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.j();
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(au.b bVar) {
        this.v.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setListener(null).start();
        this.e.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setListener(null).start();
        this.d.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setListener(null).withEndAction(bVar).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:123:0x04cf A[LOOP:2: B:121:0x04c9->B:123:0x04cf, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04fe A[LOOP:3: B:125:0x04f8->B:127:0x04fe, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03ab A[Catch: JSONException -> 0x044e, TryCatch #12 {JSONException -> 0x044e, blocks: (B:75:0x0363, B:105:0x03f6, B:90:0x03a5, B:92:0x03ab, B:93:0x03ac, B:108:0x0448), top: B:156:0x0363 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x03ac A[Catch: JSONException -> 0x044e, TryCatch #12 {JSONException -> 0x044e, blocks: (B:75:0x0363, B:105:0x03f6, B:90:0x03a5, B:92:0x03ab, B:93:0x03ac, B:108:0x0448), top: B:156:0x0363 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void b(android.content.Context r44, org.json.JSONObject r45) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ck.b(android.content.Context, org.json.JSONObject):void");
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ck$2, reason: invalid class name */
    final class AnonymousClass2 implements ViewTreeObserver.OnGlobalLayoutListener {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: instrumented$1$onGlobalLayout$--V, reason: not valid java name */
        public static /* synthetic */ void m849instrumented$1$onGlobalLayout$V(AnonymousClass2 anonymousClass2, View view) {
            Callback.onClick_enter(view);
            try {
                anonymousClass2.e(view);
            } finally {
                Callback.onClick_exit();
            }
        }

        AnonymousClass2() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Activity activity;
            ViewTreeObserver viewTreeObserver = ck.this.d.getViewTreeObserver();
            if (viewTreeObserver.isAlive() && (activity = ck.this.getActivity()) != null) {
                Rect rect = new Rect();
                ck.this.d.getHitRect(rect);
                boolean localVisibleRect = ck.this.e.getLocalVisibleRect(rect);
                boolean z = ck.this.d.getHeight() < ck.this.c.getHeight();
                if (z && ((!localVisibleRect || ck.this.f154o) && ck.this.l)) {
                    if (!ck.this.f154o) {
                        ck.this.e.setEnabled(false);
                    }
                    viewTreeObserver.addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.facetec.sdk.ck$2$$ExternalSyntheticLambda1
                        @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                        public final void onScrollChanged() {
                            this.f$0.b();
                        }
                    });
                    int iRound = Math.round(ay.d(40) * ck.this.t);
                    int iRound2 = Math.round(ay.d(5) * ck.this.t) << 2;
                    ck.this.h.getLayoutParams().width = -2;
                    ck.this.h.getLayoutParams().height = iRound;
                    ((RelativeLayout.LayoutParams) ck.this.h.getLayoutParams()).setMargins(iRound2, 0, iRound2, 0);
                    if (ck.this.f154o) {
                        ((ViewGroup.MarginLayoutParams) ((RelativeLayout.LayoutParams) ck.this.b.getLayoutParams())).bottomMargin = ck.this.e.getHeight() + (ck.this.p << 1);
                    } else {
                        ((ViewGroup.MarginLayoutParams) ((RelativeLayout.LayoutParams) ck.this.b.getLayoutParams())).bottomMargin = ck.this.p;
                    }
                    if (FaceTecSDK.a.f.showScrollIndicatorImage) {
                        int iRound3 = Math.round(ay.d(30) * ck.this.t);
                        ck.this.f.getLayoutParams().width = iRound3;
                        ck.this.f.getLayoutParams().height = iRound3;
                        ck.b(ck.this);
                    } else {
                        ck.this.f.getLayoutParams().width = 0;
                        ck.this.f.getLayoutParams().height = 0;
                        ck.this.f.setVisibility(8);
                    }
                    float f = ck.this.t;
                    Typeface typeface = FaceTecSDK.a.f.scrollIndicatorFont;
                    dl.d(ck.this.j, R.string.FaceTec_idscan_ocr_confirmation_scroll_message);
                    ck.this.j.setTextSize(f * 16.0f);
                    ck.this.j.setTextColor(ck.this.m);
                    ck.this.j.setTypeface(typeface);
                    ((LinearLayout.LayoutParams) ck.this.j.getLayoutParams()).setMarginEnd(ck.this.p / 2);
                    float fRound = dm.v() == -1.0f ? iRound / 2.0f : Math.round(ay.d(Math.round(r3)) * ck.this.n);
                    ck.this.i = ContextCompat.getDrawable(activity, R.drawable.facetec_scroll_down_indicator);
                    if (ck.this.i != null) {
                        ((GradientDrawable) ck.this.i).setStroke(Math.round(ay.d(dm.y()) * ck.this.n), dp.e(activity, dm.ax()));
                        ((GradientDrawable) ck.this.i).setCornerRadius(fRound);
                        ((GradientDrawable) ck.this.i).setColor(ck.this.g);
                        ck.this.b.setBackground(ck.this.i);
                    }
                    ck.this.b.setElevation(ay.d(FaceTecSDK.a.f.scrollIndicatorElevation));
                    ck.this.b.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                    ck.this.b.setClipToOutline(false);
                    ck.this.b.requestLayout();
                    ck.this.b.setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.ck$2$$ExternalSyntheticLambda2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ck.AnonymousClass2.m849instrumented$1$onGlobalLayout$V(this.f$0, view);
                        }
                    });
                    ck.this.b.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.ck$2$$ExternalSyntheticLambda3
                        @Override // android.view.View.OnTouchListener
                        public final boolean onTouch(View view, MotionEvent motionEvent) {
                            return this.f$0.b(view, motionEvent);
                        }
                    });
                    ck.this.b.setVisibility(0);
                } else if (!z && !ck.this.f154o) {
                    ((ViewGroup.MarginLayoutParams) ((LinearLayout.LayoutParams) ck.this.e.getLayoutParams())).topMargin += Math.max(0, ck.this.d.getHeight() - ck.this.c.getHeight());
                    ck.this.e.requestLayout();
                }
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            int scrollY = ck.this.d.getScrollY();
            int height = ck.this.d.getHeight();
            int bottom = ck.this.c.getBottom();
            if (!ck.this.e.isEnabled() && bottom <= height + scrollY) {
                ck.this.e.a(true, true);
            }
            if (!ck.this.k || scrollY <= 0) {
                return;
            }
            ck.e(ck.this);
        }

        private /* synthetic */ void e(View view) {
            ck.this.d.post(new Runnable() { // from class: com.facetec.sdk.ck$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            ck.this.b.setEnabled(false);
            ck.this.e.setEnabled(true);
            ck.e(ck.this);
            ck.this.d.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ boolean b(View view, MotionEvent motionEvent) {
            if (!ck.this.b.isEnabled()) {
                return true;
            }
            if (motionEvent.getAction() == 0) {
                ck.a(ck.this, true);
            } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > ck.this.b.getWidth() || motionEvent.getY() < 0.0f || motionEvent.getY() > ck.this.b.getHeight()) {
                ck.a(ck.this, false);
            } else if (motionEvent.getAction() == 1) {
                ck.this.b.performClick();
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ck$4, reason: invalid class name */
    final class AnonymousClass4 extends Animatable2Compat.AnimationCallback {
        AnonymousClass4() {
        }

        @Override // androidx.vectordrawable.graphics.drawable.Animatable2Compat.AnimationCallback
        public final void onAnimationEnd(Drawable drawable) {
            ck.this.e(new Runnable() { // from class: com.facetec.sdk.ck$4$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a();
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a() {
            dp.a(ck.this.f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(int i) {
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        if (i != 0) {
            dp.d(this.f, i, anonymousClass4, false);
        } else {
            this.f.setColorFilter(dm.aC(), PorterDuff.Mode.SRC_IN);
            dp.d(this.f, R.drawable.facetec_animated_double_down_chevron, anonymousClass4, false);
        }
        this.f.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void h() {
        if (this.k) {
            e(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.j.animate().alpha(0.0f).setStartDelay(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS).setDuration(300L).setListener(null).withEndAction(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.j.animate().alpha(1.0f).setStartDelay(0L).setDuration(300L).setListener(null).withEndAction(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h();
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.g = iIntValue;
        ((GradientDrawable) this.i).setColor(iIntValue);
        this.b.setBackground(this.i);
        this.b.postInvalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        this.m = iIntValue;
        this.j.setTextColor(iIntValue);
        this.j.postInvalidate();
        if (this.w) {
            this.f.setColorFilter(this.m, PorterDuff.Mode.SRC_IN);
            this.f.postInvalidate();
        }
    }

    private void e(String str) {
        if (this.z) {
            return;
        }
        at.a(str);
    }

    private static String b(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getString(str);
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[Catch: JSONException -> 0x01c3, TRY_ENTER, TryCatch #1 {JSONException -> 0x01c3, blocks: (B:4:0x0011, B:7:0x0021, B:73:0x0176, B:74:0x0195, B:75:0x01bb, B:77:0x01bf, B:8:0x0028, B:10:0x002e, B:12:0x0036, B:14:0x003c, B:16:0x0048, B:19:0x0050, B:22:0x0058, B:28:0x0083, B:30:0x0087, B:33:0x0091, B:34:0x00a7, B:36:0x00ad, B:38:0x00c4, B:40:0x00ca, B:42:0x00d8, B:45:0x00e0, B:47:0x00e6, B:62:0x0150, B:66:0x015a, B:65:0x0155, B:68:0x0163), top: B:88:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7 A[Catch: JSONException -> 0x01c3, TryCatch #1 {JSONException -> 0x01c3, blocks: (B:4:0x0011, B:7:0x0021, B:73:0x0176, B:74:0x0195, B:75:0x01bb, B:77:0x01bf, B:8:0x0028, B:10:0x002e, B:12:0x0036, B:14:0x003c, B:16:0x0048, B:19:0x0050, B:22:0x0058, B:28:0x0083, B:30:0x0087, B:33:0x0091, B:34:0x00a7, B:36:0x00ad, B:38:0x00c4, B:40:0x00ca, B:42:0x00d8, B:45:0x00e0, B:47:0x00e6, B:62:0x0150, B:66:0x015a, B:65:0x0155, B:68:0x0163), top: B:88:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.lang.String d(java.lang.String r20, java.lang.String r21, java.lang.String r22, java.lang.String r23) {
        /*
            Method dump skipped, instruction units count: 467
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ck.d(java.lang.String, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(EditText editText, View view, boolean z) {
        if (editText == null) {
            return;
        }
        if (z) {
            this.D = editText;
            editText.setCursorVisible(true);
        } else {
            this.D = null;
            editText.setCursorVisible(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(EditText editText, TextView textView, int i, KeyEvent keyEvent) {
        if (editText == null) {
            return false;
        }
        editText.setCursorVisible(false);
        if (keyEvent != null && keyEvent.getKeyCode() == 66) {
            e(textView);
        }
        return false;
    }

    private void e(View view) {
        ((InputMethodManager) getActivity().getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        this.f.setImageDrawable(null);
        this.b.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j() {
        if (this.k) {
            return;
        }
        this.k = true;
        dp.a(this.f);
        if (this.u) {
            h();
        }
    }

    static /* synthetic */ void b(final ck ckVar) {
        final int iAO = dm.aO();
        ckVar.e(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(iAO);
            }
        });
    }

    static /* synthetic */ void a(final ck ckVar, boolean z) {
        Activity activity;
        int iAC;
        int i = ckVar.g;
        int iE = dp.e(ckVar.getActivity(), z ? dm.az() : dm.ay());
        int i2 = ckVar.m;
        if (z) {
            activity = ckVar.getActivity();
            iAC = ((Integer) dm.b(gj.AnonymousClass19.a(), -1553326369, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1553326370)).intValue();
        } else {
            activity = ckVar.getActivity();
            iAC = dm.aC();
        }
        int iE2 = dp.e(activity, iAC);
        if (i != iE) {
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(iE));
            valueAnimatorOfObject.setDuration(200L);
            valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda9
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.c(valueAnimator);
                }
            });
            valueAnimatorOfObject.start();
        }
        if (i2 != iE2) {
            ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i2), Integer.valueOf(iE2));
            valueAnimatorOfObject2.setDuration(200L);
            valueAnimatorOfObject2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda10
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    this.f$0.b(valueAnimator);
                }
            });
            valueAnimatorOfObject2.start();
        }
    }

    static /* synthetic */ void e(final ck ckVar) {
        ckVar.k = false;
        ckVar.b.animate().alpha(0.0f).setDuration(300L).setListener(null).withEndAction(new Runnable() { // from class: com.facetec.sdk.ck$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        }).start();
    }
}
