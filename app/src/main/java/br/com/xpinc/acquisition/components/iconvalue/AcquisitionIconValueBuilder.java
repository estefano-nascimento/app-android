package br.com.xpinc.acquisition.components.iconvalue;

import android.content.Context;
import android.widget.LinearLayout;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.iconvalue.model.AcquisitionIconValueVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/iconvalue/AcquisitionIconValueBuilder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;", "Lbr/com/xpinc/acquisition/components/iconvalue/AcquisitionIconValueView;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/iconvalue/model/AcquisitionIconValueVO;)Lbr/com/xpinc/acquisition/components/iconvalue/AcquisitionIconValueView;", "ColorUtils", "Landroid/content/Context;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionIconValueBuilder {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    public AcquisitionIconValueBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }

    public final AcquisitionIconValueView IsEnabledMessage(AcquisitionIconValueVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionIconValueView acquisitionIconValueView = new AcquisitionIconValueView(this.ColorUtilsCompanion, null, p0.getStyles().getTheme(), 2, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 8388611;
        acquisitionIconValueView.setLayoutParams(layoutParams);
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(acquisitionIconValueView, new AcquisitionComponentSpacingVO(0, 0, R.dimen._CREATION, R.dimen._CREATION, 3, null));
        acquisitionIconValueView.setVo(p0);
        int i2 = ColorUtilsCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionIconValueView;
    }
}
