package br.com.xpinc.pix.pix_charge.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.pix.pix_charge.flow.presentation.PixChargeFlowActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\f\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0010R\u0014\u0010\t\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010"}, d2 = {"Lbr/com/xpinc/pix/pix_charge/deeplink/PixChargeDeeplink;", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/net/Uri;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "", "FlutterError", "()Ljava/lang/String;", "ColorUtils", "", "()Z", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixChargeDeeplink implements XpFinanceDeepLink {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    @Inject
    public PixChargeDeeplink() {
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final Intent IsEnabledMessageCompanion(Context p0, Uri p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            PixChargeFlowActivity.Companion companion = PixChargeFlowActivity.INSTANCE;
            return PixChargeFlowActivity.Companion.IsEnabledMessageCompanion(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        PixChargeFlowActivity.Companion companion2 = PixChargeFlowActivity.INSTANCE;
        int i3 = 70 / 0;
        return PixChargeFlowActivity.Companion.IsEnabledMessageCompanion(p0);
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 65;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 25;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return true;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 109;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return true;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 47;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 51;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return "/pix-charge";
    }
}
