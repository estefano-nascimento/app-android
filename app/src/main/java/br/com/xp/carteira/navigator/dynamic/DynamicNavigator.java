package br.com.xp.carteira.navigator.dynamic;

import android.content.Context;
import br.com.xp.dynamic.domain.DynamicNavigation;
import br.com.xp.push.pendingItem.fragments.pdf.presentation.fullscreen.FullScreenPdfActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xp/carteira/navigator/dynamic/DynamicNavigator;", "Lbr/com/xp/dynamic/domain/DynamicNavigation;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "p1", "p2", "", "p3", "", "p4", "", "goToFullScreenPdfActivity", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DynamicNavigator implements DynamicNavigation {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // br.com.xp.dynamic.domain.DynamicNavigation
    public final void goToFullScreenPdfActivity(Context p0, String p1, String p2, Boolean p3, Integer p4) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 99;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            FullScreenPdfActivity.Companion companion = FullScreenPdfActivity.INSTANCE;
            p0.startActivity(FullScreenPdfActivity.Companion.ColorUtils(p0, p1, p2, p3));
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            FullScreenPdfActivity.Companion companion2 = FullScreenPdfActivity.INSTANCE;
            p0.startActivity(FullScreenPdfActivity.Companion.ColorUtils(p0, p1, p2, p3));
            throw null;
        }
    }
}
