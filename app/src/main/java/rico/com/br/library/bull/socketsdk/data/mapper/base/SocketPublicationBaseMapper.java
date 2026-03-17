package rico.com.br.library.bull.socketsdk.data.mapper.base;

import io.reactivex.BackpressureStrategy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import rico.com.br.library.bull.socketsdk.connection.socket.error.SocketMapperException;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.bull.socketsdk.utils.SocketLogKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u0004\u0018\u00018\u00002\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0018\u001a\u00020\u00178\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8EX\u0084\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationBaseMapper;", "T", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketPublicationMapper;", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "messageType", "<init>", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;)V", "", "data", "parseData", "([B)Ljava/lang/Object;", "defaultData", "()Ljava/lang/Object;", "message", "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$Publication;", "parseFrom", "([B)Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage$Publication;", "", "isValid", "(Ljava/lang/Object;)Z", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "getMessageType", "()Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "Lio/reactivex/BackpressureStrategy;", "backpressureStrategy", "Lio/reactivex/BackpressureStrategy;", "getBackpressureStrategy", "()Lio/reactivex/BackpressureStrategy;", "", "getLoggerTag", "()Ljava/lang/String;", "loggerTag"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class SocketPublicationBaseMapper<T> implements SocketPublicationMapper<T> {
    private final BackpressureStrategy backpressureStrategy;
    private final MessageType messageType;

    public T defaultData() {
        return null;
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
    public boolean isValid(T data) {
        return data != null;
    }

    public abstract T parseData(byte[] data);

    public SocketPublicationBaseMapper(MessageType messageType) {
        Intrinsics.checkNotNullParameter(messageType, "");
        this.messageType = messageType;
        this.backpressureStrategy = BackpressureStrategy.LATEST;
    }

    protected final String getLoggerTag() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        return simpleName == null ? "SocketPublicationBaseMapper" : simpleName;
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketResponseMapper
    public SocketMessage.Publication<T> parseFrom(byte[] message) {
        SocketMessage.Publication<T> publication = new SocketMessage.Publication<>(getMessageType(), defaultData(), null, 4, null);
        if (message != null) {
            try {
                if (!(message.length == 0)) {
                    T data = parseData(message);
                    if (!isValid(data)) {
                        String loggerTag = getLoggerTag();
                        MessageType messageType = getMessageType();
                        StringBuilder sb = new StringBuilder("[");
                        sb.append(loggerTag);
                        sb.append("|");
                        sb.append(messageType);
                        sb.append("]: Invalid data");
                        SocketLogKt.IsEnabledMessage(sb.toString(), 2, 0, 4);
                        return publication;
                    }
                    String loggerTag2 = getLoggerTag();
                    MessageType messageType2 = getMessageType();
                    StringBuilder sb2 = new StringBuilder("[");
                    sb2.append(loggerTag2);
                    sb2.append("|");
                    sb2.append(messageType2);
                    sb2.append("]: [data: ");
                    sb2.append(data);
                    sb2.append("]");
                    SocketLogKt.IsEnabledMessage(sb2.toString(), 10, 0, 4);
                    return new SocketMessage.Publication<>(getMessageType(), data, null, 4, null);
                }
                String loggerTag3 = getLoggerTag();
                MessageType messageType3 = getMessageType();
                StringBuilder sb3 = new StringBuilder("[");
                sb3.append(loggerTag3);
                sb3.append("|");
                sb3.append(messageType3);
                sb3.append("]: Empty data");
                SocketLogKt.IsEnabledMessage(sb3.toString(), 2, 0, 4);
                return publication;
            } catch (Exception e) {
                String loggerTag4 = getLoggerTag();
                MessageType messageType4 = getMessageType();
                String message2 = e.getMessage();
                StringBuilder sb4 = new StringBuilder("[");
                sb4.append(loggerTag4);
                sb4.append("|");
                sb4.append(messageType4);
                sb4.append("]: Error reading data: ");
                sb4.append(message2);
                SocketLogKt.IsEnabledMessage(sb4.toString(), 2, 0, 4);
                return SocketMessage.Publication.copy$default(publication, null, null, new SocketMapperException("Error parsing data", e), 3, null);
            }
        }
        String loggerTag5 = getLoggerTag();
        MessageType messageType5 = getMessageType();
        StringBuilder sb5 = new StringBuilder("[");
        sb5.append(loggerTag5);
        sb5.append("|");
        sb5.append(messageType5);
        sb5.append("]: Empty data");
        SocketLogKt.IsEnabledMessage(sb5.toString(), 2, 0, 4);
        return publication;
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
