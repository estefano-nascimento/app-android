package com.tencent.cloud.ai.network.okhttp3;

import com.tencent.cloud.ai.network.okhttp3.r;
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

/* JADX INFO: loaded from: classes10.dex */
public final class Dispatcher {
    public static final /* synthetic */ boolean ColorUtilsCompanion = true;

    @Nullable
    public ExecutorService ColorUtils;

    @Nullable
    public Runnable IsEnabledMessageCompanion;
    public int IsEnabledMessage = 64;
    public int FlutterError = 5;
    public final Deque<r.a> WakelockPlusApi = new ArrayDeque();
    public final Deque<r.a> WakelockPlusApiCompanion = new ArrayDeque();
    public final Deque<r> ToggleMessageCompanion = new ArrayDeque();

    private int IsEnabledMessage() {
        int size;
        int size2;
        synchronized (this) {
            size = this.WakelockPlusApiCompanion.size();
            size2 = this.ToggleMessageCompanion.size();
        }
        return size + size2;
    }

    private ExecutorService IsEnabledMessageCompanion() {
        ExecutorService executorService;
        synchronized (this) {
            if (this.ColorUtils == null) {
                this.ColorUtils = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessage("OkHttp Dispatcher", false));
            }
            executorService = this.ColorUtils;
        }
        return executorService;
    }

    private boolean ColorUtilsCompanion() {
        int i;
        boolean z;
        if (!ColorUtilsCompanion && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator<r.a> it = this.WakelockPlusApi.iterator();
            while (it.hasNext()) {
                r.a next = it.next();
                if (this.WakelockPlusApiCompanion.size() >= this.IsEnabledMessage) {
                    break;
                }
                if (next.IsEnabledMessage.get() < this.FlutterError) {
                    it.remove();
                    next.IsEnabledMessage.incrementAndGet();
                    arrayList.add(next);
                    this.WakelockPlusApiCompanion.add(next);
                }
            }
            z = IsEnabledMessage() > 0;
        }
        int size = arrayList.size();
        for (i = 0; i < size; i++) {
            r.a aVar = (r.a) arrayList.get(i);
            ExecutorService executorServiceIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            if (!r.a.FlutterError && Thread.holdsLock(aVar.ColorUtils.FlutterError.ColorUtilsCompanion)) {
                throw new AssertionError();
            }
            try {
                try {
                    executorServiceIsEnabledMessageCompanion.execute(aVar);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    aVar.ColorUtils.IsEnabledMessage.FlutterError(interruptedIOException);
                    Callback callback = aVar.ColorUtilsCompanion;
                    r rVar = aVar.ColorUtils;
                    callback.IsEnabledMessage(interruptedIOException);
                    Dispatcher dispatcher = aVar.ColorUtils.FlutterError.ColorUtilsCompanion;
                    aVar.IsEnabledMessage.decrementAndGet();
                    dispatcher.ColorUtils(dispatcher.WakelockPlusApiCompanion, aVar);
                }
            } catch (Throwable th) {
                Dispatcher dispatcher2 = aVar.ColorUtils.FlutterError.ColorUtilsCompanion;
                aVar.IsEnabledMessage.decrementAndGet();
                dispatcher2.ColorUtils(dispatcher2.WakelockPlusApiCompanion, aVar);
                throw th;
            }
        }
        return z;
    }

    public final <T> void ColorUtils(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (!deque.remove(t)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnable = this.IsEnabledMessageCompanion;
        }
        if (ColorUtilsCompanion() || runnable == null) {
            return;
        }
        runnable.run();
    }
}
