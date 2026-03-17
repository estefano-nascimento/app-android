package com.tencent.turingcam;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Debug;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class jWEgB {
    public static final IyjbE<String> a = new IyjbE<>();

    public static int b(Context context) {
        Intent intentRegisterReceiver = null;
        try {
            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Throwable unused) {
        }
        if (intentRegisterReceiver == null) {
            return 0;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        if (intExtra != 2 && intExtra != 5) {
            return 1;
        }
        int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", -1);
        if (intExtra2 == 2) {
            return 3;
        }
        return intExtra2 == 1 ? 2 : 0;
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static String c(Context context) {
        IyjbE<String> iyjbE;
        ?? r5;
        IyjbE<String> iyjbE2 = a;
        synchronized (iyjbE2) {
            String strA = iyjbE2.a();
            if (strA != null) {
                return strA;
            }
            StringBuilder sb = new StringBuilder();
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                sb.append(telephonyManager.getSimState());
                int i = Build.VERSION.SDK_INT;
                int phoneCount = telephonyManager.getPhoneCount();
                sb.append(",");
                sb.append(phoneCount);
                if (phoneCount > 1 && i >= 26) {
                    sb.append(",");
                    for (int i2 = 0; i2 < phoneCount; i2++) {
                        if (i2 > 0) {
                            sb.append(Global.SEMICOLON);
                        }
                        sb.append(telephonyManager.getSimState(i2));
                    }
                }
                String string = sb.toString();
                iyjbE = a;
                r5 = string;
            } catch (Throwable unused) {
                String string2 = sb.toString();
                iyjbE = a;
                r5 = string2;
            }
            synchronized (iyjbE) {
                if (r5 != 0) {
                    iyjbE.a = r5;
                    iyjbE.b = System.currentTimeMillis();
                    iyjbE.c = 0L;
                }
            }
            return r5;
        }
    }

    public static String e(Context context) {
        Map<String, Set<String>> map = eCoqw.a;
        ArrayList arrayList = new ArrayList();
        String packageName = context.getPackageName();
        if (!TextUtils.isEmpty(packageName)) {
            String strA = d5HOq.a(context, packageName);
            di6n2 di6n2Var = new di6n2();
            StringBuilder sb = new StringBuilder();
            sb.append(Ckq8l.a);
            sb.append(Ckq8l.b);
            di6n2Var.a = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(packageName);
            sb2.append(Global.UNDERSCORE);
            sb2.append(strA);
            di6n2Var.b = sb2.toString();
            arrayList.add(di6n2Var);
        }
        return arrayList.size() != 0 ? ((di6n2) arrayList.get(0)).b : "";
    }

    public static int a(Context context) {
        boolean z = false;
        int iA = hajYm.a(hajYm.a(0, Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0, 0), Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0) > 0, 1);
        try {
            if ((context.getApplicationInfo().flags & 2) > 0) {
                z = true;
            }
        } catch (Throwable unused) {
        }
        return hajYm.a(hajYm.a(iA, z, 2), Debug.isDebuggerConnected(), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.CharSequence, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int d(android.content.Context r4) {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 24
            r2 = 0
            if (r0 < r1) goto L8
            return r2
        L8:
            int[] r0 = com.tencent.turingcam.IJMwu.n0
            java.lang.String r0 = com.tencent.turingcam.IJMwu.a(r0)
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            java.util.HashMap<java.lang.String, com.tencent.turingcam.SkEpO$spXPg> r0 = com.tencent.turingcam.SkEpO.a
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L27
            java.io.FileReader r3 = new java.io.FileReader     // Catch: java.lang.Throwable -> L27
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L27
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L27
            java.lang.String r1 = r0.readLine()     // Catch: java.lang.Throwable -> L28
            r0.close()     // Catch: java.lang.Throwable -> L2f
            goto L2f
        L27:
            r0 = 0
        L28:
            java.lang.String r1 = ""
            if (r0 == 0) goto L2f
            r0.close()     // Catch: java.lang.Throwable -> L2f
        L2f:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L36
            return r2
        L36:
            java.lang.String r0 = "CONFIGURED"
            boolean r0 = r0.equals(r1)
            r3 = 3
            if (r0 == 0) goto L4e
            android.content.ContentResolver r4 = r4.getContentResolver()     // Catch: java.lang.Throwable -> L4d
            java.lang.String r0 = "adb_enabled"
            int r4 = android.provider.Settings.Secure.getInt(r4, r0, r2)     // Catch: java.lang.Throwable -> L4d
            if (r4 <= 0) goto L4d
            r4 = 1
            return r4
        L4d:
            return r3
        L4e:
            java.lang.String r4 = "DISCONNECTED"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L58
            r4 = 2
            return r4
        L58:
            java.lang.String r4 = "CONNECTED"
            boolean r4 = r4.equals(r1)
            if (r4 == 0) goto L61
            return r3
        L61:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingcam.jWEgB.d(android.content.Context):int");
    }

    public static String a() {
        for (di6n2 di6n2Var : (ArrayList) JF943.a()) {
            if (di6n2Var.a.contains(Ckq8l.c)) {
                return di6n2Var.b;
            }
        }
        return "";
    }

    public static String b() {
        for (di6n2 di6n2Var : (ArrayList) JF943.a()) {
            if (di6n2Var.a.contains(Ckq8l.d)) {
                return di6n2Var.b;
            }
        }
        return "";
    }

    public static String c() {
        Context context;
        StringBuilder sb = new StringBuilder();
        try {
            synchronized (arWPM.class) {
                context = arWPM.a;
            }
            Ykk0n ykk0nA = YmjBd.a(context);
            for (int i = 0; i < ykk0nA.a.a(); i++) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                Locale localeA = ykk0nA.a.a(i);
                if (localeA != null) {
                    sb.append(localeA.getLanguage());
                    sb.append(Global.HYPHEN);
                    sb.append(localeA.getCountry());
                }
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
