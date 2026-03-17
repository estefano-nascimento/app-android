package androidx.camera.core.impl.utils.futures;

import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
class ChainingListenableFuture<I, O> extends FutureChain<O> implements Runnable {
    private ListenableFuture<? extends I> ColorUtils;
    private AsyncFunction<? super I, ? extends O> FlutterError;
    volatile ListenableFuture<? extends O> IsEnabledMessageCompanion;
    private final BlockingQueue<Boolean> IsEnabledMessage = new LinkedBlockingQueue(1);
    private final CountDownLatch ToggleMessageCompanion = new CountDownLatch(1);

    ChainingListenableFuture(AsyncFunction<? super I, ? extends O> asyncFunction, ListenableFuture<? extends I> listenableFuture) {
        this.FlutterError = (AsyncFunction) Preconditions.IsEnabledMessage(asyncFunction);
        this.ColorUtils = (ListenableFuture) Preconditions.IsEnabledMessage(listenableFuture);
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain, java.util.concurrent.Future
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            ListenableFuture<? extends I> listenableFuture = this.ColorUtils;
            if (listenableFuture != null) {
                listenableFuture.get();
            }
            this.ToggleMessageCompanion.await();
            ListenableFuture<? extends O> listenableFuture2 = this.IsEnabledMessageCompanion;
            if (listenableFuture2 != null) {
                listenableFuture2.get();
            }
        }
        return (O) super.get();
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain, java.util.concurrent.Future
    public O get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            if (timeUnit != TimeUnit.NANOSECONDS) {
                j = TimeUnit.NANOSECONDS.convert(j, timeUnit);
                timeUnit = TimeUnit.NANOSECONDS;
            }
            ListenableFuture<? extends I> listenableFuture = this.ColorUtils;
            if (listenableFuture != null) {
                long jNanoTime = System.nanoTime();
                listenableFuture.get(j, timeUnit);
                j -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (!this.ToggleMessageCompanion.await(j, timeUnit)) {
                throw new TimeoutException();
            }
            j -= Math.max(0L, System.nanoTime() - jNanoTime2);
            ListenableFuture<? extends O> listenableFuture2 = this.IsEnabledMessageCompanion;
            if (listenableFuture2 != null) {
                listenableFuture2.get(j, timeUnit);
            }
        }
        return (O) super.get(j, timeUnit);
    }

    @Override // androidx.camera.core.impl.utils.futures.FutureChain, java.util.concurrent.Future
    public boolean cancel(boolean z) {
        boolean z2 = false;
        if (!super.cancel(z)) {
            return false;
        }
        while (true) {
            try {
                this.IsEnabledMessage.put(Boolean.valueOf(z));
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        ListenableFuture<? extends I> listenableFuture = this.ColorUtils;
        if (listenableFuture != null) {
            listenableFuture.cancel(z);
        }
        ListenableFuture<? extends O> listenableFuture2 = this.IsEnabledMessageCompanion;
        if (listenableFuture2 != null) {
            listenableFuture2.cancel(z);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        CountDownLatch countDownLatch;
        ListenableFuture<? extends O> listenableFutureIsEnabledMessage;
        try {
        } catch (Exception e) {
            CallbackToFutureAdapter.Completer<V> completer = this.ColorUtilsCompanion;
            if (completer != 0) {
                completer.FlutterError(e);
            }
        }
        try {
            try {
                try {
                    try {
                        listenableFutureIsEnabledMessage = this.FlutterError.IsEnabledMessage(Futures.ColorUtilsCompanion((Future) this.ColorUtils));
                        this.IsEnabledMessageCompanion = listenableFutureIsEnabledMessage;
                    } catch (CancellationException unused) {
                        cancel(false);
                    } catch (ExecutionException e2) {
                        Throwable cause = e2.getCause();
                        CallbackToFutureAdapter.Completer<V> completer2 = this.ColorUtilsCompanion;
                        if (completer2 != 0) {
                            completer2.FlutterError(cause);
                        }
                    }
                } catch (UndeclaredThrowableException e3) {
                    Throwable cause2 = e3.getCause();
                    CallbackToFutureAdapter.Completer<V> completer3 = this.ColorUtilsCompanion;
                    if (completer3 != 0) {
                        completer3.FlutterError(cause2);
                    }
                }
            } catch (Error e4) {
                CallbackToFutureAdapter.Completer<V> completer4 = this.ColorUtilsCompanion;
                if (completer4 != 0) {
                    completer4.FlutterError(e4);
                }
            }
            if (isCancelled()) {
                listenableFutureIsEnabledMessage.cancel(((Boolean) ColorUtilsCompanion(this.IsEnabledMessage)).booleanValue());
                this.IsEnabledMessageCompanion = null;
                this.FlutterError = null;
                this.ColorUtils = null;
                countDownLatch = this.ToggleMessageCompanion;
                countDownLatch.countDown();
            }
            listenableFutureIsEnabledMessage.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.ChainingListenableFuture.1
                final /* synthetic */ ListenableFuture IsEnabledMessage;

                AnonymousClass1(ListenableFuture listenableFutureIsEnabledMessage2) {
                    listenableFuture = listenableFutureIsEnabledMessage2;
                }

                /* JADX WARN: Type inference incomplete: some casts might be missing */
                @Override // java.lang.Runnable
                public void run() {
                    ChainingListenableFuture chainingListenableFuture;
                    try {
                        try {
                            try {
                                ChainingListenableFuture chainingListenableFuture2 = ChainingListenableFuture.this;
                                Object objColorUtilsCompanion = Futures.ColorUtilsCompanion((Future<Object>) listenableFuture);
                                CallbackToFutureAdapter.Completer<V> completer5 = chainingListenableFuture2.ColorUtilsCompanion;
                                if (completer5 != 0) {
                                    completer5.FlutterError((V) objColorUtilsCompanion);
                                }
                            } catch (CancellationException unused2) {
                                ChainingListenableFuture.this.cancel(false);
                                chainingListenableFuture = ChainingListenableFuture.this;
                            }
                        } catch (ExecutionException e5) {
                            ChainingListenableFuture chainingListenableFuture3 = ChainingListenableFuture.this;
                            Throwable cause3 = e5.getCause();
                            CallbackToFutureAdapter.Completer<V> completer6 = chainingListenableFuture3.ColorUtilsCompanion;
                            if (completer6 != 0) {
                                completer6.FlutterError(cause3);
                            }
                        }
                        chainingListenableFuture = ChainingListenableFuture.this;
                        chainingListenableFuture.IsEnabledMessageCompanion = null;
                    } catch (Throwable th) {
                        ChainingListenableFuture.this.IsEnabledMessageCompanion = null;
                        throw th;
                    }
                }
            }, CameraXExecutors.FlutterError());
            this.FlutterError = null;
            this.ColorUtils = null;
            countDownLatch = this.ToggleMessageCompanion;
            countDownLatch.countDown();
        } catch (Throwable th) {
            this.FlutterError = null;
            this.ColorUtils = null;
            this.ToggleMessageCompanion.countDown();
            throw th;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.core.impl.utils.futures.ChainingListenableFuture$1 */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ ListenableFuture IsEnabledMessage;

        AnonymousClass1(ListenableFuture listenableFutureIsEnabledMessage2) {
            listenableFuture = listenableFutureIsEnabledMessage2;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public void run() {
            ChainingListenableFuture chainingListenableFuture;
            try {
                try {
                    try {
                        ChainingListenableFuture chainingListenableFuture2 = ChainingListenableFuture.this;
                        Object objColorUtilsCompanion = Futures.ColorUtilsCompanion((Future<Object>) listenableFuture);
                        CallbackToFutureAdapter.Completer<V> completer5 = chainingListenableFuture2.ColorUtilsCompanion;
                        if (completer5 != 0) {
                            completer5.FlutterError((V) objColorUtilsCompanion);
                        }
                    } catch (CancellationException unused2) {
                        ChainingListenableFuture.this.cancel(false);
                        chainingListenableFuture = ChainingListenableFuture.this;
                    }
                } catch (ExecutionException e5) {
                    ChainingListenableFuture chainingListenableFuture3 = ChainingListenableFuture.this;
                    Throwable cause3 = e5.getCause();
                    CallbackToFutureAdapter.Completer<V> completer6 = chainingListenableFuture3.ColorUtilsCompanion;
                    if (completer6 != 0) {
                        completer6.FlutterError(cause3);
                    }
                }
                chainingListenableFuture = ChainingListenableFuture.this;
                chainingListenableFuture.IsEnabledMessageCompanion = null;
            } catch (Throwable th) {
                ChainingListenableFuture.this.IsEnabledMessageCompanion = null;
                throw th;
            }
        }
    }

    private static <E> E ColorUtilsCompanion(BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return eTake;
    }
}
