package com.google.common.collect;

import com.google.common.collect.CollectCollectors;
import java.util.function.Function;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class CollectCollectors$$ExternalSyntheticLambda30 implements Function {
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return ((CollectCollectors.EnumMapAccumulator) obj).toImmutableMap();
    }
}
