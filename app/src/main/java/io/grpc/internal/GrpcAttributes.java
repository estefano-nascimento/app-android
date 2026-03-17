package io.grpc.internal;

import io.grpc.Attributes;
import io.grpc.SecurityLevel;

/* JADX INFO: loaded from: classes5.dex */
public final class GrpcAttributes {
    public static final Attributes.Key<SecurityLevel> ColorUtilsCompanion = Attributes.Key.FlutterError("io.grpc.internal.GrpcAttributes.securityLevel");
    public static final Attributes.Key<Attributes> IsEnabledMessage = Attributes.Key.FlutterError("io.grpc.internal.GrpcAttributes.clientEagAttrs");

    private GrpcAttributes() {
    }
}
