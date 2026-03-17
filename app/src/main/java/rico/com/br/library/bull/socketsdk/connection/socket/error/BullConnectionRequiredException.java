package rico.com.br.library.bull.socketsdk.connection.socket.error;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lrico/com/br/library/bull/socketsdk/connection/socket/error/BullConnectionRequiredException;", "Ljava/lang/UnsupportedOperationException;", "Lkotlin/WakelockPlusApiCompanioncodec2;", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BullConnectionRequiredException extends UnsupportedOperationException {
    public BullConnectionRequiredException() {
        super("BullSdk.connect should be called successfully");
    }
}
