package io.reactivex.internal.operators.flowable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.MpscLinkedQueue;
import io.reactivex.internal.subscribers.QueueDrainSubscriber;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.QueueDrainHelper;
import io.reactivex.subscribers.SerializedSubscriber;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes5.dex */
public final class FlowableBufferTimed<T, U extends Collection<? super T>> extends AbstractFlowableWithUpstream<T, U> {
    final boolean ColorUtils;
    final Callable<U> ColorUtilsCompanion;
    final int FlutterError;
    final Scheduler IsEnabledMessage;
    final long Messages_gKt;
    final TimeUnit ToggleMessageCompanion;
    final long WakelockPlusApiCompanion;

    public FlowableBufferTimed(Flowable<T> flowable, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, Callable<U> callable, int i, boolean z) {
        super(flowable);
        this.WakelockPlusApiCompanion = j;
        this.Messages_gKt = j2;
        this.ToggleMessageCompanion = timeUnit;
        this.IsEnabledMessage = scheduler;
        this.ColorUtilsCompanion = callable;
        this.FlutterError = i;
        this.ColorUtils = z;
    }

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super U> subscriber) {
        if (this.WakelockPlusApiCompanion == this.Messages_gKt && this.FlutterError == Integer.MAX_VALUE) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new BufferExactUnboundedSubscriber(new SerializedSubscriber(subscriber), this.ColorUtilsCompanion, this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, this.IsEnabledMessage));
            return;
        }
        Scheduler.Worker workerCreateWorker = this.IsEnabledMessage.createWorker();
        if (this.WakelockPlusApiCompanion == this.Messages_gKt) {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new BufferExactBoundedSubscriber(new SerializedSubscriber(subscriber), this.ColorUtilsCompanion, this.WakelockPlusApiCompanion, this.ToggleMessageCompanion, this.FlutterError, this.ColorUtils, workerCreateWorker));
        } else {
            this.IsEnabledMessageCompanion.subscribe((FlowableSubscriber) new BufferSkipBoundedSubscriber(new SerializedSubscriber(subscriber), this.ColorUtilsCompanion, this.WakelockPlusApiCompanion, this.Messages_gKt, this.ToggleMessageCompanion, workerCreateWorker));
        }
    }

    static final class BufferExactUnboundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable, Disposable {
        U ColorUtils;
        final Scheduler ColorUtilsCompanion;
        final Callable<U> FlutterError;
        final AtomicReference<Disposable> IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        Subscription ToggleMessage;
        final TimeUnit WakelockPlusApiCompanion;

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        public final /* synthetic */ boolean ColorUtilsCompanion(Subscriber subscriber, Object obj) {
            this.ICustomTabsCallback.onNext((Collection) obj);
            return true;
        }

        BufferExactUnboundedSubscriber(Subscriber<? super U> subscriber, Callable<U> callable, long j, TimeUnit timeUnit, Scheduler scheduler) {
            super(subscriber, new MpscLinkedQueue());
            this.IsEnabledMessage = new AtomicReference<>();
            this.FlutterError = callable;
            this.IsEnabledMessageCompanion = j;
            this.WakelockPlusApiCompanion = timeUnit;
            this.ColorUtilsCompanion = scheduler;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessage, subscription)) {
                this.ToggleMessage = subscription;
                try {
                    this.ColorUtils = (U) ObjectHelper.ColorUtils(this.FlutterError.call(), "The supplied buffer is null");
                    this.ICustomTabsCallback.onSubscribe(this);
                    if (this.WakelockPlusApiCodec) {
                        return;
                    }
                    subscription.request(Long.MAX_VALUE);
                    Scheduler scheduler = this.ColorUtilsCompanion;
                    long j = this.IsEnabledMessageCompanion;
                    Disposable disposableSchedulePeriodicallyDirect = scheduler.schedulePeriodicallyDirect(this, j, j, this.WakelockPlusApiCompanion);
                    if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, null, disposableSchedulePeriodicallyDirect)) {
                        return;
                    }
                    disposableSchedulePeriodicallyDirect.dispose();
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    cancel();
                    EmptySubscription.ColorUtils(th, this.ICustomTabsCallback);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            synchronized (this) {
                U u = this.ColorUtils;
                if (u != null) {
                    u.add(t);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessage);
            synchronized (this) {
                this.ColorUtils = null;
            }
            this.ICustomTabsCallback.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessage);
            synchronized (this) {
                U u = this.ColorUtils;
                if (u == null) {
                    return;
                }
                this.ColorUtils = null;
                this._BOUNDARY.offer(u);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                    QueueDrainHelper.ColorUtils(this._BOUNDARY, this.ICustomTabsCallback, false, null, this);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.WakelockPlusApiCodec = true;
            this.ToggleMessage.cancel();
            DisposableHelper.IsEnabledMessage(this.IsEnabledMessage);
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                U u = (U) ObjectHelper.ColorUtils(this.FlutterError.call(), "The supplied buffer is null");
                synchronized (this) {
                    U u2 = this.ColorUtils;
                    if (u2 == null) {
                        return;
                    }
                    this.ColorUtils = u;
                    ColorUtilsCompanion(u2, this);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                this.ICustomTabsCallback.onError(th);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            cancel();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.get() == DisposableHelper.DISPOSED;
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }

    static final class BufferSkipBoundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable {
        final long ColorUtils;
        final Callable<U> ColorUtilsCompanion;
        final TimeUnit FlutterError;
        final List<U> IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        Subscription ToggleMessage;
        final Scheduler.Worker WakelockPlusApiCompanion;

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        public final /* synthetic */ boolean ColorUtilsCompanion(Subscriber subscriber, Object obj) {
            subscriber.onNext((Collection) obj);
            return true;
        }

        BufferSkipBoundedSubscriber(Subscriber<? super U> subscriber, Callable<U> callable, long j, long j2, TimeUnit timeUnit, Scheduler.Worker worker) {
            super(subscriber, new MpscLinkedQueue());
            this.ColorUtilsCompanion = callable;
            this.ColorUtils = j;
            this.IsEnabledMessageCompanion = j2;
            this.FlutterError = timeUnit;
            this.WakelockPlusApiCompanion = worker;
            this.IsEnabledMessage = new LinkedList();
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.ToggleMessage, subscription)) {
                this.ToggleMessage = subscription;
                try {
                    Collection collection = (Collection) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.call(), "The supplied buffer is null");
                    this.IsEnabledMessage.add((U) collection);
                    this.ICustomTabsCallback.onSubscribe(this);
                    subscription.request(Long.MAX_VALUE);
                    Scheduler.Worker worker = this.WakelockPlusApiCompanion;
                    long j = this.IsEnabledMessageCompanion;
                    worker.schedulePeriodically(this, j, j, this.FlutterError);
                    this.WakelockPlusApiCompanion.schedule(new RemoveFromBuffer(collection), this.ColorUtils, this.FlutterError);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.WakelockPlusApiCompanion.dispose();
                    subscription.cancel();
                    EmptySubscription.ColorUtils(th, this.ICustomTabsCallback);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            synchronized (this) {
                Iterator<U> it = this.IsEnabledMessage.iterator();
                while (it.hasNext()) {
                    it.next().add(t);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            this.WakelockPlusApiCompanion.dispose();
            synchronized (this) {
                this.IsEnabledMessage.clear();
            }
            this.ICustomTabsCallback.onError(th);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            ArrayList arrayList;
            synchronized (this) {
                arrayList = new ArrayList(this.IsEnabledMessage);
                this.IsEnabledMessage.clear();
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this._BOUNDARY.offer((U) ((Collection) it.next()));
            }
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
            if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                QueueDrainHelper.ColorUtils(this._BOUNDARY, this.ICustomTabsCallback, false, this.WakelockPlusApiCompanion, this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            this.WakelockPlusApiCodec = true;
            this.ToggleMessage.cancel();
            this.WakelockPlusApiCompanion.dispose();
            synchronized (this) {
                this.IsEnabledMessage.clear();
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // java.lang.Runnable
        public final void run() {
            if (this.WakelockPlusApiCodec) {
                return;
            }
            try {
                Collection collection = (Collection) ObjectHelper.ColorUtils(this.ColorUtilsCompanion.call(), "The supplied buffer is null");
                synchronized (this) {
                    if (this.WakelockPlusApiCodec) {
                        return;
                    }
                    this.IsEnabledMessage.add((U) collection);
                    this.WakelockPlusApiCompanion.schedule(new RemoveFromBuffer(collection), this.ColorUtils, this.FlutterError);
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                this.ICustomTabsCallback.onError(th);
            }
        }

        final class RemoveFromBuffer implements Runnable {
            private final U ColorUtilsCompanion;

            RemoveFromBuffer(U u) {
                this.ColorUtilsCompanion = u;
            }

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (BufferSkipBoundedSubscriber.this) {
                    BufferSkipBoundedSubscriber.this.IsEnabledMessage.remove(this.ColorUtilsCompanion);
                }
                BufferSkipBoundedSubscriber bufferSkipBoundedSubscriber = BufferSkipBoundedSubscriber.this;
                bufferSkipBoundedSubscriber.ColorUtils(this.ColorUtilsCompanion, false, bufferSkipBoundedSubscriber.WakelockPlusApiCompanion);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }

    static final class BufferExactBoundedSubscriber<T, U extends Collection<? super T>> extends QueueDrainSubscriber<T, U, U> implements Subscription, Runnable, Disposable {
        final Scheduler.Worker ArtificialStackFrames;
        final Callable<U> ColorUtils;
        final int ColorUtilsCompanion;
        U FlutterError;
        long IsEnabledMessage;
        long IsEnabledMessageCompanion;
        Subscription Messages_gKt;
        final boolean ToggleMessage;
        final long ToggleMessageCompanion;
        Disposable WakelockPlusApi;
        final TimeUnit WakelockPlusApiCompanion;

        @Override // io.reactivex.internal.subscribers.QueueDrainSubscriber, io.reactivex.internal.util.QueueDrain
        public final /* synthetic */ boolean ColorUtilsCompanion(Subscriber subscriber, Object obj) {
            subscriber.onNext((Collection) obj);
            return true;
        }

        BufferExactBoundedSubscriber(Subscriber<? super U> subscriber, Callable<U> callable, long j, TimeUnit timeUnit, int i, boolean z, Scheduler.Worker worker) {
            super(subscriber, new MpscLinkedQueue());
            this.ColorUtils = callable;
            this.ToggleMessageCompanion = j;
            this.WakelockPlusApiCompanion = timeUnit;
            this.ColorUtilsCompanion = i;
            this.ToggleMessage = z;
            this.ArtificialStackFrames = worker;
        }

        @Override // io.reactivex.FlowableSubscriber, org.reactivestreams.Subscriber
        public final void onSubscribe(Subscription subscription) {
            if (SubscriptionHelper.ColorUtils(this.Messages_gKt, subscription)) {
                this.Messages_gKt = subscription;
                try {
                    this.FlutterError = (U) ObjectHelper.ColorUtils(this.ColorUtils.call(), "The supplied buffer is null");
                    this.ICustomTabsCallback.onSubscribe(this);
                    Scheduler.Worker worker = this.ArtificialStackFrames;
                    long j = this.ToggleMessageCompanion;
                    this.WakelockPlusApi = worker.schedulePeriodically(this, j, j, this.WakelockPlusApiCompanion);
                    subscription.request(Long.MAX_VALUE);
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    this.ArtificialStackFrames.dispose();
                    subscription.cancel();
                    EmptySubscription.ColorUtils(th, this.ICustomTabsCallback);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onNext(T t) {
            synchronized (this) {
                U u = this.FlutterError;
                if (u == null) {
                    return;
                }
                u.add(t);
                if (u.size() < this.ColorUtilsCompanion) {
                    return;
                }
                this.FlutterError = null;
                this.IsEnabledMessage++;
                if (this.ToggleMessage) {
                    this.WakelockPlusApi.dispose();
                }
                ColorUtils(u, false, this);
                try {
                    U u2 = (U) ObjectHelper.ColorUtils(this.ColorUtils.call(), "The supplied buffer is null");
                    synchronized (this) {
                        this.FlutterError = u2;
                        this.IsEnabledMessageCompanion++;
                    }
                    if (this.ToggleMessage) {
                        Scheduler.Worker worker = this.ArtificialStackFrames;
                        long j = this.ToggleMessageCompanion;
                        this.WakelockPlusApi = worker.schedulePeriodically(this, j, j, this.WakelockPlusApiCompanion);
                    }
                } catch (Throwable th) {
                    Exceptions.ColorUtils(th);
                    cancel();
                    this.ICustomTabsCallback.onError(th);
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public final void onError(Throwable th) {
            synchronized (this) {
                this.FlutterError = null;
            }
            this.ICustomTabsCallback.onError(th);
            this.ArtificialStackFrames.dispose();
        }

        @Override // org.reactivestreams.Subscriber
        public final void onComplete() {
            U u;
            synchronized (this) {
                u = this.FlutterError;
                this.FlutterError = null;
            }
            if (u != null) {
                this._BOUNDARY.offer(u);
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                if (this.CoroutineDebuggingKt.getAndIncrement() == 0) {
                    QueueDrainHelper.ColorUtils(this._BOUNDARY, this.ICustomTabsCallback, false, this, this);
                }
                this.ArtificialStackFrames.dispose();
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void cancel() {
            if (this.WakelockPlusApiCodec) {
                return;
            }
            this.WakelockPlusApiCodec = true;
            dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            synchronized (this) {
                this.FlutterError = null;
            }
            this.Messages_gKt.cancel();
            this.ArtificialStackFrames.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.ArtificialStackFrames.isDisposed();
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                U u = (U) ObjectHelper.ColorUtils(this.ColorUtils.call(), "The supplied buffer is null");
                synchronized (this) {
                    U u2 = this.FlutterError;
                    if (u2 != null && this.IsEnabledMessage == this.IsEnabledMessageCompanion) {
                        this.FlutterError = u;
                        ColorUtils(u2, false, this);
                    }
                }
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                cancel();
                this.ICustomTabsCallback.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscription
        public final void request(long j) {
            if (SubscriptionHelper.IsEnabledMessageCompanion(j)) {
                BackpressureHelper.ColorUtilsCompanion(this._CREATION, j);
            }
        }
    }
}
