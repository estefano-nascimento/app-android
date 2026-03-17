package rico.com.br.library.bull.socketsdk.data.mapper.base;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.protoenum.MessageType;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\b&\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/mapper/base/UnitBaseMapper;", "Lrico/com/br/library/bull/socketsdk/data/mapper/base/SocketRequestResponseBaseMapper;", "", "Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;", "messageType", "<init>", "(Lrico/com/br/library/bull/socketsdk/protoenum/MessageType;)V", "Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "responseBase", "", "data", "parseData", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;[B)Lkotlin/Unit;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class UnitBaseMapper extends SocketRequestResponseBaseMapper<Unit> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnitBaseMapper(MessageType messageType) {
        super(messageType);
        Intrinsics.checkNotNullParameter(messageType, "");
    }

    @Override // rico.com.br.library.bull.socketsdk.data.mapper.base.SocketRequestResponseBaseMapper
    public Unit parseData(ResponseBaseOuterClass.ResponseBase responseBase, byte[] data) {
        Intrinsics.checkNotNullParameter(responseBase, "");
        Intrinsics.checkNotNullParameter(data, "");
        return Unit.INSTANCE;
    }
}
