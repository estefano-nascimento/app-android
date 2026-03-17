package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import androidx.view.LifecycleOwner;
import androidx.view.fragment.FragmentKt;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.databinding.FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.InputValueVO;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.calendar.CalendarDialogListener;
import br.com.xpinc.financecomponenents.calendar.XPCalendarDialog;
import br.com.xpinc.financecomponenents.dateoption.DateOptionView;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.textfield.SomaXpContactInfoView$$ExternalSyntheticLambda0;
import br.com.xpinc.viewbinding.FragmentInflaterViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import com.dynatrace.android.callback.Callback;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.inputs.SomaTransactionMessage;
import com.xpinc.soma.inputs.SomaTransactionMessageType;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import io.grpc.internal.DelayedStream;
import java.util.Date;
import javax.inject.Inject;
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
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\rH\u0002¢\u0006\u0004\b \u0010\u0003J\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020!H\u0002¢\u0006\u0004\b\u001a\u0010\"R\u001b\u0010\u001a\u001a\u00020#8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u001d\u0010%R\u001b\u0010(\u001a\u00020&8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010)R\u001b\u0010\u0017\u001a\u00020*8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b\u0012\u0010,R\"\u0010.\u001a\u00020-8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001b\u0010\u0012\u001a\u0002048CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010+\u001a\u0004\b\u0017\u00105R\u001b\u0010\u001d\u001a\u0002068CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b(\u0010+\u001a\u0004\b\u001a\u00107"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "WakelockPlusApi", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", "Messages_gKt", "ToggleMessage", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/FinanceButtonState;)V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;)V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;", "FlutterError", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;)V", "WakelockPlusApiCompanion", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/Calendar;", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/Calendar;)V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding;", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$watchHandler$2$1;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$watchHandler$2$1;", "Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;", "datePicker", "Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;", "getDatePicker", "()Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;", "setDatePicker", "(Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;)V", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$retryClickListener$2$1;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$retryClickListener$2$1;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$calendarDialogListener$2$1;", "()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$calendarDialogListener$2$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputTransferenceValueFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] ColorUtils = {Reflection.property1(new PropertyReference1Impl(StepInputTransferenceValueFragment.class, "binding", "getBinding()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/databinding/FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding;", 0)), Reflection.property1(new PropertyReference1Impl(StepInputTransferenceValueFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", 0))};
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    @Inject
    public XPCalendarDialog datePicker;
    private final FragmentInflaterViewBindingDelegate ColorUtilsCompanion = FragmentViewBindingDelegateKt.ColorUtilsCompanion(StepInputTransferenceValueFragment$binding$2.IsEnabledMessageCompanion);

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda4
        private static int ColorUtils = 1;
        private static int FlutterError;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 111;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                return (StepInputTransferenceValueFragment$watchHandler$2$1) StepInputTransferenceValueFragment.IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1839116172, -1839116169, new Object[]{this.IsEnabledMessage}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda5
        private static int ColorUtils = 1;
        private static int IsEnabledMessageCompanion;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 67;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            StepInputTransferenceValueFragment$retryClickListener$2$1 stepInputTransferenceValueFragment$retryClickListener$2$1 = (StepInputTransferenceValueFragment$retryClickListener$2$1) StepInputTransferenceValueFragment.IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -741475305, 741475307, new Object[]{this.FlutterError}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
            int i3 = ColorUtils + 71;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            return stepInputTransferenceValueFragment$retryClickListener$2$1;
        }
    });

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda6
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 83;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            StepInputTransferenceValueFragment stepInputTransferenceValueFragment = this.ColorUtils;
            if (i3 == 0) {
                return StepInputTransferenceValueFragment.ColorUtils(stepInputTransferenceValueFragment);
            }
            StepInputTransferenceValueFragment.ColorUtils(stepInputTransferenceValueFragment);
            throw null;
        }
    });

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = ~i;
        int i10 = (~(i8 | i9)) | i7;
        int i11 = (~(i | i5)) | (~(i7 | i9));
        int i12 = ~(i9 | i4 | i5);
        int i13 = i4 + i5 + i2 + ((-194346734) * i6) + (9035316 * i3);
        int i14 = i13 * i13;
        int i15 = (((-787818500) * i4) - 443744256) + ((-1492047866) * i5) + (352114683 * i10) + (i11 * (-352114683)) + ((-352114683) * i12) + ((-1139933184) * i2) + (1190920192 * i6) + (1456996352 * i3) + ((-1774911488) * i14);
        int i16 = (i4 * 1174986172) + 1294669563 + (i5 * 1174986598) + (i10 * (-213)) + (i11 * 213) + (i12 * 213) + (i2 * 1174986385) + (i6 * (-1060063438)) + (i3 * 107475828) + (i14 * 168099840);
        switch (i15 + (i16 * i16 * 40566784)) {
            case 1:
                return ColorUtilsCompanion(objArr);
            case 2:
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
                int i17 = 2 % 2;
                int i18 = ToggleMessage + 51;
                Messages_gKt = i18 % 128;
                int i19 = i18 % 2;
                StepInputTransferenceValueFragment$retryClickListener$2$1 stepInputTransferenceValueFragment$retryClickListener$2$1WakelockPlusApiCompanioncodec2 = WakelockPlusApiCompanioncodec2(stepInputTransferenceValueFragment);
                int i20 = Messages_gKt + 85;
                ToggleMessage = i20 % 128;
                int i21 = i20 % 2;
                return stepInputTransferenceValueFragment$retryClickListener$2$1WakelockPlusApiCompanioncodec2;
            case 3:
                return ColorUtils(objArr);
            case 4:
                return IsEnabledMessage(objArr);
            case 5:
                return FlutterError(objArr);
            case 6:
                return WakelockPlusApi(objArr);
            case 7:
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment2 = (StepInputTransferenceValueFragment) objArr[0];
                int i22 = 2 % 2;
                int i23 = ToggleMessage + 123;
                Messages_gKt = i23 % 128;
                int i24 = i23 % 2;
                stepInputTransferenceValueFragment2.FlutterError().WakelockPlusApi.IsEnabledMessage();
                int i25 = ToggleMessage + 55;
                Messages_gKt = i25 % 128;
                int i26 = i25 % 2;
                return null;
            case 8:
                return Messages_gKt(objArr);
            default:
                return IsEnabledMessageCompanion(objArr);
        }
    }

    public StepInputTransferenceValueFragment() {
        final StepInputTransferenceValueFragment stepInputTransferenceValueFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StepInputTransferenceValueViewModel.class), stepInputTransferenceValueFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory FlutterError() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 39;
                IsEnabledMessageCompanion = i2 % 128;
                if (i2 % 2 != 0) {
                    return stepInputTransferenceValueFragment.getFactory();
                }
                stepInputTransferenceValueFragment.getFactory();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 99;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryFlutterError = FlutterError();
                int i4 = ColorUtilsCompanion + 19;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return daggerViewModelFactoryFlutterError;
            }
        });
    }

    public static final /* synthetic */ void ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 5;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1249066504, -1249066498, new Object[]{stepInputTransferenceValueFragment, inputValueVO}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
        int i4 = ToggleMessage + 91;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.IsEnabledMessageCompanion(warningBottomSheetVO);
        int i4 = Messages_gKt + 123;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        FinanceButtonState financeButtonState = (FinanceButtonState) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ColorUtils(financeButtonState);
        if (i3 != 0) {
            int i4 = 12 / 0;
        }
        int i5 = Messages_gKt + 45;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return null;
    }

    public static final /* synthetic */ void IsEnabledMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Calendar calendar) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ColorUtilsCompanion(calendar);
        if (i3 == 0) {
            int i4 = 68 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ColorUtilsCompanion(businessDayValidationVO);
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        int i5 = Messages_gKt + 47;
        ToggleMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 94 / 0;
        }
    }

    public static final /* synthetic */ StepInputTransferenceValueViewModel WakelockPlusApiCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return stepInputTransferenceValueFragment.IsEnabledMessage();
        }
        stepInputTransferenceValueFragment.IsEnabledMessage();
        throw null;
    }

    static {
        int i = ToggleMessageCompanion + 101;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private final FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding FlutterError() {
        FragmentInflaterViewBindingDelegate fragmentInflaterViewBindingDelegate;
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentInflaterViewBindingDelegate = this.ColorUtilsCompanion;
            stepInputTransferenceValueFragment = this;
            kProperty = ColorUtils[0];
        } else {
            fragmentInflaterViewBindingDelegate = this.ColorUtilsCompanion;
            stepInputTransferenceValueFragment = this;
            kProperty = ColorUtils[0];
        }
        return (FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding) fragmentInflaterViewBindingDelegate.IsEnabledMessageCompanion(stepInputTransferenceValueFragment, kProperty);
    }

    private final StepInputTransferenceValueViewModel IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) this.IsEnabledMessage.FlutterError(this, ColorUtils[1]);
        int i4 = Messages_gKt + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return stepInputTransferenceValueViewModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final StepInputTransferenceValueFragment$watchHandler$2$1 IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueFragment$watchHandler$2$1 stepInputTransferenceValueFragment$watchHandler$2$1 = (StepInputTransferenceValueFragment$watchHandler$2$1) this.ColorUtils.getValue();
        int i4 = ToggleMessage + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceValueFragment$watchHandler$2$1;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$watchHandler$2$1] */
    private static final StepInputTransferenceValueFragment$watchHandler$2$1 ArtificialStackFrames(final StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        ?? r1 = new WatcherHandler() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$watchHandler$2$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void ColorUtilsCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatcherHandler.DefaultImpls.IsEnabledMessage();
                int i5 = ColorUtilsCompanion + 37;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final long IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                long jIsEnabledMessageCompanion = WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
                int i5 = ColorUtilsCompanion + 7;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return jIsEnabledMessageCompanion;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void FlutterError(SomaCurrencyEditText p0) {
                double dColorUtils;
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModelWakelockPlusApiCompanion = StepInputTransferenceValueFragment.WakelockPlusApiCompanion(this.IsEnabledMessageCompanion);
                NumberFormatterWatcher numberFormatterWatcher = p0.ColorUtilsCompanion;
                if (numberFormatterWatcher != null) {
                    dColorUtils = numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText()));
                    int i3 = ColorUtilsCompanion + 31;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                } else {
                    int i5 = ColorUtilsCompanion + 85;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                    dColorUtils = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                }
                stepInputTransferenceValueViewModelWakelockPlusApiCompanion.FlutterError(new StepInputTransferenceValueIntent.ValueChanged(dColorUtils));
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final WatcherHandler.Priority IsEnabledMessage() {
                WatcherHandler.Priority.NORMAL normal;
                int i2 = 2 % 2;
                int i3 = ColorUtils + 67;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    normal = WatcherHandler.Priority.NORMAL.INSTANCE;
                    int i4 = 17 / 0;
                } else {
                    normal = WatcherHandler.Priority.NORMAL.INSTANCE;
                }
                int i5 = ColorUtilsCompanion + 77;
                ColorUtils = i5 % 128;
                if (i5 % 2 == 0) {
                    return normal;
                }
                throw null;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 37;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                int i5 = ColorUtilsCompanion + 71;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                int i5 = ColorUtils + 115;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    throw null;
                }
            }
        };
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 22 / 0;
        }
        return r1;
    }

    public final XPCalendarDialog getDatePicker() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 79;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        XPCalendarDialog xPCalendarDialog = this.datePicker;
        if (xPCalendarDialog == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 65;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return xPCalendarDialog;
    }

    private final StepInputTransferenceValueFragment$retryClickListener$2$1 ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueFragment$retryClickListener$2$1 stepInputTransferenceValueFragment$retryClickListener$2$1 = (StepInputTransferenceValueFragment$retryClickListener$2$1) this.IsEnabledMessageCompanion.getValue();
        int i4 = ToggleMessage + 73;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceValueFragment$retryClickListener$2$1;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$retryClickListener$2$1] */
    private static final StepInputTransferenceValueFragment$retryClickListener$2$1 WakelockPlusApiCompanioncodec2(final StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        ?? r1 = new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$retryClickListener$2$1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 41;
                ColorUtilsCompanion = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    StepInputTransferenceValueFragment.WakelockPlusApiCompanion(this.IsEnabledMessage).FlutterError(StepInputTransferenceValueIntent.RetryClicked.INSTANCE);
                    obj.hashCode();
                    throw null;
                }
                StepInputTransferenceValueFragment.WakelockPlusApiCompanion(this.IsEnabledMessage).FlutterError(StepInputTransferenceValueIntent.RetryClicked.INSTANCE);
                int i4 = ColorUtilsCompanion + 73;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
            }
        };
        int i2 = ToggleMessage + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueFragment$calendarDialogListener$2$1 stepInputTransferenceValueFragment$calendarDialogListener$2$1 = (StepInputTransferenceValueFragment$calendarDialogListener$2$1) stepInputTransferenceValueFragment.FlutterError.getValue();
        int i4 = Messages_gKt + 81;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceValueFragment$calendarDialogListener$2$1;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$calendarDialogListener$2$1] */
    private static final StepInputTransferenceValueFragment$calendarDialogListener$2$1 ToggleMessageCompanion(final StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        ?? r1 = new CalendarDialogListener() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$calendarDialogListener$2$1
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // br.com.xpinc.financecomponenents.calendar.CalendarDialogListener
            public final void ColorUtils(Date p0) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                StepInputTransferenceValueFragment.WakelockPlusApiCompanion(this.IsEnabledMessage).FlutterError(new StepInputTransferenceValueIntent.DateSelected(p0));
                int i3 = ColorUtilsCompanion + 35;
                FlutterError = i3 % 128;
                if (i3 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        };
        int i2 = ToggleMessage + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return r1;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError = FlutterError();
        fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError.ColorUtils(IsEnabledMessage());
        fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError.setLifecycleOwner(getViewLifecycleOwner());
        fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError.WakelockPlusApi.IsEnabledMessage(IsEnabledMessageCompanion());
        View root = FlutterError().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = ToggleMessage + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 91;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        ToggleMessageCompanion();
        WakelockPlusApi();
        int i4 = Messages_gKt + 7;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit IsEnabledMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            stepInputTransferenceValueFragment.WakelockPlusApiCompanion();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stepInputTransferenceValueFragment.WakelockPlusApiCompanion();
        Unit unit2 = Unit.INSTANCE;
        throw null;
    }

    private static final Unit ColorUtils(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1912120085, -1912120078, new Object[]{stepInputTransferenceValueFragment}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
        Unit unit2 = Unit.INSTANCE;
        int i4 = Messages_gKt + 97;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApi(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            stepInputTransferenceValueFragment.Messages_gKt();
            Unit unit2 = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stepInputTransferenceValueFragment.Messages_gKt();
        Unit unit3 = Unit.INSTANCE;
        int i3 = ToggleMessage + 119;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unit3;
        }
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        SingleLiveEvent<Unit> singleLiveEventWakelockPlusApiCodec = IsEnabledMessage().WakelockPlusApiCodec();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventWakelockPlusApiCodec.observe(viewLifecycleOwner, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda9
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 49;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StepInputTransferenceValueFragment.FlutterError(this.ColorUtils, (Unit) obj);
                int i5 = ColorUtilsCompanion + 35;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }));
        SingleLiveEvent<Unit> singleLiveEventCoroutineDebuggingKt = IsEnabledMessage().CoroutineDebuggingKt();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventCoroutineDebuggingKt.observe(viewLifecycleOwner2, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda10
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 83;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1294027726, -1294027718, new Object[]{this.IsEnabledMessageCompanion, (Unit) obj}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
                int i5 = ColorUtils + 77;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        }));
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1428773029, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{IsEnabledMessage()}, 1428773033);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "");
        singleLiveEvent.observe(viewLifecycleOwner3, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unitColorUtilsCompanion;
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 101;
                ColorUtils = i3 % 128;
                if (i3 % 2 != 0) {
                    unitColorUtilsCompanion = StepInputTransferenceValueFragment.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Unit) obj);
                    int i4 = 15 / 0;
                } else {
                    unitColorUtilsCompanion = StepInputTransferenceValueFragment.ColorUtilsCompanion(this.IsEnabledMessageCompanion, (Unit) obj);
                }
                int i5 = ColorUtilsCompanion + 95;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        IsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda1().observe(getViewLifecycleOwner(), new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$4(this)));
        SingleLiveEvent<InputValueVO> singleLiveEvent_CREATION = IsEnabledMessage()._CREATION();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "");
        singleLiveEvent_CREATION.observe(viewLifecycleOwner4, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$5(this)));
        SingleLiveEvent singleLiveEvent2 = (SingleLiveEvent) StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -83126350, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{IsEnabledMessage()}, 83126350);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "");
        singleLiveEvent2.observe(viewLifecycleOwner5, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$6(this)));
        IsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda0().observe(getViewLifecycleOwner(), new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$7(this)));
        SingleLiveEvent singleLiveEvent3 = (SingleLiveEvent) StepInputTransferenceValueViewModel.FlutterError(SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), -1034596563, SomaXpContactInfoView$$ExternalSyntheticLambda0.ColorUtilsCompanion(), new Object[]{IsEnabledMessage()}, 1034596566);
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "");
        singleLiveEvent3.observe(viewLifecycleOwner6, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$8(this)));
        int i2 = Messages_gKt + 51;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit ToggleMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        stepInputTransferenceValueFragment.IsEnabledMessage().FlutterError(StepInputTransferenceValueIntent.DuplicityBottomSheet.CancelClicked.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 45;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit WakelockPlusApi(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            stepInputTransferenceValueFragment.IsEnabledMessage().FlutterError(StepInputTransferenceValueIntent.DuplicityBottomSheet.ContinueAnywayClicked.INSTANCE);
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        stepInputTransferenceValueFragment.IsEnabledMessage().FlutterError(StepInputTransferenceValueIntent.DuplicityBottomSheet.ContinueAnywayClicked.INSTANCE);
        int i3 = 32 / 0;
        return Unit.INSTANCE;
    }

    private final void IsEnabledMessageCompanion(WarningBottomSheetVO p0) {
        int i = 2 % 2;
        WarningBottomSheetDialogFragment.Companion companion = WarningBottomSheetDialogFragment.INSTANCE;
        WarningBottomSheetDialogFragment.Companion.ColorUtilsCompanion(p0, new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda7
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 53;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment = this.IsEnabledMessage;
                if (i4 == 0) {
                    return StepInputTransferenceValueFragment.ColorUtilsCompanion(stepInputTransferenceValueFragment);
                }
                StepInputTransferenceValueFragment.ColorUtilsCompanion(stepInputTransferenceValueFragment);
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 119;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StepInputTransferenceValueFragment.IsEnabledMessageCompanion(this.FlutterError);
                int i5 = ColorUtilsCompanion + 85;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }).show(getChildFragmentManager(), "WarningBottomSheetDialogFragment");
        int i2 = ToggleMessage + 111;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        SomaTransactions somaTransactions = FlutterError().WakelockPlusApi;
        String string = getResources().getString(R.string.ITrustedWebActivityCallbackStubProxy);
        Intrinsics.checkNotNullExpressionValue(string, "");
        somaTransactions.setMessage(new SomaTransactionMessage(string, SomaTransactionMessageType.ColorUtils, 0L, 4, null));
        int i2 = ToggleMessage + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(FinanceButtonState p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            SomaLoadingButton somaLoadingButton = FlutterError().FlutterError;
            somaLoadingButton.setText(getString(p0.FlutterError()));
            somaLoadingButton.setLoading(p0.ColorUtilsCompanion());
            somaLoadingButton.setEnabled(p0.IsEnabledMessageCompanion());
            return;
        }
        SomaLoadingButton somaLoadingButton2 = FlutterError().FlutterError;
        somaLoadingButton2.setText(getString(p0.FlutterError()));
        somaLoadingButton2.setLoading(p0.ColorUtilsCompanion());
        somaLoadingButton2.setEnabled(p0.IsEnabledMessageCompanion());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(BusinessDayValidationVO p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        FlutterError().ColorUtilsCompanion.setupDate(p0.getDate());
        FlutterError().ColorUtilsCompanion.setupScheduleMessage(p0.getMessage());
        int i4 = Messages_gKt + 61;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 61 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        InputValueVO inputValueVO = (InputValueVO) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.FlutterError().ToggleMessage.setLabel(inputValueVO.getFrom().getLabel());
        stepInputTransferenceValueFragment.FlutterError().ToggleMessage.setValue(inputValueVO.getFrom().getValue());
        stepInputTransferenceValueFragment.FlutterError().WakelockPlusApi.setViewObject(inputValueVO.getInputTransaction());
        int i4 = ToggleMessage + 41;
        Messages_gKt = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.IsEnabledMessage, null, null);
        int i4 = ToggleMessage + 113;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void WakelockPlusApiCodec(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        stepInputTransferenceValueFragment.IsEnabledMessage().FlutterError(StepInputTransferenceValueIntent.GoToSummary.INSTANCE);
        int i4 = Messages_gKt + 31;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        stepInputTransferenceValueFragment.IsEnabledMessage().FlutterError(new StepInputTransferenceValueIntent.DateToggleChecked(z));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 99;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        FragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBinding fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError = FlutterError();
        fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError.FlutterError.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 15;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueFragment.IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1955740880, -1955740875, new Object[]{this.FlutterError, view}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 101;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError.IsEnabledMessageCompanion.setRetryClickListener(ColorUtils());
        DateOptionView dateOptionView = fragmentStepInputTransferenceValueFromDigitalAccountToOtherOwnershipBindingFlutterError.ColorUtilsCompanion;
        dateOptionView.setOnCheckListener(new Function1() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda2
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 87;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2013094251, 2013094252, new Object[]{this.ColorUtils, Boolean.valueOf(((Boolean) obj).booleanValue())}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
                int i5 = ColorUtilsCompanion + 105;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
        });
        dateOptionView.setOnDateSelectionClick(new Function0() { // from class: br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 19;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment = this.IsEnabledMessageCompanion;
                if (i4 != 0) {
                    return StepInputTransferenceValueFragment.IsEnabledMessage(stepInputTransferenceValueFragment);
                }
                StepInputTransferenceValueFragment.IsEnabledMessage(stepInputTransferenceValueFragment);
                throw null;
            }
        });
        int i2 = ToggleMessage + 103;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 13;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        stepInputTransferenceValueFragment.IsEnabledMessage().FlutterError(StepInputTransferenceValueIntent.OpenDatePicker.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 35;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void ColorUtilsCompanion(Calendar p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 49;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            XPCalendarDialog datePicker = getDatePicker();
            datePicker.ColorUtilsCompanion((StepInputTransferenceValueFragment$calendarDialogListener$2$1) IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -884877984, 884877984, new Object[]{this}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion()));
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
            XPCalendarDialog.IsEnabledMessage(datePicker, childFragmentManager, p0.getMinDate(), p0.getSelectedDate());
            int i3 = Messages_gKt + 53;
            ToggleMessage = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            return;
        }
        XPCalendarDialog datePicker2 = getDatePicker();
        datePicker2.ColorUtilsCompanion((StepInputTransferenceValueFragment$calendarDialogListener$2$1) IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -884877984, 884877984, new Object[]{this}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion()));
        FragmentManager childFragmentManager2 = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "");
        XPCalendarDialog.IsEnabledMessage(datePicker2, childFragmentManager2, p0.getMinDate(), p0.getSelectedDate());
        throw null;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        Unit unit = (Unit) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 81;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(stepInputTransferenceValueFragment, unit);
        int i4 = ToggleMessage + 63;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(stepInputTransferenceValueFragment, view);
        if (i3 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 47;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueFragment$watchHandler$2$1 stepInputTransferenceValueFragment$watchHandler$2$1ArtificialStackFrames = ArtificialStackFrames(stepInputTransferenceValueFragment);
        int i4 = ToggleMessage + 27;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return stepInputTransferenceValueFragment$watchHandler$2$1ArtificialStackFrames;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(stepInputTransferenceValueFragment, zBooleanValue);
        int i4 = Messages_gKt + 19;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitColorUtilsCompanion;
        }
        throw null;
    }

    public final void setDatePicker(XPCalendarDialog xPCalendarDialog) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
        this.datePicker = xPCalendarDialog;
        int i4 = ToggleMessage + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private final void FlutterError(InputValueVO p0) {
        IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1249066504, -1249066498, new Object[]{this, p0}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    private final void ToggleMessage() {
        IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1912120085, -1912120078, new Object[]{this}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            WakelockPlusApiCodec(stepInputTransferenceValueFragment);
            Callback.onClick_exit();
            int i4 = ToggleMessage + 17;
            Messages_gKt = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private final StepInputTransferenceValueFragment$calendarDialogListener$2$1 ColorUtilsCompanion() {
        return (StepInputTransferenceValueFragment$calendarDialogListener$2$1) IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -884877984, 884877984, new Object[]{this}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepInputTransferenceValueFragment, unit);
        if (i3 == 0) {
            int i4 = 45 / 0;
        }
        int i5 = Messages_gKt + 33;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ StepInputTransferenceValueFragment$watchHandler$2$1 Messages_gKt(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        return (StepInputTransferenceValueFragment$watchHandler$2$1) IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1839116172, -1839116169, new Object[]{stepInputTransferenceValueFragment}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 73;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(stepInputTransferenceValueFragment, unit);
        int i4 = Messages_gKt + 31;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unitWakelockPlusApi;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        return (Unit) IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), 1294027726, -1294027718, new Object[]{stepInputTransferenceValueFragment, unit}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitToggleMessage = ToggleMessage(stepInputTransferenceValueFragment);
        int i4 = ToggleMessage + 87;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 52 / 0;
        }
        return unitToggleMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 65;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApi = WakelockPlusApi(stepInputTransferenceValueFragment);
        int i4 = Messages_gKt + 125;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 46 / 0;
        }
        return unitWakelockPlusApi;
    }

    public static /* synthetic */ StepInputTransferenceValueFragment$calendarDialogListener$2$1 ColorUtils(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ToggleMessageCompanion(stepInputTransferenceValueFragment);
        }
        ToggleMessageCompanion(stepInputTransferenceValueFragment);
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0(stepInputTransferenceValueFragment);
        if (i3 == 0) {
            int i4 = 54 / 0;
        }
        return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    public static /* synthetic */ StepInputTransferenceValueFragment$retryClickListener$2$1 FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        return (StepInputTransferenceValueFragment$retryClickListener$2$1) IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -741475305, 741475307, new Object[]{stepInputTransferenceValueFragment}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, boolean z) {
        return (Unit) IsEnabledMessage(DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), DelayedStream.AnonymousClass6.IsEnabledMessageCompanion(), -2013094251, 2013094252, new Object[]{stepInputTransferenceValueFragment, Boolean.valueOf(z)}, DelayedStream.AnonymousClass6.IsEnabledMessageCompanion());
    }
}
