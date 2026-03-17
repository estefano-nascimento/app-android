package io.reactivex.observers;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.fuseable.QueueDisposable;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes11.dex */
public class TestObserver<T> extends BaseTestConsumer<T, TestObserver<T>> implements Observer<T>, Disposable, MaybeObserver<T>, SingleObserver<T>, CompletableObserver {
    private QueueDisposable<T> Messages_gKt;
    private final Observer<? super T> ToggleMessageCompanion;
    private final AtomicReference<Disposable> WakelockPlusApiCompanionExternalSyntheticLambda1;

    enum EmptyObserver implements Observer<Object> {
        INSTANCE;

        @Override // io.reactivex.Observer
        public final void onComplete() {
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
        }

        @Override // io.reactivex.Observer
        public final void onNext(Object obj) {
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
        }
    }

    public TestObserver() {
        this(EmptyObserver.INSTANCE);
    }

    private TestObserver(Observer<? super T> observer) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = new AtomicReference<>();
        this.ToggleMessageCompanion = observer;
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        this.WakelockPlusApi = Thread.currentThread();
        if (disposable == null) {
            this.IsEnabledMessageCompanion.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        if (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1, null, disposable)) {
            disposable.dispose();
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.get() != DisposableHelper.DISPOSED) {
                List<Throwable> list = this.IsEnabledMessageCompanion;
                StringBuilder sb = new StringBuilder("onSubscribe received multiple subscriptions: ");
                sb.append(disposable);
                list.add(new IllegalStateException(sb.toString()));
                return;
            }
            return;
        }
        if (this.ToggleMessage != 0 && (disposable instanceof QueueDisposable)) {
            QueueDisposable<T> queueDisposable = (QueueDisposable) disposable;
            this.Messages_gKt = queueDisposable;
            int iColorUtilsCompanion = queueDisposable.ColorUtilsCompanion(this.ToggleMessage);
            this.IsEnabledMessage = iColorUtilsCompanion;
            if (iColorUtilsCompanion == 1) {
                this.ColorUtilsCompanion = true;
                this.WakelockPlusApi = Thread.currentThread();
                while (true) {
                    try {
                        T tPoll = this.Messages_gKt.poll();
                        if (tPoll != null) {
                            this.WakelockPlusApiCompanion.add(tPoll);
                        } else {
                            this.FlutterError++;
                            this.WakelockPlusApiCompanionExternalSyntheticLambda1.lazySet(DisposableHelper.DISPOSED);
                            return;
                        }
                    } catch (Throwable th) {
                        this.IsEnabledMessageCompanion.add(th);
                        return;
                    }
                }
            }
        }
        this.ToggleMessageCompanion.onSubscribe(disposable);
    }

    @Override // io.reactivex.Observer
    public void onNext(T t) {
        if (!this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = true;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.get() == null) {
                this.IsEnabledMessageCompanion.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.WakelockPlusApi = Thread.currentThread();
        if (this.IsEnabledMessage != 2) {
            this.WakelockPlusApiCompanion.add(t);
            if (t == null) {
                this.IsEnabledMessageCompanion.add(new NullPointerException("onNext received a null value"));
            }
            this.ToggleMessageCompanion.onNext(t);
            return;
        }
        while (true) {
            try {
                T tPoll = this.Messages_gKt.poll();
                if (tPoll == null) {
                    return;
                } else {
                    this.WakelockPlusApiCompanion.add(tPoll);
                }
            } catch (Throwable th) {
                this.IsEnabledMessageCompanion.add(th);
                this.Messages_gKt.dispose();
                return;
            }
        }
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable th) {
        if (!this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = true;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.get() == null) {
                this.IsEnabledMessageCompanion.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.WakelockPlusApi = Thread.currentThread();
            if (th == null) {
                this.IsEnabledMessageCompanion.add(new NullPointerException("onError received a null Throwable"));
            } else {
                this.IsEnabledMessageCompanion.add(th);
            }
            this.ToggleMessageCompanion.onError(th);
        } finally {
            this.ColorUtils.countDown();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        if (!this.ColorUtilsCompanion) {
            this.ColorUtilsCompanion = true;
            if (this.WakelockPlusApiCompanionExternalSyntheticLambda1.get() == null) {
                this.IsEnabledMessageCompanion.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.WakelockPlusApi = Thread.currentThread();
            this.FlutterError++;
            this.ToggleMessageCompanion.onComplete();
        } finally {
            this.ColorUtils.countDown();
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.IsEnabledMessage(this.WakelockPlusApiCompanionExternalSyntheticLambda1);
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return DisposableHelper.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1.get());
    }

    @Override // io.reactivex.MaybeObserver
    public void onSuccess(T t) {
        onNext(t);
        onComplete();
    }
}
