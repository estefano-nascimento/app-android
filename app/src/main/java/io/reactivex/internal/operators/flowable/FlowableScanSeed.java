package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableScanSeed<T, R> extends AbstractFlowableWithUpstream<T, R> {
    final BiFunction<R, ? super T, R> FlutterError;
    final Callable<R> IsEnabledMessage;

    public FlowableScanSeed(Flowable<T> flowable, Callable<R> callable, BiFunction<R, ? super T, R> biFunction) {
        super(flowable);
        this.FlutterError = biFunction;
        this.IsEnabledMessage = callable;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        try {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new ScanSeedSubscriber(subscriber, this.FlutterError, ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "The seed supplied is null"), bufferSize()));
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptySubscription.ColorUtils(th, subscriber);
        }
    }

    static final class ScanSeedSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        final BiFunction<R, ? super T, R> ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Subscriber<? super R> FlutterError;
        volatile boolean IsEnabledMessage;
        int IsEnabledMessageCompanion;
        Throwable Messages_gKt;
        final int ToggleMessage;
        final SimplePlainQueue<R> ToggleMessageCompanion;
        final int WakelockPlusApi;
        R WakelockPlusApiCodec;
        final AtomicLong WakelockPlusApiCompanion;
        Subscription WakelockPlusApiCompanionExternalSyntheticLambda0;

        ScanSeedSubscriber(Subscriber<? super R> subscriber, BiFunction<R, ? super T, R> biFunction, R r, int i) {
            this.FlutterError = subscriber;
            this.ColorUtils = biFunction;
            this.WakelockPlusApiCodec = r;
            this.ToggleMessage = i;
            this.WakelockPlusApi = i - (i >> 2);
            SpscArrayQueue spscArrayQueue = new SpscArrayQueue(i);
            this.ToggleMessageCompanion = spscArrayQueue;
            spscArrayQueue.offer(r);
            this.WakelockPlusApiCompanion = new AtomicLong();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda0, subscription)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = subscription;
                this.FlutterError.onSubscribe(this);
                subscription.request(this.ToggleMessage - 1);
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
        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            if (this.ColorUtilsCompanion) {
                return;
            }
            try {
                R r = (R) ObjectHelper.ColorUtils(this.ColorUtils.apply(this.WakelockPlusApiCodec, t), "The accumulator returned a null value");
                this.WakelockPlusApiCodec = r;
                this.ToggleMessageCompanion.offer(r);
                ColorUtilsCompanion();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
            this.Messages_gKt = th;
            this.ColorUtilsCompanion = true;
            ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.ColorUtilsCompanion = true;
            ColorUtilsCompanion();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessage = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.cancel();
            if (getAndIncrement() == 0) {
                this.ToggleMessageCompanion.clear();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this.WakelockPlusApiCompanion, j);
                ColorUtilsCompanion();
            }
        }

        private void ColorUtilsCompanion() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super R> subscriber = this.FlutterError;
            SimplePlainQueue<R> simplePlainQueue = this.ToggleMessageCompanion;
            int i = this.WakelockPlusApi;
            int i2 = this.IsEnabledMessageCompanion;
            int iAddAndGet = 1;
            do {
                long j = this.WakelockPlusApiCompanion.get();
                long j2 = 0;
                while (j2 != j) {
                    if (this.IsEnabledMessage) {
                        simplePlainQueue.clear();
                        return;
                    }
                    boolean z = this.ColorUtilsCompanion;
                    if (z && (th = this.Messages_gKt) != null) {
                        simplePlainQueue.clear();
                        subscriber.onError(th);
                        return;
                    }
                    R rPoll = simplePlainQueue.poll();
                    boolean z2 = rPoll == null;
                    if (!z || !z2) {
                        if (z2) {
                            break;
                        }
                        subscriber.onNext(rPoll);
                        j2++;
                        i2++;
                        if (i2 == i) {
                            this.WakelockPlusApiCompanionExternalSyntheticLambda0.request(i);
                            i2 = 0;
                        }
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (j2 == j && this.ColorUtilsCompanion) {
                    Throwable th2 = this.Messages_gKt;
                    if (th2 != null) {
                        simplePlainQueue.clear();
                        subscriber.onError(th2);
                        return;
                    } else if (simplePlainQueue.isEmpty()) {
                        subscriber.onComplete();
                        return;
                    }
                }
                if (j2 != 0) {
                    BackpressureHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, j2);
                }
                this.IsEnabledMessageCompanion = i2;
                iAddAndGet = addAndGet(-iAddAndGet);
            } while (iAddAndGet != 0);
        }
    }
}
