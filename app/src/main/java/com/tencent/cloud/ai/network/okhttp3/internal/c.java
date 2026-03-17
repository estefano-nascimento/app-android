package com.tencent.cloud.ai.network.okhttp3.internal;

import android.support.v4.media.session.PlaybackStateCompat;
import com.dynatrace.android.agent.Global;
import com.tencent.cloud.ai.network.okhttp3.RequestBody;
import com.tencent.cloud.ai.network.okhttp3.ResponseBody;
import com.tencent.cloud.ai.network.okhttp3.o;
import com.tencent.cloud.ai.network.okio.ByteString;
import com.tencent.cloud.ai.network.okio.e;
import com.tencent.cloud.ai.network.okio.g;
import com.tencent.cloud.ai.network.okio.p;
import com.tencent.cloud.ai.network.okio.w;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.IDN;
import java.net.InetAddress;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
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
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes10.dex */
public final class c {
    public static final ResponseBody ColorUtils;
    public static final RequestBody ColorUtilsCompanion;
    public static final byte[] FlutterError = new byte[0];
    public static final o IsEnabledMessage;
    public static final p IsEnabledMessageCompanion;
    public static final TimeZone Messages_gKt;
    public static final Method ToggleMessage;
    public static final Charset ToggleMessageCompanion;
    public static final Charset WakelockPlusApi;
    public static final Comparator<String> WakelockPlusApiCompanion;
    public static final Pattern WakelockPlusApiCompanionExternalSyntheticLambda0;

    public static int ColorUtilsCompanion(String str, int i, int i2) {
        while (true) {
            i2--;
            if (i2 < i) {
                return i;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i2 + 1;
            }
        }
    }

    public static String FlutterError(String str, int i, int i2) {
        int iColorUtils = ColorUtils(str, i, i2);
        return str.substring(iColorUtils, ColorUtilsCompanion(str, iColorUtils, i2));
    }

    public static boolean FlutterError(w wVar, int i, TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        long jIsEnabledMessage = wVar.IsEnabledMessage().N_() ? wVar.IsEnabledMessage().IsEnabledMessage() - jNanoTime : Long.MAX_VALUE;
        wVar.IsEnabledMessage().IsEnabledMessageCompanion(Math.min(jIsEnabledMessage, timeUnit.toNanos(i)) + jNanoTime);
        try {
            e eVar = new e();
            while (wVar.ColorUtilsCompanion(eVar, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                try {
                    eVar.IsEnabledMessage(eVar.IsEnabledMessage);
                } catch (EOFException e) {
                    throw new AssertionError(e);
                }
            }
            if (jIsEnabledMessage == Long.MAX_VALUE) {
                wVar.IsEnabledMessage().L_();
                return true;
            }
            wVar.IsEnabledMessage().IsEnabledMessageCompanion(jNanoTime + jIsEnabledMessage);
            return true;
        } catch (InterruptedIOException unused) {
            if (jIsEnabledMessage == Long.MAX_VALUE) {
                wVar.IsEnabledMessage().L_();
                return false;
            }
            wVar.IsEnabledMessage().IsEnabledMessageCompanion(jNanoTime + jIsEnabledMessage);
            return false;
        } catch (Throwable th) {
            if (jIsEnabledMessage == Long.MAX_VALUE) {
                wVar.IsEnabledMessage().L_();
            } else {
                wVar.IsEnabledMessage().IsEnabledMessageCompanion(jNanoTime + jIsEnabledMessage);
            }
            throw th;
        }
    }

    public static int IsEnabledMessage(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            return -1;
        }
        return c - '7';
    }

    public static void IsEnabledMessageCompanion(long j, long j2, long j3) {
        if (j3 < 0 || 0 > j || j < j3) {
            throw new ArrayIndexOutOfBoundsException();
        }
    }

    public static void ColorUtils(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    static {
        String[] strArr = (String[]) new String[0].clone();
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (str != null) {
                strArr[i] = str.trim();
            } else {
                throw new IllegalArgumentException("Headers cannot be null");
            }
        }
        for (int i2 = 0; i2 < strArr.length; i2 += 2) {
            String str2 = strArr[i2];
            String str3 = strArr[i2 + 1];
            o.FlutterError(str2);
            o.ColorUtils(str3, str2);
        }
        IsEnabledMessage = new o(strArr);
        byte[] bArr = FlutterError;
        ColorUtils = ResponseBody.ColorUtilsCompanion(bArr);
        Method declaredMethod = null;
        ColorUtilsCompanion = RequestBody.ColorUtils(null, bArr);
        IsEnabledMessageCompanion = new p((ByteString[]) new ByteString[]{ByteString.ColorUtilsCompanion("efbbbf"), ByteString.ColorUtilsCompanion("feff"), ByteString.ColorUtilsCompanion("fffe"), ByteString.ColorUtilsCompanion("0000ffff"), ByteString.ColorUtilsCompanion("ffff0000")}.clone());
        ToggleMessageCompanion = Charset.forName("UTF-32BE");
        WakelockPlusApi = Charset.forName("UTF-32LE");
        Messages_gKt = TimeZone.getTimeZone("GMT");
        WakelockPlusApiCompanion = new c$$ExternalSyntheticLambda0();
        try {
            declaredMethod = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
        }
        ToggleMessage = declaredMethod;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    public static void FlutterError(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (AssertionError e) {
                if (!ColorUtils(e)) {
                    throw e;
                }
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    public static boolean FlutterError(w wVar, TimeUnit timeUnit) {
        try {
            return FlutterError(wVar, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    public static <T> List<T> ColorUtils(List<T> list) {
        return Collections.unmodifiableList(new ArrayList(list));
    }

    public static <K, V> Map<K, V> FlutterError(Map<K, V> map) {
        if (map.isEmpty()) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    @SafeVarargs
    public static <T> List<T> IsEnabledMessageCompanion(T... tArr) {
        return Collections.unmodifiableList(Arrays.asList((Object[]) tArr.clone()));
    }

    public static ThreadFactory IsEnabledMessage(final String str, final boolean z) {
        return new ThreadFactory() { // from class: com.tencent.cloud.ai.network.okhttp3.internal.c$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return c.ColorUtils(str, z, runnable);
            }
        };
    }

    public static /* synthetic */ Thread ColorUtils(String str, boolean z, Runnable runnable) {
        Thread thread = new Thread(runnable, str);
        thread.setDaemon(z);
        return thread;
    }

    public static String[] IsEnabledMessage(Comparator<? super String> comparator, String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            int length = strArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (comparator.compare(str, strArr2[i]) == 0) {
                    arrayList.add(str);
                    break;
                }
                i++;
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean ColorUtils(Comparator<String> comparator, String[] strArr, String[] strArr2) {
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

    public static boolean ColorUtils(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    public static int ColorUtilsCompanion(Comparator<String> comparator, String[] strArr, String str) {
        int length = strArr.length;
        for (int i = 0; i < length; i++) {
            if (comparator.compare(strArr[i], str) == 0) {
                return i;
            }
        }
        return -1;
    }

    public static int ColorUtils(String str, int i, int i2) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\f' && cCharAt != '\r' && cCharAt != ' ') {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int ColorUtils(String str, int i, int i2, String str2) {
        while (i < i2) {
            if (str2.indexOf(str.charAt(i)) != -1) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static int IsEnabledMessage(String str) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt <= 31 || cCharAt >= 127) {
                return i;
            }
        }
        return -1;
    }

    public static int IsEnabledMessage(String str, int i, int i2, char c) {
        while (i < i2) {
            if (str.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static String ColorUtilsCompanion(String str) {
        InetAddress inetAddressIsEnabledMessageCompanion;
        int i = -1;
        int i2 = 0;
        if (str.contains(Global.COLON)) {
            if (str.startsWith("[") && str.endsWith("]")) {
                inetAddressIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, 1, str.length() - 1);
            } else {
                inetAddressIsEnabledMessageCompanion = IsEnabledMessageCompanion(str, 0, str.length());
            }
            if (inetAddressIsEnabledMessageCompanion == null) {
                return null;
            }
            byte[] address = inetAddressIsEnabledMessageCompanion.getAddress();
            if (address.length == 16) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < address.length) {
                    int i5 = i3;
                    while (i5 < 16 && address[i5] == 0 && address[i5 + 1] == 0) {
                        i5 += 2;
                    }
                    int i6 = i5 - i3;
                    if (i6 > i4 && i6 >= 4) {
                        i = i3;
                        i4 = i6;
                    }
                    i3 = i5 + 2;
                }
                e eVar = new e();
                while (i2 < address.length) {
                    if (i2 == i) {
                        eVar.IsEnabledMessage(58);
                        i2 += i4;
                        if (i2 == 16) {
                            eVar.IsEnabledMessage(58);
                        }
                    } else {
                        if (i2 > 0) {
                            eVar.IsEnabledMessage(58);
                        }
                        eVar.FlutterError(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                        i2 += 2;
                    }
                }
                return eVar.WakelockPlusApiCodec();
            }
            if (address.length == 4) {
                return inetAddressIsEnabledMessageCompanion.getHostAddress();
            }
            StringBuilder sb = new StringBuilder("Invalid IPv6 address: '");
            sb.append(str);
            sb.append("'");
            throw new AssertionError(sb.toString());
        }
        try {
            String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
            if (lowerCase.isEmpty()) {
                return null;
            }
            while (i2 < lowerCase.length()) {
                char cCharAt = lowerCase.charAt(i2);
                if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                    return null;
                }
                i2++;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static o IsEnabledMessage(List<com.tencent.cloud.ai.network.okhttp3.internal.http2.c> list) {
        o.a aVar = new o.a();
        for (com.tencent.cloud.ai.network.okhttp3.internal.http2.c cVar : list) {
            a.ColorUtils.ColorUtils(aVar, cVar.WakelockPlusApi.WakelockPlusApiCompanion(), cVar.Messages_gKt.WakelockPlusApiCompanion());
        }
        return new o(aVar);
    }

    public static String IsEnabledMessageCompanion(String str, Object... objArr) {
        return String.format(Locale.US, str, objArr);
    }

    public static Charset IsEnabledMessageCompanion(g gVar, Charset charset) {
        int iColorUtilsCompanion = gVar.ColorUtilsCompanion(IsEnabledMessageCompanion);
        if (iColorUtilsCompanion == -1) {
            return charset;
        }
        if (iColorUtilsCompanion == 0) {
            return StandardCharsets.UTF_8;
        }
        if (iColorUtilsCompanion == 1) {
            return StandardCharsets.UTF_16BE;
        }
        if (iColorUtilsCompanion == 2) {
            return StandardCharsets.UTF_16LE;
        }
        if (iColorUtilsCompanion == 3) {
            return ToggleMessageCompanion;
        }
        if (iColorUtilsCompanion == 4) {
            return WakelockPlusApi;
        }
        throw new AssertionError();
    }

    public static int IsEnabledMessage(String str, long j, TimeUnit timeUnit) {
        if (j < 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" < 0");
            throw new IllegalArgumentException(sb.toString());
        }
        if (timeUnit != null) {
            long millis = timeUnit.toMillis(j);
            if (millis > 2147483647L) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append(" too large.");
                throw new IllegalArgumentException(sb2.toString());
            }
            if (millis != 0 || j <= 0) {
                return (int) millis;
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str);
            sb3.append(" too small.");
            throw new IllegalArgumentException(sb3.toString());
        }
        throw new NullPointerException("unit == null");
    }

    public static String ColorUtils(com.tencent.cloud.ai.network.okhttp3.p pVar, boolean z) {
        String string;
        if (pVar.ColorUtilsCompanion.contains(Global.COLON)) {
            StringBuilder sb = new StringBuilder("[");
            sb.append(pVar.ColorUtilsCompanion);
            sb.append("]");
            string = sb.toString();
        } else {
            string = pVar.ColorUtilsCompanion;
        }
        if (!z && pVar.WakelockPlusApiCompanion == com.tencent.cloud.ai.network.okhttp3.p.FlutterError(pVar.FlutterError)) {
            return string;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(Global.COLON);
        sb2.append(pVar.WakelockPlusApiCompanion);
        return sb2.toString();
    }

    public static boolean IsEnabledMessageCompanion(com.tencent.cloud.ai.network.okhttp3.p pVar, com.tencent.cloud.ai.network.okhttp3.p pVar2) {
        return pVar.ColorUtilsCompanion.equals(pVar2.ColorUtilsCompanion) && pVar.WakelockPlusApiCompanion == pVar2.WakelockPlusApiCompanion && pVar.FlutterError.equals(pVar2.FlutterError);
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c5, code lost:
    
        if (r7 == r0) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00c7, code lost:
    
        if (r8 != (-1)) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00c9, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ca, code lost:
    
        r1 = r7 - r8;
        java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
        java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00dc, code lost:
    
        return java.net.InetAddress.getByAddress(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00e2, code lost:
    
        throw new java.lang.AssertionError();
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0080 A[LOOP:2: B:24:0x004c->B:43:0x0080, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x008e A[EDGE_INSN: B:83:0x008e->B:46:0x008e BREAK  A[LOOP:2: B:24:0x004c->B:43:0x0080], SYNTHETIC] */
    @javax.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.net.InetAddress IsEnabledMessageCompanion(java.lang.String r16, int r17, int r18) {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(java.lang.String, int, int):java.net.InetAddress");
    }

    public static X509TrustManager IsEnabledMessageCompanion() {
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
        } catch (GeneralSecurityException e) {
            throw new AssertionError("No System TLS", e);
        }
    }
}
