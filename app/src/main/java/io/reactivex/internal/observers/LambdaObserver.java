package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class LambdaObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable, LambdaConsumerIntrospection {
    final Consumer<? super Throwable> ColorUtilsCompanion;
    final Consumer<? super T> FlutterError;
    final Action IsEnabledMessage;
    final Consumer<? super Disposable> IsEnabledMessageCompanion;

    public LambdaObserver(Consumer<? super T> consumer, Consumer<? super Throwable> consumer2, Action action, Consumer<? super Disposable> consumer3) {
        this.FlutterError = consumer;
        this.ColorUtilsCompanion = consumer2;
        this.IsEnabledMessage = action;
        this.IsEnabledMessageCompanion = consumer3;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.IsEnabledMessage(this, disposable)) {
            try {
                this.IsEnabledMessageCompanion.accept(this);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                disposable.dispose();
                onError(th);
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.FlutterError.accept(t);
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (!isDisposed()) {
            lazySet(DisposableHelper.DISPOSED);
            try {
                this.ColorUtilsCompanion.accept(th);
                return;
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
                return;
            }
        }
        RxJavaPlugins.IsEnabledMessageCompanion(th);
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.IsEnabledMessage.run();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.IsEnabledMessage(this);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }
}
