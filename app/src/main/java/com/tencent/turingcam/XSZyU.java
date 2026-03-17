package com.tencent.turingcam;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Handler;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes10.dex */
public class XSZyU {
    public static int a(Context context) {
        boolean z;
        boolean z2;
        String str;
        String[] strArrSplit;
        Context context2;
        PackageInfo packageInfo;
        boolean z3 = true;
        if (context.getPackageManager() != null) {
            String strA = IJMwu.a(IJMwu.l);
            try {
                if (!TextUtils.isEmpty(strA)) {
                    synchronized (arWPM.class) {
                        context2 = arWPM.a;
                    }
                    if (context2 != null && (packageInfo = context2.getPackageManager().getPackageInfo(strA, 0)) != null && strA.equals(packageInfo.packageName)) {
                        z = true;
                    }
                }
            } catch (Throwable unused) {
            }
            z = false;
        } else {
            z = false;
        }
        int iA = hajYm.a(0, z, 0);
        try {
            str = new String(SkEpO.a(IJMwu.a(IJMwu.n)));
        } catch (Throwable unused2) {
        }
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split("\\n")) == null || strArrSplit.length == 0) {
            z2 = false;
        } else {
            String packageName = context.getPackageName();
            for (String str2 : strArrSplit) {
                if (a(packageName, str2)) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
        }
        int iA2 = hajYm.a(iA, z2, 1);
        Object obj = new Object();
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        atomicReference.set(Boolean.FALSE);
        new Handler(context.getMainLooper()).post(new Iioec(atomicBoolean, atomicReference, obj));
        synchronized (obj) {
            try {
                obj.wait(100L);
            } catch (InterruptedException unused3) {
            }
        }
        atomicBoolean.set(true);
        int iA3 = hajYm.a(iA2, ((Boolean) atomicReference.get()).booleanValue(), 2);
        try {
            ClassLoader.getSystemClassLoader().loadClass(IJMwu.a(IJMwu.F0));
        } catch (Throwable unused4) {
            z3 = false;
        }
        return hajYm.a(iA3, z3, 3);
    }

    public static boolean a(String str, String str2) {
        int iIndexOf;
        if (str2 == null || (iIndexOf = str2.indexOf(47)) == -1) {
            return false;
        }
        String strTrim = str2.substring(iIndexOf).trim();
        if (!strTrim.startsWith("/data/")) {
            return false;
        }
        StringBuilder sb = new StringBuilder("/data/data/");
        sb.append(str);
        sb.append("/");
        if (strTrim.startsWith(sb.toString())) {
            return false;
        }
        boolean zEndsWith = strTrim.endsWith(".so");
        return (zEndsWith || (!zEndsWith && strTrim.endsWith(".jar"))) && str2.contains(IJMwu.a(IJMwu.m));
    }
}
