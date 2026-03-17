package br.com.xp.carteira.navigator.investment;

import android.content.Context;
import br.com.xp.productoperations.success.domain.SuccessNavigation;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xp/carteira/navigator/investment/SuccessNavigator;", "Lbr/com/xp/productoperations/success/domain/SuccessNavigation;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "", "IsEnabledMessageCompanion", "(Landroid/content/Context;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuccessNavigator implements SuccessNavigation {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // br.com.xp.productoperations.success.domain.SuccessNavigation
    public final void IsEnabledMessageCompanion(Context p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p1)), p0);
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(p1)), p0);
            int i3 = 76 / 0;
        }
    }
}
