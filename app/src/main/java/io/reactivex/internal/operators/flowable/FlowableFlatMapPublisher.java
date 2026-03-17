package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableFlatMapPublisher<T, U> extends Flowable<U> {
    final Function<? super T, ? extends Publisher<? extends U>> ColorUtils;
    final Publisher<T> ColorUtilsCompanion;
    final int FlutterError;
    final int IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;

    public FlowableFlatMapPublisher(Publisher<T> publisher, Function<? super T, ? extends Publisher<? extends U>> function, boolean z, int i, int i2) {
        this.ColorUtilsCompanion = publisher;
        this.ColorUtils = function;
        this.IsEnabledMessageCompanion = z;
        this.IsEnabledMessage = i;
        this.FlutterError = i2;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        if (FlowableScalarXMap.ColorUtils(this.ColorUtilsCompanion, subscriber, this.ColorUtils)) {
            return;
        }
        this.ColorUtilsCompanion.subscribe(FlowableFlatMap.ColorUtilsCompanion(subscriber, this.ColorUtils, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError));
    }
}
