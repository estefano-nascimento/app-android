package com.facetec.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.dynatrace.android.agent.Global;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
final class cd {
    cd() {
    }

    static String e(String str) {
        int iNextInt = new Random().nextInt(8);
        int i = iNextInt + 2;
        String strReplace = UUID.randomUUID().toString().replace(Global.HYPHEN, "");
        StringBuilder sb = new StringBuilder();
        sb.append(strReplace.substring(0, 1));
        sb.append(i);
        sb.append(strReplace.substring(2));
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string.substring(0, i));
        sb2.append(str);
        sb2.append(string.substring(iNextInt + 3));
        return sb2.toString();
    }

    static String c(String str) {
        int iNextInt = new Random().nextInt(8);
        int i = iNextInt + 2;
        String strReplace = UUID.randomUUID().toString().replace(Global.HYPHEN, "");
        StringBuilder sb = new StringBuilder();
        sb.append(strReplace.substring(0, 1));
        sb.append(i);
        sb.append(strReplace.substring(2));
        String string = sb.toString();
        int length = (strReplace.length() - 1) - i;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string.substring(0, i));
        sb2.append(str.charAt(0));
        sb2.append(string.substring(iNextInt + 3));
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string2.substring(0, length));
        sb3.append(str.charAt(1));
        sb3.append(string2.substring(length + 1));
        return sb3.toString();
    }

    static boolean d(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            if (activeNetworkInfo.isConnected() & (activeNetworkInfo.getType() == 1)) {
                return true;
            }
        }
        return false;
    }
}
