package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeContains<T> extends Single<Boolean> implements HasUpstreamMaybeSource<T> {
    final Object ColorUtilsCompanion;
    final MaybeSource<T> IsEnabledMessageCompanion;

    public MaybeContains(MaybeSource<T> maybeSource, Object obj) {
        this.IsEnabledMessageCompanion = maybeSource;
        this.ColorUtilsCompanion = obj;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        this.IsEnabledMessageCompanion.subscribe(new ContainsMaybeObserver(singleObserver, this.ColorUtilsCompanion));
    }

    static final class ContainsMaybeObserver implements MaybeObserver<Object>, Disposable {
        final SingleObserver<? super Boolean> ColorUtils;
        final Object IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        ContainsMaybeObserver(SingleObserver<? super Boolean> singleObserver, Object obj) {
            this.ColorUtils = singleObserver;
            this.IsEnabledMessage = obj;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.dispose();
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(Object obj) {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            this.ColorUtils.onSuccess(Boolean.valueOf(ObjectHelper.ColorUtils(obj, this.IsEnabledMessage)));
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            this.ColorUtils.onSuccess(Boolean.FALSE);
        }
    }
}
