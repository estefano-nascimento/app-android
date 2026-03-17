package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;

/* JADX INFO: loaded from: classes11.dex */
public final class MaybeDoOnTerminate<T> extends Maybe<T> {
    final Action IsEnabledMessage;
    final MaybeSource<T> IsEnabledMessageCompanion;

    public MaybeDoOnTerminate(MaybeSource<T> maybeSource, Action action) {
        this.IsEnabledMessageCompanion = maybeSource;
        this.IsEnabledMessage = action;
    }

    @Override // io.reactivex.Maybe
    public final void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.IsEnabledMessageCompanion.subscribe(new DoOnTerminate(maybeObserver));
    }

    final class DoOnTerminate implements MaybeObserver<T> {
        final MaybeObserver<? super T> FlutterError;

        DoOnTerminate(MaybeObserver<? super T> maybeObserver) {
            this.FlutterError = maybeObserver;
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSubscribe(Disposable disposable) {
            this.FlutterError.onSubscribe(disposable);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onSuccess(T t) {
            try {
                MaybeDoOnTerminate.this.IsEnabledMessage.run();
                this.FlutterError.onSuccess(t);
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.onError(th);
            }
        }

        @Override // io.reactivex.MaybeObserver
        public final void onError(Throwable th) {
            try {
                MaybeDoOnTerminate.this.IsEnabledMessage.run();
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                th = new CompositeException(th, th2);
            }
            this.FlutterError.onError(th);
        }

        @Override // io.reactivex.MaybeObserver
        public final void onComplete() {
            try {
                MaybeDoOnTerminate.this.IsEnabledMessage.run();
                this.FlutterError.onComplete();
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                this.FlutterError.onError(th);
            }
        }
    }
}
