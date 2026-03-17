package io.reactivex.internal.operators.mixed;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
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
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableSwitchMapCompletable<T> extends Completable {
    final Observable<T> ColorUtils;
    final boolean ColorUtilsCompanion;
    final Function<? super T, ? extends CompletableSource> IsEnabledMessage;

    public ObservableSwitchMapCompletable(Observable<T> observable, Function<? super T, ? extends CompletableSource> function, boolean z) {
        this.ColorUtils = observable;
        this.IsEnabledMessage = function;
        this.ColorUtilsCompanion = z;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        if (ScalarXMapZHelper.ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessage, completableObserver)) {
            return;
        }
        this.ColorUtils.subscribe(new SwitchMapCompletableObserver(completableObserver, this.IsEnabledMessage, this.ColorUtilsCompanion));
    }

    static final class SwitchMapCompletableObserver<T> implements Observer<T>, Disposable {
        static final SwitchMapInnerObserver ColorUtilsCompanion = new SwitchMapInnerObserver(null);
        final CompletableObserver ColorUtils;
        final boolean FlutterError;
        volatile boolean IsEnabledMessageCompanion;
        Disposable Messages_gKt;
        final Function<? super T, ? extends CompletableSource> ToggleMessage;
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final AtomicReference<SwitchMapInnerObserver> WakelockPlusApiCompanion = new AtomicReference<>();

        SwitchMapCompletableObserver(CompletableObserver completableObserver, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.ColorUtils = completableObserver;
            this.ToggleMessage = function;
            this.FlutterError = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.Messages_gKt, disposable)) {
                this.Messages_gKt = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            SwitchMapInnerObserver switchMapInnerObserver;
            try {
                CompletableSource completableSource = (CompletableSource) ObjectHelper.ColorUtils(this.ToggleMessage.apply(t), "The mapper returned a null CompletableSource");
                SwitchMapInnerObserver switchMapInnerObserver2 = new SwitchMapInnerObserver(this);
                do {
                    switchMapInnerObserver = this.WakelockPlusApiCompanion.get();
                    if (switchMapInnerObserver == ColorUtilsCompanion) {
                        return;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanion, switchMapInnerObserver, switchMapInnerObserver2));
                if (switchMapInnerObserver != null) {
                    DisposableHelper.IsEnabledMessage(switchMapInnerObserver);
                }
                completableSource.subscribe(switchMapInnerObserver2);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.Messages_gKt.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.IsEnabledMessageCompanion = true;
            if (this.WakelockPlusApiCompanion.get() == null) {
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.IsEnabledMessage);
                if (thColorUtils == null) {
                    this.ColorUtils.onComplete();
                } else {
                    this.ColorUtils.onError(thColorUtils);
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.Messages_gKt.dispose();
            AtomicReference<SwitchMapInnerObserver> atomicReference = this.WakelockPlusApiCompanion;
            SwitchMapInnerObserver switchMapInnerObserver = ColorUtilsCompanion;
            SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
            if (andSet == null || andSet == switchMapInnerObserver) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCompanion.get() == ColorUtilsCompanion;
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
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapCompletableObserver.WakelockPlusApiCompanion, this, null) && ExceptionHelper.IsEnabledMessageCompanion(switchMapCompletableObserver.IsEnabledMessage, th)) {
                    if (switchMapCompletableObserver.FlutterError) {
                        if (switchMapCompletableObserver.IsEnabledMessageCompanion) {
                            switchMapCompletableObserver.ColorUtils.onError(ExceptionHelper.ColorUtils(switchMapCompletableObserver.IsEnabledMessage));
                            return;
                        }
                        return;
                    }
                    switchMapCompletableObserver.dispose();
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(switchMapCompletableObserver.IsEnabledMessage);
                    if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                        switchMapCompletableObserver.ColorUtils.onError(thColorUtils);
                        return;
                    }
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                SwitchMapCompletableObserver<?> switchMapCompletableObserver = this.ColorUtils;
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(switchMapCompletableObserver.WakelockPlusApiCompanion, this, null) && switchMapCompletableObserver.IsEnabledMessageCompanion) {
                    Throwable thColorUtils = ExceptionHelper.ColorUtils(switchMapCompletableObserver.IsEnabledMessage);
                    if (thColorUtils == null) {
                        switchMapCompletableObserver.ColorUtils.onComplete();
                    } else {
                        switchMapCompletableObserver.ColorUtils.onError(thColorUtils);
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                if (this.FlutterError) {
                    onComplete();
                    return;
                }
                AtomicReference<SwitchMapInnerObserver> atomicReference = this.WakelockPlusApiCompanion;
                SwitchMapInnerObserver switchMapInnerObserver = ColorUtilsCompanion;
                SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
                if (andSet != null && andSet != switchMapInnerObserver) {
                    DisposableHelper.IsEnabledMessage(andSet);
                }
                Throwable thColorUtils = ExceptionHelper.ColorUtils(this.IsEnabledMessage);
                if (thColorUtils != ExceptionHelper.IsEnabledMessage) {
                    this.ColorUtils.onError(thColorUtils);
                    return;
                }
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
