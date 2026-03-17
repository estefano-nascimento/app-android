package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractFlowableWithUpstream<T, U> {
    final Function<? super Open, ? extends Publisher<? extends Close>> ColorUtilsCompanion;
    final Callable<U> FlutterError;
    final Publisher<? extends Open> IsEnabledMessage;

    public FlowableBufferBoundary(Flowable<T> flowable, Publisher<? extends Open> publisher, Function<? super Open, ? extends Publisher<? extends Close>> function, Callable<U> callable) {
        super(flowable);
        this.IsEnabledMessage = publisher;
        this.ColorUtilsCompanion = function;
        this.FlutterError = callable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        BufferBoundarySubscriber bufferBoundarySubscriber = new BufferBoundarySubscriber(subscriber, this.IsEnabledMessage, this.ColorUtilsCompanion, this.FlutterError);
        subscriber.onSubscribe(bufferBoundarySubscriber);
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) bufferBoundarySubscriber);
    }

    static final class BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        final Callable<C> ColorUtilsCompanion;
        final Function<? super Open, ? extends Publisher<? extends Close>> FlutterError;
        final Publisher<? extends Open> IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        long Messages_gKt;
        final Subscriber<? super C> ToggleMessage;
        volatile boolean WakelockPlusApi;
        long WakelockPlusApiCompanion;
        final SpscLinkedArrayQueue<C> WakelockPlusApiCompanionExternalSyntheticLambda1 = new SpscLinkedArrayQueue<>(Flowable.bufferSize());
        final CompositeDisposable ArtificialStackFrames = new CompositeDisposable();
        final AtomicLong WakelockPlusApiCompanioncodec2 = new AtomicLong();
        final AtomicReference<Subscription> WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicReference<>();
        Map<Long, C> ColorUtils = new LinkedHashMap();
        final AtomicThrowable ToggleMessageCompanion = new AtomicThrowable();

        BufferBoundarySubscriber(Subscriber<? super C> subscriber, Publisher<? extends Open> publisher, Function<? super Open, ? extends Publisher<? extends Close>> function, Callable<C> callable) {
            this.ToggleMessage = subscriber;
            this.ColorUtilsCompanion = callable;
            this.IsEnabledMessage = publisher;
            this.FlutterError = function;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0, subscription)) {
                BufferOpenSubscriber bufferOpenSubscriber = new BufferOpenSubscriber(this);
                this.ArtificialStackFrames.ColorUtilsCompanion(bufferOpenSubscriber);
                this.IsEnabledMessage.subscribe(bufferOpenSubscriber);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            synchronized (this) {
                Map<Long, C> map = this.ColorUtils;
                if (map == null) {
                    return;
                }
                Iterator<C> it = map.values().iterator();
                while (it.hasNext()) {
                    it.next().add(t);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ArtificialStackFrames.dispose();
            synchronized (this) {
                Map<Long, C> map = this.ColorUtils;
                if (map == null) {
                    return;
                }
                Iterator<C> it = map.values().iterator();
                while (it.hasNext()) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.offer(it.next());
                }
                this.ColorUtils = null;
                this.WakelockPlusApi = true;
                ColorUtilsCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, j);
            ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0)) {
                this.IsEnabledMessageCompanion = true;
                this.ArtificialStackFrames.dispose();
                synchronized (this) {
                    this.ColorUtils = null;
                }
                if (getAndIncrement() != 0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1.clear();
                }
            }
        }

        final void IsEnabledMessageCompanion(BufferCloseSubscriber<T, C> bufferCloseSubscriber, long j) {
            boolean z;
            this.ArtificialStackFrames.IsEnabledMessageCompanion(bufferCloseSubscriber);
            if (this.ArtificialStackFrames.IsEnabledMessageCompanion() == 0) {
                SubscriptionHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                z = true;
            } else {
                z = false;
            }
            synchronized (this) {
                Map<Long, C> map = this.ColorUtils;
                if (map == null) {
                    return;
                }
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.offer(map.remove(Long.valueOf(j)));
                if (z) {
                    this.WakelockPlusApi = true;
                }
                ColorUtilsCompanion();
            }
        }

        final void ColorUtilsCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            long j = this.WakelockPlusApiCompanion;
            Subscriber<? super C> subscriber = this.ToggleMessage;
            SpscLinkedArrayQueue<C> spscLinkedArrayQueue = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            int iAddAndGet = 1;
            do {
                long j2 = this.WakelockPlusApiCompanioncodec2.get();
                while (j != j2) {
                    if (this.IsEnabledMessageCompanion) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    boolean z = this.WakelockPlusApi;
                    if (z && this.ToggleMessageCompanion.get() != null) {
                        spscLinkedArrayQueue.clear();
                        subscriber.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                        return;
                    }
                    C cPoll = spscLinkedArrayQueue.poll();
                    boolean z2 = cPoll == null;
                    if (!z || !z2) {
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(cPoll);
                        j++;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (j == j2) {
                    if (this.IsEnabledMessageCompanion) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    if (this.WakelockPlusApi) {
                        if (this.ToggleMessageCompanion.get() != null) {
                            spscLinkedArrayQueue.clear();
                            subscriber.onError(ExceptionHelper.ColorUtils(this.ToggleMessageCompanion));
                            return;
                        } else if (spscLinkedArrayQueue.isEmpty()) {
                            subscriber.onComplete();
                            return;
                        }
                    }
                }
                this.WakelockPlusApiCompanion = j;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        static final class BufferOpenSubscriber<Open> extends AtomicReference<Subscription> implements FlowableSubscriber<Open>, Disposable {
            final BufferBoundarySubscriber<?, ?, Open, ?> IsEnabledMessageCompanion;

            BufferOpenSubscriber(BufferBoundarySubscriber<?, ?, Open, ?> bufferBoundarySubscriber) {
                this.IsEnabledMessageCompanion = bufferBoundarySubscriber;
            }

            @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
            public final void onSubscribe(Subscription subscription) {
                SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
            }

            @Override // org.reactivestreams.Subscriber
            public final void onNext(Open open) {
                BufferBoundarySubscriber<?, ?, Open, ?> bufferBoundarySubscriber = this.IsEnabledMessageCompanion;
                try {
                    Collection collection = (Collection) ObjectHelper.ColorUtils(bufferBoundarySubscriber.ColorUtilsCompanion.call(), "The bufferSupplier returned a null Collection");
                    Publisher publisher = (Publisher) ObjectHelper.ColorUtils(bufferBoundarySubscriber.FlutterError.apply(open), "The bufferClose returned a null Publisher");
                    long j = bufferBoundarySubscriber.Messages_gKt;
                    bufferBoundarySubscriber.Messages_gKt = 1 + j;
                    synchronized (bufferBoundarySubscriber) {
                        Map<Long, C> map = bufferBoundarySubscriber.ColorUtils;
                        if (map == null) {
                            return;
                        }
                        map.put(Long.valueOf(j), (C) collection);
                        BufferCloseSubscriber bufferCloseSubscriber = new BufferCloseSubscriber(bufferBoundarySubscriber, j);
                        bufferBoundarySubscriber.ArtificialStackFrames.ColorUtilsCompanion(bufferCloseSubscriber);
                        publisher.subscribe(bufferCloseSubscriber);
                    }
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    SubscriptionHelper.IsEnabledMessage(bufferBoundarySubscriber.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    bufferBoundarySubscriber.onError(th);
                }
            }

            @Override // org.reactivestreams.Subscriber
            public final void onError(Throwable th) {
                lazySet(SubscriptionHelper.CANCELLED);
                BufferBoundarySubscriber<?, ?, Open, ?> bufferBoundarySubscriber = this.IsEnabledMessageCompanion;
                SubscriptionHelper.IsEnabledMessage(bufferBoundarySubscriber.WakelockPlusApiCompanionExternalSyntheticLambda0);
                bufferBoundarySubscriber.ArtificialStackFrames.IsEnabledMessageCompanion(this);
                bufferBoundarySubscriber.onError(th);
            }

            @Override // org.reactivestreams.Subscriber
            public final void onComplete() {
                lazySet(SubscriptionHelper.CANCELLED);
                BufferBoundarySubscriber<?, ?, Open, ?> bufferBoundarySubscriber = this.IsEnabledMessageCompanion;
                bufferBoundarySubscriber.ArtificialStackFrames.IsEnabledMessageCompanion(this);
                if (bufferBoundarySubscriber.ArtificialStackFrames.IsEnabledMessageCompanion() == 0) {
                    SubscriptionHelper.IsEnabledMessage(bufferBoundarySubscriber.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    bufferBoundarySubscriber.WakelockPlusApi = true;
                    bufferBoundarySubscriber.ColorUtilsCompanion();
                }
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                SubscriptionHelper.IsEnabledMessage(this);
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return get() == SubscriptionHelper.CANCELLED;
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                this.ArtificialStackFrames.dispose();
                synchronized (this) {
                    this.ColorUtils = null;
                }
                this.WakelockPlusApi = true;
                ColorUtilsCompanion();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }

    static final class BufferCloseSubscriber<T, C extends Collection<? super T>> extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {
        final long FlutterError;
        final BufferBoundarySubscriber<T, C, ?, ?> IsEnabledMessageCompanion;

        BufferCloseSubscriber(BufferBoundarySubscriber<T, C, ?, ?> bufferBoundarySubscriber, long j) {
            this.IsEnabledMessageCompanion = bufferBoundarySubscriber;
            this.FlutterError = j;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            SubscriptionHelper.ColorUtils(this, subscription, Long.MAX_VALUE);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(Object obj) {
            Subscription subscription = get();
            if (subscription != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                subscription.cancel();
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this, this.FlutterError);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (get() != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                BufferBoundarySubscriber<T, C, ?, ?> bufferBoundarySubscriber = this.IsEnabledMessageCompanion;
                SubscriptionHelper.IsEnabledMessage(bufferBoundarySubscriber.WakelockPlusApiCompanionExternalSyntheticLambda0);
                bufferBoundarySubscriber.ArtificialStackFrames.IsEnabledMessageCompanion(this);
                bufferBoundarySubscriber.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (get() != SubscriptionHelper.CANCELLED) {
                lazySet(SubscriptionHelper.CANCELLED);
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this, this.FlutterError);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            SubscriptionHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }
    }
}
