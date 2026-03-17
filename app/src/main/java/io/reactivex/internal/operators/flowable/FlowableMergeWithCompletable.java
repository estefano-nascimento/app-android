package io.reactivex.internal.operators.flowable;

import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HalfSerializer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableMergeWithCompletable<T> extends AbstractFlowableWithUpstream<T, T> {
    final CompletableSource ColorUtilsCompanion;

    public FlowableMergeWithCompletable(Flowable<T> flowable, CompletableSource completableSource) {
        super(flowable);
        this.ColorUtilsCompanion = completableSource;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        MergeWithSubscriber mergeWithSubscriber = new MergeWithSubscriber(subscriber);
        subscriber.onSubscribe(mergeWithSubscriber);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) mergeWithSubscriber);
        this.ColorUtilsCompanion.subscribe(mergeWithSubscriber.WakelockPlusApi);
    }

    static final class MergeWithSubscriber<T> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super T> ColorUtils;
        volatile boolean IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final AtomicReference<Subscription> FlutterError = new AtomicReference<>();
        final OtherObserver WakelockPlusApi = new OtherObserver(this);
        final AtomicThrowable ColorUtilsCompanion = new AtomicThrowable();
        final AtomicLong ToggleMessage = new AtomicLong();

        MergeWithSubscriber(Subscriber<? super T> subscriber) {
            this.ColorUtils = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.IsEnabledMessageCompanion(this.FlutterError, this.ToggleMessage, subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            HalfSerializer.ColorUtilsCompanion(this.ColorUtils, t, this, this.ColorUtilsCompanion);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
            HalfSerializer.ColorUtilsCompanion((Subscriber<?>) this.ColorUtils, th, (AtomicInteger) this, this.ColorUtilsCompanion);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage = true;
            if (this.IsEnabledMessageCompanion) {
                HalfSerializer.ColorUtils(this.ColorUtils, this, this.ColorUtilsCompanion);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            SubscriptionHelper.ColorUtilsCompanion(this.FlutterError, this.ToggleMessage, j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            SubscriptionHelper.IsEnabledMessage(this.FlutterError);
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApi);
        }

        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {
            final MergeWithSubscriber<?> ColorUtils;

            OtherObserver(MergeWithSubscriber<?> mergeWithSubscriber) {
                this.ColorUtils = mergeWithSubscriber;
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                MergeWithSubscriber<?> mergeWithSubscriber = this.ColorUtils;
                SubscriptionHelper.IsEnabledMessage(mergeWithSubscriber.FlutterError);
                HalfSerializer.ColorUtilsCompanion((Subscriber<?>) mergeWithSubscriber.ColorUtils, th, (AtomicInteger) mergeWithSubscriber, mergeWithSubscriber.ColorUtilsCompanion);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                MergeWithSubscriber<?> mergeWithSubscriber = this.ColorUtils;
                mergeWithSubscriber.IsEnabledMessageCompanion = true;
                if (mergeWithSubscriber.IsEnabledMessage) {
                    HalfSerializer.ColorUtils(mergeWithSubscriber.ColorUtils, mergeWithSubscriber, mergeWithSubscriber.ColorUtilsCompanion);
                }
            }
        }
    }
}
