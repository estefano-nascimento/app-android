package io.reactivex.internal.operators.single;

import io.reactivex.Flowable;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleFlatMapIterableFlowable<T, R> extends Flowable<R> {
    final SingleSource<T> ColorUtils;
    final Function<? super T, ? extends Iterable<? extends R>> FlutterError;

    public SingleFlatMapIterableFlowable(SingleSource<T> singleSource, Function<? super T, ? extends Iterable<? extends R>> function) {
        this.ColorUtils = singleSource;
        this.FlutterError = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.ColorUtils.subscribe(new FlatMapIterableObserver(subscriber, this.FlutterError));
    }

    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements SingleObserver<T> {
        volatile Iterator<? extends R> ColorUtils;
        final Function<? super T, ? extends Iterable<? extends R>> ColorUtilsCompanion;
        boolean FlutterError;
        volatile boolean IsEnabledMessage;
        final Subscriber<? super R> IsEnabledMessageCompanion;
        Disposable ToggleMessageCompanion;
        final AtomicLong WakelockPlusApi = new AtomicLong();

        FlatMapIterableObserver(Subscriber<? super R> subscriber, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.IsEnabledMessageCompanion = subscriber;
            this.ColorUtilsCompanion = function;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessageCompanion, disposable)) {
                this.ToggleMessageCompanion = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                Iterator<? extends R> it = this.ColorUtilsCompanion.apply(t).iterator();
                if (!it.hasNext()) {
                    this.IsEnabledMessageCompanion.onComplete();
                } else {
                    this.ColorUtils = it;
                    IsEnabledMessageCompanion();
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.ToggleMessageCompanion = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onError(th);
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
            this.IsEnabledMessage = true;
            this.ToggleMessageCompanion.dispose();
            this.ToggleMessageCompanion = DisposableHelper.DISPOSED;
        }

        private void IsEnabledMessageCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super R> subscriber = this.IsEnabledMessageCompanion;
            Iterator<? extends R> it = this.ColorUtils;
            if (this.FlutterError && it != null) {
                subscriber.onNext(null);
                subscriber.onComplete();
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                if (it != null) {
                    long j = this.WakelockPlusApi.get();
                    if (j == Long.MAX_VALUE) {
                        while (!this.IsEnabledMessage) {
                            try {
                                subscriber.onNext(it.next());
                                if (this.IsEnabledMessage) {
                                    return;
                                }
                                try {
                                    if (!it.hasNext()) {
                                        subscriber.onComplete();
                                        return;
                                    }
                                } catch (Throwable th) {
                                    Exceptions.ColorUtils(th);
                                    subscriber.onError(th);
                                    return;
                                }
                            } catch (Throwable th2) {
                                Exceptions.ColorUtils(th2);
                                subscriber.onError(th2);
                                return;
                            }
                        }
                        return;
                    }
                    long j2 = 0;
                    while (j2 != j) {
                        if (this.IsEnabledMessage) {
                            return;
                        }
                        try {
                            subscriber.onNext((Object) ObjectHelper.ColorUtils(it.next(), "The iterator returned a null value"));
                            if (this.IsEnabledMessage) {
                                return;
                            }
                            j2++;
                            try {
                                if (!it.hasNext()) {
                                    subscriber.onComplete();
                                    return;
                                }
                            } catch (Throwable th3) {
                                Exceptions.ColorUtils(th3);
                                subscriber.onError(th3);
                                return;
                            }
                        } catch (Throwable th4) {
                            Exceptions.ColorUtils(th4);
                            subscriber.onError(th4);
                            return;
                        }
                    }
                    if (j2 != 0) {
                        BackpressureHelper.IsEnabledMessageCompanion(this.WakelockPlusApi, j2);
                    }
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
                if (it == null) {
                    it = this.ColorUtils;
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final R poll() throws Exception {
            Iterator<? extends R> it = this.ColorUtils;
            if (it == null) {
                return null;
            }
            R r = (R) ObjectHelper.ColorUtils(it.next(), "The iterator returned a null value");
            if (!it.hasNext()) {
                this.ColorUtils = null;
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
            return this.ColorUtils == null;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ColorUtils = null;
        }
    }
}
