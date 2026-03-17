package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.disposables.Disposable;
import io.reactivex.flowables.ConnectableFlowable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.atomic.AtomicInteger;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class FlowableAutoConnect<T> extends Flowable<T> {
    final int ColorUtils;
    final AtomicInteger FlutterError;
    final ConnectableFlowable<? extends T> IsEnabledMessage;
    final Consumer<? super Disposable> IsEnabledMessageCompanion;

    @Override // io.reactivex.Flowable
    public final void subscribeActual(Subscriber<? super T> subscriber) {
        this.IsEnabledMessage.subscribe((Subscriber<? super Object>) subscriber);
        if (this.FlutterError.incrementAndGet() == this.ColorUtils) {
            this.IsEnabledMessage.ColorUtils(this.IsEnabledMessageCompanion);
        }
    }
}
