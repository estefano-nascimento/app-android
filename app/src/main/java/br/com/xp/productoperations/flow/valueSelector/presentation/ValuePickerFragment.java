package br.com.xp.productoperations.flow.valueSelector.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwner;
import br.com.xp.base.SingleLiveEvent;
import br.com.xp.components.XPValueSelectorView;
import br.com.xp.productoperations.R;
import br.com.xp.productoperations.acquisition.domain.model.OrderProductValidation;
import br.com.xp.productoperations.acquisition.domain.model.RedemptionInformative;
import br.com.xp.productoperations.databinding.FragmentInvestmentFlowValuePickerBinding;
import br.com.xp.productoperations.flow.base.AmountToSimulateRisk;
import br.com.xp.productoperations.flow.dateSelector.presentation.HasHeader;
import br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerState;
import br.com.xp.shared.extensions.AccessibilityExtensionsKt;
import br.com.xp.shared.extensions.ContextExtensionKt;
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
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.PsExtractor;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.dialog.SomaDialog;
import io.reactivex.internal.operators.flowable.FlowableSamplePublisher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001/B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0005J\u000f\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0005J'\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0013\u0010\u0016J'\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0012\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0012\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010\u0005J\u000f\u0010\u001d\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001d\u0010\u0005J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020!H\u0002¢\u0006\u0004\b\u0013\u0010\"R\u001b\u0010\u0012\u001a\u00020#8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0016\u0010&\u001a\u00020(8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b&\u0010)R\u0016\u0010 \u001a\u00020\u00148\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010*R\u0018\u0010\u0013\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b \u0010,R\u0018\u0010\u001d\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010."}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "Lbr/com/xp/productoperations/flow/dateSelector/presentation/HasHeader;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "FlutterError", "ColorUtilsCompanion", "", "", "(ZDLbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerListener;)V", "", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", "onAttach", "(Landroid/content/Context;)V", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "IsEnabledMessageCompanion", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;)V", "(Ljava/lang/String;Z)V", "ColorUtils", "Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;", "(Lbr/com/xp/productoperations/acquisition/domain/model/RedemptionInformative;)V", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerViewModel;", "Messages_gKt", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerViewModel;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowValuePickerBinding;", "Lbr/com/xp/productoperations/databinding/FragmentInvestmentFlowValuePickerBinding;", "Z", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerCallback;", "Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerCallback;", "Lbr/com/xp/productoperations/flow/base/AmountToSimulateRisk;", "Lbr/com/xp/productoperations/flow/base/AmountToSimulateRisk;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ValuePickerFragment extends BaseMvvmFragment implements HasHeader, ValuePickerListener {
    static final /* synthetic */ KProperty<Object>[] ColorUtilsCompanion = {Reflection.property1(new PropertyReference1Impl(ValuePickerFragment.class, "viewModel", "getViewModel()Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerViewModel;", 0))};

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private ValuePickerCallback ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private boolean ColorUtils = true;
    private FragmentInvestmentFlowValuePickerBinding IsEnabledMessage;
    private AmountToSimulateRisk IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final FragmentViewModelDelegate FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = i4 | i;
        int i8 = ~i;
        int i9 = ~i5;
        int i10 = ~(i8 | i9);
        int i11 = ~i4;
        int i12 = i10 | (~(i11 | i5));
        int i13 = ~(i9 | i4);
        int i14 = i12 | i13;
        int i15 = (~(i5 | i11 | i)) | i13;
        int i16 = i4 + i + i2 + (1881146393 * i6) + ((-1035018111) * i3);
        int i17 = i16 * i16;
        int i18 = ((i4 * (-1924067824)) - 304087040) + ((-1924067824) * i) + (i7 * (-674303503)) + ((-674303503) * i14) + (674303503 * i15) + (1696595968 * i2) + (1612709888 * i6) + ((-182452224) * i3) + ((-1611137024) * i17);
        int i19 = (i4 * (-928100048)) + 945860906 + (i * (-928100048)) + (i7 * (-189)) + (i14 * (-189)) + (i15 * PsExtractor.PRIVATE_STREAM_1) + (i2 * (-928100237)) + (i6 * (-1331189957)) + (i3 * 1329932787) + (i17 * 1550319616);
        int i20 = i18 + (i19 * i19 * 1690828800);
        return i20 != 1 ? i20 != 2 ? ColorUtilsCompanion(objArr) : IsEnabledMessageCompanion(objArr) : IsEnabledMessage(objArr);
    }

    public ValuePickerFragment() {
        final ValuePickerFragment valuePickerFragment = this;
        this.FlutterError = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(ValuePickerViewModel.class), valuePickerFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = FlutterError + 13;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = valuePickerFragment.getFactory();
                int i4 = FlutterError + 103;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return factory;
                }
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 123;
                FlutterError = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = FlutterError + 47;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryIsEnabledMessageCompanion;
            }
        });
    }

    public static final /* synthetic */ FragmentInvestmentFlowValuePickerBinding access$getBinding$p(ValuePickerFragment valuePickerFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = valuePickerFragment.IsEnabledMessage;
        if (i4 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 63;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return fragmentInvestmentFlowValuePickerBinding;
    }

    public static final /* synthetic */ ValuePickerViewModel access$getViewModel(ValuePickerFragment valuePickerFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 37;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ValuePickerViewModel valuePickerViewModelIsEnabledMessage = valuePickerFragment.IsEnabledMessage();
        int i4 = WakelockPlusApiCompanion + 93;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 10 / 0;
        }
        return valuePickerViewModelIsEnabledMessage;
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0014\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0016\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0016j\b\u0012\u0004\u0012\u00020\u0005`\u00152\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001c¢\u0006\u0002\u0010 R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lbr/com/xp/productoperations/flow/valueSelector/presentation/ValuePickerFragment$Companion;", "", "<init>", "()V", "TAG", "", "BUNDLE_ORDER_VALIDATIONS", "BUNDLE_HEADER_VALUE", "BUNDLE_FOOTER_VALUE", "BUNDLE_SHOW_ERROR", "BUNDLE_SELECTOR_TITLE", "BUNDLE_SELECTOR_TOTAL_VALUE", "BUNDLE_MULTIPLIER_ARRAY_VALUE", "BUNDLE_PREVIOUS_SELECTED_AMOUNT", "DELAY", "", "newInstance", "Landroidx/fragment/app/Fragment;", "orderProductValidation", "Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;", "headerValue", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "showError", "", "footerValue", "selectorTitle", "totalValue", "", "multiplierArrayList", "", "previousSelectedAmount", "(Lbr/com/xp/productoperations/acquisition/domain/model/OrderProductValidation;Ljava/util/ArrayList;ZLjava/lang/String;Ljava/lang/String;D[FD)Landroidx/fragment/app/Fragment;", "productoperations_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        public static /* synthetic */ Fragment newInstance$default(Companion companion, OrderProductValidation orderProductValidation, ArrayList arrayList, boolean z, String str, String str2, double d, float[] fArr, double d2, int i, Object obj) {
            double d3;
            double d4;
            int i2 = 2 % 2;
            if ((i & 32) != 0) {
                int i3 = FlutterError + 115;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                d3 = 0.0d;
            } else {
                d3 = d;
            }
            if ((i & 128) != 0) {
                int i5 = ColorUtils + 87;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                d4 = 0.0d;
            } else {
                d4 = d2;
            }
            return IsEnabledMessage(orderProductValidation, arrayList, z, str, str2, d3, fArr, d4);
        }

        public static Fragment IsEnabledMessage(OrderProductValidation orderProductValidation, ArrayList<String> arrayList, boolean z, String str, String str2, double d, float[] fArr, double d2) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(orderProductValidation, "");
            Intrinsics.checkNotNullParameter(arrayList, "");
            ValuePickerFragment valuePickerFragment = new ValuePickerFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("ValuePickerFragment", orderProductValidation);
            bundle.putStringArrayList("header_value", arrayList);
            bundle.putBoolean("show_error", z);
            bundle.putString("footer_value", str);
            bundle.putString("selectorTitle", str2);
            bundle.putDouble("selectorTotalValue", d);
            bundle.putFloatArray("multiplierArrayValue", fArr);
            bundle.putDouble("previous_selected_amount", d2);
            valuePickerFragment.setArguments(bundle);
            ValuePickerFragment valuePickerFragment2 = valuePickerFragment;
            int i2 = ColorUtils + 109;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                return valuePickerFragment2;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 105;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final ValuePickerViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ValuePickerViewModel valuePickerViewModel = (ValuePickerViewModel) this.FlutterError.FlutterError(this, ColorUtilsCompanion[0]);
        int i4 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return valuePickerViewModel;
    }

    private static final void ColorUtils(ValuePickerFragment valuePickerFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 7;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerFragment, "");
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = valuePickerFragment.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowValuePickerBinding = null;
        }
        double dIsEnabledMessage = fragmentInvestmentFlowValuePickerBinding.IsEnabledMessageCompanion.IsEnabledMessage();
        ValuePickerCallback valuePickerCallback = valuePickerFragment.ColorUtilsCompanion;
        if (valuePickerCallback != null) {
            int i4 = ToggleMessageCompanion + 5;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            valuePickerCallback.IsEnabledMessageCompanion(dIsEnabledMessage, valuePickerFragment);
            if (i5 == 0) {
                int i6 = 52 / 0;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        String string;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = (FragmentInvestmentFlowValuePickerBinding) DataBindingUtil.inflate(getLayoutInflater(), R.layout.ICustomTabsCallbackStubProxy, p1, false);
        this.IsEnabledMessage = fragmentInvestmentFlowValuePickerBinding;
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding2 = null;
        if (fragmentInvestmentFlowValuePickerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowValuePickerBinding = null;
        }
        fragmentInvestmentFlowValuePickerBinding.setLifecycleOwner(this);
        fragmentInvestmentFlowValuePickerBinding.IsEnabledMessage(IsEnabledMessage());
        Bundle arguments = getArguments();
        String string2 = arguments != null ? arguments.getString("footer_value") : null;
        ArrayList<String> stringArrayList = arguments != null ? arguments.getStringArrayList("header_value") : null;
        if (arguments != null) {
            int i2 = ToggleMessageCompanion + 57;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            string = arguments.getString("selectorTitle");
        } else {
            string = null;
        }
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding3 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowValuePickerBinding3 = null;
        }
        fragmentInvestmentFlowValuePickerBinding3.IsEnabledMessageCompanion.IsEnabledMessageCompanion().setImeOptions(6);
        if (stringArrayList != null) {
            int i4 = ToggleMessageCompanion + 93;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding4 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowValuePickerBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowValuePickerBinding4 = null;
            }
            View root = fragmentInvestmentFlowValuePickerBinding4.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "");
            String str = stringArrayList.get(0);
            Intrinsics.checkNotNullExpressionValue(str, "");
            String str2 = stringArrayList.get(1);
            Intrinsics.checkNotNullExpressionValue(str2, "");
            FlutterError(root, str, str2);
        }
        if (string2 != null) {
            int i6 = ToggleMessageCompanion + 117;
            int i7 = i6 % 128;
            WakelockPlusApiCompanion = i7;
            int i8 = i6 % 2;
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding5 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowValuePickerBinding5 == null) {
                int i9 = i7 + 99;
                ToggleMessageCompanion = i9 % 128;
                int i10 = i9 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowValuePickerBinding5 = null;
            }
            fragmentInvestmentFlowValuePickerBinding5.ColorUtilsCompanion.setVisibility(0);
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding6 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowValuePickerBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowValuePickerBinding6 = null;
            }
            fragmentInvestmentFlowValuePickerBinding6.WakelockPlusApiCompanion.setText(string2);
        }
        if (string != null) {
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding7 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowValuePickerBinding7 == null) {
                int i11 = ToggleMessageCompanion + 103;
                WakelockPlusApiCompanion = i11 % 128;
                if (i11 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentInvestmentFlowValuePickerBinding2.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                fragmentInvestmentFlowValuePickerBinding7 = null;
            }
            fragmentInvestmentFlowValuePickerBinding7.IsEnabledMessageCompanion.setTitleText(string);
        }
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding8 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowValuePickerBinding8 = null;
        }
        fragmentInvestmentFlowValuePickerBinding8.ArtificialStackFrames.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment$$ExternalSyntheticLambda4
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i12 = 2 % 2;
                int i13 = ColorUtils + 115;
                FlutterError = i13 % 128;
                int i14 = i13 % 2;
                ValuePickerFragment.$r8$lambda$OOUY8vWBy1XbJyszxO6sMGc5fPo(this.ColorUtilsCompanion, view);
                if (i14 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding9 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowValuePickerBinding2 = fragmentInvestmentFlowValuePickerBinding9;
        }
        View root2 = fragmentInvestmentFlowValuePickerBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "");
        return root2;
    }

    private static final Unit IsEnabledMessageCompanion(ValuePickerFragment valuePickerFragment, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i2 % 128;
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(valuePickerFragment, "");
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding2 = valuePickerFragment.IsEnabledMessage;
            throw null;
        }
        Intrinsics.checkNotNullParameter(valuePickerFragment, "");
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding3 = valuePickerFragment.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding3 == null) {
            int i3 = ToggleMessageCompanion + 103;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i5 = ToggleMessageCompanion + 125;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        } else {
            fragmentInvestmentFlowValuePickerBinding = fragmentInvestmentFlowValuePickerBinding3;
        }
        valuePickerFragment.ColorUtilsCompanion(z, fragmentInvestmentFlowValuePickerBinding.IsEnabledMessageCompanion.IsEnabledMessage(), valuePickerFragment);
        return Unit.INSTANCE;
    }

    private static final Unit ColorUtilsCompanion(ValuePickerFragment valuePickerFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerFragment, "");
        valuePickerFragment.FlutterError();
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 21;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0071 A[PHI: r9
      0x0071: PHI (r9v7 br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable) = 
      (r9v6 br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable)
      (r9v21 br.com.xp.productoperations.acquisition.domain.model.MaxRedemptionAmountAvailable)
     binds: [B:20:0x006f, B:17:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0134  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onViewCreated(android.view.View r19, android.os.Bundle r20) {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    private final void FlutterError() {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 103;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (this.ColorUtils) {
            this.ColorUtils = false;
            Context context = getContext();
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = null;
            if (context != null) {
                int i4 = ToggleMessageCompanion + 71;
                WakelockPlusApiCompanion = i4 % 128;
                int i5 = i4 % 2;
                FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding2 = this.IsEnabledMessage;
                if (fragmentInvestmentFlowValuePickerBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    fragmentInvestmentFlowValuePickerBinding2 = null;
                }
                XPValueSelectorView xPValueSelectorView = fragmentInvestmentFlowValuePickerBinding2.IsEnabledMessageCompanion;
                Intrinsics.checkNotNullExpressionValue(xPValueSelectorView, "");
                ContextExtensionKt.ColorUtils(context, xPValueSelectorView);
            }
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding3 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowValuePickerBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentInvestmentFlowValuePickerBinding = fragmentInvestmentFlowValuePickerBinding3;
            }
            PortfolioRiskBottomSheetBinding portfolioRiskBottomSheetBinding = (PortfolioRiskBottomSheetBinding) PortfolioRiskBottomSheetView.IsEnabledMessageCompanion(SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), new Object[]{fragmentInvestmentFlowValuePickerBinding.ToggleMessageCompanion}, -1590307019, SomaXpMyGoalProjectionChartView$$ExternalSyntheticLambda4.IsEnabledMessageCompanion(), 1590307021);
            if (portfolioRiskBottomSheetBinding != null) {
                int i6 = ToggleMessageCompanion + 31;
                WakelockPlusApiCompanion = i6 % 128;
                int i7 = i6 % 2;
                SomaCardRisk somaCardRisk = portfolioRiskBottomSheetBinding.IsEnabledMessage;
                if (somaCardRisk != null) {
                    int i8 = ToggleMessageCompanion + 33;
                    WakelockPlusApiCompanion = i8 % 128;
                    int i9 = i8 % 2;
                    SomaCardRiskBinding normalBinding = somaCardRisk.getNormalBinding();
                    if (normalBinding == null || (constraintLayoutFlutterError = normalBinding.FlutterError()) == null) {
                        return;
                    }
                    AccessibilityExtensionsKt.IsEnabledMessageCompanion(constraintLayoutFlutterError);
                }
            }
        }
    }

    private final void ColorUtilsCompanion() {
        int i = 2 % 2;
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = this.IsEnabledMessage;
        Object obj = null;
        if (fragmentInvestmentFlowValuePickerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = ToggleMessageCompanion + 71;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            fragmentInvestmentFlowValuePickerBinding = null;
        }
        fragmentInvestmentFlowValuePickerBinding.getRoot().setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment$dismissKeyboardOnAccessibilityNavigation$1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.view.View.AccessibilityDelegate
            public final boolean onRequestSendAccessibilityEvent(ViewGroup p0, View p1, AccessibilityEvent p2) {
                Context context;
                int i4 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                Intrinsics.checkNotNullParameter(p2, "");
                if (p2.getEventType() == 32768 && (context = this.IsEnabledMessageCompanion.getContext()) != null) {
                    int i5 = FlutterError + 65;
                    IsEnabledMessage = i5 % 128;
                    int i6 = i5 % 2;
                    FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBindingAccess$getBinding$p = ValuePickerFragment.access$getBinding$p(this.IsEnabledMessageCompanion);
                    if (fragmentInvestmentFlowValuePickerBindingAccess$getBinding$p == null) {
                        int i7 = FlutterError + 69;
                        IsEnabledMessage = i7 % 128;
                        if (i7 % 2 == 0) {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                            int i8 = 14 / 0;
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("");
                        }
                        fragmentInvestmentFlowValuePickerBindingAccess$getBinding$p = null;
                    }
                    XPValueSelectorView xPValueSelectorView = fragmentInvestmentFlowValuePickerBindingAccess$getBinding$p.IsEnabledMessageCompanion;
                    Intrinsics.checkNotNullExpressionValue(xPValueSelectorView, "");
                    ContextExtensionKt.ColorUtils(context, xPValueSelectorView);
                    int i9 = IsEnabledMessage + 81;
                    FlutterError = i9 % 128;
                    int i10 = i9 % 2;
                }
                return super.onRequestSendAccessibilityEvent(p0, p1, p2);
            }
        });
        int i4 = WakelockPlusApiCompanion + 107;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(boolean p0, double p1, ValuePickerListener p2) {
        int i = 2 % 2;
        ValuePickerCallback valuePickerCallback = this.ColorUtilsCompanion;
        if (valuePickerCallback != null) {
            int i2 = ToggleMessageCompanion + 71;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            valuePickerCallback.ColorUtilsCompanion(p0, p1, p2);
            int i4 = ToggleMessageCompanion + 13;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    private void FlutterError(View p0, String p1, String p2) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = this.IsEnabledMessage;
        Object obj = null;
        if (fragmentInvestmentFlowValuePickerBinding == null) {
            int i2 = ToggleMessageCompanion + 81;
            WakelockPlusApiCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowValuePickerBinding = null;
        }
        fragmentInvestmentFlowValuePickerBinding.WakelockPlusApi.setLabelText(p1);
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding2 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i3 = WakelockPlusApiCompanion + 47;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            fragmentInvestmentFlowValuePickerBinding2 = null;
        }
        fragmentInvestmentFlowValuePickerBinding2.WakelockPlusApi.setValueText(p2);
        int i5 = WakelockPlusApiCompanion + 81;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dagger.android.support.DaggerFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context p0) throws Exception {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 95;
        WakelockPlusApiCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                super.onAttach(p0);
                try {
                    this.ColorUtilsCompanion = (ValuePickerCallback) p0;
                    this.IsEnabledMessageCompanion = (AmountToSimulateRisk) p0;
                    return;
                } catch (Exception e) {
                    throw e;
                }
            }
            Intrinsics.checkNotNullParameter(p0, "");
            super.onAttach(p0);
            this.ColorUtilsCompanion = (ValuePickerCallback) p0;
            this.IsEnabledMessageCompanion = (AmountToSimulateRisk) p0;
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (ClassCastException unused) {
            StringBuilder sb = new StringBuilder();
            sb.append(p0);
            sb.append(" must implement ValuePickerCallback and AmountToSimulateRisk");
            throw new ClassCastException(sb.toString());
        }
    }

    private final void IsEnabledMessageCompanion(OrderProductValidation p0) {
        Iterator it;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 45;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            it = p0.getAdditionalData().iterator();
            int i3 = 67 / 0;
        } else {
            it = p0.getAdditionalData().iterator();
        }
        while (!(!it.hasNext())) {
            List list = (List) it.next();
            FragmentActivity activity = getActivity();
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = null;
            Object systemService = activity != null ? activity.getSystemService("layout_inflater") : null;
            Intrinsics.checkNotNull(systemService, "");
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.ICustomTabsService, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase2);
            if (textView != null) {
                int i4 = WakelockPlusApiCompanion + 107;
                ToggleMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                textView.setText((CharSequence) list.get(0));
            }
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.MediaBrowserCompatMediaBrowserImplBase3);
            if (textView2 != null) {
                textView2.setText((CharSequence) list.get(1));
            }
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding2 = this.IsEnabledMessage;
            if (fragmentInvestmentFlowValuePickerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentInvestmentFlowValuePickerBinding = fragmentInvestmentFlowValuePickerBinding2;
            }
            fragmentInvestmentFlowValuePickerBinding.FlutterError.addView(viewInflate);
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        ValuePickerFragment valuePickerFragment = (ValuePickerFragment) objArr[0];
        String str = (String) objArr[1];
        boolean zBooleanValue = ((Boolean) objArr[2]).booleanValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = valuePickerFragment.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding == null) {
            int i2 = WakelockPlusApiCompanion + 49;
            ToggleMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i3 = 89 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            int i4 = WakelockPlusApiCompanion + 29;
            ToggleMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            fragmentInvestmentFlowValuePickerBinding = null;
        }
        fragmentInvestmentFlowValuePickerBinding.ArtificialStackFrames.setEnabled(!zBooleanValue);
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding2 = valuePickerFragment.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding2 == null) {
            int i6 = WakelockPlusApiCompanion + 95;
            ToggleMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentInvestmentFlowValuePickerBinding2 = null;
        }
        fragmentInvestmentFlowValuePickerBinding2.IsEnabledMessageCompanion.setError(str, zBooleanValue);
        return null;
    }

    @Override // br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener
    public final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = this.IsEnabledMessage;
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding2 = null;
        if (fragmentInvestmentFlowValuePickerBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessageCompanion + 115;
            WakelockPlusApiCompanion = i4 % 128;
            int i5 = i4 % 2;
            fragmentInvestmentFlowValuePickerBinding = null;
        }
        fragmentInvestmentFlowValuePickerBinding.ArtificialStackFrames.setEnabled(true);
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding3 = this.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentInvestmentFlowValuePickerBinding2 = fragmentInvestmentFlowValuePickerBinding3;
        }
        fragmentInvestmentFlowValuePickerBinding2.IsEnabledMessageCompanion.setError();
        int i6 = WakelockPlusApiCompanion + 3;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final Unit ColorUtils(ValuePickerFragment valuePickerFragment, ValuePickerState valuePickerState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerFragment, "");
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = null;
        if (valuePickerState instanceof ValuePickerState.RemoveRiskGeniusListener) {
            int i4 = ToggleMessageCompanion + 27;
            int i5 = i4 % 128;
            WakelockPlusApiCompanion = i5;
            int i6 = i4 % 2;
            valuePickerFragment.IsEnabledMessageCompanion = null;
            int i7 = i5 + 117;
            ToggleMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
        } else if (valuePickerState instanceof ValuePickerState.DisableButtonNext) {
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding2 = valuePickerFragment.IsEnabledMessage;
            if (fragmentInvestmentFlowValuePickerBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentInvestmentFlowValuePickerBinding = fragmentInvestmentFlowValuePickerBinding2;
            }
            fragmentInvestmentFlowValuePickerBinding.ArtificialStackFrames.setEnabled(false);
        } else if (valuePickerState instanceof ValuePickerState.LoadingBottomSheet) {
            FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding3 = valuePickerFragment.IsEnabledMessage;
            if (fragmentInvestmentFlowValuePickerBinding3 == null) {
                int i9 = ToggleMessageCompanion + 105;
                WakelockPlusApiCompanion = i9 % 128;
                if (i9 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                fragmentInvestmentFlowValuePickerBinding = fragmentInvestmentFlowValuePickerBinding3;
            }
            fragmentInvestmentFlowValuePickerBinding.ToggleMessageCompanion.ColorUtilsCompanion();
        } else {
            if (!(valuePickerState instanceof ValuePickerState.isGeniusOfflne)) {
                throw new NoWhenBranchMatchedException();
            }
            int i10 = ToggleMessageCompanion + 59;
            WakelockPlusApiCompanion = i10 % 128;
            if (i10 % 2 == 0) {
                valuePickerFragment.ColorUtilsCompanion(false, ((ValuePickerState.isGeniusOfflne) valuePickerState).FlutterError(), valuePickerFragment);
            } else {
                valuePickerFragment.ColorUtilsCompanion(true, ((ValuePickerState.isGeniusOfflne) valuePickerState).FlutterError(), valuePickerFragment);
            }
        }
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        IsEnabledMessage().ColorUtils().observe(getViewLifecycleOwner(), new SafeObserver(new Function1() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    ValuePickerFragment.m303$r8$lambda$xzgSIha3z1OgQ2UW35ur18h7Qs(this.ColorUtilsCompanion, (ValuePickerState) obj);
                    throw null;
                }
                Unit unitM303$r8$lambda$xzgSIha3z1OgQ2UW35ur18h7Qs = ValuePickerFragment.m303$r8$lambda$xzgSIha3z1OgQ2UW35ur18h7Qs(this.ColorUtilsCompanion, (ValuePickerState) obj);
                int i4 = FlutterError + 59;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    int i5 = 68 / 0;
                }
                return unitM303$r8$lambda$xzgSIha3z1OgQ2UW35ur18h7Qs;
            }
        }));
        SingleLiveEvent<Double> singleLiveEventIsEnabledMessageCompanion = IsEnabledMessage().IsEnabledMessageCompanion();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventIsEnabledMessageCompanion.observe(viewLifecycleOwner, new SafeObserver(new Function1() { // from class: br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 119;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                ValuePickerFragment valuePickerFragment = this.IsEnabledMessageCompanion;
                Double d = (Double) obj;
                if (i4 == 0) {
                    return ValuePickerFragment.$r8$lambda$UkHsXxsmGWhjR1cFnKUiSfyrJHA(valuePickerFragment, d.doubleValue());
                }
                ValuePickerFragment.$r8$lambda$UkHsXxsmGWhjR1cFnKUiSfyrJHA(valuePickerFragment, d.doubleValue());
                throw null;
            }
        }));
        int i2 = ToggleMessageCompanion + 49;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtilsCompanion(ValuePickerFragment valuePickerFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(valuePickerFragment, "");
        AmountToSimulateRisk amountToSimulateRisk = valuePickerFragment.IsEnabledMessageCompanion;
        if (amountToSimulateRisk != null) {
            int i4 = WakelockPlusApiCompanion + 49;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                amountToSimulateRisk.ColorUtils(d);
                int i5 = 12 / 0;
            } else {
                amountToSimulateRisk.ColorUtils(d);
            }
        }
        Unit unit = Unit.INSTANCE;
        int i6 = WakelockPlusApiCompanion + 85;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        ValuePickerFragment valuePickerFragment = (ValuePickerFragment) objArr[0];
        RedemptionInformative redemptionInformative = (RedemptionInformative) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 89;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        FragmentInvestmentFlowValuePickerBinding fragmentInvestmentFlowValuePickerBinding = valuePickerFragment.IsEnabledMessage;
        if (fragmentInvestmentFlowValuePickerBinding == null) {
            int i5 = i2 + 117;
            ToggleMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i6 = 6 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            fragmentInvestmentFlowValuePickerBinding = null;
        }
        SomaDialog somaDialog = fragmentInvestmentFlowValuePickerBinding.ColorUtils;
        somaDialog.setTitle(redemptionInformative.getTitle());
        somaDialog.setMessage(redemptionInformative.getDescription());
        Intrinsics.checkNotNull(somaDialog);
        KotlinExtensionsKt.ToggleMessageCompanion(somaDialog);
        return null;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        ValuePickerFragment valuePickerFragment = (ValuePickerFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(valuePickerFragment);
                Callback.onClick_exit();
                int i4 = 46 / 0;
            } else {
                ColorUtils(valuePickerFragment);
                Callback.onClick_exit();
            }
            int i5 = ToggleMessageCompanion + 75;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // br.com.xp.productoperations.flow.valueSelector.presentation.ValuePickerListener
    public final void FlutterError(String p0, boolean p1) {
        IsEnabledMessage(-715036257, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 715036259, new Object[]{this, p0, Boolean.valueOf(p1)}, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private final void ColorUtilsCompanion(RedemptionInformative p0) {
        int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
        IsEnabledMessage(-642169412, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), 642169412, new Object[]{this, p0}, iColorUtilsCompanion, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    private static /* synthetic */ void ColorUtils(ValuePickerFragment valuePickerFragment, View view) {
        int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
        IsEnabledMessage(421810421, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -421810420, new Object[]{valuePickerFragment, view}, iColorUtilsCompanion, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
    }

    /* JADX INFO: renamed from: $r8$lambda$xzgSIha3z1O-gQ2UW35ur18h7Qs, reason: not valid java name */
    public static /* synthetic */ Unit m303$r8$lambda$xzgSIha3z1OgQ2UW35ur18h7Qs(ValuePickerFragment valuePickerFragment, ValuePickerState valuePickerState) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(valuePickerFragment, valuePickerState);
        int i4 = ToggleMessageCompanion + 103;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtils;
    }

    public static /* synthetic */ Unit $r8$lambda$m_6K8H6QGHb0_jCeGq1ojtAwkrk(ValuePickerFragment valuePickerFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 39;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(valuePickerFragment);
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(valuePickerFragment);
        int i3 = WakelockPlusApiCompanion + 97;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$UkHsXxsmGWhjR1cFnKUiSfyrJHA(ValuePickerFragment valuePickerFragment, double d) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(valuePickerFragment, d);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(valuePickerFragment, d);
        int i3 = WakelockPlusApiCompanion + 83;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitColorUtilsCompanion;
    }

    public static /* synthetic */ void $r8$lambda$OOUY8vWBy1XbJyszxO6sMGc5fPo(ValuePickerFragment valuePickerFragment, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[2];
        if (i2 % 2 == 0) {
            objArr[0] = valuePickerFragment;
            objArr[1] = view;
            int iColorUtilsCompanion = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
            IsEnabledMessage(421810421, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -421810420, objArr, iColorUtilsCompanion, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
            obj.hashCode();
            throw null;
        }
        objArr[0] = valuePickerFragment;
        objArr[1] = view;
        int iColorUtilsCompanion2 = FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion();
        IsEnabledMessage(421810421, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion(), -421810420, objArr, iColorUtilsCompanion2, FlowableSamplePublisher.SampleMainEmitLast.ColorUtilsCompanion());
        int i3 = ToggleMessageCompanion + 35;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ Unit $r8$lambda$KHDyB7C0HLs_V34Jsou4VOo5s6Y(ValuePickerFragment valuePickerFragment, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(valuePickerFragment, z);
        if (i3 != 0) {
            int i4 = 46 / 0;
        }
        int i5 = ToggleMessageCompanion + 7;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
