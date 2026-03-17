package io.reactivex.internal.operators.observable;

import io.reactivex.ObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observers.DefaultObserver;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes11.dex */
public final class BlockingObservableMostRecent<T> implements Iterable<T> {
    final T FlutterError;
    final ObservableSource<T> IsEnabledMessage;

    public BlockingObservableMostRecent(ObservableSource<T> observableSource, T t) {
        this.IsEnabledMessage = observableSource;
        this.FlutterError = t;
    }

    @Override // java.lang.Iterable
    public final Iterator<T> iterator() {
        MostRecentObserver mostRecentObserver = new MostRecentObserver(this.FlutterError);
        this.IsEnabledMessage.subscribe(mostRecentObserver);
        return new MostRecentObserver.Iterator();
    }

    static final class MostRecentObserver<T> extends DefaultObserver<T> {
        volatile Object FlutterError;

        MostRecentObserver(T t) {
            this.FlutterError = NotificationLite.IsEnabledMessageCompanion(t);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.FlutterError = NotificationLite.ColorUtils();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            this.FlutterError = NotificationLite.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            this.FlutterError = NotificationLite.IsEnabledMessageCompanion(t);
        }

        final class Iterator implements java.util.Iterator<T> {
            private Object ColorUtils;

            Iterator() {
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                this.ColorUtils = MostRecentObserver.this.FlutterError;
                return !NotificationLite.FlutterError(r0);
            }

            @Override // java.util.Iterator
            public final T next() {
                try {
                    if (this.ColorUtils == null) {
                        this.ColorUtils = MostRecentObserver.this.FlutterError;
                    }
                    if (NotificationLite.FlutterError(this.ColorUtils)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.ColorUtils(this.ColorUtils)) {
                        throw ExceptionHelper.ColorUtilsCompanion(NotificationLite.IsEnabledMessage(this.ColorUtils));
                    }
                    return (T) NotificationLite.ColorUtilsCompanion(this.ColorUtils);
                } finally {
                    this.ColorUtils = null;
                }
            }

            @Override // java.util.Iterator
            public final void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }
    }
}
