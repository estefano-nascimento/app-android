package io.reactivex.internal.operators.observable;

import io.reactivex.Emitter;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableGenerate<T, S> extends Observable<T> {
    final Consumer<? super S> FlutterError;
    final BiFunction<S, Emitter<T>, S> IsEnabledMessage;
    final Callable<S> IsEnabledMessageCompanion;

    public ObservableGenerate(Callable<S> callable, BiFunction<S, Emitter<T>, S> biFunction, Consumer<? super S> consumer) {
        this.IsEnabledMessageCompanion = callable;
        this.IsEnabledMessage = biFunction;
        this.FlutterError = consumer;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        try {
            GeneratorDisposable generatorDisposable = new GeneratorDisposable(observer, this.IsEnabledMessage, this.FlutterError, this.IsEnabledMessageCompanion.call());
            observer.onSubscribe(generatorDisposable);
            S sApply = generatorDisposable.ToggleMessageCompanion;
            if (!generatorDisposable.ColorUtils) {
                BiFunction<S, ? super Emitter<T>, S> biFunction = generatorDisposable.ColorUtilsCompanion;
                while (!generatorDisposable.ColorUtils) {
                    generatorDisposable.IsEnabledMessage = false;
                    try {
                        sApply = biFunction.apply(sApply, generatorDisposable);
                        if (generatorDisposable.ToggleMessage) {
                            generatorDisposable.ColorUtils = true;
                            generatorDisposable.ToggleMessageCompanion = null;
                            try {
                                generatorDisposable.IsEnabledMessageCompanion.accept(sApply);
                                return;
                            } catch (Throwable th) {
                                Exceptions.ColorUtils(th);
                                RxJavaPlugins.IsEnabledMessageCompanion(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        generatorDisposable.ToggleMessageCompanion = null;
                        generatorDisposable.ColorUtils = true;
                        generatorDisposable.onError(th2);
                        try {
                            generatorDisposable.IsEnabledMessageCompanion.accept(sApply);
                            return;
                        } catch (Throwable th3) {
                            Exceptions.ColorUtils(th3);
                            RxJavaPlugins.IsEnabledMessageCompanion(th3);
                            return;
                        }
                    }
                }
                generatorDisposable.ToggleMessageCompanion = null;
                try {
                    generatorDisposable.IsEnabledMessageCompanion.accept(sApply);
                    return;
                } catch (Throwable th4) {
                    Exceptions.ColorUtils(th4);
                    RxJavaPlugins.IsEnabledMessageCompanion(th4);
                    return;
                }
            }
            generatorDisposable.ToggleMessageCompanion = null;
            try {
                generatorDisposable.IsEnabledMessageCompanion.accept(sApply);
            } catch (Throwable th5) {
                Exceptions.ColorUtils(th5);
                RxJavaPlugins.IsEnabledMessageCompanion(th5);
            }
        } catch (Throwable th6) {
            Exceptions.ColorUtils(th6);
            EmptyDisposable.ColorUtilsCompanion(th6, observer);
        }
    }

    static final class GeneratorDisposable<T, S> implements Emitter<T>, Disposable {
        volatile boolean ColorUtils;
        final BiFunction<S, ? super Emitter<T>, S> ColorUtilsCompanion;
        final Observer<? super T> FlutterError;
        boolean IsEnabledMessage;
        final Consumer<? super S> IsEnabledMessageCompanion;
        boolean ToggleMessage;
        S ToggleMessageCompanion;

        GeneratorDisposable(Observer<? super T> observer, BiFunction<S, ? super Emitter<T>, S> biFunction, Consumer<? super S> consumer, S s) {
            this.FlutterError = observer;
            this.ColorUtilsCompanion = biFunction;
            this.IsEnabledMessageCompanion = consumer;
            this.ToggleMessageCompanion = s;
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            if (this.ToggleMessage) {
                return;
            }
            if (this.IsEnabledMessage) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.IsEnabledMessage = true;
                this.FlutterError.onNext(t);
            }
        }

        @Override // io.reactivex.Emitter
        public final void onError(Throwable th) {
            if (this.ToggleMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.ToggleMessage = true;
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.Emitter
        public final void onComplete() {
            if (this.ToggleMessage) {
                return;
            }
            this.ToggleMessage = true;
            this.FlutterError.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils = true;
        }
    }
}
