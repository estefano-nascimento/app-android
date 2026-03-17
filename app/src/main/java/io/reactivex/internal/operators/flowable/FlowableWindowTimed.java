package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.processors.UnicastProcessor;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableWindowTimed<T> extends AbstractFlowableWithUpstream<T, Flowable<T>> {
    final boolean ColorUtils;
    final long ColorUtilsCompanion;
    final Scheduler FlutterError;
    final int IsEnabledMessage;
    final long Messages_gKt;
    final TimeUnit ToggleMessage;
    final long WakelockPlusApi;

    public FlowableWindowTimed(Flowable<T> flowable, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, long j3, int i, boolean z) {
        super(flowable);
        this.WakelockPlusApi = j;
        this.Messages_gKt = j2;
        this.ToggleMessage = timeUnit;
        this.FlutterError = scheduler;
        this.ColorUtilsCompanion = j3;
        this.IsEnabledMessage = i;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super Flowable<T>> subscriber) {
        SerializedSubscriber serializedSubscriber = new SerializedSubscriber(subscriber);
        if (this.WakelockPlusApi != this.Messages_gKt) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new WindowSkipSubscriber(serializedSubscriber, this.WakelockPlusApi, this.Messages_gKt, this.ToggleMessage, this.FlutterError.createWorker(), this.IsEnabledMessage));
        } else if (this.ColorUtilsCompanion == Long.MAX_VALUE) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new WindowExactUnboundedSubscriber(serializedSubscriber, this.WakelockPlusApi, this.ToggleMessage, this.FlutterError, this.IsEnabledMessage));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new WindowExactBoundedSubscriber(serializedSubscriber, this.WakelockPlusApi, this.ToggleMessage, this.FlutterError, this.IsEnabledMessage, this.ColorUtilsCompanion, this.ColorUtils));
        }
    }

    static final class WindowExactUnboundedSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements FlowableSubscriber<T>, Subscription, Runnable {
        static final Object ColorUtilsCompanion = new Object();
        final Scheduler ColorUtils;
        final int FlutterError;
        volatile boolean IsEnabledMessage;
        final SequentialDisposable IsEnabledMessageCompanion;
        final TimeUnit Messages_gKt;
        final long ToggleMessage;
        UnicastProcessor<T> WakelockPlusApi;
        Subscription WakelockPlusApiCompanion;

        WindowExactUnboundedSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.IsEnabledMessageCompanion = new SequentialDisposable();
            this.ToggleMessage = j;
            this.Messages_gKt = timeUnit;
            this.ColorUtils = scheduler;
            this.FlutterError = i;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanion, subscription)) {
                this.WakelockPlusApiCompanion = subscription;
                this.WakelockPlusApi = UnicastProcessor.IsEnabledMessageCompanion(this.FlutterError);
                Subscriber<? super V> subscriber = this.ICustomTabsCallback;
                subscriber.onSubscribe(this);
                long j = this._CREATION.get();
                if (j != 0) {
                    subscriber.onNext(this.WakelockPlusApi);
                    if (j != Long.MAX_VALUE) {
                        this._CREATION.addAndGet(-1L);
                    }
                    if (this.WakelockPlusApiCodec) {
                        return;
                    }
                    SequentialDisposable sequentialDisposable = this.IsEnabledMessageCompanion;
                    Scheduler scheduler = this.ColorUtils;
                    long j2 = this.ToggleMessage;
                    if (DisposableHelper.ColorUtilsCompanion(sequentialDisposable, scheduler.schedulePeriodicallyDirect(this, j2, j2, this.Messages_gKt))) {
                        subscription.request(Long.MAX_VALUE);
                        return;
                    }
                    return;
                }
                this.WakelockPlusApiCodec = true;
                subscription.cancel();
                subscriber.onError(new MissingBackpressureException("Could not deliver first window due to lack of requests."));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ICustomTabsCallbackDefault = th;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
            this.ICustomTabsCallback.onError(th);
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
            this.ICustomTabsCallback.onComplete();
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.WakelockPlusApiCodec = true;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.WakelockPlusApiCodec) {
                this.IsEnabledMessage = true;
                DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            }
            this._BOUNDARY.offer((U) ColorUtilsCompanion);
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
        
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002a, code lost:
        
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0018, code lost:
        
            r10.WakelockPlusApi = null;
            r0.clear();
            io.reactivex.internal.disposables.DisposableHelper.IsEnabledMessage(r10.IsEnabledMessageCompanion);
            r0 = r10.ICustomTabsCallbackDefault;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0024, code lost:
        
            if (r0 == null) goto L12;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.processors.UnicastProcessor<T>] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void IsEnabledMessageCompanion() {
            /*
                r10 = this;
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r0 = r10._BOUNDARY
                org.reactivestreams.Subscriber<? super V> r1 = r10.ICustomTabsCallback
                io.reactivex.processors.UnicastProcessor<T> r2 = r10.WakelockPlusApi
                r3 = 1
            L7:
                boolean r4 = r10.IsEnabledMessage
                boolean r5 = r10.WakelockPlusApiCompanionExternalSyntheticLambda1
                java.lang.Object r6 = r0.poll()
                r7 = 0
                if (r5 == 0) goto L2e
                if (r6 == 0) goto L18
                java.lang.Object r5 = io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.ColorUtilsCompanion
                if (r6 != r5) goto L2e
            L18:
                r10.WakelockPlusApi = r7
                r0.clear()
                io.reactivex.internal.disposables.SequentialDisposable r0 = r10.IsEnabledMessageCompanion
                io.reactivex.internal.disposables.DisposableHelper.IsEnabledMessage(r0)
                java.lang.Throwable r0 = r10.ICustomTabsCallbackDefault
                if (r0 == 0) goto L2a
                r2.onError(r0)
                return
            L2a:
                r2.onComplete()
                return
            L2e:
                if (r6 != 0) goto L3a
                int r3 = -r3
                java.util.concurrent.atomic.AtomicInteger r4 = r10.CoroutineDebuggingKt
                int r3 = r4.addAndGet(r3)
                if (r3 != 0) goto L7
                return
            L3a:
                java.lang.Object r5 = io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.ColorUtilsCompanion
                if (r6 != r5) goto L8e
                r2.onComplete()
                if (r4 != 0) goto L87
                int r2 = r10.FlutterError
                io.reactivex.processors.UnicastProcessor r2 = io.reactivex.processors.UnicastProcessor.IsEnabledMessageCompanion(r2)
                r10.WakelockPlusApi = r2
                java.util.concurrent.atomic.AtomicLong r4 = r10._CREATION
                long r4 = r4.get()
                r8 = 0
                int r6 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
                if (r6 == 0) goto L6b
                r1.onNext(r2)
                r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
                int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
                if (r4 == 0) goto L7
                java.util.concurrent.atomic.AtomicLong r4 = r10._CREATION
                r5 = -1
                r4.addAndGet(r5)
                goto L7
            L6b:
                r10.WakelockPlusApi = r7
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r0 = r10._BOUNDARY
                r0.clear()
                org.reactivestreams.Subscription r0 = r10.WakelockPlusApiCompanion
                r0.cancel()
                io.reactivex.internal.disposables.SequentialDisposable r0 = r10.IsEnabledMessageCompanion
                io.reactivex.internal.disposables.DisposableHelper.IsEnabledMessage(r0)
                io.reactivex.exceptions.MissingBackpressureException r0 = new io.reactivex.exceptions.MissingBackpressureException
                java.lang.String r2 = "Could not deliver first window due to lack of requests."
                r0.<init>(r2)
                r1.onError(r0)
                return
            L87:
                org.reactivestreams.Subscription r4 = r10.WakelockPlusApiCompanion
                r4.cancel()
                goto L7
            L8e:
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.ColorUtilsCompanion(r6)
                r2.onNext(r4)
                goto L7
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactUnboundedSubscriber.IsEnabledMessageCompanion():void");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.IsEnabledMessage) {
                return;
            }
            if (this.CoroutineDebuggingKt.get() == 0 && this.CoroutineDebuggingKt.compareAndSet(0, 1)) {
                this.WakelockPlusApi.onNext(t);
                if (this.CoroutineDebuggingKt.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this._BOUNDARY.offer((U) NotificationLite.IsEnabledMessageCompanion(t));
                if (this.CoroutineDebuggingKt.getAndIncrement() != 0) {
                    return;
                }
            }
            IsEnabledMessageCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }

    static final class WindowExactBoundedSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription {
        UnicastProcessor<T> ArtificialStackFrames;
        long ColorUtils;
        final long ColorUtilsCompanion;
        long FlutterError;
        final int IsEnabledMessage;
        final boolean IsEnabledMessageCompanion;
        final SequentialDisposable Messages_gKt;
        final Scheduler ToggleMessage;
        final long ToggleMessageCompanion;
        volatile boolean WakelockPlusApi;
        final TimeUnit WakelockPlusApiCompanion;
        final Scheduler.Worker WakelockPlusApiCompanionExternalSyntheticLambda0;
        Subscription WakelockPlusApiCompanioncodec2;

        WindowExactBoundedSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, TimeUnit timeUnit, Scheduler scheduler, int i, long j2, boolean z) {
            super(subscriber, new MpscLinkedQueue());
            this.Messages_gKt = new SequentialDisposable();
            this.ToggleMessageCompanion = j;
            this.WakelockPlusApiCompanion = timeUnit;
            this.ToggleMessage = scheduler;
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = j2;
            this.IsEnabledMessageCompanion = z;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = z ? scheduler.createWorker() : null;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            Disposable disposableSchedulePeriodicallyDirect;
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanioncodec2, subscription)) {
                this.WakelockPlusApiCompanioncodec2 = subscription;
                Subscriber<? super V> subscriber = this.ICustomTabsCallback;
                subscriber.onSubscribe(this);
                if (this.WakelockPlusApiCodec) {
                    return;
                }
                UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.IsEnabledMessage);
                this.ArtificialStackFrames = unicastProcessorIsEnabledMessageCompanion;
                long j = this._CREATION.get();
                if (j != 0) {
                    subscriber.onNext(unicastProcessorIsEnabledMessageCompanion);
                    if (j != Long.MAX_VALUE) {
                        this._CREATION.addAndGet(-1L);
                    }
                    ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.FlutterError, this);
                    if (this.IsEnabledMessageCompanion) {
                        Scheduler.Worker worker = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        long j2 = this.ToggleMessageCompanion;
                        disposableSchedulePeriodicallyDirect = worker.schedulePeriodically(consumerIndexHolder, j2, j2, this.WakelockPlusApiCompanion);
                    } else {
                        Scheduler scheduler = this.ToggleMessage;
                        long j3 = this.ToggleMessageCompanion;
                        disposableSchedulePeriodicallyDirect = scheduler.schedulePeriodicallyDirect(consumerIndexHolder, j3, j3, this.WakelockPlusApiCompanion);
                    }
                    if (DisposableHelper.ColorUtilsCompanion(this.Messages_gKt, disposableSchedulePeriodicallyDirect)) {
                        subscription.request(Long.MAX_VALUE);
                        return;
                    }
                    return;
                }
                this.WakelockPlusApiCodec = true;
                subscription.cancel();
                subscriber.onError(new MissingBackpressureException("Could not deliver initial window due to lack of requests."));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ICustomTabsCallbackDefault = th;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                FlutterError();
            }
            this.ICustomTabsCallback.onError(th);
            DisposableHelper.IsEnabledMessage(this.Messages_gKt);
            Scheduler.Worker worker = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (worker != null) {
                worker.dispose();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                FlutterError();
            }
            this.ICustomTabsCallback.onComplete();
            DisposableHelper.IsEnabledMessage(this.Messages_gKt);
            Scheduler.Worker worker = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            if (worker != null) {
                worker.dispose();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.WakelockPlusApiCodec = true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void FlutterError() {
            /*
                Method dump skipped, instruction units count: 347
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableWindowTimed.WindowExactBoundedSubscriber.FlutterError():void");
        }

        static final class ConsumerIndexHolder implements Runnable {
            final long FlutterError;
            final WindowExactBoundedSubscriber<?> IsEnabledMessage;

            ConsumerIndexHolder(long j, WindowExactBoundedSubscriber<?> windowExactBoundedSubscriber) {
                this.FlutterError = j;
                this.IsEnabledMessage = windowExactBoundedSubscriber;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WindowExactBoundedSubscriber<?> windowExactBoundedSubscriber = this.IsEnabledMessage;
                if (!windowExactBoundedSubscriber.WakelockPlusApiCodec) {
                    windowExactBoundedSubscriber._BOUNDARY.offer(this);
                } else {
                    windowExactBoundedSubscriber.WakelockPlusApi = true;
                    DisposableHelper.IsEnabledMessage(windowExactBoundedSubscriber.Messages_gKt);
                    Scheduler.Worker worker = windowExactBoundedSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    if (worker != null) {
                        worker.dispose();
                    }
                }
                if (windowExactBoundedSubscriber.CoroutineDebuggingKt.getAndIncrement() == 0) {
                    windowExactBoundedSubscriber.FlutterError();
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.WakelockPlusApi) {
                return;
            }
            if (this.CoroutineDebuggingKt.get() == 0 && this.CoroutineDebuggingKt.compareAndSet(0, 1)) {
                UnicastProcessor<T> unicastProcessor = this.ArtificialStackFrames;
                unicastProcessor.onNext(t);
                long j = this.ColorUtils + 1;
                if (j >= this.ColorUtilsCompanion) {
                    this.FlutterError++;
                    this.ColorUtils = 0L;
                    unicastProcessor.onComplete();
                    long j2 = this._CREATION.get();
                    if (j2 != 0) {
                        UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.IsEnabledMessage);
                        this.ArtificialStackFrames = unicastProcessorIsEnabledMessageCompanion;
                        this.ICustomTabsCallback.onNext(unicastProcessorIsEnabledMessageCompanion);
                        if (j2 != Long.MAX_VALUE) {
                            this._CREATION.addAndGet(-1L);
                        }
                        if (this.IsEnabledMessageCompanion) {
                            this.Messages_gKt.get().dispose();
                            Scheduler.Worker worker = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                            ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.FlutterError, this);
                            long j3 = this.ToggleMessageCompanion;
                            DisposableHelper.ColorUtilsCompanion(this.Messages_gKt, worker.schedulePeriodically(consumerIndexHolder, j3, j3, this.WakelockPlusApiCompanion));
                        }
                    } else {
                        this.ArtificialStackFrames = null;
                        this.WakelockPlusApiCompanioncodec2.cancel();
                        this.ICustomTabsCallback.onError(new MissingBackpressureException("Could not deliver window due to lack of requests"));
                        DisposableHelper.IsEnabledMessage(this.Messages_gKt);
                        Scheduler.Worker worker2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                        if (worker2 != null) {
                            worker2.dispose();
                            return;
                        }
                        return;
                    }
                } else {
                    this.ColorUtils = j;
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

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }

    static final class WindowSkipSubscriber<T> extends QueueDrainSubscriber<T, Object, Flowable<T>> implements Subscription, Runnable {
        volatile boolean ColorUtils;
        final TimeUnit ColorUtilsCompanion;
        final int FlutterError;
        final long IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        Subscription Messages_gKt;
        final Scheduler.Worker ToggleMessage;
        final List<UnicastProcessor<T>> WakelockPlusApiCompanion;

        WindowSkipSubscriber(Subscriber<? super Flowable<T>> subscriber, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker, int i) {
            super(subscriber, new MpscLinkedQueue());
            this.IsEnabledMessageCompanion = j;
            this.IsEnabledMessage = j2;
            this.ColorUtilsCompanion = timeUnit;
            this.ToggleMessage = worker;
            this.FlutterError = i;
            this.WakelockPlusApiCompanion = new LinkedList();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.Messages_gKt, subscription)) {
                this.Messages_gKt = subscription;
                this.ICustomTabsCallback.onSubscribe(this);
                if (this.WakelockPlusApiCodec) {
                    return;
                }
                long j = this._CREATION.get();
                if (j != 0) {
                    UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.FlutterError);
                    this.WakelockPlusApiCompanion.add(unicastProcessorIsEnabledMessageCompanion);
                    this.ICustomTabsCallback.onNext(unicastProcessorIsEnabledMessageCompanion);
                    if (j != Long.MAX_VALUE) {
                        this._CREATION.addAndGet(-1L);
                    }
                    this.ToggleMessage.schedule(new Completion(unicastProcessorIsEnabledMessageCompanion), this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
                    Scheduler.Worker worker = this.ToggleMessage;
                    long j2 = this.IsEnabledMessage;
                    worker.schedulePeriodically(this, j2, j2, this.ColorUtilsCompanion);
                    subscription.request(Long.MAX_VALUE);
                    return;
                }
                subscription.cancel();
                this.ICustomTabsCallback.onError(new MissingBackpressureException("Could not emit the first window due to lack of requests"));
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.ICustomTabsCallbackDefault = th;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                FlutterError();
            }
            this.ICustomTabsCallback.onError(th);
            this.ToggleMessage.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                FlutterError();
            }
            this.ICustomTabsCallback.onComplete();
            this.ToggleMessage.dispose();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.WakelockPlusApiCodec = true;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        final void IsEnabledMessageCompanion(UnicastProcessor<T> unicastProcessor) {
            this._BOUNDARY.offer((U) new SubjectWork(unicastProcessor, false));
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                FlutterError();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        private void FlutterError() {
            SimpleQueue simpleQueue = this._BOUNDARY;
            Subscriber<? super V> subscriber = this.ICustomTabsCallback;
            List<UnicastProcessor<T>> list = this.WakelockPlusApiCompanion;
            int iAddAndGet = 1;
            while (!this.ColorUtils) {
                boolean z = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                Object objPoll = simpleQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof SubjectWork;
                if (z && (z2 || z3)) {
                    simpleQueue.clear();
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
                    this.ToggleMessage.dispose();
                    return;
                }
                if (z2) {
                    iAddAndGet = this.CoroutineDebuggingKt.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (z3) {
                    SubjectWork subjectWork = (SubjectWork) objPoll;
                    if (subjectWork.FlutterError) {
                        if (!this.WakelockPlusApiCodec) {
                            long j = this._CREATION.get();
                            if (j != 0) {
                                UnicastProcessor<T> unicastProcessorIsEnabledMessageCompanion = UnicastProcessor.IsEnabledMessageCompanion(this.FlutterError);
                                list.add(unicastProcessorIsEnabledMessageCompanion);
                                subscriber.onNext(unicastProcessorIsEnabledMessageCompanion);
                                if (j != Long.MAX_VALUE) {
                                    this._CREATION.addAndGet(-1L);
                                }
                                this.ToggleMessage.schedule(new Completion(unicastProcessorIsEnabledMessageCompanion), this.IsEnabledMessageCompanion, this.ColorUtilsCompanion);
                            } else {
                                subscriber.onError(new MissingBackpressureException("Can't emit window due to lack of requests"));
                            }
                        }
                    } else {
                        list.remove(subjectWork.ColorUtilsCompanion);
                        subjectWork.ColorUtilsCompanion.onComplete();
                        if (list.isEmpty() && this.WakelockPlusApiCodec) {
                            this.ColorUtils = true;
                        }
                    }
                } else {
                    Iterator<UnicastProcessor<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.Messages_gKt.cancel();
            this.ToggleMessage.dispose();
            simpleQueue.clear();
            list.clear();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            Object subjectWork = new SubjectWork(UnicastProcessor.IsEnabledMessageCompanion(this.FlutterError), true);
            if (!this.WakelockPlusApiCodec) {
                this._BOUNDARY.offer((U) subjectWork);
            }
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                FlutterError();
            }
        }

        static final class SubjectWork<T> {
            final UnicastProcessor<T> ColorUtilsCompanion;
            final boolean FlutterError;

            SubjectWork(UnicastProcessor<T> unicastProcessor, boolean z) {
                this.ColorUtilsCompanion = unicastProcessor;
                this.FlutterError = z;
            }
        }

        final class Completion implements Runnable {
            private final UnicastProcessor<T> ColorUtils;

            Completion(UnicastProcessor<T> unicastProcessor) {
                this.ColorUtils = unicastProcessor;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WindowSkipSubscriber.this.IsEnabledMessageCompanion(this.ColorUtils);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.CoroutineDebuggingKt.get() == 0 && this.CoroutineDebuggingKt.compareAndSet(0, 1)) {
                Iterator<UnicastProcessor<T>> it = this.WakelockPlusApiCompanion.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (this.CoroutineDebuggingKt.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this._BOUNDARY.offer((U) t);
                if (this.CoroutineDebuggingKt.getAndIncrement() != 0) {
                    return;
                }
            }
            FlutterError();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }
}
