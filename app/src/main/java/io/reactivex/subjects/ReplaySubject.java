package io.reactivex.subjects;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class ReplaySubject<T> extends Subject<T> {
    static final ReplayDisposable[] ColorUtilsCompanion = new ReplayDisposable[0];
    static final ReplayDisposable[] FlutterError = new ReplayDisposable[0];
    private static final Object[] ToggleMessageCompanion = new Object[0];
    boolean ColorUtils;
    final ReplayBuffer<T> IsEnabledMessage;
    final AtomicReference<ReplayDisposable<T>[]> IsEnabledMessageCompanion = new AtomicReference<>(ColorUtilsCompanion);

    interface ReplayBuffer<T> {
        void ColorUtilsCompanion(Object obj);

        void FlutterError(ReplayDisposable<T> replayDisposable);

        void IsEnabledMessage(T t);

        boolean compareAndSet(Object obj, Object obj2);
    }

    @CheckReturnValue
    public static <T> ReplaySubject<T> IsEnabledMessage() {
        return new ReplaySubject<>(new UnboundedReplayBuffer());
    }

    private ReplaySubject(ReplayBuffer<T> replayBuffer) {
        this.IsEnabledMessage = replayBuffer;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        ReplayDisposable<T> replayDisposable = new ReplayDisposable<>(observer, this);
        observer.onSubscribe(replayDisposable);
        if (replayDisposable.FlutterError) {
            return;
        }
        while (true) {
            ReplayDisposable<T>[] replayDisposableArr = this.IsEnabledMessageCompanion.get();
            if (replayDisposableArr == FlutterError) {
                break;
            }
            int length = replayDisposableArr.length;
            ReplayDisposable[] replayDisposableArr2 = new ReplayDisposable[length + 1];
            System.arraycopy(replayDisposableArr, 0, replayDisposableArr2, 0, length);
            replayDisposableArr2[length] = replayDisposable;
            if (PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, replayDisposableArr, replayDisposableArr2)) {
                if (replayDisposable.FlutterError) {
                    IsEnabledMessageCompanion(replayDisposable);
                    return;
                }
            }
        }
        this.IsEnabledMessage.FlutterError(replayDisposable);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        if (this.ColorUtils) {
            disposable.dispose();
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t) {
        ObjectHelper.ColorUtils((Object) t, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.ColorUtils) {
            return;
        }
        ReplayBuffer<T> replayBuffer = this.IsEnabledMessage;
        replayBuffer.IsEnabledMessage(t);
        for (ReplayDisposable<T> replayDisposable : this.IsEnabledMessageCompanion.get()) {
            replayBuffer.FlutterError(replayDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        ObjectHelper.ColorUtils(th, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        if (this.ColorUtils) {
            RxJavaPlugins.IsEnabledMessageCompanion(th);
            return;
        }
        this.ColorUtils = true;
        Object objIsEnabledMessageCompanion = NotificationLite.IsEnabledMessageCompanion(th);
        ReplayBuffer<T> replayBuffer = this.IsEnabledMessage;
        replayBuffer.ColorUtilsCompanion(objIsEnabledMessageCompanion);
        for (ReplayDisposable<T> replayDisposable : IsEnabledMessage(objIsEnabledMessageCompanion)) {
            replayBuffer.FlutterError(replayDisposable);
        }
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.ColorUtils) {
            return;
        }
        this.ColorUtils = true;
        Object objColorUtils = NotificationLite.ColorUtils();
        ReplayBuffer<T> replayBuffer = this.IsEnabledMessage;
        replayBuffer.ColorUtilsCompanion(objColorUtils);
        for (ReplayDisposable<T> replayDisposable : IsEnabledMessage(objColorUtils)) {
            replayBuffer.FlutterError(replayDisposable);
        }
    }

    final void IsEnabledMessageCompanion(ReplayDisposable<T> replayDisposable) {
        ReplayDisposable<T>[] replayDisposableArr;
        ReplayDisposable[] replayDisposableArr2;
        do {
            replayDisposableArr = this.IsEnabledMessageCompanion.get();
            if (replayDisposableArr == FlutterError || replayDisposableArr == ColorUtilsCompanion) {
                return;
            }
            int length = replayDisposableArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (replayDisposableArr[i] == replayDisposable) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (length == 1) {
                replayDisposableArr2 = ColorUtilsCompanion;
            } else {
                ReplayDisposable[] replayDisposableArr3 = new ReplayDisposable[length - 1];
                System.arraycopy(replayDisposableArr, 0, replayDisposableArr3, 0, i);
                System.arraycopy(replayDisposableArr, i + 1, replayDisposableArr3, i, (length - i) - 1);
                replayDisposableArr2 = replayDisposableArr3;
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.IsEnabledMessageCompanion, replayDisposableArr, replayDisposableArr2));
    }

    private ReplayDisposable<T>[] IsEnabledMessage(Object obj) {
        return this.IsEnabledMessage.compareAndSet(null, obj) ? this.IsEnabledMessageCompanion.getAndSet(FlutterError) : FlutterError;
    }

    static final class ReplayDisposable<T> extends AtomicInteger implements Disposable {
        final ReplaySubject<T> ColorUtils;
        Object ColorUtilsCompanion;
        volatile boolean FlutterError;
        final Observer<? super T> IsEnabledMessage;

        ReplayDisposable(Observer<? super T> observer, ReplaySubject<T> replaySubject) {
            this.IsEnabledMessage = observer;
            this.ColorUtils = replaySubject;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            if (this.FlutterError) {
                return;
            }
            this.FlutterError = true;
            this.ColorUtils.IsEnabledMessageCompanion(this);
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.FlutterError;
        }
    }

    static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        volatile int ColorUtils;
        final List<Object> FlutterError = new ArrayList(ObjectHelper.IsEnabledMessageCompanion(16, "capacityHint"));
        volatile boolean IsEnabledMessageCompanion;

        UnboundedReplayBuffer() {
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void IsEnabledMessage(T t) {
            this.FlutterError.add(t);
            this.ColorUtils++;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void ColorUtilsCompanion(Object obj) {
            this.FlutterError.add(obj);
            this.ColorUtils++;
            this.IsEnabledMessageCompanion = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void FlutterError(ReplayDisposable<T> replayDisposable) {
            int iIntValue;
            int i;
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            List<Object> list = this.FlutterError;
            Observer<? super T> observer = replayDisposable.IsEnabledMessage;
            Integer num = (Integer) replayDisposable.ColorUtilsCompanion;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                replayDisposable.ColorUtilsCompanion = 0;
            }
            int iAddAndGet = 1;
            while (!replayDisposable.FlutterError) {
                int i2 = this.ColorUtils;
                while (i2 != iIntValue) {
                    if (replayDisposable.FlutterError) {
                        replayDisposable.ColorUtilsCompanion = null;
                        return;
                    }
                    Object obj = list.get(iIntValue);
                    if (this.IsEnabledMessageCompanion && (i = iIntValue + 1) == i2 && i == (i2 = this.ColorUtils)) {
                        if (NotificationLite.FlutterError(obj)) {
                            observer.onComplete();
                        } else {
                            observer.onError(NotificationLite.IsEnabledMessage(obj));
                        }
                        replayDisposable.ColorUtilsCompanion = null;
                        replayDisposable.FlutterError = true;
                        return;
                    }
                    observer.onNext(obj);
                    iIntValue++;
                }
                if (iIntValue == this.ColorUtils) {
                    replayDisposable.ColorUtilsCompanion = Integer.valueOf(iIntValue);
                    iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                }
            }
            replayDisposable.ColorUtilsCompanion = null;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class Node<T> extends AtomicReference<Node<T>> {
        final T ColorUtils;

        Node(T t) {
            this.ColorUtils = t;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
        final long ColorUtils;
        final T ColorUtilsCompanion;

        TimedNode(T t, long j) {
            this.ColorUtilsCompanion = t;
            this.ColorUtils = j;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        volatile Node<Object> ColorUtils;
        int ColorUtilsCompanion;
        final int FlutterError;
        volatile boolean IsEnabledMessage;
        Node<Object> IsEnabledMessageCompanion;

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void IsEnabledMessage(T t) {
            Node<Object> node = new Node<>(t);
            Node<Object> node2 = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = node;
            this.ColorUtilsCompanion++;
            node2.set(node);
            int i = this.ColorUtilsCompanion;
            if (i > this.FlutterError) {
                this.ColorUtilsCompanion = i - 1;
                this.ColorUtils = this.ColorUtils.get();
            }
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void ColorUtilsCompanion(Object obj) {
            Node<Object> node = new Node<>(obj);
            Node<Object> node2 = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = node;
            this.ColorUtilsCompanion++;
            node2.lazySet(node);
            Node<Object> node3 = this.ColorUtils;
            if (node3.ColorUtils != null) {
                Node<Object> node4 = new Node<>(null);
                node4.lazySet(node3.get());
                this.ColorUtils = node4;
            }
            this.IsEnabledMessage = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void FlutterError(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            Observer<? super T> observer = replayDisposable.IsEnabledMessage;
            Node<Object> node = (Node) replayDisposable.ColorUtilsCompanion;
            if (node == null) {
                node = this.ColorUtils;
            }
            int iAddAndGet = 1;
            while (!replayDisposable.FlutterError) {
                Node<T> node2 = node.get();
                if (node2 != null) {
                    T t = node2.ColorUtils;
                    if (this.IsEnabledMessage && node2.get() == null) {
                        if (NotificationLite.FlutterError(t)) {
                            observer.onComplete();
                        } else {
                            observer.onError(NotificationLite.IsEnabledMessage(t));
                        }
                        replayDisposable.ColorUtilsCompanion = null;
                        replayDisposable.FlutterError = true;
                        return;
                    }
                    observer.onNext(t);
                    node = node2;
                } else if (node.get() == null) {
                    replayDisposable.ColorUtilsCompanion = node;
                    iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    continue;
                }
            }
            replayDisposable.ColorUtilsCompanion = null;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
        final long ColorUtils;
        volatile TimedNode<Object> ColorUtilsCompanion;
        final int FlutterError;
        final Scheduler IsEnabledMessage;
        volatile boolean IsEnabledMessageCompanion;
        TimedNode<Object> Messages_gKt;
        int WakelockPlusApi;
        final TimeUnit WakelockPlusApiCompanion;

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void IsEnabledMessage(T t) {
            TimedNode<Object> timedNode = new TimedNode<>(t, this.IsEnabledMessage.now(this.WakelockPlusApiCompanion));
            TimedNode<Object> timedNode2 = this.Messages_gKt;
            this.Messages_gKt = timedNode;
            this.WakelockPlusApi++;
            timedNode2.set(timedNode);
            int i = this.WakelockPlusApi;
            if (i > this.FlutterError) {
                this.WakelockPlusApi = i - 1;
                this.ColorUtilsCompanion = this.ColorUtilsCompanion.get();
            }
            long jNow = this.IsEnabledMessage.now(this.WakelockPlusApiCompanion);
            long j = this.ColorUtils;
            TimedNode<Object> timedNode3 = this.ColorUtilsCompanion;
            while (this.WakelockPlusApi > 1) {
                TimedNode<T> timedNode4 = timedNode3.get();
                if (timedNode4 == null) {
                    this.ColorUtilsCompanion = timedNode3;
                    return;
                } else if (timedNode4.ColorUtils > jNow - j) {
                    this.ColorUtilsCompanion = timedNode3;
                    return;
                } else {
                    this.WakelockPlusApi--;
                    timedNode3 = timedNode4;
                }
            }
            this.ColorUtilsCompanion = timedNode3;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void ColorUtilsCompanion(Object obj) {
            TimedNode<Object> timedNode = new TimedNode<>(obj, Long.MAX_VALUE);
            TimedNode<Object> timedNode2 = this.Messages_gKt;
            this.Messages_gKt = timedNode;
            this.WakelockPlusApi++;
            timedNode2.lazySet(timedNode);
            long jNow = this.IsEnabledMessage.now(this.WakelockPlusApiCompanion);
            long j = this.ColorUtils;
            TimedNode<Object> timedNode3 = this.ColorUtilsCompanion;
            while (true) {
                TimedNode<T> timedNode4 = timedNode3.get();
                if (timedNode4.get() == null) {
                    if (timedNode3.ColorUtilsCompanion != null) {
                        TimedNode<Object> timedNode5 = new TimedNode<>(null, 0L);
                        timedNode5.lazySet(timedNode3.get());
                        this.ColorUtilsCompanion = timedNode5;
                    } else {
                        this.ColorUtilsCompanion = timedNode3;
                    }
                } else if (timedNode4.ColorUtils <= jNow - j) {
                    timedNode3 = timedNode4;
                } else if (timedNode3.ColorUtilsCompanion != null) {
                    TimedNode<Object> timedNode6 = new TimedNode<>(null, 0L);
                    timedNode6.lazySet(timedNode3.get());
                    this.ColorUtilsCompanion = timedNode6;
                } else {
                    this.ColorUtilsCompanion = timedNode3;
                }
            }
            this.IsEnabledMessageCompanion = true;
        }

        @Override // io.reactivex.subjects.ReplaySubject.ReplayBuffer
        public final void FlutterError(ReplayDisposable<T> replayDisposable) {
            if (replayDisposable.getAndIncrement() != 0) {
                return;
            }
            Observer<? super T> observer = replayDisposable.IsEnabledMessage;
            TimedNode<Object> timedNode = (TimedNode) replayDisposable.ColorUtilsCompanion;
            if (timedNode == null) {
                timedNode = this.ColorUtilsCompanion;
                long jNow = this.IsEnabledMessage.now(this.WakelockPlusApiCompanion);
                long j = this.ColorUtils;
                TimedNode<Object> timedNode2 = timedNode.get();
                while (timedNode2 != null && timedNode2.ColorUtils <= jNow - j) {
                    TimedNode<Object> timedNode3 = timedNode2;
                    timedNode2 = timedNode2.get();
                    timedNode = timedNode3;
                }
            }
            int iAddAndGet = 1;
            while (!replayDisposable.FlutterError) {
                while (!replayDisposable.FlutterError) {
                    TimedNode<T> timedNode4 = timedNode.get();
                    if (timedNode4 != null) {
                        T t = timedNode4.ColorUtilsCompanion;
                        if (this.IsEnabledMessageCompanion && timedNode4.get() == null) {
                            if (NotificationLite.FlutterError(t)) {
                                observer.onComplete();
                            } else {
                                observer.onError(NotificationLite.IsEnabledMessage(t));
                            }
                            replayDisposable.ColorUtilsCompanion = null;
                            replayDisposable.FlutterError = true;
                            return;
                        }
                        observer.onNext(t);
                        timedNode = timedNode4;
                    } else if (timedNode.get() == null) {
                        replayDisposable.ColorUtilsCompanion = timedNode;
                        iAddAndGet = replayDisposable.addAndGet(-iAddAndGet);
                        if (iAddAndGet == 0) {
                            return;
                        }
                    }
                }
                replayDisposable.ColorUtilsCompanion = null;
                return;
            }
            replayDisposable.ColorUtilsCompanion = null;
        }
    }
}
