package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableObserveOn extends Completable {
    final Scheduler FlutterError;
    final CompletableSource IsEnabledMessageCompanion;

    public CompletableObserveOn(CompletableSource completableSource, Scheduler scheduler) {
        this.IsEnabledMessageCompanion = completableSource;
        this.FlutterError = scheduler;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.IsEnabledMessageCompanion.subscribe(new ObserveOnCompletableObserver(completableObserver, this.FlutterError));
    }

    static final class ObserveOnCompletableObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Runnable {
        final Scheduler ColorUtils;
        final CompletableObserver ColorUtilsCompanion;
        Throwable IsEnabledMessage;

        ObserveOnCompletableObserver(CompletableObserver completableObserver, Scheduler scheduler) {
            this.ColorUtilsCompanion = completableObserver;
            this.ColorUtils = scheduler;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.ColorUtilsCompanion.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessage = th;
            DisposableHelper.ColorUtilsCompanion(this, this.ColorUtils.scheduleDirect(this));
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            DisposableHelper.ColorUtilsCompanion(this, this.ColorUtils.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th = this.IsEnabledMessage;
            if (th != null) {
                this.IsEnabledMessage = null;
                this.ColorUtilsCompanion.onError(th);
            } else {
                this.ColorUtilsCompanion.onComplete();
            }
        }
    }
}
