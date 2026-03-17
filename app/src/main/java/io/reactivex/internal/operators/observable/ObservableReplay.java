package io.reactivex.internal.operators.observable;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.ResettableConnectable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamObservableSource;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.observables.ConnectableObservable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.Timed;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ObservableReplay<T> extends ConnectableObservable<T> implements HasUpstreamObservableSource<T>, ResettableConnectable {
    static final BufferSupplier ColorUtils = new UnBoundedFactory();
    final BufferSupplier<T> ColorUtilsCompanion;
    final ObservableSource<T> FlutterError;
    final AtomicReference<ReplayObserver<T>> IsEnabledMessage;
    final ObservableSource<T> IsEnabledMessageCompanion;

    interface BufferSupplier<T> {
        ReplayBuffer<T> IsEnabledMessage();
    }

    interface ReplayBuffer<T> {
        void ColorUtils(InnerDisposable<T> innerDisposable);

        void ColorUtilsCompanion();

        void ColorUtilsCompanion(T t);

        void ColorUtilsCompanion(Throwable th);
    }

    public static <U, R> Observable<R> ColorUtils(Callable<? extends ConnectableObservable<U>> callable, Function<? super Observable<U>, ? extends ObservableSource<R>> function) {
        return RxJavaPlugins.ColorUtils(new MulticastReplay(callable, function));
    }

    public static <T> ConnectableObservable<T> ColorUtilsCompanion(ConnectableObservable<T> connectableObservable, Scheduler scheduler) {
        return RxJavaPlugins.ColorUtils((ConnectableObservable) new Replay(connectableObservable, connectableObservable.observeOn(scheduler)));
    }

    public static <T> ConnectableObservable<T> FlutterError(ObservableSource<? extends T> observableSource) {
        return IsEnabledMessage(observableSource, ColorUtils);
    }

    public static <T> ConnectableObservable<T> IsEnabledMessage(ObservableSource<T> observableSource, int i) {
        if (i != Integer.MAX_VALUE) {
            return IsEnabledMessage(observableSource, new ReplayBufferSupplier(i));
        }
        return IsEnabledMessage(observableSource, ColorUtils);
    }

    public static <T> ConnectableObservable<T> ColorUtilsCompanion(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler, int i) {
        return IsEnabledMessage(observableSource, new ScheduledReplaySupplier(i, j, timeUnit, scheduler));
    }

    private static <T> ConnectableObservable<T> IsEnabledMessage(ObservableSource<T> observableSource, BufferSupplier<T> bufferSupplier) {
        AtomicReference atomicReference = new AtomicReference();
        return RxJavaPlugins.ColorUtils((ConnectableObservable) new ObservableReplay(new ReplaySource(atomicReference, bufferSupplier), observableSource, atomicReference, bufferSupplier));
    }

    private ObservableReplay(ObservableSource<T> observableSource, ObservableSource<T> observableSource2, AtomicReference<ReplayObserver<T>> atomicReference, BufferSupplier<T> bufferSupplier) {
        this.IsEnabledMessageCompanion = observableSource;
        this.FlutterError = observableSource2;
        this.IsEnabledMessage = atomicReference;
        this.ColorUtilsCompanion = bufferSupplier;
    }

    @Override // io.reactivex.internal.disposables.ResettableConnectable
    public final void FlutterError(Disposable disposable) {
        PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, (ReplayObserver) disposable, null);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.IsEnabledMessageCompanion.subscribe(observer);
    }

    @Override // io.reactivex.observables.ConnectableObservable
    public final void IsEnabledMessage(Consumer<? super Disposable> consumer) {
        ReplayObserver<T> replayObserver;
        while (true) {
            replayObserver = this.IsEnabledMessage.get();
            if (replayObserver != null && !replayObserver.isDisposed()) {
                break;
            }
            ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.ColorUtilsCompanion.IsEnabledMessage());
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, replayObserver, replayObserver2)) {
                replayObserver = replayObserver2;
                break;
            }
        }
        boolean z = !replayObserver.Messages_gKt.get() && replayObserver.Messages_gKt.compareAndSet(false, true);
        try {
            consumer.accept(replayObserver);
            if (z) {
                this.FlutterError.subscribe(replayObserver);
            }
        } catch (Throwable th) {
            if (z) {
                replayObserver.Messages_gKt.compareAndSet(true, false);
            }
            Exceptions.ColorUtils(th);
            throw ExceptionHelper.ColorUtilsCompanion(th);
        }
    }

    static final class ReplayObserver<T> extends AtomicReference<Disposable> implements Observer<T>, Disposable {
        static final InnerDisposable[] ColorUtilsCompanion = new InnerDisposable[0];
        static final InnerDisposable[] IsEnabledMessageCompanion = new InnerDisposable[0];
        final ReplayBuffer<T> ColorUtils;
        boolean FlutterError;
        final AtomicReference<InnerDisposable[]> IsEnabledMessage = new AtomicReference<>(ColorUtilsCompanion);
        final AtomicBoolean Messages_gKt = new AtomicBoolean();

        ReplayObserver(ReplayBuffer<T> replayBuffer) {
            this.ColorUtils = replayBuffer;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage.get() == IsEnabledMessageCompanion;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.IsEnabledMessage.set(IsEnabledMessageCompanion);
            DisposableHelper.IsEnabledMessage(this);
        }

        final void FlutterError(InnerDisposable<T> innerDisposable) {
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            do {
                innerDisposableArr = this.IsEnabledMessage.get();
                int length = innerDisposableArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (innerDisposableArr[i].equals(innerDisposable)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    innerDisposableArr2 = ColorUtilsCompanion;
                } else {
                    InnerDisposable[] innerDisposableArr3 = new InnerDisposable[length - 1];
                    System.arraycopy(innerDisposableArr, 0, innerDisposableArr3, 0, i);
                    System.arraycopy(innerDisposableArr, i + 1, innerDisposableArr3, i, (length - i) - 1);
                    innerDisposableArr2 = innerDisposableArr3;
                }
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessage, innerDisposableArr, innerDisposableArr2));
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.IsEnabledMessage(this, disposable)) {
                IsEnabledMessageCompanion();
            }
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t) {
            if (this.FlutterError) {
                return;
            }
            this.ColorUtils.ColorUtilsCompanion(t);
            IsEnabledMessageCompanion();
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (!this.FlutterError) {
                this.FlutterError = true;
                this.ColorUtils.ColorUtilsCompanion(th);
                IsEnabledMessage();
                return;
            }
            RxJavaPlugins.IsEnabledMessageCompanion(th);
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.ColorUtils.ColorUtilsCompanion();
            IsEnabledMessage();
        }

        private void IsEnabledMessageCompanion() {
            for (InnerDisposable<T> innerDisposable : this.IsEnabledMessage.get()) {
                this.ColorUtils.ColorUtils(innerDisposable);
            }
        }

        private void IsEnabledMessage() {
            for (InnerDisposable<T> innerDisposable : this.IsEnabledMessage.getAndSet(IsEnabledMessageCompanion)) {
                this.ColorUtils.ColorUtils(innerDisposable);
            }
        }
    }

    static final class InnerDisposable<T> extends AtomicInteger implements Disposable {
        Object ColorUtils;
        final ReplayObserver<T> ColorUtilsCompanion;
        volatile boolean IsEnabledMessage;
        final Observer<? super T> IsEnabledMessageCompanion;

        InnerDisposable(ReplayObserver<T> replayObserver, Observer<? super T> observer) {
            this.ColorUtilsCompanion = replayObserver;
            this.IsEnabledMessageCompanion = observer;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.IsEnabledMessage) {
                return;
            }
            this.IsEnabledMessage = true;
            this.ColorUtilsCompanion.FlutterError(this);
            this.ColorUtils = null;
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.IsEnabledMessage;
        }
    }

    static final class UnboundedReplayBuffer<T> extends ArrayList<Object> implements ReplayBuffer<T> {
        volatile int ColorUtils;

        UnboundedReplayBuffer() {
            super(16);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        public final void ColorUtilsCompanion(T t) {
            add(NotificationLite.IsEnabledMessageCompanion(t));
            this.ColorUtils++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        public final void ColorUtilsCompanion(Throwable th) {
            add(NotificationLite.IsEnabledMessageCompanion(th));
            this.ColorUtils++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        public final void ColorUtilsCompanion() {
            add(NotificationLite.ColorUtils());
            this.ColorUtils++;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        public final void ColorUtils(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() != 0) {
                return;
            }
            Observer<? super T> observer = innerDisposable.IsEnabledMessageCompanion;
            int iAddAndGet = 1;
            while (!innerDisposable.isDisposed()) {
                int i = this.ColorUtils;
                Integer num = (Integer) innerDisposable.ColorUtils;
                int iIntValue = num != null ? num.intValue() : 0;
                while (iIntValue < i) {
                    if (NotificationLite.IsEnabledMessageCompanion(get(iIntValue), observer) || innerDisposable.isDisposed()) {
                        return;
                    } else {
                        iIntValue++;
                    }
                }
                innerDisposable.ColorUtils = Integer.valueOf(iIntValue);
                iAddAndGet = innerDisposable.addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }
    }

    static final class Node extends AtomicReference<Node> {
        final Object ColorUtilsCompanion;

        Node(Object obj) {
            this.ColorUtilsCompanion = obj;
        }
    }

    static abstract class BoundedReplayBuffer<T> extends AtomicReference<Node> implements ReplayBuffer<T> {
        Node ColorUtilsCompanion;
        int FlutterError;

        Object FlutterError(Object obj) {
            return obj;
        }

        abstract void FlutterError();

        Object IsEnabledMessage(Object obj) {
            return obj;
        }

        BoundedReplayBuffer() {
            Node node = new Node(null);
            this.ColorUtilsCompanion = node;
            set(node);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        public final void ColorUtilsCompanion(T t) {
            Node node = new Node(IsEnabledMessage(NotificationLite.IsEnabledMessageCompanion(t)));
            this.ColorUtilsCompanion.set(node);
            this.ColorUtilsCompanion = node;
            this.FlutterError++;
            FlutterError();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        public final void ColorUtilsCompanion(Throwable th) {
            Node node = new Node(IsEnabledMessage(NotificationLite.IsEnabledMessageCompanion(th)));
            this.ColorUtilsCompanion.set(node);
            this.ColorUtilsCompanion = node;
            this.FlutterError++;
            IsEnabledMessage();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        public final void ColorUtilsCompanion() {
            Node node = new Node(IsEnabledMessage(NotificationLite.ColorUtils()));
            this.ColorUtilsCompanion.set(node);
            this.ColorUtilsCompanion = node;
            this.FlutterError++;
            IsEnabledMessage();
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.ReplayBuffer
        public final void ColorUtils(InnerDisposable<T> innerDisposable) {
            if (innerDisposable.getAndIncrement() != 0) {
                return;
            }
            int iAddAndGet = 1;
            do {
                Node nodeIsEnabledMessageCompanion = (Node) innerDisposable.ColorUtils;
                if (nodeIsEnabledMessageCompanion == null) {
                    nodeIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                    innerDisposable.ColorUtils = nodeIsEnabledMessageCompanion;
                }
                while (!innerDisposable.isDisposed()) {
                    Node node = nodeIsEnabledMessageCompanion.get();
                    if (node != null) {
                        if (NotificationLite.IsEnabledMessageCompanion(FlutterError(node.ColorUtilsCompanion), innerDisposable.IsEnabledMessageCompanion)) {
                            innerDisposable.ColorUtils = null;
                            return;
                        }
                        nodeIsEnabledMessageCompanion = node;
                    } else {
                        innerDisposable.ColorUtils = nodeIsEnabledMessageCompanion;
                        iAddAndGet = innerDisposable.addAndGet(-iAddAndGet);
                    }
                }
                innerDisposable.ColorUtils = null;
                return;
            } while (iAddAndGet != 0);
        }

        Node IsEnabledMessageCompanion() {
            return get();
        }

        void IsEnabledMessage() {
            Node node = get();
            if (node.ColorUtilsCompanion != null) {
                Node node2 = new Node(null);
                node2.lazySet(node.get());
                set(node2);
            }
        }
    }

    static final class SizeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        final int ColorUtils;

        SizeBoundReplayBuffer(int i) {
            this.ColorUtils = i;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        final void FlutterError() {
            if (this.FlutterError > this.ColorUtils) {
                this.FlutterError--;
                set(get().get());
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends BoundedReplayBuffer<T> {
        final Scheduler ColorUtils;
        final int IsEnabledMessage;
        final long IsEnabledMessageCompanion;
        final TimeUnit WakelockPlusApiCompanion;

        SizeAndTimeBoundReplayBuffer(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.ColorUtils = scheduler;
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = j;
            this.WakelockPlusApiCompanion = timeUnit;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        final Object IsEnabledMessage(Object obj) {
            return new Timed(obj, this.ColorUtils.now(this.WakelockPlusApiCompanion), this.WakelockPlusApiCompanion);
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        final Object FlutterError(Object obj) {
            return ((Timed) obj).FlutterError;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        final void FlutterError() {
            Node node;
            long jNow = this.ColorUtils.now(this.WakelockPlusApiCompanion);
            long j = this.IsEnabledMessageCompanion;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                if (this.FlutterError > this.IsEnabledMessage && this.FlutterError > 1) {
                    i++;
                    this.FlutterError--;
                    node3 = node2.get();
                } else {
                    if (((Timed) node2.ColorUtilsCompanion).ColorUtils > jNow - j) {
                        break;
                    }
                    i++;
                    this.FlutterError--;
                    node3 = node2.get();
                }
            }
            if (i != 0) {
                set(node);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        final void IsEnabledMessage() {
            Node node;
            long jNow = this.ColorUtils.now(this.WakelockPlusApiCompanion);
            long j = this.IsEnabledMessageCompanion;
            Node node2 = get();
            Node node3 = node2.get();
            int i = 0;
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null || this.FlutterError <= 1 || ((Timed) node2.ColorUtilsCompanion).ColorUtils > jNow - j) {
                    break;
                }
                i++;
                this.FlutterError--;
                node3 = node2.get();
            }
            if (i != 0) {
                set(node);
            }
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BoundedReplayBuffer
        final Node IsEnabledMessageCompanion() {
            Node node;
            long jNow = this.ColorUtils.now(this.WakelockPlusApiCompanion);
            long j = this.IsEnabledMessageCompanion;
            Node node2 = get();
            Node node3 = node2.get();
            while (true) {
                Node node4 = node3;
                node = node2;
                node2 = node4;
                if (node2 == null) {
                    break;
                }
                Timed timed = (Timed) node2.ColorUtilsCompanion;
                if (NotificationLite.FlutterError(timed.FlutterError) || NotificationLite.ColorUtils(timed.FlutterError) || timed.ColorUtils > jNow - j) {
                    break;
                }
                node3 = node2.get();
            }
            return node;
        }
    }

    static final class UnBoundedFactory implements BufferSupplier<Object> {
        UnBoundedFactory() {
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public final ReplayBuffer<Object> IsEnabledMessage() {
            return new UnboundedReplayBuffer();
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class DisposeConsumer<R> implements Consumer<Disposable> {
        private final ObserverResourceWrapper<R> ColorUtilsCompanion;

        @Override // io.reactivex.functions.Consumer
        public final /* synthetic */ void accept(Disposable disposable) throws Exception {
            DisposableHelper.ColorUtils(this.ColorUtilsCompanion, disposable);
        }

        DisposeConsumer(ObserverResourceWrapper<R> observerResourceWrapper) {
            this.ColorUtilsCompanion = observerResourceWrapper;
        }
    }

    static final class ReplayBufferSupplier<T> implements BufferSupplier<T> {
        private final int IsEnabledMessageCompanion;

        ReplayBufferSupplier(int i) {
            this.IsEnabledMessageCompanion = i;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public final ReplayBuffer<T> IsEnabledMessage() {
            return new SizeBoundReplayBuffer(this.IsEnabledMessageCompanion);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class ScheduledReplaySupplier<T> implements BufferSupplier<T> {
        private final TimeUnit ColorUtils;
        private final long ColorUtilsCompanion;
        private final Scheduler FlutterError;
        private final int IsEnabledMessage;

        ScheduledReplaySupplier(int i, long j, TimeUnit timeUnit, Scheduler scheduler) {
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = j;
            this.ColorUtils = timeUnit;
            this.FlutterError = scheduler;
        }

        @Override // io.reactivex.internal.operators.observable.ObservableReplay.BufferSupplier
        public final ReplayBuffer<T> IsEnabledMessage() {
            return new SizeAndTimeBoundReplayBuffer(this.IsEnabledMessage, this.ColorUtilsCompanion, this.ColorUtils, this.FlutterError);
        }
    }

    static final class ReplaySource<T> implements ObservableSource<T> {
        private final BufferSupplier<T> ColorUtilsCompanion;
        private final AtomicReference<ReplayObserver<T>> FlutterError;

        ReplaySource(AtomicReference<ReplayObserver<T>> atomicReference, BufferSupplier<T> bufferSupplier) {
            this.FlutterError = atomicReference;
            this.ColorUtilsCompanion = bufferSupplier;
        }

        @Override // io.reactivex.ObservableSource
        public final void subscribe(Observer<? super T> observer) {
            ReplayObserver<T> replayObserver;
            InnerDisposable[] innerDisposableArr;
            InnerDisposable[] innerDisposableArr2;
            while (true) {
                replayObserver = this.FlutterError.get();
                if (replayObserver != null) {
                    break;
                }
                ReplayObserver<T> replayObserver2 = new ReplayObserver<>(this.ColorUtilsCompanion.IsEnabledMessage());
                if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.FlutterError, null, replayObserver2)) {
                    replayObserver = replayObserver2;
                    break;
                }
            }
            InnerDisposable<T> innerDisposable = new InnerDisposable<>(replayObserver, observer);
            observer.onSubscribe(innerDisposable);
            do {
                innerDisposableArr = replayObserver.IsEnabledMessage.get();
                if (innerDisposableArr == ReplayObserver.IsEnabledMessageCompanion) {
                    break;
                }
                int length = innerDisposableArr.length;
                innerDisposableArr2 = new InnerDisposable[length + 1];
                System.arraycopy(innerDisposableArr, 0, innerDisposableArr2, 0, length);
                innerDisposableArr2[length] = innerDisposable;
            } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(replayObserver.IsEnabledMessage, innerDisposableArr, innerDisposableArr2));
            if (innerDisposable.isDisposed()) {
                replayObserver.FlutterError(innerDisposable);
            } else {
                replayObserver.ColorUtils.ColorUtils(innerDisposable);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class MulticastReplay<R, U> extends Observable<R> {
        private final Function<? super Observable<U>, ? extends ObservableSource<R>> IsEnabledMessage;
        private final Callable<? extends ConnectableObservable<U>> IsEnabledMessageCompanion;

        MulticastReplay(Callable<? extends ConnectableObservable<U>> callable, Function<? super Observable<U>, ? extends ObservableSource<R>> function) {
            this.IsEnabledMessageCompanion = callable;
            this.IsEnabledMessage = function;
        }

        @Override // io.reactivex.Observable
        public final void subscribeActual(Observer<? super R> observer) {
            try {
                ConnectableObservable connectableObservable = (ConnectableObservable) ObjectHelper.ColorUtils(this.IsEnabledMessageCompanion.call(), "The connectableFactory returned a null ConnectableObservable");
                ObservableSource observableSource = (ObservableSource) ObjectHelper.ColorUtils(this.IsEnabledMessage.apply(connectableObservable), "The selector returned a null ObservableSource");
                ObserverResourceWrapper observerResourceWrapper = new ObserverResourceWrapper(observer);
                observableSource.subscribe(observerResourceWrapper);
                connectableObservable.IsEnabledMessage(new DisposeConsumer(observerResourceWrapper));
            } catch (Throwable th) {
                Exceptions.ColorUtils(th);
                EmptyDisposable.ColorUtilsCompanion(th, observer);
            }
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Replay<T> extends ConnectableObservable<T> {
        private final ConnectableObservable<T> ColorUtils;
        private final Observable<T> IsEnabledMessageCompanion;

        Replay(ConnectableObservable<T> connectableObservable, Observable<T> observable) {
            this.ColorUtils = connectableObservable;
            this.IsEnabledMessageCompanion = observable;
        }

        @Override // io.reactivex.observables.ConnectableObservable
        public final void IsEnabledMessage(Consumer<? super Disposable> consumer) {
            this.ColorUtils.IsEnabledMessage(consumer);
        }

        @Override // io.reactivex.Observable
        public final void subscribeActual(Observer<? super T> observer) {
            this.IsEnabledMessageCompanion.subscribe(observer);
        }
    }

    public static <T> ConnectableObservable<T> IsEnabledMessageCompanion(ObservableSource<T> observableSource, long j, TimeUnit timeUnit, Scheduler scheduler) {
        return IsEnabledMessage(observableSource, new ScheduledReplaySupplier(Integer.MAX_VALUE, j, timeUnit, scheduler));
    }
}
