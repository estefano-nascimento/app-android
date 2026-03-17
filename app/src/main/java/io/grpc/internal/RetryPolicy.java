package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableSet;
import io.grpc.Status;
import java.util.Collection;
import java.util.Set;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
final class RetryPolicy {
    final double ColorUtils;
    final long ColorUtilsCompanion;

    @Nullable
    final Long FlutterError;
    final int IsEnabledMessage;
    final long IsEnabledMessageCompanion;
    final Set<Status.Code> ToggleMessage;

    RetryPolicy(int i, long j, long j2, double d, @Nullable Long l, @Nonnull Set<Status.Code> set) {
        this.IsEnabledMessage = i;
        this.IsEnabledMessageCompanion = j;
        this.ColorUtilsCompanion = j2;
        this.ColorUtils = d;
        this.FlutterError = l;
        this.ToggleMessage = ImmutableSet.copyOf((Collection) set);
    }

    public final int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.IsEnabledMessage), Long.valueOf(this.IsEnabledMessageCompanion), Long.valueOf(this.ColorUtilsCompanion), Double.valueOf(this.ColorUtils), this.FlutterError, this.ToggleMessage);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof RetryPolicy)) {
            return false;
        }
        RetryPolicy retryPolicy = (RetryPolicy) obj;
        return this.IsEnabledMessage == retryPolicy.IsEnabledMessage && this.IsEnabledMessageCompanion == retryPolicy.IsEnabledMessageCompanion && this.ColorUtilsCompanion == retryPolicy.ColorUtilsCompanion && Double.compare(this.ColorUtils, retryPolicy.ColorUtils) == 0 && Objects.equal(this.FlutterError, retryPolicy.FlutterError) && Objects.equal(this.ToggleMessage, retryPolicy.ToggleMessage);
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("maxAttempts", this.IsEnabledMessage).add("initialBackoffNanos", this.IsEnabledMessageCompanion).add("maxBackoffNanos", this.ColorUtilsCompanion).add("backoffMultiplier", this.ColorUtils).add("perAttemptRecvTimeoutNanos", this.FlutterError).add("retryableStatusCodes", this.ToggleMessage).toString();
    }
}
