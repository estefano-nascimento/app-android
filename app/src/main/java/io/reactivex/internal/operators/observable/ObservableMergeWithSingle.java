package io.reactivex.internal.operators.observable;

import defpackage.ColorUtils;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableMergeWithSingle<T> extends AbstractObservableWithUpstream<T, T> {
    final SingleSource<? extends T> ColorUtilsCompanion;

    public ObservableMergeWithSingle(Observable<T> observable, SingleSource<? extends T> singleSource) {
        super(observable);
        this.ColorUtilsCompanion = singleSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.onSubscribe(mergeWithObserver);
        this.FlutterError.subscribe(mergeWithObserver);
        this.ColorUtilsCompanion.subscribe(mergeWithObserver.ToggleMessage);
    }

    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        volatile boolean ColorUtils;
        final Observer<? super T> ColorUtilsCompanion;
        volatile boolean IsEnabledMessage;
        volatile SimplePlainQueue<T> Messages_gKt;
        volatile int ToggleMessageCompanion;
        T WakelockPlusApiCompanion;
        final AtomicReference<Disposable> FlutterError = new AtomicReference<>();
        final OtherObserver<T> ToggleMessage = new OtherObserver<>(this);
        final AtomicThrowable IsEnabledMessageCompanion = new AtomicThrowable();

        MergeWithObserver(Observer<? super T> observer) {
            this.ColorUtilsCompanion = observer;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.FlutterError, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (compareAndSet(0, 1)) {
                this.ColorUtilsCompanion.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SpscLinkedArrayQueue spscLinkedArrayQueue = this.Messages_gKt;
                if (spscLinkedArrayQueue == null) {
                    spscLinkedArrayQueue = new SpscLinkedArrayQueue(Observable.bufferSize());
                    this.Messages_gKt = spscLinkedArrayQueue;
                }
                spscLinkedArrayQueue.offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.FlutterError.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage = true;
            DisposableHelper.IsEnabledMessage(this.FlutterError);
            DisposableHelper.IsEnabledMessage(this.ToggleMessage);
            if (getAndIncrement() == 0) {
                this.Messages_gKt = null;
                this.WakelockPlusApiCompanion = null;
            }
        }

        final void IsEnabledMessageCompanion() {
            Observer<? super T> observer = this.ColorUtilsCompanion;
            int iAddAndGet = 1;
            while (!this.IsEnabledMessage) {
                if (this.IsEnabledMessageCompanion.get() != null) {
                    this.WakelockPlusApiCompanion = null;
                    this.Messages_gKt = null;
                    observer.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessageCompanion));
                    return;
                }
                int i = this.ToggleMessageCompanion;
                if (i == 1) {
                    T t = this.WakelockPlusApiCompanion;
                    this.WakelockPlusApiCompanion = null;
                    this.ToggleMessageCompanion = 2;
                    observer.onNext(t);
                    i = 2;
                }
                boolean z = this.ColorUtils;
                SimplePlainQueue<T> simplePlainQueue = this.Messages_gKt;
                ColorUtils colorUtilsPoll = simplePlainQueue != null ? simplePlainQueue.poll() : null;
                boolean z2 = colorUtilsPoll == null;
                if (z && z2 && i == 2) {
                    this.Messages_gKt = null;
                    observer.onComplete();
                    return;
                } else if (!z2) {
                    observer.onNext(colorUtilsPoll);
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            this.WakelockPlusApiCompanion = null;
            this.Messages_gKt = null;
        }

        static final class OtherObserver<T> extends AtomicReference<Disposable> implements SingleObserver<T> {
            final MergeWithObserver<T> FlutterError;

            OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.FlutterError = mergeWithObserver;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                MergeWithObserver<T> mergeWithObserver = this.FlutterError;
                if (ExceptionHelper.IsEnabledMessageCompanion(mergeWithObserver.IsEnabledMessageCompanion, th)) {
                    DisposableHelper.IsEnabledMessage(mergeWithObserver.FlutterError);
                    if (mergeWithObserver.getAndIncrement() == 0) {
                        mergeWithObserver.IsEnabledMessageCompanion();
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(T t) {
                MergeWithObserver<T> mergeWithObserver = this.FlutterError;
                if (mergeWithObserver.compareAndSet(0, 1)) {
                    mergeWithObserver.ColorUtilsCompanion.onNext(t);
                    mergeWithObserver.ToggleMessageCompanion = 2;
                } else {
                    mergeWithObserver.WakelockPlusApiCompanion = t;
                    mergeWithObserver.ToggleMessageCompanion = 1;
                    if (mergeWithObserver.getAndIncrement() != 0) {
                        return;
                    }
                }
                mergeWithObserver.IsEnabledMessageCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils = true;
            if (getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, th)) {
                DisposableHelper.IsEnabledMessage(this.ToggleMessage);
                if (getAndIncrement() == 0) {
                    IsEnabledMessageCompanion();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
