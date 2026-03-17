package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableFlatMapCompletable<T> extends AbstractObservableWithUpstream<T, T> {
    final boolean ColorUtils;
    final Function<? super T, ? extends CompletableSource> ColorUtilsCompanion;

    public ObservableFlatMapCompletable(ObservableSource<T> observableSource, Function<? super T, ? extends CompletableSource> function, boolean z) {
        super(observableSource);
        this.ColorUtilsCompanion = function;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new FlatMapCompletableMainObserver(observer, this.ColorUtilsCompanion, this.ColorUtils));
    }

    static final class FlatMapCompletableMainObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T> {
        final Observer<? super T> ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Function<? super T, ? extends CompletableSource> FlutterError;
        final boolean IsEnabledMessage;
        Disposable ToggleMessage;
        final AtomicThrowable IsEnabledMessageCompanion = new AtomicThrowable();
        final CompositeDisposable ToggleMessageCompanion = new CompositeDisposable();

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return i & 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            return null;
        }

        FlatMapCompletableMainObserver(Observer<? super T> observer, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.ColorUtils = observer;
            this.FlutterError = function;
            this.IsEnabledMessage = z;
            lazySet(1);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessage, disposable)) {
                this.ToggleMessage = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.ColorUtils(this.FlutterError.apply(t), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.ColorUtilsCompanion || !this.ToggleMessageCompanion.ColorUtilsCompanion(innerObserver)) {
                    return;
                }
                completableSource.subscribe(innerObserver);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ToggleMessage.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion);
                if (thColorUtils != null) {
                    this.ColorUtils.onError(thColorUtils);
                } else {
                    this.ColorUtils.onComplete();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
            this.ToggleMessage.dispose();
            this.ToggleMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ToggleMessage.isDisposed();
        }

        final class InnerObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                FlatMapCompletableMainObserver flatMapCompletableMainObserver = FlatMapCompletableMainObserver.this;
                flatMapCompletableMainObserver.ToggleMessageCompanion.IsEnabledMessageCompanion(this);
                flatMapCompletableMainObserver.onComplete();
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                FlatMapCompletableMainObserver flatMapCompletableMainObserver = FlatMapCompletableMainObserver.this;
                flatMapCompletableMainObserver.ToggleMessageCompanion.IsEnabledMessageCompanion(this);
                flatMapCompletableMainObserver.onError(th);
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                DisposableHelper.IsEnabledMessage(this);
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return DisposableHelper.FlutterError(get());
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th)) {
                if (this.IsEnabledMessage) {
                    if (decrementAndGet() == 0) {
                        this.ColorUtils.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                        return;
                    }
                    return;
                }
                dispose();
                if (getAndSet(0) > 0) {
                    this.ColorUtils.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
