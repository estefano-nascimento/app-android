package com.tencent.could.huiyansdk.utils;

import com.tencent.could.huiyansdk.manager.e;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class j {
    public ThreadPoolExecutor a;

    public static final class a {
        public static final j a = new j();
    }

    public j() {
        a();
    }

    public final void a() {
        this.a = new ThreadPoolExecutor(8, 64, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
    }

    public void a(Runnable runnable) {
        if (this.a.isShutdown()) {
            e.a.a.a(2, "ThreadPoolUtil", "thread pool is ready shutdown!");
        } else {
            this.a.execute(runnable);
        }
    }
}
