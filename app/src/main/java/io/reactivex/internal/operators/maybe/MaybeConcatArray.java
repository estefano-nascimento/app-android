package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeConcatArray<T> extends Flowable<T> {
    final MaybeSource<? extends T>[] IsEnabledMessage;

    public MaybeConcatArray(MaybeSource<? extends T>[] maybeSourceArr) {
        this.IsEnabledMessage = maybeSourceArr;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        ConcatMaybeObserver concatMaybeObserver = new ConcatMaybeObserver(subscriber, this.IsEnabledMessage);
        subscriber.onSubscribe(concatMaybeObserver);
        concatMaybeObserver.IsEnabledMessage();
    }

    static final class ConcatMaybeObserver<T> extends AtomicInteger implements MaybeObserver<T>, Subscription {
        int ColorUtils;
        final Subscriber<? super T> FlutterError;
        long IsEnabledMessageCompanion;
        final MaybeSource<? extends T>[] Messages_gKt;
        final AtomicLong ToggleMessage = new AtomicLong();
        final SequentialDisposable IsEnabledMessage = new SequentialDisposable();
        final AtomicReference<Object> ColorUtilsCompanion = new AtomicReference<>(NotificationLite.COMPLETE);

        ConcatMaybeObserver(Subscriber<? super T> subscriber, MaybeSource<? extends T>[] maybeSourceArr) {
            this.FlutterError = subscriber;
            this.Messages_gKt = maybeSourceArr;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ToggleMessage, j);
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessage.dispose();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.ColorUtilsCompanion.lazySet(t);
            IsEnabledMessage();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.ColorUtilsCompanion.lazySet(NotificationLite.COMPLETE);
            IsEnabledMessage();
        }

        final void IsEnabledMessage() {
            if (getAndIncrement() != 0) {
                return;
            }
            AtomicReference<Object> atomicReference = this.ColorUtilsCompanion;
            Subscriber<? super T> subscriber = this.FlutterError;
            SequentialDisposable sequentialDisposable = this.IsEnabledMessage;
            while (!sequentialDisposable.isDisposed()) {
                Object obj = atomicReference.get();
                if (obj != null) {
                    if (obj != NotificationLite.COMPLETE) {
                        long j = this.IsEnabledMessageCompanion;
                        if (j != this.ToggleMessage.get()) {
                            this.IsEnabledMessageCompanion = j + 1;
                            atomicReference.lazySet(null);
                            subscriber.onNext(obj);
                        }
                    } else {
                        atomicReference.lazySet(null);
                    }
                    if (!sequentialDisposable.isDisposed()) {
                        int i = this.ColorUtils;
                        MaybeSource<? extends T>[] maybeSourceArr = this.Messages_gKt;
                        if (i == maybeSourceArr.length) {
                            subscriber.onComplete();
                            return;
                        } else {
                            this.ColorUtils = i + 1;
                            maybeSourceArr[i].subscribe(this);
                        }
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
            DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessage, disposable);
        }
    }
}
