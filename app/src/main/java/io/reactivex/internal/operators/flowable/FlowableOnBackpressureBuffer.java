package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Action;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableOnBackpressureBuffer<T> extends AbstractFlowableWithUpstream<T, T> {
    final boolean ColorUtils;
    final boolean ColorUtilsCompanion;
    final int FlutterError;
    final Action IsEnabledMessage;

    public FlowableOnBackpressureBuffer(Flowable<T> flowable, int i, boolean z, boolean z2, Action action) {
        super(flowable);
        this.FlutterError = i;
        this.ColorUtilsCompanion = z;
        this.ColorUtils = z2;
        this.IsEnabledMessage = action;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new BackpressureBufferSubscriber(subscriber, this.FlutterError, this.ColorUtilsCompanion, this.ColorUtils, this.IsEnabledMessage));
    }

    static final class BackpressureBufferSubscriber<T> extends BasicIntQueueSubscription<T> implements FlowableSubscriber<T> {
        final boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Subscriber<? super T> FlutterError;
        Throwable IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final Action Messages_gKt;
        final SimplePlainQueue<T> ToggleMessage;
        Subscription ToggleMessageCompanion;
        final AtomicLong WakelockPlusApi = new AtomicLong();
        boolean WakelockPlusApiCompanion;

        BackpressureBufferSubscriber(Subscriber<? super T> subscriber, int i, boolean z, boolean z2, Action action) {
            SimplePlainQueue<T> spscArrayQueue;
            this.FlutterError = subscriber;
            this.Messages_gKt = action;
            this.ColorUtils = z2;
            if (z) {
                spscArrayQueue = new SpscLinkedArrayQueue<>(i);
            } else {
                spscArrayQueue = new SpscArrayQueue<>(i);
            }
            this.ToggleMessage = spscArrayQueue;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessageCompanion, subscription)) {
                this.ToggleMessageCompanion = subscription;
                this.FlutterError.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ToggleMessage.offer(t)) {
                if (this.WakelockPlusApiCompanion) {
                    this.FlutterError.onNext(null);
                    return;
                } else {
                    IsEnabledMessage();
                    return;
                }
            }
            this.ToggleMessageCompanion.cancel();
            MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Buffer is full");
            try {
                this.Messages_gKt.run();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                missingBackpressureException.initCause(th);
            }
            onError(missingBackpressureException);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage = th;
            this.IsEnabledMessageCompanion = true;
            if (this.WakelockPlusApiCompanion) {
                this.FlutterError.onError(th);
            } else {
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion = true;
            if (this.WakelockPlusApiCompanion) {
                this.FlutterError.onComplete();
            } else {
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (this.WakelockPlusApiCompanion || !SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                return;
            }
            BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApi, j);
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.ToggleMessageCompanion.cancel();
            if (getAndIncrement() == 0) {
                this.ToggleMessage.clear();
            }
        }

        private void IsEnabledMessage() {
            if (getAndIncrement() == 0) {
                SimplePlainQueue<T> simplePlainQueue = this.ToggleMessage;
                Subscriber<? super T> subscriber = this.FlutterError;
                int iAddAndGet = 1;
                while (!IsEnabledMessage(this.IsEnabledMessageCompanion, simplePlainQueue.isEmpty(), subscriber)) {
                    long j = this.WakelockPlusApi.get();
                    long j2 = 0;
                    while (j2 != j) {
                        boolean z = this.IsEnabledMessageCompanion;
                        T tPoll = simplePlainQueue.poll();
                        boolean z2 = tPoll == null;
                        if (!IsEnabledMessage(z, z2, subscriber)) {
                            if (z2) {
                                break;
                            }
                            subscriber.onNext(tPoll);
                            j2++;
                        } else {
                            return;
                        }
                    }
                    if (j2 == j && IsEnabledMessage(this.IsEnabledMessageCompanion, simplePlainQueue.isEmpty(), subscriber)) {
                        return;
                    }
                    if (j2 != 0 && j != Long.MAX_VALUE) {
                        this.WakelockPlusApi.addAndGet(-j2);
                    }
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        private boolean IsEnabledMessage(boolean z, boolean z2, Subscriber<? super T> subscriber) {
            if (this.ColorUtilsCompanion) {
                this.ToggleMessage.clear();
                return true;
            }
            if (!z) {
                return false;
            }
            if (this.ColorUtils) {
                if (!z2) {
                    return false;
                }
                Throwable th = this.IsEnabledMessage;
                if (th != null) {
                    subscriber.onError(th);
                } else {
                    subscriber.onComplete();
                }
                return true;
            }
            Throwable th2 = this.IsEnabledMessage;
            if (th2 != null) {
                this.ToggleMessage.clear();
                subscriber.onError(th2);
                return true;
            }
            if (!z2) {
                return false;
            }
            subscriber.onComplete();
            return true;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            return this.ToggleMessage.poll();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ToggleMessage.clear();
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ToggleMessage.isEmpty();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 2) == 0) {
                return 0;
            }
            this.WakelockPlusApiCompanion = true;
            return 2;
        }
    }
}
