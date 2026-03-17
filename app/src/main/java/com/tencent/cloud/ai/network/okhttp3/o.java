package com.tencent.cloud.ai.network.okhttp3;

import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class o {
    public final String[] IsEnabledMessage;

    public o(a aVar) {
        List<String> list = aVar.ColorUtils;
        this.IsEnabledMessage = (String[]) list.toArray(new String[list.size()]);
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof o) && Arrays.equals(((o) obj).IsEnabledMessage, this.IsEnabledMessage);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.IsEnabledMessage);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int length = this.IsEnabledMessage.length / 2;
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            sb.append(this.IsEnabledMessage[i2]);
            sb.append(": ");
            sb.append(this.IsEnabledMessage[i2 + 1]);
            sb.append(Global.NEWLINE);
        }
        return sb.toString();
    }

    public static final class a {
        public final List<String> ColorUtils = new ArrayList(20);

        public final a FlutterError(String str) {
            int i = 0;
            while (i < this.ColorUtils.size()) {
                if (str.equalsIgnoreCase(this.ColorUtils.get(i))) {
                    this.ColorUtils.remove(i);
                    this.ColorUtils.remove(i);
                    i -= 2;
                }
                i += 2;
            }
            return this;
        }
    }

    @Nullable
    public final String ColorUtils(String str) {
        String[] strArr = this.IsEnabledMessage;
        for (int length = strArr.length - 2; length >= 0; length -= 2) {
            if (str.equalsIgnoreCase(strArr[length])) {
                return strArr[length + 1];
            }
        }
        return null;
    }

    public o(String[] strArr) {
        this.IsEnabledMessage = strArr;
    }

    public static void FlutterError(String str) {
        if (str != null) {
            if (!str.isEmpty()) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt <= ' ' || cCharAt >= 127) {
                        throw new IllegalArgumentException(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str));
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty");
        }
        throw new NullPointerException("name == null");
    }

    public static void ColorUtils(String str, String str2) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if ((cCharAt <= 31 && cCharAt != '\t') || cCharAt >= 127) {
                    throw new IllegalArgumentException(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(cCharAt), Integer.valueOf(i), str2, str));
                }
            }
            return;
        }
        StringBuilder sb = new StringBuilder("value for name ");
        sb.append(str2);
        sb.append(" == null");
        throw new NullPointerException(sb.toString());
    }
}
