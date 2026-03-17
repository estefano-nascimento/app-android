package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableConcatArray<T> extends Flowable<T> {
    final boolean ColorUtils;
    final Publisher<? extends T>[] FlutterError;

    public FlowableConcatArray(Publisher<? extends T>[] publisherArr, boolean z) {
        this.FlutterError = publisherArr;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        ConcatArraySubscriber concatArraySubscriber = new ConcatArraySubscriber(this.FlutterError, this.ColorUtils, subscriber);
        subscriber.onSubscribe(concatArraySubscriber);
        concatArraySubscriber.onComplete();
    }

    static final class ConcatArraySubscriber<T> extends SubscriptionArbiter implements FlowableSubscriber<T> {
        List<Throwable> ColorUtils;
        int ColorUtilsCompanion;
        final boolean FlutterError;
        final Subscriber<? super T> IsEnabledMessage;
        long IsEnabledMessageCompanion;
        final AtomicInteger ToggleMessage;
        final Publisher<? extends T>[] WakelockPlusApiCompanion;

        ConcatArraySubscriber(Publisher<? extends T>[] publisherArr, boolean z, Subscriber<? super T> subscriber) {
            super(false);
            this.IsEnabledMessage = subscriber;
            this.WakelockPlusApiCompanion = publisherArr;
            this.FlutterError = z;
            this.ToggleMessage = new AtomicInteger();
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            ColorUtils(subscription);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.IsEnabledMessageCompanion++;
            this.IsEnabledMessage.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (this.FlutterError) {
                List arrayList = this.ColorUtils;
                if (arrayList == null) {
                    arrayList = new ArrayList((this.WakelockPlusApiCompanion.length - this.ColorUtilsCompanion) + 1);
                    this.ColorUtils = arrayList;
                }
                arrayList.add(th);
                onComplete();
                return;
            }
            this.IsEnabledMessage.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (this.ToggleMessage.getAndIncrement() == 0) {
                Publisher<? extends T>[] publisherArr = this.WakelockPlusApiCompanion;
                int length = publisherArr.length;
                int i = this.ColorUtilsCompanion;
                while (i != length) {
                    Publisher<? extends T> publisher = publisherArr[i];
                    if (publisher == null) {
                        NullPointerException nullPointerException = new NullPointerException("A Publisher entry is null");
                        if (this.FlutterError) {
                            List arrayList = this.ColorUtils;
                            if (arrayList == null) {
                                arrayList = new ArrayList((length - i) + 1);
                                this.ColorUtils = arrayList;
                            }
                            arrayList.add(nullPointerException);
                            i++;
                        } else {
                            this.IsEnabledMessage.onError(nullPointerException);
                            return;
                        }
                    } else {
                        long j = this.IsEnabledMessageCompanion;
                        if (j != 0) {
                            this.IsEnabledMessageCompanion = 0L;
                            ColorUtils(j);
                        }
                        publisher.subscribe(this);
                        i++;
                        this.ColorUtilsCompanion = i;
                        if (this.ToggleMessage.decrementAndGet() == 0) {
                            return;
                        }
                    }
                }
                List<Throwable> list = this.ColorUtils;
                if (list != null) {
                    if (list.size() == 1) {
                        this.IsEnabledMessage.onError(list.get(0));
                        return;
                    } else {
                        this.IsEnabledMessage.onError(new CompositeException(list));
                        return;
                    }
                }
                this.IsEnabledMessage.onComplete();
            }
        }
    }
}
