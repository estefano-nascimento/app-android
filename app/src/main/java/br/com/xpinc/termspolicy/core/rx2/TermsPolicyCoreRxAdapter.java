package br.com.xpinc.termspolicy.core.rx2;

import br.com.xpinc.termspolicy.core.TermsPolicyCore;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004"}, d2 = {"Lbr/com/xpinc/termspolicy/core/rx2/TermsPolicyCoreRxAdapter;", "", "Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;", "ColorUtils", "Lbr/com/xpinc/termspolicy/core/TermsPolicyCore;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsPolicyCoreRxAdapter {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final TermsPolicyCore IsEnabledMessageCompanion;

    public static final /* synthetic */ TermsPolicyCore IsEnabledMessageCompanion(TermsPolicyCoreRxAdapter termsPolicyCoreRxAdapter) {
        int i = 2 % 2;
        int i2 = FlutterError + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        TermsPolicyCore termsPolicyCore = termsPolicyCoreRxAdapter.IsEnabledMessageCompanion;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i3 + 61;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return termsPolicyCore;
        }
        throw null;
    }
}
