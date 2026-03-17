package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class CallbackToFutureAdapter {

    public interface Resolver<T> {
        Object attachCompleter(Completer<T> completer) throws Exception;
    }

    private CallbackToFutureAdapter() {
    }

    public static <T> ListenableFuture<T> FlutterError(Resolver<T> resolver) {
        Completer<T> completer = new Completer<>();
        SafeFuture<T> safeFuture = new SafeFuture<>(completer);
        completer.FlutterError = safeFuture;
        completer.ColorUtilsCompanion = resolver.getClass();
        try {
            Object objAttachCompleter = resolver.attachCompleter(completer);
            if (objAttachCompleter != null) {
                completer.ColorUtilsCompanion = objAttachCompleter;
            }
        } catch (Exception e) {
            safeFuture.IsEnabledMessageCompanion.setException(e);
        }
        return safeFuture;
    }

    public static final class SafeFuture<T> implements ListenableFuture<T> {
        final WeakReference<Completer<T>> IsEnabledMessage;
        public final AbstractResolvableFuture<T> IsEnabledMessageCompanion = new AbstractResolvableFuture<T>() { // from class: androidx.concurrent.futures.CallbackToFutureAdapter.SafeFuture.1
            @Override // androidx.concurrent.futures.AbstractResolvableFuture
            protected String pendingToString() {
                Completer<T> completer = SafeFuture.this.IsEnabledMessage.get();
                if (completer == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                StringBuilder sb = new StringBuilder("tag=[");
                sb.append(completer.ColorUtilsCompanion);
                sb.append("]");
                return sb.toString();
            }
        };

        SafeFuture(Completer<T> completer) {
            this.IsEnabledMessage = new WeakReference<>(completer);
        }

        @Override // java.util.concurrent.Future
        public final boolean cancel(boolean z) {
            Completer<T> completer = this.IsEnabledMessage.get();
            boolean zCancel = this.IsEnabledMessageCompanion.cancel(z);
            if (zCancel && completer != null) {
                completer.ColorUtilsCompanion = null;
                completer.FlutterError = null;
                completer.IsEnabledMessage.set(null);
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public final boolean isCancelled() {
            return this.IsEnabledMessageCompanion.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public final boolean isDone() {
            return this.IsEnabledMessageCompanion.isDone();
        }

        @Override // java.util.concurrent.Future
        public final T get() throws ExecutionException, InterruptedException {
            return this.IsEnabledMessageCompanion.get();
        }

        @Override // java.util.concurrent.Future
        public final T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return this.IsEnabledMessageCompanion.get(j, timeUnit);
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public final void addListener(Runnable runnable, Executor executor) {
            this.IsEnabledMessageCompanion.addListener(runnable, executor);
        }

        public final String toString() {
            return this.IsEnabledMessageCompanion.toString();
        }
    }

    public static final class Completer<T> {
        public Object ColorUtilsCompanion;
        public SafeFuture<T> FlutterError;
        public ResolvableFuture<Void> IsEnabledMessage = ResolvableFuture.FlutterError();
        public boolean IsEnabledMessageCompanion;

        Completer() {
        }

        public final boolean FlutterError(T t) {
            this.IsEnabledMessageCompanion = true;
            SafeFuture<T> safeFuture = this.FlutterError;
            boolean z = safeFuture != null && safeFuture.IsEnabledMessageCompanion.set(t);
            if (z) {
                this.ColorUtilsCompanion = null;
                this.FlutterError = null;
                this.IsEnabledMessage = null;
            }
            return z;
        }

        public final boolean FlutterError(Throwable th) {
            this.IsEnabledMessageCompanion = true;
            SafeFuture<T> safeFuture = this.FlutterError;
            boolean z = safeFuture != null && safeFuture.IsEnabledMessageCompanion.setException(th);
            if (z) {
                this.ColorUtilsCompanion = null;
                this.FlutterError = null;
                this.IsEnabledMessage = null;
            }
            return z;
        }

        protected final void finalize() {
            ResolvableFuture<Void> resolvableFuture;
            SafeFuture<T> safeFuture = this.FlutterError;
            if (safeFuture != null && !safeFuture.isDone()) {
                StringBuilder sb = new StringBuilder("The completer object was garbage collected - this future would otherwise never complete. The tag was: ");
                sb.append(this.ColorUtilsCompanion);
                safeFuture.IsEnabledMessageCompanion.setException(new FutureGarbageCollectedException(sb.toString()));
            }
            if (this.IsEnabledMessageCompanion || (resolvableFuture = this.IsEnabledMessage) == null) {
                return;
            }
            resolvableFuture.set(null);
        }
    }

    static final class FutureGarbageCollectedException extends Throwable {
        FutureGarbageCollectedException(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public final Throwable fillInStackTrace() {
            synchronized (this) {
            }
            return this;
        }
    }
}
