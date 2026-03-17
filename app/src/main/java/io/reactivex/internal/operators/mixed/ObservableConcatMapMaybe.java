package io.reactivex.internal.operators.mixed;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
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
public final class ObservableConcatMapMaybe<T, R> extends Observable<R> {
    final Observable<T> ColorUtilsCompanion;
    final ErrorMode FlutterError;
    final int IsEnabledMessage;
    final Function<? super T, ? extends MaybeSource<? extends R>> IsEnabledMessageCompanion;

    public ObservableConcatMapMaybe(Observable<T> observable, Function<? super T, ? extends MaybeSource<? extends R>> function, ErrorMode errorMode, int i) {
        this.ColorUtilsCompanion = observable;
        this.IsEnabledMessageCompanion = function;
        this.FlutterError = errorMode;
        this.IsEnabledMessage = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        if (ScalarXMapZHelper.IsEnabledMessage(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, observer)) {
            return;
        }
        this.ColorUtilsCompanion.subscribe(new ConcatMapMaybeMainObserver(observer, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError));
    }

    static final class ConcatMapMaybeMainObserver<T, R> extends AtomicInteger implements Observer<T>, Disposable {
        final ErrorMode ColorUtils;
        final Observer<? super R> ColorUtilsCompanion;
        volatile boolean FlutterError;
        volatile boolean IsEnabledMessageCompanion;
        final SimplePlainQueue<T> ToggleMessage;
        volatile int ToggleMessageCompanion;
        R WakelockPlusApi;
        final Function<? super T, ? extends MaybeSource<? extends R>> WakelockPlusApiCompanion;
        Disposable WakelockPlusApiCompanionExternalSyntheticLambda0;
        final AtomicThrowable IsEnabledMessage = new AtomicThrowable();
        final ConcatMapMaybeObserver<R> Messages_gKt = new ConcatMapMaybeObserver<>(this);

        ConcatMapMaybeMainObserver(Observer<? super R> observer, Function<? super T, ? extends MaybeSource<? extends R>> function, int i, ErrorMode errorMode) {
            this.ColorUtilsCompanion = observer;
            this.WakelockPlusApiCompanion = function;
            this.ColorUtils = errorMode;
            this.ToggleMessage = new SpscLinkedArrayQueue(i);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda0, disposable)) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.ToggleMessage.offer(t);
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            ColorUtilsCompanion();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0.dispose();
            DisposableHelper.IsEnabledMessage(this.Messages_gKt);
            if (getAndIncrement() == 0) {
                this.ToggleMessage.clear();
                this.WakelockPlusApi = null;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
        
            r2.clear();
            r10.WakelockPlusApi = null;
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
                io.reactivex.Observer<? super R> r0 = r10.ColorUtilsCompanion
                io.reactivex.internal.util.ErrorMode r1 = r10.ColorUtils
                io.reactivex.internal.fuseable.SimplePlainQueue<T> r2 = r10.ToggleMessage
                io.reactivex.internal.util.AtomicThrowable r3 = r10.IsEnabledMessage
                r4 = 1
                r5 = r4
            L11:
                boolean r6 = r10.IsEnabledMessageCompanion
                r7 = 0
                if (r6 == 0) goto L1d
                r2.clear()
                r10.WakelockPlusApi = r7
                goto L97
            L1d:
                int r6 = r10.ToggleMessageCompanion
                java.lang.Object r8 = r3.get()
                if (r8 == 0) goto L3c
                io.reactivex.internal.util.ErrorMode r8 = io.reactivex.internal.util.ErrorMode.IMMEDIATE
                if (r1 == r8) goto L2f
                io.reactivex.internal.util.ErrorMode r8 = io.reactivex.internal.util.ErrorMode.BOUNDARY
                if (r1 != r8) goto L3c
                if (r6 != 0) goto L3c
            L2f:
                r2.clear()
                r10.WakelockPlusApi = r7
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
                io.reactivex.functions.Function<? super T, ? extends io.reactivex.MaybeSource<? extends R>> r6 = r10.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L72
                java.lang.Object r6 = r6.apply(r7)     // Catch: java.lang.Throwable -> L72
                java.lang.String r7 = "The mapper returned a null MaybeSource"
                java.lang.Object r6 = io.reactivex.internal.functions.ObjectHelper.ColorUtils(r6, r7)     // Catch: java.lang.Throwable -> L72
                io.reactivex.MaybeSource r6 = (io.reactivex.MaybeSource) r6     // Catch: java.lang.Throwable -> L72
                r10.ToggleMessageCompanion = r4
                io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe$ConcatMapMaybeMainObserver$ConcatMapMaybeObserver<R> r7 = r10.Messages_gKt
                r6.subscribe(r7)
                goto L97
            L72:
                r1 = move-exception
                io.reactivex.exceptions.Exceptions.ColorUtils(r1)
                io.reactivex.disposables.Disposable r4 = r10.WakelockPlusApiCompanionExternalSyntheticLambda0
                r4.dispose()
                r2.clear()
                io.reactivex.internal.util.ExceptionHelper.IsEnabledMessageCompanion(r3, r1)
                java.lang.Throwable r1 = io.reactivex.internal.util.ExceptionHelper.ColorUtils(r3)
                r0.onError(r1)
                return
            L89:
                r9 = 2
                if (r6 != r9) goto L97
                R r6 = r10.WakelockPlusApi
                r10.WakelockPlusApi = r7
                r0.onNext(r6)
                r10.ToggleMessageCompanion = r8
                goto L11
            L97:
                int r5 = -r5
                int r5 = r10.addAndGet(r5)
                if (r5 != 0) goto L11
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.ObservableConcatMapMaybe.ConcatMapMaybeMainObserver.ColorUtilsCompanion():void");
        }

        static final class ConcatMapMaybeObserver<R> extends AtomicReference<Disposable> implements MaybeObserver<R> {
            final ConcatMapMaybeMainObserver<?, R> IsEnabledMessage;

            ConcatMapMaybeObserver(ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver) {
                this.IsEnabledMessage = concatMapMaybeMainObserver;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.ColorUtilsCompanion(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(R r) {
                ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver = this.IsEnabledMessage;
                concatMapMaybeMainObserver.WakelockPlusApi = r;
                concatMapMaybeMainObserver.ToggleMessageCompanion = 2;
                concatMapMaybeMainObserver.ColorUtilsCompanion();
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver = this.IsEnabledMessage;
                if (ExceptionHelper.IsEnabledMessageCompanion(concatMapMaybeMainObserver.IsEnabledMessage, th)) {
                    if (concatMapMaybeMainObserver.ColorUtils != ErrorMode.END) {
                        concatMapMaybeMainObserver.WakelockPlusApiCompanionExternalSyntheticLambda0.dispose();
                    }
                    concatMapMaybeMainObserver.ToggleMessageCompanion = 0;
                    concatMapMaybeMainObserver.ColorUtilsCompanion();
                    return;
                }
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                ConcatMapMaybeMainObserver<?, R> concatMapMaybeMainObserver = this.IsEnabledMessage;
                concatMapMaybeMainObserver.ToggleMessageCompanion = 0;
                concatMapMaybeMainObserver.ColorUtilsCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (ExceptionHelper.IsEnabledMessageCompanion(this.IsEnabledMessage, th)) {
                if (this.ColorUtils == ErrorMode.IMMEDIATE) {
                    DisposableHelper.IsEnabledMessage(this.Messages_gKt);
                }
                this.FlutterError = true;
                ColorUtilsCompanion();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion;
        }
    }
}
