package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class CompletableConcatIterable extends Completable {
    final Iterable<? extends CompletableSource> IsEnabledMessageCompanion;

    public CompletableConcatIterable(Iterable<? extends CompletableSource> iterable) {
        this.IsEnabledMessageCompanion = iterable;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        try {
            ConcatInnerObserver concatInnerObserver = new ConcatInnerObserver(completableObserver, (Iterator) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.iterator(), "The iterator returned is null"));
            completableObserver.onSubscribe(concatInnerObserver.IsEnabledMessageCompanion);
            concatInnerObserver.ColorUtilsCompanion();
        } catch (Throwable th) {
            Exceptions.ColorUtils(th);
            EmptyDisposable.IsEnabledMessageCompanion(th, completableObserver);
        }
    }

    static final class ConcatInnerObserver extends AtomicInteger implements CompletableObserver {
        final CompletableObserver ColorUtilsCompanion;
        final Iterator<? extends CompletableSource> IsEnabledMessage;
        final SequentialDisposable IsEnabledMessageCompanion = new SequentialDisposable();

        ConcatInnerObserver(CompletableObserver completableObserver, Iterator<? extends CompletableSource> it) {
            this.ColorUtilsCompanion = completableObserver;
            this.IsEnabledMessage = it;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion.onError(th);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            ColorUtilsCompanion();
        }

        final void ColorUtilsCompanion() {
            if (!this.IsEnabledMessageCompanion.isDisposed() && getAndIncrement() == 0) {
                Iterator<? extends CompletableSource> it = this.IsEnabledMessage;
                while (!this.IsEnabledMessageCompanion.isDisposed()) {
                    try {
                        if (!it.hasNext()) {
                            this.ColorUtilsCompanion.onComplete();
                            return;
                        }
                        try {
                            ((CompletableSource) ObjectHelper.ColorUtils(it.next(), "The CompletableSource returned is null")).subscribe(this);
                            if (decrementAndGet() == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            this.ColorUtilsCompanion.onError(th);
                            return;
                        }
                    } catch (Throwable th2) {
                        Exceptions.ColorUtils(th2);
                        this.ColorUtilsCompanion.onError(th2);
                        return;
                    }
                }
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.ColorUtilsCompanion(this.IsEnabledMessageCompanion, disposable);
        }
    }
}
