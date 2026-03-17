package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableRefCount<T> extends Observable<T> {
    final long ColorUtils;
    RefConnection ColorUtilsCompanion;
    final int FlutterError;
    final Scheduler IsEnabledMessage;
    final ConnectableObservable<T> IsEnabledMessageCompanion;
    final TimeUnit Messages_gKt;

    public ObservableRefCount(ConnectableObservable<T> connectableObservable) {
        this(connectableObservable, TimeUnit.NANOSECONDS);
    }

    private ObservableRefCount(ConnectableObservable<T> connectableObservable, TimeUnit timeUnit) {
        this.IsEnabledMessageCompanion = connectableObservable;
        this.FlutterError = 1;
        this.ColorUtils = 0L;
        this.Messages_gKt = timeUnit;
        this.IsEnabledMessage = null;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        RefConnection refConnection;
        boolean z;
        synchronized (this) {
            refConnection = this.ColorUtilsCompanion;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.ColorUtilsCompanion = refConnection;
            }
            long j = refConnection.IsEnabledMessage;
            if (j == 0 && refConnection.ColorUtils != null) {
                refConnection.ColorUtils.dispose();
            }
            long j2 = j + 1;
            refConnection.IsEnabledMessage = j2;
            if (refConnection.ColorUtilsCompanion || j2 != this.FlutterError) {
                z = false;
            } else {
                z = true;
                refConnection.ColorUtilsCompanion = true;
            }
        }
        this.IsEnabledMessageCompanion.subscribe(new RefCountObserver(observer, this, refConnection));
        if (z) {
            this.IsEnabledMessageCompanion.IsEnabledMessage(refConnection);
        }
    }

    final void IsEnabledMessage(RefConnection refConnection) {
        synchronized (this) {
            RefConnection refConnection2 = this.ColorUtilsCompanion;
            if (refConnection2 != null && refConnection2 == refConnection) {
                this.ColorUtilsCompanion = null;
                if (refConnection.ColorUtils != null) {
                    refConnection.ColorUtils.dispose();
                }
            }
            long j = refConnection.IsEnabledMessage - 1;
            refConnection.IsEnabledMessage = j;
            if (j == 0) {
                ConnectableObservable<T> connectableObservable = this.IsEnabledMessageCompanion;
                if (connectableObservable instanceof Disposable) {
                    ((Disposable) connectableObservable).dispose();
                } else if (connectableObservable instanceof ResettableConnectable) {
                    ((ResettableConnectable) connectableObservable).FlutterError(refConnection.get());
                }
            }
        }
    }

    final void FlutterError(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.IsEnabledMessage == 0 && refConnection == this.ColorUtilsCompanion) {
                this.ColorUtilsCompanion = null;
                Disposable disposable = refConnection.get();
                DisposableHelper.IsEnabledMessage(refConnection);
                ConnectableObservable<T> connectableObservable = this.IsEnabledMessageCompanion;
                if (connectableObservable instanceof Disposable) {
                    ((Disposable) connectableObservable).dispose();
                } else if (connectableObservable instanceof ResettableConnectable) {
                    if (disposable == null) {
                        refConnection.IsEnabledMessageCompanion = true;
                    } else {
                        ((ResettableConnectable) connectableObservable).FlutterError(disposable);
                    }
                }
            }
        }
    }

    static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {
        Disposable ColorUtils;
        boolean ColorUtilsCompanion;
        final ObservableRefCount<?> FlutterError;
        long IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Disposable disposable) throws Exception {
            Disposable disposable2 = disposable;
            DisposableHelper.ColorUtilsCompanion(this, disposable2);
            synchronized (this.FlutterError) {
                if (this.IsEnabledMessageCompanion) {
                    ((ResettableConnectable) this.FlutterError.IsEnabledMessageCompanion).FlutterError(disposable2);
                }
            }
        }

        RefConnection(ObservableRefCount<?> observableRefCount) {
            this.FlutterError = observableRefCount;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.FlutterError.FlutterError(this);
        }
    }

    static final class RefCountObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {
        final ObservableRefCount<T> ColorUtilsCompanion;
        Disposable FlutterError;
        final RefConnection IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;

        RefCountObserver(Observer<? super T> observer, ObservableRefCount<T> observableRefCount, RefConnection refConnection) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtilsCompanion = observableRefCount;
            this.IsEnabledMessage = refConnection;
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessage);
                this.IsEnabledMessageCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (compareAndSet(false, true)) {
                this.ColorUtilsCompanion.IsEnabledMessage(this.IsEnabledMessage);
                this.IsEnabledMessageCompanion.onComplete();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError.dispose();
            if (compareAndSet(false, true)) {
                ObservableRefCount<T> observableRefCount = this.ColorUtilsCompanion;
                RefConnection refConnection = this.IsEnabledMessage;
                synchronized (observableRefCount) {
                    RefConnection refConnection2 = observableRefCount.ColorUtilsCompanion;
                    if (refConnection2 == null || refConnection2 != refConnection) {
                        return;
                    }
                    long j = refConnection.IsEnabledMessage - 1;
                    refConnection.IsEnabledMessage = j;
                    if (j == 0 && refConnection.ColorUtilsCompanion) {
                        if (observableRefCount.ColorUtils == 0) {
                            observableRefCount.FlutterError(refConnection);
                            return;
                        }
                        SequentialDisposable sequentialDisposable = new SequentialDisposable();
                        refConnection.ColorUtils = sequentialDisposable;
                        DisposableHelper.ColorUtilsCompanion(sequentialDisposable, observableRefCount.IsEnabledMessage.scheduleDirect(refConnection, observableRefCount.ColorUtils, observableRefCount.Messages_gKt));
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.FlutterError, disposable)) {
                this.FlutterError = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }
    }
}
