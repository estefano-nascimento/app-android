package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Notification;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableMaterialize<T> extends AbstractFlowableWithUpstream<T, Notification<T>> {
    public FlowableMaterialize(Flowable<T> flowable) {
        super(flowable);
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Notification<T>> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new MaterializeSubscriber(subscriber));
    }

    static final class MaterializeSubscriber<T> extends SinglePostCompleteSubscriber<T, Notification<T>> {
        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
        public final /* synthetic */ void ColorUtilsCompanion(Object obj) {
            Notification notification = (Notification) obj;
            if (notification.isOnError()) {
                RxJavaPlugins.IsEnabledMessageCompanion(notification.getError());
            }
        }

        MaterializeSubscriber(Subscriber<? super Notification<T>> subscriber) {
            super(subscriber);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.WakelockPlusApi++;
            this.ToggleMessage.onNext(Notification.createOnNext(t));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            FlutterError(Notification.createOnError(th));
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            FlutterError(Notification.createOnComplete());
        }
    }
}
