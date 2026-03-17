package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.commons.model.OverdraftData;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetDuplicityWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetLimitsWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetOverdraftWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.ted.R;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Account;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.InputValueVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.OverdraftDataVO;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import br.com.xpinc.financecomponenents.dateoption.model.OperationWindow;
import com.google.android.gms.internal.measurement.zzbd;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.model.Action;
import com.xpinc.soma.inputs.SomaTransactionActionsVO;
import com.xpinc.soma.inputs.SomaTransactionType;
import com.xpinc.soma.inputs.SomaTransactionsVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B)\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0012\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u000e\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0015J#\u0010\u0012\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0015J\u0017\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u000e\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00192\b\u0010\u0004\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u0012\u0010\u001aJ\u0017\u0010\u0014\u001a\u00020\u001c2\u0006\u0010\u0004\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u0014\u0010\u001dJ\u0017\u0010\u000e\u001a\u00020\u001f2\u0006\u0010\u0004\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u000e\u0010 J\u001a\u0010!\u001a\u00020\u00112\b\u0010\u0004\u001a\u0004\u0018\u00010\u0010H\u0096\u0001¢\u0006\u0004\b!\u0010\u0013R\u0014\u0010\u000e\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010#R\u0014\u0010!\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010%"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/StepInputTransferenceValueUIModel;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;", "Landroid/content/res/Resources;", "p0", "p1", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetLimitsWarningBottomSheetCommand;", "p2", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetOverdraftWarningBottomSheetCommand;", "p3", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetLimitsWarningBottomSheetCommand;Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetOverdraftWarningBottomSheetCommand;)V", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;", "(Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;)Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", "IsEnabledMessage", "Landroid/content/res/Resources;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetLimitsWarningBottomSheetCommand;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetOverdraftWarningBottomSheetCommand;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputTransferenceValueUIModel implements IStepInputTransferenceValueUIModel, IGetDuplicityWarningBottomSheetCommand {
    private static int ColorUtils = 0;
    private static int ToggleMessage = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final IGetLimitsWarningBottomSheetCommand IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final IGetDuplicityWarningBottomSheetCommand IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Resources ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IGetOverdraftWarningBottomSheetCommand FlutterError;

    public static /* synthetic */ Object IsEnabledMessage(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~i2;
        int i9 = (~(i7 | i8 | i3)) | (~(i | i2 | i3));
        int i10 = ~i3;
        int i11 = (~(i8 | i)) | (~(i8 | i10));
        int i12 = (~(i3 | i2)) | (~(i7 | i10));
        int i13 = i + i2 + i6 + ((-564018846) * i4) + (483938512 * i5);
        int i14 = i13 * i13;
        int i15 = (1473915126 * i) + 752877568 + ((-1516524009) * i2) + (996813045 * i9) + (1993626090 * i11) + ((-996813045) * i12) + (477102080 * i6) + (1390411776 * i4) + (452984832 * i5) + ((-1135738880) * i14);
        int i16 = ((i * 1456092922) - 824780772) + (i2 * 1456095553) + (i9 * (-877)) + (i11 * (-1754)) + (i12 * 877) + (i6 * 1456093799) + (i4 * 578355822) + (i5 * 1098359728) + (i14 * 1868693504);
        return i15 + ((i16 * i16) * 2110914560) != 1 ? ColorUtils(objArr) : ColorUtilsCompanion(objArr);
    }

    @Inject
    public StepInputTransferenceValueUIModel(Resources resources, IGetDuplicityWarningBottomSheetCommand iGetDuplicityWarningBottomSheetCommand, IGetLimitsWarningBottomSheetCommand iGetLimitsWarningBottomSheetCommand, IGetOverdraftWarningBottomSheetCommand iGetOverdraftWarningBottomSheetCommand) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iGetDuplicityWarningBottomSheetCommand, "");
        Intrinsics.checkNotNullParameter(iGetLimitsWarningBottomSheetCommand, "");
        Intrinsics.checkNotNullParameter(iGetOverdraftWarningBottomSheetCommand, "");
        this.ColorUtils = resources;
        this.IsEnabledMessageCompanion = iGetDuplicityWarningBottomSheetCommand;
        this.IsEnabledMessage = iGetLimitsWarningBottomSheetCommand;
        this.FlutterError = iGetOverdraftWarningBottomSheetCommand;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final BusinessDayValidationVO ColorUtils(BusinessDayValidation p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            p0.getDate();
            p0.getHasDateBeenChanged();
            throw null;
        }
        Intrinsics.checkNotNullParameter(p0, "");
        BusinessDayValidationVO businessDayValidationVO = new BusinessDayValidationVO(p0.getDate(), p0.getHasDateBeenChanged() ? this.ColorUtils.getString(R.string.IEngagementSignalsCallbackStubProxy) : this.ColorUtils.getString(R.string.ToggleMessage));
        int i3 = ToggleMessage + 37;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return businessDayValidationVO;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        StepInputTransferenceValueUIModel stepInputTransferenceValueUIModel = (StepInputTransferenceValueUIModel) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            stepInputTransferenceValueUIModel.IsEnabledMessageCompanion.IsEnabledMessage(str);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        WarningBottomSheetVO warningBottomSheetVOIsEnabledMessage = stepInputTransferenceValueUIModel.IsEnabledMessageCompanion.IsEnabledMessage(str);
        int i3 = ColorUtils + 85;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return warningBottomSheetVOIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final WarningBottomSheetVO IsEnabledMessageCompanion(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        WarningBottomSheetVO warningBottomSheetVOIsEnabledMessage = this.IsEnabledMessage.IsEnabledMessage(p0, p1);
        int i4 = ToggleMessage + 93;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return warningBottomSheetVOIsEnabledMessage;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final WarningBottomSheetVO ColorUtils(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 9;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessage.FlutterError(p0, p1);
        }
        this.IsEnabledMessage.FlutterError(p0, p1);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final WarningBottomSheetVO FlutterError(String p0, String p1) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WarningBottomSheetVO warningBottomSheetVOIsEnabledMessageCompanion = this.IsEnabledMessage.IsEnabledMessageCompanion(p0, p1);
        int i4 = ToggleMessage + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return warningBottomSheetVOIsEnabledMessageCompanion;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final WarningBottomSheetVO ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        WarningBottomSheetVO warningBottomSheetVOColorUtils = this.FlutterError.ColorUtils(p0);
        int i4 = ToggleMessage + 61;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return warningBottomSheetVOColorUtils;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final WarningBottomSheetVO ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 113;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            this.FlutterError.ColorUtilsCompanion();
            throw null;
        }
        WarningBottomSheetVO warningBottomSheetVOColorUtilsCompanion = this.FlutterError.ColorUtilsCompanion();
        int i3 = ColorUtils + 51;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return warningBottomSheetVOColorUtilsCompanion;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final OverdraftDataVO FlutterError(OverdraftData p0) {
        OverdraftDataVO overdraftDataVO;
        int i = 2 % 2;
        if (p0 != null) {
            overdraftDataVO = new OverdraftDataVO(p0.getOverdraftAvailable(), p0.getOverdraftIsActive(), p0.getAmountWithOverdraft(), p0.getBalance());
        } else {
            int i2 = ColorUtils + 123;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            overdraftDataVO = null;
        }
        int i4 = ToggleMessage + 21;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return overdraftDataVO;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final InfoSheetVO IsEnabledMessageCompanion(Account p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        InfoSheetVO infoSheetVO = new InfoSheetVO(p0.getName(), p0.getBalanceInMoneyFormat());
        int i2 = ToggleMessage + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return infoSheetVO;
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        StepInputTransferenceValueUIModel stepInputTransferenceValueUIModel = (StepInputTransferenceValueUIModel) objArr[0];
        InputValue inputValue = (InputValue) objArr[1];
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(inputValue, "");
        Account from = inputValue.getFrom();
        OperationWindow operationWindow = inputValue.getOperationWindow();
        SomaTransactionType.Value value = SomaTransactionType.Value.INSTANCE;
        String string = stepInputTransferenceValueUIModel.ColorUtils.getString(R.string.RemoteActionCompatParcelizer);
        Intrinsics.checkNotNullExpressionValue(string, "");
        Action action = new Action(string, 100.0d, Action.Operation.PLUS, false, null, 24, null);
        String string2 = stepInputTransferenceValueUIModel.ColorUtils.getString(R.string.IconCompatParcelizer);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        Action action2 = new Action(string2, 1000.0d, Action.Operation.PLUS, false, null, 24, null);
        String string3 = stepInputTransferenceValueUIModel.ColorUtils.getString(R.string.CoroutineDebuggingKt);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        InputValueVO inputValueVO = new InputValueVO(from, operationWindow, new SomaTransactionsVO(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, value, null, false, new SomaTransactionActionsVO(action, action2, new Action(string3, inputValue.getFrom().getBalance(), Action.Operation.REPLACE, false, null, 24, null)), null, false, 439, null), inputValue.getOverdraft(), inputValue.getAmountWithOverdraft());
        int i2 = ColorUtils + 59;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return inputValueVO;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final InputValueVO ColorUtils(InputValue p0) {
        return (InputValueVO) IsEnabledMessage(-879099666, new Object[]{this, p0}, 879099666, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final WarningBottomSheetVO FlutterError(String p0) {
        return (WarningBottomSheetVO) IsEnabledMessage(1592006028, new Object[]{this, p0}, -1592006027, zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion());
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IGetDuplicityWarningBottomSheetCommand
    public final WarningBottomSheetVO IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        WarningBottomSheetVO warningBottomSheetVOIsEnabledMessage = this.IsEnabledMessageCompanion.IsEnabledMessage(p0);
        int i4 = ColorUtils + 21;
        ToggleMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return warningBottomSheetVOIsEnabledMessage;
        }
        throw null;
    }
}
