package io.reactivex.internal.operators.maybe;

import io.reactivex.Flowable;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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
public final class MaybeFlatMapIterableFlowable<T, R> extends Flowable<R> {
    final MaybeSource<T> ColorUtilsCompanion;
    final Function<? super T, ? extends Iterable<? extends R>> FlutterError;

    public MaybeFlatMapIterableFlowable(MaybeSource<T> maybeSource, Function<? super T, ? extends Iterable<? extends R>> function) {
        this.ColorUtilsCompanion = maybeSource;
        this.FlutterError = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.ColorUtilsCompanion.subscribe(new FlatMapIterableObserver(subscriber, this.FlutterError));
    }

    static final class FlatMapIterableObserver<T, R> extends BasicIntQueueSubscription<R> implements MaybeObserver<T> {
        volatile Iterator<? extends R> ColorUtils;
        boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        final Subscriber<? super R> IsEnabledMessage;
        final Function<? super T, ? extends Iterable<? extends R>> IsEnabledMessageCompanion;
        Disposable ToggleMessageCompanion;
        final AtomicLong WakelockPlusApiCompanion = new AtomicLong();

        FlatMapIterableObserver(Subscriber<? super R> subscriber, Function<? super T, ? extends Iterable<? extends R>> function) {
            this.IsEnabledMessage = subscriber;
            this.IsEnabledMessageCompanion = function;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessageCompanion, disposable)) {
                this.ToggleMessageCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            try {
                Iterator<? extends R> it = this.IsEnabledMessageCompanion.apply(t).iterator();
                if (!it.hasNext()) {
                    this.IsEnabledMessage.onComplete();
                } else {
                    this.ColorUtils = it;
                    ColorUtils();
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.ToggleMessageCompanion = DisposableHelper.DISPOSED;
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j);
                ColorUtils();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.FlutterError = true;
            this.ToggleMessageCompanion.dispose();
            this.ToggleMessageCompanion = DisposableHelper.DISPOSED;
        }

        private void ColorUtils() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super R> subscriber = this.IsEnabledMessage;
            Iterator<? extends R> it = this.ColorUtils;
            if (this.ColorUtilsCompanion && it != null) {
                subscriber.onNext(null);
                subscriber.onComplete();
                return;
            }
            int iAddAndGet = 1;
            while (true) {
                if (it != null) {
                    long j = this.WakelockPlusApiCompanion.get();
                    if (j == Long.MAX_VALUE) {
                        while (!this.FlutterError) {
                            try {
                                subscriber.onNext(it.next());
                                if (this.FlutterError) {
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
                        if (this.FlutterError) {
                            return;
                        }
                        try {
                            subscriber.onNext((Object) ObjectHelper.ColorUtils(it.next(), "The iterator returned a null value"));
                            if (this.FlutterError) {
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
                        BackpressureHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, j2);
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
            this.ColorUtilsCompanion = true;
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
