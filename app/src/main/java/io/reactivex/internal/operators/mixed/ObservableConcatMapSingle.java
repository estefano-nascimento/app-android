package io.reactivex.internal.operators.mixed;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableConcatMapSingle<T, R> extends Observable<R> {
    final Function<? super T, ? extends SingleSource<? extends R>> ColorUtils;
    final Observable<T> ColorUtilsCompanion;
    final int FlutterError;
    final ErrorMode IsEnabledMessageCompanion;

    public ObservableConcatMapSingle(Observable<T> observable, Function<? super T, ? extends SingleSource<? extends R>> function, ErrorMode errorMode, int i) {
        this.ColorUtilsCompanion = observable;
        this.ColorUtils = function;
        this.IsEnabledMessageCompanion = errorMode;
        this.FlutterError = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        if (ScalarXMapZHelper.IsEnabledMessageCompanion(this.ColorUtilsCompanion, this.ColorUtils, observer)) {
            return;
        }
        this.ColorUtilsCompanion.subscribe(new ConcatMapSingleMainObserver(observer, this.ColorUtils, this.FlutterError, this.IsEnabledMessageCompanion));
    }

    static final class ConcatMapSingleMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        final ErrorMode ColorUtils;
        volatile boolean ColorUtilsCompanion;
        volatile boolean FlutterError;
        final Observer<? super R> IsEnabledMessageCompanion;
        final Function<? super T, ? extends SingleSource<? extends R>> Messages_gKt;
        R ToggleMessage;
        final SimplePlainQueue<T> WakelockPlusApi;
        Disposable WakelockPlusApiCodec;
        volatile int WakelockPlusApiCompanion;
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final ConcatMapSingleObserver<R> ToggleMessageCompanion = new ConcatMapSingleObserver<>(this);

        ConcatMapSingleMainObserver(Observer<? super R> observer, Function<? super T, ? extends SingleSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.IsEnabledMessageCompanion = observer;
            this.Messages_gKt = function;
            this.ColorUtils = errorMode;
            this.WakelockPlusApi = new SpscLinkedArrayQueue(i);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCodec, disposable)) {
                this.WakelockPlusApiCodec = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.WakelockPlusApi.offer(t);
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
            this.WakelockPlusApiCodec.dispose();
            DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
            if (getAndIncrement() == 0) {
                this.WakelockPlusApi.clear();
                this.ToggleMessage = null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
        
            r2.clear();
            r10.ToggleMessage = null;
            r0.onError(io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3));
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void ColorUtilsCompanion() {
            /*
                r10 = this;
                int r0 = r10.getAndIncrement()
                if (r0 == 0) goto L7
                return
            L7:
                io.reactivex.Observer<? super R> r0 = r10.IsEnabledMessageCompanion
                io.reactivex.internal.util.ErrorMode r1 = r10.ColorUtils
                io.reactivex.internal.fuseable.SimplePlainQueue<T> r2 = r10.WakelockPlusApi
                io.reactivex.internal.util.AtomicThrowable r3 = r10.IsEnabledMessage
                r4 = 1
                r5 = r4
            L11:
                boolean r6 = r10.ColorUtilsCompanion
                r7 = 0
                if (r6 == 0) goto L1d
                r2.clear()
                r10.ToggleMessage = r7
                goto L97
            L1d:
                int r6 = r10.WakelockPlusApiCompanion
                java.lang.Object r8 = r3.get()
                if (r8 == 0) goto L3c
                io.reactivex.internal.util.ErrorMode r8 = io.reactivex.internal.util.ErrorMode.IMMEDIATE
                if (r1 == r8) goto L2f
                io.reactivex.internal.util.ErrorMode r8 = io.reactivex.internal.util.ErrorMode.BOUNDARY
                if (r1 != r8) goto L3c
                if (r6 != 0) goto L3c
            L2f:
                r2.clear()
                r10.ToggleMessage = r7
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                r0.onError(r1)
                return
            L3c:
                r8 = 0
                if (r6 != 0) goto L89
                boolean r6 = r10.FlutterError
                java.lang.Object r7 = r2.poll()
                if (r7 != 0) goto L48
                r8 = r4
            L48:
                if (r6 == 0) goto L5a
                if (r8 == 0) goto L5a
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                if (r1 != 0) goto L56
                r0.onComplete()
                return
            L56:
                r0.onError(r1)
                return
            L5a:
                if (r8 != 0) goto L97
                io.reactivex.functions.Function<? super T, ? extends io.reactivex.SingleSource<? extends R>> r6 = r10.Messages_gKt     // Catch: java.lang.Throwable -> L72
                java.lang.Object r6 = r6.apply(r7)     // Catch: java.lang.Throwable -> L72
                java.lang.String r7 = "The mapper returned a null SingleSource"
                java.lang.Object r6 = io.reactivex.internal.functions.ObjectHelper.ColorUtils(r6, r7)     // Catch: java.lang.Throwable -> L72
                io.reactivex.SingleSource r6 = (io.reactivex.SingleSource) r6     // Catch: java.lang.Throwable -> L72
                r10.WakelockPlusApiCompanion = r4
                io.reactivex.internal.operators.mixed.ObservableConcatMapSingle$ConcatMapSingleMainObserver$ConcatMapSingleObserver<R> r7 = r10.ToggleMessageCompanion
                r6.subscribe(r7)
                goto L97
            L72:
                r1 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r1)
                io.reactivex.disposables.Disposable r4 = r10.WakelockPlusApiCodec
                r4.dispose()
                r2.clear()
                io.reactivex.internal.util.ExceptionHelper.IsEnabledMessageCompanion(r3, r1)
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                r0.onError(r1)
                return
            L89:
                r9 = 2
                if (r6 != r9) goto L97
                R r6 = r10.ToggleMessage
                r10.ToggleMessage = r7
                r0.onNext(r6)
                r10.WakelockPlusApiCompanion = r8
                goto L11
            L97:
                int r5 = -r5
                int r5 = r10.addAndGet(r5)
                if (r5 != 0) goto L11
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.ObservableConcatMapSingle.ConcatMapSingleMainObserver.ColorUtilsCompanion():void");
        }

        static final class ConcatMapSingleObserver<R> extends AtomicReference<Disposable> implements SingleObserver<R> {
            final ConcatMapSingleMainObserver<?, R> IsEnabledMessageCompanion;

            ConcatMapSingleObserver(ConcatMapSingleMainObserver<?, R> concatMapSingleMainObserver) {
                this.IsEnabledMessageCompanion = concatMapSingleMainObserver;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(R r) {
                ConcatMapSingleMainObserver<?, R> concatMapSingleMainObserver = this.IsEnabledMessageCompanion;
                concatMapSingleMainObserver.ToggleMessage = r;
                concatMapSingleMainObserver.WakelockPlusApiCompanion = 2;
                concatMapSingleMainObserver.ColorUtilsCompanion();
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                ConcatMapSingleMainObserver<?, R> concatMapSingleMainObserver = this.IsEnabledMessageCompanion;
                if (ExceptionHelper.IsEnabledMessageCompanion(concatMapSingleMainObserver.IsEnabledMessage, th)) {
                    if (concatMapSingleMainObserver.ColorUtils != ErrorMode.END) {
                        concatMapSingleMainObserver.WakelockPlusApiCodec.dispose();
                    }
                    concatMapSingleMainObserver.WakelockPlusApiCompanion = 0;
                    concatMapSingleMainObserver.ColorUtilsCompanion();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                if (this.ColorUtils == ErrorMode.IMMEDIATE) {
                    DisposableHelper.IsEnabledMessage(this.ToggleMessageCompanion);
                }
                this.FlutterError = true;
                ColorUtilsCompanion();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }
    }
}
