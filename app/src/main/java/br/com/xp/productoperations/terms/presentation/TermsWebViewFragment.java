package br.com.xp.productoperations.terms.presentation;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import br.com.xp.base.BaseFragment;
import br.com.xp.carteira.CustomApplication$$ExternalSyntheticApiModelOutline0;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.databinding.FragmentInvestmentTermsBinding;
import br.com.xp.productoperations.terms.domain.TermsWebViewContract;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import com.dynatrace.android.callback.Callback;
import com.google.android.material.snackbar.Snackbar;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 /2\u00020\u00012\u00020\u0002:\u0001/B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J!\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0004J\u000f\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001fR\u0014\u0010\u001c\u001a\u00020\u001e8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010 R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010!R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010!R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\"\u0010&R\"\u0010)\u001a\u00020(8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010."}, d2 = {"Lbr/com/xp/productoperations/terms/presentation/TermsWebViewFragment;", "Lbr/com/xp/base/BaseFragment;", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IView;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "IsEnabledMessageCompanion", "()Z", "ColorUtils", "onDestroy", "ColorUtilsCompanion", "", "FlutterError", "(Ljava/lang/String;)V", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentTermsBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentTermsBinding;", "()Lbr/com/xp/productoperations/databinding/FragmentInvestmentTermsBinding;", "Ljava/lang/String;", "IsEnabledMessage", "ToggleMessage", "Messages_gKt", "Lbr/com/xp/productoperations/terms/presentation/TermsContractCallback;", "Lbr/com/xp/productoperations/terms/presentation/TermsContractCallback;", "ToggleMessageCompanion", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IPresenter;", "presenter", "Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IPresenter;", "getPresenter", "()Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IPresenter;", "setPresenter", "(Lbr/com/xp/productoperations/terms/domain/TermsWebViewContract$IPresenter;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TermsWebViewFragment extends BaseFragment implements TermsWebViewContract.IView {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private String Messages_gKt;
    private FragmentInvestmentTermsBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private TermsContractCallback ToggleMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion;

    @Inject
    public TermsWebViewContract.IPresenter presenter;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i4;
        int i9 = ~(i7 | i8);
        int i10 = ~i3;
        int i11 = ~(i10 | i8);
        int i12 = i9 | i11 | (~(i | i3 | i4));
        int i13 = i7 | i10;
        int i14 = i9 | (~i13) | i11;
        int i15 = (~(i4 | i3)) | (~(i13 | i8)) | (~(i | i4));
        int i16 = i + i3 + i5 + ((-298151579) * i2) + ((-427515960) * i6);
        int i17 = i16 * i16;
        int i18 = (i * (-431502880)) + 875560960 + ((-431502880) * i3) + ((-1881159201) * i12) + ((-532648894) * i14) + (1881159201 * i15) + (1449656320 * i5) + ((-16252928) * i2) + (423624704 * i6) + (1109590016 * i17);
        int i19 = ((i * (-2003555040)) - 1632655964) + (i3 * (-2003555040)) + (i12 * (-423)) + (i14 * 846) + (i15 * 423) + (i5 * (-2003554617)) + (i2 * 1812671363) + (i6 * (-1519508360)) + (i17 * (-1288372224));
        return i18 + ((i19 * i19) * (-1796407296)) != 1 ? FlutterError(objArr) : ColorUtils(objArr);
    }

    private final FragmentInvestmentTermsBinding FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentTermsBinding fragmentInvestmentTermsBinding = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(fragmentInvestmentTermsBinding);
        int i4 = ToggleMessageCompanion + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return fragmentInvestmentTermsBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lbr/com/xp/productoperations/terms/presentation/TermsWebViewFragment$Companion;", "", "<init>", "()V", "BUNDLE_ASSET_ID", "", "BUNDLE_TITLE", "BUNDLE_WEBVIEW_URL", "BUNDLE_CATEGORY_VALUE", "TAG", "newInstance", "Lbr/com/xp/productoperations/terms/presentation/TermsWebViewFragment;", "assetId", "webViewUrlTerm", "categoryValue", "title", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        public static /* synthetic */ TermsWebViewFragment newInstance$default(Companion companion, String str, String str2, String str3, String str4, int i, Object obj) {
            int i2 = 2 % 2;
            if ((i & 1) != 0) {
                int i3 = IsEnabledMessageCompanion + 35;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    throw null;
                }
                str = null;
            }
            if ((i & 2) != 0) {
                int i4 = ColorUtils + 113;
                int i5 = i4 % 128;
                IsEnabledMessageCompanion = i5;
                if (i4 % 2 != 0) {
                    throw null;
                }
                int i6 = i5 + 21;
                ColorUtils = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 2 / 5;
                }
                str2 = null;
            }
            if ((i & 4) != 0) {
                int i8 = ColorUtils + 121;
                IsEnabledMessageCompanion = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 86 / 0;
                }
                str3 = null;
            }
            return ColorUtilsCompanion(str, str2, str3, str4);
        }

        private static TermsWebViewFragment ColorUtilsCompanion(String str, String str2, String str3, String str4) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str4, "");
            TermsWebViewFragment termsWebViewFragment = new TermsWebViewFragment();
            Bundle bundle = new Bundle();
            bundle.putString("asset_id", str);
            bundle.putString("page_title", str4);
            bundle.putString("html_url", str2);
            bundle.putString("category_value", str3);
            termsWebViewFragment.setArguments(bundle);
            int i2 = ColorUtils + 39;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 52 / 0;
            }
            return termsWebViewFragment;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final TermsWebViewContract.IPresenter getPresenter() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        TermsWebViewContract.IPresenter iPresenter = this.presenter;
        if (iPresenter != null) {
            return iPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = Messages_gKt + 103;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // br.com.xp.base.BaseFragment, dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) throws Exception {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onAttach(p0);
        try {
            this.ToggleMessageCompanion = (TermsContractCallback) p0;
            int i4 = ToggleMessageCompanion + 79;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement onTermsContractAccepted");
            throw new ClassCastException(sb.toString());
        } catch (Exception e) {
            throw e;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.ColorUtilsCompanion = FragmentInvestmentTermsBinding.ColorUtilsCompanion(p0, p1);
            RelativeLayout relativeLayoutIsEnabledMessageCompanion = FlutterError().IsEnabledMessageCompanion();
            Intrinsics.checkNotNullExpressionValue(relativeLayoutIsEnabledMessageCompanion, "");
            return relativeLayoutIsEnabledMessageCompanion;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        this.ColorUtilsCompanion = FragmentInvestmentTermsBinding.ColorUtilsCompanion(p0, p1);
        RelativeLayout relativeLayoutIsEnabledMessageCompanion2 = FlutterError().IsEnabledMessageCompanion();
        Intrinsics.checkNotNullExpressionValue(relativeLayoutIsEnabledMessageCompanion2, "");
        int i3 = 90 / 0;
        return relativeLayoutIsEnabledMessageCompanion2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        super.onDestroyView();
        this.ColorUtilsCompanion = null;
        int i4 = ToggleMessageCompanion + 51;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        String string;
        String string2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i2 = Messages_gKt + 69;
            ToggleMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            string = arguments.getString("asset_id");
            int i4 = Messages_gKt + 107;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        } else {
            string = null;
        }
        this.ColorUtils = string;
        if (arguments != null) {
            int i6 = Messages_gKt + 29;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            string2 = arguments.getString("page_title");
        } else {
            string2 = null;
        }
        this.IsEnabledMessage = string2;
        this.IsEnabledMessageCompanion = arguments != null ? arguments.getString("html_url") : null;
        this.Messages_gKt = arguments != null ? arguments.getString("category_value") : null;
        if (ColorUtils()) {
            String str = this.IsEnabledMessageCompanion;
            if (str != null) {
                int i8 = ToggleMessageCompanion + 125;
                Messages_gKt = i8 % 128;
                int i9 = i8 % 2;
                getPresenter().ColorUtilsCompanion(str);
            }
        } else if (((Boolean) IsEnabledMessageCompanion(314321451, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, -314321451, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion())).booleanValue()) {
            int i10 = Messages_gKt + 117;
            ToggleMessageCompanion = i10 % 128;
            int i11 = i10 % 2;
            String str2 = this.ColorUtils;
            if (str2 != null) {
                getPresenter().FlutterError(str2);
            }
        }
        FlutterError().FlutterError.setText(this.IsEnabledMessage);
        FlutterError().IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.terms.presentation.TermsWebViewFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = 2 % 2;
                int i13 = ColorUtilsCompanion + 5;
                ColorUtils = i13 % 128;
                if (i13 % 2 != 0) {
                    TermsWebViewFragment.$r8$lambda$mDlGhaxfcF5N9FMPHnY1L16x4Wo(this.FlutterError, view);
                    int i14 = 28 / 0;
                } else {
                    TermsWebViewFragment.$r8$lambda$mDlGhaxfcF5N9FMPHnY1L16x4Wo(this.FlutterError, view);
                }
                int i15 = ColorUtils + 25;
                ColorUtilsCompanion = i15 % 128;
                if (i15 % 2 == 0) {
                    int i16 = 93 / 0;
                }
            }
        });
    }

    private static final void IsEnabledMessage(TermsWebViewFragment termsWebViewFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termsWebViewFragment, "");
        TermsContractCallback termsContractCallback = null;
        if (!termsWebViewFragment.ColorUtils()) {
            if (((Boolean) IsEnabledMessageCompanion(314321451, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{termsWebViewFragment}, -314321451, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion())).booleanValue()) {
                TermsContractCallback termsContractCallback2 = termsWebViewFragment.ToggleMessageCompanion;
                if (termsContractCallback2 == null) {
                    int i2 = Messages_gKt + 11;
                    ToggleMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                } else {
                    termsContractCallback = termsContractCallback2;
                }
                termsContractCallback.ICustomTabsService();
                return;
            }
            return;
        }
        int i4 = ToggleMessageCompanion + 33;
        int i5 = i4 % 128;
        Messages_gKt = i5;
        int i6 = i4 % 2;
        TermsContractCallback termsContractCallback3 = termsWebViewFragment.ToggleMessageCompanion;
        if (termsContractCallback3 == null) {
            int i7 = i5 + 3;
            ToggleMessageCompanion = i7 % 128;
            if (i7 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            termsContractCallback = termsContractCallback3;
        }
        String str = termsWebViewFragment.Messages_gKt;
        termsContractCallback.ToggleMessageCompanion(str != null ? str : "");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            super.onDestroy();
            hideLoadingNow();
        } else {
            super.onDestroy();
            hideLoadingNow();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    @Override // br.com.xp.productoperations.terms.domain.TermsWebViewContract.IView
    public final void ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 75;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Snackbar.make(FlutterError().FlutterError, R.string.ColorUtilsCompanion, -1).show();
            int i3 = Messages_gKt + 13;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return;
        }
        Snackbar.make(FlutterError().FlutterError, R.string.ColorUtilsCompanion, -1).show();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        TextView textView;
        int i;
        TermsWebViewFragment termsWebViewFragment = (TermsWebViewFragment) objArr[0];
        String str = (String) objArr[1];
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        if (Build.VERSION.SDK_INT < 24) {
            termsWebViewFragment.FlutterError().ColorUtils.setText(Html.fromHtml(str));
            int i3 = Messages_gKt + 49;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return null;
        }
        int i5 = ToggleMessageCompanion + 27;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            textView = termsWebViewFragment.FlutterError().ColorUtils;
            i = 103;
        } else {
            textView = termsWebViewFragment.FlutterError().ColorUtils;
            i = 63;
        }
        textView.setText(CustomApplication$$ExternalSyntheticApiModelOutline0.m(str, i));
        return null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        boolean z = false;
        int i = 2 % 2;
        if (((TermsWebViewFragment) objArr[0]).ColorUtils != null) {
            int i2 = ToggleMessageCompanion + 99;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            z = true;
        } else {
            int i4 = ToggleMessageCompanion + 81;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 4;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // br.com.xp.productoperations.terms.domain.TermsWebViewContract.IView
    public final void FlutterError(String p0) {
        IsEnabledMessageCompanion(-2088927688, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this, p0}, 2088927689, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion());
    }

    public final void setPresenter(TermsWebViewContract.IPresenter iPresenter) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(iPresenter, "");
        this.presenter = iPresenter;
        if (i3 != 0) {
            obj.hashCode();
            throw null;
        }
        int i4 = ToggleMessageCompanion + 93;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    private final boolean ColorUtils() {
        int i = 2 % 2;
        if (this.IsEnabledMessageCompanion != null) {
            int i2 = ToggleMessageCompanion + 43;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        int i4 = Messages_gKt + 97;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    private final boolean IsEnabledMessageCompanion() {
        return ((Boolean) IsEnabledMessageCompanion(314321451, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{this}, -314321451, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion())).booleanValue();
    }

    private static /* synthetic */ void IsEnabledMessage(TermsWebViewFragment termsWebViewFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessage(termsWebViewFragment);
                Callback.onClick_exit();
            } else {
                IsEnabledMessage(termsWebViewFragment);
                Callback.onClick_exit();
                throw null;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    static {
        int i = WakelockPlusApiCompanion + 115;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void $r8$lambda$mDlGhaxfcF5N9FMPHnY1L16x4Wo(TermsWebViewFragment termsWebViewFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(termsWebViewFragment, view);
        if (i3 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
