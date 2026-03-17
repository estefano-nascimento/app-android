package com.facetec.sdk;

import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.dynatrace.android.agent.Global;
import com.facetec.sdk.mm;
import com.google.common.base.Ascii;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public final class nh {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    public static final Charset a;
    public static final TimeZone b;
    public static final nf c;
    public static final String[] d;
    public static final byte[] e;
    private static final pq f;
    private static final pq g;
    private static final pq h;
    public static final Comparator<String> i;
    private static final pq j;
    private static final Charset k;
    private static final pq l;
    private static final Charset m;
    private static final Charset n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final Charset f203o;
    private static final Pattern p;
    private static final Method q;
    private static int t;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, short r7, short r8) {
        /*
            byte[] r0 = com.facetec.sdk.nh.$$a
            int r7 = r7 * 2
            int r7 = 1 - r7
            int r8 = r8 * 2
            int r8 = r8 + 113
            int r6 = r6 + 4
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            int r6 = r6 + 1
            r4 = r0[r6]
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nh.$$c(int, short, short):java.lang.String");
    }

    public static int a(char c2) {
        if (c2 >= '0' && c2 <= '9') {
            return c2 - '0';
        }
        if (c2 >= 'a' && c2 <= 'f') {
            return c2 - 'W';
        }
        if (c2 < 'A' || c2 > 'F') {
            return -1;
        }
        return c2 - '7';
    }

    static void a() {
        t = 780577508;
    }

    static void init$0() {
        $$a = new byte[]{69, Ascii.VT, -116, 92};
        $$b = 115;
    }

    private static void r(boolean z, int i2, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        hp hpVar = new hp();
        char[] cArr = new char[i2];
        hpVar.d = 0;
        while (hpVar.d < i2) {
            hpVar.b = charArray[hpVar.d];
            cArr[hpVar.d] = (char) (i3 + hpVar.b);
            int i5 = hpVar.d;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i5]), Integer.valueOf(t)};
                Object objD = al.d(-1738479149);
                if (objD == null) {
                    byte b2 = (byte) (-1);
                    byte b3 = (byte) (b2 + 1);
                    objD = al.c((char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 19485), 730 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), KeyEvent.keyCodeFromString("") + 24, 1066373931, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr[i5] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {hpVar, hpVar};
                Object objD2 = al.d(1965925374);
                if (objD2 == null) {
                    objD2 = al.c((char) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 24337), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 1621, TextUtils.getCapsMode("", 0, 0) + 24, -758982394, false, "v", new Class[]{Object.class, Object.class});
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
            char[] cArr2 = new char[i2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            System.arraycopy(cArr2, 0, cArr, i2 - hpVar.a, hpVar.a);
            System.arraycopy(cArr2, hpVar.a, cArr, 0, i2 - hpVar.a);
        }
        if (z) {
            char[] cArr3 = new char[i2];
            hpVar.d = 0;
            while (hpVar.d < i2) {
                cArr3[hpVar.d] = cArr[(i2 - hpVar.d) - 1];
                Object[] objArr4 = {hpVar, hpVar};
                Object objD3 = al.d(1965925374);
                if (objD3 == null) {
                    objD3 = al.c((char) (KeyEvent.keyCodeFromString("") + 24338), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1621, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 23, -758982394, false, "v", new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    public static void b(Throwable th, Throwable th2) {
        Method method = q;
        if (method != null) {
            try {
                method.invoke(th, th2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    public static void d(long j2, long j3, long j4) {
        if (j4 < 0 || 0 > j2 || j2 < j4) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static void c(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e2) {
                if (!b(e2)) {
                    throw e2;
                }
            } catch (RuntimeException e3) {
                if (!"bio == null".equals(e3.getMessage())) {
                    throw e3;
                }
            } catch (Exception unused) {
            }
        }
    }

    public static boolean b(pz pzVar, TimeUnit timeUnit) {
        try {
            return b(pzVar, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean b(pz pzVar, int i2, TimeUnit timeUnit) throws Throwable {
        try {
            Object[] objArr = new Object[1];
            r(true, 16 - KeyEvent.keyCodeFromString(""), "ￌ\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ\u0005\f\uffff\n", (ViewConfiguration.getEdgeSlop() >> 16) + 127, 5 - (ViewConfiguration.getWindowTouchSlop() >> 8), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            Object[] objArr2 = new Object[1];
            r(true, 8 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), "\ufffe\u0006\u0002￭\b\u0007\ufffa\u0007", 132 - TextUtils.indexOf("", "", 0, 0), 8 - View.MeasureSpec.getMode(0), objArr2);
            long jLongValue = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue();
            long jB_ = pzVar.d().a_() ? pzVar.d().b_() - jLongValue : Long.MAX_VALUE;
            pzVar.d().c(Math.min(jB_, timeUnit.toNanos(i2)) + jLongValue);
            try {
                pk pkVar = new pk();
                while (pzVar.b(pkVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                    try {
                        pkVar.q();
                    } catch (InterruptedIOException unused) {
                        if (jB_ == Long.MAX_VALUE) {
                            pzVar.d().d_();
                        } else {
                            pzVar.d().c(jLongValue + jB_);
                        }
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        if (jB_ == Long.MAX_VALUE) {
                            pzVar.d().d_();
                        } else {
                            pzVar.d().c(jLongValue + jB_);
                        }
                        throw th;
                    }
                }
                if (jB_ == Long.MAX_VALUE) {
                    pzVar.d().d_();
                } else {
                    pzVar.d().c(jLongValue + jB_);
                }
                return true;
            } catch (InterruptedIOException unused2) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            Throwable cause = th3.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th3;
        }
    }

    public static <T> List<T> e(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <K, V> Map<K, V> c(Map<K, V> map) {
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public static <T> List<T> c(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static ThreadFactory c(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.facetec.sdk.nh.2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable, str);
                thread.setDaemon(z);
                return thread;
            }
        };
    }

    public static String[] c(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i2]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i2++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean d(Comparator<String> comparator, String[] strArr, String[] strArr2) {
        if (strArr != null && strArr2 != null && strArr.length != 0 && strArr2.length != 0) {
            for (String str : strArr) {
                for (String str2 : strArr2) {
                    if (comparator.compare(str, str2) == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static String e(mv mvVar, boolean z) {
        String strG;
        if (mvVar.g().contains(Global.COLON)) {
            StringBuilder sb = new StringBuilder("[");
            sb.append(mvVar.g());
            sb.append("]");
            strG = sb.toString();
        } else {
            strG = mvVar.g();
        }
        if (!z && mvVar.h() == mv.e(mvVar.c())) {
            return strG;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strG);
        sb2.append(Global.COLON);
        sb2.append(mvVar.h());
        return sb2.toString();
    }

    public static boolean b(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static int a(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (comparator.compare(strArr[i2], str) == 0) {
                return i2;
            }
        }
        return -1;
    }

    public static String[] c(String[] strArr, String str) throws Throwable {
        int length = strArr.length;
        String[] strArr2 = new String[length + 1];
        try {
            Object[] objArr = {strArr, 0, strArr2, 0, Integer.valueOf(strArr.length)};
            Object[] objArr2 = new Object[1];
            r(true, (Process.myPid() >> 22) + 16, "ￌ\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ\u0005\f\uffff\n", (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 4, objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            Object[] objArr3 = new Object[1];
            r(true, 10 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "\u0005\u0005\ufff4\f\u0003\u0002\ufff6\f\ufff4", 138 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 3 - View.resolveSizeAndState(0, 0, 0), objArr3);
            cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
            strArr2[length] = str;
            return strArr2;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static int d(String str, int i2, int i3) {
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int c(String str, int i2, int i3) {
        while (true) {
            int i4 = i3 - 1;
            if (i4 < i2) {
                return i2;
            }
            char cCharAt = str.charAt(i4);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i3;
            }
            i3 = i4;
        }
    }

    public static String b(String str, int i2, int i3) {
        int iD = d(str, i2, i3);
        return str.substring(iD, c(str, iD, i3));
    }

    public static int b(String str, int i2, int i3, String str2) {
        while (i2 < i3) {
            if (str2.indexOf(str.charAt(i2)) != -1) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int c(String str, int i2, int i3, char c2) {
        while (i2 < i3) {
            if (str.charAt(i2) == c2) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static String e(String str) {
        InetAddress inetAddressA;
        int i2 = -1;
        if (str.contains(Global.COLON)) {
            if (str.startsWith("[") && str.endsWith("]")) {
                inetAddressA = a(str, 1, str.length() - 1);
            } else {
                inetAddressA = a(str, 0, str.length());
            }
            if (inetAddressA == null) {
                return null;
            }
            byte[] address = inetAddressA.getAddress();
            if (address.length != 16) {
                StringBuilder sb = new StringBuilder("Invalid IPv6 address: '");
                sb.append(str);
                sb.append("'");
                throw new AssertionError(sb.toString());
            }
            int i3 = 0;
            int i4 = 0;
            while (i3 < address.length) {
                int i5 = i3;
                while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                    i5 += 2;
                }
                int i6 = i5 - i3;
                if (i6 > i4 && i6 >= 4) {
                    i2 = i3;
                    i4 = i6;
                }
                i3 = i5 + 2;
            }
            pk pkVar = new pk();
            while (i < address.length) {
                if (i == i2) {
                    pkVar.g(58);
                    i += i4;
                    if (i == 16) {
                        pkVar.g(58);
                    }
                } else {
                    if (i > 0) {
                        pkVar.g(58);
                    }
                    pkVar.h(((address[i] & 255) << 8) | (address[i + 1] & 255));
                    i += 2;
                }
            }
            return pkVar.k();
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            while (i < lowerCase.length()) {
                char cCharAt = lowerCase.charAt(i);
                i = (cCharAt > 31 && cCharAt < 127 && " #%/:?@[\\]".indexOf(cCharAt) == -1) ? i + 1 : 0;
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static int c(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return i2;
            }
        }
        return -1;
    }

    public static boolean b(String str) {
        return p.matcher(str).matches();
    }

    public static String c(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static Charset d(pr prVar, Charset charset) throws IOException {
        if (prVar.e(g)) {
            prVar.g(r0.j());
            return a;
        }
        if (prVar.e(f)) {
            prVar.g(r0.j());
            return n;
        }
        if (prVar.e(h)) {
            prVar.g(r0.j());
            return k;
        }
        if (prVar.e(j)) {
            prVar.g(r0.j());
            return f203o;
        }
        if (!prVar.e(l)) {
            return charset;
        }
        prVar.g(r0.j());
        return m;
    }

    public static int c(String str, long j2, TimeUnit timeUnit) {
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        long millis = timeUnit.toMillis(60L);
        if (millis > 2147483647L) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" too large.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (millis != 0) {
            return (int) millis;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" too small.");
        throw new IllegalArgumentException(sb2.toString());
    }

    public static AssertionError d(String str, Exception exc) {
        AssertionError assertionError = new AssertionError(str);
        try {
            assertionError.initCause(exc);
        } catch (IllegalStateException unused) {
        }
        return assertionError;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00cd, code lost:
    
        if (r7 == r0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00cf, code lost:
    
        if (r8 != (-1)) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00d1, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00d2, code lost:
    
        r0 = r7 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00d5, code lost:
    
        r2 = new java.lang.Object[]{r3, java.lang.Integer.valueOf(r8), r3, java.lang.Integer.valueOf(16 - r0), java.lang.Integer.valueOf(r0)};
        r13 = new java.lang.Object[1];
        r(true, 15 - (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)), "ￌ\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ\u0005\f\uffff\n", 126 - android.os.Process.getGidForName(""), 5 - (android.view.ViewConfiguration.getJumpTapTimeout() >> 16), r13);
        r0 = java.lang.Class.forName((java.lang.String) r13[0]);
        r11 = new java.lang.Object[1];
        r(true, 10 - (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1)), "\u0005\u0005\ufff4\f\u0003\u0002\ufff6\f\ufff4", (android.view.ViewConfiguration.getKeyRepeatDelay() >> 16) + com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor.TS_STREAM_TYPE_DTS, (android.view.ViewConfiguration.getTapTimeout() >> 16) + 3, r11);
        r0.getMethod((java.lang.String) r11[0], java.lang.Object.class, java.lang.Integer.TYPE, java.lang.Object.class, java.lang.Integer.TYPE, java.lang.Integer.TYPE).invoke(null, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0173, code lost:
    
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x017d, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x017e, code lost:
    
        r1 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0182, code lost:
    
        if (r1 != null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0184, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0185, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x018a, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0190, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0088 A[LOOP:2: B:24:0x004c->B:48:0x0088, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0098 A[EDGE_INSN: B:97:0x0098->B:51:0x0098 BREAK  A[LOOP:2: B:24:0x004c->B:48:0x0088], SYNTHETIC] */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.net.InetAddress a(java.lang.String r22, int r23, int r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 401
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nh.a(java.lang.String, int, int):java.net.InetAddress");
    }

    public static X509TrustManager e() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            StringBuilder sb = new StringBuilder("Unexpected default trust managers:");
            sb.append(Arrays.toString(trustManagers));
            throw new IllegalStateException(sb.toString());
        } catch (GeneralSecurityException e2) {
            throw d("No System TLS", (Exception) e2);
        }
    }

    public static mm a(List<of> list) {
        mm.b bVar = new mm.b();
        for (of ofVar : list) {
            nd.d.c(bVar, ofVar.j.e(), ofVar.i.e());
        }
        return bVar.b();
    }

    static {
        init$0();
        a();
        byte[] bArr = new byte[0];
        e = bArr;
        d = new String[0];
        final pk pkVarC = new pk().c(bArr);
        final long j2 = 0;
        if (pkVarC == null) {
            throw new NullPointerException("source == null");
        }
        Method declaredMethod = null;
        final byte b2 = 0 == true ? 1 : 0;
        c = new nf(b2, j2, pkVarC) { // from class: com.facetec.sdk.nf.4
            private /* synthetic */ mr a = null;
            private /* synthetic */ long b;
            private /* synthetic */ pr e;

            @Override // com.facetec.sdk.nf
            public final pr b() {
                return this.e;
            }

            @Override // com.facetec.sdk.nf
            public final long d() {
                return this.b;
            }

            @Override // com.facetec.sdk.nf
            @Nullable
            public final mr e() {
                return this.a;
            }

            public AnonymousClass4(final mr b22, final long j22, final pr pkVarC2) {
                this.b = j22;
                this.e = pkVarC2;
            }
        };
        my.b(null, bArr);
        g = pq.c("efbbbf");
        f = pq.c("feff");
        h = pq.c("fffe");
        j = pq.c("0000ffff");
        l = pq.c("ffff0000");
        a = Charset.forName("UTF-8");
        Charset.forName("ISO-8859-1");
        n = Charset.forName("UTF-16BE");
        k = Charset.forName(C.UTF16LE_NAME);
        f203o = Charset.forName("UTF-32BE");
        m = Charset.forName("UTF-32LE");
        b = TimeZone.getTimeZone("GMT");
        i = new Comparator<String>() { // from class: com.facetec.sdk.nh.3
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(String str, String str2) {
                return str.compareTo(str2);
            }
        };
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        q = declaredMethod;
        p = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }
}
