package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableMap;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableMapPublisher<T, U> extends Flowable<U> {
    final Publisher<T> FlutterError;
    final Function<? super T, ? extends U> IsEnabledMessageCompanion;

    public FlowableMapPublisher(Publisher<T> publisher, Function<? super T, ? extends U> function) {
        this.FlutterError = publisher;
        this.IsEnabledMessageCompanion = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        this.FlutterError.subscribe(new FlowableMap.MapSubscriber(subscriber, this.IsEnabledMessageCompanion));
    }
}
