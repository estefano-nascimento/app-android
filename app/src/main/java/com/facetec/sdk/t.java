package com.facetec.sdk;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.facetec.sdk.aw;
import com.facetec.sdk.bw;
import com.facetec.sdk.da;
import com.facetec.sdk.eb;
import com.facetec.sdk.g;
import com.facetec.sdk.mt;
import com.facetec.sdk.oh;
import com.google.android.gms.wallet.WalletConstants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.UUID;
import kotlin.text.Typography;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes4.dex */
final class t {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    static int a;
    static String b;
    static boolean c;
    static boolean d;
    static String e;
    private static de f;
    static int g;
    private static /* synthetic */ boolean h;
    private static long i;
    static boolean j;
    private static char[] k;
    private static char[] l;
    private static int m;
    private static long n;

    /* JADX INFO: renamed from: o */
    private static long f214o;
    private static int p;
    private static int s;
    private static int t;

    enum b {
        USER_CANCELLED,
        USER_FAILED,
        USER_WAS_SUCCESSFUL,
        PRE_SESSION_PHASE_1_TIMEOUT,
        PRE_SESSION_PHASE_2_TIMEOUT,
        SESSION_TIMEOUT,
        SESSION_CONTEXT_SWITCH,
        WAYPOINT_UPLOAD
    }

    private static String $$c(int i2, int i3, byte b2) {
        int i4 = 4 - (b2 * 3);
        int i5 = i3 * 2;
        byte[] bArr = $$a;
        int i6 = i2 + 102;
        byte[] bArr2 = new byte[i5 + 1];
        int i7 = -1;
        if (bArr == null) {
            i6 += -i4;
            i4++;
            i7 = -1;
        }
        while (true) {
            int i8 = i7 + 1;
            bArr2[i8] = (byte) i6;
            if (i8 == i5) {
                return new String(bArr2, 0);
            }
            int i9 = i4;
            i6 += -bArr[i4];
            i4 = i9 + 1;
            i7 = i8;
        }
    }

    public static /* synthetic */ Object e(int i2, int i3, int i4, int i5, int i6, Object[] objArr, int i7) throws Exception {
        int i8 = (~(i6 | i4)) | i2;
        int i9 = ~i6;
        int i10 = ~((~i2) | i9 | i4);
        int i11 = (~((~i4) | i9)) | (~(i4 | i2));
        int i12 = i6 + i2 + i5 + (1616745821 * i7) + (2077170981 * i3);
        int i13 = i12 * i12;
        int i14 = ((-1558553916) * i6) + 318941677 + ((-1558553002) * i2) + (i8 * (-457)) + (i10 * 457) + (i11 * 457) + ((-1558553459) * i5) + (397062201 * i7) + (609114465 * i3) + ((-138936320) * i13);
        int i15 = (i6 * (-162656556)) + 1587019776 + (i2 * 806482222) + (i8 * (-484569389)) + (i10 * 484569389) + (i11 * 484569389) + (i5 * 321912832) + (i7 * (-395313152)) + (i3 * 904921088) + (i13 * 345505792) + (i14 * i14 * 1630011392);
        if (i15 == 1) {
            String strA = ay.a(22, 22);
            StringBuilder sb = new StringBuilder();
            Object[] objArr2 = new Object[1];
            q(15 - Color.blue(0), (char) (KeyEvent.keyCodeFromString("") + 26206), 501 - ExpandableListView.getPackedPositionGroup(0L), objArr2);
            sb.append(((String) objArr2[0]).intern());
            sb.append(strA);
            String string = sb.toString();
            s = (m + 51) % 128;
            return string;
        }
        if (i15 == 2) {
            return b(objArr);
        }
        if (i15 == 3) {
            return c(objArr);
        }
        if (i15 != 4) {
            return i15 != 5 ? d(objArr) : e(objArr);
        }
        Context context = (Context) objArr[0];
        String str = (String) objArr[1];
        byte[] bArrC = d.c(context);
        StringBuilder sb2 = new StringBuilder();
        Object[] objArr3 = new Object[1];
        q(TextUtils.lastIndexOf("", '0') + 24, (char) (ViewConfiguration.getTouchSlop() >> 8), 516 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr3);
        sb2.append(((String) objArr3[0]).intern());
        sb2.append(str);
        byte[] bArrD = bn.d(bArrC, sb2.toString());
        s = (m + 87) % 128;
        return bArrD;
    }

    static void e() {
        l = new char[]{27760, 6201, 34024, 12477, 48444, 10556, 54775, 16826, 52845, 31334, 59101, 37557, 8049, 35636, 14307, 41897, 16785, 13765, 43268, 7494, 37023, 1238, 63498, 27752, 58251, 22477, 51971, 49001, 12931, 42692, 6658, 36421, 1441};
        f214o = 1209274949551462488L;
    }

    static void init$0() {
        $$a = new byte[]{37, 92, 86, -118};
        $$b = 48;
    }

    t() {
    }

    static /* synthetic */ void b(Context context, boolean z, o oVar) {
        int i2 = s + 31;
        m = i2 % 128;
        c(context, z, oVar);
        if (i2 % 2 != 0) {
            throw null;
        }
        s = (m + 51) % 128;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        Context context = (Context) objArr[0];
        o oVar = (o) objArr[1];
        m = (s + 9) % 128;
        a(context, oVar);
        int i2 = s + 79;
        m = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        t = 0;
        p = 1;
        m = 0;
        s = 1;
        e();
        d();
        Process.myPid();
        TextUtils.getOffsetAfter("", 0);
        AndroidCharacter.getMirror('0');
        int i2 = t + 95;
        int i3 = i2 % 128;
        p = i3;
        boolean z = i2 % 2 != 0;
        t = (i3 + 21) % 128;
        h = z;
        f = de.CAMERA_PERMISSION;
        i = 0L;
        b = "";
        e = as.t;
        d = false;
        a = 0;
        c = true;
        g = 0;
        j = true;
    }

    private static void q(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        $11 = ($10 + 7) % 128;
        while (hhVar.e < i2) {
            int i4 = $10 + 55;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = hhVar.e;
                try {
                    Object[] objArr2 = {Integer.valueOf(k[i3 >> i5])};
                    Object objD = al.d(-719238807);
                    if (objD == null) {
                        byte b2 = (byte) 3;
                        byte b3 = (byte) (b2 - 3);
                        objD = al.c((char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 45150), View.getDefaultSize(0, 0) + 2150, TextUtils.indexOf("", "", 0) + 24, 1926116241, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i5), Long.valueOf(n), Integer.valueOf(c2)};
                    Object objD2 = al.d(671690243);
                    if (objD2 == null) {
                        char cIndexOf = (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0));
                        long globalActionKeyTimeout = ViewConfiguration.getGlobalActionKeyTimeout();
                        int edgeSlop = ViewConfiguration.getEdgeSlop();
                        byte length = (byte) $$a.length;
                        byte b4 = (byte) (length - 4);
                        objD2 = al.c(cIndexOf, (globalActionKeyTimeout > 0L ? 1 : (globalActionKeyTimeout == 0L ? 0 : -1)) + 1833, 24 - (edgeSlop >> 16), -1880730373, false, $$c(length, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i5] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {hhVar, hhVar};
                    Object objD3 = al.d(898558648);
                    if (objD3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objD3 = al.c((char) TextUtils.getCapsMode("", 0, 0), 2341 - View.MeasureSpec.getMode(0), (ViewConfiguration.getJumpTapTimeout() >> 16) + 24, -1839099840, false, $$c(b5, b6, b6), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD3).invoke(null, objArr4);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                int i6 = hhVar.e;
                Object[] objArr5 = {Integer.valueOf(k[i3 + i6])};
                Object objD4 = al.d(-719238807);
                if (objD4 == null) {
                    byte b7 = (byte) 3;
                    byte b8 = (byte) (b7 - 3);
                    objD4 = al.c((char) (TextUtils.getTrimmedLength("") + 45150), TextUtils.indexOf((CharSequence) "", '0', 0) + 2151, 25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 1926116241, false, $$c(b7, b8, b8), new Class[]{Integer.TYPE});
                }
                Object[] objArr6 = {Long.valueOf(((Long) ((Method) objD4).invoke(null, objArr5)).longValue()), Long.valueOf(i6), Long.valueOf(n), Integer.valueOf(c2)};
                Object objD5 = al.d(671690243);
                if (objD5 == null) {
                    char c3 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                    byte length2 = (byte) $$a.length;
                    byte b9 = (byte) (length2 - 4);
                    objD5 = al.c(c3, (keyRepeatTimeout >> 16) + 1834, 24 - iMakeMeasureSpec, -1880730373, false, $$c(length2, b9, b9), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objD5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {hhVar, hhVar};
                Object objD6 = al.d(898558648);
                if (objD6 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objD6 = al.c((char) ((Process.getThreadPriority(0) + 20) >> 6), 2340 - ((byte) KeyEvent.getModifierMetaStateMask()), Process.getGidForName("") + 25, -1839099840, false, $$c(b10, b11, b11), new Class[]{Object.class, Object.class});
                }
                ((Method) objD6).invoke(null, objArr7);
            }
        }
        char[] cArr = new char[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr8 = {hhVar, hhVar};
            Object objD7 = al.d(898558648);
            if (objD7 == null) {
                byte b12 = (byte) 0;
                byte b13 = b12;
                objD7 = al.c((char) Gravity.getAbsoluteGravity(0, 0), 2340 - TextUtils.lastIndexOf("", '0', 0, 0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 23, -1839099840, false, $$c(b12, b13, b13), new Class[]{Object.class, Object.class});
            }
            ((Method) objD7).invoke(null, objArr8);
        }
        objArr[0] = new String(cArr);
    }

    private static void r(char c2, int i2, int i3, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i3];
        hhVar.e = 0;
        while (hhVar.e < i3) {
            int i4 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(l[i2 + i4])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b2 = (byte) 3;
                    byte b3 = (byte) (b2 - 3);
                    objD = al.c((char) (45151 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), ((Process.getThreadPriority(0) + 20) >> 6) + 2150, 24 - ExpandableListView.getPackedPositionGroup(0L), 1926116241, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(f214o), Integer.valueOf(c2)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    char c3 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                    int iBlue = Color.blue(0);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0);
                    byte length = (byte) $$a.length;
                    byte b4 = (byte) (length - 4);
                    objD2 = al.c(c3, 1834 - iBlue, 23 - iIndexOf, -1880730373, false, $$c(length, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    byte b5 = (byte) 0;
                    byte b6 = b5;
                    objD3 = al.c((char) View.resolveSizeAndState(0, 0, 0), (KeyEvent.getMaxKeyCode() >> 16) + 2341, 24 - (ViewConfiguration.getTouchSlop() >> 8), -1839099840, false, $$c(b5, b6, b6), new Class[]{Object.class, Object.class});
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
        char[] cArr = new char[i3];
        hhVar.e = 0;
        while (hhVar.e < i3) {
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr5 = {hhVar, hhVar};
            Object objD4 = al.d(898558648);
            if (objD4 == null) {
                byte b7 = (byte) 0;
                byte b8 = b7;
                objD4 = al.c((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), View.combineMeasuredStates(0, 0) + 2341, 24 - ExpandableListView.getPackedPositionType(0L), -1839099840, false, $$c(b7, b8, b8), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    private static String a(com.facetec.sdk.c cVar) throws Throwable {
        int i2 = m + 109;
        s = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = AnonymousClass2.a[cVar.ordinal()];
            if (i3 == 1) {
                Object[] objArr = new Object[1];
                q(21 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) Color.blue(0), KeyEvent.normalizeMetaState(0), objArr);
                return ((String) objArr[0]).intern();
            }
            if (i3 == 2) {
                Object[] objArr2 = new Object[1];
                q(TextUtils.indexOf("", "") + 19, (char) (6888 - MotionEvent.axisFromString("")), 21 - (ViewConfiguration.getKeyRepeatDelay() >> 16), objArr2);
                return ((String) objArr2[0]).intern();
            }
            if (i3 == 3) {
                Object[] objArr3 = new Object[1];
                q(16 - View.resolveSize(0, 0), (char) (Process.myPid() >> 22), 40 - (ViewConfiguration.getScrollDefaultDelay() >> 16), objArr3);
                return ((String) objArr3[0]).intern();
            }
            if (i3 == 4) {
                Object[] objArr4 = new Object[1];
                q(KeyEvent.keyCodeFromString("") + 14, (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16), 56 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr4);
                return ((String) objArr4[0]).intern();
            }
            if (i3 == 5) {
                Object[] objArr5 = new Object[1];
                q(13 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (char) Color.argb(0, 0, 0, 0), 70 - TextUtils.indexOf("", ""), objArr5);
                String strIntern = ((String) objArr5[0]).intern();
                s = (m + 39) % 128;
                return strIntern;
            }
            String strB = b(cVar);
            s = (m + 75) % 128;
            return strB;
        }
        int i4 = AnonymousClass2.a[cVar.ordinal()];
        throw null;
    }

    static void c(Context context, eb.c cVar) throws Throwable {
        m = (s + 57) % 128;
        if (bj.c()) {
            ep epVar = new ep();
            Object[] objArr = new Object[1];
            q(Color.red(0) + 14, (char) (8110 - KeyEvent.getDeadChar(0, 0)), KeyEvent.keyCodeFromString("") + 82, objArr);
            epVar.a(((String) objArr[0]).intern(), cVar.p);
            Object[] objArr2 = new Object[1];
            q((ViewConfiguration.getJumpTapTimeout() >> 16) + 11, (char) ((PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 55022), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 96, objArr2);
            epVar.a(((String) objArr2[0]).intern(), FaceTecSDK.a.vocalGuidanceCustomization.mode.toString());
            a(context, com.facetec.sdk.c.VOCAL_GUIDANCE_STARTED, epVar);
            m = (s + 67) % 128;
        }
    }

    static void a(Context context, eh ehVar, String str) throws Throwable {
        com.facetec.sdk.c cVar;
        int i2 = m + 65;
        s = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 47 / 0;
            if (!bj.c()) {
                return;
            }
        } else if (!bj.c()) {
            return;
        }
        if (ehVar == eh.ConnectionError) {
            int i4 = m + 27;
            s = i4 % 128;
            if (i4 % 2 == 0) {
                cVar = com.facetec.sdk.c.NFC_USER_MOVED_DEVICE;
                int i5 = 33 / 0;
            } else {
                cVar = com.facetec.sdk.c.NFC_USER_MOVED_DEVICE;
            }
        } else {
            cVar = com.facetec.sdk.c.NFC_ERROR;
        }
        ep epVar = new ep();
        epVar.a(a(cVar), d(ehVar));
        Object[] objArr = new Object[1];
        q(ExpandableListView.getPackedPositionType(0L) + 5, (char) (29333 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), 107 - (KeyEvent.getMaxKeyCode() >> 16), objArr);
        epVar.a(((String) objArr[0]).intern(), str);
        a(context, cVar, epVar);
    }

    private static String d(eh ehVar) throws Throwable {
        int i2 = m + 17;
        s = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = AnonymousClass2.d[ehVar.ordinal()];
            obj.hashCode();
            throw null;
        }
        switch (AnonymousClass2.d[ehVar.ordinal()]) {
            case 1:
                Object[] objArr = new Object[1];
                q((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 6, (char) (57406 - ExpandableListView.getPackedPositionChild(0L)), 111 - ImageFormat.getBitsPerPixel(0), objArr);
                return ((String) objArr[0]).intern();
            case 2:
                Object[] objArr2 = new Object[1];
                q(TextUtils.getOffsetAfter("", 0) + 13, (char) TextUtils.getOffsetBefore("", 0), 119 - KeyEvent.normalizeMetaState(0), objArr2);
                String strIntern = ((String) objArr2[0]).intern();
                s = (m + 79) % 128;
                return strIntern;
            case 3:
                Object[] objArr3 = new Object[1];
                q(ExpandableListView.getPackedPositionType(0L) + 13, (char) (63548 - (ViewConfiguration.getLongPressTimeout() >> 16)), 132 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr3);
                return ((String) objArr3[0]).intern();
            case 4:
                Object[] objArr4 = new Object[1];
                q(ImageFormat.getBitsPerPixel(0) + 16, (char) (18777 - ((byte) KeyEvent.getModifierMetaStateMask())), 145 - Color.green(0), objArr4);
                return ((String) objArr4[0]).intern();
            case 5:
                Object[] objArr5 = new Object[1];
                q(12 - Color.green(0), (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), View.MeasureSpec.getMode(0) + 160, objArr5);
                String strIntern2 = ((String) objArr5[0]).intern();
                int i4 = s + 61;
                m = i4 % 128;
                if (i4 % 2 == 0) {
                    return strIntern2;
                }
                throw null;
            case 6:
                Object[] objArr6 = new Object[1];
                q(16 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) (7615 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 172 - (ViewConfiguration.getLongPressTimeout() >> 16), objArr6);
                return ((String) objArr6[0]).intern();
            default:
                String strValueOf = String.valueOf(ehVar);
                m = (s + 1) % 128;
                return strValueOf;
        }
    }

    static void b(Context context, ao aoVar, boolean z, bw.c cVar, String str) {
        String strIntern;
        byte[][] bArrR;
        boolean zBooleanValue;
        if (context == null || !a()) {
            return;
        }
        s = (m + 11) % 128;
        if (aoVar == null) {
            return;
        }
        int i2 = aoVar.c;
        int i3 = aoVar.b;
        ep epVar = new ep();
        if (z) {
            m = (s + 35) % 128;
            try {
                zBooleanValue = ai.a(context).booleanValue();
            } catch (ak e2) {
                e2.printStackTrace();
                com.facetec.sdk.c cVar2 = com.facetec.sdk.c.CAMERA_ERROR;
                StringBuilder sb = new StringBuilder();
                Object[] objArr = new Object[1];
                q((ViewConfiguration.getTouchSlop() >> 8) + 38, (char) (57232 - MotionEvent.axisFromString("")), 187 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr);
                sb.append(((String) objArr[0]).intern());
                sb.append(e2);
                c(context, cVar2, sb.toString(), e2);
                zBooleanValue = true;
            }
            Object[] objArr2 = new Object[1];
            q(5 - TextUtils.getTrimmedLength(""), (char) Color.blue(0), AndroidCharacter.getMirror('0') + Typography.plusMinus, objArr2);
            strIntern = ((String) objArr2[0]).intern();
            bArrR = cq.X(zBooleanValue, i2, i3);
        } else {
            Object[] objArr3 = new Object[1];
            q((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 11, (char) (34091 - ExpandableListView.getPackedPositionType(0L)), 230 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), objArr3);
            strIntern = ((String) objArr3[0]).intern();
            if (cVar == bw.c.FRONT) {
                bArrR = cq.t();
                m = (s + 119) % 128;
            } else {
                bArrR = cq.r();
            }
        }
        if (bArrR.length == 0) {
            return;
        }
        j = false;
        if (!h) {
            int i4 = m + 43;
            s = i4 % 128;
            if (i4 % 2 != 0 ? bArrR[0].length != ((i2 * i3) << 2) : bArrR[0].length != ((i2 >> i3) >>> 2)) {
                throw new AssertionError();
            }
        }
        Object[] objArr4 = new Object[1];
        q(1 - MotionEvent.axisFromString(""), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), View.MeasureSpec.getSize(0) + 241, objArr4);
        String strIntern2 = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        q((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1, (char) (17808 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), (-16776973) - Color.rgb(0, 0, 0), objArr5);
        epVar.a(strIntern2, ((String) objArr5[0]).intern());
        Object[] objArr6 = new Object[1];
        q((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 9, (char) (118 - TextUtils.lastIndexOf("", '0', 0)), 245 - Color.argb(0, 0, 0, 0), objArr6);
        epVar.a(((String) objArr6[0]).intern(), strIntern);
        Object[] objArr7 = new Object[1];
        q((ViewConfiguration.getTouchSlop() >> 8) + 14, (char) (ImageFormat.getBitsPerPixel(0) + 50205), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 254, objArr7);
        epVar.a(((String) objArr7[0]).intern(), bj.d(context, false));
        Object[] objArr8 = new Object[1];
        q(11 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) ExpandableListView.getPackedPositionGroup(0L), Color.red(0) + 268, objArr8);
        epVar.a(((String) objArr8[0]).intern(), str);
        ep epVar2 = new ep();
        Object[] objArr9 = new Object[1];
        q((ViewConfiguration.getEdgeSlop() >> 16) + 1, (char) KeyEvent.normalizeMetaState(0), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 280, objArr9);
        epVar2.d(((String) objArr9[0]).intern(), Integer.valueOf(i2));
        Object[] objArr10 = new Object[1];
        q(ExpandableListView.getPackedPositionType(0L) + 1, (char) (ViewConfiguration.getEdgeSlop() >> 16), 281 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr10);
        epVar2.d(((String) objArr10[0]).intern(), Integer.valueOf(i3));
        Object[] objArr11 = new Object[1];
        q(1 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (56322 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 281 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr11);
        epVar.b(((String) objArr11[0]).intern(), epVar2);
        mt.d dVar = new mt.d();
        mr mrVar = mt.d;
        if (mrVar == null) {
            throw new NullPointerException("type == null");
        }
        if (!mrVar.e.equals("multipart")) {
            throw new IllegalArgumentException("multipart != ".concat(String.valueOf(mrVar)));
        }
        dVar.b = mrVar;
        String strB = new el().d().c().b(epVar);
        Object[] objArr12 = new Object[1];
        q(11 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), 284 - TextUtils.getOffsetBefore("", 0), objArr12);
        dVar.d(mt.c.d(((String) objArr12[0]).intern(), null, my.c(null, strB)));
        for (int i5 = 1; i5 <= bArrR.length; i5++) {
            byte[] bArr = bArrR[i5 - 1];
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCreateBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(bArr));
            bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(i5);
            Object[] objArr13 = new Object[1];
            q(4 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (char) (Color.blue(0) + 41323), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 295, objArr13);
            sb2.append(((String) objArr13[0]).intern());
            String string = sb2.toString();
            Object[] objArr14 = new Object[1];
            q(9 - ExpandableListView.getPackedPositionType(0L), (char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), 298 - ((Process.getThreadPriority(0) + 20) >> 6), objArr14);
            dVar.d(mt.c.d(strIntern, string, my.b(mr.d(((String) objArr14[0]).intern()), byteArray)));
        }
        ms msVar = (ms) aw.b(new Object[]{context}, aw.a.b(), aw.a.b(), -1657118186, 1657118187, aw.a.b(), aw.a.b());
        TextUtils.lastIndexOf("", '0', 0, 0);
        MotionEvent.axisFromString("");
        ViewConfiguration.getScrollBarFadeDuration();
        Arrays.fill(bArrR, (Object) null);
        try {
            if (dVar.c.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            mt mtVar = new mt(dVar.a, dVar.b, dVar.c);
            Object[] objArr15 = new Object[1];
            q(View.resolveSize(0, 0) + 52, (char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 17551), TextUtils.getOffsetAfter("", 0) + StatusLine.HTTP_TEMP_REDIRECT, objArr15);
            msVar.d(g.a(context, ((String) objArr15[0]).intern(), Boolean.TRUE).a(mtVar).c()).a(new mg() { // from class: com.facetec.sdk.t.4
                @Override // com.facetec.sdk.mg
                public final void c(IOException iOException) {
                }

                AnonymousClass4() {
                }

                @Override // com.facetec.sdk.mg
                public final void d(mw mwVar) throws IOException {
                    t.j = true;
                    mwVar.a();
                }
            });
        } catch (g.a e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.t$4 */
    final class AnonymousClass4 implements mg {
        @Override // com.facetec.sdk.mg
        public final void c(IOException iOException) {
        }

        AnonymousClass4() {
        }

        @Override // com.facetec.sdk.mg
        public final void d(mw mwVar) throws IOException {
            t.j = true;
            mwVar.a();
        }
    }

    static void a(Context context, b bVar) throws Throwable {
        int i2 = m + 69;
        s = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            if (bj.c() && bVar != b.USER_WAS_SUCCESSFUL) {
                s = (m + 115) % 128;
                try {
                    Object[] objArr = new Object[1];
                    r((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), (ViewConfiguration.getTouchSlop() >> 8) + 16, objArr);
                    Class<?> cls = Class.forName((String) objArr[0]);
                    r((char) ((ViewConfiguration.getTouchSlop() >> 8) + 11752), 17 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 17 - View.MeasureSpec.getSize(0), new Object[1]);
                    c(context, com.facetec.sdk.c.EXIT_SCREEN_TYPE, (String) e(-663325080, el.e(), el.e(), el.e(), 663325085, new Object[]{f}, el.e()), (Throwable) null);
                    c(context, com.facetec.sdk.c.EXIT_SCREEN_ELAPSED_TIME, String.valueOf((((Long) cls.getMethod((String) r7[0], null).invoke(null, null)).longValue() - i) / 1000.0d), (Throwable) null);
                    return;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            return;
        }
        bj.c();
        obj.hashCode();
        throw null;
    }

    static void a(Context context, Throwable th, com.facetec.sdk.c cVar, String str, boolean z, int i2) {
        com.facetec.sdk.c cVar2;
        StringBuilder sb;
        Object obj;
        if (th != null) {
            n.b(th);
        }
        if (bj.c()) {
            if (z) {
                s = (m + 73) % 128;
                cVar2 = com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_FACESCAN;
            } else {
                cVar2 = com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_IDSCAN;
                s = (m + 27) % 128;
            }
            if (cVar != cVar2) {
                c(context, cVar, str, th);
            }
            String string = "";
            try {
                if (z) {
                    sb = new StringBuilder();
                    Object[] objArr = new Object[1];
                    q('E' - AndroidCharacter.getMirror('0'), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 359 - Color.red(0), objArr);
                    sb.append(((String) objArr[0]).intern());
                    obj = FaceTecSessionStatus.values()[i2];
                } else {
                    sb = new StringBuilder();
                    Object[] objArr2 = new Object[1];
                    q(Process.getGidForName("") + 21, (char) (ExpandableListView.getPackedPositionType(0L) + 12745), Color.alpha(0) + 380, objArr2);
                    sb.append(((String) objArr2[0]).intern());
                    obj = FaceTecIDScanStatus.values()[i2];
                }
                sb.append(obj.toString());
                string = sb.toString();
            } catch (Exception unused) {
                if (!h) {
                    throw new AssertionError();
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            Object[] objArr3 = new Object[1];
            q((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2, (char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), (ViewConfiguration.getPressedStateDuration() >> 16) + 400, objArr3);
            sb2.append(((String) objArr3[0]).intern());
            sb2.append(ai.g());
            Object[] objArr4 = new Object[1];
            q(3 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 400 - View.MeasureSpec.getSize(0), objArr4);
            sb2.append(((String) objArr4[0]).intern());
            sb2.append(string);
            c(context, cVar2, sb2.toString(), th);
            return;
        }
        int i3 = m + 111;
        s = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    static void b(Context context, String str, int i2) throws Throwable {
        int i3 = m + 121;
        s = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            if (!bj.c()) {
                int i4 = m + 57;
                s = i4 % 128;
                if (i4 % 2 != 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            ep epVar = new ep();
            Object[] objArr = new Object[1];
            q((ViewConfiguration.getJumpTapTimeout() >> 16) + 1, (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + WalletConstants.ERROR_CODE_INVALID_PARAMETERS, objArr);
            epVar.a(((String) objArr[0]).intern(), str);
            Object[] objArr2 = new Object[1];
            q('=' - AndroidCharacter.getMirror('0'), (char) (15716 - Color.red(0)), (ViewConfiguration.getPressedStateDuration() >> 16) + WalletConstants.ERROR_CODE_INVALID_PARAMETERS, objArr2);
            epVar.d(((String) objArr2[0]).intern(), 300);
            Object[] objArr3 = new Object[1];
            q((Process.myTid() >> 22) + 13, (char) (ViewConfiguration.getTouchSlop() >> 8), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 416, objArr3);
            epVar.d(((String) objArr3[0]).intern(), Integer.valueOf(i2));
            a(context, com.facetec.sdk.c.DIAGNOSTIC_WAIT_TIME, epVar);
            return;
        }
        bj.c();
        obj.hashCode();
        throw null;
    }

    static void a(Context context, com.facetec.sdk.c cVar, da.c cVar2) {
        s = (m + 17) % 128;
        if (bj.c()) {
            c(context, cVar, String.valueOf(cVar2), (Throwable) null);
            int i2 = m + 83;
            s = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 7 / 0;
            }
        }
    }

    static void c(Context context, com.facetec.sdk.c cVar, String str, Throwable th) {
        Object obj;
        if (context == null || !bj.c()) {
            return;
        }
        ep epVar = new ep();
        if (context instanceof Activity) {
            Object[] objArr = new Object[1];
            q((ViewConfiguration.getLongPressTimeout() >> 16) + 19, (char) (ViewConfiguration.getTapTimeout() >> 16), KeyEvent.keyCodeFromString("") + 430, objArr);
            epVar.a(((String) objArr[0]).intern(), e((Activity) context));
        }
        if (str != null) {
            int i2 = s + 13;
            m = i2 % 128;
            if (i2 % 2 != 0) {
                Object[] objArr2 = new Object[1];
                q(Color.red(1) + 62, (char) ((TypedValue.complexToFraction(1, 2.0f, 1.0f) > 2.0f ? 1 : (TypedValue.complexToFraction(1, 2.0f, 1.0f) == 2.0f ? 0 : -1)) + 29132), 15006 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr2);
                obj = objArr2[0];
            } else {
                Object[] objArr3 = new Object[1];
                q(Color.red(0) + 15, (char) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 18562), 450 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr3);
                obj = objArr3[0];
            }
            epVar.a(((String) obj).intern(), str);
        }
        if (th != null) {
            String strE = C0361r.e(th);
            Object[] objArr4 = new Object[1];
            q(Color.blue(0) + 11, (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 464, objArr4);
            epVar.a(((String) objArr4[0]).intern(), strE);
        }
        if (cVar == com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_FACESCAN || cVar == com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_IDSCAN) {
            Object[] objArr5 = new Object[1];
            q((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 13, (char) View.MeasureSpec.getMode(0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 475, objArr5);
            epVar.a(((String) objArr5[0]).intern(), a(context));
        }
        a(context, cVar, epVar);
        int i3 = m + 33;
        s = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 80 / 0;
        }
    }

    public static /* synthetic */ void e(com.facetec.sdk.c cVar, es esVar, Context context) throws Throwable {
        ep epVar = new ep();
        Object[] objArr = new Object[1];
        q(View.MeasureSpec.getSize(0) + 2, (char) View.resolveSize(0, 0), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + PsExtractor.VIDEO_STREAM_MASK, objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        q(2 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (AndroidCharacter.getMirror('0') + 54574), 2570 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr2);
        epVar.a(strIntern, ((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        q(9 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 27257), TextUtils.lastIndexOf("", '0', 0) + 2573, objArr3);
        epVar.a(((String) objArr3[0]).intern(), b);
        Object[] objArr4 = new Object[1];
        q(TextUtils.indexOf((CharSequence) "", '0') + 8, (char) (44252 - TextUtils.indexOf("", "")), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 2581, objArr4);
        epVar.a(((String) objArr4[0]).intern(), UUID.randomUUID().toString());
        Object[] objArr5 = new Object[1];
        q(TextUtils.getOffsetBefore("", 0) + 19, (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 35727), TextUtils.getCapsMode("", 0, 0) + 2588, objArr5);
        epVar.a(((String) objArr5[0]).intern(), cn.e);
        Object[] objArr6 = new Object[1];
        q((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 10023), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 2606, objArr6);
        epVar.a(((String) objArr6[0]).intern(), b(cVar));
        Object[] objArr7 = new Object[1];
        q(9 - Color.alpha(0), (char) KeyEvent.keyCodeFromString(""), Color.blue(0) + 2608, objArr7);
        String strIntern2 = ((String) objArr7[0]).intern();
        s = (m + 37) % 128;
        try {
            Object[] objArr8 = new Object[1];
            r((char) TextUtils.indexOf("", "", 0, 0), (-1) - TextUtils.lastIndexOf("", '0'), (ViewConfiguration.getLongPressTimeout() >> 16) + 16, objArr8);
            Class<?> cls = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            r((char) (TextUtils.getOffsetAfter("", 0) + 11752), (Process.myTid() >> 22) + 16, ImageFormat.getBitsPerPixel(0) + 18, objArr9);
            epVar.d(strIntern2, Integer.valueOf((int) (((Long) cls.getMethod((String) objArr9[0], null).invoke(null, null)).longValue() / 1000)));
            Object[] objArr10 = new Object[1];
            q(8 - TextUtils.indexOf((CharSequence) "", '0', 0), (char) (10021 - Color.red(0)), Process.getGidForName("") + 2618, objArr10);
            String strIntern3 = ((String) objArr10[0]).intern();
            Object[] objArr11 = new Object[1];
            r((char) (KeyEvent.getMaxKeyCode() >> 16), ImageFormat.getBitsPerPixel(0) + 1, 16 - (ViewConfiguration.getEdgeSlop() >> 16), objArr11);
            Class<?> cls2 = Class.forName((String) objArr11[0]);
            Object[] objArr12 = new Object[1];
            r((char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 11752), 16 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), 16 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr12);
            epVar.d(strIntern3, Long.valueOf(((Long) cls2.getMethod((String) objArr12[0], null).invoke(null, null)).longValue()));
            if (esVar != null) {
                m = (s + 15) % 128;
                Object[] objArr13 = new Object[1];
                q(MotionEvent.axisFromString("") + 5, (char) (17606 - Gravity.getAbsoluteGravity(0, 0)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 2626, objArr13);
                epVar.b(((String) objArr13[0]).intern(), esVar);
            }
            ms msVar = (ms) aw.b(new Object[]{context}, aw.a.b(), aw.a.b(), -1657118186, 1657118187, aw.a.b(), aw.a.b());
            Object[] objArr14 = new Object[1];
            q(46 - View.resolveSize(0, 0), (char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 2630 - ExpandableListView.getPackedPositionType(0L), objArr14);
            try {
                msVar.d(g.d(context, ((String) objArr14[0]).intern(), epVar, Boolean.FALSE)).a(new mg() { // from class: com.facetec.sdk.t.1
                    @Override // com.facetec.sdk.mg
                    public final void c(IOException iOException) {
                    }

                    AnonymousClass1() {
                    }

                    @Override // com.facetec.sdk.mg
                    public final void d(mw mwVar) throws IOException {
                        mwVar.a();
                    }
                });
            } catch (g.a e2) {
                e2.printStackTrace();
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.t$1 */
    final class AnonymousClass1 implements mg {
        @Override // com.facetec.sdk.mg
        public final void c(IOException iOException) {
        }

        AnonymousClass1() {
        }

        @Override // com.facetec.sdk.mg
        public final void d(mw mwVar) throws IOException {
            mwVar.a();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(final android.content.Context r2, final com.facetec.sdk.c r3, final com.facetec.sdk.es r4) {
        /*
            int r0 = com.facetec.sdk.t.s
            int r0 = r0 + 43
            int r1 = r0 % 128
            com.facetec.sdk.t.m = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L12
            r0 = 3
            int r0 = r0 / 0
            if (r2 == 0) goto L24
            goto L14
        L12:
            if (r2 == 0) goto L24
        L14:
            boolean r0 = com.facetec.sdk.bj.c()
            if (r0 != 0) goto L1b
            goto L24
        L1b:
            com.facetec.sdk.t$$ExternalSyntheticLambda3 r0 = new com.facetec.sdk.t$$ExternalSyntheticLambda3
            r0.<init>()
            com.facetec.sdk.dk.e(r0)
            return
        L24:
            int r2 = com.facetec.sdk.t.m
            int r2 = r2 + 53
            int r2 = r2 % 128
            com.facetec.sdk.t.s = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.t.a(android.content.Context, com.facetec.sdk.c, com.facetec.sdk.es):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0064, code lost:
    
        if (r20 == com.facetec.sdk.p.FACE_SCAN) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0069, code lost:
    
        if (r20 == com.facetec.sdk.p.FACE_SCAN) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x006b, code lost:
    
        r0 = com.facetec.sdk.t.s + 79;
        com.facetec.sdk.t.m = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0074, code lost:
    
        if ((r0 % 2) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0076, code lost:
    
        r0 = 43 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0079, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void d(android.content.Context r17, java.util.ArrayList<java.lang.String> r18, java.lang.String r19, com.facetec.sdk.p r20, java.lang.String r21, java.lang.String r22, boolean r23) throws java.lang.Throwable {
        /*
            r2 = r20
            boolean r0 = a()
            if (r0 != 0) goto L11
            int r0 = com.facetec.sdk.t.m
            int r0 = r0 + 111
            int r0 = r0 % 128
            com.facetec.sdk.t.s = r0
            return
        L11:
            long r0 = android.os.SystemClock.currentThreadTimeMillis()
            int r3 = android.view.ViewConfiguration.getWindowTouchSlop()
            int r3 = r3 >> 8
            char r3 = (char) r3
            r4 = 48
            java.lang.String r5 = ""
            int r4 = android.text.TextUtils.lastIndexOf(r5, r4)
            r6 = 1
            java.lang.Object[] r7 = new java.lang.Object[r6]
            r8 = -1
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            int r0 = 15 - r0
            int r1 = 486 - r4
            q(r0, r3, r1, r7)
            r9 = 0
            r0 = r7[r9]
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r0 = r0.intern()
            r1 = 2
            com.facetec.sdk.cq.H(r0, r1)
            int r0 = com.facetec.sdk.d.d()
            java.lang.String r3 = com.facetec.sdk.cq.v(r0)
            boolean r0 = r3.equals(r5)
            r4 = r19
            if (r0 == 0) goto L7a
            boolean r0 = r4.equals(r5)
            if (r0 == 0) goto L7a
            int r0 = com.facetec.sdk.t.m
            int r0 = r0 + 7
            int r5 = r0 % 128
            com.facetec.sdk.t.s = r5
            int r0 = r0 % r1
            if (r0 != 0) goto L67
            com.facetec.sdk.p r0 = com.facetec.sdk.p.FACE_SCAN
            r5 = 7
            int r5 = r5 / r9
            if (r2 != r0) goto L7a
            goto L6b
        L67:
            com.facetec.sdk.p r0 = com.facetec.sdk.p.FACE_SCAN
            if (r2 != r0) goto L7a
        L6b:
            int r0 = com.facetec.sdk.t.s
            int r0 = r0 + 79
            int r2 = r0 % 128
            com.facetec.sdk.t.m = r2
            int r0 = r0 % r1
            if (r0 == 0) goto L79
            r0 = 43
            int r0 = r0 / r9
        L79:
            return
        L7a:
            com.facetec.sdk.p r0 = com.facetec.sdk.p.ID_SCAN_ONLY
            if (r2 != r0) goto L81
            r7 = r22
            goto L83
        L81:
            r7 = r21
        L83:
            com.facetec.sdk.t.c = r9
            java.lang.Object[] r15 = new java.lang.Object[r6]
            r15[r9] = r18
            int r12 = com.facetec.sdk.el.e()
            int r13 = com.facetec.sdk.el.e()
            int r16 = com.facetec.sdk.el.e()
            r10 = 2064534533(0x7b0e4c05, float:7.38848E35)
            int r11 = com.facetec.sdk.el.e()
            r14 = -2064534531(0xffffffff84f1b3fd, float:-5.682412E-36)
            java.lang.Object r0 = e(r10, r11, r12, r13, r14, r15, r16)
            r5 = r0
            java.util.ArrayList r5 = (java.util.ArrayList) r5
            com.facetec.sdk.o r10 = new com.facetec.sdk.o
            java.lang.String r6 = com.facetec.sdk.cn.e
            r0 = r10
            r1 = r3
            r2 = r20
            r3 = r5
            r4 = r19
            r5 = r6
            r6 = r7
            r7 = r22
            r8 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            android.content.Context r0 = r17.getApplicationContext()
            c(r0, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.t.d(android.content.Context, java.util.ArrayList, java.lang.String, com.facetec.sdk.p, java.lang.String, java.lang.String, boolean):void");
    }

    public static /* synthetic */ void b(Context context) {
        int i2 = s;
        m = (i2 + 57) % 128;
        if (!h) {
            m = (i2 + 101) % 128;
            if (context == null) {
                throw new AssertionError();
            }
        }
        Context applicationContext = context.getApplicationContext();
        o oVarC = c(applicationContext);
        if (oVarC != null) {
            c(applicationContext, true, oVarC);
        }
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        final Context context = (Context) objArr[0];
        int i2 = s + 11;
        m = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            bj.c();
            obj.hashCode();
            throw null;
        }
        if (!bj.c()) {
            m = (s + 53) % 128;
            return null;
        }
        dk.b(new Runnable() { // from class: com.facetec.sdk.t$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                t.b(context);
            }
        });
        s = (m + 17) % 128;
        return null;
    }

    public static /* synthetic */ void c(Context context, Context context2, o oVar, boolean z) throws Throwable {
        aw.c(context).c(context2, oVar, z, new c(context, oVar));
        int i2 = s + 43;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void c(final Context context, final boolean z, final o oVar) {
        s = (m + 111) % 128;
        if (bj.c()) {
            final Context applicationContext = context.getApplicationContext();
            c(new Runnable() { // from class: com.facetec.sdk.t$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    t.c(applicationContext, context, oVar, z);
                }
            });
            s = (m + 79) % 128;
        }
    }

    public static /* synthetic */ void b(Context context, o oVar) {
        int i2 = (m + 25) % 128;
        s = i2;
        if (!h) {
            m = (i2 + 29) % 128;
            if (context == null) {
                throw new AssertionError();
            }
        }
        String str = (String) e(-388936151, el.e(), el.e(), el.e(), 388936152, new Object[0], el.e());
        File file = new File(context.getCacheDir(), str);
        try {
            bm.b(file, (byte[]) e(-1919888229, el.e(), el.e(), el.e(), 1919888233, new Object[]{context, str}, el.e()), new el().d().c().c(oVar).getBytes(StandardCharsets.UTF_8));
            int i3 = m + 77;
            s = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 27 / 0;
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private static void a(final Context context, final o oVar) {
        int i2 = m + 13;
        s = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            bj.c();
            obj.hashCode();
            throw null;
        }
        if (bj.c()) {
            dk.b(new Runnable() { // from class: com.facetec.sdk.t$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    t.b(context, oVar);
                }
            });
            int i3 = m + 11;
            s = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.facetec.sdk.o c(android.content.Context r17) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.t.c(android.content.Context):com.facetec.sdk.o");
    }

    /* JADX INFO: renamed from: com.facetec.sdk.t$3 */
    final class AnonymousClass3 extends Thread {
        private /* synthetic */ Runnable c;

        AnonymousClass3(Runnable runnable) {
            runnable = runnable;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            setPriority(1);
            Process.setThreadPriority(19);
            runnable.run();
        }
    }

    private static void c(Runnable runnable) {
        AnonymousClass3 anonymousClass3 = new Thread() { // from class: com.facetec.sdk.t.3
            private /* synthetic */ Runnable c;

            AnonymousClass3(Runnable runnable2) {
                runnable = runnable2;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                setPriority(1);
                Process.setThreadPriority(19);
                runnable.run();
            }
        };
        anonymousClass3.setPriority(1);
        anonymousClass3.start();
        m = (s + 41) % 128;
    }

    static boolean a() {
        m = (s + 109) % 128;
        boolean zA = d.a();
        s = (m + 111) % 128;
        return zA;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        ArrayList arrayList = (ArrayList) objArr[0];
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        int i2 = m + 49;
        while (true) {
            s = i2 % 128;
            if (!it.hasNext()) {
                return arrayList2;
            }
            int i3 = m + 51;
            s = i3 % 128;
            if (i3 % 2 != 0) {
                arrayList2.add(cd.c((String) it.next()));
                i2 = m + 41;
            } else {
                arrayList2.add(cd.c((String) it.next()));
                throw null;
            }
        }
    }

    static final class c extends aw.c {
        private final o d;
        private final Context e;

        c(Context context, o oVar) {
            this.e = context.getApplicationContext();
            this.d = oVar;
        }

        @Override // com.facetec.sdk.aw.c
        public final void b() throws Exception {
            t.e(-700200062, el.e(), el.e(), el.e(), 700200065, new Object[]{this.e}, el.e());
        }

        @Override // com.facetec.sdk.aw.c
        public final void d(boolean z) throws Exception {
            this.d.f++;
            if (this.d.f < 3) {
                t.b(this.e, z, this.d);
            } else {
                if (z) {
                    return;
                }
                t.e(1218796339, el.e(), el.e(), el.e(), -1218796339, new Object[]{this.e, this.d}, el.e());
            }
        }
    }

    static void c(de deVar) {
        f = deVar;
        int i2 = m;
        s = (i2 + 1) % 128;
        s = (i2 + 111) % 128;
        try {
            Object[] objArr = new Object[1];
            r((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), TextUtils.lastIndexOf("", '0', 0, 0) + 1, (ViewConfiguration.getLongPressTimeout() >> 16) + 16, objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            r((char) (ExpandableListView.getPackedPositionType(0L) + 11752), (-16777200) - Color.rgb(0, 0, 0), Color.blue(0) + 17, objArr2);
            i = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.t$2 */
    static final /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] d;
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[de.values().length];
            e = iArr;
            try {
                iArr[de.CAMERA_PERMISSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                e[de.INITIAL_FACE_SCAN_GET_READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                e[de.FACE_SCAN_ZOOMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                e[de.FACE_SCAN_UNZOOMED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                e[de.RETRY_SIDE_BY_SIDE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                e[de.RETRY_GET_READY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                e[de.RESULT_UPLOAD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                e[de.ID_SCAN_START.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                e[de.NFC_START.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                e[de.RESULT_OCR.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                e[de.SECURING_CAMERA.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                e[de.RESULT_ID_FEEDBACK.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                e[de.RESULT_ADDITIONAL_REVIEW.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            int[] iArr2 = new int[eh.values().length];
            d = iArr2;
            try {
                iArr2[eh.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                d[eh.InvalidMrzKey.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                d[eh.ResponseError.ordinal()] = 3;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                d[eh.ConnectionError.ordinal()] = 4;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                d[eh.UnknownRetry.ordinal()] = 5;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                d[eh.IncompatibleDoc.ordinal()] = 6;
            } catch (NoSuchFieldError unused19) {
            }
            int[] iArr3 = new int[com.facetec.sdk.c.values().length];
            a = iArr3;
            try {
                iArr3[com.facetec.sdk.c.FACESCAN_CALLBACK_CALLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[com.facetec.sdk.c.ID_SCAN_CALLBACK_CALLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[com.facetec.sdk.c.DEVELOPER_USED_FACESCAN_CALLBACK.ordinal()] = 3;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[com.facetec.sdk.c.DEVELOPER_USED_ID_SCAN_CALLBACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[com.facetec.sdk.c.DOCUMENT_TYPE_PRESSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[com.facetec.sdk.c.FULL_SESSION_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[com.facetec.sdk.c.GET_READY_IM_READY_SHOWN_AND_READY.ordinal()] = 7;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                a[com.facetec.sdk.c.GET_READY_IM_READY_PRESSED.ordinal()] = 8;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                a[com.facetec.sdk.c.GET_READY_IM_READY_SHOWN_AND_READY_RETRY.ordinal()] = 9;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                a[com.facetec.sdk.c.GET_READY_IM_READY_PRESSED_RETRY.ordinal()] = 10;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA2_ERROR.ordinal()] = 11;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                a[com.facetec.sdk.c.NON_FATAL_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                a[com.facetec.sdk.c.SEVERE_ERROR.ordinal()] = 13;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                a[com.facetec.sdk.c.VOCAL_GUIDANCE_STARTED.ordinal()] = 14;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA_LEGACY_ERROR.ordinal()] = 15;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA_ERROR.ordinal()] = 16;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                a[com.facetec.sdk.c.NFC_ERROR.ordinal()] = 17;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                a[com.facetec.sdk.c.NFC_USER_MOVED_DEVICE.ordinal()] = 18;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                a[com.facetec.sdk.c.DEFINITELY_BUG_IF_SEEN.ordinal()] = 19;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                a[com.facetec.sdk.c.STARTPREVIEW_EXCEPTION.ordinal()] = 20;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                a[com.facetec.sdk.c.UNEXPECTED_NULL.ordinal()] = 21;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                a[com.facetec.sdk.c.EXIT_SCREEN_TYPE.ordinal()] = 22;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                a[com.facetec.sdk.c.EXIT_SCREEN_ELAPSED_TIME.ordinal()] = 23;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                a[com.facetec.sdk.c.SESSION_RESULT_UNEXPECTED_NULL.ordinal()] = 24;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                a[com.facetec.sdk.c.PHOENIX_HANDLER_UNEXPECTED_NULL.ordinal()] = 25;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                a[com.facetec.sdk.c.ROOT_DEVICE_DETECTED.ordinal()] = 26;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                a[com.facetec.sdk.c.DEVICE_SYSTEM_PROPERTY_ANNOTATION_ERROR.ordinal()] = 27;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                a[com.facetec.sdk.c.CANCEL_BUTTON_RESOURCE_ID_ERROR.ordinal()] = 28;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                a[com.facetec.sdk.c.LOW_MEMORY_ERROR.ordinal()] = 29;
            } catch (NoSuchFieldError unused48) {
            }
            try {
                a[com.facetec.sdk.c.LOW_MEMORY_WARNING.ordinal()] = 30;
            } catch (NoSuchFieldError unused49) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA_ALREADY_CLOSED.ordinal()] = 31;
            } catch (NoSuchFieldError unused50) {
            }
            try {
                a[com.facetec.sdk.c.F2F_ERROR.ordinal()] = 32;
            } catch (NoSuchFieldError unused51) {
            }
            try {
                a[com.facetec.sdk.c.IMAGE_DATA_UNEXPECTED_NULL.ordinal()] = 33;
            } catch (NoSuchFieldError unused52) {
            }
            try {
                a[com.facetec.sdk.c.DIAGNOSTIC_WAIT_TIME.ordinal()] = 34;
            } catch (NoSuchFieldError unused53) {
            }
            try {
                a[com.facetec.sdk.c.DIAGNOSTIC_UPLOAD_ERROR.ordinal()] = 35;
            } catch (NoSuchFieldError unused54) {
            }
            try {
                a[com.facetec.sdk.c.ON_RESUME_ERROR.ordinal()] = 36;
            } catch (NoSuchFieldError unused55) {
            }
            try {
                a[com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_FACESCAN.ordinal()] = 37;
            } catch (NoSuchFieldError unused56) {
            }
            try {
                a[com.facetec.sdk.c.UNEXPECTED_EARLY_EXIT_IDSCAN.ordinal()] = 38;
            } catch (NoSuchFieldError unused57) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA_CAPTURE_FAILED_DEFAULT.ordinal()] = 39;
            } catch (NoSuchFieldError unused58) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA_CONFIGURE_FAILED_DEFAULT.ordinal()] = 40;
            } catch (NoSuchFieldError unused59) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA_CAPTURE_FAILED_ATTEMPT_FALLBACK.ordinal()] = 41;
            } catch (NoSuchFieldError unused60) {
            }
            try {
                a[com.facetec.sdk.c.INIT_START.ordinal()] = 42;
            } catch (NoSuchFieldError unused61) {
            }
            try {
                a[com.facetec.sdk.c.INIT_SKIPPED_APP_VALIDATED.ordinal()] = 43;
            } catch (NoSuchFieldError unused62) {
            }
            try {
                a[com.facetec.sdk.c.INIT_FAIL_PUBLIC_KEY.ordinal()] = 44;
            } catch (NoSuchFieldError unused63) {
            }
            try {
                a[com.facetec.sdk.c.INIT_FAIL_DEVICE_NOT_SUPPORTED.ordinal()] = 45;
            } catch (NoSuchFieldError unused64) {
            }
            try {
                a[com.facetec.sdk.c.INIT_FAIL_VERSION_DEPRECATED.ordinal()] = 46;
            } catch (NoSuchFieldError unused65) {
            }
            try {
                a[com.facetec.sdk.c.INIT_FAIL_DEVICE_KEY_REJECTED.ordinal()] = 47;
            } catch (NoSuchFieldError unused66) {
            }
            try {
                a[com.facetec.sdk.c.INIT_FAIL_NETWORK_ERROR.ordinal()] = 48;
            } catch (NoSuchFieldError unused67) {
            }
            try {
                a[com.facetec.sdk.c.INIT_FINISH.ordinal()] = 49;
            } catch (NoSuchFieldError unused68) {
            }
            try {
                a[com.facetec.sdk.c.ID_FEEDBACK_SHOWN.ordinal()] = 50;
            } catch (NoSuchFieldError unused69) {
            }
            try {
                a[com.facetec.sdk.c.ADDITIONAL_REVIEW_BUTTON_PRESSED.ordinal()] = 51;
            } catch (NoSuchFieldError unused70) {
            }
            try {
                a[com.facetec.sdk.c.FACETEC_SESSION_ACTIVITY_ON_RESUME.ordinal()] = 52;
            } catch (NoSuchFieldError unused71) {
            }
            try {
                a[com.facetec.sdk.c.FACETEC_SESSION_ACTIVITY_ON_PAUSE.ordinal()] = 53;
            } catch (NoSuchFieldError unused72) {
            }
            try {
                a[com.facetec.sdk.c.FACETEC_SESSION_ACTIVITY_ON_WINDOW_FOCUS_CHANGED.ordinal()] = 54;
            } catch (NoSuchFieldError unused73) {
            }
            try {
                a[com.facetec.sdk.c.FACETEC_SDK_ACTIVITY_CONTEXT_SWITCH_TRIGGERED.ordinal()] = 55;
            } catch (NoSuchFieldError unused74) {
            }
            try {
                a[com.facetec.sdk.c.OPEN_FRONT_CAMERA2.ordinal()] = 56;
            } catch (NoSuchFieldError unused75) {
            }
            try {
                a[com.facetec.sdk.c.OPEN_FRONT_CAMERA1.ordinal()] = 57;
            } catch (NoSuchFieldError unused76) {
            }
            try {
                a[com.facetec.sdk.c.CALCULATE_FRONT_CAMERA_SIZE_START.ordinal()] = 58;
            } catch (NoSuchFieldError unused77) {
            }
            try {
                a[com.facetec.sdk.c.CALCULATE_FRONT_CAMERA_SIZE_EXCEPTION.ordinal()] = 59;
            } catch (NoSuchFieldError unused78) {
            }
            try {
                a[com.facetec.sdk.c.SELECTED_FRONT_CAMERA_SIZE.ordinal()] = 60;
            } catch (NoSuchFieldError unused79) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA_PERMISSION_SHOWN.ordinal()] = 61;
            } catch (NoSuchFieldError unused80) {
            }
            try {
                a[com.facetec.sdk.c.PRE_SESSION_PHASE_2_START.ordinal()] = 62;
            } catch (NoSuchFieldError unused81) {
            }
            try {
                a[com.facetec.sdk.c.PRE_SESSION_START_ERROR.ordinal()] = 63;
            } catch (NoSuchFieldError unused82) {
            }
            try {
                a[com.facetec.sdk.c.RESULT_SCREEN_SHOWN.ordinal()] = 64;
            } catch (NoSuchFieldError unused83) {
            }
            try {
                a[com.facetec.sdk.c.CAMERA_EVICTED_CONTEXT_SWITCH.ordinal()] = 65;
            } catch (NoSuchFieldError unused84) {
            }
            try {
                a[com.facetec.sdk.c.FACESCAN_CAMERA_CREATED.ordinal()] = 66;
            } catch (NoSuchFieldError unused85) {
            }
            try {
                a[com.facetec.sdk.c.SESSION_CAMERA_CLEANUP_CALLED.ordinal()] = 67;
            } catch (NoSuchFieldError unused86) {
            }
            try {
                a[com.facetec.sdk.c.NATIVE_AUDIT_TRAIL_METHOD_RETURNS_NULL.ordinal()] = 68;
            } catch (NoSuchFieldError unused87) {
            }
            try {
                a[com.facetec.sdk.c.SCAN_RESULT_BLOB_DECODE_ERROR.ordinal()] = 69;
            } catch (NoSuchFieldError unused88) {
            }
            try {
                a[com.facetec.sdk.c.UNEXPECTED_ACTIVITY_WINDOW_SIZE.ordinal()] = 70;
            } catch (NoSuchFieldError unused89) {
            }
            try {
                a[com.facetec.sdk.c.ASYNC_FACE_SCAN_SUCCESS_TASK_ERROR.ordinal()] = 71;
            } catch (NoSuchFieldError unused90) {
            }
            try {
                a[com.facetec.sdk.c.LOG_SUCCESSFUL_ENROLLMENT_ERROR.ordinal()] = 72;
            } catch (NoSuchFieldError unused91) {
            }
            try {
                a[com.facetec.sdk.c.VG_PLAY_SOUND_ERROR.ordinal()] = 73;
            } catch (NoSuchFieldError unused92) {
            }
            try {
                a[com.facetec.sdk.c.VG_TEXT_TO_SPEECH_ERROR.ordinal()] = 74;
            } catch (NoSuchFieldError unused93) {
            }
            try {
                a[com.facetec.sdk.c.POWER_BUTTON_PRESSED.ordinal()] = 75;
            } catch (NoSuchFieldError unused94) {
            }
            try {
                a[com.facetec.sdk.c.UNEXPECTED_HOOK_CHECK_ERROR.ordinal()] = 76;
            } catch (NoSuchFieldError unused95) {
            }
            try {
                a[com.facetec.sdk.c.ID_SCAN_BACK_CAMERA_TAKEPHOTO_API_RESOLUTION.ordinal()] = 77;
            } catch (NoSuchFieldError unused96) {
            }
            try {
                a[com.facetec.sdk.c.ID_SCAN_BACK_CAMERA_TAKEPHOTO_API_ELAPSED_TIME.ordinal()] = 78;
            } catch (NoSuchFieldError unused97) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0215  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object e(java.lang.Object[] r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 598
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.t.e(java.lang.Object[]):java.lang.Object");
    }

    private static String b(com.facetec.sdk.c cVar) throws Throwable {
        switch (AnonymousClass2.a[cVar.ordinal()]) {
            case 1:
                Object[] objArr = new Object[1];
                q(22 - KeyEvent.normalizeMetaState(0), (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0) + 795, objArr);
                return ((String) objArr[0]).intern();
            case 2:
                Object[] objArr2 = new Object[1];
                q(20 - TextUtils.indexOf("", ""), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), View.MeasureSpec.getMode(0) + 924, objArr2);
                return ((String) objArr2[0]).intern();
            case 3:
                Object[] objArr3 = new Object[1];
                q(29 - Drawable.resolveOpacity(0, 0), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 11449), 877 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr3);
                return ((String) objArr3[0]).intern();
            case 4:
                Object[] objArr4 = new Object[1];
                q((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 26, (char) (40332 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), MotionEvent.axisFromString("") + 945, objArr4);
                return ((String) objArr4[0]).intern();
            case 5:
                Object[] objArr5 = new Object[1];
                q((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 19, (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 39558), 905 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr5);
                return ((String) objArr5[0]).intern();
            case 6:
                Object[] objArr6 = new Object[1];
                q(16 - Color.red(0), (char) (60919 - (ViewConfiguration.getScrollBarSize() >> 8)), 728 - ((Process.getThreadPriority(0) + 20) >> 6), objArr6);
                return ((String) objArr6[0]).intern();
            case 7:
                Object[] objArr7 = new Object[1];
                q((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 28, (char) (53650 - View.resolveSize(0, 0)), 744 - Color.red(0), objArr7);
                return ((String) objArr7[0]).intern();
            case 8:
                Object[] objArr8 = new Object[1];
                q(22 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (26588 - (ViewConfiguration.getTouchSlop() >> 8)), (ViewConfiguration.getTouchSlop() >> 8) + 772, objArr8);
                return ((String) objArr8[0]).intern();
            case 9:
                Object[] objArr9 = new Object[1];
                q(32 - MotionEvent.axisFromString(""), (char) (ViewConfiguration.getTouchSlop() >> 8), Process.getGidForName("") + 817, objArr9);
                return ((String) objArr9[0]).intern();
            case 10:
                Object[] objArr10 = new Object[1];
                q(26 - TextUtils.lastIndexOf("", '0', 0, 0), (char) TextUtils.indexOf("", ""), 849 - View.MeasureSpec.getMode(0), objArr10);
                return ((String) objArr10[0]).intern();
            case 11:
                Object[] objArr11 = new Object[1];
                q(12 - TextUtils.getOffsetBefore("", 0), (char) View.resolveSize(0, 0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 971, objArr11);
                return ((String) objArr11[0]).intern();
            case 12:
                Object[] objArr12 = new Object[1];
                q(13 - View.resolveSize(0, 0), (char) (Color.alpha(0) + 33512), 983 - (ViewConfiguration.getTapTimeout() >> 16), objArr12);
                return ((String) objArr12[0]).intern();
            case 13:
                Object[] objArr13 = new Object[1];
                q(11 - (Process.myTid() >> 22), (char) (34822 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))), (ViewConfiguration.getWindowTouchSlop() >> 8) + 996, objArr13);
                return ((String) objArr13[0]).intern();
            case 14:
                Object[] objArr14 = new Object[1];
                q(20 - Color.blue(0), (char) (ViewConfiguration.getLongPressTimeout() >> 16), (ViewConfiguration.getFadingEdgeLength() >> 16) + 1007, objArr14);
                return ((String) objArr14[0]).intern();
            case 15:
                Object[] objArr15 = new Object[1];
                q(17 - TextUtils.getCapsMode("", 0, 0), (char) (47698 - View.getDefaultSize(0, 0)), TextUtils.getOffsetBefore("", 0) + 1027, objArr15);
                return ((String) objArr15[0]).intern();
            case 16:
                Object[] objArr16 = new Object[1];
                q(11 - View.resolveSize(0, 0), (char) (25103 - Color.blue(0)), Color.blue(0) + 1044, objArr16);
                return ((String) objArr16[0]).intern();
            case 17:
                Object[] objArr17 = new Object[1];
                q(8 - (ViewConfiguration.getTouchSlop() >> 8), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0')), 1056 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), objArr17);
                return ((String) objArr17[0]).intern();
            case 18:
                Object[] objArr18 = new Object[1];
                q(18 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (7970 - (ViewConfiguration.getLongPressTimeout() >> 16)), 1063 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr18);
                return ((String) objArr18[0]).intern();
            case 19:
                Object[] objArr19 = new Object[1];
                q(TextUtils.lastIndexOf("", '0', 0, 0) + 20, (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), 1081 - (KeyEvent.getMaxKeyCode() >> 16), objArr19);
                return ((String) objArr19[0]).intern();
            case 20:
                Object[] objArr20 = new Object[1];
                q((KeyEvent.getMaxKeyCode() >> 16) + 21, (char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1101, objArr20);
                return ((String) objArr20[0]).intern();
            case 21:
                Object[] objArr21 = new Object[1];
                q(View.MeasureSpec.getSize(0) + 14, (char) (TextUtils.indexOf((CharSequence) "", '0') + 1), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1121, objArr21);
                return ((String) objArr21[0]).intern();
            case 22:
                Object[] objArr22 = new Object[1];
                q(Color.blue(0) + 14, (char) View.resolveSize(0, 0), 1135 - (Process.myPid() >> 22), objArr22);
                return ((String) objArr22[0]).intern();
            case 23:
                Object[] objArr23 = new Object[1];
                q((ViewConfiguration.getDoubleTapTimeout() >> 16) + 21, (char) (46681 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), ExpandableListView.getPackedPositionGroup(0L) + 1149, objArr23);
                return ((String) objArr23[0]).intern();
            case 24:
                Object[] objArr24 = new Object[1];
                q(26 - ExpandableListView.getPackedPositionChild(0L), (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), 1170 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr24);
                return ((String) objArr24[0]).intern();
            case 25:
                Object[] objArr25 = new Object[1];
                q(28 - Drawable.resolveOpacity(0, 0), (char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 46562), 1197 - KeyEvent.getDeadChar(0, 0), objArr25);
                return ((String) objArr25[0]).intern();
            case 26:
                Object[] objArr26 = new Object[1];
                q((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 4, (char) (13596 - (ViewConfiguration.getScrollBarSize() >> 8)), 1224 - TextUtils.lastIndexOf("", '0', 0), objArr26);
                return ((String) objArr26[0]).intern();
            case 27:
                Object[] objArr27 = new Object[1];
                q(2 - TextUtils.lastIndexOf("", '0', 0, 0), (char) TextUtils.getOffsetBefore("", 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 1229, objArr27);
                return ((String) objArr27[0]).intern();
            case 28:
                Object[] objArr28 = new Object[1];
                q(View.resolveSize(0, 0) + 5, (char) KeyEvent.getDeadChar(0, 0), (ViewConfiguration.getTapTimeout() >> 16) + 1232, objArr28);
                return ((String) objArr28[0]).intern();
            case 29:
                Object[] objArr29 = new Object[1];
                q(3 - Color.blue(0), (char) (Color.argb(0, 0, 0, 0) + 61732), 1237 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr29);
                String strIntern = ((String) objArr29[0]).intern();
                m = (s + 85) % 128;
                return strIntern;
            case 30:
                Object[] objArr30 = new Object[1];
                q((ViewConfiguration.getScrollDefaultDelay() >> 16) + 3, (char) (ExpandableListView.getPackedPositionChild(0L) + 38523), 1240 - Drawable.resolveOpacity(0, 0), objArr30);
                return ((String) objArr30[0]).intern();
            case 31:
                Object[] objArr31 = new Object[1];
                q(4 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), (char) Color.argb(0, 0, 0, 0), 1243 - (Process.myTid() >> 22), objArr31);
                return ((String) objArr31[0]).intern();
            case 32:
                Object[] objArr32 = new Object[1];
                q(TextUtils.indexOf((CharSequence) "", '0', 0) + 9, (char) (30467 - (ViewConfiguration.getFadingEdgeLength() >> 16)), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 1245, objArr32);
                return ((String) objArr32[0]).intern();
            case 33:
                Object[] objArr33 = new Object[1];
                q(TextUtils.indexOf((CharSequence) "", '0') + 22, (char) (38 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1253, objArr33);
                return ((String) objArr33[0]).intern();
            case 34:
                Object[] objArr34 = new Object[1];
                q(TextUtils.getTrimmedLength("") + 3, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 1274 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr34);
                return ((String) objArr34[0]).intern();
            case 35:
                Object[] objArr35 = new Object[1];
                q((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 3, (char) (Color.argb(0, 0, 0, 0) + 62616), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1277, objArr35);
                return ((String) objArr35[0]).intern();
            case 36:
                Object[] objArr36 = new Object[1];
                q(3 - View.combineMeasuredStates(0, 0), (char) (15105 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1281, objArr36);
                return ((String) objArr36[0]).intern();
            case 37:
                Object[] objArr37 = new Object[1];
                q((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 34, (char) (15366 - Color.argb(0, 0, 0, 0)), 1285 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr37);
                return ((String) objArr37[0]).intern();
            case 38:
                Object[] objArr38 = new Object[1];
                q(View.MeasureSpec.getSize(0) + 32, (char) (20697 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), Color.alpha(0) + 1318, objArr38);
                return ((String) objArr38[0]).intern();
            case 39:
                Object[] objArr39 = new Object[1];
                q(26 - (ViewConfiguration.getFadingEdgeLength() >> 16), (char) TextUtils.getOffsetAfter("", 0), 1350 - View.resolveSize(0, 0), objArr39);
                return ((String) objArr39[0]).intern();
            case 40:
                Object[] objArr40 = new Object[1];
                q(28 - (ViewConfiguration.getWindowTouchSlop() >> 8), (char) (45236 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 1376 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr40);
                return ((String) objArr40[0]).intern();
            case 41:
                Object[] objArr41 = new Object[1];
                q((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 34, (char) TextUtils.indexOf("", ""), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1404, objArr41);
                return ((String) objArr41[0]).intern();
            case 42:
                Object[] objArr42 = new Object[1];
                q(KeyEvent.keyCodeFromString("") + 16, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 4822), 1438 - (ViewConfiguration.getPressedStateDuration() >> 16), objArr42);
                return ((String) objArr42[0]).intern();
            case 43:
                Object[] objArr43 = new Object[1];
                q(Color.red(0) + 30, (char) KeyEvent.keyCodeFromString(""), ExpandableListView.getPackedPositionType(0L) + 1454, objArr43);
                return ((String) objArr43[0]).intern();
            case 44:
                Object[] objArr44 = new Object[1];
                q(24 - TextUtils.getOffsetBefore("", 0), (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 44356), View.combineMeasuredStates(0, 0) + 1484, objArr44);
                return ((String) objArr44[0]).intern();
            case 45:
                Object[] objArr45 = new Object[1];
                q((ViewConfiguration.getPressedStateDuration() >> 16) + 33, (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 50505), 1509 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), objArr45);
                return ((String) objArr45[0]).intern();
            case 46:
                Object[] objArr46 = new Object[1];
                q(AndroidCharacter.getMirror('0') - 16, (char) (25578 - (ViewConfiguration.getTouchSlop() >> 8)), KeyEvent.getDeadChar(0, 0) + 1541, objArr46);
                return ((String) objArr46[0]).intern();
            case 47:
                Object[] objArr47 = new Object[1];
                q(31 - TextUtils.lastIndexOf("", '0', 0, 0), (char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 1572 - ExpandableListView.getPackedPositionChild(0L), objArr47);
                return ((String) objArr47[0]).intern();
            case 48:
                Object[] objArr48 = new Object[1];
                q(27 - Color.blue(0), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 56965), (ViewConfiguration.getWindowTouchSlop() >> 8) + 1605, objArr48);
                return ((String) objArr48[0]).intern();
            case 49:
                Object[] objArr49 = new Object[1];
                q(17 - Color.green(0), (char) Color.alpha(0), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1631, objArr49);
                return ((String) objArr49[0]).intern();
            case 50:
                Object[] objArr50 = new Object[1];
                q(15 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), (char) (Color.alpha(0) + 49405), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1650, objArr50);
                return ((String) objArr50[0]).intern();
            case 51:
                Object[] objArr51 = new Object[1];
                q(28 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 47458), ImageFormat.getBitsPerPixel(0) + 1665, objArr51);
                return ((String) objArr51[0]).intern();
            case 52:
                Object[] objArr52 = new Object[1];
                q((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 29, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), KeyEvent.keyCodeFromString("") + 1691, objArr52);
                return ((String) objArr52[0]).intern();
            case 53:
                Object[] objArr53 = new Object[1];
                q((ViewConfiguration.getEdgeSlop() >> 16) + 29, (char) (ViewConfiguration.getJumpTapTimeout() >> 16), 1769 - AndroidCharacter.getMirror('0'), objArr53);
                return ((String) objArr53[0]).intern();
            case 54:
                Object[] objArr54 = new Object[1];
                q(39 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), (char) ((ViewConfiguration.getTouchSlop() >> 8) + 61531), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1749, objArr54);
                return ((String) objArr54[0]).intern();
            case 55:
                Object[] objArr55 = new Object[1];
                q(49 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) ((-16758716) - Color.rgb(0, 0, 0)), 1789 - Color.alpha(0), objArr55);
                return ((String) objArr55[0]).intern();
            case 56:
                Object[] objArr56 = new Object[1];
                q((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 16, (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1), 1837 - Drawable.resolveOpacity(0, 0), objArr56);
                return ((String) objArr56[0]).intern();
            case 57:
                Object[] objArr57 = new Object[1];
                q((-16777200) - Color.rgb(0, 0, 0), (char) (30113 - KeyEvent.normalizeMetaState(0)), (ViewConfiguration.getEdgeSlop() >> 16) + 1853, objArr57);
                return ((String) objArr57[0]).intern();
            case 58:
                Object[] objArr58 = new Object[1];
                q(29 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (TextUtils.lastIndexOf("", '0', 0) + 1), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 1868, objArr58);
                return ((String) objArr58[0]).intern();
            case 59:
                Object[] objArr59 = new Object[1];
                q(34 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 1898, objArr59);
                return ((String) objArr59[0]).intern();
            case 60:
                Object[] objArr60 = new Object[1];
                q(View.MeasureSpec.getSize(0) + 23, (char) (23813 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), 1931 - View.resolveSize(0, 0), objArr60);
                return ((String) objArr60[0]).intern();
            case 61:
                Object[] objArr61 = new Object[1];
                q(21 - ((Process.getThreadPriority(0) + 20) >> 6), (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), ExpandableListView.getPackedPositionChild(0L) + 1955, objArr61);
                return ((String) objArr61[0]).intern();
            case 62:
                Object[] objArr62 = new Object[1];
                q(21 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 1975 - Color.argb(0, 0, 0, 0), objArr62);
                return ((String) objArr62[0]).intern();
            case 63:
                Object[] objArr63 = new Object[1];
                q(27 - ExpandableListView.getPackedPositionGroup(0L), (char) (52975 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1995, objArr63);
                return ((String) objArr63[0]).intern();
            case 64:
                Object[] objArr64 = new Object[1];
                q(View.MeasureSpec.getMode(0) + 24, (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 3456), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2022, objArr64);
                return ((String) objArr64[0]).intern();
            case 65:
                Object[] objArr65 = new Object[1];
                q(26 - View.getDefaultSize(0, 0), (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2047, objArr65);
                String strIntern2 = ((String) objArr65[0]).intern();
                m = (s + 87) % 128;
                return strIntern2;
            case 66:
                Object[] objArr66 = new Object[1];
                q(21 - Color.alpha(0), (char) TextUtils.getOffsetAfter("", 0), 2073 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr66);
                return ((String) objArr66[0]).intern();
            case 67:
                Object[] objArr67 = new Object[1];
                q(View.resolveSize(0, 0) + 26, (char) (ViewConfiguration.getTapTimeout() >> 16), ExpandableListView.getPackedPositionChild(0L) + 2095, objArr67);
                return ((String) objArr67[0]).intern();
            case 68:
                Object[] objArr68 = new Object[1];
                q(33 - TextUtils.indexOf("", ""), (char) (TextUtils.indexOf("", "", 0) + 8791), 2121 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr68);
                return ((String) objArr68[0]).intern();
            case 69:
                Object[] objArr69 = new Object[1];
                q(24 - TextUtils.lastIndexOf("", '0', 0), (char) (1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1))), 2152 - Process.getGidForName(""), objArr69);
                return ((String) objArr69[0]).intern();
            case 70:
                Object[] objArr70 = new Object[1];
                q(TextUtils.indexOf("", "", 0) + 28, (char) ((ViewConfiguration.getTapTimeout() >> 16) + 42387), 2179 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr70);
                return ((String) objArr70[0]).intern();
            case 71:
                Object[] objArr71 = new Object[1];
                q(MotionEvent.axisFromString("") + 30, (char) TextUtils.indexOf("", ""), 2206 - Color.blue(0), objArr71);
                return ((String) objArr71[0]).intern();
            case 72:
                Object[] objArr72 = new Object[1];
                q((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 27, (char) (27571 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 2235, objArr72);
                return ((String) objArr72[0]).intern();
            case 73:
                Object[] objArr73 = new Object[1];
                q(ExpandableListView.getPackedPositionGroup(0L) + 16, (char) (1702 - (ViewConfiguration.getFadingEdgeLength() >> 16)), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 2263, objArr73);
                return ((String) objArr73[0]).intern();
            case 74:
                Object[] objArr74 = new Object[1];
                q(TextUtils.getOffsetBefore("", 0) + 19, (char) Color.argb(0, 0, 0, 0), Color.alpha(0) + 2279, objArr74);
                return ((String) objArr74[0]).intern();
            case 75:
                Object[] objArr75 = new Object[1];
                q((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 19, (char) (Color.rgb(0, 0, 0) + 16819971), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 2297, objArr75);
                return ((String) objArr75[0]).intern();
            case 76:
                Object[] objArr76 = new Object[1];
                q((ViewConfiguration.getEdgeSlop() >> 16) + 31, (char) (50871 - TextUtils.getOffsetBefore("", 0)), 2315 - Process.getGidForName(""), objArr76);
                return ((String) objArr76[0]).intern();
            case 77:
                Object[] objArr77 = new Object[1];
                q(38 - (ViewConfiguration.getPressedStateDuration() >> 16), (char) Color.argb(0, 0, 0, 0), 2347 - TextUtils.indexOf("", ""), objArr77);
                return ((String) objArr77[0]).intern();
            case 78:
                Object[] objArr78 = new Object[1];
                q(39 - (ViewConfiguration.getDoubleTapTimeout() >> 16), (char) (63678 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 2384 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr78);
                return ((String) objArr78[0]).intern();
            default:
                return String.valueOf(cVar);
        }
    }

    private static String a(Context context) throws Throwable {
        int i2 = s + 67;
        m = i2 % 128;
        if (i2 % 2 != 0) {
            boolean z = context instanceof FaceTecSessionActivity;
            throw null;
        }
        if (!(context instanceof FaceTecSessionActivity)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr = new Object[1];
        q(View.MeasureSpec.getSize(0) + 39, (char) (34859 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), TextUtils.lastIndexOf("", '0', 0) + 2425, objArr);
        sb.append(((String) objArr[0]).intern());
        sb.append(((Boolean) bl.d(new Object[]{(bl) context}, oh.a.c(), 57224317, -57224293, oh.a.c(), oh.a.c(), oh.a.c())).booleanValue());
        Object[] objArr2 = new Object[1];
        q(View.getDefaultSize(0, 0) + 18, (char) (49077 - TextUtils.getOffsetBefore("", 0)), 2463 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(ax.a() - 1);
        Object[] objArr3 = new Object[1];
        q(3 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 51762), (ViewConfiguration.getScrollDefaultDelay() >> 16) + 2481, objArr3);
        sb.append(((String) objArr3[0]).intern());
        String string = sb.toString();
        s = (m + 75) % 128;
        return string;
    }

    private static String e(Activity activity) throws Throwable {
        String strIntern;
        Object obj;
        Object obj2;
        if (activity == null) {
            return "";
        }
        Fragment fragmentA = ay.a(activity);
        if (fragmentA != null) {
            int i2 = m + 101;
            s = i2 % 128;
            if (i2 % 2 == 0) {
                fragmentA.getTag();
                Object obj3 = null;
                obj3.hashCode();
                throw null;
            }
            strIntern = fragmentA.getTag();
        } else {
            Object[] objArr = new Object[1];
            q((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 3, (char) (AndroidCharacter.getMirror('0') + 4736), Process.getGidForName("") + 2485, objArr);
            strIntern = ((String) objArr[0]).intern();
            s = (m + 39) % 128;
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        q(38 - Process.getGidForName(""), (char) (62115 - KeyEvent.normalizeMetaState(0)), Color.green(0) + 2488, objArr2);
        sb.append(((String) objArr2[0]).intern());
        if (activity.isFinishing()) {
            Object[] objArr3 = new Object[1];
            q(4 - Gravity.getAbsoluteGravity(0, 0), (char) (Drawable.resolveOpacity(0, 0) + 7916), 2527 - (ViewConfiguration.getTouchSlop() >> 8), objArr3);
            obj = objArr3[0];
        } else {
            Object[] objArr4 = new Object[1];
            q(5 - (KeyEvent.getMaxKeyCode() >> 16), (char) ('0' - AndroidCharacter.getMirror('0')), Process.getGidForName("") + 2532, objArr4);
            obj = objArr4[0];
        }
        sb.append(((String) obj).intern());
        Object[] objArr5 = new Object[1];
        q(21 - View.getDefaultSize(0, 0), (char) View.MeasureSpec.getMode(0), 2537 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), objArr5);
        sb.append(((String) objArr5[0]).intern());
        if (!activity.hasWindowFocus()) {
            Object[] objArr6 = new Object[1];
            q((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 4, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 2531 - TextUtils.indexOf("", ""), objArr6);
            obj2 = objArr6[0];
        } else {
            m = (s + 11) % 128;
            Object[] objArr7 = new Object[1];
            q(Color.argb(0, 0, 0, 0) + 4, (char) ((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 7916), 2526 - MotionEvent.axisFromString(""), objArr7);
            obj2 = objArr7[0];
        }
        sb.append(((String) obj2).intern());
        Object[] objArr8 = new Object[1];
        q(14 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), (char) (ViewConfiguration.getTapTimeout() >> 16), 2557 - (ViewConfiguration.getEdgeSlop() >> 16), objArr8);
        sb.append(((String) objArr8[0]).intern());
        sb.append(strIntern);
        int mode = View.MeasureSpec.getMode(0);
        Object[] objArr9 = new Object[1];
        q(mode + 3, (char) (51762 - (ViewConfiguration.getLongPressTimeout() >> 16)), TextUtils.getTrimmedLength("") + 2481, objArr9);
        sb.append(((String) objArr9[0]).intern());
        return sb.toString();
    }

    static void d() {
        char[] cArr = new char[2676];
        ByteBuffer.wrap("l|Ð]\u00145X\r\u009cÑÀÇ\u0004\u009fI~\u008diñ-5\u0016yÌ½§á\u0086&kjr®\u001f\u0012ïVÃ\u009a¤Þ\u0096v\u009aÊ±\u000eìBâ\u0086\nÚ#\u001eTS\u0098\u0097³ëÑ/úc#§^ûO<\u0082pº´æ\b\u0019L+l|Ð]\u00145X\r\u009cÑÀÇ\u0004\u009fI~\u008diñ-5\nyÔ½°á\u0095&mjKlsÐX\u0014\u0005X\u000b\u009cãÀÊ\u0004½Iq\u008dFñ 5\u0004yÙ½±á\u009fl~ÐS\u00145X\u001d\u009cïÀÁ\u0004\u0090Id\u008d~ñ55\u0016yÝsÇÏý\u000b\u008dG¨\u0083HßK\u001b>VÚ\u0092Åî\u0081*¼f\u007f¢\u0013þ4º\u0097\u0006§ÂÊ\u008eôJ\t\u0016$Òd\u009f³[«'Æãí\u001eë¢Ìf¡*\u0088îp\u008cp0mô\u0002¸9|Ò ìä¯lSÐR\u0014 X\t\u009cîÀÍ\u0004\u009aI]\u008dXñ65-yÝ½«\u0094t(eì\u0019 $dÑ8öü±±IuS\t\u0002Í(\u0081ëE\u009c%\u0003\u0099\t]b\u0011\\Õ½\u0089\u009dMÐ\u0000#Ä\u001f¸x|y0\u0090ôú¨Áo&lOÐR\u0014=X\u0006\u009cíÀÓ\u0004\u0090IB\u008dOñ85\u0014yÁqìÍí\t\u008aE¸\u0081PÝk\u0019 TÛ\u0090üì\u0091(µdb )ü$;Ò³Î\u000fßËµ\u0087\u0096Ca\u001f\u0015Û\b\u0096äRÏ.©ê\u009e¦Gb$>EùÜµÐq\u0086Íh\u0089UE8\u0001AÜµ\u0098¼T\u0094\u0010kìM¨8kû'×ãå¿\u008c{e7*ó\u0019Nò\nÊÆé\u0082Õl|ÐO\u0014&X\u0006\u009cåéWUd\u00914Ý\u0007\u0019úEì\u0081´ÌU\bqt\t°*lhÐH)ü\u0095Ðl\u0004Ð&\u0014@Xx\u009c\u0090À\u0087\u0004ðI\u0017\u008d8¨o\u0014NÐ9\u009c\u0000Xÿ\u0004ÔÀ\u008e\u008dmIB59ñ\u0015½Êy\u0087%\u008cl~ÐU\u00147X\u000f\u009cìÀË\u0004\u008dId\u008dCñ/5/yÜlmlr°h\fGljÐ]\u0014$X\t\u009cïÀÁ\u0004\u008aIu\u008dXñ?Í_q'µSùdlsÐQ\u00147X\u000f\u009cçÀ\u008b\u0004\u008eI~\u008dM(â\u0094ØP²\u001c\u0088Øa\u0084\u000e@A\r¯ÉÛµ¬q\u009f=\u0006ù8¥\u000bbñ.Ýê\u008bVy\u0012RÞ0\u009a\\G÷\u0003¡Ï\u008d\u008b5w]3&ðá¼\u008dx²$Ïà>¬{hCÕü\u0091×]½\u0019\u0099Å\u0001\u0081-M\u000f\nðöÂ²\u0081~R:Eæ,¢\u0004o\u0087+¼\u0097\u0088S\u007fl\\Ð]\u00145X\r\u009cÖÀÁ\u0004\u009dIC\u008dOñ?5\u0015yÑ½½á\u009a&]jT®\u001b\u0012èVÃ\u009a»ÞÂ]\u0095á\u0094%üiÄ\u00ad\u001fñ\b5Tx\u0090¼§ÀÖ\u0004ÌH\u0010\u008cuÐn\u0017³[\u0088\u009fÇ# g\f«!l:Ð@\u0014vlnQ\tí9)[ex¡²ý©9÷t\u0011°\u0002ÌA\boDµ\u0080ÂlmÐ]\u0014?X\u001c\u009cÖÀÍ\u0004\u0093Iu\u008d~ñ#5\u0012yÙ½¾l[Ð_\u0014\"X\u0001\u009côÀÍ\u0004\u008aIi\u008d\nñ\u001f5\u0012yÙ½¦á\u0091&.ji®\u0014\u0012úVÙ$Ù\u0098Ú\\°\u0010\u0083Ôt\u0088OL\u0013\u0001üÅÉ¹¢}Ä1sõ>©\u0010nãlIÐH\u00147X\u000b\u009céÀ\u0084\u0004ªIb\u008dKñ/5\u0003lIÐY\u0014%X\u001b\u009cëÀË\u0004\u0090I0\u008dcñ\"5\u0000y×ljÐ]\u0014/X\u0004\u009cíÀÅ\u0004\u009aIF\u008dOñ>5\u0015yÑ½½á\u009a\n0¶\u0007re>Fú\u0083¦\u0097bÉ/ ë\u0006\u0097+SP\u001fÒÛµ\u0087\u0099@&lYÐ]\u00145X\u0000\u009cçÀÀ\u0004ÞIv\u008dCñ 5\u0003y\u0098½¡á\u0091&mjR®\u001f\u0012èV\u0096\u009a®Þ\u008d\u0003vG~{öÇÒ\u0003´O\u0082\u008b\u007f×J\u0013!^ú\u009a×æ®\"\u0080nDª.ö\u00121î}Á\u0084'8\u0006ük°Ht¿(\u0091ìÆ¡\u0002e\u001f\u0019{ÝW\u0091¿Uå\tÁÎ4\u00823FKú¼¾°rù6×ë4¯sl|Ð]\u00145X\r\u009cÑÀÇ\u0004\u009fI~\u008dpñ#5\tyÕ½·á\u0090BÈþé:\u0081v¹²eîs*+gÊ£Ëß\u0096\u001b¨Wc\u0093\tÏ-\bßDðlhÐY\u0014\"X\u001a\u009cûÀ÷\u0004\u0097It\u008dOñ\u000e5\u001fyë½»á\u0090&klhÐY\u0014\"X\u001a\u009cûÀã\u0004\u009bId\u008dxñ)5\u0007yÜ½«lhÐY\u0014%X\u001d\u009cîÀÐ\u0004«I`\u008dFñ#5\u0007yÜlsÐX\u0014\u0005X\u000b\u009cãÀÊ\u0004\u00adId\u008dKñ>5\u0012ltÐZ\u00145X;\u009cöÀÅ\u0004\u008cIdlhÐY\u0014%X\u001d\u009cîÀÐ\u0004±IS\u008dxliÐY\u00145X\u001d\u009cðÀÍ\u0004\u0090Iw\u008diñ-5\u000byÝ½ á\u0095ò\u0095N¤\u008aØÆà\u0002\u0013^-\u009aJ×\u0089\u0013\u0091oÔ«þç!#M\u007fh¸\u0090ô¶+V\u0097gS\u001b\u001f#ÛÐ\u0087îC\u0081\u000eJÊp¶\u001br,>ïú\u0083¦¤aQ-ré\u0016UÇ\u0011þÝ\u009f\u0099¹DM\u0081\u008b=¾ùÍµóq&-6éz¤\u0094`´\u001cÔØÿ\u0094\u001cPQ\fbË\u008b\u0087£½ï\u0001ËÅ°\u0089¨Mu\u0011WÕ\b\u0098û\\ñ ³ä¦¨Ol!0\u0002÷å»á\u007f\u0080Ãa\u0087SK4\u000f1Òø\u0096¨Z°\u001e}â_¦0eó\u000b¡·\u0085sþ?æû;§\u0019cF.µê¿\u0096ýRè\u001e\u0001Úo\u0086LA«\r¬ÉÔu%1\u0019ýg¹[d¼l|Ð]\u00145X\r\u009cÑÀÇ\u0004\u009fI~\u008diñ-5\nyÔ½°á\u0095&mjK®9\u0012ýVÚ\u009a¤Þ\u0087\u0003`l}ÐY\u0014\"X:\u009cçÀÅ\u0004\u009aIi\u008dcñ!54yÝ½³á\u0090&wjs®\u0012\u0012óVÁ\u009a¦Þ£\u0003jG:\u008b\"Ïï3Íw¢´aø`<1`\u001a¤òè£l}ÐY\u0014\"X:\u009cçÀÅ\u0004\u009aIi\u008dcñ!54yÝ½³á\u0090&wjp®\b\u0012ùVÅ\u009a»Þ\u0087\u0003`G\f\u008b\u0015Ïþ3Þw¿@Äüã8\u009at·°Tìq(4eÏ¡âÝ£\u0019¯Ug\u0091\fÍ\b\nÕFù\u0082¥>uzo¶\u0013ò6/ýk\u0085§¦ã\\\u001ft[\u001d\u0098ÁÔãöøJÕ\u008e³Â\u009b\u0006iZG\u009e\u0016Óâ\u0017øk³¯\u0090ã['\u0004{\u0000¼íðÕ4\u008f\u0088\u007fÌTlsÐX\u0014\u0005X\u000b\u009cãÀÊ\u0004½Iq\u008dFñ 5\u0004yÙ½±á\u009f&MjA®\u0016\u0012ðVÓ\u009a¬ñòMÕ\u0089¬Å\u0081\u0001b]G\u0099\u0002Ôù\u0010Ôl\u0095¨\u0099äQ :|1»Æ÷ÿ3\u0095\u008fqËT\u0007\u0007C\u000f\u009eäÚ¾\u0016\u009eRg®Cê!lyÐ]\u0014;X\r\u009cðÀÅ\u0004ÌIU\u008dXñ>5\tyÊî\u009cR»\u0096ÐÚÆ\u001e\u000bB8\u0086wË\u0094\u000f\u0087sÖ·üû??HäoX_\u009c&Ð\u000b\u0014öHÇ\u008c½Ád\u0005^y%½\u0012llÐS\u00145X\t\u009cîÀã\u0004\u008bIy\u008dNñ-5\byÛ½·á§&zjA®\b\u0012èVÓ\u009a¬Ö+j\u000f®iâ_&¢z\u0097¾àó'7\u001fK\u007f\u008fWÃ\u0093\u0007Å[Ô\u009c.Ð\u001d\u0014Z\u000ev²Rv4:\u0002þÿ¢Êf´+mïW\u0093,W\u001bltÐZ\u00145X-\u009cðÀÖ\u0004\u0091IbsVÏx\u000b\u0017G\u001f\u0083Óßã\u001b®V\u007f\u0092gî\u0018*!fþ¢´þ³9Zuk±;\rÛl~ÐY\u00140X\u0001\u009cìÀÍ\u0004\u008aIu\u008dFñ55$yÍ½µá½&hjs®\u001f\u0012ùVØliÐH\u00147X\u001a\u009cöÀô\u0004\u008cIu\u008d\\ñ%5\u0003yÏ½\u0097á\u008c&mjE®\n\u0012èVß\u009a§Þ\u008cloÐR\u00143X\u0010\u009còÀÁ\u0004\u009dId\u008dOñ(5(yÍ½¾á\u0098l\u007fÐD\u0014?X\u001c\u009cÑÀÇ\u0004\u008cIu\u008dOñ\"52yÁ½¢á\u0091Ú'f\u001c¢gîD*\u0089v\u009f²Ôÿ-;\u0017Gz\u0083{Ï\u008c\u000bëWÜ\u0090%Ü\u001d\u0018F¤\u0090à\u0087,ýhßliÐY\u0014%X\u001b\u009cëÀË\u0004\u0090IB\u008dOñ?5\u0013yÔ½¦á¡&`jE®\u0002\u0012ìVÓ\u009a«Þ\u0096\u0003aG:\u008b>Ïÿ3ÀwªÙ\u008beµ¡Øíì)\ru,±gü¹8ªDÃ\u0080ãÌ5\bVTg\u0093ºß¯\u001bþ§\u0005ã'/Lk`¶\u0091òÚ>õz%\u00868ÂK\u0001\u0095YgåH!8m\u0010l~ÐL\u00143lyÐ^\u0014$X\u0001\u009cç\u009dR!uå\u0017ú\fF+\u0082[lyÐ]\u00145\u001b\u007f§\rc3/.ëó·Õs\u0092>alUÐw\u0014\u0017X\n\u009cÅÀö\u0004¹Ic\u008dbñ\u000f58yî½\u0091á±&\\jc®8\u0012ôVå\u009a\u0082Þ¨l~ÐK\u0014\"\u0098æ$Áà¯WtëO/2PIìT(5d\u0016 ôüÇ8\u009bub±IÍ.\t%Eß\u0081¦Ý\u009e\u001aqVc\u0092\u0004.ójÄ¦\u0088â\u0085?a{=·%óï\u000fËK®\u0088_ÄZ\u00006\\\u001a\u0098éÔµ\u0010\u009e<\u0097\u0080\u008aDë\bÈÌ*\u0090\u0019TE\u0019¼Ý\u0097¡ðeû)\u0001íx±@v¯:½þÚB-\u0006\u001aÊY\u008e~S\u008f\u0017åÛÉ\u009f<c5'pä¤¨\u0098lã0ßô<lyÐ]\u0014;X\r\u009cðÀÅ\u0004½Iq\u008dZñ85\u0013yÊ½·á²&ojI®\u0016\u0012ùVÒ\u009a\u008cÞ\u0087\u0003bG?\u008b\u0005Ïæ3ØÜÍ`é¤\u008fè¹,Dpq´\tùË=ðA\u009e\u0085»Ék\r\u0013Q2\u0096ßÚÒ\u001e¯¢Aæn*\u0019n2³ô÷\u008f;¢\u007f_\u0083mÇ\u001e\u0004ØlyÐ]\u0014;X\r\u009cðÀÅ\u0004½Iq\u008dZñ85\u0013yÊ½·á²&ojI®\u0016\u0012ùVÒ\u009a\u0089Þ\u0096\u0003pG;\u008b\u001dÏú3Øw\u0080´yø^<8`\f¤áè¹,\u0097~¥Â\u0084\u0006éJÊ\u008e\u0007Ò\u0006\u0016I[´\u009f\u0088ãÛ'Þk\n¯vóM4±x\u0092lsÐR\u0014?X\u001c\u009cÑÀÏ\u0004\u0097I`\u008dZñ)5\u0002yù½¢á\u0084&XjA®\u0016\u0012õVÒ\u009a©Þ\u0096\u0003aG:\u008b1Ïä3Èw´´wø[<0Á6}\u0017¹zõY1\u0081m\u0080©Òä9 ?\\|\u0098AÔ\u0091\u0010þLÒ\u008b\u0000Ç\u0000\u0003F¿\u0098û\u009d7ésÕ®.êr&Q©9\u0015\u0018Ñu\u009dVY\u008e\u0005\u008fÁÝ\u008c6H$4cðZ¼\u009bxû$Ûã\n¯\u0005kD×\u0085\u0093\u0089_ò\u001bØÆ!\u0082fNN\n¥ö\u0082²Íq<=\u001cùl¥Ka£-ô\u000f\u0099³¸wÕ;öÿ.£/g}*\u0096î\u0096\u0092ÃVþ\u001a!ÞQ\u0082qE\u008a\t\u008eÍõq\u00065.ùG½k`\u008f$Àèÿ¬\u0004P\u0007\u0014B×\u0096\u009bª_Ñ\u0003íÇ\u000elsÐR\u0014?X\u001c\u009cÄÀÅ\u0004\u0097I|\u008dnñ)5\u0010yÑ½±á\u0091&EjE®\u0003\u0012ÎVÓ\u009a¢Þ\u0087\u0003gG*\u008b\u0015Ïî3íw¨´|ø@<;`\u0007¤ä²÷\u000eÖÊ»\u0086\u0098B@\u001eAÚ\u0013\u0097øSà/\u00adë\u0096§Kc9?\u0002øá´áp\u008cÌj\u0088]D>\u0000'Ýî\u0099¾U\u0086\u0011aíA©&lsÐR\u0014?X\u001c\u009cÄÀÍ\u0004\u0090Iy\u008dYñ$5'yÖ½¶á\u0086&ajI®\u001e¬\u008e\u0010¥Ôí\u0098ð\\\u001a\u0000=Äa\u0089\u008cM´1ÚõÈ¹-}@!~æ\u009dÕ\u0019i:\u00adPác%\u0094y¯½óð\u001c4)HB\u008cVÀ¿\u0004ÆXÿ\u009f\tÓ5\u0017Z«\u008bï #Þgïº\bþl2`v\u008d\u008a½Î×l\\Ð]\u00145X\r\u009cÖÀÁ\u0004\u009dIC\u008dOñ?5\u0015yÑ½½á\u009a&OjC®\u000e\u0012õVÀ\u009a¡Þ\u0096\u0003}G\u0011\u008b\u001eÏØ3Éwµ´mø_<1l\\Ð]\u00145X\r\u009cÖÀÁ\u0004\u009dIC\u008dOñ?5\u0015yÑ½½á\u009a&OjC®\u000e\u0012õVÀ\u009a¡Þ\u0096\u0003}G\u0011\u008b\u001eÏÚ3Íw³´køW\u009c\u0007 \u0006än¨Vl\u008d0\u009aôÆ¹\u0018}\u0014\u0001dÅN\u0089\u008aMæ\u0011ÁÖ\u0014\u009a\u0018^Uâ®¦\u009bjú.Íó&·R{B?¿Ã\u0093\u0087òD4\b/Ì`\u0090VT®\u0018òÜäa%%\u0012éw\u00adXq\u0080$\u0018\u0098\u0019\\q\u0010IÔ\u0092\u0088\u0085LÙ\u0001\u0007Å*¹C}c1\u009fõâ©Ùn<\"\ræJZ¡\u001e±Òã\u0096ÈK4\u000f\u007fÃL\u0087º{»?õü5°\u0002ts(Bì\u0090 ìdÑÙ5\u009d\u000bQc\u0015RÉ»\u008dòAÚ\u0006-ú\u0010¾xr³6\u009cêë®ÝluÐL\u00143X\u0006\u009cÄÀÖ\u0004\u0091I~\u008d^ñ\u000f5\u0007yÕ½·á\u0086&oj\u0012\u0019Ô¥ía\u0092-§éeµwq0<ßøÿ\u0084®@¦\ftÈ\u0016\u0094'SÎ\u001f°lyÐ]\u0014:X\u000b\u009c÷ÀÈ\u0004\u009fId\u008dOñ\n5\u0014y×½¼á\u0080&MjA®\u0017\u0012ùVÄ\u009a©Þ±\u0003mG$\u008b\u0015ÏÙ3Øw§´jøFlyÐ]\u0014:X\u000b\u009c÷ÀÈ\u0004\u009fId\u008dOñ\n5\u0014y×½¼á\u0080&MjA®\u0017\u0012ùVÄ\u009a©Þ±\u0003mG$\u008b\u0015ÏÏ3Ôw¥´}øB< `\u0007¤ïè´1l\u008d\\I?\u0005\bÁä\u009dÕY\u009e\u0014qÐi¬;h\f$Óà£¼²{j7Hó\u001aOë\u000bÒÇ\u009e\u0083\u008e^{\u001a>lyÐ]\u0014;X\r\u009cðÀÅ\u0004®Iu\u008dXñ!5\u000fyË½¡á\u009d&ajN®)\u0012ôVÙ\u009a¿Þ\u008clJÐN\u00143X;\u009cçÀ×\u0004\u008dIy\u008dEñ\"56yÐ½³á\u0087&kj\u0012®)\u0012èV×\u009aºÞ\u0096¢¤\u001e ÚÝ\u0096ÕR\t\u000e9Êc\u0087\u0097C«?ÌûÛ·\"s]/hè\u0094¤\u008b`æÜ\u0000\u00987TT\u0010MÍ\u0084\u0089ÔEì\u0001\u000bý+¹LaÈÝÙ\u0019¥U\u009d\u0091nÍP\t-Dó\u0080Øü©8\u0083tV°\u0001ì\u001c+ág×£\u0094\u001f][X\u0097,Ó\u0010\u000eëJ·\u0086\u0094lYÐ]\u0014;X\r\u009cðÀÅ\u0004»If\u008dCñ/5\u0012yÝ½¶á·&ajN®\u000e\u0012ùVÎ\u009a¼Þ±\u0003sG7\u008b\u0004Ïé3Äl\\Ð]\u00145X\r\u009cÑÀÇ\u0004\u009fI~\u008diñ-5\u000byÝ½ á\u0095&MjR®\u001f\u0012ýVÂ\u009a\u00adÞ\u0086lIÐY\u0014%X\u001b\u009cëÀË\u0004\u0090IS\u008dKñ!5\u0003yÊ½³á·&bjE®\u001b\u0012òVÃ\u009a¸Þ¡\u0003eG2\u008b\u001cÏï3ÈN\u0003ò\n6uzV¾£â\u0096&èk2¯\u0019Ór\u0017E[»\u009f÷ÃÂ\u00040H\u001b\u008c`0®t\u0095¸÷üÚ!7e[©Bí©\u0011\u008eUã\u0096!Ú\u0016\u001eMBL\u0086»ÊálIÐ_\u00147X\u0006\u009cÐÀÁ\u0004\u008dIe\u008dFñ85$yÔ½½á\u0096&JjE®\u0019\u0012óVÒ\u009a\u00adÞ§\u0003vG,\u008b\u001fÏøÉÜuÁ± ý\u00839aeR¡\u000eì÷(ÜT»\u0090´ÜH\u00185D\u000e\u0083ëÏÚ\u000b\u009d·vór?2{\u001f¦óâ¢.\u0094jJ\u0096VÒ/\u0011îl[ÐO\u0014/X\u0006\u009cáÀâ\u0004\u009fIs\u008dOñ\u001f5\u0005yÙ½¼á§&{jC®\u0019\u0012ùVÅ\u009a»Þ¶\u0003eG-\u008b\u001bÏÏ3Þw´´wø@\u0007å»à\u007f\u00823\u0088÷D«to.\"Ææê\u009a\u008c^³\u0012~Ö\r\u008a\u0002MÓ\u0001áÅ¦yC=iñ\u0016µ4hÙ,\u0099à\u0086¤KXm\u001c\u001aßÙjêÖÝ\u0012 ^¢\u009aEÆ{\u0002\u000bOÙ\u008bù÷\u00843¤\u007f[»\u0006ç  ÇlôlLÐ{\u0014\u0002X\r\u009cúÀÐ\u0004ªI\u007f\u008dyñ<5\u0003yÝ½±á\u009c&KjR®\b\u0012óVÄËIwP³\"ÿ\u000e;ógå£\u0088îg*]V \u0092\u000bÞë\u001a£F\u0092\u0081~ÍP\t\u001cµûªì\u0016åÒ\u0085\u009e\u00adZZ\u0006zÂ-\u008fòKó7\u009eó©¿\u007f{\u0000' àÍ¬òh©Ôc\u0090n\\\u0010\u0018>Åð\u0081\u0081M¢\t^õp±4rÝ>÷ú\u008c¦«lSÐx\u0014\u0005X\u000b\u009cãÀÊ\u0004¼Iq\u008dIñ'5%yÙ½¿á\u0091&|jA®.\u0012ýVÝ\u009a\u00adÞ²\u0003lG1\u008b\u0004Ïå3íw\u0096´Qø`<1`\u001d¤ïè¶,\u0089\u0091bÕA\u0019-]\n\u0094í(Æì» µd]8tü\u0002±Ïu÷\t\u0099Í\u009b\u0081gE\u0001\u0019/ÞÂ\u0092ÿV\u0090êC®cb\u0013&\fûÒ¿\u008fsº7[ËS\u008f(Lï\u0000ÉÄ\u0086\u0098±\\N\u0010\u0017Ô'iÌ-Âá\u0095¥·yeäJX7\u009c]Ð\u0010\u0014ÌHü\u008c¦ÁR\u0005ny\t½mñÚ5\u0097i¹®Jâ+&|\u009a\u009aÞ½\u0012«V¨\u008b\\Ï6\u00034GÏ»óÿ\u0088<Kpm´,è2,Â`\u0085¤´\u0019U]f\u0091\rÕu\tµÓ\u008foõ«Ãç\u009b#V\u007fr».öö2üN\u0098\u008a½ÆN\u0002\b^4\u0099ÕÕá\u0011õ\u00ad\t¦\b\u001a.Þ\u0019~ÄÂù\u0006\u008aJ´\u009eÂ\"¿æÕª\u008anB2sö4»Å\u007fà\u0003\u009bÇ¼\u008b;O\"\u0013#ÔÌ\u0098÷\\¼à\u001f¤\\h\u0005,'ñÈµÝyþ=\u0004Á/\u0085\fFÈ\n×Î\u009e\u0092£VJ\u001a\nÞ7cÜ'åë\u0086¯ýs=r\u0082Î¢\nÏFál|Ð]\u0014:X\u001b\u009cçl:Ð\u001c\u0014*XH\u009c¢ÀÌ\u0004\u009fIc\u008d}ñ%5\byÜ½½á\u0083&HjO®\u0019\u0012éVÅ\u009aòÞÂl:Ð@\u0014vX\u000e\u009cðÀÅ\u0004\u0099I}\u008dOñ\"5\u0012y\u0082½ò¹2\u0005P\u0006\u0010º#~^2^ö\u0097ª¿nà##ç\u0014À£|\u0096¸ïôÚ0*l1¨fçå[Ö\u009f«Ó¡\u0017lKH\u008f\u0014ÂË\u0006Àz ¾ºòR6.j\b\u00adèáÀ%\u009b\u0099ZÝ}KXlnÐU\u0014;X\r\u009cñÀÐ\u0004\u009fI}\u008dZKZ÷o3\u0016\u007f#»ÓçÅ#ºnAªj(¸\u0094\u009bPä\u001cÏlrÐH\u0014\"X\u0018\u009cñÀ\u009e\u0004ÑI?\u008dKñ<5\u000fy\u0096½¨á\u009b&ajM®\u001b\u0012éVÂ\u009a ÞÌ\u0003gG1\u008b\u001dÏ¥3Íw¶´qø\u001d<\"`_¤®èë,Ó\u0091lÕG\u0019-]\t\u0081\u0091Å£\t\u008fN\u007f²Uö\u0011:ý~Ú".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 2676);
        k = cArr;
        n = 8891048852335546428L;
    }

    private static String a(de deVar) {
        return (String) e(-663325080, el.e(), el.e(), el.e(), 663325085, new Object[]{deVar}, el.e());
    }

    private static byte[] a(Context context, String str) throws Exception {
        return (byte[]) e(-1919888229, el.e(), el.e(), el.e(), 1919888233, new Object[]{context, str}, el.e());
    }

    private static String c() {
        int iE = el.e();
        int iE2 = el.e();
        int iE3 = el.e();
        return (String) e(-388936151, el.e(), iE, iE2, 388936152, new Object[0], iE3);
    }

    private static ArrayList<String> d(ArrayList<String> arrayList) {
        return (ArrayList) e(2064534533, el.e(), el.e(), el.e(), -2064534531, new Object[]{arrayList}, el.e());
    }

    static void e(Context context) throws Exception {
        e(-700200062, el.e(), el.e(), el.e(), 700200065, new Object[]{context}, el.e());
    }
}
