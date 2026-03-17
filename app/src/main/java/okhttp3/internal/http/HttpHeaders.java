package okhttp3.internal.http;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpHeaders {
    private static final ByteString QUOTED_STRING_DELIMITERS = ByteString.ColorUtilsCompanion("\"\\");
    private static final ByteString TOKEN_DELIMITERS = ByteString.ColorUtilsCompanion("\t ,=");

    private HttpHeaders() {
    }

    public static long contentLength(Response response) {
        return contentLength(response.headers());
    }

    public static long contentLength(Headers headers) {
        return stringToLong(headers.get(com.google.common.net.HttpHeaders.CONTENT_LENGTH));
    }

    private static long stringToLong(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static boolean varyMatches(Response response, Headers headers, Request request) {
        for (String str : varyFields(response)) {
            if (!Objects.equals(headers.values(str), request.headers(str))) {
                return false;
            }
        }
        return true;
    }

    public static boolean hasVaryAll(Response response) {
        return hasVaryAll(response.headers());
    }

    public static boolean hasVaryAll(Headers headers) {
        return varyFields(headers).contains("*");
    }

    private static Set<String> varyFields(Response response) {
        return varyFields(response.headers());
    }

    public static Set<String> varyFields(Headers headers) {
        Set<String> setEmptySet = Collections.emptySet();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            if (com.google.common.net.HttpHeaders.VARY.equalsIgnoreCase(headers.name(i))) {
                String strValue = headers.value(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strValue.split(",")) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    public static Headers varyHeaders(Response response) {
        return varyHeaders(response.networkResponse().request().headers(), response.headers());
    }

    public static Headers varyHeaders(Headers headers, Headers headers2) {
        Set<String> setVaryFields = varyFields(headers2);
        if (setVaryFields.isEmpty()) {
            return Util.EMPTY_HEADERS;
        }
        Headers.Builder builder = new Headers.Builder();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String strName = headers.name(i);
            if (setVaryFields.contains(strName)) {
                builder.add(strName, headers.value(i));
            }
        }
        return builder.build();
    }

    public static List<Challenge> parseChallenges(Headers headers, String str) throws EOFException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < headers.size(); i++) {
            if (str.equalsIgnoreCase(headers.name(i))) {
                Buffer buffer = new Buffer();
                String strValue = headers.value(i);
                Intrinsics.checkNotNullParameter(strValue, "");
                parseChallengeHeader(arrayList, buffer.FlutterError(strValue, 0, strValue.length()));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x007d, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x007d, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void parseChallengeHeader(java.util.List<okhttp3.Challenge> r10, okio.Buffer r11) throws java.io.EOFException {
        /*
        L0:
            r0 = 0
            r1 = r0
        L2:
            if (r1 != 0) goto Le
            skipWhitespaceAndCommas(r11)
            java.lang.String r1 = readToken(r11)
            if (r1 != 0) goto Le
            return
        Le:
            boolean r2 = skipWhitespaceAndCommas(r11)
            java.lang.String r3 = readToken(r11)
            r4 = 0
            if (r3 != 0) goto L2d
            long r2 = r11.size
            int r11 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r11 != 0) goto L2c
            okhttp3.Challenge r11 = new okhttp3.Challenge
            java.util.Map r0 = java.util.Collections.emptyMap()
            r11.<init>(r1, r0)
            r10.add(r11)
        L2c:
            return
        L2d:
            r6 = 61
            int r7 = skipAll(r11, r6)
            boolean r8 = skipWhitespaceAndCommas(r11)
            if (r2 != 0) goto L61
            if (r8 != 0) goto L41
            long r8 = r11.size
            int r2 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r2 != 0) goto L61
        L41:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r3)
            java.lang.String r3 = repeat(r6, r7)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            okhttp3.Challenge r3 = new okhttp3.Challenge
            java.util.Map r0 = java.util.Collections.singletonMap(r0, r2)
            r3.<init>(r1, r0)
            r10.add(r3)
            goto L0
        L61:
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            int r8 = skipAll(r11, r6)
            int r7 = r7 + r8
        L6b:
            if (r3 != 0) goto L7b
            java.lang.String r3 = readToken(r11)
            boolean r7 = skipWhitespaceAndCommas(r11)
            if (r7 != 0) goto L7d
            int r7 = skipAll(r11, r6)
        L7b:
            if (r7 != 0) goto L88
        L7d:
            okhttp3.Challenge r4 = new okhttp3.Challenge
            r4.<init>(r1, r2)
            r10.add(r4)
            r1 = r3
            goto L2
        L88:
            r8 = 1
            if (r7 <= r8) goto L8c
            return
        L8c:
            boolean r8 = skipWhitespaceAndCommas(r11)
            if (r8 == 0) goto L93
            return
        L93:
            long r8 = r11.size
            int r8 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r8 != 0) goto L9a
            goto La7
        L9a:
            byte r8 = r11.IsEnabledMessageCompanion(r4)
            r9 = 34
            if (r8 != r9) goto La7
            java.lang.String r8 = readQuotedString(r11)
            goto Lab
        La7:
            java.lang.String r8 = readToken(r11)
        Lab:
            if (r8 != 0) goto Lae
            return
        Lae:
            java.lang.Object r3 = r2.put(r3, r8)
            java.lang.String r3 = (java.lang.String) r3
            if (r3 == 0) goto Lb7
            return
        Lb7:
            boolean r3 = skipWhitespaceAndCommas(r11)
            if (r3 != 0) goto Lc5
            long r8 = r11.size
            int r3 = (r8 > r4 ? 1 : (r8 == r4 ? 0 : -1))
            if (r3 != 0) goto Lc4
            goto Lc5
        Lc4:
            return
        Lc5:
            r3 = r0
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.http.HttpHeaders.parseChallengeHeader(java.util.List, okio.Buffer):void");
    }

    private static String readQuotedString(Buffer buffer) throws EOFException {
        if (buffer.Messages_gKt() != 34) {
            throw new IllegalArgumentException();
        }
        Buffer buffer2 = new Buffer();
        while (true) {
            ByteString byteString = QUOTED_STRING_DELIMITERS;
            Intrinsics.checkNotNullParameter(byteString, "");
            long jIsEnabledMessage = buffer.IsEnabledMessage(byteString, 0L);
            if (jIsEnabledMessage == -1) {
                return null;
            }
            if (buffer.IsEnabledMessageCompanion(jIsEnabledMessage) == 34) {
                buffer2.write(buffer, jIsEnabledMessage);
                buffer.Messages_gKt();
                return buffer2.IsEnabledMessageCompanion(buffer2.size, Charsets.UTF_8);
            }
            if (buffer.size == jIsEnabledMessage + 1) {
                return null;
            }
            buffer2.write(buffer, jIsEnabledMessage);
            buffer.Messages_gKt();
            buffer2.write(buffer, 1L);
        }
    }

    private static String readToken(Buffer buffer) {
        try {
            ByteString byteString = TOKEN_DELIMITERS;
            Intrinsics.checkNotNullParameter(byteString, "");
            long jIsEnabledMessage = buffer.IsEnabledMessage(byteString, 0L);
            if (jIsEnabledMessage == -1) {
                jIsEnabledMessage = buffer.size;
            }
            if (jIsEnabledMessage != 0) {
                return buffer.IsEnabledMessageCompanion(jIsEnabledMessage, Charsets.UTF_8);
            }
            return null;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    private static String repeat(char c, int i) {
        char[] cArr = new char[i];
        Arrays.fill(cArr, c);
        return new String(cArr);
    }

    public static void receiveHeaders(CookieJar cookieJar, HttpUrl httpUrl, Headers headers) {
        if (cookieJar == CookieJar.NO_COOKIES) {
            return;
        }
        List<Cookie> all = Cookie.parseAll(httpUrl, headers);
        if (all.isEmpty()) {
            return;
        }
        cookieJar.saveFromResponse(httpUrl, all);
    }

    public static boolean hasBody(Response response) {
        if (response.request().method().equals("HEAD")) {
            return false;
        }
        int iCode = response.code();
        return (((iCode >= 100 && iCode < 200) || iCode == 204 || iCode == 304) && contentLength(response) == -1 && !"chunked".equalsIgnoreCase(response.header(com.google.common.net.HttpHeaders.TRANSFER_ENCODING))) ? false : true;
    }

    public static int skipUntil(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    public static int skipWhitespace(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    public static int parseSeconds(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }

    private static int skipAll(Buffer buffer, byte b) throws EOFException {
        int i = 0;
        while (buffer.size != 0 && buffer.IsEnabledMessageCompanion(0L) == b) {
            i++;
            buffer.Messages_gKt();
        }
        return i;
    }

    private static boolean skipWhitespaceAndCommas(Buffer buffer) throws EOFException {
        boolean z = false;
        while (buffer.size != 0) {
            byte bIsEnabledMessageCompanion = buffer.IsEnabledMessageCompanion(0L);
            if (bIsEnabledMessageCompanion != 44) {
                if (bIsEnabledMessageCompanion != 32 && bIsEnabledMessageCompanion != 9) {
                    break;
                }
                buffer.Messages_gKt();
            } else {
                buffer.Messages_gKt();
                z = true;
            }
        }
        return z;
    }
}
