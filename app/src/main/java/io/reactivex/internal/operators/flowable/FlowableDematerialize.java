package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Notification;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableDematerialize<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final Function<? super T, ? extends Notification<R>> ColorUtilsCompanion;

    public FlowableDematerialize(Flowable<T> flowable, Function<? super T, ? extends Notification<R>> function) {
        super(flowable);
        this.ColorUtilsCompanion = function;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new DematerializeSubscriber(subscriber, this.ColorUtilsCompanion));
    }

    static final class DematerializeSubscriber<T, R> implements FlowableSubscriber<T>, Subscription {
        final Function<? super T, ? extends Notification<R>> ColorUtilsCompanion;
        final Subscriber<? super R> FlutterError;
        boolean IsEnabledMessage;
        Subscription IsEnabledMessageCompanion;

        DematerializeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends Notification<R>> function) {
            this.FlutterError = subscriber;
            this.ColorUtilsCompanion = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessageCompanion, subscription)) {
                this.IsEnabledMessageCompanion = subscription;
                this.FlutterError.onSubscribe(this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                if (t instanceof Notification) {
                    Notification notification = (Notification) t;
                    if (notification.isOnError()) {
                        RxJavaPlugins.IsEnabledMessageCompanion(notification.getError());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                Notification notification2 = (Notification) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The selector returned a null Notification");
                if (notification2.isOnError()) {
                    this.IsEnabledMessageCompanion.cancel();
                    onError(notification2.getError());
                } else if (notification2.isOnComplete()) {
                    this.IsEnabledMessageCompanion.cancel();
                    onComplete();
                } else {
                    this.FlutterError.onNext((Object) notification2.getValue());
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.FlutterError.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.FlutterError.onComplete();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.IsEnabledMessageCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessageCompanion.cancel();
        }
    }
}
