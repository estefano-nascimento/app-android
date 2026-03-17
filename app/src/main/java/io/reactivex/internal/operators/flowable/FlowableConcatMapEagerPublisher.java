package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableConcatMapEager;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableConcatMapEagerPublisher<T, R> extends Flowable<R> {
    final ErrorMode ColorUtils;
    final Publisher<T> ColorUtilsCompanion;
    final int FlutterError;
    final int IsEnabledMessage;
    final Function<? super T, ? extends Publisher<? extends R>> IsEnabledMessageCompanion;

    public FlowableConcatMapEagerPublisher(Publisher<T> publisher, Function<? super T, ? extends Publisher<? extends R>> function, int i, int i2, ErrorMode errorMode) {
        this.ColorUtilsCompanion = publisher;
        this.IsEnabledMessageCompanion = function;
        this.IsEnabledMessage = i;
        this.FlutterError = i2;
        this.ColorUtils = errorMode;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.ColorUtilsCompanion.subscribe(new FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(subscriber, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ColorUtils));
    }
}
