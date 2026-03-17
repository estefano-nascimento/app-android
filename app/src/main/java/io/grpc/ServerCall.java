package io.grpc;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ServerCall<ReqT, RespT> {

    public static abstract class Listener<ReqT> {
        public void ColorUtils() {
        }

        public void ColorUtilsCompanion() {
        }

        public void FlutterError() {
        }

        public void FlutterError(ReqT reqt) {
        }

        public void IsEnabledMessageCompanion() {
        }
    }

    public abstract void ColorUtils(int i);

    public abstract void ColorUtils(Status status, Metadata metadata);

    public abstract void ColorUtilsCompanion(Metadata metadata);

    public void ColorUtilsCompanion(boolean z) {
    }

    public void FlutterError(String str) {
    }

    public boolean FlutterError() {
        return true;
    }

    public abstract boolean IsEnabledMessage();

    @Nullable
    public String IsEnabledMessageCompanion() {
        return null;
    }

    public abstract void IsEnabledMessageCompanion(RespT respt);

    public abstract MethodDescriptor<ReqT, RespT> Messages_gKt();

    public Attributes ColorUtils() {
        return Attributes.FlutterError;
    }
}
