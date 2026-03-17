package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.util.ErrorMode;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableConcatMapPublisher<T, R> extends Flowable<R> {
    final Publisher<T> ColorUtils;
    final int ColorUtilsCompanion;
    final ErrorMode FlutterError;
    final Function<? super T, ? extends Publisher<? extends R>> IsEnabledMessageCompanion;

    public FlowableConcatMapPublisher(Publisher<T> publisher, Function<? super T, ? extends Publisher<? extends R>> function, int i, ErrorMode errorMode) {
        this.ColorUtils = publisher;
        this.IsEnabledMessageCompanion = function;
        this.ColorUtilsCompanion = i;
        this.FlutterError = errorMode;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        if (FlowableScalarXMap.ColorUtils(this.ColorUtils, subscriber, this.IsEnabledMessageCompanion)) {
            return;
        }
        this.ColorUtils.subscribe(FlowableConcatMap.IsEnabledMessage(subscriber, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.FlutterError));
    }
}
