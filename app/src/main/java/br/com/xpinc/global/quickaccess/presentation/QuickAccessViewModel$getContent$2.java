package br.com.xpinc.global.quickaccess.presentation;

import br.com.xpinc.global.quickaccess.domain.model.QuickAccessContent;
import br.com.xpinc.mobile.commons.mvp.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class QuickAccessViewModel$getContent$2 extends FunctionReferenceImpl implements Function1<QuickAccessContent, Unit> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public final void FlutterError(QuickAccessContent quickAccessContent) {
        int i = 2 % 2;
        int i2 = ColorUtils + 37;
        ColorUtilsCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(quickAccessContent, "");
            QuickAccessViewModel.IsEnabledMessageCompanion(R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{(QuickAccessViewModel) this.receiver, quickAccessContent}, -1879226979, 1879226981, R.id.ColorUtils(), R.id.ColorUtils());
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(quickAccessContent, "");
        QuickAccessViewModel.IsEnabledMessageCompanion(R.id.ColorUtils(), R.id.ColorUtils(), new Object[]{(QuickAccessViewModel) this.receiver, quickAccessContent}, -1879226979, 1879226981, R.id.ColorUtils(), R.id.ColorUtils());
        int i3 = ColorUtils + 9;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(QuickAccessContent quickAccessContent) {
        int i = 2 % 2;
        int i2 = ColorUtils + 55;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(quickAccessContent);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 81;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    QuickAccessViewModel$getContent$2(Object obj) {
        super(1, obj, QuickAccessViewModel.class, "onSuccess", "onSuccess(Lbr/com/xpinc/global/quickaccess/domain/model/QuickAccessContent;)V", 0);
    }
}
