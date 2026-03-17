package io.reactivex.internal.operators.parallel;

import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableConcatMap;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.parallel.ParallelFlowable;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes11.dex */
public final class ParallelConcatMap<T, R> extends ParallelFlowable<R> {
    final Function<? super T, ? extends Publisher<? extends R>> ColorUtils;
    final ErrorMode FlutterError;
    final int IsEnabledMessage;
    final ParallelFlowable<T> IsEnabledMessageCompanion;

    @Override // io.reactivex.parallel.ParallelFlowable
    public final int FlutterError() {
        return this.IsEnabledMessageCompanion.FlutterError();
    }

    @Override // io.reactivex.parallel.ParallelFlowable
    public final void FlutterError(Subscriber<? super R>[] subscriberArr) {
        if (ColorUtils(subscriberArr)) {
            int length = subscriberArr.length;
            Subscriber<? super T>[] subscriberArr2 = new Subscriber[length];
            for (int i = 0; i < length; i++) {
                subscriberArr2[i] = FlowableConcatMap.IsEnabledMessage(subscriberArr[i], this.ColorUtils, this.IsEnabledMessage, this.FlutterError);
            }
            this.IsEnabledMessageCompanion.FlutterError(subscriberArr2);
        }
    }
}
