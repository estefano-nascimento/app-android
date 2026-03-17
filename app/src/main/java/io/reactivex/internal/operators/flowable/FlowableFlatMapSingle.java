package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableFlatMapSingle<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final int ColorUtils;
    final Function<? super T, ? extends SingleSource<? extends R>> FlutterError;
    final boolean IsEnabledMessage;

    public FlowableFlatMapSingle(Flowable<T> flowable, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z, int i) {
        super(flowable);
        this.FlutterError = function;
        this.IsEnabledMessage = z;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new FlatMapSingleSubscriber(subscriber, this.FlutterError, this.IsEnabledMessage, this.ColorUtils));
    }

    static final class FlatMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super R> ColorUtils;
        final boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        final Function<? super T, ? extends SingleSource<? extends R>> ToggleMessage;
        final int WakelockPlusApiCompanion;
        Subscription WakelockPlusApiCompanionExternalSyntheticLambda0;
        final AtomicLong WakelockPlusApi = new AtomicLong();
        final CompositeDisposable Messages_gKt = new CompositeDisposable();
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final AtomicInteger IsEnabledMessageCompanion = new AtomicInteger(1);
        final AtomicReference<SpscLinkedArrayQueue<R>> ToggleMessageCompanion = new AtomicReference<>();

        FlatMapSingleSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z, int i) {
            this.ColorUtils = subscriber;
            this.ToggleMessage = function;
            this.ColorUtilsCompanion = z;
            this.WakelockPlusApiCompanion = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, subscription)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = subscription;
                this.ColorUtils.onSubscribe(this);
                int i = this.WakelockPlusApiCompanion;
                if (i == Integer.MAX_VALUE) {
                    subscription.request(Long.MAX_VALUE);
                } else {
                    subscription.request(i);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.ColorUtils(this.ToggleMessage.apply(t), "The mapper returned a null SingleSource");
                this.IsEnabledMessageCompanion.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.FlutterError || !this.Messages_gKt.ColorUtilsCompanion(innerObserver)) {
                    return;
                }
                singleSource.subscribe(innerObserver);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.decrementAndGet();
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                if (!this.ColorUtilsCompanion) {
                    this.Messages_gKt.dispose();
                }
                if (getAndIncrement() == 0) {
                    IsEnabledMessageCompanion();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion.decrementAndGet();
            if (getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.FlutterError = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
            this.Messages_gKt.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApi, j);
                if (getAndIncrement() == 0) {
                    IsEnabledMessageCompanion();
                }
            }
        }

        final SpscLinkedArrayQueue<R> IsEnabledMessage() {
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue<R> spscLinkedArrayQueue2 = this.ToggleMessageCompanion.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue<>(Flowable.bufferSize());
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ToggleMessageCompanion, null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x008a, code lost:
        
            if (r10 != r6) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
        
            if (r17.FlutterError == false) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0090, code lost:
        
            r1 = r17.ToggleMessageCompanion.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0098, code lost:
        
            if (r1 == null) goto L94;
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x009a, code lost:
        
            r1.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x00a0, code lost:
        
            if (r17.ColorUtilsCompanion != false) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00aa, code lost:
        
            if (r17.IsEnabledMessage.get() == null) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00ac, code lost:
        
            r2 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r17.IsEnabledMessage);
            r3 = r17.ToggleMessageCompanion.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00ba, code lost:
        
            if (r3 == null) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x00bc, code lost:
        
            r3.clear();
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00bf, code lost:
        
            r1.onError(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x00c2, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x00c7, code lost:
        
            if (r2.get() != 0) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x00c9, code lost:
        
            r6 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00cb, code lost:
        
            r6 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:62:0x00cc, code lost:
        
            r7 = r3.get();
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00d2, code lost:
        
            if (r7 == null) goto L66;
         */
        /* JADX WARN: Code restructure failed: missing block: B:65:0x00d8, code lost:
        
            if (r7.isEmpty() == false) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00da, code lost:
        
            r13 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:67:0x00db, code lost:
        
            if (r6 == false) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00dd, code lost:
        
            if (r13 == false) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x00df, code lost:
        
            r2 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r17.IsEnabledMessage);
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00e5, code lost:
        
            if (r2 == null) goto L73;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x00e7, code lost:
        
            r1.onError(r2);
         */
        /* JADX WARN: Code restructure failed: missing block: B:72:0x00ea, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x00eb, code lost:
        
            r1.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x00ee, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:76:0x00f1, code lost:
        
            if (r10 == 0) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:77:0x00f3, code lost:
        
            io.reactivex.internal.util.BackpressureHelper.IsEnabledMessageCompanion(r17.WakelockPlusApi, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x00fd, code lost:
        
            if (r17.WakelockPlusApiCompanion == Integer.MAX_VALUE) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x00ff, code lost:
        
            r17.WakelockPlusApiCompanionExternalSyntheticLambda0.request(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:80:0x0104, code lost:
        
            r5 = addAndGet(-r5);
         */
        /* JADX WARN: Code restructure failed: missing block: B:94:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessageCompanion() {
            /*
                Method dump skipped, instruction units count: 268
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMapSingle.FlatMapSingleSubscriber.IsEnabledMessageCompanion():void");
        }

        final class InnerObserver extends AtomicReference<Disposable> implements SingleObserver<R>, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
            @Override // io.reactivex.SingleObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onSuccess(R r7) {
                /*
                    r6 = this;
                    io.reactivex.internal.operators.flowable.FlowableFlatMapSingle$FlatMapSingleSubscriber r0 = io.reactivex.internal.operators.flowable.FlowableFlatMapSingle.FlatMapSingleSubscriber.this
                    io.reactivex.disposables.CompositeDisposable r1 = r0.Messages_gKt
                    r1.IsEnabledMessageCompanion(r6)
                    int r1 = r0.get()
                    if (r1 != 0) goto L7c
                    r1 = 0
                    r2 = 1
                    boolean r3 = r0.compareAndSet(r1, r2)
                    if (r3 == 0) goto L7c
                    java.util.concurrent.atomic.AtomicInteger r3 = r0.IsEnabledMessageCompanion
                    int r3 = r3.decrementAndGet()
                    if (r3 != 0) goto L1e
                    r1 = r2
                L1e:
                    java.util.concurrent.atomic.AtomicLong r2 = r0.WakelockPlusApi
                    long r2 = r2.get()
                    r4 = 0
                    int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r2 == 0) goto L69
                    org.reactivestreams.Subscriber<? super R> r2 = r0.ColorUtils
                    r2.onNext(r7)
                    java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.queue.SpscLinkedArrayQueue<R>> r7 = r0.ToggleMessageCompanion
                    java.lang.Object r7 = r7.get()
                    io.reactivex.internal.queue.SpscLinkedArrayQueue r7 = (io.reactivex.internal.queue.SpscLinkedArrayQueue) r7
                    if (r1 == 0) goto L55
                    if (r7 == 0) goto L41
                    boolean r7 = r7.isEmpty()
                    if (r7 == 0) goto L55
                L41:
                    io.reactivex.internal.util.AtomicThrowable r7 = r0.IsEnabledMessage
                    java.lang.Throwable r7 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r7)
                    if (r7 == 0) goto L4f
                    org.reactivestreams.Subscriber<? super R> r0 = r0.ColorUtils
                    r0.onError(r7)
                    return
                L4f:
                    org.reactivestreams.Subscriber<? super R> r7 = r0.ColorUtils
                    r7.onComplete()
                    return
                L55:
                    java.util.concurrent.atomic.AtomicLong r7 = r0.WakelockPlusApi
                    r1 = 1
                    io.reactivex.internal.util.BackpressureHelper.IsEnabledMessageCompanion(r7, r1)
                    int r7 = r0.WakelockPlusApiCompanion
                    r3 = 2147483647(0x7fffffff, float:NaN)
                    if (r7 == r3) goto L72
                    org.reactivestreams.Subscription r7 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0
                    r7.request(r1)
                    goto L72
                L69:
                    io.reactivex.internal.queue.SpscLinkedArrayQueue r1 = r0.IsEnabledMessage()
                    monitor-enter(r1)
                    r1.offer(r7)     // Catch: java.lang.Throwable -> L79
                    monitor-exit(r1)
                L72:
                    int r7 = r0.decrementAndGet()
                    if (r7 != 0) goto L90
                    return
                L79:
                    r7 = move-exception
                    monitor-exit(r1)
                    throw r7
                L7c:
                    io.reactivex.internal.queue.SpscLinkedArrayQueue r1 = r0.IsEnabledMessage()
                    monitor-enter(r1)
                    r1.offer(r7)     // Catch: java.lang.Throwable -> L94
                    monitor-exit(r1)
                    java.util.concurrent.atomic.AtomicInteger r7 = r0.IsEnabledMessageCompanion
                    r7.decrementAndGet()
                    int r7 = r0.getAndIncrement()
                    if (r7 != 0) goto L93
                L90:
                    r0.IsEnabledMessageCompanion()
                L93:
                    return
                L94:
                    r7 = move-exception
                    monitor-exit(r1)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMapSingle.FlatMapSingleSubscriber.InnerObserver.onSuccess(java.lang.Object):void");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                FlatMapSingleSubscriber flatMapSingleSubscriber = FlatMapSingleSubscriber.this;
                flatMapSingleSubscriber.Messages_gKt.IsEnabledMessageCompanion(this);
                if (ExceptionHelper.IsEnabledMessageCompanion(flatMapSingleSubscriber.IsEnabledMessage, th)) {
                    if (!flatMapSingleSubscriber.ColorUtilsCompanion) {
                        flatMapSingleSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                        flatMapSingleSubscriber.Messages_gKt.dispose();
                    } else if (flatMapSingleSubscriber.WakelockPlusApiCompanion != Integer.MAX_VALUE) {
                        flatMapSingleSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda0.request(1L);
                    }
                    flatMapSingleSubscriber.IsEnabledMessageCompanion.decrementAndGet();
                    if (flatMapSingleSubscriber.getAndIncrement() == 0) {
                        flatMapSingleSubscriber.IsEnabledMessageCompanion();
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.disposables.Disposable
            public final boolean isDisposed() {
                return DisposableHelper.FlutterError(get());
            }

            @Override // io.reactivex.disposables.Disposable
            public final void dispose() {
                DisposableHelper.IsEnabledMessage(this);
            }
        }
    }
}
