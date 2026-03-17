package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableRangeLong extends Flowable<Long> {
    final long ColorUtilsCompanion;
    final long FlutterError;

    public FlowableRangeLong(long j, long j2) {
        this.FlutterError = j;
        this.ColorUtilsCompanion = j + j2;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Long> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            subscriber.onSubscribe(new RangeConditionalSubscription((ConditionalSubscriber) subscriber, this.FlutterError, this.ColorUtilsCompanion));
        } else {
            subscriber.onSubscribe(new RangeSubscription(subscriber, this.FlutterError, this.ColorUtilsCompanion));
        }
    }

    static abstract class BaseRangeSubscription extends BasicQueueSubscription<Long> {
        final long FlutterError;
        long IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return i & 1;
        }

        abstract void FlutterError();

        abstract void FlutterError(long j);

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public /* synthetic */ Object poll() throws Exception {
            long j = this.IsEnabledMessage;
            if (j == this.FlutterError) {
                return null;
            }
            this.IsEnabledMessage = 1 + j;
            return Long.valueOf(j);
        }

        BaseRangeSubscription(long j, long j2) {
            this.IsEnabledMessage = j;
            this.FlutterError = j2;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j) && BackpressureHelper.ColorUtilsCompanion(this, j) == 0) {
                if (j == Long.MAX_VALUE) {
                    FlutterError();
                } else {
                    FlutterError(j);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.IsEnabledMessage == this.FlutterError;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.IsEnabledMessage = this.FlutterError;
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessageCompanion = true;
        }
    }

    static final class RangeSubscription extends BaseRangeSubscription {
        final Subscriber<? super Long> ColorUtils;

        RangeSubscription(Subscriber<? super Long> subscriber, long j, long j2) {
            super(j, j2);
            this.ColorUtils = subscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        final void FlutterError() {
            long j = this.FlutterError;
            Subscriber<? super Long> subscriber = this.ColorUtils;
            for (long j2 = this.IsEnabledMessage; j2 != j; j2++) {
                if (this.IsEnabledMessageCompanion) {
                    return;
                }
                subscriber.onNext(Long.valueOf(j2));
            }
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            subscriber.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x0036, code lost:
        
            r11.IsEnabledMessage = r2;
            r12 = addAndGet(-r7);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void FlutterError(long r12) {
            /*
                r11 = this;
                long r0 = r11.FlutterError
                long r2 = r11.IsEnabledMessage
                org.reactivestreams.Subscriber<? super java.lang.Long> r4 = r11.ColorUtils
            L6:
                r5 = 0
                r7 = r5
            L9:
                int r9 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
                if (r9 == 0) goto L22
                int r9 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r9 == 0) goto L22
                boolean r9 = r11.IsEnabledMessageCompanion
                if (r9 == 0) goto L16
                return
            L16:
                java.lang.Long r9 = java.lang.Long.valueOf(r2)
                r4.onNext(r9)
                r9 = 1
                long r7 = r7 + r9
                long r2 = r2 + r9
                goto L9
            L22:
                int r12 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r12 != 0) goto L2e
                boolean r12 = r11.IsEnabledMessageCompanion
                if (r12 != 0) goto L2d
                r4.onComplete()
            L2d:
                return
            L2e:
                long r12 = r11.get()
                int r9 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
                if (r9 != 0) goto L9
                r11.IsEnabledMessage = r2
                long r12 = -r7
                long r12 = r11.addAndGet(r12)
                int r5 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
                if (r5 != 0) goto L6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRangeLong.RangeSubscription.FlutterError(long):void");
        }
    }

    static final class RangeConditionalSubscription extends BaseRangeSubscription {
        final ConditionalSubscriber<? super Long> ColorUtilsCompanion;

        RangeConditionalSubscription(ConditionalSubscriber<? super Long> conditionalSubscriber, long j, long j2) {
            super(j, j2);
            this.ColorUtilsCompanion = conditionalSubscriber;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        final void FlutterError() {
            long j = this.FlutterError;
            ConditionalSubscriber<? super Long> conditionalSubscriber = this.ColorUtilsCompanion;
            for (long j2 = this.IsEnabledMessage; j2 != j; j2++) {
                if (this.IsEnabledMessageCompanion) {
                    return;
                }
                conditionalSubscriber.IsEnabledMessageCompanion(Long.valueOf(j2));
            }
            if (this.IsEnabledMessageCompanion) {
                return;
            }
            conditionalSubscriber.onComplete();
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0039, code lost:
        
            r12.IsEnabledMessage = r2;
            r13 = addAndGet(-r7);
         */
        @Override // io.reactivex.internal.operators.flowable.FlowableRangeLong.BaseRangeSubscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void FlutterError(long r13) {
            /*
                r12 = this;
                long r0 = r12.FlutterError
                long r2 = r12.IsEnabledMessage
                io.reactivex.internal.fuseable.ConditionalSubscriber<? super java.lang.Long> r4 = r12.ColorUtilsCompanion
            L6:
                r5 = 0
                r7 = r5
            L9:
                int r9 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
                if (r9 == 0) goto L25
                int r9 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r9 == 0) goto L25
                boolean r9 = r12.IsEnabledMessageCompanion
                if (r9 == 0) goto L16
                return
            L16:
                java.lang.Long r9 = java.lang.Long.valueOf(r2)
                boolean r9 = r4.IsEnabledMessageCompanion(r9)
                r10 = 1
                if (r9 == 0) goto L23
                long r7 = r7 + r10
            L23:
                long r2 = r2 + r10
                goto L9
            L25:
                int r13 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r13 != 0) goto L31
                boolean r13 = r12.IsEnabledMessageCompanion
                if (r13 != 0) goto L30
                r4.onComplete()
            L30:
                return
            L31:
                long r13 = r12.get()
                int r9 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
                if (r9 != 0) goto L9
                r12.IsEnabledMessage = r2
                long r13 = -r7
                long r13 = r12.addAndGet(r13)
                int r5 = (r13 > r5 ? 1 : (r13 == r5 ? 0 : -1))
                if (r5 != 0) goto L6
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableRangeLong.RangeConditionalSubscription.FlutterError(long):void");
        }
    }
}
