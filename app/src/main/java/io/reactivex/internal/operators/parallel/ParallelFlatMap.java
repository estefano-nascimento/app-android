package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelFlatMap<T, R> extends ParallelFlowable<R> {
    final ParallelFlowable<T> ColorUtils;
    final boolean ColorUtilsCompanion;
    final int FlutterError;
    final Function<? super T, ? extends Publisher<? extends R>> IsEnabledMessage;
    final int IsEnabledMessageCompanion;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.ColorUtils.FlutterError();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super R>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                subscriberArr2[i] = FlowableFlatMap.ColorUtilsCompanion(subscriberArr[i], this.IsEnabledMessage, this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError);
            }
            this.ColorUtils.FlutterError(subscriberArr2);
        }
    }
}
