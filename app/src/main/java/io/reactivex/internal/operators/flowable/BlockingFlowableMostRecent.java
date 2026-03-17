package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.subscribers.DefaultSubscriber;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingFlowableMostRecent<T> implements Iterable<T> {
    final Flowable<T> IsEnabledMessage;
    final T IsEnabledMessageCompanion;

    public BlockingFlowableMostRecent(Flowable<T> flowable, T t) {
        this.IsEnabledMessage = flowable;
        this.IsEnabledMessageCompanion = t;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        MostRecentSubscriber mostRecentSubscriber = new MostRecentSubscriber(this.IsEnabledMessageCompanion);
        this.IsEnabledMessage.subscribe((FlowableSubscriber) mostRecentSubscriber);
        return new MostRecentSubscriber.Iterator();
    }

    static final class MostRecentSubscriber<T> extends DefaultSubscriber<T> {
        volatile Object IsEnabledMessage;

        MostRecentSubscriber(T t) {
            this.IsEnabledMessage = NotificationLite.IsEnabledMessageCompanion(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            this.IsEnabledMessage = NotificationLite.ColorUtils();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.IsEnabledMessage = NotificationLite.IsEnabledMessageCompanion(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessage = NotificationLite.IsEnabledMessageCompanion(t);
        }

        final class Iterator implements java.util.Iterator<T> {
            private Object FlutterError;

            Iterator() {
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                this.FlutterError = MostRecentSubscriber.this.IsEnabledMessage;
                return !NotificationLite.FlutterError(r0);
            }

            @Override // java.util.Iterator
            public final T next() {
                try {
                    if (this.FlutterError == null) {
                        this.FlutterError = MostRecentSubscriber.this.IsEnabledMessage;
                    }
                    if (NotificationLite.FlutterError(this.FlutterError)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.ColorUtils(this.FlutterError)) {
                        throw ExceptionHelper.ColorUtilsCompanion(NotificationLite.IsEnabledMessage(this.FlutterError));
                    }
                    return (T) NotificationLite.ColorUtilsCompanion(this.FlutterError);
                } finally {
                    this.FlutterError = null;
                }
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }
    }
}
