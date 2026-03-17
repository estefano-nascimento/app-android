package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.fuseable.HasUpstreamPublisher;

/* JADX INFO: loaded from: classes5.dex */
abstract class AbstractFlowableWithUpstream<T, R> extends Flowable<R> implements HasUpstreamPublisher<T> {
    protected final Flowable<T> IsEnabledMessageCompanion;

    AbstractFlowableWithUpstream(Flowable<T> flowable) {
        this.IsEnabledMessageCompanion = (Flowable) ObjectHelper.ColorUtils(flowable, "source is null");
    }
}
