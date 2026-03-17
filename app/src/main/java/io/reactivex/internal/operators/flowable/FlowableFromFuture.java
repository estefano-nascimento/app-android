package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableFromFuture<T> extends Flowable<T> {
    final TimeUnit ColorUtilsCompanion;
    final long FlutterError;
    final Future<? extends T> IsEnabledMessageCompanion;

    public FlowableFromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.IsEnabledMessageCompanion = future;
        this.FlutterError = j;
        this.ColorUtilsCompanion = timeUnit;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        DeferredScalarSubscription deferredScalarSubscription = new DeferredScalarSubscription(subscriber);
        subscriber.onSubscribe(deferredScalarSubscription);
        try {
            TimeUnit timeUnit = this.ColorUtilsCompanion;
            T t = timeUnit != null ? this.IsEnabledMessageCompanion.get(this.FlutterError, timeUnit) : this.IsEnabledMessageCompanion.get();
            if (t == null) {
                subscriber.onError(new NullPointerException("The future returned null"));
            } else {
                deferredScalarSubscription.ColorUtils(t);
            }
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            if (deferredScalarSubscription.get() == 4) {
                return;
            }
            subscriber.onError(th);
        }
    }
}
