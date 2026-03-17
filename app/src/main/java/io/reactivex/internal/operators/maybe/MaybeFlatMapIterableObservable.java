package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeFlatMapIterableObservable<T, R> extends Observable<R> {
    final MaybeSource<T> ColorUtils;
    final Function<? super T, ? extends Iterable<? extends R>> ColorUtilsCompanion;

    public MaybeFlatMapIterableObservable(MaybeSource<T> maybeSource, Function<? super T, ? extends Iterable<? extends R>> function) {
        this.ColorUtils = maybeSource;
        this.ColorUtilsCompanion = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        this.ColorUtils.subscribe(new FlatMapIterableObserver(observer, this.ColorUtilsCompanion));
    }

    static final class FlatMapIterableObserver<T, R> extends BasicQueueDisposable<R> implements MaybeObserver<T> {
        volatile boolean ColorUtils;
        final Observer<? super R> ColorUtilsCompanion;
        boolean FlutterError;
        final Function<? super T, ? extends Iterable<? extends R>> IsEnabledMessage;
        volatile Iterator<? extends R> IsEnabledMessageCompanion;
        Disposable WakelockPlusApi;

        FlatMapIterableObserver(Observer<? super R> observer, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApi, disposable)) {
                this.WakelockPlusApi = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            Observer<? super R> observer = this.ColorUtilsCompanion;
            try {
                Iterator<? extends R> it = this.IsEnabledMessage.apply(t).iterator();
                if (!it.hasNext()) {
                    observer.onComplete();
                    return;
                }
                this.IsEnabledMessageCompanion = it;
                if (this.FlutterError) {
                    observer.onNext(null);
                    observer.onComplete();
                    return;
                }
                while (!this.ColorUtils) {
                    try {
                        observer.onNext(it.next());
                        if (this.ColorUtils) {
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
                observer.onError(th3);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.WakelockPlusApi = DisposableHelper.DISPOSED;
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils = true;
            this.WakelockPlusApi.dispose();
            this.WakelockPlusApi = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final R poll() throws Exception {
            Iterator<? extends R> it = this.IsEnabledMessageCompanion;
            if (it == null) {
                return null;
            }
            R r = (R) ObjectHelper.ColorUtils(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.IsEnabledMessageCompanion = null;
            }
            return r;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.FlutterError = true;
            return 2;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.IsEnabledMessageCompanion == null;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.IsEnabledMessageCompanion = null;
        }
    }
}
