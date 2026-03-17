package io.reactivex.internal.operators.mixed;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSwitchMapMaybe<T, R> extends Observable<R> {
    final Observable<T> ColorUtilsCompanion;
    final Function<? super T, ? extends MaybeSource<? extends R>> FlutterError;
    final boolean IsEnabledMessage;

    public ObservableSwitchMapMaybe(Observable<T> observable, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
        this.ColorUtilsCompanion = observable;
        this.FlutterError = function;
        this.IsEnabledMessage = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        if (ScalarXMapZHelper.IsEnabledMessage(this.ColorUtilsCompanion, this.FlutterError, observer)) {
            return;
        }
        this.ColorUtilsCompanion.subscribe(new SwitchMapMaybeMainObserver(observer, this.FlutterError, this.IsEnabledMessage));
    }

    static final class SwitchMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        static final SwitchMapMaybeObserver<Object> IsEnabledMessageCompanion = new SwitchMapMaybeObserver<>(null);
        final boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Observer<? super R> FlutterError;
        volatile boolean IsEnabledMessage;
        Disposable ToggleMessage;
        final Function<? super T, ? extends MaybeSource<? extends R>> WakelockPlusApi;
        final AtomicThrowable WakelockPlusApiCompanion = new AtomicThrowable();
        final AtomicReference<SwitchMapMaybeObserver<R>> ToggleMessageCompanion = new AtomicReference<>();

        SwitchMapMaybeMainObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, boolean z) {
            this.FlutterError = observer;
            this.WakelockPlusApi = function;
            this.ColorUtils = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ToggleMessage, disposable)) {
                this.ToggleMessage = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            SwitchMapMaybeObserver<R> switchMapMaybeObserver;
            SwitchMapMaybeObserver<R> switchMapMaybeObserver2 = this.ToggleMessageCompanion.get();
            if (switchMapMaybeObserver2 != null) {
                DisposableHelper.IsEnabledMessage(switchMapMaybeObserver2);
            }
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.ColorUtils(this.WakelockPlusApi.apply(t), "The mapper returned a null MaybeSource");
                SwitchMapMaybeObserver switchMapMaybeObserver3 = new SwitchMapMaybeObserver(this);
                do {
                    switchMapMaybeObserver = this.ToggleMessageCompanion.get();
                    if (switchMapMaybeObserver == IsEnabledMessageCompanion) {
                        return;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ToggleMessageCompanion, switchMapMaybeObserver, switchMapMaybeObserver3));
                maybeSource.subscribe(switchMapMaybeObserver3);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ToggleMessage.dispose();
                this.ToggleMessageCompanion.getAndSet((SwitchMapMaybeObserver<R>) IsEnabledMessageCompanion);
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtilsCompanion = true;
            ColorUtilsCompanion();
        }

        final void FlutterError() {
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.ToggleMessageCompanion;
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver = IsEnabledMessageCompanion;
            SwitchMapMaybeObserver<R> andSet = atomicReference.getAndSet((SwitchMapMaybeObserver<R>) switchMapMaybeObserver);
            if (andSet == null || andSet == switchMapMaybeObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage = true;
            this.ToggleMessage.dispose();
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.ToggleMessageCompanion;
            SwitchMapMaybeObserver<Object> switchMapMaybeObserver = IsEnabledMessageCompanion;
            SwitchMapMaybeObserver<R> andSet = atomicReference.getAndSet((SwitchMapMaybeObserver<R>) switchMapMaybeObserver);
            if (andSet == null || andSet == switchMapMaybeObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        final void ColorUtilsCompanion() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer<? super R> observer = this.FlutterError;
            AtomicThrowable atomicThrowable = this.WakelockPlusApiCompanion;
            AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.ToggleMessageCompanion;
            int iAddAndGet = 1;
            while (!this.IsEnabledMessage) {
                if (atomicThrowable.get() != null && !this.ColorUtils) {
                    observer.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                    return;
                }
                boolean z = this.ColorUtilsCompanion;
                SwitchMapMaybeObserver<R> switchMapMaybeObserver = atomicReference.get();
                boolean z2 = switchMapMaybeObserver == null;
                if (!z || !z2) {
                    if (!z2 && switchMapMaybeObserver.ColorUtils != null) {
                        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, switchMapMaybeObserver, null);
                        observer.onNext(switchMapMaybeObserver.ColorUtils);
                    } else {
                        iAddAndGet = addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                } else {
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(atomicThrowable);
                    if (thColorUtils != null) {
                        observer.onError(thColorUtils);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
            }
        }

        static final class SwitchMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
            volatile R ColorUtils;
            final SwitchMapMaybeMainObserver<?, R> IsEnabledMessage;

            SwitchMapMaybeObserver(SwitchMapMaybeMainObserver<?, R> switchMapMaybeMainObserver) {
                this.IsEnabledMessage = switchMapMaybeMainObserver;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(R r) {
                this.ColorUtils = r;
                this.IsEnabledMessage.ColorUtilsCompanion();
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                SwitchMapMaybeMainObserver<?, R> switchMapMaybeMainObserver = this.IsEnabledMessage;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapMaybeMainObserver.ToggleMessageCompanion, this, null) && ExceptionHelper.IsEnabledMessageCompanion(switchMapMaybeMainObserver.WakelockPlusApiCompanion, th)) {
                    if (!switchMapMaybeMainObserver.ColorUtils) {
                        switchMapMaybeMainObserver.ToggleMessage.dispose();
                        switchMapMaybeMainObserver.FlutterError();
                    }
                    switchMapMaybeMainObserver.ColorUtilsCompanion();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                SwitchMapMaybeMainObserver<?, R> switchMapMaybeMainObserver = this.IsEnabledMessage;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapMaybeMainObserver.ToggleMessageCompanion, this, null)) {
                    switchMapMaybeMainObserver.ColorUtilsCompanion();
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion, th)) {
                if (!this.ColorUtils) {
                    FlutterError();
                }
                this.ColorUtilsCompanion = true;
                ColorUtilsCompanion();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }
}
