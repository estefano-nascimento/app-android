package rico.com.br.library.bull.socketsdk.data.mapper.base;

import io.reactivex.BackpressureStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketMapperException;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.extentions.AppResponseBaseExtensionsKt;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\r\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\n\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001a\u001a\u00020\u00198\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8EX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 "}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "T", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseMapper;", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "messageType", "<init>", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;)V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Ljava/lang/Object;", "defaultData", "()Ljava/lang/Object;", "message", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$RequestResponse;", "parseFrom", "([B)Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$RequestResponse;", "", "isValid", "(Ljava/lang/Object;)Z", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "getMessageType", "()Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "Lio/reactivex/BackpressureStrategy;", "backpressureStrategy", "Lio/reactivex/BackpressureStrategy;", "getBackpressureStrategy", "()Lio/reactivex/BackpressureStrategy;", "", "getLoggerTag", "()Ljava/lang/String;", "loggerTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SocketRequestResponseBaseMapper<T> implements SocketRequestResponseMapper<T> {
    private final BackpressureStrategy backpressureStrategy;
    private final MessageType messageType;

    public T defaultData() {
        return null;
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
    public boolean isValid(T data) {
        return data != null;
    }

    public abstract T parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data);

    public SocketRequestResponseBaseMapper(MessageType messageType) {
        Intrinsics.checkNotNullParameter(messageType, "");
        this.messageType = messageType;
        this.backpressureStrategy = BackpressureStrategy.BUFFER;
    }

    protected final String getLoggerTag() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "RequestResponseBaseMapper" : simpleName;
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
    public SocketMessage.RequestResponse<T> parseFrom(byte[] message) {
        SocketMessage.RequestResponse.Companion companion = SocketMessage.RequestResponse.INSTANCE;
        SocketMessage.RequestResponse<T> requestResponseColorUtils = SocketMessage.RequestResponse.Companion.ColorUtils(getMessageType(), defaultData());
        if (message != null) {
            try {
                if (!(message.length == 0)) {
                    ResponseBaseOuterClass.ResponseBase from = ResponseBaseOuterClass.ResponseBase.parseFrom(message);
                    if (from.getCode() != 0) {
                        String loggerTag = getLoggerTag();
                        MessageType messageType = getMessageType();
                        int requestId = from.getRequestId();
                        int code = from.getCode();
                        String codeMsg = from.getCodeMsg();
                        StringBuilder sb = new StringBuilder("[");
                        sb.append(loggerTag);
                        sb.append("|");
                        sb.append(messageType);
                        sb.append("]: [requestId: ");
                        sb.append(requestId);
                        sb.append("] [code: ");
                        sb.append(code);
                        sb.append("] [message: ");
                        sb.append(codeMsg);
                        sb.append("]");
                        SocketLogKt.IsEnabledMessage(sb.toString(), 2, 0, 4);
                    }
                    Intrinsics.checkNotNull(from);
                    T data = parseData(from, message);
                    SocketMessage.RequestResponse<T> requestResponse = new SocketMessage.RequestResponse<>(from.getRequestId(), AppResponseBaseExtensionsKt.IsEnabledMessage(from), getMessageType(), data, null, 16, null);
                    if (!isValid(data)) {
                        String loggerTag2 = getLoggerTag();
                        MessageType messageType2 = getMessageType();
                        StringBuilder sb2 = new StringBuilder("[");
                        sb2.append(loggerTag2);
                        sb2.append("|");
                        sb2.append(messageType2);
                        sb2.append("]: Invalid data");
                        SocketLogKt.IsEnabledMessage(sb2.toString(), 2, 0, 4);
                        return SocketMessage.RequestResponse.copy$default(requestResponse, 0, null, null, defaultData(), null, 23, null);
                    }
                    String loggerTag3 = getLoggerTag();
                    MessageType messageType3 = getMessageType();
                    int requestId2 = from.getRequestId();
                    StringBuilder sb3 = new StringBuilder("[");
                    sb3.append(loggerTag3);
                    sb3.append("|");
                    sb3.append(messageType3);
                    sb3.append("]: [requestId: ");
                    sb3.append(requestId2);
                    sb3.append("] [data: ");
                    sb3.append(data);
                    sb3.append("]");
                    SocketLogKt.IsEnabledMessage(sb3.toString(), 10, 0, 4);
                    return requestResponse;
                }
                String loggerTag4 = getLoggerTag();
                MessageType messageType4 = getMessageType();
                StringBuilder sb4 = new StringBuilder("[");
                sb4.append(loggerTag4);
                sb4.append("|");
                sb4.append(messageType4);
                sb4.append("]: Empty data");
                SocketLogKt.IsEnabledMessage(sb4.toString(), 2, 0, 4);
                return requestResponseColorUtils;
            } catch (Exception e) {
                String loggerTag5 = getLoggerTag();
                MessageType messageType5 = getMessageType();
                String message2 = e.getMessage();
                StringBuilder sb5 = new StringBuilder("[");
                sb5.append(loggerTag5);
                sb5.append("|");
                sb5.append(messageType5);
                sb5.append("]: Error reading data: ");
                sb5.append(message2);
                SocketLogKt.IsEnabledMessage(sb5.toString(), 2, 0, 4);
                return SocketMessage.RequestResponse.copy$default(requestResponseColorUtils, 0, null, null, null, new SocketMapperException("Error parsing data", e), 15, null);
            }
        }
        String loggerTag6 = getLoggerTag();
        MessageType messageType6 = getMessageType();
        StringBuilder sb6 = new StringBuilder("[");
        sb6.append(loggerTag6);
        sb6.append("|");
        sb6.append(messageType6);
        sb6.append("]: Empty data");
        SocketLogKt.IsEnabledMessage(sb6.toString(), 2, 0, 4);
        return requestResponseColorUtils;
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketMessageBaseMapper
    public MessageType getMessageType() {
        return this.messageType;
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
    public BackpressureStrategy getBackpressureStrategy() {
        return this.backpressureStrategy;
    }
}
