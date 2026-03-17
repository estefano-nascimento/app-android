package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermActionVO;
import com.google.android.gms.wallet.LineItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsActivity$setupObservers$3 extends FunctionReferenceImpl implements Function1<TermActionVO, Unit> {
    private static int FlutterError = 1;
    private static int IsEnabledMessage;

    public final void ColorUtils(TermActionVO termActionVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 85;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(termActionVO, "");
        DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), -1404510285, new Object[]{(DigitalAccountTermsAndConditionsActivity) this.receiver, termActionVO}, 1404510292, LineItem.Builder.ColorUtils());
        int i4 = IsEnabledMessage + 15;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 48 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(TermActionVO termActionVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(termActionVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 91;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    DigitalAccountTermsAndConditionsActivity$setupObservers$3(Object obj) {
        super(1, obj, DigitalAccountTermsAndConditionsActivity.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermActionVO;)V", 0);
    }
}
