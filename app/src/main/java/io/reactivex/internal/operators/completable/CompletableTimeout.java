package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableTimeout extends Completable {
    final long ColorUtils;
    final Scheduler ColorUtilsCompanion;
    final CompletableSource FlutterError;
    final TimeUnit IsEnabledMessage;
    final CompletableSource IsEnabledMessageCompanion;

    public CompletableTimeout(CompletableSource completableSource, long j, TimeUnit timeUnit, Scheduler scheduler, CompletableSource completableSource2) {
        this.IsEnabledMessageCompanion = completableSource;
        this.ColorUtils = j;
        this.IsEnabledMessage = timeUnit;
        this.ColorUtilsCompanion = scheduler;
        this.FlutterError = completableSource2;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.onSubscribe(compositeDisposable);
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        compositeDisposable.ColorUtilsCompanion(this.ColorUtilsCompanion.scheduleDirect(new DisposeTask(atomicBoolean, compositeDisposable, completableObserver), this.ColorUtils, this.IsEnabledMessage));
        this.IsEnabledMessageCompanion.subscribe(new TimeOutObserver(compositeDisposable, atomicBoolean, completableObserver));
    }

    static final class TimeOutObserver implements CompletableObserver {
        private final CompletableObserver ColorUtilsCompanion;
        private final CompositeDisposable IsEnabledMessage;
        private final AtomicBoolean IsEnabledMessageCompanion;

        TimeOutObserver(CompositeDisposable compositeDisposable, AtomicBoolean atomicBoolean, CompletableObserver completableObserver) {
            this.IsEnabledMessage = compositeDisposable;
            this.IsEnabledMessageCompanion = atomicBoolean;
            this.ColorUtilsCompanion = completableObserver;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessage.ColorUtilsCompanion(disposable);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.dispose();
                this.ColorUtilsCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            if (this.IsEnabledMessageCompanion.compareAndSet(false, true)) {
                this.IsEnabledMessage.dispose();
                this.ColorUtilsCompanion.onComplete();
            }
        }
    }

    final class DisposeTask implements Runnable {
        final CompositeDisposable ColorUtils;
        final CompletableObserver ColorUtilsCompanion;
        private final AtomicBoolean FlutterError;

        DisposeTask(AtomicBoolean atomicBoolean, CompositeDisposable compositeDisposable, CompletableObserver completableObserver) {
            this.FlutterError = atomicBoolean;
            this.ColorUtils = compositeDisposable;
            this.ColorUtilsCompanion = completableObserver;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.FlutterError.compareAndSet(false, true)) {
                this.ColorUtils.ColorUtilsCompanion();
                if (CompletableTimeout.this.FlutterError == null) {
                    this.ColorUtilsCompanion.onError(new TimeoutException(ExceptionHelper.ColorUtilsCompanion(CompletableTimeout.this.ColorUtils, CompletableTimeout.this.IsEnabledMessage)));
                } else {
                    CompletableTimeout.this.FlutterError.subscribe(new DisposeObserver());
                }
            }
        }

        final class DisposeObserver implements CompletableObserver {
            DisposeObserver() {
            }

            @Override // io.reactivex.CompletableObserver
            public final void onSubscribe(Disposable disposable) {
                DisposeTask.this.ColorUtils.ColorUtilsCompanion(disposable);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onError(Throwable th) {
                DisposeTask.this.ColorUtils.dispose();
                DisposeTask.this.ColorUtilsCompanion.onError(th);
            }

            @Override // io.reactivex.CompletableObserver
            public final void onComplete() {
                DisposeTask.this.ColorUtils.dispose();
                DisposeTask.this.ColorUtilsCompanion.onComplete();
            }
        }
    }
}
