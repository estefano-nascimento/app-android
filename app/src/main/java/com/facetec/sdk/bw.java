package com.facetec.sdk;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.hardware.Camera;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Property;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.ExpandableListView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.callback.Callback;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.au;
import com.facetec.sdk.bv;
import com.facetec.sdk.cn;
import com.facetec.sdk.dh;
import com.facetec.sdk.gj;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.android.gms.wallet.WalletConstants;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes4.dex */
public final class bw extends au {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final int ad = 0;
    private static int ae;
    private static int af;
    private static long ag;
    private static final byte[] ah = null;
    private LinearLayout A;
    private ImageView B;
    private RelativeLayout C;
    private RelativeLayout D;
    private RelativeLayout E;
    private LinearLayout F;
    private ImageView G;
    private RelativeLayout H;
    private RelativeLayout I;
    private RelativeLayout J;
    private LinearLayout K;
    private ImageView L;
    private RelativeLayout M;
    private RelativeLayout N;
    private RelativeLayout R;
    private Timer T;
    private FrameLayout U;
    private aj V;
    private Handler W;
    private boolean Y;
    e a;
    private boolean ab;
    private dh ac;
    e b;
    ImageView c;
    TextView d;
    RelativeLayout e;
    cb f;
    e g;
    View h;
    e i;
    bl l;
    private bv p;
    private RelativeLayout q;
    private RelativeLayout r;
    private bi s;
    private RelativeLayout t;
    private ImageView u;
    private TextView v;
    private TextView w;

    /* JADX INFO: renamed from: x */
    private TextView f147x;
    private RelativeLayout y;
    private LinearLayout z;
    c j = c.FRONT;
    private boolean P = false;
    boolean m = false;
    private boolean S = false;
    private boolean O = false;

    /* JADX INFO: renamed from: o */
    boolean f146o = false;
    boolean k = false;
    private boolean Q = false;
    private boolean X = false;
    private TimerTask aa = new dg(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda11
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.M();
        }
    });
    private ViewTreeObserver.OnGlobalLayoutListener Z = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.facetec.sdk.bw.5
        AnonymousClass5() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (bw.this.m) {
                return;
            }
            bw.this.m = true;
            bw.this.f();
            float fA = dm.a();
            float fB = dm.b();
            int iD = (int) (ay.d(35) * fA * fB);
            int iD2 = (int) (ay.d(50) * fA * fB);
            int iD3 = dm.d();
            float f = iD3;
            float f2 = f / 2.0f;
            int iRound = Math.round(f2);
            int iRound2 = Math.round(f2);
            int i = (int) (20.0f * fA * fB);
            int iIntValue = ((Integer) dm.b(gj.AnonymousClass19.a(), 2144492993, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -2144492975)).intValue();
            int i2 = (int) (fA * 16.0f * fB);
            int iRound3 = Math.round(f2);
            bw.this.g();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bw.this.K.getLayoutParams();
            layoutParams.setMargins(iD3, 0, iD3, iD3);
            bw.this.K.setLayoutParams(layoutParams);
            bw.this.K.requestLayout();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bw.this.M.getLayoutParams();
            layoutParams2.setMargins(iD3, 0, iD3, iD3);
            ((ViewGroup.LayoutParams) layoutParams2).height = iD2;
            bw.this.M.setLayoutParams(layoutParams2);
            bw.this.M.requestLayout();
            bw.this.g.setLayoutParams(new LinearLayout.LayoutParams(-1, iD2));
            bw.this.g.requestLayout();
            new LinearLayout.LayoutParams(-1, iD2).setMargins(0, 0, 0, iD3);
            float fB2 = (dp.b().width * dm.b()) - (iD3 << 1);
            int i3 = (int) fB2;
            bw.this.K.getLayoutParams().width = i3;
            bw.this.K.requestLayout();
            bw.this.a.getLayoutParams().width = i3;
            bw.this.a.requestLayout();
            float fMin = Math.min(Math.max(iD2, fB2 / 2.0f), (fB2 - f) / 2.0f);
            bw.this.h.getLayoutParams().width = (int) ((bw.this.e.getWidth() - (fMin * 2.0f)) / 3.0f);
            int i4 = (int) fMin;
            bw.this.i.getLayoutParams().width = i4;
            bw.this.b.getLayoutParams().width = i4;
            ((LinearLayout.LayoutParams) bw.this.i.getLayoutParams()).weight = 0.0f;
            ((LinearLayout.LayoutParams) bw.this.b.getLayoutParams()).weight = 0.0f;
            bw.this.i.requestLayout();
            bw.this.b.requestLayout();
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) bw.this.c.getLayoutParams();
            layoutParams3.setMargins(iRound, iRound, 0, iRound);
            layoutParams3.setMarginStart(iRound);
            layoutParams3.setMarginEnd(iRound);
            bw.this.c.setLayoutParams(layoutParams3);
            bw.this.c.setPadding(iRound, iRound, iRound, iRound);
            bw.this.c.getLayoutParams().height = iD;
            bw.this.c.getLayoutParams().width = iD;
            bw.this.c.requestLayout();
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) bw.this.G.getLayoutParams();
            ((ViewGroup.LayoutParams) layoutParams4).width = -2;
            ((ViewGroup.LayoutParams) layoutParams4).height = -2;
            layoutParams4.setMargins(0, iRound, iRound, iRound);
            layoutParams4.setMarginStart(iRound);
            layoutParams4.setMarginEnd(iRound);
            bw.this.G.setLayoutParams(layoutParams4);
            bw.this.G.setPadding(iRound2, iRound2, iRound2, iRound2);
            bw.this.G.getLayoutParams().height = iD;
            bw.this.G.getLayoutParams().width = iD;
            bw.this.G.requestLayout();
            if (FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT) {
                ((RelativeLayout.LayoutParams) bw.this.G.getLayoutParams()).addRule(20);
            } else {
                ((RelativeLayout.LayoutParams) bw.this.G.getLayoutParams()).addRule(21);
            }
            float f3 = i;
            bw.this.g.setTextSize(2, f3);
            bw.this.i.setTextSize(2, f3);
            bw.this.b.setTextSize(2, f3);
            bw.this.a.setTextSize(2, f3);
            bw.this.v.setTextSize(2, iIntValue);
            bw.this.w.setTextSize(2, f3);
            bw.this.f147x.setTextSize(2, f3);
            bw.this.w.setPadding(iRound3, iRound3, iRound3, iRound3);
            bw.this.f147x.setPadding(iRound3, iRound3, iRound3, iRound3);
            bw.this.d.setTextSize(2, i2);
            int iD4 = dm.d();
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) bw.this.v.getLayoutParams();
            layoutParams5.setMarginStart(iD4);
            layoutParams5.setMarginEnd(iD4);
            bw.this.v.setLayoutParams(layoutParams5);
            bw.this.v.requestLayout();
        }
    };
    final cn.c n = new cn.c() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda22
        @Override // com.facetec.sdk.cn.c
        public final void onIDScanProgress(co coVar, cp cpVar) throws Throwable {
            this.f$0.b(coVar, cpVar);
        }
    };

    enum c {
        FRONT,
        BACK
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r5, int r6, short r7) {
        /*
            int r5 = r5 * 2
            int r6 = 120 - r6
            byte[] r0 = com.facetec.sdk.bw.$$a
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r1 = 1 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            int r5 = 0 - r5
            if (r0 != 0) goto L17
            r4 = r6
            r3 = r2
            r6 = r5
            goto L29
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            int r7 = r7 + 1
            r1[r3] = r4
            if (r3 != r5) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L25:
            int r3 = r3 + 1
            r4 = r0[r7]
        L29:
            int r4 = -r4
            int r6 = r6 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bw.$$c(short, int, short):java.lang.String");
    }

    static void init$0() {
        $$a = new byte[]{6, -112, -90, 92};
        $$b = ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS;
    }

    /* JADX INFO: renamed from: instrumented$0$onViewCreated$-Landroid-view-View-Landroid-os-Bundle--V */
    public static /* synthetic */ void m819xf64d23e6(bw bwVar, View view) {
        Callback.onClick_enter(view);
        try {
            bwVar.b(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: renamed from: instrumented$4$n$--V */
    public static /* synthetic */ void m820instrumented$4$n$V(bw bwVar, View view) {
        Callback.onClick_enter(view);
        try {
            bwVar.d(view);
        } finally {
            Callback.onClick_exit();
        }
    }

    static void l() {
        ah = new byte[]{Ascii.CR, -62, 52, 97, -4, 5, -1, -5, 6, -8, 8, -1, -6, 7, -8, 8, -1, -7, 8, -1, -8, 9, -1, -9, 10, -10, 10, -1, -10, Ascii.VT, -12, Ascii.FF, -1, -10, Ascii.VT, -1, -11, Ascii.FF, -1, -12, Ascii.CR, -5, 1, 4, -1, -4, 1, 4, -5, -2, 7, -5, -3, 8, -1, -4, 0, 5, -1, -4, -1, 6, -1, -4, -2, 7, -1, -4, -3, 8, -5, 1, 4, -5, 1, 4, -1, -4, -4, 9, -5, -4, 9, -1, -4, 0, 5, -5, -5, 10, -1, -4, -5, 10, -5, -6, Ascii.VT, -1, -4, -6, Ascii.VT, -1, -4, -7, Ascii.FF, -1, -4, -8, Ascii.CR, -5, -7, Ascii.FF, -5, -8, Ascii.CR, -6, 1, 5, -1, -5, 2, 4, -6, 0, 6, -5, -8, Ascii.CR, -1, -5, 1, 5, -6, -1, 7, -1, -5, 0, 6, -1, -5, -1, 7, -6, -2, 8, -12, Ascii.FF, -1, -5, -2, 8, -6, -3, 9, -6, -4, 10, -12, Ascii.FF, -1, -5, -3, 9, -1, -5, -4, 10, -6, -5, Ascii.VT, -6, -6, Ascii.FF, -6, -7, Ascii.CR, -1, -5, -5, Ascii.VT, -6, -3, 9, -6, -7, Ascii.CR, -1, -5, -6, Ascii.FF, -1, -5, -7, Ascii.CR, -1, -6, 3, 4, -7, 2, 5, -7, 2, 5, -7, 1, 6, -1, -5, -3, 9, -1, -6, 2, 5, -7, -1, 8, -1, -6, 1, 6, -7, -2, 9, -1, -6, 1, 9, -21, Ascii.NAK, 51, -62, Ascii.VT, -13, 7, 57, -37, -33, 2, 9, -5, 7, 3, 4, 3, -11, 9, -21, Ascii.NAK, 51, -62, Ascii.VT, -13, 7, 57, -27, -37, -6, Ascii.SI, -2, 2, -13, Ascii.NAK, -11, -9, 16, Ascii.SYN, -23, -5, -6, Ascii.RS, -11, -11, -9, 16, 9, -21, Ascii.NAK, 51, -62, Ascii.VT, -13, 7, 57, -38, -20, -10, 3, -8, Ascii.SYN, -1, -10, 7, 2, -15, 49, -30, -20, 2, Ascii.SO, -13, 10, -14, 3, 6, 5, 54, -73, Ascii.SO, 5, -3, 2, -15, 70, -23, -51, 8, Ascii.SI, -13, 10, 3, -1, -10, 7, Ascii.EM, -29, -10, -1, Ascii.RS, -19, 4, -18, 2, -15, 36, ByteSourceJsonBootstrapper.UTF8_BOM_1, -2, -8, 6, 1, Ascii.DC4, -31, -4, 10, -11, Ascii.VT, -6, 1, 40, -41, -3, 43, -43, 3, -6, 5, -13, 10, -14, 3, 6, 5, 54, -72, Ascii.CR, 4, -18, 73, -40, -19, 4, -18, 2, -15, 48, -33, -1, 5, -20, 9, -8, 33, -22, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.NAK, 9, -21, Ascii.NAK, 51, -62, Ascii.VT, -13, 7, 57, PSSSigner.TRAILER_IMPLICIT, Ascii.CR, -1, -6, 7, 2, ByteSourceJsonBootstrapper.UTF8_BOM_1, 70, -31, -24, -15, Ascii.FF, -7, Ascii.VT, -5, -8, 7, 4, 6, 9, -21, Ascii.NAK, 51, -62, Ascii.VT, -13, 7, 57, -33, -19, -8, 5, 2, ByteSourceJsonBootstrapper.UTF8_BOM_1, Ascii.SI, -30, 9, -21, Ascii.NAK, 51, -62, Ascii.VT, -13, 7, 57, -33, -19, -8, 5, 2, ByteSourceJsonBootstrapper.UTF8_BOM_1, 57, 9, -21, Ascii.NAK, 51, -62, Ascii.VT, -13, 7, 57, -30, -35, 1, 7, -3, 1, 7, 17, -11, -11, -9, 16};
        ad = 192;
    }

    final void b(boolean z) {
        this.Y = z;
    }

    final ai d() {
        return this.V;
    }

    final void e(boolean z) {
        this.X = z;
    }

    private static void aj(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        hv hvVar = new hv();
        hvVar.d = i;
        int length = charArray.length;
        long[] jArr = new long[length];
        hvVar.c = 0;
        while (hvVar.c < charArray.length) {
            int i2 = hvVar.c;
            try {
                Object[] objArr2 = {Integer.valueOf(charArray[hvVar.c]), hvVar, hvVar};
                Object objD = al.d(-1009843105);
                if (objD == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objD = al.c((char) (33463 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 480 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 23 - ExpandableListView.getPackedPositionChild(0L), 1679851175, false, $$c(b, b2, b2), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i2] = ((Long) ((Method) objD).invoke(null, objArr2)).longValue() ^ (ag ^ 2966223176042272838L);
                Object[] objArr3 = {hvVar, hvVar};
                Object objD2 = al.d(95517984);
                if (objD2 == null) {
                    byte b3 = (byte) 0;
                    byte b4 = (byte) (b3 + 1);
                    objD2 = al.c((char) (Process.myPid() >> 22), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 590, 24 - (ViewConfiguration.getWindowTouchSlop() >> 8), -1570895912, false, $$c(b3, b4, (byte) (b4 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[length];
        hvVar.c = 0;
        while (hvVar.c < charArray.length) {
            cArr[hvVar.c] = (char) jArr[hvVar.c];
            Object[] objArr4 = {hvVar, hvVar};
            Object objD3 = al.d(95517984);
            if (objD3 == null) {
                byte b5 = (byte) 0;
                byte b6 = (byte) (b5 + 1);
                objD3 = al.c((char) KeyEvent.normalizeMetaState(0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 591, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 24, -1570895912, false, $$c(b5, b6, (byte) (b6 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objD3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.bw$4 */
    final class AnonymousClass4 implements Camera.PictureCallback {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static long a;
        private static int b;
        private static int f;
        private static char g;
        private static int h;
        private static final byte[] i = null;
        private static final int j = 0;
        private /* synthetic */ long c;
        private /* synthetic */ boolean d;

        /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002e). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(byte r6, short r7, int r8) {
            /*
                int r8 = r8 * 3
                int r8 = 3 - r8
                int r6 = 116 - r6
                byte[] r0 = com.facetec.sdk.bw.AnonymousClass4.$$a
                int r7 = r7 * 3
                int r7 = 1 - r7
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r8
                r4 = r2
                goto L2e
            L14:
                r3 = r2
            L15:
                r5 = r8
                r8 = r6
                r6 = r5
                byte r4 = (byte) r8
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r7) goto L25
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L25:
                int r6 = r6 + 1
                r4 = r0[r6]
                r5 = r8
                r8 = r6
                r6 = r4
                r4 = r3
                r3 = r5
            L2e:
                int r6 = -r6
                int r6 = r6 + r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bw.AnonymousClass4.$$c(byte, short, int):java.lang.String");
        }

        static void init$0() {
            $$a = new byte[]{115, -94, Ascii.DC4, -88};
            $$b = TsExtractor.TS_STREAM_TYPE_SPLICE_INFO;
        }

        private static void l(String str, char c, String str2, String str3, int i2, Object[] objArr) throws Throwable {
            char c2;
            char[] charArray = str3 != null ? str3.toCharArray() : str3;
            char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
            char[] charArray3 = str != null ? str.toCharArray() : str;
            hs hsVar = new hs();
            int length = charArray.length;
            char[] cArr = new char[length];
            int length2 = charArray3.length;
            char[] cArr2 = new char[length2];
            int i3 = 0;
            System.arraycopy(charArray, 0, cArr, 0, length);
            System.arraycopy(charArray3, 0, cArr2, 0, length2);
            cArr[0] = (char) (cArr[0] ^ c);
            cArr2[2] = (char) (cArr2[2] + ((char) i2));
            int length3 = charArray2.length;
            char[] cArr3 = new char[length3];
            hsVar.d = 0;
            while (hsVar.d < length3) {
                try {
                    Object[] objArr2 = new Object[1];
                    objArr2[i3] = hsVar;
                    Object objD = al.d(-1265265027);
                    if (objD == null) {
                        char c3 = (char) (ExpandableListView.getPackedPositionForGroup(i3) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i3) == 0L ? 0 : -1));
                        char mirror = AndroidCharacter.getMirror('0');
                        int iNormalizeMetaState = KeyEvent.normalizeMetaState(i3);
                        byte b2 = (byte) 5;
                        byte b3 = (byte) (b2 - 5);
                        String str$$c = $$c(b2, b3, b3);
                        Class[] clsArr = new Class[1];
                        clsArr[i3] = Object.class;
                        objD = al.c(c3, mirror + 940, 24 - iNormalizeMetaState, 326823045, false, str$$c, clsArr);
                    }
                    int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                    Object[] objArr3 = new Object[1];
                    objArr3[i3] = hsVar;
                    Object objD2 = al.d(1957241543);
                    if (objD2 == null) {
                        char cResolveSize = (char) View.resolveSize(i3, i3);
                        int absoluteGravity = Gravity.getAbsoluteGravity(i3, i3);
                        int offsetBefore = TextUtils.getOffsetBefore("", i3);
                        byte b4 = (byte) i3;
                        String str$$c2 = $$c((byte) 8, b4, b4);
                        Class[] clsArr2 = new Class[1];
                        clsArr2[i3] = Object.class;
                        objD2 = al.c(cResolveSize, absoluteGravity + 1505, 24 - offsetBefore, -750364609, false, str$$c2, clsArr2);
                    }
                    int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                    char c4 = cArr[hsVar.d % 4];
                    Object[] objArr4 = new Object[3];
                    objArr4[2] = Integer.valueOf(cArr2[iIntValue]);
                    objArr4[1] = Integer.valueOf(c4 * 32718);
                    objArr4[i3] = hsVar;
                    Object objD3 = al.d(-1182647832);
                    if (objD3 == null) {
                        char cMyPid = (char) ((Process.myPid() >> 22) + 26699);
                        double dConvertQuartSecToDecDegrees = CdmaCellLocation.convertQuartSecToDecDegrees(i3);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, i3);
                        byte b5 = (byte) ($$b & 11);
                        byte b6 = (byte) (b5 - 2);
                        objD3 = al.c(cMyPid, (dConvertQuartSecToDecDegrees > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (dConvertQuartSecToDecDegrees == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 639, 23 - iMakeMeasureSpec, 510477072, false, $$c(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                    }
                    ((Method) objD3).invoke(null, objArr4);
                    Object[] objArr5 = {Integer.valueOf(cArr[iIntValue2] * 32718), Integer.valueOf(cArr2[iIntValue])};
                    Object objD4 = al.d(1279455729);
                    if (objD4 == null) {
                        byte b7 = (byte) 0;
                        c2 = 2;
                        objD4 = al.c((char) (KeyEvent.normalizeMetaState(0) + WalletConstants.ERROR_CODE_BUYER_ACCOUNT_ERROR), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 2198, 24 - (ViewConfiguration.getTapTimeout() >> 16), -340948215, false, $$c(b7, b7, b7), new Class[]{Integer.TYPE, Integer.TYPE});
                    } else {
                        c2 = 2;
                    }
                    cArr2[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                    cArr[iIntValue2] = hsVar.b;
                    cArr3[hsVar.d] = (char) (((((long) (cArr[iIntValue2] ^ charArray2[hsVar.d])) ^ (a ^ 9010024738234916139L)) ^ ((long) ((int) (((long) b) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) g) ^ 9010024738234916139L))));
                    hsVar.d++;
                    i3 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            objArr[0] = new String(cArr3);
        }

        AnonymousClass4(long j2, boolean z) {
            this.c = j2;
            this.d = z;
        }

        public /* synthetic */ void d(boolean z) {
            bw.this.g(z);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0019  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0021 -> B:23:0x0027). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void k(int r5, short r6, short r7, java.lang.Object[] r8) {
            /*
                int r6 = 676 - r6
                int r7 = r7 + 44
                byte[] r0 = com.facetec.sdk.bw.AnonymousClass4.i
                int r1 = 376 - r5
                byte[] r1 = new byte[r1]
                int r5 = 375 - r5
                r2 = 0
                if (r0 != 0) goto L13
                r4 = r7
                r3 = r2
                r7 = r5
                goto L27
            L13:
                r3 = r2
            L14:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r5) goto L21
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L21:
                int r6 = r6 + 1
                r4 = r0[r6]
                int r3 = r3 + 1
            L27:
                int r7 = r7 + r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bw.AnonymousClass4.k(int, short, short, java.lang.Object[]):void");
        }

        static void b() {
            byte[] bArr = new byte[684];
            System.arraycopy("\u0005k3j\u0004û\u0006ú\u0001\u0005ú\u0001\u0006ù\u0001\u0005ú\u0001\u0007ø\u000bõ\u0001\b÷\u0001\tö\fô\u0001\nõ\u0001\u000bô\ró\u0001\fó\ró\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0005\u0000û\u0005\u0001ú\u0001\u0004\u0002ù\u0005\u0001ú\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0005\u0003ø\u0001\u0004\u0004÷\u0005\u0004÷\u0005\u0005ö\u0005\u0006õ\u0001\u0004\u0005ö\u0001\u0004\u0006õ\u0005\u0007ô\u0001\u0004\u0007ô\u0005\u0005ö\u0001\u0004\bó\u0001\u0005þü\u0001\u0004\u0003ø\u0001\u0005ÿû\u000bõ\u000bõ\u0001\u0005\u0000ú\u0005\bó\u0001\u0005\u0001ù\u0001\u0005\u0002ø\u0001\u0005\u0003÷\u0001\u0005\u0004ö\u0006þü\u0005\u0005ö\u0001\u0004\bó\u0006ÿû\u0001\u0005\u0005õ\u0006\u0000ú\u0001\u0005\u0006ô\u0001\u0005\u0007ó\u0001\u0006ýü\u0006\u0002ø\u0001\u0006þû\u0006\u0003÷\u0006\u0002ø\u0001\u0006ÿú\u0001\u0006\u0000ù\u0001\u0006\u0001ø\u0006\u0005õ\u0001\u0006\u0002÷\u0006ÿû\u0001\u0006\u0003ö\u0006\u0002ø\u0001\u0006ÿú\u0006\u0006ô\u0001\u0006\u0004õ\u0001\u0006\u0005ô\u0001\u0006\u0006ó\u0001\u0007üü\u0006\u0007ó\u0007ýü\u0005\u0001ú\u0001\u0007ýû\u0007þû\u0001\u0007þú\u0006\u0007ó\u0007ýü\u0005\u0001ú\u0001\u0007ÿù\u0001\u0007\u0000ø\u0007ÿú\u0007\u0000ù\u0001\u0007\u0001÷\u0007ýü\u0001\u0007\u0002ö\u0001\u0007\u0003õ\u0001\u0007\u0004ô\u0001\u0004\u0002ù\u0007þû\u0007\u0002÷\u0001\u0007þú\u0001\u0007\u0005ó\u0007\u0003ö\u0007\u0004õ\u0007\u0005ô\u0001\bûü\u0007ýü\u0001\büû\u0001\býú\u0001\bþù\u0001\bþù\u0001\bÿø\býû\u0001\b\u0000÷\bþú\u0001\b\u0000÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùýüý\u000b÷\u0015ëÍ>õ\rùÇ\u001b%\u0006ñ\u0002þ\rë\u000b\tðê\u0017\u0005\u0006â\u000b\u000b\tð÷\u0015ëÍ>õ\rùÇ&\u0014\ný\bê\u0001\nùþ\u000fÏ\u001e\u0014þò\rö\u000eýúûÊHóü\u0012·(\u0013ü\u0012Ì,ÿø\u0003þ\u000eýï\u0013õ\u0006ÿþ\u000f×\u001a\u0014Ù\u0013\u000bõü\u0013Ð!\u0007õ\u0018\rö\u000eýúûÊ9\u000bï\u000fø\u0001ú\u0010»\u001b$ô\u0006þá)\u0003ûô\u0013þ\u000fÎ'\u000bÿÝ\u0015\rÞ\u0019\u000fí\u0007\rö\u000eýúûÊ9\u000bï\u000fø\u0001ú\u0010»6\u000eï\u0016ê\u0001\nùÉ\u0016.ï\u0016ê\u0001\nùó\u000eüý\nïê!ñ\u0002\u0006\u000b\u0005þ\u000fà\u001b\u0006î\u0005ë\u0019\u0003\u0001÷\u0015ëÍ>õ\rùÇDó\u0001\u0006ùþ\u0011º\u001f\u0018\u000fô\u0007õ\u0005\bùüú÷\u0015ëÍ>õ\rùÇ!\u0013\bûþ\u0011ñ\u001e÷\u0015ëÍ>õ\rùÇ!\u0013\bûþ\u0011Ç÷\u0015ëÍ>õ\rùÇ\u001e#ÿù\u0003ÿùï\u000b\u000b\tðûä!þ÷\u0005ù".getBytes("ISO-8859-1"), 0, bArr, 0, 684);
            i = bArr;
            j = 102;
        }

        static {
            init$0();
            b();
            h = 0;
            f = 1;
            a = 9010024738234916139L;
            b = 603544875;
            g = (char) 44739;
        }

        /* JADX WARN: Removed duplicated region for block: B:565:0x0675 A[Catch: all -> 0x06d4, TryCatch #15 {all -> 0x06d4, blocks: (B:542:0x063a, B:563:0x066f, B:565:0x0675, B:566:0x0676, B:570:0x0684, B:571:0x06b3), top: B:661:0x063a }] */
        /* JADX WARN: Removed duplicated region for block: B:566:0x0676 A[Catch: all -> 0x06d4, TryCatch #15 {all -> 0x06d4, blocks: (B:542:0x063a, B:563:0x066f, B:565:0x0675, B:566:0x0676, B:570:0x0684, B:571:0x06b3), top: B:661:0x063a }] */
        /* JADX WARN: Removed duplicated region for block: B:616:0x0837  */
        /* JADX WARN: Removed duplicated region for block: B:620:0x083f  */
        /* JADX WARN: Removed duplicated region for block: B:622:0x0843  */
        /* JADX WARN: Removed duplicated region for block: B:733:0x0853 A[SYNTHETIC] */
        @Override // android.hardware.Camera.PictureCallback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onPictureTaken(byte[] r27, android.hardware.Camera r28) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 2256
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bw.AnonymousClass4.onPictureTaken(byte[], android.hardware.Camera):void");
        }
    }

    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void M() {
        aj ajVar = this.V;
        if (ajVar != null) {
            ajVar.d(false, (ViewGroup) this.E);
        }
    }

    static bw a(boolean z, boolean z2) {
        bw bwVar = new bw();
        Bundle bundle = new Bundle();
        bundle.putBoolean("overzoomedDocument", z);
        bundle.putBoolean("isStandaloneIDScan", z2);
        bwVar.setArguments(bundle);
        return bwVar;
    }

    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        this.l = (bl) activity;
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        j();
        r();
        f();
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.facetec_idscan_fragment, viewGroup, false);
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int i;
        int i2;
        int i3;
        int iRound;
        boolean z;
        int iRound2;
        super.onViewCreated(view, bundle);
        this.W = new Handler();
        this.t = (RelativeLayout) view.findViewById(R.id.idTypeLayout);
        this.r = (RelativeLayout) view.findViewById(R.id.cameraLayout);
        this.p = (bv) view.findViewById(R.id.idCaptureFrameView);
        this.f147x = (TextView) view.findViewById(R.id.reviewInstructionsText);
        this.w = (TextView) view.findViewById(R.id.captureInstructionsText);
        this.d = (TextView) view.findViewById(R.id.tapToFocusMessageText);
        this.u = (ImageView) view.findViewById(R.id.reviewImageView);
        this.a = (e) view.findViewById(R.id.takePictureButton);
        this.b = (e) view.findViewById(R.id.retakePictureButton);
        this.i = (e) view.findViewById(R.id.acceptPictureButton);
        this.D = (RelativeLayout) view.findViewById(R.id.shutterEffectContainer);
        this.A = (LinearLayout) view.findViewById(R.id.reviewButtonsContainer);
        this.G = (ImageView) view.findViewById(R.id.flashButton);
        this.e = (RelativeLayout) view.findViewById(R.id.parentLayout);
        this.E = (RelativeLayout) view.findViewById(R.id.cameraContainer);
        this.q = (RelativeLayout) view.findViewById(R.id.parentInterfaceLayout);
        this.c = (ImageView) view.findViewById(R.id.cancelButton);
        this.g = (e) view.findViewById(R.id.continueButton);
        this.v = (TextView) view.findViewById(R.id.selectionHeader);
        this.K = (LinearLayout) view.findViewById(R.id.selectionButtonLayout);
        this.M = (RelativeLayout) view.findViewById(R.id.interfaceButtonLayout);
        this.N = (RelativeLayout) view.findViewById(R.id.idTypeLayoutBackground);
        this.J = (RelativeLayout) view.findViewById(R.id.idTypeLayoutContent);
        this.y = (RelativeLayout) view.findViewById(R.id.cameraTransitionView);
        this.z = (LinearLayout) view.findViewById(R.id.selectionDocumentImageLayout);
        this.B = (ImageView) view.findViewById(R.id.selectionDocumentImage);
        this.C = (RelativeLayout) view.findViewById(R.id.instructionsContainer);
        this.F = (LinearLayout) view.findViewById(R.id.selectionMainLayout);
        this.s = (bi) view.findViewById(R.id.focusAnimationView);
        this.h = view.findViewById(R.id.reviewButtonSeparator);
        this.H = (RelativeLayout) view.findViewById(R.id.focusMessageContainer);
        this.I = (RelativeLayout) view.findViewById(R.id.croppedFrame);
        this.U = (FrameLayout) view.findViewById(R.id.securingCameraFragmentContainer);
        this.L = (ImageView) view.findViewById(R.id.mainBrandingImageView);
        this.R = (RelativeLayout) view.findViewById(R.id.mainTransitionView);
        if (FaceTecSDK.a.i.selectionScreenDocumentImage != 0) {
            i = FaceTecSDK.a.i.selectionScreenDocumentImage;
        } else {
            i = R.drawable.facetec_document;
        }
        if (FaceTecSDK.a.i.activeTorchButtonImage != 0) {
            i2 = FaceTecSDK.a.i.activeTorchButtonImage;
        } else {
            i2 = R.drawable.facetec_active_torch;
        }
        if (FaceTecSDK.a.i.inactiveTorchButtonImage != 0) {
            i3 = FaceTecSDK.a.i.inactiveTorchButtonImage;
        } else {
            i3 = R.drawable.facetec_inactive_torch;
        }
        FaceTecSDK.a.i.selectionScreenDocumentImage = i;
        FaceTecSDK.a.i.activeTorchButtonImage = i2;
        FaceTecSDK.a.i.inactiveTorchButtonImage = i3;
        boolean z2 = getArguments().getBoolean("overzoomedDocument");
        this.Q = getArguments().getBoolean("isStandaloneIDScan");
        dm.i(this.e);
        dm.i(this.R);
        this.v.setTypeface(FaceTecSDK.a.i.headerFont);
        this.f147x.setTypeface(FaceTecSDK.a.i.subtextFont);
        this.w.setTypeface(FaceTecSDK.a.i.subtextFont);
        this.d.setTypeface(FaceTecSDK.a.i.captureScreenFocusMessageFont);
        this.v.setLineSpacing(0.0f, 1.1f);
        dl.d(this.v, R.string.FaceTec_idscan_type_selection_header);
        dl.d(this.g, R.string.FaceTec_action_continue);
        float fA = dm.a() * dm.b();
        this.L.getLayoutParams().height = Math.round(ay.d(18) * fA);
        ((ViewGroup.MarginLayoutParams) ((RelativeLayout.LayoutParams) this.L.getLayoutParams())).topMargin = dm.d();
        Drawable drawable = ContextCompat.getDrawable(this.l, dm.b(getActivity()));
        Drawable drawable2 = ContextCompat.getDrawable(this.l, dm.a(getActivity()));
        if (this.Q) {
            int iArgb = Color.argb(255, 187, 187, 187);
            this.L.setImageDrawable(drawable);
            this.L.setVisibility(0);
            if (!FaceTecSDK.a.b) {
                bl blVar = this.l;
                if (dm.d(blVar, new ArrayList(Arrays.asList(Integer.valueOf(dm.d(blVar)), Integer.valueOf(iArgb))))) {
                    this.L.setColorFilter(Color.argb(255, 68, 68, 68), PorterDuff.Mode.SRC_IN);
                    at.a(String.format(Locale.getDefault(), "FaceTec SDK Customization Alert: Your ID Scan Capture Screen background color has been detected as too similar to ID Scan watermark image tint. The ID Scan watermark image tint color will be adjusted for visibility.", new Object[0]));
                } else {
                    this.L.setColorFilter(iArgb, PorterDuff.Mode.SRC_IN);
                }
            }
        } else if (FaceTecSDK.a.i.showFaceMatchToIDBrandingImage) {
            this.L.setImageDrawable(drawable2);
            this.L.setVisibility(0);
        } else {
            this.L.setVisibility(8);
        }
        int iAK = dm.aK();
        if (FaceTecSDK.a.i.showSelectionScreenDocumentImage && iAK != 0) {
            iRound = Math.round(ay.d(78) * fA);
            iRound2 = Math.round(dm.d());
            this.B.setImageDrawable(ContextCompat.getDrawable(this.l, iAK));
            this.B.setVisibility(0);
            z = true;
        } else {
            this.B.setVisibility(8);
            iRound = 0;
            z = false;
            iRound2 = 0;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.z.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams).height = iRound;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = z ? iRound2 : 0;
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = iRound2;
        this.z.setLayoutParams(layoutParams);
        Drawable drawable3 = ContextCompat.getDrawable(this.l, R.drawable.facetec_idscan_capture_instructions_background);
        dp.e(this.l, this.w, drawable3, dm.aE());
        dp.c(this.l, this.w, drawable3, dp.e(this.l, dm.aJ()), (int) (ay.d(dm.w()) * dm.b()), (int) (ay.d(dm.H()) * dm.b()));
        this.w.setBackground(drawable3);
        Drawable drawable4 = ContextCompat.getDrawable(this.l, R.drawable.facetec_idscan_review_instructions_background);
        dp.e(this.l, this.f147x, drawable4, ((Integer) dm.b(gj.AnonymousClass19.a(), -1950723692, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1950723694)).intValue());
        dp.c(this.l, this.f147x, drawable4, dp.e(this.l, dm.aG()), (int) (ay.d(dm.u()) * dm.b()), (int) (ay.d(dm.F()) * dm.b()));
        this.f147x.setBackground(drawable4);
        dm.e(this.v);
        dm.g(this.w);
        dm.b(gj.AnonymousClass19.a(), 1682670321, gj.AnonymousClass19.a(), new Object[]{this.f147x}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1682670317);
        dm.i(this.d);
        dl.d(this.d, R.string.FaceTec_idscan_capture_tap_to_focus_message);
        dm.h(this.N);
        this.y.setBackgroundColor(dm.d(this.l));
        this.a.c();
        this.b.c();
        this.i.c();
        this.g.c();
        dl.d(this.a, R.string.FaceTec_action_take_photo);
        dl.d(this.b, R.string.FaceTec_action_retake_photo);
        dl.d(this.i, R.string.FaceTec_action_accept_photo);
        if (dm.bm()) {
            this.c.setImageDrawable(ContextCompat.getDrawable(this.l, ((Integer) dm.b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue()));
            this.c.setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    bw.m819xf64d23e6(this.f$0, view2);
                }
            });
            this.c.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda14
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f$0.d(view2, motionEvent);
                }
            });
        }
        int i4 = AnonymousClass1.b[FaceTecSDK.a.f123o.d.ordinal()];
        if (i4 == 2) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.c.getLayoutParams();
            layoutParams2.removeRule(20);
            layoutParams2.addRule(21);
            this.c.setLayoutParams(layoutParams2);
        } else {
            if (i4 == 3) {
                this.l.f141x.setVisibility(0);
            } else if (i4 == 4) {
            }
            this.c.setVisibility(8);
        }
        this.c.getViewTreeObserver().addOnGlobalLayoutListener(this.Z);
        g();
        if (!this.Y) {
            J();
            this.R.setAlpha(1.0f);
            this.R.setVisibility(0);
        }
        if (z2) {
            bv bvVar = this.p;
            bvVar.e = bv.d.SMALL_FOR_OVERZOOMED;
            bvVar.e();
            bvVar.a.setStrokeWidth(Math.round(bvVar.b));
            bvVar.c = Math.round(ay.d(dm.M()) * dm.b());
            bvVar.i = bvVar.d;
            bvVar.d(true);
            bvVar.b();
        }
        e(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.K();
            }
        });
    }

    public /* synthetic */ void d(int i) {
        a(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda30
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.J();
            }
        }, i);
        dh dhVar = this.ac;
        if (dhVar.c != null) {
            dhVar.c.removeCallbacks(dhVar.b);
        }
        dhVar.c = new Handler();
        dhVar.c.postDelayed(dhVar.b, i + 1000);
    }

    private void m() {
        final boolean z = this.l.C == FaceTecIDScanNextStep.SELECTION_SCREEN && this.j != c.BACK && this.f == null;
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.j(z);
                }
            });
        }
        t.c(de.ID_SCAN_START);
    }

    final void a() {
        if (c()) {
            dh dhVar = this.ac;
            if (dhVar != null) {
                dhVar.a = true;
                dhVar.a();
            }
            this.E.setOnTouchListener(new View.OnTouchListener() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda26
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return this.f$0.b(view, motionEvent);
                }
            });
        }
    }

    public /* synthetic */ boolean b(View view, MotionEvent motionEvent) {
        if (this.O && motionEvent.getAction() == 0 && this.p.d().contains(motionEvent.getX(), motionEvent.getY())) {
            try {
                if (this.V != null) {
                    r();
                    this.ab = true;
                    this.V.d(this.E);
                    this.s.c(motionEvent.getX(), motionEvent.getY());
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    final void e() {
        if (c()) {
            this.U.animate().alpha(0.0f).setDuration(500L).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.I();
                }
            })).start();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void J() {
        try {
            this.V = (aj) ai.b(this.E, this.l, true, true);
        } catch (ak e) {
            n.b(e);
            bl blVar = this.l;
            com.facetec.sdk.c cVar = com.facetec.sdk.c.CAMERA_ERROR;
            StringBuilder sb = new StringBuilder("IDScanCameraSetupError with message: ");
            sb.append(e.getMessage());
            t.a(blVar, e, cVar, sb.toString(), false, FaceTecIDScanStatus.CAMERA_ERROR.ordinal());
            bl blVar2 = this.l;
            blVar2.a(blVar2.B.getStatus(), FaceTecIDScanStatus.CAMERA_ERROR);
        }
        this.V.d(new au.b(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda31
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        }));
    }

    public /* synthetic */ void j(boolean z) {
        c(false);
        int i = this.Y ? 0 : 500;
        this.t.setVisibility(0);
        float fD = ay.d(20) * dm.a() * dm.b();
        if (z) {
            this.F.setTranslationY(-fD);
            this.K.setTranslationY(fD);
            long j = i;
            this.F.animate().alpha(1.0f).translationY(0.0f).setDuration(500L).setStartDelay(j).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
            this.K.animate().alpha(1.0f).translationY(0.0f).setDuration(500L).setStartDelay(j).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
        }
        n();
        if (FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            this.l.c(i);
        } else if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            this.c.animate().alpha(1.0f).setDuration(500L).setStartDelay(i).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
        }
        this.R.animate().alpha(0.0f).setDuration(500L).setStartDelay(i).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
    }

    public /* synthetic */ void G() throws Throwable {
        d(false);
    }

    private void n() {
        this.a.b(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda16
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.G();
            }
        });
        this.b.b(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i();
            }
        });
        this.i.b(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.s();
            }
        });
        this.g.b(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.p();
            }
        });
        this.G.setOnClickListener(new View.OnClickListener() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                bw.m820instrumented$4$n$V(this.f$0, view);
            }
        });
    }

    final void h() {
        if (c()) {
            e eVar = this.a;
            if (eVar != null) {
                eVar.setEnabled(false);
            }
            d(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.B();
                }
            }, 100L);
        }
    }

    public /* synthetic */ void B() {
        if (this.f == cb.BACK) {
            this.j = c.BACK;
            dl.d(this.w, R.string.FaceTec_idscan_capture_id_back_instruction_message);
        } else {
            this.j = c.FRONT;
            dl.d(this.w, R.string.FaceTec_idscan_capture_id_front_instruction_message);
        }
        this.y.setAlpha(1.0f);
        this.J.setVisibility(8);
        this.t.setVisibility(4);
        this.q.setVisibility(0);
        c(false);
        aj ajVar = this.V;
        if (ajVar == null) {
            c(3);
            return;
        }
        ajVar.c();
        q();
        cq.o(this.k, false);
        this.W.postDelayed(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.E();
            }
        }, 800L);
        k();
        n();
        this.R.animate().alpha(0.0f).setDuration(500L).setStartDelay(0L).setInterpolator(new DecelerateInterpolator()).setListener(null).withEndAction(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.F();
            }
        }).start();
    }

    public /* synthetic */ void E() {
        this.a.a(true, true);
        this.G.setEnabled(true);
        this.c.setEnabled(true);
        this.f146o = true;
    }

    public /* synthetic */ void F() {
        aj ajVar = this.V;
        if (ajVar == null) {
            return;
        }
        ajVar.d(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.H();
            }
        });
    }

    public /* synthetic */ void H() {
        RelativeLayout relativeLayout = this.y;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.animate().alpha(0.0f).setDuration(500L).setInterpolator(new DecelerateInterpolator()).setListener(null).start();
    }

    private void k() {
        if (getActivity() == null) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.z();
            }
        });
    }

    public /* synthetic */ void z() {
        this.G.setImageResource(dm.aL());
        this.q.setVisibility(0);
        this.w.setVisibility(0);
        int iD = dm.d();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.C.getLayoutParams();
        float f = iD;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = (int) ((this.p.d().top - this.C.getHeight()) - f);
        this.C.setLayoutParams(layoutParams);
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.H.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = (int) (this.p.d().bottom + f);
        this.H.setLayoutParams(layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.I.getLayoutParams();
        ((ViewGroup.LayoutParams) layoutParams3).height = (int) (((double) this.I.getWidth()) / 1.59d);
        this.I.setLayoutParams(layoutParams3);
    }

    private void c(final boolean z) {
        this.O = !z;
        dl.d(this.f147x, R.string.FaceTec_idscan_review_id_front_instruction_message);
        if (getActivity() == null) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.h(z);
            }
        });
    }

    public /* synthetic */ void h(boolean z) {
        int i;
        int i2 = 0;
        if (z) {
            i = 4;
        } else {
            this.d.animate().alpha(1.0f).setDuration(100L);
            this.L.animate().alpha(1.0f).setDuration(100L);
            i = 0;
            i2 = 4;
        }
        this.A.setVisibility(i2);
        this.u.setVisibility(i2);
        this.f147x.setVisibility(i2);
        this.G.setVisibility(i);
        if (this.k) {
            this.a.setVisibility(i);
        } else {
            this.a.setVisibility(4);
        }
        this.w.setVisibility(i);
    }

    private void q() {
        r();
        this.aa = new dg(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.C();
            }
        });
        Timer timer = new Timer();
        this.T = timer;
        timer.scheduleAtFixedRate(this.aa, 6000L, 6000L);
    }

    private void r() {
        Timer timer = this.T;
        if (timer != null) {
            timer.cancel();
            this.T = null;
        }
        TimerTask timerTask = this.aa;
        if (timerTask != null) {
            timerTask.cancel();
            this.aa = null;
        }
    }

    final void i() {
        if (c()) {
            if (this.V == null) {
                c(7);
                return;
            }
            cq.o(true, true);
            this.f146o = true;
            q();
            this.V.c();
            if (this.P) {
                this.V.d(true);
            }
            c(false);
            this.b.a(false, true);
            this.i.a(false, true);
            this.a.a(true, true);
            this.a.setVisibility(0);
            if (this.j == c.FRONT) {
                dl.d(this.w, R.string.FaceTec_idscan_capture_id_front_instruction_message);
            } else if (this.j == c.BACK) {
                dl.d(this.w, R.string.FaceTec_idscan_capture_id_back_instruction_message);
            }
        }
    }

    public void s() {
        if (this.V == null) {
            c(8);
            return;
        }
        this.i.a(false, true);
        this.b.a(false, true);
        this.c.setEnabled(false);
        this.P = false;
        this.G.setImageResource(dm.aL());
        this.G.setEnabled(false);
        this.b.a(false, true);
        this.i.a(false, true);
        this.a.a(false, true);
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda27
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.v();
                }
            });
        }
        this.p.e(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda28
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.A();
            }
        });
        dk.b(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda29
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.D();
            }
        });
    }

    public /* synthetic */ void A() {
        this.l.w();
    }

    public /* synthetic */ void D() {
        String str;
        if (this.l.g) {
            str = this.l.D;
        } else {
            str = cn.b;
        }
        t.b(getActivity(), this.V.n, false, this.j, str);
    }

    final void j() {
        aj ajVar = this.V;
        if (ajVar != null) {
            ajVar.d(false);
            ImageView imageView = this.G;
            if (imageView != null) {
                imageView.setImageResource(dm.aL());
            }
        }
        this.P = false;
    }

    public /* synthetic */ void v() {
        float fD = ay.d(20) * dm.a() * dm.b();
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.M, (Property<RelativeLayout, Float>) View.TRANSLATION_Y, fD), ObjectAnimator.ofFloat(this.C, (Property<RelativeLayout, Float>) View.TRANSLATION_Y, -fD));
        animatorSet.setDuration(500L);
        animatorSet.start();
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.M, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.C, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.d, (Property<TextView, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.G, (Property<ImageView, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.c, (Property<ImageView, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.L, (Property<ImageView, Float>) View.ALPHA, 0.0f), ObjectAnimator.ofFloat(this.R, (Property<RelativeLayout, Float>) View.ALPHA, 0.0f));
        animatorSet2.setDuration(500L);
        animatorSet2.start();
        if (this.l.f141x != null) {
            this.l.f141x.animate().alpha(0.0f).setDuration(500L).start();
        }
    }

    private /* synthetic */ void b(View view) {
        this.c.setEnabled(false);
        this.i.a(false, true);
        this.b.a(false, true);
        this.a.a(false, true);
        this.l.b(FaceTecIDScanStatus.USER_CANCELED);
    }

    public /* synthetic */ boolean d(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.c.setAlpha(0.4f);
        } else if (motionEvent.getAction() == 3 || motionEvent.getX() < 0.0f || motionEvent.getX() > this.c.getWidth() + this.c.getLeft() + 10 || motionEvent.getY() < 0.0f || motionEvent.getY() > this.c.getHeight() + this.c.getTop() + 10) {
            this.c.setAlpha(1.0f);
        } else if (motionEvent.getAction() == 1) {
            this.c.performClick();
        }
        return true;
    }

    final void g() {
        int iRound = Math.round((ay.d(dm.B()) * dm.b()) / 2.0f);
        this.r.setPadding(iRound, iRound, iRound, iRound);
        this.u.setPadding(iRound, iRound, iRound, iRound);
    }

    final void f() {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.getViewTreeObserver().removeOnGlobalLayoutListener(this.Z);
        }
        this.Z = null;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.bw$5 */
    final class AnonymousClass5 implements ViewTreeObserver.OnGlobalLayoutListener {
        AnonymousClass5() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            if (bw.this.m) {
                return;
            }
            bw.this.m = true;
            bw.this.f();
            float fA = dm.a();
            float fB = dm.b();
            int iD = (int) (ay.d(35) * fA * fB);
            int iD2 = (int) (ay.d(50) * fA * fB);
            int iD3 = dm.d();
            float f = iD3;
            float f2 = f / 2.0f;
            int iRound = Math.round(f2);
            int iRound2 = Math.round(f2);
            int i = (int) (20.0f * fA * fB);
            int iIntValue = ((Integer) dm.b(gj.AnonymousClass19.a(), 2144492993, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -2144492975)).intValue();
            int i2 = (int) (fA * 16.0f * fB);
            int iRound3 = Math.round(f2);
            bw.this.g();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) bw.this.K.getLayoutParams();
            layoutParams.setMargins(iD3, 0, iD3, iD3);
            bw.this.K.setLayoutParams(layoutParams);
            bw.this.K.requestLayout();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) bw.this.M.getLayoutParams();
            layoutParams2.setMargins(iD3, 0, iD3, iD3);
            ((ViewGroup.LayoutParams) layoutParams2).height = iD2;
            bw.this.M.setLayoutParams(layoutParams2);
            bw.this.M.requestLayout();
            bw.this.g.setLayoutParams(new LinearLayout.LayoutParams(-1, iD2));
            bw.this.g.requestLayout();
            new LinearLayout.LayoutParams(-1, iD2).setMargins(0, 0, 0, iD3);
            float fB2 = (dp.b().width * dm.b()) - (iD3 << 1);
            int i3 = (int) fB2;
            bw.this.K.getLayoutParams().width = i3;
            bw.this.K.requestLayout();
            bw.this.a.getLayoutParams().width = i3;
            bw.this.a.requestLayout();
            float fMin = Math.min(Math.max(iD2, fB2 / 2.0f), (fB2 - f) / 2.0f);
            bw.this.h.getLayoutParams().width = (int) ((bw.this.e.getWidth() - (fMin * 2.0f)) / 3.0f);
            int i4 = (int) fMin;
            bw.this.i.getLayoutParams().width = i4;
            bw.this.b.getLayoutParams().width = i4;
            ((LinearLayout.LayoutParams) bw.this.i.getLayoutParams()).weight = 0.0f;
            ((LinearLayout.LayoutParams) bw.this.b.getLayoutParams()).weight = 0.0f;
            bw.this.i.requestLayout();
            bw.this.b.requestLayout();
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) bw.this.c.getLayoutParams();
            layoutParams3.setMargins(iRound, iRound, 0, iRound);
            layoutParams3.setMarginStart(iRound);
            layoutParams3.setMarginEnd(iRound);
            bw.this.c.setLayoutParams(layoutParams3);
            bw.this.c.setPadding(iRound, iRound, iRound, iRound);
            bw.this.c.getLayoutParams().height = iD;
            bw.this.c.getLayoutParams().width = iD;
            bw.this.c.requestLayout();
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) bw.this.G.getLayoutParams();
            ((ViewGroup.LayoutParams) layoutParams4).width = -2;
            ((ViewGroup.LayoutParams) layoutParams4).height = -2;
            layoutParams4.setMargins(0, iRound, iRound, iRound);
            layoutParams4.setMarginStart(iRound);
            layoutParams4.setMarginEnd(iRound);
            bw.this.G.setLayoutParams(layoutParams4);
            bw.this.G.setPadding(iRound2, iRound2, iRound2, iRound2);
            bw.this.G.getLayoutParams().height = iD;
            bw.this.G.getLayoutParams().width = iD;
            bw.this.G.requestLayout();
            if (FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT) {
                ((RelativeLayout.LayoutParams) bw.this.G.getLayoutParams()).addRule(20);
            } else {
                ((RelativeLayout.LayoutParams) bw.this.G.getLayoutParams()).addRule(21);
            }
            float f3 = i;
            bw.this.g.setTextSize(2, f3);
            bw.this.i.setTextSize(2, f3);
            bw.this.b.setTextSize(2, f3);
            bw.this.a.setTextSize(2, f3);
            bw.this.v.setTextSize(2, iIntValue);
            bw.this.w.setTextSize(2, f3);
            bw.this.f147x.setTextSize(2, f3);
            bw.this.w.setPadding(iRound3, iRound3, iRound3, iRound3);
            bw.this.f147x.setPadding(iRound3, iRound3, iRound3, iRound3);
            bw.this.d.setTextSize(2, i2);
            int iD4 = dm.d();
            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) bw.this.v.getLayoutParams();
            layoutParams5.setMarginStart(iD4);
            layoutParams5.setMarginEnd(iD4);
            bw.this.v.setLayoutParams(layoutParams5);
            bw.this.v.requestLayout();
        }
    }

    public void p() {
        cn cnVar = this.l.a;
        if (cnVar == null) {
            return;
        }
        this.g.a(false, true);
        dl.d(this.w, R.string.FaceTec_idscan_capture_id_front_instruction_message);
        k();
        q();
        this.f146o = true;
        boolean zE = ea.e(this.l);
        bf bfVar = (bf) getActivity();
        try {
            cnVar.d(bfVar, zE, ((bl) getActivity()).h);
            getActivity().runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.y();
                }
            });
        } catch (NullPointerException unused) {
            t.c(bfVar, com.facetec.sdk.c.PHOENIX_HANDLER_UNEXPECTED_NULL, "phoenixHandler is null unexpectedly. Check Activity State Info to see if session has finished", (Throwable) null);
        }
    }

    public /* synthetic */ void u() {
        this.t.setVisibility(8);
    }

    public /* synthetic */ void y() {
        this.t.animate().alpha(0.0f).setDuration(500L).setListener(null).withEndAction(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda24
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.u();
            }
        }).start();
    }

    private void d(final View view) {
        if (this.V == null) {
            c(6);
            return;
        }
        view.setEnabled(false);
        this.a.a(false, true);
        view.postDelayed(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(view);
            }
        }, 1000L);
        boolean z = !this.P;
        this.P = z;
        if (z) {
            this.G.setImageResource(dm.aH());
        } else {
            this.G.setImageResource(dm.aL());
        }
        this.V.d(this.P);
    }

    public /* synthetic */ void c(View view) {
        view.setEnabled(true);
        this.a.a(true, true);
    }

    private void d(final boolean z) throws Throwable {
        if ((!bd.g || this.V.f126o) && this.V.m) {
            r();
            this.f146o = false;
            if (getActivity() == null) {
                return;
            }
            getActivity().runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.f(z);
                }
            });
            aj ajVar = this.V;
            if (ajVar == null) {
                c(9);
                return;
            }
            if (this.P) {
                ajVar.d(false);
            }
            if (bd.g) {
                a(z);
            } else {
                g(z);
            }
        }
    }

    public /* synthetic */ void f(final boolean z) {
        this.i.a(false, true);
        this.b.a(false, true);
        this.a.a(false, true);
        this.a.setVisibility(4);
        this.D.setVisibility(0);
        this.W.postDelayed(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i(z);
            }
        }, 100L);
    }

    public /* synthetic */ void i(boolean z) {
        this.D.setVisibility(4);
        if (z) {
            return;
        }
        this.d.animate().alpha(0.0f).setDuration(100L);
        this.L.animate().alpha(0.0f).setDuration(100L);
    }

    public void g(boolean z) {
        if (!z) {
            this.V.a(true);
            cq.n();
        }
        this.O = false;
        if (z) {
            s();
        } else {
            t();
        }
    }

    private void t() {
        c(true);
        if (getActivity() == null) {
            return;
        }
        getActivity().runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.x();
            }
        });
    }

    public /* synthetic */ void x() {
        this.i.a(true, true);
        this.b.a(true, true);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.bw$1 */
    static final /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] d;
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[co.values().length];
            e = iArr;
            try {
                iArr[co.KEEP_SCANNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[co.END_SCAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                e[co.PRESENT_MANUAL_CAPTURE_BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[cp.values().length];
            d = iArr2;
            try {
                iArr2[cp.ID_IMAGE_HOLD_STEADY.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[cp.ID_IMAGE_FACE_NOT_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                d[cp.ID_IMAGE_BLURRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr3 = new int[FaceTecCancelButtonCustomization.ButtonLocation.values().length];
            b = iArr3;
            try {
                iArr3[FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[FaceTecCancelButtonCustomization.ButtonLocation.TOP_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[FaceTecCancelButtonCustomization.ButtonLocation.DISABLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public void b(co coVar, cp cpVar) throws Throwable {
        int i = AnonymousClass1.e[coVar.ordinal()];
        if (i == 1) {
            this.S = false;
            if (AnonymousClass1.d[cpVar.ordinal()] == 3 && this.ab) {
                this.V.d(true, (ViewGroup) this.E);
                return;
            }
            return;
        }
        if (i == 2) {
            if (this.S) {
                return;
            }
            this.S = true;
            d(true);
            return;
        }
        if (i == 3 && this.f146o && this.a.getVisibility() != 0) {
            this.k = true;
            e(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.w();
                }
            });
        }
    }

    public /* synthetic */ void w() {
        this.a.setAlpha(0.0f);
        this.a.setVisibility(0);
        this.a.animate().alpha(1.0f).setDuration(200L).setListener(null).start();
    }

    private void c(int i) {
        n.b(new Throwable("FaceTec SDK has experienced an unexpected camera error."));
        bl blVar = this.l;
        if (blVar == null) {
            return;
        }
        if (blVar.B != null) {
            bl blVar2 = this.l;
            blVar2.a(blVar2.B.getStatus(), FaceTecIDScanStatus.CAMERA_ERROR);
            t.c(this.l, com.facetec.sdk.c.CAMERA_ERROR, "IDScan: FaceTecSDK Camera is null unexpectedly ".concat(String.valueOf(i)), (Throwable) null);
        } else {
            this.l.a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, FaceTecIDScanStatus.CAMERA_ERROR);
            t.c(this.l, com.facetec.sdk.c.SESSION_RESULT_UNEXPECTED_NULL, "latestSessionResult is null unexpectedly. Check Activity State Info to see if session has finished", (Throwable) null);
        }
    }

    public /* synthetic */ void I() {
        this.U.setVisibility(8);
        getFragmentManager().beginTransaction().remove(this.ac).commitAllowingStateLoss();
        this.ac = null;
        m();
    }

    public /* synthetic */ void K() {
        bl blVar = this.l;
        if (blVar != null) {
            blVar.v();
        }
        if (!this.Y) {
            m();
            return;
        }
        boolean z = this.X;
        dh dhVar = new dh();
        this.ac = dhVar;
        dhVar.d = (dh.c) getActivity();
        getChildFragmentManager().beginTransaction().replace(R.id.securingCameraFragmentContainer, this.ac).addToBackStack(null).commitAllowingStateLoss();
        final int i = 0;
        this.U.setVisibility(0);
        int i2 = 1;
        if (!z) {
            i = 500;
        } else {
            i2 = 500;
        }
        this.U.animate().alpha(1.0f).setDuration(i2).setStartDelay(0L).setListener(null).withEndAction(new au.b(new Runnable() { // from class: com.facetec.sdk.bw$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(i);
            }
        }));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0021 -> B:23:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ai(int r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.facetec.sdk.bw.ah
            int r7 = r7 + 4
            int r8 = r8 + 44
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L11
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2a
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r6) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L21:
            r4 = r0[r7]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r7 = -r7
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bw.ai(int, short, short, java.lang.Object[]):void");
    }

    static {
        init$0();
        l();
        af = 0;
        ae = 1;
        ag = -7463236880700439079L;
    }

    @Override // com.facetec.sdk.au, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:289:0x041b A[Catch: all -> 0x0462, TryCatch #0 {all -> 0x0462, blocks: (B:278:0x0405, B:300:0x045d, B:287:0x0415, B:289:0x041b, B:290:0x041c, B:293:0x0421, B:297:0x0444, B:299:0x045a, B:298:0x0448), top: B:339:0x0405 }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x041c A[Catch: all -> 0x0462, TryCatch #0 {all -> 0x0462, blocks: (B:278:0x0405, B:300:0x045d, B:287:0x0415, B:289:0x041b, B:290:0x041c, B:293:0x0421, B:297:0x0444, B:299:0x045a, B:298:0x0448), top: B:339:0x0405 }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x04f9 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(boolean r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bw.a(boolean):void");
    }
}
