package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableResumeNext extends Completable {
    final CompletableSource ColorUtils;
    final Function<? super Throwable, ? extends CompletableSource> IsEnabledMessageCompanion;

    public CompletableResumeNext(CompletableSource completableSource, Function<? super Throwable, ? extends CompletableSource> function) {
        this.ColorUtils = completableSource;
        this.IsEnabledMessageCompanion = function;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        ResumeNextObserver resumeNextObserver = new ResumeNextObserver(completableObserver, this.IsEnabledMessageCompanion);
        completableObserver.onSubscribe(resumeNextObserver);
        this.ColorUtils.subscribe(resumeNextObserver);
    }

    static final class ResumeNextObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {
        final Function<? super Throwable, ? extends CompletableSource> FlutterError;
        final CompletableObserver IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        ResumeNextObserver(CompletableObserver completableObserver, Function<? super Throwable, ? extends CompletableSource> function) {
            this.IsEnabledMessage = completableObserver;
            this.FlutterError = function;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this, disposable);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            this.IsEnabledMessage.onComplete();
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            if (this.IsEnabledMessageCompanion) {
                this.IsEnabledMessage.onError(th);
                return;
            }
            this.IsEnabledMessageCompanion = true;
            try {
                ((CompletableSource) ObjectHelper.ColorUtils(this.FlutterError.apply(th), "The errorMapper returned a null CompletableSource")).subscribe(this);
            } catch (Throwable th2) {
                Exceptions.ColorUtils(th2);
                this.IsEnabledMessage.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return DisposableHelper.FlutterError(get());
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            DisposableHelper.IsEnabledMessage(this);
        }
    }
}
