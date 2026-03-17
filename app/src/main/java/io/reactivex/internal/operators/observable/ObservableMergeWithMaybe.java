package io.reactivex.internal.operators.observable;

import defpackage.ColorUtils;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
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
public final class ObservableMergeWithMaybe<T> extends AbstractObservableWithUpstream<T, T> {
    final MaybeSource<? extends T> ColorUtilsCompanion;

    public ObservableMergeWithMaybe(Observable<T> observable, MaybeSource<? extends T> maybeSource) {
        super(observable);
        this.ColorUtilsCompanion = maybeSource;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        MergeWithObserver mergeWithObserver = new MergeWithObserver(observer);
        observer.onSubscribe(mergeWithObserver);
        this.FlutterError.subscribe(mergeWithObserver);
        this.ColorUtilsCompanion.subscribe(mergeWithObserver.ToggleMessageCompanion);
    }

    static final class MergeWithObserver<T> extends AtomicInteger implements Observer<T>, Disposable {
        final Observer<? super T> FlutterError;
        volatile boolean IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        volatile int Messages_gKt;
        volatile SimplePlainQueue<T> ToggleMessage;
        T WakelockPlusApi;
        final AtomicReference<Disposable> ColorUtils = new AtomicReference<>();
        final OtherObserver<T> ToggleMessageCompanion = new OtherObserver<>(this);
        final AtomicThrowable ColorUtilsCompanion = new AtomicThrowable();

        MergeWithObserver(Observer<? super T> observer) {
            this.FlutterError = observer;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.ColorUtils, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (compareAndSet(0, 1)) {
                this.FlutterError.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SpscLinkedArrayQueue spscLinkedArrayQueue = this.ToggleMessage;
                if (spscLinkedArrayQueue == null) {
                    spscLinkedArrayQueue = new SpscLinkedArrayQueue(Observable.bufferSize());
                    this.ToggleMessage = spscLinkedArrayQueue;
                }
                spscLinkedArrayQueue.offer(t);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.ColorUtils.get());
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion = true;
            DisposableHelper.IsEnabledMessage(this.ColorUtils);
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            if (getAndIncrement() == 0) {
                this.ToggleMessage = null;
                this.WakelockPlusApi = null;
            }
        }

        final void ColorUtilsCompanion() {
            Observer<? super T> observer = this.FlutterError;
            int iAddAndGet = 1;
            while (!this.IsEnabledMessageCompanion) {
                if (this.ColorUtilsCompanion.get() != null) {
                    this.WakelockPlusApi = null;
                    this.ToggleMessage = null;
                    observer.onError(ExceptionHelper.ColorUtils(this.ColorUtilsCompanion));
                    return;
                }
                int i = this.Messages_gKt;
                if (i == 1) {
                    T t = this.WakelockPlusApi;
                    this.WakelockPlusApi = null;
                    this.Messages_gKt = 2;
                    observer.onNext(t);
                    i = 2;
                }
                boolean z = this.IsEnabledMessage;
                SimplePlainQueue<T> simplePlainQueue = this.ToggleMessage;
                ColorUtils colorUtilsPoll = simplePlainQueue != null ? simplePlainQueue.poll() : null;
                boolean z2 = colorUtilsPoll == null;
                if (z && z2 && i == 2) {
                    this.ToggleMessage = null;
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
            this.WakelockPlusApi = null;
            this.ToggleMessage = null;
        }

        static final class OtherObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
            final MergeWithObserver<T> FlutterError;

            OtherObserver(MergeWithObserver<T> mergeWithObserver) {
                this.FlutterError = mergeWithObserver;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                MergeWithObserver<T> mergeWithObserver = this.FlutterError;
                if (ExceptionHelper.IsEnabledMessageCompanion(mergeWithObserver.ColorUtilsCompanion, th)) {
                    DisposableHelper.IsEnabledMessage(mergeWithObserver.ColorUtils);
                    if (mergeWithObserver.getAndIncrement() == 0) {
                        mergeWithObserver.ColorUtilsCompanion();
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                MergeWithObserver<T> mergeWithObserver = this.FlutterError;
                mergeWithObserver.Messages_gKt = 2;
                if (mergeWithObserver.getAndIncrement() == 0) {
                    mergeWithObserver.ColorUtilsCompanion();
                }
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(T t) {
                MergeWithObserver<T> mergeWithObserver = this.FlutterError;
                if (mergeWithObserver.compareAndSet(0, 1)) {
                    mergeWithObserver.FlutterError.onNext(t);
                    mergeWithObserver.Messages_gKt = 2;
                } else {
                    mergeWithObserver.WakelockPlusApi = t;
                    mergeWithObserver.Messages_gKt = 1;
                    if (mergeWithObserver.getAndIncrement() != 0) {
                        return;
                    }
                }
                mergeWithObserver.ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessage = true;
            if (getAndIncrement() == 0) {
                ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th)) {
                DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
                if (getAndIncrement() == 0) {
                    ColorUtilsCompanion();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
