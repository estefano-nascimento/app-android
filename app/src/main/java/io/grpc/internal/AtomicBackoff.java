package io.grpc.internal;

import com.google.common.base.Preconditions;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
public final class AtomicBackoff {
    private static final Logger IsEnabledMessage = Logger.getLogger(AtomicBackoff.class.getName());
    private final String ColorUtilsCompanion;
    public final AtomicLong IsEnabledMessageCompanion;

    public AtomicBackoff(String str, long j) {
        AtomicLong atomicLong = new AtomicLong();
        this.IsEnabledMessageCompanion = atomicLong;
        Preconditions.checkArgument(j > 0, "value must be positive");
        this.ColorUtilsCompanion = str;
        atomicLong.set(j);
    }

    public final class State {
        public final long IsEnabledMessageCompanion;

        public /* synthetic */ State(AtomicBackoff atomicBackoff, long j, byte b) {
            this(j);
        }

        private State(long j) {
            this.IsEnabledMessageCompanion = j;
        }
    }
}
