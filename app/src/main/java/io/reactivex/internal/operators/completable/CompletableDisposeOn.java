package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableDisposeOn extends Completable {
    final CompletableSource FlutterError;
    final Scheduler IsEnabledMessageCompanion;

    public CompletableDisposeOn(CompletableSource completableSource, Scheduler scheduler) {
        this.FlutterError = completableSource;
        this.IsEnabledMessageCompanion = scheduler;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.FlutterError.subscribe(new DisposeOnObserver(completableObserver, this.IsEnabledMessageCompanion));
    }

    static final class DisposeOnObserver implements CompletableObserver, Disposable, Runnable {
        final Scheduler ColorUtils;
        volatile boolean ColorUtilsCompanion;
        final CompletableObserver IsEnabledMessage;
        Disposable IsEnabledMessageCompanion;

        DisposeOnObserver(CompletableObserver completableObserver, Scheduler scheduler) {
            this.IsEnabledMessage = completableObserver;
            this.ColorUtils = scheduler;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            if (this.ColorUtilsCompanion) {
                return;
            }
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            if (this.ColorUtilsCompanion) {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            } else {
                this.IsEnabledMessage.onError(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.IsEnabledMessageCompanion, disposable)) {
                this.IsEnabledMessageCompanion = disposable;
                this.IsEnabledMessage.onSubscribe(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.ColorUtilsCompanion = true;
            this.ColorUtils.scheduleDirect(this);
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessageCompanion.dispose();
            this.IsEnabledMessageCompanion = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion;
        }
    }
}
