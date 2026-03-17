package io.reactivex.internal.operators.mixed;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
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

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableSwitchMapSingle<T, R> extends Flowable<R> {
    final boolean ColorUtilsCompanion;
    final Function<? super T, ? extends SingleSource<? extends R>> IsEnabledMessage;
    final Flowable<T> IsEnabledMessageCompanion;

    public FlowableSwitchMapSingle(Flowable<T> flowable, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
        this.IsEnabledMessageCompanion = flowable;
        this.IsEnabledMessage = function;
        this.ColorUtilsCompanion = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new SwitchMapSingleSubscriber(subscriber, this.IsEnabledMessage, this.ColorUtilsCompanion));
    }

    static final class SwitchMapSingleSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        static final SwitchMapSingleObserver<Object> IsEnabledMessageCompanion = new SwitchMapSingleObserver<>(null);
        volatile boolean ColorUtils;
        final Subscriber<? super R> ColorUtilsCompanion;
        final boolean FlutterError;
        volatile boolean IsEnabledMessage;
        final Function<? super T, ? extends SingleSource<? extends R>> ToggleMessage;
        long WakelockPlusApi;
        Subscription WakelockPlusApiCodec;
        final AtomicThrowable ToggleMessageCompanion = new AtomicThrowable();
        final AtomicLong Messages_gKt = new AtomicLong();
        final AtomicReference<SwitchMapSingleObserver<R>> WakelockPlusApiCompanion = new AtomicReference<>();

        SwitchMapSingleSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
            this.ColorUtilsCompanion = subscriber;
            this.ToggleMessage = function;
            this.FlutterError = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCodec, subscription)) {
                this.WakelockPlusApiCodec = subscription;
                this.ColorUtilsCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            SwitchMapSingleObserver<R> switchMapSingleObserver;
            SwitchMapSingleObserver<R> switchMapSingleObserver2 = this.WakelockPlusApiCompanion.get();
            if (switchMapSingleObserver2 != null) {
                DisposableHelper.IsEnabledMessage(switchMapSingleObserver2);
            }
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.ColorUtils(this.ToggleMessage.apply(t), "The mapper returned a null SingleSource");
                SwitchMapSingleObserver switchMapSingleObserver3 = new SwitchMapSingleObserver(this);
                do {
                    switchMapSingleObserver = this.WakelockPlusApiCompanion.get();
                    if (switchMapSingleObserver == IsEnabledMessageCompanion) {
                        return;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanion, switchMapSingleObserver, switchMapSingleObserver3));
                singleSource.subscribe(switchMapSingleObserver3);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApiCodec.cancel();
                this.WakelockPlusApiCompanion.getAndSet((SwitchMapSingleObserver<R>) IsEnabledMessageCompanion);
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.ColorUtils = true;
            FlutterError();
        }

        final void ColorUtilsCompanion() {
            AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.WakelockPlusApiCompanion;
            SwitchMapSingleObserver<Object> switchMapSingleObserver = IsEnabledMessageCompanion;
            SwitchMapSingleObserver<R> andSet = atomicReference.getAndSet((SwitchMapSingleObserver<R>) switchMapSingleObserver);
            if (andSet == null || andSet == switchMapSingleObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.Messages_gKt, j);
            FlutterError();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.IsEnabledMessage = true;
            this.WakelockPlusApiCodec.cancel();
            AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.WakelockPlusApiCompanion;
            SwitchMapSingleObserver<Object> switchMapSingleObserver = IsEnabledMessageCompanion;
            SwitchMapSingleObserver<R> andSet = atomicReference.getAndSet((SwitchMapSingleObserver<R>) switchMapSingleObserver);
            if (andSet == null || andSet == switchMapSingleObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        final void FlutterError() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super R> subscriber = this.ColorUtilsCompanion;
            AtomicThrowable atomicThrowable = this.ToggleMessageCompanion;
            AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.WakelockPlusApiCompanion;
            AtomicLong atomicLong = this.Messages_gKt;
            long j = this.WakelockPlusApi;
            int iAddAndGet = 1;
            while (!this.IsEnabledMessage) {
                if (atomicThrowable.get() != null && !this.FlutterError) {
                    subscriber.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                    return;
                }
                boolean z = this.ColorUtils;
                SwitchMapSingleObserver<R> switchMapSingleObserver = atomicReference.get();
                boolean z2 = switchMapSingleObserver == null;
                if (!z || !z2) {
                    if (!z2 && switchMapSingleObserver.IsEnabledMessageCompanion != null && j != atomicLong.get()) {
                        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, switchMapSingleObserver, null);
                        subscriber.onNext(switchMapSingleObserver.IsEnabledMessageCompanion);
                        j++;
                    } else {
                        this.WakelockPlusApi = j;
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } else {
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                    if (thColorUtils != null) {
                        subscriber.onError(thColorUtils);
                        return;
                    } else {
                        subscriber.onComplete();
                        return;
                    }
                }
            }
        }

        static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
            final SwitchMapSingleSubscriber<?, R> ColorUtils;
            volatile R IsEnabledMessageCompanion;

            SwitchMapSingleObserver(SwitchMapSingleSubscriber<?, R> switchMapSingleSubscriber) {
                this.ColorUtils = switchMapSingleSubscriber;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(R r) {
                this.IsEnabledMessageCompanion = r;
                this.ColorUtils.FlutterError();
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                SwitchMapSingleSubscriber<?, R> switchMapSingleSubscriber = this.ColorUtils;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapSingleSubscriber.WakelockPlusApiCompanion, this, null) && ExceptionHelper.IsEnabledMessageCompanion(switchMapSingleSubscriber.ToggleMessageCompanion, th)) {
                    if (!switchMapSingleSubscriber.FlutterError) {
                        switchMapSingleSubscriber.WakelockPlusApiCodec.cancel();
                        switchMapSingleSubscriber.ColorUtilsCompanion();
                    }
                    switchMapSingleSubscriber.FlutterError();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                if (!this.FlutterError) {
                    ColorUtilsCompanion();
                }
                this.ColorUtils = true;
                FlutterError();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
