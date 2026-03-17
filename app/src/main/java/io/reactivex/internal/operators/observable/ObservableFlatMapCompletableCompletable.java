package io.reactivex.internal.operators.observable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.FuseToObservable;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableFlatMapCompletableCompletable<T> extends Completable implements FuseToObservable<T> {
    final Function<? super T, ? extends CompletableSource> ColorUtilsCompanion;
    final ObservableSource<T> FlutterError;
    final boolean IsEnabledMessageCompanion;

    public ObservableFlatMapCompletableCompletable(ObservableSource<T> observableSource, Function<? super T, ? extends CompletableSource> function, boolean z) {
        this.FlutterError = observableSource;
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessageCompanion = z;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.FlutterError.subscribe(new FlatMapCompletableMainObserver(completableObserver, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion));
    }

    @Override // io.reactivex.internal.fuseable.FuseToObservable
    public final Observable<T> FlutterError() {
        return RxJavaPlugins.ColorUtils(new ObservableFlatMapCompletable(this.FlutterError, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion));
    }

    static final class FlatMapCompletableMainObserver<T> extends AtomicInteger implements Disposable, Observer<T> {
        volatile boolean ColorUtilsCompanion;
        final Function<? super T, ? extends CompletableSource> FlutterError;
        final boolean IsEnabledMessage;
        final CompletableObserver IsEnabledMessageCompanion;
        Disposable Messages_gKt;
        final AtomicThrowable ColorUtils = new AtomicThrowable();
        final CompositeDisposable WakelockPlusApiCompanion = new CompositeDisposable();

        FlatMapCompletableMainObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.IsEnabledMessageCompanion = completableObserver;
            this.FlutterError = function;
            this.IsEnabledMessage = z;
            lazySet(1);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.Messages_gKt, disposable)) {
                this.Messages_gKt = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.ColorUtils(this.FlutterError.apply(t), "The mapper returned a null CompletableSource");
                getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.ColorUtilsCompanion || !this.WakelockPlusApiCompanion.ColorUtilsCompanion(innerObserver)) {
                    return;
                }
                completableSource.subscribe(innerObserver);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.Messages_gKt.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (decrementAndGet() == 0) {
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ColorUtils);
                if (thColorUtils != null) {
                    this.IsEnabledMessageCompanion.onError(thColorUtils);
                } else {
                    this.IsEnabledMessageCompanion.onComplete();
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
            this.Messages_gKt.dispose();
            this.WakelockPlusApiCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.Messages_gKt.isDisposed();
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
                flatMapCompletableMainObserver.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this);
                flatMapCompletableMainObserver.onComplete();
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                FlatMapCompletableMainObserver flatMapCompletableMainObserver = FlatMapCompletableMainObserver.this;
                flatMapCompletableMainObserver.WakelockPlusApiCompanion.IsEnabledMessageCompanion(this);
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
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtils, th)) {
                if (this.IsEnabledMessage) {
                    if (decrementAndGet() == 0) {
                        this.IsEnabledMessageCompanion.onError(ExceptionHelper.ColorUtils(this.ColorUtils));
                        return;
                    }
                    return;
                }
                dispose();
                if (getAndSet(0) > 0) {
                    this.IsEnabledMessageCompanion.onError(ExceptionHelper.ColorUtils(this.ColorUtils));
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
