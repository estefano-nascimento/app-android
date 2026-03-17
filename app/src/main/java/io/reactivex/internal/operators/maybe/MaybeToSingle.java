package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.HasUpstreamMaybeSource;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeToSingle<T> extends Single<T> implements HasUpstreamMaybeSource<T> {
    final T ColorUtils;
    final MaybeSource<T> IsEnabledMessageCompanion;

    public MaybeToSingle(MaybeSource<T> maybeSource, T t) {
        this.IsEnabledMessageCompanion = maybeSource;
        this.ColorUtils = t;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.IsEnabledMessageCompanion.subscribe(new ToSingleMaybeSubscriber(singleObserver, this.ColorUtils));
    }

    static final class ToSingleMaybeSubscriber<T> implements MaybeObserver<T>, Disposable {
        final SingleObserver<? super T> ColorUtils;
        final T IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        ToSingleMaybeSubscriber(SingleObserver<? super T> singleObserver, T t) {
            this.ColorUtils = singleObserver;
            this.IsEnabledMessage = t;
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
        public final void onSuccess(T t) {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            this.ColorUtils.onSuccess(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            this.ColorUtils.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            T t = this.IsEnabledMessage;
            if (t != null) {
                this.ColorUtils.onSuccess(t);
            } else {
                this.ColorUtils.onError(new NoSuchElementException("The MaybeSource is empty"));
            }
        }
    }
}
