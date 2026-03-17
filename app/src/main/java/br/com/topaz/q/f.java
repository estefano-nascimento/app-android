package br.com.topaz.q;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class f implements d {
    @Override // br.com.topaz.q.d
    public String a() {
        return b();
    }

    private String b() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i = 0; i < 10; i++) {
            if (new File(strArr[i]).exists()) {
                return "true";
            }
        }
        return "false";
    }
}
