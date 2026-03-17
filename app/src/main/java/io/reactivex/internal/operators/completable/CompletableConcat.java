package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueSubscription;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableConcat extends Completable {
    final int FlutterError;
    final Publisher<? extends CompletableSource> IsEnabledMessageCompanion;

    public CompletableConcat(Publisher<? extends CompletableSource> publisher, int i) {
        this.IsEnabledMessageCompanion = publisher;
        this.FlutterError = i;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessageCompanion.subscribe(new CompletableConcatSubscriber(completableObserver, this.FlutterError));
    }

    static final class CompletableConcatSubscriber extends AtomicInteger implements FlowableSubscriber<CompletableSource>, Disposable {
        Subscription ArtificialStackFrames;
        int ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final CompletableObserver FlutterError;
        volatile boolean IsEnabledMessage;
        final int Messages_gKt;
        final int ToggleMessage;
        SimpleQueue<CompletableSource> ToggleMessageCompanion;
        int WakelockPlusApiCompanion;
        final ConcatInnerObserver IsEnabledMessageCompanion = new ConcatInnerObserver(this);
        final AtomicBoolean WakelockPlusApi = new AtomicBoolean();

        @Override // org.reactivestreams.Subscriber
        public final /* synthetic */ void onNext(Object obj) {
            CompletableSource completableSource = (CompletableSource) obj;
            if (this.WakelockPlusApiCompanion == 0 && !this.ToggleMessageCompanion.offer(completableSource)) {
                onError(new MissingBackpressureException());
            } else {
                ColorUtilsCompanion();
            }
        }

        CompletableConcatSubscriber(CompletableObserver completableObserver, int i) {
            this.FlutterError = completableObserver;
            this.Messages_gKt = i;
            this.ToggleMessage = i - (i >> 2);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ArtificialStackFrames, subscription)) {
                this.ArtificialStackFrames = subscription;
                int i = this.Messages_gKt;
                long j = i == Integer.MAX_VALUE ? Long.MAX_VALUE : i;
                if (subscription instanceof QueueSubscription) {
                    QueueSubscription queueSubscription = (QueueSubscription) subscription;
                    int iColorUtilsCompanion = queueSubscription.ColorUtilsCompanion(3);
                    if (iColorUtilsCompanion == 1) {
                        this.WakelockPlusApiCompanion = iColorUtilsCompanion;
                        this.ToggleMessageCompanion = queueSubscription;
                        this.IsEnabledMessage = true;
                        this.FlutterError.onSubscribe(this);
                        ColorUtilsCompanion();
                        return;
                    }
                    if (iColorUtilsCompanion == 2) {
                        this.WakelockPlusApiCompanion = iColorUtilsCompanion;
                        this.ToggleMessageCompanion = queueSubscription;
                        this.FlutterError.onSubscribe(this);
                        subscription.request(j);
                        return;
                    }
                }
                if (this.Messages_gKt == Integer.MAX_VALUE) {
                    this.ToggleMessageCompanion = new SpscLinkedArrayQueue(Flowable.bufferSize());
                } else {
                    this.ToggleMessageCompanion = new SpscArrayQueue(this.Messages_gKt);
                }
                this.FlutterError.onSubscribe(this);
                subscription.request(j);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.WakelockPlusApi.compareAndSet(false, true)) {
                DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
                this.FlutterError.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage = true;
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ArtificialStackFrames.cancel();
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.IsEnabledMessageCompanion.get());
        }

        final void ColorUtilsCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            while (!isDisposed()) {
                if (!this.ColorUtilsCompanion) {
                    boolean z = this.IsEnabledMessage;
                    try {
                        CompletableSource completableSourcePoll = this.ToggleMessageCompanion.poll();
                        boolean z2 = completableSourcePoll == null;
                        if (z && z2) {
                            if (this.WakelockPlusApi.compareAndSet(false, true)) {
                                this.FlutterError.onComplete();
                                return;
                            }
                            return;
                        } else if (!z2) {
                            this.ColorUtilsCompanion = true;
                            completableSourcePoll.subscribe(this.IsEnabledMessageCompanion);
                            if (this.WakelockPlusApiCompanion != 1) {
                                int i = this.ColorUtils + 1;
                                if (i == this.ToggleMessage) {
                                    this.ColorUtils = 0;
                                    this.ArtificialStackFrames.request(i);
                                } else {
                                    this.ColorUtils = i;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        IsEnabledMessageCompanion(th);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }

        final void IsEnabledMessageCompanion(Throwable th) {
            if (this.WakelockPlusApi.compareAndSet(false, true)) {
                this.ArtificialStackFrames.cancel();
                this.FlutterError.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        static final class ConcatInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {
            final CompletableConcatSubscriber ColorUtils;

            ConcatInnerObserver(CompletableConcatSubscriber completableConcatSubscriber) {
                this.ColorUtils = completableConcatSubscriber;
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                this.ColorUtils.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                CompletableConcatSubscriber completableConcatSubscriber = this.ColorUtils;
                completableConcatSubscriber.ColorUtilsCompanion = false;
                completableConcatSubscriber.ColorUtilsCompanion();
            }
        }
    }
}
