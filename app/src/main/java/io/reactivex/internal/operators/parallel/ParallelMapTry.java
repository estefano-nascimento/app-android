package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelMapTry<T, R> extends ParallelFlowable<R> {
    final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> ColorUtilsCompanion;
    final Function<? super T, ? extends R> FlutterError;
    final ParallelFlowable<T> IsEnabledMessage;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super R>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                Subscriber<? super R> subscriber = subscriberArr[i];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i] = new ParallelMapTryConditionalSubscriber((ConditionalSubscriber) subscriber, this.FlutterError, this.ColorUtilsCompanion);
                } else {
                    subscriberArr2[i] = new ParallelMapTrySubscriber(subscriber, this.FlutterError, this.ColorUtilsCompanion);
                }
            }
            this.IsEnabledMessage.FlutterError(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.IsEnabledMessage.FlutterError();
    }

    static final class ParallelMapTrySubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {
        final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> ColorUtils;
        Subscription ColorUtilsCompanion;
        boolean FlutterError;
        final Subscriber<? super R> IsEnabledMessage;
        final Function<? super T, ? extends R> IsEnabledMessageCompanion;

        ParallelMapTrySubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends R> function, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            this.IsEnabledMessage = subscriber;
            this.IsEnabledMessageCompanion = function;
            this.ColorUtils = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtilsCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtilsCompanion = subscription;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t) || this.FlutterError) {
                return;
            }
            this.ColorUtilsCompanion.request(1L);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            int i;
            if (this.FlutterError) {
                return false;
            }
            long j = 0;
            do {
                try {
                    this.IsEnabledMessage.onNext(ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(t), "The mapper returned a null value"));
                    return true;
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    try {
                        j++;
                        i = AnonymousClass1.IsEnabledMessage[((ParallelFailureHandling) ObjectHelper.ColorUtils(this.ColorUtils.apply(Long.valueOf(j), th), "The errorHandler returned a null item")).ordinal()];
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        cancel();
                        onError(new CompositeException(th, th2));
                        return false;
                    }
                }
            } while (i == 1);
            if (i != 2) {
                if (i == 3) {
                    cancel();
                    onComplete();
                } else {
                    cancel();
                    onError(th);
                    return false;
                }
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.FlutterError = true;
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.IsEnabledMessage.onComplete();
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.parallel.ParallelMapTry$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[ParallelFailureHandling.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                IsEnabledMessage[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static final class ParallelMapTryConditionalSubscriber<T, R> implements ConditionalSubscriber<T>, Subscription {
        final ConditionalSubscriber<? super R> ColorUtils;
        Subscription ColorUtilsCompanion;
        final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> FlutterError;
        boolean IsEnabledMessage;
        final Function<? super T, ? extends R> IsEnabledMessageCompanion;

        ParallelMapTryConditionalSubscriber(ConditionalSubscriber<? super R> conditionalSubscriber, Function<? super T, ? extends R> function, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            this.ColorUtils = conditionalSubscriber;
            this.IsEnabledMessageCompanion = function;
            this.FlutterError = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtilsCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion.cancel();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtilsCompanion = subscription;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t) || this.IsEnabledMessage) {
                return;
            }
            this.ColorUtilsCompanion.request(1L);
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            int i;
            if (this.IsEnabledMessage) {
                return false;
            }
            long j = 0;
            do {
                try {
                    return this.ColorUtils.IsEnabledMessageCompanion(ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.apply(t), "The mapper returned a null value"));
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    try {
                        j++;
                        i = AnonymousClass1.IsEnabledMessage[((ParallelFailureHandling) ObjectHelper.ColorUtils(this.FlutterError.apply(Long.valueOf(j), th), "The errorHandler returned a null item")).ordinal()];
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        cancel();
                        onError(new CompositeException(th, th2));
                        return false;
                    }
                }
            } while (i == 1);
            if (i != 2) {
                if (i == 3) {
                    cancel();
                    onComplete();
                } else {
                    cancel();
                    onError(th);
                    return false;
                }
            }
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.ColorUtils.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtils.onComplete();
        }
    }
}
