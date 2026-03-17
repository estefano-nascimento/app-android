package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.LambdaConsumerIntrospection;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CallbackCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Consumer<Throwable>, LambdaConsumerIntrospection {
    final Consumer<? super Throwable> ColorUtilsCompanion;
    final Action IsEnabledMessageCompanion;

    @Override // io.reactivex.functions.Consumer
    public final /* synthetic */ void accept(Throwable th) throws Exception {
        RxJavaPlugins.IsEnabledMessageCompanion(new OnErrorNotImplementedException(th));
    }

    public CallbackCompletableObserver(Action action) {
        this.ColorUtilsCompanion = this;
        this.IsEnabledMessageCompanion = action;
    }

    public CallbackCompletableObserver(Consumer<? super Throwable> consumer, Action action) {
        this.ColorUtilsCompanion = consumer;
        this.IsEnabledMessageCompanion = action;
    }

    @Override // io.reactivex.CompletableObserver
    public final void onComplete() {
        try {
            this.IsEnabledMessageCompanion.run();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.CompletableObserver
    public final void onError(Throwable th) {
        try {
            this.ColorUtilsCompanion.accept(th);
        } catch (Throwable th2) {
            Exceptions.ColorUtils(th2);
            RxJavaPlugins.IsEnabledMessageCompanion(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // io.reactivex.CompletableObserver
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.IsEnabledMessage(this, disposable);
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
