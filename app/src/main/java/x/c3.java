package x;

import android.net.wifi.ScanResult;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
public final class c3 extends Lambda implements Function1<ScanResult, Map<String, ? extends String>> {
    public final /* synthetic */ e3 IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final Map<String, ? extends String> invoke(ScanResult scanResult) {
        ScanResult scanResult2 = scanResult;
        Intrinsics.checkNotNullExpressionValue(scanResult2, "");
        return e3.IsEnabledMessage(scanResult2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(e3 e3Var) {
        super(1);
        this.IsEnabledMessageCompanion = e3Var;
    }
}
