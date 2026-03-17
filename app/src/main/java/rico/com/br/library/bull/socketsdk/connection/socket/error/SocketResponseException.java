package rico.com.br.library.bull.socketsdk.connection.socket.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import rico.com.br.library.bull.socketsdk.data.model.SocketResponseBase;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\n\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketResponseException;", "Lrico/com/br/library/bull/socketsdk/connection/socket/error/SocketError;", "Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;", "p0", "", "p1", "<init>", "(Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;Ljava/lang/Throwable;)V", "IsEnabledMessageCompanion", "Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SocketResponseException extends SocketError {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final SocketResponseBase ColorUtilsCompanion;

    public SocketResponseException(SocketResponseBase socketResponseBase, Throwable th) {
        Intrinsics.checkNotNullParameter(socketResponseBase, "");
        int code = socketResponseBase.getCode();
        String codeMsg = socketResponseBase.getCodeMsg();
        StringBuilder sb = new StringBuilder("ErroCode: ");
        sb.append(code);
        sb.append("; ErrorMsg: ");
        sb.append(codeMsg);
        sb.append(" ");
        super(sb.toString(), th, null);
        this.ColorUtilsCompanion = socketResponseBase;
    }
}
