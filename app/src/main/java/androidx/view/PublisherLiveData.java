package androidx.view;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.view.PublisherLiveData;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0012B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\n\u0010\tR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR'\u0010\u000e\u001a\u0012\u0012\u000e\u0012\f0\rR\b\u0012\u0004\u0012\u00028\u00000\u00000\f8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/lifecycle/PublisherLiveData;", "T", "Landroidx/lifecycle/LiveData;", "Lorg/reactivestreams/Publisher;", "publisher", "<init>", "(Lorg/reactivestreams/Publisher;)V", "", "onActive", "()V", "onInactive", "Lorg/reactivestreams/Publisher;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/lifecycle/PublisherLiveData$LiveDataSubscriber;", "subscriber", "Ljava/util/concurrent/atomic/AtomicReference;", "getSubscriber", "()Ljava/util/concurrent/atomic/AtomicReference;", "LiveDataSubscriber"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class PublisherLiveData<T> extends LiveData<T> {
    private final Publisher<T> publisher;
    private final AtomicReference<PublisherLiveData<T>.LiveDataSubscriber> subscriber;

    public PublisherLiveData(Publisher<T> publisher) {
        Intrinsics.checkNotNullParameter(publisher, "");
        this.publisher = publisher;
        this.subscriber = new AtomicReference<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.view.LiveData
    public final void onActive() {
        super.onActive();
        PublisherLiveData<T>.LiveDataSubscriber liveDataSubscriber = new LiveDataSubscriber();
        this.subscriber.set(liveDataSubscriber);
        this.publisher.subscribe(liveDataSubscriber);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.view.LiveData
    public final void onInactive() {
        super.onInactive();
        PublisherLiveData<T>.LiveDataSubscriber andSet = this.subscriber.getAndSet(null);
        if (andSet != null) {
            andSet.cancelSubscription();
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\t\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/lifecycle/PublisherLiveData$LiveDataSubscriber;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lorg/reactivestreams/Subscription;", "Lorg/reactivestreams/Subscriber;", "<init>", "(Landroidx/lifecycle/PublisherLiveData;)V", "", "cancelSubscription", "()V", "onComplete", "", "ex", "onError", "(Ljava/lang/Throwable;)V", "item", "onNext", "(Ljava/lang/Object;)V", "s", "onSubscribe", "(Lorg/reactivestreams/Subscription;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class LiveDataSubscriber extends AtomicReference<Subscription> implements Subscriber<T> {
        public LiveDataSubscriber() {
        }

        @Override // org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription s) {
            Intrinsics.checkNotNullParameter(s, "");
            if (compareAndSet(null, s)) {
                s.request(Long.MAX_VALUE);
            } else {
                s.cancel();
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T item) {
            PublisherLiveData.this.postValue(item);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(final Throwable ex) {
            Intrinsics.checkNotNullParameter(ex, "");
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(PublisherLiveData.this.getSubscriber(), this, null);
            ArchTaskExecutor archTaskExecutorFlutterError = ArchTaskExecutor.FlutterError();
            Runnable runnable = new Runnable() { // from class: androidx.lifecycle.PublisherLiveData$LiveDataSubscriber$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PublisherLiveData.LiveDataSubscriber.onError$lambda$0(ex);
                }
            };
            if (archTaskExecutorFlutterError.IsEnabledMessage()) {
                runnable.run();
            } else {
                archTaskExecutorFlutterError.ColorUtilsCompanion(runnable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onError$lambda$0(Throwable th) {
            Intrinsics.checkNotNullParameter(th, "");
            throw new RuntimeException("LiveData does not handle errors. Errors from publishers should be handled upstream and propagated as state", th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(PublisherLiveData.this.getSubscriber(), this, null);
        }

        public final void cancelSubscription() {
            Subscription subscription = get();
            if (subscription != null) {
                subscription.cancel();
            }
        }
    }

    public final AtomicReference<PublisherLiveData<T>.LiveDataSubscriber> getSubscriber() {
        return this.subscriber;
    }
}
