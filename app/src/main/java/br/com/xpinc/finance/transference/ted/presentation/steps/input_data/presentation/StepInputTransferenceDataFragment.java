package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.CompoundButton;
import androidx.databinding.DataBindingUtil;
import androidx.view.LifecycleOwner;
import androidx.view.fragment.FragmentKt;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceDataBinding;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputTransferenceDataFieldType;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataIntent;
import br.com.xpinc.finance.transference.ui.components.text_watcher.DocumentTextWatcher;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.dynatrace.android.callback.Callback;
import com.qualtrics.digital.u;
import com.xpinc.soma.textfield.SomaEditText;
import com.xpinc.soma.textfield.SomaInputLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u000f\u0010\u0018\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0018\u0010\u0003R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001e\u001a\u00020\u00198CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u0018\u001a\u00020\u001f8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001e\u0010!R\u001b\u0010\u001a\u001a\u00020\"8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u0013\u0010$R\u001b\u0010\u001c\u001a\u00020%8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010#\u001a\u0004\b\u001a\u0010&"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onDestroyView", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "WakelockPlusApiCompanion", "", "FlutterError", "(Z)V", "WakelockPlusApi", "ToggleMessage", "Messages_gKt", "ColorUtils", "Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepInputTransferenceDataBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepInputTransferenceDataBinding;", "IsEnabledMessageCompanion", "()Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepInputTransferenceDataBinding;", "IsEnabledMessage", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataStepViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataStepViewModel;", "Lbr/com/xpinc/finance/transference/ui/components/text_watcher/DocumentTextWatcher;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/ui/components/text_watcher/DocumentTextWatcher;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataFragment$retryClickListener$2$1;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataFragment$retryClickListener$2$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputTransferenceDataFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(StepInputTransferenceDataFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/presentation/StepInputTransferenceDataStepViewModel;", 0))};
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private FragmentStepInputTransferenceDataBinding FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtilsCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$$ExternalSyntheticLambda0
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 111;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            DocumentTextWatcher documentTextWatcherColorUtilsCompanion = StepInputTransferenceDataFragment.ColorUtilsCompanion(this.ColorUtils);
            int i4 = IsEnabledMessage + 111;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 42 / 0;
            }
            return documentTextWatcherColorUtilsCompanion;
        }
    });

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$$ExternalSyntheticLambda1
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 53;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StepInputTransferenceDataFragment$retryClickListener$2$1 stepInputTransferenceDataFragment$retryClickListener$2$1 = (StepInputTransferenceDataFragment$retryClickListener$2$1) StepInputTransferenceDataFragment.ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this.FlutterError}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1625070488, 1625070492);
            int i4 = ColorUtils + 109;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return stepInputTransferenceDataFragment$retryClickListener$2$1;
        }
    });

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i5;
        int i8 = ~i6;
        int i9 = (~(i7 | i8)) | (~(i8 | i3));
        int i10 = ~i3;
        int i11 = i9 | (~(i10 | i5 | i6));
        int i12 = i5 | i6;
        int i13 = i10 | i12;
        int i14 = (~(i3 | i5)) | (~i12);
        int i15 = i5 + i6 + i4 + (1068639271 * i) + ((-1919980423) * i2);
        int i16 = i15 * i15;
        int i17 = ((i5 * 1648758371) - 594280448) + (1648758371 * i6) + (i11 * (-226102882)) + ((-226102882) * i13) + (226102882 * i14) + (1422655488 * i4) + ((-1693188096) * i) + (611057664 * i2) + ((-810221568) * i16);
        int i18 = (i5 * 982247175) + 1844138806 + (i6 * 982247175) + (i11 * (-762)) + (i13 * (-762)) + (i14 * 762) + (i4 * 982246413) + (i * 1533776379) + (i2 * 1016546853) + (i16 * (-1070530560));
        int i19 = i17 + (i18 * i18 * 1708326912);
        return i19 != 1 ? i19 != 2 ? i19 != 3 ? i19 != 4 ? i19 != 5 ? FlutterError(objArr) : WakelockPlusApiCompanion(objArr) : ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr) : IsEnabledMessageCompanion(objArr) : ColorUtils(objArr);
    }

    public StepInputTransferenceDataFragment() {
        final StepInputTransferenceDataFragment stepInputTransferenceDataFragment = this;
        this.ColorUtils = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StepInputTransferenceDataStepViewModel.class), stepInputTransferenceDataFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$special$$inlined$appViewModel$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory IsEnabledMessageCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtils + 37;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stepInputTransferenceDataFragment.getFactory();
                int i4 = IsEnabledMessageCompanion + 55;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return factory;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtils + 21;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryIsEnabledMessageCompanion = IsEnabledMessageCompanion();
                int i4 = ColorUtils + 69;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return daggerViewModelFactoryIsEnabledMessageCompanion;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ StepInputTransferenceDataStepViewModel ColorUtils(StepInputTransferenceDataFragment stepInputTransferenceDataFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 95;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModelIsEnabledMessage = stepInputTransferenceDataFragment.IsEnabledMessage();
        int i4 = WakelockPlusApi + 21;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceDataStepViewModelIsEnabledMessage;
    }

    public static final /* synthetic */ void FlutterError(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceDataFragment.FlutterError(z);
        int i4 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepInputTransferenceDataFragment stepInputTransferenceDataFragment = (StepInputTransferenceDataFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNull(stepInputTransferenceDataFragment.FlutterError);
            throw null;
        }
        FragmentStepInputTransferenceDataBinding fragmentStepInputTransferenceDataBinding = stepInputTransferenceDataFragment.FlutterError;
        Intrinsics.checkNotNull(fragmentStepInputTransferenceDataBinding);
        return fragmentStepInputTransferenceDataBinding;
    }

    static {
        int i = Messages_gKt + 43;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    private final StepInputTransferenceDataStepViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModel = (StepInputTransferenceDataStepViewModel) this.ColorUtils.FlutterError(this, ColorUtils[0]);
        int i4 = WakelockPlusApi + 25;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 96 / 0;
        }
        return stepInputTransferenceDataStepViewModel;
    }

    private final DocumentTextWatcher FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            return (DocumentTextWatcher) this.ColorUtilsCompanion.getValue();
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final DocumentTextWatcher IsEnabledMessage(final StepInputTransferenceDataFragment stepInputTransferenceDataFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataFragment, "");
        DocumentTextWatcher documentTextWatcher = new DocumentTextWatcher(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$$ExternalSyntheticLambda5
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 55;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    StepInputTransferenceDataFragment.IsEnabledMessage(this.ColorUtilsCompanion, (String) obj);
                    throw null;
                }
                Unit unitIsEnabledMessage = StepInputTransferenceDataFragment.IsEnabledMessage(this.ColorUtilsCompanion, (String) obj);
                int i4 = IsEnabledMessage + 13;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitIsEnabledMessage;
            }
        });
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return documentTextWatcher;
    }

    private static final Unit IsEnabledMessageCompanion(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, String str) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataFragment, "");
        Intrinsics.checkNotNullParameter(str, "");
        stepInputTransferenceDataFragment.IsEnabledMessage().ColorUtilsCompanion(new StepInputTransferenceDataIntent.QueryChanged(str, InputTransferenceDataFieldType.DOCUMENT));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private final StepInputTransferenceDataFragment$retryClickListener$2$1 ColorUtilsCompanion() {
        StepInputTransferenceDataFragment$retryClickListener$2$1 stepInputTransferenceDataFragment$retryClickListener$2$1;
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            stepInputTransferenceDataFragment$retryClickListener$2$1 = (StepInputTransferenceDataFragment$retryClickListener$2$1) this.IsEnabledMessageCompanion.getValue();
            int i3 = 43 / 0;
        } else {
            stepInputTransferenceDataFragment$retryClickListener$2$1 = (StepInputTransferenceDataFragment$retryClickListener$2$1) this.IsEnabledMessageCompanion.getValue();
        }
        int i4 = WakelockPlusApi + 29;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceDataFragment$retryClickListener$2$1;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$retryClickListener$2$1] */
    private static final StepInputTransferenceDataFragment$retryClickListener$2$1 IsEnabledMessageCompanion(final StepInputTransferenceDataFragment stepInputTransferenceDataFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataFragment, "");
        ?? r1 = new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$retryClickListener$2$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 65;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceDataFragment.ColorUtils(this.FlutterError).ColorUtilsCompanion(StepInputTransferenceDataIntent.RetryClicked.INSTANCE);
                int i5 = ColorUtils + 81;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 86 / 0;
                }
            }
        };
        int i2 = WakelockPlusApiCompanion + 67;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentStepInputTransferenceDataBinding fragmentStepInputTransferenceDataBinding = (FragmentStepInputTransferenceDataBinding) DataBindingUtil.inflate(p0, R.layout.IsEnabledMessageCompanion, p1, false);
        fragmentStepInputTransferenceDataBinding.IsEnabledMessageCompanion(IsEnabledMessage());
        fragmentStepInputTransferenceDataBinding.setLifecycleOwner(getViewLifecycleOwner());
        this.FlutterError = fragmentStepInputTransferenceDataBinding;
        ToggleMessage();
        Messages_gKt();
        View root = ((FragmentStepInputTransferenceDataBinding) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -393180384, 393180384)).getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = WakelockPlusApiCompanion + 95;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 77;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            this.FlutterError = null;
            super.onDestroyView();
            obj.hashCode();
            throw null;
        }
        this.FlutterError = null;
        super.onDestroyView();
        int i3 = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StepInputTransferenceDataFragment stepInputTransferenceDataFragment = (StepInputTransferenceDataFragment) objArr[0];
        View view = (View) objArr[1];
        Bundle bundle = (Bundle) objArr[2];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(view, "");
            super.onViewCreated(view, bundle);
            stepInputTransferenceDataFragment.WakelockPlusApiCompanion();
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        super.onViewCreated(view, bundle);
        stepInputTransferenceDataFragment.WakelockPlusApiCompanion();
        int i3 = WakelockPlusApiCompanion + 7;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit ColorUtils(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceDataFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            stepInputTransferenceDataFragment.WakelockPlusApi();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stepInputTransferenceDataFragment.WakelockPlusApi();
        Unit unit2 = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        SingleLiveEvent<Unit> singleLiveEventWakelockPlusApiCompanion = IsEnabledMessage().WakelockPlusApiCompanion();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventWakelockPlusApiCompanion.observe(viewLifecycleOwner, new StepInputTransferenceDataFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$$ExternalSyntheticLambda6
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StepInputTransferenceDataFragment.IsEnabledMessageCompanion(this.IsEnabledMessage, (Unit) obj);
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
                Unit unitIsEnabledMessageCompanion = StepInputTransferenceDataFragment.IsEnabledMessageCompanion(this.IsEnabledMessage, (Unit) obj);
                int i4 = ColorUtilsCompanion + 55;
                ColorUtils = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 15 / 0;
                }
                return unitIsEnabledMessageCompanion;
            }
        }));
        SingleLiveEvent<Boolean> singleLiveEventToggleMessage = IsEnabledMessage().ToggleMessage();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventToggleMessage.observe(viewLifecycleOwner2, new StepInputTransferenceDataFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceDataFragment$setupObservers$2(this)));
        int i2 = WakelockPlusApiCompanion + 39;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 119;
        WakelockPlusApiCompanion = i2 % 128;
        String string = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = this;
            SomaInputLayout somaInputLayout = ((FragmentStepInputTransferenceDataBinding) ColorUtils(u.b.ColorUtilsCompanion(), objArr, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -393180384, 393180384)).WakelockPlusApiCompanioncodec2;
            string.hashCode();
            throw null;
        }
        objArr[0] = this;
        SomaInputLayout somaInputLayout2 = ((FragmentStepInputTransferenceDataBinding) ColorUtils(u.b.ColorUtilsCompanion(), objArr, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -393180384, 393180384)).WakelockPlusApiCompanioncodec2;
        if (!p0) {
            int i3 = WakelockPlusApiCompanion + 81;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        } else {
            string = getString(R.string.WakelockPlusApi);
        }
        somaInputLayout2.setError(string);
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.IsEnabledMessage, null, null);
        int i4 = WakelockPlusApi + 23;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 74 / 0;
        }
    }

    private static final void ToggleMessageCompanion(StepInputTransferenceDataFragment stepInputTransferenceDataFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataFragment, "");
        stepInputTransferenceDataFragment.IsEnabledMessage().ColorUtilsCompanion(StepInputTransferenceDataIntent.GoToValueStepClicked.INSTANCE);
        int i4 = WakelockPlusApiCompanion + 75;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StepInputTransferenceDataFragment stepInputTransferenceDataFragment = (StepInputTransferenceDataFragment) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataFragment, "");
        stepInputTransferenceDataFragment.IsEnabledMessage().ColorUtilsCompanion(new StepInputTransferenceDataIntent.SaveContactToggleClicked(zBooleanValue));
        int i2 = WakelockPlusApiCompanion + 87;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 41 / 0;
        }
        return null;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        FragmentStepInputTransferenceDataBinding fragmentStepInputTransferenceDataBinding = (FragmentStepInputTransferenceDataBinding) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -393180384, 393180384);
        fragmentStepInputTransferenceDataBinding.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$$ExternalSyntheticLambda2
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 109;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceDataFragment.FlutterError(this.ColorUtilsCompanion, view);
                int i5 = ColorUtils + 57;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        fragmentStepInputTransferenceDataBinding.ToggleMessageCompanion.setRetryClickListener(ColorUtilsCompanion());
        fragmentStepInputTransferenceDataBinding.ToggleMessage.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$$ExternalSyntheticLambda3
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 39;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceDataFragment.ColorUtils(this.FlutterError, z);
                if (i4 == 0) {
                    int i5 = 5 / 0;
                }
            }
        });
        fragmentStepInputTransferenceDataBinding.FlutterError.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 97;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                StepInputTransferenceDataFragment.ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this.FlutterError, adapterView, view, Integer.valueOf(i2), Long.valueOf(j)}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1632853293, 1632853296);
                int i6 = ColorUtilsCompanion + 95;
                IsEnabledMessage = i6 % 128;
                if (i6 % 2 == 0) {
                    throw null;
                }
            }
        });
        int i2 = WakelockPlusApiCompanion + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, AdapterView adapterView, int i) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceDataFragment, "");
        StepInputTransferenceDataStepViewModel stepInputTransferenceDataStepViewModelIsEnabledMessage = stepInputTransferenceDataFragment.IsEnabledMessage();
        Object itemAtPosition = adapterView.getItemAtPosition(i);
        Intrinsics.checkNotNull(itemAtPosition, "");
        stepInputTransferenceDataStepViewModelIsEnabledMessage.ColorUtilsCompanion(new StepInputTransferenceDataIntent.AccountTypeSelected((AccountType) itemAtPosition));
        stepInputTransferenceDataFragment.ColorUtils();
        int i3 = WakelockPlusApi + 115;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            Object systemService = requireActivity().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "");
            SomaEditText somaEditText = ((FragmentStepInputTransferenceDataBinding) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -393180384, 393180384)).ColorUtilsCompanion;
            somaEditText.requestFocus();
            ((InputMethodManager) systemService).showSoftInput(somaEditText, 0);
        } else {
            Object systemService2 = requireActivity().getSystemService("input_method");
            Intrinsics.checkNotNull(systemService2, "");
            SomaEditText somaEditText2 = ((FragmentStepInputTransferenceDataBinding) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -393180384, 393180384)).ColorUtilsCompanion;
            somaEditText2.requestFocus();
            ((InputMethodManager) systemService2).showSoftInput(somaEditText2, 1);
        }
        int i3 = WakelockPlusApi + 93;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 13 / 0;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        FragmentStepInputTransferenceDataBinding fragmentStepInputTransferenceDataBinding = (FragmentStepInputTransferenceDataBinding) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -393180384, 393180384);
        SomaEditText somaEditText = fragmentStepInputTransferenceDataBinding.ColorUtilsCompanion;
        Intrinsics.checkNotNullExpressionValue(somaEditText, "");
        somaEditText.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$setupTextWatchers$lambda$8$$inlined$doOnTextChanged$1
            private static int ColorUtils = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                StepInputTransferenceDataFragment.ColorUtils(this.ColorUtilsCompanion).ColorUtilsCompanion(new StepInputTransferenceDataIntent.QueryChanged(String.valueOf(p0), InputTransferenceDataFieldType.BRANCH));
                int i3 = IsEnabledMessageCompanion + 5;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 97;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 93;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        SomaEditText somaEditText2 = fragmentStepInputTransferenceDataBinding.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(somaEditText2, "");
        somaEditText2.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$setupTextWatchers$lambda$8$$inlined$doOnTextChanged$2
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                StepInputTransferenceDataFragment.ColorUtils(this.ColorUtils).ColorUtilsCompanion(new StepInputTransferenceDataIntent.QueryChanged(String.valueOf(p0), InputTransferenceDataFieldType.ACCOUNT_AND_DAC));
                int i3 = FlutterError + 67;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 17;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 111;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        fragmentStepInputTransferenceDataBinding.WakelockPlusApi.addTextChangedListener(FlutterError());
        SomaEditText somaEditText3 = fragmentStepInputTransferenceDataBinding.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(somaEditText3, "");
        somaEditText3.addTextChangedListener(new TextWatcher() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_data.presentation.StepInputTransferenceDataFragment$setupTextWatchers$lambda$8$$inlined$doOnTextChanged$3
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                StepInputTransferenceDataFragment.ColorUtils(this.IsEnabledMessageCompanion).ColorUtilsCompanion(new StepInputTransferenceDataIntent.QueryChanged(String.valueOf(p0), InputTransferenceDataFieldType.CORPORATE_NAME));
                int i3 = ColorUtils + 5;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence p0, int p1, int p2, int p3) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable p0) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 111;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
            }
        });
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepInputTransferenceDataFragment stepInputTransferenceDataFragment = (StepInputTransferenceDataFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stepInputTransferenceDataFragment);
            throw null;
        }
        StepInputTransferenceDataFragment$retryClickListener$2$1 stepInputTransferenceDataFragment$retryClickListener$2$1IsEnabledMessageCompanion = IsEnabledMessageCompanion(stepInputTransferenceDataFragment);
        int i3 = WakelockPlusApiCompanion + 1;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 0 / 0;
        }
        return stepInputTransferenceDataFragment$retryClickListener$2$1IsEnabledMessageCompanion;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StepInputTransferenceDataFragment stepInputTransferenceDataFragment = (StepInputTransferenceDataFragment) objArr[0];
        AdapterView adapterView = (AdapterView) objArr[1];
        View view = (View) objArr[2];
        int iIntValue = ((Number) objArr[3]).intValue();
        ((Number) objArr[4]).longValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(stepInputTransferenceDataFragment, adapterView, view, iIntValue);
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 43;
        WakelockPlusApi = i5 % 128;
        Object obj = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepInputTransferenceDataFragment stepInputTransferenceDataFragment = (StepInputTransferenceDataFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 73;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ToggleMessageCompanion(stepInputTransferenceDataFragment);
                Callback.onClick_exit();
                return null;
            }
            ToggleMessageCompanion(stepInputTransferenceDataFragment);
            Callback.onClick_exit();
            int i4 = 20 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this, p0, p1}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -617012413, 617012418);
    }

    private static final void IsEnabledMessage(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, boolean z) {
        ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{stepInputTransferenceDataFragment, Boolean.valueOf(z)}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 51337682, -51337680);
    }

    private static /* synthetic */ void ColorUtils(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, AdapterView adapterView, View view, int i) {
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 113;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        Callback.onItemClick_enter(view, i);
        try {
            if (i4 == 0) {
                ColorUtils(stepInputTransferenceDataFragment, adapterView, i);
                Callback.onItemClick_exit();
                int i5 = 81 / 0;
            } else {
                ColorUtils(stepInputTransferenceDataFragment, adapterView, i);
                Callback.onItemClick_exit();
            }
        } catch (Throwable th) {
            Callback.onItemClick_exit();
            throw th;
        }
    }

    private final FragmentStepInputTransferenceDataBinding IsEnabledMessageCompanion() {
        return (FragmentStepInputTransferenceDataBinding) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{this}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -393180384, 393180384);
    }

    public static /* synthetic */ DocumentTextWatcher ColorUtilsCompanion(StepInputTransferenceDataFragment stepInputTransferenceDataFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        DocumentTextWatcher documentTextWatcherIsEnabledMessage = IsEnabledMessage(stepInputTransferenceDataFragment);
        int i4 = WakelockPlusApiCompanion + 55;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return documentTextWatcherIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stepInputTransferenceDataFragment, str);
        int i4 = WakelockPlusApiCompanion + 51;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 113;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stepInputTransferenceDataFragment, unit);
        int i4 = WakelockPlusApi + 53;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtils;
        }
        throw null;
    }

    public static /* synthetic */ StepInputTransferenceDataFragment$retryClickListener$2$1 FlutterError(StepInputTransferenceDataFragment stepInputTransferenceDataFragment) {
        return (StepInputTransferenceDataFragment$retryClickListener$2$1) ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{stepInputTransferenceDataFragment}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1625070488, 1625070492);
    }

    public static /* synthetic */ void ColorUtils(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{stepInputTransferenceDataFragment, Boolean.valueOf(z)}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), 51337682, -51337680);
        int i4 = WakelockPlusApi + 83;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void FlutterError(StepInputTransferenceDataFragment stepInputTransferenceDataFragment, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(u.b.ColorUtilsCompanion(), new Object[]{stepInputTransferenceDataFragment, view}, u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), u.b.ColorUtilsCompanion(), -1893167382, 1893167383);
        int i4 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }
}
