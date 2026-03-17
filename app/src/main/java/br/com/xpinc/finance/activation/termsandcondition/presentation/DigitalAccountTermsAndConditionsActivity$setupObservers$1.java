package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.presentation.model.DigitalAccountTermsAndConditionsViewModelState;
import com.google.android.gms.wallet.LineItem;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsActivity$setupObservers$1 extends FunctionReferenceImpl implements Function1<DigitalAccountTermsAndConditionsViewModelState, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;

    public final void ColorUtils(DigitalAccountTermsAndConditionsViewModelState digitalAccountTermsAndConditionsViewModelState) {
        int i = 2 % 2;
        int i2 = FlutterError + 33;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModelState, "");
            DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 904178186, new Object[]{(DigitalAccountTermsAndConditionsActivity) this.receiver, digitalAccountTermsAndConditionsViewModelState}, -904178184, LineItem.Builder.ColorUtils());
            return;
        }
        Intrinsics.checkNotNullParameter(digitalAccountTermsAndConditionsViewModelState, "");
        DigitalAccountTermsAndConditionsActivity.IsEnabledMessageCompanion(LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), LineItem.Builder.ColorUtils(), 904178186, new Object[]{(DigitalAccountTermsAndConditionsActivity) this.receiver, digitalAccountTermsAndConditionsViewModelState}, -904178184, LineItem.Builder.ColorUtils());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(DigitalAccountTermsAndConditionsViewModelState digitalAccountTermsAndConditionsViewModelState) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(digitalAccountTermsAndConditionsViewModelState);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 13;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountTermsAndConditionsActivity$setupObservers$1(Object obj) {
        super(1, obj, DigitalAccountTermsAndConditionsActivity.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/DigitalAccountTermsAndConditionsViewModelState;)V", 0);
    }
}
