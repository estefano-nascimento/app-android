package io.grpc.internal;

import com.google.common.base.Charsets;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.InternalMetadata;
import io.grpc.InternalStatus;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.internal.AbstractClientStream;
import java.nio.charset.Charset;
import javax.annotation.Nullable;
import okhttp3.internal.http2.Header;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Http2ClientStreamTransportState extends AbstractClientStream.TransportState {
    private static final Metadata.Key<Integer> IsEnabledMessage;
    private static final InternalMetadata.TrustedAsciiMarshaller<Integer> WakelockPlusApiCompanion;
    private Charset Messages_gKt;
    private Status ToggleMessage;
    private boolean ToggleMessageCompanion;
    private Metadata WakelockPlusApi;

    protected abstract void FlutterError(Status status, boolean z, Metadata metadata);

    @Override // io.grpc.internal.AbstractClientStream.TransportState, io.grpc.internal.MessageDeframer.Listener
    public /* bridge */ /* synthetic */ void ColorUtilsCompanion(boolean z) {
        super.ColorUtilsCompanion(z);
    }

    static {
        InternalMetadata.TrustedAsciiMarshaller<Integer> trustedAsciiMarshaller = new InternalMetadata.TrustedAsciiMarshaller<Integer>() { // from class: io.grpc.internal.Http2ClientStreamTransportState.1
            @Override // io.grpc.Metadata.TrustedAsciiMarshaller
            public final /* synthetic */ byte[] IsEnabledMessage(Object obj) {
                throw new UnsupportedOperationException();
            }

            @Override // io.grpc.Metadata.TrustedAsciiMarshaller
            public final /* synthetic */ Object IsEnabledMessage(byte[] bArr) {
                if (bArr.length >= 3) {
                    return Integer.valueOf(((bArr[0] - 48) * 100) + ((bArr[1] - 48) * 10) + (bArr[2] - 48));
                }
                throw new NumberFormatException("Malformed status code ".concat(new String(bArr, InternalMetadata.ColorUtils)));
            }
        };
        WakelockPlusApiCompanion = trustedAsciiMarshaller;
        IsEnabledMessage = InternalMetadata.ColorUtilsCompanion(Header.RESPONSE_STATUS_UTF8, trustedAsciiMarshaller);
    }

    public Http2ClientStreamTransportState(int i, StatsTraceContext statsTraceContext, TransportTracer transportTracer) {
        super(i, statsTraceContext, transportTracer);
        this.Messages_gKt = Charsets.UTF_8;
    }

    /* JADX WARN: Finally extract failed */
    protected final void IsEnabledMessageCompanion(Metadata metadata) {
        Preconditions.checkNotNull(metadata, "headers");
        Status status = this.ToggleMessage;
        if (status != null) {
            StringBuilder sb = new StringBuilder("headers: ");
            sb.append(metadata);
            this.ToggleMessage = status.IsEnabledMessage(sb.toString());
            return;
        }
        try {
            if (this.ToggleMessageCompanion) {
                Status status2 = Status.WakelockPlusApi;
                if (!Objects.equal(status2.ICustomTabsServiceDefault, "Received headers twice")) {
                    status2 = new Status(status2.ICustomTabsCallbackStub, "Received headers twice", status2.ICustomTabsCallback);
                }
                this.ToggleMessage = status2;
                StringBuilder sb2 = new StringBuilder("headers: ");
                sb2.append(metadata);
                this.ToggleMessage = status2.IsEnabledMessage(sb2.toString());
                this.WakelockPlusApi = metadata;
                this.Messages_gKt = IsEnabledMessage(metadata);
                return;
            }
            Metadata.Key<Integer> key = IsEnabledMessage;
            Integer num = (Integer) metadata.IsEnabledMessage(key);
            if (num != null && num.intValue() >= 100 && num.intValue() < 200) {
                Status status3 = this.ToggleMessage;
                if (status3 != null) {
                    StringBuilder sb3 = new StringBuilder("headers: ");
                    sb3.append(metadata);
                    this.ToggleMessage = status3.IsEnabledMessage(sb3.toString());
                    this.WakelockPlusApi = metadata;
                    this.Messages_gKt = IsEnabledMessage(metadata);
                    return;
                }
                return;
            }
            this.ToggleMessageCompanion = true;
            Status statusColorUtils = ColorUtils(metadata);
            this.ToggleMessage = statusColorUtils;
            if (statusColorUtils != null) {
                if (statusColorUtils != null) {
                    StringBuilder sb4 = new StringBuilder("headers: ");
                    sb4.append(metadata);
                    this.ToggleMessage = statusColorUtils.IsEnabledMessage(sb4.toString());
                    this.WakelockPlusApi = metadata;
                    this.Messages_gKt = IsEnabledMessage(metadata);
                    return;
                }
                return;
            }
            metadata.ColorUtils(key);
            metadata.ColorUtils(InternalStatus.IsEnabledMessage);
            metadata.ColorUtils(InternalStatus.IsEnabledMessageCompanion);
            ColorUtilsCompanion(metadata);
            Status status4 = this.ToggleMessage;
            if (status4 != null) {
                StringBuilder sb5 = new StringBuilder("headers: ");
                sb5.append(metadata);
                this.ToggleMessage = status4.IsEnabledMessage(sb5.toString());
                this.WakelockPlusApi = metadata;
                this.Messages_gKt = IsEnabledMessage(metadata);
            }
        } catch (Throwable th) {
            Status status5 = this.ToggleMessage;
            if (status5 != null) {
                StringBuilder sb6 = new StringBuilder("headers: ");
                sb6.append(metadata);
                this.ToggleMessage = status5.IsEnabledMessage(sb6.toString());
                this.WakelockPlusApi = metadata;
                this.Messages_gKt = IsEnabledMessage(metadata);
            }
            throw th;
        }
    }

    public final void FlutterError(ReadableBuffer readableBuffer, boolean z) {
        Status status = this.ToggleMessage;
        if (status != null) {
            StringBuilder sb = new StringBuilder("DATA-----------------------------\n");
            sb.append(ReadableBuffers.ColorUtils(readableBuffer, this.Messages_gKt));
            this.ToggleMessage = status.IsEnabledMessage(sb.toString());
            readableBuffer.close();
            if (this.ToggleMessage.ICustomTabsServiceDefault.length() > 1000 || z) {
                FlutterError(this.ToggleMessage, false, this.WakelockPlusApi);
                return;
            }
            return;
        }
        if (!this.ToggleMessageCompanion) {
            Status status2 = Status.WakelockPlusApi;
            if (!Objects.equal(status2.ICustomTabsServiceDefault, "headers not received before payload")) {
                status2 = new Status(status2.ICustomTabsCallbackStub, "headers not received before payload", status2.ICustomTabsCallback);
            }
            FlutterError(status2, false, new Metadata());
            return;
        }
        int iColorUtilsCompanion = readableBuffer.ColorUtilsCompanion();
        ColorUtilsCompanion(readableBuffer);
        if (z) {
            if (iColorUtilsCompanion > 0) {
                Status status3 = Status.WakelockPlusApi;
                if (!Objects.equal(status3.ICustomTabsServiceDefault, "Received unexpected EOS on non-empty DATA frame from server")) {
                    status3 = new Status(status3.ICustomTabsCallbackStub, "Received unexpected EOS on non-empty DATA frame from server", status3.ICustomTabsCallback);
                }
                this.ToggleMessage = status3;
            } else {
                Status status4 = Status.WakelockPlusApi;
                if (!Objects.equal(status4.ICustomTabsServiceDefault, "Received unexpected EOS on empty DATA frame from server")) {
                    status4 = new Status(status4.ICustomTabsCallbackStub, "Received unexpected EOS on empty DATA frame from server", status4.ICustomTabsCallback);
                }
                this.ToggleMessage = status4;
            }
            Metadata metadata = new Metadata();
            this.WakelockPlusApi = metadata;
            IsEnabledMessage(this.ToggleMessage, false, metadata);
        }
    }

    protected final void FlutterError(Metadata metadata) {
        Status status;
        Preconditions.checkNotNull(metadata, "trailers");
        if (this.ToggleMessage == null && !this.ToggleMessageCompanion) {
            Status statusColorUtils = ColorUtils(metadata);
            this.ToggleMessage = statusColorUtils;
            if (statusColorUtils != null) {
                this.WakelockPlusApi = metadata;
            }
        }
        Status status2 = this.ToggleMessage;
        if (status2 != null) {
            StringBuilder sb = new StringBuilder("trailers: ");
            sb.append(metadata);
            Status statusIsEnabledMessage = status2.IsEnabledMessage(sb.toString());
            this.ToggleMessage = statusIsEnabledMessage;
            FlutterError(statusIsEnabledMessage, false, this.WakelockPlusApi);
            return;
        }
        Status statusIsEnabledMessage2 = (Status) metadata.IsEnabledMessage(InternalStatus.IsEnabledMessage);
        if (statusIsEnabledMessage2 != null) {
            String str = (String) metadata.IsEnabledMessage(InternalStatus.IsEnabledMessageCompanion);
            if (!Objects.equal(statusIsEnabledMessage2.ICustomTabsServiceDefault, str)) {
                statusIsEnabledMessage2 = new Status(statusIsEnabledMessage2.ICustomTabsCallbackStub, str, statusIsEnabledMessage2.ICustomTabsCallback);
            }
        } else if (this.ToggleMessageCompanion) {
            statusIsEnabledMessage2 = Status.ICustomTabsCallbackDefault;
            if (!Objects.equal(statusIsEnabledMessage2.ICustomTabsServiceDefault, "missing GRPC status in response")) {
                statusIsEnabledMessage2 = new Status(statusIsEnabledMessage2.ICustomTabsCallbackStub, "missing GRPC status in response", statusIsEnabledMessage2.ICustomTabsCallback);
            }
        } else {
            Integer num = (Integer) metadata.IsEnabledMessage(IsEnabledMessage);
            if (num != null) {
                status = GrpcUtil.FlutterError(num.intValue());
            } else {
                status = Status.WakelockPlusApi;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "missing HTTP status code")) {
                    status = new Status(status.ICustomTabsCallbackStub, "missing HTTP status code", status.ICustomTabsCallback);
                }
            }
            statusIsEnabledMessage2 = status.IsEnabledMessage("missing GRPC status, inferred error from HTTP status code");
        }
        metadata.ColorUtils(IsEnabledMessage);
        metadata.ColorUtils(InternalStatus.IsEnabledMessage);
        metadata.ColorUtils(InternalStatus.IsEnabledMessageCompanion);
        ColorUtilsCompanion(metadata, statusIsEnabledMessage2);
    }

    @Nullable
    private static Status ColorUtils(Metadata metadata) {
        Integer num = (Integer) metadata.IsEnabledMessage(IsEnabledMessage);
        if (num == null) {
            Status status = Status.WakelockPlusApi;
            return Objects.equal(status.ICustomTabsServiceDefault, "Missing HTTP status code") ? status : new Status(status.ICustomTabsCallbackStub, "Missing HTTP status code", status.ICustomTabsCallback);
        }
        String str = (String) metadata.IsEnabledMessage(GrpcUtil.ToggleMessage);
        if (GrpcUtil.IsEnabledMessage(str)) {
            return null;
        }
        Status statusFlutterError = GrpcUtil.FlutterError(num.intValue());
        StringBuilder sb = new StringBuilder("invalid content-type: ");
        sb.append(str);
        return statusFlutterError.IsEnabledMessage(sb.toString());
    }

    private static Charset IsEnabledMessage(Metadata metadata) {
        String str = (String) metadata.IsEnabledMessage(GrpcUtil.ToggleMessage);
        if (str != null) {
            try {
                return Charset.forName(str.split("charset=", 2)[r2.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return Charsets.UTF_8;
    }
}
