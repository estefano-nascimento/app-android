package br.com.topaz.f1;

import com.dynatrace.android.agent.AdkSettings;

/* JADX INFO: loaded from: classes2.dex */
public class x {
    public static int a(String str, String str2) {
        StringBuilder sb;
        String strValueOf;
        StringBuilder sb2;
        String strValueOf2;
        int iA = a(str, '.', 0);
        int iA2 = a(str2, '.', 0);
        if (iA != iA2) {
            int iAbs = Math.abs(iA - iA2);
            if (iA > iA2) {
                for (int i = 1; i <= iAbs; i++) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(str2);
                    sb3.append(".0");
                    str2 = sb3.toString();
                }
            } else {
                for (int i2 = 1; i2 <= iAbs; i2++) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(str);
                    sb4.append(".0");
                    str = sb4.toString();
                }
            }
        }
        if (str.equals(str2)) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        while (strArrSplit2[3].length() < strArrSplit[3].length()) {
            strArrSplit2[3] = strArrSplit2[3].concat(AdkSettings.PLATFORM_TYPE_MOBILE);
        }
        for (int i3 = 0; i3 < strArrSplit.length; i3++) {
            String string = "";
            String string2 = "";
            for (char c : strArrSplit[i3].toCharArray()) {
                if (Character.isLetter(c)) {
                    int i4 = c - '`';
                    if (i4 < 10) {
                        sb2 = new StringBuilder();
                        sb2.append(string2);
                        StringBuilder sb5 = new StringBuilder(AdkSettings.PLATFORM_TYPE_MOBILE);
                        sb5.append(i4);
                        strValueOf2 = String.valueOf(sb5.toString());
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(string2);
                        strValueOf2 = String.valueOf(i4);
                    }
                } else {
                    sb2 = new StringBuilder();
                    sb2.append(string2);
                    strValueOf2 = String.valueOf(c);
                }
                sb2.append(strValueOf2);
                string2 = sb2.toString();
            }
            for (char c2 : strArrSplit2[i3].toCharArray()) {
                if (Character.isLetter(c2)) {
                    int i5 = c2 - '`';
                    sb = new StringBuilder();
                    sb.append(string);
                    if (i5 < 10) {
                        StringBuilder sb6 = new StringBuilder(AdkSettings.PLATFORM_TYPE_MOBILE);
                        sb6.append(i5);
                        strValueOf = String.valueOf(sb6.toString());
                    } else {
                        strValueOf = String.valueOf(i5);
                    }
                } else {
                    sb = new StringBuilder();
                    sb.append(string);
                    strValueOf = String.valueOf(c2);
                }
                sb.append(strValueOf);
                string = sb.toString();
            }
            StringBuilder sb7 = new StringBuilder("1");
            sb7.append(string2);
            strArrSplit[i3] = sb7.toString();
            StringBuilder sb8 = new StringBuilder("1");
            sb8.append(string);
            strArrSplit2[i3] = sb8.toString();
            int i6 = Integer.parseInt(strArrSplit[i3]);
            int i7 = Integer.parseInt(strArrSplit2[i3]);
            if (i6 != i7) {
                return i6 >= i7 ? 1 : 2;
            }
        }
        return 2;
    }

    private static int a(String str, char c, int i) {
        if (i >= str.length()) {
            return 0;
        }
        return (str.charAt(i) == c ? 1 : 0) + a(str, c, i + 1);
    }
}
