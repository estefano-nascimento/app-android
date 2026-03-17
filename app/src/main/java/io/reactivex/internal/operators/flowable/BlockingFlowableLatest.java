package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Notification;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subscribers.DisposableSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingFlowableLatest<T> implements Iterable<T> {
    final Publisher<? extends T> ColorUtils;

    public BlockingFlowableLatest(Publisher<? extends T> publisher) {
        this.ColorUtils = publisher;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        LatestSubscriberIterator latestSubscriberIterator = new LatestSubscriberIterator();
        Flowable.fromPublisher(this.ColorUtils).materialize().subscribe((FlowableSubscriber<? super Notification<T>>) latestSubscriberIterator);
        return latestSubscriberIterator;
    }

    static final class LatestSubscriberIterator<T> extends DisposableSubscriber<Notification<T>> implements Iterator<T> {
        Notification<T> FlutterError;
        final Semaphore ColorUtilsCompanion = new Semaphore(0);
        final AtomicReference<Notification<T>> IsEnabledMessage = new AtomicReference<>();

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        LatestSubscriberIterator() {
        }

        @Override // org.reactivestreams.Subscriber
        public final /* synthetic */ void onNext(Object obj) {
            if (this.IsEnabledMessage.getAndSet((Notification) obj) == null) {
                this.ColorUtilsCompanion.release();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Notification<T> notification = this.FlutterError;
            if (notification != null && notification.isOnError()) {
                throw ExceptionHelper.ColorUtilsCompanion(this.FlutterError.getError());
            }
            Notification<T> notification2 = this.FlutterError;
            if ((notification2 == null || notification2.isOnNext()) && this.FlutterError == null) {
                try {
                    BlockingHelper.IsEnabledMessageCompanion();
                    this.ColorUtilsCompanion.acquire();
                    Notification<T> andSet = this.IsEnabledMessage.getAndSet(null);
                    this.FlutterError = andSet;
                    if (andSet.isOnError()) {
                        throw ExceptionHelper.ColorUtilsCompanion(andSet.getError());
                    }
                } catch (InterruptedException e) {
                    dispose();
                    this.FlutterError = Notification.createOnError(e);
                    throw ExceptionHelper.ColorUtilsCompanion(e);
                }
            }
            return this.FlutterError.isOnNext();
        }

        @Override // java.util.Iterator
        public final T next() {
            if (hasNext() && this.FlutterError.isOnNext()) {
                T value = this.FlutterError.getValue();
                this.FlutterError = null;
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
