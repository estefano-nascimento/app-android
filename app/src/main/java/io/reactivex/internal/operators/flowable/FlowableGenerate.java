package io.reactivex.internal.operators.flowable;

import io.reactivex.Emitter;
import io.reactivex.Flowable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableGenerate<T, S> extends Flowable<T> {
    final BiFunction<S, Emitter<T>, S> ColorUtils;
    final Callable<S> ColorUtilsCompanion;
    final Consumer<? super S> IsEnabledMessageCompanion;

    public FlowableGenerate(Callable<S> callable, BiFunction<S, Emitter<T>, S> biFunction, Consumer<? super S> consumer) {
        this.ColorUtilsCompanion = callable;
        this.ColorUtils = biFunction;
        this.IsEnabledMessageCompanion = consumer;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        try {
            subscriber.onSubscribe(new GeneratorSubscription(subscriber, this.ColorUtils, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion.call()));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptySubscription.ColorUtils(th, subscriber);
        }
    }

    static final class GeneratorSubscription<T, S> extends AtomicLong implements Emitter<T>, Subscription {
        final Consumer<? super S> ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final BiFunction<S, ? super Emitter<T>, S> FlutterError;
        boolean IsEnabledMessage;
        final Subscriber<? super T> IsEnabledMessageCompanion;
        S ToggleMessage;
        boolean WakelockPlusApi;

        GeneratorSubscription(Subscriber<? super T> subscriber, BiFunction<S, ? super Emitter<T>, S> biFunction, Consumer<? super S> consumer, S s) {
            this.IsEnabledMessageCompanion = subscriber;
            this.FlutterError = biFunction;
            this.ColorUtils = consumer;
            this.ToggleMessage = s;
        }

        /* JADX WARN: Code restructure failed: missing block: B:40:0x0073, code lost:
        
            r9.ToggleMessage = r0;
            r10 = addAndGet(-r4);
         */
        @Override // org.reactivestreams.Subscription
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void request(long r10) {
            /*
                r9 = this;
                boolean r0 = io.reactivex.internal.subscriptions.SubscriptionHelper.IsEnabledMessageCompanion(r10)
                if (r0 != 0) goto L7
                return
            L7:
                long r0 = io.reactivex.internal.util.BackpressureHelper.ColorUtilsCompanion(r9, r10)
                r2 = 0
                int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r0 == 0) goto L12
                return
            L12:
                S r0 = r9.ToggleMessage
                io.reactivex.functions.BiFunction<S, ? super io.reactivex.Emitter<T>, S> r1 = r9.FlutterError
            L16:
                r4 = r2
            L17:
                int r6 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
                if (r6 == 0) goto L6b
                boolean r6 = r9.ColorUtilsCompanion
                r7 = 0
                if (r6 == 0) goto L30
                r9.ToggleMessage = r7
                io.reactivex.functions.Consumer<? super S> r10 = r9.ColorUtils     // Catch: java.lang.Throwable -> L28
                r10.accept(r0)     // Catch: java.lang.Throwable -> L28
                return
            L28:
                r10 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r10)
                io.reactivex.plugins.RxJavaPlugins.IsEnabledMessageCompanion(r10)
                return
            L30:
                r6 = 0
                r9.IsEnabledMessage = r6
                r6 = 1
                java.lang.Object r0 = r1.apply(r0, r9)     // Catch: java.lang.Throwable -> L52
                boolean r8 = r9.WakelockPlusApi
                if (r8 == 0) goto L4e
                r9.ColorUtilsCompanion = r6
                r9.ToggleMessage = r7
                io.reactivex.functions.Consumer<? super S> r10 = r9.ColorUtils     // Catch: java.lang.Throwable -> L46
                r10.accept(r0)     // Catch: java.lang.Throwable -> L46
                return
            L46:
                r10 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r10)
                io.reactivex.plugins.RxJavaPlugins.IsEnabledMessageCompanion(r10)
                return
            L4e:
                r6 = 1
                long r4 = r4 + r6
                goto L17
            L52:
                r10 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r10)
                r9.ColorUtilsCompanion = r6
                r9.ToggleMessage = r7
                r9.onError(r10)
                io.reactivex.functions.Consumer<? super S> r10 = r9.ColorUtils     // Catch: java.lang.Throwable -> L63
                r10.accept(r0)     // Catch: java.lang.Throwable -> L63
                return
            L63:
                r10 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r10)
                io.reactivex.plugins.RxJavaPlugins.IsEnabledMessageCompanion(r10)
                return
            L6b:
                long r10 = r9.get()
                int r6 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
                if (r6 != 0) goto L17
                r9.ToggleMessage = r0
                long r10 = -r4
                long r10 = r9.addAndGet(r10)
                int r4 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
                if (r4 != 0) goto L16
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableGenerate.GeneratorSubscription.request(long):void");
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            if (BackpressureHelper.ColorUtilsCompanion(this, 1L) == 0) {
                S s = this.ToggleMessage;
                this.ToggleMessage = null;
                try {
                    this.ColorUtils.accept(s);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }

        @Override // io.reactivex.Emitter
        public final void onNext(T t) {
            if (this.WakelockPlusApi) {
                return;
            }
            if (this.IsEnabledMessage) {
                onError(new IllegalStateException("onNext already called in this generate turn"));
            } else if (t == null) {
                onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
            } else {
                this.IsEnabledMessage = true;
                this.IsEnabledMessageCompanion.onNext(t);
            }
        }

        @Override // io.reactivex.Emitter
        public final void onError(Throwable th) {
            if (this.WakelockPlusApi) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            if (th == null) {
                th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
            }
            this.WakelockPlusApi = true;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Emitter
        public final void onComplete() {
            if (this.WakelockPlusApi) {
                return;
            }
            this.WakelockPlusApi = true;
            this.IsEnabledMessageCompanion.onComplete();
        }
    }
}
