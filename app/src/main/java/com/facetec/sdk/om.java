package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import com.qualtrics.digital.RequestInterceptor;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes4.dex */
final class om {
    static final of[] c = {new of(of.h, ""), new of(of.e, "GET"), new of(of.e, "POST"), new of(of.a, "/"), new of(of.a, "/index.html"), new of(of.b, "http"), new of(of.b, "https"), new of(of.d, "200"), new of(of.d, "204"), new of(of.d, "206"), new of(of.d, "304"), new of(of.d, "400"), new of(of.d, "404"), new of(of.d, "500"), new of("accept-charset", ""), new of("accept-encoding", "gzip, deflate"), new of("accept-language", ""), new of("accept-ranges", ""), new of("accept", ""), new of("access-control-allow-origin", ""), new of("age", ""), new of("allow", ""), new of("authorization", ""), new of("cache-control", ""), new of("content-disposition", ""), new of("content-encoding", ""), new of("content-language", ""), new of(RequestInterceptor.CONTENT_LENGTH, ""), new of("content-location", ""), new of("content-range", ""), new of(RequestInterceptor.CONTENT_TYPE, ""), new of("cookie", ""), new of("date", ""), new of("etag", ""), new of("expect", ""), new of("expires", ""), new of(Constants.MessagePayloadKeys.FROM, ""), new of(URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_HOST, ""), new of("if-match", ""), new of("if-modified-since", ""), new of("if-none-match", ""), new of("if-range", ""), new of("if-unmodified-since", ""), new of("last-modified", ""), new of(DynamicLink.Builder.KEY_LINK, ""), new of(FirebaseAnalytics.Param.LOCATION, ""), new of("max-forwards", ""), new of("proxy-authenticate", ""), new of("proxy-authorization", ""), new of("range", ""), new of("referer", ""), new of("refresh", ""), new of("retry-after", ""), new of("server", ""), new of("set-cookie", ""), new of("strict-transport-security", ""), new of("transfer-encoding", ""), new of("user-agent", ""), new of("vary", ""), new of("via", ""), new of("www-authenticate", "")};
    static final Map<pq, Integer> e;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        int i = 0;
        while (true) {
            of[] ofVarArr = c;
            if (i < ofVarArr.length) {
                if (!linkedHashMap.containsKey(ofVarArr[i].j)) {
                    linkedHashMap.put(ofVarArr[i].j, Integer.valueOf(i));
                }
                i++;
            } else {
                e = Collections.unmodifiableMap(linkedHashMap);
                return;
            }
        }
    }

    static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static long g;
        private static char[] i;
        private of[] a;
        private final int b;
        private final List<of> c;
        private int d;
        private final pr e;
        private int f;
        private int h;
        private int j;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(short r5, byte r6, int r7) {
            /*
                int r7 = r7 * 2
                int r7 = 4 - r7
                byte[] r0 = com.facetec.sdk.om.b.$$a
                int r6 = r6 * 3
                int r1 = r6 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L13
                r5 = r6
                r4 = r7
                r3 = r2
                goto L25
            L13:
                int r5 = 106 - r5
                r3 = r2
            L16:
                byte r4 = (byte) r5
                r1[r3] = r4
                if (r3 != r6) goto L21
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L21:
                int r3 = r3 + 1
                r4 = r0[r7]
            L25:
                int r7 = r7 + 1
                int r5 = r5 + r4
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.om.b.$$c(short, byte, int):java.lang.String");
        }

        static {
            init$0();
            i = new char[]{51119, 28944, 43739, 58296, 7483, 22061, 36764, 14663, 29186, 43967, 58526, 7680, 22470, 32917, 14968, 29476, 27771, 56028, 256, 18535, 46771, 65021, 9293, 37510, 55747};
            g = -2870681790999242066L;
        }

        private int b(int i2) {
            return this.f + 1 + i2;
        }

        static void init$0() {
            $$a = new byte[]{8, -63, 81, 89};
            $$b = 204;
        }

        private static void k(char c, int i2, int i3, Object[] objArr) throws Throwable {
            hh hhVar = new hh();
            long[] jArr = new long[i3];
            hhVar.e = 0;
            while (hhVar.e < i3) {
                int i4 = hhVar.e;
                try {
                    Object[] objArr2 = {Integer.valueOf(i[i2 + i4])};
                    Object objD = al.d(-719238807);
                    if (objD == null) {
                        byte b = (byte) 1;
                        byte b2 = (byte) (b - 1);
                        objD = al.c((char) (TextUtils.indexOf("", "", 0, 0) + 45150), 2149 - TextUtils.indexOf((CharSequence) "", '0'), 24 - TextUtils.getOffsetAfter("", 0), 1926116241, false, $$c(b, b2, b2), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(g), Integer.valueOf(c)};
                    Object objD2 = al.d(671690243);
                    if (objD2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objD2 = al.c((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1835, 24 - KeyEvent.keyCodeFromString(""), -1880730373, false, $$c(b3, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {hhVar, hhVar};
                    Object objD3 = al.d(898558648);
                    if (objD3 == null) {
                        char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                        double dConvertQuartSecToDecDegrees = CdmaCellLocation.convertQuartSecToDecDegrees(0);
                        int fadingEdgeLength = ViewConfiguration.getFadingEdgeLength();
                        byte length = (byte) $$a.length;
                        byte b5 = (byte) (length - 4);
                        objD3 = al.c(cResolveOpacity, (dConvertQuartSecToDecDegrees > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (dConvertQuartSecToDecDegrees == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 2341, (fadingEdgeLength >> 16) + 24, -1839099840, false, $$c(length, b5, b5), new Class[]{Object.class, Object.class});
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
                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                    int iIndexOf = TextUtils.indexOf("", "", 0, 0);
                    int maximumDrawingCacheSize = ViewConfiguration.getMaximumDrawingCacheSize();
                    byte length2 = (byte) $$a.length;
                    byte b6 = (byte) (length2 - 4);
                    objD4 = al.c(deadChar, 2341 - iIndexOf, (maximumDrawingCacheSize >> 24) + 24, -1839099840, false, $$c(length2, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
            }
            objArr[0] = new String(cArr);
        }

        b(pz pzVar) {
            this(4096, 4096, pzVar);
        }

        private b(int i2, int i3, pz pzVar) {
            this.c = new ArrayList();
            this.a = new of[8];
            this.f = 7;
            this.h = 0;
            this.j = 0;
            this.b = 4096;
            this.d = 4096;
            this.e = pt.d(pzVar);
        }

        private void e() {
            Arrays.fill(this.a, (Object) null);
            this.f = this.a.length - 1;
            this.h = 0;
            this.j = 0;
        }

        private int d(int i2) throws Throwable {
            int i3;
            if (i2 <= 0) {
                return 0;
            }
            int length = this.a.length - 1;
            int i4 = 0;
            while (true) {
                i3 = this.f;
                if (length < i3 || i2 <= 0) {
                    break;
                }
                i2 -= this.a[length].g;
                this.j -= this.a[length].g;
                this.h--;
                i4++;
                length--;
            }
            of[] ofVarArr = this.a;
            try {
                Object[] objArr = {ofVarArr, Integer.valueOf(i), ofVarArr, Integer.valueOf(i + i4), Integer.valueOf(this.h)};
                int i5 = i3 + 1;
                Object[] objArr2 = new Object[1];
                k((char) (43999 - (KeyEvent.getMaxKeyCode() >> 16)), Color.green(0), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 15, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                k((char) KeyEvent.normalizeMetaState(0), 15 - Process.getGidForName(""), AndroidCharacter.getMirror('0') - '\'', objArr3);
                cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                this.f += i4;
                return i4;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }

        final void b() throws Throwable {
            while (!this.e.b()) {
                byte bJ = this.e.j();
                int i2 = bJ & 255;
                if (i2 == 128) {
                    throw new IOException("index == 0");
                }
                if ((bJ & 128) == 128) {
                    int iC = c(i2, 127);
                    int i3 = iC - 1;
                    if (c(i3)) {
                        this.c.add(om.c[i3]);
                    } else {
                        int iB = b(i3 - om.c.length);
                        if (iB >= 0) {
                            of[] ofVarArr = this.a;
                            if (iB < ofVarArr.length) {
                                this.c.add(ofVarArr[iB]);
                            }
                        }
                        StringBuilder sb = new StringBuilder("Header index too large ");
                        sb.append(iC);
                        throw new IOException(sb.toString());
                    }
                } else if (i2 == 64) {
                    e(new of(om.b(a()), a()));
                } else if ((bJ & SignedBytes.MAX_POWER_OF_TWO) == 64) {
                    e(new of(e(c(i2, 63) - 1), a()));
                } else if ((bJ & 32) == 32) {
                    int iC2 = c(i2, 31);
                    this.d = iC2;
                    if (iC2 < 0 || iC2 > this.b) {
                        StringBuilder sb2 = new StringBuilder("Invalid dynamic table size update ");
                        sb2.append(this.d);
                        throw new IOException(sb2.toString());
                    }
                    int i4 = this.j;
                    if (iC2 < i4) {
                        if (iC2 == 0) {
                            e();
                        } else {
                            d(i4 - iC2);
                        }
                    }
                } else if (i2 == 16 || i2 == 0) {
                    this.c.add(new of(om.b(a()), a()));
                } else {
                    this.c.add(new of(e(c(i2, 15) - 1), a()));
                }
            }
        }

        public final List<of> d() {
            ArrayList arrayList = new ArrayList(this.c);
            this.c.clear();
            return arrayList;
        }

        private pq e(int i2) throws IOException {
            if (c(i2)) {
                return om.c[i2].j;
            }
            int iB = b(i2 - om.c.length);
            if (iB >= 0) {
                of[] ofVarArr = this.a;
                if (iB < ofVarArr.length) {
                    return ofVarArr[iB].j;
                }
            }
            StringBuilder sb = new StringBuilder("Header index too large ");
            sb.append(i2 + 1);
            throw new IOException(sb.toString());
        }

        private static boolean c(int i2) {
            return i2 >= 0 && i2 <= om.c.length - 1;
        }

        private void e(of ofVar) throws Throwable {
            this.c.add(ofVar);
            int i2 = ofVar.g;
            int i3 = this.d;
            if (i2 > i3) {
                e();
                return;
            }
            d((this.j + i2) - i3);
            int i4 = this.h;
            of[] ofVarArr = this.a;
            if (i4 + 1 > ofVarArr.length) {
                of[] ofVarArr2 = new of[ofVarArr.length << 1];
                try {
                    Object[] objArr = {ofVarArr, 0, ofVarArr2, Integer.valueOf(ofVarArr.length), Integer.valueOf(ofVarArr.length)};
                    Object[] objArr2 = new Object[1];
                    k((char) (KeyEvent.keyCodeFromString("") + 43999), 1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 17, objArr2);
                    Class<?> cls = Class.forName((String) objArr2[0]);
                    Object[] objArr3 = new Object[1];
                    k((char) TextUtils.indexOf("", "", 0, 0), 17 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), 9 - (ViewConfiguration.getTouchSlop() >> 8), objArr3);
                    cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                    this.f = this.a.length - 1;
                    this.a = ofVarArr2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i5 = this.f;
            this.f = i5 - 1;
            this.a[i5] = ofVar;
            this.h++;
            this.j += i2;
        }

        private int c() throws IOException {
            return this.e.j() & 255;
        }

        private int c(int i2, int i3) throws IOException {
            int i4 = i2 & i3;
            if (i4 < i3) {
                return i4;
            }
            int i5 = 0;
            while (true) {
                int iC = c();
                if ((iC & 128) == 0) {
                    return i3 + (iC << i5);
                }
                i3 += (iC & 127) << i5;
                i5 += 7;
            }
        }

        private pq a() throws IOException {
            int iC = c();
            boolean z = (iC & 128) == 128;
            int iC2 = c(iC, 127);
            if (z) {
                return pq.d(ot.e().b(this.e.i(iC2)));
            }
            return this.e.a(iC2);
        }
    }

    static final class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static char k;
        private static char l;
        private static char m;
        private static char n;
        final pk a;
        boolean b;
        int c;
        int d;
        int e;
        of[] f;
        int g;
        private final boolean h;
        private int i;
        int j;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(int r7, int r8, int r9) {
            /*
                int r9 = r9 * 3
                int r9 = r9 + 4
                int r7 = r7 * 3
                int r7 = r7 + 1
                byte[] r0 = com.facetec.sdk.om.a.$$a
                int r8 = r8 * 3
                int r8 = 112 - r8
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L16
                r3 = r9
                r4 = r2
                goto L2c
            L16:
                r3 = r2
                r6 = r9
                r9 = r8
                r8 = r6
            L1a:
                int r4 = r3 + 1
                byte r5 = (byte) r9
                r1[r3] = r5
                if (r4 != r7) goto L27
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L27:
                r3 = r0[r8]
                r6 = r3
                r3 = r8
                r8 = r6
            L2c:
                int r8 = -r8
                int r9 = r9 + r8
                int r8 = r3 + 1
                r3 = r4
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.om.a.$$c(int, int, int):java.lang.String");
        }

        static {
            init$0();
            l = (char) 28768;
            n = (char) 14500;
            k = (char) 5155;
            m = (char) 64339;
        }

        static void init$0() {
            $$a = new byte[]{107, -16, -45, 38};
            $$b = 87;
        }

        private static void o(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray = str != null ? str.toCharArray() : str;
            ho hoVar = new ho();
            char[] cArr = new char[charArray.length];
            hoVar.b = 0;
            char[] cArr2 = new char[2];
            while (hoVar.b < charArray.length) {
                cArr2[0] = charArray[hoVar.b];
                cArr2[1] = charArray[hoVar.b + 1];
                int i2 = 58224;
                for (int i3 = 0; i3 < 16; i3++) {
                    char c = cArr2[1];
                    char c2 = cArr2[0];
                    try {
                        Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf(((c2 << 4) + ((char) (((long) k) ^ 2174069992062419062L))) ^ i), Integer.valueOf(c2 >>> 5), Integer.valueOf(m)};
                        int i4 = c2 + i2;
                        Object objD = al.d(1497828241);
                        if (objD == null) {
                            objD = al.c((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), 211 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getTapTimeout() >> 16) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                        }
                        char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                        cArr2[1] = cCharValue;
                        Object[] objArr3 = {Integer.valueOf(cArr2[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) l) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(n)};
                        int i5 = cCharValue + i2;
                        Object objD2 = al.d(1497828241);
                        if (objD2 == null) {
                            objD2 = al.c((char) Color.blue(0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + Primes.SMALL_FACTOR_LIMIT, TextUtils.indexOf("", "") + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                        }
                        cArr2[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                        i2 -= 40503;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                cArr[hoVar.b] = cArr2[0];
                cArr[hoVar.b + 1] = cArr2[1];
                Object[] objArr4 = {hoVar, hoVar};
                Object objD3 = al.d(-2113314280);
                if (objD3 == null) {
                    byte b = (byte) 0;
                    byte b2 = b;
                    objD3 = al.c((char) (31541 - View.getDefaultSize(0, 0)), 1912 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (ViewConfiguration.getPressedStateDuration() >> 16) + 23, 635836640, false, $$c(b, b2, b2), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr, 0, i);
        }

        a(pk pkVar) {
            this(pkVar, (byte) 0);
        }

        private a(pk pkVar, byte b) {
            this.d = Integer.MAX_VALUE;
            this.f = new of[8];
            this.g = 7;
            this.i = 0;
            this.j = 0;
            this.e = 4096;
            this.c = 4096;
            this.h = true;
            this.a = pkVar;
        }

        final void d() {
            Arrays.fill(this.f, (Object) null);
            this.g = this.f.length - 1;
            this.i = 0;
            this.j = 0;
        }

        final int c(int i) throws Throwable {
            int i2;
            if (i <= 0) {
                return 0;
            }
            int length = this.f.length - 1;
            int i3 = 0;
            while (true) {
                i2 = this.g;
                if (length < i2 || i <= 0) {
                    break;
                }
                i -= this.f[length].g;
                this.j -= this.f[length].g;
                this.i--;
                i3++;
                length--;
            }
            of[] ofVarArr = this.f;
            try {
                Object[] objArr = {ofVarArr, Integer.valueOf(i), ofVarArr, Integer.valueOf(i + i3), Integer.valueOf(this.i)};
                int i4 = i2 + 1;
                Object[] objArr2 = new Object[1];
                o("야貄客㎜暕瞄첔Ꮫ쫉\uea91舛偔뼀\uf131\uf6f3砵", (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 16, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                o("Ṧᚢஜ渨㤮仮產쟰㸋ຊ", 9 - Color.blue(0), objArr3);
                cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                of[] ofVarArr2 = this.f;
                int i5 = this.g + 1;
                Arrays.fill(ofVarArr2, i5, i5 + i3, (Object) null);
                this.g += i3;
                return i3;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }

        final void d(of ofVar) throws Throwable {
            int i = ofVar.g;
            int i2 = this.c;
            if (i > i2) {
                d();
                return;
            }
            c((this.j + i) - i2);
            int i3 = this.i;
            of[] ofVarArr = this.f;
            if (i3 + 1 > ofVarArr.length) {
                of[] ofVarArr2 = new of[ofVarArr.length << 1];
                try {
                    Object[] objArr = {ofVarArr, 0, ofVarArr2, Integer.valueOf(ofVarArr.length), Integer.valueOf(ofVarArr.length)};
                    Object[] objArr2 = new Object[1];
                    o("야貄客㎜暕瞄첔Ꮫ쫉\uea91舛偔뼀\uf131\uf6f3砵", Color.alpha(0) + 16, objArr2);
                    Class<?> cls = Class.forName((String) objArr2[0]);
                    Object[] objArr3 = new Object[1];
                    o("Ṧᚢஜ渨㤮仮產쟰㸋ຊ", Color.blue(0) + 9, objArr3);
                    cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                    this.g = this.f.length - 1;
                    this.f = ofVarArr2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            int i4 = this.g;
            this.g = i4 - 1;
            this.f[i4] = ofVar;
            this.i++;
            this.j += i;
        }

        final void e(int i, int i2, int i3) {
            if (i < i2) {
                this.a.g(i | i3);
                return;
            }
            this.a.g(i3 | i2);
            int i4 = i - i2;
            while (i4 >= 128) {
                this.a.g(128 | (i4 & 127));
                i4 >>>= 7;
            }
            this.a.g(i4);
        }

        final void e(pq pqVar) throws IOException {
            if (this.h) {
                ot.e();
                if (ot.d(pqVar) < pqVar.j()) {
                    pk pkVar = new pk();
                    ot.e();
                    ot.e(pqVar, pkVar);
                    pq pqVarO = pkVar.o();
                    e(pqVarO.j(), 127, 128);
                    this.a.b(pqVarO);
                    return;
                }
            }
            e(pqVar.j(), 127, 0);
            this.a.b(pqVar);
        }
    }

    static pq b(pq pqVar) throws IOException {
        int iJ = pqVar.j();
        for (int i = 0; i < iJ; i++) {
            byte bC = pqVar.c(i);
            if (bC >= 65 && bC <= 90) {
                StringBuilder sb = new StringBuilder("PROTOCOL_ERROR response malformed: mixed case name: ");
                sb.append(pqVar.e());
                throw new IOException(sb.toString());
            }
        }
        return pqVar;
    }
}
