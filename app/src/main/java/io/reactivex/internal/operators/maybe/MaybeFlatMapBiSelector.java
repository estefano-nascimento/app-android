package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeFlatMapBiSelector<T, U, R> extends AbstractMaybeWithUpstream<T, R> {
    final Function<? super T, ? extends MaybeSource<? extends U>> ColorUtils;
    final BiFunction<? super T, ? super U, ? extends R> FlutterError;

    public MaybeFlatMapBiSelector(MaybeSource<T> maybeSource, Function<? super T, ? extends MaybeSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        super(maybeSource);
        this.ColorUtils = function;
        this.FlutterError = biFunction;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super R> maybeObserver) {
        this.IsEnabledMessage.subscribe(new FlatMapBiMainObserver(maybeObserver, this.ColorUtils, this.FlutterError));
    }

    static final class FlatMapBiMainObserver<T, U, R> implements MaybeObserver<T>, Disposable {
        final Function<? super T, ? extends MaybeSource<? extends U>> ColorUtilsCompanion;
        final InnerObserver<T, U, R> FlutterError;

        FlatMapBiMainObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends MaybeSource<? extends U>> function, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.FlutterError = new InnerObserver<>(maybeObserver, biFunction);
            this.ColorUtilsCompanion = function;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.FlutterError);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.FlutterError.get());
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this.FlutterError, disposable)) {
                this.FlutterError.IsEnabledMessageCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            try {
                MaybeSource maybeSource = (MaybeSource) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t), "The mapper returned a null MaybeSource");
                if (DisposableHelper.ColorUtilsCompanion(this.FlutterError, null)) {
                    this.FlutterError.IsEnabledMessage = t;
                    maybeSource.subscribe(this.FlutterError);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.IsEnabledMessageCompanion.onError(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.FlutterError.IsEnabledMessageCompanion.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.FlutterError.IsEnabledMessageCompanion.onComplete();
        }

        static final class InnerObserver<T, U, R> extends AtomicReference<Disposable> implements MaybeObserver<U> {
            final BiFunction<? super T, ? super U, ? extends R> ColorUtilsCompanion;
            T IsEnabledMessage;
            final MaybeObserver<? super R> IsEnabledMessageCompanion;

            InnerObserver(MaybeObserver<? super R> maybeObserver, BiFunction<? super T, ? super U, ? extends R> biFunction) {
                this.IsEnabledMessageCompanion = maybeObserver;
                this.ColorUtilsCompanion = biFunction;
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onSuccess(U u) {
                T t = this.IsEnabledMessage;
                this.IsEnabledMessage = null;
                try {
                    this.IsEnabledMessageCompanion.onSuccess(ObjectHelper.ColorUtils(this.ColorUtilsCompanion.apply(t, u), "The resultSelector returned a null value"));
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.IsEnabledMessageCompanion.onError(th);
                }
            }

            @Override // io.reactivex.MaybeObserver
            public final void onError(Throwable th) {
                this.IsEnabledMessageCompanion.onError(th);
            }

            @Override // io.reactivex.MaybeObserver
            public final void onComplete() {
                this.IsEnabledMessageCompanion.onComplete();
            }
        }
    }
}
