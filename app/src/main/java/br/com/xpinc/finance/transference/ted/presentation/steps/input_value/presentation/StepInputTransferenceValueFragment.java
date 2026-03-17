package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.LifecycleOwner;
import androidx.view.fragment.FragmentKt;
import br.com.xp.carteira.di.DaggerAppComponent;
import br.com.xpinc.finance.extensions.FinanceCurrencyExtKt;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.navigations.model.deposit.ToDepositHubNavDirection;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.databinding.FragmentStepInputTransferenceValueBinding;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Calendar;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.InputValueVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.OverdraftDataVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.StepInputTransferenceValueIntent;
import br.com.xpinc.financecomponenents.DebounceClickListener;
import br.com.xpinc.financecomponenents.FinanceButtonState;
import br.com.xpinc.financecomponenents.calendar.CalendarDialogListener;
import br.com.xpinc.financecomponenents.calendar.XPCalendarDialog;
import br.com.xpinc.financecomponenents.dateoption.DateOptionView;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.flutter.crossing.FlutterCrossingManager;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.navigation.internal.Navigator;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.viewbinding.FragmentInflaterViewBindingDelegate;
import br.com.xpinc.viewbinding.FragmentViewBindingDelegateKt;
import com.appsamurai.storyly.storylypresenter.cart.sheet.d;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.inputs.SomaTransactionMessage;
import com.xpinc.soma.inputs.SomaTransactionMessageType;
import com.xpinc.soma.inputs.SomaTransactions;
import com.xpinc.soma.textfield.SomaCurrencyEditText;
import com.xpinc.soma.textfield.watcher.NumberFormatterWatcher;
import com.xpinc.soma.textfield.watcher.WatcherHandler;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0012\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0012\u0010\u0018J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0015\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J#\u0010\u0015\u001a\u00020\r2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u0015\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010\u0018J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020#H\u0002¢\u0006\u0004\b\u0015\u0010$J\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u0003J\u0017\u0010'\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020(H\u0002¢\u0006\u0004\b\u0012\u0010)J\u000f\u0010*\u001a\u00020\rH\u0002¢\u0006\u0004\b*\u0010\u0003J\u000f\u0010+\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020,H\u0002¢\u0006\u0004\b\u0012\u0010-R\u001b\u0010\u0012\u001a\u00020.8CX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010/\u001a\u0004\b\u0015\u00100R\u001b\u0010\"\u001a\u0002018CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u00102\u001a\u0004\b \u00103R\"\u00105\u001a\u0002048\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010<\u001a\u00020;8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001b\u0010 \u001a\u00020I8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010J\u001a\u0004\b\"\u0010KR\u001b\u0010\u0019\u001a\u00020L8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010J\u001a\u0004\bM\u0010NR\u001b\u0010\u0015\u001a\u00020O8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010J\u001a\u0004\b\u0019\u0010P"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "WakelockPlusApiCompanioncodec2", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;)V", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", "ColorUtils", "Lkotlin/Pair;", "", "(Lkotlin/Pair;)V", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lbr/com/xpinc/financecomponenents/FinanceButtonState;", "FlutterError", "(Lbr/com/xpinc/financecomponenents/FinanceButtonState;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;", "(Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/NavDirection;)V", "WakelockPlusApiCompanion", "", "ToggleMessageCompanion", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;)V", "ToggleMessage", "ArtificialStackFrames", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Calendar;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Calendar;)V", "Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepInputTransferenceValueBinding;", "Lbr/com/xpinc/viewbinding/FragmentInflaterViewBindingDelegate;", "()Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepInputTransferenceValueBinding;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", "Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;", "datePicker", "Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;", "getDatePicker", "()Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;", "setDatePicker", "(Lbr/com/xpinc/financecomponenents/calendar/XPCalendarDialog;)V", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "navigator", "Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "getNavigator", "()Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;", "setNavigator", "(Lbr/com/xpinc/mobile/commons/navigation/internal/Navigator;)V", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "flutterCrossingManager", "Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "getFlutterCrossingManager", "()Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;", "setFlutterCrossingManager", "(Lbr/com/xpinc/mobile/commons/flutter/crossing/FlutterCrossingManager;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$retryClickListener$2$1;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$retryClickListener$2$1;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$watchHandler$2$1;", "Messages_gKt", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$watchHandler$2$1;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$calendarDialogListener$2$1;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueFragment$calendarDialogListener$2$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputTransferenceValueFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] FlutterError = {Reflection.property1(new PropertyReference1Impl(StepInputTransferenceValueFragment.class, "binding", "getBinding()Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepInputTransferenceValueBinding;", 0)), Reflection.property1(new PropertyReference1Impl(StepInputTransferenceValueFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueViewModel;", 0))};
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate IsEnabledMessage;

    @Inject
    public XPCalendarDialog datePicker;

    @Inject
    public FlutterCrossingManager flutterCrossingManager;

    @Inject
    public Navigator navigator;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final FragmentInflaterViewBindingDelegate ColorUtilsCompanion = FragmentViewBindingDelegateKt.ColorUtilsCompanion(StepInputTransferenceValueFragment$binding$2.IsEnabledMessage);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy FlutterError = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda13
        private static int ColorUtilsCompanion = 0;
        private static int FlutterError = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 51;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            StepInputTransferenceValueFragment$retryClickListener$2$1 stepInputTransferenceValueFragment$retryClickListener$2$1Messages_gKt = StepInputTransferenceValueFragment.Messages_gKt(this.IsEnabledMessage);
            int i4 = ColorUtilsCompanion + 59;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return stepInputTransferenceValueFragment$retryClickListener$2$1Messages_gKt;
        }
    });

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Lazy ColorUtils = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda14
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 33;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StepInputTransferenceValueFragment$watchHandler$2$1 stepInputTransferenceValueFragment$watchHandler$2$1IsEnabledMessageCompanion = StepInputTransferenceValueFragment.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessageCompanion + 19;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 99 / 0;
            }
            return stepInputTransferenceValueFragment$watchHandler$2$1IsEnabledMessageCompanion;
        }
    });
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda15
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = ColorUtils + 85;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            StepInputTransferenceValueFragment$calendarDialogListener$2$1 stepInputTransferenceValueFragment$calendarDialogListener$2$1WakelockPlusApiCodec = StepInputTransferenceValueFragment.WakelockPlusApiCodec(this.IsEnabledMessageCompanion);
            int i4 = IsEnabledMessage + 95;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                return stepInputTransferenceValueFragment$calendarDialogListener$2$1WakelockPlusApiCodec;
            }
            throw null;
        }
    });

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i6) {
        int i7 = ~(i3 | i6 | i4);
        int i8 = ~i3;
        int i9 = ~i6;
        int i10 = ~(i8 | i9);
        int i11 = ~i4;
        int i12 = (~(i8 | i11)) | i10 | (~(i9 | i11));
        int i13 = i11 | i10;
        int i14 = i3 + i6 + i2 + (105149790 * i5) + ((-719480883) * i);
        int i15 = i14 * i14;
        int i16 = (i3 * (-424837635)) + 281018368 + ((-424837635) * i6) + (1798143484 * i7) + (i12 * (-1798143484)) + ((-1798143484) * i13) + (2071986176 * i2) + ((-654311424) * i5) + (1702887424 * i) + ((-155189248) * i15);
        int i17 = (i3 * 910058005) + 1460508013 + (i6 * 910058005) + (i7 * (-484)) + (i12 * 484) + (i13 * 484) + (i2 * 910058489) + (i5 * (-759332242)) + (i * (-1121784475)) + (i15 * 1086324736);
        switch (i16 + (i17 * i17 * (-1925185536))) {
            case 1:
                return FlutterError(objArr);
            case 2:
                return IsEnabledMessageCompanion(objArr);
            case 3:
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
                int i18 = 2 % 2;
                int i19 = WakelockPlusApiCompanion + 83;
                Messages_gKt = i19 % 128;
                int i20 = i19 % 2;
                Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
                StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.ChangeLimitClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
                Unit unit = Unit.INSTANCE;
                int i21 = Messages_gKt + 77;
                WakelockPlusApiCompanion = i21 % 128;
                int i22 = i21 % 2;
                return unit;
            case 4:
                return ColorUtils(objArr);
            case 5:
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment2 = (StepInputTransferenceValueFragment) objArr[0];
                boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                int i23 = 2 % 2;
                int i24 = Messages_gKt + 73;
                WakelockPlusApiCompanion = i24 % 128;
                int i25 = i24 % 2;
                Unit unitColorUtilsCompanion = ColorUtilsCompanion(stepInputTransferenceValueFragment2, zBooleanValue);
                int i26 = Messages_gKt + 101;
                WakelockPlusApiCompanion = i26 % 128;
                int i27 = i26 % 2;
                return unitColorUtilsCompanion;
            case 6:
                return ColorUtilsCompanion(objArr);
            case 7:
                return WakelockPlusApi(objArr);
            case 8:
                return WakelockPlusApiCompanion(objArr);
            case 9:
                return ToggleMessageCompanion(objArr);
            case 10:
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment3 = (StepInputTransferenceValueFragment) objArr[0];
                Unit unit2 = (Unit) objArr[1];
                int i28 = 2 % 2;
                int i29 = WakelockPlusApiCompanion + 115;
                Messages_gKt = i29 % 128;
                int i30 = i29 % 2;
                int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
                Unit unit3 = (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment3, unit2}, 2110110929, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -2110110927);
                int i31 = WakelockPlusApiCompanion + 71;
                Messages_gKt = i31 % 128;
                int i32 = i31 % 2;
                return unit3;
            case 11:
                return ToggleMessage(objArr);
            case 12:
                return Messages_gKt(objArr);
            case 13:
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment4 = (StepInputTransferenceValueFragment) objArr[0];
                FinanceButtonState financeButtonState = (FinanceButtonState) objArr[1];
                int i33 = 2 % 2;
                int i34 = WakelockPlusApiCompanion + 63;
                Messages_gKt = i34 % 128;
                int i35 = i34 % 2;
                SomaLoadingButton somaLoadingButton = stepInputTransferenceValueFragment4.IsEnabledMessageCompanion().ColorUtils;
                somaLoadingButton.setText(stepInputTransferenceValueFragment4.getString(financeButtonState.FlutterError()));
                somaLoadingButton.setLoading(financeButtonState.ColorUtilsCompanion());
                somaLoadingButton.setEnabled(financeButtonState.IsEnabledMessageCompanion());
                int i36 = WakelockPlusApiCompanion + 99;
                Messages_gKt = i36 % 128;
                int i37 = i36 % 2;
                return null;
            case 14:
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment5 = (StepInputTransferenceValueFragment) objArr[0];
                int i38 = 2 % 2;
                int i39 = WakelockPlusApiCompanion + 117;
                Messages_gKt = i39 % 128;
                int i40 = i39 % 2;
                Unit unitICustomTabsServiceStubProxy = ICustomTabsServiceStubProxy(stepInputTransferenceValueFragment5);
                int i41 = Messages_gKt + 69;
                WakelockPlusApiCompanion = i41 % 128;
                int i42 = i41 % 2;
                return unitICustomTabsServiceStubProxy;
            case 15:
                return WakelockPlusApiCompanionExternalSyntheticLambda1(objArr);
            default:
                return IsEnabledMessage(objArr);
        }
    }

    public StepInputTransferenceValueFragment() {
        final StepInputTransferenceValueFragment stepInputTransferenceValueFragment = this;
        this.IsEnabledMessage = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StepInputTransferenceValueViewModel.class), stepInputTransferenceValueFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            private DaggerViewModelFactory ColorUtils() {
                int i = 2 % 2;
                int i2 = IsEnabledMessage + 41;
                ColorUtilsCompanion = i2 % 128;
                if (i2 % 2 == 0) {
                    return stepInputTransferenceValueFragment.getFactory();
                }
                stepInputTransferenceValueFragment.getFactory();
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 3;
                IsEnabledMessage = i2 % 128;
                if (i2 % 2 != 0) {
                    return ColorUtils();
                }
                ColorUtils();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ColorUtilsCompanion(warningBottomSheetVO);
        int i4 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, BusinessDayValidationVO businessDayValidationVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ColorUtilsCompanion(businessDayValidationVO);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 49 / 0;
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, InputValueVO inputValueVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 35;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.IsEnabledMessageCompanion(inputValueVO);
        if (i3 != 0) {
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 87;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, FinanceButtonState financeButtonState) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, financeButtonState}, 821617577, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -821617564);
        int i4 = Messages_gKt + 107;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.IsEnabledMessageCompanion(warningBottomSheetVO);
        int i4 = Messages_gKt + 29;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, OverdraftDataVO overdraftDataVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ColorUtilsCompanion(overdraftDataVO);
        if (i3 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 41;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ToggleMessageCompanion();
        int i4 = Messages_gKt + 87;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Pair pair) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.IsEnabledMessageCompanion((Pair<? extends WarningBottomSheetVO, Boolean>) pair);
        if (i3 != 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
            IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, warningBottomSheetVO}, 1847106073, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1847106072);
        } else {
            int iIsEnabledMessageCompanion2 = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
            IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, warningBottomSheetVO}, 1847106073, iIsEnabledMessageCompanion2, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1847106072);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ColorUtils(warningBottomSheetVO);
        int i4 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Calendar calendar) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        stepInputTransferenceValueFragment.ColorUtilsCompanion(calendar);
        int i4 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 67 / 0;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 15;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, navDirection}, -151287144, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 151287155);
        } else {
            int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
            IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, navDirection}, -151287144, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 151287155);
            int i3 = 18 / 0;
        }
    }

    public static final /* synthetic */ StepInputTransferenceValueViewModel WakelockPlusApiCompanioncodec2(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            stepInputTransferenceValueFragment.FlutterError();
            obj.hashCode();
            throw null;
        }
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModelFlutterError = stepInputTransferenceValueFragment.FlutterError();
        int i3 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return stepInputTransferenceValueViewModelFlutterError;
        }
        obj.hashCode();
        throw null;
    }

    static {
        int i = ToggleMessage + 1;
        ToggleMessageCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private final FragmentStepInputTransferenceValueBinding IsEnabledMessageCompanion() {
        FragmentInflaterViewBindingDelegate fragmentInflaterViewBindingDelegate;
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentInflaterViewBindingDelegate = this.ColorUtilsCompanion;
            stepInputTransferenceValueFragment = this;
            kProperty = FlutterError[1];
        } else {
            fragmentInflaterViewBindingDelegate = this.ColorUtilsCompanion;
            stepInputTransferenceValueFragment = this;
            kProperty = FlutterError[0];
        }
        FragmentStepInputTransferenceValueBinding fragmentStepInputTransferenceValueBinding = (FragmentStepInputTransferenceValueBinding) fragmentInflaterViewBindingDelegate.IsEnabledMessageCompanion(stepInputTransferenceValueFragment, kProperty);
        int i3 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return fragmentStepInputTransferenceValueBinding;
    }

    private final StepInputTransferenceValueViewModel FlutterError() {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment;
        KProperty<?> kProperty;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            stepInputTransferenceValueFragment = this;
            kProperty = FlutterError[1];
        } else {
            fragmentViewModelDelegate = this.IsEnabledMessage;
            stepInputTransferenceValueFragment = this;
            kProperty = FlutterError[1];
        }
        StepInputTransferenceValueViewModel stepInputTransferenceValueViewModel = (StepInputTransferenceValueViewModel) fragmentViewModelDelegate.FlutterError(stepInputTransferenceValueFragment, kProperty);
        int i3 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return stepInputTransferenceValueViewModel;
    }

    public final XPCalendarDialog getDatePicker() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        XPCalendarDialog xPCalendarDialog = this.datePicker;
        if (xPCalendarDialog != null) {
            return xPCalendarDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i3 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    public final Navigator getNavigator() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        Navigator navigator = this.navigator;
        if (navigator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i4 = i3 + 105;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return navigator;
        }
        throw null;
    }

    public final FlutterCrossingManager getFlutterCrossingManager() {
        int i = 2 % 2;
        FlutterCrossingManager flutterCrossingManager = this.flutterCrossingManager;
        if (flutterCrossingManager != null) {
            int i2 = Messages_gKt + 45;
            WakelockPlusApiCompanion = i2 % 128;
            int i3 = i2 % 2;
            return flutterCrossingManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("");
        int i4 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i4 % 128;
        Object obj = null;
        if (i4 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private final StepInputTransferenceValueFragment$retryClickListener$2$1 IsEnabledMessage() {
        StepInputTransferenceValueFragment$retryClickListener$2$1 stepInputTransferenceValueFragment$retryClickListener$2$1;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 47;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            stepInputTransferenceValueFragment$retryClickListener$2$1 = (StepInputTransferenceValueFragment$retryClickListener$2$1) this.FlutterError.getValue();
            int i3 = 64 / 0;
        } else {
            stepInputTransferenceValueFragment$retryClickListener$2$1 = (StepInputTransferenceValueFragment$retryClickListener$2$1) this.FlutterError.getValue();
        }
        int i4 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceValueFragment$retryClickListener$2$1;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$retryClickListener$2$1] */
    private static final StepInputTransferenceValueFragment$retryClickListener$2$1 ICustomTabsServiceDefault(final StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        ?? r1 = new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$retryClickListener$2$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 99;
                ColorUtilsCompanion = i3 % 128;
                if (i3 % 2 != 0) {
                    StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{StepInputTransferenceValueFragment.WakelockPlusApiCompanioncodec2(this.FlutterError), StepInputTransferenceValueIntent.RetryClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
                    int i4 = 12 / 0;
                } else {
                    StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{StepInputTransferenceValueFragment.WakelockPlusApiCompanioncodec2(this.FlutterError), StepInputTransferenceValueIntent.RetryClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
                }
                int i5 = ColorUtilsCompanion + 73;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 22 / 0;
                }
            }
        };
        int i2 = Messages_gKt + 111;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return r1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object ToggleMessageCompanion(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 15;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (StepInputTransferenceValueFragment$watchHandler$2$1) stepInputTransferenceValueFragment.ColorUtils.getValue();
        }
        int i3 = 42 / 0;
        return (StepInputTransferenceValueFragment$watchHandler$2$1) stepInputTransferenceValueFragment.ColorUtils.getValue();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$watchHandler$2$1] */
    private static final StepInputTransferenceValueFragment$watchHandler$2$1 IEngagementSignalsCallback(final StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        ?? r1 = new WatcherHandler() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$watchHandler$2$1
            private static int ColorUtilsCompanion = 1;
            private static int FlutterError;

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void ColorUtilsCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 9;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                WatcherHandler.DefaultImpls.IsEnabledMessage();
                if (i4 != 0) {
                    int i5 = 92 / 0;
                }
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final long IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 69;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                long jIsEnabledMessageCompanion = WatcherHandler.DefaultImpls.IsEnabledMessageCompanion();
                int i5 = ColorUtilsCompanion + 53;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return jIsEnabledMessageCompanion;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void FlutterError(SomaCurrencyEditText p0) {
                double dColorUtils;
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                StepInputTransferenceValueViewModel stepInputTransferenceValueViewModelWakelockPlusApiCompanioncodec2 = StepInputTransferenceValueFragment.WakelockPlusApiCompanioncodec2(this.IsEnabledMessageCompanion);
                NumberFormatterWatcher numberFormatterWatcher = p0.ColorUtilsCompanion;
                if (numberFormatterWatcher != null) {
                    dColorUtils = numberFormatterWatcher.ColorUtils(String.valueOf(numberFormatterWatcher.ColorUtilsCompanion.getText()));
                    int i3 = ColorUtilsCompanion + 77;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                } else {
                    dColorUtils = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                }
                StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueViewModelWakelockPlusApiCompanioncodec2, new StepInputTransferenceValueIntent.ValueChanged(dColorUtils)}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final WatcherHandler.Priority IsEnabledMessage() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                WatcherHandler.Priority.NORMAL normal = WatcherHandler.Priority.NORMAL.INSTANCE;
                int i5 = FlutterError + 93;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 81 / 0;
                }
                return normal;
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void IsEnabledMessageCompanion(SomaCurrencyEditText p0) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 47;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                if (i4 != 0) {
                    throw null;
                }
            }

            @Override // com.xpinc.soma.textfield.watcher.WatcherHandler
            public final void ColorUtils(String p0, SomaCurrencyEditText p1) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 99;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                Intrinsics.checkNotNullParameter(p1, "");
                if (i4 != 0) {
                    int i5 = 13 / 0;
                }
                int i6 = FlutterError + 61;
                ColorUtilsCompanion = i6 % 128;
                int i7 = i6 % 2;
            }
        };
        int i2 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    private final StepInputTransferenceValueFragment$calendarDialogListener$2$1 ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueFragment$calendarDialogListener$2$1 stepInputTransferenceValueFragment$calendarDialogListener$2$1 = (StepInputTransferenceValueFragment$calendarDialogListener$2$1) this.IsEnabledMessageCompanion.getValue();
        int i4 = WakelockPlusApiCompanion + 49;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return stepInputTransferenceValueFragment$calendarDialogListener$2$1;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$calendarDialogListener$2$1] */
    private static final StepInputTransferenceValueFragment$calendarDialogListener$2$1 ICustomTabsCallbackDefault(final StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        ?? r1 = new CalendarDialogListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$calendarDialogListener$2$1
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // br.com.xpinc.financecomponenents.calendar.CalendarDialogListener
            public final void ColorUtils(Date p0) {
                int i2 = 2 % 2;
                Intrinsics.checkNotNullParameter(p0, "");
                StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{StepInputTransferenceValueFragment.WakelockPlusApiCompanioncodec2(this.ColorUtilsCompanion), new StepInputTransferenceValueIntent.DateSelected(p0)}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
                int i3 = IsEnabledMessageCompanion + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
            }
        };
        int i2 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentStepInputTransferenceValueBinding fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion.ColorUtilsCompanion(FlutterError());
        fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion.setLifecycleOwner(getViewLifecycleOwner());
        SomaTransactions somaTransactions = fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion.WakelockPlusApiCompanion;
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        somaTransactions.IsEnabledMessage((StepInputTransferenceValueFragment$watchHandler$2$1) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this}, -301888889, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 301888898));
        View root = IsEnabledMessageCompanion().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i4 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return root;
        }
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 73;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
            IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this}, 74101420, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -74101416);
            WakelockPlusApiCompanioncodec2();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        int iIsEnabledMessageCompanion2 = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this}, 74101420, iIsEnabledMessageCompanion2, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -74101416);
        WakelockPlusApiCompanioncodec2();
        int i3 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            stepInputTransferenceValueFragment.WakelockPlusApiCompanion();
            Unit unit2 = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stepInputTransferenceValueFragment.WakelockPlusApiCompanion();
        Unit unit3 = Unit.INSTANCE;
        int i3 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 46 / 0;
        }
        return unit3;
    }

    private static /* synthetic */ Object WakelockPlusApi(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        Unit unit = (Unit) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 53;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stepInputTransferenceValueFragment.ToggleMessage();
        Unit unit2 = Unit.INSTANCE;
        int i4 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        Unit unit;
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        Unit unit2 = (Unit) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            Intrinsics.checkNotNullParameter(unit2, "");
            stepInputTransferenceValueFragment.WakelockPlusApiCompanionExternalSyntheticLambda0();
            unit = Unit.INSTANCE;
            int i3 = 93 / 0;
        } else {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            Intrinsics.checkNotNullParameter(unit2, "");
            stepInputTransferenceValueFragment.WakelockPlusApiCompanionExternalSyntheticLambda0();
            unit = Unit.INSTANCE;
        }
        int i4 = WakelockPlusApiCompanion + 125;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit Messages_gKt(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            stepInputTransferenceValueFragment.WakelockPlusApi();
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stepInputTransferenceValueFragment.WakelockPlusApi();
        int i3 = 86 / 0;
        return Unit.INSTANCE;
    }

    private final void WakelockPlusApiCompanioncodec2() {
        int i = 2 % 2;
        SingleLiveEvent<Calendar> singleLiveEventICustomTabsServiceDefault = FlutterError().ICustomTabsServiceDefault();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventICustomTabsServiceDefault.observe(viewLifecycleOwner, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$1(this)));
        SingleLiveEvent<Unit> singleLiveEventICustomTabsService_Parcel = FlutterError().ICustomTabsService_Parcel();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventICustomTabsService_Parcel.observe(viewLifecycleOwner2, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda8
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 109;
                FlutterError = i3 % 128;
                if (i3 % 2 == 0) {
                    StepInputTransferenceValueFragment.ColorUtils(this.IsEnabledMessage, (Unit) obj);
                    throw null;
                }
                Unit unitColorUtils = StepInputTransferenceValueFragment.ColorUtils(this.IsEnabledMessage, (Unit) obj);
                int i4 = FlutterError + 9;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        }));
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{FlutterError()}, -615851474, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), 615851482, d.g.ColorUtils());
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "");
        singleLiveEvent.observe(viewLifecycleOwner3, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$3(this)));
        SingleLiveEvent<Unit> singleLiveEventIEngagementSignalsCallbackDefault = FlutterError().IEngagementSignalsCallbackDefault();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "");
        singleLiveEventIEngagementSignalsCallbackDefault.observe(viewLifecycleOwner4, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda9
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 49;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StepInputTransferenceValueFragment.ColorUtilsCompanion(this.IsEnabledMessage, (Unit) obj);
                int i5 = ColorUtils + 105;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }));
        SingleLiveEvent<Unit> singleLiveEventIEngagementSignalsCallbackStub = FlutterError().IEngagementSignalsCallbackStub();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "");
        singleLiveEventIEngagementSignalsCallbackStub.observe(viewLifecycleOwner5, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda10
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 47;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    return (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this.ColorUtils, (Unit) obj}, -785560790, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 785560800);
                }
                int i4 = 43 / 0;
                return (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this.ColorUtils, (Unit) obj}, -785560790, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 785560800);
            }
        }));
        SingleLiveEvent singleLiveEvent2 = (SingleLiveEvent) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{FlutterError()}, 1901676017, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1901676005, d.g.ColorUtils());
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "");
        singleLiveEvent2.observe(viewLifecycleOwner6, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$6(this)));
        SingleLiveEvent<Unit> singleLiveEventICustomTabsServiceStub = FlutterError().ICustomTabsServiceStub();
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner7, "");
        singleLiveEventICustomTabsServiceStub.observe(viewLifecycleOwner7, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda12
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 71;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessageCompanion = StepInputTransferenceValueFragment.IsEnabledMessageCompanion(this.ColorUtils, (Unit) obj);
                int i5 = IsEnabledMessageCompanion + 101;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessageCompanion;
            }
        }));
        SingleLiveEvent<NavDirection> singleLiveEventIEngagementSignalsCallback = FlutterError().IEngagementSignalsCallback();
        LifecycleOwner viewLifecycleOwner8 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner8, "");
        singleLiveEventIEngagementSignalsCallback.observe(viewLifecycleOwner8, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$8(this)));
        SingleLiveEvent singleLiveEvent3 = (SingleLiveEvent) StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{FlutterError()}, 1786189037, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1786189033, d.g.ColorUtils());
        LifecycleOwner viewLifecycleOwner9 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner9, "");
        singleLiveEvent3.observe(viewLifecycleOwner9, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$9(this)));
        SingleLiveEvent<WarningBottomSheetVO> singleLiveEventIEngagementSignalsCallback_Parcel = FlutterError().IEngagementSignalsCallback_Parcel();
        LifecycleOwner viewLifecycleOwner10 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner10, "");
        singleLiveEventIEngagementSignalsCallback_Parcel.observe(viewLifecycleOwner10, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$10(this)));
        SingleLiveEvent<WarningBottomSheetVO> singleLiveEventIPostMessageService = FlutterError().IPostMessageService();
        LifecycleOwner viewLifecycleOwner11 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner11, "");
        singleLiveEventIPostMessageService.observe(viewLifecycleOwner11, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$11(this)));
        SingleLiveEvent<WarningBottomSheetVO> singleLiveEventIPostMessageServiceDefault = FlutterError().IPostMessageServiceDefault();
        LifecycleOwner viewLifecycleOwner12 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner12, "");
        singleLiveEventIPostMessageServiceDefault.observe(viewLifecycleOwner12, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$12(this)));
        SingleLiveEvent<FinanceButtonState> singleLiveEventICustomTabsService = FlutterError().ICustomTabsService();
        LifecycleOwner viewLifecycleOwner13 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner13, "");
        singleLiveEventICustomTabsService.observe(viewLifecycleOwner13, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$13(this)));
        SingleLiveEvent<InputValueVO> singleLiveEventIPostMessageServiceStub = FlutterError().IPostMessageServiceStub();
        LifecycleOwner viewLifecycleOwner14 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner14, "");
        singleLiveEventIPostMessageServiceStub.observe(viewLifecycleOwner14, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$14(this)));
        SingleLiveEvent<Pair<WarningBottomSheetVO, Boolean>> singleLiveEventIEngagementSignalsCallbackStubProxy = FlutterError().IEngagementSignalsCallbackStubProxy();
        LifecycleOwner viewLifecycleOwner15 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner15, "");
        singleLiveEventIEngagementSignalsCallbackStubProxy.observe(viewLifecycleOwner15, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$15(this)));
        SingleLiveEvent<OverdraftDataVO> singleLiveEventICustomTabsServiceStubProxy = FlutterError().ICustomTabsServiceStubProxy();
        LifecycleOwner viewLifecycleOwner16 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner16, "");
        singleLiveEventICustomTabsServiceStubProxy.observe(viewLifecycleOwner16, new StepInputTransferenceValueFragment$sam$androidx_lifecycle_Observer$0(new StepInputTransferenceValueFragment$setupObservers$16(this)));
        int i2 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private final void ColorUtilsCompanion(OverdraftDataVO p0) {
        int i;
        int i2 = 2 % 2;
        SomaXpInfoSheetView somaXpInfoSheetView = IsEnabledMessageCompanion().ToggleMessageCompanion;
        if (p0 != null) {
            if (!p0.getOverdraftIsActive()) {
                int i3 = Messages_gKt + 115;
                WakelockPlusApiCompanion = i3 % 128;
                int i4 = i3 % 2;
                i = 8;
            } else {
                i = 0;
            }
            somaXpInfoSheetView.setVisibility(i);
            somaXpInfoSheetView.setLabel(getString(R.string.INotificationSideChannelStub));
            somaXpInfoSheetView.setValue(FinanceCurrencyExtKt.IsEnabledMessage(p0.getOverdraftAvailable(), null, null, 3));
            int i5 = Messages_gKt + 85;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
    }

    private final void IsEnabledMessageCompanion(InputValueVO p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().ColorUtilsCompanion.setupOperationWindow(p0.getOperationWindow());
        IsEnabledMessageCompanion().WakelockPlusApiCompanion.setViewObject(p0.getInputTransaction());
        int i4 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final Unit ICustomTabsCallback_Parcel(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.ChangeLimitClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.ChangeLimitClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        int i3 = 89 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit ICustomTabsCallbackStubProxy(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.LimitsBottomSheet.AdjustValueClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.LimitsBottomSheet.AdjustValueClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtilsCompanion(WarningBottomSheetVO p0) {
        int i = 2 % 2;
        WarningBottomSheetDialogFragment.Companion companion = WarningBottomSheetDialogFragment.INSTANCE;
        WarningBottomSheetDialogFragment.Companion.ColorUtilsCompanion(p0, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda18
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 43;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StepInputTransferenceValueFragment.FlutterError(this.IsEnabledMessageCompanion);
                int i5 = FlutterError + 9;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda19
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 83;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this.ColorUtils}, -1712894448, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1712894448);
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }).show(getChildFragmentManager(), "WarningBottomSheetDialogFragment");
        int i2 = Messages_gKt + 1;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit CoroutineDebuggingKt(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.ChangeLimitClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 61;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ICustomTabsCallback(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 9;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.LimitsBottomSheet.RaiseValueLaterClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private final void IsEnabledMessageCompanion(WarningBottomSheetVO p0) {
        int i = 2 % 2;
        WarningBottomSheetDialogFragment.Companion companion = WarningBottomSheetDialogFragment.INSTANCE;
        WarningBottomSheetDialogFragment.Companion.ColorUtilsCompanion(p0, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda16
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 33;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                StepInputTransferenceValueFragment stepInputTransferenceValueFragment = this.ColorUtils;
                if (i4 == 0) {
                    return StepInputTransferenceValueFragment.WakelockPlusApiCompanion(stepInputTransferenceValueFragment);
                }
                StepInputTransferenceValueFragment.WakelockPlusApiCompanion(stepInputTransferenceValueFragment);
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda17
            private static int IsEnabledMessage = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 1;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitToggleMessageCompanion = StepInputTransferenceValueFragment.ToggleMessageCompanion(this.ColorUtils);
                int i5 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 52 / 0;
                }
                return unitToggleMessageCompanion;
            }
        }).show(getChildFragmentManager(), "WarningBottomSheetDialogFragment");
        int i2 = WakelockPlusApiCompanion + 19;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final Unit _BOUNDARY(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.LimitsBottomSheet.ChangeDateClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.LimitsBottomSheet.ChangeDateClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void ColorUtils(WarningBottomSheetVO p0) {
        int i = 2 % 2;
        WarningBottomSheetDialogFragment.Companion companion = WarningBottomSheetDialogFragment.INSTANCE;
        WarningBottomSheetDialogFragment.Companion.ColorUtilsCompanion(p0, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda20
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 35;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitArtificialStackFrames = StepInputTransferenceValueFragment.ArtificialStackFrames(this.IsEnabledMessageCompanion);
                int i5 = IsEnabledMessage + 105;
                FlutterError = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitArtificialStackFrames;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda1
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 29;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = StepInputTransferenceValueFragment.IsEnabledMessage(this.IsEnabledMessageCompanion);
                int i5 = FlutterError + 79;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        }).show(getChildFragmentManager(), "WarningBottomSheetDialogFragment");
        int i2 = Messages_gKt + 13;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
        }
    }

    private static final Unit IsEnabledMessage(boolean z, StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        if (z) {
            int i2 = WakelockPlusApiCompanion + 7;
            Messages_gKt = i2 % 128;
            if (i2 % 2 == 0) {
                StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.OverdraftBottomSheet.ContinueClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
                int i3 = 26 / 0;
            } else {
                StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.OverdraftBottomSheet.ContinueClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
            }
        } else {
            StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.OverdraftBottomSheet.DepositClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
            int i4 = WakelockPlusApiCompanion + 61;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 4;
            }
        }
        return Unit.INSTANCE;
    }

    private static /* synthetic */ Object Messages_gKt(Object[] objArr) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i3 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void IsEnabledMessageCompanion(Pair<? extends WarningBottomSheetVO, Boolean> p0) {
        int i = 2 % 2;
        WarningBottomSheetVO warningBottomSheetVOComponent1 = p0.component1();
        final boolean zBooleanValue = p0.component2().booleanValue();
        WarningBottomSheetDialogFragment.Companion companion = WarningBottomSheetDialogFragment.INSTANCE;
        WarningBottomSheetDialogFragment.Companion.ColorUtilsCompanion(warningBottomSheetVOComponent1, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 85;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitFlutterError = StepInputTransferenceValueFragment.FlutterError(zBooleanValue, this);
                int i5 = ColorUtils + 21;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 == 0) {
                    return unitFlutterError;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda11
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 69;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StepInputTransferenceValueFragment.ColorUtilsCompanion();
                int i5 = ColorUtils + 89;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtilsCompanion;
            }
        }).show(getChildFragmentManager(), "WarningBottomSheetDialogFragment");
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
    }

    private final void WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().ColorUtilsCompanion.ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        int i = 2 % 2;
        SomaTransactions somaTransactions = IsEnabledMessageCompanion().WakelockPlusApiCompanion;
        String string = getResources().getString(R.string.write);
        Intrinsics.checkNotNullExpressionValue(string, "");
        somaTransactions.setMessage(new SomaTransactionMessage(string, SomaTransactionMessageType.ColorUtils, 0L, 4, null));
        int i2 = WakelockPlusApiCompanion + 105;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
    }

    private static final Unit ICustomTabsService(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 23;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.DuplicityBottomSheet.CancelClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
            return Unit.INSTANCE;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.DuplicityBottomSheet.CancelClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        int i3 = 93 / 0;
        return Unit.INSTANCE;
    }

    private static final Unit ICustomTabsCallbackStub(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.DuplicityBottomSheet.ContinueAnywayClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 35;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        final StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        WarningBottomSheetVO warningBottomSheetVO = (WarningBottomSheetVO) objArr[1];
        int i = 2 % 2;
        WarningBottomSheetDialogFragment.Companion companion = WarningBottomSheetDialogFragment.INSTANCE;
        WarningBottomSheetDialogFragment.Companion.ColorUtilsCompanion(warningBottomSheetVO, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda2
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 1;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 == 0) {
                    return (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this.ColorUtilsCompanion}, 879354426, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -879354418);
                }
                int i4 = 67 / 0;
                return (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this.ColorUtilsCompanion}, 879354426, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -879354418);
            }
        }, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda3
            private static int ColorUtils = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                IsEnabledMessage = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessageCompanion}, -59586039, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 59586045);
                int i5 = ColorUtils + 27;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 68 / 0;
                }
                return unit;
            }
        }).show(stepInputTransferenceValueFragment.getChildFragmentManager(), "WarningBottomSheetDialogFragment");
        int i2 = Messages_gKt + 107;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        NavDirection navDirection = (NavDirection) objArr[1];
        int i = 2 % 2;
        Navigator navigator = stepInputTransferenceValueFragment.getNavigator();
        Context contextRequireContext = stepInputTransferenceValueFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        stepInputTransferenceValueFragment.startActivity(navigator.IsEnabledMessageCompanion(contextRequireContext, navDirection));
        if (navDirection instanceof ToDepositHubNavDirection) {
            int i2 = WakelockPlusApiCompanion + 75;
            Messages_gKt = i2 % 128;
            int i3 = i2 % 2;
            stepInputTransferenceValueFragment.requireActivity().finishAffinity();
        }
        int i4 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return null;
        }
        throw null;
    }

    private final void WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 101;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        FragmentKt.IsEnabledMessageCompanion(this).IsEnabledMessageCompanion(R.id.IsEnabledMessageCompanion, null, null);
        int i4 = WakelockPlusApiCompanion + 61;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private final void ToggleMessageCompanion() {
        Intent intentBuildIntent$default;
        FragmentActivity activity;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 115;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterCrossingManager flutterCrossingManager = getFlutterCrossingManager();
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
            intentBuildIntent$default = FlutterCrossingManager.DefaultImpls.buildIntent$default(flutterCrossingManager, contextRequireContext, "/finance/ted/transference", null, true, 95, null);
            activity = getActivity();
            if (activity == null) {
                return;
            }
        } else {
            FlutterCrossingManager flutterCrossingManager2 = getFlutterCrossingManager();
            Context contextRequireContext2 = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
            intentBuildIntent$default = FlutterCrossingManager.DefaultImpls.buildIntent$default(flutterCrossingManager2, contextRequireContext2, "/finance/ted/transference", null, false, 12, null);
            activity = getActivity();
            if (activity == null) {
                return;
            }
        }
        activity.startActivityForResult(intentBuildIntent$default, 4421);
        int i3 = WakelockPlusApiCompanion + 29;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
    }

    private final void ColorUtilsCompanion(BusinessDayValidationVO p0) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion().ColorUtilsCompanion.setupDate(p0.getDate());
            IsEnabledMessageCompanion().ColorUtilsCompanion.setupScheduleMessage(p0.getMessage());
        } else {
            IsEnabledMessageCompanion().ColorUtilsCompanion.setupDate(p0.getDate());
            IsEnabledMessageCompanion().ColorUtilsCompanion.setupScheduleMessage(p0.getMessage());
            throw null;
        }
    }

    private final void ToggleMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion().WakelockPlusApiCompanion.IsEnabledMessage();
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit ICustomTabsService_Parcel(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.GoToSummary.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApiCompanion + 29;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    private static final Unit ICustomTabsServiceStubProxy(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.CheckLimitClicked.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i4 = Messages_gKt + 65;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, boolean z) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), new StepInputTransferenceValueIntent.DateToggleChecked(z)}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApiCompanion + 35;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        int i = 2 % 2;
        FragmentStepInputTransferenceValueBinding fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion = stepInputTransferenceValueFragment.IsEnabledMessageCompanion();
        DebounceClickListener.Companion companion = DebounceClickListener.INSTANCE;
        SomaLoadingButton somaLoadingButton = fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(somaLoadingButton, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaLoadingButton, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda4
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit unitToggleMessage;
                int i2 = 2 % 2;
                int i3 = FlutterError + 87;
                IsEnabledMessageCompanion = i3 % 128;
                if (i3 % 2 == 0) {
                    unitToggleMessage = StepInputTransferenceValueFragment.ToggleMessage(this.IsEnabledMessage);
                    int i4 = 63 / 0;
                } else {
                    unitToggleMessage = StepInputTransferenceValueFragment.ToggleMessage(this.IsEnabledMessage);
                }
                int i5 = IsEnabledMessageCompanion + 25;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                return unitToggleMessage;
            }
        });
        fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion.FlutterError.setRetryClickListener(stepInputTransferenceValueFragment.IsEnabledMessage());
        DebounceClickListener.Companion companion2 = DebounceClickListener.INSTANCE;
        SomaCellItemView somaCellItemView = fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion.WakelockPlusApi;
        Intrinsics.checkNotNullExpressionValue(somaCellItemView, "");
        DebounceClickListener.Companion.IsEnabledMessage(somaCellItemView, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda5
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 91;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this.IsEnabledMessage}, 912995681, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -912995667);
                int i5 = ColorUtilsCompanion + 83;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unit;
            }
        });
        DateOptionView dateOptionView = fragmentStepInputTransferenceValueBindingIsEnabledMessageCompanion.ColorUtilsCompanion;
        dateOptionView.setOnCheckListener(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda6
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 105;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unit = (Unit) StepInputTransferenceValueFragment.IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this.FlutterError, Boolean.valueOf(((Boolean) obj).booleanValue())}, -1393175864, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1393175869);
                int i5 = ColorUtilsCompanion + 97;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        });
        dateOptionView.setOnDateSelectionClick(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.StepInputTransferenceValueFragment$$ExternalSyntheticLambda7
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 77;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitWakelockPlusApiCompanionExternalSyntheticLambda0 = StepInputTransferenceValueFragment.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessageCompanion + 119;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 42 / 0;
                }
                return unitWakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        });
        int i2 = Messages_gKt + 57;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object WakelockPlusApiCompanionExternalSyntheticLambda1(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 83;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
            StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.OpenDatePicker.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
            Unit unit = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepInputTransferenceValueFragment, "");
        StepInputTransferenceValueViewModel.IsEnabledMessage(new Object[]{stepInputTransferenceValueFragment.FlutterError(), StepInputTransferenceValueIntent.OpenDatePicker.INSTANCE}, 1665537314, d.g.ColorUtils(), d.g.ColorUtils(), d.g.ColorUtils(), -1665537305, d.g.ColorUtils());
        Unit unit2 = Unit.INSTANCE;
        int i3 = Messages_gKt + 103;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit2;
    }

    private final void ColorUtilsCompanion(Calendar p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            XPCalendarDialog datePicker = getDatePicker();
            datePicker.ColorUtilsCompanion(ColorUtils());
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "");
            XPCalendarDialog.IsEnabledMessage(datePicker, childFragmentManager, p0.getMinDate(), p0.getSelectedDate());
            int i3 = 55 / 0;
        } else {
            XPCalendarDialog datePicker2 = getDatePicker();
            datePicker2.ColorUtilsCompanion(ColorUtils());
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "");
            XPCalendarDialog.IsEnabledMessage(datePicker2, childFragmentManager2, p0.getMinDate(), p0.getSelectedDate());
        }
        int i4 = Messages_gKt + 29;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 11 / 0;
        }
    }

    private static /* synthetic */ Object WakelockPlusApiCompanion(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 11;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsService(stepInputTransferenceValueFragment);
            throw null;
        }
        Unit unitICustomTabsService = ICustomTabsService(stepInputTransferenceValueFragment);
        int i3 = Messages_gKt + 89;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return unitICustomTabsService;
        }
        throw null;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 51;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStub = ICustomTabsCallbackStub(stepInputTransferenceValueFragment);
        if (i3 != 0) {
            int i4 = 17 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 53;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return unitICustomTabsCallbackStub;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        StepInputTransferenceValueFragment stepInputTransferenceValueFragment = (StepInputTransferenceValueFragment) objArr[0];
        int i = 2 % 2;
        int i2 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallbackStubProxy = ICustomTabsCallbackStubProxy(stepInputTransferenceValueFragment);
        int i4 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 69 / 0;
        }
        return unitICustomTabsCallbackStubProxy;
    }

    public final void setNavigator(Navigator navigator) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(navigator, "");
        this.navigator = navigator;
        int i4 = Messages_gKt + 43;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final void setFlutterCrossingManager(FlutterCrossingManager flutterCrossingManager) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(flutterCrossingManager, "");
        this.flutterCrossingManager = flutterCrossingManager;
        int i4 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
    }

    public final void setDatePicker(XPCalendarDialog xPCalendarDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(xPCalendarDialog, "");
        this.datePicker = xPCalendarDialog;
        if (i3 == 0) {
            int i4 = 29 / 0;
        }
        int i5 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private static final Unit WakelockPlusApi(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, unit}, 2110110929, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -2110110927);
    }

    private static final Unit WakelockPlusApiCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, unit}, -2050691956, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 2050691963);
    }

    private static final Unit ICustomTabsServiceStub(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment}, 915860641, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -915860626);
    }

    private final void ArtificialStackFrames() {
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this}, 74101420, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -74101416);
    }

    private final void IsEnabledMessage(WarningBottomSheetVO p0) {
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this, p0}, 1847106073, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -1847106072);
    }

    private static final Unit WakelockPlusApiCompanionExternalSyntheticLambda1() {
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion2, new Object[0], -1064229212, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion3, 1064229224);
    }

    private static final Unit _CREATION(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment}, -943962003, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 943962006);
    }

    private final void IsEnabledMessageCompanion(NavDirection p0) {
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this, p0}, -151287144, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 151287155);
    }

    private final void FlutterError(FinanceButtonState p0) {
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this, p0}, 821617577, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -821617564);
    }

    private final StepInputTransferenceValueFragment$watchHandler$2$1 Messages_gKt() {
        return (StepInputTransferenceValueFragment$watchHandler$2$1) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{this}, -301888889, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 301888898);
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda1(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment}, -1712894448, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1712894448);
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanionExternalSyntheticLambda0(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 1;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment}, 915860641, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -915860626);
        }
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ StepInputTransferenceValueFragment$calendarDialogListener$2$1 WakelockPlusApiCodec(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            ICustomTabsCallbackDefault(stepInputTransferenceValueFragment);
            obj.hashCode();
            throw null;
        }
        StepInputTransferenceValueFragment$calendarDialogListener$2$1 stepInputTransferenceValueFragment$calendarDialogListener$2$1ICustomTabsCallbackDefault = ICustomTabsCallbackDefault(stepInputTransferenceValueFragment);
        int i3 = WakelockPlusApiCompanion + 81;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return stepInputTransferenceValueFragment$calendarDialogListener$2$1ICustomTabsCallbackDefault;
        }
        throw null;
    }

    public static /* synthetic */ Unit ArtificialStackFrames(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 125;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        Object[] objArr = new Object[1];
        if (i2 % 2 != 0) {
            objArr[0] = stepInputTransferenceValueFragment;
            int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
            obj.hashCode();
            throw null;
        }
        objArr[0] = stepInputTransferenceValueFragment;
        int iIsEnabledMessageCompanion2 = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        Unit unit = (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), objArr, -943962003, iIsEnabledMessageCompanion2, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 943962006);
        int i3 = WakelockPlusApiCompanion + 7;
        Messages_gKt = i3 % 128;
        if (i3 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ StepInputTransferenceValueFragment$retryClickListener$2$1 Messages_gKt(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueFragment$retryClickListener$2$1 stepInputTransferenceValueFragment$retryClickListener$2$1ICustomTabsServiceDefault = ICustomTabsServiceDefault(stepInputTransferenceValueFragment);
        int i4 = WakelockPlusApiCompanion + 107;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceValueFragment$retryClickListener$2$1ICustomTabsServiceDefault;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 11;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stepInputTransferenceValueFragment, unit);
        int i4 = Messages_gKt + 41;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }

    public static /* synthetic */ Unit WakelockPlusApi(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment}, -59586039, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 59586045);
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, boolean z) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, Boolean.valueOf(z)}, -1393175864, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 1393175869);
    }

    public static /* synthetic */ Unit FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, unit}, -785560790, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 785560800);
    }

    public static /* synthetic */ Unit ToggleMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 69;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            ICustomTabsService_Parcel(stepInputTransferenceValueFragment);
            throw null;
        }
        Unit unitICustomTabsService_Parcel = ICustomTabsService_Parcel(stepInputTransferenceValueFragment);
        int i3 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitICustomTabsService_Parcel;
    }

    public static /* synthetic */ Unit FlutterError(boolean z, StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 23;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(z, stepInputTransferenceValueFragment);
        int i4 = WakelockPlusApiCompanion + 39;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit WakelockPlusApiCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitCoroutineDebuggingKt = CoroutineDebuggingKt(stepInputTransferenceValueFragment);
        int i4 = WakelockPlusApiCompanion + 113;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unitCoroutineDebuggingKt;
        }
        throw null;
    }

    public static /* synthetic */ Unit ToggleMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 55;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitICustomTabsCallback = ICustomTabsCallback(stepInputTransferenceValueFragment);
        int i4 = Messages_gKt + 7;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitICustomTabsCallback;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object[] objArr = new Object[0];
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion2 = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion3 = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        int iIsEnabledMessageCompanion4 = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        if (i3 == 0) {
            return (Unit) IsEnabledMessage(iIsEnabledMessageCompanion4, iIsEnabledMessageCompanion2, objArr, -1064229212, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion3, 1064229224);
        }
        int i4 = 0 / 0;
        return (Unit) IsEnabledMessage(iIsEnabledMessageCompanion4, iIsEnabledMessageCompanion2, objArr, -1064229212, iIsEnabledMessageCompanion, iIsEnabledMessageCompanion3, 1064229224);
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 103;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepInputTransferenceValueFragment, unit);
        int i4 = WakelockPlusApiCompanion + 33;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 57;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion();
        Unit unit2 = (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment, unit}, -2050691956, iIsEnabledMessageCompanion, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), 2050691963);
        int i4 = Messages_gKt + 7;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    public static /* synthetic */ Unit FlutterError(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 75;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ICustomTabsCallback_Parcel(stepInputTransferenceValueFragment);
        }
        ICustomTabsCallback_Parcel(stepInputTransferenceValueFragment);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment}, 912995681, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -912995667);
    }

    public static /* synthetic */ Unit IsEnabledMessage(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 63;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unit_BOUNDARY = _BOUNDARY(stepInputTransferenceValueFragment);
        if (i3 != 0) {
            int i4 = 69 / 0;
        }
        return unit_BOUNDARY;
    }

    public static /* synthetic */ StepInputTransferenceValueFragment$watchHandler$2$1 IsEnabledMessageCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        StepInputTransferenceValueFragment$watchHandler$2$1 stepInputTransferenceValueFragment$watchHandler$2$1IEngagementSignalsCallback = IEngagementSignalsCallback(stepInputTransferenceValueFragment);
        int i4 = WakelockPlusApiCompanion + 59;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return stepInputTransferenceValueFragment$watchHandler$2$1IEngagementSignalsCallback;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepInputTransferenceValueFragment stepInputTransferenceValueFragment) {
        return (Unit) IsEnabledMessage(DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), new Object[]{stepInputTransferenceValueFragment}, 879354426, DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), DaggerAppComponent.ShoppingCartActivitySubcomponentImpl.PushOrderFragmentSubcomponentFactoryIA.IsEnabledMessageCompanion(), -879354418);
    }
}
