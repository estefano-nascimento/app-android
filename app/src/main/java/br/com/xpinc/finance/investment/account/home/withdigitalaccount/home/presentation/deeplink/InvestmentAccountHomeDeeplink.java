package br.com.xpinc.finance.investment.account.home.withdigitalaccount.home.presentation.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.mobile.commons.flutter.host.CommonsFlutterActivity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u000f\u001a\u00020\u000b8\u0017X\u0096D¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\t\u001a\u00020\u00108\u0017X\u0097D¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\t\u0010\u0012R\u001a\u0010\f\u001a\u00020\u00108\u0017X\u0097D¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withdigitalaccount/home/presentation/deeplink/InvestmentAccountHomeDeeplink;", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "<init>", "()V", "Landroid/content/Context;", "p0", "Landroid/net/Uri;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "", "FlutterError", "Ljava/lang/String;", "()Ljava/lang/String;", "ColorUtilsCompanion", "", "Z", "()Z", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountHomeDeeplink implements XpFinanceDeepLink {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion = "/investment-account";

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion = true;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final boolean FlutterError = true;

    @Inject
    public InvestmentAccountHomeDeeplink() {
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final Intent IsEnabledMessageCompanion(Context p0, Uri p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intent intentNewInstance$default = CommonsFlutterActivity.Companion.newInstance$default(CommonsFlutterActivity.INSTANCE, p0, "/finance/national_account/investment", null, 4, null);
        int i4 = IsEnabledMessageCompanion + 47;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return intentNewInstance$default;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError;
        }
        throw null;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        boolean z = this.IsEnabledMessageCompanion;
        int i4 = i2 + 101;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 41;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i3 + 11;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
