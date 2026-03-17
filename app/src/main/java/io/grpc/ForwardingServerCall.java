package io.grpc;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ForwardingServerCall<ReqT, RespT> extends PartialForwardingServerCall<ReqT, RespT> {
    @Override // io.grpc.PartialForwardingServerCall
    protected abstract ServerCall<ReqT, RespT> ColorUtilsCompanion();

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ Attributes ColorUtils() {
        return super.ColorUtils();
    }

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ void ColorUtils(int i) {
        super.ColorUtils(i);
    }

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ void ColorUtils(Status status, Metadata metadata) {
        super.ColorUtils(status, metadata);
    }

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ void ColorUtilsCompanion(Metadata metadata) {
        super.ColorUtilsCompanion(metadata);
    }

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ void ColorUtilsCompanion(boolean z) {
        super.ColorUtilsCompanion(z);
    }

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ void FlutterError(String str) {
        super.FlutterError(str);
    }

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ boolean FlutterError() {
        return super.FlutterError();
    }

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ boolean IsEnabledMessage() {
        return super.IsEnabledMessage();
    }

    @Override // io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
    public /* bridge */ /* synthetic */ String IsEnabledMessageCompanion() {
        return super.IsEnabledMessageCompanion();
    }

    @Override // io.grpc.PartialForwardingServerCall
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    @Override // io.grpc.ServerCall
    public void IsEnabledMessageCompanion(RespT respt) {
        ColorUtilsCompanion().IsEnabledMessageCompanion(respt);
    }

    public static abstract class SimpleForwardingServerCall<ReqT, RespT> extends ForwardingServerCall<ReqT, RespT> {
        private final ServerCall<ReqT, RespT> FlutterError;

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ Attributes ColorUtils() {
            return super.ColorUtils();
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ void ColorUtils(int i) {
            super.ColorUtils(i);
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ void ColorUtils(Status status, Metadata metadata) {
            super.ColorUtils(status, metadata);
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ void ColorUtilsCompanion(Metadata metadata) {
            super.ColorUtilsCompanion(metadata);
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ void ColorUtilsCompanion(boolean z) {
            super.ColorUtilsCompanion(z);
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ void FlutterError(String str) {
            super.FlutterError(str);
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ boolean FlutterError() {
            return super.FlutterError();
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ boolean IsEnabledMessage() {
            return super.IsEnabledMessage();
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public /* bridge */ /* synthetic */ String IsEnabledMessageCompanion() {
            return super.IsEnabledMessageCompanion();
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }

        public SimpleForwardingServerCall(ServerCall<ReqT, RespT> serverCall) {
            this.FlutterError = serverCall;
        }

        @Override // io.grpc.ServerCall
        public final MethodDescriptor<ReqT, RespT> Messages_gKt() {
            return this.FlutterError.Messages_gKt();
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall
        protected final ServerCall<ReqT, RespT> ColorUtilsCompanion() {
            return this.FlutterError;
        }
    }
}
