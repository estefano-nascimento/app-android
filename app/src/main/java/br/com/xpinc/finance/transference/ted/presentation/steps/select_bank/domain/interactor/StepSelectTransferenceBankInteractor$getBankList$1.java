package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.interactor;

import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class StepSelectTransferenceBankInteractor$getBankList$1 extends FunctionReferenceImpl implements Function1<TEDBanksResponse, List<? extends BankListable>> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;

    public final List<BankListable> IsEnabledMessage(TEDBanksResponse tEDBanksResponse) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(tEDBanksResponse, "");
        List<BankListable> list = (List) ((IMapper) this.receiver).IsEnabledMessageCompanion(tEDBanksResponse);
        int i4 = IsEnabledMessageCompanion + 103;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ List<? extends BankListable> invoke(TEDBanksResponse tEDBanksResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtils = i2 % 128;
        TEDBanksResponse tEDBanksResponse2 = tEDBanksResponse;
        if (i2 % 2 != 0) {
            return IsEnabledMessage(tEDBanksResponse2);
        }
        IsEnabledMessage(tEDBanksResponse2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    StepSelectTransferenceBankInteractor$getBankList$1(Object obj) {
        super(1, obj, IMapper.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Ljava/lang/Object;)Ljava/lang/Object;", 0);
    }
}
