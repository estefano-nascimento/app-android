package com.tencent.turingcam;

import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class hxUS9 {

    public static class spXPg {
        public int a;
        public int b;
        public int c;
        public String d;
        public int e;

        public spXPg(int i, int i2, String str, int i3, int i4) {
            this.a = i;
            this.b = i2;
            this.d = str;
            this.c = i3;
            this.e = i4;
        }

        public String toString() {
            String str = String.format("% 6d", Integer.valueOf(this.a));
            String str2 = String.format("% 6d", Integer.valueOf(this.b));
            String str3 = String.format("% 6d", Integer.valueOf(this.c));
            StringBuilder sb = new StringBuilder("");
            sb.append(str);
            sb.append("    ");
            sb.append(str2);
            sb.append("    ");
            sb.append(str3);
            sb.append("    ");
            sb.append(this.d);
            return sb.toString();
        }
    }

    public static String a(int i) {
        byte[] bArrA;
        try {
            byte[] bArrA2 = SkEpO.a(String.format(Locale.SIMPLIFIED_CHINESE, "/proc/%d/cmdline", Integer.valueOf(i)), 100);
            String str = bArrA2 != null ? new String(bArrA2, 0, a(bArrA2, 0, (char) 0)) : "";
            if (!TextUtils.isEmpty(str) || (bArrA = SkEpO.a(String.format(Locale.SIMPLIFIED_CHINESE, "/proc/%d/status", Integer.valueOf(i)), ServerConfiguration.DEFAULT_MAX_BEACON_SIZE_KB_SAAS)) == null) {
                return str;
            }
            int iA = a(bArrA, 7, '\n');
            return iA == 0 ? "" : new String(bArrA, 6, iA - 6);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static spXPg b(int i) {
        String strA;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        try {
            strA = a(i);
            try {
                String str2 = i != -1 ? new String(SkEpO.a(String.format(Locale.SIMPLIFIED_CHINESE, "/proc/%d/status", Integer.valueOf(i)))) : new String(SkEpO.a(String.format(Locale.SIMPLIFIED_CHINESE, "/proc/self/status", new Object[0])));
                HashMap map = new HashMap();
                for (String str3 : str2.split(Global.NEWLINE)) {
                    String[] strArrSplit = str3.split(Global.COLON);
                    if (strArrSplit.length >= 2) {
                        map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                    }
                }
                i2 = Integer.parseInt((String) map.get("PPid"));
                try {
                    i3 = Integer.parseInt(((String) map.get("Uid")).split("\\s+")[0]);
                    try {
                        str = strA;
                        i5 = i2;
                        i6 = i3;
                        i4 = Integer.parseInt((String) map.get("TracerPid"));
                    } catch (Throwable unused) {
                        i4 = -1;
                        str = strA;
                        i5 = i2;
                        i6 = i3;
                    }
                } catch (Throwable unused2) {
                    i3 = -1;
                }
            } catch (Throwable unused3) {
                i2 = -1;
                i3 = -1;
                i4 = -1;
                str = strA;
                i5 = i2;
                i6 = i3;
                return str != null ? null : null;
            }
        } catch (Throwable unused4) {
            strA = null;
        }
        if (str != null || i5 == -1 || i6 == -1) {
            return null;
        }
        return new spXPg(i, i5, str, i6, i4);
    }

    public static int a(byte[] bArr, int i, char c) {
        int i2;
        int i3 = i - 1;
        while (true) {
            i2 = i3 + 1;
            if (i3 >= bArr.length) {
                return 0;
            }
            if (i2 == bArr.length || bArr[i2] == c) {
                break;
            }
            i3 = i2;
        }
        return i2;
    }
}
