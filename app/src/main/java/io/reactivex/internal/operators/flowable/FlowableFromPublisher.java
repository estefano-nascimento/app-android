package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableFromPublisher<T> extends Flowable<T> {
    final Publisher<? extends T> IsEnabledMessageCompanion;

    public FlowableFromPublisher(Publisher<? extends T> publisher) {
        this.IsEnabledMessageCompanion = publisher;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe(subscriber);
    }
}
