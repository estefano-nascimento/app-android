package br.com.xp.productoperations.success.deflector.presentation;

import br.com.xp.productoperations.success.deflector.domain.model.SuccessDeflectorVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class SuccessDeflectorActivity$setupObservers$3 extends FunctionReferenceImpl implements Function1<SuccessDeflectorVO, Unit> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public final void IsEnabledMessageCompanion(SuccessDeflectorVO successDeflectorVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(successDeflectorVO, "");
        SuccessDeflectorActivity.access$handleSuccessContent((SuccessDeflectorActivity) this.receiver, successDeflectorVO);
        int i4 = ColorUtilsCompanion + 83;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SuccessDeflectorVO successDeflectorVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(successDeflectorVO);
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 123;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    SuccessDeflectorActivity$setupObservers$3(Object obj) {
        super(1, obj, SuccessDeflectorActivity.class, "ColorUtilsCompanion", "ColorUtilsCompanion(Lbr/com/xp/productoperations/success/deflector/domain/model/SuccessDeflectorVO;)V", 0);
    }
}
