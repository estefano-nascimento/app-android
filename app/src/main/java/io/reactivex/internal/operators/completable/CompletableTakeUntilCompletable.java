package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableTakeUntilCompletable extends Completable {
    final Completable IsEnabledMessage;
    final CompletableSource IsEnabledMessageCompanion;

    public CompletableTakeUntilCompletable(Completable completable, CompletableSource completableSource) {
        this.IsEnabledMessage = completable;
        this.IsEnabledMessageCompanion = completableSource;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        TakeUntilMainObserver takeUntilMainObserver = new TakeUntilMainObserver(completableObserver);
        completableObserver.onSubscribe(takeUntilMainObserver);
        this.IsEnabledMessageCompanion.subscribe(takeUntilMainObserver.ColorUtilsCompanion);
        this.IsEnabledMessage.subscribe(takeUntilMainObserver);
    }

    static final class TakeUntilMainObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
        final CompletableObserver IsEnabledMessage;
        final OtherObserver ColorUtilsCompanion = new OtherObserver(this);
        final AtomicBoolean ColorUtils = new AtomicBoolean();

        TakeUntilMainObserver(CompletableObserver completableObserver) {
            this.IsEnabledMessage = completableObserver;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.ColorUtils.compareAndSet(false, true)) {
                DisposableHelper.IsEnabledMessage(this);
                DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtils.get();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            if (this.ColorUtils.compareAndSet(false, true)) {
                DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
                this.IsEnabledMessage.onComplete();
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            if (this.ColorUtils.compareAndSet(false, true)) {
                DisposableHelper.IsEnabledMessage(this.ColorUtilsCompanion);
                this.IsEnabledMessage.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        static final class OtherObserver extends AtomicReference<Disposable> implements CompletableObserver {
            final TakeUntilMainObserver IsEnabledMessage;

            OtherObserver(TakeUntilMainObserver takeUntilMainObserver) {
                this.IsEnabledMessage = takeUntilMainObserver;
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposableHelper.IsEnabledMessage(this, disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                TakeUntilMainObserver takeUntilMainObserver = this.IsEnabledMessage;
                if (takeUntilMainObserver.ColorUtils.compareAndSet(false, true)) {
                    DisposableHelper.IsEnabledMessage(takeUntilMainObserver);
                    takeUntilMainObserver.IsEnabledMessage.onComplete();
                }
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                TakeUntilMainObserver takeUntilMainObserver = this.IsEnabledMessage;
                if (takeUntilMainObserver.ColorUtils.compareAndSet(false, true)) {
                    DisposableHelper.IsEnabledMessage(takeUntilMainObserver);
                    takeUntilMainObserver.IsEnabledMessage.onError(th);
                } else {
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
            }
        }
    }
}
