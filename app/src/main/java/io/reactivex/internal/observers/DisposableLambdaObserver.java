package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes5.dex */
public final class DisposableLambdaObserver<T> implements Observer<T>, Disposable {
    final Observer<? super T> ColorUtilsCompanion;
    final Action FlutterError;
    final Consumer<? super Disposable> IsEnabledMessage;
    Disposable IsEnabledMessageCompanion;

    public DisposableLambdaObserver(Observer<? super T> observer, Consumer<? super Disposable> consumer, Action action) {
        this.ColorUtilsCompanion = observer;
        this.IsEnabledMessage = consumer;
        this.FlutterError = action;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        try {
            this.IsEnabledMessage.accept(disposable);
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            disposable.dispose();
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            EmptyDisposable.ColorUtilsCompanion(th, this.ColorUtilsCompanion);
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        this.ColorUtilsCompanion.onNext(t);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.IsEnabledMessageCompanion != DisposableHelper.DISPOSED) {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            this.ColorUtilsCompanion.onError(th);
        } else {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.IsEnabledMessageCompanion != DisposableHelper.DISPOSED) {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            this.ColorUtilsCompanion.onComplete();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        Disposable disposable = this.IsEnabledMessageCompanion;
        if (disposable != DisposableHelper.DISPOSED) {
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
            try {
                this.FlutterError.run();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
            disposable.dispose();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.IsEnabledMessageCompanion.isDisposed();
    }
}
