package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableConcatWithSingle<T> extends AbstractFlowableWithUpstream<T, T> {
    final SingleSource<? extends T> ColorUtilsCompanion;

    public FlowableConcatWithSingle(Flowable<T> flowable, SingleSource<? extends T> singleSource) {
        super(flowable);
        this.ColorUtilsCompanion = singleSource;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ConcatWithSubscriber(subscriber, this.ColorUtilsCompanion));
    }

    static final class ConcatWithSubscriber<T> extends SinglePostCompleteSubscriber<T, T> implements SingleObserver<T> {
        SingleSource<? extends T> FlutterError;
        final AtomicReference<Disposable> IsEnabledMessageCompanion;

        ConcatWithSubscriber(Subscriber<? super T> subscriber, SingleSource<? extends T> singleSource) {
            super(subscriber);
            this.FlutterError = singleSource;
            this.IsEnabledMessageCompanion = new AtomicReference<>();
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion, disposable);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.WakelockPlusApi++;
            this.ToggleMessage.onNext((Object) t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ToggleMessage.onError(th);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            FlutterError(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ToggleMessageCompanion = SubscriptionHelper.CANCELLED;
            SingleSource<? extends T> singleSource = this.FlutterError;
            this.FlutterError = null;
            singleSource.subscribe(this);
        }

        @Override // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber, org.reactivestreams.Subscription
        public final void cancel() {
            super.cancel();
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }
    }
}
