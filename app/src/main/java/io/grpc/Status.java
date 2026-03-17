package io.grpc;

import com.dynatrace.android.agent.Global;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import io.grpc.Metadata;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.TreeMap;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@CheckReturnValue
public final class Status {
    public static final Status ArtificialStackFrames;
    static final Metadata.Key<Status> ColorUtils;
    public static final Status ColorUtilsCompanion;
    public static final Status CoroutineDebuggingKt;
    public static final Status FlutterError;
    public static final Status ICustomTabsCallbackDefault;
    private static final List<Status> ICustomTabsCallbackStubProxy;
    private static final boolean ICustomTabsCallback_Parcel = Boolean.parseBoolean(System.getProperty("io.grpc.Status.failOnEqualsForTest", "false"));
    private static final Metadata.TrustedAsciiMarshaller<String> ICustomTabsService;
    public static final Status IsEnabledMessage;
    public static final Status IsEnabledMessageCompanion;
    public static final Status Messages_gKt;
    public static final Status ToggleMessage;
    static final Metadata.Key<String> ToggleMessageCompanion;
    public static final Status WakelockPlusApi;
    public static final Status WakelockPlusApiCodec;
    public static final Status WakelockPlusApiCompanion;
    public static final Status WakelockPlusApiCompanionExternalSyntheticLambda0;
    public static final Status WakelockPlusApiCompanionExternalSyntheticLambda1;
    public static final Status WakelockPlusApiCompanioncodec2;
    public static final Status _BOUNDARY;
    public static final Status _CREATION;
    public final Throwable ICustomTabsCallback;
    public final Code ICustomTabsCallbackStub;
    public final String ICustomTabsServiceDefault;

    public enum Code {
        OK(0),
        CANCELLED(1),
        UNKNOWN(2),
        INVALID_ARGUMENT(3),
        DEADLINE_EXCEEDED(4),
        NOT_FOUND(5),
        ALREADY_EXISTS(6),
        PERMISSION_DENIED(7),
        RESOURCE_EXHAUSTED(8),
        FAILED_PRECONDITION(9),
        ABORTED(10),
        OUT_OF_RANGE(11),
        UNIMPLEMENTED(12),
        INTERNAL(13),
        UNAVAILABLE(14),
        DATA_LOSS(15),
        UNAUTHENTICATED(16);

        private final byte[] ICustomTabsCallback;
        public final int _BOUNDARY;

        Code(int i) {
            this._BOUNDARY = i;
            this.ICustomTabsCallback = Integer.toString(i).getBytes(Charsets.US_ASCII);
        }
    }

    static {
        TreeMap treeMap = new TreeMap();
        byte b = 0;
        for (Code code : Code.values()) {
            Status status = (Status) treeMap.put(Integer.valueOf(code._BOUNDARY), new Status(code));
            if (status != null) {
                StringBuilder sb = new StringBuilder("Code value duplication between ");
                sb.append(status.ICustomTabsCallbackStub.name());
                sb.append(" & ");
                sb.append(code.name());
                throw new IllegalStateException(sb.toString());
            }
        }
        List<Status> listUnmodifiableList = Collections.unmodifiableList(new ArrayList(treeMap.values()));
        ICustomTabsCallbackStubProxy = listUnmodifiableList;
        WakelockPlusApiCompanioncodec2 = listUnmodifiableList.get(Code.OK._BOUNDARY);
        IsEnabledMessage = listUnmodifiableList.get(Code.CANCELLED._BOUNDARY);
        ICustomTabsCallbackDefault = listUnmodifiableList.get(Code.UNKNOWN._BOUNDARY);
        Messages_gKt = listUnmodifiableList.get(Code.INVALID_ARGUMENT._BOUNDARY);
        ToggleMessage = listUnmodifiableList.get(Code.DEADLINE_EXCEEDED._BOUNDARY);
        ArtificialStackFrames = listUnmodifiableList.get(Code.NOT_FOUND._BOUNDARY);
        IsEnabledMessageCompanion = listUnmodifiableList.get(Code.ALREADY_EXISTS._BOUNDARY);
        WakelockPlusApiCompanionExternalSyntheticLambda1 = listUnmodifiableList.get(Code.PERMISSION_DENIED._BOUNDARY);
        _BOUNDARY = listUnmodifiableList.get(Code.UNAUTHENTICATED._BOUNDARY);
        WakelockPlusApiCodec = listUnmodifiableList.get(Code.RESOURCE_EXHAUSTED._BOUNDARY);
        WakelockPlusApiCompanion = listUnmodifiableList.get(Code.FAILED_PRECONDITION._BOUNDARY);
        FlutterError = listUnmodifiableList.get(Code.ABORTED._BOUNDARY);
        WakelockPlusApiCompanionExternalSyntheticLambda0 = listUnmodifiableList.get(Code.OUT_OF_RANGE._BOUNDARY);
        _CREATION = listUnmodifiableList.get(Code.UNIMPLEMENTED._BOUNDARY);
        WakelockPlusApi = listUnmodifiableList.get(Code.INTERNAL._BOUNDARY);
        CoroutineDebuggingKt = listUnmodifiableList.get(Code.UNAVAILABLE._BOUNDARY);
        ColorUtilsCompanion = listUnmodifiableList.get(Code.DATA_LOSS._BOUNDARY);
        ColorUtils = Metadata.Key.ColorUtilsCompanion("grpc-status", false, new StatusCodeMarshaller(b));
        StatusMessageMarshaller statusMessageMarshaller = new StatusMessageMarshaller(b);
        ICustomTabsService = statusMessageMarshaller;
        ToggleMessageCompanion = Metadata.Key.ColorUtilsCompanion("grpc-message", false, statusMessageMarshaller);
    }

    public static Status FlutterError(int i) {
        if (i >= 0) {
            List<Status> list = ICustomTabsCallbackStubProxy;
            if (i <= list.size()) {
                return list.get(i);
            }
        }
        Status status = ICustomTabsCallbackDefault;
        StringBuilder sb = new StringBuilder("Unknown code ");
        sb.append(i);
        String string = sb.toString();
        return Objects.equal(status.ICustomTabsServiceDefault, string) ? status : new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
    }

    public static Status FlutterError(Throwable th) {
        for (Throwable cause = (Throwable) Preconditions.checkNotNull(th, "t"); cause != null; cause = cause.getCause()) {
            if (!(cause instanceof StatusException)) {
                if (cause instanceof StatusRuntimeException) {
                    return ((StatusRuntimeException) cause).ColorUtilsCompanion;
                }
            } else {
                return ((StatusException) cause).ColorUtils;
            }
        }
        Status status = ICustomTabsCallbackDefault;
        return Objects.equal(status.ICustomTabsCallback, th) ? status : new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
    }

    @Nullable
    public static Metadata IsEnabledMessage(Throwable th) {
        for (Throwable cause = (Throwable) Preconditions.checkNotNull(th, "t"); cause != null; cause = cause.getCause()) {
            if (!(cause instanceof StatusException)) {
                if (cause instanceof StatusRuntimeException) {
                    return ((StatusRuntimeException) cause).ColorUtils;
                }
            } else {
                return ((StatusException) cause).FlutterError;
            }
        }
        return null;
    }

    static String ColorUtilsCompanion(Status status) {
        if (status.ICustomTabsServiceDefault == null) {
            return status.ICustomTabsCallbackStub.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(status.ICustomTabsCallbackStub);
        sb.append(": ");
        sb.append(status.ICustomTabsServiceDefault);
        return sb.toString();
    }

    private Status(Code code) {
        this(code, null, null);
    }

    public Status(Code code, @Nullable String str, @Nullable Throwable th) {
        this.ICustomTabsCallbackStub = (Code) Preconditions.checkNotNull(code, "code");
        this.ICustomTabsServiceDefault = str;
        this.ICustomTabsCallback = th;
    }

    public final Status IsEnabledMessage(String str) {
        if (str == null) {
            return this;
        }
        if (this.ICustomTabsServiceDefault == null) {
            return new Status(this.ICustomTabsCallbackStub, str, this.ICustomTabsCallback);
        }
        Code code = this.ICustomTabsCallbackStub;
        StringBuilder sb = new StringBuilder();
        sb.append(this.ICustomTabsServiceDefault);
        sb.append(Global.NEWLINE);
        sb.append(str);
        return new Status(code, sb.toString(), this.ICustomTabsCallback);
    }

    public final String toString() {
        MoreObjects.ToStringHelper toStringHelperAdd = MoreObjects.toStringHelper(this).add("code", this.ICustomTabsCallbackStub.name()).add("description", this.ICustomTabsServiceDefault);
        Throwable th = this.ICustomTabsCallback;
        Object stackTraceAsString = th;
        if (th != null) {
            stackTraceAsString = Throwables.getStackTraceAsString(th);
        }
        return toStringHelperAdd.add("cause", stackTraceAsString).toString();
    }

    static final class StatusCodeMarshaller implements Metadata.TrustedAsciiMarshaller<Status> {
        private StatusCodeMarshaller() {
        }

        /* synthetic */ StatusCodeMarshaller(byte b) {
            this();
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        public final /* synthetic */ byte[] IsEnabledMessage(Status status) {
            return status.ICustomTabsCallbackStub.ICustomTabsCallback;
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        public final /* bridge */ /* synthetic */ Status IsEnabledMessage(byte[] bArr) {
            return Status.IsEnabledMessage(bArr);
        }
    }

    static final class StatusMessageMarshaller implements Metadata.TrustedAsciiMarshaller<String> {
        private static final byte[] IsEnabledMessage = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

        private StatusMessageMarshaller() {
        }

        /* synthetic */ StatusMessageMarshaller(byte b) {
            this();
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        public final /* synthetic */ byte[] IsEnabledMessage(String str) {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            int i = 0;
            while (i < bytes.length) {
                byte b = bytes[i];
                if (b < 32 || b >= 126 || b == 37) {
                    byte[] bArr = new byte[((bytes.length - i) * 3) + i];
                    if (i != 0) {
                        System.arraycopy(bytes, 0, bArr, 0, i);
                    }
                    int i2 = i;
                    while (i < bytes.length) {
                        byte b2 = bytes[i];
                        if (b2 < 32 || b2 >= 126 || b2 == 37) {
                            bArr[i2] = 37;
                            byte[] bArr2 = IsEnabledMessage;
                            bArr[i2 + 1] = bArr2[(b2 >> 4) & 15];
                            bArr[i2 + 2] = bArr2[b2 & Ascii.SI];
                            i2 += 3;
                        } else {
                            bArr[i2] = b2;
                            i2++;
                        }
                        i++;
                    }
                    return Arrays.copyOf(bArr, i2);
                }
                i++;
            }
            return bytes;
        }

        private static String ColorUtilsCompanion(byte[] bArr) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
            int i = 0;
            while (i < bArr.length) {
                if (bArr[i] == 37 && i + 2 < bArr.length) {
                    try {
                        byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i + 1, 2, Charsets.US_ASCII), 16));
                        i += 3;
                    } catch (NumberFormatException unused) {
                        byteBufferAllocate.put(bArr[i]);
                        i++;
                    }
                }
                byteBufferAllocate.put(bArr[i]);
                i++;
            }
            return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), Charsets.UTF_8);
        }

        @Override // io.grpc.Metadata.TrustedAsciiMarshaller
        public final /* synthetic */ String IsEnabledMessage(byte[] bArr) {
            for (int i = 0; i < bArr.length; i++) {
                byte b = bArr[i];
                if (b < 32 || b >= 126 || (b == 37 && i + 2 < bArr.length)) {
                    return ColorUtilsCompanion(bArr);
                }
            }
            return new String(bArr, 0);
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static /* synthetic */ io.grpc.Status IsEnabledMessage(byte[] r6) {
        /*
            int r0 = r6.length
            r1 = 0
            r2 = 48
            r3 = 1
            if (r0 != r3) goto Le
            r0 = r6[r1]
            if (r0 != r2) goto Le
            io.grpc.Status r6 = io.grpc.Status.WakelockPlusApiCompanioncodec2
            return r6
        Le:
            int r0 = r6.length
            r4 = 57
            if (r0 == r3) goto L22
            r5 = 2
            if (r0 != r5) goto L3a
            r0 = r6[r1]
            if (r0 < r2) goto L3a
            if (r0 > r4) goto L3a
            int r0 = r0 - r2
            int r1 = r0 * 10
            r0 = r1
            r1 = r3
            goto L23
        L22:
            r0 = r1
        L23:
            r1 = r6[r1]
            if (r1 < r2) goto L3a
            if (r1 > r4) goto L3a
            int r1 = r1 - r2
            int r0 = r0 + r1
            java.util.List<io.grpc.Status> r1 = io.grpc.Status.ICustomTabsCallbackStubProxy
            int r2 = r1.size()
            if (r0 >= r2) goto L3a
            java.lang.Object r6 = r1.get(r0)
            io.grpc.Status r6 = (io.grpc.Status) r6
            return r6
        L3a:
            io.grpc.Status r0 = io.grpc.Status.ICustomTabsCallbackDefault
            java.lang.String r1 = new java.lang.String
            java.nio.charset.Charset r2 = com.google.common.base.Charsets.US_ASCII
            r1.<init>(r6, r2)
            java.lang.String r6 = "Unknown code "
            java.lang.String r6 = r6.concat(r1)
            java.lang.String r1 = r0.ICustomTabsServiceDefault
            boolean r1 = com.google.common.base.Objects.equal(r1, r6)
            if (r1 == 0) goto L52
            return r0
        L52:
            io.grpc.Status r1 = new io.grpc.Status
            io.grpc.Status$Code r2 = r0.ICustomTabsCallbackStub
            java.lang.Throwable r0 = r0.ICustomTabsCallback
            r1.<init>(r2, r6, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.Status.IsEnabledMessage(byte[]):io.grpc.Status");
    }
}
