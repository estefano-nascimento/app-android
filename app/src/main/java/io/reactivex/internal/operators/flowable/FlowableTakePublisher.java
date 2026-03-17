package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.operators.flowable.FlowableTake;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableTakePublisher<T> extends Flowable<T> {
    final long ColorUtilsCompanion = 1;
    final Publisher<T> IsEnabledMessageCompanion;

    public FlowableTakePublisher(Publisher<T> publisher) {
        this.IsEnabledMessageCompanion = publisher;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe(new FlowableTake.TakeSubscriber(subscriber, this.ColorUtilsCompanion));
    }
}
