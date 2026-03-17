package io.reactivex.internal.observers;

import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public final class BlockingMultiObserver<T> extends CountDownLatch implements SingleObserver<T>, CompletableObserver, MaybeObserver<T> {
    T ColorUtils;
    Disposable ColorUtilsCompanion;
    Throwable IsEnabledMessage;
    volatile boolean IsEnabledMessageCompanion;

    public BlockingMultiObserver() {
        super(1);
    }

    @Override // io.reactivex.SingleObserver
    public final void onSubscribe(Disposable disposable) {
        this.ColorUtilsCompanion = disposable;
        if (this.IsEnabledMessageCompanion) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.SingleObserver
    public final void onSuccess(T t) {
        this.ColorUtils = t;
        countDown();
    }

    @Override // io.reactivex.SingleObserver
    public final void onError(Throwable th) {
        this.IsEnabledMessage = th;
        countDown();
    }

    @Override // io.reactivex.CompletableObserver
    public final void onComplete() {
        countDown();
    }

    public final T IsEnabledMessageCompanion() {
        if (getCount() != 0) {
            try {
                BlockingHelper.IsEnabledMessageCompanion();
                await();
            } catch (InterruptedException e) {
                this.IsEnabledMessageCompanion = true;
                Disposable disposable = this.ColorUtilsCompanion;
                if (disposable != null) {
                    disposable.dispose();
                }
                throw ExceptionHelper.ColorUtilsCompanion(e);
            }
        }
        Throwable th = this.IsEnabledMessage;
        if (th == null) {
            return this.ColorUtils;
        }
        throw ExceptionHelper.ColorUtilsCompanion(th);
    }

    public final T IsEnabledMessage(T t) {
        if (getCount() != 0) {
            try {
                BlockingHelper.IsEnabledMessageCompanion();
                await();
            } catch (InterruptedException e) {
                this.IsEnabledMessageCompanion = true;
                Disposable disposable = this.ColorUtilsCompanion;
                if (disposable != null) {
                    disposable.dispose();
                }
                throw ExceptionHelper.ColorUtilsCompanion(e);
            }
        }
        Throwable th = this.IsEnabledMessage;
        if (th != null) {
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
        T t2 = this.ColorUtils;
        return t2 != null ? t2 : t;
    }

    public final Throwable ColorUtils() {
        if (getCount() != 0) {
            try {
                BlockingHelper.IsEnabledMessageCompanion();
                await();
            } catch (InterruptedException e) {
                this.IsEnabledMessageCompanion = true;
                Disposable disposable = this.ColorUtilsCompanion;
                if (disposable != null) {
                    disposable.dispose();
                }
                return e;
            }
        }
        return this.IsEnabledMessage;
    }

    public final Throwable FlutterError(long j, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                BlockingHelper.IsEnabledMessageCompanion();
                if (!await(j, timeUnit)) {
                    this.IsEnabledMessageCompanion = true;
                    Disposable disposable = this.ColorUtilsCompanion;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    throw ExceptionHelper.ColorUtilsCompanion(new TimeoutException(ExceptionHelper.ColorUtilsCompanion(j, timeUnit)));
                }
            } catch (InterruptedException e) {
                this.IsEnabledMessageCompanion = true;
                Disposable disposable2 = this.ColorUtilsCompanion;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                throw ExceptionHelper.ColorUtilsCompanion(e);
            }
        }
        return this.IsEnabledMessage;
    }

    public final boolean ColorUtils(long j, TimeUnit timeUnit) {
        if (getCount() != 0) {
            try {
                BlockingHelper.IsEnabledMessageCompanion();
                if (!await(j, timeUnit)) {
                    this.IsEnabledMessageCompanion = true;
                    Disposable disposable = this.ColorUtilsCompanion;
                    if (disposable == null) {
                        return false;
                    }
                    disposable.dispose();
                    return false;
                }
            } catch (InterruptedException e) {
                this.IsEnabledMessageCompanion = true;
                Disposable disposable2 = this.ColorUtilsCompanion;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                throw ExceptionHelper.ColorUtilsCompanion(e);
            }
        }
        Throwable th = this.IsEnabledMessage;
        if (th == null) {
            return true;
        }
        throw ExceptionHelper.ColorUtilsCompanion(th);
    }
}
