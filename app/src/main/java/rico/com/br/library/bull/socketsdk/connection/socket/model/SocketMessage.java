package rico.com.br.library.bull.socketsdk.connection.socket.model;

import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketDisconnectedException;
import rico.com.br.library.bull.socketsdk.data.model.SocketResponseBase;
import rico.com.br.library.bull.socketsdk.data.model.SocketResponseBaseKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b6\u0018\u0000 \u0016*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004\u0017\u0018\u0019\u0016B%\b\u0004\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00028\u00008\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015\u0082\u0001\u0003\u001a\u001b\u001c"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage;", "T", "", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "type", "data", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Ljava/lang/Object;Ljava/lang/Throwable;)V", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "getType", "()Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "Ljava/lang/Object;", "getData", "()Ljava/lang/Object;", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "", "isSuccess", "()Z", "Companion", "DisconnectionMessage", "RequestResponse", "Publication", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$DisconnectionMessage;", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$Publication;", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$RequestResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SocketMessage<T> {
    public static final int BASE_REQUEST_ID = 1;
    private final T data;
    private final Throwable error;
    private final MessageType type;

    private SocketMessage(MessageType messageType, T t, Throwable th) {
        this.type = messageType;
        this.data = t;
        this.error = th;
    }

    public /* synthetic */ SocketMessage(MessageType messageType, Object obj, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageType, obj, (i & 4) != 0 ? null : th, null);
    }

    /* JADX INFO: renamed from: isSuccess */
    public boolean getIsSuccess() {
        return getError() == null;
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$DisconnectionMessage;", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class DisconnectionMessage extends SocketMessage<Unit> {
        public static final DisconnectionMessage INSTANCE = new DisconnectionMessage();

        private DisconnectionMessage() {
            super(MessageType.ITrustedWebActivityServiceStubProxy, Unit.INSTANCE, SocketDisconnectedException.INSTANCE, null);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\b\u0018\u0000 0*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002:\u00010B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00028\u0001\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00028\u0001HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JJ\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00028\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u000fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0011R\u001a\u0010\b\u001a\u00020\u00078\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0013R\u001a\u0010\t\u001a\u00028\u00018\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010\u0015R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010+\u001a\u0004\b,\u0010\u0017R\u001a\u0010-\u001a\u00020\u001c8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$RequestResponse;", "T", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage;", "", "requestId", "Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;", "responseBase", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "type", "data", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(ILrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Ljava/lang/Object;Ljava/lang/Throwable;)V", "component1", "()I", "component2", "()Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;", "component3", "()Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "component4", "()Ljava/lang/Object;", "component5", "()Ljava/lang/Throwable;", "copy", "(ILrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Ljava/lang/Object;Ljava/lang/Throwable;)Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$RequestResponse;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getRequestId", "Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;", "getResponseBase", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "getType", "Ljava/lang/Object;", "getData", "Ljava/lang/Throwable;", "getError", "isSuccess", "Z", "()Z", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class RequestResponse<T> extends SocketMessage<T> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final T data;
        private final Throwable error;
        private final boolean isSuccess;
        private final int requestId;
        private final SocketResponseBase responseBase;
        private final MessageType type;

        public /* synthetic */ RequestResponse(int i, SocketResponseBase socketResponseBase, MessageType messageType, Object obj, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, socketResponseBase, messageType, obj, (i2 & 16) != 0 ? null : th);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RequestResponse(int i, SocketResponseBase socketResponseBase, MessageType messageType, T t, Throwable th) {
            super(messageType, t, null, 4, null);
            Intrinsics.checkNotNullParameter(socketResponseBase, "");
            Intrinsics.checkNotNullParameter(messageType, "");
            this.requestId = i;
            this.responseBase = socketResponseBase;
            this.type = messageType;
            this.data = t;
            this.error = th;
            this.isSuccess = socketResponseBase.getCode() == 0 && getError() == null;
        }

        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00020\b\"\u0004\b\u0002\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00018\u0002¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$RequestResponse$Companion;", "", "<init>", "()V", "T", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "p0", "p1", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$RequestResponse;", "ColorUtils", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Ljava/lang/Object;)Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$RequestResponse;"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public static <T> RequestResponse<T> ColorUtils(MessageType p0, T p1) {
                Intrinsics.checkNotNullParameter(p0, "");
                return new RequestResponse<>(1, SocketResponseBaseKt.getSocketResponseBaseError(), p0, p1, null, 16, null);
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public final String toString() {
            int i = this.requestId;
            SocketResponseBase socketResponseBase = this.responseBase;
            MessageType messageType = this.type;
            T t = this.data;
            Throwable th = this.error;
            StringBuilder sb = new StringBuilder("RequestResponse(requestId=");
            sb.append(i);
            sb.append(", responseBase=");
            sb.append(socketResponseBase);
            sb.append(", type=");
            sb.append(messageType);
            sb.append(", data=");
            sb.append(t);
            sb.append(", error=");
            sb.append(th);
            sb.append(")");
            return sb.toString();
        }

        @Override // rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage
        /* JADX INFO: renamed from: isSuccess, reason: from getter */
        public final boolean getIsSuccess() {
            return this.isSuccess;
        }

        public final int hashCode() {
            int i = this.requestId;
            int iHashCode = this.responseBase.hashCode();
            int iHashCode2 = this.type.hashCode();
            T t = this.data;
            int iHashCode3 = t == null ? 0 : t.hashCode();
            Throwable th = this.error;
            return (((((((i * 31) + iHashCode) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (th != null ? th.hashCode() : 0);
        }

        @Override // rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage
        public final MessageType getType() {
            return this.type;
        }

        public final SocketResponseBase getResponseBase() {
            return this.responseBase;
        }

        public final int getRequestId() {
            return this.requestId;
        }

        @Override // rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage
        public final Throwable getError() {
            return this.error;
        }

        @Override // rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage
        public final T getData() {
            return this.data;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RequestResponse)) {
                return false;
            }
            RequestResponse requestResponse = (RequestResponse) other;
            return this.requestId == requestResponse.requestId && Intrinsics.areEqual(this.responseBase, requestResponse.responseBase) && this.type == requestResponse.type && Intrinsics.areEqual(this.data, requestResponse.data) && Intrinsics.areEqual(this.error, requestResponse.error);
        }

        public final RequestResponse<T> copy(int requestId, SocketResponseBase responseBase, MessageType type, T data, Throwable error) {
            Intrinsics.checkNotNullParameter(responseBase, "");
            Intrinsics.checkNotNullParameter(type, "");
            return new RequestResponse<>(requestId, responseBase, type, data, error);
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final T component4() {
            return this.data;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final MessageType getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SocketResponseBase getResponseBase() {
            return this.responseBase;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getRequestId() {
            return this.requestId;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ RequestResponse copy$default(RequestResponse requestResponse, int i, SocketResponseBase socketResponseBase, MessageType messageType, Object obj, Throwable th, int i2, Object obj2) {
            if ((i2 & 1) != 0) {
                i = requestResponse.requestId;
            }
            if ((i2 & 2) != 0) {
                socketResponseBase = requestResponse.responseBase;
            }
            SocketResponseBase socketResponseBase2 = socketResponseBase;
            if ((i2 & 4) != 0) {
                messageType = requestResponse.type;
            }
            MessageType messageType2 = messageType;
            if ((i2 & 8) != 0) {
                obj = requestResponse.data;
            }
            Object obj3 = obj;
            if ((i2 & 16) != 0) {
                th = requestResponse.error;
            }
            return requestResponse.copy(i, socketResponseBase2, messageType2, obj3, th);
        }
    }

    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00028\u0001HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ6\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00028\u00012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0005\u001a\u00028\u00018\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$Publication;", "T", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage;", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "type", "data", "", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "<init>", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Ljava/lang/Object;Ljava/lang/Throwable;)V", "component1", "()Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "component2", "()Ljava/lang/Object;", "component3", "()Ljava/lang/Throwable;", "copy", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;Ljava/lang/Object;Ljava/lang/Throwable;)Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$Publication;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "getType", "Ljava/lang/Object;", "getData", "Ljava/lang/Throwable;", "getError"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class Publication<T> extends SocketMessage<T> {
        private final T data;
        private final Throwable error;
        private final MessageType type;

        public /* synthetic */ Publication(MessageType messageType, Object obj, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(messageType, obj, (i & 4) != 0 ? null : th);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Publication(MessageType messageType, T t, Throwable th) {
            super(messageType, t, null, 4, null);
            Intrinsics.checkNotNullParameter(messageType, "");
            this.type = messageType;
            this.data = t;
            this.error = th;
        }

        public final String toString() {
            MessageType messageType = this.type;
            T t = this.data;
            Throwable th = this.error;
            StringBuilder sb = new StringBuilder("Publication(type=");
            sb.append(messageType);
            sb.append(", data=");
            sb.append(t);
            sb.append(", error=");
            sb.append(th);
            sb.append(")");
            return sb.toString();
        }

        public final int hashCode() {
            int iHashCode = this.type.hashCode();
            T t = this.data;
            int iHashCode2 = t == null ? 0 : t.hashCode();
            Throwable th = this.error;
            return (((iHashCode * 31) + iHashCode2) * 31) + (th != null ? th.hashCode() : 0);
        }

        @Override // rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage
        public final MessageType getType() {
            return this.type;
        }

        @Override // rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage
        public final Throwable getError() {
            return this.error;
        }

        @Override // rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage
        public final T getData() {
            return this.data;
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Publication)) {
                return false;
            }
            Publication publication = (Publication) other;
            return this.type == publication.type && Intrinsics.areEqual(this.data, publication.data) && Intrinsics.areEqual(this.error, publication.error);
        }

        public final Publication<T> copy(MessageType type, T data, Throwable error) {
            Intrinsics.checkNotNullParameter(type, "");
            return new Publication<>(type, data, error);
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Throwable getError() {
            return this.error;
        }

        public final T component2() {
            return this.data;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final MessageType getType() {
            return this.type;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Publication copy$default(Publication publication, MessageType messageType, Object obj, Throwable th, int i, Object obj2) {
            if ((i & 1) != 0) {
                messageType = publication.type;
            }
            if ((i & 2) != 0) {
                obj = publication.data;
            }
            if ((i & 4) != 0) {
                th = publication.error;
            }
            return publication.copy(messageType, obj, th);
        }
    }

    public MessageType getType() {
        return this.type;
    }

    public Throwable getError() {
        return this.error;
    }

    public T getData() {
        return this.data;
    }

    public /* synthetic */ SocketMessage(MessageType messageType, Object obj, Throwable th, DefaultConstructorMarker defaultConstructorMarker) {
        this(messageType, obj, th);
    }
}
