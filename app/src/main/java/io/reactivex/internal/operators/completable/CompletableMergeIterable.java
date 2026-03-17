package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class CompletableMergeIterable extends Completable {
    final Iterable<? extends CompletableSource> IsEnabledMessageCompanion;

    public CompletableMergeIterable(Iterable<? extends CompletableSource> iterable) {
        this.IsEnabledMessageCompanion = iterable;
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(CompletableObserver completableObserver) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        completableObserver.onSubscribe(compositeDisposable);
        try {
            Iterator it = (Iterator) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.iterator(), "The source iterator returned is null");
            AtomicInteger atomicInteger = new AtomicInteger(1);
            MergeCompletableObserver mergeCompletableObserver = new MergeCompletableObserver(completableObserver, compositeDisposable, atomicInteger);
            while (!compositeDisposable.isDisposed()) {
                try {
                    if (it.hasNext()) {
                        if (compositeDisposable.isDisposed()) {
                            return;
                        }
                        try {
                            CompletableSource completableSource = (CompletableSource) ObjectHelper.ColorUtils(it.next(), "The iterator returned a null CompletableSource");
                            if (compositeDisposable.isDisposed()) {
                                return;
                            }
                            atomicInteger.getAndIncrement();
                            completableSource.subscribe(mergeCompletableObserver);
                        } catch (Throwable th) {
                            Exceptions.ColorUtils(th);
                            compositeDisposable.dispose();
                            mergeCompletableObserver.onError(th);
                            return;
                        }
                    } else {
                        mergeCompletableObserver.onComplete();
                        return;
                    }
                } catch (Throwable th2) {
                    Exceptions.ColorUtils(th2);
                    compositeDisposable.dispose();
                    mergeCompletableObserver.onError(th2);
                    return;
                }
            }
        } catch (Throwable th3) {
            Exceptions.ColorUtils(th3);
            completableObserver.onError(th3);
        }
    }

    static final class MergeCompletableObserver extends AtomicBoolean implements CompletableObserver {
        final CompletableObserver ColorUtilsCompanion;
        final AtomicInteger IsEnabledMessage;
        final CompositeDisposable IsEnabledMessageCompanion;

        MergeCompletableObserver(CompletableObserver completableObserver, CompositeDisposable compositeDisposable, AtomicInteger atomicInteger) {
            this.ColorUtilsCompanion = completableObserver;
            this.IsEnabledMessageCompanion = compositeDisposable;
            this.IsEnabledMessage = atomicInteger;
        }

        @Override // io.reactivex.CompletableObserver
        public final void onSubscribe(Disposable disposable) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(disposable);
        }

        @Override // io.reactivex.CompletableObserver
        public final void onError(Throwable th) {
            this.IsEnabledMessageCompanion.dispose();
            if (compareAndSet(false, true)) {
                this.ColorUtilsCompanion.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // io.reactivex.CompletableObserver
        public final void onComplete() {
            if (this.IsEnabledMessage.decrementAndGet() == 0 && compareAndSet(false, true)) {
                this.ColorUtilsCompanion.onComplete();
            }
        }
    }
}
