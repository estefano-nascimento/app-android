package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableFilter<T> extends AbstractFlowableWithUpstream<T, T> {
    final Predicate<? super T> ColorUtilsCompanion;

    public FlowableFilter(Flowable<T> flowable, Predicate<? super T> predicate) {
        super(flowable);
        this.ColorUtilsCompanion = predicate;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new FilterConditionalSubscriber((ConditionalSubscriber) subscriber, this.ColorUtilsCompanion));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new FilterSubscriber(subscriber, this.ColorUtilsCompanion));
        }
    }

    static final class FilterSubscriber<T> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T> {
        final Predicate<? super T> IsEnabledMessage;

        FilterSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate) {
            super(subscriber);
            this.IsEnabledMessage = predicate;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t)) {
                return;
            }
            this.Messages_gKt.request(1L);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (this.WakelockPlusApi) {
                return false;
            }
            if (this.WakelockPlusApiCompanion != 0) {
                this.ToggleMessage.onNext(null);
                return true;
            }
            try {
                boolean zTest = this.IsEnabledMessage.test(t);
                if (zTest) {
                    this.ToggleMessage.onNext((Object) t);
                }
                return zTest;
            } catch (Throwable th) {
                IsEnabledMessage(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessageCompanion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            QueueSubscription<T> queueSubscription = this.ToggleMessageCompanion;
            Predicate<? super T> predicate = this.IsEnabledMessage;
            while (true) {
                T tPoll = queueSubscription.poll();
                if (tPoll == null) {
                    return null;
                }
                if (predicate.test(tPoll)) {
                    return tPoll;
                }
                if (this.WakelockPlusApiCompanion == 2) {
                    queueSubscription.request(1L);
                }
            }
        }
    }

    static final class FilterConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T> {
        final Predicate<? super T> FlutterError;

        FilterConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Predicate<? super T> predicate) {
            super(conditionalSubscriber);
            this.FlutterError = predicate;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t)) {
                return;
            }
            this.ToggleMessage.request(1L);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (this.ColorUtils) {
                return false;
            }
            if (this.WakelockPlusApiCompanion != 0) {
                return this.Messages_gKt.IsEnabledMessageCompanion(null);
            }
            try {
                return this.FlutterError.test(t) && this.Messages_gKt.IsEnabledMessageCompanion((Object) t);
            } catch (Throwable th) {
                FlutterError(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessage(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            QueueSubscription<T> queueSubscription = this.WakelockPlusApi;
            Predicate<? super T> predicate = this.FlutterError;
            while (true) {
                T tPoll = queueSubscription.poll();
                if (tPoll == null) {
                    return null;
                }
                if (predicate.test(tPoll)) {
                    return tPoll;
                }
                if (this.WakelockPlusApiCompanion == 2) {
                    queueSubscription.request(1L);
                }
            }
        }
    }
}
