package com.tencent.turingcam;

import android.content.Context;
import com.dynatrace.android.agent.Global;
import com.tencent.turingcam.SkEpO;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class FxCVY {
    public static String a(Context context) {
        BufferedReader bufferedReader;
        int i;
        HashSet hashSet = new HashSet();
        try {
            String packageName = context.getPackageName();
            StringBuilder sb = new StringBuilder("^/data/user/\\d+/");
            sb.append(packageName);
            Pattern patternCompile = Pattern.compile(sb.toString());
            String str = context.getApplicationInfo().nativeLibraryDir;
            bufferedReader = new BufferedReader(new FileReader(IJMwu.a(IJMwu.n)));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    String strA = a(line, packageName, patternCompile, str);
                    if (strA != null) {
                        hashSet.add(strA);
                    }
                } catch (Throwable unused) {
                }
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        fenkF.a(bufferedReader);
        Pattern[] patternArrA = gELYz.a();
        Iterator it = hashSet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length = patternArrA.length;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (patternArrA[i].matcher(str2).find()) {
                    it.remove();
                    break;
                }
                i++;
            }
        }
        if (hashSet.size() <= 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            i++;
            sb2.append((String) it2.next());
            if (i >= 8) {
                break;
            }
            if (it2.hasNext()) {
                sb2.append(Global.UNDERSCORE);
            }
        }
        return sb2.toString();
    }

    public static String a() {
        try {
            File file = new File("/system/lib");
            if (file.canRead()) {
                for (File file2 : file.listFiles()) {
                    if (file2.getName().contains("rockchip")) {
                        return file2.getAbsolutePath();
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return "";
    }

    public static String a(String str, String str2, Pattern pattern, String str3) {
        int iIndexOf;
        String canonicalPath;
        boolean zEndsWith = str.endsWith(".so");
        boolean z = !zEndsWith && str.endsWith(".jar");
        if ((!zEndsWith && !z) || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        String strTrim = str.substring(iIndexOf).trim();
        if (!strTrim.startsWith("/data/")) {
            return null;
        }
        if (zEndsWith && str3 != null && strTrim.startsWith(str3)) {
            return null;
        }
        StringBuilder sb = new StringBuilder("/data/data/");
        sb.append(str2);
        sb.append("/");
        String string = sb.toString();
        if (strTrim.startsWith(string)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("/data/app/");
        sb2.append(str2);
        if (strTrim.startsWith(sb2.toString()) || pattern.matcher(strTrim).find()) {
            return null;
        }
        if (zEndsWith) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(string);
            sb3.append("lib");
            File file = new File(sb3.toString());
            HashMap<String, SkEpO.spXPg> map = SkEpO.a;
            try {
                canonicalPath = file.getCanonicalPath();
            } catch (IOException unused) {
                canonicalPath = null;
            }
            if (canonicalPath == null || strTrim.startsWith(canonicalPath)) {
                return null;
            }
        }
        return strTrim;
    }
}
