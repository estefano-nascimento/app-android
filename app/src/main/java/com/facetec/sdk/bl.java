package com.facetec.sdk;

import android.app.Activity;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.Base64;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.accessibility.AccessibilityEvent;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsCompat;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.FaceTecVocalGuidanceCustomization;
import com.facetec.sdk.au;
import com.facetec.sdk.bf;
import com.facetec.sdk.da;
import com.facetec.sdk.dh;
import com.facetec.sdk.eb;
import com.facetec.sdk.fp;
import com.facetec.sdk.gj;
import com.facetec.sdk.oh;
import com.facetec.sdk.t;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
abstract class bl extends bf implements ActivityCompat.OnRequestPermissionsResultCallback, dh.c {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static char[] aM;
    private static boolean aN;
    private static int aO;
    private static int aP;
    private static boolean aQ;
    private static int aT;
    FaceTecSessionResult B;
    String D;
    Bitmap E;
    protected boolean G;
    private volatile ck J;
    ImageView K;
    db L;
    View M;
    cf N;
    private volatile byte[] O;
    private volatile byte[][] P;
    private volatile byte[][] Q;
    private volatile a R;
    private volatile bt S;
    private volatile dj W;
    private FaceTecIDScanResult aB;
    private Timer aC;
    private TimerTask aE;
    private TimerTask aF;
    private Timer aG;
    private cu aJ;
    private ai ak;
    private RelativeLayout an;
    private View ao;
    private int aq;
    private RelativeLayout as;
    private RelativeLayout au;
    private RelativeLayout av;
    private LinearLayout aw;
    private String ax;
    private volatile az e;
    volatile cx f;
    private volatile da i;
    volatile bx j;
    float k;
    String l;
    float m;

    /* JADX INFO: renamed from: o */
    m f140o;
    ce q;
    RelativeLayout u;
    View v;
    RelativeLayout w;

    /* JADX INFO: renamed from: x */
    ImageView f141x;
    RelativeLayout y;
    bw z;
    private boolean U = false;
    private boolean T = false;
    private boolean X = false;
    private boolean V = false;
    private boolean ac = false;
    private boolean aa = false;
    private boolean Z = false;
    private boolean ab = false;
    private boolean Y = false;
    private boolean ad = false;
    private boolean ag = false;
    private boolean af = false;
    private boolean ae = false;
    boolean g = false;
    String h = "";
    boolean n = false;
    private boolean ah = false;
    private boolean am = false;
    private boolean al = false;
    private boolean ai = false;
    private boolean aj = false;
    boolean t = false;
    int p = 0;
    boolean s = false;
    private boolean ap = false;
    private boolean ar = false;
    boolean r = false;
    private boolean at = false;
    private boolean ay = false;
    private int az = 0;
    FaceTecIDScanNextStep C = FaceTecIDScanNextStep.SELECTION_SCREEN;
    private bq aA = new bq();
    boolean A = false;
    private JSONObject aD = null;
    boolean I = false;
    boolean F = false;
    private da.c aL = da.c.DEFAULT;
    d H = d.NOT_STARTED;
    private boolean aK = false;
    private final Object aH = new Object();
    private boolean aI = false;

    @FunctionalInterface
    interface c {
        byte[] getIdScanBytes(String str);
    }

    enum d {
        NOT_STARTED,
        PRE_SESSION_STARTED,
        FACESCAN_SESSION_STARTED
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0022 -> B:23:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(int r5, byte r6, short r7) {
        /*
            byte[] r0 = com.facetec.sdk.bl.$$c
            int r5 = r5 * 4
            int r5 = 4 - r5
            int r7 = r7 * 2
            int r6 = 122 - r6
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r5
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = 0 - r7
            if (r3 != r4) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            r4 = r0[r5]
            int r3 = r3 + 1
        L26:
            int r5 = r5 + 1
            int r6 = r6 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.$$g(int, byte, short):java.lang.String");
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        aO = 0;
        aT = 1;
        aM = new char[]{5912, 5869, 5911, 5865, 5866, 5904, 5933, 5862, 5894, 5856, 5863, 5908, 5868, 5942, 5871, 5910, 5870, 5867, 5897, 5905, 5861, 5906, 5939, 5907};
        aP = -1919674501;
        aQ = true;
        aN = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void aW(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 2
            int r8 = r8 + 97
            int r6 = r6 + 4
            byte[] r0 = com.facetec.sdk.bl.$$a
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L2b
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r6 = r6 + 1
            r3 = r0[r6]
            r5 = r3
            r3 = r8
            r8 = r5
        L2b:
            int r8 = -r8
            int r8 = r8 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.aW(short, int, short, java.lang.Object[]):void");
    }

    private static void aY(byte b, int i, int i2, Object[] objArr) {
        int i3 = 21 - (b * 17);
        int i4 = i2 + 99;
        int i5 = i * 17;
        byte[] bArr = $$d;
        byte[] bArr2 = new byte[18 - i5];
        int i6 = 17 - i5;
        int i7 = -1;
        if (bArr == null) {
            i3++;
            i4 = i6 + (-i4) + 3;
        }
        while (true) {
            i7++;
            bArr2[i7] = (byte) i4;
            if (i7 == i6) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                int i8 = bArr[i3];
                i3++;
                i4 = i4 + (-i8) + 3;
            }
        }
    }

    public static /* synthetic */ Object d(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8 = ~i2;
        int i9 = ~i3;
        int i10 = ~i6;
        int i11 = (~(i8 | i6)) | (~(i9 | i10 | i2));
        int i12 = (~(i6 | i9 | i2)) | (~(i10 | i8));
        int i13 = ~(i8 | i9);
        int i14 = i3 + i2 + i + (762713021 * i4) + (1579510587 * i5);
        int i15 = i14 * i14;
        int i16 = ((i3 * (-1364308824)) - 1074288667) + ((-1364308824) * i2) + (i11 * 659) + (i12 * 659) + (i13 * 659) + ((-1364308165) * i) + ((-893132913) * i4) + (986770329 * i5) + ((-1162149888) * i15);
        switch (((i3 * (-1846875272)) - 1480523776) + (i2 * (-1846875272)) + (i11 * (-1613556599)) + (i12 * (-1613556599)) + (i13 * (-1613556599)) + (i * 834535424) + (i4 * (-750387200)) + (i5 * (-523632640)) + (i15 * (-1971257344)) + (i16 * i16 * (-1529413632))) {
            case 1:
                bl blVar = (bl) objArr[0];
                aO = (aT + 19) % 128;
                blVar.R();
                aT = (aO + 101) % 128;
                return null;
            case 2:
                return e(objArr);
            case 3:
                return c(objArr);
            case 4:
                return a(objArr);
            case 5:
                return d(objArr);
            case 6:
                return j(objArr);
            case 7:
                return g(objArr);
            case 8:
                return i(objArr);
            case 9:
                return h(objArr);
            case 10:
                return f(objArr);
            case 11:
                return l(objArr);
            case 12:
                return m(objArr);
            case 13:
                final bl blVar2 = (bl) objArr[0];
                final c cVar = (c) objArr[1];
                final String string = UUID.randomUUID().toString();
                blVar2.aB = new FaceTecIDScanResult(FaceTecIDScanStatus.SUCCESS);
                dk.e(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda20
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(string, cVar);
                    }
                }).d(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda21
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.aj();
                    }
                });
                aO = (aT + 17) % 128;
                return null;
            case 14:
                bl blVar3 = (bl) objArr[0];
                aT = (aO + 37) % 128;
                blVar3.V = true;
                blVar3.ak.d();
                dk.e(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda23
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        by.c();
                    }
                });
                aT = (aO + 53) % 128;
                return null;
            case 15:
                bl blVar4 = (bl) objArr[0];
                String str = (String) objArr[1];
                t.b bVar = (t.b) objArr[2];
                cn cnVar = blVar4.a;
                if (cnVar != null) {
                    aT = (aO + 11) % 128;
                    if (cnVar.d.e()) {
                        cnVar.g();
                    }
                }
                m mVar = blVar4.f140o;
                if (mVar != null) {
                    aO = (aT + 117) % 128;
                    mVar.d(str, bVar);
                }
                return null;
            case 16:
                return k(objArr);
            case 17:
                return o(objArr);
            case 18:
                View view = (View) objArr[0];
                WindowInsetsCompat windowInsetsCompat = (WindowInsetsCompat) objArr[1];
                aT = (aO + 29) % 128;
                Insets insetsIsEnabledMessageCompanion = windowInsetsCompat.IsEnabledMessageCompanion(WindowInsetsCompat.Type.Messages_gKt());
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                marginLayoutParams.topMargin = insetsIsEnabledMessageCompanion.IsEnabledMessage;
                marginLayoutParams.leftMargin = insetsIsEnabledMessageCompanion.IsEnabledMessageCompanion;
                marginLayoutParams.bottomMargin = insetsIsEnabledMessageCompanion.ColorUtils;
                marginLayoutParams.rightMargin = insetsIsEnabledMessageCompanion.FlutterError;
                view.setLayoutParams(marginLayoutParams);
                WindowInsetsCompat windowInsetsCompat2 = WindowInsetsCompat.ColorUtils;
                aT = (aO + 35) % 128;
                return windowInsetsCompat2;
            case 19:
                return n(objArr);
            case 20:
                return t(objArr);
            case 21:
                return r(objArr);
            case 22:
                return s(objArr);
            case 23:
                return p(objArr);
            case 24:
                return q(objArr);
            case 25:
                return x(objArr);
            case 26:
                final bl blVar5 = (bl) objArr[0];
                int i17 = aO;
                aT = (i17 + 11) % 128;
                if (!blVar5.ah) {
                    blVar5.ah = true;
                    if (!(!blVar5.g)) {
                        aT = (i17 + 115) % 128;
                        i7 = 50;
                    } else {
                        i7 = 400;
                    }
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda24
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.aI();
                        }
                    }, i7);
                }
                return null;
            default:
                return b(objArr);
        }
    }

    static void init$0() {
        $$a = new byte[]{67, -46, 57, -86};
        $$b = 68;
    }

    static void init$1() {
        $$d = new byte[]{88, 37, 32, 7, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -49, -12};
        $$e = 195;
    }

    static void init$2() {
        $$c = new byte[]{107, 68, 103, -87};
        $$f = 153;
    }

    bl() {
    }

    private static void aX(int[] iArr, String str, int i, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        long j;
        String str3 = str2;
        int i2 = 2;
        Object bytes = str3;
        if (str3 != null) {
            int i3 = $11 + 23;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str3.getBytes("ISO-8859-1");
                throw null;
            }
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        if (str != null) {
            int i4 = $11 + 27;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        hn hnVar = new hn();
        char[] cArr2 = aM;
        int i5 = 0;
        if (cArr2 != null) {
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                int i7 = $10 + 43;
                $11 = i7 % 128;
                if (i7 % i2 == 0) {
                    try {
                        Object[] objArr2 = new Object[1];
                        objArr2[i5] = Integer.valueOf(cArr2[i6]);
                        Object objD = al.d(484843984);
                        if (objD == null) {
                            char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                            double dConvertQuartSecToDecDegrees = CdmaCellLocation.convertQuartSecToDecDegrees(i5);
                            int iIndexOf = TextUtils.indexOf("", "", i5);
                            byte b = (byte) i5;
                            String str$$g = $$g(b, (byte) (b | 57), b);
                            Class[] clsArr = new Class[1];
                            clsArr[i5] = Integer.TYPE;
                            objD = al.c(maximumFlingVelocity, 1811 - (dConvertQuartSecToDecDegrees > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (dConvertQuartSecToDecDegrees == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 23 - iIndexOf, -1157014744, false, str$$g, clsArr);
                        }
                        cArr3[i6] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = new Object[1];
                    objArr3[i5] = Integer.valueOf(cArr2[i6]);
                    Object objD2 = al.d(484843984);
                    if (objD2 == null) {
                        byte b2 = (byte) i5;
                        objD2 = al.c((char) View.MeasureSpec.makeMeasureSpec(i5, i5), 1811 - (ViewConfiguration.getDoubleTapTimeout() >> 16), KeyEvent.keyCodeFromString("") + 23, -1157014744, false, $$g(b2, (byte) (b2 | 57), b2), new Class[]{Integer.TYPE});
                    }
                    cArr3[i6] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i6++;
                }
                i2 = 2;
                i5 = 0;
            }
            cArr2 = cArr3;
        }
        Object[] objArr4 = {Integer.valueOf(aP)};
        Object objD3 = al.d(-1796435875);
        if (objD3 == null) {
            byte b3 = (byte) 0;
            objD3 = al.c((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1), 662 - View.getDefaultSize(0, 0), TextUtils.lastIndexOf("", '0', 0) + 24, 855894693, false, $$g(b3, (byte) (b3 | 56), b3), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objD3).invoke(null, objArr4)).intValue();
        if (aN) {
            hnVar.c = bArr.length;
            char[] cArr4 = new char[hnVar.c];
            hnVar.a = 0;
            while (hnVar.a < hnVar.c) {
                int i8 = $10 + 85;
                $11 = i8 % 128;
                if (i8 % 2 == 0) {
                    cArr4[hnVar.a] = (char) (cArr2[bArr[(hnVar.c << 1) >> hnVar.a] * i] % iIntValue);
                    Object[] objArr5 = {hnVar, hnVar};
                    Object objD4 = al.d(870267758);
                    if (objD4 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objD4 = al.c((char) View.MeasureSpec.makeMeasureSpec(0, 0), Color.red(0) + 1236, 24 - Color.blue(0), -1808776810, false, $$g(b4, b5, b5), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD4).invoke(null, objArr5);
                } else {
                    cArr4[hnVar.a] = (char) (cArr2[bArr[(hnVar.c - 1) - hnVar.a] + i] - iIntValue);
                    Object[] objArr6 = {hnVar, hnVar};
                    Object objD5 = al.d(870267758);
                    if (objD5 == null) {
                        byte b6 = (byte) 0;
                        byte b7 = b6;
                        objD5 = al.c((char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), 1236 - (ViewConfiguration.getPressedStateDuration() >> 16), (ViewConfiguration.getTapTimeout() >> 16) + 24, -1808776810, false, $$g(b6, b7, b7), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD5).invoke(null, objArr6);
                }
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (aQ) {
            hnVar.c = cArr.length;
            char[] cArr5 = new char[hnVar.c];
            hnVar.a = 0;
            $10 = ($11 + 65) % 128;
            while (hnVar.a < hnVar.c) {
                int i9 = $11 + 45;
                $10 = i9 % 128;
                if (i9 % 2 != 0) {
                    cArr5[hnVar.a] = (char) (cArr2[cArr[hnVar.c >> hnVar.a] >>> i] % iIntValue);
                    Object[] objArr7 = {hnVar, hnVar};
                    Object objD6 = al.d(870267758);
                    if (objD6 == null) {
                        byte b8 = (byte) 0;
                        byte b9 = b8;
                        objD6 = al.c((char) Drawable.resolveOpacity(0, 0), 1236 - View.resolveSize(0, 0), Color.argb(0, 0, 0, 0) + 24, -1808776810, false, $$g(b8, b9, b9), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD6).invoke(null, objArr7);
                } else {
                    cArr5[hnVar.a] = (char) (cArr2[cArr[(hnVar.c - 1) - hnVar.a] - i] - iIntValue);
                    Object[] objArr8 = {hnVar, hnVar};
                    Object objD7 = al.d(870267758);
                    if (objD7 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        j = 0;
                        objD7 = al.c((char) Color.blue(0), 1236 - TextUtils.indexOf("", "", 0, 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 23, -1808776810, false, $$g(b10, b11, b11), new Class[]{Object.class, Object.class});
                    } else {
                        j = 0;
                    }
                    ((Method) objD7).invoke(null, objArr8);
                }
            }
            objArr[0] = new String(cArr5);
            return;
        }
        hnVar.c = iArr.length;
        char[] cArr6 = new char[hnVar.c];
        int i10 = 0;
        while (true) {
            hnVar.a = i10;
            if (hnVar.a >= hnVar.c) {
                objArr[0] = new String(cArr6);
                return;
            } else {
                $10 = ($11 + 15) % 128;
                cArr6[hnVar.a] = (char) (cArr2[iArr[(hnVar.c - 1) - hnVar.a] - i] - iIntValue);
                i10 = hnVar.a + 1;
            }
        }
    }

    private boolean E() {
        synchronized (this) {
            int i = aT;
            int i2 = i + 115;
            aO = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            if (!this.T) {
                int i3 = i + 47;
                aO = i3 % 128;
                if (i3 % 2 != 0) {
                    isFinishing();
                    throw null;
                }
                if (!isFinishing()) {
                    int i4 = aT + 1;
                    aO = i4 % 128;
                    if (i4 % 2 == 0) {
                        return false;
                    }
                    throw null;
                }
            }
            return true;
        }
    }

    private boolean F() {
        if (!isFinishing()) {
            aT = (aO + 11) % 128;
            if (hasWindowFocus()) {
                int i = aT + 63;
                aO = i % 128;
                if (i % 2 == 0) {
                    return false;
                }
                throw null;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:246:0x0256  */
    @Override // com.facetec.sdk.bf, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onCreate(android.os.Bundle r14) {
        /*
            Method dump skipped, instruction units count: 1234
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.onCreate(android.os.Bundle):void");
    }

    /* JADX INFO: renamed from: com.facetec.sdk.bl$2 */
    final class AnonymousClass2 extends View.AccessibilityDelegate {
        AnonymousClass2() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            eb.e(accessibilityEvent.toString());
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
    }

    public /* synthetic */ void aZ() {
        int i = aT + 35;
        aO = i % 128;
        if (i % 2 != 0) {
            eb.d((Context) this);
            int i2 = 0 / 0;
        } else {
            eb.d((Context) this);
        }
    }

    public /* synthetic */ void aV() {
        int i = aT + 107;
        aO = i % 128;
        if (i % 2 != 0) {
            int i2 = 15 / 0;
            if (isFinishing()) {
                return;
            }
        } else if (isFinishing()) {
            return;
        }
        H();
        int i3 = aT + 29;
        aO = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f3 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object d(java.lang.Object[] r18) {
        /*
            Method dump skipped, instruction units count: 250
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.d(java.lang.Object[]):java.lang.Object");
    }

    private void H() {
        synchronized (this) {
            int i = aO + 125;
            aT = i % 128;
            Object obj = null;
            if (i % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            if (this.al) {
                return;
            }
            this.al = true;
            dm.e();
            dm.b(gj.AnonymousClass19.a(), -1264052119, gj.AnonymousClass19.a(), new Object[]{this.M}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1264052149);
            dm.d(this.y);
            try {
                float fJ = ai.j();
                FaceTecSessionActivity faceTecSessionActivity = (FaceTecSessionActivity) this.W.d.get();
                int iD = (int) (ay.d(dm.o()) * dm.b());
                dm.j();
                if (dm.b() < 1.0f) {
                    int i2 = dp.b().width;
                    int i3 = dp.d ? dp.b().height : (int) (((double) i2) * ((double) fJ));
                    float fB = dm.b();
                    float f = i2;
                    faceTecSessionActivity.m = fB * f;
                    faceTecSessionActivity.k = i3 * fB;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) faceTecSessionActivity.m, (int) faceTecSessionActivity.k);
                    int i4 = (int) (f - faceTecSessionActivity.m);
                    layoutParams.setMargins(i4 / 2, (iD / 2) + 10, i4 / 2, 0);
                    faceTecSessionActivity.u.setLayoutParams(layoutParams);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(((int) faceTecSessionActivity.m) + iD, ((int) faceTecSessionActivity.k) + iD);
                    int i5 = (int) (f - (faceTecSessionActivity.m + iD));
                    layoutParams2.setMargins(i5 / 2, 10, i5 / 2, 0);
                    faceTecSessionActivity.w.setLayoutParams(layoutParams2);
                    ((View) faceTecSessionActivity.v.getParent()).setLayoutParams(layoutParams2);
                    RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) faceTecSessionActivity.m, (int) faceTecSessionActivity.k);
                    layoutParams3.setMargins(0, 0, 0, 0);
                    faceTecSessionActivity.au.setLayoutParams(layoutParams3);
                    RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) faceTecSessionActivity.m, (int) faceTecSessionActivity.k);
                    layoutParams4.setMargins(0, 0, 0, 0);
                    faceTecSessionActivity.as.setLayoutParams(layoutParams4);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    float fD = ay.d(dm.B()) * fB;
                    gradientDrawable.setCornerRadius(fD);
                    int iE = dp.e(faceTecSessionActivity, FaceTecSDK.a.n.borderColor);
                    gradientDrawable.setStroke(iD, iE);
                    faceTecSessionActivity.u.setBackground(gradientDrawable);
                    faceTecSessionActivity.w.setBackground(gradientDrawable);
                    faceTecSessionActivity.u.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                    faceTecSessionActivity.u.setClipToOutline(true);
                    if (FaceTecSDK.a.n.elevation > 0) {
                        GradientDrawable gradientDrawable2 = new GradientDrawable();
                        gradientDrawable2.setCornerRadius(fD);
                        gradientDrawable2.setStroke(iD, iE);
                        gradientDrawable2.setColor(dp.e(faceTecSessionActivity, dm.X()));
                        faceTecSessionActivity.v.setBackground(gradientDrawable2);
                        faceTecSessionActivity.v.setElevation(ay.d(FaceTecSDK.a.n.elevation));
                        faceTecSessionActivity.v.setOutlineProvider(ViewOutlineProvider.BACKGROUND);
                        faceTecSessionActivity.v.setClipToOutline(false);
                        faceTecSessionActivity.v.requestLayout();
                    }
                }
                FaceTecSessionActivity faceTecSessionActivity2 = (FaceTecSessionActivity) this.W.d.get();
                if (FaceTecSDK.a.j.brandingImage != 0) {
                    aT = (aO + 5) % 128;
                    if (FaceTecSDK.a.j.showBrandingImage) {
                        faceTecSessionActivity2.K.setImageDrawable(ContextCompat.getDrawable(faceTecSessionActivity2, FaceTecSDK.a.j.brandingImage));
                        faceTecSessionActivity2.K.setVisibility(0);
                        float f2 = faceTecSessionActivity2.m;
                        if (f2 > 0.0f) {
                            faceTecSessionActivity2.K.setMaxWidth((int) f2);
                        } else {
                            faceTecSessionActivity2.K.setMaxWidth(dp.b().width);
                        }
                        if ((dp.a((Context) faceTecSessionActivity2).getConfiguration().screenLayout & 15) >= 3) {
                            faceTecSessionActivity2.aw.setWeightSum(1.0f);
                            faceTecSessionActivity2.K.setMaxHeight((int) ay.d(50));
                            LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) faceTecSessionActivity2.K.getLayoutParams();
                            ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = (int) ay.d(15);
                            layoutParams5.gravity = 48;
                            faceTecSessionActivity2.K.setLayoutParams(layoutParams5);
                            faceTecSessionActivity2.K.requestLayout();
                            faceTecSessionActivity2.aw.requestLayout();
                        }
                    }
                }
                this.W.e();
                if (a() == bf.e.GRANTED) {
                    X();
                }
                Q();
                return;
            } catch (ak e) {
                com.facetec.sdk.c cVar = com.facetec.sdk.c.CAMERA_ERROR;
                StringBuilder sb = new StringBuilder("FTCameraException: ");
                sb.append(e.getMessage());
                t.a(this, e, cVar, sb.toString(), !ai.a, FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE.ordinal());
                a(FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE, (FaceTecIDScanStatus) null);
                return;
            }
        }
    }

    public void I() {
        aT = (aO + 89) % 128;
        if (!(!bj.c())) {
            e(FaceTecSessionStatus.NON_PRODUCTION_MODE_NETWORK_REQUIRED);
            aT = (aO + 67) % 128;
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.bl$5 */
    static final /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FaceTecSDKStatus.values().length];
            a = iArr;
            try {
                iArr[FaceTecSDKStatus.INVALID_DEVICE_KEY_IDENTIFIER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FaceTecSDKStatus.NETWORK_ISSUES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FaceTecSDKStatus.DEVICE_LOCKED_OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[FaceTecSDKStatus.ENCRYPTION_KEY_INVALID.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[FaceTecSDKStatus.DEVICE_IN_LANDSCAPE_MODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[FaceTecSDKStatus.DEVICE_IN_REVERSE_PORTRAIT_MODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[FaceTecSDKStatus.DEVICE_NOT_SUPPORTED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        this.am = z;
        t.c(this, com.facetec.sdk.c.FACETEC_SESSION_ACTIVITY_ON_WINDOW_FOCUS_CHANGED, "Has Focus: ".concat(String.valueOf(z)), (Throwable) null);
        if (a() != bf.e.GRANTED) {
            return;
        }
        if (!z) {
            if (b() || isFinishing()) {
                return;
            }
            e(z);
            return;
        }
        if (E()) {
            return;
        }
        synchronized (this) {
            boolean z2 = this.Y;
            if (z2 && !this.g) {
                e(FaceTecIDScanNextStep.SELECTION_SCREEN);
            } else if (z2 && this.g && !this.at) {
                y();
            } else if (this.ad || !(!this.U || this.G || this.g || this.at)) {
                G();
            } else if (this.z != null && this.ay) {
                W();
            } else if (this.ag) {
                M();
            } else if (this.af) {
                d(new Object[]{this}, oh.a.c(), -1360056131, 1360056133, oh.a.c(), oh.a.c(), oh.a.c());
            } else if (this.ae) {
                d(new Object[]{this}, oh.a.c(), -782830998, 782831019, oh.a.c(), oh.a.c(), oh.a.c());
            }
        }
    }

    @Override // com.facetec.sdk.bf, android.app.Activity
    protected void onPause() {
        int i = aT + 3;
        aO = i % 128;
        if (i % 2 != 0) {
            super.onPause();
            t.c(this, com.facetec.sdk.c.FACETEC_SESSION_ACTIVITY_ON_PAUSE, (String) null, (Throwable) null);
            int i2 = 15 / 0;
            if (a() != bf.e.GRANTED) {
                return;
            }
        } else {
            super.onPause();
            t.c(this, com.facetec.sdk.c.FACETEC_SESSION_ACTIVITY_ON_PAUSE, (String) null, (Throwable) null);
            if (a() != bf.e.GRANTED) {
                return;
            }
        }
        aa();
        if (!this.aj) {
            if (ai.a) {
                return;
            }
            if (isFinishing()) {
                dk.e(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda41
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.aU();
                    }
                });
            } else if (!b()) {
                int i3 = aO + 39;
                aT = i3 % 128;
                if (i3 % 2 == 0) {
                    e(true);
                } else {
                    e(false);
                }
            }
            eb.i();
            return;
        }
        int i4 = aT + 111;
        aO = i4 % 128;
        if (i4 % 2 != 0) {
            this.ap = false;
        } else {
            this.ap = true;
        }
    }

    public /* synthetic */ void aU() {
        aO = (aT + 23) % 128;
        b(false);
        int i = aO + 69;
        aT = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // android.app.Activity
    protected void onStop() {
        aT = (aO + 19) % 128;
        super.onStop();
        if (a() == bf.e.GRANTED && !this.am) {
            ce ceVar = this.q;
            if (ceVar != null) {
                aT = (aO + 29) % 128;
                ceVar.c();
                aO = (aT + 1) % 128;
            }
            this.G = true;
            if (ai.a || !(!this.Y) || this.ad || this.aa) {
                return;
            }
            h(true);
            eb.i();
            ai aiVar = this.ak;
            if (aiVar != null) {
                aO = (aT + 41) % 128;
                if (aiVar instanceof aj) {
                    return;
                }
            }
            if (this.am) {
                return;
            }
            b(true);
        }
    }

    private static /* synthetic */ Object q(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        int i = (aT + 25) % 128;
        aO = i;
        boolean z = blVar.U;
        int i2 = i + 115;
        aT = i2 % 128;
        if (i2 % 2 != 0) {
            return Boolean.valueOf(z);
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0020, code lost:
    
        if (a() != com.facetec.sdk.bf.e.GRANTED) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0033, code lost:
    
        if (a() != com.facetec.sdk.bf.e.GRANTED) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0036, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0037, code lost:
    
        r10.G = false;
        r0 = r10.ak;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x003c, code lost:
    
        if (r0 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0041, code lost:
    
        if ((!(r0 instanceof com.facetec.sdk.aj)) == true) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0043, code lost:
    
        ((com.facetec.sdk.aj) r0).l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0048, code lost:
    
        r0 = r10.z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x004a, code lost:
    
        if (r0 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0050, code lost:
    
        if (r0.d() == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0052, code lost:
    
        ((com.facetec.sdk.aj) r10.z.d()).l();
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x005f, code lost:
    
        if (com.facetec.sdk.ai.a == false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0063, code lost:
    
        if (r10.aj != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0065, code lost:
    
        r0 = com.facetec.sdk.bl.aO + 59;
        com.facetec.sdk.bl.aT = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x006f, code lost:
    
        if ((r0 % 2) == 0) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0071, code lost:
    
        r0 = r10.z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0073, code lost:
    
        if (r0 == null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0077, code lost:
    
        if (r0.f146o != false) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0079, code lost:
    
        r10.z.i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x007f, code lost:
    
        r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0082, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0087, code lost:
    
        if (r10.ap == true) goto L209;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x008b, code lost:
    
        if (r10.U == false) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x008d, code lost:
    
        r0 = (com.facetec.sdk.bl.aO + 29) % 128;
        com.facetec.sdk.bl.aT = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0097, code lost:
    
        if (r10.ar == false) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x009a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x009b, code lost:
    
        r10.U = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x009f, code lost:
    
        if (r10.at == false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x00a1, code lost:
    
        com.facetec.sdk.bl.aO = (r0 + 99) % 128;
        r1 = r10.z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x00a9, code lost:
    
        if (r1 == null) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x00ab, code lost:
    
        r0 = r0 + 29;
        com.facetec.sdk.bl.aO = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x00b3, code lost:
    
        if ((r0 % 2) != 0) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x00b9, code lost:
    
        if (r1.c() == false) goto L215;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x00bb, code lost:
    
        r10.z.J();
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x00c1, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x00c2, code lost:
    
        r1.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x00c5, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x00c8, code lost:
    
        r10.a = com.facetec.sdk.cn.c((android.app.Activity) r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x00d0, code lost:
    
        if (r10.Y != false) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x00d2, code lost:
    
        S();
        r10.ak.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x00df, code lost:
    
        if ((!E()) == true) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x00e4, code lost:
    
        if (r10.Y == false) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x00e7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x00ea, code lost:
    
        if (r10.ad == false) goto L191;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x00ed, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x00f0, code lost:
    
        if (r10.z == null) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x00f4, code lost:
    
        if (r10.ay == false) goto L197;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x00f7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x00fa, code lost:
    
        if (r10.ag == false) goto L201;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x00fd, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x00fe, code lost:
    
        G();
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x0102, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0103, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0105, code lost:
    
        r6 = com.facetec.sdk.c.SEVERE_ERROR;
        r0 = new java.lang.StringBuilder("Unknown error: ");
        r0.append(r0.getMessage());
        com.facetec.sdk.t.a(r10, r0, r6, r0.toString(), !com.facetec.sdk.ai.a, com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
        a(com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, (com.facetec.sdk.FaceTecIDScanStatus) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x012d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x012e, code lost:
    
        r10.ap = false;
        B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0134, code lost:
    
        return;
     */
    @Override // com.facetec.sdk.bf, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void onResume() {
        /*
            Method dump skipped, instruction units count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.onResume():void");
    }

    private void G() {
        eb.i();
        if (this.U && !this.G) {
            try {
                this.U = false;
                this.a = cn.c((Activity) this);
                S();
                this.ak.c();
            } catch (Throwable th) {
                com.facetec.sdk.c cVar = com.facetec.sdk.c.SEVERE_ERROR;
                StringBuilder sb = new StringBuilder();
                sb.append(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
                sb.append(": ");
                sb.append(th.getMessage());
                t.a(this, th, cVar, sb.toString(), !ai.a, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
                a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
                return;
            }
        }
        if (this.ad) {
            int i = aT + 55;
            aO = i % 128;
            Object obj = null;
            if (i % 2 == 0) {
                if (!cg.f(this)) {
                    cg.a(this);
                } else {
                    int i2 = aO + 107;
                    aT = i2 % 128;
                    if (i2 % 2 != 0) {
                        a(FaceTecSessionStatus.LOCKED_OUT);
                        int i3 = aO + 41;
                        aT = i3 % 128;
                        if (i3 % 2 != 0) {
                            return;
                        }
                        obj.hashCode();
                        throw null;
                    }
                    a(FaceTecSessionStatus.LOCKED_OUT);
                    obj.hashCode();
                    throw null;
                }
            } else {
                cg.f(this);
                obj.hashCode();
                throw null;
            }
        }
        if (this.f == null || getFragmentManager().findFragmentByTag("RetryFaceScan") == null) {
            if (this.f == null) {
                this.f = cx.q();
            }
            if (this.ad) {
                getFragmentManager().beginTransaction().add(this.aq, this.f, "RetryFaceScan").commitAllowingStateLoss();
            } else {
                getFragmentManager().beginTransaction().replace(this.aq, this.f, "RetryFaceScan").commitAllowingStateLoss();
            }
        } else {
            this.f.e((Context) this, true);
        }
        this.ad = false;
        if (FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            d(new Object[]{this, 0}, oh.a.c(), 565622430, -565622419, oh.a.c(), oh.a.c(), oh.a.c());
        }
        d(1000);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void w() {
        /*
            r11 = this;
            boolean r0 = r11.isFinishing()
            if (r0 != 0) goto Lc1
            com.facetec.sdk.bw r0 = r11.z
            if (r0 != 0) goto Lc
            goto Lc1
        Lc:
            com.facetec.sdk.bw$c r0 = r0.j
            com.facetec.sdk.bw$c r1 = com.facetec.sdk.bw.c.FRONT
            r2 = 0
            r3 = 2
            if (r0 != r1) goto L2c
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 17
            int r1 = r0 % 128
            com.facetec.sdk.bl.aO = r1
            int r0 = r0 % r3
            if (r0 != 0) goto L24
            com.facetec.sdk.da$c r0 = com.facetec.sdk.da.c.FRONT_SIDE
            r11.aL = r0
            goto L38
        L24:
            com.facetec.sdk.da$c r0 = com.facetec.sdk.da.c.FRONT_SIDE
            r11.aL = r0
            r2.hashCode()
            throw r2
        L2c:
            com.facetec.sdk.da$c r0 = com.facetec.sdk.da.c.BACK_SIDE
            r11.aL = r0
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 101
            int r0 = r0 % 128
            com.facetec.sdk.bl.aT = r0
        L38:
            boolean r0 = r11.isFinishing()
            r1 = 0
            if (r0 != 0) goto L72
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 119
            int r4 = r0 % 128
            com.facetec.sdk.bl.aT = r4
            int r0 = r0 % r3
            if (r0 != 0) goto L51
            com.facetec.sdk.bw r0 = r11.z
            r4 = 5
            int r4 = r4 / r1
            if (r0 != 0) goto L56
            goto L72
        L51:
            com.facetec.sdk.bw r0 = r11.z
            if (r0 != 0) goto L56
            goto L72
        L56:
            com.facetec.sdk.cn r0 = r11.a
            com.facetec.sdk.bw r4 = r11.z
            com.facetec.sdk.cn$c r4 = r4.n
            r0.b(r4)
            android.app.FragmentManager r0 = r11.getFragmentManager()
            android.app.FragmentTransaction r0 = r0.beginTransaction()
            com.facetec.sdk.bw r4 = r11.z
            android.app.FragmentTransaction r0 = r0.remove(r4)
            r0.commitAllowingStateLoss()
            r11.z = r2
        L72:
            com.facetec.sdk.da$c r0 = r11.aL
            r2 = 1
            com.facetec.sdk.da r0 = com.facetec.sdk.da.a(r2, r0)
            r11.i = r0
            android.app.FragmentManager r0 = r11.getFragmentManager()
            android.app.FragmentTransaction r0 = r0.beginTransaction()
            int r4 = r11.aq
            com.facetec.sdk.da r5 = r11.i
            java.lang.String r6 = "Results"
            android.app.FragmentTransaction r0 = r0.add(r4, r5, r6)
            r0.commitAllowingStateLoss()
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.a
            com.facetec.sdk.FaceTecCancelButtonCustomization r0 = r0.f123o
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r0 = r0.d
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r4 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM
            if (r0 != r4) goto L9d
            r11.af()
        L9d:
            com.facetec.sdk.bl$$ExternalSyntheticLambda16 r0 = new com.facetec.sdk.bl$$ExternalSyntheticLambda16
            r0.<init>()
            java.lang.Object[] r4 = new java.lang.Object[r3]
            r4[r1] = r11
            r4[r2] = r0
            int r10 = com.facetec.sdk.oh.a.c()
            int r5 = com.facetec.sdk.oh.a.c()
            r6 = -2120258639(0xffffffff819f6bb1, float:-5.8561905E-38)
            r7 = 2120258652(0x7e60945c, float:7.462935E37)
            int r8 = com.facetec.sdk.oh.a.c()
            int r9 = com.facetec.sdk.oh.a.c()
            d(r4, r5, r6, r7, r8, r9, r10)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.w():void");
    }

    public /* synthetic */ byte[] h(String str) {
        aT = (aO + 87) % 128;
        byte[] bArrP = cq.p(str, this.D, "", bj.g(this).getBoolean(as.ab, false));
        int i = aT + 71;
        aO = i % 128;
        if (i % 2 == 0) {
            return bArrP;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void e(final FaceTecIDScanNextStep faceTecIDScanNextStep) {
        aO = (aT + 23) % 128;
        if (this.i != null) {
            this.i.e(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda61
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.f(faceTecIDScanNextStep);
                }
            });
            return;
        }
        int i = aT + 59;
        aO = i % 128;
        if (i % 2 != 0) {
            e(faceTecIDScanNextStep, true);
        } else {
            e(faceTecIDScanNextStep, false);
        }
        this.Y = false;
    }

    public /* synthetic */ void f(final FaceTecIDScanNextStep faceTecIDScanNextStep) {
        da daVar = this.i;
        da daVar2 = this.i;
        Objects.requireNonNull(daVar2);
        daVar.a((Runnable) new au.b(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda42
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.g(faceTecIDScanNextStep);
            }
        }));
        int i = aT + 27;
        aO = i % 128;
        if (i % 2 != 0) {
            int i2 = 55 / 0;
        }
    }

    public /* synthetic */ void g(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        int i;
        if (isFinishing()) {
            i = aT + 1;
        } else {
            e(faceTecIDScanNextStep, false);
            this.Y = false;
            this.i.b(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda50
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.aT();
                }
            });
            i = aT + 7;
        }
        aO = i % 128;
    }

    private static /* synthetic */ Object k(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        aO = (aT + 95) % 128;
        blVar.d(0);
        int i = aO + 5;
        aT = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void y() {
        aT = (aO + 85) % 128;
        e(this.C, true);
        this.Y = true;
        int i = aO + 105;
        aT = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public /* synthetic */ void aR() {
        int i;
        int i2 = aT + 9;
        aO = i2 % 128;
        if (i2 % 2 != 0) {
            N();
            i = 8571;
        } else {
            N();
            i = 1000;
        }
        d(i);
    }

    public /* synthetic */ void aN() {
        int i = aO + 69;
        aT = i % 128;
        Object obj = null;
        if (i % 2 != 0) {
            if (!F() && this.z != null) {
                runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda51
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.aR();
                    }
                });
                return;
            }
            int i2 = aT + 71;
            aO = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        F();
        throw null;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        int i = aT + 33;
        aO = i % 128;
        if (i % 2 != 0) {
            int i2 = 15 / 0;
            if (blVar.F()) {
                return null;
            }
        } else if (blVar.F()) {
            return null;
        }
        if (blVar.z == null) {
            return null;
        }
        blVar.z();
        int i3 = aO + 93;
        aT = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        int i4 = 98 / 0;
        return null;
    }

    public /* synthetic */ void aO() {
        aT = (aO + 75) % 128;
        this.z.h();
        aO = (aT + 63) % 128;
    }

    private void N() {
        aO = (aT + 93) % 128;
        this.ay = false;
        getFragmentManager().beginTransaction().replace(this.aq, this.z, "IDScan").commitAllowingStateLoss();
        this.a.a(this.z.n);
        this.z.a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda53
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.aO();
            }
        }, 100L);
        aT = (aO + 93) % 128;
    }

    private void a(String str) {
        t.a(this, new Throwable("FaceTec SDK has experienced an unexpected camera error."), com.facetec.sdk.c.CAMERA_ERROR, "FaceScan: camera is null unexpectedly. From: ".concat(String.valueOf(str)), true, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
        a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, (FaceTecIDScanStatus) null);
        aO = (aT + 93) % 128;
    }

    private void M() {
        int i;
        aO = (aT + 21) % 128;
        if (F()) {
            i = aO + 87;
        } else {
            this.ag = false;
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            this.J = ck.e(this.aD);
            fragmentTransactionBeginTransaction.setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(this.aq, this.J, "OCRConfirmation").commitAllowingStateLoss();
            d(1000);
            t.c(de.RESULT_OCR);
            i = aO + 97;
        }
        aT = i % 128;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        Object obj = null;
        if (!blVar.F()) {
            blVar.af = false;
            FragmentTransaction fragmentTransactionBeginTransaction = blVar.getFragmentManager().beginTransaction();
            blVar.R = new a();
            fragmentTransactionBeginTransaction.setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(blVar.aq, blVar.R, "AdditionalReview").commitAllowingStateLoss();
            blVar.d(1000);
            t.c(de.RESULT_ADDITIONAL_REVIEW);
            aO = (aT + 85) % 128;
            return null;
        }
        int i = aO + 23;
        aT = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0019, code lost:
    
        if (r5.F() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0020, code lost:
    
        if (r5.F() != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0023, code lost:
    
        r5.ae = false;
        r5.ay = true;
        r1 = r5.getFragmentManager().beginTransaction();
        r5.S = new com.facetec.sdk.bt();
        r1.setCustomAnimations(com.facetec.sdk.R.animator.facetec_no_delay_fade_in, 0).add(r5.aq, r5.S, "IDFeedback").commitAllowingStateLoss();
        r5.d(1000);
        com.facetec.sdk.t.c(com.facetec.sdk.de.RESULT_ID_FEEDBACK);
        r5 = com.facetec.sdk.bl.aT + 125;
        com.facetec.sdk.bl.aO = r5 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        if ((r5 % 2) != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0060, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0061, code lost:
    
        r2.hashCode();
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object r(java.lang.Object[] r5) {
        /*
            r0 = 0
            r5 = r5[r0]
            com.facetec.sdk.bl r5 = (com.facetec.sdk.bl) r5
            int r1 = com.facetec.sdk.bl.aT
            int r1 = r1 + 19
            int r2 = r1 % 128
            com.facetec.sdk.bl.aO = r2
            int r1 = r1 % 2
            r2 = 0
            if (r1 == 0) goto L1c
            boolean r1 = r5.F()
            r3 = 26
            int r3 = r3 / r0
            if (r1 == 0) goto L23
            goto L22
        L1c:
            boolean r1 = r5.F()
            if (r1 == 0) goto L23
        L22:
            return r2
        L23:
            r5.ae = r0
            r1 = 1
            r5.ay = r1
            android.app.FragmentManager r1 = r5.getFragmentManager()
            android.app.FragmentTransaction r1 = r1.beginTransaction()
            com.facetec.sdk.bt r3 = new com.facetec.sdk.bt
            r3.<init>()
            r5.S = r3
            int r3 = com.facetec.sdk.R.animator.facetec_no_delay_fade_in
            android.app.FragmentTransaction r0 = r1.setCustomAnimations(r3, r0)
            int r1 = r5.aq
            com.facetec.sdk.bt r3 = r5.S
            java.lang.String r4 = "IDFeedback"
            android.app.FragmentTransaction r0 = r0.add(r1, r3, r4)
            r0.commitAllowingStateLoss()
            r0 = 1000(0x3e8, float:1.401E-42)
            r5.d(r0)
            com.facetec.sdk.de r5 = com.facetec.sdk.de.RESULT_ID_FEEDBACK
            com.facetec.sdk.t.c(r5)
            int r5 = com.facetec.sdk.bl.aT
            int r5 = r5 + 125
            int r0 = r5 % 128
            com.facetec.sdk.bl.aO = r0
            int r5 = r5 % 2
            if (r5 != 0) goto L61
            return r2
        L61:
            r2.hashCode()
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.r(java.lang.Object[]):java.lang.Object");
    }

    @Override // com.facetec.sdk.bf, android.app.Activity
    protected void onDestroy() {
        aO = (aT + 23) % 128;
        super.onDestroy();
        if (dp.d) {
            dp.a((bl) null);
        }
        eb.a();
        eb.c();
        FaceTecSDK.e = FaceTecSDK.b.NORMAL;
        if (this.H == d.PRE_SESSION_STARTED) {
            cq.j(true);
        } else if (this.H == d.FACESCAN_SESSION_STARTED) {
            aT = (aO + 119) % 128;
            cq.d(true);
        }
        this.H = d.NOT_STARTED;
        if (this.b != null) {
            aT = (aO + 65) % 128;
            this.b.removeCallbacksAndMessages(null);
        }
        cf cfVar = this.N;
        if (cfVar != null) {
            int i = aT + 81;
            aO = i % 128;
            if (i % 2 != 0) {
                cfVar.d();
                int i2 = 14 / 0;
            } else {
                cfVar.d();
            }
        }
        b(true);
        eb.i();
        Z();
        K();
        cu cuVar = this.aJ;
        if (cuVar != null) {
            int i3 = aO + 111;
            aT = i3 % 128;
            if (i3 % 2 != 0) {
                unregisterReceiver(cuVar);
            } else {
                unregisterReceiver(cuVar);
                throw null;
            }
        }
    }

    private void K() {
        aO = (aT + 35) % 128;
        this.e = null;
        this.j = null;
        this.f = null;
        this.i = null;
        this.J = null;
        this.R = null;
        this.S = null;
        int i = aO + 15;
        aT = i % 128;
        if (i % 2 == 0) {
            int i2 = 68 / 0;
        }
    }

    private void b(boolean z) {
        ai aiVar;
        synchronized (this.aH) {
            aiVar = this.ak;
            this.ak = null;
        }
        if (aiVar != null) {
            t.c(this, com.facetec.sdk.c.SESSION_CAMERA_CLEANUP_CALLED, (String) null, (Throwable) null);
            aiVar.c(z);
        }
    }

    public void P() throws Throwable {
        Object[] objArrB$34ff007e;
        Object objD = al.d(1606058502);
        if (objD == null) {
            char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            int capsMode = TextUtils.getCapsMode("", 0, 0);
            byte b = (byte) (-1);
            Object[] objArr = new Object[1];
            aW(b, (byte) (b + 1), (byte) $$a.length, objArr);
            objD = al.c(keyRepeatTimeout, (jElapsedRealtimeNanos > 0L ? 1 : (jElapsedRealtimeNanos == 0L ? 0 : -1)) + 1057, capsMode + 23, -128583426, false, (String) objArr[0], null);
        }
        long j = ((Field) objD).getLong(null);
        Object[] objArr2 = new Object[1];
        aX(null, null, (ViewConfiguration.getJumpTapTimeout() >> 16) + 127, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr2);
        Class<?> cls = Class.forName((String) objArr2[0]);
        Object[] objArr3 = new Object[1];
        aX(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr3);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr3[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(1605134981);
        if (objD2 == null) {
            char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
            int iArgb = Color.argb(0, 0, 0, 0);
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0');
            byte b2 = (byte) (-1);
            byte b3 = (byte) (b2 + 1);
            Object[] objArr4 = new Object[1];
            aW(b2, b3, (byte) (b3 + 3), objArr4);
            objD2 = al.c(cLastIndexOf, iArgb + 1058, iIndexOf + 24, -129822595, false, (String) objArr4[0], null);
        }
        if (j == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD3 = al.d(1603287939);
            if (objD3 == null) {
                char c2 = (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) - 1);
                int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0);
                int iResolveSize = View.resolveSize(0, 0);
                byte b4 = (byte) (-1);
                byte b5 = (byte) (b4 + 1);
                Object[] objArr5 = new Object[1];
                aW(b4, b5, (byte) (b5 + 1), objArr5);
                objD3 = al.c(c2, 1057 - iIndexOf2, 23 - iResolveSize, -125877893, false, (String) objArr5[0], null);
            }
            Object[] objArr6 = (Object[]) ((Field) objD3).get(null);
            objArrB$34ff007e = new Object[]{(String[]) objArr6[0], new int[1], new int[]{((int[]) objArr6[2])[0]}, new int[]{((int[]) objArr6[3])[0]}};
            int i = ~System.identityHashCode(this);
            int i2 = ((((((~(r0 | (-408977873))) | r5) * 590) - 1610937687) + ((((~((-1192191504) | i)) | 1175142919) | (~(426026456 | i))) * (-1180))) + (((~(i | 1192191503)) | (~((-426026457) | i))) * 590)) - 1763436071;
            int i3 = i2 ^ (i2 << 13);
            int i4 = i3 ^ (i3 >>> 17);
            ((int[]) objArrB$34ff007e[1])[0] = i4 ^ (i4 << 5);
            aT = (aO + 59) % 128;
        } else {
            Object[] objArr7 = new Object[1];
            aX(null, null, (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 127, "\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0096\u0082\u0081\u008f\u0087\u0081\u0095\u0081\u0094", objArr7);
            Class<?> cls2 = Class.forName((String) objArr7[0]);
            Object[] objArr8 = new Object[1];
            aX(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0'), "\u008c\u0083\u0085\u008e\u0098\u0088\u0081\u0097\u008a\u008b\u0086\u008b\u0082\u008c\u0083\u0086", objArr8);
            int iIntValue = ((Integer) cls2.getMethod((String) objArr8[0], Object.class).invoke(null, this)).intValue();
            try {
                Object[] objArr9 = {-995461662};
                Object objD4 = al.d(-583417224);
                if (objD4 == null) {
                    objD4 = al.c((char) (ViewConfiguration.getFadingEdgeLength() >> 16), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1036, 22 - TextUtils.indexOf("", "", 0), 2060892288, false, null, new Class[]{Integer.TYPE});
                }
                objArrB$34ff007e = ev.b$34ff007e(iIntValue, ((Constructor) objD4).newInstance(objArr9));
                Object objD5 = al.d(1603287939);
                if (objD5 == null) {
                    char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                    int defaultSize = View.getDefaultSize(0, 0);
                    int iNormalizeMetaState = KeyEvent.normalizeMetaState(0);
                    byte b6 = (byte) (-1);
                    byte b7 = (byte) (b6 + 1);
                    Object[] objArr10 = new Object[1];
                    aW(b6, b7, (byte) (b7 + 1), objArr10);
                    objD5 = al.c(absoluteGravity, 1058 - defaultSize, iNormalizeMetaState + 23, -125877893, false, (String) objArr10[0], null);
                }
                ((Field) objD5).set(null, objArrB$34ff007e);
                try {
                    Object[] objArr11 = new Object[1];
                    aX(null, null, Color.red(0) + 127, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr11);
                    Class<?> cls3 = Class.forName((String) objArr11[0]);
                    Object[] objArr12 = new Object[1];
                    aX(null, null, 126 - TextUtils.lastIndexOf("", '0', 0), "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr12);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr12[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(1605134981);
                    if (objD6 == null) {
                        char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int iIndexOf3 = TextUtils.indexOf("", "", 0, 0);
                        int fadingEdgeLength = ViewConfiguration.getFadingEdgeLength();
                        byte b8 = (byte) (-1);
                        byte b9 = (byte) (b8 + 1);
                        Object[] objArr13 = new Object[1];
                        aW(b8, b9, (byte) (b9 + 3), objArr13);
                        objD6 = al.c(scrollDefaultDelay, iIndexOf3 + 1058, (fadingEdgeLength >> 16) + 23, -129822595, false, (String) objArr13[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(1606058502);
                    if (objD7 == null) {
                        char cBlue = (char) Color.blue(0);
                        int maxKeyCode = KeyEvent.getMaxKeyCode();
                        int packedPositionType = ExpandableListView.getPackedPositionType(0L);
                        byte b10 = (byte) (-1);
                        Object[] objArr14 = new Object[1];
                        aW(b10, (byte) (b10 + 1), (byte) $$a.length, objArr14);
                        objD7 = al.c(cBlue, 1058 - (maxKeyCode >> 16), 23 - packedPositionType, -128583426, false, (String) objArr14[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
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
        Object obj = objArrB$34ff007e[2];
        int i5 = ((int[]) obj)[0];
        Object obj2 = objArrB$34ff007e[3];
        int i6 = ((int[]) obj2)[0];
        if (i6 == i5) {
            int i7 = ((int[]) objArrB$34ff007e[1])[0];
            Object[] objArr15 = {(String[]) objArrB$34ff007e[0], new int[1], new int[]{((int[]) obj)[0]}, new int[]{((int[]) obj2)[0]}};
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i8 = i7 + ((((-167790692) | iElapsedRealtime) * (-627)) - 1666370900) + (((~((-896770949) | iElapsedRealtime)) | 721447011) * (-627)) + (((~((~iElapsedRealtime) | 896770948)) | (~(721447011 | iElapsedRealtime))) * 627);
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr15[1])[0] = i10 ^ (i10 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = (String[]) objArrB$34ff007e[0];
        if (strArr != null) {
            aT = (aO + 93) % 128;
            for (String str : strArr) {
                arrayList.add(str);
            }
        }
        long j2 = i5 ^ i6;
        int i11 = aO;
        aT = (i11 + 117) % 128;
        aT = (i11 + 15) % 128;
        try {
            Object[] objArr16 = {Long.valueOf(j2 ^ (-2289555565514326016L)), -533078694L};
            byte[] bArr = $$d;
            byte b11 = bArr[9];
            byte b12 = (byte) (b11 - 1);
            Object[] objArr17 = new Object[1];
            aY(b11, b12, b12, objArr17);
            Class<?> cls4 = Class.forName((String) objArr17[0]);
            byte b13 = bArr[9];
            byte b14 = (byte) (b13 - 1);
            byte b15 = b13;
            Object[] objArr18 = new Object[1];
            aY(b14, b15, b15, objArr18);
            cls4.getMethod((String) objArr18[0], Long.TYPE, Long.TYPE).invoke(null, objArr16);
            int i12 = ((int[]) objArrB$34ff007e[1])[0];
            Object[] objArr19 = {(String[]) objArrB$34ff007e[0], new int[1], new int[]{((int[]) objArrB$34ff007e[2])[0]}, new int[]{((int[]) objArrB$34ff007e[3])[0]}};
            int iMyPid = Process.myPid();
            int i13 = ~iMyPid;
            int i14 = ~(778785709 | i13);
            int i15 = i12 + ((((~(839432250 | i13)) | 207831941) * (-1188)) - 452639191) + (((~(iMyPid | (-839432251))) | 207831941 | i14) * 594) + (((~((-839432251) | i13)) | 268478482 | i14) * 594);
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            ((int[]) objArr19[1])[0] = i17 ^ (i17 << 5);
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th2;
        }
    }

    public /* synthetic */ void aQ() {
        aO = (aT + 119) % 128;
        this.y.animate().alpha(0.0f).setDuration(500L).setListener(null).start();
        aO = (aT + 41) % 128;
    }

    public void R() {
        int i = aO;
        int i2 = i + 43;
        aT = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (this.aI) {
            this.aI = false;
            runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda29
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.aQ();
                }
            });
            return;
        }
        int i3 = i + 111;
        aT = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x002f, code lost:
    
        if (r4.ak == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0034, code lost:
    
        if (r4.ak == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0036, code lost:
    
        com.facetec.sdk.bl.aO = (r2 + 103) % 128;
        a("Transition in Main Interface");
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0041, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0042, code lost:
    
        r4.ak.d(new com.facetec.sdk.bl$$ExternalSyntheticLambda44(r4));
        com.facetec.sdk.bl.aO = (com.facetec.sdk.bl.aT + 31) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void aJ() {
        /*
            r4 = this;
            com.facetec.sdk.bf$e r0 = r4.a()
            com.facetec.sdk.bf$e r1 = com.facetec.sdk.bf.e.GRANTED
            if (r0 != r1) goto L5c
            boolean r0 = r4.g
            if (r0 == 0) goto Ld
            goto L5c
        Ld:
            android.widget.RelativeLayout r0 = r4.av
            r1 = 0
            r0.setVisibility(r1)
            android.widget.RelativeLayout r0 = r4.av
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.setAlpha(r2)
            boolean r0 = r4.aI
            if (r0 == 0) goto L54
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 43
            int r2 = r0 % 128
            com.facetec.sdk.bl.aT = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L32
            com.facetec.sdk.ai r0 = r4.ak
            r3 = 34
            int r3 = r3 / r1
            if (r0 != 0) goto L42
            goto L36
        L32:
            com.facetec.sdk.ai r0 = r4.ak
            if (r0 != 0) goto L42
        L36:
            int r2 = r2 + 103
            int r2 = r2 % 128
            com.facetec.sdk.bl.aO = r2
            java.lang.String r0 = "Transition in Main Interface"
            r4.a(r0)
            return
        L42:
            com.facetec.sdk.ai r0 = r4.ak
            com.facetec.sdk.bl$$ExternalSyntheticLambda44 r1 = new com.facetec.sdk.bl$$ExternalSyntheticLambda44
            r1.<init>()
            r0.d(r1)
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 31
            int r0 = r0 % 128
            com.facetec.sdk.bl.aO = r0
        L54:
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 69
            int r0 = r0 % 128
            com.facetec.sdk.bl.aO = r0
        L5c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.aJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void aI() {
        /*
            r11 = this;
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 65
            int r1 = r0 % 128
            com.facetec.sdk.bl.aO = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 0
            if (r0 == 0) goto L17
            boolean r0 = r11.E()
            r3 = 32
            int r3 = r3 / r2
            if (r0 == 0) goto L26
            goto L1d
        L17:
            boolean r0 = r11.E()
            if (r0 == 0) goto L26
        L1d:
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 29
        L21:
            int r0 = r0 % 128
            com.facetec.sdk.bl.aT = r0
            return
        L26:
            android.view.View r0 = r11.ao
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r3 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r0 = r0.alpha(r3)
            r3 = 500(0x1f4, double:2.47E-321)
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r3)
            r3 = 0
            android.view.ViewPropertyAnimator r0 = r0.setListener(r3)
            com.facetec.sdk.bl$$ExternalSyntheticLambda37 r3 = new com.facetec.sdk.bl$$ExternalSyntheticLambda37
            r3.<init>()
            android.view.ViewPropertyAnimator r0 = r0.withEndAction(r3)
            r0.start()
            boolean r0 = r11.g
            if (r0 != 0) goto L80
            int r0 = com.facetec.sdk.bl.aT
            r3 = 1
            int r0 = r0 + r3
            int r0 = r0 % 128
            com.facetec.sdk.bl.aO = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r4[r2] = r11
            r4[r3] = r0
            int r10 = com.facetec.sdk.oh.a.c()
            int r5 = com.facetec.sdk.oh.a.c()
            r6 = 565622430(0x21b6b69e, float:1.2381138E-18)
            r7 = -565622419(0xffffffffde49496d, float:-3.626061E18)
            int r8 = com.facetec.sdk.oh.a.c()
            int r9 = com.facetec.sdk.oh.a.c()
            d(r4, r5, r6, r7, r8, r9, r10)
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 39
            int r0 = r0 % 128
            com.facetec.sdk.bl.aT = r0
        L80:
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 95
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.aI():void");
    }

    private void Q() {
        ai aiVar;
        Runnable runnable;
        synchronized (this) {
            bf.e eVarA = a();
            cq.b();
            if (FaceTecSDK.a.enableOfficialIDPhoto) {
                cq.W();
                aT = (aO + 57) % 128;
            }
            cf cfVar = this.N;
            cfVar.e = cfVar.a();
            if (cfVar.e > 0.70000005f) {
                cfVar.d = true;
                cfVar.d(cfVar.e, 0.6f, 0);
                aO = (aT + 125) % 128;
            }
            if (eVarA == bf.e.GRANTED && !this.g) {
                if (this.ak == null) {
                    int i = aO + 11;
                    aT = i % 128;
                    if (i % 2 != 0) {
                        a("Begin Verification");
                        return;
                    } else {
                        a("Begin Verification");
                        int i2 = 16 / 0;
                        return;
                    }
                }
                this.aI = true;
                try {
                    if (this.ai) {
                        int i3 = aT + 119;
                        aO = i3 % 128;
                        if (i3 % 2 != 0) {
                            this.av.setVisibility(1);
                            aiVar = this.ak;
                            runnable = new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda40
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.aK();
                                }
                            };
                        } else {
                            this.av.setVisibility(0);
                            aiVar = this.ak;
                            runnable = new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda40
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.f$0.aK();
                                }
                            };
                        }
                        aiVar.d(runnable);
                    }
                } catch (Exception unused) {
                }
                this.ak.c();
                aO = (aT + 37) % 128;
            }
            t.d = bj.c();
            t.a = 0;
            this.j = bx.e(eVarA, this.g);
            getFragmentManager().beginTransaction().replace(this.aq, this.j, "PreEnroll").commitAllowingStateLoss();
        }
    }

    public /* synthetic */ void aK() {
        aO = (aT + 23) % 128;
        R();
        aT = (aO + 35) % 128;
    }

    private void O() {
        float f;
        synchronized (this) {
            if (E()) {
                return;
            }
            if (this.ak == null) {
                a("Start FaceScan");
                aT = (aO + 81) % 128;
                return;
            }
            ImageView imageView = this.f141x;
            if (imageView != null) {
                imageView.setEnabled(false);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda54
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.aL();
                    }
                }, 800L);
                aO = (aT + 45) % 128;
            }
            this.ak.c();
            if (FaceTecSDK.b()) {
                aO = (aT + 125) % 128;
                cf cfVar = this.N;
                if (!cfVar.a) {
                    cfVar.a = true;
                    cfVar.d = false;
                    cfVar.c = false;
                    float fA = cfVar.g.a();
                    if (cfVar.g.e) {
                        int i = aT + 103;
                        aO = i % 128;
                        if (i % 2 != 0) {
                            int i2 = 16 / 0;
                        }
                        f = 0.55f;
                    } else {
                        f = 0.8f;
                    }
                    cfVar.d(fA, f, 0);
                }
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            if (this.j == null && this.f == null) {
                fragmentTransactionBeginTransaction.setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).replace(this.aq, this.e, "FaceScan").commitAllowingStateLoss();
            } else {
                fragmentTransactionBeginTransaction.replace(this.aq, this.e, "FaceScan").commitAllowingStateLoss();
                this.j = null;
                this.f = null;
            }
            eb.e(this);
        }
    }

    public /* synthetic */ void aL() {
        aT = (aO + 101) % 128;
        ImageView imageView = this.f141x;
        if (imageView != null) {
            imageView.setEnabled(true);
            aT = (aO + 37) % 128;
        }
    }

    private void a(boolean z) throws NullPointerException {
        int i = aT + 45;
        aO = i % 128;
        if (i % 2 != 0) {
            d(new Object[]{this, Boolean.valueOf(z)}, oh.a.c(), -612370324, 612370324, oh.a.c(), oh.a.c(), oh.a.c());
        } else {
            d(new Object[]{this, Boolean.valueOf(z)}, oh.a.c(), -612370324, 612370324, oh.a.c(), oh.a.c(), oh.a.c());
        }
        this.a.c = true;
        this.a.n();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00ac A[Catch: all -> 0x00bb, TRY_LEAVE, TryCatch #2 {, blocks: (B:63:0x0001, B:65:0x0009, B:69:0x000f, B:73:0x001a, B:75:0x001f, B:78:0x0024, B:80:0x002c, B:82:0x0037, B:92:0x0079, B:87:0x0041, B:88:0x0042, B:89:0x0048, B:91:0x004e, B:95:0x0086, B:98:0x0093, B:100:0x009e, B:109:0x00ac, B:106:0x00a7, B:107:0x00a8, B:84:0x003e, B:102:0x00a2), top: B:119:0x0001, inners: #0, #1 }] */
    @Override // com.facetec.sdk.bf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void e(boolean r12) {
        /*
            r11 = this;
            monitor-enter(r11)
            boolean r0 = r11.at     // Catch: java.lang.Throwable -> Lbb
            r1 = 1
            r0 = r0 ^ r1
            r2 = 2
            r3 = 0
            if (r0 == 0) goto L93
            boolean r0 = r11.U     // Catch: java.lang.Throwable -> Lbb
            if (r0 == 0) goto Lf
            monitor-exit(r11)
            return
        Lf:
            r11.U = r1     // Catch: java.lang.Throwable -> Lbb
            com.facetec.sdk.ai.e(r12)     // Catch: java.lang.Throwable -> Lbb
            boolean r12 = r11.T     // Catch: java.lang.Throwable -> Lbb
            if (r12 == 0) goto L1a
            monitor-exit(r11)
            return
        L1a:
            boolean r12 = r11.at     // Catch: java.lang.Throwable -> Lbb
            r0 = 0
            if (r12 != 0) goto L86
            boolean r12 = r11.g     // Catch: java.lang.Throwable -> Lbb
            if (r12 == 0) goto L24
            goto L86
        L24:
            com.facetec.sdk.bf$e r12 = r11.a()     // Catch: java.lang.Throwable -> Lbb
            com.facetec.sdk.bf$e r4 = com.facetec.sdk.bf.e.GRANTED     // Catch: java.lang.Throwable -> Lbb
            if (r12 == r4) goto L48
            int r12 = com.facetec.sdk.bl.aT     // Catch: java.lang.Throwable -> Lbb
            int r12 = r12 + 41
            int r1 = r12 % 128
            com.facetec.sdk.bl.aO = r1     // Catch: java.lang.Throwable -> Lbb
            int r12 = r12 % r2
            if (r12 == 0) goto L42
            com.facetec.sdk.FaceTecSessionStatus r12 = com.facetec.sdk.FaceTecSessionStatus.CONTEXT_SWITCH     // Catch: java.lang.Throwable -> Lbb
            r11.a(r12, r0)     // Catch: java.lang.Throwable -> Lbb
            r12 = 46
            int r12 = r12 / r3
            goto L79
        L40:
            r12 = move-exception
            throw r12     // Catch: java.lang.Throwable -> Lbb
        L42:
            com.facetec.sdk.FaceTecSessionStatus r12 = com.facetec.sdk.FaceTecSessionStatus.CONTEXT_SWITCH     // Catch: java.lang.Throwable -> Lbb
            r11.a(r12, r0)     // Catch: java.lang.Throwable -> Lbb
            goto L79
        L48:
            boolean r12 = r11.E()     // Catch: java.lang.Throwable -> Lbb
            if (r12 != 0) goto L79
            r11.h(r1)     // Catch: java.lang.Throwable -> Lbb
            com.facetec.sdk.t$b r12 = com.facetec.sdk.t.b.SESSION_CONTEXT_SWITCH     // Catch: java.lang.Throwable -> Lbb
            r11.e(r12)     // Catch: java.lang.Throwable -> Lbb
            java.lang.Object[] r4 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> Lbb
            r4[r3] = r11     // Catch: java.lang.Throwable -> Lbb
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r3)     // Catch: java.lang.Throwable -> Lbb
            r4[r1] = r12     // Catch: java.lang.Throwable -> Lbb
            int r10 = com.facetec.sdk.oh.a.c()     // Catch: java.lang.Throwable -> Lbb
            int r5 = com.facetec.sdk.oh.a.c()     // Catch: java.lang.Throwable -> Lbb
            r6 = -612370324(0xffffffffdb7ff86c, float:-7.204926E16)
            r7 = 612370324(0x24800794, float:5.552399E-17)
            int r8 = com.facetec.sdk.oh.a.c()     // Catch: java.lang.Throwable -> Lbb
            int r9 = com.facetec.sdk.oh.a.c()     // Catch: java.lang.Throwable -> Lbb
            d(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> Lbb
        L79:
            com.facetec.sdk.c r12 = com.facetec.sdk.c.NON_FATAL_ERROR     // Catch: java.lang.Throwable -> Lbb
            com.facetec.sdk.FaceTecSessionStatus r1 = com.facetec.sdk.FaceTecSessionStatus.CONTEXT_SWITCH     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lbb
            com.facetec.sdk.t.c(r11, r12, r1, r0)     // Catch: java.lang.Throwable -> Lbb
            monitor-exit(r11)
            return
        L86:
            com.facetec.sdk.c r12 = com.facetec.sdk.c.NON_FATAL_ERROR     // Catch: java.lang.Throwable -> Lbb
            com.facetec.sdk.FaceTecIDScanStatus r1 = com.facetec.sdk.FaceTecIDScanStatus.CONTEXT_SWITCH     // Catch: java.lang.Throwable -> Lbb
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lbb
            com.facetec.sdk.t.c(r11, r12, r1, r0)     // Catch: java.lang.Throwable -> Lbb
            monitor-exit(r11)
            return
        L93:
            int r12 = com.facetec.sdk.bl.aO     // Catch: java.lang.Throwable -> Lbb
            int r12 = r12 + 91
            int r0 = r12 % 128
            com.facetec.sdk.bl.aT = r0     // Catch: java.lang.Throwable -> Lbb
            int r12 = r12 % r2
            if (r12 != 0) goto La8
            com.facetec.sdk.bw r12 = r11.z     // Catch: java.lang.Throwable -> Lbb
            r0 = 22
            int r0 = r0 / r3
            if (r12 == 0) goto Lb9
            goto Lac
        La6:
            r12 = move-exception
            throw r12     // Catch: java.lang.Throwable -> Lbb
        La8:
            com.facetec.sdk.bw r12 = r11.z     // Catch: java.lang.Throwable -> Lbb
            if (r12 == 0) goto Lb9
        Lac:
            com.facetec.sdk.bw r12 = r11.z     // Catch: java.lang.Throwable -> Lbb
            r12.j()     // Catch: java.lang.Throwable -> Lbb
            int r12 = com.facetec.sdk.bl.aO     // Catch: java.lang.Throwable -> Lbb
            int r12 = r12 + 63
            int r12 = r12 % 128
            com.facetec.sdk.bl.aT = r12     // Catch: java.lang.Throwable -> Lbb
        Lb9:
            monitor-exit(r11)
            return
        Lbb:
            r12 = move-exception
            monitor-exit(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.e(boolean):void");
    }

    @Override // com.facetec.sdk.bf
    final void p() {
        int i;
        if (this.g) {
            d(FaceTecIDScanStatus.CAMERA_PERMISSION_DENIED);
            i = aO + 85;
        } else {
            e(FaceTecSessionStatus.CAMERA_PERMISSION_DENIED);
            i = aO + 25;
        }
        aT = i % 128;
    }

    public /* synthetic */ void aH() {
        aT = (aO + 39) % 128;
        getFragmentManager().beginTransaction().replace(this.aq, this.i, "Results").addToBackStack("zoom").commitAllowingStateLoss();
        int i = aO + 21;
        aT = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.facetec.sdk.bf
    final void e() {
        synchronized (this) {
            ai aiVar = this.ak;
            if (aiVar != null) {
                aiVar.e();
            }
            cq.h();
            if (FaceTecSessionActivity.e != null) {
                this.i = da.a(false, this.aL);
                if (FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
                    int i = aT + 77;
                    aO = i % 128;
                    if (i % 2 != 0) {
                        af();
                        int i2 = 24 / 0;
                    } else {
                        af();
                    }
                }
                this.e.a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda67
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.aH();
                    }
                }, 400L);
                aO = (aT + 19) % 128;
            }
        }
    }

    @Override // com.facetec.sdk.bf
    final void c() {
        synchronized (this) {
            ax.a(this);
            e(t.b.USER_WAS_SUCCESSFUL);
            cq.L(as.ah, ((PowerManager) getSystemService("power")).isPowerSaveMode());
            d(new Object[]{this}, oh.a.c(), 1884737398, -1884737390, oh.a.c(), oh.a.c(), oh.a.c());
            try {
                cg.e(this);
                aO = (aT + 49) % 128;
            } catch (Throwable th) {
                t.c(this, com.facetec.sdk.c.LOG_SUCCESSFUL_ENROLLMENT_ERROR, th.getMessage(), th);
            }
            this.T = true;
            this.X = true;
            if (FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
                aO = (aT + 71) % 128;
                eb.b(this, eb.c.UPLOADING);
            }
            try {
                Y();
                int i = aT + 81;
                aO = i % 128;
                if (i % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            } catch (Throwable th2) {
                t.a(this, th2, com.facetec.sdk.c.ASYNC_FACE_SCAN_SUCCESS_TASK_ERROR, th2.getMessage(), true, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
                a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
            }
        }
    }

    private static /* synthetic */ Object o(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        aO = (aT + 65) % 128;
        blVar.G();
        int i = aT + 91;
        aO = i % 128;
        if (i % 2 == 0) {
            return null;
        }
        int i2 = 99 / 0;
        return null;
    }

    @Override // com.facetec.sdk.bf
    final void i() {
        synchronized (this) {
            aO = (aT + 113) % 128;
            e(t.b.USER_FAILED);
            d(new Object[]{this}, oh.a.c(), 1884737398, -1884737390, oh.a.c(), oh.a.c(), oh.a.c());
            try {
                a(true);
                this.f = cx.q();
                this.e.a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.aF();
                    }
                }, 400L);
                int i = aT + 1;
                aO = i % 128;
                if (i % 2 != 0) {
                    int i2 = 36 / 0;
                }
            } catch (Throwable th) {
                com.facetec.sdk.c cVar = com.facetec.sdk.c.SEVERE_ERROR;
                StringBuilder sb = new StringBuilder();
                sb.append(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
                sb.append(": ");
                sb.append(th.getMessage());
                t.a(this, th, cVar, sb.toString(), true, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
                a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0034, code lost:
    
        if ((!r4.at) != false) goto L44;
     */
    @Override // com.facetec.sdk.bf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void t() {
        /*
            r4 = this;
            monitor-enter(r4)
            int r0 = com.facetec.sdk.bl.aT     // Catch: java.lang.Throwable -> L74
            int r0 = r0 + 3
            int r1 = r0 % 128
            com.facetec.sdk.bl.aO = r1     // Catch: java.lang.Throwable -> L74
            int r0 = r0 % 2
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L22
            r4.h(r1)     // Catch: java.lang.Throwable -> L74
            com.facetec.sdk.c r0 = com.facetec.sdk.c.NON_FATAL_ERROR     // Catch: java.lang.Throwable -> L74
            com.facetec.sdk.FaceTecIDScanStatus r1 = com.facetec.sdk.FaceTecIDScanStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch: java.lang.Throwable -> L74
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L74
            com.facetec.sdk.t.c(r4, r0, r1, r2)     // Catch: java.lang.Throwable -> L74
            boolean r0 = r4.at     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L36
            goto L3d
        L22:
            r0 = 0
            r4.h(r0)     // Catch: java.lang.Throwable -> L74
            com.facetec.sdk.c r0 = com.facetec.sdk.c.NON_FATAL_ERROR     // Catch: java.lang.Throwable -> L74
            com.facetec.sdk.FaceTecIDScanStatus r3 = com.facetec.sdk.FaceTecIDScanStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch: java.lang.Throwable -> L74
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L74
            com.facetec.sdk.t.c(r4, r0, r3, r2)     // Catch: java.lang.Throwable -> L74
            boolean r0 = r4.at     // Catch: java.lang.Throwable -> L74
            r0 = r0 ^ r1
            if (r0 == 0) goto L3d
        L36:
            com.facetec.sdk.FaceTecSessionStatus r0 = com.facetec.sdk.FaceTecSessionStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch: java.lang.Throwable -> L74
            r4.a(r0, r2)     // Catch: java.lang.Throwable -> L74
            monitor-exit(r4)
            return
        L3d:
            boolean r0 = r4.g     // Catch: java.lang.Throwable -> L74
            if (r0 == 0) goto L5f
            int r0 = com.facetec.sdk.bl.aT     // Catch: java.lang.Throwable -> L74
            int r0 = r0 + 105
            int r1 = r0 % 128
            com.facetec.sdk.bl.aO = r1     // Catch: java.lang.Throwable -> L74
            int r0 = r0 % 2
            if (r0 != 0) goto L54
            com.facetec.sdk.FaceTecIDScanStatus r0 = com.facetec.sdk.FaceTecIDScanStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch: java.lang.Throwable -> L74
            r4.a(r2, r0)     // Catch: java.lang.Throwable -> L74
            monitor-exit(r4)
            return
        L54:
            com.facetec.sdk.FaceTecIDScanStatus r0 = com.facetec.sdk.FaceTecIDScanStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch: java.lang.Throwable -> L74
            r4.a(r2, r0)     // Catch: java.lang.Throwable -> L74
            r2.hashCode()     // Catch: java.lang.Throwable -> L5d
            throw r2     // Catch: java.lang.Throwable -> L5d
        L5d:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L74
        L5f:
            com.facetec.sdk.FaceTecSessionResult r0 = r4.B     // Catch: java.lang.Throwable -> L74
            com.facetec.sdk.FaceTecSessionStatus r0 = r0.getStatus()     // Catch: java.lang.Throwable -> L74
            com.facetec.sdk.FaceTecIDScanStatus r1 = com.facetec.sdk.FaceTecIDScanStatus.LANDSCAPE_MODE_NOT_ALLOWED     // Catch: java.lang.Throwable -> L74
            r4.a(r0, r1)     // Catch: java.lang.Throwable -> L74
            int r0 = com.facetec.sdk.bl.aT     // Catch: java.lang.Throwable -> L74
            int r0 = r0 + 117
            int r0 = r0 % 128
            com.facetec.sdk.bl.aO = r0     // Catch: java.lang.Throwable -> L74
            monitor-exit(r4)
            return
        L74:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.t():void");
    }

    private void a(FaceTecSessionStatus faceTecSessionStatus) {
        synchronized (this) {
            aT = (aO + 13) % 128;
            a(faceTecSessionStatus, (FaceTecIDScanStatus) null);
            int i = aO + 93;
            aT = i % 128;
            if (i % 2 == 0) {
                int i2 = 72 / 0;
            }
        }
    }

    final void e(FaceTecSessionStatus faceTecSessionStatus) {
        int i = aT + 37;
        aO = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            e(faceTecSessionStatus, (FaceTecIDScanStatus) null);
        } else {
            e(faceTecSessionStatus, (FaceTecIDScanStatus) null);
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        FaceTecIDScanStatus faceTecIDScanStatus = (FaceTecIDScanStatus) objArr[1];
        aO = (aT + 1) % 128;
        blVar.e(FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY, faceTecIDScanStatus);
        int i = aO + 121;
        aT = i % 128;
        if (i % 2 != 0) {
            return null;
        }
        throw null;
    }

    public /* synthetic */ void aD() {
        aT = (aO + 33) % 128;
        b(false);
        int i = aO + 7;
        aT = i % 128;
        if (i % 2 == 0) {
            int i2 = 10 / 0;
        }
    }

    public /* synthetic */ void aE() {
        int i = aT;
        aO = (i + 67) % 128;
        m mVar = this.f140o;
        if (mVar != null) {
            aO = (i + 77) % 128;
            mVar.c();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0046 A[Catch: all -> 0x01a3, TryCatch #2 {, blocks: (B:118:0x0001, B:120:0x000d, B:123:0x0019, B:125:0x002d, B:127:0x0038, B:136:0x0046, B:138:0x004a, B:140:0x004e, B:142:0x0063, B:143:0x0072, B:160:0x00d5, B:167:0x010b, B:173:0x0124, B:174:0x0132, B:177:0x0137, B:179:0x0141, B:181:0x0149, B:184:0x0157, B:186:0x015b, B:188:0x0165, B:198:0x017a, B:196:0x0177, B:200:0x017e, B:203:0x0183, B:205:0x0187, B:208:0x0193, B:210:0x0197, B:213:0x019c, B:183:0x0153, B:172:0x0121, B:133:0x0041, B:134:0x0042, B:144:0x007f, B:146:0x0083, B:148:0x0087, B:150:0x008b, B:152:0x00a0, B:156:0x00af, B:158:0x00ba, B:159:0x00c9, B:153:0x00a3, B:155:0x00ad, B:161:0x00dc, B:165:0x00ef, B:168:0x0113, B:169:0x011d, B:164:0x00e7, B:129:0x003c, B:192:0x0172), top: B:225:0x0001, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x007f A[Catch: all -> 0x01a3, TryCatch #2 {, blocks: (B:118:0x0001, B:120:0x000d, B:123:0x0019, B:125:0x002d, B:127:0x0038, B:136:0x0046, B:138:0x004a, B:140:0x004e, B:142:0x0063, B:143:0x0072, B:160:0x00d5, B:167:0x010b, B:173:0x0124, B:174:0x0132, B:177:0x0137, B:179:0x0141, B:181:0x0149, B:184:0x0157, B:186:0x015b, B:188:0x0165, B:198:0x017a, B:196:0x0177, B:200:0x017e, B:203:0x0183, B:205:0x0187, B:208:0x0193, B:210:0x0197, B:213:0x019c, B:183:0x0153, B:172:0x0121, B:133:0x0041, B:134:0x0042, B:144:0x007f, B:146:0x0083, B:148:0x0087, B:150:0x008b, B:152:0x00a0, B:156:0x00af, B:158:0x00ba, B:159:0x00c9, B:153:0x00a3, B:155:0x00ad, B:161:0x00dc, B:165:0x00ef, B:168:0x0113, B:169:0x011d, B:164:0x00e7, B:129:0x003c, B:192:0x0172), top: B:225:0x0001, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x017a A[Catch: all -> 0x01a3, TryCatch #2 {, blocks: (B:118:0x0001, B:120:0x000d, B:123:0x0019, B:125:0x002d, B:127:0x0038, B:136:0x0046, B:138:0x004a, B:140:0x004e, B:142:0x0063, B:143:0x0072, B:160:0x00d5, B:167:0x010b, B:173:0x0124, B:174:0x0132, B:177:0x0137, B:179:0x0141, B:181:0x0149, B:184:0x0157, B:186:0x015b, B:188:0x0165, B:198:0x017a, B:196:0x0177, B:200:0x017e, B:203:0x0183, B:205:0x0187, B:208:0x0193, B:210:0x0197, B:213:0x019c, B:183:0x0153, B:172:0x0121, B:133:0x0041, B:134:0x0042, B:144:0x007f, B:146:0x0083, B:148:0x0087, B:150:0x008b, B:152:0x00a0, B:156:0x00af, B:158:0x00ba, B:159:0x00c9, B:153:0x00a3, B:155:0x00ad, B:161:0x00dc, B:165:0x00ef, B:168:0x0113, B:169:0x011d, B:164:0x00e7, B:129:0x003c, B:192:0x0172), top: B:225:0x0001, inners: #0, #1, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e(com.facetec.sdk.FaceTecSessionStatus r9, com.facetec.sdk.FaceTecIDScanStatus r10) {
        /*
            Method dump skipped, instruction units count: 422
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.e(com.facetec.sdk.FaceTecSessionStatus, com.facetec.sdk.FaceTecIDScanStatus):void");
    }

    public /* synthetic */ void a(cx cxVar) {
        aT = (aO + 121) % 128;
        if (isFinishing()) {
            return;
        }
        getFragmentManager().beginTransaction().replace(this.aq, cxVar, "RetryFaceScan").commitAllowingStateLoss();
        this.f = cxVar;
        int i = aO + 13;
        aT = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private void e(int i) {
        aT = (aO + 99) % 128;
        if (!isFinishing()) {
            final cx cxVarQ = cx.q();
            this.b.postDelayed(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda36
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(cxVarQ);
                }
            }, i);
            return;
        }
        int i2 = aO + 109;
        aT = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 92 / 0;
        }
    }

    @Override // com.facetec.sdk.bf
    final void h() {
        int i = aT + 115;
        aO = i % 128;
        if (i % 2 != 0) {
            eb.i();
            boolean z = az.e;
            throw null;
        }
        eb.i();
        if (az.e) {
            e(t.b.PRE_SESSION_PHASE_2_TIMEOUT);
            aO = (aT + 29) % 128;
        } else {
            e(t.b.PRE_SESSION_PHASE_1_TIMEOUT);
        }
        d(new Object[]{this}, oh.a.c(), 1884737398, -1884737390, oh.a.c(), oh.a.c(), oh.a.c());
        try {
            boolean z2 = cq.e(this, false).length != 0;
            d(new Object[]{this, false}, oh.a.c(), -612370324, 612370324, oh.a.c(), oh.a.c(), oh.a.c());
            this.a.i();
            this.f = (cx) getFragmentManager().findFragmentByTag("RetryFaceScan");
            this.j = (bx) getFragmentManager().findFragmentByTag("PreEnroll");
            if (this.f != null) {
                aT = (aO + 81) % 128;
                if (!(!this.f.s())) {
                    if (this.f.s()) {
                        if (z2) {
                        }
                    }
                    this.f.b(false, 500, 0);
                    this.f.b.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
                    aT = (aO + 13) % 128;
                }
                this.f.e((Context) this, true);
                aT = (aO + 95) % 128;
                return;
            }
            if (this.j != null) {
                if (!z2) {
                    this.j.e((Context) this, true);
                    return;
                } else {
                    this.j.b(false, 500, 0);
                    this.j.b.animate().alpha(1.0f).setDuration(500L).setListener(null).start();
                    aO = (aT + 53) % 128;
                }
            }
            e(500);
        } catch (Throwable th) {
            com.facetec.sdk.c cVar = com.facetec.sdk.c.SEVERE_ERROR;
            StringBuilder sb = new StringBuilder();
            sb.append(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
            sb.append(": ");
            sb.append(th.getMessage());
            t.a(this, th, cVar, sb.toString(), true, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
            a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
        }
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        int i = aO + 59;
        aT = i % 128;
        try {
            if (i % 2 == 0) {
                eb.i();
                blVar.e(t.b.SESSION_TIMEOUT);
                d(new Object[]{blVar}, oh.a.c(), 1884737398, -1884737390, oh.a.c(), oh.a.c(), oh.a.c());
                blVar.a(false);
                blVar.e(2253);
            } else {
                eb.i();
                blVar.e(t.b.SESSION_TIMEOUT);
                d(new Object[]{blVar}, oh.a.c(), 1884737398, -1884737390, oh.a.c(), oh.a.c(), oh.a.c());
                blVar.a(false);
                blVar.e(400);
            }
            return null;
        } catch (Throwable th) {
            com.facetec.sdk.c cVar = com.facetec.sdk.c.SEVERE_ERROR;
            StringBuilder sb = new StringBuilder();
            sb.append(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
            sb.append(": ");
            sb.append(th.getMessage());
            t.a(blVar, th, cVar, sb.toString(), true, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
            blVar.a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
            return null;
        }
    }

    @Override // com.facetec.sdk.bf
    final void d(String str) {
        boolean z;
        com.facetec.sdk.c cVar = com.facetec.sdk.c.SEVERE_ERROR;
        StringBuilder sb = new StringBuilder();
        sb.append(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR);
        sb.append(": ");
        sb.append(str);
        String string = sb.toString();
        if (!ai.a) {
            aO = (aT + 81) % 128;
            z = true;
        } else {
            z = false;
        }
        t.a(this, null, cVar, string, z, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
        a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, (FaceTecIDScanStatus) null);
        int i = aT + 13;
        aO = i % 128;
        if (i % 2 != 0) {
            int i2 = 62 / 0;
        }
    }

    @Override // com.facetec.sdk.bf
    final void b(String str) {
        String str2;
        int i = aO;
        int i2 = i + 65;
        aT = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (str != null) {
            int i3 = i + 89;
            aT = i3 % 128;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str2 = str;
        } else {
            str2 = "";
        }
        if (this.at) {
            t.a(this, new Throwable(str2), com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_IDSCAN, "IDScan Camera Error: ".concat(String.valueOf(str)), false, FaceTecIDScanStatus.CAMERA_ERROR.ordinal());
            d(new Object[]{this, FaceTecIDScanStatus.CAMERA_ERROR}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
        } else {
            t.a(this, new Throwable(str2), com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_FACESCAN, "FaceScan Camera Error: ".concat(String.valueOf(str)), true, FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE.ordinal());
            a(FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE, (FaceTecIDScanStatus) null);
        }
    }

    @Override // com.facetec.sdk.bf
    final void j() {
        boolean z;
        int i = aT + 71;
        aO = i % 128;
        if (i % 2 != 0) {
            this.L = null;
            this.e = az.a();
            z = true;
        } else {
            this.L = null;
            this.e = az.a();
            z = false;
        }
        this.V = z;
        U();
        O();
    }

    @Override // com.facetec.sdk.bf
    final void l() {
        synchronized (this) {
            int i = aT + 125;
            aO = i % 128;
            if (i % 2 != 0) {
                e(t.b.USER_CANCELLED);
                t.c(this, com.facetec.sdk.c.NON_FATAL_ERROR, FaceTecSessionStatus.USER_CANCELLED.toString(), (Throwable) null);
                a(FaceTecSessionStatus.USER_CANCELLED, (FaceTecIDScanStatus) null);
                int i2 = 48 / 0;
            } else {
                e(t.b.USER_CANCELLED);
                t.c(this, com.facetec.sdk.c.NON_FATAL_ERROR, FaceTecSessionStatus.USER_CANCELLED.toString(), (Throwable) null);
                a(FaceTecSessionStatus.USER_CANCELLED, (FaceTecIDScanStatus) null);
            }
        }
    }

    @Override // com.facetec.sdk.bf
    final void n() {
        synchronized (this) {
            int i = aO + 107;
            aT = i % 128;
            Object obj = null;
            if (i % 2 != 0) {
                t.c(this, com.facetec.sdk.c.NON_FATAL_ERROR, FaceTecSessionStatus.USER_CANCELLED.toString(), (Throwable) null);
                if (this.a == null) {
                    return;
                }
                this.a.i();
                this.a.e(true);
                if (!this.a.b(this, false)) {
                    d(as.r);
                }
                if (this.f != null) {
                    this.f.r();
                }
                int i2 = aO + 89;
                aT = i2 % 128;
                if (i2 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            t.c(this, com.facetec.sdk.c.NON_FATAL_ERROR, FaceTecSessionStatus.USER_CANCELLED.toString(), (Throwable) null);
            cn cnVar = this.a;
            obj.hashCode();
            throw null;
        }
    }

    @Override // com.facetec.sdk.bf
    final void q() {
        synchronized (this) {
            int i = aO + 41;
            aT = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            if (!this.at) {
                e(FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY);
            } else {
                d(new Object[]{this, FaceTecIDScanStatus.SUCCESS}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
                aO = (aT + 49) % 128;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0083 A[Catch: all -> 0x01ef, TryCatch #3 {, blocks: (B:140:0x0001, B:144:0x0009, B:146:0x000f, B:148:0x0014, B:150:0x001c, B:152:0x0027, B:155:0x0059, B:157:0x005e, B:159:0x0069, B:168:0x0083, B:205:0x00fe, B:206:0x0107, B:208:0x010d, B:210:0x0117, B:215:0x012b, B:218:0x0134, B:220:0x0138, B:222:0x013c, B:224:0x0140, B:226:0x0146, B:227:0x015a, B:230:0x017d, B:232:0x0183, B:235:0x0195, B:237:0x0199, B:239:0x01a4, B:241:0x01b0, B:244:0x01c1, B:248:0x01cf, B:249:0x01d0, B:251:0x01d6, B:253:0x01de, B:256:0x01e3, B:259:0x01e8, B:213:0x0122, B:165:0x0078, B:166:0x0079, B:169:0x0087, B:171:0x008b, B:173:0x0093, B:174:0x0098, B:176:0x009e, B:177:0x00ab, B:179:0x00af, B:181:0x00b7, B:183:0x00bb, B:185:0x00c7, B:186:0x00cc, B:188:0x00d0, B:190:0x00d8, B:191:0x00dd, B:193:0x00e1, B:195:0x00e5, B:197:0x00f0, B:198:0x00f3, B:202:0x00fa, B:161:0x0073, B:199:0x00f5, B:200:0x00f8, B:245:0x01ca, B:246:0x01cd), top: B:273:0x0001, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:205:0x00fe A[Catch: all -> 0x01ef, TryCatch #3 {, blocks: (B:140:0x0001, B:144:0x0009, B:146:0x000f, B:148:0x0014, B:150:0x001c, B:152:0x0027, B:155:0x0059, B:157:0x005e, B:159:0x0069, B:168:0x0083, B:205:0x00fe, B:206:0x0107, B:208:0x010d, B:210:0x0117, B:215:0x012b, B:218:0x0134, B:220:0x0138, B:222:0x013c, B:224:0x0140, B:226:0x0146, B:227:0x015a, B:230:0x017d, B:232:0x0183, B:235:0x0195, B:237:0x0199, B:239:0x01a4, B:241:0x01b0, B:244:0x01c1, B:248:0x01cf, B:249:0x01d0, B:251:0x01d6, B:253:0x01de, B:256:0x01e3, B:259:0x01e8, B:213:0x0122, B:165:0x0078, B:166:0x0079, B:169:0x0087, B:171:0x008b, B:173:0x0093, B:174:0x0098, B:176:0x009e, B:177:0x00ab, B:179:0x00af, B:181:0x00b7, B:183:0x00bb, B:185:0x00c7, B:186:0x00cc, B:188:0x00d0, B:190:0x00d8, B:191:0x00dd, B:193:0x00e1, B:195:0x00e5, B:197:0x00f0, B:198:0x00f3, B:202:0x00fa, B:161:0x0073, B:199:0x00f5, B:200:0x00f8, B:245:0x01ca, B:246:0x01cd), top: B:273:0x0001, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0107 A[Catch: all -> 0x01ef, TryCatch #3 {, blocks: (B:140:0x0001, B:144:0x0009, B:146:0x000f, B:148:0x0014, B:150:0x001c, B:152:0x0027, B:155:0x0059, B:157:0x005e, B:159:0x0069, B:168:0x0083, B:205:0x00fe, B:206:0x0107, B:208:0x010d, B:210:0x0117, B:215:0x012b, B:218:0x0134, B:220:0x0138, B:222:0x013c, B:224:0x0140, B:226:0x0146, B:227:0x015a, B:230:0x017d, B:232:0x0183, B:235:0x0195, B:237:0x0199, B:239:0x01a4, B:241:0x01b0, B:244:0x01c1, B:248:0x01cf, B:249:0x01d0, B:251:0x01d6, B:253:0x01de, B:256:0x01e3, B:259:0x01e8, B:213:0x0122, B:165:0x0078, B:166:0x0079, B:169:0x0087, B:171:0x008b, B:173:0x0093, B:174:0x0098, B:176:0x009e, B:177:0x00ab, B:179:0x00af, B:181:0x00b7, B:183:0x00bb, B:185:0x00c7, B:186:0x00cc, B:188:0x00d0, B:190:0x00d8, B:191:0x00dd, B:193:0x00e1, B:195:0x00e5, B:197:0x00f0, B:198:0x00f3, B:202:0x00fa, B:161:0x0073, B:199:0x00f5, B:200:0x00f8, B:245:0x01ca, B:246:0x01cd), top: B:273:0x0001, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0134 A[Catch: all -> 0x01ef, TryCatch #3 {, blocks: (B:140:0x0001, B:144:0x0009, B:146:0x000f, B:148:0x0014, B:150:0x001c, B:152:0x0027, B:155:0x0059, B:157:0x005e, B:159:0x0069, B:168:0x0083, B:205:0x00fe, B:206:0x0107, B:208:0x010d, B:210:0x0117, B:215:0x012b, B:218:0x0134, B:220:0x0138, B:222:0x013c, B:224:0x0140, B:226:0x0146, B:227:0x015a, B:230:0x017d, B:232:0x0183, B:235:0x0195, B:237:0x0199, B:239:0x01a4, B:241:0x01b0, B:244:0x01c1, B:248:0x01cf, B:249:0x01d0, B:251:0x01d6, B:253:0x01de, B:256:0x01e3, B:259:0x01e8, B:213:0x0122, B:165:0x0078, B:166:0x0079, B:169:0x0087, B:171:0x008b, B:173:0x0093, B:174:0x0098, B:176:0x009e, B:177:0x00ab, B:179:0x00af, B:181:0x00b7, B:183:0x00bb, B:185:0x00c7, B:186:0x00cc, B:188:0x00d0, B:190:0x00d8, B:191:0x00dd, B:193:0x00e1, B:195:0x00e5, B:197:0x00f0, B:198:0x00f3, B:202:0x00fa, B:161:0x0073, B:199:0x00f5, B:200:0x00f8, B:245:0x01ca, B:246:0x01cd), top: B:273:0x0001, inners: #0, #1, #2 }] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBackPressed() {
        /*
            Method dump skipped, instruction units count: 498
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.onBackPressed():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x0040, code lost:
    
        if (r12.g != false) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x007c A[Catch: all -> 0x010d, TryCatch #3 {, blocks: (B:69:0x0001, B:71:0x0008, B:73:0x0013, B:78:0x001d, B:79:0x001e, B:80:0x0023, B:82:0x0028, B:84:0x0033, B:89:0x0042, B:92:0x004b, B:94:0x004f, B:97:0x0061, B:104:0x007b, B:87:0x003b, B:105:0x007c, B:107:0x00a8, B:119:0x00e7, B:108:0x00b0, B:110:0x00be, B:111:0x00c4, B:113:0x00ca, B:115:0x00e1, B:102:0x0079, B:75:0x001a), top: B:131:0x0001, inners: #0, #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0028 A[Catch: all -> 0x010d, TryCatch #3 {, blocks: (B:69:0x0001, B:71:0x0008, B:73:0x0013, B:78:0x001d, B:79:0x001e, B:80:0x0023, B:82:0x0028, B:84:0x0033, B:89:0x0042, B:92:0x004b, B:94:0x004f, B:97:0x0061, B:104:0x007b, B:87:0x003b, B:105:0x007c, B:107:0x00a8, B:119:0x00e7, B:108:0x00b0, B:110:0x00be, B:111:0x00c4, B:113:0x00ca, B:115:0x00e1, B:102:0x0079, B:75:0x001a), top: B:131:0x0001, inners: #0, #1, #2 }] */
    @Override // com.facetec.sdk.bf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void o() {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.o():void");
    }

    final void x() {
        h(false);
        if (this.b != null) {
            this.b.removeCallbacks(null);
        }
        if (this.V) {
            aO = (aT + 117) % 128;
            e(t.b.USER_CANCELLED);
            aT = (aO + 97) % 128;
        }
        a(FaceTecSessionStatus.USER_CANCELLED_VIA_CLICKABLE_READY_SCREEN_SUBTEXT, (FaceTecIDScanStatus) null);
    }

    @Override // com.facetec.sdk.bf
    final void k() {
        int i = aT + 17;
        aO = i % 128;
        if (i % 2 == 0) {
            U();
            O();
            int i2 = aO + 35;
            aT = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 33 / 0;
                return;
            }
            return;
        }
        U();
        O();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // com.facetec.sdk.bf
    final void m() {
        aO = (aT + 119) % 128;
        d(new Object[]{this, false}, oh.a.c(), -612370324, 612370324, oh.a.c(), oh.a.c(), oh.a.c());
        e(t.b.USER_CANCELLED);
        t.c(this, com.facetec.sdk.c.NON_FATAL_ERROR, FaceTecSessionStatus.USER_CANCELLED.toString(), (Throwable) null);
        a(FaceTecSessionStatus.USER_CANCELLED, (FaceTecIDScanStatus) null);
        aT = (aO + 95) % 128;
    }

    public /* synthetic */ void aC() {
        aT = (aO + 21) % 128;
        this.av.setVisibility(0);
        this.av.setAlpha(1.0f);
        aO = (aT + 115) % 128;
    }

    @Override // android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        synchronized (this) {
            aT = (aO + 67) % 128;
            super.onRequestPermissionsResult(i, strArr, iArr);
            c(false);
            if (i == 0) {
                aT = (aO + 41) % 128;
                SharedPreferences.Editor editorEdit = bj.g(this).edit();
                editorEdit.putBoolean("cameraPermissionsShown", true);
                editorEdit.apply();
                if (iArr.length == 1) {
                    aT = (aO + 101) % 128;
                    if (iArr[0] == 0) {
                        try {
                            X();
                            if (!this.g) {
                                runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda69
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.aC();
                                    }
                                });
                                ai aiVar = this.ak;
                                if (aiVar == null) {
                                    a("Request Permission Result");
                                    return;
                                } else {
                                    this.aI = true;
                                    aiVar.d(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda70
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.aG();
                                        }
                                    });
                                    this.ak.c();
                                }
                            }
                            this.j.q();
                            return;
                        } catch (Exception e) {
                            com.facetec.sdk.c cVar = com.facetec.sdk.c.SEVERE_ERROR;
                            StringBuilder sb = new StringBuilder("Camera Permission Request Error: ");
                            sb.append(e.getMessage());
                            t.a(this, e, cVar, sb.toString(), !ai.a, FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal());
                            a(FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, (FaceTecIDScanStatus) null);
                            return;
                        }
                    }
                }
                if (this.g) {
                    t.c(this, com.facetec.sdk.c.NON_FATAL_ERROR, FaceTecIDScanStatus.CAMERA_PERMISSION_DENIED.toString(), (Throwable) null);
                    d(FaceTecIDScanStatus.CAMERA_PERMISSION_DENIED);
                } else {
                    t.c(this, com.facetec.sdk.c.NON_FATAL_ERROR, FaceTecSessionStatus.CAMERA_PERMISSION_DENIED.toString(), (Throwable) null);
                    a(FaceTecSessionStatus.CAMERA_PERMISSION_DENIED, (FaceTecIDScanStatus) null);
                    aT = (aO + 55) % 128;
                }
            }
        }
    }

    private void S() throws ak {
        synchronized (this) {
            int i = aO + 37;
            aT = i % 128;
            Object obj = null;
            if (i % 2 != 0) {
                this.e = az.a();
                if (this.ak == null) {
                    this.ak = ai.b(this.av, this, false, false);
                    t.c(this, com.facetec.sdk.c.FACESCAN_CAMERA_CREATED, (String) null, (Throwable) null);
                    this.ai = this.ak instanceof af;
                    aO = (aT + 85) % 128;
                }
            } else {
                this.e = az.a();
                obj.hashCode();
                throw null;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0013, code lost:
    
        if (com.facetec.sdk.FaceTecSessionActivity.e != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x001a, code lost:
    
        if (com.facetec.sdk.FaceTecSessionActivity.e != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x001c, code lost:
    
        S();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0020, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0021, code lost:
    
        r0 = r3.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0023, code lost:
    
        if (r0 == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0025, code lost:
    
        com.facetec.sdk.bl.aO = (com.facetec.sdk.bl.aT + 105) % 128;
        r3.z = com.facetec.sdk.bw.a(false, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0034, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0035, code lost:
    
        com.facetec.sdk.t.c(r3, com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_FACESCAN, "Error when setting up primary fragment", (java.lang.Throwable) null);
        a(com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR, com.facetec.sdk.FaceTecIDScanStatus.UNSUCCESS);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0045, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void X() throws com.facetec.sdk.ak {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = com.facetec.sdk.bl.aO     // Catch: java.lang.Throwable -> L46
            int r0 = r0 + 91
            int r1 = r0 % 128
            com.facetec.sdk.bl.aT = r1     // Catch: java.lang.Throwable -> L46
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L18
            com.facetec.sdk.FaceTecFaceScanProcessor r0 = com.facetec.sdk.FaceTecSessionActivity.e     // Catch: java.lang.Throwable -> L46
            r2 = 36
            int r2 = r2 / r1
            if (r0 == 0) goto L21
            goto L1c
        L16:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L46
        L18:
            com.facetec.sdk.FaceTecFaceScanProcessor r0 = com.facetec.sdk.FaceTecSessionActivity.e     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L21
        L1c:
            r3.S()     // Catch: java.lang.Throwable -> L46
            monitor-exit(r3)
            return
        L21:
            boolean r0 = r3.g     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L35
            int r2 = com.facetec.sdk.bl.aT     // Catch: java.lang.Throwable -> L46
            int r2 = r2 + 105
            int r2 = r2 % 128
            com.facetec.sdk.bl.aO = r2     // Catch: java.lang.Throwable -> L46
            com.facetec.sdk.bw r0 = com.facetec.sdk.bw.a(r1, r0)     // Catch: java.lang.Throwable -> L46
            r3.z = r0     // Catch: java.lang.Throwable -> L46
            monitor-exit(r3)
            return
        L35:
            com.facetec.sdk.c r0 = com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_FACESCAN     // Catch: java.lang.Throwable -> L46
            java.lang.String r1 = "Error when setting up primary fragment"
            r2 = 0
            com.facetec.sdk.t.c(r3, r0, r1, r2)     // Catch: java.lang.Throwable -> L46
            com.facetec.sdk.FaceTecSessionStatus r0 = com.facetec.sdk.FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR     // Catch: java.lang.Throwable -> L46
            com.facetec.sdk.FaceTecIDScanStatus r1 = com.facetec.sdk.FaceTecIDScanStatus.UNSUCCESS     // Catch: java.lang.Throwable -> L46
            r3.a(r0, r1)     // Catch: java.lang.Throwable -> L46
            monitor-exit(r3)
            return
        L46:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.X():void");
    }

    private void U() {
        aO = (aT + 9) % 128;
        cq.R(eb.d());
        az.e = true;
        t.c(this, com.facetec.sdk.c.PRE_SESSION_PHASE_2_START, (String) null, (Throwable) null);
        aO = (aT + 87) % 128;
    }

    public /* synthetic */ void b(View view) {
        int i = aT;
        aO = (i + 73) % 128;
        if (view != null) {
            int i2 = i + 61;
            aO = i2 % 128;
            if (i2 % 2 != 0) {
                view.setVisibility(5);
            } else {
                view.setVisibility(4);
            }
        }
        this.au.setVisibility(4);
    }

    private void T() {
        final View viewB;
        int i = aT;
        aO = (i + 115) % 128;
        ai aiVar = this.ak;
        if (aiVar != null) {
            aO = (i + 53) % 128;
            viewB = aiVar.b();
            aT = (aO + 95) % 128;
        } else {
            viewB = null;
        }
        dm.i(this.y);
        this.y.animate().alpha(1.0f).setDuration(500L).setListener(null).withEndAction(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(viewB);
            }
        }).start();
        b(false);
    }

    private void d(FaceTecIDScanStatus faceTecIDScanStatus) {
        synchronized (this) {
            this.T = true;
            this.X = false;
            if (this.a != null) {
                int i = aT + 57;
                aO = i % 128;
                if (i % 2 != 0) {
                    this.a.c();
                    int i2 = 1 / 0;
                } else {
                    this.a.c();
                }
            }
            d(new Object[]{this, faceTecIDScanStatus}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
            aT = (aO + 15) % 128;
        }
    }

    final void a(FaceTecSessionStatus faceTecSessionStatus, FaceTecIDScanStatus faceTecIDScanStatus) {
        synchronized (this) {
            this.X = false;
            if (this.a != null) {
                int i = aT;
                aO = (i + 73) % 128;
                if (faceTecIDScanStatus == null) {
                    aO = (i + 13) % 128;
                    this.a.c = true;
                    this.a.c();
                }
            }
            if (E()) {
                int i2 = aT + 35;
                aO = i2 % 128;
                if (i2 % 2 != 0) {
                    FaceTecIDScanStatus faceTecIDScanStatus2 = FaceTecIDScanStatus.SKIPPED;
                    throw null;
                }
                if (faceTecIDScanStatus != FaceTecIDScanStatus.SKIPPED) {
                    int i3 = aO + 33;
                    aT = i3 % 128;
                    if (i3 % 2 == 0) {
                        this.aa = false;
                        return;
                    } else {
                        this.aa = false;
                        return;
                    }
                }
            }
            if (this.at) {
                d(new Object[]{this, faceTecIDScanStatus}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
                return;
            }
            this.T = true;
            this.X = false;
            if (faceTecIDScanStatus == FaceTecIDScanStatus.SKIPPED) {
                e(faceTecSessionStatus, faceTecIDScanStatus);
            } else {
                e(faceTecSessionStatus);
            }
        }
    }

    private void h(boolean z) {
        boolean z2;
        synchronized (this) {
            z2 = false;
            if (this.a != null) {
                cn.b(new Object[]{this.a}, -773064662, 773064665, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
                if (z) {
                    cn.d();
                    this.a = null;
                } else {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread thread = new Thread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda49
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.az();
                }
            });
            thread.setPriority(10);
            thread.start();
        }
    }

    public /* synthetic */ void az() {
        aO = (aT + 29) % 128;
        h(true);
    }

    private void a(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        synchronized (this) {
            if (FaceTecSessionActivity.i == null) {
                int i = aT + 9;
                aO = i % 128;
                if (i % 2 != 0) {
                    e(this.B.getStatus());
                    int i2 = 23 / 0;
                } else {
                    e(this.B.getStatus());
                }
                return;
            }
            if (faceTecIDScanNextStep == FaceTecIDScanNextStep.SKIP) {
                a(this.B.getStatus(), FaceTecIDScanStatus.SKIPPED);
                return;
            }
            this.T = false;
            if (this.a != null) {
                int i3 = aO + 109;
                aT = i3 % 128;
                if (i3 % 2 == 0) {
                    hasWindowFocus();
                    throw null;
                }
                if (hasWindowFocus()) {
                    e(faceTecIDScanNextStep);
                    aT = (aO + 5) % 128;
                    return;
                }
            }
            aT = (aO + 115) % 128;
            return;
        }
    }

    public /* synthetic */ void i(String str) {
        aT = (aO + 59) % 128;
        if (this.i != null) {
            this.i.e(str);
            aT = (aO + 45) % 128;
        }
    }

    protected final void c(final String str) {
        aO = (aT + 77) % 128;
        runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.i(str);
            }
        });
        aT = (aO + 55) % 128;
    }

    public /* synthetic */ void a(float f) {
        aT = (aO + 19) % 128;
        if (this.i != null) {
            this.i.d(f);
            aO = (aT + 1) % 128;
        }
    }

    protected final void b(final float f) {
        int i = aT + 25;
        aO = i % 128;
        if (i % 2 == 0) {
            runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(f);
                }
            });
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(f);
            }
        });
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    protected final void d(final FaceTecIDScanNextStep faceTecIDScanNextStep) {
        Object obj = null;
        t.c(this, com.facetec.sdk.c.DEVELOPER_USED_FACESCAN_CALLBACK, StateEvent.ProcessResult.SUCCEED, (Throwable) null);
        if (FaceTecSDK.a.vocalGuidanceCustomization.mode == FaceTecVocalGuidanceCustomization.VocalGuidanceMode.FULL_VOCAL_GUIDANCE) {
            eb.b(this, eb.c.SUCCESS);
        } else if (!eb.e) {
            SharedPreferences.Editor editorEdit = eb.c.edit();
            editorEdit.putBoolean("facetecMoveCloserSoundHasBeenPlayed", true);
            editorEdit.apply();
            aO = (aT + 73) % 128;
        }
        if (FaceTecSessionActivity.i != null) {
            aT = (aO + 35) % 128;
            this.Y = true;
        }
        runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda71
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(faceTecIDScanNextStep);
            }
        });
        int i = aO + 9;
        aT = i % 128;
        if (i % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0033, code lost:
    
        if (com.facetec.sdk.bd.a == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0039, code lost:
    
        if ((!com.facetec.sdk.bd.a) != true) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003b, code lost:
    
        r1.a(r6, true, false);
        com.facetec.sdk.bl.aT = (com.facetec.sdk.bl.aO + 83) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0047, code lost:
    
        r1.i.a(true, com.facetec.sdk.FaceTecCustomization.overrideResultScreenSuccessMessage, new com.facetec.sdk.bl$$ExternalSyntheticLambda60(r1, r6));
        r6 = com.facetec.sdk.bl.aO + 49;
        com.facetec.sdk.bl.aT = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x005d, code lost:
    
        if ((r6 % 2) != 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x005f, code lost:
    
        r6 = 27 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0062, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:?, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object n(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            com.facetec.sdk.bl r1 = (com.facetec.sdk.bl) r1
            r2 = 1
            r6 = r6[r2]
            com.facetec.sdk.FaceTecIDScanNextStep r6 = (com.facetec.sdk.FaceTecIDScanNextStep) r6
            int r3 = com.facetec.sdk.bl.aT
            int r3 = r3 + 125
            int r4 = r3 % 128
            com.facetec.sdk.bl.aO = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L1e
            com.facetec.sdk.da r3 = r1.i
            r4 = 99
            int r4 = r4 / r0
            if (r3 == 0) goto L62
            goto L22
        L1e:
            com.facetec.sdk.da r3 = r1.i
            if (r3 == 0) goto L62
        L22:
            int r3 = com.facetec.sdk.bl.aO
            int r3 = r3 + 21
            int r4 = r3 % 128
            com.facetec.sdk.bl.aT = r4
            int r3 = r3 % 2
            if (r3 != 0) goto L36
            boolean r3 = com.facetec.sdk.bd.a
            r4 = 39
            int r4 = r4 / r0
            if (r3 != 0) goto L3b
            goto L47
        L36:
            boolean r3 = com.facetec.sdk.bd.a
            r3 = r3 ^ r2
            if (r3 == r2) goto L47
        L3b:
            r1.a(r6, r2, r0)
            int r6 = com.facetec.sdk.bl.aO
            int r6 = r6 + 83
            int r6 = r6 % 128
            com.facetec.sdk.bl.aT = r6
            goto L62
        L47:
            com.facetec.sdk.da r3 = r1.i
            java.lang.String r4 = com.facetec.sdk.FaceTecCustomization.overrideResultScreenSuccessMessage
            com.facetec.sdk.bl$$ExternalSyntheticLambda60 r5 = new com.facetec.sdk.bl$$ExternalSyntheticLambda60
            r5.<init>()
            r3.a(r2, r4, r5)
            int r6 = com.facetec.sdk.bl.aO
            int r6 = r6 + 49
            int r1 = r6 % 128
            com.facetec.sdk.bl.aT = r1
            int r6 = r6 % 2
            if (r6 != 0) goto L62
            r6 = 27
            int r6 = r6 / r0
        L62:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.n(java.lang.Object[]):java.lang.Object");
    }

    public /* synthetic */ void h(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        aT = (aO + 103) % 128;
        a(faceTecIDScanNextStep);
        int i = aT + 35;
        aO = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final void u() {
        /*
            r5 = this;
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 53
            int r1 = r0 % 128
            com.facetec.sdk.bl.aO = r1
            int r0 = r0 % 2
            r1 = 0
            java.lang.String r2 = "retry"
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L21
            com.facetec.sdk.c r0 = com.facetec.sdk.c.DEVELOPER_USED_FACESCAN_CALLBACK
            com.facetec.sdk.t.c(r5, r0, r2, r1)
            r5.T = r3
            r5.X = r4
            r5.aa = r4
            com.facetec.sdk.cn r0 = r5.a
            if (r0 == 0) goto L4f
            goto L30
        L21:
            com.facetec.sdk.c r0 = com.facetec.sdk.c.DEVELOPER_USED_FACESCAN_CALLBACK
            com.facetec.sdk.t.c(r5, r0, r2, r1)
            r5.T = r4
            r5.X = r4
            r5.aa = r4
            com.facetec.sdk.cn r0 = r5.a
            if (r0 == 0) goto L4f
        L30:
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 55
            int r1 = r0 % 128
            com.facetec.sdk.bl.aT = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L46
            com.facetec.sdk.cn r0 = r5.a
            r0.c = r4
            com.facetec.sdk.cn r0 = r5.a
            r0.e(r4)
            goto L4f
        L46:
            com.facetec.sdk.cn r0 = r5.a
            r0.c = r4
            com.facetec.sdk.cn r0 = r5.a
            r0.e(r3)
        L4f:
            r5.ad = r3
            com.facetec.sdk.bl$$ExternalSyntheticLambda28 r0 = new com.facetec.sdk.bl$$ExternalSyntheticLambda28
            r0.<init>()
            r5.runOnUiThread(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.u():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0023, code lost:
    
        if (com.facetec.sdk.bd.a == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0028, code lost:
    
        if (com.facetec.sdk.bd.a == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x002a, code lost:
    
        r0 = com.facetec.sdk.bl.aT + 25;
        com.facetec.sdk.bl.aO = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0034, code lost:
    
        if ((r0 % 2) == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0036, code lost:
    
        r0 = r5.i;
        r1 = new com.facetec.sdk.bl$$ExternalSyntheticLambda66(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x003e, code lost:
    
        r0 = r5.i;
        r1 = new com.facetec.sdk.bl$$ExternalSyntheticLambda66(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0045, code lost:
    
        r0.a(false, null, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0048, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0049, code lost:
    
        a((com.facetec.sdk.FaceTecIDScanNextStep) null, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x004c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void ax() {
        /*
            r5 = this;
            int r0 = com.facetec.sdk.bl.aO
            r1 = 1
            int r0 = r0 + r1
            int r2 = r0 % 128
            com.facetec.sdk.bl.aT = r2
            int r0 = r0 % 2
            r2 = 0
            if (r0 == 0) goto L4d
            com.facetec.sdk.da r0 = r5.i
            if (r0 == 0) goto L4c
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 107
            int r3 = r0 % 128
            com.facetec.sdk.bl.aO = r3
            int r0 = r0 % 2
            r3 = 0
            if (r0 == 0) goto L26
            boolean r0 = com.facetec.sdk.bd.a
            r4 = 25
            int r4 = r4 / r3
            if (r0 != 0) goto L49
            goto L2a
        L26:
            boolean r0 = com.facetec.sdk.bd.a
            if (r0 != 0) goto L49
        L2a:
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 25
            int r1 = r0 % 128
            com.facetec.sdk.bl.aO = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L3e
            com.facetec.sdk.da r0 = r5.i
            com.facetec.sdk.bl$$ExternalSyntheticLambda66 r1 = new com.facetec.sdk.bl$$ExternalSyntheticLambda66
            r1.<init>()
            goto L45
        L3e:
            com.facetec.sdk.da r0 = r5.i
            com.facetec.sdk.bl$$ExternalSyntheticLambda66 r1 = new com.facetec.sdk.bl$$ExternalSyntheticLambda66
            r1.<init>()
        L45:
            r0.a(r3, r2, r1)
            return
        L49:
            r5.a(r2, r1, r1)
        L4c:
            return
        L4d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.ax():void");
    }

    public /* synthetic */ void ay() {
        int i = aT + 47;
        aO = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            if (!F()) {
                G();
                return;
            }
            int i2 = aT + 113;
            aO = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        F();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0074 A[Catch: JSONException -> 0x008a, TRY_ENTER, TRY_LEAVE, TryCatch #1 {JSONException -> 0x008a, blocks: (B:45:0x0025, B:50:0x003f, B:52:0x0043, B:54:0x0047, B:56:0x004f, B:60:0x0063, B:62:0x0067, B:70:0x007e, B:64:0x006e, B:65:0x0071, B:68:0x0074), top: B:77:0x0025 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected final boolean d(java.lang.String r5, com.facetec.sdk.FaceTecIDScanNextStep r6) {
        /*
            r4 = this;
            r0 = 0
            java.lang.String r5 = com.facetec.sdk.cq.T(r5, r0)
            boolean r1 = r5.isEmpty()
            r2 = 0
            if (r1 == 0) goto L25
            int r5 = com.facetec.sdk.bl.aO
            int r5 = r5 + 53
            int r5 = r5 % 128
            com.facetec.sdk.bl.aT = r5
            com.facetec.sdk.c r5 = com.facetec.sdk.c.SCAN_RESULT_BLOB_DECODE_ERROR
            com.facetec.sdk.t.c(r4, r5, r2, r2)
            r4.u()
            int r5 = com.facetec.sdk.bl.aO
            int r5 = r5 + 51
            int r5 = r5 % 128
            com.facetec.sdk.bl.aT = r5
            return r0
        L25:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L8a
            r1.<init>(r5)     // Catch: org.json.JSONException -> L8a
            java.lang.String r5 = "success"
            boolean r5 = r1.optBoolean(r5, r0)     // Catch: org.json.JSONException -> L8a
            r3 = 1
            if (r5 == 0) goto L47
            int r5 = com.facetec.sdk.bl.aO
            int r5 = r5 + 73
            int r1 = r5 % 128
            com.facetec.sdk.bl.aT = r1
            int r5 = r5 % 2
            if (r5 != 0) goto L43
            r4.d(r6)     // Catch: org.json.JSONException -> L8a
            return r0
        L43:
            r4.d(r6)     // Catch: org.json.JSONException -> L8a
            return r3
        L47:
            java.lang.String r5 = com.facetec.sdk.cw.c     // Catch: org.json.JSONException -> L8a
            org.json.JSONObject r5 = r1.optJSONObject(r5)     // Catch: org.json.JSONException -> L8a
            if (r5 == 0) goto L74
            java.lang.String r6 = com.facetec.sdk.cw.b     // Catch: org.json.JSONException -> L8a
            int r5 = r5.optInt(r6)     // Catch: org.json.JSONException -> L8a
            if (r5 != r3) goto L74
            int r5 = com.facetec.sdk.bl.aO
            int r5 = r5 + 59
            int r6 = r5 % 128
            com.facetec.sdk.bl.aT = r6
            int r5 = r5 % 2
            if (r5 == 0) goto L6e
            boolean r5 = r4.aK     // Catch: org.json.JSONException -> L8a
            if (r5 != 0) goto L74
            com.facetec.sdk.db r5 = com.facetec.sdk.db.BLURRY_ONLY     // Catch: org.json.JSONException -> L8a
            r4.L = r5     // Catch: org.json.JSONException -> L8a
            r4.aK = r3     // Catch: org.json.JSONException -> L8a
            goto L7e
        L6e:
            r2.hashCode()     // Catch: java.lang.Throwable -> L72 org.json.JSONException -> L8a
            throw r2     // Catch: java.lang.Throwable -> L72 org.json.JSONException -> L8a
        L72:
            r5 = move-exception
            throw r5
        L74:
            r4.aK = r0     // Catch: org.json.JSONException -> L8a
            int r5 = com.facetec.sdk.bl.aT
            int r5 = r5 + 109
            int r5 = r5 % 128
            com.facetec.sdk.bl.aO = r5
        L7e:
            r4.u()     // Catch: org.json.JSONException -> L8a
            int r5 = com.facetec.sdk.bl.aT
            int r5 = r5 + 47
            int r5 = r5 % 128
            com.facetec.sdk.bl.aO = r5
            return r0
        L8a:
            r4.u()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.d(java.lang.String, com.facetec.sdk.FaceTecIDScanNextStep):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:244:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object c(java.lang.Object[] r14) {
        /*
            Method dump skipped, instruction units count: 635
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.c(java.lang.Object[]):java.lang.Object");
    }

    private void W() {
        int i = (aO + 55) % 128;
        aT = i;
        this.ay = true;
        if (this.z != null) {
            int i2 = i + 125;
            aO = i2 % 128;
            if (i2 % 2 == 0) {
                if (F()) {
                    return;
                }
                a(this.aA, this.ax);
            } else {
                F();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    final void z() {
        aT = (aO + 39) % 128;
        t.c(this, com.facetec.sdk.c.ID_FEEDBACK_SHOWN, (String) null, (Throwable) null);
        W();
        aT = (aO + 73) % 128;
    }

    public /* synthetic */ void e(Runnable runnable) {
        int i = aO + 3;
        aT = i % 128;
        if (i % 2 != 0) {
            if (F() || runnable == null) {
                return;
            }
            int i2 = aO + 117;
            aT = i2 % 128;
            if (i2 % 2 == 0) {
                runnable.run();
                int i3 = 56 / 0;
                return;
            } else {
                runnable.run();
                return;
            }
        }
        F();
        throw null;
    }

    public /* synthetic */ void d(boolean z, final Runnable runnable) {
        aT = (aO + 87) % 128;
        if (this.i != null) {
            aO = (aT + 37) % 128;
            this.i.a(z, this.ax, new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda19
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.e(runnable);
                }
            });
        }
    }

    private void a(final Runnable runnable) {
        Runnable runnable2;
        int i = aT + 93;
        aO = i % 128;
        final boolean z = true;
        if (i % 2 != 0) {
            t.c(this, com.facetec.sdk.c.DEVELOPER_USED_ID_SCAN_CALLBACK, StateEvent.ProcessResult.SUCCEED, (Throwable) null);
            runnable2 = new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.d(z, runnable);
                }
            };
        } else {
            t.c(this, com.facetec.sdk.c.DEVELOPER_USED_ID_SCAN_CALLBACK, StateEvent.ProcessResult.SUCCEED, (Throwable) null);
            runnable2 = new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.d(z, runnable);
                }
            };
        }
        runOnUiThread(runnable2);
    }

    private void V() {
        int i = (aO + 49) % 128;
        aT = i;
        this.ae = true;
        if (this.az != 1) {
            if (ae()) {
                aT = (aO + 55) % 128;
                this.i.d(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda52
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.J();
                    }
                });
                return;
            } else {
                d(new Object[]{this}, oh.a.c(), -782830998, 782831019, oh.a.c(), oh.a.c(), oh.a.c());
                return;
            }
        }
        int i2 = i + 81;
        aO = i2 % 128;
        if (i2 % 2 == 0) {
            a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda52
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.J();
                }
            });
            return;
        }
        a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda52
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.J();
            }
        });
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object x(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        int i = aT + 43;
        aO = i % 128;
        if (i % 2 == 0) {
            d(new Object[]{blVar}, oh.a.c(), -1360056131, 1360056133, oh.a.c(), oh.a.c(), oh.a.c());
            return null;
        }
        d(new Object[]{blVar}, oh.a.c(), -1360056131, 1360056133, oh.a.c(), oh.a.c(), oh.a.c());
        throw null;
    }

    public /* synthetic */ void aB() {
        aO = (aT + 119) % 128;
        M();
        aT = (aO + 47) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0015, code lost:
    
        if (com.facetec.sdk.bd.a == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0020, code lost:
    
        if ((!com.facetec.sdk.bd.a) != true) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0022, code lost:
    
        a((com.facetec.sdk.FaceTecIDScanNextStep) null, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0026, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0027, code lost:
    
        r0 = com.facetec.sdk.bl.aO + 43;
        com.facetec.sdk.bl.aT = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0030, code lost:
    
        if ((r0 % 2) != 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0032, code lost:
    
        r4 = 27 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0037, code lost:
    
        if (r11.R != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x003c, code lost:
    
        if (r11.R != null) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0040, code lost:
    
        if (r11.i != null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0043, code lost:
    
        a(new com.facetec.sdk.bl$$ExternalSyntheticLambda46(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x004b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x004c, code lost:
    
        d(new java.lang.Object[]{r11, r11.aB.getStatus()}, com.facetec.sdk.oh.a.c(), -400946628, 400946635, com.facetec.sdk.oh.a.c(), com.facetec.sdk.oh.a.c(), com.facetec.sdk.oh.a.c());
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0071, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void A() {
        /*
            r11 = this;
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 75
            int r1 = r0 % 128
            com.facetec.sdk.bl.aT = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 1
            r3 = 0
            if (r0 != 0) goto L18
            com.facetec.sdk.t$b r0 = com.facetec.sdk.t.b.USER_WAS_SUCCESSFUL
            r11.d(r0, r2)
            boolean r0 = com.facetec.sdk.bd.a
            if (r0 != 0) goto L22
            goto L27
        L18:
            com.facetec.sdk.t$b r0 = com.facetec.sdk.t.b.USER_WAS_SUCCESSFUL
            r11.d(r0, r3)
            boolean r0 = com.facetec.sdk.bd.a
            r0 = r0 ^ r2
            if (r0 == r2) goto L27
        L22:
            r0 = 0
            r11.a(r0, r3, r3)
            return
        L27:
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 43
            int r4 = r0 % 128
            com.facetec.sdk.bl.aT = r4
            int r0 = r0 % r1
            if (r0 != 0) goto L3a
            com.facetec.sdk.a r0 = r11.R
            r4 = 27
            int r4 = r4 / r3
            if (r0 != 0) goto L4c
            goto L3e
        L3a:
            com.facetec.sdk.a r0 = r11.R
            if (r0 != 0) goto L4c
        L3e:
            com.facetec.sdk.da r0 = r11.i
            if (r0 != 0) goto L43
            goto L4c
        L43:
            com.facetec.sdk.bl$$ExternalSyntheticLambda46 r0 = new com.facetec.sdk.bl$$ExternalSyntheticLambda46
            r0.<init>()
            r11.a(r0)
            return
        L4c:
            com.facetec.sdk.FaceTecIDScanResult r0 = r11.aB
            com.facetec.sdk.FaceTecIDScanStatus r0 = r0.getStatus()
            java.lang.Object[] r4 = new java.lang.Object[r1]
            r4[r3] = r11
            r4[r2] = r0
            int r10 = com.facetec.sdk.oh.a.c()
            int r5 = com.facetec.sdk.oh.a.c()
            r6 = -400946628(0xffffffffe81a0a3c, float:-2.909733E24)
            r7 = 400946635(0x17e5f5cb, float:1.4860825E-24)
            int r8 = com.facetec.sdk.oh.a.c()
            int r9 = com.facetec.sdk.oh.a.c()
            d(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.A():void");
    }

    public /* synthetic */ void as() {
        int i = aO + 93;
        aT = i % 128;
        if (i % 2 != 0) {
            d(new Object[]{this, this.aB.getStatus()}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
        } else {
            d(new Object[]{this, this.aB.getStatus()}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
            throw null;
        }
    }

    private void a(final bq bqVar, final String str) {
        t.c(this, com.facetec.sdk.c.DEVELOPER_USED_ID_SCAN_CALLBACK, "retry", (Throwable) null);
        this.Z = false;
        bw bwVar = this.z;
        boolean z = true;
        if (!(!bqVar.d)) {
            aO = (aT + 65) % 128;
            z = false;
        }
        bwVar.k = z;
        this.z.f = bqVar.a;
        this.z.j = bqVar.c;
        runOnUiThread(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda43
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(bqVar, str);
            }
        });
        int i = aT + 47;
        aO = i % 128;
        if (i % 2 != 0) {
            int i2 = 21 / 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public /* synthetic */ void c(com.facetec.sdk.bq r10, java.lang.String r11) {
        /*
            r9 = this;
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r8 = 0
            r1[r8] = r9
            int r7 = com.facetec.sdk.oh.a.c()
            int r2 = com.facetec.sdk.oh.a.c()
            r3 = 1387399372(0x52b208cc, float:3.8232588E11)
            r4 = -1387399352(0xffffffffad4df748, float:-1.1707808E-11)
            int r5 = com.facetec.sdk.oh.a.c()
            int r6 = com.facetec.sdk.oh.a.c()
            java.lang.Object r1 = d(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            r1 = r1 ^ r0
            if (r1 == 0) goto L44
            boolean r0 = r9.ae()
            if (r0 == 0) goto L43
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 81
            int r0 = r0 % 128
            com.facetec.sdk.bl.aT = r0
            com.facetec.sdk.da r0 = r9.i
            boolean r10 = r10.d
            com.facetec.sdk.bl$$ExternalSyntheticLambda3 r1 = new com.facetec.sdk.bl$$ExternalSyntheticLambda3
            r1.<init>()
            r0.a(r10, r11, r1)
        L43:
            return
        L44:
            boolean r10 = r9.F()
            if (r10 != 0) goto Lbb
            int r10 = com.facetec.sdk.bl.aT
            int r10 = r10 + 19
            int r11 = r10 % 128
            com.facetec.sdk.bl.aO = r11
            int r10 = r10 % 2
            if (r10 == 0) goto L80
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r1[r8] = r9
            int r7 = com.facetec.sdk.oh.a.c()
            int r2 = com.facetec.sdk.oh.a.c()
            r3 = 1387399372(0x52b208cc, float:3.8232588E11)
            r4 = -1387399352(0xffffffffad4df748, float:-1.1707808E-11)
            int r5 = com.facetec.sdk.oh.a.c()
            int r6 = com.facetec.sdk.oh.a.c()
            java.lang.Object r10 = d(r1, r2, r3, r4, r5, r6, r7)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            r11 = 47
            int r11 = r11 / r8
            if (r10 == 0) goto Lb8
            goto La6
        L80:
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r0[r8] = r9
            int r6 = com.facetec.sdk.oh.a.c()
            int r1 = com.facetec.sdk.oh.a.c()
            r2 = 1387399372(0x52b208cc, float:3.8232588E11)
            r3 = -1387399352(0xffffffffad4df748, float:-1.1707808E-11)
            int r4 = com.facetec.sdk.oh.a.c()
            int r5 = com.facetec.sdk.oh.a.c()
            java.lang.Object r10 = d(r0, r1, r2, r3, r4, r5, r6)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto Lb8
        La6:
            com.facetec.sdk.bt r10 = r9.S
            boolean r10 = r10.b
            if (r10 == 0) goto Lad
            goto Lb8
        Lad:
            com.facetec.sdk.bt r10 = r9.S
            com.facetec.sdk.bl$$ExternalSyntheticLambda2 r11 = new com.facetec.sdk.bl$$ExternalSyntheticLambda2
            r11.<init>()
            r10.a(r11)
            goto Lbb
        Lb8:
            r9.N()
        Lbb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.c(com.facetec.sdk.bq, java.lang.String):void");
    }

    public /* synthetic */ void aw() {
        if (F()) {
            return;
        }
        int i = aO + 17;
        aT = i % 128;
        if (i % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.i == null) {
            return;
        }
        if (this.i != null) {
            this.i.a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda56
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.aN();
                }
            });
        } else {
            N();
            aT = (aO + 63) % 128;
        }
    }

    protected final void C() {
        aO = (aT + 5) % 128;
        Object obj = null;
        t.c(this, com.facetec.sdk.c.DEVELOPER_USED_ID_SCAN_CALLBACK, "cancel", (Throwable) null);
        d(new Object[]{this, this.aB.getStatus()}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
        int i = aT + 55;
        aO = i % 128;
        if (i % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private void d(int i) {
        if (this.i == null || isFinishing()) {
            aT = (aO + 69) % 128;
        } else if (i != 0) {
            this.i.d(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda59
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.au();
                }
            }, i);
        } else {
            aO = (aT + 3) % 128;
            ab();
        }
    }

    public /* synthetic */ void au() {
        aT = (aO + 121) % 128;
        ab();
        int i = aT + 85;
        aO = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void ab() {
        aT = (aO + 1) % 128;
        if (!isFinishing()) {
            getFragmentManager().beginTransaction().remove(this.i).commitAllowingStateLoss();
            this.i = null;
        } else {
            aT = (aO + 63) % 128;
        }
    }

    public /* synthetic */ void j(boolean z) {
        m mVar;
        if (!(!bj.e())) {
            this.P = cq.a((Context) this, false);
            this.Q = cq.e(this, false);
            if (this.Q.length > 0) {
                this.E = BitmapFactory.decodeByteArray(this.Q[0], 0, this.Q[0].length);
            }
        }
        try {
            if (bj.c() && z) {
                FaceTecSessionResult faceTecSessionResult = new FaceTecSessionResult(FaceTecSessionStatus.SESSION_UNSUCCESSFUL, this.P, this.Q, cq.s());
                faceTecSessionResult.e(cn.b);
                m mVar2 = this.f140o;
                if (mVar2 != null) {
                    mVar2.c(faceTecSessionResult, bj.e);
                }
            }
        } catch (Exception unused) {
        }
        if (bj.c() && (mVar = this.f140o) != null) {
            int i = aO + 45;
            aT = i % 128;
            if (i % 2 != 0) {
                mVar.c();
                aT = (aO + 101) % 128;
            } else {
                mVar.c();
                throw null;
            }
        }
        if (this.e != null) {
            this.e.b();
        }
        aO = (aT + 63) % 128;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        final bl blVar = (bl) objArr[0];
        final boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = aT;
        aO = (i + 73) % 128;
        Object obj = null;
        if (!blVar.ab) {
            blVar.ab = true;
            eb.i();
            dk.e(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda31
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.j(zBooleanValue);
                }
            }).d(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda32
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.av();
                }
            });
            int i2 = aT;
            aO = ((i2 ^ 85) + ((i2 & 85) << 1)) % 128;
            return null;
        }
        int i3 = ((i | 91) << 1) - (i ^ 91);
        aO = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ void at() {
        m mVar;
        aT = (aO + 91) % 128;
        cn cnVar = this.a;
        if (cnVar != null) {
            cnVar.g();
        }
        try {
            this.O = cq.s();
        } catch (Exception e) {
            ay.c(e.getMessage());
        }
        if (bj.e() && this.V) {
            this.P = cq.a((Context) this, true);
            this.Q = cq.e(this, true);
            if (this.Q.length > 0) {
                this.E = BitmapFactory.decodeByteArray(this.Q[0], 0, this.Q[0].length);
            }
        }
        if (bj.c() && (mVar = this.f140o) != null) {
            mVar.c();
        }
        if (this.e != null) {
            aO = (aT + 125) % 128;
            this.e.b();
            aO = (aT + 55) % 128;
        }
        aT = (aO + 125) % 128;
    }

    public /* synthetic */ void ar() {
        this.X = false;
        FaceTecSessionResult faceTecSessionResult = new FaceTecSessionResult(FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY, this.P, this.Q, this.O);
        faceTecSessionResult.e(cn.b);
        if (FaceTecSessionActivity.e != null) {
            this.aa = true;
            this.B = faceTecSessionResult;
            if (faceTecSessionResult.getStatus() != null) {
                aO = (aT + 45) % 128;
                t.c(this, com.facetec.sdk.c.FACESCAN_CALLBACK_CALLED, this.B.getStatus().toString(), (Throwable) null);
            }
            FaceTecSessionActivity.e.processSessionWhileFaceTecSDKWaits(faceTecSessionResult, new be(this));
            aO = (aT + 9) % 128;
            return;
        }
        e(FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY);
    }

    private void Y() {
        aT = (aO + 83) % 128;
        dk.e(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda38
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.at();
            }
        }).d(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda39
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.ar();
            }
        });
        aT = (aO + 9) % 128;
    }

    private void a(final FaceTecIDScanNextStep faceTecIDScanNextStep, final boolean z, final boolean z2) {
        Z();
        t.g = 0;
        this.aE = new dg(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda58
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(z, z2, faceTecIDScanNextStep);
            }
        });
        Timer timer = new Timer();
        this.aC = timer;
        timer.scheduleAtFixedRate(this.aE, 0L, 1000L);
        aO = (aT + 85) % 128;
    }

    private static /* synthetic */ Object p(Object[] objArr) throws Throwable {
        final bl blVar = (bl) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        boolean zBooleanValue2 = ((Boolean) objArr[2]).booleanValue();
        final FaceTecIDScanNextStep faceTecIDScanNextStep = (FaceTecIDScanNextStep) objArr[3];
        boolean z = t.c;
        if (bd.c) {
            aT = (aO + 21) % 128;
            z = t.c && t.j;
            aT = (aO + 117) % 128;
        }
        if ((!z) && t.g < 300) {
            t.g++;
            return null;
        }
        if (!zBooleanValue) {
            if (t.g >= 300) {
                aO = (aT + 45) % 128;
                t.b(blVar, "i", t.g);
            }
            if (blVar.R != null || blVar.i == null) {
                d(new Object[]{blVar, blVar.aB.getStatus()}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
            } else {
                blVar.a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda27
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.an();
                    }
                });
            }
        } else if (blVar.i != null) {
            if (t.g >= 300) {
                t.b(blVar, "f", t.g);
            }
            if (zBooleanValue2) {
                int i = aO + 51;
                aT = i % 128;
                if (i % 2 == 0) {
                    blVar.F();
                    throw null;
                }
                if (!(!blVar.F())) {
                    blVar.Z();
                    return null;
                }
                blVar.i.a(false, null, new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda25
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.ap();
                    }
                });
            } else {
                blVar.i.a(true, FaceTecCustomization.overrideResultScreenSuccessMessage, new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda26
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.c(faceTecIDScanNextStep);
                    }
                });
            }
        }
        blVar.Z();
        return null;
    }

    public /* synthetic */ void ap() {
        int i = aO + 47;
        aT = i % 128;
        G();
        if (i % 2 == 0) {
            throw null;
        }
    }

    public /* synthetic */ void c(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        int i = aT + 87;
        aO = i % 128;
        a(faceTecIDScanNextStep);
        if (i % 2 != 0) {
            int i2 = 50 / 0;
        }
    }

    public /* synthetic */ void an() {
        int i = aT + 57;
        aO = i % 128;
        if (i % 2 == 0) {
            d(new Object[]{this, this.aB.getStatus()}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
            return;
        }
        d(new Object[]{this, this.aB.getStatus()}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private void Z() {
        aT = (aO + 35) % 128;
        Timer timer = this.aC;
        Object obj = null;
        if (timer != null) {
            timer.cancel();
            this.aC = null;
            aT = (aO + 55) % 128;
        }
        TimerTask timerTask = this.aE;
        if (timerTask != null) {
            int i = aO + 103;
            aT = i % 128;
            if (i % 2 != 0) {
                timerTask.cancel();
                this.aE = null;
            } else {
                timerTask.cancel();
                this.aE = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    final void B() {
        aa();
        this.aF = new dg(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda65
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.aq();
            }
        });
        Timer timer = new Timer();
        this.aG = timer;
        timer.scheduleAtFixedRate(this.aF, 250L, 500L);
        aT = (aO + 53) % 128;
    }

    private static /* synthetic */ Object m(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        aT = (aO + 35) % 128;
        if (!(!ea.b(blVar))) {
            blVar.q.d(false, true);
            blVar.aa();
        }
        int i = aT + 71;
        aO = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private void aa() {
        Timer timer = this.aG;
        if (timer != null) {
            timer.cancel();
            this.aG = null;
        }
        TimerTask timerTask = this.aF;
        if (timerTask != null) {
            int i = aT + 121;
            aO = i % 128;
            if (i % 2 != 0) {
                timerTask.cancel();
                this.aF = null;
                int i2 = 4 / 0;
            } else {
                timerTask.cancel();
                this.aF = null;
            }
            aT = (aO + 79) % 128;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void e(com.facetec.sdk.FaceTecIDScanNextStep r6, boolean r7) {
        /*
            r5 = this;
            com.facetec.sdk.cn r0 = r5.a
            if (r0 != 0) goto L5
            return
        L5:
            com.facetec.sdk.cn r0 = r5.a
            r0.b()
            r5.T()
            com.facetec.sdk.az r0 = r5.e
            r1 = 0
            if (r0 == 0) goto L54
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 105
            int r2 = r0 % 128
            com.facetec.sdk.bl.aO = r2
            int r0 = r0 % 2
            java.lang.String r2 = "FaceScan"
            if (r0 == 0) goto L2e
            android.app.FragmentManager r0 = r5.getFragmentManager()
            android.app.Fragment r0 = r0.findFragmentByTag(r2)
            r2 = 77
            int r2 = r2 / r1
            if (r0 == 0) goto L51
            goto L38
        L2e:
            android.app.FragmentManager r0 = r5.getFragmentManager()
            android.app.Fragment r0 = r0.findFragmentByTag(r2)
            if (r0 == 0) goto L51
        L38:
            android.app.FragmentManager r0 = r5.getFragmentManager()
            android.app.FragmentTransaction r0 = r0.beginTransaction()
            com.facetec.sdk.az r2 = r5.e
            android.app.FragmentTransaction r0 = r0.remove(r2)
            r0.commitAllowingStateLoss()
            int r0 = com.facetec.sdk.bl.aT
            int r0 = r0 + 75
            int r0 = r0 % 128
            com.facetec.sdk.bl.aO = r0
        L51:
            r0 = 0
            r5.e = r0
        L54:
            com.facetec.sdk.bw r0 = r5.z
            if (r0 != 0) goto L68
            int r0 = com.facetec.sdk.bl.aO
            int r0 = r0 + 105
            int r0 = r0 % 128
            com.facetec.sdk.bl.aT = r0
            boolean r0 = r5.g
            com.facetec.sdk.bw r0 = com.facetec.sdk.bw.a(r1, r0)
            r5.z = r0
        L68:
            boolean r0 = r5.g
            if (r0 != 0) goto L8b
            com.facetec.sdk.FaceTecSessionResult r0 = new com.facetec.sdk.FaceTecSessionResult
            com.facetec.sdk.FaceTecSessionResult r1 = r5.B
            com.facetec.sdk.FaceTecSessionStatus r1 = r1.getStatus()
            byte[][] r2 = r5.P
            byte[][] r3 = r5.Q
            byte[] r4 = r5.O
            r0.<init>(r1, r2, r3, r4)
            r5.B = r0
            com.facetec.sdk.bl$d r0 = r5.H
            com.facetec.sdk.bl$d r1 = com.facetec.sdk.bl.d.FACESCAN_SESSION_STARTED
            if (r0 != r1) goto L8b
            com.facetec.sdk.cn r0 = r5.a
            r1 = 1
            r0.e(r1)
        L8b:
            r5.C = r6
            com.facetec.sdk.bw r6 = r5.z
            r6.b(r7)
            com.facetec.sdk.bw r6 = r5.z
            boolean r7 = r5.n
            r6.e(r7)
            r5.ac()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.e(com.facetec.sdk.FaceTecIDScanNextStep, boolean):void");
    }

    private void ac() {
        aT = (aO + 105) % 128;
        this.at = true;
        this.D = UUID.randomUUID().toString();
        this.a.a(this.z.n);
        getFragmentManager().beginTransaction().replace(this.aq, this.z, "IDScan").commitAllowingStateLoss();
        if (!this.g) {
            return;
        }
        aT = (aO + 27) % 128;
        d(t.b.USER_WAS_SUCCESSFUL, true);
    }

    public void r() {
        synchronized (this) {
            aT = (aO + 73) % 128;
            this.z.e();
            int i = aO + 85;
            aT = i % 128;
            if (i % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    public /* synthetic */ byte[] c(JSONObject jSONObject, String str) {
        SharedPreferences sharedPreferencesG;
        String str2;
        boolean z;
        int i = aT + 117;
        aO = i % 128;
        if (i % 2 != 0) {
            sharedPreferencesG = bj.g(this);
            str2 = as.ab;
            z = true;
        } else {
            sharedPreferencesG = bj.g(this);
            str2 = as.ab;
            z = false;
        }
        boolean z2 = sharedPreferencesG.getBoolean(str2, z);
        byte[] bArrP = cq.p(str, this.D, jSONObject.toString(), z2);
        int i2 = aO + 29;
        aT = i2 % 128;
        if (i2 % 2 != 0) {
            return bArrP;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    final void a(final JSONObject jSONObject) {
        aT = (aO + 69) % 128;
        d(0);
        da.c cVar = da.c.USER_CONFIRMED_INFO;
        this.aL = cVar;
        this.i = da.a(true, cVar);
        getFragmentManager().beginTransaction().setCustomAnimations(R.animator.facetec_no_delay_fade_in, 0).add(this.aq, this.i, "Results").commitAllowingStateLoss();
        d(new Object[]{this, new c() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda68
            @Override // com.facetec.sdk.bl.c
            public final byte[] getIdScanBytes(String str) {
                return this.f$0.c(jSONObject, str);
            }
        }}, oh.a.c(), -2120258639, 2120258652, oh.a.c(), oh.a.c(), oh.a.c());
        aT = (aO + 105) % 128;
    }

    private static /* synthetic */ Object h(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        aO = (aT + 41) % 128;
        blVar.f141x.setEnabled(true);
        int i = aT + 61;
        aO = i % 128;
        if (i % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object l(java.lang.Object[] r6) {
        /*
            r0 = 0
            r1 = r6[r0]
            com.facetec.sdk.bl r1 = (com.facetec.sdk.bl) r1
            r2 = 1
            r6 = r6[r2]
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r2 = com.facetec.sdk.bl.aO
            int r2 = r2 + 123
            int r3 = r2 % 128
            com.facetec.sdk.bl.aT = r3
            int r2 = r2 % 2
            r4 = 0
            if (r2 != 0) goto L23
            android.widget.ImageView r2 = r1.f141x
            r5 = 73
            int r5 = r5 / r0
            if (r2 == 0) goto L6f
            goto L27
        L23:
            android.widget.ImageView r0 = r1.f141x
            if (r0 == 0) goto L6f
        L27:
            int r3 = r3 + 97
            int r0 = r3 % 128
            com.facetec.sdk.bl.aO = r0
            int r3 = r3 % 2
            if (r3 != 0) goto L63
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.a
            com.facetec.sdk.FaceTecCancelButtonCustomization r0 = r0.f123o
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r0 = r0.d
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r2 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM
            if (r0 != r2) goto L6f
            android.widget.ImageView r0 = r1.f141x
            android.view.ViewPropertyAnimator r0 = r0.animate()
            r2 = 1065353216(0x3f800000, float:1.0)
            android.view.ViewPropertyAnimator r0 = r0.alpha(r2)
            r2 = 500(0x1f4, double:2.47E-321)
            android.view.ViewPropertyAnimator r0 = r0.setDuration(r2)
            long r2 = (long) r6
            android.view.ViewPropertyAnimator r6 = r0.setStartDelay(r2)
            android.view.ViewPropertyAnimator r6 = r6.setListener(r4)
            com.facetec.sdk.bl$$ExternalSyntheticLambda57 r0 = new com.facetec.sdk.bl$$ExternalSyntheticLambda57
            r0.<init>()
            android.view.ViewPropertyAnimator r6 = r6.withEndAction(r0)
            r6.start()
            goto L6f
        L63:
            com.facetec.sdk.FaceTecCustomization r6 = com.facetec.sdk.FaceTecSDK.a
            com.facetec.sdk.FaceTecCancelButtonCustomization r6 = r6.f123o
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r6 = r6.d
            com.facetec.sdk.FaceTecCancelButtonCustomization$ButtonLocation r6 = com.facetec.sdk.FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM
            r4.hashCode()
            throw r4
        L6f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bl.l(java.lang.Object[]):java.lang.Object");
    }

    private void af() {
        aT = (aO + 99) % 128;
        if (this.f141x != null && FaceTecSDK.a.f123o.d == FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
            aT = (aO + 55) % 128;
            this.f141x.setEnabled(false);
            this.f141x.animate().alpha(0.0f).setDuration(300L).setStartDelay(0L).setListener(null).withEndAction(null).start();
        }
        int i = aT + 119;
        aO = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object f(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        aT = (aO + 79) % 128;
        blVar.Z = true;
        Object obj = null;
        if (blVar.aB.getStatus() != null) {
            int i = aO + 107;
            aT = i % 128;
            if (i % 2 != 0) {
                t.c(blVar, com.facetec.sdk.c.ID_SCAN_CALLBACK_CALLED, blVar.aB.getStatus().toString(), (Throwable) null);
            } else {
                t.c(blVar, com.facetec.sdk.c.ID_SCAN_CALLBACK_CALLED, blVar.aB.getStatus().toString(), (Throwable) null);
                obj.hashCode();
                throw null;
            }
        }
        FaceTecSessionActivity.i.processIDScanWhileFaceTecSDKWaits(blVar.aB, new bs(blVar));
        return null;
    }

    public /* synthetic */ void ak() {
        aT = (aO + 45) % 128;
        this.q.d(false, false);
        aO = (aT + 21) % 128;
    }

    public /* synthetic */ void ai() {
        da daVar;
        String str;
        Runnable runnable;
        aT = (aO + 95) % 128;
        this.av.setVisibility(4);
        if (this.i != null && this.z != null) {
            int i = aT + 63;
            aO = i % 128;
            if (i % 2 != 0) {
                daVar = this.i;
                str = this.ax;
                runnable = new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.ak();
                    }
                };
            } else {
                daVar = this.i;
                str = this.ax;
                runnable = new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.ak();
                    }
                };
            }
            daVar.a(true, str, runnable);
        }
        int i2 = aT + 73;
        aO = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        int i = aO + 7;
        aT = i % 128;
        if (i % 2 == 0) {
            super.onNewIntent(intent);
            int i2 = 92 / 0;
            if (this.q == null) {
                return;
            }
        } else {
            super.onNewIntent(intent);
            if (this.q == null) {
                return;
            }
        }
        if (this.q.c != null) {
            this.t = true;
            if (this.q.c.a(intent, this.q.d)) {
                aT = (aO + 93) % 128;
                this.q.a();
            }
        }
    }

    public /* synthetic */ void j(String str) {
        int i = aO + 75;
        aT = i % 128;
        if (i % 2 == 0) {
            this.i.e(true, true, str, new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda35
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.al();
                }
            });
        } else {
            this.i.e(false, true, str, new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda35
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.al();
                }
            });
        }
        int i2 = aO + 45;
        aT = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ byte[] f(String str) {
        aT = (aO + 11) % 128;
        byte[] bArrQ = cq.q(str, this.D, false, true, bj.g(this).getBoolean(as.ab, false));
        int i = aT + 45;
        aO = i % 128;
        if (i % 2 == 0) {
            return bArrQ;
        }
        throw null;
    }

    public /* synthetic */ void am() {
        aT = (aO + 11) % 128;
        getFragmentManager().beginTransaction().remove(this.i).commitAllowingStateLoss();
        this.i = null;
        da.c cVar = da.c.SKIPPED_NFC;
        this.aL = cVar;
        this.i = da.a(true, cVar);
        getFragmentManager().beginTransaction().add(this.aq, this.i, "Results").commitAllowingStateLoss();
        d(new Object[]{this, new c() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda30
            @Override // com.facetec.sdk.bl.c
            public final byte[] getIdScanBytes(String str) {
                return this.f$0.f(str);
            }
        }}, oh.a.c(), -2120258639, 2120258652, oh.a.c(), oh.a.c(), oh.a.c());
        aO = (aT + 51) % 128;
    }

    public /* synthetic */ void al() {
        int i = aT + 3;
        aO = i % 128;
        if (i % 2 == 0) {
            this.i.c(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda55
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.am();
                }
            });
        } else {
            this.i.c(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda55
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.am();
                }
            });
            throw null;
        }
    }

    final void D() {
        aT = (aO + 65) % 128;
        final String str = (String) dm.b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{cc.SKIPPED, Boolean.valueOf(this.ar)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748);
        this.i.a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.j(str);
            }
        }, 500L);
        int i = aO + 13;
        aT = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ byte[] e(boolean z, String str) {
        SharedPreferences sharedPreferencesG;
        String str2;
        boolean z2;
        int i = aT + 77;
        aO = i % 128;
        if (i % 2 != 0) {
            sharedPreferencesG = bj.g(this);
            str2 = as.ab;
            z2 = true;
        } else {
            sharedPreferencesG = bj.g(this);
            str2 = as.ab;
            z2 = false;
        }
        return cq.q(str, this.D, z, z2, sharedPreferencesG.getBoolean(str2, z2));
    }

    public /* synthetic */ void f(final boolean z) {
        aT = (aO + 31) % 128;
        getFragmentManager().beginTransaction().remove(this.i).commitAllowingStateLoss();
        this.i = null;
        da.c cVar = da.c.NFC;
        this.aL = cVar;
        this.i = da.a(true, cVar);
        getFragmentManager().beginTransaction().add(this.aq, this.i, "Results").commitAllowingStateLoss();
        d(new Object[]{this, new c() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda1
            @Override // com.facetec.sdk.bl.c
            public final byte[] getIdScanBytes(String str) {
                return this.f$0.e(z, str);
            }
        }}, oh.a.c(), -2120258639, 2120258652, oh.a.c(), oh.a.c(), oh.a.c());
        aO = (aT + 29) % 128;
    }

    public /* synthetic */ void i(final boolean z) {
        aT = (aO + 55) % 128;
        this.i.c(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda48
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f(z);
            }
        });
        int i = aO + 7;
        aT = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    public /* synthetic */ void a(final boolean z, String str) {
        int i = aO + 71;
        aT = i % 128;
        if (i % 2 != 0) {
            this.i.e(z, z, str, new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda47
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.i(z);
                }
            });
            aT = (aO + 25) % 128;
        } else {
            this.i.e(z, z, str, new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda47
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.i(z);
                }
            });
            throw null;
        }
    }

    private static /* synthetic */ Object s(Object[] objArr) {
        final String str;
        final bl blVar = (bl) objArr[0];
        final boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        Object obj = null;
        if (!zBooleanValue) {
            str = (String) dm.b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{cc.FINISHED_WITH_ERROR, Boolean.valueOf(blVar.ar)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748);
            aO = (aT + 41) % 128;
        } else {
            int i = aO + 115;
            aT = i % 128;
            if (i % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            str = (String) dm.b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{cc.FINISHED_WITH_SUCCESS, Boolean.valueOf(blVar.ar)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748);
        }
        blVar.i.a(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(zBooleanValue, str);
            }
        }, 500L);
        return null;
    }

    private void e(final t.b bVar) {
        aO = (aT + 93) % 128;
        if (bj.c()) {
            final String str = cn.b;
            dk.e(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda62
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c(str, bVar);
                }
            });
            int i = aT + 95;
            aO = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public /* synthetic */ void d(t.b bVar, String str, String str2, boolean z) {
        int i = (aT + 119) % 128;
        aO = i;
        m mVar = this.f140o;
        if (mVar != null) {
            int i2 = i + 67;
            aT = i2 % 128;
            int i3 = i2 % 2;
            boolean z2 = this.g;
            if (i3 != 0) {
                mVar.a(bVar, str, str2, z2, z);
                aT = (aO + 5) % 128;
            } else {
                mVar.a(bVar, str, str2, z2, z);
                throw null;
            }
        }
    }

    private void d(final t.b bVar, final boolean z) {
        aT = (aO + 73) % 128;
        if (bj.c()) {
            final String str = cn.b;
            final String str2 = this.D;
            dk.e(new Runnable() { // from class: com.facetec.sdk.bl$$ExternalSyntheticLambda45
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.d(bVar, str, str2, z);
                }
            });
            int i = aO + 91;
            aT = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
        }
    }

    private static /* synthetic */ Object i(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        int i = aO + 45;
        aT = i % 128;
        Object obj = null;
        if (i % 2 != 0) {
            blVar.P = null;
            blVar.Q = null;
            blVar.O = null;
            return null;
        }
        blVar.P = null;
        blVar.Q = null;
        blVar.O = null;
        obj.hashCode();
        throw null;
    }

    private boolean ag() {
        aO = (aT + 107) % 128;
        if (this.j != null && this.j.c()) {
            return true;
        }
        int i = aO + 117;
        aT = i % 128;
        if (i % 2 != 0) {
            return false;
        }
        throw null;
    }

    private static /* synthetic */ Object t(Object[] objArr) {
        bl blVar = (bl) objArr[0];
        aT = (aO + 31) % 128;
        if (blVar.S != null) {
            int i = aT + 75;
            aO = i % 128;
            bt btVar = blVar.S;
            if (i % 2 != 0) {
                btVar.c();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (btVar.c()) {
                aO = (aT + 55) % 128;
                return true;
            }
        }
        return false;
    }

    private boolean ae() {
        if (this.i != null) {
            aO = (aT + 77) % 128;
            if (this.i.c() && !this.t) {
                int i = aT;
                int i2 = i + 109;
                aO = i2 % 128;
                if (i2 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (!this.aj) {
                    aO = (i + 69) % 128;
                    return true;
                }
            }
        }
        aO = (aT + 109) % 128;
        return false;
    }

    public /* synthetic */ void a(String str, c cVar) {
        aT = (aO + 49) % 128;
        this.aB.b = str;
        byte[][] bArrY = cq.y();
        byte[][] bArrW = cq.w();
        FaceTecIDScanResult faceTecIDScanResult = this.aB;
        if (bArrY != null) {
            int i = aO + 11;
            aT = i % 128;
            for (int i2 = i % 2 == 0 ? 1 : 0; i2 < bArrY.length; i2++) {
                faceTecIDScanResult.d.add(Base64.encodeToString(bArrY[i2], 2));
            }
        }
        FaceTecIDScanResult faceTecIDScanResult2 = this.aB;
        if (bArrW != null) {
            int i3 = aO + 97;
            aT = i3 % 128;
            for (int i4 = i3 % 2 != 0 ? 0 : 1; i4 < bArrW.length; i4++) {
                faceTecIDScanResult2.e.add(Base64.encodeToString(bArrW[i4], 2));
            }
        }
        this.aB.a = cVar.getIdScanBytes(str);
    }

    public /* synthetic */ void av() {
        FaceTecSessionActivity faceTecSessionActivity;
        this.ab = false;
        this.f = (cx) getFragmentManager().findFragmentByTag("RetryFaceScan");
        if (this.f != null) {
            int i = aO + 49;
            aT = i % 128;
            Object obj = null;
            if (i % 2 == 0) {
                dd ddVar = this.f.l;
                obj.hashCode();
                throw null;
            }
            if (this.f.l != null) {
                dd ddVar2 = this.f.l;
                if (ddVar2.f166o == null && (faceTecSessionActivity = (FaceTecSessionActivity) ddVar2.getActivity()) != null) {
                    ddVar2.f166o = faceTecSessionActivity.E;
                    ddVar2.c.setAlpha(0.0f);
                    ddVar2.b();
                    ddVar2.c.animate().alpha(1.0f).setDuration(400L).setListener(null);
                }
            }
        }
        aO = (aT + 111) % 128;
    }

    public /* synthetic */ void aP() throws Throwable {
        Object[] objArr;
        char c2;
        int i;
        Object[] objArr2;
        aT = (aO + 33) % 128;
        cq.e();
        cq.d();
        cq.I(com.facetec.sdk.d.a());
        Object objD = al.d(-1876633077);
        if (objD == null) {
            char cRed = (char) (1537 - Color.red(0));
            int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
            byte b = (byte) (-1);
            byte b2 = (byte) (b + 1);
            Object[] objArr3 = new Object[1];
            aW(b, b2, (byte) (b2 + 1), objArr3);
            objD = al.c(cRed, (keyRepeatTimeout >> 16) + 708, 22 - packedPositionGroup, 936091891, false, (String) objArr3[0], null);
        }
        long j = ((Field) objD).getLong(null);
        Object[] objArr4 = new Object[1];
        aX(null, null, (Process.myPid() >> 22) + 127, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        aX(null, null, (Process.myPid() >> 22) + 127, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(-1877556598);
        if (objD2 == null) {
            char cResolveSize = (char) (View.resolveSize(0, 0) + 1537);
            long elapsedCpuTime = Process.getElapsedCpuTime();
            float maxVolume = AudioTrack.getMaxVolume();
            byte b3 = (byte) (-1);
            byte b4 = (byte) (b3 + 1);
            Object[] objArr6 = new Object[1];
            aW(b3, b4, b4, objArr6);
            objD2 = al.c(cResolveSize, (elapsedCpuTime > 0L ? 1 : (elapsedCpuTime == 0L ? 0 : -1)) + 707, (maxVolume > 0.0f ? 1 : (maxVolume == 0.0f ? 0 : -1)) + 21, 939112562, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            aO = (aT + 121) % 128;
            Object objD3 = al.d(-1874786035);
            if (objD3 == null) {
                char c3 = (char) (1537 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)));
                int offsetBefore = TextUtils.getOffsetBefore("", 0);
                int packedPositionGroup2 = ExpandableListView.getPackedPositionGroup(0L);
                byte b5 = (byte) (-1);
                byte b6 = (byte) (b5 + 1);
                Object[] objArr7 = new Object[1];
                aW(b5, b6, (byte) (b6 + 3), objArr7);
                objD3 = al.c(c3, offsetBefore + 708, 22 - packedPositionGroup2, 934179829, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objD3).get(null);
            objArr = new Object[]{new int[1], new int[]{((int[]) objArr8[1])[0]}, (String[]) objArr8[2], new int[]{((int[]) objArr8[3])[0]}};
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            int i2 = ~iUptimeMillis;
            int i3 = (((((~((-1366688188) | i2)) | (~((-229133934) | iUptimeMillis))) * 210) + 1149284602) + (((~(iUptimeMillis | (-1347813779))) | (~(i2 | (-210259525)))) * 210)) - 338624265;
            int i4 = (i3 << 13) ^ i3;
            int i5 = i4 ^ (i4 >>> 17);
            ((int[]) objArr[0])[0] = i5 ^ (i5 << 5);
            c2 = 3;
        } else {
            Object[] objArr9 = new Object[1];
            aX(null, null, 127 - TextUtils.indexOf("", "", 0, 0), "\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0096\u0082\u0081\u008f\u0087\u0081\u0095\u0081\u0094", objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            aX(null, null, Color.blue(0) + 127, "\u008c\u0083\u0085\u008e\u0098\u0088\u0081\u0097\u008a\u008b\u0086\u008b\u0082\u008c\u0083\u0086", objArr10);
            try {
                Object[] objArr11 = {Integer.valueOf(((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, this)).intValue()), 0, -338624265};
                Object objD4 = al.d(1329445289);
                if (objD4 == null) {
                    char cIndexOf = (char) (1537 - TextUtils.indexOf("", ""));
                    int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0);
                    int iMyPid = Process.myPid();
                    byte b7 = (byte) (-1);
                    byte b8 = (byte) (b7 + 1);
                    Object[] objArr12 = new Object[1];
                    aW(b7, b8, (byte) (b8 + 3), objArr12);
                    objD4 = al.c(cIndexOf, 708 - iResolveSizeAndState, (iMyPid >> 22) + 22, -388840623, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
                }
                objArr = (Object[]) ((Method) objD4).invoke(null, objArr11);
                Object objD5 = al.d(-1874786035);
                if (objD5 == null) {
                    char cNormalizeMetaState = (char) (1537 - KeyEvent.normalizeMetaState(0));
                    double dConvertQuartSecToDecDegrees = CdmaCellLocation.convertQuartSecToDecDegrees(0);
                    int size = View.MeasureSpec.getSize(0);
                    byte b9 = (byte) (-1);
                    byte b10 = (byte) (b9 + 1);
                    Object[] objArr13 = new Object[1];
                    aW(b9, b10, (byte) (b10 + 3), objArr13);
                    objD5 = al.c(cNormalizeMetaState, (dConvertQuartSecToDecDegrees > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (dConvertQuartSecToDecDegrees == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 708, size + 22, 934179829, false, (String) objArr13[0], null);
                }
                ((Field) objD5).set(null, objArr);
                try {
                    Object[] objArr14 = new Object[1];
                    aX(null, null, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 127, "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    aX(null, null, 175 - AndroidCharacter.getMirror('0'), "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(-1877556598);
                    if (objD6 == null) {
                        char bitsPerPixel = (char) (1536 - ImageFormat.getBitsPerPixel(0));
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        int maxKeyCode = KeyEvent.getMaxKeyCode();
                        byte b11 = (byte) (-1);
                        byte b12 = (byte) (b11 + 1);
                        Object[] objArr16 = new Object[1];
                        aW(b11, b12, b12, objArr16);
                        objD6 = al.c(bitsPerPixel, 709 - (jUptimeMillis > 0L ? 1 : (jUptimeMillis == 0L ? 0 : -1)), 22 - (maxKeyCode >> 16), 939112562, false, (String) objArr16[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(-1876633077);
                    if (objD7 == null) {
                        char longPressTimeout = (char) (1537 - (ViewConfiguration.getLongPressTimeout() >> 16));
                        int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
                        float fComplexToFloat = TypedValue.complexToFloat(0);
                        byte b13 = (byte) (-1);
                        byte b14 = (byte) (b13 + 1);
                        Object[] objArr17 = new Object[1];
                        aW(b13, b14, (byte) (b14 + 1), objArr17);
                        objD7 = al.c(longPressTimeout, 708 - (doubleTapTimeout >> 16), (fComplexToFloat > 0.0f ? 1 : (fComplexToFloat == 0.0f ? 0 : -1)) + 22, 936091891, false, (String) objArr17[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
                    c2 = 3;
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
        Object obj = objArr[c2];
        int i6 = ((int[]) obj)[0];
        Object obj2 = objArr[1];
        int i7 = ((int[]) obj2)[0];
        if (i7 == i6) {
            int i8 = ((int[]) objArr[0])[0];
            Object[] objArr18 = {new int[1], new int[]{((int[]) obj2)[0]}, (String[]) objArr[2], new int[]{((int[]) obj)[0]}};
            int iIdentityHashCode = System.identityHashCode(this);
            int i9 = ~iIdentityHashCode;
            int i10 = i8 + (((~(i9 | (-603399069))) | 13632272 | (~(992423052 | i9))) * 464) + 1714324264 + (((-589766797) | iIdentityHashCode) * (-464)) + (((~(iIdentityHashCode | 992423052)) | 13632272) * 464);
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            i = 0;
            ((int[]) objArr18[0])[0] = i12 ^ (i12 << 5);
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr = (String[]) objArr[2];
            if (strArr != null) {
                aO = (aT + 63) % 128;
                for (String str : strArr) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i7];
            int i13 = i7 - 1;
            iArr[i13] = 1;
            Toast.makeText((Context) null, iArr[((i7 * i13) % 2) - 1], 1).show();
            int i14 = ((int[]) objArr[0])[0];
            Object[] objArr19 = {new int[1], new int[]{((int[]) objArr[1])[0]}, (String[]) objArr[2], new int[]{((int[]) objArr[3])[0]}};
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i15 = i14 + (((~(275747947 | r1)) * (-560)) - 1992010872) + ((~(iElapsedRealtime | (-1317022613))) * (-560)) + (((~(1320074173 | (~iElapsedRealtime))) | 272696386) * 560);
            int i16 = (i15 << 13) ^ i15;
            int i17 = i16 ^ (i16 >>> 17);
            i = 0;
            ((int[]) objArr19[0])[0] = i17 ^ (i17 << 5);
        }
        Object objD8 = al.d(-1876633077);
        if (objD8 == null) {
            char threadPriority = (char) (((Process.getThreadPriority(i) + 20) >> 6) + 1537);
            int iIndexOf = TextUtils.indexOf("", "");
            int deadChar = KeyEvent.getDeadChar(i, i);
            byte b15 = (byte) (-1);
            byte b16 = (byte) (b15 + 1);
            Object[] objArr20 = new Object[1];
            aW(b15, b16, (byte) (b16 + 1), objArr20);
            objD8 = al.c(threadPriority, 708 - iIndexOf, deadChar + 22, 936091891, false, (String) objArr20[0], null);
        }
        long j2 = ((Field) objD8).getLong(null);
        Object[] objArr21 = new Object[1];
        aX(null, null, 127 - View.resolveSize(0, 0), "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr21);
        Class<?> cls4 = Class.forName((String) objArr21[0]);
        Object[] objArr22 = new Object[1];
        aX(null, null, TextUtils.lastIndexOf("", '0', 0, 0) + 128, "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr22);
        long jLongValue3 = ((Long) cls4.getDeclaredMethod((String) objArr22[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD9 = al.d(-1877556598);
        if (objD9 == null) {
            char c4 = (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1537);
            int scrollBarSize = ViewConfiguration.getScrollBarSize();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            byte b17 = (byte) (-1);
            byte b18 = (byte) (b17 + 1);
            Object[] objArr23 = new Object[1];
            aW(b17, b18, b18, objArr23);
            objD9 = al.c(c4, 708 - (scrollBarSize >> 8), iMakeMeasureSpec + 22, 939112562, false, (String) objArr23[0], null);
        }
        if (j2 == ((jLongValue3 - ((((Field) objD9).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD10 = al.d(-1874786035);
            if (objD10 == null) {
                char c5 = (char) (1537 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)));
                int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                float scrollFriction = ViewConfiguration.getScrollFriction();
                byte b19 = (byte) (-1);
                byte b20 = (byte) (b19 + 1);
                Object[] objArr24 = new Object[1];
                aW(b19, b20, (byte) (b20 + 3), objArr24);
                objD10 = al.c(c5, 708 - iMakeMeasureSpec2, (scrollFriction > 0.0f ? 1 : (scrollFriction == 0.0f ? 0 : -1)) + 21, 934179829, false, (String) objArr24[0], null);
            }
            Object[] objArr25 = (Object[]) ((Field) objD10).get(null);
            objArr2 = new Object[]{new int[1], new int[]{((int[]) objArr25[1])[0]}, (String[]) objArr25[2], new int[]{((int[]) objArr25[3])[0]}};
            int i18 = (((((~(567902625 | r0)) | (-1037946792)) * (-160)) - 1937014136) + (((~((~Process.myUid()) | (-1027919496))) | 567902625) * 160)) - 78162966;
            int i19 = (i18 << 13) ^ i18;
            int i20 = i19 ^ (i19 >>> 17);
            ((int[]) objArr2[0])[0] = i20 ^ (i20 << 5);
        } else {
            Object[] objArr26 = new Object[1];
            aX(null, null, 128 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), "\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0096\u0082\u0081\u008f\u0087\u0081\u0095\u0081\u0094", objArr26);
            Class<?> cls5 = Class.forName((String) objArr26[0]);
            Object[] objArr27 = new Object[1];
            aX(null, null, 127 - Color.alpha(0), "\u008c\u0083\u0085\u008e\u0098\u0088\u0081\u0097\u008a\u008b\u0086\u008b\u0082\u008c\u0083\u0086", objArr27);
            Object[] objArr28 = {Integer.valueOf(((Integer) cls5.getMethod((String) objArr27[0], Object.class).invoke(null, this)).intValue()), 0, -78162966};
            Object objD11 = al.d(1329445289);
            if (objD11 == null) {
                char keyRepeatTimeout2 = (char) (1537 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                int scrollBarSize2 = ViewConfiguration.getScrollBarSize();
                int capsMode = TextUtils.getCapsMode("", 0, 0);
                byte b21 = (byte) (-1);
                byte b22 = (byte) (b21 + 1);
                Object[] objArr29 = new Object[1];
                aW(b21, b22, (byte) (b22 + 3), objArr29);
                objD11 = al.c(keyRepeatTimeout2, (scrollBarSize2 >> 8) + 708, 22 - capsMode, -388840623, false, (String) objArr29[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
            }
            objArr2 = (Object[]) ((Method) objD11).invoke(null, objArr28);
            Object objD12 = al.d(-1874786035);
            if (objD12 == null) {
                char fadingEdgeLength = (char) (1537 - (ViewConfiguration.getFadingEdgeLength() >> 16));
                float scrollFriction2 = ViewConfiguration.getScrollFriction();
                int trimmedLength = TextUtils.getTrimmedLength("");
                byte b23 = (byte) (-1);
                byte b24 = (byte) (b23 + 1);
                Object[] objArr30 = new Object[1];
                aW(b23, b24, (byte) (b24 + 3), objArr30);
                objD12 = al.c(fadingEdgeLength, (scrollFriction2 > 0.0f ? 1 : (scrollFriction2 == 0.0f ? 0 : -1)) + 707, trimmedLength + 22, 934179829, false, (String) objArr30[0], null);
            }
            ((Field) objD12).set(null, objArr2);
            try {
                Object[] objArr31 = new Object[1];
                aX(null, null, 127 - TextUtils.getTrimmedLength(""), "\u0091\u0090\u0085\u008f\u008e\u008d\u008c\u008b\u0088\u008a\u0089\u0087\u0088\u0085\u0087\u0083\u0086\u0085\u0084\u0083\u0082\u0081", objArr31);
                Class<?> cls6 = Class.forName((String) objArr31[0]);
                Object[] objArr32 = new Object[1];
                aX(null, null, 127 - (Process.myTid() >> 22), "\u008c\u008d\u0086\u008b\u008f\u0081\u008c\u0093\u0083\u008c\u0088\u0092\u0081\u008f\u008c", objArr32);
                long jLongValue4 = ((Long) cls6.getDeclaredMethod((String) objArr32[0], new Class[0]).invoke(null, new Object[0])).longValue();
                Object objD13 = al.d(-1877556598);
                if (objD13 == null) {
                    char c6 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1537);
                    int maximumDrawingCacheSize = ViewConfiguration.getMaximumDrawingCacheSize();
                    int iRed = Color.red(0);
                    byte b25 = (byte) (-1);
                    byte b26 = (byte) (b25 + 1);
                    Object[] objArr33 = new Object[1];
                    aW(b25, b26, b26, objArr33);
                    objD13 = al.c(c6, (maximumDrawingCacheSize >> 24) + 708, 22 - iRed, 939112562, false, (String) objArr33[0], null);
                }
                ((Field) objD13).set(null, Long.valueOf(jLongValue4));
                Object objD14 = al.d(-1876633077);
                if (objD14 == null) {
                    char tapTimeout = (char) ((ViewConfiguration.getTapTimeout() >> 16) + 1537);
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    float maxVolume2 = AudioTrack.getMaxVolume();
                    byte b27 = (byte) (-1);
                    byte b28 = (byte) (b27 + 1);
                    Object[] objArr34 = new Object[1];
                    aW(b27, b28, (byte) (b28 + 1), objArr34);
                    objD14 = al.c(tapTimeout, 709 - (jUptimeMillis2 > 0L ? 1 : (jUptimeMillis2 == 0L ? 0 : -1)), (maxVolume2 > 0.0f ? 1 : (maxVolume2 == 0.0f ? 0 : -1)) + 21, 936091891, false, (String) objArr34[0], null);
                }
                ((Field) objD14).set(null, Long.valueOf(jLongValue4 >> 11));
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        }
        Object obj3 = objArr2[3];
        int i21 = ((int[]) obj3)[0];
        Object obj4 = objArr2[1];
        int i22 = ((int[]) obj4)[0];
        if (i22 != i21) {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr2 = (String[]) objArr2[2];
            if (strArr2 != null) {
                for (String str2 : strArr2) {
                    arrayList2.add(str2);
                }
            }
            throw new RuntimeException(String.valueOf(i22));
        }
        int i23 = ((int[]) objArr2[0])[0];
        Object[] objArr35 = {new int[1], new int[]{((int[]) obj4)[0]}, (String[]) objArr2[2], new int[]{((int[]) obj3)[0]}};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        int i24 = ~iMaxMemory;
        int i25 = i23 + (((~((-1022733559) | iMaxMemory)) | 483724484 | (~(573088562 | iMaxMemory))) * (-754)) + 1325732720 + (((~(iMaxMemory | (-483724485))) | (~(1056813046 | i24))) * (-754)) + (((-1022733559) | i24) * 754);
        int i26 = (i25 << 13) ^ i25;
        int i27 = i26 ^ (i26 >>> 17);
        ((int[]) objArr35[0])[0] = i27 ^ (i27 << 5);
    }

    @Override // com.facetec.sdk.bf, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        int i = aT + 71;
        aO = i % 128;
        super.attachBaseContext(context);
        if (i % 2 != 0) {
            throw null;
        }
    }

    @Override // com.facetec.sdk.bf, android.app.Activity
    public void onStart() {
        int i = aO + 77;
        aT = i % 128;
        super.onStart();
        if (i % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ WindowInsetsCompat a(View view, WindowInsetsCompat windowInsetsCompat) {
        return (WindowInsetsCompat) d(new Object[]{view, windowInsetsCompat}, oh.a.c(), 77875977, -77875959, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void aS() {
        d(new Object[]{this}, oh.a.c(), -1404012170, 1404012175, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void aT() {
        d(new Object[]{this}, oh.a.c(), 1349961954, -1349961938, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void aM() {
        d(new Object[]{this}, oh.a.c(), -1529537407, 1529537411, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void aF() {
        d(new Object[]{this}, oh.a.c(), -364187389, 364187406, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void aG() {
        d(new Object[]{this}, oh.a.c(), -2018492201, 2018492202, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void b(FaceTecIDScanNextStep faceTecIDScanNextStep) {
        d(new Object[]{this, faceTecIDScanNextStep}, oh.a.c(), -609146620, 609146639, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void aA() {
        d(new Object[]{this}, oh.a.c(), -1739588287, 1739588312, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void a(boolean z, boolean z2, FaceTecIDScanNextStep faceTecIDScanNextStep) {
        d(new Object[]{this, Boolean.valueOf(z), Boolean.valueOf(z2), faceTecIDScanNextStep}, oh.a.c(), 1083883504, -1083883481, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void aq() {
        d(new Object[]{this}, oh.a.c(), -573570674, 573570686, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void ao() {
        d(new Object[]{this}, oh.a.c(), 1437027208, -1437027199, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void aj() {
        d(new Object[]{this}, oh.a.c(), 1302709388, -1302709378, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public /* synthetic */ void c(String str, t.b bVar) {
        d(new Object[]{this, str, bVar}, oh.a.c(), -730735074, 730735089, oh.a.c(), oh.a.c(), oh.a.c());
    }

    private boolean ad() {
        return ((Boolean) d(new Object[]{this}, oh.a.c(), 1387399372, -1387399352, oh.a.c(), oh.a.c(), oh.a.c())).booleanValue();
    }

    private void ah() {
        d(new Object[]{this}, oh.a.c(), 1884737398, -1884737390, oh.a.c(), oh.a.c(), oh.a.c());
    }

    final void d(boolean z) {
        d(new Object[]{this, Boolean.valueOf(z)}, oh.a.c(), 817135433, -817135411, oh.a.c(), oh.a.c(), oh.a.c());
    }

    private void a(c cVar) {
        d(new Object[]{this, cVar}, oh.a.c(), -2120258639, 2120258652, oh.a.c(), oh.a.c(), oh.a.c());
    }

    final void c(int i) {
        d(new Object[]{this, Integer.valueOf(i)}, oh.a.c(), 565622430, -565622419, oh.a.c(), oh.a.c(), oh.a.c());
    }

    private void g(boolean z) {
        d(new Object[]{this, Boolean.valueOf(z)}, oh.a.c(), -612370324, 612370324, oh.a.c(), oh.a.c(), oh.a.c());
    }

    protected final boolean e(String str) {
        return ((Boolean) d(new Object[]{this, str}, oh.a.c(), -1638367869, 1638367872, oh.a.c(), oh.a.c(), oh.a.c())).booleanValue();
    }

    @Override // com.facetec.sdk.bf
    final void g() {
        d(new Object[]{this}, oh.a.c(), -1095307030, 1095307044, oh.a.c(), oh.a.c(), oh.a.c());
    }

    @Override // com.facetec.sdk.bf
    final void f() {
        d(new Object[]{this}, oh.a.c(), 1518533052, -1518533046, oh.a.c(), oh.a.c(), oh.a.c());
    }

    final void b(FaceTecIDScanStatus faceTecIDScanStatus) {
        d(new Object[]{this, faceTecIDScanStatus}, oh.a.c(), -400946628, 400946635, oh.a.c(), oh.a.c(), oh.a.c());
    }

    final void v() {
        d(new Object[]{this}, oh.a.c(), 1210154843, -1210154817, oh.a.c(), oh.a.c(), oh.a.c());
    }

    public void J() {
        d(new Object[]{this}, oh.a.c(), -782830998, 782831019, oh.a.c(), oh.a.c(), oh.a.c());
    }

    private void L() {
        d(new Object[]{this}, oh.a.c(), -1360056131, 1360056133, oh.a.c(), oh.a.c(), oh.a.c());
    }

    final boolean s() {
        return ((Boolean) d(new Object[]{this}, oh.a.c(), 57224317, -57224293, oh.a.c(), oh.a.c(), oh.a.c())).booleanValue();
    }
}
