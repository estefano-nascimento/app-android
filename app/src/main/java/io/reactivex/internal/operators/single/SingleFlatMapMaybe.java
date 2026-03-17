package io.reactivex.internal.operators.single;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleFlatMapMaybe<T, R> extends Maybe<R> {
    final Function<? super T, ? extends MaybeSource<? extends R>> ColorUtilsCompanion;
    final SingleSource<? extends T> IsEnabledMessageCompanion;

    public SingleFlatMapMaybe(SingleSource<? extends T> singleSource, Function<? super T, ? extends MaybeSource<? extends R>> function) {
        this.ColorUtilsCompanion = function;
        this.IsEnabledMessageCompanion = singleSource;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super R> maybeObserver) {
        this.IsEnabledMessageCompanion.subscribe(new FlatMapSingleObserver(maybeObserver, this.ColorUtilsCompanion));
    }

    static final class FlatMapSingleObserver<T, R> extends AtomicReference<Disposable> implements SingleObserver<T>, Disposable {
        final Function<? super T, ? extends MaybeSource<? extends R>> IsEnabledMessage;
        final MaybeObserver<? super R> IsEnabledMessageCompanion;

        FlatMapSingleObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends MaybeSource<? extends R>> function) {
            this.IsEnabledMessageCompanion = maybeObserver;
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(t), "The mapper returned a null MaybeSource");
                if (isDisposed()) {
                    return;
                }
                maybeSource.subscribe(new FlatMapMaybeObserver(this, this.IsEnabledMessageCompanion));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.onError(th);
        }
    }

    static final class FlatMapMaybeObserver<R> implements MaybeObserver<R> {
        final MaybeObserver<? super R> ColorUtilsCompanion;
        final AtomicReference<Disposable> FlutterError;

        FlatMapMaybeObserver(AtomicReference<Disposable> atomicReference, MaybeObserver<? super R> maybeObserver) {
            this.FlutterError = atomicReference;
            this.ColorUtilsCompanion = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.FlutterError, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(R r) {
            this.ColorUtilsCompanion.onSuccess(r);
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
