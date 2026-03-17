package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ClientStreamTracer extends StreamTracer {

    public static abstract class Factory {
        public ClientStreamTracer ColorUtils() {
            throw new UnsupportedOperationException("Not implemented");
        }
    }

    public static final class StreamInfo {
        private final CallOptions ColorUtils;
        private final boolean FlutterError;
        private final int IsEnabledMessageCompanion;

        public StreamInfo(CallOptions callOptions, int i, boolean z) {
            this.ColorUtils = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions");
            this.IsEnabledMessageCompanion = i;
            this.FlutterError = z;
        }

        public static Builder FlutterError() {
            return new Builder();
        }

        public final String toString() {
            return MoreObjects.toStringHelper(this).add("callOptions", this.ColorUtils).add("previousAttempts", this.IsEnabledMessageCompanion).add("isTransparentRetry", this.FlutterError).toString();
        }

        public static final class Builder {
            public CallOptions ColorUtils = CallOptions.FlutterError;
            public boolean ColorUtilsCompanion;
            public int FlutterError;

            Builder() {
            }
        }
    }
}
