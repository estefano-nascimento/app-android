package br.com.xpinc.commons.xpuzzle.components.renderer;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.commons.xpuzzle.view.imagecellitem.ImageCellItemView;
import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u000b\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001a\u0010\f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/components/renderer/ImageCellItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xpinc/commons/xpuzzle/view/imagecellitem/ImageCellItemView;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "p1", "<init>", "(Lbr/com/xpinc/commons/xpuzzle/view/imagecellitem/ImageCellItemView;Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;)V", "FlutterError", "Lbr/com/xpinc/commons/xpuzzle/view/imagecellitem/ImageCellItemView;", "()Lbr/com/xpinc/commons/xpuzzle/view/imagecellitem/ImageCellItemView;", "IsEnabledMessage", "ColorUtilsCompanion", "Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;", "ColorUtils", "()Lbr/com/xpinc/mobile/commons/analytics/IAnalytics;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ImageCellItemViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final IAnalytics ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final ImageCellItemView IsEnabledMessage;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageCellItemViewHolder(ImageCellItemView imageCellItemView, IAnalytics iAnalytics) {
        super(imageCellItemView);
        Intrinsics.checkNotNullParameter(imageCellItemView, "");
        Intrinsics.checkNotNullParameter(iAnalytics, "");
        this.IsEnabledMessage = imageCellItemView;
        this.ColorUtilsCompanion = iAnalytics;
    }

    public final ImageCellItemView FlutterError() {
        ImageCellItemView imageCellItemView;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            imageCellItemView = this.IsEnabledMessage;
            int i4 = 39 / 0;
        } else {
            imageCellItemView = this.IsEnabledMessage;
        }
        int i5 = i2 + 85;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return imageCellItemView;
    }

    public final IAnalytics ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
