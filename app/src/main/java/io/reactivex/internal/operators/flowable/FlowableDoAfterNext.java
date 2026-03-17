package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDoAfterNext<T> extends AbstractFlowableWithUpstream<T, T> {
    final Consumer<? super T> ColorUtils;

    public FlowableDoAfterNext(Flowable<T> flowable, Consumer<? super T> consumer) {
        super(flowable);
        this.ColorUtils = consumer;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DoAfterConditionalSubscriber((ConditionalSubscriber) subscriber, this.ColorUtils));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DoAfterSubscriber(subscriber, this.ColorUtils));
        }
    }

    static final class DoAfterSubscriber<T> extends BasicFuseableSubscriber<T, T> {
        final Consumer<? super T> IsEnabledMessageCompanion;

        DoAfterSubscriber(Subscriber<? super T> subscriber, Consumer<? super T> consumer) {
            super(subscriber);
            this.IsEnabledMessageCompanion = consumer;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApi) {
                return;
            }
            this.ToggleMessage.onNext((Object) t);
            if (this.WakelockPlusApiCompanion == 0) {
                try {
                    this.IsEnabledMessageCompanion.accept(t);
                } catch (Throwable th) {
                    IsEnabledMessage(th);
                }
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessageCompanion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll = this.ToggleMessageCompanion.poll();
            if (tPoll != null) {
                this.IsEnabledMessageCompanion.accept(tPoll);
            }
            return tPoll;
        }
    }

    static final class DoAfterConditionalSubscriber<T> extends BasicFuseableConditionalSubscriber<T, T> {
        final Consumer<? super T> IsEnabledMessageCompanion;

        DoAfterConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Consumer<? super T> consumer) {
            super(conditionalSubscriber);
            this.IsEnabledMessageCompanion = consumer;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.Messages_gKt.onNext((Object) t);
            if (this.WakelockPlusApiCompanion == 0) {
                try {
                    this.IsEnabledMessageCompanion.accept(t);
                } catch (Throwable th) {
                    FlutterError(th);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            boolean zIsEnabledMessageCompanion = this.Messages_gKt.IsEnabledMessageCompanion((Object) t);
            try {
                this.IsEnabledMessageCompanion.accept(t);
            } catch (Throwable th) {
                FlutterError(th);
            }
            return zIsEnabledMessageCompanion;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessage(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll = this.WakelockPlusApi.poll();
            if (tPoll != null) {
                this.IsEnabledMessageCompanion.accept(tPoll);
            }
            return tPoll;
        }
    }
}
