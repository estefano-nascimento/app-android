package io.reactivex.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class SafeObserver<T> implements Observer<T>, Disposable {
    Disposable ColorUtils;
    boolean ColorUtilsCompanion;
    final Observer<? super T> IsEnabledMessage;

    public SafeObserver(Observer<? super T> observer) {
        this.IsEnabledMessage = observer;
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (DisposableHelper.FlutterError(this.ColorUtils, disposable)) {
            this.ColorUtils = disposable;
            try {
                this.IsEnabledMessage.onSubscribe(this);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.ColorUtilsCompanion = true;
                try {
                    disposable.dispose();
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th2));
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.ColorUtils.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.ColorUtils.isDisposed();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        if (this.ColorUtilsCompanion) {
            return;
        }
        if (this.ColorUtils == null) {
            this.ColorUtilsCompanion = true;
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.IsEnabledMessage.onSubscribe(EmptyDisposable.INSTANCE);
                try {
                    this.IsEnabledMessage.onError(nullPointerException);
                    return;
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(nullPointerException, th));
                    return;
                }
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(nullPointerException, th2));
                return;
            }
        }
        if (t == null) {
            NullPointerException nullPointerException2 = new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
            try {
                this.ColorUtils.dispose();
                onError(nullPointerException2);
                return;
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                onError(new CompositeException(nullPointerException2, th3));
                return;
            }
        }
        try {
            this.IsEnabledMessage.onNext(t);
        } catch (Throwable th4) {
            Exceptions.ColorUtils(th4);
            try {
                this.ColorUtils.dispose();
                onError(th4);
            } catch (Throwable th5) {
                Exceptions.ColorUtils(th5);
                onError(new CompositeException(th4, th5));
            }
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (this.ColorUtilsCompanion) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.ColorUtilsCompanion = true;
        if (this.ColorUtils == null) {
            NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
            try {
                this.IsEnabledMessage.onSubscribe(EmptyDisposable.INSTANCE);
                try {
                    this.IsEnabledMessage.onError(new CompositeException(th, nullPointerException));
                    return;
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, nullPointerException, th2));
                    return;
                }
            } catch (Throwable th3) {
                Exceptions.ColorUtils(th3);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, nullPointerException, th3));
                return;
            }
        }
        if (th == null) {
            th = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        try {
            this.IsEnabledMessage.onError(th);
        } catch (Throwable th4) {
            Exceptions.ColorUtils(th4);
            RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(th, th4));
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.ColorUtilsCompanion) {
            return;
        }
        this.ColorUtilsCompanion = true;
        if (this.ColorUtils != null) {
            try {
                this.IsEnabledMessage.onComplete();
                return;
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                RxJavaPlugins.IsEnabledMessageCompanion(th);
                return;
            }
        }
        NullPointerException nullPointerException = new NullPointerException("Subscription not set!");
        try {
            this.IsEnabledMessage.onSubscribe(EmptyDisposable.INSTANCE);
            try {
                this.IsEnabledMessage.onError(nullPointerException);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(nullPointerException, th2));
            }
        } catch (Throwable th3) {
            Exceptions.ColorUtils(th3);
            RxJavaPlugins.IsEnabledMessageCompanion(new CompositeException(nullPointerException, th3));
        }
    }
}
