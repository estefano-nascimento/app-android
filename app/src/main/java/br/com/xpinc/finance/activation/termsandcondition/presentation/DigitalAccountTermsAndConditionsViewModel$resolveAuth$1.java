package br.com.xpinc.finance.activation.termsandcondition.presentation;

import br.com.xpinc.finance.activation.termsandcondition.domain.model.Activate;
import br.com.xpinc.finance.activation.termsandcondition.domain.model.DigitalAccountActivationAuthType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountTermsAndConditionsViewModel$resolveAuth$1 extends FunctionReferenceImpl implements Function1<DigitalAccountActivationAuthType, Activate> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    public final Activate ColorUtilsCompanion(DigitalAccountActivationAuthType digitalAccountActivationAuthType) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(digitalAccountActivationAuthType, "");
            return DigitalAccountTermsAndConditionsViewModel.ColorUtils((DigitalAccountTermsAndConditionsViewModel) this.receiver, digitalAccountActivationAuthType);
        }
        Intrinsics.checkNotNullParameter(digitalAccountActivationAuthType, "");
        DigitalAccountTermsAndConditionsViewModel.ColorUtils((DigitalAccountTermsAndConditionsViewModel) this.receiver, digitalAccountActivationAuthType);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Activate invoke(DigitalAccountActivationAuthType digitalAccountActivationAuthType) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Activate activateColorUtilsCompanion = ColorUtilsCompanion(digitalAccountActivationAuthType);
        if (i3 == 0) {
            int i4 = 6 / 0;
        }
        int i5 = ColorUtils + 81;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return activateColorUtilsCompanion;
    }

    DigitalAccountTermsAndConditionsViewModel$resolveAuth$1(Object obj) {
        super(1, obj, DigitalAccountTermsAndConditionsViewModel.class, "mapAuthTypeToState", "mapAuthTypeToState(Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/DigitalAccountActivationAuthType;)Lbr/com/xpinc/finance/activation/termsandcondition/domain/model/Activate;", 0);
    }
}
