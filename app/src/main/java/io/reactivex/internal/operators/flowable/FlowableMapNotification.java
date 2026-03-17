package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import java.util.concurrent.Callable;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableMapNotification<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final Callable<? extends R> ColorUtilsCompanion;
    final Function<? super Throwable, ? extends R> FlutterError;
    final Function<? super T, ? extends R> IsEnabledMessage;

    public FlowableMapNotification(Flowable<T> flowable, Function<? super T, ? extends R> function, Function<? super Throwable, ? extends R> function2, Callable<? extends R> callable) {
        super(flowable);
        this.IsEnabledMessage = function;
        this.FlutterError = function2;
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new MapNotificationSubscriber(subscriber, this.IsEnabledMessage, this.FlutterError, this.ColorUtilsCompanion));
    }

    static final class MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
        final Function<? super Throwable, ? extends R> ColorUtils;
        final Function<? super T, ? extends R> FlutterError;
        final Callable<? extends R> IsEnabledMessage;

        MapNotificationSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends R> function, Function<? super Throwable, ? extends R> function2, Callable<? extends R> callable) {
            super(subscriber);
            this.FlutterError = function;
            this.ColorUtils = function2;
            this.IsEnabledMessage = callable;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            try {
                Object objColorUtils = ObjectHelper.ColorUtils(this.FlutterError.apply(t), "The onNext publisher returned is null");
                this.WakelockPlusApi++;
                this.ToggleMessage.onNext(objColorUtils);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ToggleMessage.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            try {
                FlutterError(ObjectHelper.ColorUtils(this.ColorUtils.apply(th), "The onError publisher returned is null"));
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.ToggleMessage.onError(new CompositeException(th, th2));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            try {
                FlutterError(ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "The onComplete publisher returned is null"));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ToggleMessage.onError(th);
            }
        }
    }
}
