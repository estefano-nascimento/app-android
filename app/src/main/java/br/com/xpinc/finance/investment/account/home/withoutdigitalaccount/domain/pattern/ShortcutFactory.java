package br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern;

import android.content.res.Resources;
import br.com.xpinc.mobile.commons.flavor.SelectedFlavor;
import br.com.xpinc.mobile.commons.session.customer.data.CustomerCache;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0003\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u000f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018"}, d2 = {"Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/ShortcutFactory;", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/domain/pattern/IShortcutFactory;", "Landroid/content/res/Resources;", "p0", "", "p1", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "p2", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;", "p3", "<init>", "(Landroid/content/res/Resources;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;)V", "", "", "Lbr/com/xpinc/finance/investment/account/home/withoutdigitalaccount/presentation/adapter/ShortcutItem;", "FlutterError", "(Z)Ljava/util/List;", "IsEnabledMessageCompanion", "Landroid/content/res/Resources;", "IsEnabledMessage", "ColorUtilsCompanion", "Ljava/lang/String;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/customer/data/CustomerCache;", "Lbr/com/xpinc/mobile/commons/flavor/SelectedFlavor;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShortcutFactory implements IShortcutFactory {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final CustomerCache ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SelectedFlavor IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Resources IsEnabledMessage;

    @Inject
    public ShortcutFactory(Resources resources, String str, CustomerCache customerCache, SelectedFlavor selectedFlavor) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(customerCache, "");
        Intrinsics.checkNotNullParameter(selectedFlavor, "");
        this.IsEnabledMessage = resources;
        this.FlutterError = str;
        this.ColorUtilsCompanion = customerCache;
        this.IsEnabledMessageCompanion = selectedFlavor;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    @Override // br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.IShortcutFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem> FlutterError(boolean r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = 2
            int r2 = r1 % r1
            int r2 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.ShortcutFactory.WakelockPlusApi
            r3 = 1
            int r2 = r2 + r3
            int r4 = r2 % 128
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.ShortcutFactory.IsEnabledMessage = r4
            int r2 = r2 % r1
            br.com.xpinc.mobile.commons.session.customer.data.CustomerCache r2 = r0.ColorUtilsCompanion
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer r2 = r2.ColorUtils()
            r4 = 0
            if (r2 == 0) goto L34
            int r5 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.ShortcutFactory.WakelockPlusApi
            int r5 = r5 + 59
            int r6 = r5 % 128
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.ShortcutFactory.IsEnabledMessage = r6
            int r5 = r5 % r1
            br.com.xpinc.mobile.commons.session.customer.data.model.Customer$CompanyUser r2 = r2.getCompanyUser()
            if (r2 == 0) goto L34
            java.lang.String r2 = r2.getProfileName()
            int r5 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.ShortcutFactory.WakelockPlusApi
            int r5 = r5 + 17
            int r6 = r5 % 128
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.ShortcutFactory.IsEnabledMessage = r6
            int r5 = r5 % r1
            goto L35
        L34:
            r2 = r4
        L35:
            java.lang.String r1 = "Consulta"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            r5 = 0
            if (r1 != 0) goto L48
            java.lang.String r1 = "Operador"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r1 != 0) goto L48
            r1 = r5
            goto L49
        L48:
            r1 = r3
        L49:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.List r2 = (java.util.List) r2
            java.lang.String r6 = ""
            if (r21 == 0) goto L82
            android.content.res.Resources r7 = r0.IsEnabledMessage
            int r8 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.string.IsEnabledMessageCompanion
            java.lang.String r10 = r7.getString(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r6)
            int r11 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.drawable.ToggleMessage
            br.com.xpinc.mobile.commons.navigation.digitalaccount.model.ToDigitalAccountAdvertisementNavDirection r7 = new br.com.xpinc.mobile.commons.navigation.digitalaccount.model.ToDigitalAccountAdvertisementNavDirection
            r7.<init>(r5, r3, r4)
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType$Activation r3 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType.Activation.INSTANCE
            int r16 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.attr.IsEnabledMessageCompanion
            int r17 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.attr.IsEnabledMessageCompanion
            int r15 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.drawable.ColorUtils
            r12 = r3
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType r12 = (br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType) r12
            r14 = r7
            br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection r14 = (br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection) r14
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem r3 = new br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem
            r13 = 0
            r18 = 8
            r19 = 0
            r9 = r3
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r2.add(r3)
        L82:
            if (r1 != 0) goto Lb2
            android.content.res.Resources r1 = r0.IsEnabledMessage
            int r3 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.string.ICustomTabsCallbackStub
            java.lang.String r8 = r1.getString(r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r6)
            int r9 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.R.drawable.WakelockPlusApiCompanion
            br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceFromInvestmentAccountDeeplink r1 = new br.com.xpinc.finance.navigations.deeplinks.transference.TransferenceFromInvestmentAccountDeeplink
            java.lang.String r3 = r0.FlutterError
            r1.<init>(r3)
            java.lang.String r11 = r1.ColorUtilsCompanion()
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType$Transfer r1 = br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType.Transfer.INSTANCE
            r10 = r1
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType r10 = (br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutType) r10
            br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem r1 = new br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.presentation.adapter.ShortcutItem
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 240(0xf0, float:3.36E-43)
            r17 = 0
            r7 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r2.add(r1)
        Lb2:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.investment.account.home.withoutdigitalaccount.domain.pattern.ShortcutFactory.FlutterError(boolean):java.util.List");
    }
}
