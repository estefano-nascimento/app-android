package io.reactivex.internal.operators.completable;

import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.internal.observers.SubscriberCompletableObserver;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableToFlowable<T> extends Flowable<T> {
    final CompletableSource IsEnabledMessage;

    public CompletableToFlowable(CompletableSource completableSource) {
        this.IsEnabledMessage = completableSource;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessage.subscribe(new SubscriberCompletableObserver(subscriber));
    }
}
