package io.reactivex.internal.operators.observable;

import com.google.android.gms.analytics.ecommerce.ProductAction;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingObservableIterable<T> implements Iterable<T> {
    final int FlutterError;
    final ObservableSource<? extends T> IsEnabledMessageCompanion;

    public BlockingObservableIterable(ObservableSource<? extends T> observableSource, int i) {
        this.IsEnabledMessageCompanion = observableSource;
        this.FlutterError = i;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        BlockingObservableIterator blockingObservableIterator = new BlockingObservableIterator(this.FlutterError);
        this.IsEnabledMessageCompanion.subscribe(blockingObservableIterator);
        return blockingObservableIterator;
    }

    static final class BlockingObservableIterator<T> extends AtomicReference<Disposable> implements Observer<T>, Iterator<T>, Disposable {
        volatile boolean ColorUtils;
        Throwable ColorUtilsCompanion;
        final Lock FlutterError;
        final Condition IsEnabledMessage;
        final SpscLinkedArrayQueue<T> IsEnabledMessageCompanion;

        BlockingObservableIterator(int i) {
            this.IsEnabledMessageCompanion = new SpscLinkedArrayQueue<>(i);
            ReentrantLock reentrantLock = new ReentrantLock();
            this.FlutterError = reentrantLock;
            this.IsEnabledMessage = reentrantLock.newCondition();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            while (true) {
                boolean z = this.ColorUtils;
                boolean zIsEmpty = this.IsEnabledMessageCompanion.isEmpty();
                if (z) {
                    Throwable th = this.ColorUtilsCompanion;
                    if (th != null) {
                        throw ExceptionHelper.ColorUtilsCompanion(th);
                    }
                    if (zIsEmpty) {
                        return false;
                    }
                }
                if (!zIsEmpty) {
                    return true;
                }
                try {
                    BlockingHelper.IsEnabledMessageCompanion();
                    this.FlutterError.lock();
                    while (!this.ColorUtils && this.IsEnabledMessageCompanion.isEmpty()) {
                        try {
                            this.IsEnabledMessage.await();
                        } finally {
                        }
                    }
                    this.FlutterError.unlock();
                } catch (InterruptedException e) {
                    DisposableHelper.IsEnabledMessage(this);
                    FlutterError();
                    throw ExceptionHelper.ColorUtilsCompanion(e);
                }
            }
        }

        @Override // java.util.Iterator
        public final T next() {
            if (hasNext()) {
                return this.IsEnabledMessageCompanion.poll();
            }
            throw new NoSuchElementException();
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            DisposableHelper.IsEnabledMessage(this, disposable);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion.offer(t);
            FlutterError();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.ColorUtilsCompanion = th;
            this.ColorUtils = true;
            FlutterError();
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.ColorUtils = true;
            FlutterError();
        }

        private void FlutterError() {
            this.FlutterError.lock();
            try {
                this.IsEnabledMessage.signalAll();
            } finally {
                this.FlutterError.unlock();
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException(ProductAction.ACTION_REMOVE);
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
}
