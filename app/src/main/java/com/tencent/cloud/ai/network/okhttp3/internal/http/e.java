package com.tencent.cloud.ai.network.okhttp3.internal.http;

import com.tencent.cloud.ai.network.okhttp3.q;
import java.net.ProtocolException;

/* JADX INFO: loaded from: classes10.dex */
public final class e {
    public final int ColorUtils;
    public final q FlutterError;
    public final String IsEnabledMessage;

    private e(q qVar, int i, String str) {
        this.FlutterError = qVar;
        this.ColorUtils = i;
        this.IsEnabledMessage = str;
    }

    public static e ColorUtilsCompanion(String str) throws ProtocolException {
        q qVar;
        int i;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                StringBuilder sb = new StringBuilder("Unexpected status line: ");
                sb.append(str);
                throw new ProtocolException(sb.toString());
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                qVar = q.HTTP_1_0;
            } else {
                if (iCharAt != 1) {
                    StringBuilder sb2 = new StringBuilder("Unexpected status line: ");
                    sb2.append(str);
                    throw new ProtocolException(sb2.toString());
                }
                qVar = q.HTTP_1_1;
            }
        } else {
            if (!str.startsWith("ICY ")) {
                StringBuilder sb3 = new StringBuilder("Unexpected status line: ");
                sb3.append(str);
                throw new ProtocolException(sb3.toString());
            }
            qVar = q.HTTP_1_0;
            i = 4;
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            StringBuilder sb4 = new StringBuilder("Unexpected status line: ");
            sb4.append(str);
            throw new ProtocolException(sb4.toString());
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    StringBuilder sb5 = new StringBuilder("Unexpected status line: ");
                    sb5.append(str);
                    throw new ProtocolException(sb5.toString());
                }
                strSubstring = str.substring(i + 4);
            }
            return new e(qVar, i3, strSubstring);
        } catch (NumberFormatException unused) {
            StringBuilder sb6 = new StringBuilder("Unexpected status line: ");
            sb6.append(str);
            throw new ProtocolException(sb6.toString());
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.FlutterError == q.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.ColorUtils);
        if (this.IsEnabledMessage != null) {
            sb.append(' ');
            sb.append(this.IsEnabledMessage);
        }
        return sb.toString();
    }
}
