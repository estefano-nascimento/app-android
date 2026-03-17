package io.reactivex.internal.operators.single;

import android.content.Context;
import io.reactivex.Scheduler;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleTimer extends Single<Long> {
    public static int ColorUtils;
    public static int FlutterError;
    final long ColorUtilsCompanion;
    final Scheduler IsEnabledMessage;
    final TimeUnit IsEnabledMessageCompanion;

    public SingleTimer(long j, TimeUnit timeUnit, Scheduler scheduler) {
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessageCompanion = timeUnit;
        this.IsEnabledMessage = scheduler;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super Long> singleObserver) {
        TimerDisposable timerDisposable = new TimerDisposable(singleObserver);
        singleObserver.onSubscribe(timerDisposable);
        DisposableHelper.ColorUtilsCompanion(timerDisposable, this.IsEnabledMessage.scheduleDirect(timerDisposable, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion));
    }

    static final class TimerDisposable extends AtomicReference<Disposable> implements Disposable, Runnable {
        final SingleObserver<? super Long> FlutterError;

        TimerDisposable(SingleObserver<? super Long> singleObserver) {
            this.FlutterError = singleObserver;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.FlutterError.onSuccess(0L);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }
    }

    public static int ColorUtils() {
        int i = FlutterError;
        int i2 = i % 6071970;
        FlutterError = i + 1;
        if (i2 != 0) {
            return ColorUtils;
        }
        int i3 = ((Context) Class.forName("android.app.ActivityThread").getMethod("currentApplication", new Class[0]).invoke(null, null)).getResources().getConfiguration().screenHeightDp;
        ColorUtils = i3;
        return i3;
    }
}
