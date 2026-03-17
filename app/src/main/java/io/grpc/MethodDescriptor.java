package io.grpc;

import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReferenceArray;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class MethodDescriptor<ReqT, RespT> {
    public final String ColorUtils;
    public final boolean ColorUtilsCompanion;
    public final Marshaller<RespT> FlutterError;
    public final Marshaller<ReqT> IsEnabledMessage;
    final boolean IsEnabledMessageCompanion;
    private final AtomicReferenceArray<Object> Messages_gKt;
    public final MethodType ToggleMessage;

    @Nullable
    final Object ToggleMessageCompanion;
    final boolean WakelockPlusApi;

    @Nullable
    public final String WakelockPlusApiCompanion;

    public interface Marshaller<T> {
        T ColorUtils(InputStream inputStream);

        InputStream FlutterError(T t);
    }

    public enum MethodType {
        UNARY,
        CLIENT_STREAMING,
        SERVER_STREAMING,
        BIDI_STREAMING,
        UNKNOWN
    }

    public interface PrototypeMarshaller<T> extends ReflectableMarshaller<T> {
    }

    public interface ReflectableMarshaller<T> extends Marshaller<T> {
    }

    /* synthetic */ MethodDescriptor(MethodType methodType, String str, Marshaller marshaller, Marshaller marshaller2, Object obj, boolean z, boolean z2, boolean z3, byte b) {
        this(methodType, str, marshaller, marshaller2, obj, z, z2, z3);
    }

    private MethodDescriptor(MethodType methodType, String str, Marshaller<ReqT> marshaller, Marshaller<RespT> marshaller2, Object obj, boolean z, boolean z2, boolean z3) {
        this.Messages_gKt = new AtomicReferenceArray<>(2);
        this.ToggleMessage = (MethodType) Preconditions.checkNotNull(methodType, "type");
        this.ColorUtils = (String) Preconditions.checkNotNull(str, "fullMethodName");
        int iLastIndexOf = ((String) Preconditions.checkNotNull(str, "fullMethodName")).lastIndexOf(47);
        this.WakelockPlusApiCompanion = iLastIndexOf == -1 ? null : str.substring(0, iLastIndexOf);
        this.IsEnabledMessage = (Marshaller) Preconditions.checkNotNull(marshaller, "requestMarshaller");
        this.FlutterError = (Marshaller) Preconditions.checkNotNull(marshaller2, "responseMarshaller");
        this.ToggleMessageCompanion = obj;
        this.IsEnabledMessageCompanion = z;
        this.ColorUtilsCompanion = z2;
        this.WakelockPlusApi = z3;
    }

    public static String IsEnabledMessageCompanion(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append((String) Preconditions.checkNotNull(str, "fullServiceName"));
        sb.append("/");
        sb.append((String) Preconditions.checkNotNull(str2, "methodName"));
        return sb.toString();
    }

    @Nullable
    public static String ColorUtilsCompanion(String str) {
        int iLastIndexOf = ((String) Preconditions.checkNotNull(str, "fullMethodName")).lastIndexOf(47);
        if (iLastIndexOf == -1) {
            return null;
        }
        return str.substring(0, iLastIndexOf);
    }

    public static final class Builder<ReqT, RespT> {
        boolean ColorUtils;
        boolean ColorUtilsCompanion;
        public Marshaller<RespT> FlutterError;
        public Marshaller<ReqT> IsEnabledMessage;
        public String IsEnabledMessageCompanion;
        public boolean Messages_gKt;
        Object ToggleMessage;
        public MethodType ToggleMessageCompanion;

        /* synthetic */ Builder(byte b) {
            this();
        }

        private Builder() {
        }

        @CheckReturnValue
        public final MethodDescriptor<ReqT, RespT> IsEnabledMessageCompanion() {
            return new MethodDescriptor<>(this.ToggleMessageCompanion, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.FlutterError, this.ToggleMessage, this.ColorUtilsCompanion, this.ColorUtils, this.Messages_gKt, (byte) 0);
        }
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("fullMethodName", this.ColorUtils).add("type", this.ToggleMessage).add("idempotent", this.IsEnabledMessageCompanion).add("safe", this.ColorUtilsCompanion).add("sampledToLocalTracing", this.WakelockPlusApi).add("requestMarshaller", this.IsEnabledMessage).add("responseMarshaller", this.FlutterError).add("schemaDescriptor", this.ToggleMessageCompanion).omitNullValues().toString();
    }

    @CheckReturnValue
    public static <ReqT, RespT> Builder<ReqT, RespT> IsEnabledMessage() {
        Builder<ReqT, RespT> builder = new Builder<>((byte) 0);
        builder.IsEnabledMessage = null;
        builder.FlutterError = null;
        return builder;
    }
}
