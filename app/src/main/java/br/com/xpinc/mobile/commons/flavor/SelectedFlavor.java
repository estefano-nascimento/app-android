package br.com.xpinc.mobile.commons.flavor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\b\u001a\u00020\u00028\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005"}, d2 = {"Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "", "Lbr/com/xpinc/mobile/commons/flavor/Flavor;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/flavor/Flavor;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/flavor/Flavor;", "IsEnabledMessage", "()Lbr/com/xpinc/mobile/commons/flavor/Flavor;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SelectedFlavor {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private Flavor IsEnabledMessage;

    public SelectedFlavor(Flavor flavor) {
        Intrinsics.checkNotNullParameter(flavor, "");
        this.IsEnabledMessage = flavor;
    }

    public final void FlutterError(Flavor flavor) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 11;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flavor, "");
        this.IsEnabledMessage = flavor;
        int i4 = IsEnabledMessage + 91;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final Flavor IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 105;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        Flavor flavor = this.IsEnabledMessage;
        int i5 = i2 + 49;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return flavor;
        }
        throw null;
    }
}
