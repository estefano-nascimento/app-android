package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableFromCallable<T> extends Flowable<T> implements Callable<T> {
    final Callable<? extends T> IsEnabledMessageCompanion;

    public FlowableFromCallable(Callable<? extends T> callable) {
        this.IsEnabledMessageCompanion = callable;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(subscriber);
        subscriber.onSubscribe(deferredScalarSubscription);
        try {
            deferredScalarSubscription.ColorUtils(ObjectHelper.ColorUtils((Object) this.IsEnabledMessageCompanion.call(), "The callable returned a null value"));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            if (deferredScalarSubscription.get() == 4) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                subscriber.onError(th);
            }
        }
    }

    @Override // java.util.concurrent.Callable
    public final T call() throws Exception {
        return (T) ObjectHelper.ColorUtils((Object) this.IsEnabledMessageCompanion.call(), "The callable returned a null value");
    }
}
