package io.reactivex.internal.operators.mixed;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableConcatMapCompletable<T> extends Completable {
    final Function<? super T, ? extends CompletableSource> ColorUtils;
    final ErrorMode ColorUtilsCompanion;
    final Observable<T> FlutterError;
    final int IsEnabledMessage;

    public ObservableConcatMapCompletable(Observable<T> observable, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
        this.FlutterError = observable;
        this.ColorUtils = function;
        this.ColorUtilsCompanion = errorMode;
        this.IsEnabledMessage = i;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        if (ScalarXMapZHelper.ColorUtilsCompanion(this.FlutterError, this.ColorUtils, completableObserver)) {
            return;
        }
        this.FlutterError.subscribe(new ConcatMapCompletableObserver(completableObserver, this.ColorUtils, this.ColorUtilsCompanion, this.IsEnabledMessage));
    }

    static final class ConcatMapCompletableObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        final CompletableObserver ColorUtils;
        volatile boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        final ErrorMode IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final Function<? super T, ? extends CompletableSource> Messages_gKt;
        SimpleQueue<T> ToggleMessageCompanion;
        final int WakelockPlusApiCompanion;
        Disposable WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicThrowable ToggleMessage = new AtomicThrowable();
        final ConcatMapInnerObserver WakelockPlusApi = new ConcatMapInnerObserver(this);

        ConcatMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, ErrorMode errorMode, int i) {
            this.ColorUtils = completableObserver;
            this.Messages_gKt = function;
            this.IsEnabledMessage = errorMode;
            this.WakelockPlusApiCompanion = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1, disposable)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = disposable;
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(3);
                    if (iColorUtilsCompanion == 1) {
                        this.ToggleMessageCompanion = queueDisposable;
                        this.IsEnabledMessageCompanion = true;
                        this.ColorUtils.onSubscribe(this);
                        ColorUtils();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.ToggleMessageCompanion = queueDisposable;
                        this.ColorUtils.onSubscribe(this);
                        return;
                    }
                }
                this.ToggleMessageCompanion = new SpscLinkedArrayQueue(this.WakelockPlusApiCompanion);
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (t != null) {
                this.ToggleMessageCompanion.offer(t);
            }
            ColorUtils();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion = true;
            ColorUtils();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
            if (getAndIncrement() == 0) {
                this.ToggleMessageCompanion.clear();
            }
        }

        final void ColorUtils() {
            CompletableSource completableSource;
            boolean z;
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicThrowable atomicThrowable = this.ToggleMessage;
            ErrorMode errorMode = this.IsEnabledMessage;
            while (!this.FlutterError) {
                if (!this.ColorUtilsCompanion) {
                    if (errorMode == ErrorMode.BOUNDARY && atomicThrowable.get() != null) {
                        this.FlutterError = true;
                        this.ToggleMessageCompanion.clear();
                        this.ColorUtils.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                        return;
                    }
                    boolean z2 = this.IsEnabledMessageCompanion;
                    try {
                        T tPoll = this.ToggleMessageCompanion.poll();
                        if (tPoll != null) {
                            completableSource = (CompletableSource) ObjectHelper.ColorUtils(this.Messages_gKt.apply(tPoll), "The mapper returned a null CompletableSource");
                            z = false;
                        } else {
                            completableSource = null;
                            z = true;
                        }
                        if (z2 && z) {
                            this.FlutterError = true;
                            Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                            if (thColorUtils != null) {
                                this.ColorUtils.onError(thColorUtils);
                                return;
                            } else {
                                this.ColorUtils.onComplete();
                                return;
                            }
                        }
                        if (!z) {
                            this.ColorUtilsCompanion = true;
                            completableSource.subscribe(this.WakelockPlusApi);
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.FlutterError = true;
                        this.ToggleMessageCompanion.clear();
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                        ExceptionHelper.IsEnabledMessageCompanion(atomicThrowable, th);
                        this.ColorUtils.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.ToggleMessageCompanion.clear();
        }

        static final class ConcatMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {
            final ConcatMapCompletableObserver<?> IsEnabledMessage;

            ConcatMapInnerObserver(ConcatMapCompletableObserver<?> concatMapCompletableObserver) {
                this.IsEnabledMessage = concatMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                ConcatMapCompletableObserver<?> concatMapCompletableObserver = this.IsEnabledMessage;
                if (ExceptionHelper.IsEnabledMessageCompanion(concatMapCompletableObserver.ToggleMessage, th)) {
                    if (concatMapCompletableObserver.IsEnabledMessage == ErrorMode.IMMEDIATE) {
                        concatMapCompletableObserver.FlutterError = true;
                        concatMapCompletableObserver.WakelockPlusApiCompanionExternalSyntheticLambda1.dispose();
                        Throwable thColorUtils = ExceptionHelper.ColorUtils(concatMapCompletableObserver.ToggleMessage);
                        if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                            concatMapCompletableObserver.ColorUtils.onError(thColorUtils);
                        }
                        if (concatMapCompletableObserver.getAndIncrement() == 0) {
                            concatMapCompletableObserver.ToggleMessageCompanion.clear();
                            return;
                        }
                        return;
                    }
                    concatMapCompletableObserver.ColorUtilsCompanion = false;
                    concatMapCompletableObserver.ColorUtils();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                ConcatMapCompletableObserver<?> concatMapCompletableObserver = this.IsEnabledMessage;
                concatMapCompletableObserver.ColorUtilsCompanion = false;
                concatMapCompletableObserver.ColorUtils();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th)) {
                if (this.IsEnabledMessage != ErrorMode.IMMEDIATE) {
                    this.IsEnabledMessageCompanion = true;
                    ColorUtils();
                    return;
                }
                this.FlutterError = true;
                DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ToggleMessage);
                if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                    this.ColorUtils.onError(thColorUtils);
                }
                if (getAndIncrement() == 0) {
                    this.ToggleMessageCompanion.clear();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError;
        }
    }
}
