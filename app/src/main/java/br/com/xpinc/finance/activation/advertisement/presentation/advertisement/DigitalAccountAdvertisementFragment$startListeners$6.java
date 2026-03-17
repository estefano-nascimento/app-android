package br.com.xpinc.finance.activation.advertisement.presentation.advertisement;

import br.com.xpinc.finance.activation.advertisement.presentation.model.PageVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class DigitalAccountAdvertisementFragment$startListeners$6 extends FunctionReferenceImpl implements Function1<List<? extends PageVO>, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void ColorUtilsCompanion(List<PageVO> list) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(list, "");
            DigitalAccountAdvertisementFragment.ColorUtils((DigitalAccountAdvertisementFragment) this.receiver, list);
            int i3 = 76 / 0;
        } else {
            Intrinsics.checkNotNullParameter(list, "");
            DigitalAccountAdvertisementFragment.ColorUtils((DigitalAccountAdvertisementFragment) this.receiver, list);
        }
        int i4 = ColorUtils + 107;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(List<? extends PageVO> list) {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(list);
        if (i3 != 0) {
            return Unit.INSTANCE;
        }
        Unit unit = Unit.INSTANCE;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    DigitalAccountAdvertisementFragment$startListeners$6(Object obj) {
        super(1, obj, DigitalAccountAdvertisementFragment.class, "onBuildLayout", "onBuildLayout(Ljava/util/List;)V", 0);
    }
}
