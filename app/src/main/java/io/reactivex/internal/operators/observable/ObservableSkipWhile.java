package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSkipWhile<T> extends AbstractObservableWithUpstream<T, T> {
    final Predicate<? super T> IsEnabledMessageCompanion;

    public ObservableSkipWhile(ObservableSource<T> observableSource, Predicate<? super T> predicate) {
        super(observableSource);
        this.IsEnabledMessageCompanion = predicate;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.FlutterError.subscribe(new SkipWhileObserver(observer, this.IsEnabledMessageCompanion));
    }

    static final class SkipWhileObserver<T> implements Observer<T>, Disposable {
        final Observer<? super T> ColorUtilsCompanion;
        boolean FlutterError;
        Disposable IsEnabledMessage;
        final Predicate<? super T> IsEnabledMessageCompanion;

        SkipWhileObserver(Observer<? super T> observer, Predicate<? super T> predicate) {
            this.ColorUtilsCompanion = observer;
            this.IsEnabledMessageCompanion = predicate;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.FlutterError) {
                this.ColorUtilsCompanion.onNext(t);
                return;
            }
            try {
                if (this.IsEnabledMessageCompanion.test(t)) {
                    return;
                }
                this.FlutterError = true;
                this.ColorUtilsCompanion.onNext(t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.dispose();
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtilsCompanion.onComplete();
        }
    }
}
