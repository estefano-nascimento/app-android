package rico.com.br.library.bull.socketsdk.data.mapper.base;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okio.ByteString;
import rico.com.br.library.bull.socketsdk.extentions.ProtoBufExtentionKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;
import rico.com.br.library.model.RequestBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "messageType", "", "streamable", "isTcp", "<init>", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;ZZ)V", "", "requestId", "Lokio/ByteString;", "parseToRequest", "(I)Lokio/ByteString;", "isValid", "()Z", "Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;", "baseRequest", "", "setupRequest", "(Lrico/com/br/library/model/RequestBaseOuterClass$RequestBase$Builder;)V", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "getMessageType", "()Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "Z", "getStreamable", "", "getLoggerTag", "()Ljava/lang/String;", "loggerTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SocketRequestBaseMapper implements SocketRequestMapper {
    private final boolean isTcp;
    private final MessageType messageType;
    private final boolean streamable;

    public boolean isValid() {
        return true;
    }

    public abstract void setupRequest(RequestBaseOuterClass.RequestBase.Builder baseRequest);

    public SocketRequestBaseMapper(MessageType messageType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(messageType, "");
        this.messageType = messageType;
        this.streamable = z;
        this.isTcp = z2;
    }

    private final String getLoggerTag() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "RequestBaseMapper" : simpleName;
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestMapper
    public ByteString parseToRequest(int requestId) throws IOException {
        if (isValid()) {
            RequestBaseOuterClass.RequestBase.Builder builderIsEnabledMessageCompanion = RequestBaseOuterClass.RequestBase.newBuilder().ColorUtils(requestId).IsEnabledMessageCompanion(this.streamable);
            Intrinsics.checkNotNull(builderIsEnabledMessageCompanion);
            setupRequest(builderIsEnabledMessageCompanion);
            RequestBaseOuterClass.RequestBase requestBaseBuild = builderIsEnabledMessageCompanion.build();
            String loggerTag = getLoggerTag();
            MessageType messageType = getMessageType();
            StringBuilder sb = new StringBuilder("[");
            sb.append(loggerTag);
            sb.append("|");
            sb.append(messageType);
            sb.append("]: [requestId: ");
            sb.append(requestId);
            sb.append("]");
            SocketLogKt.IsEnabledMessage(sb.toString(), 10, 0, 4);
            MessageType messageType2 = getMessageType();
            byte[] byteArray = requestBaseBuild.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "");
            byte[] bArrIsEnabledMessageCompanion = ProtoBufExtentionKt.IsEnabledMessageCompanion(messageType2, byteArray, this.isTcp);
            return ByteString.IsEnabledMessage(bArrIsEnabledMessageCompanion, bArrIsEnabledMessageCompanion.length);
        }
        String loggerTag2 = getLoggerTag();
        MessageType messageType3 = getMessageType();
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append(loggerTag2);
        sb2.append("|");
        sb2.append(messageType3);
        sb2.append("]: Socket object must not be null");
        SocketLogKt.IsEnabledMessage(sb2.toString(), 2, 0, 4);
        return null;
    }

    public final boolean getStreamable() {
        return this.streamable;
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketMessageBaseMapper
    public MessageType getMessageType() {
        return this.messageType;
    }
}
