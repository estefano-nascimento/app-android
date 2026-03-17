package com.tencent.could.component.common.ai.log;

import com.tencent.could.component.common.ai.utils.SimplePool;

/* JADX INFO: loaded from: classes10.dex */
public class e {
    public SimplePool<d> a = new SimplePool<>(30, "LogInfoPool");

    public static final class a {
        public static final e a = new e();
    }

    public void a(d dVar) {
        dVar.a = 2;
        dVar.b = 0L;
        dVar.c = "";
        dVar.d = "";
        dVar.e = "";
        dVar.f = "";
        synchronized (e.class) {
            this.a.release(dVar);
        }
    }
}
