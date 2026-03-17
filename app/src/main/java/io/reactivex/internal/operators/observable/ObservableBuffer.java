package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableBuffer<T, U extends Collection<? super T>> extends AbstractObservableWithUpstream<T, U> {
    final Callable<U> ColorUtilsCompanion;
    final int IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public ObservableBuffer(ObservableSource<T> observableSource, int i, int i2, Callable<U> callable) {
        super(observableSource);
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = i2;
        this.ColorUtilsCompanion = callable;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super U> observer) {
        int i = this.IsEnabledMessageCompanion;
        int i2 = this.IsEnabledMessage;
        if (i == i2) {
            BufferExactObserver bufferExactObserver = new BufferExactObserver(observer, i2, this.ColorUtilsCompanion);
            if (bufferExactObserver.IsEnabledMessage()) {
                this.FlutterError.subscribe(bufferExactObserver);
                return;
            }
            return;
        }
        this.FlutterError.subscribe(new BufferSkipObserver(observer, this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion));
    }

    static final class BufferExactObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable {
        final int ColorUtils;
        final Observer<? super U> ColorUtilsCompanion;
        int FlutterError;
        final Callable<U> IsEnabledMessage;
        U IsEnabledMessageCompanion;
        Disposable WakelockPlusApiCompanion;

        BufferExactObserver(Observer<? super U> observer, int i, Callable<U> callable) {
            this.ColorUtilsCompanion = observer;
            this.ColorUtils = i;
            this.IsEnabledMessage = callable;
        }

        final boolean IsEnabledMessage() {
            try {
                this.IsEnabledMessageCompanion = (U) ObjectHelper.ColorUtils(this.IsEnabledMessage.call(), "Empty buffer supplied");
                return true;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.IsEnabledMessageCompanion = null;
                Disposable disposable = this.WakelockPlusApiCompanion;
                if (disposable == null) {
                    EmptyDisposable.ColorUtilsCompanion(th, this.ColorUtilsCompanion);
                    return false;
                }
                disposable.dispose();
                this.ColorUtilsCompanion.onError(th);
                return false;
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanion, disposable)) {
                this.WakelockPlusApiCompanion = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.WakelockPlusApiCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCompanion.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            U u = this.IsEnabledMessageCompanion;
            if (u != null) {
                u.add(t);
                int i = this.FlutterError + 1;
                this.FlutterError = i;
                if (i >= this.ColorUtils) {
                    this.ColorUtilsCompanion.onNext(u);
                    this.FlutterError = 0;
                    IsEnabledMessage();
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion = null;
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            U u = this.IsEnabledMessageCompanion;
            if (u != null) {
                this.IsEnabledMessageCompanion = null;
                if (!u.isEmpty()) {
                    this.ColorUtilsCompanion.onNext(u);
                }
                this.ColorUtilsCompanion.onComplete();
            }
        }
    }

    static final class BufferSkipObserver<T, U extends Collection<? super T>> extends AtomicBoolean implements Observer<T>, Disposable {
        final Observer<? super U> ColorUtils;
        final ArrayDeque<U> ColorUtilsCompanion = new ArrayDeque<>();
        long FlutterError;
        final int IsEnabledMessage;
        final Callable<U> IsEnabledMessageCompanion;
        final int Messages_gKt;
        Disposable WakelockPlusApiCompanion;

        BufferSkipObserver(Observer<? super U> observer, int i, int i2, Callable<U> callable) {
            this.ColorUtils = observer;
            this.IsEnabledMessage = i;
            this.Messages_gKt = i2;
            this.IsEnabledMessageCompanion = callable;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanion, disposable)) {
                this.WakelockPlusApiCompanion = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.WakelockPlusApiCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.WakelockPlusApiCompanion.isDisposed();
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            long j = this.FlutterError;
            this.FlutterError = 1 + j;
            if (j % ((long) this.Messages_gKt) == 0) {
                try {
                    this.ColorUtilsCompanion.offer((U) ((Collection) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The bufferSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.")));
                } catch (Throwable th) {
                    this.ColorUtilsCompanion.clear();
                    this.WakelockPlusApiCompanion.dispose();
                    this.ColorUtils.onError(th);
                    return;
                }
            }
            Iterator<U> it = this.ColorUtilsCompanion.iterator();
            while (it.hasNext()) {
                U next = it.next();
                next.add(t);
                if (this.IsEnabledMessage <= next.size()) {
                    it.remove();
                    this.ColorUtils.onNext(next);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.clear();
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            while (!this.ColorUtilsCompanion.isEmpty()) {
                this.ColorUtils.onNext(this.ColorUtilsCompanion.poll());
            }
            this.ColorUtils.onComplete();
        }
    }
}
