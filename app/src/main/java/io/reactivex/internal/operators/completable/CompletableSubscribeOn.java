package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableSubscribeOn extends Completable {
    final CompletableSource ColorUtilsCompanion;
    final Scheduler IsEnabledMessageCompanion;

    public CompletableSubscribeOn(CompletableSource completableSource, Scheduler scheduler) {
        this.ColorUtilsCompanion = completableSource;
        this.IsEnabledMessageCompanion = scheduler;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        SubscribeOnObserver subscribeOnObserver = new SubscribeOnObserver(completableObserver, this.ColorUtilsCompanion);
        completableObserver.onSubscribe(subscribeOnObserver);
        DisposableHelper.ColorUtilsCompanion(subscribeOnObserver.ColorUtils, this.IsEnabledMessageCompanion.scheduleDirect(subscribeOnObserver));
    }

    static final class SubscribeOnObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable, Runnable {
        final SequentialDisposable ColorUtils = new SequentialDisposable();
        final CompletableObserver IsEnabledMessage;
        final CompletableSource IsEnabledMessageCompanion;

        SubscribeOnObserver(CompletableObserver completableObserver, CompletableSource completableSource) {
            this.IsEnabledMessage = completableObserver;
            this.IsEnabledMessageCompanion = completableSource;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.IsEnabledMessageCompanion.subscribe(this);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessage.onError(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
            this.ColorUtils.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }
}
