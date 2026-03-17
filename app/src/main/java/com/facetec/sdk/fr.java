package com.facetec.sdk;

import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fr {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static char[] b;
    private static int c;
    public static fr d;
    private static long e;
    private static int i;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(short r6, short r7, byte r8) {
        /*
            byte[] r0 = com.facetec.sdk.fr.$$c
            int r8 = 110 - r8
            int r7 = r7 * 3
            int r7 = 1 - r7
            int r6 = r6 * 2
            int r6 = 3 - r6
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r7
            r5 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r6 = r6 + 1
            byte r4 = (byte) r8
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L24:
            r3 = r0[r6]
        L26:
            int r3 = -r3
            int r8 = r8 + r3
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fr.$$e(short, short, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        c = 0;
        i = 1;
        e = -3028250713298148048L;
        b = new char[]{59704, 61798, 55711, 41017, 34913, 37016, 31528, 17261, 56626, 50553, 60866, 37938, 48234, 42113, 20256, 30575, 8083, 1586, 11826, 54913, 63793, 57709, 35200, 45103, 22605, 16600, 27425, 4931, 15254, 8763, 51778, 62107, 38195, 48466, 42377, 19488, 29773, 7308, 3470, 5522, 15737, 17600, 27862, 29798, 40907, 42898, 53093, 54920, 65169, 1663, 10690, 12699, 22840, 24783, 34980, 36981, 48088, 50084, 60286, 62158, 6823, 8823, 17876, 28137, 30063, 40144, 12777, 27771, 29736, 23764, 9543, 3369, 5585, 65127, 50739, 27763, 29731, 23746, 9591, 3378, 27763, 29756, 23763, 9578, 3364, 5511, 43801, 45900, 39870, 57863, 51784, 53929, 14594, 326, 27062, 28679, 22535, 41140, 36617, 38730, 65459, 50699, 27754, 29758, 23769, 9598, 3361, 5595, 65138, 50732, 44751, 46975, 40754, 26571, 18534, 20520, 54491, 52378, 58472, 40388, 46468, 44393, 18137, 10902, 13010, 6695, 25486, 19401, 21282, 47259, 32986, 59431, 61902, 55754, 8483, 3724, 5839, 32292, 18332, 56090, 49994, 60323, 37391, 47699, 41648, 18699, 28992, 6582, 35217, 37313, 47400, 49284, 59608, 61499, 7040, 9163, 19261, 21205, 1978, 8183, 14100, 20132, 26361, 32261, 38292, 44518, 50438, 56484, 62705, 3090, 9131, 15330, 39482, 33331, 43723, 54136, 64302, 58260, 2146, 12330, 22729, 16757, 26982, 37332, 48745, 42538, 52949, 63338, 7942, 27701, 29759, 23759, 9579, 3382, 5585, 65139, 50799, 44744, 46965, 40744, 63777, 57643, 51675, 45183, 38946, 32965, 27495, 21371, 15302, 8810, 2619, 62162, 23034, 16870, 26893, 4276, 26721, 28720, 22737, 8575, 2338, 4563, 64112, 27701, 29736, 23767, 9580, 3363, 5531, 65138, 50735, 44745, 46973, 40746, 26503, 9362, 15512, 5235, 28118, 17803, 23868, 27701, 29759, 23759, 9579, 3382, 5585, 65139, 50799, 44744, 46965, 40744, 26503, 18492, 20513, 14550, 356, 59733, 27701, 29759, 23759, 9579, 3382, 5585, 65139, 50799, 44761, 46968, 40809, 26576, 18544, 20525, 14528, 319, 27701, 29759, 23759, 9579, 3382, 5585, 65139, 50799, 44767, 46959, 40756, 26503, 18533, 20513, 14467, 382, 59679, 61897, 55922, 41557, 35536, 37755, 31505, 17364, 9253, 13499, 11441, 1089, 32229, 21944, 19807, 42749, 40673, 63068, 61424, 51105, 16200, 4275, 23853, 17697, 28125, 5234, 15477, 9422, 53103, 63286, 40861, 1506, 7647, 13624, 19586, 25788, 31804, 27701, 29756, 23748, 9591, 3361, 5531, 27701, 29729, 23769, 9581, 3372, 5568, 65133, 39980, 33905, 44188, 54565, 64816, 58756, 3619, 13938, 24209, 18286, 28494, 38812, 47164, 41085, 51347, 61736};
        a = 6238846267607184460L;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(int r5, int r6, byte r7, java.lang.Object[] r8) {
        /*
            byte[] r0 = com.facetec.sdk.fr.$$a
            int r6 = r6 * 4
            int r7 = 101 - r7
            int r5 = r5 + 4
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L15
            r4 = r7
            r3 = r2
            r7 = r6
            goto L29
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r5 = r5 + 1
            if (r3 != r6) goto L25
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L25:
            int r3 = r3 + 1
            r4 = r0[r5]
        L29:
            int r4 = -r4
            int r7 = r7 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fr.f(int, int, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{Ascii.NAK, -36, 87, Ascii.SO};
        $$b = 43;
    }

    static void init$1() {
        $$c = new byte[]{98, -14, -54, 38};
        $$d = 248;
    }

    public abstract void a(gt gtVar) throws IOException;

    private static void g(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        Object obj = null;
        if (str != null) {
            int i3 = $11 + 15;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str.toCharArray();
                obj.hashCode();
                throw null;
            }
            charArray = str.toCharArray();
            $10 = ($11 + 51) % 128;
        } else {
            charArray = str;
        }
        hu huVar = new hu();
        char[] cArrB = hu.b(e ^ 4732878740741522786L, charArray, i2);
        int i4 = 4;
        huVar.b = 4;
        while (huVar.b < cArrB.length) {
            $10 = ($11 + 123) % 128;
            huVar.e = huVar.b - i4;
            int i5 = huVar.b;
            try {
                Object[] objArr2 = {Long.valueOf(cArrB[huVar.b] ^ cArrB[huVar.b % i4]), Long.valueOf(huVar.e), Long.valueOf(e)};
                Object objD = al.d(-474326228);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    objD = al.c((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 6935), 2389 - TextUtils.getTrimmedLength(""), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 23, 1146429908, false, $$e(b2, b3, (byte) (b3 + 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrB[i5] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {huVar, huVar};
                Object objD2 = al.d(-57140341);
                if (objD2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objD2 = al.c((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 884, 31 - TextUtils.indexOf((CharSequence) "", '0'), 1534550387, false, $$e(b4, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
                i4 = 4;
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

    private static void h(char c2, int i2, int i3, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i3];
        hhVar.e = 0;
        $10 = ($11 + 67) % 128;
        while (hhVar.e < i3) {
            int i4 = $11 + 7;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = hhVar.e;
                try {
                    Object[] objArr2 = {Integer.valueOf(b[i2 / i5])};
                    Object objD = al.d(-719238807);
                    if (objD == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objD = al.c((char) (45149 - ExpandableListView.getPackedPositionChild(0L)), (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 2150, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 24, 1926116241, false, $$e(b2, b3, (byte) (b3 + 5)), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i5), Long.valueOf(a), Integer.valueOf(c2)};
                    Object objD2 = al.d(671690243);
                    if (objD2 == null) {
                        byte b4 = (byte) 0;
                        objD2 = al.c((char) TextUtils.getTrimmedLength(""), 1834 - TextUtils.indexOf("", ""), ExpandableListView.getPackedPositionType(0L) + 24, -1880730373, false, $$e(b4, b4, (byte) $$c.length), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i5] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {hhVar, hhVar};
                    Object objD3 = al.d(898558648);
                    if (objD3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objD3 = al.c((char) TextUtils.indexOf("", ""), 2340 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), TextUtils.indexOf("", "") + 24, -1839099840, false, $$e(b5, b6, (byte) (b6 | 8)), new Class[]{Object.class, Object.class});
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
                Object[] objArr5 = {Integer.valueOf(b[i2 + i6])};
                Object objD4 = al.d(-719238807);
                if (objD4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    objD4 = al.c((char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 45150), 2150 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.indexOf("", "") + 24, 1926116241, false, $$e(b7, b8, (byte) (b8 + 5)), new Class[]{Integer.TYPE});
                }
                Object[] objArr6 = {Long.valueOf(((Long) ((Method) objD4).invoke(null, objArr5)).longValue()), Long.valueOf(i6), Long.valueOf(a), Integer.valueOf(c2)};
                Object objD5 = al.d(671690243);
                if (objD5 == null) {
                    byte b9 = (byte) 0;
                    objD5 = al.c((char) Gravity.getAbsoluteGravity(0, 0), 1835 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), 25 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -1880730373, false, $$e(b9, b9, (byte) $$c.length), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i6] = ((Long) ((Method) objD5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {hhVar, hhVar};
                Object objD6 = al.d(898558648);
                if (objD6 == null) {
                    byte b10 = (byte) 0;
                    byte b11 = b10;
                    objD6 = al.c((char) TextUtils.getOffsetBefore("", 0), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2340, View.MeasureSpec.makeMeasureSpec(0, 0) + 24, -1839099840, false, $$e(b10, b11, (byte) (b11 | 8)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD6).invoke(null, objArr7);
            }
        }
        char[] cArr = new char[i3];
        hhVar.e = 0;
        while (hhVar.e < i3) {
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr8 = {hhVar, hhVar};
            Object objD7 = al.d(898558648);
            if (objD7 == null) {
                byte b12 = (byte) 0;
                byte b13 = b12;
                objD7 = al.c((char) (ViewConfiguration.getEdgeSlop() >> 16), ((byte) KeyEvent.getModifierMetaStateMask()) + 2342, ((Process.getThreadPriority(0) + 20) >> 6) + 24, -1839099840, false, $$e(b12, b13, (byte) (b13 | 8)), new Class[]{Object.class, Object.class});
            }
            ((Method) objD7).invoke(null, objArr8);
        }
        String str = new String(cArr);
        int i7 = $11 + 53;
        $10 = i7 % 128;
        if (i7 % 2 == 0) {
            objArr[0] = str;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Multi-variable search skipped. Vars limit reached: 6582 (expected less than 5000) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x12a8 A[PHI: r25 r26
      0x12a8: PHI (r25v3 java.lang.String[]) = (r25v2 java.lang.String[]), (r25v2 java.lang.String[]), (r25v4 java.lang.String[]) binds: [B:141:0x12a6, B:134:0x118e, B:123:0x106f] A[DONT_GENERATE, DONT_INLINE]
      0x12a8: PHI (r26v4 java.lang.String) = (r26v3 java.lang.String), (r26v3 java.lang.String), (r26v7 java.lang.String) binds: [B:141:0x12a6, B:134:0x118e, B:123:0x106f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x1f1b  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x2058  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x26ee  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x276c  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x2983  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x2abe  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x2ec0  */
    /* JADX WARN: Removed duplicated region for block: B:536:0x1ed2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0778 A[PHI: r26
      0x0778: PHI (r26v12 java.lang.String) = (r26v10 java.lang.String), (r26v10 java.lang.String), (r26v11 java.lang.String), (r26v13 java.lang.String) binds: [B:68:0x0776, B:60:0x065f, B:50:0x0553, B:40:0x041c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0932 A[PHI: r5
      0x0932: PHI (r5v770 java.lang.String) = (r5v768 java.lang.String), (r5v786 java.lang.String) binds: [B:86:0x0930, B:77:0x089e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v213 */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r12v58, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r15v17, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r23v10 */
    /* JADX WARN: Type inference failed for: r23v11 */
    /* JADX WARN: Type inference failed for: r23v12 */
    /* JADX WARN: Type inference failed for: r23v27, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r23v34, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r23v49 */
    /* JADX WARN: Type inference failed for: r23v50 */
    /* JADX WARN: Type inference failed for: r2v1165 */
    /* JADX WARN: Type inference failed for: r2v1166 */
    /* JADX WARN: Type inference failed for: r2v1167 */
    /* JADX WARN: Type inference failed for: r2v1168 */
    /* JADX WARN: Type inference failed for: r2v1169 */
    /* JADX WARN: Type inference failed for: r2v218 */
    /* JADX WARN: Type inference failed for: r2v219 */
    /* JADX WARN: Type inference failed for: r2v220, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v256, types: [java.util.regex.Pattern] */
    /* JADX WARN: Type inference failed for: r2v801 */
    /* JADX WARN: Type inference failed for: r2v802 */
    /* JADX WARN: Type inference failed for: r2v821, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v1036 */
    /* JADX WARN: Type inference failed for: r3v1037 */
    /* JADX WARN: Type inference failed for: r3v316 */
    /* JADX WARN: Type inference failed for: r3v317 */
    /* JADX WARN: Type inference failed for: r3v318, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v356, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v467 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] a$896c745(java.lang.Object r56) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 16290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fr.a$896c745(java.lang.Object):java.lang.Object[]");
    }
}
