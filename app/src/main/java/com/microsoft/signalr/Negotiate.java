package com.microsoft.signalr;

/* JADX INFO: loaded from: classes5.dex */
class Negotiate {
    Negotiate() {
    }

    public static String resolveNegotiateUrl(String str, int i) {
        int iIndexOf = str.indexOf(63);
        String strSubstring = iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
        if (strSubstring.charAt(strSubstring.length() - 1) != '/') {
            StringBuilder sb = new StringBuilder();
            sb.append(strSubstring);
            sb.append("/");
            strSubstring = sb.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strSubstring);
        sb2.append("negotiate");
        String string = sb2.toString();
        if (iIndexOf > 0) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append(str.substring(iIndexOf));
            string = sb3.toString();
        }
        if (str.contains("negotiateVersion")) {
            return string;
        }
        StringBuilder sb4 = new StringBuilder("negotiateVersion=");
        sb4.append(i);
        return Utils.appendQueryString(string, sb4.toString());
    }
}
