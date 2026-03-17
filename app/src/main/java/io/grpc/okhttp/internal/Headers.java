package io.grpc.okhttp.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public final class Headers {
    public final String[] IsEnabledMessage;

    public /* synthetic */ Headers(Builder builder, byte b) {
        this(builder);
    }

    private Headers(Builder builder) {
        this.IsEnabledMessage = (String[]) builder.ColorUtils.toArray(new String[builder.ColorUtils.size()]);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String toString() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String[] r1 = r7.IsEnabledMessage
            int r1 = r1.length
            int r1 = r1 / 2
            r2 = 0
        Lb:
            if (r2 >= r1) goto L39
            int r3 = r2 * 2
            r4 = 0
            if (r3 < 0) goto L1a
            java.lang.String[] r5 = r7.IsEnabledMessage
            int r6 = r5.length
            if (r3 >= r6) goto L1a
            r5 = r5[r3]
            goto L1b
        L1a:
            r5 = r4
        L1b:
            r0.append(r5)
            java.lang.String r5 = ": "
            r0.append(r5)
            int r3 = r3 + 1
            if (r3 < 0) goto L2e
            java.lang.String[] r5 = r7.IsEnabledMessage
            int r6 = r5.length
            if (r3 >= r6) goto L2e
            r4 = r5[r3]
        L2e:
            r0.append(r4)
            java.lang.String r3 = "\n"
            r0.append(r3)
            int r2 = r2 + 1
            goto Lb
        L39:
            java.lang.String r0 = r0.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.internal.Headers.toString():java.lang.String");
    }

    public static final class Builder {
        private final List<String> ColorUtils = new ArrayList(20);

        public final Builder ColorUtilsCompanion(String str, String str2) {
            if (str.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            int length = str.length();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (cCharAt <= 31 || cCharAt >= 127) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i2), str));
                }
            }
            if (str2 == null) {
                throw new IllegalArgumentException("value == null");
            }
            int length2 = str2.length();
            for (int i3 = 0; i3 < length2; i3++) {
                char cCharAt2 = str2.charAt(i3);
                if (cCharAt2 <= 31 || cCharAt2 >= 127) {
                    throw new IllegalArgumentException(String.format(Locale.US, "Unexpected char %#04x at %d in header value: %s", Integer.valueOf(cCharAt2), Integer.valueOf(i3), str2));
                }
            }
            while (i < this.ColorUtils.size()) {
                if (str.equalsIgnoreCase(this.ColorUtils.get(i))) {
                    this.ColorUtils.remove(i);
                    this.ColorUtils.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            this.ColorUtils.add(str);
            this.ColorUtils.add(str2.trim());
            return this;
        }
    }
}
