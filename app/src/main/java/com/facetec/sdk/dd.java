package com.facetec.sdk;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.facetec.sdk.au;
import com.facetec.sdk.ay;
import com.facetec.sdk.gj;
import java.lang.reflect.Method;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class dd extends au {
    ImageView a;
    ImageView b;
    ImageView c;
    ImageView d;
    LinearLayout e;
    TextView f;
    TextView g;
    TextView h;
    TextView i;
    LinearLayout j;
    di k;
    GradientDrawable l;
    TextView m;
    TextView n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Bitmap f166o;
    private ImageView p;
    private LinearLayout q;
    private LinearLayout r;
    private LinearLayout s;
    private TextView u;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RoundedBitmapDrawable f167x;
    boolean t = false;
    private final ViewTreeObserver.OnGlobalLayoutListener y = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.facetec.sdk.dd.4
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static int a;
        private static long b;
        private static int d;
        private static char[] e;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(byte r5, int r6, byte r7) {
            /*
                int r7 = r7 + 102
                int r5 = r5 + 4
                int r6 = r6 * 4
                byte[] r0 = com.facetec.sdk.dd.AnonymousClass4.$$c
                int r1 = 1 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                int r6 = 0 - r6
                if (r0 != 0) goto L14
                r3 = r6
                r4 = r2
                goto L26
            L14:
                r3 = r2
            L15:
                int r5 = r5 + 1
                byte r4 = (byte) r7
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L24
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L24:
                r3 = r0[r5]
            L26:
                int r7 = r7 + r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dd.AnonymousClass4.$$e(byte, int, byte):java.lang.String");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            d = 0;
            a = 1;
            e = new char[]{27763, 58346, 29528, 49910, 21108, 41440, 12655, 33000, 4199, 26611, 63303, 18132, 54864, 9683, 46421, 1236, 37982, 60364, 31560, 17539, 51990, 23451, 59913, 31377, 35093, 6529, 43047, 14467, 20253, 57262, 28208, 65202, 3366, 40377, 11326, 48289, 49973, 22470, 55370, 18629, 63836, 27076, 39489, 2769, 47900, 11216, 23631, 52375, 32066, 60902, 7778, 36600, 16237, 33068, 3827, 40572, 12281, 48928, 19687, 56436, 28132, 64885, 35581, 6769, 43917, 15171, 51393, 22603, 59867, 31060, 1695, 38465, 10184, 46942, 17631, 54312, 26024, 62764, 33511, 4654, 41895, 13093, 49318, 20540, 57776, 28951, 65215, 36369, 8088, 44814, 15503, 52244, 23940, 44407, 8949, 45679, 27701, 58345, 29550, 49916, 21109, 41402, 12667, 33014, 4209, 26542, 63343, 18142, 54860, 9683, 46421, 1243, 37893, 60367, 31576, 51921, 23111, 43462, 14653, 34944, 6199, 28607, 65333, 20137, 56866, 11688, 48420, 35344, 27701, 58346, 29541, 49888, 21049, 41470, 12653, 33021, 4204, 26596, 63336, 18068, 54874, 9688, 46418, 1218, 37965, 60294, 31576, 51921, 23111, 43462, 14641, 34993, 6197, 28670, 65312, 20153, 56879, 11694, 48425, 3241, 39965, 5030, 25363, 62109};
            b = -5566256048520174695L;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void g(short r7, byte r8, int r9, java.lang.Object[] r10) {
            /*
                byte[] r0 = com.facetec.sdk.dd.AnonymousClass4.$$a
                int r7 = r7 * 4
                int r7 = r7 + 4
                int r8 = r8 * 2
                int r8 = 1 - r8
                byte[] r1 = new byte[r8]
                r2 = 0
                if (r0 != 0) goto L13
                r9 = r7
                r3 = r8
                r4 = r2
                goto L2c
            L13:
                int r9 = r9 * 2
                int r9 = 99 - r9
                r3 = r2
                r6 = r9
                r9 = r7
                r7 = r6
            L1b:
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r8) goto L2a
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                r10[r2] = r7
                return
            L2a:
                r3 = r0[r9]
            L2c:
                int r3 = -r3
                int r7 = r7 + r3
                int r9 = r9 + 1
                r3 = r4
                goto L1b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dd.AnonymousClass4.g(short, byte, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{60, 118, 94, 10};
            $$b = 173;
        }

        static void init$1() {
            $$c = new byte[]{126, 75, -119, -91};
            $$d = 196;
        }

        private static void f(char c, int i, int i2, Object[] objArr) throws Throwable {
            hh hhVar = new hh();
            long[] jArr = new long[i2];
            hhVar.e = 0;
            $10 = ($11 + 41) % 128;
            while (hhVar.e < i2) {
                int i3 = hhVar.e;
                try {
                    Object[] objArr2 = {Integer.valueOf(e[i + i3])};
                    Object objD = al.d(-719238807);
                    if (objD == null) {
                        byte b2 = (byte) (-1);
                        byte b3 = (byte) (b2 + 1);
                        objD = al.c((char) ((ViewConfiguration.getPressedStateDuration() >> 16) + 45150), View.MeasureSpec.getSize(0) + 2150, View.MeasureSpec.getSize(0) + 24, 1926116241, false, $$e(b2, b3, (byte) (b3 + 3)), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(b), Integer.valueOf(c)};
                    Object objD2 = al.d(671690243);
                    if (objD2 == null) {
                        byte b4 = (byte) (-1);
                        objD2 = al.c((char) (TextUtils.lastIndexOf("", '0') + 1), Color.red(0) + 1834, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 23, -1880730373, false, $$e(b4, (byte) (b4 + 1), (byte) $$c.length), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i3] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {hhVar, hhVar};
                    Object objD3 = al.d(898558648);
                    if (objD3 == null) {
                        byte b5 = (byte) (-1);
                        byte b6 = (byte) (b5 + 1);
                        objD3 = al.c((char) (Color.rgb(0, 0, 0) + 16777216), Color.argb(0, 0, 0, 0) + 2341, 24 - TextUtils.indexOf("", ""), -1839099840, false, $$e(b5, b6, b6), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD3).invoke(null, objArr4);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr = new char[i2];
            hhVar.e = 0;
            while (hhVar.e < i2) {
                int i4 = $11 + 77;
                $10 = i4 % 128;
                if (i4 % 2 != 0) {
                    cArr[hhVar.e] = (char) jArr[hhVar.e];
                    Object[] objArr5 = {hhVar, hhVar};
                    Object objD4 = al.d(898558648);
                    if (objD4 == null) {
                        byte b7 = (byte) (-1);
                        byte b8 = (byte) (b7 + 1);
                        objD4 = al.c((char) (ViewConfiguration.getScrollBarSize() >> 8), 2341 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 25 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -1839099840, false, $$e(b7, b8, b8), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD4).invoke(null, objArr5);
                    throw null;
                }
                cArr[hhVar.e] = (char) jArr[hhVar.e];
                Object[] objArr6 = {hhVar, hhVar};
                Object objD5 = al.d(898558648);
                if (objD5 == null) {
                    byte b9 = (byte) (-1);
                    byte b10 = (byte) (b9 + 1);
                    objD5 = al.c((char) KeyEvent.keyCodeFromString(""), 2341 - TextUtils.getOffsetAfter("", 0), 24 - Gravity.getAbsoluteGravity(0, 0), -1839099840, false, $$e(b9, b10, b10), new Class[]{Object.class, Object.class});
                }
                ((Method) objD5).invoke(null, objArr6);
            }
            objArr[0] = new String(cArr);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            a = (d + 103) % 128;
            dd.this.d();
            if (dd.this.t) {
                return;
            }
            dd.this.t = true;
            dd.this.a();
            int i = d + 105;
            a = i % 128;
            if (i % 2 == 0) {
                int i2 = 2 / 0;
            }
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:(2:108|35)|(8:37|60|112|61|(1:63)(6:65|114|66|67|68|(2:70|(1:72)(5:73|101|74|75|(2:77|(1:(2:80|81))(2:82|83)))))|64|91|92)(9:105|38|110|39|40|106|41|42|(2:44|45)(2:46|(7:48|112|61|(0)(0)|64|91|92)(3:49|50|51)))|59|60|112|61|(0)(0)|64|91|92) */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:63:0x07ce  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x07da A[Catch: Exception -> 0x07d6, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x07d6, blocks: (B:61:0x0758, B:65:0x07da, B:67:0x089e, B:70:0x08b3, B:73:0x0922, B:75:0x09d7), top: B:112:0x0758 }] */
        /* JADX WARN: Type inference failed for: r20v0 */
        /* JADX WARN: Type inference failed for: r20v1 */
        /* JADX WARN: Type inference failed for: r20v10 */
        /* JADX WARN: Type inference failed for: r20v2 */
        /* JADX WARN: Type inference failed for: r20v3 */
        /* JADX WARN: Type inference failed for: r20v4 */
        /* JADX WARN: Type inference failed for: r20v6 */
        /* JADX WARN: Type inference failed for: r20v7 */
        /* JADX WARN: Type inference failed for: r20v8 */
        /* JADX WARN: Type inference failed for: r20v9 */
        /* JADX WARN: Type inference failed for: r5v66, types: [int] */
        /* JADX WARN: Type inference failed for: r5v67 */
        /* JADX WARN: Type inference failed for: r5v81, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v83 */
        /* JADX WARN: Type inference failed for: r5v85, types: [boolean] */
        /* JADX WARN: Type inference failed for: r5v96, types: [java.lang.String] */
        /* JADX WARN: Type inference failed for: r5v99, types: [boolean] */
        /* JADX WARN: Type inference failed for: r6v51, types: [java.lang.CharSequence] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public static java.lang.Object[] c(int r30, int r31) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 2910
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dd.AnonymousClass4.c(int, int):java.lang.Object[]");
        }
    };

    final TextView e() {
        return this.i;
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.facetec_retry_screen_center_content_fragment, viewGroup, false);
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        db dbVarO;
        String strBb;
        super.onViewCreated(view, bundle);
        this.s = (LinearLayout) view.findViewById(R.id.contentLayout);
        this.i = (TextView) view.findViewById(R.id.headerTextView);
        this.h = (TextView) view.findViewById(R.id.messageTextView);
        this.g = (TextView) view.findViewById(R.id.instructionMessage1TextView);
        this.f = (TextView) view.findViewById(R.id.instructionMessage2TextView);
        this.n = (TextView) view.findViewById(R.id.yourZoomSubimageTextView);
        this.m = (TextView) view.findViewById(R.id.idealZoomSubimageTextView);
        this.c = (ImageView) view.findViewById(R.id.yourZoomImage);
        this.p = (ImageView) view.findViewById(R.id.idealZoomImage);
        this.b = (ImageView) view.findViewById(R.id.idealZoomImageBorder);
        this.a = (ImageView) view.findViewById(R.id.yourZoomImageBorder);
        this.d = (ImageView) view.findViewById(R.id.idealOval);
        this.k = (di) view.findViewById(R.id.idealImageSlideshowView);
        this.u = (TextView) view.findViewById(R.id.cancelButtonSpacer);
        this.e = (LinearLayout) view.findViewById(R.id.idealZoomLayout);
        this.j = (LinearLayout) view.findViewById(R.id.yourZoomLayout);
        this.r = (LinearLayout) view.findViewById(R.id.sideBySideLayout);
        this.q = (LinearLayout) view.findViewById(R.id.headerAndSubheaderLayout);
        this.h.setImportantForAccessibility(1);
        this.g.setImportantForAccessibility(1);
        this.f.setImportantForAccessibility(1);
        if (((int[]) dm.b(gj.AnonymousClass19.a(), -230834020, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 230834030)).length != 0) {
            this.p.setVisibility(4);
        }
        dp.e(this.i, (String) dm.b(gj.AnonymousClass19.a(), 372156401, gj.AnonymousClass19.a(), new Object[]{true, false}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -372156376));
        dp.e(this.h, dm.h(true, false));
        String strC = dm.c(true);
        String strA = dm.a(true);
        FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) getActivity();
        if (faceTecSessionActivity != null && faceTecSessionActivity.L != null) {
            dbVarO = faceTecSessionActivity.L;
        } else {
            dbVarO = cq.o();
        }
        String str = "";
        if (FaceTecSDK.a.enableOfficialIDPhoto) {
            strBb = dm.bb();
            this.h.setText(dm.aZ());
            dp.e(this.h, dm.aZ());
            this.n.setText(dm.bf());
            this.m.setText(dm.bc());
            this.g.setMaxLines(3);
            this.d.setVisibility(8);
            this.f.setVisibility(8);
        } else {
            int i = AnonymousClass2.b[dbVarO.ordinal()];
            if (i != 2) {
                if (i == 3) {
                    this.f.setVisibility(8);
                } else if (i == 4) {
                    strC = (String) dm.b(gj.AnonymousClass19.a(), 1345253994, gj.AnonymousClass19.a(), new Object[]{true}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1345253982);
                    this.f.setVisibility(8);
                }
                strA = "";
            } else {
                this.g.setVisibility(8);
                strC = "";
            }
            this.n.setText((String) dm.b(gj.AnonymousClass19.a(), -1728136911, gj.AnonymousClass19.a(), new Object[]{true}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1728136916));
            this.m.setText(dm.d(true));
            strBb = strC;
            str = strA;
        }
        this.g.setText(strBb);
        this.f.setText(str);
        this.n.setImportantForAccessibility(2);
        this.m.setImportantForAccessibility(2);
        this.j.setImportantForAccessibility(1);
        this.j.setContentDescription(this.n.getText());
        this.e.setImportantForAccessibility(1);
        this.e.setContentDescription(this.m.getText());
        this.i.setTypeface(dm.J());
        this.h.setTypeface(dm.K());
        this.g.setTypeface(dm.P());
        this.f.setTypeface(dm.P());
        this.n.setTypeface(dm.P());
        this.m.setTypeface(dm.P());
        if (!FaceTecSDK.a.enableOfficialIDPhoto) {
            this.i.setLineSpacing(0.0f, 1.1f);
            this.h.setLineSpacing(0.0f, 1.1f);
            this.g.setLineSpacing(0.0f, 1.1f);
            this.f.setLineSpacing(0.0f, 1.1f);
        }
        this.i.setTextColor(dm.j(getActivity()));
        this.h.setTextColor(dm.i(getActivity()));
        this.g.setTextColor(dm.i(getActivity()));
        this.f.setTextColor(dm.i(getActivity()));
        this.n.setTextColor(dm.i(getActivity()));
        this.m.setTextColor(dm.i(getActivity()));
        float fA = dm.a() * dm.b();
        float f = 20.0f * fA;
        this.i.setTextSize(2, fA * 28.0f);
        this.h.setTextSize(2, f);
        this.g.setTextSize(2, f);
        this.f.setTextSize(2, f);
        this.n.setTextSize(2, f);
        this.m.setTextSize(2, f);
        this.f166o = null;
        this.f167x = null;
        if (faceTecSessionActivity == null) {
            return;
        }
        if (faceTecSessionActivity.E != null) {
            this.f166o = faceTecSessionActivity.E;
        }
        Resources resources = getResources();
        getActivity();
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, ((Integer) dm.b(gj.AnonymousClass19.a(), 1872583944, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1872583935)).intValue());
        b();
        this.p.setImageDrawable(RoundedBitmapDrawableFactory.ColorUtilsCompanion(resources, bitmapDecodeResource));
        GradientDrawable gradientDrawable = new GradientDrawable();
        this.l = gradientDrawable;
        gradientDrawable.setCornerRadius(ay.d((int) (dm.z() * dm.b())));
        this.l.setStroke((int) ay.d(Math.max(dm.k() == 0 ? 0 : 1, (int) (dm.k() * dm.b()))), dm.r(getActivity()));
        this.l.setColor(0);
        RoundedBitmapDrawable roundedBitmapDrawableColorUtilsCompanion = RoundedBitmapDrawableFactory.ColorUtilsCompanion(resources, bitmapDecodeResource);
        roundedBitmapDrawableColorUtilsCompanion.setAlpha(0);
        this.b.setImageDrawable(roundedBitmapDrawableColorUtilsCompanion);
        this.b.setBackground(this.l);
        this.a.setImageDrawable(roundedBitmapDrawableColorUtilsCompanion);
        this.a.setBackground(this.l);
        this.c.setBackground(this.l);
        this.p.setBackground(this.l);
        this.c.setClipToOutline(true);
        this.p.setClipToOutline(true);
        this.c.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        this.p.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
        this.d.setColorFilter(dm.t(getActivity()), PorterDuff.Mode.SRC_IN);
        float fA2 = dm.a() * dm.b();
        int iD = dm.d();
        int iRound = Math.round(iD / 2.0f);
        int iRound2 = (int) Math.round(((double) faceTecSessionActivity.k) * 0.45d);
        if (this.f166o != null) {
            float height = r10.getHeight() / this.f166o.getWidth();
            if (dm.c() >= height) {
                iRound2 = Math.round((Math.round(Math.round(faceTecSessionActivity.m) - (r5 * 3.0f)) / 2.0f) * height);
            }
        }
        ((ViewGroup.MarginLayoutParams) ((LinearLayout.LayoutParams) this.i.getLayoutParams())).bottomMargin = Math.round(ay.d(5) * fA2);
        int iRound3 = Math.round(ay.d(5) * fA2);
        ((ViewGroup.MarginLayoutParams) ((LinearLayout.LayoutParams) this.m.getLayoutParams())).topMargin = iRound3;
        ((ViewGroup.MarginLayoutParams) ((LinearLayout.LayoutParams) this.n.getLayoutParams())).topMargin = iRound3;
        ((ViewGroup.MarginLayoutParams) ((LinearLayout.LayoutParams) this.r.getLayoutParams())).topMargin = Math.round(ay.d(5) * fA2);
        ((FrameLayout) view.findViewById(R.id.idealZoomImageContainer)).getLayoutParams().height = iRound2;
        ((FrameLayout) view.findViewById(R.id.yourZoomImageContainer)).getLayoutParams().height = iRound2;
        ((LinearLayout.LayoutParams) this.j.getLayoutParams()).setMarginEnd(iRound);
        ((LinearLayout.LayoutParams) this.e.getLayoutParams()).setMarginStart(iRound);
        view.setPadding(iD, iD, iD, 0);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.dd$2, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[db.values().length];
            b = iArr;
            try {
                iArr[db.LIGHTING_AND_NEUTRAL_EXPRESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[db.LIGHTING_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[db.NEUTRAL_EXPRESSION_ONLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[db.BLURRY_ONLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        d();
    }

    final void b() {
        Resources resources;
        int identifier;
        if (this.f166o != null) {
            float height = r0.getHeight() / this.f166o.getWidth();
            if (height <= 1.776f) {
                float height2 = this.f166o.getHeight() / 1.776f;
                if (this.f166o.getWidth() - height2 > 0.0f) {
                    this.f166o = Bitmap.createBitmap(this.f166o, (int) ((r1.getWidth() - height2) / 2.0f), 0, (int) height2, this.f166o.getHeight());
                }
            } else if (height > 1.776f) {
                float width = this.f166o.getWidth() * 1.776f;
                if (this.f166o.getHeight() - width > 0.0f) {
                    this.f166o = Bitmap.createBitmap(this.f166o, 0, (int) ((r1.getHeight() - width) / 2.0f), this.f166o.getWidth(), (int) width);
                }
            }
            int width2 = (int) (((double) this.f166o.getWidth()) * 0.75d);
            int height3 = (int) (((double) this.f166o.getHeight()) * 0.75d);
            Bitmap bitmap = this.f166o;
            this.f166o = Bitmap.createBitmap(bitmap, (bitmap.getWidth() - width2) / 2, (this.f166o.getHeight() - height3) / 2, width2, height3);
            this.f167x = RoundedBitmapDrawableFactory.ColorUtilsCompanion(getResources(), this.f166o);
        }
        if (c(Cdo.YOUR_ZOOM_IMAGE_OVERRIDE) && (identifier = (resources = getResources()).getIdentifier("zoom_your_zoom_image_override", "drawable", getActivity().getPackageName())) != 0) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, identifier);
            this.f166o = bitmapDecodeResource;
            this.f167x = RoundedBitmapDrawableFactory.ColorUtilsCompanion(resources, bitmapDecodeResource);
        }
        if (!bd.h) {
            this.c.setScaleX(-1.0f);
        }
        this.c.setImageDrawable(this.f167x);
    }

    final void a() {
        float f;
        float f2;
        float fA = dm.a();
        float fB = dm.b();
        int iRound = Math.round(dm.d() * dm.b());
        int measuredHeight = this.s.getMeasuredHeight();
        if (Locale.getDefault().getLanguage().equals("ar")) {
            f = 0.08f;
            f2 = 0.09f;
        } else {
            f = 0.06f;
            f2 = 0.07f;
        }
        float f3 = measuredHeight;
        int iRound2 = Math.round(f * f3);
        if (dm.c() < 1.4d && dp.d().heightPixels < 900) {
            iRound2 = Math.round(f3 * f2);
        }
        int iRound3 = (int) Math.round(((double) iRound2) * 0.85d);
        int iRound4 = (int) Math.round(((double) iRound3) * 0.85d);
        int i = ((ViewGroup.MarginLayoutParams) ((LinearLayout.LayoutParams) this.m.getLayoutParams())).topMargin;
        int height = this.p.getHeight();
        this.q.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.r.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams).height = height + iRound4 + i;
        layoutParams.weight = 0.0f;
        this.r.setLayoutParams(layoutParams);
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.i.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams2).height = iRound2;
        layoutParams2.weight = 0.0f;
        this.i.setLayoutParams(layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.h.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams3).height = iRound3;
        layoutParams3.weight = 0.0f;
        this.h.setLayoutParams(layoutParams3);
        this.g.setLayoutParams(layoutParams3);
        this.f.setLayoutParams(layoutParams3);
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.m.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams4).height = iRound4;
        this.m.setLayoutParams(layoutParams4);
        this.n.setLayoutParams(layoutParams4);
        int width = this.i.getWidth();
        if (dm.bm()) {
            int iRound5 = Math.round(ay.d(35) * fB * fA);
            int[] iArr = new int[2];
            this.u.getLocationInWindow(iArr);
            int iRound6 = (int) (((long) (iArr[1] + iRound5)) - Math.round(((double) iRound) / 2.0d));
            int[] iArr2 = new int[2];
            this.i.getLocationInWindow(iArr2);
            if (iArr2[1] < iRound6) {
                width -= iRound5 << 1;
            }
        }
        ay.d dVar = new ay.d(width, iRound2);
        ay.d dVar2 = new ay.d(this.h.getWidth(), iRound3);
        ay.d dVar3 = new ay.d(this.g.getWidth(), iRound3);
        ay.d dVar4 = new ay.d(this.f.getWidth(), iRound3);
        ay.d dVar5 = new ay.d(this.m.getWidth(), iRound4);
        ay.d dVar6 = new ay.d(this.n.getWidth(), iRound4);
        int iRound7 = Math.round(ay.c(8));
        int iRound8 = Math.round(ay.c(40));
        int iRound9 = Math.round(ay.c(5));
        int iRound10 = Math.round(ay.c(36));
        int iC = ay.c(this.i, dVar, iRound7, iRound8);
        int iC2 = ay.c(this.h, dVar2, iRound9, iRound10);
        int iC3 = ay.c(this.g, dVar3, iRound9, iRound10);
        int iC4 = ay.c(this.f, dVar4, iRound9, iRound10);
        int iC5 = ay.c(this.m, dVar5, iRound9, iRound10);
        int iC6 = ay.c(this.n, dVar6, iRound9, iRound10);
        int iRound11 = (int) Math.round(((double) iC) * 0.85d);
        if (iC2 >= iRound11) {
            iC2 = iRound11;
        }
        if (FaceTecSDK.a.enableOfficialIDPhoto) {
            iC4 = iC2;
        } else {
            if (this.g.getText().toString().isEmpty() || iC3 >= iC2) {
                iC3 = iC2;
            }
            if (this.f.getText().toString().isEmpty() || iC4 >= iC3) {
                iC4 = iC3;
            }
        }
        int iRound12 = (int) Math.round(((double) iC4) * 0.85d);
        if (iC5 >= iRound12) {
            iC5 = iRound12;
        }
        if (iC6 >= iC5) {
            iC6 = iC5;
        }
        this.i.setTextSize(0, iC);
        float f4 = iC4;
        this.h.setTextSize(0, f4);
        this.g.setTextSize(0, f4);
        this.f.setTextSize(0, f4);
        float f5 = iC6;
        this.m.setTextSize(0, f5);
        this.n.setTextSize(0, f5);
        this.i.getLayoutParams().height = -2;
        this.h.getLayoutParams().height = -2;
        this.g.getLayoutParams().height = -2;
        this.f.getLayoutParams().height = -2;
        this.m.getLayoutParams().height = -2;
        this.n.getLayoutParams().height = -2;
        this.r.getLayoutParams().height = -2;
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        a(new Runnable() { // from class: com.facetec.sdk.dd$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f();
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void f() {
        a();
        this.i.getViewTreeObserver().addOnGlobalLayoutListener(this.y);
    }

    final void d() {
        TextView textView = this.i;
        if (textView != null) {
            textView.getViewTreeObserver().removeOnGlobalLayoutListener(this.y);
        }
    }

    private static boolean c(Cdo cdo) {
        for (int i = 0; i < du.e.length(); i++) {
            try {
                JSONObject jSONObject = du.e.getJSONObject(i);
                String string = jSONObject.getString("overrideKey");
                Cdo cdo2 = (Cdo) jSONObject.get("type");
                if (FaceTecSDK.a.p.get(string) != null && FaceTecSDK.a.p.get(string).equals(jSONObject.getString("overrideValue")) && cdo2 == cdo) {
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    final void d(final Runnable runnable) {
        if (eb.d()) {
            this.h.setAlpha(1.0f);
            this.i.setAlpha(1.0f);
            this.j.setAlpha(1.0f);
            this.e.setAlpha(1.0f);
            this.f.setAlpha(1.0f);
            this.g.setAlpha(1.0f);
            new au.b(runnable).run();
            return;
        }
        this.h.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
        final int i = 500;
        final int i2 = 300;
        this.i.animate().alpha(1.0f).setDuration(500L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.dd$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(i, i2, runnable);
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(final int i, final int i2, final Runnable runnable) {
        this.j.animate().alpha(1.0f).setDuration(i).setStartDelay(i2).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.dd$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(i, i2, runnable);
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(final int i, final int i2, final Runnable runnable) {
        this.e.animate().alpha(1.0f).setDuration(i).setStartDelay(i2).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.dd$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(i, i2, runnable);
            }
        })).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i, int i2, Runnable runnable) {
        long j = i;
        long j2 = i2;
        this.f.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).setListener(null).start();
        this.g.animate().alpha(1.0f).setDuration(j).setStartDelay(j2).setListener(null).withEndAction(new au.b(runnable));
    }

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }
}
