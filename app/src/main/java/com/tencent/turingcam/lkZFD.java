package com.tencent.turingcam;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes10.dex */
public class lkZFD {
    public static final String d = IJMwu.a(IJMwu.b1);
    public static final long e = TimeUnit.HOURS.toMillis(32);
    public static final lkZFD f = new lkZFD();
    public volatile VoByK a = null;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ReentrantReadWriteLock c = new ReentrantReadWriteLock();

    public void a(VoByK voByK, boolean z) {
        this.c.writeLock().lock();
        if (z) {
            try {
                pZZwF pzzwf = new pZZwF(128);
                voByK.a(pzzwf);
                if (SkEpO.a(b("2"), WevD9.b(Amfcp.a(pzzwf.a()), WevD9.a()), true)) {
                    File file = new File(b("1"));
                    if (file.exists()) {
                        file.delete();
                    }
                }
            } finally {
                this.a = voByK;
                this.c.writeLock().unlock();
            }
        }
    }

    public final String b(String str) {
        Context context;
        synchronized (arWPM.class) {
            context = arWPM.a;
        }
        File dir = context.getDir("turingfd_pri", 0);
        if (dir == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dir.getAbsolutePath());
        String str2 = File.separator;
        sb.append(str2);
        sb.append("12");
        File file = new File(sb.toString());
        if (!file.exists() && !file.mkdirs()) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(file.getAbsolutePath());
        sb2.append(str2);
        sb2.append(KKOXW.a);
        sb2.append("_mfa_pri_");
        sb2.append(str);
        return sb2.toString();
    }

    public Set<String> c() {
        String strA = !d() ? IJMwu.a(IJMwu.i1) : a("p_l_h_l");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        Collections.addAll(hashSet, strA.split(","));
        return hashSet;
    }

    public final boolean d() {
        return b() != null;
    }

    public final VoByK b(String str, boolean z) {
        try {
            byte[] bArrA = SkEpO.a(str, true);
            if (bArrA == null) {
                return null;
            }
            if (z && ((bArrA = Amfcp.b(WevD9.a(bArrA, WevD9.a()))) == null || bArrA.length == 0)) {
                return null;
            }
            VoByK voByK = new VoByK();
            voByK.a(new tfWT8(bArrA));
            return voByK;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final String a(String str) {
        VoByK voByKB;
        Map<String, String> map;
        if (str == null || (voByKB = b()) == null || (map = voByKB.g) == null) {
            return null;
        }
        return map.get(str);
    }

    public VoByK b() {
        this.c.readLock().lock();
        try {
            if (this.b.get()) {
                return this.a;
            }
            synchronized (this.b) {
                if (this.b.get()) {
                    return this.a;
                }
                VoByK voByKB = b(b("2"), true);
                if (voByKB == null) {
                    voByKB = b(b("1"), false);
                }
                this.a = voByKB;
                this.b.set(true);
                return this.a;
            }
        } finally {
            this.c.readLock().unlock();
        }
    }

    public final boolean a(String str, boolean z) {
        String strA = a(str);
        if (strA == null) {
            return z;
        }
        try {
            return Integer.parseInt(strA) > 0;
        } catch (NumberFormatException unused) {
            return z;
        }
    }

    public String a() {
        String strA;
        if (!d()) {
            strA = IJMwu.a(IJMwu.h1);
        } else {
            strA = a("a_f_ok_c");
        }
        String strA2 = a("a_f_ok_s");
        HashSet<String> hashSet = new HashSet();
        if (!TextUtils.isEmpty(strA)) {
            for (String str : strA.split(",")) {
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
        }
        if (!TextUtils.isEmpty(strA2)) {
            XjdKN.a.b();
            synchronized (k7FCJ.class) {
            }
            if (FLlEM.a()) {
                for (String str2 : strA2.split(",")) {
                    if (!TextUtils.isEmpty(str2)) {
                        hashSet.add(str2);
                    }
                }
            }
        }
        if (hashSet.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : hashSet) {
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append(str3);
        }
        return sb.toString();
    }
}
