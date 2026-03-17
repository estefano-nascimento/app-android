package io.reactivex.internal.operators.single;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.Notification;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class SingleDematerialize<T, R> extends Maybe<R> {
    final Function<? super T, Notification<R>> ColorUtils;
    final Single<T> IsEnabledMessage;

    public SingleDematerialize(Single<T> single, Function<? super T, Notification<R>> function) {
        this.IsEnabledMessage = single;
        this.ColorUtils = function;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super R> maybeObserver) {
        this.IsEnabledMessage.subscribe(new DematerializeObserver(maybeObserver, this.ColorUtils));
    }

    static final class DematerializeObserver<T, R> implements SingleObserver<T>, Disposable {
        Disposable ColorUtils;
        final MaybeObserver<? super R> ColorUtilsCompanion;
        final Function<? super T, Notification<R>> FlutterError;

        DematerializeObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, Notification<R>> function) {
            this.ColorUtilsCompanion = maybeObserver;
            this.FlutterError = function;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                Notification notification = (Notification) ObjectHelper.ColorUtils(this.FlutterError.apply(t), "The selector returned a null Notification");
                if (notification.isOnNext()) {
                    this.ColorUtilsCompanion.onSuccess((Object) notification.getValue());
                } else if (notification.isOnComplete()) {
                    this.ColorUtilsCompanion.onComplete();
                } else {
                    this.ColorUtilsCompanion.onError(notification.getError());
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtilsCompanion.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }
    }
}
