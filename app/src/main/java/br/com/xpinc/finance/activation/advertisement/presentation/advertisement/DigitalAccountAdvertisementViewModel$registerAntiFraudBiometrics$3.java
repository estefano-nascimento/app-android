package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.antifraud.MFAEnrollmentResult;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementViewModel$registerAntiFraudBiometrics$3 extends FunctionReferenceImpl implements Function1<MFAEnrollmentResult, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void ColorUtilsCompanion(MFAEnrollmentResult mFAEnrollmentResult) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 123;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(mFAEnrollmentResult, "");
        DigitalAccountAdvertisementViewModel.ColorUtils((DigitalAccountAdvertisementViewModel) this.receiver, mFAEnrollmentResult);
        int i4 = ColorUtils + 71;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(MFAEnrollmentResult mFAEnrollmentResult) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(mFAEnrollmentResult);
        Unit unit = Unit.INSTANCE;
        if (i3 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = ColorUtils + 13;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    DigitalAccountAdvertisementViewModel$registerAntiFraudBiometrics$3(Object obj) {
        super(1, obj, DigitalAccountAdvertisementViewModel.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xpinc/antifraud/MFAEnrollmentResult;)V", 0);
    }
}
