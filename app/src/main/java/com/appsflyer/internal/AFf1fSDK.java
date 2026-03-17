package com.appsflyer.internal;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;

/* JADX INFO: loaded from: classes4.dex */
public final class AFf1fSDK {
    private static int $10 = 0;
    private static int $11 = 1;
    private static int AFInAppEventParameterName = 0;
    private static char AFInAppEventType = 0;
    private static long AFKeystoreWrapper = 0;
    private static int valueOf = 0;
    private static int values = 1;

    public final AFh1nSDK AFInAppEventType(AFh1oSDK aFh1oSDK, String str, String str2, String str3) {
        int i = values + 97;
        int i2 = i % 128;
        AFInAppEventParameterName = i2;
        if (i % 2 != 0) {
            throw new ArithmeticException();
        }
        if (aFh1oSDK != null && str2 != null) {
            int i3 = i2 + 83;
            values = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
            if (str3 != null) {
                values = (i2 + 21) % 128;
                return AFInAppEventParameterName(aFh1oSDK, str, str2, str3);
            }
        }
        return new AFh1nSDK(false, AFh1kSDK.INTERNAL_ERROR);
    }

    private static String valueOf(String str, String str2, String str3, String str4, String str5) {
        AFInAppEventParameterName = (values + 21) % 128;
        String strAFInAppEventParameterName = AFb1lSDK.AFInAppEventParameterName(TextUtils.join("\u2063", new String[]{str2, str3, str4, str5, ""}), str);
        if (strAFInAppEventParameterName.length() < 12) {
            int i = AFInAppEventParameterName + 35;
            values = i % 128;
            if (i % 2 != 0) {
                return strAFInAppEventParameterName;
            }
            throw new ArithmeticException();
        }
        return strAFInAppEventParameterName.substring(0, 12);
    }

    private static AFh1nSDK AFInAppEventParameterName(AFh1oSDK aFh1oSDK, String str, String str2, String str3) {
        String string;
        if (str == null) {
            return new AFh1nSDK(aFh1oSDK.values == AFh1vSDK.DEFAULT, AFh1kSDK.NA);
        }
        Object[] objArr = new Object[1];
        a("\u0000\u0000\u0000\u0000", "穁쁄푋돛", View.getDefaultSize(0, 0), (char) Color.argb(0, 0, 0, 0), "妩ꦀ㖤䃎쪚嚅\uf0ec\uf80c磅虯讖외।놮\uf403劮蛰㧨\uf207⑈蠡졕ῳ袳쯂㡒遼ꤩ\udcad篽롱솧絈쌸슥跥\uf674⩜鑏乯û䥲罹咆윉型ｲ\u0ecf㎘櫨砫ﴜ蹁쎤፦뾽ꔋ拕婋椹\ue49c쬹⧏Ὃ", objArr);
        String strIntern = ((String) objArr[0]).intern();
        if (aFh1oSDK.values == AFh1vSDK.CUSTOM) {
            string = new StringBuilder(str2).reverse().toString();
        } else {
            string = "";
            str3 = strIntern;
        }
        boolean zEquals = valueOf(new StringBuilder(str3).reverse().toString(), aFh1oSDK.AFInAppEventType, EventMetricsAggregator.TECHNOLOGY_TYPE, "v1", string).equals(str);
        return new AFh1nSDK(zEquals, zEquals ? AFh1kSDK.SUCCESS : AFh1kSDK.FAILURE);
    }

    private static void a(String str, String str2, int i, char c, String str3, Object[] objArr) {
        char[] charArray;
        char[] charArray2;
        if (str3 != null) {
            int i2 = $11 + 91;
            $10 = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        if (str2 != null) {
            $11 = ($10 + 13) % 128;
            charArray2 = str2.toCharArray();
        } else {
            charArray2 = str2;
        }
        char[] cArr2 = charArray2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        AFj1sSDK aFj1sSDK = new AFj1sSDK();
        int length = cArr2.length;
        char[] cArr3 = new char[length];
        int length2 = charArray3.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(cArr2, 0, cArr3, 0, length);
        System.arraycopy(charArray3, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        aFj1sSDK.valueOf = 0;
        while (aFj1sSDK.valueOf < length3) {
            $11 = ($10 + 7) % 128;
            int i3 = (aFj1sSDK.valueOf + 2) % 4;
            int i4 = (aFj1sSDK.valueOf + 3) % 4;
            aFj1sSDK.AFInAppEventType = (char) (((cArr3[aFj1sSDK.valueOf % 4] * 32718) + cArr4[i3]) % 65535);
            cArr4[i4] = (char) (((cArr3[i4] * 32718) + cArr4[i3]) / 65535);
            cArr3[i4] = aFj1sSDK.AFInAppEventType;
            cArr5[aFj1sSDK.valueOf] = (char) (((((long) (cArr3[i4] ^ cArr[aFj1sSDK.valueOf])) ^ (AFKeystoreWrapper ^ 329889696698770515L)) ^ ((long) ((int) (((long) valueOf) ^ 329889696698770515L)))) ^ ((long) ((char) (((long) AFInAppEventType) ^ 329889696698770515L))));
            aFj1sSDK.valueOf++;
            $10 = ($11 + 1) % 128;
        }
        objArr[0] = new String(cArr5);
    }

    static void values() {
        valueOf = 1791665235;
        AFInAppEventType = (char) 8607;
        AFKeystoreWrapper = 329889696698770515L;
    }

    static {
        values();
        View.combineMeasuredStates(0, 0);
        Color.argb(0, 0, 0, 0);
        int i = AFInAppEventParameterName + 85;
        values = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
