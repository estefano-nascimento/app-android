package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Function;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableDistinctUntilChanged<T, K> extends AbstractFlowableWithUpstream<T, T> {
    final Function<? super T, K> ColorUtilsCompanion;
    final BiPredicate<? super K, ? super K> FlutterError;

    public FlowableDistinctUntilChanged(Flowable<T> flowable, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
        super(flowable);
        this.ColorUtilsCompanion = function;
        this.FlutterError = biPredicate;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DistinctUntilChangedConditionalSubscriber((ConditionalSubscriber) subscriber, this.ColorUtilsCompanion, this.FlutterError));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DistinctUntilChangedSubscriber(subscriber, this.ColorUtilsCompanion, this.FlutterError));
        }
    }

    static final class DistinctUntilChangedSubscriber<T, K> extends BasicFuseableSubscriber<T, T> implements ConditionalSubscriber<T> {
        final Function<? super T, K> ColorUtilsCompanion;
        boolean FlutterError;
        final BiPredicate<? super K, ? super K> IsEnabledMessage;
        K IsEnabledMessageCompanion;

        DistinctUntilChangedSubscriber(Subscriber<? super T> subscriber, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            super(subscriber);
            this.ColorUtilsCompanion = function;
            this.IsEnabledMessage = biPredicate;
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
                this.ToggleMessage.onNext((Object) t);
                return true;
            }
            try {
                K kApply = this.ColorUtilsCompanion.apply(t);
                if (this.FlutterError) {
                    boolean zIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion, kApply);
                    this.IsEnabledMessageCompanion = kApply;
                    if (zIsEnabledMessage) {
                        return false;
                    }
                } else {
                    this.FlutterError = true;
                    this.IsEnabledMessageCompanion = kApply;
                }
                this.ToggleMessage.onNext((Object) t);
                return true;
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
            while (true) {
                T tPoll = this.ToggleMessageCompanion.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.ColorUtilsCompanion.apply(tPoll);
                if (!this.FlutterError) {
                    this.FlutterError = true;
                    this.IsEnabledMessageCompanion = kApply;
                    return tPoll;
                }
                boolean zIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(this.IsEnabledMessageCompanion, kApply);
                this.IsEnabledMessageCompanion = kApply;
                if (!zIsEnabledMessage) {
                    return tPoll;
                }
                if (this.WakelockPlusApiCompanion != 1) {
                    this.Messages_gKt.request(1L);
                }
            }
        }
    }

    static final class DistinctUntilChangedConditionalSubscriber<T, K> extends BasicFuseableConditionalSubscriber<T, T> {
        K ColorUtilsCompanion;
        final BiPredicate<? super K, ? super K> FlutterError;
        boolean IsEnabledMessage;
        final Function<? super T, K> IsEnabledMessageCompanion;

        DistinctUntilChangedConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Function<? super T, K> function, BiPredicate<? super K, ? super K> biPredicate) {
            super(conditionalSubscriber);
            this.IsEnabledMessageCompanion = function;
            this.FlutterError = biPredicate;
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
                return this.Messages_gKt.IsEnabledMessageCompanion((Object) t);
            }
            try {
                K kApply = this.IsEnabledMessageCompanion.apply(t);
                if (this.IsEnabledMessage) {
                    boolean zIsEnabledMessage = this.FlutterError.IsEnabledMessage(this.ColorUtilsCompanion, kApply);
                    this.ColorUtilsCompanion = kApply;
                    if (zIsEnabledMessage) {
                        return false;
                    }
                } else {
                    this.IsEnabledMessage = true;
                    this.ColorUtilsCompanion = kApply;
                }
                this.Messages_gKt.onNext((Object) t);
                return true;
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
            while (true) {
                T tPoll = this.WakelockPlusApi.poll();
                if (tPoll == null) {
                    return null;
                }
                K kApply = this.IsEnabledMessageCompanion.apply(tPoll);
                if (!this.IsEnabledMessage) {
                    this.IsEnabledMessage = true;
                    this.ColorUtilsCompanion = kApply;
                    return tPoll;
                }
                boolean zIsEnabledMessage = this.FlutterError.IsEnabledMessage(this.ColorUtilsCompanion, kApply);
                this.ColorUtilsCompanion = kApply;
                if (!zIsEnabledMessage) {
                    return tPoll;
                }
                if (this.WakelockPlusApiCompanion != 1) {
                    this.ToggleMessage.request(1L);
                }
            }
        }
    }
}
