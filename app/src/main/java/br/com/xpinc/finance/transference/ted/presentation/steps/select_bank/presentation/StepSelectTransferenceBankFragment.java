package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwner;
import androidx.view.fragment.FragmentKt;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.WarningBottomSheetDialogFragment;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.ted.databinding.FragmentStepSelectTransferenceBankBinding;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankOption;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.adapter.BankListAdapter;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.model.StepSelectTransferenceBankIntent;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.model.StepSelectTransferenceBankNavigation;
import br.com.xpinc.financecomponenents.divider.DividerItemDecoration;
import br.com.xpinc.financecomponenents.handler.IPixIntentHandler;
import br.com.xpinc.mobile.commons.base.BaseMvvmFragment;
import br.com.xpinc.mobile.commons.base.DaggerViewModelFactory;
import br.com.xpinc.mobile.commons.base.FragmentViewModelDelegate;
import br.com.xpinc.mobile.commons.livedata.SingleLiveEvent;
import br.com.xpinc.mobile.commons.mvp.R;
import br.com.xpinc.mobile.filters.simple.SomaXpSimpleFilterResultVO;
import br.com.xpinc.mobile.soma.error.SomaXpErrorView;
import com.google.android.play.core.integrity.f;
import com.xpinc.soma.typography.SomaTextView;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0017\u0010\u0003J\u001d\u0010\u001a\u001a\u00020\r2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001a\u0010\u001dJ\u0017\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001a\u0010\u001fR\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0087.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0016\u0010\u0016\u001a\u00020'8\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b(\u0010)R\u001d\u0010\u0017\u001a\u00020*8C@BX\u0083\u008c\u0002¢\u0006\f\n\u0004\b\u0016\u0010+\u001a\u0004\b\u001a\u0010,R\u001b\u0010\u0014\u001a\u00020-8CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010.\u001a\u0004\b\u0014\u0010/R\u001b\u0010\u001a\u001a\u0002008CX\u0083\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010.\u001a\u0004\b(\u00101"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankFragment;", "Lbr/com/xpinc/mobile/commons/base/BaseMvvmFragment;", "<init>", "()V", "Landroid/view/LayoutInflater;", "p0", "Landroid/view/ViewGroup;", "p1", "Landroid/os/Bundle;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "WakelockPlusApi", "ToggleMessageCompanion", "Messages_gKt", "", "IsEnabledMessageCompanion", "(I)V", "ColorUtilsCompanion", "ColorUtils", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "IsEnabledMessage", "(Ljava/util/List;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/model/StepSelectTransferenceBankNavigation;)V", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "(Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;)V", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "pixIntentHandler", "Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "getPixIntentHandler", "()Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;", "setPixIntentHandler", "(Lbr/com/xpinc/financecomponenents/handler/IPixIntentHandler;)V", "Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepSelectTransferenceBankBinding;", "FlutterError", "Lbr/com/xpinc/finance/transference/ted/databinding/FragmentStepSelectTransferenceBankBinding;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankViewModel;", "Lbr/com/xpinc/mobile/commons/base/FragmentViewModelDelegate;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankViewModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/BankListAdapter;", "Lkotlin/Lazy;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/adapter/BankListAdapter;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankFragment$retryClickListener$2$1;", "()Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankFragment$retryClickListener$2$1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepSelectTransferenceBankFragment extends BaseMvvmFragment {
    static final /* synthetic */ KProperty<Object>[] IsEnabledMessageCompanion = {Reflection.mutableProperty1(new MutablePropertyReference1Impl(StepSelectTransferenceBankFragment.class, "vm", "getVm()Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/presentation/StepSelectTransferenceBankViewModel;", 0))};
    private static int Messages_gKt = 1;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final FragmentViewModelDelegate ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private FragmentStepSelectTransferenceBankBinding ColorUtilsCompanion;

    @Inject
    public IPixIntentHandler pixIntentHandler;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Lazy IsEnabledMessageCompanion = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda6
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            BankListAdapter bankListAdapterIsEnabledMessage;
            int i = 2 % 2;
            int i2 = ColorUtils + 35;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                bankListAdapterIsEnabledMessage = StepSelectTransferenceBankFragment.IsEnabledMessage(this.IsEnabledMessage);
                int i3 = 5 / 0;
            } else {
                bankListAdapterIsEnabledMessage = StepSelectTransferenceBankFragment.IsEnabledMessage(this.IsEnabledMessage);
            }
            int i4 = ColorUtils + 15;
            ColorUtilsCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                return bankListAdapterIsEnabledMessage;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    });

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Lazy IsEnabledMessage = LazyKt.lazy(new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda7
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            int i = 2 % 2;
            int i2 = FlutterError + 99;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            StepSelectTransferenceBankFragment$retryClickListener$2$1 stepSelectTransferenceBankFragment$retryClickListener$2$1FlutterError = StepSelectTransferenceBankFragment.FlutterError(this.ColorUtilsCompanion);
            int i4 = IsEnabledMessageCompanion + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return stepSelectTransferenceBankFragment$retryClickListener$2$1FlutterError;
        }
    });

    public static /* synthetic */ Object IsEnabledMessage(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~(i5 | i);
        int i8 = i3 | i7;
        int i9 = (~(i | (~i3))) | i5;
        int i10 = i5 + i3 + i4 + ((-1932811043) * i6) + (1521317780 * i2);
        int i11 = i10 * i10;
        int i12 = ((i5 * (-919556932)) - 154402816) + ((-919556932) * i3) + ((-1121407813) * i7) + (i8 * 1121407813) + (1121407813 * i9) + (201850880 * i4) + ((-2098724864) * i6) + ((-1398800384) * i2) + ((-1444151296) * i11);
        int i13 = (i5 * 1794637580) + 2133191799 + (i3 * 1794637580) + (i7 * (-161)) + (i8 * 161) + (i9 * 161) + (i4 * 1794637741) + (i6 * (-1844343719)) + (i2 * (-1188939004)) + (i11 * (-394526720));
        switch (i12 + (i13 * i13 * 821297152)) {
            case 1:
                return IsEnabledMessageCompanion(objArr);
            case 2:
                return ColorUtilsCompanion(objArr);
            case 3:
                return FlutterError(objArr);
            case 4:
                return ColorUtils(objArr);
            case 5:
                return IsEnabledMessage(objArr);
            case 6:
                return ToggleMessage(objArr);
            default:
                StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment = (StepSelectTransferenceBankFragment) objArr[0];
                int i14 = 2 % 2;
                int i15 = WakelockPlusApi + 15;
                ToggleMessage = i15 % 128;
                int i16 = i15 % 2;
                StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = (StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{stepSelectTransferenceBankFragment}, R.id.ColorUtils());
                int i17 = WakelockPlusApi + 41;
                ToggleMessage = i17 % 128;
                int i18 = i17 % 2;
                return stepSelectTransferenceBankViewModel;
        }
    }

    public StepSelectTransferenceBankFragment() {
        final StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment = this;
        this.ColorUtils = new FragmentViewModelDelegate(Reflection.getOrCreateKotlinClass(StepSelectTransferenceBankViewModel.class), stepSelectTransferenceBankFragment, new Function0<DaggerViewModelFactory>() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$special$$inlined$appViewModel$1
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            private DaggerViewModelFactory ColorUtilsCompanion() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 125;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory factory = stepSelectTransferenceBankFragment.getFactory();
                int i4 = IsEnabledMessageCompanion + 49;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return factory;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ DaggerViewModelFactory invoke() {
                int i = 2 % 2;
                int i2 = ColorUtilsCompanion + 121;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                DaggerViewModelFactory daggerViewModelFactoryColorUtilsCompanion = ColorUtilsCompanion();
                if (i3 == 0) {
                    int i4 = 45 / 0;
                }
                return daggerViewModelFactoryColorUtilsCompanion;
            }
        });
    }

    public static final /* synthetic */ void ColorUtils(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, int i) {
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 29;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        stepSelectTransferenceBankFragment.IsEnabledMessageCompanion(i);
        if (i4 == 0) {
            int i5 = 21 / 0;
        }
    }

    public static final /* synthetic */ void ColorUtils(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, List list) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        stepSelectTransferenceBankFragment.IsEnabledMessage((List<? extends BankListable>) list);
        int i4 = ToggleMessage + 73;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment = (StepSelectTransferenceBankFragment) objArr[0];
        StepSelectTransferenceBankNavigation stepSelectTransferenceBankNavigation = (StepSelectTransferenceBankNavigation) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1368184664, R.id.ColorUtils(), -1368184658, new Object[]{stepSelectTransferenceBankFragment, stepSelectTransferenceBankNavigation}, R.id.ColorUtils());
            int i3 = 44 / 0;
        } else {
            IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1368184664, R.id.ColorUtils(), -1368184658, new Object[]{stepSelectTransferenceBankFragment, stepSelectTransferenceBankNavigation}, R.id.ColorUtils());
        }
        int i4 = WakelockPlusApi + 101;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public static final /* synthetic */ void IsEnabledMessage(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, WarningBottomSheetVO warningBottomSheetVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        stepSelectTransferenceBankFragment.IsEnabledMessage(warningBottomSheetVO);
        if (i3 != 0) {
            throw null;
        }
    }

    public final IPixIntentHandler getPixIntentHandler() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 101;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        IPixIntentHandler iPixIntentHandler = this.pixIntentHandler;
        if (iPixIntentHandler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i2 + 99;
        int i6 = i5 % 128;
        WakelockPlusApi = i6;
        int i7 = i5 % 2;
        int i8 = i6 + 103;
        ToggleMessage = i8 % 128;
        if (i8 % 2 != 0) {
            int i9 = 5 / 0;
        }
        return iPixIntentHandler;
    }

    static {
        int i = ToggleMessageCompanion + 95;
        Messages_gKt = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FragmentViewModelDelegate fragmentViewModelDelegate;
        StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment;
        KProperty<?> kProperty;
        StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment2 = (StepSelectTransferenceBankFragment) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 31;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            fragmentViewModelDelegate = stepSelectTransferenceBankFragment2.ColorUtils;
            stepSelectTransferenceBankFragment = stepSelectTransferenceBankFragment2;
            kProperty = IsEnabledMessageCompanion[0];
        } else {
            fragmentViewModelDelegate = stepSelectTransferenceBankFragment2.ColorUtils;
            stepSelectTransferenceBankFragment = stepSelectTransferenceBankFragment2;
            kProperty = IsEnabledMessageCompanion[0];
        }
        StepSelectTransferenceBankViewModel stepSelectTransferenceBankViewModel = (StepSelectTransferenceBankViewModel) fragmentViewModelDelegate.FlutterError(stepSelectTransferenceBankFragment, kProperty);
        int i3 = ToggleMessage + 21;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return stepSelectTransferenceBankViewModel;
    }

    private final BankListAdapter IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 5;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        BankListAdapter bankListAdapter = (BankListAdapter) this.IsEnabledMessageCompanion.getValue();
        int i3 = ToggleMessage + 49;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 83 / 0;
        }
        return bankListAdapter;
    }

    private static final BankListAdapter WakelockPlusApi(final StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
        BankListAdapter bankListAdapter = new BankListAdapter(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda5
            private static int FlutterError = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 77;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment2 = this.IsEnabledMessage;
                BankOption bankOption = (BankOption) obj;
                if (i4 != 0) {
                    return StepSelectTransferenceBankFragment.FlutterError(stepSelectTransferenceBankFragment2, bankOption);
                }
                Unit unitFlutterError = StepSelectTransferenceBankFragment.FlutterError(stepSelectTransferenceBankFragment2, bankOption);
                int i5 = 38 / 0;
                return unitFlutterError;
            }
        });
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return bankListAdapter;
    }

    private static final Unit IsEnabledMessageCompanion(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, BankOption bankOption) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
        Intrinsics.checkNotNullParameter(bankOption, "");
        ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{stepSelectTransferenceBankFragment}, R.id.ColorUtils())).IsEnabledMessage(new StepSelectTransferenceBankIntent.BankSelected(bankOption));
        Unit unit = Unit.INSTANCE;
        int i2 = WakelockPlusApi + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return unit;
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment = (StepSelectTransferenceBankFragment) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessage + 97;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        StepSelectTransferenceBankFragment$retryClickListener$2$1 stepSelectTransferenceBankFragment$retryClickListener$2$1 = (StepSelectTransferenceBankFragment$retryClickListener$2$1) stepSelectTransferenceBankFragment.IsEnabledMessage.getValue();
        int i4 = ToggleMessage + 39;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return stepSelectTransferenceBankFragment$retryClickListener$2$1;
        }
        throw null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$retryClickListener$2$1] */
    private static final StepSelectTransferenceBankFragment$retryClickListener$2$1 ToggleMessageCompanion(final StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
        ?? r1 = new SomaXpErrorView.RetryClickListener() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$retryClickListener$2$1
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessage;

            @Override // br.com.xpinc.mobile.soma.error.SomaXpErrorView.RetryClickListener
            public final void IsEnabledMessageCompanion() {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 27;
                IsEnabledMessage = i3 % 128;
                if (i3 % 2 != 0) {
                    ((StepSelectTransferenceBankViewModel) StepSelectTransferenceBankFragment.IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), -383632413, R.id.ColorUtils(), 383632413, new Object[]{this.FlutterError}, R.id.ColorUtils())).IsEnabledMessage(StepSelectTransferenceBankIntent.RetryClicked.INSTANCE);
                    int i4 = 73 / 0;
                } else {
                    ((StepSelectTransferenceBankViewModel) StepSelectTransferenceBankFragment.IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), -383632413, R.id.ColorUtils(), 383632413, new Object[]{this.FlutterError}, R.id.ColorUtils())).IsEnabledMessage(StepSelectTransferenceBankIntent.RetryClicked.INSTANCE);
                }
                int i5 = ColorUtilsCompanion + 29;
                IsEnabledMessage = i5 % 128;
                int i6 = i5 % 2;
            }
        };
        int i2 = ToggleMessage + 59;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        return r1;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding = (FragmentStepSelectTransferenceBankBinding) DataBindingUtil.inflate(p0, br.com.xpinc.finance.transference.ted.R.layout.ColorUtilsCompanion, p1, false);
        fragmentStepSelectTransferenceBankBinding.FlutterError((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{this}, R.id.ColorUtils()));
        fragmentStepSelectTransferenceBankBinding.setLifecycleOwner(getViewLifecycleOwner());
        this.ColorUtilsCompanion = fragmentStepSelectTransferenceBankBinding;
        IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), -970280931, R.id.ColorUtils(), 970280935, new Object[]{this}, R.id.ColorUtils());
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding2 = this.ColorUtilsCompanion;
        if (fragmentStepSelectTransferenceBankBinding2 == null) {
            int i4 = WakelockPlusApi + 61;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            Object obj = null;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i5 != 0) {
                obj.hashCode();
                throw null;
            }
            fragmentStepSelectTransferenceBankBinding2 = null;
        }
        View root = fragmentStepSelectTransferenceBankBinding2.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "");
        int i6 = ToggleMessage + 81;
        WakelockPlusApi = i6 % 128;
        int i7 = i6 % 2;
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 41;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            super.onViewCreated(p0, p1);
            Messages_gKt();
            ToggleMessageCompanion();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        Messages_gKt();
        ToggleMessageCompanion();
        int i3 = ToggleMessage + 29;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment = (StepSelectTransferenceBankFragment) objArr[0];
        int i = 2 % 2;
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding = stepSelectTransferenceBankFragment.ColorUtilsCompanion;
        if (fragmentStepSelectTransferenceBankBinding == null) {
            int i2 = WakelockPlusApi + 75;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStepSelectTransferenceBankBinding = null;
        }
        RecyclerView recyclerView = fragmentStepSelectTransferenceBankBinding.WakelockPlusApi;
        recyclerView.setAdapter(stepSelectTransferenceBankFragment.IsEnabledMessageCompanion());
        Context contextRequireContext = stepSelectTransferenceBankFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        recyclerView.addItemDecoration(new DividerItemDecoration(contextRequireContext, br.com.xpinc.finance.transference.ted.R.drawable.ColorUtils, new Function3() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda8
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int i4 = 2 % 2;
                int i5 = ColorUtilsCompanion + 61;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                Unit unitFlutterError = StepSelectTransferenceBankFragment.FlutterError((DividerItemDecoration) obj, (View) obj2);
                int i7 = ColorUtilsCompanion + 117;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return unitFlutterError;
            }
        }));
        int i4 = ToggleMessage + 47;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final Unit ColorUtilsCompanion(DividerItemDecoration dividerItemDecoration, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 55;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(dividerItemDecoration, "");
        Intrinsics.checkNotNullParameter(view, "");
        dividerItemDecoration.ColorUtilsCompanion(!(view instanceof SomaTextView));
        Unit unit = Unit.INSTANCE;
        int i4 = WakelockPlusApi + 105;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
        Intrinsics.checkNotNullParameter(somaXpSimpleFilterResultVO, "");
        ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{stepSelectTransferenceBankFragment}, R.id.ColorUtils())).IsEnabledMessage(new StepSelectTransferenceBankIntent.FilterResultSelected(somaXpSimpleFilterResultVO));
        Unit unit = Unit.INSTANCE;
        int i2 = ToggleMessage + 121;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 24 / 0;
        }
        return unit;
    }

    private final void ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 13;
        ToggleMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding = this.ColorUtilsCompanion;
        if (fragmentStepSelectTransferenceBankBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStepSelectTransferenceBankBinding = null;
        }
        fragmentStepSelectTransferenceBankBinding.ColorUtilsCompanion.setOnFilterChanged(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 17;
                IsEnabledMessageCompanion = i4 % 128;
                int i5 = i4 % 2;
                Unit unitFlutterError = StepSelectTransferenceBankFragment.FlutterError(this.FlutterError, (SomaXpSimpleFilterResultVO) obj2);
                int i6 = ColorUtilsCompanion + 71;
                IsEnabledMessageCompanion = i6 % 128;
                if (i6 % 2 == 0) {
                    int i7 = 23 / 0;
                }
                return unitFlutterError;
            }
        });
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding2 = this.ColorUtilsCompanion;
        if (fragmentStepSelectTransferenceBankBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            fragmentStepSelectTransferenceBankBinding2 = null;
        }
        fragmentStepSelectTransferenceBankBinding2.ColorUtils.setRetryClickListener((StepSelectTransferenceBankFragment$retryClickListener$2$1) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 8873795, R.id.ColorUtils(), -8873792, new Object[]{this}, R.id.ColorUtils()));
        int i3 = ToggleMessage + 7;
        WakelockPlusApi = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 79;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
            Intrinsics.checkNotNullParameter(unit, "");
            IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 494582386, R.id.ColorUtils(), -494582385, new Object[]{stepSelectTransferenceBankFragment}, R.id.ColorUtils());
            Unit unit2 = Unit.INSTANCE;
            throw null;
        }
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 494582386, R.id.ColorUtils(), -494582385, new Object[]{stepSelectTransferenceBankFragment}, R.id.ColorUtils());
        Unit unit3 = Unit.INSTANCE;
        int i3 = ToggleMessage + 47;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return unit3;
    }

    private static final Unit IsEnabledMessageCompanion(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
        Intrinsics.checkNotNullParameter(unit, "");
        stepSelectTransferenceBankFragment.ColorUtils();
        Unit unit2 = Unit.INSTANCE;
        int i4 = ToggleMessage + 61;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 63 / 0;
        }
        return unit2;
    }

    private final void Messages_gKt() {
        int i = 2 % 2;
        SingleLiveEvent<StepSelectTransferenceBankNavigation> singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0 = ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{this}, R.id.ColorUtils())).WakelockPlusApiCompanionExternalSyntheticLambda0();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "");
        singleLiveEventWakelockPlusApiCompanionExternalSyntheticLambda0.observe(viewLifecycleOwner, new StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0(new StepSelectTransferenceBankFragment$setupObservers$1(this)));
        ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{this}, R.id.ColorUtils())).WakelockPlusApi().observe(getViewLifecycleOwner(), new StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0(new StepSelectTransferenceBankFragment$setupObservers$2(this)));
        SingleLiveEvent<Unit> singleLiveEventArtificialStackFrames = ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{this}, R.id.ColorUtils())).ArtificialStackFrames();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "");
        singleLiveEventArtificialStackFrames.observe(viewLifecycleOwner2, new StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda3
            private static int FlutterError = 0;
            private static int IsEnabledMessageCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessageCompanion + 75;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtils = StepSelectTransferenceBankFragment.ColorUtils(this.ColorUtilsCompanion, (Unit) obj);
                int i5 = FlutterError + 53;
                IsEnabledMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                return unitColorUtils;
            }
        }));
        SingleLiveEvent<Unit> singleLiveEventWakelockPlusApiCompanioncodec2 = ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{this}, R.id.ColorUtils())).WakelockPlusApiCompanioncodec2();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "");
        singleLiveEventWakelockPlusApiCompanioncodec2.observe(viewLifecycleOwner3, new StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda4
            private static int ColorUtilsCompanion = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = FlutterError + 85;
                ColorUtilsCompanion = i3 % 128;
                Object obj2 = null;
                if (i3 % 2 != 0) {
                    StepSelectTransferenceBankFragment.ColorUtilsCompanion(this.ColorUtils, (Unit) obj);
                    throw null;
                }
                Unit unitColorUtilsCompanion = StepSelectTransferenceBankFragment.ColorUtilsCompanion(this.ColorUtils, (Unit) obj);
                int i4 = ColorUtilsCompanion + 47;
                FlutterError = i4 % 128;
                if (i4 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                obj2.hashCode();
                throw null;
            }
        }));
        ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{this}, R.id.ColorUtils())).WakelockPlusApiCompanion().observe(getViewLifecycleOwner(), new StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0(new StepSelectTransferenceBankFragment$setupObservers$5(this)));
        SingleLiveEvent singleLiveEvent = (SingleLiveEvent) StepSelectTransferenceBankViewModel.IsEnabledMessageCompanion(f.FlutterError(), f.FlutterError(), f.FlutterError(), 1412598039, f.FlutterError(), -1412598037, new Object[]{(StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{this}, R.id.ColorUtils())});
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "");
        singleLiveEvent.observe(viewLifecycleOwner4, new StepSelectTransferenceBankFragment$sam$androidx_lifecycle_Observer$0(new StepSelectTransferenceBankFragment$setupObservers$6(this)));
        int i2 = WakelockPlusApi + 61;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private final void IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApi = i2 % 128;
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding = null;
        if (i2 % 2 == 0) {
            fragmentStepSelectTransferenceBankBinding.hashCode();
            throw null;
        }
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding2 = this.ColorUtilsCompanion;
        if (fragmentStepSelectTransferenceBankBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            fragmentStepSelectTransferenceBankBinding = fragmentStepSelectTransferenceBankBinding2;
        }
        fragmentStepSelectTransferenceBankBinding.WakelockPlusApi.setVisibility(p0);
        int i3 = ToggleMessage + 105;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        int i = 2 % 2;
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding = ((StepSelectTransferenceBankFragment) objArr[0]).ColorUtilsCompanion;
        if (fragmentStepSelectTransferenceBankBinding == null) {
            int i2 = ToggleMessage + 123;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 121;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            fragmentStepSelectTransferenceBankBinding = null;
        }
        fragmentStepSelectTransferenceBankBinding.ColorUtilsCompanion.setError(br.com.xpinc.finance.transference.ted.R.string._CREATION);
        return null;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        FragmentStepSelectTransferenceBankBinding fragmentStepSelectTransferenceBankBinding = this.ColorUtilsCompanion;
        if (fragmentStepSelectTransferenceBankBinding == null) {
            int i2 = WakelockPlusApi + 51;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = ToggleMessage + 1;
            WakelockPlusApi = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 3 % 5;
            }
            fragmentStepSelectTransferenceBankBinding = null;
        }
        fragmentStepSelectTransferenceBankBinding.ColorUtilsCompanion.ColorUtils();
        int i6 = WakelockPlusApi + 47;
        ToggleMessage = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    private final void IsEnabledMessage(List<? extends BankListable> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 17;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion().ColorUtils.IsEnabledMessage((List<T>) p0);
            int i3 = 22 / 0;
        } else {
            IsEnabledMessageCompanion().ColorUtils.IsEnabledMessage((List<T>) p0);
        }
        int i4 = ToggleMessage + 97;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
    }

    private static /* synthetic */ Object ToggleMessage(Object[] objArr) {
        StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment = (StepSelectTransferenceBankFragment) objArr[0];
        StepSelectTransferenceBankNavigation stepSelectTransferenceBankNavigation = (StepSelectTransferenceBankNavigation) objArr[1];
        int i = 2 % 2;
        int i2 = ToggleMessage + 111;
        WakelockPlusApi = i2 % 128;
        boolean z = stepSelectTransferenceBankNavigation instanceof StepSelectTransferenceBankNavigation.GoToValueStep;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (z) {
            FragmentKt.IsEnabledMessageCompanion(stepSelectTransferenceBankFragment).IsEnabledMessageCompanion(br.com.xpinc.finance.transference.ted.R.id.ColorUtilsCompanion, null, null);
        }
        int i3 = ToggleMessage + 55;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        return null;
    }

    private static final Unit WakelockPlusApiCompanion(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 115;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
        ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{stepSelectTransferenceBankFragment}, R.id.ColorUtils())).IsEnabledMessage(StepSelectTransferenceBankIntent.BottomSheetContinueClicked.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 37;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit Messages_gKt(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 107;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(stepSelectTransferenceBankFragment, "");
        ((StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{stepSelectTransferenceBankFragment}, R.id.ColorUtils())).IsEnabledMessage(StepSelectTransferenceBankIntent.BottomSheetCancelClicked.INSTANCE);
        Unit unit = Unit.INSTANCE;
        int i4 = ToggleMessage + 21;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private final void IsEnabledMessage(WarningBottomSheetVO p0) {
        int i = 2 % 2;
        WarningBottomSheetDialogFragment.Companion companion = WarningBottomSheetDialogFragment.INSTANCE;
        WarningBottomSheetDialogFragment.Companion.ColorUtilsCompanion(p0, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = FlutterError + 51;
                ColorUtils = i3 % 128;
                if (i3 % 2 == 0) {
                    StepSelectTransferenceBankFragment.ColorUtils(this.ColorUtilsCompanion);
                    throw null;
                }
                Unit unitColorUtils = StepSelectTransferenceBankFragment.ColorUtils(this.ColorUtilsCompanion);
                int i4 = FlutterError + 15;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return unitColorUtils;
            }
        }, new Function0() { // from class: br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.presentation.StepSelectTransferenceBankFragment$$ExternalSyntheticLambda2
            private static int IsEnabledMessage = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 117;
                IsEnabledMessageCompanion = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = StepSelectTransferenceBankFragment.ColorUtilsCompanion(this.ColorUtilsCompanion);
                int i5 = IsEnabledMessage + 37;
                IsEnabledMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 73 / 0;
                }
                return unitColorUtilsCompanion;
            }
        }).show(requireActivity().getSupportFragmentManager(), "WarningBottomSheetDialogFragment");
        int i2 = WakelockPlusApi + 21;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    public final void setPixIntentHandler(IPixIntentHandler iPixIntentHandler) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 69;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(iPixIntentHandler, "");
        this.pixIntentHandler = iPixIntentHandler;
        if (i3 != 0) {
            int i4 = 79 / 0;
        }
        int i5 = ToggleMessage + 121;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    private final void WakelockPlusApi() {
        IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), -970280931, R.id.ColorUtils(), 970280935, new Object[]{this}, R.id.ColorUtils());
    }

    private final void ColorUtilsCompanion() {
        IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 494582386, R.id.ColorUtils(), -494582385, new Object[]{this}, R.id.ColorUtils());
    }

    private final void IsEnabledMessage(StepSelectTransferenceBankNavigation p0) {
        IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1368184664, R.id.ColorUtils(), -1368184658, new Object[]{this, p0}, R.id.ColorUtils());
    }

    private final StepSelectTransferenceBankViewModel IsEnabledMessage() {
        return (StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 1495778867, R.id.ColorUtils(), -1495778862, new Object[]{this}, R.id.ColorUtils());
    }

    private final StepSelectTransferenceBankFragment$retryClickListener$2$1 FlutterError() {
        return (StepSelectTransferenceBankFragment$retryClickListener$2$1) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), 8873795, R.id.ColorUtils(), -8873792, new Object[]{this}, R.id.ColorUtils());
    }

    public static final /* synthetic */ StepSelectTransferenceBankViewModel IsEnabledMessageCompanion(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        return (StepSelectTransferenceBankViewModel) IsEnabledMessage(R.id.ColorUtils(), R.id.ColorUtils(), -383632413, R.id.ColorUtils(), 383632413, new Object[]{stepSelectTransferenceBankFragment}, R.id.ColorUtils());
    }

    public static /* synthetic */ Unit ColorUtils(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 41;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(stepSelectTransferenceBankFragment, unit);
        int i4 = WakelockPlusApi + 21;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }

    public static /* synthetic */ Unit FlutterError(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, SomaXpSimpleFilterResultVO somaXpSimpleFilterResultVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(stepSelectTransferenceBankFragment, somaXpSimpleFilterResultVO);
        int i4 = ToggleMessage + 47;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return unitIsEnabledMessage;
        }
        throw null;
    }

    public static /* synthetic */ BankListAdapter IsEnabledMessage(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 1;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        BankListAdapter bankListAdapterWakelockPlusApi = WakelockPlusApi(stepSelectTransferenceBankFragment);
        int i4 = WakelockPlusApi + 91;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return bankListAdapterWakelockPlusApi;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, Unit unit) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 15;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stepSelectTransferenceBankFragment, unit);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stepSelectTransferenceBankFragment, unit);
        int i3 = WakelockPlusApi + 19;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtils(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return WakelockPlusApiCompanion(stepSelectTransferenceBankFragment);
        }
        WakelockPlusApiCompanion(stepSelectTransferenceBankFragment);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(DividerItemDecoration dividerItemDecoration, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 117;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(dividerItemDecoration, view);
        }
        ColorUtilsCompanion(dividerItemDecoration, view);
        throw null;
    }

    public static /* synthetic */ Unit FlutterError(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment, BankOption bankOption) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 111;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(stepSelectTransferenceBankFragment, bankOption);
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(stepSelectTransferenceBankFragment, bankOption);
        int i3 = WakelockPlusApi + 71;
        ToggleMessage = i3 % 128;
        if (i3 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static /* synthetic */ StepSelectTransferenceBankFragment$retryClickListener$2$1 FlutterError(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 27;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        StepSelectTransferenceBankFragment$retryClickListener$2$1 stepSelectTransferenceBankFragment$retryClickListener$2$1ToggleMessageCompanion = ToggleMessageCompanion(stepSelectTransferenceBankFragment);
        int i4 = WakelockPlusApi + 103;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return stepSelectTransferenceBankFragment$retryClickListener$2$1ToggleMessageCompanion;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(StepSelectTransferenceBankFragment stepSelectTransferenceBankFragment) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 75;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitMessages_gKt = Messages_gKt(stepSelectTransferenceBankFragment);
        int i4 = ToggleMessage + 31;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return unitMessages_gKt;
    }
}
