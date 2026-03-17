package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.BiPredicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeEqualSingle<T> extends Single<Boolean> {
    final MaybeSource<? extends T> ColorUtils;
    final MaybeSource<? extends T> ColorUtilsCompanion;
    final BiPredicate<? super T, ? super T> FlutterError;

    public MaybeEqualSingle(MaybeSource<? extends T> maybeSource, MaybeSource<? extends T> maybeSource2, BiPredicate<? super T, ? super T> biPredicate) {
        this.ColorUtilsCompanion = maybeSource;
        this.ColorUtils = maybeSource2;
        this.FlutterError = biPredicate;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Boolean> singleObserver) {
        EqualCoordinator equalCoordinator = new EqualCoordinator(singleObserver, this.FlutterError);
        singleObserver.onSubscribe(equalCoordinator);
        MaybeSource<? extends T> maybeSource = this.ColorUtilsCompanion;
        MaybeSource<? extends T> maybeSource2 = this.ColorUtils;
        maybeSource.subscribe(equalCoordinator.IsEnabledMessageCompanion);
        maybeSource2.subscribe(equalCoordinator.ColorUtilsCompanion);
    }

    static final class EqualCoordinator<T> extends AtomicInteger implements Disposable {
        final EqualObserver<T> ColorUtilsCompanion;
        final BiPredicate<? super T, ? super T> FlutterError;
        final SingleObserver<? super Boolean> IsEnabledMessage;
        final EqualObserver<T> IsEnabledMessageCompanion;

        EqualCoordinator(SingleObserver<? super Boolean> singleObserver, BiPredicate<? super T, ? super T> biPredicate) {
            super(2);
            this.IsEnabledMessage = singleObserver;
            this.FlutterError = biPredicate;
            this.IsEnabledMessageCompanion = new EqualObserver<>(this);
            this.ColorUtilsCompanion = new EqualObserver<>(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(this.IsEnabledMessageCompanion.get());
        }

        final void IsEnabledMessageCompanion() {
            if (decrementAndGet() == 0) {
                Object obj = this.IsEnabledMessageCompanion.ColorUtils;
                Object obj2 = this.ColorUtilsCompanion.ColorUtils;
                if (obj != null && obj2 != null) {
                    try {
                        this.IsEnabledMessage.onSuccess(Boolean.valueOf(this.FlutterError.IsEnabledMessage(obj, obj2)));
                        return;
                    } catch (Throwable th) {
                        Exceptions.ColorUtils(th);
                        this.IsEnabledMessage.onError(th);
                        return;
                    }
                }
                this.IsEnabledMessage.onSuccess(Boolean.valueOf(obj == null && obj2 == null));
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessageCompanion);
            DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
        }
    }

    static final class EqualObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T> {
        Object ColorUtils;
        final EqualCoordinator<T> IsEnabledMessageCompanion;

        EqualObserver(EqualCoordinator<T> equalCoordinator) {
            this.IsEnabledMessageCompanion = equalCoordinator;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.ColorUtils = t;
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            EqualCoordinator<T> equalCoordinator = this.IsEnabledMessageCompanion;
            if (equalCoordinator.getAndSet(0) > 0) {
                EqualObserver<T> equalObserver = equalCoordinator.IsEnabledMessageCompanion;
                if (this == equalObserver) {
                    DisposableHelper.IsEnabledMessage(equalCoordinator.ColorUtilsCompanion);
                } else {
                    DisposableHelper.IsEnabledMessage(equalObserver);
                }
                equalCoordinator.IsEnabledMessage.onError(th);
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
