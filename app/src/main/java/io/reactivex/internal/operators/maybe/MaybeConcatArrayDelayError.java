package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeConcatArrayDelayError<T> extends Flowable<T> {
    final MaybeSource<? extends T>[] ColorUtils;

    public MaybeConcatArrayDelayError(MaybeSource<? extends T>[] maybeSourceArr) {
        this.ColorUtils = maybeSourceArr;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(subscriber, this.ColorUtils);
        subscriber.onSubscribe(concatMaybeObserver);
        concatMaybeObserver.IsEnabledMessageCompanion();
    }

    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {
        int ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        long Messages_gKt;
        final MaybeSource<? extends T>[] ToggleMessageCompanion;
        final AtomicLong WakelockPlusApi = new AtomicLong();
        final SequentialDisposable ColorUtils = new SequentialDisposable();
        final AtomicReference<Object> IsEnabledMessageCompanion = new AtomicReference<>(NotificationLite.COMPLETE);
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();

        ConcatMaybeObserver(Subscriber<? super T> subscriber, MaybeSource<? extends T>[] maybeSourceArr) {
            this.FlutterError = subscriber;
            this.ToggleMessageCompanion = maybeSourceArr;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApi, j);
                IsEnabledMessageCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessageCompanion.lazySet(t);
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.lazySet(NotificationLite.COMPLETE);
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                IsEnabledMessageCompanion();
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion.lazySet(NotificationLite.COMPLETE);
            IsEnabledMessageCompanion();
        }

        final void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<Object> atomicReference = this.IsEnabledMessageCompanion;
            Subscriber<? super T> subscriber = this.FlutterError;
            SequentialDisposable sequentialDisposable = this.ColorUtils;
            while (!sequentialDisposable.isDisposed()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != NotificationLite.COMPLETE) {
                        long j = this.Messages_gKt;
                        if (j != this.WakelockPlusApi.get()) {
                            this.Messages_gKt = j + 1;
                            atomicReference.lazySet(null);
                            subscriber.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!sequentialDisposable.isDisposed()) {
                        int i = this.ColorUtilsCompanion;
                        MaybeSource<? extends T>[] maybeSourceArr = this.ToggleMessageCompanion;
                        if (i == maybeSourceArr.length) {
                            if (this.IsEnabledMessage.get() != null) {
                                subscriber.onError(ExceptionHelper.ColorUtils(this.IsEnabledMessage));
                                return;
                            } else {
                                subscriber.onComplete();
                                return;
                            }
                        }
                        this.ColorUtilsCompanion = i + 1;
                        maybeSourceArr[i].subscribe(this);
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            atomicReference.lazySet(null);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.ColorUtils, disposable);
        }
    }
}
