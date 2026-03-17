package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeOnErrorComplete<T> extends AbstractMaybeWithUpstream<T, T> {
    final Predicate<? super Throwable> IsEnabledMessageCompanion;

    public MaybeOnErrorComplete(MaybeSource<T> maybeSource, Predicate<? super Throwable> predicate) {
        super(maybeSource);
        this.IsEnabledMessageCompanion = predicate;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new OnErrorCompleteMaybeObserver(maybeObserver, this.IsEnabledMessageCompanion));
    }

    static final class OnErrorCompleteMaybeObserver<T> implements MaybeObserver<T>, Disposable {
        final Predicate<? super Throwable> ColorUtils;
        final MaybeObserver<? super T> IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        OnErrorCompleteMaybeObserver(MaybeObserver<? super T> maybeObserver, Predicate<? super Throwable> predicate) {
            this.IsEnabledMessage = maybeObserver;
            this.ColorUtils = predicate;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessage.onSuccess(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            try {
                if (this.ColorUtils.test(th)) {
                    this.IsEnabledMessage.onComplete();
                } else {
                    this.IsEnabledMessage.onError(th);
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.IsEnabledMessage.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessageCompanion.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessageCompanion.isDisposed();
        }
    }
}
