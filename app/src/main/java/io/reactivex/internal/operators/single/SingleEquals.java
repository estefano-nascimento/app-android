package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleEquals<T> extends Single<Boolean> {
    final SingleSource<? extends T> IsEnabledMessage;
    final SingleSource<? extends T> IsEnabledMessageCompanion;

    public SingleEquals(SingleSource<? extends T> singleSource, SingleSource<? extends T> singleSource2) {
        this.IsEnabledMessageCompanion = singleSource;
        this.IsEnabledMessage = singleSource2;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Object[] objArr = {null, null};
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        singleObserver.onSubscribe(compositeDisposable);
        this.IsEnabledMessageCompanion.subscribe(new InnerObserver(0, compositeDisposable, objArr, singleObserver, atomicInteger));
        this.IsEnabledMessage.subscribe(new InnerObserver(1, compositeDisposable, objArr, singleObserver, atomicInteger));
    }

    static class InnerObserver<T> implements SingleObserver<T> {
        final AtomicInteger ColorUtils;
        final CompositeDisposable ColorUtilsCompanion;
        final int FlutterError;
        final Object[] IsEnabledMessage;
        final SingleObserver<? super Boolean> IsEnabledMessageCompanion;

        InnerObserver(int i, CompositeDisposable compositeDisposable, Object[] objArr, SingleObserver<? super Boolean> singleObserver, AtomicInteger atomicInteger) {
            this.FlutterError = i;
            this.ColorUtilsCompanion = compositeDisposable;
            this.IsEnabledMessage = objArr;
            this.IsEnabledMessageCompanion = singleObserver;
            this.ColorUtils = atomicInteger;
        }

        @Override // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable) {
            this.ColorUtilsCompanion.ColorUtilsCompanion(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public void onSuccess(T t) {
            this.IsEnabledMessage[this.FlutterError] = t;
            if (this.ColorUtils.incrementAndGet() == 2) {
                SingleObserver<? super Boolean> singleObserver = this.IsEnabledMessageCompanion;
                Object[] objArr = this.IsEnabledMessage;
                singleObserver.onSuccess(Boolean.valueOf(ObjectHelper.ColorUtils(objArr[0], objArr[1])));
            }
        }

        @Override // io.reactivex.SingleObserver
        public void onError(Throwable th) {
            int i;
            do {
                i = this.ColorUtils.get();
                if (i >= 2) {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                    return;
                }
            } while (!this.ColorUtils.compareAndSet(i, 2));
            this.ColorUtilsCompanion.dispose();
            this.IsEnabledMessageCompanion.onError(th);
        }
    }
}
