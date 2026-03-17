package com.facetec.sdk;

import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes4.dex */
public final class ev extends ew {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static char b;
    private static char c;
    private static char d;
    private static int e;
    private static int i;
    private static int j;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(short r6, int r7, short r8) {
        /*
            int r8 = r8 + 4
            byte[] r0 = com.facetec.sdk.ev.$$c
            int r7 = r7 * 4
            int r6 = r6 + 112
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L2b
        L12:
            r3 = r2
        L13:
            r5 = r8
            r8 = r6
            r6 = r5
            byte r4 = (byte) r8
            int r6 = r6 + 1
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r3
            r3 = r5
        L2b:
            int r6 = r6 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ev.$$g(short, int, short):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        j = 0;
        i = 1;
        a = (char) 14566;
        b = (char) 3067;
        d = (char) 45034;
        c = (char) 8252;
        e = 780577517;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(byte r5, int r6, int r7, java.lang.Object[] r8) {
        /*
            int r6 = r6 * 2
            int r6 = 4 - r6
            byte[] r0 = com.facetec.sdk.ev.$$a
            int r7 = r7 * 3
            int r5 = 101 - r5
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L16
            r4 = r7
            r3 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L24
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L24:
            r4 = r0[r6]
            int r3 = r3 + 1
        L28:
            int r5 = r5 + r4
            int r6 = r6 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ev.f(byte, int, int, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{115, -94, Ascii.DC4, -88};
        $$b = 174;
    }

    static void init$1() {
        $$c = new byte[]{57, -76, -24, 116};
        $$f = 235;
    }

    public ev(String str) {
        super(str);
    }

    public ev(String str, Throwable th) {
        super(str, th);
    }

    public ev(Throwable th) {
        super(th);
    }

    private static void g(String str, int i2, Object[] objArr) throws Throwable {
        int i3 = $11 + 5;
        $10 = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        char[] charArray = str != null ? str.toCharArray() : str;
        ho hoVar = new ho();
        char[] cArr = new char[charArray.length];
        int i4 = 0;
        hoVar.b = 0;
        char[] cArr2 = new char[2];
        while (hoVar.b < charArray.length) {
            cArr2[i4] = charArray[hoVar.b];
            cArr2[1] = charArray[hoVar.b + 1];
            $11 = ($10 + 59) % 128;
            int i5 = 58224;
            int i6 = i4;
            while (i6 < 16) {
                $11 = ($10 + 107) % 128;
                char c2 = cArr2[1];
                char c3 = cArr2[i4];
                char c4 = (char) (((long) d) ^ 2174069992062419062L);
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(c);
                    objArr2[2] = Integer.valueOf(c3 >>> 5);
                    objArr2[1] = Integer.valueOf(((c3 << 4) + c4) ^ (c3 + i5));
                    objArr2[i4] = Integer.valueOf(c2);
                    Object objD = al.d(1497828241);
                    if (objD == null) {
                        char bitsPerPixel = (char) (ImageFormat.getBitsPerPixel(i4) + 1);
                        int offsetBefore = TextUtils.getOffsetBefore("", i4);
                        int tapTimeout = ViewConfiguration.getTapTimeout();
                        Class[] clsArr = new Class[4];
                        clsArr[i4] = Integer.TYPE;
                        clsArr[1] = Integer.TYPE;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objD = al.c(bitsPerPixel, offsetBefore + Primes.SMALL_FACTOR_LIMIT, 23 - (tapTimeout >> 16), -22515351, false, "s", clsArr);
                    }
                    char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    cArr2[1] = cCharValue;
                    char[] cArr3 = cArr2;
                    Object[] objArr3 = {Integer.valueOf(cArr2[i4]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) a) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(b)};
                    int i7 = cCharValue + i5;
                    Object objD2 = al.d(1497828241);
                    if (objD2 == null) {
                        objD2 = al.c((char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), TextUtils.getOffsetAfter("", 0) + Primes.SMALL_FACTOR_LIMIT, View.resolveSize(0, 0) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i6++;
                    cArr2 = cArr3;
                    i4 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            char[] cArr4 = cArr2;
            cArr[hoVar.b] = cArr4[0];
            cArr[hoVar.b + 1] = cArr4[1];
            Object[] objArr4 = {hoVar, hoVar};
            Object objD3 = al.d(-2113314280);
            if (objD3 == null) {
                byte b2 = (byte) 0;
                byte b3 = b2;
                objD3 = al.c((char) (31541 - View.getDefaultSize(0, 0)), 1913 - (ViewConfiguration.getJumpTapTimeout() >> 16), ExpandableListView.getPackedPositionChild(0L) + 24, 635836640, false, $$g(b2, b3, (byte) (b3 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objD3).invoke(null, objArr4);
            cArr2 = cArr4;
            i4 = 0;
        }
        objArr[0] = new String(cArr, 0, i2);
    }

    private static void h(boolean z, int i2, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            int i5 = $10 + 111;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                charArray = str.toCharArray();
                int i6 = 40 / 0;
            } else {
                charArray = str.toCharArray();
            }
            $11 = ($10 + 105) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        hp hpVar = new hp();
        char[] cArr2 = new char[i2];
        hpVar.d = 0;
        while (hpVar.d < i2) {
            hpVar.b = cArr[hpVar.d];
            cArr2[hpVar.d] = (char) (i3 + hpVar.b);
            int i7 = hpVar.d;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr2[i7]), Integer.valueOf(e)};
                Object objD = al.d(-1738479149);
                if (objD == null) {
                    char cIndexOf = (char) (TextUtils.indexOf("", "", 0, 0) + 19485);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    int maximumDrawingCacheSize = ViewConfiguration.getMaximumDrawingCacheSize();
                    byte b2 = (byte) ($$f & 5);
                    byte b3 = (byte) (b2 - 1);
                    objD = al.c(cIndexOf, (jUptimeMillis > 0L ? 1 : (jUptimeMillis == 0L ? 0 : -1)) + 729, 24 - (maximumDrawingCacheSize >> 24), 1066373931, false, $$g(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr2[i7] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {hpVar, hpVar};
                Object objD2 = al.d(1965925374);
                if (objD2 == null) {
                    objD2 = al.c((char) (((Process.getThreadPriority(0) + 20) >> 6) + 24338), 1622 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 24 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), -758982394, false, "v", new Class[]{Object.class, Object.class});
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
        if (i4 > 0) {
            hpVar.a = i4;
            char[] cArr3 = new char[i2];
            System.arraycopy(cArr2, 0, cArr3, 0, i2);
            System.arraycopy(cArr3, 0, cArr2, i2 - hpVar.a, hpVar.a);
            System.arraycopy(cArr3, hpVar.a, cArr2, 0, i2 - hpVar.a);
        }
        if (z) {
            char[] cArr4 = new char[i2];
            hpVar.d = 0;
            while (hpVar.d < i2) {
                cArr4[hpVar.d] = cArr2[(i2 - hpVar.d) - 1];
                Object[] objArr4 = {hpVar, hpVar};
                Object objD3 = al.d(1965925374);
                if (objD3 == null) {
                    objD3 = al.c((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 24339), 1621 - View.MeasureSpec.makeMeasureSpec(0, 0), 24 - ExpandableListView.getPackedPositionType(0L), -758982394, false, "v", new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
                $11 = ($10 + 111) % 128;
            }
            cArr2 = cArr4;
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:436:0x2ef8  */
    /* JADX WARN: Removed duplicated region for block: B:438:0x2f69  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x2fda  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x3048  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x307e A[Catch: all -> 0x437d, TryCatch #18 {all -> 0x437d, blocks: (B:5:0x001e, B:7:0x0024, B:8:0x0061, B:22:0x02ed, B:24:0x02fb, B:25:0x0336, B:39:0x0443, B:41:0x0450, B:42:0x048d, B:44:0x04a9, B:46:0x04b6, B:47:0x04f3, B:76:0x0718, B:79:0x072d, B:80:0x0769, B:100:0x09c4, B:102:0x09db, B:103:0x0a1a, B:130:0x0cfb, B:132:0x0d08, B:133:0x0d3b, B:153:0x141e, B:155:0x142b, B:156:0x1468, B:165:0x14e7, B:167:0x14f4, B:168:0x152e, B:170:0x154c, B:172:0x1559, B:173:0x1593, B:199:0x178a, B:201:0x17a1, B:203:0x17ea, B:210:0x1904, B:212:0x1911, B:214:0x1952, B:229:0x1abb, B:231:0x1ac8, B:232:0x1afd, B:234:0x1be8, B:236:0x1bf5, B:238:0x1c39, B:259:0x1e50, B:261:0x1e5d, B:262:0x1e9f, B:264:0x1f5b, B:266:0x1f68, B:267:0x1fa6, B:285:0x2284, B:287:0x2292, B:289:0x22db, B:354:0x26f4, B:356:0x2701, B:357:0x2740, B:369:0x2adb, B:371:0x2ae8, B:372:0x2b28, B:382:0x2c8b, B:384:0x2cae, B:385:0x2cff, B:469:0x3078, B:471:0x307e, B:472:0x30b9, B:520:0x388f, B:522:0x38a0, B:523:0x38da, B:529:0x39f7, B:531:0x39fd, B:532:0x3a37, B:538:0x3b8f, B:540:0x3baf, B:541:0x3c00, B:551:0x3d74, B:553:0x3d81, B:554:0x3dc0, B:560:0x3f3f, B:562:0x3f45, B:563:0x3f81, B:569:0x40c9, B:571:0x40cf, B:572:0x410f, B:578:0x423f, B:580:0x4267, B:581:0x42bf, B:478:0x321c, B:480:0x3222, B:481:0x325b, B:489:0x33a9, B:491:0x33af, B:492:0x33e4, B:497:0x3537, B:499:0x353d, B:501:0x357f, B:508:0x36a9, B:510:0x36af, B:511:0x36e3, B:189:0x1677, B:191:0x168f, B:192:0x16d5, B:178:0x15bd, B:180:0x15ca, B:181:0x1602, B:183:0x1623, B:185:0x1630, B:186:0x166c, B:138:0x0df1, B:140:0x0dfe, B:141:0x0e37, B:119:0x0bdc, B:121:0x0bf3, B:123:0x0c36, B:108:0x0ace, B:110:0x0ae5, B:111:0x0b1f, B:86:0x0838, B:89:0x0851, B:90:0x0891, B:63:0x05db, B:65:0x05f3, B:66:0x0635, B:52:0x051f, B:54:0x052c, B:55:0x0568, B:57:0x058a, B:59:0x0597, B:60:0x05d1, B:13:0x0123, B:15:0x0129, B:16:0x0161), top: B:622:0x0019 }] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x3154  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x3218  */
    /* JADX WARN: Removed duplicated region for block: B:518:0x388d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:519:0x388e  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x2ee2 A[EXC_TOP_SPLITTER, PHI: r9
      0x2ee2: PHI (r9v56 java.io.BufferedInputStream) = (r9v55 java.io.BufferedInputStream), (r9v57 java.io.BufferedInputStream) binds: [B:431:0x2ee0, B:409:0x2eab] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:655:0x2ec6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:660:0x2ee5 A[SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:396:0x2e43
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.processHandlersOutBlocks(ExcHandlersRegionMaker.java:113)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] b$34ff007e(int r62, java.lang.Object r63) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 17287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ev.b$34ff007e(int, java.lang.Object):java.lang.Object[]");
    }
}
