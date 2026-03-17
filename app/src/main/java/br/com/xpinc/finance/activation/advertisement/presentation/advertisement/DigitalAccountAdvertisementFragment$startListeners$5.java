package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.activation.advertisement.presentation.model.PageVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementFragment$startListeners$5 extends FunctionReferenceImpl implements Function1<PageVO, Unit> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    public final void IsEnabledMessageCompanion(PageVO pageVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(pageVO, "");
            DigitalAccountAdvertisementFragment.IsEnabledMessageCompanion((DigitalAccountAdvertisementFragment) this.receiver, pageVO);
            int i3 = 91 / 0;
        } else {
            Intrinsics.checkNotNullParameter(pageVO, "");
            DigitalAccountAdvertisementFragment.IsEnabledMessageCompanion((DigitalAccountAdvertisementFragment) this.receiver, pageVO);
        }
        int i4 = ColorUtilsCompanion + 67;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PageVO pageVO) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(pageVO);
        Unit unit = Unit.INSTANCE;
        if (i3 == 0) {
            return unit;
        }
        throw null;
    }

    DigitalAccountAdvertisementFragment$startListeners$5(Object obj) {
        super(1, obj, DigitalAccountAdvertisementFragment.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/finance/activation/advertisement/presentation/model/PageVO;)V", 0);
    }
}
