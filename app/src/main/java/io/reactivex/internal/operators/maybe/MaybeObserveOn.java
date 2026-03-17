package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeObserveOn<T> extends AbstractMaybeWithUpstream<T, T> {
    final Scheduler ColorUtilsCompanion;

    public MaybeObserveOn(MaybeSource<T> maybeSource, Scheduler scheduler) {
        super(maybeSource);
        this.ColorUtilsCompanion = scheduler;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessage.subscribe(new ObserveOnMaybeObserver(maybeObserver, this.ColorUtilsCompanion));
    }

    static final class ObserveOnMaybeObserver<T> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable, Runnable {
        final MaybeObserver<? super T> ColorUtils;
        T ColorUtilsCompanion;
        Throwable IsEnabledMessage;
        final Scheduler IsEnabledMessageCompanion;

        ObserveOnMaybeObserver(MaybeObserver<? super T> maybeObserver, Scheduler scheduler) {
            this.ColorUtils = maybeObserver;
            this.IsEnabledMessageCompanion = scheduler;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                this.ColorUtils.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            this.ColorUtilsCompanion = t;
            DisposableHelper.ColorUtilsCompanion(this, this.IsEnabledMessageCompanion.scheduleDirect(this));
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessage = th;
            DisposableHelper.ColorUtilsCompanion(this, this.IsEnabledMessageCompanion.scheduleDirect(this));
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            DisposableHelper.ColorUtilsCompanion(this, this.IsEnabledMessageCompanion.scheduleDirect(this));
        }

        @Override // java.lang.Runnable
        public final void run() {
            Throwable th = this.IsEnabledMessage;
            if (th != null) {
                this.IsEnabledMessage = null;
                this.ColorUtils.onError(th);
                return;
            }
            T t = this.ColorUtilsCompanion;
            if (t != null) {
                this.ColorUtilsCompanion = null;
                this.ColorUtils.onSuccess(t);
            } else {
                this.ColorUtils.onComplete();
            }
        }
    }
}
