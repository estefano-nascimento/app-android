package io.reactivex.internal.operators.single;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleFlatMapIterableObservable<T, R> extends Observable<R> {
    final Function<? super T, ? extends Iterable<? extends R>> ColorUtils;
    final SingleSource<T> IsEnabledMessageCompanion;

    public SingleFlatMapIterableObservable(SingleSource<T> singleSource, Function<? super T, ? extends Iterable<? extends R>> function) {
        this.IsEnabledMessageCompanion = singleSource;
        this.ColorUtils = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.IsEnabledMessageCompanion.subscribe(new FlatMapIterableObserver(observer, this.ColorUtils));
    }

    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueDisposable<R> implements SingleObserver<T> {
        final Function<? super T, ? extends Iterable<? extends R>> ColorUtils;
        boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        volatile Iterator<? extends R> IsEnabledMessage;
        final Observer<? super R> IsEnabledMessageCompanion;
        Disposable WakelockPlusApi;

        FlatMapIterableObserver(Observer<? super R> observer, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.IsEnabledMessageCompanion = observer;
            this.ColorUtils = function;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApi, disposable)) {
                this.WakelockPlusApi = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            Observer<? super R> observer = this.IsEnabledMessageCompanion;
            try {
                Iterator<? extends R> it = this.ColorUtils.apply(t).iterator();
                if (!it.hasNext()) {
                    observer.onComplete();
                    return;
                }
                if (this.ColorUtilsCompanion) {
                    this.IsEnabledMessage = it;
                    observer.onNext(null);
                    observer.onComplete();
                    return;
                }
                while (!this.FlutterError) {
                    try {
                        observer.onNext(it.next());
                        if (this.FlutterError) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                observer.onComplete();
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            observer.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        observer.onError(th2);
                        return;
                    }
                }
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                this.IsEnabledMessageCompanion.onError(th3);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.WakelockPlusApi = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError = true;
            this.WakelockPlusApi.dispose();
            this.WakelockPlusApi = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final R poll() throws Exception {
            Iterator<? extends R> it = this.IsEnabledMessage;
            if (it == null) {
                return null;
            }
            R r = (R) ObjectHelper.ColorUtils(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.IsEnabledMessage = null;
            }
            return r;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.ColorUtilsCompanion = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.IsEnabledMessage == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.IsEnabledMessage = null;
        }
    }
}
