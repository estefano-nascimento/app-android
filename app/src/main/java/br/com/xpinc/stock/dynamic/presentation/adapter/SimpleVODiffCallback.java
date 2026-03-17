package br.com.xpinc.stock.dynamic.presentation.adapter;

import androidx.recyclerview.widget.DiffUtil;
import br.com.xpinc.stock.dynamic.data.model.SimpleVO;
import br.com.xpinc.stock.dynamic.domain.DynamicComparable;
import java.util.AbstractMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/SimpleVODiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$Callback;", "", "p0", "p1", "", "areItemsTheSame", "(II)Z", "getOldListSize", "()I", "getNewListSize", "areContentsTheSame", "", "Lbr/com/xpinc/stock/dynamic/data/model/SimpleVO;", "IsEnabledMessage", "Ljava/util/List;", "ColorUtils", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SimpleVODiffCallback extends DiffUtil.Callback {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<SimpleVO> ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final List<SimpleVO> ColorUtils;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int p0, int p1) {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        try {
            if (i2 % 2 != 0) {
                Intrinsics.areEqual(this.ColorUtils.get(p0).getKey(), this.ColorUtilsCompanion.get(p1).getKey());
                throw null;
            }
            boolean zAreEqual = Intrinsics.areEqual(this.ColorUtils.get(p0).getKey(), this.ColorUtilsCompanion.get(p1).getKey());
            int i3 = ColorUtilsCompanion + 71;
            FlutterError = i3 % 128;
            if (i3 % 2 != 0) {
                return zAreEqual;
            }
            throw null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        int i = 2 % 2;
        int i2 = FlutterError + 9;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils.size();
        }
        this.ColorUtils.size();
        throw null;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtilsCompanion.size();
            throw null;
        }
        int size = this.ColorUtilsCompanion.size();
        int i3 = ColorUtilsCompanion + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return size;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int p0, int p1) {
        boolean zContentEquals;
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            this.ColorUtils.size();
            throw null;
        }
        if (p0 >= this.ColorUtils.size() || p1 >= this.ColorUtilsCompanion.size() || !StringsKt.equals(this.ColorUtils.get(p0).getTitle(), this.ColorUtilsCompanion.get(p1).getTitle(), true)) {
            return false;
        }
        Object value = this.ColorUtils.get(p0).getValue();
        Object value2 = this.ColorUtilsCompanion.get(p1).getValue();
        if (!((value instanceof AbstractMap) && (value2 instanceof AbstractMap)) && (value instanceof DynamicComparable)) {
            int i3 = ColorUtilsCompanion + 9;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            zContentEquals = ((DynamicComparable) value).contentEquals(value2);
        } else {
            zContentEquals = Intrinsics.areEqual(value, value2);
        }
        int i5 = ColorUtilsCompanion + 109;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return zContentEquals;
    }
}
