package io.reactivex.internal.operators.mixed;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableSwitchMapCompletable<T> extends Completable {
    final Flowable<T> ColorUtils;
    final boolean FlutterError;
    final Function<? super T, ? extends CompletableSource> IsEnabledMessageCompanion;

    public FlowableSwitchMapCompletable(Flowable<T> flowable, Function<? super T, ? extends CompletableSource> function, boolean z) {
        this.ColorUtils = flowable;
        this.IsEnabledMessageCompanion = function;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.ColorUtils.subscribe((FlowableSubscriber) new SwitchMapCompletableObserver(completableObserver, this.IsEnabledMessageCompanion, this.FlutterError));
    }

    static final class SwitchMapCompletableObserver<T> implements FlowableSubscriber<T>, Disposable {
        static final SwitchMapInnerObserver ColorUtils = new SwitchMapInnerObserver(null);
        final boolean FlutterError;
        volatile boolean IsEnabledMessage;
        final CompletableObserver IsEnabledMessageCompanion;
        final Function<? super T, ? extends CompletableSource> ToggleMessage;
        Subscription WakelockPlusApi;
        final AtomicThrowable ColorUtilsCompanion = new AtomicThrowable();
        final AtomicReference<SwitchMapInnerObserver> WakelockPlusApiCompanion = new AtomicReference<>();

        SwitchMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.IsEnabledMessageCompanion = completableObserver;
            this.ToggleMessage = function;
            this.FlutterError = z;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.WakelockPlusApi, subscription)) {
                this.WakelockPlusApi = subscription;
                this.IsEnabledMessageCompanion.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.ColorUtils(this.ToggleMessage.apply(t), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.WakelockPlusApiCompanion.get();
                    if (switchMapInnerObserver == ColorUtils) {
                        return;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanion, switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    DisposableHelper.IsEnabledMessage(switchMapInnerObserver);
                }
                completableSource.subscribe(switchMapInnerObserver2);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApi.cancel();
                onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage = true;
            if (this.WakelockPlusApiCompanion.get() == null) {
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ColorUtilsCompanion);
                if (thColorUtils == null) {
                    this.IsEnabledMessageCompanion.onComplete();
                } else {
                    this.IsEnabledMessageCompanion.onError(thColorUtils);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.WakelockPlusApi.cancel();
            AtomicReference<SwitchMapInnerObserver> atomicReference = this.WakelockPlusApiCompanion;
            SwitchMapInnerObserver switchMapInnerObserver = ColorUtils;
            SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
            if (andSet == null || andSet == switchMapInnerObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCompanion.get() == ColorUtils;
        }

        static final class SwitchMapInnerObserver extends AtomicReference<Disposable> implements CompletableObserver {
            final SwitchMapCompletableObserver<?> ColorUtils;

            SwitchMapInnerObserver(SwitchMapCompletableObserver<?> switchMapCompletableObserver) {
                this.ColorUtils = switchMapCompletableObserver;
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                SwitchMapCompletableObserver<?> switchMapCompletableObserver = this.ColorUtils;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapCompletableObserver.WakelockPlusApiCompanion, this, null) && ExceptionHelper.IsEnabledMessageCompanion(switchMapCompletableObserver.ColorUtilsCompanion, th)) {
                    if (switchMapCompletableObserver.FlutterError) {
                        if (switchMapCompletableObserver.IsEnabledMessage) {
                            switchMapCompletableObserver.IsEnabledMessageCompanion.onError(ExceptionHelper.ColorUtils(switchMapCompletableObserver.ColorUtilsCompanion));
                            return;
                        }
                        return;
                    }
                    switchMapCompletableObserver.dispose();
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(switchMapCompletableObserver.ColorUtilsCompanion);
                    if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                        switchMapCompletableObserver.IsEnabledMessageCompanion.onError(thColorUtils);
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                SwitchMapCompletableObserver<?> switchMapCompletableObserver = this.ColorUtils;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapCompletableObserver.WakelockPlusApiCompanion, this, null) && switchMapCompletableObserver.IsEnabledMessage) {
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(switchMapCompletableObserver.ColorUtilsCompanion);
                    if (thColorUtils == null) {
                        switchMapCompletableObserver.IsEnabledMessageCompanion.onComplete();
                    } else {
                        switchMapCompletableObserver.IsEnabledMessageCompanion.onError(thColorUtils);
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, th)) {
                if (this.FlutterError) {
                    onComplete();
                    return;
                }
                AtomicReference<SwitchMapInnerObserver> atomicReference = this.WakelockPlusApiCompanion;
                SwitchMapInnerObserver switchMapInnerObserver = ColorUtils;
                SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
                if (andSet != null && andSet != switchMapInnerObserver) {
                    DisposableHelper.IsEnabledMessage(andSet);
                }
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.ColorUtilsCompanion);
                if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                    this.IsEnabledMessageCompanion.onError(thColorUtils);
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
