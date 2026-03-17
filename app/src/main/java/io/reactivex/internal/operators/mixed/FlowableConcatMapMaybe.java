package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableConcatMapMaybe<T, R> extends Flowable<R> {
    final Function<? super T, ? extends MaybeSource<? extends R>> ColorUtilsCompanion;
    final int FlutterError;
    final ErrorMode IsEnabledMessage;
    final Flowable<T> IsEnabledMessageCompanion;

    public FlowableConcatMapMaybe(Flowable<T> flowable, Function<? super T, ? extends MaybeSource<? extends R>> function, ErrorMode errorMode, int i) {
        this.IsEnabledMessageCompanion = flowable;
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessage = errorMode;
        this.FlutterError = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ConcatMapMaybeSubscriber(subscriber, this.ColorUtilsCompanion, this.FlutterError, this.IsEnabledMessage));
    }

    static final class ConcatMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        final SimplePlainQueue<T> ArtificialStackFrames;
        volatile boolean ColorUtils;
        final Subscriber<? super R> ColorUtilsCompanion;
        long FlutterError;
        int IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final ErrorMode ToggleMessageCompanion;
        R WakelockPlusApi;
        final Function<? super T, ? extends MaybeSource<? extends R>> WakelockPlusApiCompanion;
        Subscription WakelockPlusApiCompanionExternalSyntheticLambda0;
        volatile int WakelockPlusApiCompanionExternalSyntheticLambda1;
        final int WakelockPlusApiCompanioncodec2;
        final AtomicLong WakelockPlusApiCodec = new AtomicLong();
        final AtomicThrowable ToggleMessage = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> Messages_gKt = new ConcatMapMaybeObserver<>(this);

        ConcatMapMaybeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends MaybeSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.ColorUtilsCompanion = subscriber;
            this.WakelockPlusApiCompanion = function;
            this.WakelockPlusApiCompanioncodec2 = i;
            this.ToggleMessageCompanion = errorMode;
            this.ArtificialStackFrames = new SpscArrayQueue(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, subscription)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
                subscription.request(this.WakelockPlusApiCompanioncodec2);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (!this.ArtificialStackFrames.offer(t)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                onError(new MissingBackpressureException("queue full?!"));
            } else {
                IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils = true;
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCodec, j);
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessageCompanion = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
            DisposableHelper.IsEnabledMessage(this.Messages_gKt);
            if (getAndIncrement() == 0) {
                this.ArtificialStackFrames.clear();
                this.WakelockPlusApi = null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        
            r2.clear();
            r15.WakelockPlusApi = null;
            r0.onError(io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3));
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessage() {
            /*
                r15 = this;
                int r0 = r15.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                org.reactivestreams.Subscriber<? super R> r0 = r15.ColorUtilsCompanion
                io.reactivex.internal.util.ErrorMode r1 = r15.ToggleMessageCompanion
                io.reactivex.internal.fuseable.SimplePlainQueue<T> r2 = r15.ArtificialStackFrames
                io.reactivex.internal.util.AtomicThrowable r3 = r15.ToggleMessage
                java.util.concurrent.atomic.AtomicLong r4 = r15.WakelockPlusApiCodec
                int r5 = r15.WakelockPlusApiCompanioncodec2
                int r6 = r5 >> 1
                int r5 = r5 - r6
                r6 = 1
                r7 = r6
            L18:
                boolean r8 = r15.IsEnabledMessageCompanion
                r9 = 0
                if (r8 == 0) goto L24
                r2.clear()
                r15.WakelockPlusApi = r9
                goto Lbf
            L24:
                int r8 = r15.WakelockPlusApiCompanionExternalSyntheticLambda1
                java.lang.Object r10 = r3.get()
                if (r10 == 0) goto L43
                io.reactivex.internal.util.ErrorMode r10 = io.reactivex.internal.util.ErrorMode.IMMEDIATE
                if (r1 == r10) goto L36
                io.reactivex.internal.util.ErrorMode r10 = io.reactivex.internal.util.ErrorMode.BOUNDARY
                if (r1 != r10) goto L43
                if (r8 != 0) goto L43
            L36:
                r2.clear()
                r15.WakelockPlusApi = r9
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                r0.onError(r1)
                return
            L43:
                r10 = 0
                if (r8 != 0) goto La2
                boolean r8 = r15.ColorUtils
                java.lang.Object r9 = r2.poll()
                if (r9 != 0) goto L50
                r11 = r6
                goto L51
            L50:
                r11 = r10
            L51:
                if (r8 == 0) goto L63
                if (r11 == 0) goto L63
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                if (r1 != 0) goto L5f
                r0.onComplete()
                return
            L5f:
                r0.onError(r1)
                return
            L63:
                if (r11 != 0) goto Lbf
                int r8 = r15.IsEnabledMessage
                int r8 = r8 + r6
                if (r8 != r5) goto L73
                r15.IsEnabledMessage = r10
                org.reactivestreams.Subscription r8 = r15.WakelockPlusApiCompanionExternalSyntheticLambda0
                long r10 = (long) r5
                r8.request(r10)
                goto L75
            L73:
                r15.IsEnabledMessage = r8
            L75:
                io.reactivex.functions.Function<? super T, ? extends io.reactivex.MaybeSource<? extends R>> r8 = r15.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L8b
                java.lang.Object r8 = r8.apply(r9)     // Catch: java.lang.Throwable -> L8b
                java.lang.String r9 = "The mapper returned a null MaybeSource"
                java.lang.Object r8 = io.reactivex.internal.functions.ObjectHelper.ColorUtils(r8, r9)     // Catch: java.lang.Throwable -> L8b
                io.reactivex.MaybeSource r8 = (io.reactivex.MaybeSource) r8     // Catch: java.lang.Throwable -> L8b
                r15.WakelockPlusApiCompanionExternalSyntheticLambda1 = r6
                io.reactivex.internal.operators.mixed.FlowableConcatMapMaybe$ConcatMapMaybeSubscriber$ConcatMapMaybeObserver<R> r9 = r15.Messages_gKt
                r8.subscribe(r9)
                goto Lbf
            L8b:
                r1 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r1)
                org.reactivestreams.Subscription r4 = r15.WakelockPlusApiCompanionExternalSyntheticLambda0
                r4.cancel()
                r2.clear()
                io.reactivex.internal.util.ExceptionHelper.IsEnabledMessageCompanion(r3, r1)
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                r0.onError(r1)
                return
            La2:
                r11 = 2
                if (r8 != r11) goto Lbf
                long r11 = r15.FlutterError
                long r13 = r4.get()
                int r8 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r8 == 0) goto Lbf
                R r8 = r15.WakelockPlusApi
                r15.WakelockPlusApi = r9
                r0.onNext(r8)
                r8 = 1
                long r11 = r11 + r8
                r15.FlutterError = r11
                r15.WakelockPlusApiCompanionExternalSyntheticLambda1 = r10
                goto L18
            Lbf:
                int r7 = -r7
                int r7 = r15.addAndGet(r7)
                if (r7 != 0) goto L18
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.FlowableConcatMapMaybe.ConcatMapMaybeSubscriber.IsEnabledMessage():void");
        }

        static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
            final ConcatMapMaybeSubscriber<?, R> IsEnabledMessage;

            ConcatMapMaybeObserver(ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber) {
                this.IsEnabledMessage = concatMapMaybeSubscriber;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(R r) {
                ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber = this.IsEnabledMessage;
                concatMapMaybeSubscriber.WakelockPlusApi = r;
                concatMapMaybeSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1 = 2;
                concatMapMaybeSubscriber.IsEnabledMessage();
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber = this.IsEnabledMessage;
                if (ExceptionHelper.IsEnabledMessageCompanion(concatMapMaybeSubscriber.ToggleMessage, th)) {
                    if (concatMapMaybeSubscriber.ToggleMessageCompanion != ErrorMode.END) {
                        concatMapMaybeSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                    }
                    concatMapMaybeSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                    concatMapMaybeSubscriber.IsEnabledMessage();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                ConcatMapMaybeSubscriber<?, R> concatMapMaybeSubscriber = this.IsEnabledMessage;
                concatMapMaybeSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                concatMapMaybeSubscriber.IsEnabledMessage();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessage, th)) {
                if (this.ToggleMessageCompanion == ErrorMode.IMMEDIATE) {
                    DisposableHelper.IsEnabledMessage(this.Messages_gKt);
                }
                this.ColorUtils = true;
                IsEnabledMessage();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
