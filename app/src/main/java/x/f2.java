package x;

import br.com.xpinc.xmd.XMD;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f2 {
    public final ConcurrentHashMap<String, Object> IsEnabledMessage;
    public final XMD.Environment IsEnabledMessageCompanion;

    public f2(XMD.Environment environment) {
        Intrinsics.checkNotNullParameter(environment, "");
        this.IsEnabledMessageCompanion = environment;
        this.IsEnabledMessage = new ConcurrentHashMap<>();
    }
}
