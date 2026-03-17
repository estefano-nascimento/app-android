package com.tencent.turingcam;

import com.tencent.turingface.sdk.mfa_pri.ITuringPkgProvider;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes10.dex */
public class ucT3w {
    public static final List<String> a = new ArrayList();

    public static List<String> a(ITuringPkgProvider iTuringPkgProvider) {
        List<String> list;
        List<String> pkgs;
        synchronized (ucT3w.class) {
            list = a;
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.isEmpty() && iTuringPkgProvider != null && (pkgs = iTuringPkgProvider.getPkgs()) != null && !pkgs.isEmpty()) {
                arrayList.addAll(pkgs);
            }
        }
        return list;
    }

    public static String a(Set<String> set) {
        StringBuilder sb = new StringBuilder();
        try {
            for (String str : set) {
                if (sb.length() > 0) {
                    sb.append("|");
                }
                sb.append(str);
            }
        } catch (Throwable unused) {
        }
        return sb.toString();
    }
}
