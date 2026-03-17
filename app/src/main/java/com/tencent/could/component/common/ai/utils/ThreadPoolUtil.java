package com.tencent.could.component.common.ai.utils;

import android.os.Looper;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes10.dex */
public class ThreadPoolUtil {
    public ThreadPoolExecutor a;

    public static final class a {
        public static final ThreadPoolUtil a = new ThreadPoolUtil();
    }

    public ThreadPoolUtil() {
        a();
    }

    public static ThreadPoolUtil getInstance() {
        return a.a;
    }

    public final void a() {
        this.a = new ThreadPoolExecutor(8, 64, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadPoolExecutor.CallerRunsPolicy());
    }

    public void addWork(Runnable runnable) {
        if (this.a.isShutdown()) {
            return;
        }
        this.a.execute(runnable);
    }

    public void showDown() {
        if (this.a.isShutdown()) {
            return;
        }
        this.a.shutdown();
    }

    public void waitThreadTime() {
        if (Looper.getMainLooper().getThread().getId() == Thread.currentThread().getId()) {
            return;
        }
        try {
            Thread.sleep(500L);
        } catch (InterruptedException unused) {
        }
    }
}
