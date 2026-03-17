package br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.mapper;

import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.AccountType;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.DropdownItems;
import br.com.xpinc.finance.transference.ted.presentation.steps.input_data.domain.model.InputBeneficiaryDataForm;
import io.reactivex.functions.BiFunction;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u001f\u0012\u000f\u0012\r\u0012\t\u0012\u00070\u0003¢\u0006\u0002\b\u00040\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001B\t\b\u0007¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/mapper/InputBeneficiaryFormMapper;", "Lio/reactivex/functions/BiFunction;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/AccountType;", "Lkotlin/jvm/JvmSuppressWildcards;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputBeneficiaryDataForm;", "<init>", "()V", "p0", "p1", "FlutterError", "(Ljava/util/List;Z)Lbr/com/xpinc/finance/transference/ted/presentation/steps/input_data/domain/model/InputBeneficiaryDataForm;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InputBeneficiaryFormMapper implements BiFunction<List<AccountType>, Boolean, InputBeneficiaryDataForm> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    @Inject
    public InputBeneficiaryFormMapper() {
    }

    @Override // io.reactivex.functions.BiFunction
    public final /* synthetic */ InputBeneficiaryDataForm apply(List<AccountType> list, Boolean bool) {
        int i = 2 % 2;
        int i2 = ColorUtils + 93;
        IsEnabledMessage = i2 % 128;
        List<AccountType> list2 = list;
        Boolean bool2 = bool;
        if (i2 % 2 == 0) {
            return FlutterError(list2, bool2.booleanValue());
        }
        FlutterError(list2, bool2.booleanValue());
        throw null;
    }

    private static InputBeneficiaryDataForm FlutterError(List<? extends AccountType> p0, boolean p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        InputBeneficiaryDataForm inputBeneficiaryDataForm = new InputBeneficiaryDataForm(new DropdownItems(p0), p1);
        int i2 = ColorUtils + 103;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return inputBeneficiaryDataForm;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
