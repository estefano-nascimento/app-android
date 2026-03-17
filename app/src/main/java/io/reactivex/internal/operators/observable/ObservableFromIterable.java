package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableFromIterable<T> extends Observable<T> {
    final Iterable<? extends T> ColorUtilsCompanion;

    public ObservableFromIterable(Iterable<? extends T> iterable) {
        this.ColorUtilsCompanion = iterable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        try {
            Iterator<? extends T> it = this.ColorUtilsCompanion.iterator();
            try {
                if (!it.hasNext()) {
                    EmptyDisposable.FlutterError(observer);
                    return;
                }
                FromIterableDisposable fromIterableDisposable = new FromIterableDisposable(observer, it);
                observer.onSubscribe(fromIterableDisposable);
                if (fromIterableDisposable.ColorUtilsCompanion) {
                    return;
                }
                while (!fromIterableDisposable.isDisposed()) {
                    try {
                        fromIterableDisposable.ColorUtils.onNext(ObjectHelper.ColorUtils((Object) fromIterableDisposable.ToggleMessage.next(), "The iterator returned a null value"));
                        if (fromIterableDisposable.isDisposed()) {
                            return;
                        }
                        try {
                            if (!fromIterableDisposable.ToggleMessage.hasNext()) {
                                if (fromIterableDisposable.isDisposed()) {
                                    return;
                                }
                                fromIterableDisposable.ColorUtils.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            fromIterableDisposable.ColorUtils.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        fromIterableDisposable.ColorUtils.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                EmptyDisposable.ColorUtilsCompanion(th3, observer);
            }
        } catch (Throwable th4) {
            Exceptions.ColorUtils(th4);
            EmptyDisposable.ColorUtilsCompanion(th4, observer);
        }
    }

    static final class FromIterableDisposable<T> extends BasicQueueDisposable<T> {
        final Observer<? super T> ColorUtils;
        boolean ColorUtilsCompanion;
        boolean FlutterError;
        volatile boolean IsEnabledMessage;
        boolean IsEnabledMessageCompanion;
        final Iterator<? extends T> ToggleMessage;

        FromIterableDisposable(Observer<? super T> observer, Iterator<? extends T> it) {
            this.ColorUtils = observer;
            this.ToggleMessage = it;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() {
            if (this.FlutterError) {
                return null;
            }
            if (!this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion = true;
            } else if (!this.ToggleMessage.hasNext()) {
                this.FlutterError = true;
                return null;
            }
            return (T) ObjectHelper.ColorUtils((Object) this.ToggleMessage.next(), "The iterator returned a null value");
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.ColorUtilsCompanion = true;
            return 1;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.FlutterError;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage = true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.FlutterError = true;
        }
    }
}
