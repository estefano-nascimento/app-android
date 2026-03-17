package io.reactivex.internal.operators.flowable;

import defpackage.ColorUtils;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableScalarXMap {
    private FlowableScalarXMap() {
        throw new IllegalStateException("No instances!");
    }

    public static <T, R> boolean ColorUtils(Publisher<T> publisher, Subscriber<? super R> subscriber, Function<? super T, ? extends Publisher<? extends R>> function) {
        if (!(publisher instanceof Callable)) {
            return false;
        }
        try {
            ColorUtils colorUtils = (Object) ((Callable) publisher).call();
            if (colorUtils == null) {
                EmptySubscription.IsEnabledMessage(subscriber);
                return true;
            }
            try {
                Publisher publisher2 = (Publisher) ObjectHelper.ColorUtils(function.apply(colorUtils), "The mapper returned a null Publisher");
                if (publisher2 instanceof Callable) {
                    try {
                        Object objCall = ((Callable) publisher2).call();
                        if (objCall == null) {
                            EmptySubscription.IsEnabledMessage(subscriber);
                            return true;
                        }
                        subscriber.onSubscribe(new ScalarSubscription(subscriber, objCall));
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        EmptySubscription.ColorUtils(th, subscriber);
                        return true;
                    }
                } else {
                    publisher2.subscribe(subscriber);
                }
                return true;
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                EmptySubscription.ColorUtils(th2, subscriber);
                return true;
            }
        } catch (Throwable th3) {
            Exceptions.ColorUtils(th3);
            EmptySubscription.ColorUtils(th3, subscriber);
            return true;
        }
    }

    public static <T, U> Flowable<U> ColorUtilsCompanion(T t, Function<? super T, ? extends Publisher<? extends U>> function) {
        return RxJavaPlugins.ColorUtilsCompanion(new ScalarXMapFlowable(t, function));
    }

    static final class ScalarXMapFlowable<T, R> extends Flowable<R> {
        final T ColorUtils;
        final Function<? super T, ? extends Publisher<? extends R>> IsEnabledMessage;

        ScalarXMapFlowable(T t, Function<? super T, ? extends Publisher<? extends R>> function) {
            this.ColorUtils = t;
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.Flowable
        public final void subscribeActual(Subscriber<? super R> subscriber) {
            try {
                Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(this.ColorUtils), "The mapper returned a null Publisher");
                if (publisher instanceof Callable) {
                    try {
                        Object objCall = ((Callable) publisher).call();
                        if (objCall == null) {
                            EmptySubscription.IsEnabledMessage(subscriber);
                            return;
                        } else {
                            subscriber.onSubscribe(new ScalarSubscription(subscriber, objCall));
                            return;
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        EmptySubscription.ColorUtils(th, subscriber);
                        return;
                    }
                }
                publisher.subscribe(subscriber);
            } catch (Throwable th2) {
                EmptySubscription.ColorUtils(th2, subscriber);
            }
        }
    }
}
