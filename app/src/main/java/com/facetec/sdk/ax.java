package com.facetec.sdk;

import android.content.Context;
import android.graphics.ImageFormat;
import android.os.Process;
import android.provider.Settings;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facetec.sdk.gh;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.File;
import java.io.FileNotFoundException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class ax {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static String a;
    private static String b;
    private static long c;
    private static HashMap<String, Integer> d;
    private static boolean e;
    private static int f;
    private static int g;
    private static int i;
    private static int j;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0022 -> B:23:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r7, int r8, int r9) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 4
            int r9 = r9 + 119
            byte[] r0 = com.facetec.sdk.ax.$$a
            int r8 = r8 * 3
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L27
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r8) goto L22
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L22:
            r3 = r0[r7]
            r6 = r3
            r3 = r9
            r9 = r6
        L27:
            int r7 = r7 + 1
            int r9 = -r9
            int r9 = r9 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ax.$$c(short, int, int):java.lang.String");
    }

    public static /* synthetic */ Object b(int i2, int i3, int i4, int i5, int i6, Object[] objArr, int i7) {
        int i8 = (~(i7 | i4)) | i3;
        int i9 = i4 | i7 | i3;
        int i10 = ~i7;
        int i11 = i7 + i3 + i5 + ((-421447895) * i6) + ((-859425246) * i2);
        int i12 = i11 * i11;
        int i13 = (i7 * 1303038832) + 2077918271 + (1303038832 * i3) + (i8 * (-49)) + (i9 * (-49)) + (i10 * 49) + (1303038783 * i5) + (1583617559 * i6) + ((-1102559138) * i2) + (510722048 * i12);
        return ((((((((((i7 * (-629045104)) + 1817116672) + (i3 * (-629045104))) + (i8 * (-1407420559))) + (i9 * (-1407420559))) + (i10 * 1407420559)) + (i5 * (-2036465664))) + (i6 * (-2125594624))) + (i2 * 888930304)) + (i12 * 441384960)) + ((i13 * i13) * 607191040) != 1 ? c(objArr) : a(objArr);
    }

    static void e() {
        c = -6031349684905394658L;
    }

    static void init$0() {
        $$a = new byte[]{69, Ascii.VT, -116, 92};
        $$b = 233;
    }

    ax() {
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        i = 1;
        j = 0;
        f = 1;
        e();
        b = "";
        e = false;
        a = "";
        i = (g + 11) % 128;
    }

    static void e(Context context) {
        if (e) {
            return;
        }
        d = new HashMap<>();
        FaceTecSessionStatus[] faceTecSessionStatusArrValues = FaceTecSessionStatus.values();
        int length = faceTecSessionStatusArrValues.length;
        j = (f + 69) % 128;
        int i2 = 0;
        while (i2 < length) {
            int i3 = j + 91;
            f = i3 % 128;
            if (i3 % 2 != 0) {
                d.put(d(faceTecSessionStatusArrValues[i2]), 0);
                i2++;
            } else {
                d.put(d(faceTecSessionStatusArrValues[i2]), 0);
                i2 += 11;
            }
        }
        d.put("FC", 1);
        b = context.getPackageName();
        a = Settings.Secure.getString(context.getContentResolver(), "android_id");
        c(context);
        e = true;
    }

    static void e(FaceTecSessionStatus faceTecSessionStatus, Context context) {
        f = (j + 19) % 128;
        if (e) {
            String strD = d(faceTecSessionStatus);
            if (d.get(strD) != null) {
                HashMap<String, Integer> map = d;
                map.put(strD, Integer.valueOf(map.get(strD).intValue() + 1));
            } else {
                f = (j + 79) % 128;
                d.put(strD, 0);
            }
            b(context);
            j = (f + 65) % 128;
        }
    }

    private static void h(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $10 = ($11 + 25) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        hv hvVar = new hv();
        hvVar.d = i2;
        int length = cArr.length;
        long[] jArr = new long[length];
        hvVar.c = 0;
        while (hvVar.c < cArr.length) {
            int i3 = hvVar.c;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[hvVar.c]), hvVar, hvVar};
                Object objD = al.d(-1009843105);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    objD = al.c((char) (33464 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))), 479 - (ViewConfiguration.getScrollBarSize() >> 8), 23 - TextUtils.indexOf((CharSequence) "", '0'), 1679851175, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i3] = ((Long) ((Method) objD).invoke(null, objArr2)).longValue() ^ (c ^ 2966223176042272838L);
                Object[] objArr3 = {hvVar, hvVar};
                Object objD2 = al.d(95517984);
                if (objD2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objD2 = al.c((char) (KeyEvent.getMaxKeyCode() >> 16), 591 - KeyEvent.normalizeMetaState(0), View.MeasureSpec.getSize(0) + 24, -1570895912, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
                $10 = ($11 + 81) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr2 = new char[length];
        hvVar.c = 0;
        while (hvVar.c < cArr.length) {
            int i4 = $10 + 85;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                cArr2[hvVar.c] = (char) jArr[hvVar.c];
                Object[] objArr4 = {hvVar, hvVar};
                Object objD3 = al.d(95517984);
                if (objD3 == null) {
                    byte b6 = (byte) 0;
                    byte b7 = b6;
                    objD3 = al.c((char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), 590 - ImageFormat.getBitsPerPixel(0), KeyEvent.normalizeMetaState(0) + 24, -1570895912, false, $$c(b6, b7, b7), new Class[]{Object.class, Object.class});
                }
                Object obj = null;
                ((Method) objD3).invoke(null, objArr4);
                obj.hashCode();
                throw null;
            }
            cArr2[hvVar.c] = (char) jArr[hvVar.c];
            Object[] objArr5 = {hvVar, hvVar};
            Object objD4 = al.d(95517984);
            if (objD4 == null) {
                byte b8 = (byte) 0;
                byte b9 = b8;
                objD4 = al.c((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 592 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), View.combineMeasuredStates(0, 0) + 24, -1570895912, false, $$c(b8, b9, b9), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2);
    }

    static int a() {
        int i2 = f + 113;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            if (!d.containsKey("FC")) {
                j = (f + 59) % 128;
                return 0;
            }
            int iIntValue = d.get("FC").intValue();
            j = (f + 21) % 128;
            return iIntValue;
        }
        d.containsKey("FC");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static void a(Context context) {
        j = (f + 57) % 128;
        if (e) {
            if (d.get("FC") != null) {
                HashMap<String, Integer> map = d;
                map.put("FC", Integer.valueOf(map.get("FC").intValue() + 1));
            } else {
                f = (j + 107) % 128;
                d.put("FC", 1);
            }
            b(context);
            int i2 = f + 111;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        int i2 = f + 111;
        j = i2 % 128;
        if (i2 % 2 == 0) {
            return d.toString();
        }
        d.toString();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int d(Context context) {
        int i2 = j + 69;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            if (!d.containsKey("FC")) {
                f = (j + 23) % 128;
                a(context);
            }
            return d.get("FC").intValue();
        }
        d.containsKey("FC");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void c(Context context) {
        int i2 = f + 73;
        j = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                g(context);
                int i3 = 36 / 0;
            } else {
                g(context);
            }
        } catch (FileNotFoundException unused) {
        } catch (Exception e2) {
            ay.c(e2.getMessage());
            e2.getStackTrace();
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        Context context = (Context) objArr[0];
        j = (f + 41) % 128;
        try {
            a(context.getCacheDir());
            j = (f + 43) % 128;
            return null;
        } catch (Exception e2) {
            ay.c(e2.getMessage());
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0010, code lost:
    
        if (r2 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0013, code lost:
    
        if (r2 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0015, code lost:
    
        com.facetec.sdk.ax.f = (r1 + 11) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x001b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x001c, code lost:
    
        com.facetec.sdk.dk.b(new com.facetec.sdk.ax$$ExternalSyntheticLambda0(r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0024, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(final android.content.Context r2) {
        /*
            int r0 = com.facetec.sdk.ax.f
            int r0 = r0 + 113
            int r1 = r0 % 128
            com.facetec.sdk.ax.j = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L13
            r0 = 50
            int r0 = r0 / 0
            if (r2 != 0) goto L1c
            goto L15
        L13:
            if (r2 != 0) goto L1c
        L15:
            int r1 = r1 + 11
            int r1 = r1 % 128
            com.facetec.sdk.ax.f = r1
            return
        L1c:
            com.facetec.sdk.ax$$ExternalSyntheticLambda0 r0 = new com.facetec.sdk.ax$$ExternalSyntheticLambda0
            r0.<init>()
            com.facetec.sdk.dk.b(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ax.b(android.content.Context):void");
    }

    private static void g(Context context) throws Exception {
        byte[] bArr = (byte[]) bm.c(new Object[]{new File(context.getCacheDir(), b()), c()}, gh.b.d(), -1300678471, gh.b.d(), 1300678472, gh.b.d(), gh.b.d());
        JSONObject jSONObject = new JSONObject(new String(bArr, 0, bArr.length, StandardCharsets.UTF_8));
        d.clear();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("history");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            f = (j + 121) % 128;
            while (itKeys.hasNext()) {
                f = (j + 53) % 128;
                String next = itKeys.next();
                d.put(next, Integer.valueOf(jSONObjectOptJSONObject.optInt(next)));
            }
        }
        int i2 = f + 23;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static void a(File file) throws Exception {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("history", new JSONObject(d));
        Object[] objArr = new Object[1];
        h("昪", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 53017, objArr);
        jSONObject.put(((String) objArr[0]).intern(), ay.a(16, 128));
        bm.b(new File(file, b()), c(), jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        j = (f + 103) % 128;
    }

    private static String b() throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append(b);
        sb.append(a);
        sb.append("history_file_internal");
        String strC = bn.c(sb.toString());
        j = (f + 115) % 128;
        return strC;
    }

    private static byte[] c() throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append(b);
        sb.append(a);
        sb.append("history_key");
        byte[] bArrD = bn.d(sb.toString());
        f = (j + 61) % 128;
        return bArrD;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ax$2 */
    static final /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[FaceTecSessionStatus.values().length];
            b = iArr;
            try {
                iArr[FaceTecSessionStatus.NON_PRODUCTION_MODE_KEY_INVALID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[FaceTecSessionStatus.NON_PRODUCTION_MODE_NETWORK_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[FaceTecSessionStatus.USER_CANCELLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[FaceTecSessionStatus.USER_CANCELLED_VIA_HARDWARE_BUTTON.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[FaceTecSessionStatus.SESSION_UNSUCCESSFUL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[FaceTecSessionStatus.CAMERA_PERMISSION_DENIED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[FaceTecSessionStatus.ENCRYPTION_KEY_INVALID.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[FaceTecSessionStatus.TIMEOUT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[FaceTecSessionStatus.CONTEXT_SWITCH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                b[FaceTecSessionStatus.CAMERA_INITIALIZATION_ISSUE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                b[FaceTecSessionStatus.UNKNOWN_INTERNAL_ERROR.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                b[FaceTecSessionStatus.LANDSCAPE_MODE_NOT_ALLOWED.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                b[FaceTecSessionStatus.REVERSE_PORTRAIT_NOT_ALLOWED.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                b[FaceTecSessionStatus.LOCKED_OUT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                b[FaceTecSessionStatus.MISSING_GUIDANCE_IMAGES.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                b[FaceTecSessionStatus.INITIALIZATION_NOT_COMPLETED.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                b[FaceTecSessionStatus.USER_CANCELLED_VIA_CLICKABLE_READY_SCREEN_SUBTEXT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                b[FaceTecSessionStatus.SESSION_EXPIRED.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                b[FaceTecSessionStatus.DEVICE_NOT_SUPPORTED.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String d(com.facetec.sdk.FaceTecSessionStatus r2) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ax.d(com.facetec.sdk.FaceTecSessionStatus):java.lang.String");
    }

    public static /* synthetic */ void i(Context context) {
        b(oz.d(), 1336232073, oz.d(), oz.d(), oz.d(), new Object[]{context}, -1336232072);
    }

    static String d() {
        int iD = oz.d();
        int iD2 = oz.d();
        int iD3 = oz.d();
        return (String) b(oz.d(), 1391125088, iD, iD2, iD3, new Object[0], -1391125088);
    }
}
