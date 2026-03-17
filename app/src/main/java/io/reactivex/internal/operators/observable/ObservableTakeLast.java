package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableTakeLast<T> extends AbstractObservableWithUpstream<T, T> {
    final int ColorUtils;

    public ObservableTakeLast(ObservableSource<T> observableSource, int i) {
        super(observableSource);
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new TakeLastObserver(observer, this.ColorUtils));
    }

    static final class TakeLastObserver<T> extends ArrayDeque<T> implements Observer<T>, Disposable {
        final Observer<? super T> ColorUtilsCompanion;
        final int FlutterError;
        Disposable IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;

        TakeLastObserver(Observer<? super T> observer, int i) {
            this.ColorUtilsCompanion = observer;
            this.FlutterError = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.FlutterError == size()) {
                poll();
            }
            offer(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            Observer<? super T> observer = this.ColorUtilsCompanion;
            while (!this.IsEnabledMessageCompanion) {
                T tPoll = poll();
                if (tPoll == null) {
                    if (this.IsEnabledMessageCompanion) {
                        return;
                    }
                    observer.onComplete();
                    return;
                }
                observer.onNext(tPoll);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            this.IsEnabledMessageCompanion = true;
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion;
        }
    }
}
