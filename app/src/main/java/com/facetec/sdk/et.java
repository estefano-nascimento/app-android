package com.facetec.sdk;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class et extends ew {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static long a;
    private static char b;
    private static long c;
    private static int d;
    private static char[] e;
    private static int f;
    private static int i;

    private static String $$g(int i2, byte b2, int i3) {
        int i4 = 116 - i2;
        byte[] bArr = $$c;
        int i5 = i3 * 3;
        int i6 = (b2 * 2) + 4;
        byte[] bArr2 = new byte[i5 + 1];
        int i7 = -1;
        if (bArr == null) {
            i4 += i5;
            i6++;
        }
        while (true) {
            i7++;
            bArr2[i7] = (byte) i4;
            if (i7 == i5) {
                return new String(bArr2, 0);
            }
            i4 += bArr[i6];
            i6++;
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        f = 0;
        i = 1;
        e = new char[]{27752, 33425, 45564, 41182, 55275, 50716, 62758, 58449, 7003, 2668, 14487, 34027, 27205, 22904, 18443, 16251, 11993, 7666, 3217, 62352, 58095, 53312, 51044, 46623, 42292, 38033, 31740, 27361, 22914, 18617, 15951, 11635, 7185, 830, 62164, 57793, 53422, 51102, 46763, 15358, 27771, 33420, 45474, 41183, 55268, 50697, 59391, 2322, 14886, 11076, 23662, 19869, 32423, 27763, 33425, 45478, 41177, 55290, 62200, 7199, 12091, 15944, 18785, 22674, 27583, 31425, 34247, 38116, 42578, 45355, 49232, 54113, 58014, 3516, 17019, 44188, 40888, 36559, 63974, 59396, 56107, 51717, 13637, 9328, 55162, 14725, 2734, 7122, 27892, 32028, 20001, 27753, 33421, 27753, 33418, 45491, 41156, 55294, 50737, 62773, 58447, 6990, 2678, 14509, 12218, 24261, 19949, 31753, 37671, 33341, 45403, 41084, 54914, 27758, 33420, 45491, 41173, 55279, 50716, 62765, 58451, 6990, 2683, 14532, 27759, 33424, 45477, 41183, 55268, 50698, 62749, 58447, 6996, 2680, 14493, 8071, 61816, 49741, 54071, 41996, 46562, 34549, 38844, 26807, 31121, 19269, 23639, 11564, 15872, 4069, 60535, 648, 12733, 8391, 22524, 17938, 29957, 25677, 39771, 35435, 47240, 44961, 57054, 52709, 27701, 33421, 45483, 41157, 55294, 50699, 62767, 58377, 7000, 2679, 14492, 12281, 27701, 33422, 45472, 41177, 55273, 50753, 62769, 58435, 6998, 2680, 14557, 12197, 24286, 19951, 31766, 37683, 33321, 20893, 48933, 35843, 40301, 59990, 64419, 51335, 55713, 9953, 14292, 1331, 4624, 27701, 33416, 45495, 41176, 55278, 50689, 62768, 58377, 7000, 2679, 14492, 62252, 7572, 11945, 16326, 18685, 27701, 33435, 45478, 41173, 44973, 16718, 29285, 25372, 5242, 1475, 14058, 10139, 55498, 51635, 64345, 60503, 40208, 36401, 49113, 20725, 16875, 29326, 1931, 59699, 55822, 52065, 48218, 44543, 27701, 33421, 45483, 41157, 55294, 50699, 62767, 58377, 6985, 2682, 14557, 12206, 24264, 19943, 31756, 37737, 27701, 33421, 45483, 41157, 55294, 50699, 62767, 58377, 6991, 2669, 14464, 12281, 24285, 19947, 31823, 37672, 33343, 45403, 41078, 55003, 50616, 62657, 60397, 6674, 2389, 11915, 49203, 62229, 57979, 38208, 33973, 46993, 42679, 23036, 18626, 31269, 27910, 7227, 41927, 19836, 32338, 28459, 6171, 2483, 15043, 11185, 54436, 50570, 63279, 57417, 37175, 33289, 46078, 23744, 19931, 18997, 42170, 38795, 34555, 61859, 57393, 27701, 33422, 45472, 41177, 55273, 50753, 45404, 24570, 27860, 32170, 2701, 7027, 10328, 21576, 47856, 35286, 39096, 61400, 65141, 52556, 56436, 9012, 12806, 227, 6082, 26297, 30086, 17511, 43796, 47703, 35116, 38915, 61154, 64980, 52394, 27701, 33434, 45495, 41152, 55205, 50708, 62779, 58433, 6995, 2669, 14489, 27760, 33439, 45476, 41175, 55204, 50690, 62755, 58440, 7005, 2608, 14502, 12222, 24280, 19947, 31747, 37666};
        c = 7321493800330560254L;
        a = 9010024738234916139L;
        d = 603544875;
        b = (char) 48451;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void g(int r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 4
            int r6 = r6 + 4
            byte[] r0 = com.facetec.sdk.et.$$a
            int r5 = r5 * 3
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L12
            r3 = r5
            r7 = r6
            goto L2c
        L12:
            int r7 = 101 - r7
        L14:
            r4 = r7
            r7 = r6
            r6 = r4
            int r2 = r2 + 1
            byte r3 = (byte) r6
            r1[r2] = r3
            if (r2 != r5) goto L27
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            r8[r6] = r5
            return
        L27:
            r3 = r0[r7]
            r4 = r7
            r7 = r6
            r6 = r4
        L2c:
            int r3 = -r3
            int r6 = r6 + 1
            int r7 = r7 + r3
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.et.g(int, short, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{126, 100, 75, -47};
        $$b = ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS;
    }

    static void init$1() {
        $$c = new byte[]{85, 41, -73, -3};
        $$f = 73;
    }

    public et(String str) {
        super(str);
    }

    public et(String str, Throwable th) {
        super(str, th);
    }

    public et(Throwable th) {
        super(th);
    }

    private static void h(char c2, int i2, int i3, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i3];
        hhVar.e = 0;
        while (hhVar.e < i3) {
            $11 = ($10 + 41) % 128;
            int i4 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(e[i2 + i4])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    objD = al.c((char) ((ViewConfiguration.getMaximumFlingVelocity() >> 16) + 45150), 2151 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 24 - View.resolveSize(0, 0), 1926116241, false, $$g((byte) 11, b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(c), Integer.valueOf(c2)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    byte b3 = (byte) 0;
                    objD2 = al.c((char) View.MeasureSpec.getSize(0), 1834 - (KeyEvent.getMaxKeyCode() >> 16), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 23, -1880730373, false, $$g((byte) 10, b3, b3), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    objD3 = al.c((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), Color.alpha(0) + 2341, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 25, -1839099840, false, $$g((byte) 14, b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
                $10 = ($11 + 81) % 128;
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
                byte b5 = (byte) 0;
                objD4 = al.c((char) ((-1) - TextUtils.lastIndexOf("", '0', 0)), 2341 - Color.green(0), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 24, -1839099840, false, $$g((byte) 14, b5, b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    private static void j(String str, char c2, String str2, String str3, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char[] charArray3;
        char c3;
        if (str3 != null) {
            $11 = ($10 + 69) % 128;
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != null) {
            $11 = ($10 + 81) % 128;
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        if (str != null) {
            charArray3 = str.toCharArray();
            $10 = ($11 + 33) % 128;
        } else {
            charArray3 = str;
        }
        char[] cArr3 = charArray3;
        hs hsVar = new hs();
        int length = cArr.length;
        char[] cArr4 = new char[length];
        int length2 = cArr3.length;
        char[] cArr5 = new char[length2];
        int i3 = 0;
        System.arraycopy(cArr, 0, cArr4, 0, length);
        System.arraycopy(cArr3, 0, cArr5, 0, length2);
        cArr4[0] = (char) (cArr4[0] ^ c2);
        cArr5[2] = (char) (cArr5[2] + ((char) i2));
        int length3 = cArr2.length;
        char[] cArr6 = new char[length3];
        hsVar.d = 0;
        while (hsVar.d < length3) {
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i3] = hsVar;
                Object objD = al.d(-1265265027);
                if (objD == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', i3));
                    int size = View.MeasureSpec.getSize(i3);
                    int threadPriority = Process.getThreadPriority(i3);
                    byte b2 = (byte) 5;
                    byte b3 = (byte) (b2 - 5);
                    String str$$g = $$g(b2, b3, b3);
                    Class[] clsArr = new Class[1];
                    clsArr[i3] = Object.class;
                    objD = al.c(cLastIndexOf, size + 988, 24 - ((threadPriority + 20) >> 6), 326823045, false, str$$g, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i3] = hsVar;
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    char size2 = (char) View.MeasureSpec.getSize(i3);
                    int iGreen = Color.green(i3);
                    int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration();
                    byte b4 = (byte) i3;
                    String str$$g2 = $$g((byte) ($$f & 62), b4, b4);
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i3] = Object.class;
                    objD2 = al.c(size2, iGreen + 1505, (scrollBarFadeDuration >> 16) + 24, -750364609, false, str$$g2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                char c4 = cArr4[hsVar.d % 4];
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr5[iIntValue]);
                objArr4[1] = Integer.valueOf(c4 * 32718);
                objArr4[i3] = hsVar;
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    byte b5 = (byte) 2;
                    byte b6 = (byte) (b5 - 2);
                    objD3 = al.c((char) ((ViewConfiguration.getTapTimeout() >> 16) + 26699), 640 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 23 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 510477072, false, $$g(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr4[iIntValue2] * 32718), Integer.valueOf(cArr5[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    char keyRepeatDelay = (char) (409 - (ViewConfiguration.getKeyRepeatDelay() >> 16));
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0');
                    int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    String str$$g3 = $$g(b7, b8, b8);
                    c3 = 2;
                    objD4 = al.c(keyRepeatDelay, iLastIndexOf + 2199, 24 - packedPositionGroup, -340948215, false, str$$g3, new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    c3 = 2;
                }
                cArr5[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr4[iIntValue2] = hsVar.b;
                cArr6[hsVar.d] = (char) (((((long) (cArr4[iIntValue2] ^ cArr2[hsVar.d])) ^ (a ^ 9010024738234916139L)) ^ ((long) ((int) (((long) d) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) b) ^ 9010024738234916139L))));
                hsVar.d++;
                $10 = ($11 + 29) % 128;
                i3 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr6);
    }

    /* JADX WARN: Code restructure failed: missing block: B:414:0x3054, code lost:
    
        r5 = r1[r15];
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x3057, code lost:
    
        throw null;
     */
    /* JADX WARN: Removed duplicated region for block: B:162:0x1719  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x186e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x188b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x190d  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x2372 A[Catch: all -> 0x2535, TryCatch #12 {all -> 0x2535, blocks: (B:256:0x2365, B:258:0x2372, B:259:0x23ae), top: B:581:0x2365, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:261:0x23b7 A[Catch: Exception -> 0x2549, TRY_ENTER, TryCatch #3 {Exception -> 0x2549, blocks: (B:240:0x2223, B:248:0x22a3, B:250:0x2310, B:255:0x232b, B:261:0x23b7, B:264:0x247b, B:273:0x250d, B:276:0x2520, B:278:0x2524, B:279:0x2527, B:285:0x252d, B:287:0x2533, B:288:0x2534, B:290:0x2536, B:292:0x253d, B:293:0x253e, B:295:0x2540, B:297:0x2547, B:298:0x2548, B:266:0x24ab, B:268:0x24b8, B:269:0x24f6, B:256:0x2365, B:258:0x2372, B:259:0x23ae, B:242:0x224c, B:244:0x2259, B:245:0x2297), top: B:572:0x2223, inners: #5, #12, #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:299:0x2549  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x2f51  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x2fcf  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x04fd A[PHI: r29
      0x04fd: PHI (r29v27 java.lang.String) = (r29v22 java.lang.String), (r29v22 java.lang.String), (r29v28 java.lang.String) binds: [B:61:0x0738, B:53:0x0614, B:41:0x04fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:478:0x3843  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x3854  */
    /* JADX WARN: Removed duplicated region for block: B:566:0x2f2a A[EXC_TOP_SPLITTER, PHI: r4
      0x2f2a: PHI (r4v91 java.io.BufferedInputStream) = (r4v90 java.io.BufferedInputStream), (r4v93 java.io.BufferedInputStream) binds: [B:387:0x2f28, B:366:0x2eee] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:570:0x3068 A[EXC_TOP_SPLITTER, PHI: r4
      0x3068: PHI (r4v104 java.io.BufferedInputStream) = (r4v103 java.io.BufferedInputStream), (r4v454 java.io.BufferedInputStream) binds: [B:424:0x3066, B:401:0x301a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x094a A[PHI: r6
      0x094a: PHI (r6v668 java.lang.String) = (r6v623 java.lang.String), (r6v626 java.lang.String), (r6v675 java.lang.String) binds: [B:80:0x0948, B:70:0x0851, B:43:0x04fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0a7e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] e$896c745(java.lang.Object r64) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 17325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.et.e$896c745(java.lang.Object):java.lang.Object[]");
    }
}
