package androidx.camera.core.impl.utils.futures;

import androidx.arch.core.util.Function;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.camera.core.impl.utils.futures.ImmediateFuture;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.concurrent.futures.ResolvableFuture;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes2.dex */
public final class Futures {
    private static final Function<?, ?> ColorUtils = new Function<Object, Object>() { // from class: androidx.camera.core.impl.utils.futures.Futures.2
        @Override // androidx.arch.core.util.Function
        public Object FlutterError(Object obj) {
            return obj;
        }
    };

    public static <V> ListenableFuture<V> ColorUtilsCompanion(V v) {
        if (v == null) {
            return ImmediateFuture.FlutterError();
        }
        return new ImmediateFuture.ImmediateSuccessfulFuture(v);
    }

    public static <V> ListenableFuture<V> ColorUtils(Throwable th) {
        return new ImmediateFuture.ImmediateFailedFuture(th);
    }

    public static <V> ScheduledFuture<V> IsEnabledMessageCompanion(Throwable th) {
        return new ImmediateFuture.ImmediateFailedScheduledFuture(th);
    }

    public static <I, O> ListenableFuture<O> ColorUtils(ListenableFuture<I> listenableFuture, AsyncFunction<? super I, ? extends O> asyncFunction, Executor executor) {
        ChainingListenableFuture chainingListenableFuture = new ChainingListenableFuture(asyncFunction, listenableFuture);
        listenableFuture.addListener(chainingListenableFuture, executor);
        return chainingListenableFuture;
    }

    public static <I, O> ListenableFuture<O> ColorUtils(ListenableFuture<I> listenableFuture, final Function<? super I, ? extends O> function, Executor executor) {
        Preconditions.IsEnabledMessage(function);
        ChainingListenableFuture chainingListenableFuture = new ChainingListenableFuture(new AsyncFunction<I, O>() { // from class: androidx.camera.core.impl.utils.futures.Futures.1
            @Override // androidx.camera.core.impl.utils.futures.AsyncFunction
            public final ListenableFuture<O> IsEnabledMessage(I i) {
                return Futures.ColorUtilsCompanion(function.FlutterError(i));
            }
        }, listenableFuture);
        listenableFuture.addListener(chainingListenableFuture, executor);
        return chainingListenableFuture;
    }

    public static <V> void FlutterError(ListenableFuture<V> listenableFuture, CallbackToFutureAdapter.Completer<V> completer) {
        IsEnabledMessage(true, listenableFuture, ColorUtils, completer, CameraXExecutors.FlutterError());
    }

    private static <I, O> void IsEnabledMessage(boolean z, final ListenableFuture<I> listenableFuture, final Function<? super I, ? extends O> function, final CallbackToFutureAdapter.Completer<O> completer, Executor executor) {
        Preconditions.IsEnabledMessage(listenableFuture);
        Preconditions.IsEnabledMessage(function);
        Preconditions.IsEnabledMessage(completer);
        Preconditions.IsEnabledMessage(executor);
        FutureCallback<I> futureCallback = new FutureCallback<I>() { // from class: androidx.camera.core.impl.utils.futures.Futures.3
            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void IsEnabledMessageCompanion(I i) {
                try {
                    completer.FlutterError(function.FlutterError(i));
                } catch (Throwable th) {
                    completer.FlutterError(th);
                }
            }

            @Override // androidx.camera.core.impl.utils.futures.FutureCallback
            public final void FlutterError(Throwable th) {
                completer.FlutterError(th);
            }
        };
        Preconditions.IsEnabledMessage(futureCallback);
        listenableFuture.addListener(new CallbackListener(listenableFuture, futureCallback), executor);
        if (z) {
            Runnable runnable = new Runnable() { // from class: androidx.camera.core.impl.utils.futures.Futures.4
                @Override // java.lang.Runnable
                public void run() {
                    listenableFuture.cancel(true);
                }
            };
            Executor executorFlutterError = CameraXExecutors.FlutterError();
            ResolvableFuture<Void> resolvableFuture = completer.IsEnabledMessage;
            if (resolvableFuture != null) {
                resolvableFuture.addListener(runnable, executorFlutterError);
            }
        }
    }

    public static <V> ListenableFuture<V> ColorUtils(final ListenableFuture<V> listenableFuture) {
        Preconditions.IsEnabledMessage(listenableFuture);
        return listenableFuture.isDone() ? listenableFuture : CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver() { // from class: androidx.camera.core.impl.utils.futures.Futures$$ExternalSyntheticLambda0
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object attachCompleter(CallbackToFutureAdapter.Completer completer) {
                return Futures.IsEnabledMessageCompanion(listenableFuture, completer);
            }
        });
    }

    static /* synthetic */ Object IsEnabledMessageCompanion(ListenableFuture listenableFuture, CallbackToFutureAdapter.Completer completer) throws Exception {
        IsEnabledMessage(false, listenableFuture, ColorUtils, completer, CameraXExecutors.FlutterError());
        StringBuilder sb = new StringBuilder("nonCancellationPropagating[");
        sb.append(listenableFuture);
        sb.append("]");
        return sb.toString();
    }

    public static <V> ListenableFuture<List<V>> FlutterError(Collection<? extends ListenableFuture<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), false, CameraXExecutors.FlutterError());
    }

    public static <V> ListenableFuture<List<V>> ColorUtilsCompanion(Collection<? extends ListenableFuture<? extends V>> collection) {
        return new ListFuture(new ArrayList(collection), true, CameraXExecutors.FlutterError());
    }

    public static <V> void ColorUtils(ListenableFuture<V> listenableFuture, FutureCallback<? super V> futureCallback, Executor executor) {
        Preconditions.IsEnabledMessage(futureCallback);
        listenableFuture.addListener(new CallbackListener(listenableFuture, futureCallback), executor);
    }

    static final class CallbackListener<V> implements Runnable {
        final FutureCallback<? super V> FlutterError;
        final Future<V> IsEnabledMessageCompanion;

        CallbackListener(Future<V> future, FutureCallback<? super V> futureCallback) {
            this.IsEnabledMessageCompanion = future;
            this.FlutterError = futureCallback;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.FlutterError.IsEnabledMessageCompanion(Futures.IsEnabledMessage(this.IsEnabledMessageCompanion));
            } catch (Error e) {
                e = e;
                this.FlutterError.FlutterError(e);
            } catch (RuntimeException e2) {
                e = e2;
                this.FlutterError.FlutterError(e);
            } catch (ExecutionException e3) {
                this.FlutterError.FlutterError(e3.getCause());
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(getClass().getSimpleName());
            sb.append(",");
            sb.append(this.FlutterError);
            return sb.toString();
        }
    }

    public static <V> V IsEnabledMessage(Future<V> future) throws ExecutionException {
        boolean zIsDone = future.isDone();
        StringBuilder sb = new StringBuilder("Future was expected to be done, ");
        sb.append(future);
        Preconditions.IsEnabledMessage(zIsDone, sb.toString());
        return (V) ColorUtilsCompanion((Future) future);
    }

    public static <V> V ColorUtilsCompanion(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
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
        return v;
    }

    private Futures() {
    }
}
