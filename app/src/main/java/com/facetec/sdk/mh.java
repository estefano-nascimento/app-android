package com.facetec.sdk;

import com.facetec.sdk.mz;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class mh {
    private static /* synthetic */ boolean j = true;

    @Nullable
    private ExecutorService d;

    @Nullable
    private Runnable e;
    public int b = 64;
    private int a = 5;
    final Deque<mz.a> c = new ArrayDeque();
    private final Deque<mz.a> f = new ArrayDeque();
    private final Deque<mz> h = new ArrayDeque();

    private ExecutorService b() {
        ExecutorService executorService;
        synchronized (this) {
            if (this.d == null) {
                this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), nh.c("OkHttp Dispatcher", false));
            }
            executorService = this.d;
        }
        return executorService;
    }

    public final boolean a() {
        int i;
        boolean z;
        if (!j && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<mz.a> it = this.c.iterator();
            while (true) {
                i = 0;
                if (!it.hasNext()) {
                    break;
                }
                mz.a next = it.next();
                if (this.f.size() >= this.b) {
                    break;
                }
                for (mz.a aVar : this.f) {
                    if (!mz.this.g && aVar.b().equals(next.b())) {
                        i++;
                    }
                }
                if (i < this.a) {
                    it.remove();
                    arrayList.add(next);
                    this.f.add(next);
                }
            }
            z = c() > 0;
        }
        int size = arrayList.size();
        while (i < size) {
            mz.a aVar2 = (mz.a) arrayList.get(i);
            ExecutorService executorServiceB = b();
            if (!mz.a.c && Thread.holdsLock(mz.this.a.m())) {
                throw new AssertionError();
            }
            try {
                try {
                    executorServiceB.execute(aVar2);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    mo unused = mz.this.b;
                    mz mzVar = mz.this;
                    mg mgVar = aVar2.a;
                    mz mzVar2 = mz.this;
                    mgVar.c(interruptedIOException);
                    mz.this.a.m().c(aVar2);
                }
                i++;
            } catch (Throwable th) {
                mz.this.a.m().c(aVar2);
                throw th;
            }
        }
        return z;
    }

    final void c(mz.a aVar) {
        d(this.f, aVar);
    }

    private <T> void d(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.e;
        }
        if (a() || runnable == null) {
            return;
        }
        runnable.run();
    }

    private int c() {
        int size;
        int size2;
        synchronized (this) {
            size = this.f.size();
            size2 = this.h.size();
        }
        return size + size2;
    }
}
