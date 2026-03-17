package io.grpc;

import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class InternalConfigSelector {
    public static final Attributes.Key<InternalConfigSelector> IsEnabledMessageCompanion = Attributes.Key.FlutterError("internal:io.grpc.config-selector");

    public abstract Result ColorUtilsCompanion();

    public static final class Result {
        public final Object ColorUtils;
        public final Status ColorUtilsCompanion;

        @Nullable
        public ClientInterceptor IsEnabledMessage;

        public /* synthetic */ Result(Status status, Object obj, ClientInterceptor clientInterceptor, byte b) {
            this(status, obj, clientInterceptor);
        }

        private Result(Status status, Object obj, ClientInterceptor clientInterceptor) {
            this.ColorUtilsCompanion = (Status) Preconditions.checkNotNull(status, "status");
            this.ColorUtils = obj;
            this.IsEnabledMessage = clientInterceptor;
        }

        public static Builder IsEnabledMessage() {
            return new Builder((byte) 0);
        }

        public static final class Builder {
            public Object ColorUtils;
            public ClientInterceptor FlutterError;

            /* synthetic */ Builder(byte b) {
                this();
            }

            private Builder() {
            }
        }
    }
}
