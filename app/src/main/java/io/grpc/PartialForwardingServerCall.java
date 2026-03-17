package io.grpc;

import com.google.common.base.MoreObjects;

/* JADX INFO: loaded from: classes10.dex */
abstract class PartialForwardingServerCall<ReqT, RespT> extends ServerCall<ReqT, RespT> {
    protected abstract ServerCall<?, ?> ColorUtilsCompanion();

    PartialForwardingServerCall() {
    }

    @Override // io.grpc.ServerCall
    public void ColorUtils(int i) {
        ColorUtilsCompanion().ColorUtils(i);
    }

    @Override // io.grpc.ServerCall
    public void ColorUtilsCompanion(Metadata metadata) {
        ColorUtilsCompanion().ColorUtilsCompanion(metadata);
    }

    @Override // io.grpc.ServerCall
    public boolean FlutterError() {
        return ColorUtilsCompanion().FlutterError();
    }

    @Override // io.grpc.ServerCall
    public void ColorUtils(Status status, Metadata metadata) {
        ColorUtilsCompanion().ColorUtils(status, metadata);
    }

    @Override // io.grpc.ServerCall
    public boolean IsEnabledMessage() {
        return ColorUtilsCompanion().IsEnabledMessage();
    }

    @Override // io.grpc.ServerCall
    public void ColorUtilsCompanion(boolean z) {
        ColorUtilsCompanion().ColorUtilsCompanion(z);
    }

    @Override // io.grpc.ServerCall
    public void FlutterError(String str) {
        ColorUtilsCompanion().FlutterError(str);
    }

    @Override // io.grpc.ServerCall
    public Attributes ColorUtils() {
        return ColorUtilsCompanion().ColorUtils();
    }

    @Override // io.grpc.ServerCall
    public String IsEnabledMessageCompanion() {
        return ColorUtilsCompanion().IsEnabledMessageCompanion();
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("delegate", ColorUtilsCompanion()).toString();
    }
}
