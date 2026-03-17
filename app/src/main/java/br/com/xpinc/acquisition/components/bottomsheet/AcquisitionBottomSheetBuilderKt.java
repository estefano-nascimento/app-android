package br.com.xpinc.acquisition.components.bottomsheet;

import android.content.Context;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "p0", "Landroid/content/Context;", "p1", "", "FlutterError", "(Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;Landroid/content/Context;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionBottomSheetBuilderKt {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;

    public static final void FlutterError(AcquisitionBottomSheetVO acquisitionBottomSheetVO, Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionBottomSheetVO, "");
        Intrinsics.checkNotNullParameter(context, "");
        new AcquisitionBottomSheetBuilder();
        AcquisitionBottomSheetBuilder.IsEnabledMessageCompanion(acquisitionBottomSheetVO, context).show();
        int i2 = IsEnabledMessage + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
    }
}
