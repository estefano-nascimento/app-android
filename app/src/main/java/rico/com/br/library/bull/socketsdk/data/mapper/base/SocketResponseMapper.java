package rico.com.br.library.bull.socketsdk.data.mapper.base;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.reactivex.BackpressureStrategy;
import kotlin.Metadata;
import rico.com.br.library.bull.socketsdk.connection.socket.model.SocketMessage;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u000e\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0004J\u0019\u0010\u0007\u001a\u00028\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketResponseMapper;", CoreConstants.Wrapper.Type.REACT_NATIVE, "Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage;", "M", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketMessageBaseMapper;", "", "message", "parseFrom", "([B)Lrico/com/br/library/bull/socketsdk/connection/socket/model/SocketMessage;", "data", "", "isValid", "(Ljava/lang/Object;)Z", "Lio/reactivex/BackpressureStrategy;", "getBackpressureStrategy", "()Lio/reactivex/BackpressureStrategy;", "backpressureStrategy"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SocketResponseMapper<R, M extends SocketMessage<R>> extends SocketMessageBaseMapper {
    BackpressureStrategy getBackpressureStrategy();

    boolean isValid(R data);

    M parseFrom(byte[] message);
}
