package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeCount<T> extends Single<Long> implements HasUpstreamMaybeSource<T> {
    final MaybeSource<T> ColorUtils;

    public MaybeCount(MaybeSource<T> maybeSource) {
        this.ColorUtils = maybeSource;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Long> singleObserver) {
        this.ColorUtils.subscribe(new CountMaybeObserver(singleObserver));
    }

    static final class CountMaybeObserver implements MaybeObserver<Object>, Disposable {
        Disposable ColorUtils;
        final SingleObserver<? super Long> IsEnabledMessageCompanion;

        CountMaybeObserver(SingleObserver<? super Long> singleObserver) {
            this.IsEnabledMessageCompanion = singleObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
                this.ColorUtils = disposable;
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(Object obj) {
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onSuccess(1L);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.ColorUtils = DisposableHelper.DISPOSED;
            this.IsEnabledMessageCompanion.onSuccess(0L);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.isDisposed();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtils.dispose();
            this.ColorUtils = DisposableHelper.DISPOSED;
        }
    }
}
