package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import java.util.Iterator;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableFromIterable<T> extends Flowable<T> {
    final Iterable<? extends T> ColorUtils;

    public FlowableFromIterable(Iterable<? extends T> iterable) {
        this.ColorUtils = iterable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            ColorUtilsCompanion(subscriber, this.ColorUtils.iterator());
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptySubscription.ColorUtils(th, subscriber);
        }
    }

    public static <T> void ColorUtilsCompanion(Subscriber<? super T> subscriber, Iterator<? extends T> it) {
        try {
            if (!it.hasNext()) {
                EmptySubscription.IsEnabledMessage(subscriber);
            } else if (subscriber instanceof ConditionalSubscriber) {
                subscriber.onSubscribe(new IteratorConditionalSubscription((ConditionalSubscriber) subscriber, it));
            } else {
                subscriber.onSubscribe(new IteratorSubscription(subscriber, it));
            }
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptySubscription.ColorUtils(th, subscriber);
        }
    }

    static abstract class BaseRangeSubscription<T> extends BasicQueueSubscription<T> {
        volatile boolean ColorUtils;
        Iterator<? extends T> IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return i & 1;
        }

        abstract void ColorUtilsCompanion();

        abstract void IsEnabledMessageCompanion(long j);

        BaseRangeSubscription(Iterator<? extends T> it) {
            this.IsEnabledMessage = it;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() {
            Iterator<? extends T> it = this.IsEnabledMessage;
            if (it == null) {
                return null;
            }
            if (!this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion = true;
            } else if (!it.hasNext()) {
                return null;
            }
            return (T) ObjectHelper.ColorUtils((Object) this.IsEnabledMessage.next(), "Iterator.next() returned a null value");
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            Iterator<? extends T> it = this.IsEnabledMessage;
            return it == null || !it.hasNext();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j) && BackpressureHelper.ColorUtilsCompanion(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    ColorUtilsCompanion();
                } else {
                    IsEnabledMessageCompanion(j);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.IsEnabledMessage = null;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils = true;
        }
    }

    static final class IteratorSubscription<T> extends BaseRangeSubscription<T> {
        final Subscriber<? super T> FlutterError;

        IteratorSubscription(Subscriber<? super T> subscriber, Iterator<? extends T> it) {
            super(it);
            this.FlutterError = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        final void ColorUtilsCompanion() {
            Iterator<? extends T> it = this.IsEnabledMessage;
            Subscriber<? super T> subscriber = this.FlutterError;
            while (!this.ColorUtils) {
                try {
                    T next = it.next();
                    if (this.ColorUtils) {
                        return;
                    }
                    if (next == null) {
                        subscriber.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    subscriber.onNext(next);
                    if (this.ColorUtils) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.ColorUtils) {
                                return;
                            }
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
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x0058, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessageCompanion(long r9) {
            /*
                r8 = this;
                java.util.Iterator<? extends T> r0 = r8.IsEnabledMessage
                org.reactivestreams.Subscriber<? super T> r1 = r8.FlutterError
            L4:
                r2 = 0
                r4 = r2
            L7:
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 == 0) goto L50
                boolean r6 = r8.ColorUtils
                if (r6 == 0) goto L10
                return
            L10:
                java.lang.Object r6 = r0.next()     // Catch: java.lang.Throwable -> L48
                boolean r7 = r8.ColorUtils
                if (r7 == 0) goto L19
                return
            L19:
                if (r6 != 0) goto L26
                java.lang.NullPointerException r9 = new java.lang.NullPointerException
                java.lang.String r10 = "Iterator.next() returned a null value"
                r9.<init>(r10)
                r1.onError(r9)
                return
            L26:
                r1.onNext(r6)
                boolean r6 = r8.ColorUtils
                if (r6 == 0) goto L2e
                return
            L2e:
                boolean r6 = r0.hasNext()     // Catch: java.lang.Throwable -> L40
                if (r6 != 0) goto L3c
                boolean r9 = r8.ColorUtils
                if (r9 != 0) goto L3b
                r1.onComplete()
            L3b:
                return
            L3c:
                r6 = 1
                long r4 = r4 + r6
                goto L7
            L40:
                r9 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r9)
                r1.onError(r9)
                return
            L48:
                r9 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r9)
                r1.onError(r9)
                return
            L50:
                long r9 = r8.get()
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 != 0) goto L7
                long r9 = -r4
                long r9 = r8.addAndGet(r9)
                int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                if (r2 != 0) goto L4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFromIterable.IteratorSubscription.IsEnabledMessageCompanion(long):void");
        }
    }

    static final class IteratorConditionalSubscription<T> extends BaseRangeSubscription<T> {
        final ConditionalSubscriber<? super T> ColorUtilsCompanion;

        IteratorConditionalSubscription(ConditionalSubscriber<? super T> conditionalSubscriber, Iterator<? extends T> it) {
            super(it);
            this.ColorUtilsCompanion = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        final void ColorUtilsCompanion() {
            Iterator<? extends T> it = this.IsEnabledMessage;
            ConditionalSubscriber<? super T> conditionalSubscriber = this.ColorUtilsCompanion;
            while (!this.ColorUtils) {
                try {
                    T next = it.next();
                    if (this.ColorUtils) {
                        return;
                    }
                    if (next == null) {
                        conditionalSubscriber.onError(new NullPointerException("Iterator.next() returned a null value"));
                        return;
                    }
                    conditionalSubscriber.IsEnabledMessageCompanion(next);
                    if (this.ColorUtils) {
                        return;
                    }
                    try {
                        if (!it.hasNext()) {
                            if (this.ColorUtils) {
                                return;
                            }
                            conditionalSubscriber.onComplete();
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        conditionalSubscriber.onError(th);
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    conditionalSubscriber.onError(th2);
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x005b, code lost:
        
            r9 = addAndGet(-r4);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableFromIterable.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessageCompanion(long r9) {
            /*
                r8 = this;
                java.util.Iterator<? extends T> r0 = r8.IsEnabledMessage
                io.reactivex.internal.fuseable.ConditionalSubscriber<? super T> r1 = r8.ColorUtilsCompanion
            L4:
                r2 = 0
                r4 = r2
            L7:
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 == 0) goto L53
                boolean r6 = r8.ColorUtils
                if (r6 == 0) goto L10
                return
            L10:
                java.lang.Object r6 = r0.next()     // Catch: java.lang.Throwable -> L4b
                boolean r7 = r8.ColorUtils
                if (r7 == 0) goto L19
                return
            L19:
                if (r6 != 0) goto L26
                java.lang.NullPointerException r9 = new java.lang.NullPointerException
                java.lang.String r10 = "Iterator.next() returned a null value"
                r9.<init>(r10)
                r1.onError(r9)
                return
            L26:
                boolean r6 = r1.IsEnabledMessageCompanion(r6)
                boolean r7 = r8.ColorUtils
                if (r7 == 0) goto L2f
                return
            L2f:
                boolean r7 = r0.hasNext()     // Catch: java.lang.Throwable -> L43
                if (r7 != 0) goto L3d
                boolean r9 = r8.ColorUtils
                if (r9 != 0) goto L3c
                r1.onComplete()
            L3c:
                return
            L3d:
                if (r6 == 0) goto L7
                r6 = 1
                long r4 = r4 + r6
                goto L7
            L43:
                r9 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r9)
                r1.onError(r9)
                return
            L4b:
                r9 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r9)
                r1.onError(r9)
                return
            L53:
                long r9 = r8.get()
                int r6 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
                if (r6 != 0) goto L7
                long r9 = -r4
                long r9 = r8.addAndGet(r9)
                int r2 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
                if (r2 != 0) goto L4
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFromIterable.IteratorConditionalSubscription.IsEnabledMessageCompanion(long):void");
        }
    }
}
