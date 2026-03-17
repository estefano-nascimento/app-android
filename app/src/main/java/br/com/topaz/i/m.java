package br.com.topaz.i;

import android.os.Process;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    public static long b() {
        return (System.currentTimeMillis() - SystemClock.elapsedRealtime()) / 1000;
    }

    public static boolean a(l lVar, u uVar) {
        return lVar != null && lVar.e() != null && lVar.f() == a() && lVar.e().longValue() == b() && System.currentTimeMillis() - lVar.a().longValue() < ((long) uVar.d());
    }

    public static int a() {
        return Process.myPid();
    }
}
