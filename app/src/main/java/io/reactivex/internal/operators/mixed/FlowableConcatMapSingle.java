package io.reactivex.internal.operators.mixed;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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
public final class FlowableConcatMapSingle<T, R> extends Flowable<R> {
    final int ColorUtils;
    final Flowable<T> ColorUtilsCompanion;
    final ErrorMode FlutterError;
    final Function<? super T, ? extends SingleSource<? extends R>> IsEnabledMessageCompanion;

    public FlowableConcatMapSingle(Flowable<T> flowable, Function<? super T, ? extends SingleSource<? extends R>> function, ErrorMode errorMode, int i) {
        this.ColorUtilsCompanion = flowable;
        this.IsEnabledMessageCompanion = function;
        this.FlutterError = errorMode;
        this.ColorUtils = i;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.ColorUtilsCompanion.subscribe((FlowableSubscriber) new ConcatMapSingleSubscriber(subscriber, this.IsEnabledMessageCompanion, this.ColorUtils, this.FlutterError));
    }

    static final class ConcatMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        Subscription ArtificialStackFrames;
        volatile boolean ColorUtils;
        long ColorUtilsCompanion;
        final Subscriber<? super R> FlutterError;
        int IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        final ErrorMode Messages_gKt;
        R ToggleMessageCompanion;
        final int WakelockPlusApiCodec;
        final Function<? super T, ? extends SingleSource<? extends R>> WakelockPlusApiCompanion;
        final SimplePlainQueue<T> WakelockPlusApiCompanionExternalSyntheticLambda0;
        volatile int WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicLong WakelockPlusApiCompanioncodec2 = new AtomicLong();
        final AtomicThrowable WakelockPlusApi = new AtomicThrowable();
        final ConcatMapSingleObserver<R> ToggleMessage = new ConcatMapSingleObserver<>(this);

        ConcatMapSingleSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends SingleSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.FlutterError = subscriber;
            this.WakelockPlusApiCompanion = function;
            this.WakelockPlusApiCodec = i;
            this.Messages_gKt = errorMode;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new SpscArrayQueue(i);
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ArtificialStackFrames, subscription)) {
                this.ArtificialStackFrames = subscription;
                this.FlutterError.onSubscribe(this);
                subscription.request(this.WakelockPlusApiCodec);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda0.offer(t)) {
                this.ArtificialStackFrames.cancel();
                onError(new MissingBackpressureException("queue full?!"));
            } else {
                IsEnabledMessageCompanion();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessageCompanion = true;
            IsEnabledMessageCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2, j);
            IsEnabledMessageCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtils = true;
            this.ArtificialStackFrames.cancel();
            DisposableHelper.IsEnabledMessage(this.ToggleMessage);
            if (getAndIncrement() == 0) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.clear();
                this.ToggleMessageCompanion = null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
        
            r2.clear();
            r15.ToggleMessageCompanion = null;
            r0.onError(io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3));
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessageCompanion() {
            /*
                r15 = this;
                int r0 = r15.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                org.reactivestreams.Subscriber<? super R> r0 = r15.FlutterError
                io.reactivex.internal.util.ErrorMode r1 = r15.Messages_gKt
                io.reactivex.internal.fuseable.SimplePlainQueue<T> r2 = r15.WakelockPlusApiCompanionExternalSyntheticLambda0
                io.reactivex.internal.util.AtomicThrowable r3 = r15.WakelockPlusApi
                java.util.concurrent.atomic.AtomicLong r4 = r15.WakelockPlusApiCompanioncodec2
                int r5 = r15.WakelockPlusApiCodec
                int r6 = r5 >> 1
                int r5 = r5 - r6
                r6 = 1
                r7 = r6
            L18:
                boolean r8 = r15.ColorUtils
                r9 = 0
                if (r8 == 0) goto L24
                r2.clear()
                r15.ToggleMessageCompanion = r9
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
                r15.ToggleMessageCompanion = r9
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                r0.onError(r1)
                return
            L43:
                r10 = 0
                if (r8 != 0) goto La2
                boolean r8 = r15.IsEnabledMessageCompanion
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
                org.reactivestreams.Subscription r8 = r15.ArtificialStackFrames
                long r10 = (long) r5
                r8.request(r10)
                goto L75
            L73:
                r15.IsEnabledMessage = r8
            L75:
                io.reactivex.functions.Function<? super T, ? extends io.reactivex.SingleSource<? extends R>> r8 = r15.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L8b
                java.lang.Object r8 = r8.apply(r9)     // Catch: java.lang.Throwable -> L8b
                java.lang.String r9 = "The mapper returned a null SingleSource"
                java.lang.Object r8 = io.reactivex.internal.functions.ObjectHelper.ColorUtils(r8, r9)     // Catch: java.lang.Throwable -> L8b
                io.reactivex.SingleSource r8 = (io.reactivex.SingleSource) r8     // Catch: java.lang.Throwable -> L8b
                r15.WakelockPlusApiCompanionExternalSyntheticLambda1 = r6
                io.reactivex.internal.operators.mixed.FlowableConcatMapSingle$ConcatMapSingleSubscriber$ConcatMapSingleObserver<R> r9 = r15.ToggleMessage
                r8.subscribe(r9)
                goto Lbf
            L8b:
                r1 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r1)
                org.reactivestreams.Subscription r4 = r15.ArtificialStackFrames
                r4.cancel()
                r2.clear()
                io.reactivex.internal.util.ExceptionHelper.IsEnabledMessageCompanion(r3, r1)
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                r0.onError(r1)
                return
            La2:
                r11 = 2
                if (r8 != r11) goto Lbf
                long r11 = r15.ColorUtilsCompanion
                long r13 = r4.get()
                int r8 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
                if (r8 == 0) goto Lbf
                R r8 = r15.ToggleMessageCompanion
                r15.ToggleMessageCompanion = r9
                r0.onNext(r8)
                r8 = 1
                long r11 = r11 + r8
                r15.ColorUtilsCompanion = r11
                r15.WakelockPlusApiCompanionExternalSyntheticLambda1 = r10
                goto L18
            Lbf:
                int r7 = -r7
                int r7 = r15.addAndGet(r7)
                if (r7 != 0) goto L18
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.FlowableConcatMapSingle.ConcatMapSingleSubscriber.IsEnabledMessageCompanion():void");
        }

        static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
            final ConcatMapSingleSubscriber<?, R> ColorUtilsCompanion;

            ConcatMapSingleObserver(ConcatMapSingleSubscriber<?, R> concatMapSingleSubscriber) {
                this.ColorUtilsCompanion = concatMapSingleSubscriber;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(R r) {
                ConcatMapSingleSubscriber<?, R> concatMapSingleSubscriber = this.ColorUtilsCompanion;
                concatMapSingleSubscriber.ToggleMessageCompanion = r;
                concatMapSingleSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1 = 2;
                concatMapSingleSubscriber.IsEnabledMessageCompanion();
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                ConcatMapSingleSubscriber<?, R> concatMapSingleSubscriber = this.ColorUtilsCompanion;
                if (ExceptionHelper.IsEnabledMessageCompanion(concatMapSingleSubscriber.WakelockPlusApi, th)) {
                    if (concatMapSingleSubscriber.Messages_gKt != ErrorMode.END) {
                        concatMapSingleSubscriber.ArtificialStackFrames.cancel();
                    }
                    concatMapSingleSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                    concatMapSingleSubscriber.IsEnabledMessageCompanion();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApi, th)) {
                if (this.Messages_gKt == ErrorMode.IMMEDIATE) {
                    DisposableHelper.IsEnabledMessage(this.ToggleMessage);
                }
                this.IsEnabledMessageCompanion = true;
                IsEnabledMessageCompanion();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
