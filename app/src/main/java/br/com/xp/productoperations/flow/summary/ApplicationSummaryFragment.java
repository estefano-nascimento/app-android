package br.com.xp.productoperations.flow.summary;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowSummaryBinding;
import br.com.xp.productoperations.databinding.ItemAcquisitionInfoBinding;
import br.com.xp.productoperations.flow.dateSelector.presentation.HasHeader;
import br.com.xpinc.riskgenius.scheduledterm.presentation.PortfolioRiskScheduledTermWidgetFragment;
import br.com.xpinc.riskgenius.summary.presentation.PortfolioRiskSummaryWidget;
import com.dynatrace.android.callback.Callback;
import com.google.common.primitives.ImmutableDoubleArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 $2\u00020\u00012\u00020\u0002:\u0001$B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0017\u0010\u0019J\u0017\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u0018\u0010\u001bJ'\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u001c2\u0006\u0010\u000e\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0016\u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010 R\u0018\u0010\u0017\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u0014\u0010\u001d\u001a\u00020!8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010#"}, d2 = {"Lbr/com/xp/productoperations/flow/summary/ApplicationSummaryFragment;", "Landroidx/fragment/app/Fragment;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/HasHeader;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "ColorUtilsCompanion", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtils", "(Landroidx/fragment/app/Fragment;)V", "Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;", "(Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;)V", "", "FlutterError", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "Lbr/com/xp/productoperations/flow/summary/SummaryCallback;", "Lbr/com/xp/productoperations/flow/summary/SummaryCallback;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowSummaryBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowSummaryBinding;", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowSummaryBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ApplicationSummaryFragment extends Fragment implements HasHeader {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private FragmentInvestmentFlowSummaryBinding IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private SummaryCallback IsEnabledMessage;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~i2;
        int i9 = ~(i7 | i8);
        int i10 = ~(i7 | i5);
        int i11 = ~i5;
        int i12 = i11 | i6;
        int i13 = ~(i2 | i12);
        int i14 = i9 | i10 | i13;
        int i15 = i13 | (~(i7 | i11 | i8));
        int i16 = (~i12) | i10;
        int i17 = i6 + i5 + i4 + ((-573665793) * i3) + ((-1595597844) * i);
        int i18 = i17 * i17;
        int i19 = ((-1787860089) * i6) + 959184896 + (1033409659 * i5) + ((-1473697548) * i14) + (1473697548 * i15) + ((-1410634874) * i16) + ((-377225216) * i4) + (1316749312 * i3) + (833617920 * i) + (497221632 * i18);
        int i20 = ((i6 * 2143800573) - 1595758) + (i5 * 2143800249) + (i14 * (-324)) + (i15 * 324) + (i16 * 162) + (i4 * 2143800411) + (i3 * 1405922725) + (i * (-1943733020)) + (i18 * 1827733504);
        return i19 + ((i20 * i20) * (-911933440)) != 1 ? FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JU\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0016\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0014j\b\u0012\u0004\u0012\u00020\u0005`\u00132\u0006\u0010\u0015\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lbr/com/xp/productoperations/flow/summary/ApplicationSummaryFragment$Companion;", "", "<init>", "()V", "BUNDLE_INVESTMENT_SUMMARY", "", "BUNDLE_HEADER_VALUE", "BUNDLE_SUMMARY_TEXT", "BUNDLE_DISCLAIMER_TEXT", "BUNDLE_SHOW_WARRANTY", "BUNDLE_REDEMPTION_INFORMATIVE", "TAG", "RISK_TAG", "RISK_SCHEDULED_TERM_TAG", "newInstance", "Lbr/com/xp/productoperations/flow/summary/ApplicationSummaryFragment;", "investmentSummary", "Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;", "headerValue", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "summaryTitle", "disclaimer", "showWarranty", "", "redemptionInformative", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "(Lbr/com/xp/productoperations/flow/summary/InvestmentSummary;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;ZLbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;)Lbr/com/xp/productoperations/flow/summary/ApplicationSummaryFragment;", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        public static /* synthetic */ ApplicationSummaryFragment newInstance$default(Companion companion, InvestmentSummary investmentSummary, ArrayList arrayList, String str, String str2, boolean z, RedemptionInformative redemptionInformative, int i, Object obj) {
            RedemptionInformative redemptionInformative2;
            int i2 = 2 % 2;
            Object obj2 = null;
            String str3 = (i & 8) != 0 ? null : str2;
            if ((i & 16) != 0) {
                int i3 = IsEnabledMessageCompanion + 67;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                z = false;
            }
            boolean z2 = z;
            if ((i & 32) != 0) {
                int i5 = IsEnabledMessage + 113;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    obj2.hashCode();
                    throw null;
                }
                redemptionInformative2 = null;
            } else {
                redemptionInformative2 = redemptionInformative;
            }
            return IsEnabledMessageCompanion(investmentSummary, arrayList, str, str3, z2, redemptionInformative2);
        }

        private static ApplicationSummaryFragment IsEnabledMessageCompanion(InvestmentSummary investmentSummary, ArrayList<String> arrayList, String str, String str2, boolean z, RedemptionInformative redemptionInformative) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(investmentSummary, "");
            Intrinsics.checkNotNullParameter(arrayList, "");
            Intrinsics.checkNotNullParameter(str, "");
            ApplicationSummaryFragment applicationSummaryFragment = new ApplicationSummaryFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("investment_summary", investmentSummary);
            bundle.putString("summary_title", str);
            bundle.putStringArrayList("header_value", arrayList);
            bundle.putString("disclaimer_text", str2);
            bundle.putBoolean("show_warranty", z);
            bundle.putParcelable("redemption_informative", redemptionInformative);
            applicationSummaryFragment.setArguments(bundle);
            int i2 = IsEnabledMessageCompanion + 7;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return applicationSummaryFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final FragmentInvestmentFlowSummaryBinding FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(this.IsEnabledMessageCompanion);
            throw null;
        }
        FragmentInvestmentFlowSummaryBinding fragmentInvestmentFlowSummaryBinding = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(fragmentInvestmentFlowSummaryBinding);
        int i3 = ColorUtils + 91;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return fragmentInvestmentFlowSummaryBinding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            this.IsEnabledMessage = (SummaryCallback) p0;
            int i4 = ColorUtils + 3;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement SummaryCallback");
            throw new ClassCastException(sb.toString());
        }
    }

    private static final void FlutterError(ApplicationSummaryFragment applicationSummaryFragment) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(applicationSummaryFragment, "");
        SummaryCallback summaryCallback = applicationSummaryFragment.IsEnabledMessage;
        if (summaryCallback == null) {
            int i4 = FlutterError + 125;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i6 = FlutterError + 115;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            summaryCallback = null;
        }
        summaryCallback.ICustomTabsServiceDefault();
        int i8 = FlutterError + 9;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object ColorUtilsCompanion(java.lang.Object[] r27) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment.ColorUtilsCompanion(java.lang.Object[]):java.lang.Object");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            ColorUtilsCompanion();
            IsEnabledMessage();
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ColorUtilsCompanion();
        IsEnabledMessage();
        int i3 = 8 / 0;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.IsEnabledMessageCompanion = null;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 71;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Fragment fragmentFindFragmentByTag = getChildFragmentManager().findFragmentByTag("PortfolioRiskSummaryWidget");
        if (fragmentFindFragmentByTag != null) {
            int i4 = FlutterError + 45;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                IsEnabledMessageCompanion(fragmentFindFragmentByTag);
                int i5 = 91 / 0;
            } else {
                IsEnabledMessageCompanion(fragmentFindFragmentByTag);
            }
        }
        IsEnabledMessageCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0029 A[PHI: r1
      0x0029: PHI (r1v6 androidx.fragment.app.Fragment) = (r1v5 androidx.fragment.app.Fragment), (r1v11 androidx.fragment.app.Fragment) binds: [B:20:0x0027, B:17:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment.ColorUtils
            int r1 = r1 + 39
            int r2 = r1 % 128
            br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = "PortfolioRiskScheduledTermWidget"
            if (r1 == 0) goto L1f
            androidx.fragment.app.FragmentManager r1 = r4.getChildFragmentManager()
            androidx.fragment.app.Fragment r1 = r1.findFragmentByTag(r2)
            r2 = 60
            int r2 = r2 / 0
            if (r1 == 0) goto L3e
            goto L29
        L1f:
            androidx.fragment.app.FragmentManager r1 = r4.getChildFragmentManager()
            androidx.fragment.app.Fragment r1 = r1.findFragmentByTag(r2)
            if (r1 == 0) goto L3e
        L29:
            int r2 = br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment.ColorUtils
            int r2 = r2 + 9
            int r3 = r2 % 128
            br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment.FlutterError = r3
            int r2 = r2 % r0
            r4.IsEnabledMessageCompanion(r1)
            int r1 = br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment.ColorUtils
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment.FlutterError = r2
            int r1 = r1 % r0
        L3e:
            r4.ColorUtils()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.flow.summary.ApplicationSummaryFragment.IsEnabledMessage():void");
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BackStackRecord backStackRecord = new BackStackRecord(getChildFragmentManager());
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = R.anim.fade_in;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = R.anim.fade_out;
        backStackRecord.ICustomTabsCallback = 0;
        backStackRecord._BOUNDARY = 0;
        int i2 = br.com.xp.productoperations.R.id.MediaBrowserCompatCustomActionCallback;
        PortfolioRiskSummaryWidget.Companion companion = PortfolioRiskSummaryWidget.INSTANCE;
        PortfolioRiskSummaryWidget portfolioRiskSummaryWidgetFlutterError = PortfolioRiskSummaryWidget.Companion.FlutterError();
        if (i2 != 0) {
            int i3 = ColorUtils + 113;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            backStackRecord.ColorUtils(i2, portfolioRiskSummaryWidgetFlutterError, "PortfolioRiskSummaryWidget", 2);
            int i5 = ColorUtils + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            backStackRecord.FlutterError();
            return;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        BackStackRecord backStackRecord = new BackStackRecord(getChildFragmentManager());
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda1 = R.anim.fade_in;
        backStackRecord.WakelockPlusApiCompanionExternalSyntheticLambda0 = R.anim.fade_out;
        backStackRecord.ICustomTabsCallback = 0;
        backStackRecord._BOUNDARY = 0;
        int i2 = br.com.xp.productoperations.R.id.MediaBrowserCompatConnectionCallback;
        PortfolioRiskScheduledTermWidgetFragment.Companion companion = PortfolioRiskScheduledTermWidgetFragment.INSTANCE;
        PortfolioRiskScheduledTermWidgetFragment portfolioRiskScheduledTermWidgetFragmentIsEnabledMessage = PortfolioRiskScheduledTermWidgetFragment.Companion.IsEnabledMessage();
        if (i2 != 0) {
            int i3 = ColorUtils + 43;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            backStackRecord.ColorUtils(i2, portfolioRiskScheduledTermWidgetFragmentIsEnabledMessage, "PortfolioRiskScheduledTermWidget", 2);
            int i5 = FlutterError + 77;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            backStackRecord.FlutterError();
            if (i6 == 0) {
                throw null;
            }
            return;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    private final void IsEnabledMessageCompanion(Fragment p0) {
        int i = 2 % 2;
        new BackStackRecord(getChildFragmentManager()).ColorUtils(p0).FlutterError();
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 75 / 0;
        }
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        ApplicationSummaryFragment applicationSummaryFragment = (ApplicationSummaryFragment) objArr[0];
        int i = 2 % 2;
        Iterator<T> it = ((InvestmentSummary) objArr[1]).getItems().iterator();
        int i2 = ColorUtils + 41;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 5 % 4;
        }
        while (true) {
            Object systemService = null;
            if (!it.hasNext()) {
                return null;
            }
            int i4 = ColorUtils + 93;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            List list = (List) it.next();
            FragmentActivity activity = applicationSummaryFragment.getActivity();
            if (activity != null) {
                systemService = activity.getSystemService("layout_inflater");
                int i6 = FlutterError + 75;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
            }
            Intrinsics.checkNotNull(systemService, "");
            ItemAcquisitionInfoBinding itemAcquisitionInfoBindingIsEnabledMessageCompanion = ItemAcquisitionInfoBinding.IsEnabledMessageCompanion((LayoutInflater) systemService);
            Intrinsics.checkNotNullExpressionValue(itemAcquisitionInfoBindingIsEnabledMessageCompanion, "");
            itemAcquisitionInfoBindingIsEnabledMessageCompanion.ColorUtilsCompanion.setText((CharSequence) list.get(0));
            itemAcquisitionInfoBindingIsEnabledMessageCompanion.ColorUtils.setText((CharSequence) list.get(1));
            applicationSummaryFragment.FlutterError().ColorUtilsCompanion.addView(itemAcquisitionInfoBindingIsEnabledMessageCompanion.IsEnabledMessageCompanion());
        }
    }

    private void FlutterError(View p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = FlutterError + 57;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            FlutterError().ColorUtils.setLabelText(p1);
            FlutterError().ColorUtils.setValueText(p2);
            return;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        FlutterError().ColorUtils.setLabelText(p1);
        FlutterError().ColorUtils.setValueText(p2);
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        return (View) ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{this, p0, p1, p2}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -2063204125, 2063204126);
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void FlutterError(ApplicationSummaryFragment applicationSummaryFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(applicationSummaryFragment);
                Callback.onClick_exit();
                throw null;
            }
            FlutterError(applicationSummaryFragment);
            Callback.onClick_exit();
            int i4 = FlutterError + 93;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 16 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final void ColorUtils(InvestmentSummary p0) {
        ColorUtils(ImmutableDoubleArray.Builder.IsEnabledMessage(), new Object[]{this, p0}, ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), ImmutableDoubleArray.Builder.IsEnabledMessage(), -1665604123, 1665604123);
    }

    static {
        int i = Messages_gKt + 123;
        ColorUtilsCompanion = i % 128;
        if (i % 2 != 0) {
            int i2 = 88 / 0;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$rHBEplvw8u5-pcIk1lYU9lFlh9s */
    public static /* synthetic */ void m302$r8$lambda$rHBEplvw8u5pcIk1lYU9lFlh9s(ApplicationSummaryFragment applicationSummaryFragment, View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(applicationSummaryFragment, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
