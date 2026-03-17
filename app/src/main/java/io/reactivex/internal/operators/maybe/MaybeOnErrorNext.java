package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeOnErrorNext<T> extends AbstractMaybeWithUpstream<T, T> {
    final boolean ColorUtils;
    final Function<? super Throwable, ? extends MaybeSource<? extends T>> ColorUtilsCompanion;

    public MaybeOnErrorNext(MaybeSource<T> maybeSource, Function<? super Throwable, ? extends MaybeSource<? extends T>> function, boolean z) {
        super(maybeSource);
        this.ColorUtilsCompanion = function;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new OnErrorNextMaybeObserver(maybeObserver, this.ColorUtilsCompanion, this.ColorUtils));
    }

    static final class OnErrorNextMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {
        final boolean ColorUtils;
        final Function<? super Throwable, ? extends MaybeSource<? extends T>> FlutterError;
        final MaybeObserver<? super T> IsEnabledMessage;

        OnErrorNextMaybeObserver(MaybeObserver<? super T> maybeObserver, Function<? super Throwable, ? extends MaybeSource<? extends T>> function, boolean z) {
            this.IsEnabledMessage = maybeObserver;
            this.FlutterError = function;
            this.ColorUtils = z;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.IsEnabledMessage.onSuccess(t);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            if (!this.ColorUtils && !(th instanceof Exception)) {
                this.IsEnabledMessage.onError(th);
                return;
            }
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.ColorUtils(this.FlutterError.apply(th), "The resumeFunction returned a null MaybeSource");
                DisposableHelper.ColorUtilsCompanion(this, null);
                maybeSource.subscribe(new NextMaybeObserver(this.IsEnabledMessage, this));
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.IsEnabledMessage.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        static final class NextMaybeObserver<T> implements MaybeObserver<T> {
            final MaybeObserver<? super T> ColorUtilsCompanion;
            final AtomicReference<Disposable> IsEnabledMessageCompanion;

            NextMaybeObserver(MaybeObserver<? super T> maybeObserver, AtomicReference<Disposable> atomicReference) {
                this.ColorUtilsCompanion = maybeObserver;
                this.IsEnabledMessageCompanion = atomicReference;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(T t) {
                this.ColorUtilsCompanion.onSuccess(t);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                this.ColorUtilsCompanion.onError(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                this.ColorUtilsCompanion.onComplete();
            }
        }
    }
}
