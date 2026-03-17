package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.ToOtherOwnershipTransferenceActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\t\u001a\u00020\u000b8\u0017X\u0096D¢\u0006\f\n\u0004\b\t\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u000f8\u0017X\u0097D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\t\u0010\u0012R\u001a\u0010\r\u001a\u00020\u000f8\u0017X\u0097D¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0014\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/deeplink/ToOtherOwnershipTransferenceDeeplinkHandler;", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/net/Uri;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "", "Ljava/lang/String;", "FlutterError", "()Ljava/lang/String;", "", "ColorUtils", "Z", "()Z", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToOtherOwnershipTransferenceDeeplinkHandler implements XpFinanceDeepLink {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final String IsEnabledMessageCompanion = "/do-third-party";

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion = true;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean FlutterError = true;

    @Inject
    public ToOtherOwnershipTransferenceDeeplinkHandler() {
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final Intent IsEnabledMessageCompanion(Context p0, Uri p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            ToOtherOwnershipTransferenceActivity.Companion companion = ToOtherOwnershipTransferenceActivity.INSTANCE;
            return ToOtherOwnershipTransferenceActivity.Companion.FlutterError(p0);
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        ToOtherOwnershipTransferenceActivity.Companion companion2 = ToOtherOwnershipTransferenceActivity.INSTANCE;
        ToOtherOwnershipTransferenceActivity.Companion.FlutterError(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        boolean z = this.ColorUtilsCompanion;
        int i5 = i3 + 23;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 28 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return str;
    }
}
