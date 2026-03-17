package io.reactivex.internal.operators.parallel;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelJoin<T> extends Flowable<T> {
    final int ColorUtils;
    final ParallelFlowable<? extends T> ColorUtilsCompanion;
    final boolean IsEnabledMessage;

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        JoinSubscriptionBase joinSubscription;
        if (this.IsEnabledMessage) {
            joinSubscription = new JoinSubscriptionDelayError(subscriber, this.ColorUtilsCompanion.FlutterError(), this.ColorUtils);
        } else {
            joinSubscription = new JoinSubscription(subscriber, this.ColorUtilsCompanion.FlutterError(), this.ColorUtils);
        }
        subscriber.onSubscribe(joinSubscription);
        this.ColorUtilsCompanion.FlutterError(joinSubscription.ToggleMessageCompanion);
    }

    static abstract class JoinSubscriptionBase<T> extends AtomicInteger implements Subscription {
        volatile boolean ColorUtilsCompanion;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        final JoinInnerSubscriber<T>[] ToggleMessageCompanion;
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final AtomicLong FlutterError = new AtomicLong();
        final AtomicInteger ColorUtils = new AtomicInteger();

        abstract void ColorUtils();

        abstract void ColorUtils(JoinInnerSubscriber<T> joinInnerSubscriber, T t);

        abstract void FlutterError();

        abstract void IsEnabledMessageCompanion(Throwable th);

        JoinSubscriptionBase(Subscriber<? super T> subscriber, int i, int i2) {
            this.IsEnabledMessageCompanion = subscriber;
            JoinInnerSubscriber<T>[] joinInnerSubscriberArr = new JoinInnerSubscriber[i];
            for (int i3 = 0; i3 < i; i3++) {
                joinInnerSubscriberArr[i3] = new JoinInnerSubscriber<>(this, i2);
            }
            this.ToggleMessageCompanion = joinInnerSubscriberArr;
            this.ColorUtils.lazySet(i);
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.FlutterError, j);
                FlutterError();
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            for (JoinInnerSubscriber<T> joinInnerSubscriber : this.ToggleMessageCompanion) {
                SubscriptionHelper.IsEnabledMessage(joinInnerSubscriber);
            }
            if (getAndIncrement() == 0) {
                for (JoinInnerSubscriber<T> joinInnerSubscriber2 : this.ToggleMessageCompanion) {
                    joinInnerSubscriber2.ColorUtils = null;
                }
            }
        }
    }

    static final class JoinSubscription<T> extends JoinSubscriptionBase<T> {
        JoinSubscription(Subscriber<? super T> subscriber, int i, int i2) {
            super(subscriber, i, i2);
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public final void ColorUtils(JoinInnerSubscriber<T> joinInnerSubscriber, T t) {
            int i = 0;
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.FlutterError.get() != 0) {
                    this.IsEnabledMessageCompanion.onNext(t);
                    if (this.FlutterError.get() != Long.MAX_VALUE) {
                        this.FlutterError.decrementAndGet();
                    }
                    joinInnerSubscriber.IsEnabledMessageCompanion();
                } else {
                    SpscArrayQueue spscArrayQueue = joinInnerSubscriber.ColorUtils;
                    if (spscArrayQueue == null) {
                        spscArrayQueue = new SpscArrayQueue(joinInnerSubscriber.IsEnabledMessage);
                        joinInnerSubscriber.ColorUtils = spscArrayQueue;
                    }
                    if (!spscArrayQueue.offer(t)) {
                        JoinInnerSubscriber<T>[] joinInnerSubscriberArr = this.ToggleMessageCompanion;
                        int length = joinInnerSubscriberArr.length;
                        while (i < length) {
                            SubscriptionHelper.IsEnabledMessage(joinInnerSubscriberArr[i]);
                            i++;
                        }
                        MissingBackpressureException missingBackpressureException = new MissingBackpressureException("Queue full?!");
                        if (this.IsEnabledMessage.compareAndSet(null, missingBackpressureException)) {
                            this.IsEnabledMessageCompanion.onError(missingBackpressureException);
                            return;
                        } else {
                            RxJavaPlugins.IsEnabledMessageCompanion(missingBackpressureException);
                            return;
                        }
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SpscArrayQueue spscArrayQueue2 = joinInnerSubscriber.ColorUtils;
                if (spscArrayQueue2 == null) {
                    spscArrayQueue2 = new SpscArrayQueue(joinInnerSubscriber.IsEnabledMessage);
                    joinInnerSubscriber.ColorUtils = spscArrayQueue2;
                }
                if (!spscArrayQueue2.offer(t)) {
                    JoinInnerSubscriber<T>[] joinInnerSubscriberArr2 = this.ToggleMessageCompanion;
                    int length2 = joinInnerSubscriberArr2.length;
                    while (i < length2) {
                        SubscriptionHelper.IsEnabledMessage(joinInnerSubscriberArr2[i]);
                        i++;
                    }
                    IsEnabledMessageCompanion(new MissingBackpressureException("Queue full?!"));
                    return;
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            IsEnabledMessage();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public final void IsEnabledMessageCompanion(Throwable th) {
            if (this.IsEnabledMessage.compareAndSet(null, th)) {
                for (JoinInnerSubscriber<T> joinInnerSubscriber : this.ToggleMessageCompanion) {
                    SubscriptionHelper.IsEnabledMessage(joinInnerSubscriber);
                }
                if (getAndIncrement() == 0) {
                    IsEnabledMessage();
                    return;
                }
                return;
            }
            if (th != this.IsEnabledMessage.get()) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        public final void ColorUtils() {
            this.ColorUtils.decrementAndGet();
            if (getAndIncrement() == 0) {
                IsEnabledMessage();
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        final void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            IsEnabledMessage();
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
        
            if (r12 == false) goto L95;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0076, code lost:
        
            if (r16 == false) goto L96;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0078, code lost:
        
            r3.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x007b, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x007c, code lost:
        
            if (r16 == false) goto L97;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void IsEnabledMessage() {
            /*
                Method dump skipped, instruction units count: 251
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscription.IsEnabledMessage():void");
        }
    }

    static final class JoinSubscriptionDelayError<T> extends JoinSubscriptionBase<T> {
        JoinSubscriptionDelayError(Subscriber<? super T> subscriber, int i, int i2) {
            super(subscriber, i, i2);
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        final void ColorUtils(JoinInnerSubscriber<T> joinInnerSubscriber, T t) {
            if (get() == 0 && compareAndSet(0, 1)) {
                if (this.FlutterError.get() != 0) {
                    this.IsEnabledMessageCompanion.onNext(t);
                    if (this.FlutterError.get() != Long.MAX_VALUE) {
                        this.FlutterError.decrementAndGet();
                    }
                    joinInnerSubscriber.IsEnabledMessageCompanion();
                } else {
                    SpscArrayQueue spscArrayQueue = joinInnerSubscriber.ColorUtils;
                    if (spscArrayQueue == null) {
                        spscArrayQueue = new SpscArrayQueue(joinInnerSubscriber.IsEnabledMessage);
                        joinInnerSubscriber.ColorUtils = spscArrayQueue;
                    }
                    if (!spscArrayQueue.offer(t)) {
                        SubscriptionHelper.IsEnabledMessage(joinInnerSubscriber);
                        ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, new MissingBackpressureException("Queue full?!"));
                        this.ColorUtils.decrementAndGet();
                        ColorUtilsCompanion();
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SpscArrayQueue spscArrayQueue2 = joinInnerSubscriber.ColorUtils;
                if (spscArrayQueue2 == null) {
                    spscArrayQueue2 = new SpscArrayQueue(joinInnerSubscriber.IsEnabledMessage);
                    joinInnerSubscriber.ColorUtils = spscArrayQueue2;
                }
                if (!spscArrayQueue2.offer(t) && SubscriptionHelper.IsEnabledMessage(joinInnerSubscriber)) {
                    ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, new MissingBackpressureException("Queue full?!"));
                    this.ColorUtils.decrementAndGet();
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        final void IsEnabledMessageCompanion(Throwable th) {
            ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th);
            this.ColorUtils.decrementAndGet();
            if (getAndIncrement() == 0) {
                ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        final void ColorUtils() {
            this.ColorUtils.decrementAndGet();
            if (getAndIncrement() == 0) {
                ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionBase
        final void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            ColorUtilsCompanion();
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
        
            if (r12 == false) goto L86;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
        
            if (r16 == false) goto L87;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0064, code lost:
        
            if (r19.IsEnabledMessage.get() == null) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
        
            r3.onError(io.reactivex.internal.util.ExceptionHelper.ColorUtils(r19.IsEnabledMessage));
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0070, code lost:
        
            r3.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0073, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
        
            if (r16 == false) goto L88;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void ColorUtilsCompanion() {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelJoin.JoinSubscriptionDelayError.ColorUtilsCompanion():void");
        }
    }

    static final class JoinInnerSubscriber<T> extends AtomicReference<Subscription> implements FlowableSubscriber<T> {
        volatile SimplePlainQueue<T> ColorUtils;
        long ColorUtilsCompanion;
        final JoinSubscriptionBase<T> FlutterError;
        final int IsEnabledMessage;
        final int IsEnabledMessageCompanion;

        JoinInnerSubscriber(JoinSubscriptionBase<T> joinSubscriptionBase, int i) {
            this.FlutterError = joinSubscriptionBase;
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, this.IsEnabledMessage);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.FlutterError.ColorUtils(this, t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.ColorUtils();
        }

        public final void ColorUtils() {
            long j = this.ColorUtilsCompanion + 1;
            if (j != this.IsEnabledMessageCompanion) {
                this.ColorUtilsCompanion = j;
            } else {
                this.ColorUtilsCompanion = 0L;
                get().request(j);
            }
        }

        public final void IsEnabledMessageCompanion() {
            long j = this.ColorUtilsCompanion + 1;
            if (j < this.IsEnabledMessageCompanion) {
                this.ColorUtilsCompanion = j;
            } else {
                this.ColorUtilsCompanion = 0L;
                get().request(j);
            }
        }
    }
}
