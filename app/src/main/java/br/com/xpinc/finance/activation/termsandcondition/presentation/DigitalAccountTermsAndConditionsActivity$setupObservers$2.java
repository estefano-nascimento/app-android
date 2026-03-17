package br.com.xpinc.finance.activation.termsandcondition.presentation;

import android.app.Activity;
import br.com.xpinc.finance.financecomponents.extensions.SomaAlertExtKt;
import br.com.xpinc.finance.financecomponents.extensions.model.SomaAlertVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsActivity$setupObservers$2 extends FunctionReferenceImpl implements Function1<SomaAlertVO, Unit> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;

    private void IsEnabledMessage(SomaAlertVO somaAlertVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaAlertVO, "");
        SomaAlertExtKt.ColorUtilsCompanion((Activity) this.receiver, somaAlertVO);
        int i4 = IsEnabledMessageCompanion + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SomaAlertVO somaAlertVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 69;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(somaAlertVO);
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit2;
    }

    DigitalAccountTermsAndConditionsActivity$setupObservers$2(Object obj) {
        super(1, obj, SomaAlertExtKt.class, "showSomaAlert", "showSomaAlert(Landroid/app/Activity;Lbr/com/xpinc/finance/financecomponents/extensions/model/SomaAlertVO;)V", 1);
    }
}
