package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableSet;
import io.grpc.Status;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class HedgingPolicy {
    final long ColorUtils;
    final int IsEnabledMessage;
    final Set<Status.Code> IsEnabledMessageCompanion;

    HedgingPolicy(int i, long j, Set<Status.Code> set) {
        this.IsEnabledMessage = i;
        this.ColorUtils = j;
        this.IsEnabledMessageCompanion = ImmutableSet.copyOf((Collection) set);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HedgingPolicy hedgingPolicy = (HedgingPolicy) obj;
        return this.IsEnabledMessage == hedgingPolicy.IsEnabledMessage && this.ColorUtils == hedgingPolicy.ColorUtils && Objects.equal(this.IsEnabledMessageCompanion, hedgingPolicy.IsEnabledMessageCompanion);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.IsEnabledMessage), Long.valueOf(this.ColorUtils), this.IsEnabledMessageCompanion);
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("maxAttempts", this.IsEnabledMessage).add("hedgingDelayNanos", this.ColorUtils).add("nonFatalStatusCodes", this.IsEnabledMessageCompanion).toString();
    }
}
