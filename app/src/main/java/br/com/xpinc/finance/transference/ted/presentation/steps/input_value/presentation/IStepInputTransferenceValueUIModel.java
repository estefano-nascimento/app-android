package br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation;

import br.com.xpinc.finance.financecomponents.bottomsheet.changelimitwarning.model.WarningBottomSheetVO;
import br.com.xpinc.finance.transference.commons.model.OverdraftData;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.Account;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.BusinessDayValidation;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.domain.model.InputValue;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.BusinessDayValidationVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.InputValueVO;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_value.presentation.model.OverdraftDataVO;
import br.com.xpinc.finance.transference.ui.components.vo.InfoSheetVO;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0005\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\u0005\u0010\u0010J#\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH&¢\u0006\u0004\b\f\u0010\u0010J\u0017\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\nH&¢\u0006\u0004\b\u0005\u0010\rJ\u000f\u0010\u0011\u001a\u00020\u000bH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\f\u001a\u0004\u0018\u00010\u00142\b\u0010\u0003\u001a\u0004\u0018\u00010\u0013H&¢\u0006\u0004\b\f\u0010\u0015J\u0017\u0010\u000f\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0016H&¢\u0006\u0004\b\u000f\u0010\u0018"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/IStepInputTransferenceValueUIModel;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;", "p0", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "ColorUtils", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/BusinessDayValidation;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/BusinessDayValidationVO;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/InputValue;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/InputValueVO;", "", "Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "FlutterError", "(Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "p1", "IsEnabledMessageCompanion", "(Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/financecomponents/bottomsheet/changelimitwarning/model/WarningBottomSheetVO;", "Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;", "(Lbr/com/xpinc/finance/transference/commons/model/OverdraftData;)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/presentation/model/OverdraftDataVO;", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;", "Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;", "(Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_value/domain/model/Account;)Lbr/com/xpinc/finance/transference/ui/components/vo/InfoSheetVO;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface IStepInputTransferenceValueUIModel {
    WarningBottomSheetVO ColorUtils(String p0);

    WarningBottomSheetVO ColorUtils(String p0, String p1);

    BusinessDayValidationVO ColorUtils(BusinessDayValidation p0);

    InputValueVO ColorUtils(InputValue p0);

    WarningBottomSheetVO ColorUtilsCompanion();

    WarningBottomSheetVO FlutterError(String p0);

    WarningBottomSheetVO FlutterError(String p0, String p1);

    OverdraftDataVO FlutterError(OverdraftData p0);

    WarningBottomSheetVO IsEnabledMessageCompanion(String p0, String p1);

    InfoSheetVO IsEnabledMessageCompanion(Account p0);
}
