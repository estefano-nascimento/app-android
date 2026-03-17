package io.grpc.internal;

import com.google.common.base.Preconditions;
import io.grpc.internal.BackoffPolicy;
import java.util.Random;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class ExponentialBackoffPolicy implements BackoffPolicy {
    private Random ToggleMessage = new Random();
    private long IsEnabledMessageCompanion = TimeUnit.SECONDS.toNanos(1);
    private long ColorUtilsCompanion = TimeUnit.MINUTES.toNanos(2);
    private double IsEnabledMessage = 1.6d;
    private double ColorUtils = 0.2d;
    private long FlutterError = this.IsEnabledMessageCompanion;

    public static final class Provider implements BackoffPolicy.Provider {
        @Override // io.grpc.internal.BackoffPolicy.Provider
        public final BackoffPolicy IsEnabledMessageCompanion() {
            return new ExponentialBackoffPolicy();
        }
    }

    @Override // io.grpc.internal.BackoffPolicy
    public final long ColorUtils() {
        long j = this.FlutterError;
        double d = j;
        this.FlutterError = Math.min((long) (this.IsEnabledMessage * d), this.ColorUtilsCompanion);
        double d2 = this.ColorUtils;
        double d3 = (-d2) * d;
        double d4 = d2 * d;
        Preconditions.checkArgument(d4 >= d3);
        return j + ((long) ((this.ToggleMessage.nextDouble() * (d4 - d3)) + d3));
    }
}
