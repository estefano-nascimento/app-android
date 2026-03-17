package br.com.xpinc.finance.financecomponents.patterns.strategy;

import android.content.res.Resources;
import br.com.xpinc.brands.repository.XpIncBrandsRepository;
import br.com.xpinc.finance.financecomponents.patterns.R;
import br.com.xpinc.finance.financecomponents.patterns.strategy.model.BrandNavigationId;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\fJ\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R\u0014\u0010\u0015\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0018"}, d2 = {"Lbr/com/xpinc/finance/financecomponents/patterns/strategy/RunningAppStrategy;", "Lbr/com/xpinc/finance/financecomponents/patterns/strategy/IRunningAppStrategy;", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "p0", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p1", "Landroid/content/res/Resources;", "p2", "<init>", "(Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;Landroid/content/res/Resources;)V", "", "IsEnabledMessageCompanion", "()Ljava/lang/String;", "", "FlutterError", "()I", "", "ColorUtils", "()Z", "WakelockPlusApiCompanion", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/brands/repository/XpIncBrandsRepository;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "Landroid/content/res/Resources;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RunningAppStrategy implements IRunningAppStrategy {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final XpIncBrandsRepository ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Resources FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final SelectedFlavor ColorUtilsCompanion;

    @Inject
    public RunningAppStrategy(XpIncBrandsRepository xpIncBrandsRepository, SelectedFlavor selectedFlavor, Resources resources) {
        Intrinsics.checkNotNullParameter(xpIncBrandsRepository, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        Intrinsics.checkNotNullParameter(resources, "");
        this.ColorUtils = xpIncBrandsRepository;
        this.ColorUtilsCompanion = selectedFlavor;
        this.FlutterError = resources;
    }

    @Override // br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy
    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        if (!(!this.ColorUtils.IsEnabledMessage())) {
            String upperCase = this.ColorUtils.ColorUtils().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "");
            int i4 = IsEnabledMessage + 89;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 / 4;
            }
            return upperCase;
        }
        String strColorUtils = this.ColorUtils.ColorUtils();
        if (strColorUtils.length() <= 0) {
            return strColorUtils;
        }
        StringBuilder sb = new StringBuilder();
        String strValueOf = String.valueOf(strColorUtils.charAt(0));
        Intrinsics.checkNotNull(strValueOf, "");
        String upperCase2 = strValueOf.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "");
        sb.append((Object) upperCase2);
        String strSubstring = strColorUtils.substring(1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        sb.append(strSubstring);
        return sb.toString();
    }

    @Override // br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy
    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BrandNavigationId.Companion companion = BrandNavigationId.INSTANCE;
        int navigationId = BrandNavigationId.Companion.FlutterError(this.ColorUtils.ColorUtils()).getNavigationId();
        int i4 = IsEnabledMessage + 51;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return navigationId;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean ColorUtils() {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.IsEnabledMessage
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.FlutterError = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 == 0) goto L1d
            br.com.xpinc.mobile.commons.flavor.SelectedFlavor r1 = r5.ColorUtilsCompanion
            br.com.xpinc.mobile.commons.flavor.Flavor r1 = r1.IsEnabledMessage()
            br.com.xpinc.mobile.commons.flavor.Flavor r3 = br.com.xpinc.mobile.commons.flavor.Flavor.WakelockPlusApiCompanioncodec2
            r4 = 50
            int r4 = r4 / r2
            if (r1 == r3) goto L32
            goto L27
        L1d:
            br.com.xpinc.mobile.commons.flavor.SelectedFlavor r1 = r5.ColorUtilsCompanion
            br.com.xpinc.mobile.commons.flavor.Flavor r1 = r1.IsEnabledMessage()
            br.com.xpinc.mobile.commons.flavor.Flavor r3 = br.com.xpinc.mobile.commons.flavor.Flavor.WakelockPlusApiCompanioncodec2
            if (r1 == r3) goto L32
        L27:
            int r1 = br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.IsEnabledMessage
            int r1 = r1 + 91
            int r2 = r1 % 128
            br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.FlutterError = r2
            int r1 = r1 % r0
            r2 = 1
            goto L3b
        L32:
            int r1 = br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.FlutterError
            int r1 = r1 + 105
            int r3 = r1 % 128
            br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.IsEnabledMessage = r3
            int r1 = r1 % r0
        L3b:
            int r1 = br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.FlutterError
            int r1 = r1 + 119
            int r3 = r1 % 128
            br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.IsEnabledMessage = r3
            int r1 = r1 % r0
            if (r1 == 0) goto L47
            return r2
        L47:
            r0 = 0
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.financecomponents.patterns.strategy.RunningAppStrategy.ColorUtils():boolean");
    }

    @Override // br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy
    public final boolean WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        boolean zIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 99;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return zIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy
    public final String IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullExpressionValue(this.FlutterError.getString(R.string.FlutterError), "");
            throw null;
        }
        String string = this.FlutterError.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    @Override // br.com.xpinc.finance.financecomponents.patterns.strategy.IRunningAppStrategy
    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.ColorUtils.IsEnabledMessageCompanion()) {
            int i3 = IsEnabledMessage + 87;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            return "rico://shelf";
        }
        int i5 = IsEnabledMessage + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return "appxpinvestimentos://investment-flow";
    }
}
