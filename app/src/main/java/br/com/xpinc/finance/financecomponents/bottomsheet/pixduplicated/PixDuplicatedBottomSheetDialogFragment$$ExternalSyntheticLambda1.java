package br.com.xpinc.finance.financecomponents.bottomsheet.pixduplicated;

import br.com.xpinc.finance.financecomponents.bottomsheet.pixduplicated.model.PixDuplicatedBottomSheetVO;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class PixDuplicatedBottomSheetDialogFragment$$ExternalSyntheticLambda1 implements Function0 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ PixDuplicatedBottomSheetDialogFragment IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        PixDuplicatedBottomSheetVO pixDuplicatedBottomSheetVOIsEnabledMessage = PixDuplicatedBottomSheetDialogFragment.IsEnabledMessage(this.IsEnabledMessage);
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return pixDuplicatedBottomSheetVOIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
