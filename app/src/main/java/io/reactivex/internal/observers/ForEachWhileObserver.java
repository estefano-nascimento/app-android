package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
    final Action ColorUtils;
    boolean FlutterError;
    final Consumer<? super Throwable> IsEnabledMessage;
    final Predicate<? super T> IsEnabledMessageCompanion;

    public ForEachWhileObserver(Predicate<? super T> predicate, Consumer<? super Throwable> consumer, Action action) {
        this.IsEnabledMessageCompanion = predicate;
        this.IsEnabledMessage = consumer;
        this.ColorUtils = action;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.IsEnabledMessage(this, disposable);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        if (this.FlutterError) {
            return;
        }
        try {
            if (this.IsEnabledMessageCompanion.test(t)) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            dispose();
            onError(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.FlutterError) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.FlutterError = true;
        try {
            this.IsEnabledMessage.accept(th);
        } catch (Throwable th2) {
            Exceptions.ColorUtils(th2);
            RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.FlutterError) {
            return;
        }
        this.FlutterError = true;
        try {
            this.ColorUtils.run();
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
        return DisposableHelper.FlutterError(get());
    }
}
