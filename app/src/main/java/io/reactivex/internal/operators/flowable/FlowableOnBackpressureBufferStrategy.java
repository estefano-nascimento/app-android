package io.reactivex.internal.operators.flowable;

import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableOnBackpressureBufferStrategy<T> extends AbstractFlowableWithUpstream<T, T> {
    final Action ColorUtils;
    final long FlutterError;
    final BackpressureOverflowStrategy IsEnabledMessage;

    public FlowableOnBackpressureBufferStrategy(Flowable<T> flowable, long j, Action action, BackpressureOverflowStrategy backpressureOverflowStrategy) {
        super(flowable);
        this.FlutterError = j;
        this.ColorUtils = action;
        this.IsEnabledMessage = backpressureOverflowStrategy;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new OnBackpressureBufferStrategySubscriber(subscriber, this.ColorUtils, this.IsEnabledMessage, this.FlutterError));
    }

    static final class OnBackpressureBufferStrategySubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        final long ColorUtils;
        volatile boolean ColorUtilsCompanion;
        volatile boolean IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        final BackpressureOverflowStrategy Messages_gKt;
        Throwable ToggleMessage;
        Subscription ToggleMessageCompanion;
        final Action WakelockPlusApi;
        final AtomicLong WakelockPlusApiCompanion = new AtomicLong();
        final Deque<T> FlutterError = new ArrayDeque();

        OnBackpressureBufferStrategySubscriber(Subscriber<? super T> subscriber, Action action, BackpressureOverflowStrategy backpressureOverflowStrategy, long j) {
            this.IsEnabledMessageCompanion = subscriber;
            this.WakelockPlusApi = action;
            this.Messages_gKt = backpressureOverflowStrategy;
            this.ColorUtils = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessageCompanion, subscription)) {
                this.ToggleMessageCompanion = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            boolean z;
            boolean z2;
            if (this.IsEnabledMessage) {
                return;
            }
            Deque<T> deque = this.FlutterError;
            synchronized (deque) {
                z = false;
                if (deque.size() == this.ColorUtils) {
                    int i = AnonymousClass1.FlutterError[this.Messages_gKt.ordinal()];
                    z2 = true;
                    if (i == 1) {
                        deque.pollLast();
                        deque.offer(t);
                    } else if (i == 2) {
                        deque.poll();
                        deque.offer(t);
                    }
                    z = true;
                } else {
                    deque.offer(t);
                    z2 = false;
                }
            }
            if (!z) {
                if (z2) {
                    this.ToggleMessageCompanion.cancel();
                    onError(new MissingBackpressureException());
                    return;
                } else {
                    FlutterError();
                    return;
                }
            }
            Action action = this.WakelockPlusApi;
            if (action != null) {
                try {
                    action.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.ToggleMessageCompanion.cancel();
                    onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ToggleMessage = th;
            this.IsEnabledMessage = true;
            FlutterError();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage = true;
            FlutterError();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j);
                FlutterError();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion = true;
            this.ToggleMessageCompanion.cancel();
            if (getAndIncrement() == 0) {
                Deque<T> deque = this.FlutterError;
                synchronized (deque) {
                    deque.clear();
                }
            }
        }

        private void FlutterError() {
            boolean zIsEmpty;
            T tPoll;
            if (getAndIncrement() != 0) {
                return;
            }
            Deque<T> deque = this.FlutterError;
            Subscriber<? super T> subscriber = this.IsEnabledMessageCompanion;
            int iAddAndGet = 1;
            do {
                long j = this.WakelockPlusApiCompanion.get();
                long j2 = 0;
                while (j2 != j) {
                    if (!this.ColorUtilsCompanion) {
                        boolean z = this.IsEnabledMessage;
                        synchronized (deque) {
                            tPoll = deque.poll();
                        }
                        boolean z2 = tPoll == null;
                        if (z) {
                            Throwable th = this.ToggleMessage;
                            if (th != null) {
                                synchronized (deque) {
                                    deque.clear();
                                }
                                subscriber.onError(th);
                                return;
                            } else if (z2) {
                                subscriber.onComplete();
                                return;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j2++;
                    } else {
                        synchronized (deque) {
                            deque.clear();
                        }
                        return;
                    }
                }
                if (j2 == j) {
                    if (!this.ColorUtilsCompanion) {
                        boolean z3 = this.IsEnabledMessage;
                        synchronized (deque) {
                            zIsEmpty = deque.isEmpty();
                        }
                        if (z3) {
                            Throwable th2 = this.ToggleMessage;
                            if (th2 != null) {
                                synchronized (deque) {
                                    deque.clear();
                                }
                                subscriber.onError(th2);
                                return;
                            } else if (zIsEmpty) {
                                subscriber.onComplete();
                                return;
                            }
                        }
                    } else {
                        synchronized (deque) {
                            deque.clear();
                        }
                        return;
                    }
                }
                if (j2 != 0) {
                    BackpressureHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, j2);
                }
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.FlowableOnBackpressureBufferStrategy$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[BackpressureOverflowStrategy.values().length];
            FlutterError = iArr;
            try {
                iArr[BackpressureOverflowStrategy.DROP_LATEST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[BackpressureOverflowStrategy.DROP_OLDEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
