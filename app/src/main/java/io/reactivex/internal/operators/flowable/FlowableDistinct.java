package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.BasicFuseableSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableDistinct<T, K> extends AbstractFlowableWithUpstream<T, T> {
    final Callable<? extends Collection<? super K>> ColorUtilsCompanion;
    final Function<? super T, K> FlutterError;

    public FlowableDistinct(Flowable<T> flowable, Function<? super T, K> function, Callable<? extends Collection<? super K>> callable) {
        super(flowable);
        this.FlutterError = function;
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DistinctSubscriber(subscriber, this.FlutterError, (Collection) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptySubscription.ColorUtils(th, subscriber);
        }
    }

    static final class DistinctSubscriber<T, K> extends BasicFuseableSubscriber<T, T> {
        final Function<? super T, K> ColorUtilsCompanion;
        final Collection<? super K> IsEnabledMessageCompanion;

        DistinctSubscriber(Subscriber<? super T> subscriber, Function<? super T, K> function, Collection<? super K> collection) {
            super(subscriber);
            this.ColorUtilsCompanion = function;
            this.IsEnabledMessageCompanion = collection;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApi) {
                return;
            }
            if (this.WakelockPlusApiCompanion == 0) {
                try {
                    if (this.IsEnabledMessageCompanion.add(ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The keySelector returned a null key"))) {
                        this.ToggleMessage.onNext((Object) t);
                        return;
                    } else {
                        this.Messages_gKt.request(1L);
                        return;
                    }
                } catch (Throwable th) {
                    IsEnabledMessage(th);
                    return;
                }
            }
            this.ToggleMessage.onNext(null);
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.WakelockPlusApi) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.WakelockPlusApi = true;
            this.IsEnabledMessageCompanion.clear();
            this.ToggleMessage.onError(th);
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.WakelockPlusApi) {
                return;
            }
            this.WakelockPlusApi = true;
            this.IsEnabledMessageCompanion.clear();
            this.ToggleMessage.onComplete();
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            return IsEnabledMessageCompanion(i);
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() throws Exception {
            T tPoll;
            while (true) {
                tPoll = this.ToggleMessageCompanion.poll();
                if (tPoll == null || this.IsEnabledMessageCompanion.add((Object) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(tPoll), "The keySelector returned a null key"))) {
                    break;
                }
                if (this.WakelockPlusApiCompanion == 2) {
                    this.Messages_gKt.request(1L);
                }
            }
            return tPoll;
        }

        @Override // io.reactivex.internal.subscribers.BasicFuseableSubscriber, io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.IsEnabledMessageCompanion.clear();
            super.clear();
        }
    }
}
