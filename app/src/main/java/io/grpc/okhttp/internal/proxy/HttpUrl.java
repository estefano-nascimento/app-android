package io.grpc.okhttp.internal.proxy;

import java.net.IDN;
import java.net.InetAddress;
import java.util.Locale;
import kotlin.text.Charsets;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
public final class HttpUrl {
    private static final char[] FlutterError = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final int ColorUtils;
    private final String ColorUtilsCompanion;
    public final String IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    static int FlutterError(char c) {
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

    public /* synthetic */ HttpUrl(Builder builder, byte b) {
        this(builder);
    }

    private HttpUrl(Builder builder) {
        this.ColorUtilsCompanion = builder.FlutterError;
        this.IsEnabledMessage = builder.IsEnabledMessage;
        int i = builder.ColorUtils;
        if (i == -1) {
            String str = builder.FlutterError;
            if (str.equals("http")) {
                i = 80;
            } else {
                i = str.equals("https") ? 443 : -1;
            }
        }
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = builder.toString();
    }

    public static int ColorUtils(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HttpUrl) && ((HttpUrl) obj).IsEnabledMessageCompanion.equals(this.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return this.IsEnabledMessageCompanion.hashCode();
    }

    public static final class Builder {
        public int ColorUtils = -1;
        public String FlutterError;
        public String IsEnabledMessage;

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.FlutterError);
            sb.append("://");
            if (this.IsEnabledMessage.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.IsEnabledMessage);
                sb.append(']');
            } else {
                sb.append(this.IsEnabledMessage);
            }
            int iColorUtils = this.ColorUtils;
            if (iColorUtils == -1) {
                iColorUtils = HttpUrl.ColorUtils(this.FlutterError);
            }
            if (iColorUtils != HttpUrl.ColorUtils(this.FlutterError)) {
                sb.append(':');
                sb.append(iColorUtils);
            }
            return sb.toString();
        }

        public static String ColorUtilsCompanion(String str, int i) {
            int i2 = 0;
            String strIsEnabledMessage = HttpUrl.IsEnabledMessage(str, 0, i);
            if (strIsEnabledMessage.startsWith("[") && strIsEnabledMessage.endsWith("]")) {
                InetAddress inetAddressIsEnabledMessage = IsEnabledMessage(strIsEnabledMessage, 1, strIsEnabledMessage.length() - 1);
                if (inetAddressIsEnabledMessage == null) {
                    return null;
                }
                byte[] address = inetAddressIsEnabledMessage.getAddress();
                if (address.length != 16) {
                    throw new AssertionError();
                }
                int i3 = -1;
                int i4 = 0;
                int i5 = 0;
                while (i4 < address.length) {
                    int i6 = i4;
                    while (i6 < 16 && address[i6] == 0 && address[i6 + 1] == 0) {
                        i6 += 2;
                    }
                    int i7 = i6 - i4;
                    if (i7 > i5) {
                        i3 = i4;
                        i5 = i7;
                    }
                    i4 = i6 + 2;
                }
                Buffer buffer = new Buffer();
                while (i2 < address.length) {
                    if (i2 == i3) {
                        buffer.FlutterError(58);
                        i2 += i5;
                        if (i2 == 16) {
                            buffer.FlutterError(58);
                        }
                    } else {
                        if (i2 > 0) {
                            buffer.FlutterError(58);
                        }
                        buffer.ArtificialStackFrames(((address[i2] & 255) << 8) | (address[i2 + 1] & 255));
                        i2 += 2;
                    }
                }
                return buffer.IsEnabledMessageCompanion(buffer.size, Charsets.UTF_8);
            }
            return ColorUtilsCompanion(strIsEnabledMessage);
        }

        /* JADX WARN: Code restructure failed: missing block: B:67:0x00cd, code lost:
        
            if (r7 == r0) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00cf, code lost:
        
            if (r8 != (-1)) goto L70;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00d1, code lost:
        
            return null;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00d2, code lost:
        
            r1 = r7 - r8;
            java.lang.System.arraycopy(r3, r8, r3, 16 - r1, r1);
            java.util.Arrays.fill(r3, r8, (16 - r7) + r8, (byte) 0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x00e4, code lost:
        
            return java.net.InetAddress.getByAddress(r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x00ea, code lost:
        
            throw new java.lang.AssertionError();
         */
        /* JADX WARN: Removed duplicated region for block: B:34:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x0086 A[LOOP:2: B:24:0x004d->B:48:0x0086, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x0094 A[EDGE_INSN: B:88:0x0094->B:51:0x0094 BREAK  A[LOOP:2: B:24:0x004d->B:48:0x0086], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.net.InetAddress IsEnabledMessage(java.lang.String r16, int r17, int r18) {
            /*
                Method dump skipped, instruction units count: 235
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.internal.proxy.HttpUrl.Builder.IsEnabledMessage(java.lang.String, int, int):java.net.InetAddress");
        }

        private static String ColorUtilsCompanion(String str) {
            try {
                String lowerCase = IDN.toASCII(str).toLowerCase(Locale.US);
                if (lowerCase.isEmpty()) {
                    return null;
                }
                for (int i = 0; i < lowerCase.length(); i++) {
                    char cCharAt = lowerCase.charAt(i);
                    if (cCharAt <= 31 || cCharAt >= 127 || " #%/:?@[\\]".indexOf(cCharAt) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String IsEnabledMessage(java.lang.String r7, int r8, int r9) {
        /*
            r8 = 0
            r0 = r8
        L2:
            if (r0 >= r9) goto L54
            char r1 = r7.charAt(r0)
            r2 = 37
            if (r1 == r2) goto Lf
            int r0 = r0 + 1
            goto L2
        Lf:
            okio.Buffer r1 = new okio.Buffer
            r1.<init>()
            r1.FlutterError(r7, r8, r0)
        L17:
            if (r0 >= r9) goto L4b
            int r8 = r7.codePointAt(r0)
            if (r8 != r2) goto L42
            int r3 = r0 + 2
            if (r3 >= r9) goto L42
            int r4 = r0 + 1
            char r4 = r7.charAt(r4)
            int r4 = FlutterError(r4)
            char r5 = r7.charAt(r3)
            int r5 = FlutterError(r5)
            r6 = -1
            if (r4 == r6) goto L42
            if (r5 == r6) goto L42
            int r0 = r4 << 4
            int r0 = r0 + r5
            r1.FlutterError(r0)
            r0 = r3
            goto L45
        L42:
            r1.ToggleMessage(r8)
        L45:
            int r8 = java.lang.Character.charCount(r8)
            int r0 = r0 + r8
            goto L17
        L4b:
            long r7 = r1.size
            java.nio.charset.Charset r9 = kotlin.text.Charsets.UTF_8
            java.lang.String r7 = r1.IsEnabledMessageCompanion(r7, r9)
            return r7
        L54:
            java.lang.String r7 = r7.substring(r8, r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.internal.proxy.HttpUrl.IsEnabledMessage(java.lang.String, int, int):java.lang.String");
    }

    public final String toString() {
        return this.IsEnabledMessageCompanion;
    }
}
