package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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
public final class FlowableFlatMapMaybe<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final int ColorUtilsCompanion;
    final Function<? super T, ? extends MaybeSource<? extends R>> FlutterError;
    final boolean IsEnabledMessage;

    public FlowableFlatMapMaybe(Flowable<T> flowable, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z, int i) {
        super(flowable);
        this.FlutterError = function;
        this.IsEnabledMessage = z;
        this.ColorUtilsCompanion = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new FlatMapMaybeSubscriber(subscriber, this.FlutterError, this.IsEnabledMessage, this.ColorUtilsCompanion));
    }

    static final class FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super R> ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final boolean IsEnabledMessageCompanion;
        final int Messages_gKt;
        final Function<? super T, ? extends MaybeSource<? extends R>> WakelockPlusApi;
        Subscription WakelockPlusApiCodec;
        final AtomicLong ToggleMessageCompanion = new AtomicLong();
        final CompositeDisposable ToggleMessage = new CompositeDisposable();
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final AtomicInteger FlutterError = new AtomicInteger(1);
        final AtomicReference<SpscLinkedArrayQueue<R>> WakelockPlusApiCompanion = new AtomicReference<>();

        FlatMapMaybeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z, int i) {
            this.ColorUtils = subscriber;
            this.WakelockPlusApi = function;
            this.IsEnabledMessageCompanion = z;
            this.Messages_gKt = i;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCodec, subscription)) {
                this.WakelockPlusApiCodec = subscription;
                this.ColorUtils.onSubscribe(this);
                int i = this.Messages_gKt;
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
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.ColorUtils(this.WakelockPlusApi.apply(t), "The mapper returned a null MaybeSource");
                this.FlutterError.getAndIncrement();
                InnerObserver innerObserver = new InnerObserver();
                if (this.ColorUtilsCompanion || !this.ToggleMessage.ColorUtilsCompanion(innerObserver)) {
                    return;
                }
                maybeSource.subscribe(innerObserver);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApiCodec.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.FlutterError.decrementAndGet();
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                if (!this.IsEnabledMessageCompanion) {
                    this.ToggleMessage.dispose();
                }
                if (getAndIncrement() == 0) {
                    IsEnabledMessage();
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.FlutterError.decrementAndGet();
            if (getAndIncrement() == 0) {
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion = true;
            this.WakelockPlusApiCodec.cancel();
            this.ToggleMessage.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, j);
                if (getAndIncrement() == 0) {
                    IsEnabledMessage();
                }
            }
        }

        final SpscLinkedArrayQueue<R> IsEnabledMessageCompanion() {
            SpscLinkedArrayQueue<R> spscLinkedArrayQueue;
            do {
                SpscLinkedArrayQueue<R> spscLinkedArrayQueue2 = this.WakelockPlusApiCompanion.get();
                if (spscLinkedArrayQueue2 != null) {
                    return spscLinkedArrayQueue2;
                }
                spscLinkedArrayQueue = new SpscLinkedArrayQueue<>(Flowable.bufferSize());
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanion, null, spscLinkedArrayQueue));
            return spscLinkedArrayQueue;
        }

        /* JADX WARN: Code restructure failed: missing block: B:42:0x008a, code lost:
        
            if (r10 != r6) goto L75;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
        
            if (r17.ColorUtilsCompanion == false) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0090, code lost:
        
            r1 = r17.WakelockPlusApiCompanion.get();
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
        
            if (r17.IsEnabledMessageCompanion != false) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00aa, code lost:
        
            if (r17.IsEnabledMessage.get() == null) goto L58;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00ac, code lost:
        
            r2 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r17.IsEnabledMessage);
            r3 = r17.WakelockPlusApiCompanion.get();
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
        
            io.reactivex.internal.util.BackpressureHelper.IsEnabledMessageCompanion(r17.ToggleMessageCompanion, r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x00fd, code lost:
        
            if (r17.Messages_gKt == Integer.MAX_VALUE) goto L80;
         */
        /* JADX WARN: Code restructure failed: missing block: B:79:0x00ff, code lost:
        
            r17.WakelockPlusApiCodec.request(r10);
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
        final void IsEnabledMessage() {
            /*
                Method dump skipped, instruction units count: 268
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe.FlatMapMaybeSubscriber.IsEnabledMessage():void");
        }

        final class InnerObserver extends AtomicReference<Disposable> implements MaybeObserver<R>, Disposable {
            InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
            @Override // io.reactivex.MaybeObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void onSuccess(R r7) {
                /*
                    r6 = this;
                    io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe$FlatMapMaybeSubscriber r0 = io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe.FlatMapMaybeSubscriber.this
                    io.reactivex.disposables.CompositeDisposable r1 = r0.ToggleMessage
                    r1.IsEnabledMessageCompanion(r6)
                    int r1 = r0.get()
                    if (r1 != 0) goto L7c
                    r1 = 0
                    r2 = 1
                    boolean r3 = r0.compareAndSet(r1, r2)
                    if (r3 == 0) goto L7c
                    java.util.concurrent.atomic.AtomicInteger r3 = r0.FlutterError
                    int r3 = r3.decrementAndGet()
                    if (r3 != 0) goto L1e
                    r1 = r2
                L1e:
                    java.util.concurrent.atomic.AtomicLong r2 = r0.ToggleMessageCompanion
                    long r2 = r2.get()
                    r4 = 0
                    int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r2 == 0) goto L69
                    org.reactivestreams.Subscriber<? super R> r2 = r0.ColorUtils
                    r2.onNext(r7)
                    java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.queue.SpscLinkedArrayQueue<R>> r7 = r0.WakelockPlusApiCompanion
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
                    java.util.concurrent.atomic.AtomicLong r7 = r0.ToggleMessageCompanion
                    r1 = 1
                    io.reactivex.internal.util.BackpressureHelper.IsEnabledMessageCompanion(r7, r1)
                    int r7 = r0.Messages_gKt
                    r3 = 2147483647(0x7fffffff, float:NaN)
                    if (r7 == r3) goto L72
                    org.reactivestreams.Subscription r7 = r0.WakelockPlusApiCodec
                    r7.request(r1)
                    goto L72
                L69:
                    io.reactivex.internal.queue.SpscLinkedArrayQueue r1 = r0.IsEnabledMessageCompanion()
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
                    io.reactivex.internal.queue.SpscLinkedArrayQueue r1 = r0.IsEnabledMessageCompanion()
                    monitor-enter(r1)
                    r1.offer(r7)     // Catch: java.lang.Throwable -> L94
                    monitor-exit(r1)
                    java.util.concurrent.atomic.AtomicInteger r7 = r0.FlutterError
                    r7.decrementAndGet()
                    int r7 = r0.getAndIncrement()
                    if (r7 != 0) goto L93
                L90:
                    r0.IsEnabledMessage()
                L93:
                    return
                L94:
                    r7 = move-exception
                    monitor-exit(r1)
                    throw r7
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableFlatMapMaybe.FlatMapMaybeSubscriber.InnerObserver.onSuccess(java.lang.Object):void");
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                FlatMapMaybeSubscriber flatMapMaybeSubscriber = FlatMapMaybeSubscriber.this;
                flatMapMaybeSubscriber.ToggleMessage.IsEnabledMessageCompanion(this);
                if (ExceptionHelper.IsEnabledMessageCompanion(flatMapMaybeSubscriber.IsEnabledMessage, th)) {
                    if (!flatMapMaybeSubscriber.IsEnabledMessageCompanion) {
                        flatMapMaybeSubscriber.WakelockPlusApiCodec.cancel();
                        flatMapMaybeSubscriber.ToggleMessage.dispose();
                    } else if (flatMapMaybeSubscriber.Messages_gKt != Integer.MAX_VALUE) {
                        flatMapMaybeSubscriber.WakelockPlusApiCodec.request(1L);
                    }
                    flatMapMaybeSubscriber.FlutterError.decrementAndGet();
                    if (flatMapMaybeSubscriber.getAndIncrement() == 0) {
                        flatMapMaybeSubscriber.IsEnabledMessage();
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                FlatMapMaybeSubscriber flatMapMaybeSubscriber = FlatMapMaybeSubscriber.this;
                flatMapMaybeSubscriber.ToggleMessage.IsEnabledMessageCompanion(this);
                if (flatMapMaybeSubscriber.get() == 0) {
                    if (flatMapMaybeSubscriber.compareAndSet(0, 1)) {
                        boolean z = flatMapMaybeSubscriber.FlutterError.decrementAndGet() == 0;
                        SpscLinkedArrayQueue<R> spscLinkedArrayQueue = flatMapMaybeSubscriber.WakelockPlusApiCompanion.get();
                        if (!z || (spscLinkedArrayQueue != null && !spscLinkedArrayQueue.isEmpty())) {
                            if (flatMapMaybeSubscriber.Messages_gKt != Integer.MAX_VALUE) {
                                flatMapMaybeSubscriber.WakelockPlusApiCodec.request(1L);
                            }
                            if (flatMapMaybeSubscriber.decrementAndGet() != 0) {
                                flatMapMaybeSubscriber.IsEnabledMessage();
                                return;
                            }
                            return;
                        }
                        Throwable thColorUtils = ExceptionHelper.ColorUtils(flatMapMaybeSubscriber.IsEnabledMessage);
                        if (thColorUtils != null) {
                            flatMapMaybeSubscriber.ColorUtils.onError(thColorUtils);
                            return;
                        } else {
                            flatMapMaybeSubscriber.ColorUtils.onComplete();
                            return;
                        }
                    }
                }
                flatMapMaybeSubscriber.FlutterError.decrementAndGet();
                if (flatMapMaybeSubscriber.Messages_gKt != Integer.MAX_VALUE) {
                    flatMapMaybeSubscriber.WakelockPlusApiCodec.request(1L);
                }
                if (flatMapMaybeSubscriber.getAndIncrement() == 0) {
                    flatMapMaybeSubscriber.IsEnabledMessage();
                }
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
