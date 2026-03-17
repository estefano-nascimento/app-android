package br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation;

import android.content.res.Resources;
import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.commons.pattern.command.IGetDuplicityWarningBottomSheetCommand;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.R;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.model.InputValueVO;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.model.Action;
import com.xpinc.soma.inputs.SomaTransactionActionsVO;
import com.xpinc.soma.inputs.SomaTransactionType;
import com.xpinc.soma.inputs.SomaTransactionsVO;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\t2\b\u0010\u0004\u001a\u0004\u0018\u00010\bH\u0096\u0001¢\u0006\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017"}, d2 = {"Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/StepInputTransferenceValueUIModel;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;", "Landroid/content/res/Resources;", "p0", "p1", "<init>", "(Landroid/content/res/Resources;Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;)V", "", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "ColorUtils", "(Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "FlutterError", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/BusinessDayValidation;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;", "Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;", "ColorUtilsCompanion", "(Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/domain/model/InputValue;)Lbr/com/xpinc/finance/transference/from/digital_account/to_other_ownership/presentation/steps/input_value/presentation/model/InputValueVO;", "IsEnabledMessage", "Landroid/content/res/Resources;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/finance/transference/commons/pattern/command/IGetDuplicityWarningBottomSheetCommand;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StepInputTransferenceValueUIModel implements IStepInputTransferenceValueUIModel, IGetDuplicityWarningBottomSheetCommand {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;
    private final IGetDuplicityWarningBottomSheetCommand FlutterError;

    @Inject
    public StepInputTransferenceValueUIModel(Resources resources, IGetDuplicityWarningBottomSheetCommand iGetDuplicityWarningBottomSheetCommand) {
        Intrinsics.checkNotNullParameter(resources, "");
        Intrinsics.checkNotNullParameter(iGetDuplicityWarningBottomSheetCommand, "");
        this.IsEnabledMessageCompanion = resources;
        this.FlutterError = iGetDuplicityWarningBottomSheetCommand;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final WarningBottomSheetVO ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.FlutterError.IsEnabledMessage(p0);
        }
        this.FlutterError.IsEnabledMessage(p0);
        throw null;
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final BusinessDayValidationVO FlutterError(BusinessDayValidation p0) {
        String string;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        String date = p0.getDate();
        if (p0.getHasDateBeenChanged()) {
            int i2 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 == 0) {
                this.IsEnabledMessageCompanion.getString(R.string.ICustomTabsCallbackStubProxy);
                throw null;
            }
            string = this.IsEnabledMessageCompanion.getString(R.string.ICustomTabsCallbackStubProxy);
        } else {
            string = this.IsEnabledMessageCompanion.getString(R.string.ToggleMessage);
            int i3 = IsEnabledMessage + 21;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
        }
        return new BusinessDayValidationVO(date, string);
    }

    @Override // br.com.xpinc.finance.transference.from.digital_account.to_other_ownership.presentation.steps.input_value.presentation.IStepInputTransferenceValueUIModel
    public final InputValueVO ColorUtilsCompanion(InputValue p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        InfoSheetVO from = p0.getFrom();
        SomaTransactionType.Value value = SomaTransactionType.Value.INSTANCE;
        String string = this.IsEnabledMessageCompanion.getString(R.string.IPostMessageServiceStubProxy);
        Intrinsics.checkNotNullExpressionValue(string, "");
        Action action = new Action(string, 100.0d, Action.Operation.PLUS, false, null, 24, null);
        String string2 = this.IsEnabledMessageCompanion.getString(R.string.IPostMessageService_Parcel);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        Action action2 = new Action(string2, 1000.0d, Action.Operation.PLUS, false, null, 24, null);
        String string3 = this.IsEnabledMessageCompanion.getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        InputValueVO inputValueVO = new InputValueVO(from, new SomaTransactionsVO(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, value, null, false, new SomaTransactionActionsVO(action, action2, new Action(string3, p0.getBalance(), Action.Operation.REPLACE, false, null, 24, null)), null, false, 439, null));
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 76 / 0;
        }
        return inputValueVO;
    }

    @Override // br.com.xpinc.finance.transference.commons.pattern.command.IGetDuplicityWarningBottomSheetCommand
    public final WarningBottomSheetVO IsEnabledMessage(String p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IGetDuplicityWarningBottomSheetCommand iGetDuplicityWarningBottomSheetCommand = this.FlutterError;
        if (i3 == 0) {
            return iGetDuplicityWarningBottomSheetCommand.IsEnabledMessage(p0);
        }
        iGetDuplicityWarningBottomSheetCommand.IsEnabledMessage(p0);
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
