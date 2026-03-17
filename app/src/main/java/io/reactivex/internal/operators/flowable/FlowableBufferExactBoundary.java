package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableBufferExactBoundary<T, U extends Collection<? super T>, B> extends AbstractFlowableWithUpstream<T, U> {
    final Publisher<B> ColorUtils;
    final Callable<U> IsEnabledMessage;

    public FlowableBufferExactBoundary(Flowable<T> flowable, Publisher<B> publisher, Callable<U> callable) {
        super(flowable);
        this.ColorUtils = publisher;
        this.IsEnabledMessage = callable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new BufferExactBoundarySubscriber(new SerializedSubscriber(subscriber), this.IsEnabledMessage, this.ColorUtils));
    }

    static final class BufferExactBoundarySubscriber<T, U extends Collection<? super T>, B> extends QueueDrainSubscriber<T, U, U> implements FlowableSubscriber<T>, Subscription, Disposable {
        Subscription ColorUtils;
        final Publisher<B> ColorUtilsCompanion;
        final Callable<U> FlutterError;
        U IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        public final /* synthetic */ boolean ColorUtilsCompanion(Subscriber subscriber, Object obj) {
            this.ICustomTabsCallback.onNext((Collection) obj);
            return true;
        }

        BufferExactBoundarySubscriber(Subscriber<? super U> subscriber, Callable<U> callable, Publisher<B> publisher) {
            super(subscriber, new MpscLinkedQueue());
            this.FlutterError = callable;
            this.ColorUtilsCompanion = publisher;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtils, subscription)) {
                this.ColorUtils = subscription;
                try {
                    this.IsEnabledMessage = (U) ObjectHelper.ColorUtils(this.FlutterError.call(), "The buffer supplied is null");
                    BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                    this.IsEnabledMessageCompanion = bufferBoundarySubscriber;
                    this.ICustomTabsCallback.onSubscribe(this);
                    if (this.WakelockPlusApiCodec) {
                        return;
                    }
                    subscription.request(Long.MAX_VALUE);
                    this.ColorUtilsCompanion.subscribe(bufferBoundarySubscriber);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.WakelockPlusApiCodec = true;
                    subscription.cancel();
                    EmptySubscription.ColorUtils(th, this.ICustomTabsCallback);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            synchronized (this) {
                U u = this.IsEnabledMessage;
                if (u == null) {
                    return;
                }
                u.add(t);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            cancel();
            this.ICustomTabsCallback.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            synchronized (this) {
                U u = this.IsEnabledMessage;
                if (u == null) {
                    return;
                }
                this.IsEnabledMessage = null;
                this._BOUNDARY.offer(u);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                    QueueDrainHelper.ColorUtils(this._BOUNDARY, this.ICustomTabsCallback, false, this, this);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.WakelockPlusApiCodec) {
                return;
            }
            this.WakelockPlusApiCodec = true;
            this.IsEnabledMessageCompanion.dispose();
            this.ColorUtils.cancel();
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                this._BOUNDARY.clear();
            }
        }

        final void IsEnabledMessageCompanion() {
            try {
                U u = (U) ObjectHelper.ColorUtils(this.FlutterError.call(), "The buffer supplied is null");
                synchronized (this) {
                    U u2 = this.IsEnabledMessage;
                    if (u2 == null) {
                        return;
                    }
                    this.IsEnabledMessage = u;
                    ColorUtilsCompanion(u2, this);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                this.ICustomTabsCallback.onError(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            cancel();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCodec;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }

    static final class BufferBoundarySubscriber<T, U extends Collection<? super T>, B> extends DisposableSubscriber<B> {
        final BufferExactBoundarySubscriber<T, U, B> ColorUtils;

        BufferBoundarySubscriber(BufferExactBoundarySubscriber<T, U, B> bufferExactBoundarySubscriber) {
            this.ColorUtils = bufferExactBoundarySubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(B b) {
            this.ColorUtils.IsEnabledMessageCompanion();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ColorUtils.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils.onComplete();
        }
    }
}
