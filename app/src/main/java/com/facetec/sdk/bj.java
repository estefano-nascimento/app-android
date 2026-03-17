package com.facetec.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import br.com.topaz.heartbeat.OFDOCR;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.aw;
import com.facetec.sdk.ca;
import com.facetec.sdk.cq;
import com.facetec.sdk.d;
import com.facetec.sdk.fl;
import com.facetec.sdk.mo;
import com.google.android.play.core.integrity.model.IntegrityErrorCode;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import com.google.common.base.Ascii;
import com.google.logging.type.LogSeverity;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import io.ktor.util.date.GMTDateParser;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class bj {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static final int B = 0;
    static String a;
    static FaceTecAuditTrailType b;
    static FaceTecAuditTrailImagesToReturn c;
    static int d;
    static String e;
    private static String f;
    private static c g;
    static JSONObject h;
    private static String i;
    private static String j;
    private static e k;
    private static boolean l;
    private static Boolean m;
    private static boolean n;

    /* JADX INFO: renamed from: o */
    private static String f138o;
    private static long p;
    private static /* synthetic */ boolean q;
    private static long r;
    private static SharedPreferences s;
    private static char[] t;
    private static int u;
    private static final byte[] v = null;
    private static int w;

    /* JADX INFO: renamed from: x */
    private static int f139x;
    private static int y;

    enum c {
        NEVER_VALIDATED,
        VALIDATED,
        REJECTED,
        VERSION_DEPRECATED,
        NETWORK_ERROR
    }

    enum e {
        NONE,
        NETWORK,
        LICENSE,
        SESSION_TOKEN
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(byte r6, int r7, byte r8) {
        /*
            int r8 = r8 * 2
            int r8 = r8 + 1
            byte[] r0 = com.facetec.sdk.bj.$$c
            int r6 = r6 * 4
            int r6 = 3 - r6
            int r7 = 110 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r6
            r4 = r2
            goto L2d
        L14:
            r3 = r2
            r5 = r7
            r7 = r6
            r6 = r5
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            int r7 = r7 + 1
            r4 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2d:
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bj.$$g(byte, int, byte):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0026 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void A(byte r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = 101 - r6
            byte[] r0 = com.facetec.sdk.bj.$$a
            int r8 = r8 * 3
            int r7 = r7 * 2
            int r7 = 3 - r7
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L2b
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r4 = r3 + 1
            int r7 = r7 + 1
            if (r3 != r8) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r3 = r0[r7]
            r5 = r3
            r3 = r7
            r7 = r5
        L2b:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bj.A(byte, byte, short, java.lang.Object[]):void");
    }

    private static void D(int i2, int i3, byte b2, Object[] objArr) {
        int i4 = b2 * 17;
        byte[] bArr = $$d;
        int i5 = 100 - i3;
        int i6 = 20 - (i2 * 17);
        byte[] bArr2 = new byte[i4 + 1];
        int i7 = -1;
        if (bArr == null) {
            i5 = i4 + i5 + 3;
        }
        while (true) {
            i7++;
            bArr2[i7] = (byte) i5;
            i6++;
            if (i7 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i5 = i5 + bArr[i6] + 3;
        }
    }

    static void f() {
        p = 691590018072501444L;
    }

    static void init$0() {
        $$a = new byte[]{40, -74, 4, -51};
        $$b = 210;
    }

    static void init$1() {
        $$d = new byte[]{5, 107, 51, 106, 9, -5, -66, 53, -8, -1, -1, Ascii.FF, -18, -5, -56, 66, -18, 4, -64, 49, Ascii.FF};
        $$e = 170;
    }

    static void init$2() {
        $$c = new byte[]{65, -15, 47, 91};
        $$f = DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER;
    }

    bj() {
    }

    private static void C(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i3 = $10 + 115;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str.toCharArray();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        hu huVar = new hu();
        char[] cArrB = hu.b(p ^ 4732878740741522786L, charArray, i2);
        huVar.b = 4;
        $11 = ($10 + 119) % 128;
        while (huVar.b < cArrB.length) {
            $10 = ($11 + 49) % 128;
            huVar.e = huVar.b - 4;
            int i4 = huVar.b;
            try {
                Object[] objArr2 = {Long.valueOf(cArrB[huVar.b] ^ cArrB[huVar.b % 4]), Long.valueOf(huVar.e), Long.valueOf(p)};
                Object objD = al.d(-474326228);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 + 1);
                    objD = al.c((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 6935), 2389 - Color.red(0), (ViewConfiguration.getTapTimeout() >> 16) + 23, 1146429908, false, $$g(b2, b3, (byte) (b3 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrB[i4] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {huVar, huVar};
                Object objD2 = al.d(-57140341);
                if (objD2 == null) {
                    byte b4 = (byte) 0;
                    objD2 = al.c((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 884, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 31, 1534550387, false, $$g(b4, b4, b4), new Class[]{Object.class, Object.class});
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
        objArr[0] = new String(cArrB, 4, cArrB.length - 4);
    }

    private static void E(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            int i4 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(t[i3 + i4])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 + 5);
                    objD = al.c((char) (45149 - ExpandableListView.getPackedPositionChild(0L)), 2150 - Color.green(0), 24 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 1926116241, false, $$g(b2, b3, (byte) (b3 - 5)), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(r), Integer.valueOf(c2)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "");
                    int iGreen = Color.green(0);
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    byte length = (byte) $$c.length;
                    objD2 = al.c(cIndexOf, iGreen + 1834, (jElapsedRealtimeNanos > 0L ? 1 : (jElapsedRealtimeNanos == 0L ? 0 : -1)) + 23, -1880730373, false, $$g((byte) 0, length, (byte) (length - 4)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    objD3 = al.c((char) Color.red(0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 2342, 25 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -1839099840, false, $$g(b4, (byte) (b4 | 8), b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
                $11 = ($10 + 37) % 128;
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
            $10 = ($11 + 27) % 128;
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr5 = {hhVar, hhVar};
            Object objD4 = al.d(898558648);
            if (objD4 == null) {
                byte b5 = (byte) 0;
                objD4 = al.c((char) ((-1) - TextUtils.lastIndexOf("", '0')), 2341 - TextUtils.getTrimmedLength(""), (ViewConfiguration.getWindowTouchSlop() >> 8) + 24, -1839099840, false, $$g(b5, (byte) (b5 | 8), b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    static boolean c() {
        int i2 = f139x + 25;
        int i3 = i2 % 128;
        w = i3;
        if (i2 % 2 == 0) {
            boolean z = l;
            f139x = (i3 + 87) % 128;
            return z;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static boolean d() {
        int i2 = w;
        f139x = (i2 + 117) % 128;
        f139x = (i2 + 115) % 128;
        return false;
    }

    public static /* synthetic */ void b(String str, Context context, FaceTecSDK.InitializeCallback initializeCallback) throws Throwable {
        f139x = (w + 19) % 128;
        if (((Boolean) e(new Object[]{str}, -770740723, 770740726, ft.c(), ft.c(), ft.c(), ft.c())).booleanValue()) {
            i(context);
            c(context, initializeCallback);
        } else {
            w = (f139x + 33) % 128;
            t.c(context, com.facetec.sdk.c.INIT_FAIL_PUBLIC_KEY, (String) null, (Throwable) null);
            a(context, initializeCallback, false);
        }
    }

    public static /* synthetic */ void q(Context context) throws Throwable {
        w = (f139x + 5) % 128;
        e(new Object[]{context}, 340781284, -340781280, ft.c(), ft.c(), ft.c(), ft.c());
        w = (f139x + 49) % 128;
    }

    public static /* synthetic */ void d(String str, Context context, FaceTecSDK.InitializeCallback initializeCallback, String str2, String str3) throws Throwable {
        w = (f139x + 43) % 128;
        if (!((Boolean) e(new Object[]{str}, -770740723, 770740726, ft.c(), ft.c(), ft.c(), ft.c())).booleanValue()) {
            a(context, initializeCallback, false);
            return;
        }
        i(context);
        c(context, str2, str3, initializeCallback);
        f139x = (w + 69) % 128;
    }

    public static /* synthetic */ void p(Context context) throws Throwable {
        f139x = (w + 85) % 128;
        e(new Object[]{context}, 340781284, -340781280, ft.c(), ft.c(), ft.c(), ft.c());
        int i2 = f139x + 59;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.bj$1 */
    static final /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;
        private static /* synthetic */ int[] b;
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[cq.d.values().length];
            b = iArr;
            try {
                iArr[cq.d.ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[cq.d.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[cq.d.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[c.values().length];
            e = iArr2;
            try {
                iArr2[c.VALIDATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                e[c.REJECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                e[c.NETWORK_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                e[c.VERSION_DEPRECATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                e[c.NEVER_VALIDATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr3 = new int[e.values().length];
            a = iArr3;
            try {
                iArr3[e.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[e.LICENSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[e.SESSION_TOKEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[e.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    public static /* synthetic */ void d(Context context, FaceTecSDK.InitializeCallback initializeCallback, aw.a aVar, String str) {
        boolean z;
        w = (f139x + 71) % 128;
        if (aVar == null) {
            t.c(context, com.facetec.sdk.c.INIT_FAIL_NETWORK_ERROR, str, (Throwable) null);
            g = c.NETWORK_ERROR;
        } else if (aVar.e) {
            int i2 = w + 17;
            f139x = i2 % 128;
            if (i2 % 2 == 0) {
                boolean z2 = aVar.d;
                throw null;
            }
            if (!aVar.d) {
                t.c(context, com.facetec.sdk.c.INIT_FINISH, (String) null, (Throwable) null);
                g = c.VALIDATED;
                w = (f139x + 49) % 128;
                z = true;
                a(context, initializeCallback, z);
            }
            t.c(context, com.facetec.sdk.c.INIT_FAIL_VERSION_DEPRECATED, (String) null, (Throwable) null);
            g = c.VERSION_DEPRECATED;
        } else {
            t.c(context, com.facetec.sdk.c.INIT_FAIL_DEVICE_KEY_REJECTED, (String) null, (Throwable) null);
            g = c.REJECTED;
        }
        z = false;
        a(context, initializeCallback, z);
    }

    public static /* synthetic */ void q() {
        int i2 = w + 115;
        f139x = i2 % 128;
        if (i2 % 2 != 0) {
            aw.e();
            cn.a();
            w = (f139x + 27) % 128;
        } else {
            aw.e();
            cn.a();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static void k() throws Throwable {
        Object[] objArr;
        Object objD = al.d(-1876633077);
        if (objD == null) {
            char cIndexOf = (char) (TextUtils.indexOf((CharSequence) "", '0', 0) + 1538);
            int packedPositionChild = ExpandableListView.getPackedPositionChild(0L);
            int iResolveSize = View.resolveSize(0, 0);
            byte b2 = (byte) ($$a[2] - 1);
            byte b3 = (byte) (b2 - 3);
            Object[] objArr2 = new Object[1];
            A(b2, b3, b3, objArr2);
            objD = al.c(cIndexOf, 707 - packedPositionChild, iResolveSize + 22, 936091891, false, (String) objArr2[0], null);
        }
        Object obj = null;
        long j2 = ((Field) objD).getLong(null);
        Object[] objArr3 = new Object[1];
        C("\ud98d\ud9ec闩찡涎\udea6榙攙뽺\u0c76琎ᨽᓒ\uea84\ueddc돨\uea3c䄼諮⥆䎀㡤⁎캤\ud916雔", ViewConfiguration.getKeyRepeatDelay() >> 16, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        C("璀瓥੮厤㗄蛩➊⬈ቫ鏿ⱄ呒맕甓뗔\ufddc䜡\udea7튵", View.MeasureSpec.getSize(0), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(-1877556598);
        if (objD2 == null) {
            char c2 = (char) (1537 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)));
            byte modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0);
            byte length = (byte) $$a.length;
            byte b4 = (byte) (length - 4);
            Object[] objArr5 = new Object[1];
            A(length, b4, b4, objArr5);
            objD2 = al.c(c2, 707 - modifierMetaStateMask, iIndexOf + 23, 939112562, false, (String) objArr5[0], null);
        }
        if (j2 == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD3 = al.d(-1874786035);
            if (objD3 == null) {
                char scrollBarSize = (char) (1537 - (ViewConfiguration.getScrollBarSize() >> 8));
                long elapsedCpuTime = Process.getElapsedCpuTime();
                int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0);
                byte b5 = (byte) 1;
                byte b6 = (byte) (b5 - 1);
                Object[] objArr6 = new Object[1];
                A(b5, b6, b6, objArr6);
                objD3 = al.c(scrollBarSize, (elapsedCpuTime > 0L ? 1 : (elapsedCpuTime == 0L ? 0 : -1)) + 707, iIndexOf2 + 23, 934179829, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objD3).get(null);
            objArr = new Object[]{new int[1], new int[]{((int[]) objArr7[1])[0]}, (String[]) objArr7[2], new int[]{((int[]) objArr7[3])[0]}};
            int iMyUid = Process.myUid();
            int i2 = (((~iMyUid) | (-1591562199)) * 1444) + 463486808 + (((~(iMyUid | 451707001)) | (-1593692160) | (~(1144115119 | iMyUid))) * (-1444)) + 1794819758;
            int i3 = (i2 << 13) ^ i2;
            int i4 = i3 ^ (i3 >>> 17);
            ((int[]) objArr[0])[0] = i4 ^ (i4 << 5);
        } else {
            try {
                Object[] objArr8 = {0, 0, -556819166};
                Object objD4 = al.d(1329445289);
                if (objD4 == null) {
                    char c3 = (char) ((TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1537);
                    int iCombineMeasuredStates = View.combineMeasuredStates(0, 0);
                    int scrollBarSize2 = ViewConfiguration.getScrollBarSize();
                    byte b7 = (byte) 1;
                    byte b8 = (byte) (b7 - 1);
                    Object[] objArr9 = new Object[1];
                    A(b7, b8, b8, objArr9);
                    objD4 = al.c(c3, iCombineMeasuredStates + 708, 22 - (scrollBarSize2 >> 8), -388840623, false, (String) objArr9[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
                }
                objArr = (Object[]) ((Method) objD4).invoke(null, objArr8);
                Object objD5 = al.d(-1874786035);
                if (objD5 == null) {
                    char deadChar = (char) (KeyEvent.getDeadChar(0, 0) + 1537);
                    int iArgb = Color.argb(0, 0, 0, 0);
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0);
                    byte b9 = (byte) 1;
                    byte b10 = (byte) (b9 - 1);
                    Object[] objArr10 = new Object[1];
                    A(b9, b10, b10, objArr10);
                    objD5 = al.c(deadChar, iArgb + 708, 21 - iLastIndexOf, 934179829, false, (String) objArr10[0], null);
                }
                ((Field) objD5).set(null, objArr);
                try {
                    Object[] objArr11 = new Object[1];
                    C("\ud98d\ud9ec闩찡涎\udea6榙攙뽺\u0c76琎ᨽᓒ\uea84\ueddc돨\uea3c䄼諮⥆䎀㡤⁎캤\ud916雔", Drawable.resolveOpacity(0, 0), objArr11);
                    Class<?> cls2 = Class.forName((String) objArr11[0]);
                    Object[] objArr12 = new Object[1];
                    C("璀瓥੮厤㗄蛩➊⬈ቫ鏿ⱄ呒맕甓뗔\ufddc䜡\udea7튵", View.MeasureSpec.getMode(0), objArr12);
                    long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) objArr12[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(-1877556598);
                    if (objD6 == null) {
                        char cMyTid = (char) (1537 - (Process.myTid() >> 22));
                        int offsetBefore = TextUtils.getOffsetBefore("", 0);
                        long elapsedCpuTime2 = Process.getElapsedCpuTime();
                        byte length2 = (byte) $$a.length;
                        byte b11 = (byte) (length2 - 4);
                        Object[] objArr13 = new Object[1];
                        A(length2, b11, b11, objArr13);
                        objD6 = al.c(cMyTid, 708 - offsetBefore, 23 - (elapsedCpuTime2 > 0L ? 1 : (elapsedCpuTime2 == 0L ? 0 : -1)), 939112562, false, (String) objArr13[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(-1876633077);
                    if (objD7 == null) {
                        char scrollBarSize3 = (char) (1537 - (ViewConfiguration.getScrollBarSize() >> 8));
                        int iIndexOf3 = TextUtils.indexOf((CharSequence) "", '0');
                        int maxKeyCode = KeyEvent.getMaxKeyCode();
                        byte b12 = (byte) ($$a[2] - 1);
                        byte b13 = (byte) (b12 - 3);
                        Object[] objArr14 = new Object[1];
                        A(b12, b13, b13, objArr14);
                        objD7 = al.c(scrollBarSize3, 707 - iIndexOf3, 22 - (maxKeyCode >> 16), 936091891, false, (String) objArr14[0], null);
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
        Object obj2 = objArr[3];
        int i5 = ((int[]) obj2)[0];
        Object obj3 = objArr[1];
        int i6 = ((int[]) obj3)[0];
        if (i6 != i5) {
            ArrayList arrayList = new ArrayList();
            String[] strArr = (String[]) objArr[2];
            if (strArr != null) {
                w = (f139x + 109) % 128;
                for (String str : strArr) {
                    arrayList.add(str);
                }
            }
            int[] iArr = new int[i6];
            int i7 = i6 - 1;
            iArr[i7] = 1;
            Toast.makeText((Context) null, iArr[((i6 * i7) % 2) - 1], 1).show();
            int i8 = ((int[]) objArr[0])[0];
            Object[] objArr15 = {new int[1], new int[]{((int[]) objArr[1])[0]}, (String[]) objArr[2], new int[]{((int[]) objArr[3])[0]}};
            int i9 = (int) Runtime.getRuntime().totalMemory();
            int i10 = i8 + (((~((-845344245) | i9)) | 539123764) * 576) + 1525282344 + (((~((~i9) | (-306220481))) | 211354112) * 576) + 1297642752;
            int i11 = (i10 << 13) ^ i10;
            int i12 = i11 ^ (i11 >>> 17);
            ((int[]) objArr15[0])[0] = i12 ^ (i12 << 5);
            int i13 = w + 25;
            f139x = i13 % 128;
            if (i13 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        f139x = (w + 115) % 128;
        int i14 = ((int[]) objArr[0])[0];
        Object[] objArr16 = {new int[1], new int[]{((int[]) obj3)[0]}, (String[]) objArr[2], new int[]{((int[]) obj2)[0]}};
        int iMyPid = Process.myPid();
        int i15 = i14 + (((~((-819129978) | iMyPid)) | 541220905) * 345) + 793004608 + (((~((-819129978) | (~iMyPid))) | 235471238) * 345) + ((~(iMyPid | (-541220906))) * 345);
        int i16 = (i15 << 13) ^ i15;
        int i17 = i16 ^ (i16 >>> 17);
        ((int[]) objArr16[0])[0] = i17 ^ (i17 << 5);
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        l();
        y = 0;
        u = 1;
        w = 0;
        f139x = 1;
        f();
        e(new Object[0], 132137849, -132137843, ft.c(), ft.c(), ft.c(), ft.c());
        ExpandableListView.getPackedPositionChild(0L);
        TextUtils.lastIndexOf("", '0', 0, 0);
        SystemClock.uptimeMillis();
        u = (y + 19) % 128;
        q = true;
        e = null;
        b = FaceTecAuditTrailType.HEIGHT_640;
        c = FaceTecAuditTrailImagesToReturn.ONE;
        h = null;
        g = c.NEVER_VALIDATED;
        k = e.NONE;
        f138o = null;
        l = false;
        n = false;
        m = null;
        y = (u + 111) % 128;
    }

    public static void o() throws Throwable {
        Object[] objArr;
        char c2;
        w = (f139x + 75) % 128;
        Object objD = al.d(1606058502);
        if (objD == null) {
            char c3 = (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1);
            int edgeSlop = ViewConfiguration.getEdgeSlop();
            int iRgb = Color.rgb(0, 0, 0);
            byte b2 = (byte) 0;
            Object[] objArr2 = new Object[1];
            A(b2, b2, b2, objArr2);
            objD = al.c(c3, (edgeSlop >> 16) + 1058, 16777239 + iRgb, -128583426, false, (String) objArr2[0], null);
        }
        long j2 = ((Field) objD).getLong(null);
        Object[] objArr3 = new Object[1];
        C("\ud98d\ud9ec闩찡涎\udea6榙攙뽺\u0c76琎ᨽᓒ\uea84\ueddc돨\uea3c䄼諮⥆䎀㡤⁎캤\ud916雔", Color.blue(0), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        C("璀瓥੮厤㗄蛩➊⬈ቫ鏿ⱄ呒맕甓뗔\ufddc䜡\udea7튵", Color.alpha(0), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(1605134981);
        if (objD2 == null) {
            char c4 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
            int longPressTimeout = ViewConfiguration.getLongPressTimeout();
            char mirror = AndroidCharacter.getMirror('0');
            byte b3 = (byte) 1;
            byte b4 = (byte) (b3 - 1);
            Object[] objArr5 = new Object[1];
            A(b3, b4, b4, objArr5);
            objD2 = al.c(c4, 1058 - (longPressTimeout >> 16), 'G' - mirror, -129822595, false, (String) objArr5[0], null);
        }
        if (j2 == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD3 = al.d(1603287939);
            if (objD3 == null) {
                char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                int iNormalizeMetaState = KeyEvent.normalizeMetaState(0);
                byte modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
                byte b5 = (byte) ($$a[2] - 1);
                byte b6 = (byte) (b5 - 3);
                Object[] objArr6 = new Object[1];
                A(b5, b6, b6, objArr6);
                objD3 = al.c(touchSlop, iNormalizeMetaState + 1058, 22 - modifierMetaStateMask, -125877893, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objD3).get(null);
            objArr = new Object[]{(String[]) objArr7[0], new int[1], new int[]{((int[]) objArr7[2])[0]}, new int[]{((int[]) objArr7[3])[0]}};
            int iMyPid = Process.myPid();
            int i2 = ~iMyPid;
            int i3 = ((((((~(i2 | (-1108855132))) | 509362828) * (-90)) + 1423582082) + (((~(iMyPid | (-1108855132))) | (-1583336416)) * (-45))) + ((((~(iMyPid | (-509362829))) | (-1108855132)) | (~(i2 | 509362828))) * 45)) - 1673951376;
            int i4 = (i3 << 13) ^ i3;
            int i5 = i4 ^ (i4 >>> 17);
            ((int[]) objArr[1])[0] = i5 ^ (i5 << 5);
            f139x = (w + 47) % 128;
            c2 = 2;
        } else {
            try {
                Object[] objArr8 = {1763832420};
                Object objD4 = al.d(-583417224);
                if (objD4 == null) {
                    objD4 = al.c((char) (ViewConfiguration.getEdgeSlop() >> 16), Color.blue(0) + 1036, (ViewConfiguration.getJumpTapTimeout() >> 16) + 22, 2060892288, false, null, new Class[]{Integer.TYPE});
                }
                Object[] objArrA$896c745 = mo.AnonymousClass5.a$896c745(((Constructor) objD4).newInstance(objArr8));
                Object objD5 = al.d(1603287939);
                if (objD5 == null) {
                    char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0);
                    int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
                    byte b7 = (byte) ($$a[2] - 1);
                    byte b8 = (byte) (b7 - 3);
                    Object[] objArr9 = new Object[1];
                    A(b7, b8, b8, objArr9);
                    objD5 = al.c(packedPositionChild, iIndexOf + 1059, (doubleTapTimeout >> 16) + 23, -125877893, false, (String) objArr9[0], null);
                }
                ((Field) objD5).set(null, objArrA$896c745);
                try {
                    Object[] objArr10 = new Object[1];
                    C("\ud98d\ud9ec闩찡涎\udea6榙攙뽺\u0c76琎ᨽᓒ\uea84\ueddc돨\uea3c䄼諮⥆䎀㡤⁎캤\ud916雔", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr10);
                    Class<?> cls2 = Class.forName((String) objArr10[0]);
                    Object[] objArr11 = new Object[1];
                    C("璀瓥੮厤㗄蛩➊⬈ቫ鏿ⱄ呒맕甓뗔\ufddc䜡\udea7튵", 1 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr11);
                    long jLongValue2 = ((Long) cls2.getDeclaredMethod((String) objArr11[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(1605134981);
                    if (objD6 == null) {
                        char absoluteGravity = (char) Gravity.getAbsoluteGravity(0, 0);
                        int mode = View.MeasureSpec.getMode(0);
                        long globalActionKeyTimeout = ViewConfiguration.getGlobalActionKeyTimeout();
                        byte b9 = (byte) 1;
                        byte b10 = (byte) (b9 - 1);
                        Object[] objArr12 = new Object[1];
                        A(b9, b10, b10, objArr12);
                        objD6 = al.c(absoluteGravity, 1058 - mode, (globalActionKeyTimeout > 0L ? 1 : (globalActionKeyTimeout == 0L ? 0 : -1)) + 22, -129822595, false, (String) objArr12[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(1606058502);
                    if (objD7 == null) {
                        char c5 = (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                        int iArgb = Color.argb(0, 0, 0, 0);
                        int iLastIndexOf = TextUtils.lastIndexOf("", '0');
                        byte b11 = (byte) 0;
                        Object[] objArr13 = new Object[1];
                        A(b11, b11, b11, objArr13);
                        objD7 = al.c(c5, iArgb + 1058, iLastIndexOf + 24, -128583426, false, (String) objArr13[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
                    objArr = objArrA$896c745;
                    c2 = 2;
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
        Object obj2 = objArr[3];
        int i7 = ((int[]) obj2)[0];
        if (i7 == i6) {
            int i8 = ((int[]) objArr[1])[0];
            Object[] objArr14 = {(String[]) objArr[0], new int[1], new int[]{((int[]) obj)[0]}, new int[]{((int[]) obj2)[0]}};
            int i9 = i8 + ((((~((-1277379597) | r0)) | (-340838364)) * (-964)) - 1794133849) + (((~((~((int) Process.getElapsedCpuTime())) | (-1277379597))) | 1210253316) * (-964));
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr14[1])[0] = i11 ^ (i11 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = (String[]) objArr[0];
        if (strArr != null) {
            for (String str : strArr) {
                arrayList.add(str);
            }
        }
        try {
            Object[] objArr15 = {Long.valueOf(((long) (i6 ^ i7)) ^ 2374443154578341888L), 552843130L};
            byte[] bArr = $$d;
            byte b12 = (byte) (-bArr[9]);
            byte b13 = b12;
            Object[] objArr16 = new Object[1];
            D(b12, b13, b13, objArr16);
            Class<?> cls3 = Class.forName((String) objArr16[0]);
            byte b14 = (byte) (bArr[9] + 1);
            byte b15 = b14;
            Object[] objArr17 = new Object[1];
            D(b14, b15, b15, objArr17);
            cls3.getMethod((String) objArr17[0], Long.TYPE, Long.TYPE).invoke(null, objArr15);
            int i12 = ((int[]) objArr[1])[0];
            Object[] objArr18 = {(String[]) objArr[0], new int[1], new int[]{((int[]) objArr[2])[0]}, new int[]{((int[]) objArr[3])[0]}};
            int i13 = i12 + ((((~((-1485442018) | r0)) | (-132775943)) * (-983)) - 1420961284) + (((~((~((int) Runtime.getRuntime().freeMemory())) | (-132775943))) | 123731974) * 983);
            int i14 = (i13 << 13) ^ i13;
            int i15 = i14 ^ (i14 >>> 17);
            ((int[]) objArr18[1])[0] = i15 ^ (i15 << 5);
        } catch (Throwable th2) {
            Throwable cause2 = th2.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th2;
        }
    }

    public static /* synthetic */ void b(boolean z, Context context, FaceTecSDK.InitializeCallback initializeCallback) {
        boolean zD;
        f139x = (w + 51) % 128;
        if (z) {
            try {
                zD = cq.d(context);
            } catch (Exception unused) {
                zD = false;
            }
            if (!zD) {
                g = c.REJECTED;
                f139x = (w + 25) % 128;
            }
            try {
                n = true;
                initializeCallback.onCompletion(zD);
                return;
            } finally {
                n = false;
            }
        }
        initializeCallback.onCompletion(false);
        int i2 = w + 29;
        f139x = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private static void a(final Context context, final FaceTecSDK.InitializeCallback initializeCallback, final boolean z) {
        f139x = (w + 77) % 128;
        if (initializeCallback == null) {
            return;
        }
        dk.e(new Runnable() { // from class: com.facetec.sdk.bj$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                bj.b(z, context, initializeCallback);
            }
        });
        w = (f139x + 23) % 128;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        String str;
        Context context = (Context) objArr[0];
        if (!h(context)) {
            return FaceTecSDKStatus.DEVICE_NOT_SUPPORTED;
        }
        if (e != null && ((str = f138o) == null || str.isEmpty())) {
            return FaceTecSDKStatus.ENCRYPTION_KEY_INVALID;
        }
        if (c(dp.a(context).getConfiguration())) {
            f139x = (w + 35) % 128;
            return FaceTecSDKStatus.DEVICE_IN_LANDSCAPE_MODE;
        }
        if (ay.b(context) == 9) {
            FaceTecSDKStatus faceTecSDKStatus = FaceTecSDKStatus.DEVICE_IN_REVERSE_PORTRAIT_MODE;
            int i2 = f139x + 75;
            w = i2 % 128;
            if (i2 % 2 == 0) {
                return faceTecSDKStatus;
            }
            throw null;
        }
        int i3 = AnonymousClass1.e[g.ordinal()];
        if (i3 == 1) {
            if (!cg.f(context)) {
                return FaceTecSDKStatus.INITIALIZED;
            }
            f139x = (w + 113) % 128;
            FaceTecSDKStatus faceTecSDKStatus2 = FaceTecSDKStatus.DEVICE_LOCKED_OUT;
            f139x = (w + 63) % 128;
            return faceTecSDKStatus2;
        }
        if (i3 == 2) {
            int i4 = AnonymousClass1.a[k.ordinal()];
            if (i4 == 1) {
                return FaceTecSDKStatus.INVALID_DEVICE_KEY_IDENTIFIER;
            }
            if (i4 == 2 || i4 == 3) {
                return FaceTecSDKStatus.KEY_EXPIRED_OR_INVALID;
            }
            if (i4 == 4) {
                return FaceTecSDKStatus.NEVER_INITIALIZED;
            }
        } else if (i3 != 3) {
            return i3 != 4 ? i3 != 5 ? FaceTecSDKStatus.NEVER_INITIALIZED : FaceTecSDKStatus.NEVER_INITIALIZED : FaceTecSDKStatus.VERSION_DEPRECATED;
        }
        return FaceTecSDKStatus.NETWORK_ISSUES;
    }

    static Long a(Context context) {
        long jLongValue;
        int i2 = f139x + 23;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            jLongValue = ((Long) cg.a(56797156, fl.AnonymousClass10.a(), -56797155, fl.AnonymousClass10.a(), fl.AnonymousClass10.a(), new Object[]{context}, fl.AnonymousClass10.a())).longValue();
            if (jLongValue == 1) {
                return null;
            }
        } else {
            jLongValue = ((Long) cg.a(56797156, fl.AnonymousClass10.a(), -56797155, fl.AnonymousClass10.a(), fl.AnonymousClass10.a(), new Object[]{context}, fl.AnonymousClass10.a())).longValue();
            if (jLongValue == 0) {
                return null;
            }
        }
        int i3 = w + 21;
        f139x = i3 % 128;
        if (i3 % 2 != 0) {
            return Long.valueOf(jLongValue);
        }
        int i4 = 7 / 0;
        return Long.valueOf(jLongValue);
    }

    static boolean b(Context context) {
        int i2 = w + 119;
        f139x = i2 % 128;
        if (i2 % 2 != 0) {
            return cg.f(context);
        }
        cg.f(context);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void t(Context context) {
        int i2 = w + 121;
        f139x = i2 % 128;
        ai.c(context);
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void r(Context context) {
        int i2 = f139x + 99;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 0 / 0;
            if (!h(context)) {
                return;
            }
        } else if (!h(context)) {
            return;
        }
        int i4 = w + 19;
        f139x = i4 % 128;
        try {
            if (i4 % 2 != 0) {
                cq.d(context);
            } else {
                cq.d(context);
                throw null;
            }
        } catch (Exception unused) {
        }
    }

    static void e(final Context context, boolean z) {
        f139x = (w + 77) % 128;
        if (z) {
            dk.b(new Runnable() { // from class: com.facetec.sdk.bj$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    bj.t(context);
                }
            });
            f139x = (w + 13) % 128;
        }
        dk.e(new Runnable() { // from class: com.facetec.sdk.bj$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                bj.r(context);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0016, code lost:
    
        if (androidx.core.content.ContextCompat.checkSelfPermission(r2, "android.permission.CAMERA") != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x001d, code lost:
    
        if (androidx.core.content.ContextCompat.checkSelfPermission(r2, "android.permission.CAMERA") != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x001f, code lost:
    
        r2 = com.facetec.sdk.FaceTecSDK.CameraPermissionStatus.NOT_YET_REQUESTED;
        com.facetec.sdk.bj.w = (com.facetec.sdk.bj.f139x + 59) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0029, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x002c, code lost:
    
        return com.facetec.sdk.FaceTecSDK.CameraPermissionStatus.GRANTED;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.facetec.sdk.FaceTecSDK.CameraPermissionStatus d(android.content.Context r2) {
        /*
            int r0 = com.facetec.sdk.bj.f139x
            int r0 = r0 + 93
            int r1 = r0 % 128
            com.facetec.sdk.bj.w = r1
            int r0 = r0 % 2
            java.lang.String r1 = "android.permission.CAMERA"
            if (r0 == 0) goto L19
            int r2 = androidx.core.content.ContextCompat.checkSelfPermission(r2, r1)
            r0 = 94
            int r0 = r0 / 0
            if (r2 == 0) goto L2a
            goto L1f
        L19:
            int r2 = androidx.core.content.ContextCompat.checkSelfPermission(r2, r1)
            if (r2 == 0) goto L2a
        L1f:
            com.facetec.sdk.FaceTecSDK$CameraPermissionStatus r2 = com.facetec.sdk.FaceTecSDK.CameraPermissionStatus.NOT_YET_REQUESTED
            int r0 = com.facetec.sdk.bj.f139x
            int r0 = r0 + 59
            int r0 = r0 % 128
            com.facetec.sdk.bj.w = r0
            return r2
        L2a:
            com.facetec.sdk.FaceTecSDK$CameraPermissionStatus r2 = com.facetec.sdk.FaceTecSDK.CameraPermissionStatus.GRANTED
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bj.d(android.content.Context):com.facetec.sdk.FaceTecSDK$CameraPermissionStatus");
    }

    static boolean e() {
        if (b != FaceTecAuditTrailType.DISABLED) {
            f139x = (w + 117) % 128;
            return true;
        }
        f139x = (w + 79) % 128;
        return false;
    }

    static void e(FaceTecAuditTrailType faceTecAuditTrailType) {
        int i2 = w + 123;
        f139x = i2 % 128;
        if (i2 % 2 != 0) {
            b("setAuditTrailType");
            if (faceTecAuditTrailType != b) {
                b = faceTecAuditTrailType;
                dk.e(new Runnable() { // from class: com.facetec.sdk.bj$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        bj.m();
                    }
                });
            }
            w = (f139x + 11) % 128;
            return;
        }
        b("setAuditTrailType");
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean h(android.content.Context r2) {
        /*
            java.lang.Class<com.facetec.sdk.bj> r0 = com.facetec.sdk.bj.class
            monitor-enter(r0)
            java.lang.Boolean r1 = com.facetec.sdk.bj.m     // Catch: java.lang.Throwable -> L4a
            if (r1 != 0) goto L42
            boolean r1 = n()     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto L33
            int r1 = com.facetec.sdk.bj.f139x     // Catch: java.lang.Throwable -> L4a
            int r1 = r1 + 33
            int r1 = r1 % 128
            com.facetec.sdk.bj.w = r1     // Catch: java.lang.Throwable -> L4a
            boolean r1 = k(r2)     // Catch: java.lang.Throwable -> L4a
            if (r1 == 0) goto L33
            int r1 = com.facetec.sdk.bj.f139x     // Catch: java.lang.Throwable -> L4a
            int r1 = r1 + 83
            int r1 = r1 % 128
            com.facetec.sdk.bj.w = r1     // Catch: java.lang.Throwable -> L4a
            boolean r2 = f(r2)     // Catch: java.lang.Throwable -> L4a
            if (r2 != 0) goto L33
            int r2 = com.facetec.sdk.bj.f139x     // Catch: java.lang.Throwable -> L4a
            int r2 = r2 + 115
            int r2 = r2 % 128
            com.facetec.sdk.bj.w = r2     // Catch: java.lang.Throwable -> L4a
            r2 = 1
            goto L34
        L33:
            r2 = 0
        L34:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L4a
            com.facetec.sdk.bj.m = r2     // Catch: java.lang.Throwable -> L4a
            int r2 = com.facetec.sdk.bj.f139x     // Catch: java.lang.Throwable -> L4a
            int r2 = r2 + 57
            int r2 = r2 % 128
            com.facetec.sdk.bj.w = r2     // Catch: java.lang.Throwable -> L4a
        L42:
            java.lang.Boolean r2 = com.facetec.sdk.bj.m     // Catch: java.lang.Throwable -> L4a
            boolean r2 = r2.booleanValue()     // Catch: java.lang.Throwable -> L4a
            monitor-exit(r0)
            return r2
        L4a:
            r2 = move-exception
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bj.h(android.content.Context):boolean");
    }

    private static boolean n() {
        if (!Build.CPU_ABI.toLowerCase().startsWith("arm")) {
            return false;
        }
        int i2 = f139x;
        w = (i2 + 79) % 128;
        int i3 = i2 + 73;
        w = i3 % 128;
        if (i3 % 2 == 0) {
            return true;
        }
        int i4 = 44 / 0;
        return true;
    }

    private static boolean f(Context context) {
        int i2 = f139x + 79;
        w = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            if (context.getPackageManager().hasSystemFeature("org.chromium.arc")) {
                return true;
            }
            int i3 = w + 115;
            f139x = i3 % 128;
            if (i3 % 2 != 0) {
                return context.getPackageManager().hasSystemFeature("org.chromium.arc.device_management");
            }
            context.getPackageManager().hasSystemFeature("org.chromium.arc.device_management");
            throw null;
        }
        context.getPackageManager().hasSystemFeature("org.chromium.arc");
        obj.hashCode();
        throw null;
    }

    private static boolean k(Context context) {
        Object obj = null;
        if (!context.getPackageManager().hasSystemFeature("android.hardware.camera.front")) {
            int i2 = f139x + 83;
            w = i2 % 128;
            if (i2 % 2 == 0) {
                if (!Build.MODEL.equals("Lenovo YT3-850F")) {
                    ah.m();
                    return false;
                }
            } else {
                Build.MODEL.equals("Lenovo YT3-850F");
                obj.hashCode();
                throw null;
            }
        }
        int i3 = w + 109;
        f139x = i3 % 128;
        if (i3 % 2 != 0) {
            return true;
        }
        throw null;
    }

    static boolean c(Configuration configuration) {
        if (configuration.orientation != 2) {
            return false;
        }
        int i2 = w;
        f139x = (i2 + 73) % 128;
        int i3 = i2 + 55;
        f139x = i3 % 128;
        if (i3 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static String d(Context context, boolean z) {
        synchronized (bj.class) {
            if (j == null) {
                int i2 = w;
                f139x = (i2 + 45) % 128;
                if (context != null) {
                    f139x = (i2 + 47) % 128;
                    l(context);
                }
            }
            if (!z) {
                return j;
            }
            f139x = (w + 93) % 128;
            return i;
        }
    }

    private static void l(Context context) {
        w = (f139x + 31) % 128;
        try {
            Object obj = null;
            if (d.d(context) != d.a.New) {
                String strO = o(context);
                i = strO;
                j = UUID.nameUUIDFromBytes(strO.getBytes()).toString();
                int i2 = f139x + 33;
                w = i2 % 128;
                if (i2 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            int i3 = w + 61;
            f139x = i3 % 128;
            if (i3 % 2 != 0) {
                String strM = m(context);
                j = strM;
                i = strM;
            } else {
                String strM2 = m(context);
                j = strM2;
                i = strM2;
                throw null;
            }
        } catch (Exception e2) {
            t.c(context, com.facetec.sdk.c.UNEXPECTED_NULL, e2.getMessage(), e2);
            String strA = ay.a(15, 0);
            j = strA;
            i = strA;
        }
    }

    static String c(Context context) {
        String str;
        synchronized (bj.class) {
            if (f == null) {
                w = (f139x + 5) % 128;
                if (context != null) {
                    f = context.getPackageName();
                }
            }
            str = f;
            f139x = (w + 113) % 128;
        }
        return str;
    }

    private static String m(Context context) throws Exception {
        w = (f139x + 21) % 128;
        byte[] bArrC = d.c(context);
        Object[] objArr = new Object[1];
        E(20 - (Process.myPid() >> 22), (char) (Process.myPid() >> 22), Color.red(0), objArr);
        String string = UUID.nameUUIDFromBytes(bn.d(bArrC, ((String) objArr[0]).intern())).toString();
        int i2 = w + 105;
        f139x = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static String o(Context context) throws Exception {
        int i2 = w + 81;
        f139x = i2 % 128;
        if (i2 % 2 == 0) {
            byte[] bArrC = d.c(context);
            Object[] objArr = new Object[1];
            E(77 / TextUtils.lastIndexOf("", GMTDateParser.SECONDS, 0, 0), (char) KeyEvent.getDeadChar(1, 1), ViewConfiguration.getTapTimeout() + 78, objArr);
            return bn.b(bArrC, ((String) objArr[0]).intern()).substring(1, 64);
        }
        byte[] bArrC2 = d.c(context);
        Object[] objArr2 = new Object[1];
        E(19 - TextUtils.lastIndexOf("", '0', 0, 0), (char) KeyEvent.getDeadChar(0, 0), ViewConfiguration.getTapTimeout() >> 16, objArr2);
        return bn.b(bArrC2, ((String) objArr2[0]).intern()).substring(0, 16);
    }

    static SharedPreferences g(Context context) {
        int i2 = (f139x + 9) % 128;
        w = i2;
        if (s == null) {
            int i3 = i2 + 23;
            f139x = i3 % 128;
            if (i3 % 2 != 0) {
                if (!q && Looper.myLooper() == Looper.getMainLooper()) {
                    throw new AssertionError();
                }
                s = context.getSharedPreferences("zoom.sdk.settings", 0);
            } else {
                throw null;
            }
        }
        return s;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        Context context = (Context) objArr[0];
        w = (f139x + 73) % 128;
        SharedPreferences.Editor editorEdit = g(context).edit();
        editorEdit.putInt(as.T, ((Integer) e(new Object[]{context}, 922074868, -922074866, ft.c(), ft.c(), ft.c(), ft.c())).intValue() + 1);
        editorEdit.apply();
        int i2 = f139x + 51;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x001b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object a(java.lang.Object[] r4) {
        /*
            java.lang.String r0 = ""
            r1 = 0
            r4 = r4[r1]
            java.lang.String r4 = (java.lang.String) r4
            int r2 = com.facetec.sdk.bj.w
            int r2 = r2 + 17
            int r3 = r2 % 128
            com.facetec.sdk.bj.f139x = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L19
            r2 = 57
            int r2 = r2 / r1
            if (r4 == 0) goto L56
            goto L1b
        L19:
            if (r4 == 0) goto L56
        L1b:
            java.lang.String r2 = "-----BEGIN PUBLIC KEY-----\n"
            java.lang.String r2 = r4.replace(r2, r0)     // Catch: java.lang.Exception -> L56
            java.lang.String r3 = "-----END PUBLIC KEY-----"
            java.lang.String r0 = r2.replace(r3, r0)     // Catch: java.lang.Exception -> L56
            byte[] r0 = android.util.Base64.decode(r0, r1)     // Catch: java.lang.Exception -> L56
            java.lang.String r2 = "RSA"
            java.security.KeyFactory r2 = java.security.KeyFactory.getInstance(r2)     // Catch: java.lang.Exception -> L56
            java.security.spec.X509EncodedKeySpec r3 = new java.security.spec.X509EncodedKeySpec     // Catch: java.lang.Exception -> L56
            r3.<init>(r0)     // Catch: java.lang.Exception -> L56
            java.security.PublicKey r0 = r2.generatePublic(r3)     // Catch: java.lang.Exception -> L56
            java.security.interfaces.RSAPublicKey r0 = (java.security.interfaces.RSAPublicKey) r0     // Catch: java.lang.Exception -> L56
            java.lang.String r4 = r4.trim()     // Catch: java.lang.Exception -> L56
            com.facetec.sdk.bj.f138o = r4     // Catch: java.lang.Exception -> L56
            int r4 = com.facetec.sdk.bj.w
            int r4 = r4 + 81
            int r0 = r4 % 128
            com.facetec.sdk.bj.f139x = r0
            int r4 = r4 % 2
            if (r4 == 0) goto L54
            r4 = 1
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        L54:
            r4 = 0
            throw r4
        L56:
            int r4 = com.facetec.sdk.bj.w
            int r4 = r4 + 47
            int r4 = r4 % 128
            com.facetec.sdk.bj.f139x = r4
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bj.a(java.lang.Object[]):java.lang.Object");
    }

    static void d(JSONObject jSONObject) {
        w = (f139x + 119) % 128;
        if (!jSONObject.has("dGVULgo:UY%BjRq4N@@~4(9Bp1)GZ1+{")) {
            h = jSONObject;
            return;
        }
        f139x = (w + 61) % 128;
        try {
            by.d(jSONObject.getString("dGVULgo:UY%BjRq4N@@~4(9Bp1)GZ1+{"));
        } catch (JSONException unused) {
        }
    }

    static void g() {
        int i2 = f139x + 11;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 46 / 0;
            if (!n) {
                return;
            }
        } else if (!n) {
            return;
        }
        at.d("***********************************************************************************************************************************");
        at.d("* FaceTec SDK Code Integration PROBLEM Detected.                                                                                  *");
        at.d("* Your App Code is creating a new FaceTecSession in the Initialization Completion Callback.                                       *");
        at.d("* This will cause User Experience Issues and is not recommended. Please see the FaceTec Developer Documentation for more details. *");
        at.d("***********************************************************************************************************************************");
        f139x = (w + 39) % 128;
    }

    private static void b(String str) {
        f139x = (w + 31) % 128;
        if (g == c.VALIDATED) {
            return;
        }
        at.d("***********************************************************************************************************************************");
        StringBuilder sb = new StringBuilder("* WARNING: ");
        sb.append(str);
        sb.append(" called in incorrect and unsupported fashion. Any usage outside the following conditions will cause unpredictable and undesirable results: *");
        at.d(sb.toString());
        StringBuilder sb2 = new StringBuilder("* 1. ");
        sb2.append(str);
        sb2.append(" MUST BE called after the successful initialization. Calling this API at any other time is not supported and will not function properly. *");
        at.d(sb2.toString());
        StringBuilder sb3 = new StringBuilder("* 2. ");
        sb3.append(str);
        sb3.append(" CANNOT called when a FaceTecSession is already in progress.                                                  *");
        at.d(sb3.toString());
        at.d("***********************************************************************************************************************************");
        int i2 = f139x + 69;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 99 / 0;
        }
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        f139x = (w + 41) % 128;
        at.d("***********************************************************************************************************************************");
        at.d("* WARNING: You are using DEVELOPMENT-ONLY Keys. *");
        at.d("* Development Keys should only be used while you are familiarizing yourself with Device SDK functionality or if you do not yet have a commercial agreement with FaceTec. *");
        at.d("* This Key IS NOT supported for Production Environments. *");
        at.d("* If you have a commercial agreement with FaceTec, you should be using Production SDK Encryption Keys, even if you are still Developing your Application. *");
        at.d("* Please use initializeInProductionMode if you are deploying this for use in a Real App with Real Users. *");
        at.d("* Please review https://dev.facetec.com/keys#key-types *");
        at.d("***********************************************************************************************************************************");
        int i2 = w + 117;
        f139x = i2 % 128;
        if (i2 % 2 != 0) {
            return null;
        }
        throw null;
    }

    static void h() {
        int i2 = f139x + 93;
        w = i2 % 128;
        if (i2 % 2 != 0) {
            at.d("***********************************************************************************************************************************");
            at.d("* WARNING: You are using initializeInDevelopmentMode with a PRODUCTION Key. *");
            at.d("* Please use initializeInProductionMode, even if you are still Developing your Application. *");
            at.d("* Please review https://dev.facetec.com/keys#key-types *");
            at.d("***********************************************************************************************************************************");
            int i3 = 69 / 0;
            return;
        }
        at.d("***********************************************************************************************************************************");
        at.d("* WARNING: You are using initializeInDevelopmentMode with a PRODUCTION Key. *");
        at.d("* Please use initializeInProductionMode, even if you are still Developing your Application. *");
        at.d("* Please review https://dev.facetec.com/keys#key-types *");
        at.d("***********************************************************************************************************************************");
    }

    public static /* synthetic */ Object e(Object[] objArr, int i2, int i3, int i4, int i5, int i6, int i7) throws Throwable {
        String strD;
        String string;
        int i8 = ~i3;
        int i9 = ~i2;
        int i10 = ~i6;
        int i11 = (~(i8 | i6)) | (~(i9 | i10 | i3));
        int i12 = (~(i6 | i9 | i3)) | (~(i10 | i8));
        int i13 = ~(i8 | i9);
        int i14 = i2 + i3 + i7 + (762713021 * i4) + (1579510587 * i5);
        int i15 = i14 * i14;
        int i16 = ((i2 * (-1364308824)) - 1074288667) + ((-1364308824) * i3) + (i11 * 659) + (i12 * 659) + (i13 * 659) + ((-1364308165) * i7) + ((-893132913) * i4) + (986770329 * i5) + ((-1162149888) * i15);
        switch (((i2 * (-1846875272)) - 1480523776) + (i3 * (-1846875272)) + (i11 * (-1613556599)) + (i12 * (-1613556599)) + (i13 * (-1613556599)) + (i7 * 834535424) + (i4 * (-750387200)) + (i5 * (-523632640)) + (i15 * (-1971257344)) + (i16 * i16 * (-1529413632))) {
            case 1:
                return d(objArr);
            case 2:
                Context context = (Context) objArr[0];
                f139x = (w + 53) % 128;
                int i17 = g(context).getInt(as.T, 0);
                f139x = (w + 51) % 128;
                return Integer.valueOf(i17);
            case 3:
                return a(objArr);
            case 4:
                return c(objArr);
            case 5:
                String str = (String) objArr[0];
                int i18 = w + 51;
                f139x = i18 % 128;
                if (i18 % 2 != 0 ? (strD = d(null, true)) == null : (strD = d(null, false)) == null) {
                    strD = Global.UNDERSCORE;
                }
                if (f != null) {
                    StringBuilder sb = new StringBuilder("facetec|sdk|android|");
                    sb.append(f);
                    sb.append("|");
                    sb.append(e);
                    sb.append("|");
                    sb.append(strD);
                    sb.append("|");
                    sb.append(Build.MODEL);
                    sb.append("|");
                    sb.append(FaceTecSDK.version());
                    sb.append("|");
                    sb.append(Locale.getDefault());
                    sb.append("|");
                    sb.append(Locale.getDefault().getLanguage());
                    sb.append("|");
                    sb.append(str);
                    string = sb.toString();
                } else {
                    f139x = (w + 113) % 128;
                    string = "";
                }
                return string;
            case 6:
                return b(objArr);
            case 7:
                int i19 = (f139x + 59) % 128;
                w = i19;
                String str2 = f138o;
                f139x = (i19 + 29) % 128;
                return str2;
            case 8:
                return e(objArr);
            default:
                f139x = (w + 55) % 128;
                cq.e();
                w = (f139x + 53) % 128;
                return null;
        }
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        int i2 = w + 123;
        f139x = i2 % 128;
        if (i2 % 2 != 0) {
            t = new char[]{27773, 21033, 4273, 54937, 38158, 23362, 6614, 57223, 40547, 23784, 658, 49496, 34617, 17891, 2952, 51813, 35042, 20136, 3393, 62241};
            r = 6613654481335046739L;
            return null;
        }
        t = new char[]{27773, 21033, 4273, 54937, 38158, 23362, 6614, 57223, 40547, 23784, 658, 49496, 34617, 17891, 2952, 51813, 35042, 20136, 3393, 62241};
        r = 6613654481335046739L;
        int i3 = 19 / 0;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void z(int r6, short r7, short r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.facetec.sdk.bj.v
            int r6 = 1877 - r6
            int r7 = 582 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto Lf
            r8 = r6
            r4 = r7
            r3 = r2
            goto L28
        Lf:
            int r8 = r8 + 44
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            int r8 = r8 + 1
            r4 = r0[r8]
        L28:
            int r4 = -r4
            int r6 = r6 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bj.z(int, short, short, java.lang.Object[]):void");
    }

    static void l() {
        byte[] bArr = new byte[2098];
        System.arraycopy(")ê\u0098³ü\u0005ù\u0007ÿû\u0006ÿú\u0007ÿù\bÿø\tÿ÷\nÿö\u000bÿõ\fÿô\rÿü\u0001\u0004ÿü\u0000\u0005ÿüÿ\u0006ÿüþ\u0007ÿüý\bÿüü\tÿüû\nÿüú\u000bÿüù\fÿüü\tó\rÿüø\rû\u0001\u0004ÿû\u0002\u0004û\u0000\u0005û\u0000\u0005ÿû\u0001\u0005û\u0001\u0004ÿû\u0000\u0006ÿûÿ\u0007ÿûþ\bÿûý\tÿûü\nÿûû\u000bÿûú\fÿûù\rÿú\u0003\u0004ÿú\u0002\u0005ÿú\u0001\u0006ÿú\u0000\u0007ÿúÿ\bÿúþ\tû\u0001\u0004ÿúý\nû\u0000\u0005û\u0000\u0005ÿû\u0001\u0005û\u0001\u0004ûþ\u0007ù\u0007ÿúü\u000bÿúû\fûý\bÿúú\rÿù\u0004\u0004ÿù\u0003\u0005ÿù\u0002\u0006ÿù\u0001\u0007ÿù\u0000\bÿùÿ\tÿùþ\nÿûù\rûû\nûú\u000bÿúü\u000bÿùý\u000bû\u0001\u0004ÿùü\fÿùû\rÿø\u0005\u0004ÿø\u0004\u0005ûù\fÿø\u0003\u0006ÿø\u0002\u0007ûø\rÿø\u0001\bû\u0001\u0004ÿø\u0000\tû\u0000\u0005û\u0000\u0005ÿû\u0001\u0005û\u0001\u0004ú\u0002\u0004ÿúü\u000bÿøÿ\nû\u0001\u0004ÿøþ\u000bÿø\u0002\u0007ûø\rÿøý\fú\u0001\u0005ú\u0001\u0005ú\u0000\u0006ÿøü\rúÿ\u0007ÿøý\fúÿ\u0007ÿøý\fú\u0001\u0005úþ\bÿø\u0001\bÿ÷\u0006\u0004úý\túü\núû\u000bÿ÷\u0005\u0005úù\rÿ÷\u0004\u0006ÿ÷\u0003\u0007ÿ÷\u0002\bÿ÷\u0002\bÿ÷\u0006\u0004ù\u0003\u0004ù\u0002\u0005ù\u0001\u0006úû\u000bÿ÷\u0005\u0005úù\rÿ÷\u0001\tÿ÷\u0000\nÿ÷ÿ\u000bù\u0000\u0007ù\u0000\u0007ùÿ\bûø\rÿø\u0001\bÿ÷\u0006\u0004ùþ\tù\u0001\u0006úû\u000bÿ÷\u0005\u0005ú\u0001\u0005úû\u000bÿ÷þ\fÿ÷ý\rÿö\u0007\u0004ÿö\u0007\u0004ÿ÷\u0006\u0004ùý\nùü\u000bùû\fù\u0001\u0006úû\u000bÿ÷\u0005\u0005ú\u0001\u0005úû\u000bÿö\u0006\u0005ÿö\u0005\u0006ÿö\u0004\u0007ÿö\u0004\u0007ÿö\u0003\bø\u0004\u0004ÿö\u0002\tø\u0003\u0005ÿö\u0002\tÿö\u0001\nûú\u000bÿö\u0000\u000bù\u0007ÿö\u0000\u000bÿöÿ\fù\u0007ÿöþ\rûú\u000bÿöþ\të\u00153Â\u000bó\u00079Ûß\u0002\tû\u0007\u0003\u0004\u0003õ\të\u00153Â\u000bó\u00079åÛú\u000fþ\u0002ó\u0015õ÷\u0010\u0016éûú\u001eõõ÷\u0010\të\u00153Â\u000bó\u00079ÜÝ\u0007ú\u000bü\b Í\u0015þõü\u000bú\u0001\të\u00153¹\u0001\u000bý>Ù\u0000\f\u0005\u0011ó\nõ\u0002\u0018\u0000\f\u0005ó\nò\u0003\u0006\u00056Ëô\u0001ú\u000f÷úFëÔ\u0001ú\u000fí\u0004\u0002ñ$ïþø\nú\u0002\u0017íô\bô\u0001ú\u0013øûû\të\u00153Â\u000bó\u00079ëÛ\u0007ï\u001fîôü\u0010÷\u000bþü\u0005ûú\u000bÿû\u0006ÿú\u0007ÿù\bÿø\tÿ÷\nÿö\u000bø\u0002\u0006ÿõ\fÿô\rø\u0001\u0007ÿü\u0001\u0004ÿü\u0000\u0005ÿüÿ\u0006ø\u0000\bÿõ\fÿô\ró\rÿüþ\u0007øÿ\tÿüý\bÿüü\tÿüû\nû\u0001\u0004ÿüú\u000bÿüù\fÿüø\rÿû\u0002\u0004øþ\nøý\u000bÿû\u0001\u0005ÿû\u0000\u0006ûø\rÿûÿ\u0007û\u0001\u0004ûþ\u0007ûú\u000bÿõ\fÿûþ\bû\u0001\u0004ÿûý\tÿû\u0000\u0006ûø\rÿô\røü\fúû\u000bûø\rÿûü\nú\u0001\u0005úù\rûø\rÿûþ\bÿûû\u000bøû\rùü\u000b÷\u0005\u0004ÿûú\fú\u0001\u0005úû\u000bÿûù\rÿú\u0003\u0004ÿú\u0002\u0005ÿú\u0001\u0006øþ\nøý\u000bÿú\u0000\u0007ÿû\u0000\u0006ûø\r÷\u0004\u0005ûø\rÿûÿ\u0007ÿúÿ\b÷\u0003\u0006ùü\u000bùû\f÷\u0002\u0007ÿúþ\tú\u0001\u0005úû\u000bÿúý\nÿúü\u000bÿúû\fù\u0007ÿû\u0006ÿú\u0007ÿù\bÿúú\rÿù\u0004\u0004ÿù\u0003\u0005ÿûû\u000b÷\u0001\b÷\u0002\u0007ÿûú\fú\u0001\u0005úû\u000bÿù\u0002\u0006ÿù\u0001\u0007ÿù\u0000\bû\u0001\u0004÷\u0000\tÿõ\fÿô\rÿùÿ\t÷ÿ\nÿùþ\n÷þ\u000bÿùþ\nÿùý\u000b÷ý\fÿùü\f÷ü\rÿùü\fÿùû\rù\u0007ÿø\u0005\u0004ûú\u000bÿø\u0005\u0004ÿø\u0004\u0005ö\u0006\u0004ÿø\u0003\u0006ö\u0005\u0005ÿø\u0003\u0006ÿø\u0002\u0007ö\u0006\u0004ÿø\u0001\bö\u0004\u0006ÿø\u0001ü\u0005ö\u0002\bûý\bÿû\u0006ÿú\u0007ÿù\bú\u0001\u0005úþ\bÿø\túÿ\u0007ÿ÷\nÿö\u000bö\u0001\tù\u0002\u0005ù\u0001\u0006úû\u000bÿõ\fú\u0001\u0005úû\u000bÿô\rÿü\u0001\u0004ÿü\u0000\u0005ÿüÿ\u0006úÿ\u0007ö\u0000\nöÿ\u000bÿ÷\nÿö\u000böþ\fùü\u000bùû\fù\u0001\u0006úû\u000bÿõ\fú\u0001\u0005úû\u000bÿüþ\u0007ÿüý\bÿüü\tÿüü\tÿüû\n÷þ\u000bÿüú\u000böý\rÿüúü\u0005û\u0001\u0004øý\u000bÿû\u0006ÿú\u0007ÿù\bÿø\tÿ÷\nÿö\u000bÿõ\fÿô\rõ\u0007\u0004õ\u0006\u0005ÿü\u0001\u0004ÿü\u0000\u0005û\u0001\u0004ûý\bÿüÿ\u0006õ\u0005\u0006ù\u0007ÿüþ\u0007ÿüý\bÿüü\tÿõ\fõ\u0005\u0006ûú\u000bÿüþ\u0007ÿüû\nú\u0001\u0005úþ\bÿüú\u000búÿ\u0007ÿüù\fúÿ\u0007ÿüù\fÿüø\rõ\u0004\u0007úü\núû\u000bÿû\u0002\u0004ú\u0001\u0005úû\u000bÿû\u0001\u0005ÿû\u0000\u0006ÿûÿ\u0007ÿûÿ\u0007ÿûþ\bõ\u0003\bõ\u0002\túû\u000bÿûý\túù\rÿûü\nÿûû\u000bÿûú\fÿûú\të\u00153Â\u000bó\u00079ìÓ\u0000\u0003\u0007\u0004ó\u0005õù\u000eü\u0005ÿû\u0006ÿú\u0007ÿù\bÿø\tÿ÷\nÿö\u000bÿõ\fÿô\rÿü\u0001\u0004ÿø\tÿü\u0000\u0005ÿüÿ\u0006û\u0001\u0004ÿüþ\u0007û\u0001\u0004ÿüý\bû\u0001\u0004ÿüü\tõ\u0001\nûú\u000bÿüû\nõ\u0001\nÿüú\u000bûø\rÿüù\fÿüø\rûø\rÿû\u0002\u0004ÿüø\rûø\rÿû\u0001\u0005øü\fúû\u000bûø\rÿû\u0000\u0006úÿ\u0007ÿûÿ\u0007ÿûþ\bõ\u0000\u000bùü\u000bùû\fù\u0001\u0006úû\u000bÿûý\tú\u0001\u0005úû\u000bÿûü\nÿûû\u000bÿûú\fÿüÿ\u0006ÿû\u0006õÿ\fûø\rÿûù\rÿú\u0003\u0004ÿú\u0002\u0005ÿûþ\bõþ\rúü\núû\u000bÿûý\túù\rÿú\u0001\u0006ÿú\u0000\u0007ÿúÿ\bÿúÿ\bÿúþ\tûú\u000bÿúý\nù\u0007ÿúý\nÿúü\u000bûú\u000bÿúû\fù\u0007ÿúûó\nò\u0003\u0006\u00056¿üEâÝ\u0000ÿ\u000bó\u0002ñ'ìøû\"Ý\u0000ÿ\u000bó\u0002ñ ìö\r\u0004ý\të\u00153Â\u000bó\u00079Úìö\r\u0004ýî\u0003\u0000\r÷ú ìö\r\u0004ý\të\u00153Â\u000bó\u00079íÎ\u0000\u000eóþ\u000bú\u0001)Ó\u0000\u0003ýü\u0005ÿû\u0006ÿú\u0007ÿù\bÿø\tÿ÷\nÿö\u000bÿõ\fû\u0000\u0005ÿô\rÿü\u0001\u0004ÿü\u0000\u0005ÿüÿ\u0006ÿüþ\u0007ûø\rÿüý\bú\u0001\u0005úù\rûø\rÿüü\túÿ\u0007ÿ÷\nÿüû\nô\b\u0004÷\u0002\u0007ÿüú\u000bú\u0001\u0005úû\u000bÿüù\fÿüø\rÿû\u0002\u0004ÿû\u0001\u0005úÿ\u0007ô\u0007\u0005ô\u0006\u0006ûø\rÿ÷\nÿû\u0000\u0006ô\u0005\u0007ùü\u000bõ\u0002\túû\u000bÿûÿ\u0007ú\u0001\u0005úû\u000bÿûþ\bÿûý\tÿûü\nÿû\u0001\u0005ÿû\u0006û\u0000\u0005ô\u0004\bûø\rÿûû\u000bÿù\bÿø\tÿûú\fù\u0007ÿûù\rûú\u000bÿûù\rÿú\u0003\u0004ô\u0003\tÿú\u0002\u0005ô\u0002\nÿú\u0002".getBytes("ISO-8859-1"), 0, bArr, 0, 2098);
        v = bArr;
        B = 242;
    }

    static void j() throws Throwable {
        e(new Object[0], 132137849, -132137843, ft.c(), ft.c(), ft.c(), ft.c());
    }

    public static /* synthetic */ void m() throws Throwable {
        e(new Object[0], -56583888, 56583888, ft.c(), ft.c(), ft.c(), ft.c());
    }

    static void i() throws Throwable {
        e(new Object[0], -1577827314, 1577827315, ft.c(), ft.c(), ft.c(), ft.c());
    }

    private static boolean c(String str) {
        return ((Boolean) e(new Object[]{str}, -770740723, 770740726, ft.c(), ft.c(), ft.c(), ft.c())).booleanValue();
    }

    static String b() {
        return (String) e(new Object[0], -1475193129, 1475193136, ft.c(), ft.c(), ft.c(), ft.c());
    }

    private static void n(Context context) throws Throwable {
        e(new Object[]{context}, 340781284, -340781280, ft.c(), ft.c(), ft.c(), ft.c());
    }

    static int j(Context context) {
        return ((Integer) e(new Object[]{context}, 922074868, -922074866, ft.c(), ft.c(), ft.c(), ft.c())).intValue();
    }

    static String a(String str) {
        return (String) e(new Object[]{str}, -1029329835, 1029329840, ft.c(), ft.c(), ft.c(), ft.c());
    }

    static FaceTecSDKStatus e(Context context) {
        return (FaceTecSDKStatus) e(new Object[]{context}, -1332564622, 1332564630, ft.c(), ft.c(), ft.c(), ft.c());
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void a() throws Throwable {
        int i2;
        Object objB;
        int iC;
        dq dqVar = new dq();
        byte[] bArr = v;
        short s2 = bArr[38];
        Object[] objArr = new Object[1];
        z(s2, (short) (s2 | 361), bArr[34], objArr);
        int i3 = 0;
        String str = (String) objArr[0];
        short s3 = (short) 1293;
        Object[] objArr2 = new Object[1];
        z(s3, (short) 581, bArr[38], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            short s4 = (short) 566;
            char c2 = 666;
            Object[] objArr4 = new Object[1];
            z(s3, s4, bArr[666], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            z((short) (B | 1036), (short) 577, (byte) (-bArr[662]), objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            z(s3, s4, bArr[666], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i4 = 0;
            while (i4 < objArr7.length) {
                Object[] objArr8 = new Object[1];
                objArr8[i3] = objArr7[i4];
                short s5 = (short) (B | 1032);
                short s6 = (short) 565;
                byte[] bArr2 = v;
                Object[] objArr9 = new Object[1];
                z(s5, s6, bArr2[c2], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[i3]);
                Object[] objArr10 = new Object[1];
                z((short) 1258, (short) 575, (byte) 74, objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                z(s3, s4, bArr2[666], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                z(s5, s6, bArr2[666], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                z((short) 1252, (short) 574, (byte) (bArr2[666] - 1), objArr13);
                iArr[i4] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i4++;
                i3 = 0;
                c2 = 666;
            }
            while (true) {
                int i5 = i3 + 1;
                try {
                } catch (Throwable th) {
                    if (i3 >= 33 && i3 < 37) {
                        i2 = 31;
                    } else {
                        if (i3 < 50 || i3 >= 56) {
                            throw th;
                        }
                        i2 = 48;
                    }
                    i3 = i2;
                    dqVar.j = th;
                    dqVar.a(63);
                }
                switch (dqVar.a(iArr[i3])) {
                    case -31:
                        i3 = 61;
                        break;
                    case -30:
                        dqVar.a(39);
                        int i6 = dqVar.b;
                        if (i6 != 10 && i6 == 58) {
                            i5 = 32;
                        } else {
                            i3 = 20;
                        }
                        break;
                    case -29:
                        i3 = 56;
                        break;
                    case -28:
                        dqVar.a(39);
                        int i7 = dqVar.b;
                        if (i7 != 0 && i7 == 1) {
                            i3 = 1;
                        }
                        i5 = 49;
                        break;
                    case -27:
                        dqVar.a(28);
                        if (dqVar.b == 0) {
                            i5 = 55;
                        }
                        break;
                    case -26:
                        i3 = 57;
                        break;
                    case -25:
                        i3 = 59;
                        break;
                    case -24:
                        dqVar.a(5);
                        if (dqVar.b == 0) {
                            i5 = 47;
                        }
                        break;
                    case -23:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(2);
                        w = dqVar.b;
                        break;
                    case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                        iC = f139x;
                        dqVar.e = iC;
                        dqVar.a(4);
                        break;
                    case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                        dqVar.a(8);
                        throw ((Throwable) dqVar.f);
                    case -20:
                        i3 = 62;
                        break;
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        i3 = 64;
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        dqVar.a(28);
                        if (dqVar.b == 0) {
                            i5 = 30;
                        }
                        break;
                    case -17:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(2);
                        f139x = dqVar.b;
                        break;
                    case -16:
                        iC = w;
                        dqVar.e = iC;
                        dqVar.a(4);
                        break;
                    case -15:
                        i3 = 37;
                        break;
                    case -14:
                        i3 = 22;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        objB = dk.b((Runnable) dqVar.f);
                        dqVar.j = objB;
                        dqVar.a(6);
                        break;
                    case -12:
                        objB = new Runnable() { // from class: com.facetec.sdk.bj$$ExternalSyntheticLambda7
                            @Override // java.lang.Runnable
                            public final void run() {
                                bj.q();
                            }
                        };
                        dqVar.j = objB;
                        dqVar.a(6);
                        break;
                    case -11:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        k = (e) dqVar.f;
                        break;
                    case -10:
                        objB = e.NONE;
                        dqVar.j = objB;
                        dqVar.a(6);
                        break;
                    case -9:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        e = (String) dqVar.f;
                        break;
                    case -8:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        g = (c) dqVar.f;
                        break;
                    case -7:
                        objB = c.NEVER_VALIDATED;
                        dqVar.j = objB;
                        dqVar.a(6);
                        break;
                    case -6:
                        return;
                    case -5:
                        i3 = 6;
                        break;
                    case -4:
                        i3 = 5;
                        break;
                    case -3:
                        dqVar.a(28);
                        i3 = dqVar.b != 0 ? i5 : 4;
                        break;
                    case -2:
                        iC = cq.c();
                        dqVar.e = iC;
                        dqVar.a(4);
                        break;
                    case -1:
                        i3 = 16;
                        break;
                    default:
                        break;
                }
            }
            throw th;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:294:0x0285 A[Catch: all -> 0x03f1, TryCatch #0 {all -> 0x03f1, blocks: (B:283:0x026e, B:310:0x0336, B:292:0x027f, B:294:0x0285, B:295:0x0286, B:296:0x0287, B:297:0x0294, B:298:0x0295, B:299:0x02aa, B:300:0x02bf, B:301:0x02d4, B:305:0x02ee, B:306:0x02f4, B:307:0x030a, B:308:0x0315, B:309:0x032b, B:314:0x0344, B:315:0x0351, B:316:0x0363, B:321:0x0382, B:326:0x03a1, B:331:0x03bf, B:336:0x03da), top: B:359:0x0295 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0286 A[Catch: all -> 0x03f1, TryCatch #0 {all -> 0x03f1, blocks: (B:283:0x026e, B:310:0x0336, B:292:0x027f, B:294:0x0285, B:295:0x0286, B:296:0x0287, B:297:0x0294, B:298:0x0295, B:299:0x02aa, B:300:0x02bf, B:301:0x02d4, B:305:0x02ee, B:306:0x02f4, B:307:0x030a, B:308:0x0315, B:309:0x032b, B:314:0x0344, B:315:0x0351, B:316:0x0363, B:321:0x0382, B:326:0x03a1, B:331:0x03bf, B:336:0x03da), top: B:359:0x0295 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void i(android.content.Context r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1136
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bj.i(android.content.Context):void");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:115:0x0135. Please report as an issue. */
    private static void c(Context context, String str, String str2, FaceTecSDK.InitializeCallback initializeCallback) throws Throwable {
        int i2;
        Object obj;
        Object bVar;
        dq dqVar = new dq(context, str, str2, initializeCallback);
        byte[] bArr = v;
        Object[] objArr = new Object[1];
        z((short) 557, (short) 393, bArr[34], objArr);
        char c2 = 0;
        String str3 = (String) objArr[0];
        short s2 = (short) 1293;
        Object[] objArr2 = new Object[1];
        z(s2, (short) 581, bArr[38], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            short s3 = (short) 566;
            char c3 = 666;
            Object[] objArr4 = new Object[1];
            z(s2, s3, bArr[666], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            short s4 = (short) 577;
            Object[] objArr5 = new Object[1];
            z((short) (B | 1036), s4, (byte) (-bArr[662]), objArr5);
            String str4 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            z(s2, s3, bArr[666], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str4, Class.forName((String) objArr6[0])).invoke(str3, objArr3);
            int[] iArr = new int[objArr7.length];
            int i3 = 0;
            while (i3 < objArr7.length) {
                Object[] objArr8 = new Object[1];
                objArr8[c2] = objArr7[i3];
                short s5 = (short) (B | 1032);
                short s6 = (short) 565;
                byte[] bArr2 = v;
                Object[] objArr9 = new Object[1];
                z(s5, s6, bArr2[c3], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[c2]);
                Object[] objArr10 = objArr7;
                Object[] objArr11 = new Object[1];
                z((short) 1258, (short) 575, (byte) 74, objArr11);
                String str5 = (String) objArr11[0];
                Object[] objArr12 = new Object[1];
                z(s2, s3, bArr2[666], objArr12);
                Object objInvoke = cls2.getMethod(str5, Class.forName((String) objArr12[0])).invoke(null, objArr8);
                Object[] objArr13 = new Object[1];
                z(s5, s6, bArr2[666], objArr13);
                Class<?> cls3 = Class.forName((String) objArr13[0]);
                Object[] objArr14 = new Object[1];
                z((short) 1252, (short) 574, (byte) (bArr2[666] - 1), objArr14);
                iArr[i3] = ((Integer) cls3.getMethod((String) objArr14[0], null).invoke(objInvoke, null)).intValue();
                i3++;
                objArr7 = objArr10;
                c2 = 0;
                c3 = 666;
            }
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                int i6 = 6;
                switch (dqVar.a(iArr[i4])) {
                    case -28:
                        i5 = 31;
                        break;
                    case -27:
                        i5 = 55;
                        break;
                    case -26:
                        dqVar.a(5);
                        if (dqVar.b == 0) {
                            i5 = 54;
                        }
                        break;
                    case -25:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(2);
                        w = dqVar.b;
                        break;
                    case -24:
                        i2 = f139x;
                        dqVar.e = i2;
                        i6 = 4;
                        dqVar.a(i6);
                        break;
                    case -23:
                        i5 = 33;
                        break;
                    case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                        i5 = 45;
                        break;
                    case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                        dqVar.a(28);
                        if (dqVar.b == 0) {
                            i5 = 44;
                        }
                        break;
                    case -20:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(2);
                        f139x = dqVar.b;
                        break;
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        i2 = w;
                        dqVar.e = i2;
                        i6 = 4;
                        dqVar.a(i6);
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        break;
                    case -17:
                        i4 = 1;
                        break;
                    case -16:
                        i5 = 46;
                        break;
                    case -15:
                        obj = c.REJECTED;
                        dqVar.j = obj;
                        dqVar.a(i6);
                        break;
                    case -14:
                        i5 = 35;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        dqVar.e = 3;
                        dqVar.a(1);
                        dqVar.a(7);
                        Context context2 = (Context) dqVar.f;
                        dqVar.a(7);
                        FaceTecSDK.InitializeCallback initializeCallback2 = (FaceTecSDK.InitializeCallback) dqVar.f;
                        dqVar.a(2);
                        a(context2, initializeCallback2, dqVar.b != 0);
                        break;
                    case -12:
                        dqVar.e = 2;
                        dqVar.a(1);
                        dqVar.a(7);
                        Context context3 = (Context) dqVar.f;
                        dqVar.a(7);
                        d.c(context3, (d.b) dqVar.f);
                        break;
                    case -11:
                        dqVar.e = 2;
                        dqVar.a(1);
                        dqVar.a(7);
                        d.b bVar2 = (d.b) dqVar.f;
                        dqVar.a(7);
                        bVar2.a = (Boolean) dqVar.f;
                        break;
                    case -10:
                        Object[] objArr15 = new Object[1];
                        z((short) 369, (short) 565, v[666], objArr15);
                        Class<?> cls4 = Class.forName((String) objArr15[0]);
                        Object[] objArr16 = new Object[1];
                        z((short) 353, s4, (byte) 26, objArr16);
                        obj = cls4.getField((String) objArr16[0]).get(null);
                        dqVar.j = obj;
                        dqVar.a(i6);
                        break;
                    case -9:
                        bVar = new d.b();
                        dqVar.j = bVar;
                        dqVar.a(6);
                        break;
                    case -8:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        g = (c) dqVar.f;
                        break;
                    case -7:
                        bVar = c.VALIDATED;
                        dqVar.j = bVar;
                        dqVar.a(6);
                        break;
                    case -6:
                        i4 = 22;
                        break;
                    case -5:
                        i4 = 8;
                        break;
                    case -4:
                        dqVar.a(12);
                        i4 = dqVar.b != 0 ? i5 : 7;
                        break;
                    case -3:
                        bVar = ca.c.VALIDATED;
                        dqVar.j = bVar;
                        dqVar.a(6);
                        break;
                    case -2:
                        dqVar.e = 3;
                        dqVar.a(1);
                        dqVar.a(7);
                        Context context4 = (Context) dqVar.f;
                        dqVar.a(7);
                        String str6 = (String) dqVar.f;
                        dqVar.a(7);
                        bVar = ca.a(context4, str6, (String) dqVar.f);
                        dqVar.j = bVar;
                        dqVar.a(6);
                        break;
                    case -1:
                        i4 = 28;
                        break;
                    default:
                        break;
                }
                return;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    private static void c(Context context, FaceTecSDK.InitializeCallback initializeCallback) throws Throwable {
        dq dqVar = new dq(context, initializeCallback);
        byte[] bArr = v;
        Object[] objArr = new Object[1];
        z((short) LogSeverity.ALERT_VALUE, (short) 438, bArr[34], objArr);
        char c2 = 0;
        String str = (String) objArr[0];
        short s2 = (short) 1293;
        Object[] objArr2 = new Object[1];
        z(s2, (short) 581, bArr[38], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            short s3 = (short) 566;
            char c3 = 666;
            Object[] objArr4 = new Object[1];
            z(s2, s3, bArr[666], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            z((short) (B | 1036), (short) 577, (byte) (-bArr[662]), objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            z(s2, s3, bArr[666], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i2 = 0;
            while (i2 < objArr7.length) {
                Object[] objArr8 = new Object[1];
                objArr8[c2] = objArr7[i2];
                short s4 = (short) (B | 1032);
                short s5 = (short) 565;
                byte[] bArr2 = v;
                Object[] objArr9 = new Object[1];
                z(s4, s5, bArr2[c3], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[c2]);
                Object[] objArr10 = new Object[1];
                z((short) 1258, (short) 575, (byte) 74, objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                z(s2, s3, bArr2[666], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                z(s4, s5, bArr2[666], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                z((short) 1252, (short) 574, (byte) (bArr2[666] - 1), objArr13);
                iArr[i2] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i2++;
                c3 = 666;
                c2 = 0;
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                try {
                } catch (Throwable th) {
                    th = th;
                }
                switch (dqVar.a(iArr[i3])) {
                    case -17:
                        i3 = 40;
                        break;
                    case -16:
                        dqVar.a(39);
                        int i5 = dqVar.b;
                        if (i5 != 16 && i5 == 87) {
                            i4 = 9;
                        } else {
                            i3 = 23;
                        }
                        break;
                    case -15:
                        i3 = 1;
                        break;
                    case -14:
                        i3 = 39;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        dqVar.a(5);
                        i3 = dqVar.b != 0 ? i4 : 38;
                        break;
                    case -12:
                        dqVar.a(8);
                        throw ((Throwable) dqVar.f);
                    case -11:
                        i3 = 41;
                        break;
                    case -10:
                        i3 = 43;
                        break;
                    case -9:
                        dqVar.a(5);
                        if (dqVar.b == 0) {
                            i4 = 21;
                        }
                        break;
                    case -8:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(2);
                        w = dqVar.b;
                        break;
                    case -7:
                        dqVar.e = f139x;
                        dqVar.a(4);
                        break;
                    case -6:
                        return;
                    case -5:
                        i3 = 27;
                        break;
                    case -4:
                        i3 = 11;
                        break;
                    case -3:
                        dqVar.e = 2;
                        dqVar.a(1);
                        dqVar.a(7);
                        Context context2 = (Context) dqVar.f;
                        dqVar.a(7);
                        aw.e eVar = (aw.e) dqVar.f;
                        Object[] objArr14 = new Object[2];
                        try {
                            objArr14[0] = context2;
                            objArr14[1] = eVar;
                            aw.b(objArr14, aw.a.b(), aw.a.b(), 232603451, -232603451, aw.a.b(), aw.a.b());
                        } catch (Throwable th2) {
                            th = th2;
                            if (i3 < 24 || i3 >= 27) {
                                throw th;
                            }
                            dqVar.j = th;
                            dqVar.a(63);
                            i3 = 22;
                        }
                        break;
                    case -2:
                        dqVar.e = 2;
                        dqVar.a(1);
                        dqVar.a(7);
                        final Context context3 = (Context) dqVar.f;
                        dqVar.a(7);
                        final FaceTecSDK.InitializeCallback initializeCallback2 = (FaceTecSDK.InitializeCallback) dqVar.f;
                        dqVar.j = new aw.e() { // from class: com.facetec.sdk.bj$$ExternalSyntheticLambda8
                            @Override // com.facetec.sdk.aw.e
                            public final void onCompletion(aw.a aVar, String str4) {
                                bj.d(context3, initializeCallback2, aVar, str4);
                            }
                        };
                        dqVar.a(6);
                        break;
                    case -1:
                        i3 = 6;
                        break;
                    default:
                        break;
                }
            }
        } catch (Throwable th3) {
            Throwable cause = th3.getCause();
            if (cause == null) {
                throw th3;
            }
            throw cause;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:270:0x0378, code lost:
    
        if (r0 == 76) goto L272;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0382 A[PHI: r0
      0x0382: PHI (r0v10 int) = 
      (r0v9 int)
      (r0v11 int)
      (r0v13 int)
      (r0v15 int)
      (r0v16 int)
      (r0v18 int)
      (r0v19 int)
      (r0v20 int)
      (r0v22 int)
      (r0v23 int)
      (r0v24 int)
      (r0v25 int)
      (r0v27 int)
      (r0v7 int)
      (r0v28 int)
      (r0v29 int)
      (r0v30 int)
      (r0v7 int)
      (r0v31 int)
      (r0v7 int)
      (r0v32 int)
      (r0v7 int)
      (r0v35 int)
      (r0v36 int)
      (r0v7 int)
      (r0v37 int)
      (r0v7 int)
      (r0v38 int)
      (r0v39 int)
      (r0v40 int)
      (r0v7 int)
      (r0v7 int)
      (r0v7 int)
      (r0v7 int)
      (r0v7 int)
      (r0v41 int)
      (r0v42 int)
      (r0v7 int)
      (r0v43 int)
      (r0v7 int)
      (r0v44 int)
      (r0v45 int)
      (r0v7 int)
      (r0v7 int)
      (r0v7 int)
      (r0v46 int)
      (r0v7 int)
     binds: [B:281:0x038d, B:274:0x0380, B:265:0x036a, B:263:0x0365, B:257:0x0354, B:256:0x0351, B:255:0x034e, B:252:0x0344, B:251:0x0341, B:250:0x033e, B:247:0x0334, B:272:0x037b, B:242:0x0325, B:240:0x031f, B:241:0x0321, B:238:0x0316, B:237:0x0312, B:235:0x030c, B:236:0x030e, B:230:0x02fa, B:231:0x02fc, B:228:0x02e7, B:221:0x0296, B:220:0x0292, B:218:0x028c, B:219:0x028e, B:216:0x0279, B:212:0x025a, B:208:0x020c, B:207:0x0208, B:205:0x0203, B:227:0x02e1, B:201:0x01da, B:199:0x01c7, B:198:0x01c2, B:193:0x01a8, B:192:0x01a4, B:190:0x019e, B:191:0x01a0, B:187:0x0193, B:182:0x0171, B:181:0x016d, B:179:0x0168, B:225:0x02d7, B:174:0x0156, B:169:0x0143, B:168:0x0141] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void d(android.content.Context r16, java.lang.String r17, java.lang.String r18, java.lang.String r19, com.facetec.sdk.FaceTecSDK.InitializeCallback r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1042
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bj.d(android.content.Context, java.lang.String, java.lang.String, java.lang.String, com.facetec.sdk.FaceTecSDK$InitializeCallback):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void c(Context context, String str, String str2, bk bkVar, FaceTecSDK.InitializeCallback initializeCallback) throws Throwable {
        Object objE;
        int iH;
        Object obj;
        Object obj2;
        int i2;
        Object obj3;
        Object objInvoke;
        Object string;
        int iEquals;
        dq dqVar = new dq(context, str, str2, bkVar, initializeCallback);
        byte[] bArr = v;
        Object[] objArr = new Object[1];
        z((short) 1874, bArr[38], bArr[34], objArr);
        char c2 = 0;
        String str3 = (String) objArr[0];
        short s2 = (short) 1293;
        Object[] objArr2 = new Object[1];
        z(s2, (short) 581, bArr[38], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            short s3 = (short) 566;
            char c3 = 666;
            Object[] objArr4 = new Object[1];
            z(s2, s3, bArr[666], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            z((short) (B | 1036), (short) 577, (byte) (-bArr[662]), objArr5);
            String str4 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            z(s2, s3, bArr[666], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str4, Class.forName((String) objArr6[0])).invoke(str3, objArr3);
            int[] iArr = new int[objArr7.length];
            int i3 = 0;
            while (i3 < objArr7.length) {
                Object[] objArr8 = new Object[1];
                objArr8[c2] = objArr7[i3];
                short s4 = (short) (B | 1032);
                short s5 = (short) 565;
                byte[] bArr2 = v;
                Object[] objArr9 = new Object[1];
                z(s4, s5, bArr2[c3], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[c2]);
                Object[] objArr10 = new Object[1];
                z((short) 1258, (short) 575, (byte) 74, objArr10);
                String str5 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                z(s2, s3, bArr2[666], objArr11);
                Object objInvoke2 = cls2.getMethod(str5, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                z(s4, s5, bArr2[666], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                z((short) 1252, (short) 574, (byte) (bArr2[666] - 1), objArr13);
                iArr[i3] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke2, null)).intValue();
                i3++;
                c2 = 0;
                c3 = 666;
            }
            int i4 = 0;
            while (true) {
                int i5 = i4 + 1;
                switch (dqVar.a(iArr[i4])) {
                    case -79:
                        i5 = 160;
                        break;
                    case -78:
                        dqVar.a(39);
                        i5 = dqVar.b != 0 ? 37 : 137;
                        break;
                    case -77:
                        i5 = 155;
                        break;
                    case -76:
                        dqVar.a(39);
                        int i6 = dqVar.b;
                        i5 = (i6 == 0 || i6 != 1) ? 66 : 101;
                        break;
                    case -75:
                        i5 = ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS;
                        break;
                    case -74:
                        dqVar.a(39);
                        i5 = dqVar.b != 26 ? 126 : 52;
                        break;
                    case -73:
                        i4 = 34;
                        break;
                    case -72:
                        i5 = 149;
                        break;
                    case -71:
                        dqVar.a(28);
                        if (dqVar.b == 0) {
                            i5 = 148;
                        }
                        break;
                    case -70:
                        i5 = 42;
                        break;
                    case -69:
                        i5 = 136;
                        break;
                    case -68:
                        dqVar.a(28);
                        if (dqVar.b == 0) {
                            i5 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                        }
                        break;
                    case -67:
                        i5 = 98;
                        break;
                    case -66:
                        i5 = 121;
                        break;
                    case -65:
                        dqVar.a(28);
                        if (dqVar.b == 0) {
                            i5 = 120;
                        }
                        break;
                    case -64:
                        i5 = 60;
                        break;
                    case -63:
                        i5 = 110;
                        break;
                    case -62:
                        dqVar.a(28);
                        if (dqVar.b == 0) {
                            i5 = 109;
                        }
                        break;
                    case -61:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(2);
                        f139x = dqVar.b;
                        break;
                    case -60:
                        iH = w;
                        dqVar.e = iH;
                        dqVar.a(4);
                        break;
                    case -59:
                        i4 = 1;
                        break;
                    case -58:
                        return;
                    case OFDOCR.OFDOCR_ERROR_ANALYSIS_TIMEOUT /* -57 */:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        final Context context2 = (Context) dqVar.f;
                        objE = new Runnable() { // from class: com.facetec.sdk.bj$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                bj.q(context2);
                            }
                        };
                        dqVar.j = objE;
                        dqVar.a(6);
                        break;
                    case OFDOCR.OFDOCR_ERROR_INIT_FAILURE /* -56 */:
                        i5 = 111;
                        break;
                    case -55:
                        objE = com.facetec.sdk.c.INIT_FAIL_DEVICE_NOT_SUPPORTED;
                        dqVar.j = objE;
                        dqVar.a(6);
                        break;
                    case OFDOCR.OFDOCR_ERROR_HEARTBEAT_NOT_INITIALIZED /* -54 */:
                        i5 = 85;
                        break;
                    case OFDOCR.OFDOCR_ERROR_INVALID_SIGNATURE /* -53 */:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        objE = dk.e((Runnable) dqVar.f);
                        dqVar.j = objE;
                        dqVar.a(6);
                        break;
                    case OFDOCR.OFDOCR_ERROR_MAX_IMAGE_ANALYSIS /* -52 */:
                        dqVar.e = 3;
                        dqVar.a(1);
                        dqVar.a(7);
                        final String str6 = (String) dqVar.f;
                        dqVar.a(7);
                        final Context context3 = (Context) dqVar.f;
                        dqVar.a(7);
                        final FaceTecSDK.InitializeCallback initializeCallback2 = (FaceTecSDK.InitializeCallback) dqVar.f;
                        dqVar.j = new Runnable() { // from class: com.facetec.sdk.bj$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                bj.b(str6, context3, initializeCallback2);
                            }
                        };
                        dqVar.a(6);
                        break;
                    case OFDOCR.OFDOCR_ERROR_FB_FAILURE_CLASSIFY /* -51 */:
                        i5 = 76;
                        break;
                    case OFDOCR.OFDOCR_ERROR_FB_FAILURE_DOWNLOAD_MODEL /* -50 */:
                        i5 = 71;
                        break;
                    case OFDOCR.OFDOCR_ERROR_SEND_OCRDATA_FAILURE /* -49 */:
                        dqVar.a(5);
                        if (dqVar.b == 0) {
                            i5 = 70;
                        }
                        break;
                    case OFDOCR.OFDOCR_ERROR_TEXT_DETECTOR_FAILURE /* -48 */:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        iH = h((Context) dqVar.f);
                        dqVar.e = iH;
                        dqVar.a(4);
                        break;
                    case -47:
                        i5 = 94;
                        break;
                    case OFDOCR.OFDOCR_ERROR_DISABLED /* -46 */:
                        objE = c.REJECTED;
                        dqVar.j = objE;
                        dqVar.a(6);
                        break;
                    case -45:
                        i5 = 156;
                        break;
                    case -44:
                        i5 = 158;
                        break;
                    case -43:
                        dqVar.a(15);
                        if (dqVar.b == 0) {
                            i5 = 59;
                        }
                        break;
                    case -42:
                        obj = e;
                        dqVar.j = obj;
                        dqVar.a(6);
                        break;
                    case -41:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        k = (e) dqVar.f;
                        break;
                    case -40:
                        obj = e.NETWORK;
                        dqVar.j = obj;
                        dqVar.a(6);
                        break;
                    case -39:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        e = (String) dqVar.f;
                        break;
                    case -38:
                        i5 = 96;
                        break;
                    case -37:
                        dqVar.e = 3;
                        dqVar.a(1);
                        dqVar.a(7);
                        Context context4 = (Context) dqVar.f;
                        dqVar.a(7);
                        FaceTecSDK.InitializeCallback initializeCallback3 = (FaceTecSDK.InitializeCallback) dqVar.f;
                        dqVar.a(2);
                        a(context4, initializeCallback3, dqVar.b != 0);
                        break;
                    case -36:
                        obj2 = com.facetec.sdk.c.INIT_SKIPPED_APP_VALIDATED;
                        obj = obj2;
                        dqVar.j = obj;
                        dqVar.a(6);
                        break;
                    case -35:
                        i2 = 151;
                        i5 = i2;
                        break;
                    case -34:
                        i2 = 153;
                        i5 = i2;
                        break;
                    case -33:
                        dqVar.a(12);
                        if (dqVar.b == 0) {
                            i2 = 41;
                            i5 = i2;
                        }
                        break;
                    case -32:
                        obj2 = c.VALIDATED;
                        obj = obj2;
                        dqVar.j = obj;
                        dqVar.a(6);
                        break;
                    case -31:
                        obj2 = g;
                        obj = obj2;
                        dqVar.j = obj;
                        dqVar.a(6);
                        break;
                    case -30:
                        i4 = 37;
                        break;
                    case -29:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        g = (c) dqVar.f;
                        break;
                    case -28:
                        obj2 = c.NEVER_VALIDATED;
                        obj = obj2;
                        dqVar.j = obj;
                        dqVar.a(6);
                        break;
                    case -27:
                        i4 = 161;
                        break;
                    case -26:
                        i4 = 163;
                        break;
                    case -25:
                        dqVar.a(5);
                        i4 = dqVar.b != 0 ? i5 : 33;
                        break;
                    case -24:
                        dqVar.e = 2;
                        dqVar.a(1);
                        dqVar.a(7);
                        Object obj4 = dqVar.f;
                        dqVar.a(7);
                        Object[] objArr14 = {dqVar.f};
                        byte[] bArr3 = v;
                        Object[] objArr15 = new Object[1];
                        z(s2, s3, bArr3[666], objArr15);
                        Class<?> cls4 = Class.forName((String) objArr15[0]);
                        Object[] objArr16 = new Object[1];
                        z((short) 1163, (short) 574, (byte) (bArr3[686] + 1), objArr16);
                        String str7 = (String) objArr16[0];
                        Object[] objArr17 = new Object[1];
                        z((short) 1156, (short) 560, bArr3[666], objArr17);
                        dqVar.e = ((Boolean) cls4.getMethod(str7, Class.forName((String) objArr17[0])).invoke(obj4, objArr14)).booleanValue() ? 1 : 0;
                        dqVar.a(4);
                        break;
                    case -23:
                        obj3 = null;
                        objInvoke = "com.facetec.zoomlogin";
                        dqVar.j = objInvoke;
                        dqVar.a(6);
                        break;
                    case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        Object obj5 = dqVar.f;
                        Object[] objArr18 = new Object[1];
                        z((short) 1198, (short) 559, (byte) (-v[687]), objArr18);
                        Class<?> cls5 = Class.forName((String) objArr18[0]);
                        Object[] objArr19 = new Object[1];
                        z((short) 1176, (short) 568, (byte) 59, objArr19);
                        obj3 = null;
                        objInvoke = cls5.getMethod((String) objArr19[0], null).invoke(obj5, null);
                        dqVar.j = objInvoke;
                        dqVar.a(6);
                        break;
                    case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                        dqVar.e = 4;
                        dqVar.a(1);
                        dqVar.a(7);
                        Context context5 = (Context) dqVar.f;
                        dqVar.a(7);
                        com.facetec.sdk.c cVar = (com.facetec.sdk.c) dqVar.f;
                        dqVar.a(7);
                        String str8 = (String) dqVar.f;
                        dqVar.a(7);
                        t.c(context5, cVar, str8, (Throwable) dqVar.f);
                        break;
                    case -20:
                        string = com.facetec.sdk.c.INIT_START;
                        dqVar.j = string;
                        dqVar.a(6);
                        break;
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        dqVar.e = 2;
                        dqVar.a(1);
                        dqVar.a(7);
                        Context context6 = (Context) dqVar.f;
                        dqVar.a(2);
                        e(context6, dqVar.b != 0);
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        t.b = (String) dqVar.f;
                        break;
                    case -17:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        string = dqVar.f.toString();
                        dqVar.j = string;
                        dqVar.a(6);
                        break;
                    case -16:
                        short s6 = (short) 1220;
                        short s7 = (short) 568;
                        byte[] bArr4 = v;
                        Object[] objArr20 = new Object[1];
                        z(s6, s7, bArr4[666], objArr20);
                        Class<?> cls6 = Class.forName((String) objArr20[0]);
                        Object[] objArr21 = new Object[1];
                        z((short) 1207, (short) 572, bArr4[694], objArr21);
                        string = cls6.getMethod((String) objArr21[0], null).invoke(null, null);
                        dqVar.j = string;
                        dqVar.a(6);
                        break;
                    case -15:
                        i4 = 20;
                        break;
                    case -14:
                        i4 = 16;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        dqVar.a(5);
                        if (dqVar.b == 0) {
                            i4 = 15;
                        }
                        break;
                    case -12:
                        dqVar.e = 2;
                        dqVar.a(1);
                        dqVar.a(7);
                        Object obj6 = dqVar.f;
                        dqVar.a(7);
                        iEquals = obj6.equals(dqVar.f);
                        dqVar.e = iEquals;
                        dqVar.a(4);
                        break;
                    case -11:
                        string = "";
                        dqVar.j = string;
                        dqVar.a(6);
                        break;
                    case -10:
                        string = t.b;
                        dqVar.j = string;
                        dqVar.a(6);
                        break;
                    case -9:
                        dqVar.a(8);
                        throw ((Throwable) dqVar.f);
                    case -8:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(7);
                        Object[] objArr22 = {dqVar.f};
                        byte[] bArr5 = v;
                        Object[] objArr23 = new Object[1];
                        z((short) 1245, (short) 556, bArr5[666], objArr23);
                        Class<?> cls7 = Class.forName((String) objArr23[0]);
                        Object[] objArr24 = new Object[1];
                        z(s2, s3, bArr5[666], objArr24);
                        string = cls7.getDeclaredConstructor(Class.forName((String) objArr24[0])).newInstance(objArr22);
                        dqVar.j = string;
                        dqVar.a(6);
                        break;
                    case -7:
                        string = "FaceTec: Development mode not supported in minimal library";
                        dqVar.j = string;
                        dqVar.a(6);
                        break;
                    case -6:
                        i4 = 10;
                        break;
                    case -5:
                        i4 = 7;
                        break;
                    case -4:
                        dqVar.a(5);
                        if (dqVar.b == 0) {
                            i4 = 6;
                        }
                        break;
                    case -3:
                        iEquals = d();
                        dqVar.e = iEquals;
                        dqVar.a(4);
                        break;
                    case -2:
                        dqVar.e = 1;
                        dqVar.a(1);
                        dqVar.a(2);
                        l = dqVar.b != 0;
                        break;
                    case -1:
                        i4 = 90;
                        break;
                    default:
                        break;
                }
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }
}
