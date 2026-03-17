package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableDelay extends Completable {
    final TimeUnit ColorUtils;
    final CompletableSource ColorUtilsCompanion;
    final long FlutterError;
    final Scheduler IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;

    public CompletableDelay(CompletableSource completableSource, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
        this.ColorUtilsCompanion = completableSource;
        this.FlutterError = j;
        this.ColorUtils = timeUnit;
        this.IsEnabledMessage = scheduler;
        this.IsEnabledMessageCompanion = z;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        this.ColorUtilsCompanion.subscribe(new Delay(completableObserver, this.FlutterError, this.ColorUtils, this.IsEnabledMessage, this.IsEnabledMessageCompanion));
    }

    static final class Delay extends AtomicReference<Disposable> implements CompletableObserver, Runnable, Disposable {
        final CompletableObserver ColorUtils;
        Throwable ColorUtilsCompanion;
        final long FlutterError;
        final boolean IsEnabledMessage;
        final Scheduler IsEnabledMessageCompanion;
        final TimeUnit ToggleMessage;

        Delay(CompletableObserver completableObserver, long j, TimeUnit timeUnit, Scheduler scheduler, boolean z) {
            this.ColorUtils = completableObserver;
            this.FlutterError = j;
            this.ToggleMessage = timeUnit;
            this.IsEnabledMessageCompanion = scheduler;
            this.IsEnabledMessage = z;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            DisposableHelper.ColorUtilsCompanion(this, this.IsEnabledMessageCompanion.scheduleDirect(this, this.FlutterError, this.ToggleMessage));
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = th;
            DisposableHelper.ColorUtilsCompanion(this, this.IsEnabledMessageCompanion.scheduleDirect(this, this.IsEnabledMessage ? this.FlutterError : 0L, this.ToggleMessage));
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = null;
            if (th != null) {
                this.ColorUtils.onError(th);
            } else {
                this.ColorUtils.onComplete();
            }
        }
    }
}
