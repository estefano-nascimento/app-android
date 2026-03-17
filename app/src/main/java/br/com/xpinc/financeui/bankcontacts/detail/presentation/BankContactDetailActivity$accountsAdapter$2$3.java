package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.BankAccountContactCellVO;
import com.qualtrics.digital.SamplingUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactDetailActivity$accountsAdapter$2$3 extends FunctionReferenceImpl implements Function1<BankAccountContactCellVO, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    public final void ColorUtils(BankAccountContactCellVO bankAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(bankAccountContactCellVO, "");
            BankContactDetailViewModel.ColorUtilsCompanion(1271985718, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{(BankContactDetailViewModel) this.receiver, bankAccountContactCellVO}, -1271985714, SamplingUtil.IsEnabledMessage());
            int i3 = 40 / 0;
        } else {
            Intrinsics.checkNotNullParameter(bankAccountContactCellVO, "");
            BankContactDetailViewModel.ColorUtilsCompanion(1271985718, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{(BankContactDetailViewModel) this.receiver, bankAccountContactCellVO}, -1271985714, SamplingUtil.IsEnabledMessage());
        }
        int i4 = IsEnabledMessageCompanion + 113;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(BankAccountContactCellVO bankAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(bankAccountContactCellVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    BankContactDetailActivity$accountsAdapter$2$3(Object obj) {
        super(1, obj, BankContactDetailViewModel.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/BankAccountContactCellVO;)V", 0);
    }
}
