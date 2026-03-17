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
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingFlowableNext<T> implements Iterable<T> {
    final Publisher<? extends T> IsEnabledMessage;

    public BlockingFlowableNext(Publisher<? extends T> publisher) {
        this.IsEnabledMessage = publisher;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        return new NextIterator(this.IsEnabledMessage, new NextSubscriber());
    }

    static final class NextIterator<T> implements Iterator<T> {
        private Throwable ColorUtils;
        private T ColorUtilsCompanion;
        private final Publisher<? extends T> IsEnabledMessage;
        private final NextSubscriber<T> ToggleMessage;
        private boolean ToggleMessageCompanion;
        private boolean IsEnabledMessageCompanion = true;
        private boolean FlutterError = true;

        NextIterator(Publisher<? extends T> publisher, NextSubscriber<T> nextSubscriber) {
            this.IsEnabledMessage = publisher;
            this.ToggleMessage = nextSubscriber;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            Throwable th = this.ColorUtils;
            if (th != null) {
                throw ExceptionHelper.ColorUtilsCompanion(th);
            }
            if (this.IsEnabledMessageCompanion) {
                return !this.FlutterError || ColorUtils();
            }
            return false;
        }

        private boolean ColorUtils() {
            try {
                if (!this.ToggleMessageCompanion) {
                    this.ToggleMessageCompanion = true;
                    this.ToggleMessage.ColorUtilsCompanion.set(1);
                    Flowable.fromPublisher(this.IsEnabledMessage).materialize().subscribe((FlowableSubscriber<? super Notification<T>>) this.ToggleMessage);
                }
                NextSubscriber<T> nextSubscriber = this.ToggleMessage;
                nextSubscriber.ColorUtilsCompanion.set(1);
                BlockingHelper.IsEnabledMessageCompanion();
                Notification<T> notificationTake = nextSubscriber.ColorUtils.take();
                if (notificationTake.isOnNext()) {
                    this.FlutterError = false;
                    this.ColorUtilsCompanion = notificationTake.getValue();
                    return true;
                }
                this.IsEnabledMessageCompanion = false;
                if (notificationTake.isOnComplete()) {
                    return false;
                }
                if (notificationTake.isOnError()) {
                    Throwable error = notificationTake.getError();
                    this.ColorUtils = error;
                    throw ExceptionHelper.ColorUtilsCompanion(error);
                }
                throw new IllegalStateException("Should not reach here");
            } catch (InterruptedException e) {
                this.ToggleMessage.dispose();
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
            this.FlutterError = true;
            return this.ColorUtilsCompanion;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Read only iterator");
        }
    }

    static final class NextSubscriber<T> extends DisposableSubscriber<Notification<T>> {
        final BlockingQueue<Notification<T>> ColorUtils = new ArrayBlockingQueue(1);
        final AtomicInteger ColorUtilsCompanion = new AtomicInteger();

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
        }

        NextSubscriber() {
        }

        @Override // org.reactivestreams.Subscriber
        public final /* synthetic */ void onNext(Object obj) {
            Notification<T> notification = (Notification) obj;
            if (this.ColorUtilsCompanion.getAndSet(0) == 1 || !notification.isOnNext()) {
                while (!this.ColorUtils.offer(notification)) {
                    Notification<T> notificationPoll = this.ColorUtils.poll();
                    if (notificationPoll != null && !notificationPoll.isOnNext()) {
                        notification = notificationPoll;
                    }
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }
    }
}
