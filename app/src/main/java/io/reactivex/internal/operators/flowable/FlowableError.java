package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableError<T> extends Flowable<T> {
    final Callable<? extends Throwable> IsEnabledMessage;

    public FlowableError(Callable<? extends Throwable> callable) {
        this.IsEnabledMessage = callable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            th = (Throwable) ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            Exceptions.ColorUtils(th);
        }
        EmptySubscription.ColorUtils(th, subscriber);
    }
}
