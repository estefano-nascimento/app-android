package io.reactivex.internal.operators.mixed;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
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

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableSwitchMapSingle<T, R> extends Observable<R> {
    final Function<? super T, ? extends SingleSource<? extends R>> ColorUtils;
    final boolean FlutterError;
    final Observable<T> IsEnabledMessageCompanion;

    public ObservableSwitchMapSingle(Observable<T> observable, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
        this.IsEnabledMessageCompanion = observable;
        this.ColorUtils = function;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        if (ScalarXMapZHelper.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, this.ColorUtils, observer)) {
            return;
        }
        this.IsEnabledMessageCompanion.subscribe(new SwitchMapSingleMainObserver(observer, this.ColorUtils, this.FlutterError));
    }

    static final class SwitchMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        static final SwitchMapSingleObserver<Object> IsEnabledMessage = new SwitchMapSingleObserver<>(null);
        volatile boolean ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final Observer<? super R> FlutterError;
        final boolean IsEnabledMessageCompanion;
        Disposable ToggleMessage;
        final AtomicThrowable ToggleMessageCompanion = new AtomicThrowable();
        final AtomicReference<SwitchMapSingleObserver<R>> WakelockPlusApi = new AtomicReference<>();
        final Function<? super T, ? extends SingleSource<? extends R>> WakelockPlusApiCompanion;

        SwitchMapSingleMainObserver(Observer<? super R> observer, Function<? super T, ? extends SingleSource<? extends R>> function, boolean z) {
            this.FlutterError = observer;
            this.WakelockPlusApiCompanion = function;
            this.IsEnabledMessageCompanion = z;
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
            SwitchMapSingleObserver<R> switchMapSingleObserver;
            SwitchMapSingleObserver<R> switchMapSingleObserver2 = this.WakelockPlusApi.get();
            if (switchMapSingleObserver2 != null) {
                DisposableHelper.IsEnabledMessage(switchMapSingleObserver2);
            }
            try {
                SingleSource singleSource = (SingleSource) ObjectHelper.ColorUtils(this.WakelockPlusApiCompanion.apply(t), "The mapper returned a null SingleSource");
                SwitchMapSingleObserver switchMapSingleObserver3 = new SwitchMapSingleObserver(this);
                do {
                    switchMapSingleObserver = this.WakelockPlusApi.get();
                    if (switchMapSingleObserver == IsEnabledMessage) {
                        return;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApi, switchMapSingleObserver, switchMapSingleObserver3));
                singleSource.subscribe(switchMapSingleObserver3);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ToggleMessage.dispose();
                this.WakelockPlusApi.getAndSet((SwitchMapSingleObserver<R>) IsEnabledMessage);
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtilsCompanion = true;
            IsEnabledMessage();
        }

        final void IsEnabledMessageCompanion() {
            AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.WakelockPlusApi;
            SwitchMapSingleObserver<Object> switchMapSingleObserver = IsEnabledMessage;
            SwitchMapSingleObserver<R> andSet = atomicReference.getAndSet((SwitchMapSingleObserver<R>) switchMapSingleObserver);
            if (andSet == null || andSet == switchMapSingleObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils = true;
            this.ToggleMessage.dispose();
            AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.WakelockPlusApi;
            SwitchMapSingleObserver<Object> switchMapSingleObserver = IsEnabledMessage;
            SwitchMapSingleObserver<R> andSet = atomicReference.getAndSet((SwitchMapSingleObserver<R>) switchMapSingleObserver);
            if (andSet == null || andSet == switchMapSingleObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        final void IsEnabledMessage() {
            if (getAndIncrement() != 0) {
                return;
            }
            Observer<? super R> observer = this.FlutterError;
            AtomicThrowable atomicThrowable = this.ToggleMessageCompanion;
            AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.WakelockPlusApi;
            int iAddAndGet = 1;
            while (!this.ColorUtils) {
                if (atomicThrowable.get() != null && !this.IsEnabledMessageCompanion) {
                    observer.onError(ExceptionHelper.ColorUtils(atomicThrowable));
                    return;
                }
                boolean z = this.ColorUtilsCompanion;
                SwitchMapSingleObserver<R> switchMapSingleObserver = atomicReference.get();
                boolean z2 = switchMapSingleObserver == null;
                if (!z || !z2) {
                    if (!z2 && switchMapSingleObserver.ColorUtils != null) {
                        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(atomicReference, switchMapSingleObserver, null);
                        observer.onNext(switchMapSingleObserver.ColorUtils);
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

        static final class SwitchMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
            volatile R ColorUtils;
            final SwitchMapSingleMainObserver<?, R> FlutterError;

            SwitchMapSingleObserver(SwitchMapSingleMainObserver<?, R> switchMapSingleMainObserver) {
                this.FlutterError = switchMapSingleMainObserver;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(R r) {
                this.ColorUtils = r;
                this.FlutterError.IsEnabledMessage();
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                SwitchMapSingleMainObserver<?, R> switchMapSingleMainObserver = this.FlutterError;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapSingleMainObserver.WakelockPlusApi, this, null) && ExceptionHelper.IsEnabledMessageCompanion(switchMapSingleMainObserver.ToggleMessageCompanion, th)) {
                    if (!switchMapSingleMainObserver.IsEnabledMessageCompanion) {
                        switchMapSingleMainObserver.ToggleMessage.dispose();
                        switchMapSingleMainObserver.IsEnabledMessageCompanion();
                    }
                    switchMapSingleMainObserver.IsEnabledMessage();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                if (!this.IsEnabledMessageCompanion) {
                    IsEnabledMessageCompanion();
                }
                this.ColorUtilsCompanion = true;
                IsEnabledMessage();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }
    }
}
