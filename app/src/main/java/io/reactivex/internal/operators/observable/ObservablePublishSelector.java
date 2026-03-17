package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservablePublishSelector<T, R> extends AbstractObservableWithUpstream<T, R> {
    final Function<? super Observable<T>, ? extends ObservableSource<R>> ColorUtils;

    public ObservablePublishSelector(ObservableSource<T> observableSource, Function<? super Observable<T>, ? extends ObservableSource<R>> function) {
        super(observableSource);
        this.ColorUtils = function;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        PublishSubject publishSubjectIsEnabledMessage = PublishSubject.IsEnabledMessage();
        try {
            ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ColorUtils.apply(publishSubjectIsEnabledMessage), "The selector returned a null ObservableSource");
            TargetObserver targetObserver = new TargetObserver(observer);
            observableSource.subscribe(targetObserver);
            this.FlutterError.subscribe(new SourceObserver(publishSubjectIsEnabledMessage, targetObserver));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.ColorUtilsCompanion(th, observer);
        }
    }

    static final class SourceObserver<T, R> implements Observer<T> {
        final AtomicReference<Disposable> FlutterError;
        final PublishSubject<T> IsEnabledMessageCompanion;

        SourceObserver(PublishSubject<T> publishSubject, AtomicReference<Disposable> atomicReference) {
            this.IsEnabledMessageCompanion = publishSubject;
            this.FlutterError = atomicReference;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.FlutterError, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion.onNext(t);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion.onComplete();
        }
    }

    static final class TargetObserver<T, R> extends AtomicReference<Disposable> implements Observer<R>, Disposable {
        final Observer<? super R> ColorUtilsCompanion;
        Disposable IsEnabledMessage;

        TargetObserver(Observer<? super R> observer) {
            this.ColorUtilsCompanion = observer;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessage, disposable)) {
                this.IsEnabledMessage = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(R r) {
            this.ColorUtilsCompanion.onNext(r);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this);
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            DisposableHelper.IsEnabledMessage(this);
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.dispose();
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.isDisposed();
        }
    }
}
