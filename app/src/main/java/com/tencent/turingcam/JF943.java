package com.tencent.turingcam;

import android.os.Process;
import android.text.TextUtils;
import com.dynatrace.android.agent.Global;
import com.tencent.turingcam.hxUS9;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class JF943 {
    public static final Set<String> a;
    public static final String[] b;
    public static final Set<String> c;

    static {
        HashSet hashSet = new HashSet();
        a = hashSet;
        b = new String[0];
        hashSet.add(IJMwu.a(IJMwu.M));
        hashSet.add(IJMwu.a(IJMwu.N));
        hashSet.add(IJMwu.a(IJMwu.O));
        hashSet.add(IJMwu.a(IJMwu.P));
        hashSet.add(IJMwu.a(IJMwu.Q));
        hashSet.add(IJMwu.a(IJMwu.R));
        hashSet.add(IJMwu.a(IJMwu.S));
        hashSet.add(IJMwu.a(IJMwu.T));
        hashSet.add(IJMwu.a(IJMwu.U));
        hashSet.add(IJMwu.a(IJMwu.V));
        hashSet.add(IJMwu.a(IJMwu.W));
        hashSet.add(IJMwu.a(IJMwu.X));
        HashSet hashSet2 = new HashSet();
        c = hashSet2;
        hashSet2.add(IJMwu.a(IJMwu.L));
    }

    public static List<di6n2> a() {
        hxUS9.spXPg spxpgB;
        ArrayList arrayList = new ArrayList();
        ArrayList<hxUS9.spXPg> arrayList2 = new ArrayList();
        String[] list = new File("/proc").list();
        if (list != null) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        char cCharAt = str.charAt(0);
                        if (cCharAt <= '9' && cCharAt >= '0' && (spxpgB = hxUS9.b(Integer.parseInt(str))) != null) {
                            arrayList2.add(spxpgB);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int iMyPid = Process.myPid();
        int i = 0;
        for (hxUS9.spXPg spxpg : arrayList2) {
            if (iMyPid == spxpg.a) {
                i = spxpg.e;
            }
        }
        if (i != 0 && iMyPid != i) {
            String str2 = "";
            for (hxUS9.spXPg spxpg2 : arrayList2) {
                if (i == spxpg2.a) {
                    str2 = spxpg2.d;
                }
            }
            if (!TextUtils.isEmpty(str2)) {
                di6n2 di6n2Var = new di6n2();
                StringBuilder sb = new StringBuilder();
                sb.append(Ckq8l.a);
                sb.append(Ckq8l.e);
                di6n2Var.a = sb.toString();
                di6n2Var.b = str2;
                arrayList3.add(di6n2Var);
            }
        }
        arrayList.addAll(arrayList3);
        StringBuilder sb2 = new StringBuilder();
        ArrayList arrayList4 = new ArrayList();
        for (hxUS9.spXPg spxpg3 : arrayList2) {
            Iterator it = ((HashSet) a).iterator();
            while (it.hasNext()) {
                if (spxpg3.d.contains((String) it.next())) {
                    sb2.append(spxpg3.d);
                    sb2.append(Global.UNDERSCORE);
                }
            }
        }
        String string = sb2.toString();
        if (!TextUtils.isEmpty(string)) {
            di6n2 di6n2Var2 = new di6n2();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(Ckq8l.a);
            sb3.append(Ckq8l.c);
            di6n2Var2.a = sb3.toString();
            di6n2Var2.b = string.substring(0, string.length() - 1);
            arrayList4.add(di6n2Var2);
        }
        arrayList.addAll(arrayList4);
        ArrayList arrayList5 = new ArrayList();
        StringBuilder sb4 = new StringBuilder();
        HashSet hashSet = new HashSet();
        int i2 = 0;
        for (hxUS9.spXPg spxpg4 : arrayList2) {
            if (spxpg4.c == 0 && spxpg4.d.startsWith("/") && !spxpg4.d.startsWith("/system") && !spxpg4.d.startsWith("/dev") && !spxpg4.d.startsWith("/sbin") && !spxpg4.d.startsWith("/init") && !spxpg4.d.startsWith("/vendor") && !spxpg4.d.startsWith("/bin") && !spxpg4.d.startsWith("/usr") && !spxpg4.d.contains("kinguser") && !spxpg4.d.endsWith("so")) {
                Iterator it2 = ((HashSet) a).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (spxpg4.d.contains((String) it2.next())) {
                            break;
                        }
                    } else {
                        Iterator it3 = ((HashSet) c).iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (spxpg4.d.contains((String) it3.next())) {
                                    break;
                                }
                            } else {
                                hashSet.add(spxpg4.d);
                                if (i2 >= 8) {
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                }
            }
        }
        if (hashSet.size() > 0) {
            Iterator it4 = hashSet.iterator();
            while (it4.hasNext()) {
                sb4.append((String) it4.next());
                sb4.append("%3B");
            }
            String string2 = sb4.toString();
            di6n2 di6n2Var3 = new di6n2();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(Ckq8l.a);
            sb5.append(Ckq8l.d);
            di6n2Var3.a = sb5.toString();
            di6n2Var3.b = string2.substring(0, string2.length() - 1);
            arrayList5.add(di6n2Var3);
        }
        arrayList.addAll(arrayList5);
        return arrayList;
    }

    public static String b() {
        StringBuffer stringBuffer = new StringBuffer();
        String strA = a(IJMwu.a(IJMwu.o0), IJMwu.a(IJMwu.C0), "v4");
        if (!TextUtils.isEmpty(strA)) {
            stringBuffer.append(strA);
        }
        String strA2 = a(IJMwu.a(IJMwu.p0), "(.{32}:.{3,4})\\s(.{32}:.{3,4})\\s(.{2})\\s.{8}:.{8}\\s.{2}:.{8}\\s.{8}\\s+(.{4,5})", "v6");
        if (!TextUtils.isEmpty(strA2)) {
            if (!TextUtils.isEmpty(strA)) {
                stringBuffer.append(Global.UNDERSCORE);
            }
            stringBuffer.append(strA2);
        }
        return stringBuffer.toString();
    }

    public static String a(String str, String str2, String str3) {
        String[] strArrSplit;
        String[] strArrSplit2;
        StringBuffer stringBuffer = new StringBuffer();
        try {
            String str4 = new String(SkEpO.a(str));
            if (TextUtils.isEmpty(str4) || (strArrSplit = str4.split(Global.NEWLINE)) == null || strArrSplit.length == 0) {
                strArrSplit = b;
            }
        } catch (Throwable unused) {
            strArrSplit = null;
        }
        if (strArrSplit == null) {
            StringBuilder sb = new StringBuilder();
            sb.append(str3);
            sb.append(";-1");
            stringBuffer.append(sb.toString());
            return stringBuffer.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        sb2.append(";0");
        stringBuffer.append(sb2.toString());
        new HashMap();
        HashMap map = new HashMap();
        Pattern patternCompile = Pattern.compile(str2);
        for (String str5 : strArrSplit) {
            Matcher matcher = patternCompile.matcher(str5);
            if (matcher.find()) {
                String strTrim = matcher.group(4).trim();
                if ("0A".equals(matcher.group(3)) && (strArrSplit2 = matcher.group(1).split(Global.COLON)) != null && strArrSplit2.length >= 2) {
                    map.put(strArrSplit2[1], strTrim);
                }
            }
        }
        if (!map.isEmpty()) {
            stringBuffer.append(Global.SEMICOLON);
            Iterator it = map.keySet().iterator();
            while (it.hasNext()) {
                String str6 = (String) it.next();
                stringBuffer.append((String) map.get(str6));
                stringBuffer.append(Global.COLON);
                stringBuffer.append(str6);
                if (it.hasNext()) {
                    stringBuffer.append(",");
                }
            }
        }
        return stringBuffer.toString();
    }
}
