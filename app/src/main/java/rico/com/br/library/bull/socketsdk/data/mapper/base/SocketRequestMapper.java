package rico.com.br.library.bull.socketsdk.data.mapper.base;

import kotlin.Metadata;
import okio.ByteString;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketMessageBaseMapper;", "", "requestId", "Lokio/ByteString;", "parseToRequest", "(I)Lokio/ByteString;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface SocketRequestMapper extends SocketMessageBaseMapper {
    ByteString parseToRequest(int requestId);
}
