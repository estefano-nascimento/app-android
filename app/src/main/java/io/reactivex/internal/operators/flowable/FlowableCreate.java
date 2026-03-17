package io.reactivex.internal.operators.flowable;

import android.content.Context;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.FlowableOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Cancellable;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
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
public final class FlowableCreate<T> extends Flowable<T> {
    final BackpressureStrategy ColorUtilsCompanion;
    final FlowableOnSubscribe<T> IsEnabledMessageCompanion;

    public FlowableCreate(FlowableOnSubscribe<T> flowableOnSubscribe, BackpressureStrategy backpressureStrategy) {
        this.IsEnabledMessageCompanion = flowableOnSubscribe;
        this.ColorUtilsCompanion = backpressureStrategy;
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.flowable.FlowableCreate$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[BackpressureStrategy.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[BackpressureStrategy.MISSING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[BackpressureStrategy.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[BackpressureStrategy.DROP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                IsEnabledMessage[BackpressureStrategy.LATEST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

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
    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        BaseEmitter missingEmitter;
        int i = AnonymousClass1.IsEnabledMessage[this.ColorUtilsCompanion.ordinal()];
        if (i == 1) {
            missingEmitter = new MissingEmitter(subscriber);
        } else if (i == 2) {
            missingEmitter = new ErrorAsyncEmitter(subscriber);
        } else if (i == 3) {
            missingEmitter = new DropAsyncEmitter(subscriber);
        } else if (i == 4) {
            missingEmitter = new LatestAsyncEmitter(subscriber);
        } else {
            missingEmitter = new BufferAsyncEmitter(subscriber, bufferSize());
        }
        subscriber.onSubscribe(missingEmitter);
        try {
            this.IsEnabledMessageCompanion.subscribe(missingEmitter);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            missingEmitter.onError(th);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SerializedEmitter<T> extends AtomicInteger implements FlowableEmitter<T> {
        volatile boolean ColorUtils;
        final AtomicThrowable ColorUtilsCompanion = new AtomicThrowable();
        final SimplePlainQueue<T> IsEnabledMessage = new SpscLinkedArrayQueue(16);
        final BaseEmitter<T> IsEnabledMessageCompanion;

        @Override // io.reactivex.FlowableEmitter
        public final FlowableEmitter<T> serialize() {
            return this;
        }

        SerializedEmitter(BaseEmitter<T> baseEmitter) {
            this.IsEnabledMessageCompanion = baseEmitter;
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            if (this.IsEnabledMessageCompanion.isCancelled() || this.ColorUtils) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
                return;
            }
            if (get() == 0 && compareAndSet(0, 1)) {
                this.IsEnabledMessageCompanion.onNext(t);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                SimplePlainQueue<T> simplePlainQueue = this.IsEnabledMessage;
                synchronized (simplePlainQueue) {
                    simplePlainQueue.offer(t);
                }
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.Emitter
        public final void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.FlowableEmitter
        public final boolean tryOnError(Throwable th) {
            if (this.IsEnabledMessageCompanion.isCancelled() || this.ColorUtils) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (!ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th)) {
                return false;
            }
            this.ColorUtils = true;
            if (getAndIncrement() == 0) {
                ColorUtilsCompanion();
            }
            return true;
        }

        @Override // io.reactivex.Emitter
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion.isCancelled() || this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            if (getAndIncrement() == 0) {
                ColorUtilsCompanion();
            }
        }

        private void ColorUtilsCompanion() {
            BaseEmitter<T> baseEmitter = this.IsEnabledMessageCompanion;
            SimplePlainQueue<T> simplePlainQueue = this.IsEnabledMessage;
            AtomicThrowable atomicThrowable = this.ColorUtilsCompanion;
            int iAddAndGet = 1;
            while (!baseEmitter.isCancelled()) {
                if (atomicThrowable.get() != null) {
                    simplePlainQueue.clear();
                    baseEmitter.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                    return;
                }
                boolean z = this.ColorUtils;
                T tPoll = simplePlainQueue.poll();
                boolean z2 = tPoll == null;
                if (z && z2) {
                    baseEmitter.onComplete();
                    return;
                } else if (!z2) {
                    baseEmitter.onNext(tPoll);
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            simplePlainQueue.clear();
        }

        @Override // io.reactivex.FlowableEmitter
        public final void setDisposable(Disposable disposable) {
            this.IsEnabledMessageCompanion.setDisposable(disposable);
        }

        @Override // io.reactivex.FlowableEmitter
        public final void setCancellable(Cancellable cancellable) {
            this.IsEnabledMessageCompanion.setCancellable(cancellable);
        }

        @Override // io.reactivex.FlowableEmitter
        public final long requested() {
            return this.IsEnabledMessageCompanion.requested();
        }

        @Override // io.reactivex.FlowableEmitter
        public final boolean isCancelled() {
            return this.IsEnabledMessageCompanion.isCancelled();
        }

        @Override // java.util.concurrent.atomic.AtomicInteger
        public final String toString() {
            return this.IsEnabledMessageCompanion.toString();
        }
    }

    static abstract class BaseEmitter<T> extends AtomicLong implements FlowableEmitter<T>, Subscription {
        final Subscriber<? super T> ColorUtils;
        final SequentialDisposable ColorUtilsCompanion = new SequentialDisposable();

        void FlutterError() {
        }

        void IsEnabledMessageCompanion() {
        }

        BaseEmitter(Subscriber<? super T> subscriber) {
            this.ColorUtils = subscriber;
        }

        @Override // io.reactivex.Emitter
        public void onComplete() {
            ColorUtils();
        }

        protected final void ColorUtils() {
            if (isCancelled()) {
                return;
            }
            try {
                this.ColorUtils.onComplete();
            } finally {
                this.ColorUtilsCompanion.dispose();
            }
        }

        @Override // io.reactivex.Emitter
        public final void onError(Throwable th) {
            if (tryOnError(th)) {
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.FlowableEmitter
        public boolean tryOnError(Throwable th) {
            return ColorUtils(th);
        }

        protected final boolean ColorUtils(Throwable th) {
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            if (isCancelled()) {
                return false;
            }
            try {
                this.ColorUtils.onError(th);
                this.ColorUtilsCompanion.dispose();
                return true;
            } catch (Throwable th2) {
                this.ColorUtilsCompanion.dispose();
                throw th2;
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion.dispose();
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.FlowableEmitter
        public final boolean isCancelled() {
            return this.ColorUtilsCompanion.isDisposed();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this, j);
                FlutterError();
            }
        }

        @Override // io.reactivex.FlowableEmitter
        public final void setCancellable(Cancellable cancellable) {
            setDisposable(new CancellableDisposable(cancellable));
        }

        @Override // io.reactivex.FlowableEmitter
        public final long requested() {
            return get();
        }

        @Override // io.reactivex.FlowableEmitter
        public final FlowableEmitter<T> serialize() {
            return new SerializedEmitter(this);
        }

        @Override // java.util.concurrent.atomic.AtomicLong
        public String toString() {
            return String.format("%s{%s}", getClass().getSimpleName(), super.toString());
        }

        @Override // io.reactivex.FlowableEmitter
        public final void setDisposable(Disposable disposable) {
            DisposableHelper.ColorUtils(this.ColorUtilsCompanion, disposable);
        }
    }

    static final class MissingEmitter<T> extends BaseEmitter<T> {
        MissingEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            long j;
            if (isCancelled()) {
                return;
            }
            if (t != null) {
                this.ColorUtils.onNext(t);
                do {
                    j = get();
                    if (j == 0) {
                        return;
                    }
                } while (!compareAndSet(j, j - 1));
                return;
            }
            onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
        }
    }

    static abstract class NoOverflowBaseAsyncEmitter<T> extends BaseEmitter<T> {
        abstract void ColorUtilsCompanion();

        NoOverflowBaseAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            if (isCancelled()) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else if (get() != 0) {
                this.ColorUtils.onNext(t);
                BackpressureHelper.IsEnabledMessageCompanion(this, 1L);
            } else {
                ColorUtilsCompanion();
            }
        }
    }

    static final class DropAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.NoOverflowBaseAsyncEmitter
        final void ColorUtilsCompanion() {
        }

        DropAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }
    }

    static final class ErrorAsyncEmitter<T> extends NoOverflowBaseAsyncEmitter<T> {
        ErrorAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.NoOverflowBaseAsyncEmitter
        final void ColorUtilsCompanion() {
            onError(new MissingBackpressureException("create: could not emit value due to lack of requests"));
        }
    }

    public static final class BufferAsyncEmitter<T> extends BaseEmitter<T> {
        public static int Messages_gKt;
        public static int WakelockPlusApiCompanion;
        Throwable FlutterError;
        volatile boolean IsEnabledMessage;
        final SpscLinkedArrayQueue<T> IsEnabledMessageCompanion;
        final AtomicInteger ToggleMessage;

        BufferAsyncEmitter(Subscriber<? super T> subscriber, int i) {
            super(subscriber);
            this.IsEnabledMessageCompanion = new SpscLinkedArrayQueue<>(i);
            this.ToggleMessage = new AtomicInteger();
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            if (this.IsEnabledMessage || isCancelled()) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.IsEnabledMessageCompanion.offer(t);
                IsEnabledMessage();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.FlowableEmitter
        public final boolean tryOnError(Throwable th) {
            if (this.IsEnabledMessage || isCancelled()) {
                return false;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.FlutterError = th;
            this.IsEnabledMessage = true;
            IsEnabledMessage();
            return true;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.Emitter
        public final void onComplete() {
            this.IsEnabledMessage = true;
            IsEnabledMessage();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        final void FlutterError() {
            IsEnabledMessage();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        final void IsEnabledMessageCompanion() {
            if (this.ToggleMessage.getAndIncrement() == 0) {
                this.IsEnabledMessageCompanion.clear();
            }
        }

        private void IsEnabledMessage() {
            if (this.ToggleMessage.getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super T> subscriber = this.ColorUtils;
            SpscLinkedArrayQueue<T> spscLinkedArrayQueue = this.IsEnabledMessageCompanion;
            int iAddAndGet = 1;
            do {
                long j = get();
                long j2 = 0;
                while (j2 != j) {
                    if (isCancelled()) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    boolean z = this.IsEnabledMessage;
                    T tPoll = spscLinkedArrayQueue.poll();
                    boolean z2 = tPoll == null;
                    if (!z || !z2) {
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(tPoll);
                        j2++;
                    } else {
                        Throwable th = this.FlutterError;
                        if (th != null) {
                            ColorUtils(th);
                            return;
                        } else {
                            ColorUtils();
                            return;
                        }
                    }
                }
                if (j2 == j) {
                    if (isCancelled()) {
                        spscLinkedArrayQueue.clear();
                        return;
                    }
                    boolean z3 = this.IsEnabledMessage;
                    boolean zIsEmpty = spscLinkedArrayQueue.isEmpty();
                    if (z3 && zIsEmpty) {
                        Throwable th2 = this.FlutterError;
                        if (th2 != null) {
                            ColorUtils(th2);
                            return;
                        } else {
                            ColorUtils();
                            return;
                        }
                    }
                }
                if (j2 != 0) {
                    BackpressureHelper.IsEnabledMessageCompanion(this, j2);
                }
                iAddAndGet = this.ToggleMessage.addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }

        public static int ColorUtilsCompanion() {
            int i = Messages_gKt;
            int i2 = i % 8257304;
            Messages_gKt = i + 1;
            if (i2 != 0) {
                return WakelockPlusApiCompanion;
            }
            int layoutDirection = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().getLayoutDirection();
            WakelockPlusApiCompanion = layoutDirection;
            return layoutDirection;
        }
    }

    static final class LatestAsyncEmitter<T> extends BaseEmitter<T> {
        volatile boolean FlutterError;
        final AtomicReference<T> IsEnabledMessage;
        Throwable IsEnabledMessageCompanion;
        final AtomicInteger WakelockPlusApi;

        LatestAsyncEmitter(Subscriber<? super T> subscriber) {
            super(subscriber);
            this.IsEnabledMessage = new AtomicReference<>();
            this.WakelockPlusApi = new AtomicInteger();
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            if (this.FlutterError || isCancelled()) {
                return;
            }
            if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.IsEnabledMessage.set(t);
                ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.FlowableEmitter
        public final boolean tryOnError(Throwable th) {
            if (this.FlutterError || isCancelled()) {
                return false;
            }
            if (th == null) {
                onError(new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources."));
            }
            this.IsEnabledMessageCompanion = th;
            this.FlutterError = true;
            ColorUtilsCompanion();
            return true;
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter, io.reactivex.Emitter
        public final void onComplete() {
            this.FlutterError = true;
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        final void FlutterError() {
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.internal.operators.flowable.FlowableCreate.BaseEmitter
        final void IsEnabledMessageCompanion() {
            if (this.WakelockPlusApi.getAndIncrement() == 0) {
                this.IsEnabledMessage.lazySet(null);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x004e, code lost:
        
            if (r9 != r5) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
        
            if (isCancelled() == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0056, code lost:
        
            r2.lazySet(null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0059, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
        
            r5 = r17.FlutterError;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x0060, code lost:
        
            if (r2.get() != null) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
        
            r12 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
        
            if (r5 == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x0065, code lost:
        
            if (r12 == false) goto L43;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0067, code lost:
        
            r1 = r17.IsEnabledMessageCompanion;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0069, code lost:
        
            if (r1 == null) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x006b, code lost:
        
            ColorUtils(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x006e, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x006f, code lost:
        
            ColorUtils();
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x0072, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x0075, code lost:
        
            if (r9 == 0) goto L46;
         */
        /* JADX WARN: Code restructure failed: missing block: B:45:0x0077, code lost:
        
            io.reactivex.internal.util.BackpressureHelper.IsEnabledMessageCompanion(r17, r9);
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x007a, code lost:
        
            r4 = r17.WakelockPlusApi.addAndGet(-r4);
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void ColorUtilsCompanion() {
            /*
                r17 = this;
                r0 = r17
                java.util.concurrent.atomic.AtomicInteger r1 = r0.WakelockPlusApi
                int r1 = r1.getAndIncrement()
                if (r1 == 0) goto Lb
                return
            Lb:
                org.reactivestreams.Subscriber<? super T> r1 = r0.ColorUtils
                java.util.concurrent.atomic.AtomicReference<T> r2 = r0.IsEnabledMessage
                r3 = 1
                r4 = r3
            L11:
                long r5 = r17.get()
                r7 = 0
                r9 = r7
            L18:
                int r11 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
                r12 = 0
                r13 = 0
                if (r11 == 0) goto L4e
                boolean r14 = r17.isCancelled()
                if (r14 == 0) goto L28
                r2.lazySet(r13)
                return
            L28:
                boolean r14 = r0.FlutterError
                java.lang.Object r15 = r2.getAndSet(r13)
                if (r15 != 0) goto L33
                r16 = r3
                goto L35
            L33:
                r16 = r12
            L35:
                if (r14 == 0) goto L45
                if (r16 == 0) goto L45
                java.lang.Throwable r1 = r0.IsEnabledMessageCompanion
                if (r1 == 0) goto L41
                r0.ColorUtils(r1)
                return
            L41:
                r17.ColorUtils()
                return
            L45:
                if (r16 != 0) goto L4e
                r1.onNext(r15)
                r11 = 1
                long r9 = r9 + r11
                goto L18
            L4e:
                if (r11 != 0) goto L73
                boolean r5 = r17.isCancelled()
                if (r5 == 0) goto L5a
                r2.lazySet(r13)
                return
            L5a:
                boolean r5 = r0.FlutterError
                java.lang.Object r6 = r2.get()
                if (r6 != 0) goto L63
                r12 = r3
            L63:
                if (r5 == 0) goto L73
                if (r12 == 0) goto L73
                java.lang.Throwable r1 = r0.IsEnabledMessageCompanion
                if (r1 == 0) goto L6f
                r0.ColorUtils(r1)
                return
            L6f:
                r17.ColorUtils()
                return
            L73:
                int r5 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
                if (r5 == 0) goto L7a
                io.reactivex.internal.util.BackpressureHelper.IsEnabledMessageCompanion(r0, r9)
            L7a:
                java.util.concurrent.atomic.AtomicInteger r5 = r0.WakelockPlusApi
                int r4 = -r4
                int r4 = r5.addAndGet(r4)
                if (r4 != 0) goto L11
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCreate.LatestAsyncEmitter.ColorUtilsCompanion():void");
        }
    }
}
