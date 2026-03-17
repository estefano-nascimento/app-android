package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableConditionalSubscriber;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableMap<T, U> extends AbstractFlowableWithUpstream<T, U> {
    final Function<? super T, ? extends U> IsEnabledMessage;

    public FlowableMap(Flowable<T> flowable, Function<? super T, ? extends U> function) {
        super(flowable);
        this.IsEnabledMessage = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        if (subscriber instanceof ConditionalSubscriber) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new MapConditionalSubscriber((ConditionalSubscriber) subscriber, this.IsEnabledMessage));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new MapSubscriber(subscriber, this.IsEnabledMessage));
        }
    }

    static final class MapSubscriber<T, U> extends BasicFuseableSubscriber<T, U> {
        final Function<? super T, ? extends U> ColorUtils;

        MapSubscriber(Subscriber<? super U> subscriber, Function<? super T, ? extends U> function) {
            super(subscriber);
            this.ColorUtils = function;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApi) {
                return;
            }
            if (this.WakelockPlusApiCompanion != 0) {
                this.ToggleMessage.onNext(null);
                return;
            }
            try {
                this.ToggleMessage.onNext((Object) ObjectHelper.ColorUtils(this.ColorUtils.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                IsEnabledMessage(th);
            }
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessageCompanion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final U poll() throws Exception {
            T tPoll = this.ToggleMessageCompanion.poll();
            if (tPoll != null) {
                return (U) ObjectHelper.ColorUtils(this.ColorUtils.apply(tPoll), "The mapper function returned a null value.");
            }
            return null;
        }
    }

    static final class MapConditionalSubscriber<T, U> extends BasicFuseableConditionalSubscriber<T, U> {
        final Function<? super T, ? extends U> ColorUtilsCompanion;

        MapConditionalSubscriber(ConditionalSubscriber<? super U> conditionalSubscriber, Function<? super T, ? extends U> function) {
            super(conditionalSubscriber);
            this.ColorUtilsCompanion = function;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtils) {
                return;
            }
            if (this.WakelockPlusApiCompanion != 0) {
                this.Messages_gKt.onNext(null);
                return;
            }
            try {
                this.Messages_gKt.onNext((Object) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                FlutterError(th);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            if (this.ColorUtils) {
                return false;
            }
            try {
                return this.Messages_gKt.IsEnabledMessageCompanion((Object) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The mapper function returned a null value."));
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
        public final U poll() throws Exception {
            T tPoll = this.WakelockPlusApi.poll();
            if (tPoll != null) {
                return (U) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(tPoll), "The mapper function returned a null value.");
            }
            return null;
        }
    }
}
