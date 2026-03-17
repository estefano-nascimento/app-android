package io.grpc.internal;

import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InUseStateAggregator<T> {
    final Set<T> IsEnabledMessageCompanion = Collections.newSetFromMap(new IdentityHashMap());

    protected abstract void ColorUtils();

    protected abstract void IsEnabledMessage();

    public final void IsEnabledMessageCompanion(T t, boolean z) {
        int size = this.IsEnabledMessageCompanion.size();
        if (z) {
            this.IsEnabledMessageCompanion.add(t);
            if (size == 0) {
                IsEnabledMessage();
                return;
            }
            return;
        }
        if (this.IsEnabledMessageCompanion.remove(t) && size == 1) {
            ColorUtils();
        }
    }
}
