package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableRefCount<T> extends Flowable<T> {
    final long ColorUtils;
    final int ColorUtilsCompanion;
    final ConnectableFlowable<T> FlutterError;
    RefConnection IsEnabledMessage;
    final Scheduler IsEnabledMessageCompanion;
    final TimeUnit ToggleMessageCompanion;

    public FlowableRefCount(ConnectableFlowable<T> connectableFlowable) {
        this(connectableFlowable, TimeUnit.NANOSECONDS);
    }

    private FlowableRefCount(ConnectableFlowable<T> connectableFlowable, TimeUnit timeUnit) {
        this.FlutterError = connectableFlowable;
        this.ColorUtilsCompanion = 1;
        this.ColorUtils = 0L;
        this.ToggleMessageCompanion = timeUnit;
        this.IsEnabledMessageCompanion = null;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        RefConnection refConnection;
        boolean z;
        synchronized (this) {
            refConnection = this.IsEnabledMessage;
            if (refConnection == null) {
                refConnection = new RefConnection(this);
                this.IsEnabledMessage = refConnection;
            }
            long j = refConnection.IsEnabledMessage;
            if (j == 0 && refConnection.ColorUtilsCompanion != null) {
                refConnection.ColorUtilsCompanion.dispose();
            }
            long j2 = j + 1;
            refConnection.IsEnabledMessage = j2;
            if (refConnection.IsEnabledMessageCompanion || j2 != this.ColorUtilsCompanion) {
                z = false;
            } else {
                z = true;
                refConnection.IsEnabledMessageCompanion = true;
            }
        }
        this.FlutterError.subscribe((FlowableSubscriber) new RefCountSubscriber(subscriber, this, refConnection));
        if (z) {
            this.FlutterError.ColorUtils(refConnection);
        }
    }

    final void FlutterError(RefConnection refConnection) {
        synchronized (this) {
            RefConnection refConnection2 = this.IsEnabledMessage;
            if (refConnection2 != null && refConnection2 == refConnection) {
                this.IsEnabledMessage = null;
                if (refConnection.ColorUtilsCompanion != null) {
                    refConnection.ColorUtilsCompanion.dispose();
                }
            }
            long j = refConnection.IsEnabledMessage - 1;
            refConnection.IsEnabledMessage = j;
            if (j == 0) {
                ConnectableFlowable<T> connectableFlowable = this.FlutterError;
                if (connectableFlowable instanceof Disposable) {
                    ((Disposable) connectableFlowable).dispose();
                } else if (connectableFlowable instanceof ResettableConnectable) {
                    ((ResettableConnectable) connectableFlowable).FlutterError(refConnection.get());
                }
            }
        }
    }

    final void IsEnabledMessageCompanion(RefConnection refConnection) {
        synchronized (this) {
            if (refConnection.IsEnabledMessage == 0 && refConnection == this.IsEnabledMessage) {
                this.IsEnabledMessage = null;
                Disposable disposable = refConnection.get();
                DisposableHelper.IsEnabledMessage(refConnection);
                ConnectableFlowable<T> connectableFlowable = this.FlutterError;
                if (connectableFlowable instanceof Disposable) {
                    ((Disposable) connectableFlowable).dispose();
                } else if (connectableFlowable instanceof ResettableConnectable) {
                    if (disposable == null) {
                        refConnection.ColorUtils = true;
                    } else {
                        ((ResettableConnectable) connectableFlowable).FlutterError(disposable);
                    }
                }
            }
        }
    }

    static final class RefConnection extends AtomicReference<Disposable> implements Runnable, Consumer<Disposable> {
        boolean ColorUtils;
        Disposable ColorUtilsCompanion;
        final FlowableRefCount<?> FlutterError;
        long IsEnabledMessage;
        boolean IsEnabledMessageCompanion;

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Disposable disposable) throws Exception {
            Disposable disposable2 = disposable;
            DisposableHelper.ColorUtilsCompanion(this, disposable2);
            synchronized (this.FlutterError) {
                if (this.ColorUtils) {
                    ((ResettableConnectable) this.FlutterError.FlutterError).FlutterError(disposable2);
                }
            }
        }

        RefConnection(FlowableRefCount<?> flowableRefCount) {
            this.FlutterError = flowableRefCount;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.FlutterError.IsEnabledMessageCompanion(this);
        }
    }

    static final class RefCountSubscriber<T> extends AtomicBoolean implements FlowableSubscriber<T>, Subscription {
        final Subscriber<? super T> ColorUtils;
        Subscription ColorUtilsCompanion;
        final FlowableRefCount<T> FlutterError;
        final RefConnection IsEnabledMessageCompanion;

        RefCountSubscriber(Subscriber<? super T> subscriber, FlowableRefCount<T> flowableRefCount, RefConnection refConnection) {
            this.ColorUtils = subscriber;
            this.FlutterError = flowableRefCount;
            this.IsEnabledMessageCompanion = refConnection;
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            this.ColorUtils.onNext(t);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            if (compareAndSet(false, true)) {
                this.FlutterError.FlutterError(this.IsEnabledMessageCompanion);
                this.ColorUtils.onError(th);
            } else {
                RxJavaPlugins.IsEnabledMessageCompanion(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            if (compareAndSet(false, true)) {
                this.FlutterError.FlutterError(this.IsEnabledMessageCompanion);
                this.ColorUtils.onComplete();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            this.ColorUtilsCompanion.request(j);
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.ColorUtilsCompanion.cancel();
            if (compareAndSet(false, true)) {
                FlowableRefCount<T> flowableRefCount = this.FlutterError;
                RefConnection refConnection = this.IsEnabledMessageCompanion;
                synchronized (flowableRefCount) {
                    RefConnection refConnection2 = flowableRefCount.IsEnabledMessage;
                    if (refConnection2 == null || refConnection2 != refConnection) {
                        return;
                    }
                    long j = refConnection.IsEnabledMessage - 1;
                    refConnection.IsEnabledMessage = j;
                    if (j == 0 && refConnection.IsEnabledMessageCompanion) {
                        if (flowableRefCount.ColorUtils == 0) {
                            flowableRefCount.IsEnabledMessageCompanion(refConnection);
                            return;
                        }
                        SequentialDisposable sequentialDisposable = new SequentialDisposable();
                        refConnection.ColorUtilsCompanion = sequentialDisposable;
                        DisposableHelper.ColorUtilsCompanion(sequentialDisposable, flowableRefCount.IsEnabledMessageCompanion.scheduleDirect(refConnection, flowableRefCount.ColorUtils, flowableRefCount.ToggleMessageCompanion));
                    }
                }
            }
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ColorUtilsCompanion, subscription)) {
                this.ColorUtilsCompanion = subscription;
                this.ColorUtils.onSubscribe(this);
            }
        }
    }
}
