package io.reactivex.internal.operators.parallel;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.ConditionalSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.parallel.ParallelFailureHandling;
import io.reactivex.parallel.ParallelFlowable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelFilterTry<T> extends ParallelFlowable<T> {
    final Predicate<? super T> FlutterError;
    final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> IsEnabledMessage;
    final ParallelFlowable<T> IsEnabledMessageCompanion;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super T>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                Subscriber<? super T> subscriber = subscriberArr[i];
                if (subscriber instanceof ConditionalSubscriber) {
                    subscriberArr2[i] = new ParallelFilterConditionalSubscriber((ConditionalSubscriber) subscriber, this.FlutterError, this.IsEnabledMessage);
                } else {
                    subscriberArr2[i] = new ParallelFilterSubscriber(subscriber, this.FlutterError, this.IsEnabledMessage);
                }
            }
            this.IsEnabledMessageCompanion.FlutterError(subscriberArr2);
        }
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.IsEnabledMessageCompanion.FlutterError();
    }

    static abstract class BaseFilterSubscriber<T> implements ConditionalSubscriber<T>, Subscription {
        final BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> ColorUtils;
        Subscription FlutterError;
        boolean IsEnabledMessage;
        final Predicate<? super T> IsEnabledMessageCompanion;

        BaseFilterSubscriber(Predicate<? super T> predicate, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            this.IsEnabledMessageCompanion = predicate;
            this.ColorUtils = biFunction;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.FlutterError.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.FlutterError.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (IsEnabledMessageCompanion(t) || this.IsEnabledMessage) {
                return;
            }
            this.FlutterError.request(1L);
        }
    }

    static final class ParallelFilterSubscriber<T> extends BaseFilterSubscriber<T> {
        final Subscriber<? super T> ColorUtilsCompanion;

        ParallelFilterSubscriber(Subscriber<? super T> subscriber, Predicate<? super T> predicate, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            super(predicate, biFunction);
            this.ColorUtilsCompanion = subscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            int i;
            if (!this.IsEnabledMessage) {
                long j = 0;
                do {
                    try {
                        if (!this.IsEnabledMessageCompanion.test(t)) {
                            return false;
                        }
                        this.ColorUtilsCompanion.onNext(t);
                        return true;
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        try {
                            j++;
                            i = AnonymousClass1.FlutterError[((ParallelFailureHandling) ObjectHelper.ColorUtils(this.ColorUtils.apply(Long.valueOf(j), th), "The errorHandler returned a null item")).ordinal()];
                        } catch (Throwable th2) {
                            Exceptions.ColorUtils(th2);
                            cancel();
                            onError(new CompositeException(th, th2));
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
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtilsCompanion.onComplete();
        }
    }

    /* JADX INFO: renamed from: io.reactivex.internal.operators.parallel.ParallelFilterTry$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] FlutterError;

        static {
            int[] iArr = new int[ParallelFailureHandling.values().length];
            FlutterError = iArr;
            try {
                iArr[ParallelFailureHandling.RETRY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                FlutterError[ParallelFailureHandling.SKIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                FlutterError[ParallelFailureHandling.STOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static final class ParallelFilterConditionalSubscriber<T> extends BaseFilterSubscriber<T> {
        final ConditionalSubscriber<? super T> ColorUtilsCompanion;

        ParallelFilterConditionalSubscriber(ConditionalSubscriber<? super T> conditionalSubscriber, Predicate<? super T> predicate, BiFunction<? super Long, ? super Throwable, ParallelFailureHandling> biFunction) {
            super(predicate, biFunction);
            this.ColorUtilsCompanion = conditionalSubscriber;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.FlutterError, subscription)) {
                this.FlutterError = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.internal.fuseable.ConditionalSubscriber
        public final boolean IsEnabledMessageCompanion(T t) {
            int i;
            if (!this.IsEnabledMessage) {
                long j = 0;
                do {
                    try {
                        return this.IsEnabledMessageCompanion.test(t) && this.ColorUtilsCompanion.IsEnabledMessageCompanion(t);
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        try {
                            j++;
                            i = AnonymousClass1.FlutterError[((ParallelFailureHandling) ObjectHelper.ColorUtils(this.ColorUtils.apply(Long.valueOf(j), th), "The errorHandler returned a null item")).ordinal()];
                        } catch (Throwable th2) {
                            Exceptions.ColorUtils(th2);
                            cancel();
                            onError(new CompositeException(th, th2));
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
            return false;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.IsEnabledMessage) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage = true;
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtilsCompanion.onComplete();
        }
    }
}
