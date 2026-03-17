package br.com.xpinc.financeui.bankcontacts.detail.presentation;

import br.com.xpinc.financeui.bankcontacts.detail.presentation.model.PixAccountContactCellVO;
import com.qualtrics.digital.SamplingUtil;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class BankContactDetailActivity$accountsAdapter$2$2 extends FunctionReferenceImpl implements Function1<PixAccountContactCellVO, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final void FlutterError(PixAccountContactCellVO pixAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(pixAccountContactCellVO, "");
            BankContactDetailViewModel.ColorUtilsCompanion(-2019877374, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{(BankContactDetailViewModel) this.receiver, pixAccountContactCellVO}, 2019877376, SamplingUtil.IsEnabledMessage());
            int i3 = 81 / 0;
        } else {
            Intrinsics.checkNotNullParameter(pixAccountContactCellVO, "");
            BankContactDetailViewModel.ColorUtilsCompanion(-2019877374, SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), SamplingUtil.IsEnabledMessage(), new Object[]{(BankContactDetailViewModel) this.receiver, pixAccountContactCellVO}, 2019877376, SamplingUtil.IsEnabledMessage());
        }
        int i4 = FlutterError + 59;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PixAccountContactCellVO pixAccountContactCellVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(pixAccountContactCellVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 125;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    BankContactDetailActivity$accountsAdapter$2$2(Object obj) {
        super(1, obj, BankContactDetailViewModel.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/financeui/bankcontacts/detail/presentation/model/PixAccountContactCellVO;)V", 0);
    }
}
