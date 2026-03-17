package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import io.reactivex.internal.fuseable.SimpleQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableSwitchMap<T, R> extends AbstractObservableWithUpstream<T, R> {
    final boolean ColorUtils;
    final Function<? super T, ? extends ObservableSource<? extends R>> ColorUtilsCompanion;
    final int IsEnabledMessageCompanion;

    public ObservableSwitchMap(ObservableSource<T> observableSource, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
        super(observableSource);
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        if (ObservableScalarXMap.ColorUtilsCompanion(this.FlutterError, observer, this.ColorUtilsCompanion)) {
            return;
        }
        this.FlutterError.subscribe(new SwitchMapObserver(observer, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.ColorUtils));
    }

    static final class SwitchMapObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        static final SwitchMapInnerObserver<Object, Object> ColorUtilsCompanion;
        volatile boolean ColorUtils;
        final int FlutterError;
        final boolean IsEnabledMessage;
        final Observer<? super R> Messages_gKt;
        final Function<? super T, ? extends ObservableSource<? extends R>> ToggleMessage;
        volatile long WakelockPlusApi;
        Disposable WakelockPlusApiCodec;
        volatile boolean WakelockPlusApiCompanion;
        final AtomicReference<SwitchMapInnerObserver<T, R>> IsEnabledMessageCompanion = new AtomicReference<>();
        final AtomicThrowable ToggleMessageCompanion = new AtomicThrowable();

        static {
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver = new SwitchMapInnerObserver<>(null, -1L, 1);
            ColorUtilsCompanion = switchMapInnerObserver;
            DisposableHelper.IsEnabledMessage(switchMapInnerObserver);
        }

        SwitchMapObserver(Observer<? super R> observer, Function<? super T, ? extends ObservableSource<? extends R>> function, int i, boolean z) {
            this.Messages_gKt = observer;
            this.ToggleMessage = function;
            this.FlutterError = i;
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCodec, disposable)) {
                this.WakelockPlusApiCodec = disposable;
                this.Messages_gKt.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            SwitchMapInnerObserver<T, R> switchMapInnerObserver;
            long j = this.WakelockPlusApi + 1;
            this.WakelockPlusApi = j;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver2 = this.IsEnabledMessageCompanion.get();
            if (switchMapInnerObserver2 != null) {
                DisposableHelper.IsEnabledMessage(switchMapInnerObserver2);
            }
            try {
                ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.ToggleMessage.apply(t), "The ObservableSource returned is null");
                SwitchMapInnerObserver switchMapInnerObserver3 = new SwitchMapInnerObserver(this, j, this.FlutterError);
                do {
                    switchMapInnerObserver = this.IsEnabledMessageCompanion.get();
                    if (switchMapInnerObserver == ColorUtilsCompanion) {
                        return;
                    }
                } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, switchMapInnerObserver, switchMapInnerObserver3));
                observableSource.subscribe(switchMapInnerObserver3);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.WakelockPlusApiCodec.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.WakelockPlusApiCompanion) {
                return;
            }
            this.WakelockPlusApiCompanion = true;
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            this.WakelockPlusApiCodec.dispose();
            IsEnabledMessageCompanion();
        }

        private void IsEnabledMessageCompanion() {
            SwitchMapInnerObserver<T, R> andSet;
            SwitchMapInnerObserver<T, R> switchMapInnerObserver = this.IsEnabledMessageCompanion.get();
            SwitchMapInnerObserver<Object, Object> switchMapInnerObserver2 = ColorUtilsCompanion;
            if (switchMapInnerObserver == switchMapInnerObserver2 || (andSet = this.IsEnabledMessageCompanion.getAndSet((SwitchMapInnerObserver<T, R>) switchMapInnerObserver2)) == switchMapInnerObserver2 || andSet == null) {
                return;
            }
            DisposableHelper.IsEnabledMessage(andSet);
        }

        /* JADX WARN: Code restructure failed: missing block: B:103:0x000f, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void ColorUtilsCompanion() {
            /*
                Method dump skipped, instruction units count: 240
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableSwitchMap.SwitchMapObserver.ColorUtilsCompanion():void");
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (!this.WakelockPlusApiCompanion && ExceptionHelper.IsEnabledMessageCompanion(this.ToggleMessageCompanion, th)) {
                if (!this.IsEnabledMessage) {
                    IsEnabledMessageCompanion();
                }
                this.WakelockPlusApiCompanion = true;
                ColorUtilsCompanion();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }
    }

    static final class SwitchMapInnerObserver<T, R> extends AtomicReference<Disposable> implements Observer<R> {
        volatile boolean ColorUtils;
        final SwitchMapObserver<T, R> ColorUtilsCompanion;
        final int FlutterError;
        volatile SimpleQueue<R> IsEnabledMessage;
        final long IsEnabledMessageCompanion;

        SwitchMapInnerObserver(SwitchMapObserver<T, R> switchMapObserver, long j, int i) {
            this.ColorUtilsCompanion = switchMapObserver;
            this.IsEnabledMessageCompanion = j;
            this.FlutterError = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                if (disposable instanceof QueueDisposable) {
                    QueueDisposable queueDisposable = (QueueDisposable) disposable;
                    int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(7);
                    if (iColorUtilsCompanion == 1) {
                        this.IsEnabledMessage = queueDisposable;
                        this.ColorUtils = true;
                        this.ColorUtilsCompanion.ColorUtilsCompanion();
                        return;
                    } else if (iColorUtilsCompanion == 2) {
                        this.IsEnabledMessage = queueDisposable;
                        return;
                    }
                }
                this.IsEnabledMessage = new SpscLinkedArrayQueue(this.FlutterError);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(R r) {
            if (this.IsEnabledMessageCompanion == this.ColorUtilsCompanion.WakelockPlusApi) {
                if (r != null) {
                    this.IsEnabledMessage.offer(r);
                }
                this.ColorUtilsCompanion.ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion == this.ColorUtilsCompanion.WakelockPlusApi) {
                this.ColorUtils = true;
                this.ColorUtilsCompanion.ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            SwitchMapObserver<T, R> switchMapObserver = this.ColorUtilsCompanion;
            if (this.IsEnabledMessageCompanion == switchMapObserver.WakelockPlusApi && ExceptionHelper.IsEnabledMessageCompanion(switchMapObserver.ToggleMessageCompanion, th)) {
                if (!switchMapObserver.IsEnabledMessage) {
                    switchMapObserver.WakelockPlusApiCodec.dispose();
                }
                this.ColorUtils = true;
                switchMapObserver.ColorUtilsCompanion();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
