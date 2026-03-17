package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.UnicastSubject;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableWindow<T> extends AbstractObservableWithUpstream<T, Observable<T>> {
    final long ColorUtilsCompanion;
    final int IsEnabledMessage;
    final long IsEnabledMessageCompanion;

    public ObservableWindow(ObservableSource<T> observableSource, long j, long j2, int i) {
        super(observableSource);
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = j2;
        this.IsEnabledMessage = i;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Observable<T>> observer) {
        if (this.IsEnabledMessageCompanion == this.ColorUtilsCompanion) {
            this.FlutterError.subscribe(new WindowExactObserver(observer, this.IsEnabledMessageCompanion, this.IsEnabledMessage));
        } else {
            this.FlutterError.subscribe(new WindowSkipObserver(observer, this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, this.IsEnabledMessage));
        }
    }

    static final class WindowExactObserver<T> extends AtomicInteger implements Observer<T>, Disposable, Runnable {
        volatile boolean ColorUtils;
        final int ColorUtilsCompanion;
        final long FlutterError;
        long IsEnabledMessage;
        final Observer<? super Observable<T>> IsEnabledMessageCompanion;
        UnicastSubject<T> ToggleMessageCompanion;
        Disposable WakelockPlusApiCompanion;

        WindowExactObserver(Observer<? super Observable<T>> observer, long j, int i) {
            this.IsEnabledMessageCompanion = observer;
            this.FlutterError = j;
            this.ColorUtilsCompanion = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.WakelockPlusApiCompanion, disposable)) {
                this.WakelockPlusApiCompanion = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            UnicastSubject<T> unicastSubjectColorUtilsCompanion = this.ToggleMessageCompanion;
            if (unicastSubjectColorUtilsCompanion == null && !this.ColorUtils) {
                unicastSubjectColorUtilsCompanion = UnicastSubject.ColorUtilsCompanion(this.ColorUtilsCompanion, this);
                this.ToggleMessageCompanion = unicastSubjectColorUtilsCompanion;
                this.IsEnabledMessageCompanion.onNext(unicastSubjectColorUtilsCompanion);
            }
            if (unicastSubjectColorUtilsCompanion != null) {
                unicastSubjectColorUtilsCompanion.onNext(t);
                long j = this.IsEnabledMessage + 1;
                this.IsEnabledMessage = j;
                if (j >= this.FlutterError) {
                    this.IsEnabledMessage = 0L;
                    this.ToggleMessageCompanion = null;
                    unicastSubjectColorUtilsCompanion.onComplete();
                    if (this.ColorUtils) {
                        this.WakelockPlusApiCompanion.dispose();
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            UnicastSubject<T> unicastSubject = this.ToggleMessageCompanion;
            if (unicastSubject != null) {
                this.ToggleMessageCompanion = null;
                unicastSubject.onError(th);
            }
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            UnicastSubject<T> unicastSubject = this.ToggleMessageCompanion;
            if (unicastSubject != null) {
                this.ToggleMessageCompanion = null;
                unicastSubject.onComplete();
            }
            this.IsEnabledMessageCompanion.onComplete();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.ColorUtils) {
                this.WakelockPlusApiCompanion.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils = true;
        }
    }

    static final class WindowSkipObserver<T> extends AtomicBoolean implements Observer<T>, Disposable, Runnable {
        final int ColorUtils;
        final Observer<? super Observable<T>> ColorUtilsCompanion;
        final long FlutterError;
        long IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        Disposable Messages_gKt;
        final long ToggleMessageCompanion;
        long WakelockPlusApi;
        final AtomicInteger WakelockPlusApiCompanion = new AtomicInteger();
        final ArrayDeque<UnicastSubject<T>> ToggleMessage = new ArrayDeque<>();

        WindowSkipObserver(Observer<? super Observable<T>> observer, long j, long j2, int i) {
            this.ColorUtilsCompanion = observer;
            this.FlutterError = j;
            this.ToggleMessageCompanion = j2;
            this.ColorUtils = i;
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.Messages_gKt, disposable)) {
                this.Messages_gKt = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.ToggleMessage;
            long j = this.WakelockPlusApi;
            long j2 = this.ToggleMessageCompanion;
            if (j % j2 == 0 && !this.IsEnabledMessageCompanion) {
                this.WakelockPlusApiCompanion.getAndIncrement();
                UnicastSubject<T> unicastSubjectColorUtilsCompanion = UnicastSubject.ColorUtilsCompanion(this.ColorUtils, this);
                arrayDeque.offer(unicastSubjectColorUtilsCompanion);
                this.ColorUtilsCompanion.onNext(unicastSubjectColorUtilsCompanion);
            }
            long j3 = this.IsEnabledMessage + 1;
            Iterator<UnicastSubject<T>> it = arrayDeque.iterator();
            while (it.hasNext()) {
                it.next().onNext(t);
            }
            if (j3 >= this.FlutterError) {
                arrayDeque.poll().onComplete();
                if (arrayDeque.isEmpty() && this.IsEnabledMessageCompanion) {
                    this.Messages_gKt.dispose();
                    return;
                }
                j3 -= j2;
            }
            this.IsEnabledMessage = j3;
            this.WakelockPlusApi = j + 1;
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.ToggleMessage;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onError(th);
            }
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            ArrayDeque<UnicastSubject<T>> arrayDeque = this.ToggleMessage;
            while (!arrayDeque.isEmpty()) {
                arrayDeque.poll().onComplete();
            }
            this.ColorUtilsCompanion.onComplete();
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.WakelockPlusApiCompanion.decrementAndGet() == 0 && this.IsEnabledMessageCompanion) {
                this.Messages_gKt.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion = true;
        }
    }
}
