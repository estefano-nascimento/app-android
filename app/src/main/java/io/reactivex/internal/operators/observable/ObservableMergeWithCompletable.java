package io.reactivex.internal.operators.observable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableMergeWithCompletable<T> extends AbstractObservableWithUpstream<T, T> {
    final CompletableSource IsEnabledMessage;

    public ObservableMergeWithCompletable(Observable<T> observable, CompletableSource completableSource) {
        super(observable);
        this.IsEnabledMessage = completableSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.onSubscribe(mergeWithObserver);
        this.FlutterError.subscribe(mergeWithObserver);
        this.IsEnabledMessage.subscribe(mergeWithObserver.ToggleMessageCompanion);
    }

    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        volatile boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Observer<? super T> IsEnabledMessage;
        final AtomicReference<Disposable> FlutterError = new AtomicReference<>();
        final OtherObserver ToggleMessageCompanion = new OtherObserver(this);
        final AtomicThrowable IsEnabledMessageCompanion = new AtomicThrowable();

        MergeWithObserver(Observer<? super T> observer) {
            this.IsEnabledMessage = observer;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.FlutterError, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            HalfSerializer.ColorUtilsCompanion(this.IsEnabledMessage, t, this, this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            HalfSerializer.IsEnabledMessageCompanion(this.IsEnabledMessage, th, this, this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils = true;
            if (this.ColorUtilsCompanion) {
                HalfSerializer.ColorUtilsCompanion(this.IsEnabledMessage, this, this.IsEnabledMessageCompanion);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.FlutterError.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
        }

        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {
            final MergeWithObserver<?> ColorUtils;

            OtherObserver(MergeWithObserver<?> mergeWithObserver) {
                this.ColorUtils = mergeWithObserver;
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                MergeWithObserver<?> mergeWithObserver = this.ColorUtils;
                DisposableHelper.IsEnabledMessage(mergeWithObserver.FlutterError);
                HalfSerializer.IsEnabledMessageCompanion(mergeWithObserver.IsEnabledMessage, th, mergeWithObserver, mergeWithObserver.IsEnabledMessageCompanion);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                MergeWithObserver<?> mergeWithObserver = this.ColorUtils;
                mergeWithObserver.ColorUtilsCompanion = true;
                if (mergeWithObserver.ColorUtils) {
                    HalfSerializer.ColorUtilsCompanion(mergeWithObserver.IsEnabledMessage, mergeWithObserver, mergeWithObserver.IsEnabledMessageCompanion);
                }
            }
        }
    }
}
