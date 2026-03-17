package io.grpc.internal;

import com.google.common.base.Objects;
import io.grpc.Attributes;
import io.grpc.MethodDescriptor;
import io.grpc.ServerStreamTracer;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class ServerCallInfoImpl<ReqT, RespT> extends ServerStreamTracer.ServerCallInfo<ReqT, RespT> {
    private final Attributes ColorUtils;
    private final String ColorUtilsCompanion;
    private final MethodDescriptor<ReqT, RespT> IsEnabledMessageCompanion;

    ServerCallInfoImpl(MethodDescriptor<ReqT, RespT> methodDescriptor, Attributes attributes, @Nullable String str) {
        this.IsEnabledMessageCompanion = methodDescriptor;
        this.ColorUtils = attributes;
        this.ColorUtilsCompanion = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ServerCallInfoImpl)) {
            return false;
        }
        ServerCallInfoImpl serverCallInfoImpl = (ServerCallInfoImpl) obj;
        return Objects.equal(this.IsEnabledMessageCompanion, serverCallInfoImpl.IsEnabledMessageCompanion) && Objects.equal(this.ColorUtils, serverCallInfoImpl.ColorUtils) && Objects.equal(this.ColorUtilsCompanion, serverCallInfoImpl.ColorUtilsCompanion);
    }

    public final int hashCode() {
        return Objects.hashCode(this.IsEnabledMessageCompanion, this.ColorUtils, this.ColorUtilsCompanion);
    }

    @Override // io.grpc.ServerStreamTracer.ServerCallInfo
    public final MethodDescriptor<ReqT, RespT> ColorUtilsCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // io.grpc.ServerStreamTracer.ServerCallInfo
    @Nullable
    public final String IsEnabledMessageCompanion() {
        return this.ColorUtilsCompanion;
    }

    @Override // io.grpc.ServerStreamTracer.ServerCallInfo
    public final Attributes FlutterError() {
        return this.ColorUtils;
    }
}
