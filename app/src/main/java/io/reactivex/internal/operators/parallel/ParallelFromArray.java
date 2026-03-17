package io.reactivex.internal.operators.parallel;

import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelFromArray<T> extends ParallelFlowable<T> {
    final Publisher<T>[] ColorUtils;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.ColorUtils.length;
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super T>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            for (int i = 0; i < length; i++) {
                this.ColorUtils[i].subscribe(subscriberArr[i]);
            }
        }
    }
}
