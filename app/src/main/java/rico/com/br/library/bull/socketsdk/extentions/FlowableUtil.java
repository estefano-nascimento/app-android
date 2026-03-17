package rico.com.br.library.bull.socketsdk.extentions;

import io.reactivex.FlowableEmitter;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lrico/com/br/library/bull/socketsdk/extentions/FlowableUtil;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlowableUtil {
    public static final FlowableUtil INSTANCE = new FlowableUtil();

    private FlowableUtil() {
    }

    public static /* synthetic */ void FlutterError(Function1 function1, FlowableEmitter flowableEmitter) {
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(flowableEmitter, "");
        function1.invoke(flowableEmitter);
    }
}
