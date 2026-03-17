package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingObservableLatest<T> implements Iterable<T> {
    final ObservableSource<T> ColorUtils;

    public BlockingObservableLatest(ObservableSource<T> observableSource) {
        this.ColorUtils = observableSource;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        BlockingObservableLatestIterator blockingObservableLatestIterator = new BlockingObservableLatestIterator();
        Observable.wrap(this.ColorUtils).materialize().subscribe(blockingObservableLatestIterator);
        return blockingObservableLatestIterator;
    }

    static final class BlockingObservableLatestIterator<T> extends DisposableObserver<Notification<T>> implements Iterator<T> {
        Notification<T> IsEnabledMessageCompanion;
        final Semaphore FlutterError = new Semaphore(0);
        final AtomicReference<Notification<T>> ColorUtils = new AtomicReference<>();

        @Override // io.reactivex.Observer
        public final void onComplete() {
        }

        BlockingObservableLatestIterator() {
        }

        @Override // io.reactivex.Observer
        public final /* synthetic */ void onNext(Object obj) {
            if (this.ColorUtils.getAndSet((Notification) obj) == null) {
                this.FlutterError.release();
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Notification<T> notification = this.IsEnabledMessageCompanion;
            if (notification != null && notification.isOnError()) {
                throw ExceptionHelper.ColorUtilsCompanion(this.IsEnabledMessageCompanion.getError());
            }
            if (this.IsEnabledMessageCompanion == null) {
                try {
                    BlockingHelper.IsEnabledMessageCompanion();
                    this.FlutterError.acquire();
                    Notification<T> andSet = this.ColorUtils.getAndSet(null);
                    this.IsEnabledMessageCompanion = andSet;
                    if (andSet.isOnError()) {
                        throw ExceptionHelper.ColorUtilsCompanion(andSet.getError());
                    }
                } catch (InterruptedException e) {
                    dispose();
                    this.IsEnabledMessageCompanion = Notification.createOnError(e);
                    throw ExceptionHelper.ColorUtilsCompanion(e);
                }
            }
            return this.IsEnabledMessageCompanion.isOnNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (hasNext()) {
                T value = this.IsEnabledMessageCompanion.getValue();
                this.IsEnabledMessageCompanion = null;
                return value;
            }
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Read-only iterator.");
        }
    }
}
