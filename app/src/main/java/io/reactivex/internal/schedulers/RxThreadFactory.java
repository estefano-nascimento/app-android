package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public final class RxThreadFactory extends AtomicLong implements ThreadFactory {
    final boolean FlutterError;
    final String IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public RxThreadFactory(String str) {
        this(str, 5, false);
    }

    public RxThreadFactory(String str, int i) {
        this(str, i, false);
    }

    public RxThreadFactory(String str, int i, boolean z) {
        this.IsEnabledMessage = str;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        StringBuilder sb = new StringBuilder(this.IsEnabledMessage);
        sb.append('-');
        sb.append(incrementAndGet());
        String string = sb.toString();
        Thread rxCustomThread = this.FlutterError ? new RxCustomThread(runnable, string) : new Thread(runnable, string);
        rxCustomThread.setPriority(this.IsEnabledMessageCompanion);
        rxCustomThread.setDaemon(true);
        return rxCustomThread;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public final String toString() {
        StringBuilder sb = new StringBuilder("RxThreadFactory[");
        sb.append(this.IsEnabledMessage);
        sb.append("]");
        return sb.toString();
    }

    static final class RxCustomThread extends Thread implements NonBlockingThread {
        RxCustomThread(Runnable runnable, String str) {
            super(runnable, str);
        }
    }
}
