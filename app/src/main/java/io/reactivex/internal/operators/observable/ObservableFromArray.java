package io.reactivex.internal.operators.observable;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.observers.BasicQueueDisposable;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableFromArray<T> extends Observable<T> {
    final T[] IsEnabledMessage;

    public ObservableFromArray(T[] tArr) {
        this.IsEnabledMessage = tArr;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        FromArrayDisposable fromArrayDisposable = new FromArrayDisposable(observer, this.IsEnabledMessage);
        observer.onSubscribe(fromArrayDisposable);
        if (fromArrayDisposable.IsEnabledMessage) {
            return;
        }
        T[] tArr = fromArrayDisposable.IsEnabledMessageCompanion;
        int length = tArr.length;
        for (int i = 0; i < length && !fromArrayDisposable.isDisposed(); i++) {
            T t = tArr[i];
            if (t == null) {
                Observer<? super T> observer2 = fromArrayDisposable.ColorUtils;
                StringBuilder sb = new StringBuilder("The element at index ");
                sb.append(i);
                sb.append(" is null");
                observer2.onError(new NullPointerException(sb.toString()));
                return;
            }
            fromArrayDisposable.ColorUtils.onNext(t);
        }
        if (fromArrayDisposable.isDisposed()) {
            return;
        }
        fromArrayDisposable.ColorUtils.onComplete();
    }

    static final class FromArrayDisposable<T> extends BasicQueueDisposable<T> {
        final Observer<? super T> ColorUtils;
        int ColorUtilsCompanion;
        volatile boolean FlutterError;
        boolean IsEnabledMessage;
        final T[] IsEnabledMessageCompanion;

        FromArrayDisposable(Observer<? super T> observer, T[] tArr) {
            this.ColorUtils = observer;
            this.IsEnabledMessageCompanion = tArr;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final T poll() {
            int i = this.ColorUtilsCompanion;
            T[] tArr = this.IsEnabledMessageCompanion;
            if (i == tArr.length) {
                return null;
            }
            this.ColorUtilsCompanion = i + 1;
            return (T) ObjectHelper.ColorUtils((Object) tArr[i], "The array element is null");
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final boolean isEmpty() {
            return this.ColorUtilsCompanion == this.IsEnabledMessageCompanion.length;
        }

        @Override // io.reactivex.internal.fuseable.SimpleQueue
        public final void clear() {
            this.ColorUtilsCompanion = this.IsEnabledMessageCompanion.length;
        }

        @Override // io.reactivex.internal.fuseable.QueueFuseable
        public final int ColorUtilsCompanion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.IsEnabledMessage = true;
            return 1;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.FlutterError = true;
        }
    }
}
