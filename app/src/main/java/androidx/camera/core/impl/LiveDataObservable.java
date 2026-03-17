package androidx.camera.core.impl;

import android.os.SystemClock;
import androidx.camera.core.impl.Observable;
import androidx.camera.core.impl.utils.executor.CameraXExecutors;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.util.Preconditions;
import androidx.view.MutableLiveData;
import androidx.view.Observer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class LiveDataObservable<T> implements Observable<T> {
    public final MutableLiveData<Result<T>> IsEnabledMessage = new MutableLiveData<>();
    private final Map<Observable.Observer<T>, LiveDataObserverAdapter<T>> FlutterError = new HashMap();

    /* JADX INFO: renamed from: androidx.camera.core.impl.LiveDataObservable$1, reason: invalid class name */
    class AnonymousClass1 implements CallbackToFutureAdapter.Resolver<T> {
        final /* synthetic */ LiveDataObservable IsEnabledMessage;

        @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
        public Object attachCompleter(final CallbackToFutureAdapter.Completer<T> completer) {
            CameraXExecutors.ColorUtilsCompanion().execute(new Runnable() { // from class: androidx.camera.core.impl.LiveDataObservable.1.1
                @Override // java.lang.Runnable
                public void run() {
                    Result<T> value = AnonymousClass1.this.IsEnabledMessage.IsEnabledMessage.getValue();
                    if (value == null) {
                        completer.FlutterError((Throwable) new IllegalStateException("Observable has not yet been initialized with a value."));
                        return;
                    }
                    if (value.ColorUtils == null) {
                        CallbackToFutureAdapter.Completer completer2 = completer;
                        if (value.ColorUtils == null) {
                            completer2.FlutterError(value.IsEnabledMessage);
                            return;
                        }
                        throw new IllegalStateException("Result contains an error. Does not contain a value.");
                    }
                    Preconditions.IsEnabledMessage(value.ColorUtils);
                    completer.FlutterError(value.ColorUtils);
                }
            });
            StringBuilder sb = new StringBuilder();
            sb.append(this.IsEnabledMessage);
            sb.append(" [fetch@");
            sb.append(SystemClock.uptimeMillis());
            sb.append("]");
            return sb.toString();
        }
    }

    @Override // androidx.camera.core.impl.Observable
    public final void FlutterError(Executor executor, Observable.Observer<T> observer) {
        synchronized (this.FlutterError) {
            final LiveDataObserverAdapter<T> liveDataObserverAdapter = this.FlutterError.get(observer);
            if (liveDataObserverAdapter != null) {
                liveDataObserverAdapter.IsEnabledMessage.set(false);
            }
            final LiveDataObserverAdapter<T> liveDataObserverAdapter2 = new LiveDataObserverAdapter<>(executor, observer);
            this.FlutterError.put(observer, liveDataObserverAdapter2);
            CameraXExecutors.ColorUtilsCompanion().execute(new Runnable() { // from class: androidx.camera.core.impl.LiveDataObservable.2
                @Override // java.lang.Runnable
                public void run() {
                    LiveDataObservable.this.IsEnabledMessage.removeObserver(liveDataObserverAdapter);
                    LiveDataObservable.this.IsEnabledMessage.observeForever(liveDataObserverAdapter2);
                }
            });
        }
    }

    @Override // androidx.camera.core.impl.Observable
    public final void IsEnabledMessage(Observable.Observer<T> observer) {
        synchronized (this.FlutterError) {
            final LiveDataObserverAdapter<T> liveDataObserverAdapterRemove = this.FlutterError.remove(observer);
            if (liveDataObserverAdapterRemove != null) {
                liveDataObserverAdapterRemove.IsEnabledMessage.set(false);
                CameraXExecutors.ColorUtilsCompanion().execute(new Runnable() { // from class: androidx.camera.core.impl.LiveDataObservable.3
                    @Override // java.lang.Runnable
                    public void run() {
                        LiveDataObservable.this.IsEnabledMessage.removeObserver(liveDataObserverAdapterRemove);
                    }
                });
            }
        }
    }

    public static final class Result<T> {
        Throwable ColorUtils = null;
        T IsEnabledMessage;

        private Result(T t) {
            this.IsEnabledMessage = t;
        }

        public static <T> Result<T> IsEnabledMessage(T t) {
            return new Result<>(t);
        }

        public final String toString() {
            String string;
            StringBuilder sb = new StringBuilder("[Result: <");
            if (this.ColorUtils == null) {
                StringBuilder sb2 = new StringBuilder("Value: ");
                sb2.append(this.IsEnabledMessage);
                string = sb2.toString();
            } else {
                StringBuilder sb3 = new StringBuilder("Error: ");
                sb3.append(this.ColorUtils);
                string = sb3.toString();
            }
            sb.append(string);
            sb.append(">]");
            return sb.toString();
        }
    }

    static final class LiveDataObserverAdapter<T> implements Observer<Result<T>> {
        final Executor ColorUtils;
        final AtomicBoolean IsEnabledMessage = new AtomicBoolean(true);
        final Observable.Observer<T> IsEnabledMessageCompanion;

        @Override // androidx.view.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            final Result result = (Result) obj;
            this.ColorUtils.execute(new Runnable() { // from class: androidx.camera.core.impl.LiveDataObservable.LiveDataObserverAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    if (LiveDataObserverAdapter.this.IsEnabledMessage.get()) {
                        if (result.ColorUtils == null) {
                            Observable.Observer<T> observer = LiveDataObserverAdapter.this.IsEnabledMessageCompanion;
                            Result result2 = result;
                            if (result2.ColorUtils == null) {
                                observer.FlutterError(result2.IsEnabledMessage);
                                return;
                            }
                            throw new IllegalStateException("Result contains an error. Does not contain a value.");
                        }
                        Preconditions.IsEnabledMessage(result.ColorUtils);
                        Observable.Observer<T> observer2 = LiveDataObserverAdapter.this.IsEnabledMessageCompanion;
                        Throwable th = result.ColorUtils;
                        observer2.FlutterError();
                    }
                }
            });
        }

        LiveDataObserverAdapter(Executor executor, Observable.Observer<T> observer) {
            this.ColorUtils = executor;
            this.IsEnabledMessageCompanion = observer;
        }
    }
}
