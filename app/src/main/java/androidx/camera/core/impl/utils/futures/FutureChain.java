package androidx.camera.core.impl.utils.futures;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes6.dex */
public class FutureChain<V> implements ListenableFuture<V> {
    CallbackToFutureAdapter.Completer<V> ColorUtilsCompanion;
    private final ListenableFuture<V> FlutterError;

    public static <V> FutureChain<V> IsEnabledMessageCompanion(ListenableFuture<V> listenableFuture) {
        return listenableFuture instanceof FutureChain ? (FutureChain) listenableFuture : new FutureChain<>(listenableFuture);
    }

    private FutureChain(ListenableFuture<V> listenableFuture) {
        this.FlutterError = (ListenableFuture) Preconditions.IsEnabledMessage(listenableFuture);
    }

    FutureChain() {
        this.FlutterError = CallbackToFutureAdapter.FlutterError(new CallbackToFutureAdapter.Resolver<V>() { // from class: androidx.camera.core.impl.utils.futures.FutureChain.1
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public Object attachCompleter(CallbackToFutureAdapter.Completer<V> completer) {
                Preconditions.IsEnabledMessage(FutureChain.this.ColorUtilsCompanion == null, "The result can only set once!");
                FutureChain.this.ColorUtilsCompanion = completer;
                StringBuilder sb = new StringBuilder("FutureChain[");
                sb.append(FutureChain.this);
                sb.append("]");
                return sb.toString();
            }
        });
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public void addListener(Runnable runnable, Executor executor) {
        this.FlutterError.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        return this.FlutterError.cancel(z);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.FlutterError.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.FlutterError.isDone();
    }

    @Override // java.util.concurrent.Future
    public V get() throws ExecutionException, InterruptedException {
        return this.FlutterError.get();
    }

    @Override // java.util.concurrent.Future
    public V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return this.FlutterError.get(j, timeUnit);
    }
}
