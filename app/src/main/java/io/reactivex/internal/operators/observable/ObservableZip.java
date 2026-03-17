package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ObservableZip<T, R> extends Observable<R> {
    final ObservableSource<? extends T>[] ColorUtils;
    final Iterable<? extends ObservableSource<? extends T>> ColorUtilsCompanion;
    final boolean FlutterError;
    final Function<? super Object[], ? extends R> IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    public ObservableZip(ObservableSource<? extends T>[] observableSourceArr, Iterable<? extends ObservableSource<? extends T>> iterable, Function<? super Object[], ? extends R> function, int i, boolean z) {
        this.ColorUtils = observableSourceArr;
        this.ColorUtilsCompanion = iterable;
        this.IsEnabledMessage = function;
        this.IsEnabledMessageCompanion = i;
        this.FlutterError = z;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super R> observer) {
        int length;
        ObservableSource<? extends T>[] observableSourceArr = this.ColorUtils;
        if (observableSourceArr == null) {
            observableSourceArr = new Observable[8];
            length = 0;
            for (ObservableSource<? extends T> observableSource : this.ColorUtilsCompanion) {
                if (length == observableSourceArr.length) {
                    ObservableSource<? extends T>[] observableSourceArr2 = new ObservableSource[(length >> 2) + length];
                    System.arraycopy(observableSourceArr, 0, observableSourceArr2, 0, length);
                    observableSourceArr = observableSourceArr2;
                }
                observableSourceArr[length] = observableSource;
                length++;
            }
        } else {
            length = observableSourceArr.length;
        }
        if (length == 0) {
            EmptyDisposable.FlutterError(observer);
            return;
        }
        ZipCoordinator zipCoordinator = new ZipCoordinator(observer, this.IsEnabledMessage, length, this.FlutterError);
        int i = this.IsEnabledMessageCompanion;
        ZipObserver<T, R>[] zipObserverArr = zipCoordinator.ColorUtilsCompanion;
        int length2 = zipObserverArr.length;
        for (int i2 = 0; i2 < length2; i2++) {
            zipObserverArr[i2] = new ZipObserver<>(zipCoordinator, i);
        }
        zipCoordinator.lazySet(0);
        zipCoordinator.IsEnabledMessage.onSubscribe(zipCoordinator);
        for (int i3 = 0; i3 < length2 && !zipCoordinator.ColorUtils; i3++) {
            observableSourceArr[i3].subscribe(zipObserverArr[i3]);
        }
    }

    static final class ZipCoordinator<T, R> extends AtomicInteger implements Disposable {
        volatile boolean ColorUtils;
        final ZipObserver<T, R>[] ColorUtilsCompanion;
        final boolean FlutterError;
        final Observer<? super R> IsEnabledMessage;
        final T[] IsEnabledMessageCompanion;
        final Function<? super Object[], ? extends R> ToggleMessageCompanion;

        ZipCoordinator(Observer<? super R> observer, Function<? super Object[], ? extends R> function, int i, boolean z) {
            this.IsEnabledMessage = observer;
            this.ToggleMessageCompanion = function;
            this.ColorUtilsCompanion = new ZipObserver[i];
            this.IsEnabledMessageCompanion = (T[]) new Object[i];
            this.FlutterError = z;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtils) {
                return;
            }
            this.ColorUtils = true;
            for (ZipObserver<T, R> zipObserver : this.ColorUtilsCompanion) {
                DisposableHelper.IsEnabledMessage(zipObserver.ColorUtilsCompanion);
            }
            if (getAndIncrement() == 0) {
                for (ZipObserver<T, R> zipObserver2 : this.ColorUtilsCompanion) {
                    zipObserver2.IsEnabledMessage.clear();
                }
            }
        }

        private void IsEnabledMessageCompanion() {
            for (ZipObserver<T, R> zipObserver : this.ColorUtilsCompanion) {
                zipObserver.IsEnabledMessage.clear();
            }
            for (ZipObserver<T, R> zipObserver2 : this.ColorUtilsCompanion) {
                DisposableHelper.IsEnabledMessage(zipObserver2.ColorUtilsCompanion);
            }
        }

        public final void ColorUtils() {
            Throwable th;
            if (getAndIncrement() != 0) {
                return;
            }
            ZipObserver<T, R>[] zipObserverArr = this.ColorUtilsCompanion;
            Observer<? super R> observer = this.IsEnabledMessage;
            T[] tArr = this.IsEnabledMessageCompanion;
            boolean z = this.FlutterError;
            int iAddAndGet = 1;
            while (true) {
                int i = 0;
                int i2 = 0;
                for (ZipObserver<T, R> zipObserver : zipObserverArr) {
                    if (tArr[i2] == null) {
                        boolean z2 = zipObserver.FlutterError;
                        T tPoll = zipObserver.IsEnabledMessage.poll();
                        boolean z3 = tPoll == null;
                        if (this.ColorUtils) {
                            IsEnabledMessageCompanion();
                            return;
                        }
                        if (z2) {
                            if (!z) {
                                Throwable th2 = zipObserver.IsEnabledMessageCompanion;
                                if (th2 != null) {
                                    this.ColorUtils = true;
                                    IsEnabledMessageCompanion();
                                    observer.onError(th2);
                                    return;
                                } else if (z3) {
                                    this.ColorUtils = true;
                                    IsEnabledMessageCompanion();
                                    observer.onComplete();
                                    return;
                                }
                            } else if (z3) {
                                Throwable th3 = zipObserver.IsEnabledMessageCompanion;
                                this.ColorUtils = true;
                                IsEnabledMessageCompanion();
                                if (th3 != null) {
                                    observer.onError(th3);
                                    return;
                                } else {
                                    observer.onComplete();
                                    return;
                                }
                            }
                        }
                        if (z3) {
                            i++;
                        } else {
                            tArr[i2] = tPoll;
                        }
                    } else if (zipObserver.FlutterError && !z && (th = zipObserver.IsEnabledMessageCompanion) != null) {
                        this.ColorUtils = true;
                        IsEnabledMessageCompanion();
                        observer.onError(th);
                        return;
                    }
                    i2++;
                }
                if (i == 0) {
                    try {
                        observer.onNext((Object) ObjectHelper.ColorUtils(this.ToggleMessageCompanion.apply(tArr.clone()), "The zipper returned a null value"));
                        Arrays.fill(tArr, (Object) null);
                    } catch (Throwable th4) {
                        Exceptions.ColorUtils(th4);
                        IsEnabledMessageCompanion();
                        observer.onError(th4);
                        return;
                    }
                } else {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils;
        }
    }

    static final class ZipObserver<T, R> implements Observer<T> {
        final ZipCoordinator<T, R> ColorUtils;
        final AtomicReference<Disposable> ColorUtilsCompanion = new AtomicReference<>();
        volatile boolean FlutterError;
        final SpscLinkedArrayQueue<T> IsEnabledMessage;
        Throwable IsEnabledMessageCompanion;

        ZipObserver(ZipCoordinator<T, R> zipCoordinator, int i) {
            this.ColorUtils = zipCoordinator;
            this.IsEnabledMessage = new SpscLinkedArrayQueue<>(i);
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessage.offer(t);
            this.ColorUtils.ColorUtils();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion = th;
            this.FlutterError = true;
            this.ColorUtils.ColorUtils();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = true;
            this.ColorUtils.ColorUtils();
        }
    }
}
