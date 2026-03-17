package rico.com.br.library.bull.socketsdk.extentions;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.SocketResponseBase;
import rico.com.br.library.bull.socketsdk.data.model.SocketResponseBaseKt;
import rico.com.br.library.model.ResponseBaseOuterClass;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;", "Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;", "IsEnabledMessage", "(Lrico/com/br/library/model/ResponseBaseOuterClass$ResponseBase;)Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AppResponseBaseExtensionsKt {
    public static final SocketResponseBase IsEnabledMessage(ResponseBaseOuterClass.ResponseBase responseBase) {
        if (responseBase != null) {
            int code = responseBase.getCode();
            String codeMsg = responseBase.getCodeMsg();
            Intrinsics.checkNotNullExpressionValue(codeMsg, "");
            return new SocketResponseBase(code, codeMsg);
        }
        return SocketResponseBaseKt.getSocketResponseBaseError();
    }
}
