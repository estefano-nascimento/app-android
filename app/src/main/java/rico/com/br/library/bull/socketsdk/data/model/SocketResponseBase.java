package rico.com.br.library.bull.socketsdk.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Lrico/com/br/library/bull/socketsdk/data/model/SocketResponseBase;", "", "", "code", "", "codeMsg", "<init>", "(ILjava/lang/String;)V", "I", "getCode", "()I", "Ljava/lang/String;", "getCodeMsg", "()Ljava/lang/String;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SocketResponseBase {
    private final int code;
    private final String codeMsg;

    public SocketResponseBase(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "");
        this.code = i;
        this.codeMsg = str;
    }

    public /* synthetic */ SocketResponseBase(int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, (i2 & 2) != 0 ? "" : str);
    }

    public final String getCodeMsg() {
        return this.codeMsg;
    }

    public final int getCode() {
        return this.code;
    }
}
