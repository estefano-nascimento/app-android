package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.QueueDrainObserver;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.SerializedObserver;
import io.reactivex.subjects.UnicastSubject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableWindowTimed<T> extends AbstractObservableWithUpstream<T, Observable<T>> {
    final boolean ColorUtils;
    final int ColorUtilsCompanion;
    final long IsEnabledMessage;
    final Scheduler IsEnabledMessageCompanion;
    final long Messages_gKt;
    final TimeUnit WakelockPlusApi;
    final long WakelockPlusApiCompanion;

    public ObservableWindowTimed(ObservableSource<T> observableSource, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, long j3, int i, boolean z) {
        super(observableSource);
        this.Messages_gKt = j;
        this.WakelockPlusApiCompanion = j2;
        this.WakelockPlusApi = timeUnit;
        this.IsEnabledMessageCompanion = scheduler;
        this.IsEnabledMessage = j3;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Observable<T>> observer) {
        SerializedObserver serializedObserver = new SerializedObserver(observer);
        if (this.Messages_gKt != this.WakelockPlusApiCompanion) {
            this.FlutterError.subscribe(new WindowSkipObserver(serializedObserver, this.Messages_gKt, this.WakelockPlusApiCompanion, this.WakelockPlusApi, this.IsEnabledMessageCompanion.createWorker(), this.ColorUtilsCompanion));
        } else if (this.IsEnabledMessage == Long.MAX_VALUE) {
            this.FlutterError.subscribe(new WindowExactUnboundedObserver(serializedObserver, this.Messages_gKt, this.WakelockPlusApi, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
        } else {
            this.FlutterError.subscribe(new WindowExactBoundedObserver(serializedObserver, this.Messages_gKt, this.WakelockPlusApi, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage, this.ColorUtils));
        }
    }

    static final class WindowExactUnboundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Observer<T>, Disposable, Runnable {
        static final Object WakelockPlusApiCompanion = new Object();
        UnicastSubject<T> ArtificialStackFrames;
        final Scheduler Messages_gKt;
        final int ToggleMessageCompanion;
        volatile boolean WakelockPlusApi;
        final AtomicReference<Disposable> WakelockPlusApiCodec;
        final TimeUnit WakelockPlusApiCompanionExternalSyntheticLambda0;
        Disposable WakelockPlusApiCompanionExternalSyntheticLambda1;
        final long WakelockPlusApiCompanioncodec2;

        WindowExactUnboundedObserver(Observer<? super Observable<T>> observer, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
            super(observer, new MpscLinkedQueue());
            this.WakelockPlusApiCodec = new AtomicReference<>();
            this.WakelockPlusApiCompanioncodec2 = j;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = timeUnit;
            this.Messages_gKt = scheduler;
            this.ToggleMessageCompanion = i;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1, disposable)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = disposable;
                this.ArtificialStackFrames = UnicastSubject.IsEnabledMessage(this.ToggleMessageCompanion);
                Observer<? super V> observer = this.IsEnabledMessageCompanion;
                observer.onSubscribe(this);
                observer.onNext(this.ArtificialStackFrames);
                if (this.ColorUtilsCompanion) {
                    return;
                }
                Scheduler scheduler = this.Messages_gKt;
                long j = this.WakelockPlusApiCompanioncodec2;
                DisposableHelper.ColorUtilsCompanion(this.WakelockPlusApiCodec, scheduler.schedulePeriodicallyDirect(this, j, j, this.WakelockPlusApiCompanionExternalSyntheticLambda0));
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils = th;
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessage();
            }
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCodec);
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessage();
            }
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCodec);
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.ColorUtilsCompanion) {
                this.WakelockPlusApi = true;
                DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCodec);
            }
            this.IsEnabledMessage.offer((U) WakelockPlusApiCompanion);
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessage();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
        
            r2.onError(r0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
        
            r2.onComplete();
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
        
            r7.ArtificialStackFrames = null;
            r0.clear();
            io.reactivex.internal.disposables.DisposableHelper.IsEnabledMessage(r7.WakelockPlusApiCodec);
            r0 = r7.ColorUtils;
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
        
            if (r0 == null) goto L12;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.subjects.UnicastSubject<T>] */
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
        private void IsEnabledMessage() {
            /*
                r7 = this;
                io.reactivex.internal.fuseable.SimplePlainQueue<U> r0 = r7.IsEnabledMessage
                io.reactivex.internal.queue.MpscLinkedQueue r0 = (io.reactivex.internal.queue.MpscLinkedQueue) r0
                io.reactivex.Observer<? super V> r1 = r7.IsEnabledMessageCompanion
                io.reactivex.subjects.UnicastSubject<T> r2 = r7.ArtificialStackFrames
                r3 = 1
            L9:
                boolean r4 = r7.WakelockPlusApi
                boolean r5 = r7.FlutterError
                java.lang.Object r6 = r0.poll()
                if (r5 == 0) goto L30
                if (r6 == 0) goto L19
                java.lang.Object r5 = io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.WakelockPlusApiCompanion
                if (r6 != r5) goto L30
            L19:
                r1 = 0
                r7.ArtificialStackFrames = r1
                r0.clear()
                java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.Disposable> r0 = r7.WakelockPlusApiCodec
                io.reactivex.internal.disposables.DisposableHelper.IsEnabledMessage(r0)
                java.lang.Throwable r0 = r7.ColorUtils
                if (r0 == 0) goto L2c
                r2.onError(r0)
                return
            L2c:
                r2.onComplete()
                return
            L30:
                if (r6 != 0) goto L3c
                int r3 = -r3
                java.util.concurrent.atomic.AtomicInteger r4 = r7.ToggleMessage
                int r3 = r4.addAndGet(r3)
                if (r3 != 0) goto L9
                return
            L3c:
                java.lang.Object r5 = io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.WakelockPlusApiCompanion
                if (r6 != r5) goto L57
                r2.onComplete()
                if (r4 != 0) goto L51
                int r2 = r7.ToggleMessageCompanion
                io.reactivex.subjects.UnicastSubject r2 = io.reactivex.subjects.UnicastSubject.IsEnabledMessage(r2)
                r7.ArtificialStackFrames = r2
                r1.onNext(r2)
                goto L9
            L51:
                io.reactivex.disposables.Disposable r4 = r7.WakelockPlusApiCompanionExternalSyntheticLambda1
                r4.dispose()
                goto L9
            L57:
                java.lang.Object r4 = io.reactivex.internal.util.NotificationLite.ColorUtilsCompanion(r6)
                r2.onNext(r4)
                goto L9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableWindowTimed.WindowExactUnboundedObserver.IsEnabledMessage():void");
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.WakelockPlusApi) {
                return;
            }
            if (this.ToggleMessage.get() == 0 && this.ToggleMessage.compareAndSet(0, 1)) {
                this.ArtificialStackFrames.onNext(t);
                if (this.ToggleMessage.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this.IsEnabledMessage.offer((U) NotificationLite.IsEnabledMessageCompanion(t));
                if (this.ToggleMessage.getAndIncrement() != 0) {
                    return;
                }
            }
            IsEnabledMessage();
        }
    }

    static final class WindowExactBoundedObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable {
        volatile boolean ArtificialStackFrames;
        UnicastSubject<T> CoroutineDebuggingKt;
        final TimeUnit ICustomTabsCallback;
        final Scheduler.Worker ICustomTabsCallbackDefault;
        long Messages_gKt;
        long ToggleMessageCompanion;
        final long WakelockPlusApi;
        final boolean WakelockPlusApiCodec;
        final int WakelockPlusApiCompanion;
        final Scheduler WakelockPlusApiCompanionExternalSyntheticLambda0;
        final AtomicReference<Disposable> WakelockPlusApiCompanionExternalSyntheticLambda1;
        final long WakelockPlusApiCompanioncodec2;
        Disposable _CREATION;

        WindowExactBoundedObserver(Observer<? super Observable<T>> observer, long j, TimeUnit timeUnit, Scheduler scheduler, int i, long j2, boolean z) {
            super(observer, new MpscLinkedQueue());
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new AtomicReference<>();
            this.WakelockPlusApiCompanioncodec2 = j;
            this.ICustomTabsCallback = timeUnit;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = scheduler;
            this.WakelockPlusApiCompanion = i;
            this.WakelockPlusApi = j2;
            this.WakelockPlusApiCodec = z;
            this.ICustomTabsCallbackDefault = z ? scheduler.createWorker() : null;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            Disposable disposableSchedulePeriodicallyDirect;
            if (DisposableHelper.FlutterError(this._CREATION, disposable)) {
                this._CREATION = disposable;
                Observer<? super V> observer = this.IsEnabledMessageCompanion;
                observer.onSubscribe(this);
                if (this.ColorUtilsCompanion) {
                    return;
                }
                UnicastSubject<T> unicastSubjectIsEnabledMessage = UnicastSubject.IsEnabledMessage(this.WakelockPlusApiCompanion);
                this.CoroutineDebuggingKt = unicastSubjectIsEnabledMessage;
                observer.onNext(unicastSubjectIsEnabledMessage);
                ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.Messages_gKt, this);
                if (this.WakelockPlusApiCodec) {
                    Scheduler.Worker worker = this.ICustomTabsCallbackDefault;
                    long j = this.WakelockPlusApiCompanioncodec2;
                    disposableSchedulePeriodicallyDirect = worker.schedulePeriodically(consumerIndexHolder, j, j, this.ICustomTabsCallback);
                } else {
                    Scheduler scheduler = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
                    long j2 = this.WakelockPlusApiCompanioncodec2;
                    disposableSchedulePeriodicallyDirect = scheduler.schedulePeriodicallyDirect(consumerIndexHolder, j2, j2, this.ICustomTabsCallback);
                }
                DisposableHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, disposableSchedulePeriodicallyDirect);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils = th;
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
            this.IsEnabledMessageCompanion.onError(th);
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Scheduler.Worker worker = this.ICustomTabsCallbackDefault;
            if (worker != null) {
                worker.dispose();
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
            this.IsEnabledMessageCompanion.onComplete();
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Scheduler.Worker worker = this.ICustomTabsCallbackDefault;
            if (worker != null) {
                worker.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v0, types: [io.reactivex.subjects.UnicastSubject<T>] */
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
        final void IsEnabledMessageCompanion() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.IsEnabledMessage;
            Observer<? super V> observer = this.IsEnabledMessageCompanion;
            UnicastSubject<T> unicastSubject = this.CoroutineDebuggingKt;
            int iAddAndGet = 1;
            while (!this.ArtificialStackFrames) {
                boolean z = this.FlutterError;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof ConsumerIndexHolder;
                if (z && (z2 || z3)) {
                    this.CoroutineDebuggingKt = null;
                    mpscLinkedQueue.clear();
                    DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    Scheduler.Worker worker = this.ICustomTabsCallbackDefault;
                    if (worker != null) {
                        worker.dispose();
                    }
                    Throwable th = this.ColorUtils;
                    if (th != null) {
                        unicastSubject.onError(th);
                        return;
                    } else {
                        unicastSubject.onComplete();
                        return;
                    }
                }
                if (z2) {
                    iAddAndGet = this.ToggleMessage.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (z3) {
                    ConsumerIndexHolder consumerIndexHolder = (ConsumerIndexHolder) objPoll;
                    if (this.WakelockPlusApiCodec || this.Messages_gKt == consumerIndexHolder.ColorUtils) {
                        unicastSubject.onComplete();
                        this.ToggleMessageCompanion = 0L;
                        unicastSubject = (UnicastSubject<T>) UnicastSubject.IsEnabledMessage(this.WakelockPlusApiCompanion);
                        this.CoroutineDebuggingKt = unicastSubject;
                        observer.onNext(unicastSubject);
                    }
                } else {
                    unicastSubject.onNext(NotificationLite.ColorUtilsCompanion(objPoll));
                    long j = this.ToggleMessageCompanion + 1;
                    if (j >= this.WakelockPlusApi) {
                        this.Messages_gKt++;
                        this.ToggleMessageCompanion = 0L;
                        unicastSubject.onComplete();
                        unicastSubject = (UnicastSubject<T>) UnicastSubject.IsEnabledMessage(this.WakelockPlusApiCompanion);
                        this.CoroutineDebuggingKt = unicastSubject;
                        this.IsEnabledMessageCompanion.onNext(unicastSubject);
                        if (this.WakelockPlusApiCodec) {
                            Disposable disposable = this.WakelockPlusApiCompanionExternalSyntheticLambda1.get();
                            disposable.dispose();
                            Scheduler.Worker worker2 = this.ICustomTabsCallbackDefault;
                            ConsumerIndexHolder consumerIndexHolder2 = new ConsumerIndexHolder(this.Messages_gKt, this);
                            long j2 = this.WakelockPlusApiCompanioncodec2;
                            Disposable disposableSchedulePeriodically = worker2.schedulePeriodically(consumerIndexHolder2, j2, j2, this.ICustomTabsCallback);
                            if (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, disposable, disposableSchedulePeriodically)) {
                                disposableSchedulePeriodically.dispose();
                            }
                        }
                    } else {
                        this.ToggleMessageCompanion = j;
                    }
                }
            }
            this._CREATION.dispose();
            mpscLinkedQueue.clear();
            DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            Scheduler.Worker worker3 = this.ICustomTabsCallbackDefault;
            if (worker3 != null) {
                worker3.dispose();
            }
        }

        static final class ConsumerIndexHolder implements Runnable {
            final long ColorUtils;
            final WindowExactBoundedObserver<?> IsEnabledMessageCompanion;

            ConsumerIndexHolder(long j, WindowExactBoundedObserver<?> windowExactBoundedObserver) {
                this.ColorUtils = j;
                this.IsEnabledMessageCompanion = windowExactBoundedObserver;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WindowExactBoundedObserver<?> windowExactBoundedObserver = this.IsEnabledMessageCompanion;
                if (!windowExactBoundedObserver.ColorUtilsCompanion) {
                    windowExactBoundedObserver.IsEnabledMessage.offer(this);
                } else {
                    windowExactBoundedObserver.ArtificialStackFrames = true;
                    DisposableHelper.IsEnabledMessage(windowExactBoundedObserver.WakelockPlusApiCompanionExternalSyntheticLambda1);
                    Scheduler.Worker worker = windowExactBoundedObserver.ICustomTabsCallbackDefault;
                    if (worker != null) {
                        worker.dispose();
                    }
                }
                if (windowExactBoundedObserver.ToggleMessage.getAndIncrement() == 0) {
                    windowExactBoundedObserver.IsEnabledMessageCompanion();
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ArtificialStackFrames) {
                return;
            }
            if (this.ToggleMessage.get() == 0 && this.ToggleMessage.compareAndSet(0, 1)) {
                UnicastSubject<T> unicastSubject = this.CoroutineDebuggingKt;
                unicastSubject.onNext(t);
                long j = this.ToggleMessageCompanion + 1;
                if (j >= this.WakelockPlusApi) {
                    this.Messages_gKt++;
                    this.ToggleMessageCompanion = 0L;
                    unicastSubject.onComplete();
                    UnicastSubject<T> unicastSubjectIsEnabledMessage = UnicastSubject.IsEnabledMessage(this.WakelockPlusApiCompanion);
                    this.CoroutineDebuggingKt = unicastSubjectIsEnabledMessage;
                    this.IsEnabledMessageCompanion.onNext(unicastSubjectIsEnabledMessage);
                    if (this.WakelockPlusApiCodec) {
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1.get().dispose();
                        Scheduler.Worker worker = this.ICustomTabsCallbackDefault;
                        ConsumerIndexHolder consumerIndexHolder = new ConsumerIndexHolder(this.Messages_gKt, this);
                        long j2 = this.WakelockPlusApiCompanioncodec2;
                        DisposableHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1, worker.schedulePeriodically(consumerIndexHolder, j2, j2, this.ICustomTabsCallback));
                    }
                } else {
                    this.ToggleMessageCompanion = j;
                }
                if (this.ToggleMessage.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this.IsEnabledMessage.offer((U) NotificationLite.IsEnabledMessageCompanion(t));
                if (this.ToggleMessage.getAndIncrement() != 0) {
                    return;
                }
            }
            IsEnabledMessageCompanion();
        }
    }

    static final class WindowSkipObserver<T> extends QueueDrainObserver<T, Object, Observable<T>> implements Disposable, Runnable {
        final List<UnicastSubject<T>> ArtificialStackFrames;
        final long Messages_gKt;
        volatile boolean ToggleMessageCompanion;
        final int WakelockPlusApi;
        final Scheduler.Worker WakelockPlusApiCodec;
        final long WakelockPlusApiCompanion;
        Disposable WakelockPlusApiCompanionExternalSyntheticLambda0;
        final TimeUnit WakelockPlusApiCompanionExternalSyntheticLambda1;

        WindowSkipObserver(Observer<? super Observable<T>> observer, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker, int i) {
            super(observer, new MpscLinkedQueue());
            this.WakelockPlusApiCompanion = j;
            this.Messages_gKt = j2;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = timeUnit;
            this.WakelockPlusApiCodec = worker;
            this.WakelockPlusApi = i;
            this.ArtificialStackFrames = new LinkedList();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0, disposable)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                if (this.ColorUtilsCompanion) {
                    return;
                }
                UnicastSubject<T> unicastSubjectIsEnabledMessage = UnicastSubject.IsEnabledMessage(this.WakelockPlusApi);
                this.ArtificialStackFrames.add(unicastSubjectIsEnabledMessage);
                this.IsEnabledMessageCompanion.onNext(unicastSubjectIsEnabledMessage);
                this.WakelockPlusApiCodec.schedule(new CompletionTask(unicastSubjectIsEnabledMessage), this.WakelockPlusApiCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                Scheduler.Worker worker = this.WakelockPlusApiCodec;
                long j = this.Messages_gKt;
                worker.schedulePeriodically(this, j, j, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtils = th;
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
            this.IsEnabledMessageCompanion.onError(th);
            this.WakelockPlusApiCodec.dispose();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
            this.IsEnabledMessageCompanion.onComplete();
            this.WakelockPlusApiCodec.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        final void IsEnabledMessage(UnicastSubject<T> unicastSubject) {
            this.IsEnabledMessage.offer((U) new SubjectWork(unicastSubject, false));
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        private void IsEnabledMessageCompanion() {
            MpscLinkedQueue mpscLinkedQueue = (MpscLinkedQueue) this.IsEnabledMessage;
            Observer<? super V> observer = this.IsEnabledMessageCompanion;
            List<UnicastSubject<T>> list = this.ArtificialStackFrames;
            int iAddAndGet = 1;
            while (!this.ToggleMessageCompanion) {
                boolean z = this.FlutterError;
                Object objPoll = mpscLinkedQueue.poll();
                boolean z2 = objPoll == null;
                boolean z3 = objPoll instanceof SubjectWork;
                if (z && (z2 || z3)) {
                    mpscLinkedQueue.clear();
                    Throwable th = this.ColorUtils;
                    if (th != null) {
                        Iterator<UnicastSubject<T>> it = list.iterator();
                        while (it.hasNext()) {
                            it.next().onError(th);
                        }
                    } else {
                        Iterator<UnicastSubject<T>> it2 = list.iterator();
                        while (it2.hasNext()) {
                            it2.next().onComplete();
                        }
                    }
                    this.WakelockPlusApiCodec.dispose();
                    list.clear();
                    return;
                }
                if (z2) {
                    iAddAndGet = this.ToggleMessage.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else if (z3) {
                    SubjectWork subjectWork = (SubjectWork) objPoll;
                    if (subjectWork.FlutterError) {
                        if (!this.ColorUtilsCompanion) {
                            UnicastSubject<T> unicastSubjectIsEnabledMessage = UnicastSubject.IsEnabledMessage(this.WakelockPlusApi);
                            list.add(unicastSubjectIsEnabledMessage);
                            observer.onNext(unicastSubjectIsEnabledMessage);
                            this.WakelockPlusApiCodec.schedule(new CompletionTask(unicastSubjectIsEnabledMessage), this.WakelockPlusApiCompanion, this.WakelockPlusApiCompanionExternalSyntheticLambda1);
                        }
                    } else {
                        list.remove(subjectWork.ColorUtils);
                        subjectWork.ColorUtils.onComplete();
                        if (list.isEmpty() && this.ColorUtilsCompanion) {
                            this.ToggleMessageCompanion = true;
                        }
                    }
                } else {
                    Iterator<UnicastSubject<T>> it3 = list.iterator();
                    while (it3.hasNext()) {
                        it3.next().onNext(objPoll);
                    }
                }
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.dispose();
            this.WakelockPlusApiCodec.dispose();
            mpscLinkedQueue.clear();
            list.clear();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            Object subjectWork = new SubjectWork(UnicastSubject.IsEnabledMessage(this.WakelockPlusApi), true);
            if (!this.ColorUtilsCompanion) {
                this.IsEnabledMessage.offer((U) subjectWork);
            }
            if (this.ToggleMessage.getAndIncrement() == 0) {
                IsEnabledMessageCompanion();
            }
        }

        static final class SubjectWork<T> {
            final UnicastSubject<T> ColorUtils;
            final boolean FlutterError;

            SubjectWork(UnicastSubject<T> unicastSubject, boolean z) {
                this.ColorUtils = unicastSubject;
                this.FlutterError = z;
            }
        }

        final class CompletionTask implements Runnable {
            private final UnicastSubject<T> FlutterError;

            CompletionTask(UnicastSubject<T> unicastSubject) {
                this.FlutterError = unicastSubject;
            }

            @Override // java.lang.Runnable
            public final void run() {
                WindowSkipObserver.this.IsEnabledMessage(this.FlutterError);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.ToggleMessage.get() == 0 && this.ToggleMessage.compareAndSet(0, 1)) {
                Iterator<UnicastSubject<T>> it = this.ArtificialStackFrames.iterator();
                while (it.hasNext()) {
                    it.next().onNext(t);
                }
                if (this.ToggleMessage.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                this.IsEnabledMessage.offer((U) t);
                if (this.ToggleMessage.getAndIncrement() != 0) {
                    return;
                }
            }
            IsEnabledMessageCompanion();
        }
    }
}
