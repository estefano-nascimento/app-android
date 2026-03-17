package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.DisposableSubscriber;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableWindowBoundarySelector<T, B, V> extends AbstractFlowableWithUpstream<T, Flowable<T>> {
    final int ColorUtils;
    final Publisher<B> FlutterError;
    final Function<? super B, ? extends Publisher<V>> IsEnabledMessage;

    public FlowableWindowBoundarySelector(Flowable<T> flowable, Publisher<B> publisher, Function<? super B, ? extends Publisher<V>> function, int i) {
        super(flowable);
        this.FlutterError = publisher;
        this.IsEnabledMessage = function;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Flowable<T>> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new WindowBoundaryMainSubscriber(new SerializedSubscriber(subscriber), this.FlutterError, this.IsEnabledMessage, this.ColorUtils));
    }

    static final class WindowBoundaryMainSubscriber<T, B, V> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription {
        final CompositeDisposable ColorUtils;
        final Function<? super B, ? extends Publisher<V>> ColorUtilsCompanion;
        final int FlutterError;
        final Publisher<B> IsEnabledMessage;
        final AtomicReference<Disposable> IsEnabledMessageCompanion;
        final AtomicBoolean Messages_gKt;
        final List<UnicastProcessor<T>> ToggleMessage;
        final AtomicLong WakelockPlusApi;
        Subscription WakelockPlusApiCompanion;

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        public final boolean ColorUtilsCompanion(Subscriber<? super Flowable<T>> subscriber, Object obj) {
            return false;
        }

        WindowBoundaryMainSubscriber(Subscriber<? super Flowable<T>> subscriber, Publisher<B> publisher, Function<? super B, ? extends Publisher<V>> function, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.IsEnabledMessageCompanion = new AtomicReference<>();
            AtomicLong atomicLong = new AtomicLong();
            this.WakelockPlusApi = atomicLong;
            this.Messages_gKt = new AtomicBoolean();
            this.IsEnabledMessage = publisher;
            this.ColorUtilsCompanion = function;
            this.FlutterError = i;
            this.ColorUtils = new CompositeDisposable();
            this.ToggleMessage = new ArrayList();
            atomicLong.lazySet(1L);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanion, subscription)) {
                this.WakelockPlusApiCompanion = subscription;
                this.ICustomTabsCallback.onSubscribe(this);
                if (this.Messages_gKt.get()) {
                    return;
                }
                OperatorWindowBoundaryOpenSubscriber operatorWindowBoundaryOpenSubscriber = new OperatorWindowBoundaryOpenSubscriber(this);
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, null, operatorWindowBoundaryOpenSubscriber)) {
                    subscription.request(Long.MAX_VALUE);
                    this.IsEnabledMessage.subscribe(operatorWindowBoundaryOpenSubscriber);
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                return;
            }
            if (this.CoroutineDebuggingKt.get() == 0 && this.CoroutineDebuggingKt.compareAndSet(0, 1)) {
                Iterator<UnicastProcessor<T>> it = this.ToggleMessage.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (this.CoroutineDebuggingKt.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this._BOUNDARY.offer((U) NotificationLite.IsEnabledMessageCompanion(t));
                if (this.CoroutineDebuggingKt.getAndIncrement() != 0) {
                    return;
                }
            }
            FlutterError();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.ICustomTabsCallbackDefault = th;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                FlutterError();
            }
            if (this.WakelockPlusApi.decrementAndGet() == 0) {
                this.ColorUtils.dispose();
            }
            this.ICustomTabsCallback.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                return;
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                FlutterError();
            }
            if (this.WakelockPlusApi.decrementAndGet() == 0) {
                this.ColorUtils.dispose();
            }
            this.ICustomTabsCallback.onComplete();
        }

        final void IsEnabledMessage(Throwable th) {
            this.WakelockPlusApiCompanion.cancel();
            this.ColorUtils.dispose();
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            this.ICustomTabsCallback.onError(th);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.Messages_gKt.compareAndSet(false, true)) {
                DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
                if (this.WakelockPlusApi.decrementAndGet() == 0) {
                    this.WakelockPlusApiCompanion.cancel();
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        final void FlutterError() {
            SimpleQueue simpleQueue = this._BOUNDARY;
            Subscriber<? super V> subscriber = this.ICustomTabsCallback;
            List<UnicastProcessor<T>> list = this.ToggleMessage;
            int iAddAndGet = 1;
            while (true) {
                boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Object objPoll = simpleQueue.poll();
                boolean z2 = objPoll == null;
                if (z && z2) {
                    this.ColorUtils.dispose();
                    DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
                    Throwable th = this.ICustomTabsCallbackDefault;
                    if (th != null) {
                        Iterator<UnicastProcessor<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<UnicastProcessor<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    list.clear();
                    return;
                }
                if (!z2) {
                    if (objPoll instanceof WindowOperation) {
                        WindowOperation windowOperation = (WindowOperation) objPoll;
                        if (windowOperation.IsEnabledMessage != null) {
                            if (list.remove(windowOperation.IsEnabledMessage)) {
                                windowOperation.IsEnabledMessage.onComplete();
                                if (this.WakelockPlusApi.decrementAndGet() == 0) {
                                    this.ColorUtils.dispose();
                                    DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
                                    return;
                                }
                            } else {
                                continue;
                            }
                        } else if (!this.Messages_gKt.get()) {
                            UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.FlutterError);
                            long j = this._CREATION.get();
                            if (j != 0) {
                                list.add(unicastProcessorIsEnabledMessageCompanion);
                                subscriber.onNext(unicastProcessorIsEnabledMessageCompanion);
                                if (j != Long.MAX_VALUE) {
                                    this._CREATION.addAndGet(-1L);
                                }
                                try {
                                    Publisher publisher = (Publisher) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(windowOperation.IsEnabledMessageCompanion), "The publisher supplied is null");
                                    OperatorWindowBoundaryCloseSubscriber operatorWindowBoundaryCloseSubscriber = new OperatorWindowBoundaryCloseSubscriber(this, unicastProcessorIsEnabledMessageCompanion);
                                    if (this.ColorUtils.ColorUtilsCompanion(operatorWindowBoundaryCloseSubscriber)) {
                                        this.WakelockPlusApi.getAndIncrement();
                                        publisher.subscribe(operatorWindowBoundaryCloseSubscriber);
                                    }
                                } catch (Throwable th2) {
                                    cancel();
                                    subscriber.onError(th2);
                                }
                            } else {
                                cancel();
                                subscriber.onError(new MissingBackpressureException("Could not deliver new window due to lack of requests"));
                            }
                        }
                    } else {
                        Iterator<UnicastProcessor<T>> it3 = list.iterator();
                        while (it3.hasNext()) {
                            it3.next().onNext(NotificationLite.ColorUtilsCompanion(objPoll));
                        }
                    }
                } else {
                    iAddAndGet = this.CoroutineDebuggingKt.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }

    static final class WindowOperation<T, B> {
        final UnicastProcessor<T> IsEnabledMessage;
        final B IsEnabledMessageCompanion;

        WindowOperation(UnicastProcessor<T> unicastProcessor, B b) {
            this.IsEnabledMessage = unicastProcessor;
            this.IsEnabledMessageCompanion = b;
        }
    }

    static final class OperatorWindowBoundaryOpenSubscriber<T, B> extends DisposableSubscriber<B> {
        final WindowBoundaryMainSubscriber<T, B, ?> FlutterError;

        OperatorWindowBoundaryOpenSubscriber(WindowBoundaryMainSubscriber<T, B, ?> windowBoundaryMainSubscriber) {
            this.FlutterError = windowBoundaryMainSubscriber;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.IsEnabledMessage(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.onComplete();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(B b) {
            WindowBoundaryMainSubscriber<T, B, ?> windowBoundaryMainSubscriber = this.FlutterError;
            windowBoundaryMainSubscriber._BOUNDARY.offer((U) new WindowOperation(null, b));
            if (windowBoundaryMainSubscriber.CoroutineDebuggingKt.getAndIncrement() == 0) {
                windowBoundaryMainSubscriber.FlutterError();
            }
        }
    }

    static final class OperatorWindowBoundaryCloseSubscriber<T, V> extends DisposableSubscriber<V> {
        final WindowBoundaryMainSubscriber<T, ?, V> ColorUtils;
        final UnicastProcessor<T> ColorUtilsCompanion;
        boolean IsEnabledMessage;

        OperatorWindowBoundaryCloseSubscriber(WindowBoundaryMainSubscriber<T, ?, V> windowBoundaryMainSubscriber, UnicastProcessor<T> unicastProcessor) {
            this.ColorUtils = windowBoundaryMainSubscriber;
            this.ColorUtilsCompanion = unicastProcessor;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.ColorUtils.IsEnabledMessage(th);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            WindowBoundaryMainSubscriber<T, ?, V> windowBoundaryMainSubscriber = this.ColorUtils;
            windowBoundaryMainSubscriber.ColorUtils.IsEnabledMessageCompanion(this);
            windowBoundaryMainSubscriber._BOUNDARY.offer((U) new WindowOperation(this.ColorUtilsCompanion, null));
            if (windowBoundaryMainSubscriber.CoroutineDebuggingKt.getAndIncrement() == 0) {
                windowBoundaryMainSubscriber.FlutterError();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(V v) {
            dispose();
            onComplete();
        }
    }
}
