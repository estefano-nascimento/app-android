package io.reactivex.internal.operators.mixed;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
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
public final class FlowableSwitchMapMaybe<T, R> extends Flowable<R> {
    final boolean ColorUtils;
    final Function<? super T, ? extends MaybeSource<? extends R>> FlutterError;
    final Flowable<T> IsEnabledMessage;

    public FlowableSwitchMapMaybe(Flowable<T> flowable, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
        this.IsEnabledMessage = flowable;
        this.FlutterError = function;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super R> subscriber) {
        this.IsEnabledMessage.subscribe((FlowableSubscriber) new SwitchMapMaybeSubscriber(subscriber, this.FlutterError, this.ColorUtils));
    }

    static final class SwitchMapMaybeSubscriber<T, R> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
        static final SwitchMapMaybeObserver<Object> IsEnabledMessageCompanion = new SwitchMapMaybeObserver<>(null);
        final boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Subscriber<? super R> FlutterError;
        volatile boolean IsEnabledMessage;
        final Function<? super T, ? extends MaybeSource<? extends R>> Messages_gKt;
        long ToggleMessage;
        Subscription WakelockPlusApiCompanionExternalSyntheticLambda1;
        final AtomicThrowable WakelockPlusApiCompanion = new AtomicThrowable();
        final AtomicLong ToggleMessageCompanion = new AtomicLong();
        final AtomicReference<SwitchMapMaybeObserver<R>> WakelockPlusApi = new AtomicReference<>();

        SwitchMapMaybeSubscriber(Subscriber<? super R> subscriber, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
            this.FlutterError = subscriber;
            this.Messages_gKt = function;
            this.ColorUtils = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApiCompanionExternalSyntheticLambda1, subscription)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = subscription;
                this.FlutterError.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            SwitchMapMaybeObserver<R> switchMapMaybeObserver;
            SwitchMapMaybeObserver<R> switchMapMaybeObserver2 = this.WakelockPlusApi.get();
            if (switchMapMaybeObserver2 != null) {
                DisposableHelper.IsEnabledMessage(switchMapMaybeObserver2);
            }
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.ColorUtils(this.Messages_gKt.apply(t), "The mapper returned a null MaybeSource");
                SwitchMapMaybeObserver switchMapMaybeObserver3 = new SwitchMapMaybeObserver(this);
                do {
                    switchMapMaybeObserver = this.WakelockPlusApi.get();
                    if (switchMapMaybeObserver == IsEnabledMessageCompanion) {
                        return;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApi, switchMapMaybeObserver, switchMapMaybeObserver3));
                maybeSource.subscribe(switchMapMaybeObserver3);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
                this.WakelockPlusApi.getAndSet((SwitchMapMaybeObserver<R>) IsEnabledMessageCompanion);
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage = true;
            IsEnabledMessage();
        }

        final void IsEnabledMessageCompanion() {
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.WakelockPlusApi;
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver = IsEnabledMessageCompanion;
            SwitchMapMaybeObserver<R> andSet = atomicReference.getAndSet((SwitchMapMaybeObserver<R>) switchMapMaybeObserver);
            if (andSet == null || andSet == switchMapMaybeObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            BackpressureHelper.ColorUtilsCompanion(this.ToggleMessageCompanion, j);
            IsEnabledMessage();
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.WakelockPlusApi;
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver = IsEnabledMessageCompanion;
            SwitchMapMaybeObserver<R> andSet = atomicReference.getAndSet((SwitchMapMaybeObserver<R>) switchMapMaybeObserver);
            if (andSet == null || andSet == switchMapMaybeObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        final void IsEnabledMessage() {
            if (getAndIncrement() != 0) {
                return;
            }
            Subscriber<? super R> subscriber = this.FlutterError;
            AtomicThrowable atomicThrowable = this.WakelockPlusApiCompanion;
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.WakelockPlusApi;
            AtomicLong atomicLong = this.ToggleMessageCompanion;
            long j = this.ToggleMessage;
            int iAddAndGet = 1;
            while (!this.ColorUtilsCompanion) {
                if (atomicThrowable.get() != null && !this.ColorUtils) {
                    subscriber.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                    return;
                }
                boolean z = this.IsEnabledMessage;
                SwitchMapMaybeObserver<R> switchMapMaybeObserver = atomicReference.get();
                boolean z2 = switchMapMaybeObserver == null;
                if (!z || !z2) {
                    if (!z2 && switchMapMaybeObserver.IsEnabledMessageCompanion != null && j != atomicLong.get()) {
                        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, switchMapMaybeObserver, null);
                        subscriber.onNext(switchMapMaybeObserver.IsEnabledMessageCompanion);
                        j++;
                    } else {
                        this.ToggleMessage = j;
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

        static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
            final SwitchMapMaybeSubscriber<?, R> ColorUtilsCompanion;
            volatile R IsEnabledMessageCompanion;

            SwitchMapMaybeObserver(SwitchMapMaybeSubscriber<?, R> switchMapMaybeSubscriber) {
                this.ColorUtilsCompanion = switchMapMaybeSubscriber;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(R r) {
                this.IsEnabledMessageCompanion = r;
                this.ColorUtilsCompanion.IsEnabledMessage();
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                SwitchMapMaybeSubscriber<?, R> switchMapMaybeSubscriber = this.ColorUtilsCompanion;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapMaybeSubscriber.WakelockPlusApi, this, null) && ExceptionHelper.IsEnabledMessageCompanion(switchMapMaybeSubscriber.WakelockPlusApiCompanion, th)) {
                    if (!switchMapMaybeSubscriber.ColorUtils) {
                        switchMapMaybeSubscriber.WakelockPlusApiCompanionExternalSyntheticLambda1.cancel();
                        switchMapMaybeSubscriber.IsEnabledMessageCompanion();
                    }
                    switchMapMaybeSubscriber.IsEnabledMessage();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                SwitchMapMaybeSubscriber<?, R> switchMapMaybeSubscriber = this.ColorUtilsCompanion;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapMaybeSubscriber.WakelockPlusApi, this, null)) {
                    switchMapMaybeSubscriber.IsEnabledMessage();
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th)) {
                if (!this.ColorUtils) {
                    IsEnabledMessageCompanion();
                }
                this.IsEnabledMessage = true;
                IsEnabledMessage();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
