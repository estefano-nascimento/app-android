package io.reactivex.internal.operators.single;

import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleContains<T> extends Single<Boolean> {
    final BiPredicate<Object, Object> ColorUtils;
    final SingleSource<T> ColorUtilsCompanion;
    final Object IsEnabledMessageCompanion;

    public SingleContains(SingleSource<T> singleSource, Object obj, BiPredicate<Object, Object> biPredicate) {
        this.ColorUtilsCompanion = singleSource;
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtils = biPredicate;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        this.ColorUtilsCompanion.subscribe(new ContainsSingleObserver(singleObserver));
    }

    final class ContainsSingleObserver implements SingleObserver<T> {
        private final SingleObserver<? super Boolean> FlutterError;

        ContainsSingleObserver(SingleObserver<? super Boolean> singleObserver) {
            this.FlutterError = singleObserver;
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            this.FlutterError.onSubscribe(disposable);
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                this.FlutterError.onSuccess(Boolean.valueOf(SingleContains.this.ColorUtils.IsEnabledMessage(t, SingleContains.this.IsEnabledMessageCompanion)));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }
    }
}
