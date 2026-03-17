package androidx.view;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.view.LiveDataPublisher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001\u0014B\u001d\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u000e\u0010\n\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/lifecycle/LiveDataPublisher;", "T", "Lorg/reactivestreams/Publisher;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycle", "Landroidx/lifecycle/LiveData;", "liveData", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LiveData;)V", "Lorg/reactivestreams/Subscriber;", "subscriber", "", "subscribe", "(Lorg/reactivestreams/Subscriber;)V", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycle", "()Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "LiveDataSubscription"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class LiveDataPublisher<T> implements Publisher<T> {
    private final LifecycleOwner lifecycle;
    private final LiveData<T> liveData;

    public LiveDataPublisher(LifecycleOwner lifecycleOwner, LiveData<T> liveData) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
        Intrinsics.checkNotNullParameter(liveData, "");
        this.lifecycle = lifecycleOwner;
        this.liveData = liveData;
    }

    @Override // org.reactivestreams.Publisher
    public final void subscribe(Subscriber<? super T> subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "");
        subscriber.onSubscribe(new LiveDataSubscription(subscriber, this.lifecycle, this.liveData));
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u00022\n\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0003B-\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00018\u0001H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u00020\u00168\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u0004\u0018\u00018\u00018\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R \u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010'R\"\u0010(\u001a\u00020\u00168\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010\u0018\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\"\u0010+\u001a\u00020\u00128\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u0010\u0015R\"\u0010\u0005\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u00102"}, d2 = {"Landroidx/lifecycle/LiveDataPublisher$LiveDataSubscription;", "T", "Lorg/reactivestreams/Subscription;", "Landroidx/lifecycle/Observer;", "Lorg/reactivestreams/Subscriber;", "subscriber", "Landroidx/lifecycle/LifecycleOwner;", "lifecycle", "Landroidx/lifecycle/LiveData;", "liveData", "<init>", "(Lorg/reactivestreams/Subscriber;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/LiveData;)V", "", "cancel", "()V", "value", "onChanged", "(Ljava/lang/Object;)V", "", "n", "request", "(J)V", "", "canceled", "Z", "getCanceled", "()Z", "setCanceled", "(Z)V", "latest", "Ljava/lang/Object;", "getLatest", "()Ljava/lang/Object;", "setLatest", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycle", "()Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/LiveData;", "getLiveData", "()Landroidx/lifecycle/LiveData;", "observing", "getObserving", "setObserving", "requested", "J", "getRequested", "()J", "setRequested", "Lorg/reactivestreams/Subscriber;", "getSubscriber", "()Lorg/reactivestreams/Subscriber;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class LiveDataSubscription<T> implements Subscription, Observer<T> {
        private volatile boolean canceled;
        private T latest;
        private final LifecycleOwner lifecycle;
        private final LiveData<T> liveData;
        private boolean observing;
        private long requested;
        private final Subscriber<? super T> subscriber;

        public LiveDataSubscription(Subscriber<? super T> subscriber, LifecycleOwner lifecycleOwner, LiveData<T> liveData) {
            Intrinsics.checkNotNullParameter(subscriber, "");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "");
            Intrinsics.checkNotNullParameter(liveData, "");
            this.subscriber = subscriber;
            this.lifecycle = lifecycleOwner;
            this.liveData = liveData;
        }

        @Override // androidx.view.Observer
        public final void onChanged(T value) {
            if (this.canceled) {
                return;
            }
            if (this.requested <= 0) {
                this.latest = value;
                return;
            }
            this.latest = null;
            this.subscriber.onNext(value);
            long j = this.requested;
            if (j != Long.MAX_VALUE) {
                this.requested = j - 1;
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(final long n) {
            if (this.canceled) {
                return;
            }
            ArchTaskExecutor archTaskExecutorFlutterError = ArchTaskExecutor.FlutterError();
            Runnable runnable = new Runnable() { // from class: androidx.lifecycle.LiveDataPublisher$LiveDataSubscription$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    LiveDataPublisher.LiveDataSubscription.request$lambda$0(this.f$0, n);
                }
            };
            if (archTaskExecutorFlutterError.IsEnabledMessage()) {
                runnable.run();
            } else {
                archTaskExecutorFlutterError.ColorUtilsCompanion(runnable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void request$lambda$0(LiveDataSubscription liveDataSubscription, long j) {
            Intrinsics.checkNotNullParameter(liveDataSubscription, "");
            if (liveDataSubscription.canceled) {
                return;
            }
            if (j <= 0) {
                liveDataSubscription.canceled = true;
                if (liveDataSubscription.observing) {
                    liveDataSubscription.liveData.removeObserver(liveDataSubscription);
                    liveDataSubscription.observing = false;
                }
                liveDataSubscription.latest = null;
                liveDataSubscription.subscriber.onError(new IllegalArgumentException("Non-positive request"));
                return;
            }
            long j2 = liveDataSubscription.requested;
            long j3 = j + j2;
            if (j3 < j2) {
                j3 = Long.MAX_VALUE;
            }
            liveDataSubscription.requested = j3;
            if (!liveDataSubscription.observing) {
                liveDataSubscription.observing = true;
                liveDataSubscription.liveData.observe(liveDataSubscription.lifecycle, liveDataSubscription);
                return;
            }
            T t = liveDataSubscription.latest;
            if (t != null) {
                liveDataSubscription.onChanged(t);
                liveDataSubscription.latest = null;
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.canceled) {
                return;
            }
            this.canceled = true;
            ArchTaskExecutor archTaskExecutorFlutterError = ArchTaskExecutor.FlutterError();
            Runnable runnable = new Runnable() { // from class: androidx.lifecycle.LiveDataPublisher$LiveDataSubscription$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LiveDataPublisher.LiveDataSubscription.cancel$lambda$1(this.f$0);
                }
            };
            if (archTaskExecutorFlutterError.IsEnabledMessage()) {
                runnable.run();
            } else {
                archTaskExecutorFlutterError.ColorUtilsCompanion(runnable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void cancel$lambda$1(LiveDataSubscription liveDataSubscription) {
            Intrinsics.checkNotNullParameter(liveDataSubscription, "");
            if (liveDataSubscription.observing) {
                liveDataSubscription.liveData.removeObserver(liveDataSubscription);
                liveDataSubscription.observing = false;
            }
            liveDataSubscription.latest = null;
        }

        public final void setRequested(long j) {
            this.requested = j;
        }

        public final void setObserving(boolean z) {
            this.observing = z;
        }

        public final void setLatest(T t) {
            this.latest = t;
        }

        public final void setCanceled(boolean z) {
            this.canceled = z;
        }

        public final Subscriber<? super T> getSubscriber() {
            return this.subscriber;
        }

        public final long getRequested() {
            return this.requested;
        }

        public final boolean getObserving() {
            return this.observing;
        }

        public final LiveData<T> getLiveData() {
            return this.liveData;
        }

        public final LifecycleOwner getLifecycle() {
            return this.lifecycle;
        }

        public final T getLatest() {
            return this.latest;
        }

        public final boolean getCanceled() {
            return this.canceled;
        }
    }

    public final LiveData<T> getLiveData() {
        return this.liveData;
    }

    public final LifecycleOwner getLifecycle() {
        return this.lifecycle;
    }
}
