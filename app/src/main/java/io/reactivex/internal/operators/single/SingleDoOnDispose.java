package io.reactivex.internal.operators.single;

import android.os.Process;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class SingleDoOnDispose<T> extends Single<T> {
    public static int ColorUtilsCompanion;
    public static int FlutterError;
    final SingleSource<T> ColorUtils;
    final Action IsEnabledMessageCompanion;

    public SingleDoOnDispose(SingleSource<T> singleSource, Action action) {
        this.ColorUtils = singleSource;
        this.IsEnabledMessageCompanion = action;
    }

    @Override // io.reactivex.Single
    public final void subscribeActual(SingleObserver<? super T> singleObserver) {
        this.ColorUtils.subscribe(new DoOnDisposeObserver(singleObserver, this.IsEnabledMessageCompanion));
    }

    static final class DoOnDisposeObserver<T> extends AtomicReference<Action> implements SingleObserver<T>, Disposable {
        Disposable ColorUtilsCompanion;
        final SingleObserver<? super T> FlutterError;

        DoOnDisposeObserver(SingleObserver<? super T> singleObserver, Action action) {
            this.FlutterError = singleObserver;
            lazySet(action);
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            Action andSet = getAndSet(null);
            if (andSet != null) {
                try {
                    andSet.run();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    RxJavaPlugins.IsEnabledMessageCompanion(th);
                }
                this.ColorUtilsCompanion.dispose();
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ColorUtilsCompanion.isDisposed();
        }

        @Override // io.reactivex.SingleObserver
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.FlutterError(this.ColorUtilsCompanion, disposable)) {
                this.ColorUtilsCompanion = disposable;
                this.FlutterError.onSubscribe(this);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onSuccess(T t) {
            this.FlutterError.onSuccess(t);
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }
    }

    public static int ColorUtils() {
        int i = ColorUtilsCompanion;
        int i2 = i % 8450347;
        ColorUtilsCompanion = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iMyUid = Process.myUid();
        FlutterError = iMyUid;
        return iMyUid;
    }
}
