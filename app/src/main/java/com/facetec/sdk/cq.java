package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.JNI;
import com.facetec.sdk.gj;
import com.google.android.play.core.integrity.model.IntegrityErrorCode;
import com.google.android.play.core.integrity.model.StandardIntegrityErrorCode;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class cq {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static String a;
    private static boolean b;
    private static long c;
    private static char[] d;
    private static boolean e;
    private static int f;
    private static int g;
    private static int h;
    private static int i;
    private static char[] j;
    private static final byte[] m = null;

    /* JADX INFO: renamed from: o */
    private static final int f159o = 0;

    enum d {
        ERROR,
        FAILED,
        SUCCESS
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0024 -> B:23:0x002d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(byte r6, short r7, byte r8) {
        /*
            int r6 = r6 * 3
            byte[] r0 = com.facetec.sdk.cq.$$c
            int r8 = r8 * 4
            int r8 = 3 - r8
            int r7 = 106 - r7
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2d
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = 0 - r6
            if (r3 != r4) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r4 = r0[r8]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2d:
            int r7 = -r7
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.$$g(byte, short, byte):java.lang.String");
    }

    @JNI.e(b = 471620018)
    static native boolean A();

    @JNI.e(b = 122908087)
    static native void B();

    @JNI.e(b = 605746527)
    static native void C();

    static void D() {
        d = new char[]{27693, 12404, 54398, 30834, 7289, 41037, 17461, 59474, 35959, 20547, 62492, 39038, 15431, 49197, 25625, 2082, 44034, 28714, 5141, 47135, 23569, 57348, 33804, 10283, 52276, 36904, 13516, 55470, 31952, 202, 42184, 18663, 60654, 45263, 21746, 63692, 40187, 8338, 27771, 12401, 54388, 30823, 7265, 41066, 17504, 59415, 35933, 20548, 62470, 39038, 15455, 49192, 25640, 2100, 44071, 28684, 5164, 47146, 23581, 57368, 27775, 12403, 54385, 30821, 7293, 41062, 17504, 59499, 35927, 20566, 62532, 39001, 15439, 49206, 25657, 61665, 44275, 18661, 58617, 33021, 15601, 55550, 27727, 12401, 54385, 30839, 7266, 41062, 17444, 59469, 35933, 20503, 62529, 38979, 15439, 49199, 25653, 2096, 44070, 28710, 5178, 47136, 23646, 57397, 33813, 10250, 52231, 36915, 13565, 55550, 31941, 207, 42183, 18607, 60570, 45215, 21728, 63705, 40139, 8386, 50391, 26812, 3314, 53409, 29869, 6335, 48303, 16541, 58501, 35025, 11411, 61568, 38037, 14487, 56638, 24899, 1382, 43366, 19813, 4466, 46425, 22863, 64850, 33035, 9566, 51540, 27958, 12602, 54563, 62238, 44839, 19237, 59191, 33595, 16243, 56099, 30472, 4881, 53063, 27417, 1885, 41744, 24426, 64357, 38765, 13167, 61293, 35701, 10037, 49991, 32589, 6989, 46925, 21339, 3926, 43940, 18340, 58300, 40882, 15282, 55222, 29642, 12187, 52104, 26496, 990, 49056, 23472, 63426, 40761, 49939, 9993, 35601, 61205, 21259, 46921, 6968, 32566, 41784, 1847, 27425, 53049, 13135, 38673, 64346, 24390, 33611, 59201, 19277, 44919, 4926, 30573, 56171, 16175, 25446, 51098, 11153, 36767, 62428, 22465, 57216, 33671, 26506, 52100, 44946, 5029, 63368, 23481, 16302, 58300, 18341, 11169, 36798, 29656, 55241, 48067, 8139, 50133, 42963, 3022, 61419, 21501, 14310, 39925, 32753, 9196, 27740, 12414, 54393, 30841, 7291, 41073, 17505, 59417, 35909, 20575, 62529, 38977, 15427, 49275, 25641, 2111, 44090, 28718, 5155, 47150, 23575, 57373, 33811, 10313, 52239, 36872, 13564, 55544, 31994, 248, 42156, 18679, 60627, 45278, 21648, 63732, 40157, 8400, 50369, 26797, 3231, 53430, 29862, 6316, 48289, 16542, 58510, 43811, 63278, 4912, 48928, 56126, 26422, 33572, 12044, 35813, 55272, 13282, 40937, 64494, 18373, 41927, 4079, 27620, 47075, 5090, 32752, 56308, 10141, 33683, 61325, 19329, 38789, 62352, 24467, 48041, 27772, 12401, 54395, 30832, 7287, 41052, 17502, 59510, 35965, 20602, 62587, 39017, 15469, 49156, 25631, 2077, 44035, 28682, 5134, 47121, 23585, 57379, 33845, 10282, 52265, 36902, 13535, 55512, 24343, 794, 59152, 19227, 12060, 37687, 30517, 56093, 48918, 25361, 50960, 43778, 3846, 62319, 22388, 15222, 40808, 17249, 10085, 35706, 28490, 54105, 46927, 6994, 65373, 41795, 1976, 60339, 20403};
        c = 915103152127684639L;
        j = new char[]{47197, 47207, 47186, 47197, 47194, 47200, 47203, 47104, 47207, 47162, 47200, 47200, 47163, 47200, 47207, 47162, 47200, 47202, 47173, 47200, 47202, 47334, 47182, 47176, 47178, 47191, 47179, 47181, 47144, 47150, 47183, 47191, 47158, 47134, 47153, 47178, 47189, 47190, 47190, 47189, 47197, 47181, 47173, 47188, 47178, 47170, 47169, 47283, 47338, 47336, 47338, 47342, 47334, 47330, 47342, 47338, 47348, 47324, 47326, 47349, 47341, 47343, 47350, 47351, 47336, 47251, 47256, 47281, 47285, 47284, 47281, 47280, 47284, 47274, 47310, 47338, 47344, 47343, 47331, 47338, 47339, 47344, 47303, 47109, 47355, 47109, 47326, 47325, 47352, 47355, 47353, 47345, 47345, 47353, 47353, 47326, 47318, 47339, 47354, 47353, 47352, 47354, 47111, 47351, 47331, 47358, 47352, 47359, 47359, 47354, 47341, 47300, 47297, 47338, 47105, 47111, 47111, 47320, 47327, 47359, 47352, 47105, 47109, 47354, 47353, 47314, 47308, 47333, 47328, 47333, 47310, 47320, 47106, 47106, 47108, 47354, 47353, 47314, 47321, 47104, 47326, 47319, 47359, 47111, 47353, 47352, 47352, 47313, 47321, 47104, 47326, 47320, 47355, 47355, 47123, 47353, 47346, 47345, 47108, 47354, 47346, 47344, 47358, 47107, 47346, 47345, 47124, 47352, 47345, 47104, 47354, 47108, 47108, 47119, 47124, 47150, 47122, 47128, 47131};
    }

    @JNI.e(b = 895026767)
    static native void D(Map<String, String> map);

    @JNI.e(b = 347553218)
    static native void E(int i2);

    @JNI.e(b = 845177302)
    static native void F(String str, String str2);

    @JNI.e(b = 470111729)
    static native void G(String str);

    @JNI.e(b = 542860974)
    static native void H(String str, int i2);

    @JNI.e(b = 764687447)
    static native void I(boolean z);

    @JNI.e(b = 579690330)
    static native void J(String str, int i2);

    @JNI.e(b = 602210355)
    static native void K(String str, double d2);

    @JNI.e(b = 479693311)
    static native void L(String str, boolean z);

    @JNI.e(b = 195978237)
    static native void M(String str, boolean z);

    @JNI.e(b = 916841651)
    static native void N(String str, String str2);

    @JNI.e(b = 695266568)
    static native void O();

    @JNI.e(b = 802163113)
    static native void P(int i2);

    @JNI.e(b = 980875271)
    static native void Q(String str);

    @JNI.e(b = 953865493)
    static native void R(boolean z);

    @JNI.e(b = 218119279)
    static native void S(String str);

    @JNI.e(b = 251547157)
    static native String T(String str, boolean z);

    @JNI.e(b = 854339086)
    static native boolean U();

    @JNI.e(b = 801550182)
    static native void V();

    @JNI.e(b = 416258730)
    public static native void W();

    @JNI.e(b = 146230439)
    static native byte[][] X(boolean z, int i2, int i3);

    @JNI.e(b = 236851259)
    private static native int Y();

    @JNI.e(b = 331891646)
    private static native void Z(String str, String str2, int i2) throws Throwable;

    @JNI.e(b = 410261680)
    static native void a(String str, String str2);

    private static void aA(short s, byte b2, byte b3, Object[] objArr) {
        byte[] bArr = $$a;
        int i2 = 106 - s;
        int i3 = 3 - (b2 * 2);
        int i4 = b3 * 3;
        byte[] bArr2 = new byte[1 - i4];
        int i5 = 0 - i4;
        int i6 = -1;
        if (bArr == null) {
            i2 += -i5;
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i2;
            if (i6 == i5) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i3++;
                i2 += -bArr[i3];
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void aB(short r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.facetec.sdk.cq.$$d
            int r8 = r8 + 4
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto Lf
            r7 = r6
            r3 = r8
            r4 = r2
            goto L28
        Lf:
            int r7 = 101 - r7
            r3 = r2
        L12:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r8 = r8 + 1
            int r4 = r3 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L23:
            r3 = r0[r8]
            r5 = r3
            r3 = r8
            r8 = r5
        L28:
            int r7 = r7 + r8
            int r7 = r7 + (-8)
            r8 = r3
            r3 = r4
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.aB(short, byte, int, java.lang.Object[]):void");
    }

    @JNI.e(b = 417661065)
    private static native int aa();

    @JNI.e(b = 559139395)
    private static native void ab();

    @JNI.e(b = 828862140)
    private static native int ac();

    @JNI.e(b = 476130761)
    private static native int ad();

    @JNI.e(b = 233296901)
    private static native int ae();

    @JNI.e(b = 942861196)
    private static native int af();

    @JNI.e(b = 241053919)
    private static native int ag();

    @JNI.e(b = 492857316)
    private static native int ah();

    @JNI.e(b = 845714052)
    private static native byte[][] ai();

    @JNI.e(b = 856185933)
    private static native void aj(int i2);

    @JNI.e(b = 340304317)
    private static native byte[][] ak();

    @JNI.e(b = 276274731)
    private static native void al(int i2);

    @JNI.e(b = 184271543)
    private static native int am();

    @JNI.e(b = 774884799)
    private static native void an(String str);

    @JNI.e(b = 435246041)
    private static native void ao(String str);

    @JNI.e(b = 957213713)
    private static native void ap(String str);

    @JNI.e(b = 392938234)
    private static native void aq(String str, String str2);

    @JNI.e(b = 507506694)
    private static native void ar(String str, String str2);

    @JNI.e(b = 185267964)
    private static native void as(String str);

    @JNI.e(b = 136507427)
    private static native void at(String str);

    @JNI.e(b = 426837000)
    private static native void au(String str);

    @JNI.e(b = 759765299)
    private static native void av(String str);

    @JNI.e(b = 534730124)
    private static native void aw(String str);

    @JNI.e(b = 536412578)
    private static native void az(int i2);

    @JNI.e(b = 280142536)
    static native void b();

    public static /* synthetic */ Object c(int i2, int i3, int i4, int i5, int i6, Object[] objArr, int i7) {
        int i8 = ~i2;
        int i9 = i3 | i5 | i8;
        int i10 = ~i3;
        int i11 = (~i5) | i8;
        int i12 = (~i11) | i10;
        int i13 = (~(i5 | i8 | i10)) | (~(i11 | i3));
        int i14 = i2 + i3 + i7 + (2053704882 * i4) + ((-167119771) * i6);
        int i15 = i14 * i14;
        int i16 = (((-1228230693) * i2) - 288632672) + ((-1228230521) * i3) + (i9 * (-86)) + (i12 * 86) + (i13 * 86) + ((-1228230607) * i7) + (927583762 * i4) + ((-1784727723) * i6) + (1163984896 * i15);
        int i17 = ((i2 * (-385660469)) - 1543503872) + (i3 * 1501345335) + (i9 * 1203980746) + (i12 * (-1203980746)) + (i13 * (-1203980746)) + (i7 * (-1589641216)) + (i4 * 511705088) + (i6 * (-1639972864)) + (i15 * 1278279680) + (i16 * i16 * 992935936);
        return i17 != 1 ? i17 != 2 ? i17 != 3 ? a(objArr) : e(objArr) : d(objArr) : c(objArr);
    }

    @JNI.e(b = 123942655)
    static native boolean c(boolean z);

    @JNI.e(b = 465999614)
    static native void d(boolean z);

    @JNI.e(b = 946822600)
    static native boolean e(String str);

    @JNI.e(b = 663820916)
    static native boolean f(boolean z, String str);

    @JNI.e(b = 363975514)
    static native void g(boolean z);

    @JNI.e(b = 792521938)
    static native boolean h();

    @JNI.e(b = 986922517)
    static native void i(Object obj, long j2, int i2, boolean z);

    static void init$0() {
        $$a = new byte[]{122, -113, 56, 116};
        $$b = 245;
    }

    static void init$1() {
        $$d = new byte[]{40, -74, 4, -51, Ascii.DC4, 6, -55, SignedBytes.MAX_POWER_OF_TWO, 3, 10, 10, Ascii.ETB, -7, 6, -45, 77, -7, Ascii.SI, -53, 60, 19, Ascii.DC4, 6, -55, SignedBytes.MAX_POWER_OF_TWO, 3, 10, 10, Ascii.ETB, -7, 6, -45, 77, -7, Ascii.SI, -53, 65, Ascii.VT, -62, Ascii.ESC, Ascii.DC4, 6, -55, SignedBytes.MAX_POWER_OF_TWO, 3, 10, 10, Ascii.ETB, -7, 6, -45, 77, -7, Ascii.SI, -53, SignedBytes.MAX_POWER_OF_TWO, Ascii.CAN, -74, 69, -53, 70, Ascii.DC4, 6, -55, SignedBytes.MAX_POWER_OF_TWO, 3, 10, 10, Ascii.ETB, -7, 6, -45, 77, -7, Ascii.SI, -53, 60, Ascii.US, -77, 71, Ascii.DC4, 6, -55, SignedBytes.MAX_POWER_OF_TWO, 3, 10, 10, Ascii.ETB, -7, 6, -45, 77, -7, Ascii.SI, -53, SignedBytes.MAX_POWER_OF_TWO, Ascii.CAN, Ascii.DC4, 6, -55, SignedBytes.MAX_POWER_OF_TWO, 3, 10, 10, Ascii.ETB, -7, 6, -45, 77, -7, Ascii.SI, -53, 63, Ascii.SUB, Ascii.DC4, 6, -55, SignedBytes.MAX_POWER_OF_TWO, 3, 10, 10, Ascii.ETB, -7, 6, -45, 77, -7, Ascii.SI, -53, 65, Ascii.VT, -62, Ascii.FS, Ascii.DC4, 6, -55, SignedBytes.MAX_POWER_OF_TWO, 3, 10, 10, Ascii.ETB, -7, 6, -45, 77, -7, Ascii.SI, -53, 63, Ascii.ESC};
        $$e = 11;
    }

    static void init$2() {
        $$c = new byte[]{33, -54, -92, 123};
        $$f = 45;
    }

    @JNI.e(b = 759707868)
    static native void j(boolean z);

    @JNI.e(b = 936399077)
    static native void k(Object obj, int i2, boolean z);

    @JNI.e(b = 313884573)
    static native boolean l();

    @JNI.e(b = 779218783)
    static native void m(boolean z);

    @JNI.e(b = 785930769)
    static native void n();

    @JNI.e(b = 444410178)
    static native void o(boolean z, boolean z2);

    @JNI.e(b = 634933143)
    static native byte[] p(String str, String str2, String str3, boolean z);

    @JNI.e(b = 108889513)
    static native byte[] q(String str, String str2, boolean z, boolean z2, boolean z3);

    @JNI.e(b = 975342367)
    static native byte[][] r();

    @JNI.e(b = 853861522)
    static native byte[] s();

    @JNI.e(b = 250327475)
    static native byte[][] t();

    @JNI.e(b = 336358377)
    static native void u();

    @JNI.e(b = 336136627)
    static native String v(int i2);

    @JNI.e(b = 532200877)
    static native byte[][] w();

    @JNI.e(b = 779650447)
    static native void x();

    @JNI.e(b = 895617849)
    static native byte[][] y();

    @JNI.e(b = 411090273)
    static native void z(boolean z);

    cq() {
    }

    private static void ay(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        $11 = ($10 + 101) % 128;
        while (hhVar.e < i2) {
            $10 = ($11 + 7) % 128;
            int i4 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(d[i3 + i4])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    byte b3 = (byte) (b2 + 1);
                    objD = al.c((char) (TextUtils.indexOf((CharSequence) "", '0') + 45151), 2150 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getTouchSlop() >> 8) + 24, 1926116241, false, $$g(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(c), Integer.valueOf(c2)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    byte b4 = (byte) 0;
                    objD2 = al.c((char) (AndroidCharacter.getMirror('0') - '0'), 1834 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 23, -1880730373, false, $$g(b4, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                    int iResolveOpacity = Drawable.resolveOpacity(0, 0);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                    byte length = (byte) $$c.length;
                    objD3 = al.c(scrollDefaultDelay, iResolveOpacity + 2341, 23 - iIndexOf, -1839099840, false, $$g((byte) 0, length, (byte) (length - 4)), new Class[]{Object.class, Object.class});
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
        $11 = ($10 + 15) % 128;
        while (hhVar.e < i2) {
            int i5 = $10 + 63;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                cArr[hhVar.e] = (char) jArr[hhVar.e];
                Object[] objArr5 = {hhVar, hhVar};
                Object objD4 = al.d(898558648);
                if (objD4 == null) {
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    int iIndexOf2 = TextUtils.indexOf("", "", 0);
                    int scrollDefaultDelay2 = ViewConfiguration.getScrollDefaultDelay();
                    byte length2 = (byte) $$c.length;
                    objD4 = al.c(cRgb, iIndexOf2 + 2341, 24 - (scrollDefaultDelay2 >> 16), -1839099840, false, $$g((byte) 0, length2, (byte) (length2 - 4)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
                throw null;
            }
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr6 = {hhVar, hhVar};
            Object objD5 = al.d(898558648);
            if (objD5 == null) {
                char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                int iGreen = Color.green(0);
                byte length3 = (byte) $$c.length;
                objD5 = al.c(touchSlop, (jCurrentThreadTimeMillis > (-1L) ? 1 : (jCurrentThreadTimeMillis == (-1L) ? 0 : -1)) + 2340, iGreen + 24, -1839099840, false, $$g((byte) 0, length3, (byte) (length3 - 4)), new Class[]{Object.class, Object.class});
            }
            ((Method) objD5).invoke(null, objArr6);
        }
        String str = new String(cArr);
        int i6 = $11 + 83;
        $10 = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
        objArr[0] = str;
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        z();
        f = 0;
        g = 1;
        i = 0;
        h = 1;
        D();
        View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewConfiguration.getScrollBarSize();
        ImageFormat.getBitsPerPixel(0);
        a = null;
        b = false;
        e = false;
        f = (g + 27) % 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void aC(boolean r23, java.lang.String r24, int[] r25, java.lang.Object[] r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 716
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.aC(boolean, java.lang.String, int[], java.lang.Object[]):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:241:0x02df A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x02e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object e(java.lang.Object[] r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 834
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.e(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0143, code lost:
    
        r1.a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01a9, code lost:
    
        r1.b(1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object d(java.lang.Object[] r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.d(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x013f, code lost:
    
        r1.a = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x015c, code lost:
    
        r1.b(1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object c(java.lang.Object[] r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 470
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.c(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:246:0x034b A[Catch: all -> 0x0429, TryCatch #3 {all -> 0x0429, blocks: (B:231:0x0328, B:244:0x0345, B:246:0x034b, B:247:0x034c, B:253:0x036f, B:255:0x0381, B:256:0x0392, B:257:0x03a8, B:262:0x03d4, B:267:0x03fe, B:268:0x040f, B:269:0x0410), top: B:299:0x0328 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x034c A[Catch: all -> 0x0429, TryCatch #3 {all -> 0x0429, blocks: (B:231:0x0328, B:244:0x0345, B:246:0x034b, B:247:0x034c, B:253:0x036f, B:255:0x0381, B:256:0x0392, B:257:0x03a8, B:262:0x03d4, B:267:0x03fe, B:268:0x040f, B:269:0x0410), top: B:299:0x0328 }] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0458 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object a(java.lang.Object[] r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1166
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.a(java.lang.Object[]):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0023 -> B:23:0x0025). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ax(int r5, int r6, short r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.facetec.sdk.cq.m
            int r6 = 119 - r6
            int r7 = r7 + 1
            int r5 = 22760 - r5
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L11
            r4 = r6
            r6 = r7
            r3 = r2
            goto L25
        L11:
            r3 = r2
        L12:
            byte r4 = (byte) r6
            int r5 = r5 + 1
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L23:
            r4 = r0[r5]
        L25:
            int r4 = -r4
            int r6 = r6 + r4
            int r6 = r6 + (-5)
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.ax(int, int, short, java.lang.Object[]):void");
    }

    static void z() {
        byte[] bArr = new byte[22765];
        System.arraycopy("Zw¸¤÷\u0000úö\u0001úõ\u0002õ\u0001ô\u0002úô\u0003ò\u0004úó\u0004úò\u0005ñ\u0005ð\u0006ï\u0007úñ\u0006öû\u0000úð\u0007úï\bú÷üÿú÷û\u0000úö\u0001öø\u0003ô\u0002úõ\u0002ú÷ú\u0001öö\u0005ú÷ù\u0002öõ\u0006ú÷ù\u0004æ\u0010.½\u0006î\u00024ÖÚý\u0004ö\u0002þÿþð\u0004æ\u0010.½\u0006î\u00024àÖõ\nùýî\u0010ðò\u000b\u0011äöõ\u0019ððò\u000b÷\u0000öó\bõýÿõýÿúö\u0001õü\u0000õû\u0001úõ\u0002õú\u0002õù\u0003úô\u0003õü\u0000úó\u0004úò\u0005úñ\u0006õö\u0006öû\u0000ô\u0002úð\u0007ò\u0004úï\bú÷üÿõõ\u0007ð\u0006ï\u0007ú÷û\u0000õö\u0006ï\u0007ú÷ú\u0001ú÷ù\u0002ú÷ø\u0003ú÷ø\u0003ú÷üÿõô\bôþÿôý\u0000ï\u0007ú÷û\u0000õö\u0006ï\u0007ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ú÷ô\u0007ò\u0004ôü\u0001ôû\u0002ô\u0002úï\bú÷ó\bõýÿúöýÿôú\u0003úöýî\u0005íþ\u0001\u00001³\bÿéDÓèÿéýì+Úú\u0000ç\u0004ó\u001cåê\u0010\bíÿþñ\f\råê\u0010\u001fÎ\u0005\fÚ\u000eè\nî\u0005íþ\u0001\u00001µ\nèÿAèÎ\u0005íþ\u0001\u0000\u001cÖ\u0002ê\fùê\nîýì\"ßòûþøöõ\nîÿ÷\u0000úö\u0001úõ\u0002õö\u0006ôù\u0004úô\u0003ò\u0004úó\u0004úò\u0005ôø\u0005ô÷\u0006úñ\u0006öû\u0000úð\u0007úï\bú÷üÿú÷û\u0000úö\u0001ôö\u0007ôõ\búõ\u0002ú÷ú\u0001ôú\u0003ú÷ù\u0002õýÿú÷ù÷\u0000úö\u0001úõ\u0002úô\u0003úó\u0004úò\u0005óþ\u0000úñ\u0006óý\u0001úð\u0007óü\u0002ï\u0007ô\u0002úï\bò\u0004ú÷üÿò\u0004ú÷üÿú÷û\u0000óû\u0003óú\u0004óù\u0005ú÷ú\u0001õö\u0006ï\u0007ú÷ù\u0002ú÷ø\u0003ú÷÷\u0004ú÷ö\u0005óþ\u0000ó÷\u0007óö\bôû\u0002ô\u0002úñ\u0006ú÷û\u0000ò\u0000ÿòÿ\u0000ôþÿóù\u0005ú÷ú\u0001õö\u0006ï\u0007ú÷õ\u0006ú÷ô\u0007ú÷ó\bú÷ó\bú÷û\u0000òþ\u0001óú\u0004ôý\u0000ï\u0007ú÷ú\u0001öû\u0000úöýÿúöü\u0000úöû\u0001ú÷ö\u0005úö\u0001úõ\u0002òý\u0002óö\bòü\u0003úöú\u0002úöù\u0003úöø\u0004úö÷\u0005õýÿúöö\u0006ôú\u0003úöö\u0006úöõ\u0007ôú\u0003úöô\bõýÿúöô\búõþÿõýÿúõý\u0000ôú\u0003úõý\u0000úõü\u0001ôú\u0003úõû\u0002õýÿúõû÷\u0000úö\u0001úõ\u0002úô\u0003úó\u0004úò\u0005úñ\u0006úð\u0007úï\bõö\u0006õö\u0006òû\u0004ú÷üÿõö\u0006ôù\u0004ú÷û\u0000ú÷ú\u0001òú\u0005òÿ\u0000ôþÿôý\u0000ï\u0007ú÷ù\u0002öû\u0000ú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006úò\u0005úñ\u0006òù\u0006ô\u0002úð\u0007ú÷ú\u0001òø\u0007òÿ\u0000ôþÿôý\u0000ï\u0007ú÷ù\u0002öû\u0000ú÷ô\u0007ú÷ó\búöýÿú÷õ\u0006úö\u0001ò÷\búöü\u0000úöû\u0001úöú\u0002úöù\u0003ôú\u0003úöø\u0004õýÿúöø\u0004úö÷\u0005öó\búöö\u0006ñ\u0001ÿúöö\u0006úöõ\u0007ñ\u0000\u0000úöô\bñÿ\u0001úöô÷\u0000ñþ\u0002úö\u0001ñý\u0003òÿ\u0000úõ\u0002ñü\u0004ñû\u0005ñú\u0006úô\u0003ñù\u0007úó\u0004úò\u0005ñø\búñ\u0006ð\u0001\u0000òÿ\u0000ôú\u0003úð\u0007ð\u0001\u0000ð\u0000\u0001ðÿ\u0002úï\bðþ\u0003úó\u0004úò\u0005ðý\u0004ú÷üÿðü\u0005ú÷û\u0000ðû\u0006ú÷ú\u0001ú÷ù\u0002ðú\u0007õýÿú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ú÷ô\u0007öõ\u0006ðù\bï\u0003ÿï\u0002\u0000ï\u0001\u0001ï\u0000\u0002ïÿ\u0003ïþ\u0004ú÷ó\búöýÿúöü\u0000úöû\u0001ïý\u0005ïü\u0006ú÷ø\u0003ïû\u0007ïú\bî\u0004ÿî\u0003\u0000ïû\u0007î\u0002\u0001ôú\u0003î\u0001\u0002î\u0000\u0003úöú\u0002õýÿîÿ\u0004îþ\u0005îý\u0006îü\u0007úöù\u0003õýÿîû\böüûÿúöù\u0003õýÿöüú\u0000îý\u0006öüù\u0001úöø\u0004öüø\u0002öü÷\u0003öüö\u0004öüõ\u0005öüô\u0006öüó\u0007ô\u0002öüò\böûüÿöûû\u0000úöù\u0003öûú\u0001öûù\u0002öûø\u0003öüûÿúöù\u0003öû÷\u0004õýÿöûö\u0005öûõ\u0006õýÿöûô\u0007öûó\búö÷\u0005öúýÿöúü\u0000òÿ\u0000óú\u0004öúû\u0001ôþÿöúú\u0002öúù\u0003öúø\u0004öú÷\u0005öúö\u0006öûû\u0000úöù\u0003öúõ\u0007öûö\u0005öúô\búöö\u0006öùþÿïû\u0007öùý\u0000úöõ\u0007úöô\búõþÿöùû\u0002úõý\u0000úõü\u0001úõû\u0002úõú\u0003öùû\u0002úõù\u0004úõø\u0005úõ÷\u0006úõö\u0007úõõ\böùû\u0002úôÿÿöùý\u0000úõþÿðú\u0007öùý\u0000úõþÿöùû\u0002õýÿõýÿúöú\u0002úôþ\u0000ïû\u0007úôý\u0001ïû\u0007úôü\u0002úôû\u0003úôú\u0004öùú\u0003úôù\u0005ô\u0002úôù\u0005ïü\u0006ú÷ø\u0003öùù\u0004öû÷\u0004úôø\u0006î\u0002\u0001öùø\u0005öùù\u0004öû÷\u0004úôø\u0006öù÷\u0006öùö\u0007úôø\u0006öùõ\böøÿÿöøþ\u0000õýÿöûø\u0003öøý\u0001úô÷\u0007ú÷û\u0000úôö\bïü\u0006ú÷ú\u0001ïû\u0007õýÿúó\u0000ÿöøý\u0001öøü\u0002úóÿ\u0000öøý\u0001öøû\u0003úóÿ\u0000öøý\u0001ïû\u0007î\u0002\u0001úóÿ\u0000öøý\u0001úóþ\u0001öøþ\u0000öøú\u0004ú÷÷\u0004úóý\u0002öøù\u0005úóü\u0003úóû\u0004úöö\u0006öøø\u0006úóú\u0005öø÷\u0007ú÷û\u0000ðû\u0006ú÷ú\u0001ú÷ù\u0002öøö\bú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ö÷ÿ\u0000úóù\u0006ö÷þ\u0001ö÷ý\u0002úóø\u0007úöö\u0006úó÷\búôù\u0005ö÷ü\u0003ö÷û\u0004úöù\u0003ö÷ú\u0005ö÷ù\u0006ö÷ü\u0003ö÷ø\u0007öûû\u0000úöù\u0003ö÷ú\u0005ôþÿöö\u0001ÿúò\u0001ÿúò\u0000\u0000úòÿ\u0001ïü\u0006ú÷ø\u0003öøü\u0002î\u0003\u0000öøû\u0003î\u0003\u0000ïû\u0007öö\u0000\u0000ööÿ\u0001öøø\u0006ööþ\u0002ööý\u0003úöù\u0003õýÿööü\u0004îÿ\u0004ööû\u0005ôú\u0003öûû\u0000úöù\u0003õýÿîû\böüûÿúöù\u0003ö÷ú\u0005ööú\u0006öûû\u0000úöø\u0004öüø\u0002öü÷\u0003ööù\u0007ööø\böõ\u0002ÿöõ\u0001\u0000öõ\u0000\u0001öûüÿöûû\u0000úöù\u0003öúõ\u0007öûö\u0005öõÿ\u0002öõþ\u0003öüûÿúöù\u0003öûú\u0001öûõ\u0006õýÿöûø\u0003öøý\u0001öüó\u0007öûó\búö÷\u0005öõý\u0004öõü\u0005òÿ\u0000öõû\u0006öúø\u0004öõú\u0007öõù\böô\u0003ÿöú÷\u0005öô\u0002\u0000öúø\u0004öú÷\u0005öûø\u0003ööý\u0003úöù\u0003öû÷\u0004öô\u0001\u0001úòþ\u0002öùþÿöô\u0000\u0002úòý\u0003úòü\u0004úòû\u0005öôÿ\u0003úõý\u0000úòú\u0006úòù\u0007úòø\böôÿ\u0003úõù\u0004úõø\u0005úñ\u0002ÿúñ\u0001\u0000úñ\u0000\u0001öôÿ\u0003úôÿÿöôþ\u0004úòû\u0005öôý\u0005úñÿ\u0002úñþ\u0003úñý\u0004úñü\u0005úñû\u0006öôý\u0005úñû\u0006öôÿ\u0003úñú\u0007öôû\u0007öôú\böú÷\u0005öó\u0004ÿúñù\búð\u0003ÿïû\u0007úôý\u0001ïû\u0007úð\u0002\u0000úð\u0001\u0001úð\u0000\u0002öøþ\u0000ô\u0002úôù\u0005ô\u0002úôù\u0005î\u0002\u0001ú÷ø\u0003öó\u0003\u0000úðÿ\u0003öøþ\u0000öøÿÿöó\u0002\u0001öó\u0001\u0002úðÿ\u0003öøþ\u0000öøÿÿöøþ\u0000ôú\u0003öûø\u0003öó\u0000\u0003öóÿ\u0004öøý\u0001úðþ\u0004ú÷û\u0000úðý\u0005î\u0002\u0001ú÷ú\u0001ïû\u0007õýÿúó\u0000ÿöóþ\u0005ôú\u0003úðü\u0006öøý\u0001öøû\u0003úðü\u0006öøý\u0001úóþ\u0001öøþ\u0000öøú\u0004ú÷÷\u0004ô\u0002ïü\u0006ú÷ø\u0003ïû\u0007ïú\böóþ\u0005õö\u0006ôú\u0003î\u0001\u0002î\u0002\u0001öóý\u0006öøý\u0001öóü\u0007ïû\u0007öóû\bõýûÿööý\u0003úöù\u0003õýú\u0000õýù\u0001õýø\u0002õý÷\u0003õýö\u0004õýõ\u0005úöù\u0003õýÿöüú\u0000õýô\u0006öûû\u0000úöù\u0003õýó\u0007õýÿöûû\u0000úöø\u0004öüø\u0002õýò\bõüüÿööø\bõüû\u0000öüó\u0007ô\u0002õüú\u0001îü\u0007úöù\u0003öû÷\u0004öô\u0001\u0001öõþ\u0003öüûÿúöù\u0003öû÷\u0004õýÿöûö\u0005öûõ\u0006õýÿöûø\u0003öøý\u0001öüó\u0007öûó\búö÷\u0005õüù\u0002õüø\u0003õü÷\u0004òÿ\u0000õüö\u0005öõú\u0007öõù\böô\u0003ÿöúù\u0003öúø\u0004öú÷\u0005õüõ\u0006úöù\u0003öúõ\u0007öûö\u0005öõÿ\u0002úòþ\u0002úðû\u0007õüô\u0007ú÷û\u0000ðû\u0006ú÷ú\u0001ú÷ù\u0002ðú\u0007õýÿú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006úðú\bõüó\bõûýÿõûü\u0000õûû\u0001õûú\u0002ïþ\u0004úï\u0004ÿúï\u0003\u0000úï\u0002\u0001úï\u0001\u0002õûù\u0003ú÷ø\u0003ïû\u0007ôú\u0003ôú\u0003õûø\u0004öóþ\u0005õû÷\u0005õûö\u0006ôú\u0003õûø\u0004öøý\u0001õûõ\u0007öøø\u0006úï\u0000\u0003õûô\bõúþÿõúý\u0000öûû\u0000úöù\u0003õýÿîû\bõö\u0006öûû\u0000úöù\u0003õýÿõúü\u0001öûû\u0000úöø\u0004öüø\u0002õúû\u0002ööø\böõ\u0002ÿõúú\u0003õúù\u0004öüò\böûüÿöûû\u0000úöù\u0003öû÷\u0004öô\u0001\u0001õúø\u0005öûø\u0003õö\u0006öûû\u0000úöù\u0003öû÷\u0004õýÿõú÷\u0006õúö\u0007õýÿöûø\u0003õúõ\bõùÿÿúö÷\u0005öõý\u0004öõü\u0005õùþ\u0000õùý\u0001õùü\u0002õùû\u0003õùú\u0004õùù\u0005õùü\u0002öûø\u0003ööý\u0003úöù\u0003öûú\u0001öúô\búïÿ\u0004õýÿúï\u0000\u0003õö\u0006ú÷ø\u0003öùù\u0004öû÷\u0004úôø\u0006ôú\u0003öûø\u0003öøý\u0001õùø\u0006úôø\u0006õýÿöûø\u0003öøý\u0001úïþ\u0005ú÷û\u0000úïý\u0006õö\u0006ú÷ú\u0001õù÷\u0007úóÿ\u0000öøý\u0001ïû\u0007ôú\u0003úóÿ\u0000öøý\u0001úóþ\u0001õùö\böøþ\u0000ú÷÷\u0004úóý\u0002ïû\u0007ïý\u0005úïü\u0007öø÷\u0007ú÷û\u0000ðû\u0006ú÷ú\u0001ú÷ù\u0002öøö\bú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ö÷ÿ\u0000úïû\bö÷þ\u0001ö÷ý\u0002ú÷üûÿúïÿ\u0004úó÷\búôù\u0005ö÷ü\u0003õýûÿöüûÿúöù\u0003õø\u0000ÿöøø\u0006öóû\bõýûÿîü\u0007úöù\u0003õýÿõøÿ\u0000õøþ\u0001öôû\u0007ú÷üú\u0000ú÷üù\u0001ú÷üø\u0002ïü\u0006ú÷ø\u0003ïû\u0007ôú\u0003ôú\u0003õûø\u0004öøý\u0001ïû\u0007õû÷\u0005öóþ\u0005î\u0002\u0001ôú\u0003î\u0001\u0002ô\u0002õøý\u0002õøü\u0003úöù\u0003õýÿöüú\u0000õýÿõøû\u0004õøú\u0005îý\u0006ôú\u0003öûû\u0000úöù\u0003õýó\u0007õö\u0006öûû\u0000úöù\u0003õýÿöüú\u0000õøù\u0006úöø\u0004õøø\u0007õø÷\bõ÷\u0001ÿõ÷\u0000\u0000ô\u0002õüú\u0001îü\u0007úöù\u0003öûú\u0001öõÿ\u0002öüó\u0007õ÷ÿ\u0001öûû\u0000úöù\u0003öû÷\u0004öô\u0001\u0001öüó\u0007õ÷þ\u0002öøý\u0001õ÷ý\u0003õùÿÿúö÷\u0005öõý\u0004õ÷ü\u0004õ÷û\u0005õ÷ú\u0006õùü\u0002õùû\u0003öô\u0003ÿöú÷\u0005ôþÿõ÷ù\u0007öûø\u0003î\u0002\u0001öûû\u0000úöù\u0003öû÷\u0004õýÿõ÷ø\bú÷ü÷\u0003ú÷üö\u0004ö÷ü\u0003õö\u0002ÿöûû\u0000úöø\u0004ú÷üõ\u0005õö\u0001\u0000ïû\u0007öôþ\u0004ú÷üô\u0006ú÷üó\u0007ú÷üò\böôÿ\u0003úõý\u0000ú÷ûüÿú÷ûû\u0000ú÷ûú\u0001öôÿ\u0003úõù\u0004úõø\u0005ú÷ûù\u0002ú÷ûø\u0003ú÷û÷\u0004öôÿ\u0003úôÿÿöôþ\u0004ú÷üò\böôý\u0005ú÷üò\búñþ\u0003ú÷ûö\u0005ú÷ûõ\u0006ú÷ûô\u0007ðú\u0007öôþ\u0004ú÷ûó\böôÿ\u0003ú÷úýÿõö\u0000\u0001öó\u0004ÿú÷úü\u0000î\u0002\u0001ú÷ø\u0003õöÿ\u0002ô\u0002úðÿ\u0003öøþ\u0000öøÿÿöøþ\u0000õö\u0006õöþ\u0003ô\u0002úðÿ\u0003õöý\u0004õöü\u0005öøý\u0001õöû\u0006öûø\u0003öøý\u0001ú÷úû\u0001ú÷û\u0000ú÷úú\u0002î\u0002\u0001ú÷ú\u0001ïû\u0007õýÿúó\u0000ÿöøý\u0001öøü\u0002úðü\u0006öøý\u0001öøû\u0003úðü\u0006öøý\u0001úóþ\u0001öøþ\u0000ðú\u0007öøþ\u0000ú÷÷\u0004ô\u0002ïü\u0006ú÷ø\u0003ïû\u0007ôú\u0003ôú\u0003õöú\u0007öøû\u0003öóý\u0006öøý\u0001õöù\bõöú\u0007õõ\u0003ÿöøø\u0006ïû\u0007öóû\bõõ\u0002\u0000öûû\u0000úöù\u0003õýÿõõ\u0001\u0001õýø\u0002îþ\u0005õõ\u0000\u0002öûû\u0000úöù\u0003ö÷ú\u0005îý\u0006öüûÿúöù\u0003ö÷ú\u0005õøù\u0006úöø\u0004õøø\u0007õüüÿõõÿ\u0003õúù\u0004öüó\u0007õõþ\u0004öûüÿöûû\u0000úöù\u0003öûú\u0001öõÿ\u0002öüó\u0007õõý\u0005öüûÿúöù\u0003öû÷\u0004õýÿöûö\u0005õõü\u0006õúö\u0007õýÿöûø\u0003öøý\u0001õõû\u0007úö÷\u0005öõý\u0004õ÷ü\u0004õ÷û\u0005ôþÿõùý\u0001õõú\bõô\u0004ÿôþÿõ÷ù\u0007õüõ\u0006úöù\u0003öúõ\u0007õ÷ø\bú÷ü÷\u0003ú÷úù\u0003õô\u0003\u0000ú÷û\u0000õô\u0002\u0001õýÿú÷ú\u0001ú÷ù\u0002ðú\u0007õýÿú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ú÷úø\u0004öõ\u0006ðù\bõô\u0001\u0002õô\u0000\u0003õôÿ\u0004õôþ\u0005ú÷ú÷\u0005ú÷úö\u0006ú÷úõ\u0007ú÷úô\bïý\u0005ïü\u0006ú÷ø\u0003ïû\u0007ôú\u0003öóý\u0006î\u0004ÿôú\u0003î\u0001\u0002î\u0002\u0001ôú\u0003õûø\u0004öøý\u0001õõ\u0003ÿïû\u0007öøø\u0006ú÷ùþÿõôý\u0006õôü\u0007îþ\u0005õõ\u0000\u0002öûû\u0000úöù\u0003õýÿöüú\u0000îý\u0006õö\u0006öûû\u0000úöù\u0003ö÷ú\u0005õøù\u0006úöø\u0004öüø\u0002õúû\u0002ööø\bõ÷\u0001ÿõôû\böüó\u0007öõ\u0000\u0001ôþûÿúöù\u0003öûú\u0001õõü\u0006öúü\u0000ôþú\u0000úöù\u0003öûú\u0001õõü\u0006õúö\u0007ôþù\u0001öøý\u0001õ÷ý\u0003õùÿÿúö÷\u0005õüù\u0002õüø\u0003öúü\u0000õùþ\u0000ôþø\u0002öõú\u0007öõù\bõùú\u0004õ÷ù\u0007öúö\u0006öûû\u0000úöù\u0003öû÷\u0004ôþ÷\u0003öõÿ\u0002ïý\u0005ú÷ùý\u0000öùþÿôþö\u0004ú÷ùü\u0001ú÷ùû\u0002ú÷ùú\u0003öùû\u0002úõý\u0000ú÷ùù\u0004ú÷ùø\u0005ú÷ù÷\u0006öùû\u0002úõù\u0004úõø\u0005ú÷ùö\u0007ú÷ùõ\bú÷øÿÿöùû\u0002úôÿÿöùý\u0000ú÷ùú\u0003ðú\u0007öùý\u0000ú÷ùú\u0003öùû\u0002õýÿú÷ùþÿî\u0002\u0001ú÷ø\u0003öùù\u0004öû÷\u0004úôø\u0006ôþõ\u0005öùù\u0004öû÷\u0004úôø\u0006öùõ\bôþô\u0006ôþù\u0001öøý\u0001ú÷øþ\u0000ú÷û\u0000ú÷øý\u0001î\u0002\u0001ú÷ú\u0001ïû\u0007õýÿúó\u0000ÿöøý\u0001ïû\u0007ôú\u0003úóÿ\u0000öøý\u0001ïû\u0007õö\u0006úóÿ\u0000öøý\u0001úóþ\u0001öøþ\u0000ðú\u0007öøþ\u0000ú÷÷\u0004úóý\u0002ïý\u0005öùû\u0002ú÷øü\u0002ú÷øû\u0003ú÷ùý\u0000öøø\u0006ú÷øú\u0004öø÷\u0007ú÷û\u0000õô\u0002\u0001õýÿú÷ú\u0001ú÷ù\u0002öøö\bú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ö÷ÿ\u0000ú÷øù\u0005ö÷þ\u0001ö÷ý\u0002ú÷øø\u0006ú÷ø÷\u0007úó÷\búôù\u0005öøø\u0006öóû\bõýûÿöüûÿúöù\u0003ö÷ú\u0005ö÷ù\u0006ö÷ü\u0003õýûÿîü\u0007úöù\u0003ôþó\u0007õøþ\u0001öôû\u0007ú÷øö\bú÷÷\u0000ÿú÷÷ÿ\u0000ïü\u0006ú÷ø\u0003öøü\u0002öóý\u0006öóþ\u0005ôþò\bõöú\u0007ôýüÿî\u0003\u0000õõ\u0003ÿöøø\u0006ïû\u0007ôýû\u0000öûû\u0000úöù\u0003õýú\u0000õøû\u0004õôü\u0007õý÷\u0003ôýú\u0001îü\u0007úöù\u0003õýÿîû\böüûÿúöù\u0003õýó\u0007öüù\u0001úöø\u0004õøø\u0007öüõ\u0005öõ\u0001\u0000ôýù\u0002ôýø\u0003ôú\u0003öûû\u0000úöù\u0003öúõ\u0007öûö\u0005öõÿ\u0002öüó\u0007õõý\u0005öüûÿúöù\u0003öûú\u0001öûõ\u0006õýÿöûø\u0003öøý\u0001õ÷ý\u0003õùÿÿúö÷\u0005õüù\u0002ôý÷\u0004óú\u0004õùý\u0001öúø\u0004öõú\u0007öõù\bôýö\u0005ôþÿõ÷ù\u0007öúö\u0006öûû\u0000úöù\u0003öúõ\u0007õ÷ø\bú÷÷þ\u0001öùþÿú÷÷ý\u0002ú÷÷ü\u0003ú÷÷û\u0004öùþÿúõý\u0000ú÷÷ú\u0005ú÷÷ù\u0006ú÷÷ø\u0007öùþÿúõù\u0004úõø\u0005ú÷÷÷\bú÷÷ø\u0007ú÷ö\u0001ÿöùþÿúôÿÿôýõ\u0006ú÷÷û\u0004ðú\u0007ôýõ\u0006ú÷÷û\u0004úñþ\u0003ú÷ö\u0000\u0000ú÷öÿ\u0001ú÷öþ\u0002ôýô\u0007ú÷öþ\u0002öùþÿú÷öý\u0003öôû\u0007ôýó\bôüýÿôüü\u0000ú÷öü\u0004î\u0002\u0001ú÷ø\u0003öó\u0003\u0000úðÿ\u0003õöý\u0004öù÷\u0006ôüû\u0001ô\u0002úðÿ\u0003õöý\u0004õöü\u0005öøý\u0001öøÿÿöøþ\u0000ôþù\u0001öøý\u0001ú÷öû\u0005ú÷û\u0000ú÷öú\u0006î\u0002\u0001ú÷ú\u0001ïû\u0007õýÿúó\u0000ÿöóþ\u0005ôú\u0003úðü\u0006öøý\u0001ïû\u0007õö\u0006úðü\u0006öøý\u0001úóþ\u0001õùö\böøþ\u0000ú÷÷\u0004ô\u0002ïü\u0006ú÷ø\u0003ôüú\u0002õöú\u0007ïû\u0007õû÷\u0005öøý\u0001ïû\u0007öö\u0000\u0000öøý\u0001öóü\u0007ïû\u0007öóû\bõýûÿööý\u0003úöù\u0003ö÷ú\u0005õýÿõøû\u0004ôüù\u0003õúý\u0000öûû\u0000úöù\u0003õýÿôüø\u0004öûû\u0000úöù\u0003õýÿîû\böüù\u0001úöø\u0004öüø\u0002õýò\böüõ\u0005öõ\u0001\u0000öõ\u0000\u0001öûüÿöûû\u0000úöù\u0003öû÷\u0004ôþ÷\u0003õõü\u0006öúü\u0000öûø\u0003öüûÿúöù\u0003öû÷\u0004õýÿõ÷ø\böüó\u0007õ÷þ\u0002ôü÷\u0005öûó\búö÷\u0005öõý\u0004öõü\u0005òÿ\u0000öõû\u0006öúø\u0004öú÷\u0005õùû\u0003öô\u0003ÿöúù\u0003ôüö\u0006î\u0002\u0001öûû\u0000úöù\u0003öúõ\u0007öûö\u0005öõÿ\u0002ú÷öù\u0007ú÷öø\bôüõ\u0007ú÷û\u0000ðû\u0006ú÷ú\u0001ú÷ù\u0002öøö\bú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ú÷õ\u0002ÿôüô\böõ\u0006ôûþÿö÷þ\u0001ôûý\u0000ôûü\u0001ôûû\u0002ú÷õ\u0001\u0000ú÷õ\u0000\u0001ú÷õÿ\u0002ú÷õþ\u0003ôûú\u0003ú÷ø\u0003õù÷\u0007öóý\u0006öóþ\u0005ïú\böøý\u0001õöù\bõûø\u0004öøý\u0001ïû\u0007ô\u0002ïû\u0007öùû\u0002ú÷õý\u0004õýÿôûù\u0004ôûø\u0005ôû÷\u0006úöù\u0003õýÿöüú\u0000ôûö\u0007öûû\u0000úöù\u0003õýÿöüú\u0000ôûõ\bõö\u0006öûû\u0000ú÷õü\u0005ôúÿÿôúþ\u0000ôúý\u0001ôúü\u0002ôúû\u0003ôúú\u0004öûû\u0000úöù\u0003öûú\u0001ôúù\u0005ôúø\u0006ööý\u0003úöù\u0003öúõ\u0007ôú÷\u0007ôúö\böùø\u0005ôù\u0000ÿôùÿ\u0000ú÷õû\u0006ôùþ\u0001ôùý\u0002ôùü\u0003óú\u0004ôþø\u0002ôùû\u0004õùú\u0004õùù\u0005õùü\u0002öûø\u0003öüù\u0001úöù\u0003öû÷\u0004ôþ÷\u0003ôùú\u0005ú÷õú\u0007õýÿõýÿú÷õý\u0004ú÷õù\bôþö\u0004ú÷ô\u0003ÿöø÷\u0007ú÷û\u0000õô\u0002\u0001õýÿú÷ú\u0001ú÷ù\u0002öøö\bú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ö÷ÿ\u0000ú÷ô\u0002\u0000ôùù\u0006ú÷ô\u0001\u0001ú÷õú\u0007úó÷\búôù\u0005ôùø\u0007î\u0002\u0001öûû\u0000úöù\u0003õýÿöüú\u0000ôù÷\bôø\u0001ÿôø\u0000\u0000ôú\u0003öûû\u0000úöù\u0003ôþó\u0007ôøÿ\u0001ôøþ\u0002ú÷ô\u0000\u0002ú÷ôÿ\u0003ú÷ôþ\u0004ïü\u0006ú÷ø\u0003õù÷\u0007ôú\u0003î\u0001\u0002ôú\u0003öóý\u0006öøý\u0001ïû\u0007î\u0002\u0001öóý\u0006öøý\u0001ïû\u0007ô\u0002ôøý\u0003ïû\u0007ôøü\u0004õýÿöûû\u0000úöù\u0003ö÷ú\u0005ôøû\u0005ôøú\u0006ôøù\u0007ôøø\böûû\u0000úöù\u0003ô÷\u0002ÿööý\u0003úöù\u0003ô÷\u0001\u0000ô÷\u0000\u0001öûû\u0000ú÷õü\u0005ôúÿÿô÷ÿ\u0002ô÷þ\u0003ôúü\u0002ô\u0002ôúü\u0002ôúú\u0004öûû\u0000úöù\u0003öû÷\u0004öô\u0001\u0001ôúü\u0002ô÷ý\u0004öûû\u0000úöù\u0003öûú\u0001öõÿ\u0002ôúü\u0002ôúö\böûø\u0003ô÷ü\u0005ôùÿ\u0000ú÷õû\u0006ôùþ\u0001ô÷û\u0006òÿ\u0000ôþÿõùý\u0001õõú\böúú\u0002öõú\u0007õùù\u0005öúø\u0004öú÷\u0005ô÷ú\u0007öûû\u0000úöù\u0003öûú\u0001ôùú\u0005ú÷ôý\u0005ú÷üö\u0004ôýõ\u0006ôùø\u0007öüûÿú÷õü\u0005öô\u0000\u0002ú÷ôü\u0006ú÷ôû\u0007ú÷ôú\bõýÿö÷ù\u0006ú÷ó\u0004ÿô÷ù\bú÷ó\u0003\u0000ú÷ó\u0002\u0001ú÷ôú\böùþÿôö\u0002\u0000ú÷üõ\u0005ô\u0002ôö\u0001\u0001ú÷ó\u0001\u0002ôö\u0000\u0002ôöÿ\u0003ôöþ\u0004ï\u0007ôû\u0002õýÿú÷ó\u0000\u0003ú÷óÿ\u0004ïü\u0006ú÷ø\u0003ïû\u0007õýÿôú\u0003õûø\u0004öøý\u0001ôüú\u0002õûø\u0004öøý\u0001ïû\u0007öö\u0000\u0000öóþ\u0005ô\u0002ôöý\u0005ôöü\u0006öûû\u0000úöù\u0003õýú\u0000ôöû\u0007ôöú\bôõ\u0004ÿöûû\u0000úöù\u0003ô÷\u0002ÿööý\u0003úöù\u0003ö÷ú\u0005ôûõ\bõö\u0006öûû\u0000ú÷õü\u0005ôõ\u0003\u0000ôõ\u0002\u0001ôõ\u0001\u0002ôõ\u0000\u0003ôþûÿúöù\u0003öúõ\u0007öûö\u0005ôúù\u0005ôõÿ\u0004öúö\u0006öûû\u0000úöù\u0003öûú\u0001öõÿ\u0002ôúü\u0002ôõþ\u0005öøý\u0001ôõý\u0006ú÷õû\u0006ôõü\u0007ôõû\bõ÷ú\u0006õõú\böúú\u0002öú÷\u0005ôþÿõùù\u0005ôüö\u0006õýÿöûû\u0000úöù\u0003öûú\u0001öõÿ\u0002öùý\u0000ú÷ôý\u0005ú÷óþ\u0005ú÷óý\u0006ú÷óü\u0007ú÷óû\bôú\u0003úöýûÿúöýú\u0000óÿûÿúöýù\u0001úöýø\u0002úöý÷\u0003úöýö\u0004úöýõ\u0005úöýô\u0006óÿûÿõýÿúöýó\u0007úöýò\bôú\u0003ðú\u0007úöüüÿúöüû\u0000úò\u0005úöüú\u0001úöüù\u0002úöüø\u0003úöü÷\u0004úöüö\u0005óÿûÿúöüõ\u0006úöüô\u0007úöüó\bïû\u0007ïý\u0005úöûýÿúöûü\u0000öøø\u0006úöûû\u0001úöûú\u0002óÿú\u0000óÿù\u0001úöûù\u0003òÿ\u0000úöûø\u0004õýÿõû\u0001úöû÷\u0005óÿø\u0002óÿö\u0004úöûö\u0006óÿõ\u0005óÿô\u0006úó\u0004úò\u0005úöûõ\u0007óÿûÿúöûô\búöýõ\u0005úöúþÿôú\u0003úöúý\u0000úöúü\u0001úöúû\u0002úôý\u0001úöúú\u0003úöúù\u0004úöúø\u0005úöú÷\u0006óÿó\u0007õýÿúöúö\u0007óÿò\búöûö\u0006óþüÿóþû\u0000úö\u0001óþú\u0001úó\u0004úò\u0005úöúõ\búöú÷\u0006úöúû\u0002úöùÿÿôú\u0003úöùþ\u0000úöùý\u0001úöüû\u0000úò\u0005ñú\u0006úô\u0003óþù\u0002õü\u0000úöùü\u0002úöùû\u0003óþø\u0003óþ÷\u0004óþö\u0005úöùú\u0004óþõ\u0006õýÿúöùù\u0005òÿ\u0000úó\u0004úò\u0005úöùø\u0006öùû\u0002ôöü\u0006öûû\u0000úöù\u0003õýÿõøÿ\u0000ôþÿóþô\u0007úöù÷\u0007óþó\bóýýÿô\u0002óýü\u0000óýû\u0001óýú\u0002úöùö\bóýù\u0003óýø\u0004óý÷\u0005óýö\u0006úöø\u0000ÿóýõ\u0007óýô\bóüþÿóüý\u0000óüü\u0001ñþ\u0002óüû\u0002óüú\u0003óüù\u0004ôú\u0003óüø\u0005óü÷\u0006óýû\u0001ôú\u0003óüö\u0007öú÷\u0005õü\u0000óüõ\bóûÿÿòÿ\u0000öûö\u0005óûþ\u0000óûý\u0001öûö\u0005óûü\u0002óýû\u0001òÿ\u0000óûû\u0003óûú\u0004óüþÿô\u0002óûù\u0005óûø\u0006óû÷\u0007óýõ\u0007öú÷\u0005óûö\bôú\u0003öúø\u0004óú\u0000ÿóúÿ\u0000óúþ\u0001öú÷\u0005öûö\u0005óúý\u0002öúø\u0004òÿ\u0000óúü\u0003ôû\u0002ôú\u0003óýõ\u0007óúû\u0004ô\u0002óúú\u0005öúø\u0004óúù\u0006óúø\u0007ôú\u0003óüö\u0007óú÷\bóù\u0001ÿóù\u0000\u0000úöøÿ\u0000öûö\u0005ôû\u0002úöøþ\u0001úöúõ\búöúû\u0002ú÷óþ\u0005úöýûÿõö\u0006õö\u0006òû\u0004úöøý\u0002óü\u0002ï\u0007ô\u0002ú÷ó\u0001\u0002õö\u0006õö\u0006ï\u0007ô\u0002ú÷ùý\u0000õö\u0006õö\u0006òû\u0004úòû\u0005õ\u0001ô\u0002ú÷÷þ\u0001úöøü\u0003óùÿ\u0001óú\u0004ôý\u0000ï\u0007úöøû\u0004öû\u0000úöøú\u0005úöøù\u0006úöøø\u0007úöøø\u0007úöøü\u0003óùþ\u0002óù\u0005úöøû\u0004öû\u0000úöø÷\búö÷\u0001ÿúö÷\u0000\u0000úôù\u0005öôÿ\u0003úõý\u0000ðú\u0007óùý\u0003úö÷ÿ\u0001úö÷þ\u0002úö÷ý\u0003úöøü\u0003óùü\u0004óú\u0004ôý\u0000ï\u0007úöøû\u0004öû\u0000úö÷ü\u0004úö÷û\u0005úö÷ú\u0006úö÷ú\u0006úöøü\u0003óùû\u0005òÿ\u0000ôþÿôý\u0000ï\u0007úöøû\u0004öû\u0000úö÷ù\u0007úö÷ø\búöö\u0002ÿúöö\u0002ÿúöøü\u0003óùú\u0006ôý\u0000ï\u0007úöøû\u0004öû\u0000úöö\u0001\u0000úöö\u0000\u0001úööÿ\u0002úööÿ\u0002úööþ\u0003óùù\u0007òÿ\u0000óùø\bï\u0007úööý\u0004õö\u0006ï\u0007úööü\u0005úööû\u0006úööú\u0007úôù\u0005öôý\u0005óø\u0002ÿóø\u0001\u0000ô\u0002ú÷ûó\búööþ\u0003óø\u0000\u0001ð\u0006ï\u0007úööý\u0004öû\u0000úööù\búöõ\u0003ÿúöõ\u0002\u0000úôù\u0005öùû\u0002úõù\u0004úõø\u0005óøÿ\u0002ô\u0002úöõ\u0001\u0001ú÷ùõ\bú÷øÿÿúöõ\u0000\u0002õýÿúöõÿ\u0003ôú\u0003úöõÿ\u0003úöõþ\u0004óøþ\u0003úöõý\u0005óøý\u0004úöõý\u0005úöõü\u0006ôú\u0003úöõû\u0007õýÿúöõû\u0007úöõú\bôú\u0003úöô\u0004ÿõýÿúöô\u0004ÿúöô\u0003\u0000óøü\u0005úöô\u0002\u0001óøû\u0006úöô\u0002\u0001úöô\u0001\u0002óøú\u0007úöô\u0000\u0003óøù\búöô\u0000\u0003úöôÿ\u0004õýÿúöôþ\u0005ôú\u0003úöôþ\u0005úöôý\u0006õýÿúöôü\u0007ôú\u0003úöôü\u0007úöôû\bõýÿúõþûÿôú\u0003úõþûÿúõþú\u0000õýÿúõþù\u0001ôú\u0003úõþùî\u0005íþ\u0001\u00001³\bÿéDÓèÿé/Ïü\u0003øýíþ\fè\u0006õüýì\u001fÙ\bíû\tü\fÚ\u000eè\n\u001cÊþ\fè\u0006õüýì\u001cëìþþû%Üê\u001aåê\u0010î\u0005íþ\u0001\u00001³\bÿéDÞáç/Ê\fòõýì\"Ù\u0006öþøÿî ãì\u000e\tÚ\u000eè\n\u0013çé\u0003î\u0005íþ\u0001\u00001º÷@ÖÕ\u0001ú\nó%Òø\u0007óô\u0006ìø\tü\rèÿðó\u0006÷\u0003ýì(Öø\büð&Ùê\u0006õü\u001eáç æ÷\u0003ñõüî\u0005íþ\u0001\u00001²\t\u0000øýìAäÈ\u0003\nî\u0005þúñ\u0002\u0014Þñú\u0019èÿéýì\u001fêùó\u0001ü\u000fÜ÷\u0005ð\u0006õü#Òø&Ðþõ\u0000\u0004æ\u0010.½\u0006î\u00024Úèó\u0000ýê\u0004æ\u0010.½\u0006î\u00024·\búõ\u0002ýêAÜãì\u0007ô\u0006öó\u0002ÿ\u0001\nÝ\u0004æ\u0010.½\u0006î\u00024Úèó\u0000ýê4\u0004æ\u0010.½\u0006î\u00024ÛÔ\u0003\u0006øîøü\u0002\fððò\u000bî\u0005íþ\u0001\u00001Æïüõ\nòõAæÏüõ\nèÿ\u0018à\fìû\u0006îýì-Üé\t\u001dÏüõ\nèÿî\u0005íþ\u0001\u00001Æïüõ\nòõAæÏüõ\nèÿýì.Ìûÿþ\u0001ýè\u0006õü&Ïüõ\nèÿ\u0004æ\u0010.½\u0006î\u00024Õçñþó\u0011úñ\u0002ýì,Ýçý\tö\u0004\u0006\u0004æ\u0010.½\u0006î\u00024×Ø\u0002õ\u0006÷\u0003\u001bÈ\u0010ùð÷\u0006õüî\u0005íþ\u0001\u00001º÷@ÝØûú\u0006îï(Øûú\u0006î\u0004æ\u0010.½\u0006î\u00024ÝØü\u0002\u0004æ\u0010.´ü\u0006ø9èÊû\fã(Þñú\u0004æ\u0010.´ü\u0006ø9ÝÞñúøûî\u0005íþ\u0001\u00001º÷@çÈ\u0007ø\u0003ù\u0006úôî\u0005íþ\u0001\u00001º÷@çÈ\u0007ø\u0003;É\fîú\u0005õü\bô\u0002ÿé\týì\u001fêùó\u0005õý\u0012èï\u0003\u0004æ\u0010.´ü\u0006ø9ÝØ\u0007ýð\u0002ýì+Úú\u0000ç\u0004óýì#æî\u0002í\u000fõýýì\u001fêùó\u0001ü\u000fÜ÷\u0005ð\u0006õü\u0015Ö\u0004\u0006î\u0005íþ\u0001\u00001Âð\fì\u0003ú\u0001ë@æÏþøøê\u0006\u0000ýì\u001cëìþþû!Ï\u0004\u0001ê\u0006õü\u0004æ\u0010.½\u0006î\u00024àØû\u0002ù\u0001ð&Ùûùíû)È\u0010ùð÷\u0006õüî\u0005íþ\u0001\u00001³\bÿéDÓèÿéNÒãÿéùþ\b\rÞ\u0006ý\u0007ñ\u0001\u0013ãÿéùþ\b\rÞ\u0006ýýì#Øü\u0002\u0012Ù\bíû\u001aæ÷\u0003ñõüî\u0005íþ\u0001\u00001µ\nèÿAÕêèÿ\u001aÜ\u0006øôö\u0005úè$ä\u0004æ\u0010.½\u0006î\u00024æÖ\u0002ê\u001aéï÷\u000bò\u0006ùïü\u0006ýèù\u000eêúý\u0004ö\u0002\u0004æ\u0010.½\u0006î\u00024äÈ\u0010ùð÷\u0006õü÷\u0000úö\u0001úõ\u0002úô\u0003úó\u0004úò\u0005ó÷\u0003ÿúñ\u0006ó÷\u0002\u0000úð\u0007ó÷\u0001\u0001úï\bú÷üÿõö\u0006õö\u0006òû\u0004ú÷û\u0000óü\u0002ï\u0007ô\u0002úð\u0007ú÷ú\u0001ó÷\u0000\u0002òÿ\u0000óùø\bï\u0007ú÷ù\u0002õö\u0006ï\u0007ú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ïü\u0006ó÷ÿ\u0003ô\u0002úð\u0007ú÷õ\u0006ò\u0000ÿòÿ\u0000ôþÿôý\u0000ï\u0007ú÷ô\u0007öû\u0000ú÷ó\búöýÿúöü\u0000ôú\u0003ó÷þ\u0004úñ\u0006úöû\u0001ó÷ý\u0005úöú\u0002óþø\u0003úöú\u0002úöù\u0003õýÿúöø\u0004ôú\u0003úöø÷\u0000úö\u0001úõ\u0002úô\u0003úó\u0004úò\u0005úñ\u0006õýÿúð\u0007úï\bõö\u0006õö\u0006ï\u0007ô\u0002ú÷üÿõ\u0001ô\u0002ú÷û\u0000ú÷ú\u0001ó÷ü\u0006óú\u0004ôý\u0000ï\u0007ú÷ù\u0002õö\u0006ï\u0007ú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷ö\u0005ú÷ú\u0001ó÷û\u0007ð\u0006ï\u0007ú÷ù\u0002öû\u0000ú÷õ\u0006ú÷ô\u0007ú÷ó\búöýÿúö\u0001ðú\u0007úöü\u0000ô\u0002úöû\u0001úöú\u0002úöù\u0003úöø\u0004ó÷ú\búö÷\u0005óö\búö÷\u0005úöö\u0006ñ\u0001ÿúöõ\u0007óö\u0004ÿúöõ÷\u0000úö\u0001úõ\u0002úô\u0003úó\u0004úò\u0005úñ\u0006úð\u0007ôú\u0003úï\bú÷üÿóö\u0003\u0000ú÷û\u0000óö\u0002\u0001ú÷ú\u0001óþù\u0002õü\u0000ú÷ù\u0002ú÷ø\u0003óþø\u0003óúÿ\u0000óö\u0001\u0002õýÿú÷÷\u0004óÿõ\u0005óÿô\u0006ú÷ö\u0005ú÷õ\u0006ú÷ô\u0007óÿûÿú÷ó\bú÷ô\u0007úöýÿúöü\u0000óÿûÿúöû\u0001úöú\u0002úöù\u0003óü\u0002ï\u0007ô\u0002úöø\u0004ò\u0004úöù\u0003úö÷\u0005óö\u0000\u0003ð\u0006ï\u0007úöö\u0006öû\u0000úöõ\u0007úöô\búõþÿúõþÿúö÷\u0005óöÿ\u0004ôý\u0000ï\u0007úöö\u0006õö\u0006ï\u0007úõý\u0000úõü\u0001úõû\u0002úò\u0005úñ\u0006úð\u0007ôú\u0003úï\bú÷üÿúõú\u0003óöþ\u0005úõù\u0004óö\búõù\u0004úõø\u0005óöý\u0006úõ÷\u0006óöü\u0007úõ÷\u0004æ\u0010.½\u0006î\u00024ÖÚý\u0004ö\u0002 È\u0007ø\u0003úîýì+Ðõ\u000eñ\u0002\fîì\u0017æ÷\u0003ñõüî\u0005íþ\u0001\u00001´ü\u0006ø9ÕÖ\u0004\u0006ü\tððò\u000bïýøÿ\u0002è\u001fà$Õø\tèìû\u0006ò\u0005ýì\"ãíû\rõý÷\u0000óöû\bõýÿúö\u0001òÿ\u0000úõ\u0002óþø\u0003óúÿ\u0000ò\u0000ûÿõýÿúô\u0003õü\u0000úó\u0004úò\u0005ò\u0000ú\u0000úñ\u0006óÿù\u0001ïþ\u0004òÿ\u0000úð\u0007õýÿúï\bò\u0000ù\u0001ú÷üÿóþú\u0001úó\u0004úò\u0005ò\u0000ø\u0002ú÷û\u0000ú÷ú\u0001ú÷ù\u0002úò\u0005ò\u0000÷\u0003ôú\u0003ú÷ø\u0003ú÷÷\u0004ú÷ù\u0002úò\u0005ò\u0000ö\u0004ú÷ö\u0005ò\u0000õ\u0005ò\u0000ô\u0006ú÷õ\u0006ò\u0000ó\u0007ú÷ô\u0007ú÷ó\böøö\búöýÿúöü\u0000úöû\u0001úöú\u0002úöù\u0003ôüô\bï\u0003ÿï\u0002\u0000ôùù\u0006ò\u0000ò\bòÿüÿïþ\u0004úöø\u0004úö÷\u0005úöö\u0006úöõ\u0007òÿû\u0000úöýÿïû\u0007ôú\u0003öóý\u0006öøý\u0001ïû\u0007õö\u0006ôú\u0003î\u0001\u0002î\u0002\u0001ôú\u0003õûø\u0004ööÿ\u0001òÿú\u0001úöô\bõýÿõúú\u0003òÿù\u0002òÿø\u0003öûû\u0000úõþÿòÿ÷\u0004õö\u0006öûû\u0000úõþÿòÿ÷\u0004õýÿöûû\u0000úõý\u0000òÿö\u0005òÿõ\u0006òÿô\u0007òÿó\bòþýÿòþü\u0000õüø\u0003ôþûÿúõþÿöûú\u0001òþû\u0001òþú\u0002öûû\u0000úõþÿöû÷\u0004õýÿõ÷ø\bòþù\u0003õýÿöûø\u0003öøý\u0001òþü\u0000òþø\u0004úõü\u0001öüö\u0004õüüÿõùÿÿòþ÷\u0005õüö\u0005ôùû\u0004ôýö\u0005òþö\u0006òþõ\u0007öûû\u0000úõþÿöûú\u0001öõÿ\u0002óö\u0003\u0000úõû\u0002òþô\bú÷õ\u0006òýþÿõýÿú÷ô\u0007úõú\u0003ðú\u0007ðú\u0007úöü\u0000úõù\u0004ïû\u0007ïý\u0005úõø\u0005úõ÷\u0006úõö\u0007öøø\u0006úõõ\búôÿÿúôþ\u0000úôý\u0001öøø\u0006úôü\u0002úôû\u0003úôú\u0004úôý\u0001úôù\u0005öøø\u0006úôø\u0006ïý\u0005úõö\u0007ðú\u0007ïý\u0005úõö\u0007òýý\u0000úöô\búô÷\u0007ïû\u0007úôö\bïû\u0007úó\u0000ÿúóÿ\u0000úóþ\u0001öùú\u0003úóý\u0002ô\u0002úóý\u0002ïü\u0006úöýÿõùø\u0006úóü\u0003î\u0002\u0001öùø\u0005öùù\u0004öû÷\u0004úóü\u0003ôþõ\u0005öùù\u0004öû÷\u0004úóü\u0003õöü\u0005òýü\u0001õýÿöùø\u0005úóû\u0004ú÷õ\u0006úóú\u0005ïü\u0006ú÷ô\u0007ïû\u0007õýÿúóù\u0006öóþ\u0005ôú\u0003úóø\u0007öøý\u0001öøû\u0003úóø\u0007õûö\u0006úóø\u0007öøý\u0001úõú\u0003öøþ\u0000öøú\u0004úöü\u0000úó÷\bòýû\u0002úò\u0001ÿúò\u0000\u0000úòÿ\u0001óÿûÿúòþ\u0002ò\u0000ô\u0006ú÷õ\u0006ò\u0000ó\u0007ú÷ô\u0007ú÷ó\böøö\búöýÿúöü\u0000úöû\u0001úöú\u0002ö÷ÿ\u0000úòý\u0003ö÷þ\u0001ö÷ý\u0002úòü\u0004úõû\u0002úòû\u0005úóý\u0002òýú\u0003òýù\u0004úõþÿòýø\u0005òý÷\u0006ôú\u0003öûû\u0000úõþÿôþó\u0007ôøÿ\u0001öôú\búòú\u0006úòù\u0007úòø\bïü\u0006úöýÿôüú\u0002õûø\u0004î\u0004ÿöóý\u0006öøý\u0001õöù\bõûø\u0004ööÿ\u0001òýö\u0007ôûö\u0007öûû\u0000úõþÿö÷ú\u0005òýõ\bòüÿÿòüþ\u0000òüý\u0001ôú\u0003öûû\u0000úõþÿõýÿòüü\u0002öûû\u0000úõþÿòÿ÷\u0004öüù\u0001úõý\u0000òüû\u0003òüú\u0004òÿô\u0007õüüÿòüù\u0005òüø\u0006õüø\u0003öûø\u0003îü\u0007úõþÿöûú\u0001öõÿ\u0002òþü\u0000òü÷\u0007öûø\u0003öüûÿúõþÿöû÷\u0004õýÿöûö\u0005òüö\bôþù\u0001òû\u0000ÿòûÿ\u0000òûþ\u0001úõü\u0001òûý\u0002òü÷\u0007òûü\u0003ôþÿôþø\u0002öú÷\u0005ôþÿõô\u0004ÿôþÿõ÷ù\u0007õüõ\u0006úõþÿöû÷\u0004õýÿõ÷ø\búñ\u0002ÿòþô\bú÷õ\u0006òýþÿõýÿú÷ô\u0007úõú\u0003òûû\u0004úöü\u0000úõù\u0004òûú\u0005úñ\u0001\u0000úñ\u0000\u0001úñÿ\u0002öùþÿúõõ\búñþ\u0003úñý\u0004úñü\u0005öùþÿúôü\u0002úôû\u0003úñû\u0006úñü\u0005úñú\u0007öùþÿúôø\u0006ôýõ\u0006úñÿ\u0002ôýô\u0007úñÿ\u0002úñù\búð\u0003ÿúð\u0002\u0000úð\u0001\u0001ôýô\u0007úð\u0001\u0001öùþÿúð\u0000\u0002òûù\u0006òûø\u0007úðÿ\u0003úðþ\u0004ïû\u0007úôö\bïû\u0007úðý\u0005úðü\u0006úðû\u0007öùú\u0003úóý\u0002ô\u0002úóý\u0002î\u0002\u0001úöýÿõöÿ\u0002ô\u0002úðú\böøþ\u0000öøÿÿöøþ\u0000ôþõ\u0005õöÿ\u0002ô\u0002úðú\bõöý\u0004õöü\u0005öøý\u0001ôþô\u0006õýÿöûø\u0003öøý\u0001úï\u0004ÿú÷õ\u0006úï\u0003\u0000î\u0002\u0001ú÷ô\u0007ïû\u0007õýÿúóù\u0006öøý\u0001öøü\u0002úï\u0002\u0001öóþ\u0005õö\u0006úï\u0002\u0001öøý\u0001úõú\u0003öøþ\u0000öøú\u0004úöü\u0000ô\u0002ïü\u0006úöýÿôüú\u0002î\u0001\u0002õö\u0006ôú\u0003õûø\u0004öøý\u0001õöù\bõûø\u0004öøý\u0001õõ\u0003ÿóÿûÿòû÷\bööý\u0003úõþÿõýÿööü\u0004òú\u0001ÿòüþ\u0000òüý\u0001ôú\u0003öûû\u0000úõþÿö÷ú\u0005òüý\u0001öüûÿúõþÿõýÿòú\u0000\u0000öüù\u0001úõý\u0000òüû\u0003õõþ\u0004òúÿ\u0001òúþ\u0002òüù\u0005òúý\u0003öûø\u0003îü\u0007úõþÿöûú\u0001öõÿ\u0002òþü\u0000òúü\u0004öûû\u0000úõþÿöû÷\u0004ôþ÷\u0003òúû\u0005òúú\u0006òúù\u0007òúø\búõü\u0001òûý\u0002òü÷\u0007òÿ\u0000òÿ\u0000ôþÿõùý\u0001õõú\böõù\bõùú\u0004õùù\u0005öúø\u0004öú÷\u0005öûø\u0003ööý\u0003úõþÿöû÷\u0004öô\u0001\u0001úï\u0001\u0002úï\u0000\u0003òù\u0002ÿú÷õ\u0006öôÿ\u0003õýÿú÷ô\u0007ú÷ó\böøö\búöýÿúöü\u0000úöû\u0001úöú\u0002úïÿ\u0004ôüô\böõ\u0006õûýÿï\u0002\u0000ôùù\u0006òù\u0001\u0000ïþ\u0004úïþ\u0005úïý\u0006úïü\u0007úïû\bóö\u0003\u0000ïü\u0006úöýÿïû\u0007òù\u0000\u0001õûø\u0004öøý\u0001ïû\u0007ôþò\bî\u0001\u0002î\u0002\u0001î\u0003\u0000ïû\u0007òùÿ\u0002óÿûÿú÷üûÿõýÿòú\u0001ÿòùþ\u0003òùý\u0004òùü\u0005öûû\u0000úõþÿö÷ú\u0005òüý\u0001õö\u0006öûû\u0000úõþÿö÷ú\u0005òüý\u0001õýÿöûû\u0000úõý\u0000òÿö\u0005òÿõ\u0006òÿô\u0007òùû\u0006òùú\u0007òùù\bîü\u0007úõþÿöûú\u0001òúû\u0005òü÷\u0007öûø\u0003õö\u0006öûû\u0000úõþÿöû÷\u0004õýÿöûö\u0005öõÿ\u0002òþü\u0000òø\u0003ÿöûø\u0003òø\u0002\u0000òûþ\u0001úõü\u0001òûý\u0002òü÷\u0007òÿ\u0000òÿ\u0000ôþÿöúû\u0001õùû\u0003öô\u0003ÿöú÷\u0005ôþÿòø\u0001\u0001òø\u0000\u0002ööý\u0003úõþÿöû÷\u0004õýÿöûö\u0005òøÿ\u0003ú÷üú\u0000õýÿú÷üûÿõö\u0006úöýÿõùø\u0006úóü\u0003ôú\u0003öùø\u0005õùø\u0006úóü\u0003õýÿöûø\u0003öøý\u0001ú÷üù\u0001ú÷õ\u0006ú÷üø\u0002õö\u0006ú÷ô\u0007ïû\u0007õýÿúóø\u0007öøý\u0001öøü\u0002úóø\u0007öøý\u0001úõú\u0003öøþ\u0000öøú\u0004úöü\u0000úó÷\bòøþ\u0004ú÷ü÷\u0003ò\u0000ô\u0006ú÷õ\u0006öôÿ\u0003õýÿú÷ô\u0007ú÷ó\böøö\búöýÿúöü\u0000úöû\u0001úöú\u0002ö÷ÿ\u0000ú÷üö\u0004ö÷þ\u0001ö÷ý\u0002ú÷üõ\u0005ú÷üú\u0000úòû\u0005úóý\u0002óÿûÿòøý\u0005öûû\u0000úõþÿö÷ú\u0005òøü\u0006òøû\u0007öûû\u0000úõþÿö÷ú\u0005òøú\bú÷üô\u0006ú÷üó\u0007ú÷üò\bïü\u0006úöýÿïû\u0007ïú\böøý\u0001ïû\u0007õö\u0006öóý\u0006õûö\u0006ôú\u0003õûø\u0004öóþ\u0005ô\u0002óÿûÿòû÷\bööý\u0003úõþÿõýú\u0000òú\u0001ÿò÷\u0004ÿò÷\u0003\u0000òùü\u0005öûû\u0000úõþÿö÷ú\u0005ò÷\u0002\u0001öûû\u0000úõþÿõýÿöüú\u0000òüý\u0001õýÿöûû\u0000úõý\u0000òüû\u0003òüú\u0004ò÷\u0001\u0002ò÷\u0000\u0003òþü\u0000òüø\u0006ò÷ÿ\u0004îü\u0007úõþÿöû÷\u0004õýÿò÷þ\u0005òü÷\u0007ôþú\u0000úõþÿöû÷\u0004ôþ÷\u0003òúû\u0005òø\u0003ÿò÷ý\u0006òþø\u0004úõü\u0001ööù\u0007õùÿÿòþ÷\u0005õüö\u0005öú÷\u0005ôþÿõô\u0004ÿòþö\u0006öú÷\u0005öúö\u0006öûû\u0000úõþÿöúõ\u0007öûö\u0005öõÿ\u0002ú÷ûüÿú÷ûû\u0000óÿûÿò÷ü\u0007õýÿöûû\u0000úõý\u0000ú÷ûú\u0001ô\u0002òþô\bú÷õ\u0006ò÷û\bú÷ô\u0007úõú\u0003ðú\u0007ðú\u0007úöü\u0000úõù\u0004òûú\u0005ú÷ûù\u0002ú÷ûø\u0003ú÷û÷\u0004öùþÿúõõ\bú÷ûö\u0005ú÷ûõ\u0006ú÷ûô\u0007öùþÿúôü\u0002úôû\u0003ú÷ûó\bú÷úýÿú÷úü\u0000öùþÿúôø\u0006ôýõ\u0006ú÷úû\u0001ôýô\u0007ú÷úû\u0001úñù\bú÷úú\u0002ú÷úù\u0003ú÷úø\u0004ðú\u0007ôýõ\u0006ú÷úø\u0004öùþÿú÷ú÷\u0005öôú\bñ\u0001ûÿôüü\u0000ú÷úö\u0006î\u0002\u0001úöýÿöó\u0003\u0000úðú\bñ\u0001ú\u0000öøþ\u0000õö\u0006õöþ\u0003ô\u0002úðú\bõöý\u0004ôú\u0003ñ\u0001ù\u0001öóÿ\u0004öøý\u0001ú÷úõ\u0007ú÷õ\u0006ú÷úô\bî\u0002\u0001ú÷ô\u0007ïû\u0007õýÿúóù\u0006öøý\u0001ïû\u0007ôú\u0003úï\u0002\u0001öøý\u0001öøû\u0003úï\u0002\u0001öøý\u0001úõú\u0003öøþ\u0000ðú\u0007öøþ\u0000úöü\u0000ô\u0002ïü\u0006úöýÿôüú\u0002î\u0001\u0002õû÷\u0005öøý\u0001ïû\u0007î\u0002\u0001ôú\u0003õûø\u0004öøý\u0001ïû\u0007ñ\u0001ø\u0002ñ\u0001÷\u0003öûû\u0000úõþÿõýú\u0000õúú\u0003ñ\u0001ö\u0004ñ\u0001õ\u0005òÿø\u0003öûû\u0000úõþÿõýÿòüü\u0002öûû\u0000úõþÿõýÿöüú\u0000òüý\u0001öüù\u0001úõý\u0000òüû\u0003ñ\u0001ô\u0006òúþ\u0002öõý\u0004ò÷\u0000\u0003òþýÿòùù\bîü\u0007úõþÿöúõ\u0007öûö\u0005öõÿ\u0002òþü\u0000òü÷\u0007öûø\u0003õö\u0006öûû\u0000úõþÿöúõ\u0007õ÷ø\bòþü\u0000òúú\u0006õýÿöùø\u0005òþü\u0000òûÿ\u0000òûþ\u0001úõü\u0001òûý\u0002òü÷\u0007òÿ\u0000öõû\u0006öúø\u0004ôùû\u0004öô\u0003ÿöúù\u0003ôüö\u0006ööý\u0003úõþÿöúõ\u0007õ÷ø\bú÷ûüÿú÷ùþÿñ\u0001ó\u0007ú÷õ\u0006öôÿ\u0003õýÿú÷ô\u0007ú÷ó\bðú\u0007õýÿúöýÿúöü\u0000úöû\u0001úöú\u0002ú÷ùý\u0000öõ\u0006ðù\bõô\u0001\u0002ö÷þ\u0001ö÷ý\u0002ñ\u0001ò\bïþ\u0004ú÷ùü\u0001ú÷ùû\u0002ú÷ùú\u0003ú÷ùù\u0004òÿû\u0000úöýÿïû\u0007òù\u0000\u0001õûø\u0004öóþ\u0005ôþò\bõöú\u0007ïû\u0007ñ\u0000üÿî\u0001\u0002ñ\u0000û\u0000ú÷ùø\u0005õýÿõúú\u0003òüÿÿòùþ\u0003ñ\u0000ú\u0001îü\u0007úõþÿö÷ú\u0005òüý\u0001õö\u0006öûû\u0000úõþÿòÿ÷\u0004öüù\u0001úõý\u0000ñ\u0000ù\u0002òúþ\u0002òüù\u0005òüø\u0006ò÷ÿ\u0004ôú\u0003öûû\u0000úõþÿöû÷\u0004õýÿöûö\u0005òþû\u0001öûø\u0003õö\u0006öûû\u0000úõþÿöúõ\u0007öûö\u0005òüö\bõýÿò÷ý\u0006òûÿ\u0000òûþ\u0001úõü\u0001öüö\u0004ñ\u0000ø\u0003ñ\u0000÷\u0004öõû\u0006öúø\u0004öú÷\u0005õùû\u0003õùú\u0004õùù\u0005öúø\u0004òø\u0000\u0002î\u0002\u0001öûû\u0000úõþÿöûú\u0001òøÿ\u0003ú÷ù÷\u0006òþô\bú÷õ\u0006ò÷û\bú÷ô\u0007úõú\u0003òûû\u0004úöü\u0000úõù\u0004ñ\u0000ö\u0005ú÷ùö\u0007ú÷ùõ\bú÷øÿÿöøø\u0006úõõ\bú÷øþ\u0000ú÷øý\u0001ú÷øü\u0002öøø\u0006úôü\u0002úôû\u0003ú÷øû\u0003ú÷øü\u0002ú÷øú\u0004öøø\u0006úôø\u0006ïý\u0005ú÷øÿÿñ\u0000õ\u0006ú÷øÿÿñ\u0000ô\u0007ú÷ùø\u0005î\u0002\u0001úöýÿõùø\u0006úóü\u0003öù÷\u0006öøý\u0001öùù\u0004öû÷\u0004úóü\u0003ôú\u0003öùø\u0005öøÿÿñ\u0000ó\böùø\u0005ú÷úõ\u0007ú÷õ\u0006ú÷øù\u0005î\u0002\u0001ú÷ô\u0007õù÷\u0007úóù\u0006öóþ\u0005ôú\u0003úóø\u0007öóþ\u0005õö\u0006úóø\u0007öøý\u0001úõú\u0003õùö\böøþ\u0000úöü\u0000úó÷\bóö\u0003\u0000öøø\u0006ú÷øø\u0006ú÷ø÷\u0007ú÷øö\bóÿûÿú÷÷\u0000ÿò\u0000ô\u0006ú÷õ\u0006öôÿ\u0003õýÿú÷ô\u0007ú÷ó\bðú\u0007õýÿúöýÿúöü\u0000úöû\u0001úöú\u0002ö÷ÿ\u0000ú÷÷ÿ\u0000ôùù\u0006ú÷÷þ\u0001ú÷÷ý\u0002úòû\u0005úóý\u0002óÿûÿôøú\u0006ñÿýÿöüûÿúõþÿõýÿöüú\u0000òøü\u0006ôøú\u0006ôøø\böûû\u0000úõþÿö÷ú\u0005ñÿü\u0000öôú\bú÷÷ü\u0003ú÷÷û\u0004ú÷÷ú\u0005ïü\u0006úöýÿïû\u0007ïú\bî\u0004ÿôú\u0003õûø\u0004öøý\u0001ïû\u0007î\u0002\u0001ôú\u0003õûø\u0004öøý\u0001ñÿû\u0001ñÿú\u0002ñÿýÿööý\u0003úõþÿõýÿöüú\u0000ñÿù\u0003òùþ\u0003ñ\u0000ú\u0001ôú\u0003öûû\u0000úõþÿö÷ú\u0005ò÷\u0002\u0001öûû\u0000úõþÿõýÿöüú\u0000òüý\u0001öüù\u0001úõý\u0000òüû\u0003õõþ\u0004òúÿ\u0001ñÿø\u0004ò÷\u0001\u0002òùú\u0007òùù\bôú\u0003öûû\u0000úõþÿöû÷\u0004ôþ÷\u0003òúû\u0005òü÷\u0007ôþú\u0000úõþÿöûú\u0001òúû\u0005òúú\u0006õýÿöûø\u0003òû\u0000ÿòûÿ\u0000òûþ\u0001úõü\u0001òûý\u0002ñ\u0000÷\u0004òÿ\u0000õ÷ú\u0006öúø\u0004öõú\u0007öúú\u0002öõú\u0007õ÷ù\u0007öûø\u0003î\u0002\u0001öûû\u0000úõþÿöû÷\u0004öô\u0001\u0001ú÷÷ù\u0006òþô\bú÷õ\u0006ò÷û\bú÷ô\u0007úõú\u0003òûû\u0004úöü\u0000úõù\u0004òûú\u0005ú÷÷ø\u0007ú÷÷÷\bú÷ö\u0001ÿöùþÿúõõ\bú÷ö\u0000\u0000ú÷öÿ\u0001ú÷öþ\u0002öùþÿúôü\u0002úôû\u0003ú÷öý\u0003ú÷öþ\u0002ú÷öü\u0004öùþÿúôø\u0006ôýõ\u0006ú÷ö\u0001ÿôýô\u0007ú÷ö\u0001ÿúñù\bú÷öû\u0005ú÷öú\u0006ú÷öù\u0007ôýô\u0007ú÷öø\böùþÿú÷õ\u0002ÿöôú\bñÿ÷\u0005ôüýÿôüü\u0000ú÷õ\u0001\u0000î\u0002\u0001úöýÿöó\u0003\u0000úðú\böøþ\u0000ñÿö\u0006öûø\u0003öøý\u0001öó\u0003\u0000úðú\böøþ\u0000ñÿõ\u0007öûø\u0003öó\u0000\u0003ñ\u0000ó\böûø\u0003öøý\u0001úï\u0004ÿú÷õ\u0006úï\u0003\u0000î\u0002\u0001ú÷ô\u0007ïû\u0007õýÿúóù\u0006öøý\u0001ïû\u0007ôú\u0003úï\u0002\u0001î\u0004ÿúï\u0002\u0001öøý\u0001úõú\u0003öøþ\u0000öøú\u0004úöü\u0000ô\u0002ïü\u0006úöýÿïû\u0007òù\u0000\u0001õöú\u0007öøû\u0003î\u0003\u0000ôýüÿôú\u0003î\u0001\u0002ô\u0002óÿûÿñÿú\u0002ñÿýÿî\u0002\u0001öûû\u0000úõþÿõýÿöüú\u0000ñÿù\u0003òùþ\u0003ñ\u0000ú\u0001ôú\u0003öûû\u0000úõþÿõýÿöüú\u0000ò÷\u0002\u0001öûû\u0000úõþÿö÷ú\u0005òüý\u0001öüù\u0001úõý\u0000ñ\u0000ù\u0002ñÿø\u0004ñÿô\böõý\u0004ò÷\u0000\u0003òþýÿñþþÿöûø\u0003ôú\u0003öûû\u0000úõþÿöúõ\u0007öûö\u0005öõÿ\u0002ñþý\u0000öüûÿúõþÿöû÷\u0004öô\u0001\u0001ñþü\u0001öûø\u0003öøý\u0001ñþû\u0002òûþ\u0001úõü\u0001òûý\u0002òü÷\u0007òÿ\u0000òÿ\u0000ôþÿõùý\u0001õùü\u0002ôþÿöõù\böô\u0003ÿöõú\u0007òø\u0001\u0001öú÷\u0005õüõ\u0006úõþÿöû÷\u0004õýÿõ÷ø\bú÷÷ù\u0006ú÷õ\u0000\u0001ñþú\u0003ò\u0000ô\u0006ú÷õ\u0006ò\u0000ó\u0007ú÷ô\u0007ú÷ó\böøö\búöýÿúöü\u0000úöû\u0001úöú\u0002ú÷õÿ\u0002öõ\u0006ðù\bï\u0003ÿõûü\u0000ñþù\u0004ïþ\u0004ú÷õþ\u0003ú÷õý\u0004ú÷õü\u0005ú÷õû\u0006ôûú\u0003úöýÿõù÷\u0007ôú\u0003õûø\u0004ñþø\u0005î\u0003\u0000ôýüÿî\u0003\u0000õûõ\u0007öùû\u0002ú÷õú\u0007õýÿñþ÷\u0006ñþö\u0007ñþõ\bîü\u0007úõþÿö÷ú\u0005ñþõ\bî\u0002\u0001öûû\u0000úõþÿõýÿñýÿÿñýþ\u0000ñýý\u0001öûû\u0000ú÷õù\bñýü\u0002ñýû\u0003ñýú\u0004ñýù\u0005ô\u0002ñýø\u0006ôú\u0003öûû\u0000úõþÿöû÷\u0004öô\u0001\u0001ñý÷\u0007î\u0002\u0001öûû\u0000úõþÿöûú\u0001ñýö\bñü\u0000ÿõö\u0006öûø\u0003ñüÿ\u0000ñüþ\u0001ñüý\u0002ú÷ô\u0003ÿñüü\u0003ñüû\u0004òÿ\u0000óú\u0004öúû\u0001ôþÿöõù\böô\u0003ÿöú÷\u0005ôþÿòø\u0001\u0001òø\u0000\u0002öüù\u0001úõþÿöûú\u0001ôùú\u0005ú÷ô\u0002\u0000õýÿõýÿú÷õú\u0007ú÷ô\u0001\u0001ôþö\u0004ú÷ô\u0000\u0002ò\u0000ô\u0006ú÷õ\u0006öôÿ\u0003õýÿú÷ô\u0007ú÷ó\bðú\u0007õýÿúöýÿúöü\u0000úöû\u0001úöú\u0002ö÷ÿ\u0000ú÷ôÿ\u0003ôùù\u0006ú÷ôþ\u0004ú÷ô\u0002\u0000úòû\u0005úóý\u0002ñüú\u0005î\u0002\u0001öûû\u0000úõþÿö÷ú\u0005ôøÿ\u0001ñüú\u0005ôú\u0003öûû\u0000úõþÿõýÿöüú\u0000ñüù\u0006ñüø\u0007ú÷ôý\u0005ú÷ôü\u0006ú÷ôû\u0007ïü\u0006úöýÿïû\u0007õýÿöóý\u0006öøý\u0001ôüú\u0002î\u0001\u0002öö\u0000\u0000öøý\u0001õõ\u0003ÿôöý\u0005ñü÷\bñû\u0001ÿúõþÿõýÿöüú\u0000õýÿñþ÷\u0006ñû\u0000\u0000îü\u0007úõþÿõýÿñûÿ\u0001öûû\u0000úõþÿõýÿöüú\u0000ñûþ\u0002ñûý\u0003ú÷õù\bñýü\u0002ñýû\u0003ñûü\u0004ñûû\u0005ñûú\u0006ôùý\u0002ôþûÿúõþÿöúõ\u0007õ÷ø\bñûù\u0007ñûø\böûû\u0000úõþÿöûú\u0001öõÿ\u0002ñú\u0002ÿõö\u0006öûø\u0003öøý\u0001ñûù\u0007ñú\u0001\u0000ú÷ô\u0003ÿñú\u0000\u0001ñúÿ\u0002ôþÿôþø\u0002öú÷\u0005ñúþ\u0003öú÷\u0005öô\u0002\u0000ôüö\u0006öüù\u0001úõþÿöúõ\u0007õ÷ø\böùý\u0000ú÷ôú\bú÷ûû\u0000ïý\u0005öùû\u0002ñü÷\bñúý\u0004õö\u0006öûû\u0000ú÷õù\bïû\u0007ñúü\u0005ú÷ó\u0004ÿú÷ó\u0003\u0000ú÷ó\u0002\u0001õýÿñúû\u0006ú÷ó\u0001\u0002ñúú\u0007ñúù\bú÷ó\u0000\u0003ú÷óÿ\u0004ú÷óþ\u0005öøø\u0006ñù\u0003ÿöûû\u0000ú÷ûú\u0001ô\u0002ñù\u0002\u0000ú÷ó\u0001\u0002ðú\u0007ó÷\u0001\u0001ôþÿó÷\u0001\u0001ôú\u0003ôöþ\u0004ñù\u0001\u0001ú÷óý\u0006ú÷óü\u0007ïü\u0006úöýÿïû\u0007ñù\u0000\u0002ñþø\u0005öóý\u0006õûö\u0006ôú\u0003õûø\u0004öøý\u0001õõ\u0003ÿôöý\u0005ñü÷\bñû\u0001ÿúõþÿõýÿööü\u0004ñþ÷\u0006ñþö\u0007ñùÿ\u0003öûû\u0000úõþÿõýÿñùþ\u0004ööý\u0003úõþÿõýÿöüú\u0000ñùý\u0005ñùü\u0006õö\u0006öûû\u0000ú÷õù\bñýü\u0002ñýû\u0003ñýú\u0004ñýù\u0005ô\u0002ñûù\u0007ñùû\u0007îü\u0007úõþÿöûú\u0001öõÿ\u0002ñùú\böûø\u0003ööý\u0003úõþÿöúõ\u0007ñø\u0004ÿñø\u0003\u0000ñø\u0002\u0001ñüý\u0002ú÷ô\u0003ÿñú\u0000\u0001ñúÿ\u0002ôþÿöúû\u0001ôþÿöõù\böô\u0003ÿöú÷\u0005öô\u0002\u0000õùü\u0002öûø\u0003õýÿöûû\u0000úõþÿöû÷\u0004õýÿöûö\u0005öõÿ\u0002öùý\u0000ú÷óû\búöýûÿúöýú\u0000ñø\u0001\u0002ôøÿ\u0001ñø\u0000\u0003ñúý\u0004öüù\u0001úõþÿôþó\u0007ôþÿôþÿñøÿ\u0004úöýù\u0001óýù\u0003óýø\u0004öú÷\u0005óüþÿñøþ\u0005ñøý\u0006öûö\u0005úöýø\u0002ñøü\u0007óýü\u0000óýû\u0001ôú\u0003óüö\u0007ñøû\búöý÷\u0003ð\u0002ûÿôþÿð\u0002ú\u0000ôþÿúöýö\u0004ð\u0002ù\u0001úöýö\u0004óýû\u0001òÿ\u0000úöýõ\u0005ôû\u0002ð\u0002ø\u0002ð\u0002÷\u0003ð\u0002ö\u0004óú÷\bóûú\u0004óüþÿð\u0002õ\u0005öúø\u0004òÿ\u0000öûö\u0005ð\u0002ô\u0006óúÿ\u0000ð\u0002ó\u0007ôú\u0003ð\u0002ò\bð\u0001üÿð\u0001û\u0000ôû\u0002ð\u0001ú\u0001ð\u0001ù\u0002óûù\u0005ð\u0001ø\u0003óýü\u0000ð\u0001÷\u0004óýû\u0001ð\u0001ö\u0005ð\u0001õ\u0006ð\u0001ô\u0007óúÿ\u0000ð\u0001ó\bõü\u0000ð\u0000ýÿôû\u0002ð\u0000ü\u0000õü\u0000ð\u0000û\u0001ð\u0001ú\u0001óýû\u0001ôú\u0003öúø\u0004óüþÿð\u0001õ\u0006óù\u0001ÿð\u0000ú\u0002õýÿð\u0000ù\u0003õøþ\u0001úöýô\u0006òûù\u0006úöýó\u0007úöýò\búöüüÿð\u0000ø\u0004ïû\u0007ôýõ\u0006úöüû\u0000úöüú\u0001úöüù\u0002ïû\u0007ñúü\u0005úöüø\u0003úöü÷\u0004úöüö\u0005ò\u0000ô\u0006úöüõ\u0006öùþÿúöüô\u0007úöüö\u0005ð\u0000÷\u0005úöýô\u0006úöýûÿúöüó\búöûýÿúöûü\u0000õ\u0001ô\u0002úöûû\u0001õ\u0001ô\u0002ú÷ù÷\u0006õö\u0006ôù\u0004ú÷ôú\bõö\u0006ôù\u0004úï\u0001\u0002óü\u0002ï\u0007ô\u0002ú÷öù\u0007úöûú\u0002ó÷\u0000\u0002òÿ\u0000óùø\bï\u0007úöûù\u0003öû\u0000úöûø\u0004úöû÷\u0005úöûö\u0006úöûö\u0006úöûú\u0002ð\u0000ö\u0006óùø\bï\u0007úöûù\u0003õö\u0006ï\u0007úöûõ\u0007úöûô\búöúþÿúöúþÿúöúý\u0000ð\u0000õ\u0007ô÷\u0006úöúü\u0001öû\u0000úöúû\u0002úöúú\u0003úöúù\u0004úóý\u0002ð\u0000ø\u0004ïû\u0007ôýõ\u0006úöüû\u0000úöüú\u0001úöüù\u0002ïû\u0007ñúü\u0005ðú\u0007úöúø\u0005ô\u0002úöú÷\u0006úöü÷\u0004úöüö\u0005úöúý\u0000ð\u0000ô\bôý\u0000ï\u0007úöúü\u0001öû\u0000úöúö\u0007úöúõ\búöùÿÿúöùÿÿúöúý\u0000óö\u0000\u0003òÿ\u0000óùø\bï\u0007úöúü\u0001öû\u0000úöùþ\u0000úöùý\u0001úöùü\u0002úöùü\u0002úöûú\u0002ðÿþÿôþÿôý\u0000ï\u0007úöûù\u0003öû\u0000úöùû\u0003úöùú\u0004úöùù\u0005úóý\u0002öùþÿúõõ\bò÷\búöùø\u0006úñý\u0004úñü\u0005úöûú\u0002òú\u0005ð\u0006ï\u0007úöûù\u0003öû\u0000úöù÷\u0007úöùö\búöø\u0000ÿðÿý\u0000ô\u0002ú÷ôú\búöøÿ\u0000ôú\u0003úöøþ\u0001õýÿúöøþ\u0001úöøý\u0002ðÿü\u0001úöøü\u0003ðÿû\u0002úöøü\u0003úöøû\u0004õõ\u0007úöøú\u0005óøþ\u0003úöøú\u0005úöøù\u0006óùû\u0005úöøø\u0007ðÿú\u0003úöøø\u0007úöø÷\bôú\u0003úö÷\u0001ÿõýÿúö÷\u0001ÿúö÷\u0000\u0000ðÿù\u0004úö÷ÿ\u0001ðÿø\u0005úö÷ÿ\u0001úö÷þ\u0002õýÿúö÷ý\u0003ôú\u0003úö÷ý\u0003úö÷ü\u0004ðÿ÷\u0006úö÷û\u0005óö\u0004ÿúö÷û\u0005úö÷ú\u0006ðÿö\u0007úö÷ù\u0007óÿö\u0004úö÷ù\u0007úö÷ø\bñþ\u0002úöö\u0002ÿö÷þ\u0001úöö\u0002ýì*Üøý\râøúñò\u000bô\u0006ìø\tü\rèÿðó\u0006÷\u0003\u0012èîú÷ýì äûî\tì.Öí\nîýì\"çä\n÷ó\u0003\"Õþö\u0002\fìôø\u0007õðöýì.Îûúö\u000eè\u0006õü÷\u0000úö\u0001úõ\u0002úô\u0003úó\u0004úò\u0005óÿûÿúñ\u0006úð\u0007úï\bô\u0002ú÷üÿõ\u0001ô\u0002ú÷û\u0000ò\u0004ú÷ú\u0001ò\u0004ú÷ú\u0001ú÷ù\u0002ðÿõ\bôþÿôý\u0000ï\u0007ú÷ø\u0003õö\u0006ï\u0007ú÷÷\u0004ú÷ö\u0005ú÷õ\u0006ú÷ô\u0007ò\u0004ðú\u0007ú÷ó\bô\u0002ú÷ú\u0001úöýÿöõ\u0006òÿ\u0000ô÷\u0006úöü\u0000õö\u0006ï\u0007úöû\u0001úöú\u0002úöù\u0003ú÷ô\u0007úö\u0001ò÷\búöø\u0004úô\u0003úó\u0004úö÷\u0005ðþÿÿúöö\u0006ñþ\u0002úöö\u0006úöõ\u0007ðþþ\u0000úöô\bóû\u0003úöô÷\u0000úö\u0001úõ\u0002úô\u0003úó\u0004úò\u0005ôú\u0003úñ\u0006õýÿúð\u0007ôøÿ\u0001úï\bú÷üÿú÷û\u0000ú÷ú\u0001ñüø\u0007ú÷ù\u0002ú÷ø\u0003ú÷÷\u0004úï\bú÷ö\u0005ú÷õ\u0006ú÷ô\u0007ú÷ó\búöýÿðú\u0007úöü\u0000úöû\u0001úï\búöú\u0002úöù\u0003úöø\u0004úö÷\u0005óÿûÿúöö\u0006úöõ\u0007úöô\bõýÿúõþÿúõý\u0000úõü\u0001úõû\u0002úöô\bôú\u0003úõú\u0003úõù\u0004úõü\u0001úõû\u0002úöô\búõø\u0005ðþü\u0002ú÷ö\u0005úõ÷\u0006ô\u0002úö÷\u0005öøø\u0006úöô\bõýÿúõþÿúõý\u0000úõü\u0001úõû\u0002úöô\bñ\u0000\u0000úõö\u0007úõõ\bòÿ\u0000úôÿÿúôþ\u0000óþø\u0003óúÿ\u0000ð\u0000\u0001ðþû\u0003õû\u0001úôý\u0001òÿ\u0000úôü\u0002úõû\u0002úöô\búõø\u0005ú÷ö\u0005ôþö\u0004úôû\u0003óÿûÿúôú\u0004ðþú\u0004óÿõ\u0005óÿõ\u0005úôù\u0005óÿõ\u0005óÿô\u0006úôø\u0006úõö\u0007úô÷\u0007òÿ\u0000ðþø\u0006õýÿúôö\bõü\u0000úôü\u0002úõû\u0002öùû\u0002úó\u0000ÿúóÿ\u0000öøø\u0006úöü\u0000úöø\u0004úóþ\u0001ðþ÷\u0007õýÿõýÿúóý\u0002ðþö\búóü\u0003ðý\u0000ÿõýÿðýÿ\u0000úôý\u0001õü\u0000úôü\u0002úõû\u0002öøø\u0006úóû\u0004úóú\u0005õö\u0006õö\u0006ï\u0007ô\u0002úóù\u0006õ\u0001ô\u0002ú÷÷\u0004ò\u0004úóø\u0007õö\u0006öû\u0000ô\u0002úð\u0007úó÷\bðýþ\u0001òÿ\u0000óùø\bï\u0007úò\u0001ÿöû\u0000úò\u0000\u0000úòÿ\u0001úòþ\u0002úòþ\u0002úòý\u0003ðýý\u0002ð\u0006ï\u0007úòü\u0004öû\u0000úòû\u0005úòú\u0006úòù\u0007úòù\u0007úòý\u0003ðýü\u0003óú\u0004ôý\u0000ï\u0007úòü\u0004öû\u0000úòø\búñ\u0002ÿúñ\u0001\u0000úóú\u0005ðú\u0007úöü\u0000ðú\u0007ðýû\u0004ô\u0002úöû\u0001úó÷\bñ\u0001ÿóú\u0004óù\u0005úò\u0001ÿõö\u0006ï\u0007úñ\u0000\u0001úñÿ\u0002úñþ\u0003úóú\u0005ñüø\u0007ðú\u0007úñý\u0004ô\u0002úñü\u0005ú÷ø\u0003ú÷÷\u0004úñû\u0006ôú\u0003úñú\u0007õýÿúñú\u0007úñù\bôú\u0003úð\u0003ÿõýÿúð\u0003ýì\"çóö\u001dØûú\u0006î\u0004æ\u0010.Àõ<ãØø\u0002è\nñúüýì,Ýùöþ\u001cÖòýì\u001fêè\u0007ý\u0002öòú\u0001ç1Ï\u0006ú\u001aÏþý\u0015Úý\u0004ö\u0002ýì\"çä(áç1Ï\u0006úýì.Éû\tìüïýøÿ\u0002è\u001fà$Ï\fùê\u0006õüî\u0005íþ\u0001\u00001³\bÿéDÜÙö\u0006õü$Ê\fòõä\nñ(Ïþý\u0015Úý\u0004ö\u0002ð\bûòýì.Úêÿþòü\n\u0010êè\u0007\bíÿþñ\f\råê\u0010úø\u0000\u0007ðþê\u0010\u0013ãì\u000e\tÚ\u000eè\n÷\u0000óÿûÿúö\u0001úõ\u0002úô\u0003úó\u0004úò\u0005óÿûÿúñ\u0006úð\u0007úï\bú÷üÿóÿûÿú÷û\u0000ñ\u0000ö\u0005ú÷ú\u0001ú÷ù\u0002ú÷ø\u0003ðýú\u0005õøþ\u0001õýÿñúû\u0006ú÷÷\u0004ðýù\u0006ú÷ö\u0005ú÷õ\u0006ú÷ø\u0003ðýø\u0007öûû\u0000ú÷ô\u0007ñù\u0002\u0000ú÷ó\bóÿûÿúöýÿô\u0002úöü\u0000õ\u0001ô\u0002úöû\u0001õ\u0001ô\u0002ú÷÷\u0004ò\u0004úò\u0005úöú\u0002õùý\u0001òÿ\u0000ôþÿóù\u0005úöù\u0003õö\u0006ï\u0007úöø\u0004úö÷\u0005úöö\u0006öøø\u0006ðý÷\bðü\u0001ÿú÷÷\u0004úöú\u0002ðü\u0000\u0000ôþÿóù\u0005úöù\u0003õö\u0006ï\u0007úöõ\u0007úöô\búõþÿúõý\u0000óÿûÿúö\u0001ðú\u0007úõü\u0001ô\u0002úõû\u0002úô\u0003úó\u0004úõú\u0003ðüÿ\u0001ôþÿôý\u0000ï\u0007úõù\u0004öû\u0000úõø\u0005úõ÷\u0006úõö\u0007úõý\u0000ò\u0004ðú\u0007úõü\u0001ô\u0002úò\u0005úõõ\bôú\u0003úôÿÿõýÿúôÿÿúôþ\u0000ôú\u0003úôý\u0001õýÿúôý\u0001úôü\u0002óø\u0000\u0001úôû\u0003ðþÿÿúôûñ*Öò\býê\u0000øôþñú)Øø\u0002íúô\u0002ì\n÷\u0000ôýô\u0007óÿûÿöøø\u0006õö\u0006úö\u0001ôýõ\u0006úõ\u0002ô\u0002úõ\u0002öùþÿúô\u0003úó\u0004úò\u0005ðüþ\u0002öùû\u0002úñ\u0006úð\u0007ñúü\u0005úï\bðüý\u0003ú÷üÿöùþÿöôÿ\u0003ú÷û\u0000ðüü\u0004ú÷ú\u0001ú÷ù\u0002ú÷ø\u0003ò\u0000ô\u0006öôÿ\u0003õýÿðüú\u0006ú÷÷\u0004ú÷üÿò\u0000ô\u0006ú÷ö\u0005öùþÿú÷õ\u0006ú÷ô\u0007öôþ\u0004ò\u0000ô\u0006ú÷ó\búöýÿúöü\u0000ò\u0000ô\u0006ú÷ö\u0005úöü\u0000öùþÿú÷õ\u0006öôÿ\u0003úöû\u0001óÿûÿöøø\u0006úöú\u0002ðüù\u0007úöù\u0003úöø\u0004ðüø\bïû\u0007ðû\u0002ÿðû\u0001\u0000õýÿñúû\u0006úö÷\u0005ðû\u0000\u0001úöö\u0006úöõ\u0007úöô\bðûÿ\u0002ðûþ\u0003úõþÿöøø\u0006úõý\u0000õýÿúõü\u0001úõû\u0002úõú\u0003úõù\u0004úõý\u0000ò\u0000ô\u0006úõý\u0000úõø\u0005úõþÿöùû\u0002úõý\u0000õýÿúõü\u0001úõû\u0002úõú\u0003úõù\u0004úõý\u0000ò\u0000ô\u0006úõý\u0000úõø\u0005úõ÷\u0006ñù\u0002\u0000úõö\u0007úõõ\bõö\u0006õö\u0006òû\u0004úôÿÿò\u0004úõõ\bõ\u0001ô\u0002úõö\u0007úôþ\u0000ðûý\u0004ôý\u0000ï\u0007úôý\u0001õö\u0006ï\u0007úôü\u0002úôû\u0003úôú\u0004úöû\u0001ò\u0004ðú\u0007úôù\u0005ô\u0002úõõ\búôþ\u0000ó÷û\u0007ð\u0006ï\u0007úôý\u0001õö\u0006ï\u0007úôø\u0006úô÷\u0007úôö\bôýô\u0007ðûü\u0005úö\u0001ôýõ\u0006úõ\u0002úó\u0000ÿõýÿúóÿ\u0000ôú\u0003úóÿ\u0000úóþ\u0001ðûû\u0006úóý\u0002ðûú\u0007úóý\u0002úóü\u0003ðÿù\u0004úóû\u0004ñ\u0000\u0000úóûî\u0005íþ\u0001\u00001Æïüõ\nòõA·\bí@èÉû\tì\"çî\bõýîú\u0006ò\u0004æ\u0010.Àõ<ãØø\u0002\u0011Õüÿöü\u001cÚý\bÿï\u0004æ\u0010.Àõ<çÈ\nûüî\bü\u0010Õüÿöü\u001cÚý\bÿï\u0004æ\u0010.Àõ<ÚÕüÿöü\u001cÚý\bÿï\u0004æ\u0010.Àõ<àÖùöü\u001cÚý\bÿï\bÿø\u0000\u0004ð\nòø÷\tþñú\u0004æ\u0010.Àõ<ãØø\u0002\u0012Úö)Òõ\u0002\u0005\u001aÈ\u0010ùð÷\u0006õü÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ðûù\búô\u0003õö\u0006õö\u0006òû\u0004úó\u0004ò\u0004úò\u0005úñ\u0006ðýý\u0002òÿ\u0000ôþÿóù\u0005úð\u0007õö\u0006ï\u0007úï\bú÷üÿú÷û\u0000ú÷ú\u0001ò\u0004ðú\u0007óùý\u0003úò\u0005úñ\u0006óû\u0003óú\u0004óù\u0005úð\u0007öû\u0000ú÷ù\u0002ú÷ø\u0003ú÷÷\u0004ú÷ú\u0001úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000ðú\u0003ÿóö\bòü\u0003úô\u0003ú÷ö\u0005õýÿú÷õ\u0006ôú\u0003ú÷õ\u0006ú÷ô\u0007óø\u0000\u0001ú÷ó\bñú\u0006ú÷ó÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ðûù\búô\u0003õ\u0001ô\u0002úó\u0004ò\u0004úò\u0005úñ\u0006ðú\u0002\u0000òÿ\u0000ôþÿôý\u0000ï\u0007úð\u0007öû\u0000úï\bú÷üÿú÷û\u0000ú÷û\u0000úñ\u0006ðú\u0001\u0001óú\u0004ôý\u0000ï\u0007úð\u0007öû\u0000ú÷ú\u0001ú÷ù\u0002ú÷ø\u0003ú÷ø÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ðûù\búô\u0003óü\u0002òû\u0004úó\u0004ò\u0004úò\u0005úñ\u0006ðú\u0000\u0002óù\u0005úð\u0007õö\u0006ï\u0007úï\bú÷üÿú÷û\u0000ú÷ú\u0001úö\u0001ó÷þ\u0004úõ\u0002ðûù\bóøÿ\u0002ô\u0002úô\u0003ú÷ù\u0002ôú\u0003ú÷ø\u0003õýÿú÷ø÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000úô\u0003õö\u0006õö\u0006òû\u0004úó\u0004ò\u0004úò\u0005úñ\u0006òú\u0005ð\u0006ï\u0007úð\u0007öû\u0000úï\bú÷üÿú÷û\u0000ú÷ú\u0001úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000ðú\u0007ðýû\u0004ô\u0002úô\u0003ú÷ù\u0002ðúÿ\u0003ú÷ø\u0003óû\u0003ú÷ø÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000úô\u0003õö\u0006ôù\u0004úó\u0004ò\u0004úò\u0005úñ\u0006ðúþ\u0004ð\u0006ï\u0007úð\u0007õö\u0006ï\u0007úï\bú÷üÿú÷û\u0000ú÷û\u0000úñ\u0006ðúý\u0005óùø\bï\u0007úð\u0007õö\u0006ï\u0007ú÷ú\u0001ú÷ù\u0002ú÷ø\u0003ú÷÷\u0004úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000ðúü\u0006ô\u0002úô\u0003ú÷ö\u0005ðúû\u0007ú÷õ\u0006ðÿ÷\u0006ú÷õ÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000úô\u0003õö\u0006ôù\u0004úó\u0004ò\u0004úò\u0005úñ\u0006ðúú\bôþÿóù\u0005úð\u0007öû\u0000úï\bú÷üÿú÷û\u0000ú÷û\u0000úñ\u0006ðù\u0004ÿóù\u0005úð\u0007õö\u0006ï\u0007ú÷ú\u0001ú÷ù\u0002ú÷ø\u0003ú÷÷\u0004úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000ðú\u0007ú÷ö\u0005ô\u0002úô\u0003ú÷õ\u0006ôú\u0003ú÷ô\u0007õýÿú÷ô÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000úô\u0003óü\u0002òû\u0004úó\u0004ò\u0004úò\u0005úñ\u0006ðù\u0003\u0000ô÷\u0006úð\u0007õö\u0006ï\u0007úï\bú÷üÿú÷û\u0000ú÷û\u0000úñ\u0006ðûú\u0007óú\u0004ôý\u0000ï\u0007úð\u0007öû\u0000ú÷ú\u0001ú÷ù\u0002ú÷ø\u0003ú÷÷\u0004úö\u0001ó÷þ\u0004úõ\u0002ðûù\bðú\u0007ú÷ö\u0005ô\u0002úô\u0003ú÷õ\u0006ôú\u0003ú÷ô\u0007õýÿú÷ô÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000úô\u0003õ\u0001ô\u0002úó\u0004ò\u0004úò\u0005úñ\u0006óø\u0000\u0001óú\u0004ôý\u0000ï\u0007úð\u0007öû\u0000úï\bú÷üÿú÷û\u0000ú÷ú\u0001úö\u0001ó÷þ\u0004úõ\u0002ó÷\u0001\u0001öûû\u0000ðú\u0007ú÷ù\u0002ô\u0002úô\u0003ú÷ø\u0003ôú\u0003ú÷÷\u0004õýÿú÷÷÷\u0000úö\u0001ó÷þ\u0004úõ\u0002ðûù\búô\u0003óü\u0002òû\u0004úó\u0004ò\u0004úò\u0005úñ\u0006ð\u0000õ\u0007ôþÿôý\u0000ï\u0007úð\u0007õö\u0006ï\u0007úï\bú÷üÿú÷û\u0000ú÷ú\u0001ò\u0004ðú\u0007ú÷ù\u0002ô\u0002úò\u0005úñ\u0006ðþÿÿð\u0006ï\u0007úð\u0007õö\u0006ï\u0007ú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷ú\u0001úö\u0001ó÷þ\u0004úõ\u0002ðûù\bðù\u0002\u0001ô\u0002úô\u0003ú÷õ\u0006ðù\u0001\u0002ú÷ô\u0007ðýý\u0002ú÷ô\u0007ú÷ó\bôú\u0003úöýÿõýÿúöý÷\u0000úö\u0001úõ\u0002úô\u0003úó\u0004ó÷\u0001\u0001úò\u0005ôú\u0003úñ\u0006õýÿúð\u0007õ\u0001ô\u0002úï\bò\u0004úð\u0007ú÷üÿðù\u0000\u0003òÿ\u0000ôþÿôý\u0000ï\u0007ú÷û\u0000öû\u0000ú÷ú\u0001ú÷ù\u0002ú÷ø\u0003ú÷÷\u0004úö\u0001ðú\u0007ú÷ö\u0005ô\u0002ú÷õ\u0006ú÷ô\u0007ú÷ó\búöýÿóøþ\u0003óú\u0004óù\u0005úöü\u0000öû\u0000úöû\u0001úöú\u0002úöù\u0003ú÷÷\u0004ò\u0004óøÿ\u0002ô\u0002úð\u0007úöø\u0004ðùÿ\u0004úö÷\u0005ó÷\u0007úö÷\u0005úöö\u0006ôú\u0003úöõ\u0007õýÿúöõ÷\u0000úö\u0001öùý\u0000ðùþ\u0005õýÿõýÿõýÿúõ\u0002õü\u0000úô\u0003úó\u0004óþø\u0003ðùý\u0006ðùü\u0007úò\u0005óÿù\u0001ðùû\búñ\u0006úð\u0007öøø\u0006úï\bú÷üÿô\u0002ú÷û\u0000ô\u0002ðùþ\u0005ú÷ú\u0001òÿ\u0000ú÷ù\u0002ú÷ø\u0003óÿù\u0001ðùû\bï\u0003ûÿú÷÷\u0004ú÷ö\u0005òÿ\u0000úñ\u0006úð\u0007öøø\u0006ú÷õ\u0006ú÷üÿô\u0002ú÷ô\u0007ô\u0002ú÷ó\bóÿûÿöùû\u0002úöýÿúöü\u0000ú÷ó\bõ\u0001ô\u0002úöû\u0001õ\u0001ô\u0002ú÷ô\u0007úöú\u0002ö÷þ\u0001ð\u0006ï\u0007úöù\u0003öû\u0000úöø\u0004úö÷\u0005úöö\u0006úööø\u00064¿òÿü;ßòÿüúèó\u0000ýêöüð÷\u0003\u0002\u0000÷\u0006÷\u0003\u0013ßøûþñø\u00064¿òÿü;ßòÿü\bÊû\fã\u0000\u0017Úý\u0004ö\u0002ø\u00064¿òÿü;ßòÿü\u0004È\u0010ùð÷\u0006õü÷\u0000úö\u0001ïû\u0007öùý\u0000úõ\u0002úô\u0003úó\u0004ñüø\u0007úò\u0005úñ\u0006úð\u0007óÿûÿúï\bòûû\u0004ú÷üÿú÷û\u0000õýÿú÷ú\u0001öùý\u0000ú÷ù\u0002öùû\u0002ú÷ø\u0003õö\u0006õö\u0006ï\u0007ô\u0002ú÷÷\u0004õö\u0006ôù\u0004ú÷ö\u0005ú÷õ\u0006ï\u0003ú\u0000ôþÿóù\u0005ú÷ô\u0007öû\u0000ú÷ó\búöýÿúöü\u0000úöû\u0001úö\u0001ôþö\u0004ðú\u0007óùý\u0003úöú\u0002úöù\u0003ú÷ö\u0005ú÷õ\u0006ï\u0003ù\u0001óùø\bï\u0007ú÷ô\u0007õö\u0006ï\u0007úöø\u0004úö÷\u0005úöö\u0006úöö\u0006úöõ\u0007õùý\u0001úöô\bó÷û\u0007úöô\búõþÿôú\u0003úõý\u0000õýÿúõý\u0000úõü\u0001ôú\u0003úõû\u0002õýÿúõû÷\u0000úö\u0001ôþö\u0004úõ\u0002úô\u0003úó\u0004ñüø\u0007úò\u0005úñ\u0006úð\u0007óÿûÿúï\bðú\u0007ðú\u0007ú÷üÿú÷û\u0000õýÿú÷ú\u0001öùý\u0000ú÷ù\u0002öùû\u0002ú÷ø\u0003õ\u0001ô\u0002ú÷÷\u0004õö\u0006õö\u0006ï\u0007ô\u0002ú÷ö\u0005óü\u0002òû\u0004úó\u0004ú÷õ\u0006ï\u0003ø\u0002òÿ\u0000óùø\bï\u0007ú÷ô\u0007õö\u0006ï\u0007ú÷ó\búöýÿúöü\u0000ï\u0003÷\u0003ô\u0002úó\u0004ú÷õ\u0006ð\u0000ô\bóù\u0005ú÷ô\u0007öû\u0000úöû\u0001úöú\u0002úöù\u0003ïü\u0006ï\u0003ö\u0004ô\u0002ú÷ö\u0005ú÷õ\u0006ï\u0003õ\u0005ôþÿôý\u0000ï\u0007ú÷ô\u0007õö\u0006ï\u0007úöø\u0004úö÷\u0005úöö\u0006úöö\u0006úöõ\u0007ôú\u0003úöô\bõýÿúöô\búõþÿï\u0003ô\u0006úõý\u0000ï\u0003ó\u0007úõý÷\u0000óÿûÿúö\u0001úõ\u0002úô\u0003õö\u0006õö\u0006òû\u0004úó\u0004ò\u0004úò\u0005úñ\u0006ï\u0003ò\bôý\u0000ï\u0007úð\u0007õö\u0006ï\u0007úï\bú÷üÿú÷û\u0000ú÷û\u0000ú÷ú\u0001óöü\u0007òÿ\u0000ô÷\u0006ú÷ù\u0002öû\u0000ú÷ø\u0003ú÷÷\u0004ú÷ö\u0005ú÷ö÷\u0000óÿûÿúö\u0001úõ\u0002úô\u0003óü\u0002ï\u0007ô\u0002úó\u0004ò\u0004úò\u0005úñ\u0006ï\u0002üÿôþÿóù\u0005úð\u0007öû\u0000úï\bú÷üÿú÷û\u0000ú÷ú\u0001óÿûÿúö\u0001úõ\u0002ï\u0002û\u0000òü\u0003úô\u0003ú÷ù\u0002õõ\u0007ú÷ø\u0003öõ\u0006ú÷ø÷\u0000ï\u0002ú\u0001úö\u0001õü\u0000úõ\u0002úô\u0003ñý\u0003óÿø\u0002ï\u0002ù\u0002óÿõ\u0005úó\u0004óÿõ\u0005ï\u0002ø\u0003òÿ\u0000úò\u0005úñ\u0006úð\u0007úï\bï\u0002÷\u0004ú÷üÿï\u0002ö\u0005ú÷û\u0000ï\u0002õ\u0006ï\u0002ô\u0007ú÷ú\u0001õü\u0000úò\u0005úñ\u0006óÿûÿú÷ù\u0002úï\bóùû\u0005õýÿú÷ø\u0003ï\u0002ó\bú÷÷\u0004óþø\u0003ðùý\u0006ï\u0001ýÿú÷ö\u0005ñþ\u0002ðùý\u0006úò\u0005úñ\u0006ú÷õ\u0006úï\bôú\u0003ðú\u0007ú÷ô\u0007ú÷ó\búñ\u0006úöýÿúï\búöü\u0000óü\u0002òû\u0004úöû\u0001ò\u0004úöú\u0002úöù\u0003ï\u0001ü\u0000óù\u0005úöø\u0004öû\u0000úö÷\u0005úöö\u0006úöõ\u0007úöõ\u0007úöô\bôö\u0007òÿ\u0000ô÷\u0006úõþÿöû\u0000úõý\u0000úõü\u0001úõû\u0002úõûýì\u001cåê\u0010î\u0005íþ\u0001\u00001º÷@ÙÙþ\u0007ùíûï$â\u0000".getBytes("ISO-8859-1"), 0, bArr, 0, 22765);
        m = bArr;
        f159o = 224;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:185:0x069e A[PHI: r15
      0x069e: PHI (r15v31 char) = 
      (r15v5 char)
      (r15v6 char)
      (r15v10 char)
      (r15v11 char)
      (r15v12 char)
      (r15v16 char)
      (r15v25 char)
      (r15v28 char)
      (r15v32 char)
     binds: [B:181:0x067d, B:179:0x0653, B:173:0x061f, B:171:0x05f4, B:178:0x064d, B:166:0x057f, B:165:0x0578, B:144:0x03e2, B:116:0x013f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(android.content.Context r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1778
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.a(android.content.Context):void");
    }

    static Object d(Object obj) throws Throwable {
        Object obj2;
        ec ecVar = new ec(obj);
        Object[] objArr = new Object[1];
        ax((short) 399, (byte) 74, (short) 101, objArr);
        String str = (String) objArr[0];
        short s = (short) 22680;
        byte[] bArr = m;
        Object[] objArr2 = new Object[1];
        ax(s, (byte) (-bArr[349]), bArr[5], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            char c2 = 330;
            Object[] objArr4 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            byte b2 = bArr[20];
            Object[] objArr5 = new Object[1];
            ax((short) 22665, b2, b2, objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i2 = 0;
            while (i2 < objArr7.length) {
                Object[] objArr8 = {objArr7[i2]};
                short s2 = (short) 22661;
                byte[] bArr2 = m;
                Object[] objArr9 = new Object[1];
                ax(s2, bArr2[c2], bArr2[83], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[0]);
                Object[] objArr10 = new Object[1];
                ax((short) 22645, bArr2[8], bArr2[30], objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                ax(s, bArr2[c2], bArr2[8736], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                ax(s2, bArr2[330], bArr2[83], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                byte b3 = bArr2[339];
                short s3 = bArr2[32];
                Object[] objArr13 = new Object[1];
                ax((short) 22639, b3, s3, objArr13);
                iArr[i2] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i2++;
                c2 = 330;
            }
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                try {
                } catch (Throwable th) {
                    if (i3 < 24 || i3 >= 27) {
                        throw th;
                    }
                    ecVar.i = th;
                    ecVar.b(18);
                    i3 = 20;
                }
                switch (ecVar.b(iArr[i3])) {
                    case -14:
                        i3 = 27;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        ecVar.b(15);
                        int i5 = ecVar.d;
                        if (i5 != 23 && i5 == 53) {
                            i4 = 21;
                            i3 = i4;
                        } else {
                            i3 = 1;
                        }
                        break;
                    case -12:
                        ecVar.b(13);
                        throw ((Throwable) ecVar.j);
                    case -11:
                        i3 = 28;
                        break;
                    case -10:
                        i3 = 30;
                        break;
                    case -9:
                        ecVar.b(47);
                        if (ecVar.d == 0) {
                            i4 = 19;
                        }
                        i3 = i4;
                        break;
                    case -8:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        h = ecVar.d;
                        i3 = i4;
                        break;
                    case -7:
                        ecVar.a = i;
                        ecVar.b(1);
                        i3 = i4;
                        break;
                    case -6:
                        ecVar.b(13);
                        return ecVar.j;
                    case -5:
                        i3 = 11;
                        break;
                    case -4:
                        i3 = 9;
                        break;
                    case -3:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(26);
                        Object obj3 = ecVar.j;
                        Object objD = al.d(-1677022115);
                        if (objD == null) {
                            objD = al.c((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 5485), View.getDefaultSize(0, 0), TextUtils.lastIndexOf("", '0') + 25, 1004918437, false, "d", null);
                        }
                        obj2 = ((Field) objD).get(obj3);
                        ecVar.i = obj2;
                        ecVar.b(25);
                        i3 = i4;
                        break;
                    case -2:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(26);
                        obj2 = ecVar.j;
                        ecVar.i = obj2;
                        ecVar.b(25);
                        i3 = i4;
                        break;
                    case -1:
                        i3 = 5;
                        break;
                    default:
                        i3 = i4;
                        break;
                }
            }
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:93:0x0134. Please report as an issue. */
    static Object b(Object obj) throws Throwable {
        int i2;
        Object obj2;
        ec ecVar = new ec(obj);
        Object[] objArr = new Object[1];
        ax((short) (f159o | 278), (byte) 74, (short) 103, objArr);
        String str = (String) objArr[0];
        short s = (short) 22680;
        byte[] bArr = m;
        Object[] objArr2 = new Object[1];
        ax(s, (byte) (-bArr[349]), bArr[5], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            char c2 = 330;
            Object[] objArr4 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            byte b2 = bArr[20];
            Object[] objArr5 = new Object[1];
            ax((short) 22665, b2, b2, objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i3 = 0;
            while (i3 < objArr7.length) {
                Object[] objArr8 = {objArr7[i3]};
                short s2 = (short) 22661;
                byte[] bArr2 = m;
                Object[] objArr9 = new Object[1];
                ax(s2, bArr2[c2], bArr2[83], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[0]);
                Object[] objArr10 = new Object[1];
                ax((short) 22645, bArr2[8], bArr2[30], objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                ax(s, bArr2[c2], bArr2[8736], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                ax(s2, bArr2[330], bArr2[83], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                byte b3 = bArr2[339];
                short s3 = bArr2[32];
                Object[] objArr13 = new Object[1];
                ax((short) 22639, b3, s3, objArr13);
                iArr[i3] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i3++;
                c2 = 330;
            }
            int i4 = 0;
            while (true) {
                switch (ecVar.b(iArr[i4])) {
                    case -16:
                        i4 = 9;
                        break;
                    case -15:
                        i4 = 31;
                        break;
                    case -14:
                        ecVar.b(47);
                        i4 = ecVar.d != 0 ? i4 + 1 : 30;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        h = ecVar.d;
                        break;
                    case -12:
                        i2 = i;
                        ecVar.a = i2;
                        ecVar.b(1);
                        break;
                    case -11:
                        i4 = 1;
                        break;
                    case -10:
                        i4 = 21;
                        break;
                    case -9:
                        ecVar.b(12);
                        if (ecVar.d == 0) {
                            i4 = 20;
                        }
                        break;
                    case -8:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        i = ecVar.d;
                        break;
                    case -7:
                        i2 = h;
                        ecVar.a = i2;
                        ecVar.b(1);
                        break;
                    case -6:
                        break;
                    case -5:
                        i4 = 11;
                        break;
                    case -4:
                        i4 = 22;
                        break;
                    case -3:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(26);
                        Object obj3 = ecVar.j;
                        Object objD = al.d(-1677945636);
                        if (objD == null) {
                            objD = al.c((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 5485), TextUtils.getTrimmedLength(""), 24 - View.resolveSizeAndState(0, 0, 0), 1007939108, false, com.appsamurai.storyly.util.ui.blur.c.c, null);
                        }
                        obj2 = ((Field) objD).get(obj3);
                        ecVar.i = obj2;
                        ecVar.b(25);
                        break;
                    case -2:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(26);
                        obj2 = ecVar.j;
                        ecVar.i = obj2;
                        ecVar.b(25);
                        break;
                    case -1:
                        i4 = 5;
                        break;
                    default:
                        break;
                }
                ecVar.b(13);
                return ecVar.j;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:158:0x0139. Please report as an issue. */
    static byte[][] e(Context context, boolean z) throws Throwable {
        ec ecVar = new ec(context, z ? 1 : 0);
        Object[] objArr = new Object[1];
        ax((short) 776, (byte) 74, (short) 274, objArr);
        int i2 = 0;
        String str = (String) objArr[0];
        short s = (short) 22680;
        byte[] bArr = m;
        Object[] objArr2 = new Object[1];
        ax(s, (byte) (-bArr[349]), bArr[5], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            char c2 = 330;
            Object[] objArr4 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            byte b2 = bArr[20];
            Object[] objArr5 = new Object[1];
            ax((short) 22665, b2, b2, objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i3 = 0;
            while (i3 < objArr7.length) {
                Object[] objArr8 = {objArr7[i3]};
                short s2 = (short) 22661;
                byte[] bArr2 = m;
                Object[] objArr9 = new Object[1];
                ax(s2, bArr2[c2], bArr2[83], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[0]);
                Object[] objArr10 = new Object[1];
                ax((short) 22645, bArr2[8], bArr2[30], objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                ax(s, bArr2[c2], bArr2[8736], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                ax(s2, bArr2[330], bArr2[83], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                byte b3 = bArr2[339];
                short s3 = bArr2[32];
                Object[] objArr13 = new Object[1];
                ax((short) 22639, b3, s3, objArr13);
                iArr[i3] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i3++;
                c2 = 330;
            }
            while (true) {
                switch (ecVar.b(iArr[i2])) {
                    case -31:
                        i2 = 76;
                        break;
                    case -30:
                        ecVar.b(15);
                        int i4 = ecVar.d;
                        i2 = (i4 != 12 && i4 == 64) ? 59 : 16;
                        break;
                    case -29:
                        i2 = 71;
                        break;
                    case -28:
                        ecVar.b(15);
                        i2 = ecVar.d != 0 ? 30 : 44;
                        break;
                    case -27:
                        i2 = 10;
                        break;
                    case -26:
                        i2 = 70;
                        break;
                    case -25:
                        ecVar.b(47);
                        i2 = ecVar.d != 0 ? i2 + 1 : 69;
                        break;
                    case -24:
                        i2 = 25;
                        break;
                    case -23:
                        i2 = 55;
                        break;
                    case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                        ecVar.b(47);
                        if (ecVar.d == 0) {
                            i2 = 54;
                        }
                        break;
                    case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                        i2 = 72;
                        break;
                    case -20:
                        i2 = 74;
                        break;
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        ecVar.b(47);
                        if (ecVar.d == 0) {
                            i2 = 43;
                        }
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        h = ecVar.d;
                        break;
                    case -17:
                        ecVar.a = i;
                        ecVar.b(1);
                        break;
                    case -16:
                        break;
                    case -15:
                        i2 = 1;
                        break;
                    case -14:
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        i2 = 33;
                        break;
                    case -12:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        ecVar.i = new byte[ecVar.d][];
                        ecVar.b(25);
                        break;
                    case -11:
                        i2 = 47;
                        break;
                    case -10:
                        ecVar.a = 4;
                        ecVar.b(9);
                        ecVar.b(26);
                        Context context2 = (Context) ecVar.j;
                        ecVar.b(26);
                        c cVar = (c) ecVar.j;
                        ecVar.b(26);
                        String str4 = (String) ecVar.j;
                        ecVar.b(26);
                        t.c(context2, cVar, str4, (Throwable) ecVar.j);
                        break;
                    case -9:
                        ecVar.i = c.NATIVE_AUDIT_TRAIL_METHOD_RETURNS_NULL;
                        ecVar.b(25);
                        break;
                    case -8:
                        i2 = 77;
                        break;
                    case -7:
                        i2 = 79;
                        break;
                    case -6:
                        ecVar.b(12);
                        if (ecVar.d == 0) {
                            i2 = 9;
                        }
                        break;
                    case -5:
                        i2 = 20;
                        break;
                    case -4:
                        i2 = 6;
                        break;
                    case -3:
                        ecVar.b(187);
                        if (ecVar.d == 0) {
                            i2 = 5;
                        }
                        break;
                    case -2:
                        ecVar.i = ai();
                        ecVar.b(25);
                        break;
                    case -1:
                        i2 = 22;
                        break;
                    default:
                        break;
                }
                ecVar.b(13);
                return (byte[][]) ecVar.j;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:189:0x014a, code lost:
    
        r1.i = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x01a4, code lost:
    
        r1.b(25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x0218, code lost:
    
        r0 = 40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static byte[][] a(android.content.Context r16, boolean r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 682
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.a(android.content.Context, boolean):byte[][]");
    }

    /* JADX WARN: Removed duplicated region for block: B:456:0x0605 A[Catch: all -> 0x067f, TryCatch #18 {all -> 0x067f, blocks: (B:447:0x05e9, B:454:0x05ff, B:456:0x0605, B:457:0x0606, B:462:0x061a), top: B:551:0x05e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0606 A[Catch: all -> 0x067f, TryCatch #18 {all -> 0x067f, blocks: (B:447:0x05e9, B:454:0x05ff, B:456:0x0605, B:457:0x0606, B:462:0x061a), top: B:551:0x05e9 }] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x067d A[Catch: all -> 0x06f2, TryCatch #5 {all -> 0x06f2, blocks: (B:469:0x0665, B:476:0x0677, B:478:0x067d, B:479:0x067e, B:482:0x0685, B:484:0x06b0, B:485:0x06c3, B:486:0x06db), top: B:527:0x0665 }] */
    /* JADX WARN: Removed duplicated region for block: B:479:0x067e A[Catch: all -> 0x06f2, TryCatch #5 {all -> 0x06f2, blocks: (B:469:0x0665, B:476:0x0677, B:478:0x067d, B:479:0x067e, B:482:0x0685, B:484:0x06b0, B:485:0x06c3, B:486:0x06db), top: B:527:0x0665 }] */
    /* JADX WARN: Removed duplicated region for block: B:498:0x073e  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0748  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void d(java.lang.String r19, java.lang.String r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1980
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.d(java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0216 A[PHI: r0
      0x0216: PHI (r0v31 int) = 
      (r0v17 int)
      (r0v20 int)
      (r0v21 int)
      (r0v22 int)
      (r0v23 int)
      (r0v10 int)
      (r0v24 int)
      (r0v10 int)
      (r0v10 int)
      (r0v25 int)
      (r0v26 int)
      (r0v10 int)
      (r0v10 int)
      (r0v27 int)
      (r0v10 int)
      (r0v28 int)
      (r0v29 int)
      (r0v10 int)
      (r0v10 int)
      (r0v30 int)
      (r0v10 int)
     binds: [B:174:0x0214, B:166:0x0201, B:165:0x01fe, B:162:0x01f4, B:161:0x01f1, B:159:0x01ec, B:160:0x01ee, B:157:0x01da, B:153:0x01ce, B:154:0x01d0, B:147:0x01a9, B:145:0x01a4, B:143:0x0191, B:141:0x018a, B:133:0x016d, B:132:0x0169, B:131:0x0165, B:129:0x0160, B:156:0x01d6, B:125:0x014f, B:124:0x014d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean d(int r17) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.d(int):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:141:0x0143, code lost:
    
        r1.a = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0199, code lost:
    
        r1.b(1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.facetec.sdk.cp v() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 552
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.v():com.facetec.sdk.cp");
    }

    /* JADX WARN: Code restructure failed: missing block: B:113:0x013c, code lost:
    
        r1.a = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0193, code lost:
    
        r1.b(1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.facetec.sdk.co q() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.q():com.facetec.sdk.co");
    }

    static cl p() {
        int iB = gj.AnonymousClass32.b();
        int iB2 = gj.AnonymousClass32.b();
        return (cl) c(984600981, -984600979, gj.AnonymousClass32.b(), iB, gj.AnonymousClass32.b(), new Object[0], iB2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:125:0x0141, code lost:
    
        r1.a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01a6, code lost:
    
        r1.b(1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.facetec.sdk.db o() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 516
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.o():com.facetec.sdk.db");
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0141, code lost:
    
        r1.a = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0161, code lost:
    
        r1.b(1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.facetec.sdk.cv m() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.m():com.facetec.sdk.cv");
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0139, code lost:
    
        r1.a = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0158, code lost:
    
        r1.b(1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.facetec.sdk.ct k() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.k():com.facetec.sdk.ct");
    }

    static cs f() {
        int iB = gj.AnonymousClass32.b();
        int iB2 = gj.AnonymousClass32.b();
        return (cs) c(2081813785, -2081813784, gj.AnonymousClass32.b(), iB, gj.AnonymousClass32.b(), new Object[0], iB2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:85:0x012e. Please report as an issue. */
    static cr i() throws Throwable {
        int iAc;
        ec ecVar = new ec();
        byte b2 = (byte) 74;
        Object[] objArr = new Object[1];
        ax((short) 2617, b2, (short) (b2 | 32), objArr);
        int i2 = 0;
        String str = (String) objArr[0];
        short s = (short) 22680;
        byte[] bArr = m;
        Object[] objArr2 = new Object[1];
        ax(s, (byte) (-bArr[349]), bArr[5], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            char c2 = 330;
            Object[] objArr4 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            byte b3 = bArr[20];
            Object[] objArr5 = new Object[1];
            ax((short) 22665, b3, b3, objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i3 = 0;
            while (i3 < objArr7.length) {
                Object[] objArr8 = {objArr7[i3]};
                short s2 = (short) 22661;
                byte[] bArr2 = m;
                Object[] objArr9 = new Object[1];
                ax(s2, bArr2[c2], bArr2[83], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[0]);
                Object[] objArr10 = new Object[1];
                ax((short) 22645, bArr2[8], bArr2[30], objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                ax(s, bArr2[c2], bArr2[8736], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                ax(s2, bArr2[330], bArr2[83], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                ax((short) 22639, bArr2[339], bArr2[32], objArr13);
                iArr[i3] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i3++;
                c2 = 330;
            }
            while (true) {
                switch (ecVar.b(iArr[i2])) {
                    case -14:
                        i2 = 1;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        i2 = 33;
                        break;
                    case -12:
                        ecVar.b(47);
                        i2 = ecVar.d != 0 ? i2 + 1 : 32;
                        break;
                    case -11:
                        i2 = 9;
                        break;
                    case -10:
                        i2 = 22;
                        break;
                    case -9:
                        ecVar.b(47);
                        if (ecVar.d == 0) {
                            i2 = 21;
                        }
                        break;
                    case -8:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        h = ecVar.d;
                        break;
                    case -7:
                        iAc = i;
                        ecVar.a = iAc;
                        ecVar.b(1);
                        break;
                    case -6:
                        break;
                    case -5:
                        i2 = 23;
                        break;
                    case -4:
                        i2 = 11;
                        break;
                    case -3:
                        ecVar.i = cr.values();
                        ecVar.b(25);
                        break;
                    case -2:
                        iAc = ac();
                        ecVar.a = iAc;
                        ecVar.b(1);
                        break;
                    case -1:
                        i2 = 6;
                        break;
                    default:
                        break;
                }
                ecVar.b(13);
                return (cr) ecVar.j;
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x0143, code lost:
    
        r1.a = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0160, code lost:
    
        r1.b(1);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.facetec.sdk.cm j() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 532
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.j():com.facetec.sdk.cm");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:630:0x075b A[Catch: all -> 0x07b0, TryCatch #15 {all -> 0x07b0, blocks: (B:633:0x076f, B:652:0x07f7, B:628:0x0755, B:630:0x075b, B:631:0x075c, B:632:0x075d, B:634:0x0775, B:641:0x07aa, B:642:0x07ac, B:645:0x07b4, B:646:0x07c6, B:651:0x07e4, B:653:0x07fc, B:658:0x0818, B:666:0x0834, B:671:0x084d), top: B:760:0x075d }] */
    /* JADX WARN: Removed duplicated region for block: B:631:0x075c A[Catch: all -> 0x07b0, TryCatch #15 {all -> 0x07b0, blocks: (B:633:0x076f, B:652:0x07f7, B:628:0x0755, B:630:0x075b, B:631:0x075c, B:632:0x075d, B:634:0x0775, B:641:0x07aa, B:642:0x07ac, B:645:0x07b4, B:646:0x07c6, B:651:0x07e4, B:653:0x07fc, B:658:0x0818, B:666:0x0834, B:671:0x084d), top: B:760:0x075d }] */
    /* JADX WARN: Removed duplicated region for block: B:679:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x0899  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:694:0x08a8  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:699:0x08b1  */
    /* JADX WARN: Removed duplicated region for block: B:702:0x08b6  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x08ef  */
    /* JADX WARN: Removed duplicated region for block: B:827:0x0902 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v61, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v91, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void a(android.content.res.AssetManager r20, java.lang.String r21, java.lang.String r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 2436
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.a(android.content.res.AssetManager, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0332 A[Catch: all -> 0x0466, TryCatch #4 {all -> 0x0466, blocks: (B:290:0x031f, B:324:0x03e6, B:297:0x032c, B:299:0x0332, B:300:0x0333, B:305:0x034b, B:306:0x0353, B:307:0x0366, B:312:0x0388, B:317:0x03a9, B:318:0x03b7, B:319:0x03b8, B:320:0x03cd, B:323:0x03dd, B:325:0x03eb, B:326:0x03fe, B:331:0x041e, B:338:0x043b, B:343:0x0454), top: B:376:0x034b }] */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0333 A[Catch: all -> 0x0466, TryCatch #4 {all -> 0x0466, blocks: (B:290:0x031f, B:324:0x03e6, B:297:0x032c, B:299:0x0332, B:300:0x0333, B:305:0x034b, B:306:0x0353, B:307:0x0366, B:312:0x0388, B:317:0x03a9, B:318:0x03b7, B:319:0x03b8, B:320:0x03cd, B:323:0x03dd, B:325:0x03eb, B:326:0x03fe, B:331:0x041e, B:338:0x043b, B:343:0x0454), top: B:376:0x034b }] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x047b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0480  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(java.io.File r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.e(java.io.File):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1003:0x0c63 A[Catch: all -> 0x0d04, TryCatch #12 {, blocks: (B:639:0x0003, B:641:0x0086, B:642:0x008a, B:644:0x008f, B:646:0x0126, B:968:0x0ba5, B:1036:0x0cf0, B:975:0x0bcf, B:982:0x0bf4, B:989:0x0c19, B:996:0x0c3e, B:1003:0x0c63, B:1011:0x0c8a, B:1024:0x0cbf, B:1037:0x0cf9, B:1039:0x0cfb, B:1041:0x0d02, B:1042:0x0d03, B:640:0x0038, B:645:0x0091), top: B:1069:0x0003, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:1031:0x0ce6  */
    /* JADX WARN: Removed duplicated region for block: B:1033:0x0cea  */
    /* JADX WARN: Removed duplicated region for block: B:1193:0x0cf9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:970:0x0bc3  */
    /* JADX WARN: Removed duplicated region for block: B:975:0x0bcf A[Catch: all -> 0x0d04, TryCatch #12 {, blocks: (B:639:0x0003, B:641:0x0086, B:642:0x008a, B:644:0x008f, B:646:0x0126, B:968:0x0ba5, B:1036:0x0cf0, B:975:0x0bcf, B:982:0x0bf4, B:989:0x0c19, B:996:0x0c3e, B:1003:0x0c63, B:1011:0x0c8a, B:1024:0x0cbf, B:1037:0x0cf9, B:1039:0x0cfb, B:1041:0x0d02, B:1042:0x0d03, B:640:0x0038, B:645:0x0091), top: B:1069:0x0003, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:982:0x0bf4 A[Catch: all -> 0x0d04, TryCatch #12 {, blocks: (B:639:0x0003, B:641:0x0086, B:642:0x008a, B:644:0x008f, B:646:0x0126, B:968:0x0ba5, B:1036:0x0cf0, B:975:0x0bcf, B:982:0x0bf4, B:989:0x0c19, B:996:0x0c3e, B:1003:0x0c63, B:1011:0x0c8a, B:1024:0x0cbf, B:1037:0x0cf9, B:1039:0x0cfb, B:1041:0x0d02, B:1042:0x0d03, B:640:0x0038, B:645:0x0091), top: B:1069:0x0003, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:989:0x0c19 A[Catch: all -> 0x0d04, TryCatch #12 {, blocks: (B:639:0x0003, B:641:0x0086, B:642:0x008a, B:644:0x008f, B:646:0x0126, B:968:0x0ba5, B:1036:0x0cf0, B:975:0x0bcf, B:982:0x0bf4, B:989:0x0c19, B:996:0x0c3e, B:1003:0x0c63, B:1011:0x0c8a, B:1024:0x0cbf, B:1037:0x0cf9, B:1039:0x0cfb, B:1041:0x0d02, B:1042:0x0d03, B:640:0x0038, B:645:0x0091), top: B:1069:0x0003, inners: #9 }] */
    /* JADX WARN: Type inference failed for: r4v105, types: [int] */
    /* JADX WARN: Type inference failed for: r4v114, types: [int] */
    /* JADX WARN: Type inference failed for: r4v125, types: [int] */
    /* JADX WARN: Type inference failed for: r4v134, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v192, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected static void b(android.content.Context r20) throws com.facetec.sdk.av {
        /*
            Method dump skipped, instruction units count: 3500
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.b(android.content.Context):void");
    }

    private static void e(Context context) {
        c(-514351292, 514351295, gj.AnonymousClass32.b(), gj.AnonymousClass32.b(), gj.AnonymousClass32.b(), new Object[]{context}, gj.AnonymousClass32.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2021:0x1b33  */
    /* JADX WARN: Removed duplicated region for block: B:2032:0x1b51  */
    /* JADX WARN: Removed duplicated region for block: B:2035:0x1b57  */
    /* JADX WARN: Removed duplicated region for block: B:2042:0x1b86  */
    /* JADX WARN: Removed duplicated region for block: B:2047:0x1b90  */
    /* JADX WARN: Removed duplicated region for block: B:2052:0x1b99  */
    /* JADX WARN: Removed duplicated region for block: B:2059:0x1bc2  */
    /* JADX WARN: Removed duplicated region for block: B:2064:0x1bcb  */
    /* JADX WARN: Removed duplicated region for block: B:2068:0x1bd3  */
    /* JADX WARN: Removed duplicated region for block: B:2080:0x1c07  */
    /* JADX WARN: Removed duplicated region for block: B:2089:0x1c37  */
    /* JADX WARN: Removed duplicated region for block: B:2094:0x1c42  */
    /* JADX WARN: Removed duplicated region for block: B:2096:0x1c46  */
    /* JADX WARN: Removed duplicated region for block: B:2327:0x1c56 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v31, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v434, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void I() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 7810
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.I():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:557:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0722 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:655:0x0755 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void g() throws com.facetec.sdk.av {
        /*
            Method dump skipped, instruction units count: 1970
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.g():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static void a() {
        int i2;
        int i3;
        int iHashCode;
        synchronized (cq.class) {
            ec ecVar = new ec();
            Object[] objArr = new Object[1];
            ax((short) 13195, (byte) 74, (short) 188, objArr);
            int i4 = 0;
            String str = (String) objArr[0];
            short s = (short) 22680;
            byte[] bArr = m;
            Object[] objArr2 = new Object[1];
            ax(s, (byte) (-bArr[349]), bArr[5], objArr2);
            try {
                Object[] objArr3 = {(String) objArr2[0]};
                char c2 = 330;
                Object[] objArr4 = new Object[1];
                ax(s, bArr[330], bArr[8736], objArr4);
                Class<?> cls = Class.forName((String) objArr4[0]);
                byte b2 = bArr[20];
                Object[] objArr5 = new Object[1];
                ax((short) 22665, b2, b2, objArr5);
                String str2 = (String) objArr5[0];
                Object[] objArr6 = new Object[1];
                ax(s, bArr[330], bArr[8736], objArr6);
                Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
                int[] iArr = new int[objArr7.length];
                int i5 = 0;
                while (i5 < objArr7.length) {
                    Object[] objArr8 = new Object[1];
                    objArr8[i4] = objArr7[i5];
                    short s2 = (short) 22661;
                    byte[] bArr2 = m;
                    Object[] objArr9 = new Object[1];
                    ax(s2, bArr2[c2], bArr2[83], objArr9);
                    Class<?> cls2 = Class.forName((String) objArr9[i4]);
                    Object[] objArr10 = new Object[1];
                    ax((short) 22645, bArr2[8], bArr2[30], objArr10);
                    String str3 = (String) objArr10[i4];
                    Object[] objArr11 = new Object[1];
                    ax(s, bArr2[330], bArr2[8736], objArr11);
                    Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                    Object[] objArr12 = new Object[1];
                    ax(s2, bArr2[330], bArr2[83], objArr12);
                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                    Object[] objArr13 = new Object[1];
                    ax((short) 22639, bArr2[339], bArr2[32], objArr13);
                    iArr[i5] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                    i5++;
                    c2 = 330;
                    i4 = 0;
                }
                int i6 = i4;
                while (true) {
                    int i7 = i4 + 1;
                    try {
                    } finally {
                        if (i4 < i2 || i4 >= i) {
                        }
                    }
                    switch (ecVar.b(iArr[i4])) {
                        case -28:
                            i4 = 52;
                            break;
                        case -27:
                            ecVar.b(15);
                            int i8 = ecVar.d;
                            i4 = (i8 != 83 && i8 == 96) ? 18 : 7;
                            break;
                        case -26:
                            i4 = 47;
                            break;
                        case -25:
                            ecVar.b(15);
                            int i9 = ecVar.d;
                            if (i9 != 0 && i9 == 61) {
                            }
                            break;
                        case -24:
                            i4 = 53;
                            break;
                        case -23:
                            i4 = 55;
                            break;
                        case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                            ecVar.b(12);
                            if (ecVar.d != 0) {
                                i4 = i7;
                            } else {
                                i3 = 46;
                                i4 = i3;
                            }
                            break;
                        case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                            ecVar.a = 1;
                            ecVar.b(9);
                            ecVar.b(26);
                            iHashCode = ecVar.j.hashCode();
                            ecVar.a = iHashCode;
                            ecVar.b(1);
                            i4 = i7;
                            break;
                        case -20:
                            ecVar.b(13);
                            throw ((Throwable) ecVar.j);
                        case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                            i4 = 1;
                            break;
                        case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                            i4 = 40;
                            break;
                        case -17:
                            ecVar.b(12);
                            if (ecVar.d != 0) {
                                i4 = i7;
                            } else {
                                i3 = 38;
                                i4 = i3;
                            }
                            break;
                        case -16:
                            i4 = 5;
                            break;
                        case -15:
                            i4 = 29;
                            break;
                        case -14:
                            ecVar.b(12);
                            if (ecVar.d != 0) {
                                i4 = i7;
                            } else {
                                i3 = 28;
                                i4 = i3;
                            }
                            break;
                        case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                            ecVar.a = 1;
                            ecVar.b(9);
                            ecVar.b(10);
                            i = ecVar.d;
                            i4 = i7;
                            break;
                        case -12:
                            iHashCode = h;
                            ecVar.a = iHashCode;
                            ecVar.b(1);
                            i4 = i7;
                            break;
                        case -11:
                            break;
                        case -10:
                            i4 = 30;
                            break;
                        case -9:
                            break;
                        case -8:
                            ecVar.a = 1;
                            ecVar.b(9);
                            ecVar.b(10);
                            e = ecVar.d != 0 ? 1 : i6;
                            i4 = i7;
                            break;
                        case -7:
                            i4 = 15;
                            break;
                        case -6:
                            ab();
                            i4 = i7;
                            break;
                        case -5:
                            i4 = 48;
                            break;
                        case -4:
                            i4 = 50;
                            break;
                        case -3:
                            ecVar.b(12);
                            if (ecVar.d != 0) {
                                i4 = i7;
                            } else {
                                i3 = 4;
                                i4 = i3;
                            }
                            break;
                        case -2:
                            iHashCode = H();
                            ecVar.a = iHashCode;
                            ecVar.b(1);
                            i4 = i7;
                            break;
                        case -1:
                            i4 = 10;
                            break;
                        default:
                            i4 = i7;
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

    /* JADX WARN: Failed to find 'out' block for switch in B:134:0x0133. Please report as an issue. */
    static void d() throws Throwable {
        int i2;
        FaceTecAuditTrailImagesToReturn faceTecAuditTrailImagesToReturn;
        ec ecVar = new ec();
        Object[] objArr = new Object[1];
        ax((short) 13394, (byte) 74, (short) 199, objArr);
        int i3 = 0;
        String str = (String) objArr[0];
        short s = (short) 22680;
        byte[] bArr = m;
        Object[] objArr2 = new Object[1];
        ax(s, (byte) (-bArr[349]), bArr[5], objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            char c2 = 330;
            Object[] objArr4 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            byte b2 = bArr[20];
            Object[] objArr5 = new Object[1];
            ax((short) 22665, b2, b2, objArr5);
            String str2 = (String) objArr5[0];
            Object[] objArr6 = new Object[1];
            ax(s, bArr[330], bArr[8736], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i4 = 0;
            while (i4 < objArr7.length) {
                Object[] objArr8 = {objArr7[i4]};
                short s2 = (short) 22661;
                byte[] bArr2 = m;
                Object[] objArr9 = new Object[1];
                ax(s2, bArr2[c2], bArr2[83], objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[0]);
                Object[] objArr10 = new Object[1];
                ax((short) 22645, bArr2[8], bArr2[30], objArr10);
                String str3 = (String) objArr10[0];
                Object[] objArr11 = new Object[1];
                ax(s, bArr2[c2], bArr2[8736], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                Object[] objArr12 = new Object[1];
                ax(s2, bArr2[330], bArr2[83], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                byte b3 = bArr2[339];
                short s3 = bArr2[32];
                Object[] objArr13 = new Object[1];
                ax((short) 22639, b3, s3, objArr13);
                iArr[i4] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i4++;
                c2 = 330;
            }
            while (true) {
                int i5 = i3 + 1;
                switch (ecVar.b(iArr[i3])) {
                    case -25:
                        i3 = 55;
                        break;
                    case -24:
                        ecVar.b(15);
                        int i6 = ecVar.d;
                        i3 = (i6 != 0 && i6 == 1) ? 47 : 6;
                        break;
                    case -23:
                        i3 = 50;
                        break;
                    case SpaySdk.ERROR_SERVER_NO_RESPONSE /* -22 */:
                        ecVar.b(15);
                        i3 = ecVar.d != 10 ? 32 : 17;
                        break;
                    case SpaySdk.ERROR_NO_NETWORK /* -21 */:
                        i3 = 56;
                        break;
                    case -20:
                        i3 = 58;
                        break;
                    case StandardIntegrityErrorCode.INTEGRITY_TOKEN_PROVIDER_INVALID /* -19 */:
                        ecVar.b(47);
                        i3 = ecVar.d != 0 ? i5 : 46;
                        break;
                    case StandardIntegrityErrorCode.CLIENT_TRANSIENT_ERROR /* -18 */:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        h = ecVar.d;
                        break;
                    case -17:
                        i2 = i;
                        ecVar.a = i2;
                        ecVar.b(1);
                        break;
                    case -16:
                        i3 = 51;
                        break;
                    case -15:
                        i3 = 53;
                        break;
                    case -14:
                        ecVar.b(12);
                        if (ecVar.d == 0) {
                            i3 = 31;
                        }
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        i = ecVar.d;
                        break;
                    case -12:
                        i2 = h;
                        ecVar.a = i2;
                        ecVar.b(1);
                        break;
                    case -11:
                        i3 = 1;
                        break;
                    case -10:
                        break;
                    case -9:
                        ecVar.a = 1;
                        ecVar.b(9);
                        ecVar.b(10);
                        aj(ecVar.d);
                        break;
                    case -8:
                        i3 = 10;
                        break;
                    case -7:
                        i3 = 21;
                        break;
                    case -6:
                        i3 = 8;
                        break;
                    case -5:
                        i3 = 36;
                        break;
                    case -4:
                        ecVar.b(40);
                        if (ecVar.d == 0) {
                            i3 = 5;
                        }
                        break;
                    case -3:
                        faceTecAuditTrailImagesToReturn = FaceTecAuditTrailImagesToReturn.ONE;
                        ecVar.i = faceTecAuditTrailImagesToReturn;
                        ecVar.b(25);
                        break;
                    case -2:
                        faceTecAuditTrailImagesToReturn = bj.c;
                        ecVar.i = faceTecAuditTrailImagesToReturn;
                        ecVar.b(25);
                        break;
                    case -1:
                        i3 = 13;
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:2062:0x1e91 A[PHI: r4 r21 r22
      0x1e91: PHI (r4v629 char) = (r4v624 char), (r4v631 char) binds: [B:2060:0x1e8c, B:1940:0x18be] A[DONT_GENERATE, DONT_INLINE]
      0x1e91: PHI (r21v184 int) = (r21v183 int), (r21v185 int) binds: [B:2060:0x1e8c, B:1940:0x18be] A[DONT_GENERATE, DONT_INLINE]
      0x1e91: PHI (r22v322 int[]) = (r22v317 int[]), (r22v324 int[]) binds: [B:2060:0x1e8c, B:1940:0x18be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2274:0x2555 A[PHI: r21 r22
      0x2555: PHI (r21v188 int) = 
      (r21v0 int)
      (r21v1 int)
      (r21v2 int)
      (r21v3 int)
      (r21v5 int)
      (r21v6 int)
      (r21v7 int)
      (r21v8 int)
      (r21v9 int)
      (r21v10 int)
      (r21v11 int)
      (r21v14 int)
      (r21v189 int)
     binds: [B:2213:0x23ed, B:2208:0x23c1, B:2203:0x2395, B:2201:0x236d, B:2192:0x233b, B:2187:0x230f, B:2182:0x22e4, B:2175:0x22b8, B:2170:0x228c, B:2165:0x2260, B:2163:0x2238, B:2198:0x2365, B:1929:0x1852] A[DONT_GENERATE, DONT_INLINE]
      0x2555: PHI (r22v336 int[]) = 
      (r22v27 int[])
      (r22v30 int[])
      (r22v33 int[])
      (r22v34 int[])
      (r22v38 int[])
      (r22v41 int[])
      (r22v44 int[])
      (r22v49 int[])
      (r22v52 int[])
      (r22v55 int[])
      (r22v56 int[])
      (r22v60 int[])
      (r22v337 int[])
     binds: [B:2213:0x23ed, B:2208:0x23c1, B:2203:0x2395, B:2201:0x236d, B:2192:0x233b, B:2187:0x230f, B:2182:0x22e4, B:2175:0x22b8, B:2170:0x228c, B:2165:0x2260, B:2163:0x2238, B:2198:0x2365, B:1929:0x1852] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:2280:0x256a  */
    /* JADX WARN: Removed duplicated region for block: B:2283:0x2570  */
    /* JADX WARN: Removed duplicated region for block: B:2291:0x25a0  */
    /* JADX WARN: Removed duplicated region for block: B:2296:0x25aa  */
    /* JADX WARN: Removed duplicated region for block: B:2301:0x25b3 A[Catch: all -> 0x26cc, TryCatch #10 {, blocks: (B:1394:0x0003, B:1396:0x0084, B:1397:0x0088, B:1399:0x008f, B:1401:0x0124, B:2367:0x26b2, B:2284:0x2573, B:2301:0x25b3, B:2318:0x25f3, B:2330:0x2628, B:2337:0x2652, B:2345:0x2665, B:2369:0x26c1, B:2371:0x26c3, B:2373:0x26ca, B:2374:0x26cb, B:1395:0x0036, B:1400:0x0091), top: B:2398:0x0003, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:2308:0x25de  */
    /* JADX WARN: Removed duplicated region for block: B:2313:0x25e7  */
    /* JADX WARN: Removed duplicated region for block: B:2325:0x261d  */
    /* JADX WARN: Removed duplicated region for block: B:2337:0x2652 A[Catch: all -> 0x26cc, TryCatch #10 {, blocks: (B:1394:0x0003, B:1396:0x0084, B:1397:0x0088, B:1399:0x008f, B:1401:0x0124, B:2367:0x26b2, B:2284:0x2573, B:2301:0x25b3, B:2318:0x25f3, B:2330:0x2628, B:2337:0x2652, B:2345:0x2665, B:2369:0x26c1, B:2371:0x26c3, B:2373:0x26ca, B:2374:0x26cb, B:1395:0x0036, B:1400:0x0091), top: B:2398:0x0003, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:2352:0x2692  */
    /* JADX WARN: Removed duplicated region for block: B:2357:0x269d  */
    /* JADX WARN: Removed duplicated region for block: B:2362:0x26a8  */
    /* JADX WARN: Removed duplicated region for block: B:2364:0x26ac  */
    /* JADX WARN: Removed duplicated region for block: B:2474:0x26c1 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static boolean d(android.content.Context r30) throws com.facetec.sdk.ej {
        /*
            Method dump skipped, instruction units count: 10544
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.d(android.content.Context):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x01f0, code lost:
    
        if (r0 == 68) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void e() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 608
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.e():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:202:0x0142, code lost:
    
        r1.i = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0148, code lost:
    
        r1.b(25);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int G() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 642
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cq.G():int");
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean c() {
        int i2;
        int i3;
        boolean z;
        synchronized (cq.class) {
            ec ecVar = new ec();
            short s = (short) 22378;
            Object[] objArr = new Object[1];
            ax(s, (byte) (s & 223), (short) 80, objArr);
            int i4 = 0;
            String str = (String) objArr[0];
            short s2 = (short) 22680;
            byte[] bArr = m;
            Object[] objArr2 = new Object[1];
            ax(s2, (byte) (-bArr[349]), bArr[5], objArr2);
            try {
                Object[] objArr3 = {(String) objArr2[0]};
                char c2 = 330;
                Object[] objArr4 = new Object[1];
                ax(s2, bArr[330], bArr[8736], objArr4);
                Class<?> cls = Class.forName((String) objArr4[0]);
                byte b2 = bArr[20];
                Object[] objArr5 = new Object[1];
                ax((short) 22665, b2, b2, objArr5);
                String str2 = (String) objArr5[0];
                Object[] objArr6 = new Object[1];
                ax(s2, bArr[330], bArr[8736], objArr6);
                Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
                int[] iArr = new int[objArr7.length];
                int i5 = 0;
                while (i5 < objArr7.length) {
                    Object[] objArr8 = new Object[1];
                    objArr8[i4] = objArr7[i5];
                    short s3 = (short) 22661;
                    byte[] bArr2 = m;
                    Object[] objArr9 = new Object[1];
                    ax(s3, bArr2[c2], bArr2[83], objArr9);
                    Class<?> cls2 = Class.forName((String) objArr9[i4]);
                    Object[] objArr10 = new Object[1];
                    ax((short) 22645, bArr2[8], bArr2[30], objArr10);
                    String str3 = (String) objArr10[i4];
                    Object[] objArr11 = new Object[1];
                    ax(s2, bArr2[330], bArr2[8736], objArr11);
                    Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                    Object[] objArr12 = new Object[1];
                    ax(s3, bArr2[330], bArr2[83], objArr12);
                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                    Object[] objArr13 = new Object[1];
                    ax((short) 22639, bArr2[339], bArr2[32], objArr13);
                    iArr[i5] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                    i5++;
                    c2 = 330;
                    i4 = 0;
                }
                int i6 = i4;
                while (true) {
                    int i7 = i4 + 1;
                    try {
                    } finally {
                        if (i4 < i2 || i4 >= i) {
                        }
                    }
                    switch (ecVar.b(iArr[i4])) {
                        case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                            i4 = 21;
                            break;
                        case -12:
                            ecVar.b(15);
                            if (ecVar.d == 0) {
                                i7 = 17;
                            } else {
                                i4 = 1;
                            }
                            break;
                        case -11:
                            ecVar.b(13);
                            throw ((Throwable) ecVar.j);
                        case -10:
                            i4 = 22;
                            break;
                        case -9:
                            i4 = 24;
                            break;
                        case -8:
                            ecVar.b(12);
                            i4 = ecVar.d != 0 ? i7 : 15;
                            break;
                        case -7:
                            ecVar.a = 1;
                            ecVar.b(9);
                            ecVar.b(10);
                            i = ecVar.d;
                            break;
                        case -6:
                            i3 = h;
                            ecVar.a = i3;
                            ecVar.b(1);
                            break;
                        case -5:
                            ecVar.b(4);
                            z = ecVar.d == 0 ? i6 : 1;
                            break;
                        case -4:
                            i4 = 8;
                            break;
                        case -3:
                            i4 = 6;
                            break;
                        case -2:
                            i3 = e;
                            ecVar.a = i3;
                            ecVar.b(1);
                            break;
                        case -1:
                            i4 = 3;
                            break;
                        default:
                            break;
                    }
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        return z;
    }

    private static String F() {
        int iB = gj.AnonymousClass32.b();
        int iB2 = gj.AnonymousClass32.b();
        return (String) c(-950509423, 950509423, gj.AnonymousClass32.b(), iB, gj.AnonymousClass32.b(), new Object[0], iB2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean H() {
        int i2;
        int i3;
        boolean z;
        synchronized (cq.class) {
            ec ecVar = new ec();
            byte[] bArr = m;
            Object[] objArr = new Object[1];
            ax((short) (f159o | 22533), (byte) 74, (short) (-bArr[302]), objArr);
            int i4 = 0;
            String str = (String) objArr[0];
            short s = (short) 22680;
            Object[] objArr2 = new Object[1];
            ax(s, (byte) (-bArr[349]), bArr[5], objArr2);
            try {
                Object[] objArr3 = {(String) objArr2[0]};
                char c2 = 330;
                Object[] objArr4 = new Object[1];
                ax(s, bArr[330], bArr[8736], objArr4);
                Class<?> cls = Class.forName((String) objArr4[0]);
                byte b2 = bArr[20];
                Object[] objArr5 = new Object[1];
                ax((short) 22665, b2, b2, objArr5);
                String str2 = (String) objArr5[0];
                Object[] objArr6 = new Object[1];
                ax(s, bArr[330], bArr[8736], objArr6);
                Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
                int[] iArr = new int[objArr7.length];
                int i5 = 0;
                while (i5 < objArr7.length) {
                    Object[] objArr8 = new Object[1];
                    objArr8[i4] = objArr7[i5];
                    short s2 = (short) 22661;
                    byte[] bArr2 = m;
                    Object[] objArr9 = new Object[1];
                    ax(s2, bArr2[c2], bArr2[83], objArr9);
                    Class<?> cls2 = Class.forName((String) objArr9[i4]);
                    Object[] objArr10 = new Object[1];
                    ax((short) 22645, bArr2[8], bArr2[30], objArr10);
                    String str3 = (String) objArr10[i4];
                    Object[] objArr11 = new Object[1];
                    ax(s, bArr2[330], bArr2[8736], objArr11);
                    Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                    Object[] objArr12 = new Object[1];
                    ax(s2, bArr2[330], bArr2[83], objArr12);
                    Class<?> cls3 = Class.forName((String) objArr12[0]);
                    Object[] objArr13 = new Object[1];
                    ax((short) 22639, bArr2[339], bArr2[32], objArr13);
                    iArr[i5] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                    i5++;
                    c2 = 330;
                    i4 = 0;
                }
                int i6 = i4;
                while (true) {
                    int i7 = i4 + 1;
                    try {
                    } finally {
                        if (i4 < i2 || i4 >= i) {
                        }
                    }
                    switch (ecVar.b(iArr[i4])) {
                        case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                            i4 = 22;
                            break;
                        case -12:
                            ecVar.b(15);
                            i4 = ecVar.d != 53 ? 1 : 18;
                            break;
                        case -11:
                            ecVar.b(13);
                            throw ((Throwable) ecVar.j);
                        case -10:
                            i4 = 23;
                            break;
                        case -9:
                            i4 = 25;
                            break;
                        case -8:
                            ecVar.b(12);
                            if (ecVar.d == 0) {
                                i7 = 16;
                            }
                            i4 = i7;
                            break;
                        case -7:
                            ecVar.a = 1;
                            ecVar.b(9);
                            ecVar.b(10);
                            i = ecVar.d;
                            i4 = i7;
                            break;
                        case -6:
                            i3 = h;
                            ecVar.a = i3;
                            ecVar.b(1);
                            i4 = i7;
                            break;
                        case -5:
                            ecVar.b(4);
                            z = ecVar.d == 0 ? i6 : 1;
                            break;
                        case -4:
                            i4 = 8;
                            break;
                        case -3:
                            i4 = 6;
                            break;
                        case -2:
                            i3 = b;
                            ecVar.a = i3;
                            ecVar.b(1);
                            i4 = i7;
                            break;
                        case -1:
                            i4 = 3;
                            break;
                        default:
                            i4 = i7;
                            break;
                    }
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        return z;
    }
}
