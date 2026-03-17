package br.com.xp.dynamic.presentation.adapter.renderers;

import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.dynamic.component.XPDynamicProductAssetDetailHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xp/dynamic/presentation/adapter/renderers/ProductAssetDetailHeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lbr/com/xp/dynamic/component/XPDynamicProductAssetDetailHeader;", "item", "<init>", "(Lbr/com/xp/dynamic/component/XPDynamicProductAssetDetailHeader;)V", "Lbr/com/xp/dynamic/component/XPDynamicProductAssetDetailHeader;", "getItem", "()Lbr/com/xp/dynamic/component/XPDynamicProductAssetDetailHeader;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ProductAssetDetailHeaderViewHolder extends RecyclerView.ViewHolder {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final XPDynamicProductAssetDetailHeader item;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductAssetDetailHeaderViewHolder(XPDynamicProductAssetDetailHeader xPDynamicProductAssetDetailHeader) {
        super(xPDynamicProductAssetDetailHeader);
        Intrinsics.checkNotNullParameter(xPDynamicProductAssetDetailHeader, "");
        this.item = xPDynamicProductAssetDetailHeader;
    }

    public final XPDynamicProductAssetDetailHeader getItem() {
        int i = 2 % 2;
        int i2 = ColorUtils + 85;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        XPDynamicProductAssetDetailHeader xPDynamicProductAssetDetailHeader = this.item;
        int i5 = i3 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return xPDynamicProductAssetDetailHeader;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
