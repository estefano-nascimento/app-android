package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.fuseable.SimplePlainQueue;
import io.reactivex.internal.util.ObservableQueueDrain;
import io.reactivex.internal.util.QueueDrainHelper;

/* JADX INFO: loaded from: classes11.dex */
public abstract class QueueDrainObserver<T, U, V> extends QueueDrainSubscriberPad2 implements Observer<T>, ObservableQueueDrain<U, V> {
    protected Throwable ColorUtils;
    public volatile boolean ColorUtilsCompanion;
    protected volatile boolean FlutterError;
    public final SimplePlainQueue<U> IsEnabledMessage;
    protected final Observer<? super V> IsEnabledMessageCompanion;

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public void FlutterError(Observer<? super V> observer, U u) {
    }

    public QueueDrainObserver(Observer<? super V> observer, SimplePlainQueue<U> simplePlainQueue) {
        this.IsEnabledMessageCompanion = observer;
        this.IsEnabledMessage = simplePlainQueue;
    }

    protected final void ColorUtilsCompanion(U u, Disposable disposable) {
        Observer<? super V> observer = this.IsEnabledMessageCompanion;
        SimplePlainQueue<U> simplePlainQueue = this.IsEnabledMessage;
        if (this.ToggleMessage.get() == 0 && this.ToggleMessage.compareAndSet(0, 1)) {
            FlutterError(observer, u);
            if (this.ToggleMessage.addAndGet(-1) == 0) {
                return;
            }
        } else {
            simplePlainQueue.offer(u);
            if (this.ToggleMessage.getAndIncrement() != 0) {
                return;
            }
        }
        QueueDrainHelper.IsEnabledMessageCompanion(simplePlainQueue, observer, false, disposable, this);
    }

    public final void FlutterError(U u, boolean z, Disposable disposable) {
        Observer<? super V> observer = this.IsEnabledMessageCompanion;
        SimplePlainQueue<U> simplePlainQueue = this.IsEnabledMessage;
        if (this.ToggleMessage.get() == 0 && this.ToggleMessage.compareAndSet(0, 1)) {
            if (simplePlainQueue.isEmpty()) {
                FlutterError(observer, u);
                if (this.ToggleMessage.addAndGet(-1) == 0) {
                    return;
                }
            } else {
                simplePlainQueue.offer(u);
            }
        } else {
            simplePlainQueue.offer(u);
            if (this.ToggleMessage.getAndIncrement() != 0) {
                return;
            }
        }
        QueueDrainHelper.IsEnabledMessageCompanion(simplePlainQueue, observer, false, disposable, this);
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final int IsEnabledMessage(int i) {
        return this.ToggleMessage.addAndGet(i);
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final Throwable ColorUtilsCompanion() {
        return this.ColorUtils;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean FlutterError() {
        return this.FlutterError;
    }

    @Override // io.reactivex.internal.util.ObservableQueueDrain
    public final boolean ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
