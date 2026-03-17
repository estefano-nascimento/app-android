package br.com.xp.productoperations.flow.quantitySelector.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwner;
import br.com.xp.base.SingleLiveEvent;
import br.com.xp.components.SetOnCalculateListener;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.Validations;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowQuantitySelectorBinding;
import br.com.xp.productoperations.flow.base.AmountToSimulateRisk;
import br.com.xp.productoperations.flow.dateSelector.presentation.HasHeader;
import br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorState;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener;
import br.com.xp.shared.extensions.AccessibilityExtensionsKt;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.shared.viewmodel.SafeObserver;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.soma.mygoalprojection.SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4;
import br.com.xpinc.riskgenius.riskgenius.databinding.PortfolioRiskBottomSheetBinding;
import br.com.xpinc.riskgenius.simulate.presentation.PortfolioRiskBottomSheetView;
import br.com.xpinc.soma.riskgenius.SomaCardRisk;
import br.com.xpinc.soma.riskgenius.databinding.SomaCardRiskBinding;
import br.com.xpinc.treasury.databinding.TreasuryConfirmationFragmentContentBinding;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.wallet.LineItem;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 02\u00020\u00012\u00020\u00022\u00020\u0003:\u00010B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0007\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u001e2\u0006\u0010\u000f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u0019\u0010\u001fJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010 J\u000f\u0010\u001c\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u0005J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u0005R\u001b\u0010&\u001a\u00020!8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010$\u001a\u00020'8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0016\u0010(R\u0016\u0010\u001c\u001a\u00020\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0016\u001a\u00020+8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u001c\u0010,R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b&\u0010-R\u0018\u0010)\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010/"}, d2 = {"Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/HasHeader;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "<init>", "()V", "Landroid/content/Context;", "p0", "", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "IsEnabledMessageCompanion", "(D)V", "", "FlutterError", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "ColorUtils", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;)V", "", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "(Ljava/lang/String;Z)V", "Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorViewModel;", "WakelockPlusApiCompanion", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "ColorUtilsCompanion", "()Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorViewModel;", "IsEnabledMessage", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowQuantitySelectorBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowQuantitySelectorBinding;", "ToggleMessage", "Z", "Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorCallback;", "Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorCallback;", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "Lbr/com/xp/productoperations/flow/base/AmountToSimulateRisk;", "Lbr/com/xp/productoperations/flow/base/AmountToSimulateRisk;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class QuantitySelectorFragment extends BaseMvvmFragment implements HasHeader, ValuePickerListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(QuantitySelectorFragment.class, "viewModel", "getViewModel()Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private QuantitySelectorCallback IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private AmountToSimulateRisk ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private OrderProductValidation FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private FragmentInvestmentFlowQuantitySelectorBinding ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private boolean ColorUtils = true;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    public static /* synthetic */ Object FlutterError(int i, int i2, int i3, int i4, int i5, int i6, Object[] objArr) {
        int i7 = ~i6;
        int i8 = (~(i7 | i5)) | i2;
        int i9 = i5 | i2 | i7;
        int i10 = i2 + i6 + i3 + (1159740906 * i4) + ((-617157175) * i);
        int i11 = i10 * i10;
        int i12 = ((i2 * 934236018) - 2089811968) + (934236018 * i6) + (i8 * (-953110385)) + ((-953110385) * i9) + (953110385 * i7) + ((-18874368) * i3) + (1488977920 * i4) + (2111832064 * i) + (2070937600 * i11);
        int i13 = (i2 * (-824977050)) + 1921657099 + (i6 * (-824977050)) + (i8 * (-923)) + (i9 * (-923)) + (i7 * 923) + (i3 * (-824977973)) + (i4 * (-135083378)) + (i * 1125239651) + (i11 * 298844160);
        int i14 = i12 + (i13 * i13 * 2098200576);
        return i14 != 1 ? i14 != 2 ? IsEnabledMessage(objArr) : ColorUtils(objArr) : IsEnabledMessageCompanion(objArr);
    }

    public QuantitySelectorFragment() {
        final QuantitySelectorFragment quantitySelectorFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(QuantitySelectorViewModel.class), quantitySelectorFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment$special$$inlined$appViewModel$1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 101;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return quantitySelectorFragment.getFactory();
                }
                quantitySelectorFragment.getFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 111;
                FlutterError = i2 % 128;
                if (i2 % 2 != 0) {
                    return IsEnabledMessageCompanion();
                }
                IsEnabledMessageCompanion();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ QuantitySelectorViewModel access$getViewModel(QuantitySelectorFragment quantitySelectorFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        QuantitySelectorViewModel quantitySelectorViewModelColorUtilsCompanion = quantitySelectorFragment.ColorUtilsCompanion();
        int i4 = Messages_gKt + 115;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return quantitySelectorViewModelColorUtilsCompanion;
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0018R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorFragment$Companion;", "", "<init>", "()V", "TAG", "", "BUNDLE_HEADER_VALUE", "BUNDLE_ORDER_VALIDATION", "BUNDLE_SELECTED_QUANTITY", "BUNDLE_CURRENT_VALUE", "NOT_FOUND", "", "BUNDLE_HEADER_TITLE", "DEFAULT_HEADER_TITLE", "DELAY", "", "newInstance", "Landroidx/fragment/app/Fragment;", "headerValue", "selectedQuantity", "validation", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "currentValue", "headerTitle", "(DDLbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/lang/Double;Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        public static /* synthetic */ Fragment newInstance$default(Companion companion, double d, double d2, OrderProductValidation orderProductValidation, Double d3, String str, int i, Object obj) {
            String str2;
            int i2 = 2 % 2;
            int i3 = ColorUtilsCompanion;
            int i4 = i3 + 17;
            ColorUtils = i4 % 128;
            Double d4 = (i4 % 2 != 0 ? (i & 8) == 0 : (i & 91) == 0) ? d3 : null;
            if ((i & 16) != 0) {
                int i5 = i3 + 91;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                str2 = null;
            } else {
                str2 = str;
            }
            return ColorUtils(d, d2, orderProductValidation, d4, str2);
        }

        public static Fragment ColorUtils(double d, double d2, OrderProductValidation orderProductValidation, Double d3, String str) {
            double dDoubleValue;
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(orderProductValidation, "");
            QuantitySelectorFragment quantitySelectorFragment = new QuantitySelectorFragment();
            Bundle bundle = new Bundle();
            bundle.putDouble("header_value", d);
            bundle.putParcelable("order_validation", orderProductValidation);
            bundle.putDouble("selected_quantity", d2);
            if (d3 != null) {
                int i2 = ColorUtils + 105;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    d3.doubleValue();
                    throw null;
                }
                dDoubleValue = d3.doubleValue();
            } else {
                dDoubleValue = -1.0d;
            }
            bundle.putDouble("current_value", dDoubleValue);
            bundle.putString("header_title", str);
            quantitySelectorFragment.setArguments(bundle);
            QuantitySelectorFragment quantitySelectorFragment2 = quantitySelectorFragment;
            int i3 = ColorUtilsCompanion + 21;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 47 / 0;
            }
            return quantitySelectorFragment2;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 1;
        WakelockPlusApiCompanioncodec2 = i % 128;
        int i2 = i % 2;
    }

    private final QuantitySelectorViewModel ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        QuantitySelectorViewModel quantitySelectorViewModel = (QuantitySelectorViewModel) this.IsEnabledMessage.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = WakelockPlusApi + 87;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return quantitySelectorViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        QuantitySelectorFragment quantitySelectorFragment = (QuantitySelectorFragment) objArr[0];
        Context context = (Context) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        super.onAttach(context);
        try {
            quantitySelectorFragment.IsEnabledMessageCompanion = (QuantitySelectorCallback) context;
            quantitySelectorFragment.ToggleMessage = (AmountToSimulateRisk) context;
            int i4 = Messages_gKt + 119;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            return null;
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(context);
            sb.append(" must implement onQuantitySelected and AmountToSimulateRisk");
            throw new ClassCastException(sb.toString());
        }
    }

    private static final void ColorUtilsCompanion(QuantitySelectorFragment quantitySelectorFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(quantitySelectorFragment, "");
        QuantitySelectorCallback quantitySelectorCallback = quantitySelectorFragment.IsEnabledMessageCompanion;
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = null;
        if (quantitySelectorCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = Messages_gKt + 99;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            quantitySelectorCallback = null;
        }
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding2 = quantitySelectorFragment.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding2 == null) {
            int i4 = WakelockPlusApi + 73;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowQuantitySelectorBinding2 = null;
        }
        Number numberFlutterError = fragmentInvestmentFlowQuantitySelectorBinding2.Messages_gKt.FlutterError();
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding3 = quantitySelectorFragment.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding3 == null) {
            int i6 = WakelockPlusApi + 125;
            Messages_gKt = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i7 == 0) {
                throw null;
            }
        } else {
            fragmentInvestmentFlowQuantitySelectorBinding = fragmentInvestmentFlowQuantitySelectorBinding3;
        }
        quantitySelectorCallback.IsEnabledMessage(numberFlutterError, fragmentInvestmentFlowQuantitySelectorBinding.Messages_gKt.ColorUtilsCompanion());
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        Double dValueOf;
        String string;
        Double maximumQuantity;
        Validations validations;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = (FragmentInvestmentFlowQuantitySelectorBinding) DataBindingUtil.inflate(getLayoutInflater(), R.layout._CREATION, p1, false);
        this.ColorUtilsCompanion = fragmentInvestmentFlowQuantitySelectorBinding;
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding2 = null;
        if (fragmentInvestmentFlowQuantitySelectorBinding == null) {
            int i2 = WakelockPlusApi + 101;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowQuantitySelectorBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowQuantitySelectorBinding = null;
        }
        fragmentInvestmentFlowQuantitySelectorBinding.setLifecycleOwner(this);
        fragmentInvestmentFlowQuantitySelectorBinding.ColorUtilsCompanion(ColorUtilsCompanion());
        Bundle arguments = getArguments();
        if (arguments != null) {
            dValueOf = Double.valueOf(arguments.getDouble("header_value"));
        } else {
            int i3 = Messages_gKt + 97;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
            dValueOf = null;
        }
        this.FlutterError = arguments != null ? (OrderProductValidation) arguments.getParcelable("order_validation") : null;
        double d = arguments != null ? arguments.getDouble("current_value") : -1.0d;
        if (arguments == null || (string = arguments.getString("header_title")) == null) {
            string = "Saldo disponível";
        }
        OrderProductValidation orderProductValidation = this.FlutterError;
        if (orderProductValidation != null) {
            ColorUtils(orderProductValidation);
            Double minimumQuantity = orderProductValidation.getValidations().getMinimumQuantity();
            if (minimumQuantity != null) {
                double dDoubleValue = minimumQuantity.doubleValue();
                FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding3 = this.ColorUtilsCompanion;
                if (fragmentInvestmentFlowQuantitySelectorBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentInvestmentFlowQuantitySelectorBinding3 = null;
                }
                fragmentInvestmentFlowQuantitySelectorBinding3.Messages_gKt.setMin(dDoubleValue);
            }
            Double unityPrice = orderProductValidation.getValidations().getUnityPrice();
            if (unityPrice != null) {
                int i5 = Messages_gKt + 67;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                double dDoubleValue2 = unityPrice.doubleValue();
                FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding4 = this.ColorUtilsCompanion;
                if (fragmentInvestmentFlowQuantitySelectorBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentInvestmentFlowQuantitySelectorBinding4 = null;
                }
                fragmentInvestmentFlowQuantitySelectorBinding4.Messages_gKt.setPU(dDoubleValue2);
            }
            Integer factor = orderProductValidation.getValidations().getFactor();
            if (factor != null) {
                int iIntValue = factor.intValue();
                FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding5 = this.ColorUtilsCompanion;
                if (fragmentInvestmentFlowQuantitySelectorBinding5 == null) {
                    int i7 = WakelockPlusApi + 125;
                    Messages_gKt = i7 % 128;
                    int i8 = i7 % 2;
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentInvestmentFlowQuantitySelectorBinding5 = null;
                }
                fragmentInvestmentFlowQuantitySelectorBinding5.Messages_gKt.setFactor(iIntValue);
            }
        }
        if (d == -1.0d) {
            OrderProductValidation orderProductValidation2 = this.FlutterError;
            if (orderProductValidation2 != null && (validations = orderProductValidation2.getValidations()) != null) {
                int i9 = WakelockPlusApi + 101;
                Messages_gKt = i9 % 128;
                int i10 = i9 % 2;
                Double maximumQuantity2 = validations.getMaximumQuantity();
                if (maximumQuantity2 != null) {
                    double dDoubleValue3 = maximumQuantity2.doubleValue();
                    FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding6 = this.ColorUtilsCompanion;
                    if (fragmentInvestmentFlowQuantitySelectorBinding6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        fragmentInvestmentFlowQuantitySelectorBinding6 = null;
                    }
                    fragmentInvestmentFlowQuantitySelectorBinding6.Messages_gKt.setMax(dDoubleValue3);
                }
            }
        } else {
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding7 = this.ColorUtilsCompanion;
            if (fragmentInvestmentFlowQuantitySelectorBinding7 == null) {
                int i11 = WakelockPlusApi + 115;
                Messages_gKt = i11 % 128;
                if (i11 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentInvestmentFlowQuantitySelectorBinding2.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowQuantitySelectorBinding7 = null;
            }
            fragmentInvestmentFlowQuantitySelectorBinding7.Messages_gKt.setValueWithoutCalculate(d);
            OrderProductValidation orderProductValidation3 = this.FlutterError;
            if (orderProductValidation3 != null) {
                int i12 = Messages_gKt + 119;
                WakelockPlusApi = i12 % 128;
                int i13 = i12 % 2;
                Validations validations2 = orderProductValidation3.getValidations();
                if (validations2 != null && (maximumQuantity = validations2.getMaximumQuantity()) != null) {
                    int i14 = Messages_gKt + 51;
                    WakelockPlusApi = i14 % 128;
                    int i15 = i14 % 2;
                    double dDoubleValue4 = maximumQuantity.doubleValue();
                    FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding8 = this.ColorUtilsCompanion;
                    if (fragmentInvestmentFlowQuantitySelectorBinding8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("");
                        fragmentInvestmentFlowQuantitySelectorBinding8 = null;
                    }
                    fragmentInvestmentFlowQuantitySelectorBinding8.Messages_gKt.setMaximumWithoutCalculate(dDoubleValue4);
                }
            }
        }
        if (dValueOf != null) {
            double dDoubleValue5 = dValueOf.doubleValue();
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding9 = this.ColorUtilsCompanion;
            if (fragmentInvestmentFlowQuantitySelectorBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowQuantitySelectorBinding9 = null;
            }
            View root = fragmentInvestmentFlowQuantitySelectorBinding9.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
            FlutterError(root, string, KotlinExtensionsKt.ColorUtilsCompanion(Double.valueOf(dDoubleValue5)));
        }
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding10 = this.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding10 == null) {
            int i16 = Messages_gKt + 11;
            WakelockPlusApi = i16 % 128;
            if (i16 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i17 = 18 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentInvestmentFlowQuantitySelectorBinding10 = null;
        }
        fragmentInvestmentFlowQuantitySelectorBinding10.ToggleMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment$$ExternalSyntheticLambda2
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i18 = 2 % 2;
                int i19 = FlutterError + 87;
                IsEnabledMessageCompanion = i19 % 128;
                int i20 = i19 % 2;
                QuantitySelectorFragment.$r8$lambda$B4p2wIbUVPqOM_Ap5FQh49qvn5I(this.ColorUtils, view);
                int i21 = FlutterError + 99;
                IsEnabledMessageCompanion = i21 % 128;
                if (i21 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding11 = this.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding11 == null) {
            int i18 = WakelockPlusApi + 79;
            Messages_gKt = i18 % 128;
            int i19 = i18 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowQuantitySelectorBinding2 = fragmentInvestmentFlowQuantitySelectorBinding11;
        }
        return fragmentInvestmentFlowQuantitySelectorBinding2.getRoot();
    }

    /* JADX INFO: renamed from: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment$onViewCreated$1 */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/productoperations/flow/quantitySelector/presentation/QuantitySelectorFragment$onViewCreated$1;", "Lbr/com/xp/components/SetOnCalculateListener;", "Lkotlin/Pair;", "", "", "p0", "", "IsEnabledMessageCompanion", "(Lkotlin/Pair;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class AnonymousClass1 implements SetOnCalculateListener {
        private static int IsEnabledMessage = 0;
        private static int IsEnabledMessageCompanion = 1;

        AnonymousClass1() {
        }

        @Override // br.com.xp.components.SetOnCalculateListener
        public final void IsEnabledMessageCompanion(Pair<? extends Number, Double> p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 115;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            QuantitySelectorViewModel.ColorUtilsCompanion(-2111572289, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{QuantitySelectorFragment.access$getViewModel(QuantitySelectorFragment.this), Double.valueOf(p0.getSecond().doubleValue())}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 2111572290);
            int i4 = IsEnabledMessageCompanion + 117;
            IsEnabledMessage = i4 % 128;
            if (i4 % 2 != 0) {
                throw null;
            }
        }
    }

    private static final Unit FlutterError(QuantitySelectorFragment quantitySelectorFragment, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quantitySelectorFragment, "");
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = quantitySelectorFragment.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding == null) {
            int i4 = Messages_gKt + 47;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowQuantitySelectorBinding = null;
        }
        Object[] objArr = {quantitySelectorFragment, Boolean.valueOf(z), Double.valueOf(fragmentInvestmentFlowQuantitySelectorBinding.Messages_gKt.ColorUtilsCompanion()), quantitySelectorFragment};
        FlutterError(LineItem.Builder.ColorUtils(), 471273139, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -471273139, objArr);
        Unit unit = Unit.INSTANCE;
        int i6 = WakelockPlusApi + 1;
        Messages_gKt = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static final Unit ColorUtils(QuantitySelectorFragment quantitySelectorFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(quantitySelectorFragment, "");
            quantitySelectorFragment.FlutterError();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(quantitySelectorFragment, "");
        quantitySelectorFragment.FlutterError();
        int i3 = 17 / 0;
        return Unit.INSTANCE;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        Double dValueOf;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        QuantitySelectorViewModel quantitySelectorViewModelColorUtilsCompanion = ColorUtilsCompanion();
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = this.ColorUtilsCompanion;
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding2 = null;
        if (fragmentInvestmentFlowQuantitySelectorBinding == null) {
            int i4 = Messages_gKt + 57;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowQuantitySelectorBinding = null;
        }
        QuantitySelectorViewModel.ColorUtilsCompanion(-2111572289, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{quantitySelectorViewModelColorUtilsCompanion, Double.valueOf(fragmentInvestmentFlowQuantitySelectorBinding.Messages_gKt.ColorUtilsCompanion())}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 2111572290);
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding3 = this.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding3 == null) {
            int i5 = WakelockPlusApi + 93;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowQuantitySelectorBinding3 = null;
        }
        fragmentInvestmentFlowQuantitySelectorBinding3.Messages_gKt.setOnCalculateListener(new SetOnCalculateListener() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment.onViewCreated.1
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            AnonymousClass1() {
            }

            @Override // br.com.xp.components.SetOnCalculateListener
            public final void IsEnabledMessageCompanion(Pair<? extends Number, Double> p02) {
                int i7 = 2 % 2;
                int i22 = IsEnabledMessageCompanion + 115;
                IsEnabledMessage = i22 % 128;
                int i32 = i22 % 2;
                Intrinsics.checkNotNullParameter(p02, "");
                QuantitySelectorViewModel.ColorUtilsCompanion(-2111572289, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), new Object[]{QuantitySelectorFragment.access$getViewModel(QuantitySelectorFragment.this), Double.valueOf(p02.getSecond().doubleValue())}, TreasuryConfirmationFragmentContentBinding.IsEnabledMessageCompanion(), 2111572290);
                int i42 = IsEnabledMessageCompanion + 117;
                IsEnabledMessage = i42 % 128;
                if (i42 % 2 != 0) {
                    throw null;
                }
            }
        });
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding4 = this.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding4 == null) {
            int i7 = WakelockPlusApi + 41;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowQuantitySelectorBinding4 = null;
        }
        fragmentInvestmentFlowQuantitySelectorBinding4.IsEnabledMessage.setCanOperateListener(new Function1() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment$$ExternalSyntheticLambda3
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i9 = 2 % 2;
                int i10 = ColorUtilsCompanion + 97;
                FlutterError = i10 % 128;
                int i11 = i10 % 2;
                Unit unitM297$r8$lambda$t0I12lCO4WYOxZ7Dp8OHQ1JgU = QuantitySelectorFragment.m297$r8$lambda$t0I12lCO4WYOxZ7Dp8OHQ1JgU(this.IsEnabledMessage, ((Boolean) obj).booleanValue());
                int i12 = FlutterError + 101;
                ColorUtilsCompanion = i12 % 128;
                int i13 = i12 % 2;
                return unitM297$r8$lambda$t0I12lCO4WYOxZ7Dp8OHQ1JgU;
            }
        });
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding5 = this.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowQuantitySelectorBinding5 = null;
        }
        fragmentInvestmentFlowQuantitySelectorBinding5.IsEnabledMessage.setExpandingListener(new Function0() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = 2 % 2;
                int i10 = FlutterError + 69;
                IsEnabledMessageCompanion = i10 % 128;
                int i11 = i10 % 2;
                Unit unitM296$r8$lambda$MDP5S922FQULUUSzqchcuEqj4w = QuantitySelectorFragment.m296$r8$lambda$MDP5S922FQULUUSzqchcuEqj4w(this.IsEnabledMessage);
                int i12 = IsEnabledMessageCompanion + 107;
                FlutterError = i12 % 128;
                int i13 = i12 % 2;
                return unitM296$r8$lambda$MDP5S922FQULUUSzqchcuEqj4w;
            }
        });
        IsEnabledMessageCompanion();
        Bundle arguments = getArguments();
        if (arguments != null) {
            int i9 = WakelockPlusApi + 73;
            Messages_gKt = i9 % 128;
            int i10 = i9 % 2;
            dValueOf = Double.valueOf(arguments.getDouble("selected_quantity"));
        } else {
            dValueOf = null;
        }
        if (dValueOf != null) {
            int i11 = WakelockPlusApi + 27;
            Messages_gKt = i11 % 128;
            if (i11 % 2 == 0) {
                throw null;
            }
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding6 = this.ColorUtilsCompanion;
            if (fragmentInvestmentFlowQuantitySelectorBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentInvestmentFlowQuantitySelectorBinding2 = fragmentInvestmentFlowQuantitySelectorBinding6;
            }
            fragmentInvestmentFlowQuantitySelectorBinding2.Messages_gKt.setSelectedQuantity(dValueOf.doubleValue());
        }
    }

    private final void IsEnabledMessageCompanion(double p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        AmountToSimulateRisk amountToSimulateRisk = this.ToggleMessage;
        if (amountToSimulateRisk != null) {
            amountToSimulateRisk.ColorUtils(p0);
            int i3 = WakelockPlusApi + 81;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object IsEnabledMessage(java.lang.Object[] r9) {
        /*
            r0 = 0
            r1 = r9[r0]
            br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment r1 = (br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment) r1
            r2 = 1
            r3 = r9[r2]
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            r4 = 2
            r5 = r9[r4]
            java.lang.Number r5 = (java.lang.Number) r5
            double r5 = r5.doubleValue()
            r7 = 3
            r9 = r9[r7]
            br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener r9 = (br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener) r9
            int r7 = r4 % r4
            int r7 = br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment.Messages_gKt
            int r7 = r7 + 53
            int r8 = r7 % 128
            br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment.WakelockPlusApi = r8
            int r7 = r7 % r4
            r8 = 0
            if (r7 == 0) goto L32
            br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorCallback r1 = r1.IsEnabledMessageCompanion
            r7 = 96
            int r7 = r7 / r0
            if (r1 != 0) goto L44
            goto L36
        L32:
            br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorCallback r1 = r1.IsEnabledMessageCompanion
            if (r1 != 0) goto L44
        L36:
            java.lang.String r0 = ""
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            int r0 = br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment.WakelockPlusApi
            int r0 = r0 + r2
            int r1 = r0 % 128
            br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment.Messages_gKt = r1
            int r0 = r0 % r4
            r1 = r8
        L44:
            r1.ColorUtilsCompanion(r3, r5, r9)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment.IsEnabledMessage(java.lang.Object[]):java.lang.Object");
    }

    private final void ColorUtils(OrderProductValidation p0) {
        Object systemService;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 59;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Iterator<T> it = p0.getAdditionalData().iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            FragmentActivity activity = getActivity();
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = null;
            if (activity != null) {
                int i4 = Messages_gKt + 121;
                WakelockPlusApi = i4 % 128;
                int i5 = i4 % 2;
                systemService = activity.getSystemService("layout_inflater");
            } else {
                systemService = null;
            }
            Intrinsics.checkNotNull(systemService, "");
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.ICustomTabsService, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase2);
            if (textView != null) {
                int i6 = WakelockPlusApi + 27;
                Messages_gKt = i6 % 128;
                int i7 = i6 % 2;
                textView.setText((CharSequence) list.get(0));
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase3);
            if (textView2 != null) {
                textView2.setText((CharSequence) list.get(1));
            }
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding2 = this.ColorUtilsCompanion;
            if (fragmentInvestmentFlowQuantitySelectorBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i8 = WakelockPlusApi + 53;
                Messages_gKt = i8 % 128;
                int i9 = i8 % 2;
            } else {
                fragmentInvestmentFlowQuantitySelectorBinding = fragmentInvestmentFlowQuantitySelectorBinding2;
            }
            fragmentInvestmentFlowQuantitySelectorBinding.ColorUtilsCompanion.addView(viewInflate);
        }
    }

    private void FlutterError(View p0, String p1, String p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        Messages_gKt = i2 % 128;
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            Intrinsics.checkNotNullParameter(p1, "");
            Intrinsics.checkNotNullParameter(p2, "");
            fragmentInvestmentFlowQuantitySelectorBinding.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding2 = this.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApi + 53;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            fragmentInvestmentFlowQuantitySelectorBinding2 = null;
        }
        fragmentInvestmentFlowQuantitySelectorBinding2.FlutterError.setLabelText(p1);
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding3 = this.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding3 == null) {
            int i5 = WakelockPlusApi + 123;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowQuantitySelectorBinding = fragmentInvestmentFlowQuantitySelectorBinding3;
        }
        fragmentInvestmentFlowQuantitySelectorBinding.FlutterError.setValueText(p2);
    }

    private static final Unit IsEnabledMessageCompanion(QuantitySelectorFragment quantitySelectorFragment, QuantitySelectorState quantitySelectorState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quantitySelectorFragment, "");
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = null;
        if (quantitySelectorState instanceof QuantitySelectorState.RemoveRiskGeniusListener) {
            quantitySelectorFragment.ToggleMessage = null;
            int i4 = WakelockPlusApi + 105;
            Messages_gKt = i4 % 128;
            int i5 = i4 % 2;
        } else if (quantitySelectorState instanceof QuantitySelectorState.DisableButtonNext) {
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding2 = quantitySelectorFragment.ColorUtilsCompanion;
            if (fragmentInvestmentFlowQuantitySelectorBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentInvestmentFlowQuantitySelectorBinding = fragmentInvestmentFlowQuantitySelectorBinding2;
            }
            fragmentInvestmentFlowQuantitySelectorBinding.ToggleMessage.setEnabled(false);
        } else if (quantitySelectorState instanceof QuantitySelectorState.LoadingBottomSheet) {
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding3 = quantitySelectorFragment.ColorUtilsCompanion;
            if (fragmentInvestmentFlowQuantitySelectorBinding3 == null) {
                int i6 = WakelockPlusApi + 101;
                Messages_gKt = i6 % 128;
                if (i6 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    int i7 = 39 / 0;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                }
            } else {
                fragmentInvestmentFlowQuantitySelectorBinding = fragmentInvestmentFlowQuantitySelectorBinding3;
            }
            fragmentInvestmentFlowQuantitySelectorBinding.IsEnabledMessage.ColorUtilsCompanion();
        } else {
            if (!(quantitySelectorState instanceof QuantitySelectorState.isGeniusOfflne)) {
                throw new NoWhenBranchMatchedException();
            }
            int i8 = WakelockPlusApi + 59;
            Messages_gKt = i8 % 128;
            if (i8 % 2 == 0) {
                Object[] objArr = {quantitySelectorFragment, false, Double.valueOf(((QuantitySelectorState.isGeniusOfflne) quantitySelectorState).ColorUtils()), quantitySelectorFragment};
                FlutterError(LineItem.Builder.ColorUtils(), 471273139, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -471273139, objArr);
            } else {
                Object[] objArr2 = {quantitySelectorFragment, true, Double.valueOf(((QuantitySelectorState.isGeniusOfflne) quantitySelectorState).ColorUtils()), quantitySelectorFragment};
                FlutterError(LineItem.Builder.ColorUtils(), 471273139, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -471273139, objArr2);
            }
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        ColorUtilsCompanion().IsEnabledMessageCompanion().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitM295$r8$lambda$LsJ4Owgmuui33G3SxdjiYXPrO0 = QuantitySelectorFragment.m295$r8$lambda$LsJ4Owgmuui33G3SxdjiYXPrO0(this.FlutterError, (QuantitySelectorState) obj);
                int i5 = ColorUtilsCompanion + 47;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitM295$r8$lambda$LsJ4Owgmuui33G3SxdjiYXPrO0;
            }
        }));
        SingleLiveEvent<Double> singleLiveEventColorUtils = ColorUtilsCompanion().ColorUtils();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventColorUtils.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xp.productoperations.flow.quantitySelector.presentation.QuantitySelectorFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 31;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                QuantitySelectorFragment quantitySelectorFragment = this.ColorUtils;
                Double d = (Double) obj;
                if (i4 == 0) {
                    return QuantitySelectorFragment.m294$r8$lambda$GnsEO4WCxXuYKj2dMhRJwtWr7s(quantitySelectorFragment, d.doubleValue());
                }
                QuantitySelectorFragment.m294$r8$lambda$GnsEO4WCxXuYKj2dMhRJwtWr7s(quantitySelectorFragment, d.doubleValue());
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        }));
        int i2 = WakelockPlusApi + 63;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ColorUtils(QuantitySelectorFragment quantitySelectorFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(quantitySelectorFragment, "");
        quantitySelectorFragment.IsEnabledMessageCompanion(d);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 33;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        QuantitySelectorFragment quantitySelectorFragment = (QuantitySelectorFragment) objArr[0];
        String str = (String) objArr[1];
        ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 45;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = quantitySelectorFragment.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding2 = quantitySelectorFragment.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding2 == null) {
            int i3 = WakelockPlusApi + 111;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i4 == 0) {
                throw null;
            }
            fragmentInvestmentFlowQuantitySelectorBinding2 = null;
        }
        fragmentInvestmentFlowQuantitySelectorBinding2.ToggleMessage.setEnabled(false);
        int i5 = WakelockPlusApi + 95;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    @Override // br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 109;
        WakelockPlusApi = i3 % 128;
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding2 = this.ColorUtilsCompanion;
        if (fragmentInvestmentFlowQuantitySelectorBinding2 == null) {
            int i4 = i2 + 3;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                int i6 = 4 / 0;
            }
        } else {
            fragmentInvestmentFlowQuantitySelectorBinding = fragmentInvestmentFlowQuantitySelectorBinding2;
        }
        fragmentInvestmentFlowQuantitySelectorBinding.ToggleMessage.setEnabled(true);
    }

    private final void FlutterError() {
        SomaCardRisk somaCardRisk;
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        if (this.ColorUtils) {
            this.ColorUtils = false;
            FragmentInvestmentFlowQuantitySelectorBinding fragmentInvestmentFlowQuantitySelectorBinding = this.ColorUtilsCompanion;
            Object obj = null;
            if (fragmentInvestmentFlowQuantitySelectorBinding == null) {
                int i2 = WakelockPlusApi + 27;
                Messages_gKt = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                if (i3 == 0) {
                    obj.hashCode();
                    throw null;
                }
                fragmentInvestmentFlowQuantitySelectorBinding = null;
            }
            PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = (PortfolioRiskBottomSheetBinding) PortfolioRiskBottomSheetView.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{fragmentInvestmentFlowQuantitySelectorBinding.IsEnabledMessage}, -1590307019, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1590307021);
            if (portfolioRiskBottomSheetBinding != null) {
                int i4 = WakelockPlusApi + 7;
                Messages_gKt = i4 % 128;
                if (i4 % 2 == 0) {
                    somaCardRisk = portfolioRiskBottomSheetBinding.IsEnabledMessage;
                    int i5 = 34 / 0;
                    if (somaCardRisk == null) {
                        return;
                    }
                } else {
                    somaCardRisk = portfolioRiskBottomSheetBinding.IsEnabledMessage;
                    if (somaCardRisk == null) {
                        return;
                    }
                }
                int i6 = Messages_gKt + 111;
                WakelockPlusApi = i6 % 128;
                if (i6 % 2 != 0) {
                    somaCardRisk.getNormalBinding();
                    obj.hashCode();
                    throw null;
                }
                SomaCardRiskBinding normalBinding = somaCardRisk.getNormalBinding();
                if (normalBinding == null || (constraintLayoutFlutterError = normalBinding.FlutterError()) == null) {
                    return;
                }
                int i7 = Messages_gKt + 39;
                WakelockPlusApi = i7 % 128;
                int i8 = i7 % 2;
                AccessibilityExtensionsKt.IsEnabledMessageCompanion(constraintLayoutFlutterError);
                int i9 = Messages_gKt + 69;
                WakelockPlusApi = i9 % 128;
                int i10 = i9 % 2;
            }
        }
    }

    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) {
        int iColorUtils = LineItem.Builder.ColorUtils();
        FlutterError(LineItem.Builder.ColorUtils(), -244568335, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), iColorUtils, 244568337, new Object[]{this, p0});
    }

    @Override // br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener
    public final void FlutterError(String p0, boolean p1) {
        Object[] objArr = {this, p0, Boolean.valueOf(p1)};
        FlutterError(LineItem.Builder.ColorUtils(), -1823424329, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 1823424330, objArr);
    }

    private final void FlutterError(boolean p0, double p1, ValuePickerListener p2) {
        Object[] objArr = {this, Boolean.valueOf(p0), Double.valueOf(p1), p2};
        FlutterError(LineItem.Builder.ColorUtils(), 471273139, LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -471273139, objArr);
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(QuantitySelectorFragment quantitySelectorFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtilsCompanion(quantitySelectorFragment);
                Callback.onClick_exit();
                int i4 = 28 / 0;
            } else {
                ColorUtilsCompanion(quantitySelectorFragment);
                Callback.onClick_exit();
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$t-0I12lCO4WYOxZ7Dp8-OHQ1JgU */
    public static /* synthetic */ Unit m297$r8$lambda$t0I12lCO4WYOxZ7Dp8OHQ1JgU(QuantitySelectorFragment quantitySelectorFragment, boolean z) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError(quantitySelectorFragment, z);
        }
        FlutterError(quantitySelectorFragment, z);
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$MDP5S922FQULUUSzqchcuE-qj4w */
    public static /* synthetic */ Unit m296$r8$lambda$MDP5S922FQULUUSzqchcuEqj4w(QuantitySelectorFragment quantitySelectorFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(quantitySelectorFragment);
        }
        ColorUtils(quantitySelectorFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$LsJ4Owgmuui33G3SxdjiYXPrO-0 */
    public static /* synthetic */ Unit m295$r8$lambda$LsJ4Owgmuui33G3SxdjiYXPrO0(QuantitySelectorFragment quantitySelectorFragment, QuantitySelectorState quantitySelectorState) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(quantitySelectorFragment, quantitySelectorState);
        if (i3 != 0) {
            int i4 = 48 / 0;
        }
        int i5 = WakelockPlusApi + 45;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$GnsEO4WCxXuYKj2dMhRJwtWr7-s */
    public static /* synthetic */ Unit m294$r8$lambda$GnsEO4WCxXuYKj2dMhRJwtWr7s(QuantitySelectorFragment quantitySelectorFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 19;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(quantitySelectorFragment, d);
        }
        ColorUtils(quantitySelectorFragment, d);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$B4p2wIbUVPqOM_Ap5FQh49qvn5I(QuantitySelectorFragment quantitySelectorFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(quantitySelectorFragment, view);
        int i4 = WakelockPlusApi + 69;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }
}
