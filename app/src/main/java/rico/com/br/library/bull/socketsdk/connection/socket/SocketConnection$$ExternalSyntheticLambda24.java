package rico.com.br.library.bull.socketsdk.connection.socket;

import io.reactivex.functions.Consumer;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes11.dex */
public final /* synthetic */ class SocketConnection$$ExternalSyntheticLambda24 implements Consumer {
    public final /* synthetic */ Function1 ColorUtils;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        SocketConnection.WakelockPlusApiCompanion(this.ColorUtils, obj);
    }
}
