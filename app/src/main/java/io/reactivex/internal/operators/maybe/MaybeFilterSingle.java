package io.reactivex.internal.operators.maybe;

import android.os.Process;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.SingleObserver;
import io.reactivex.SingleSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: loaded from: classes5.dex */
public final class MaybeFilterSingle<T> extends Maybe<T> {
    final SingleSource<T> FlutterError;
    final Predicate<? super T> IsEnabledMessage;

    public MaybeFilterSingle(SingleSource<T> singleSource, Predicate<? super T> predicate) {
        this.FlutterError = singleSource;
        this.IsEnabledMessage = predicate;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.FlutterError.subscribe(new FilterMaybeObserver(maybeObserver, this.IsEnabledMessage));
    }

    public static final class FilterMaybeObserver<T> implements SingleObserver<T>, Disposable {
        public static int ColorUtils;
        public static int IsEnabledMessageCompanion;
        Disposable ColorUtilsCompanion;
        final MaybeObserver<? super T> FlutterError;
        final Predicate<? super T> IsEnabledMessage;

        FilterMaybeObserver(MaybeObserver<? super T> maybeObserver, Predicate<? super T> predicate) {
            this.FlutterError = maybeObserver;
            this.IsEnabledMessage = predicate;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            Disposable disposable = this.ColorUtilsCompanion;
            this.ColorUtilsCompanion = DisposableHelper.DISPOSED;
            disposable.dispose();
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
            try {
                if (this.IsEnabledMessage.test(t)) {
                    this.FlutterError.onSuccess(t);
                } else {
                    this.FlutterError.onComplete();
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.onError(th);
            }
        }

        @Override // io.reactivex.SingleObserver
        public final void onError(Throwable th) {
            this.FlutterError.onError(th);
        }

        public static int ColorUtils() {
            int i = IsEnabledMessageCompanion;
            int i2 = i % 6303827;
            IsEnabledMessageCompanion = i + 1;
            if (i2 != 0) {
                return ColorUtils;
            }
            int iMyUid = Process.myUid();
            ColorUtils = iMyUid;
            return iMyUid;
        }
    }
}
