package br.com.xp.push.shoppingCart.domain.interactor;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\"\u0010\n\u001a\u00020\u00058\u0017@\u0017X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xp/push/shoppingCart/domain/interactor/PushExpiredException;", "Ljava/lang/Exception;", "Lkotlin/WakelockPlusApi;", "<init>", "()V", "", "ColorUtilsCompanion", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "ColorUtils", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PushExpiredException extends Exception {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String ColorUtils = "";

    public final void ColorUtils(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.ColorUtils = str;
        if (i3 != 0) {
            int i4 = 26 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 79;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.ColorUtils;
        if (i3 != 0) {
            int i4 = 41 / 0;
        }
        return str;
    }
}
