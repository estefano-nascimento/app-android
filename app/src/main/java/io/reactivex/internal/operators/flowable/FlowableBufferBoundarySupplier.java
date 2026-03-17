package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableBufferBoundarySupplier<T, U extends Collection<? super T>, B> extends AbstractFlowableWithUpstream<T, U> {
    final Callable<? extends Publisher<B>> ColorUtilsCompanion;
    final Callable<U> FlutterError;

    public FlowableBufferBoundarySupplier(Flowable<T> flowable, Callable<? extends Publisher<B>> callable, Callable<U> callable2) {
        super(flowable);
        this.ColorUtilsCompanion = callable;
        this.FlutterError = callable2;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new BufferBoundarySupplierSubscriber(new SerializedSubscriber(subscriber), this.FlutterError, this.ColorUtilsCompanion));
    }

    static final class BufferBoundarySupplierSubscriber<T, U extends Collection<? super T>, B> extends QueueDrainSubscriber<T, U, U> implements FlowableSubscriber<T>, Subscription, Disposable {
        final AtomicReference<Disposable> ColorUtils;
        U ColorUtilsCompanion;
        final Callable<? extends Publisher<B>> FlutterError;
        Subscription IsEnabledMessage;
        final Callable<U> IsEnabledMessageCompanion;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        public final /* synthetic */ boolean ColorUtilsCompanion(Subscriber subscriber, Object obj) {
            this.ICustomTabsCallback.onNext((Collection) obj);
            return true;
        }

        BufferBoundarySupplierSubscriber(Subscriber<? super U> subscriber, Callable<U> callable, Callable<? extends Publisher<B>> callable2) {
            super(subscriber, new MpscLinkedQueue());
            this.ColorUtils = new AtomicReference<>();
            this.IsEnabledMessageCompanion = callable;
            this.FlutterError = callable2;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.IsEnabledMessage, subscription)) {
                this.IsEnabledMessage = subscription;
                Subscriber<? super V> subscriber = this.ICustomTabsCallback;
                try {
                    this.ColorUtilsCompanion = (U) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The buffer supplied is null");
                    try {
                        Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.FlutterError.call(), "The boundary publisher supplied is null");
                        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                        this.ColorUtils.set(bufferBoundarySubscriber);
                        subscriber.onSubscribe(this);
                        if (this.WakelockPlusApiCodec) {
                            return;
                        }
                        subscription.request(Long.MAX_VALUE);
                        publisher.subscribe(bufferBoundarySubscriber);
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.WakelockPlusApiCodec = true;
                        subscription.cancel();
                        EmptySubscription.ColorUtils(th, subscriber);
                    }
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    this.WakelockPlusApiCodec = true;
                    subscription.cancel();
                    EmptySubscription.ColorUtils(th2, subscriber);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            synchronized (this) {
                U u = this.ColorUtilsCompanion;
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
                U u = this.ColorUtilsCompanion;
                if (u == null) {
                    return;
                }
                this.ColorUtilsCompanion = null;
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
            this.IsEnabledMessage.cancel();
            DisposableHelper.IsEnabledMessage(this.ColorUtils);
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                this._BOUNDARY.clear();
            }
        }

        final void FlutterError() {
            try {
                U u = (U) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The buffer supplied is null");
                try {
                    Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.FlutterError.call(), "The boundary publisher supplied is null");
                    BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(this);
                    if (DisposableHelper.ColorUtilsCompanion(this.ColorUtils, bufferBoundarySubscriber)) {
                        synchronized (this) {
                            U u2 = this.ColorUtilsCompanion;
                            if (u2 == null) {
                                return;
                            }
                            this.ColorUtilsCompanion = u;
                            publisher.subscribe(bufferBoundarySubscriber);
                            ColorUtilsCompanion(u2, this);
                        }
                    }
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.WakelockPlusApiCodec = true;
                    this.IsEnabledMessage.cancel();
                    this.ICustomTabsCallback.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                cancel();
                this.ICustomTabsCallback.onError(th2);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.cancel();
            DisposableHelper.IsEnabledMessage(this.ColorUtils);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.get() == DisposableHelper.DISPOSED;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }

    static final class BufferBoundarySubscriber<T, U extends Collection<? super T>, B> extends DisposableSubscriber<B> {
        boolean ColorUtilsCompanion;
        final BufferBoundarySupplierSubscriber<T, U, B> IsEnabledMessageCompanion;

        BufferBoundarySubscriber(BufferBoundarySupplierSubscriber<T, U, B> bufferBoundarySupplierSubscriber) {
            this.IsEnabledMessageCompanion = bufferBoundarySupplierSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.ColorUtilsCompanion = true;
                this.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            this.IsEnabledMessageCompanion.FlutterError();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(B b) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            dispose();
            this.IsEnabledMessageCompanion.FlutterError();
        }
    }
}
