package io.reactivex.internal.operators.observable;

import io.reactivex.Notification;
import io.reactivex.ObservableSource;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.observers.DisposableObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingObservableNext<T> implements Iterable<T> {
    final ObservableSource<T> FlutterError;

    public BlockingObservableNext(ObservableSource<T> observableSource) {
        this.FlutterError = observableSource;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return new NextIterator(this.FlutterError, new NextObserver());
    }

    static final class NextIterator<T> implements Iterator<T> {
        private Throwable ColorUtils;
        private final ObservableSource<T> ColorUtilsCompanion;
        private T FlutterError;
        private boolean IsEnabledMessage = true;
        private boolean IsEnabledMessageCompanion = true;
        private boolean WakelockPlusApi;
        private final NextObserver<T> WakelockPlusApiCompanion;

        NextIterator(ObservableSource<T> observableSource, NextObserver<T> nextObserver) {
            this.ColorUtilsCompanion = observableSource;
            this.WakelockPlusApiCompanion = nextObserver;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Throwable th = this.ColorUtils;
            if (th != null) {
                throw ExceptionHelper.ColorUtilsCompanion(th);
            }
            if (this.IsEnabledMessage) {
                return !this.IsEnabledMessageCompanion || ColorUtilsCompanion();
            }
            return false;
        }

        private boolean ColorUtilsCompanion() {
            if (!this.WakelockPlusApi) {
                this.WakelockPlusApi = true;
                this.WakelockPlusApiCompanion.ColorUtils.set(1);
                new ObservableMaterialize(this.ColorUtilsCompanion).subscribe(this.WakelockPlusApiCompanion);
            }
            try {
                NextObserver<T> nextObserver = this.WakelockPlusApiCompanion;
                nextObserver.ColorUtils.set(1);
                BlockingHelper.IsEnabledMessageCompanion();
                Notification<T> notificationTake = nextObserver.FlutterError.take();
                if (notificationTake.isOnNext()) {
                    this.IsEnabledMessageCompanion = false;
                    this.FlutterError = notificationTake.getValue();
                    return true;
                }
                this.IsEnabledMessage = false;
                if (notificationTake.isOnComplete()) {
                    return false;
                }
                Throwable error = notificationTake.getError();
                this.ColorUtils = error;
                throw ExceptionHelper.ColorUtilsCompanion(error);
            } catch (InterruptedException e) {
                this.WakelockPlusApiCompanion.dispose();
                this.ColorUtils = e;
                throw ExceptionHelper.ColorUtilsCompanion(e);
            }
        }

        @Override // java.util.Iterator
        public final T next() {
            Throwable th = this.ColorUtils;
            if (th != null) {
                throw ExceptionHelper.ColorUtilsCompanion(th);
            }
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements");
            }
            this.IsEnabledMessageCompanion = true;
            return this.FlutterError;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    static final class NextObserver<T> extends DisposableObserver<Notification<T>> {
        final BlockingQueue<Notification<T>> FlutterError = new ArrayBlockingQueue(1);
        final AtomicInteger ColorUtils = new AtomicInteger();

        @Override // io.reactivex.Observer
        public final void onComplete() {
        }

        NextObserver() {
        }

        @Override // io.reactivex.Observer
        public final /* synthetic */ void onNext(Object obj) {
            Notification<T> notification = (Notification) obj;
            if (this.ColorUtils.getAndSet(0) == 1 || !notification.isOnNext()) {
                while (!this.FlutterError.offer(notification)) {
                    Notification<T> notificationPoll = this.FlutterError.poll();
                    if (notificationPoll != null && !notificationPoll.isOnNext()) {
                        notification = notificationPoll;
                    }
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
