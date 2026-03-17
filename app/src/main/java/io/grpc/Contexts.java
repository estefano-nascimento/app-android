package io.grpc;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.ForwardingServerCallListener;
import io.grpc.Status;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
public final class Contexts {
    private Contexts() {
    }

    /* JADX INFO: loaded from: classes10.dex */
    static class ContextualizedServerCallListener<ReqT> extends ForwardingServerCallListener.SimpleForwardingServerCallListener<ReqT> {
        private final Context ColorUtils;

        @Override // io.grpc.ForwardingServerCallListener, io.grpc.ServerCall.Listener
        public final void FlutterError(ReqT reqt) {
            Context contextFlutterError = this.ColorUtils.FlutterError();
            try {
                super.FlutterError(reqt);
            } finally {
                this.ColorUtils.IsEnabledMessageCompanion(contextFlutterError);
            }
        }

        @Override // io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener, io.grpc.ForwardingServerCallListener, io.grpc.PartialForwardingServerCallListener, io.grpc.ServerCall.Listener
        public final void IsEnabledMessageCompanion() {
            Context contextFlutterError = this.ColorUtils.FlutterError();
            try {
                super.IsEnabledMessageCompanion();
            } finally {
                this.ColorUtils.IsEnabledMessageCompanion(contextFlutterError);
            }
        }

        @Override // io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener, io.grpc.ForwardingServerCallListener, io.grpc.PartialForwardingServerCallListener, io.grpc.ServerCall.Listener
        public final void ColorUtilsCompanion() {
            Context contextFlutterError = this.ColorUtils.FlutterError();
            try {
                super.ColorUtilsCompanion();
            } finally {
                this.ColorUtils.IsEnabledMessageCompanion(contextFlutterError);
            }
        }

        @Override // io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener, io.grpc.ForwardingServerCallListener, io.grpc.PartialForwardingServerCallListener, io.grpc.ServerCall.Listener
        public final void ColorUtils() {
            Context contextFlutterError = this.ColorUtils.FlutterError();
            try {
                super.ColorUtils();
            } finally {
                this.ColorUtils.IsEnabledMessageCompanion(contextFlutterError);
            }
        }

        @Override // io.grpc.ForwardingServerCallListener.SimpleForwardingServerCallListener, io.grpc.ForwardingServerCallListener, io.grpc.PartialForwardingServerCallListener, io.grpc.ServerCall.Listener
        public final void FlutterError() {
            Context contextFlutterError = this.ColorUtils.FlutterError();
            try {
                super.FlutterError();
            } finally {
                this.ColorUtils.IsEnabledMessageCompanion(contextFlutterError);
            }
        }
    }

    public static Status IsEnabledMessage(Context context) {
        Preconditions.checkNotNull(context, "context must not be null");
        if (!context.IsEnabledMessageCompanion()) {
            return null;
        }
        Throwable thColorUtils = context.ColorUtils();
        if (thColorUtils == null) {
            Status status = Status.IsEnabledMessage;
            return Objects.equal(status.ICustomTabsServiceDefault, "io.grpc.Context was cancelled without error") ? status : new Status(status.ICustomTabsCallbackStub, "io.grpc.Context was cancelled without error", status.ICustomTabsCallback);
        }
        if (thColorUtils instanceof TimeoutException) {
            Status status2 = Status.ToggleMessage;
            String message = thColorUtils.getMessage();
            if (!Objects.equal(status2.ICustomTabsServiceDefault, message)) {
                status2 = new Status(status2.ICustomTabsCallbackStub, message, status2.ICustomTabsCallback);
            }
            return Objects.equal(status2.ICustomTabsCallback, thColorUtils) ? status2 : new Status(status2.ICustomTabsCallbackStub, status2.ICustomTabsServiceDefault, thColorUtils);
        }
        Status statusFlutterError = Status.FlutterError(thColorUtils);
        if (!Status.Code.UNKNOWN.equals(statusFlutterError.ICustomTabsCallbackStub) || statusFlutterError.ICustomTabsCallback != thColorUtils) {
            return Objects.equal(statusFlutterError.ICustomTabsCallback, thColorUtils) ? statusFlutterError : new Status(statusFlutterError.ICustomTabsCallbackStub, statusFlutterError.ICustomTabsServiceDefault, thColorUtils);
        }
        Status status3 = Status.IsEnabledMessage;
        if (!Objects.equal(status3.ICustomTabsServiceDefault, "Context cancelled")) {
            status3 = new Status(status3.ICustomTabsCallbackStub, "Context cancelled", status3.ICustomTabsCallback);
        }
        return Objects.equal(status3.ICustomTabsCallback, thColorUtils) ? status3 : new Status(status3.ICustomTabsCallbackStub, status3.ICustomTabsServiceDefault, thColorUtils);
    }
}
