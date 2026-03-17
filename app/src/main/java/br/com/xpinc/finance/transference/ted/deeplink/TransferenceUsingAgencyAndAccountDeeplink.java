package br.com.xpinc.finance.transference.ted.deeplink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import br.com.xpinc.deeplinkhandler.XpFinanceDeepLink;
import br.com.xpinc.finance.transference.ted.presentation.TransferenceUsingAgencyAndAccountActivity;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u000f8\u0017X\u0096D¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u001a\u0010\u0016\u001a\u00020\u00138\u0017X\u0097D¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\n\u0010\u0015R\u001a\u0010\n\u001a\u00020\u00138\u0017X\u0097D¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/deeplink/TransferenceUsingAgencyAndAccountDeeplink;", "Lbr/com/xpinc/deeplinkhandler/XpFinanceDeepLink;", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/reporter/IReporter;)V", "Landroid/content/Context;", "Landroid/net/Uri;", "p1", "Landroid/content/Intent;", "IsEnabledMessageCompanion", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/content/Intent;", "FlutterError", "Lbr/com/xpinc/mobile/commons/reporter/IReporter;", "ColorUtilsCompanion", "", "IsEnabledMessage", "Ljava/lang/String;", "()Ljava/lang/String;", "", "Z", "()Z", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TransferenceUsingAgencyAndAccountDeeplink implements XpFinanceDeepLink {
    private static int ColorUtils = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IReporter ColorUtilsCompanion;
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final boolean ColorUtils;

    @Inject
    public TransferenceUsingAgencyAndAccountDeeplink(IReporter iReporter) {
        Intrinsics.checkNotNullParameter(iReporter, "");
        this.ColorUtilsCompanion = iReporter;
        this.IsEnabledMessage = "/transference-using-agency-and-account";
        this.ColorUtils = true;
        this.IsEnabledMessageCompanion = true;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final Intent IsEnabledMessageCompanion(Context p0, Uri p1) {
        boolean z;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        ColorUtils = i2 % 128;
        try {
        } catch (Exception e) {
            this.ColorUtilsCompanion.FlutterError(e);
            z = false;
        }
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Boolean.parseBoolean(p1.getQueryParameter("is_to_same_ownership"));
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        z = Boolean.parseBoolean(p1.getQueryParameter("is_to_same_ownership"));
        int i3 = WakelockPlusApiCompanion + 123;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        TransferenceUsingAgencyAndAccountActivity.Companion companion = TransferenceUsingAgencyAndAccountActivity.INSTANCE;
        return TransferenceUsingAgencyAndAccountActivity.Companion.FlutterError(p0, z);
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 29;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.IsEnabledMessageCompanion;
        int i5 = i2 + 97;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        boolean z = this.ColorUtils;
        int i4 = i2 + 95;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 18 / 0;
        }
        return z;
    }

    @Override // br.com.xpinc.deeplinkhandler.XpFinanceDeepLink
    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ColorUtils + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
