package com.tencent.turingface.sdk.mfa_pri;

import android.content.Context;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import com.google.android.material.timepicker.TimeModel;
import com.tencent.turingcam.KKOXW;
import com.tencent.turingcam.yMdp8;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class SWw7W {
    public static final String a;
    public static String b;
    public static String c;

    static {
        StringBuilder sbA = yMdp8.a("turingfd_shark_");
        sbA.append(KKOXW.a);
        sbA.append(Global.UNDERSCORE);
        sbA.append("mfa_pri");
        a = sbA.toString();
        b = "";
        c = "";
    }

    public static String a(Context context) {
        char cCharAt;
        String string = "";
        if (!TextUtils.isEmpty(c)) {
            return c;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(a);
            string = context.getSharedPreferences(sb.toString(), 0).getString("g", "");
        } catch (Throwable unused) {
        }
        if (!TextUtils.isEmpty(string)) {
            c = string;
            return string;
        }
        StringBuilder sb2 = new StringBuilder("03");
        sb2.append(String.format(Locale.SIMPLIFIED_CHINESE, TimeModel.ZERO_LEADING_NUMBER_FORMAT, 2));
        String str = String.format(Locale.SIMPLIFIED_CHINESE, "%04d", 92);
        sb2.append(str.substring(str.length() - 2));
        sb2.append(new SimpleDateFormat("yyMMddHHmmss", Locale.getDefault()).format(new Date()));
        if (str.length() > 2) {
            sb2.append(str.substring(0, 2));
        } else {
            sb2.append("00");
        }
        sb2.append(String.format(Locale.SIMPLIFIED_CHINESE, "%010d", Long.valueOf((long) (Math.random() * 1.0E10d))));
        sb2.append((char) ((Math.random() % 10.0d) + 48.0d));
        String string2 = sb2.toString();
        int length = string2.length() - 1;
        int i = 0;
        while (true) {
            cCharAt = '0';
            if (length > 0) {
                char cCharAt2 = string2.charAt(length);
                if (cCharAt2 < '0' || cCharAt2 > '9') {
                    break;
                }
                int i2 = (cCharAt2 - '0') * 2;
                if (i2 > 9) {
                    i2 -= 9;
                }
                i += i2;
                length -= 2;
            } else {
                int length2 = string2.length() - 2;
                int i3 = 0;
                while (true) {
                    if (length2 < 0) {
                        cCharAt = String.valueOf((10 - ((i + i3) % 10)) % 10).charAt(0);
                        break;
                    }
                    char cCharAt3 = string2.charAt(length2);
                    if (cCharAt3 < '0' || cCharAt3 > '9') {
                        break;
                    }
                    i3 += cCharAt3 - '0';
                    length2 -= 2;
                }
            }
        }
        sb2.append(cCharAt);
        a(context, sb2.toString());
        return c;
    }

    public static void a(Context context, String str) {
        try {
            c = str;
            StringBuilder sb = new StringBuilder();
            sb.append(b);
            sb.append(a);
            context.getSharedPreferences(sb.toString(), 0).edit().putString("g", str).commit();
        } catch (Throwable unused) {
        }
    }
}
