package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public class ItemTransactionSkeletonBindingImpl extends ItemTransactionSkeletonBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtilsCompanion = null;
    private static final SparseIntArray FlutterError = null;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;
    private final LinearLayout ColorUtils;
    private final ShimmerFrameLayout IsEnabledMessage;
    private long IsEnabledMessageCompanion;
    private final ItemCellTransactionSkeletonBinding Messages_gKt;
    private final ItemCellTransactionSkeletonBinding WakelockPlusApi;
    private final ItemCellTransactionSkeletonBinding WakelockPlusApiCompanion;

    public ItemTransactionSkeletonBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 5, ColorUtilsCompanion, FlutterError));
    }

    private ItemTransactionSkeletonBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        ItemCellTransactionSkeletonBinding itemCellTransactionSkeletonBindingColorUtilsCompanion;
        ItemCellTransactionSkeletonBinding itemCellTransactionSkeletonBindingColorUtilsCompanion2;
        super(dataBindingComponent, view);
        this.IsEnabledMessageCompanion = -1L;
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArr[0];
        this.IsEnabledMessage = shimmerFrameLayout;
        Object obj = null;
        shimmerFrameLayout.setTag(null);
        LinearLayout linearLayout = (LinearLayout) objArr[1];
        this.ColorUtils = linearLayout;
        linearLayout.setTag(null);
        Object obj2 = objArr[2];
        this.Messages_gKt = obj2 != null ? ItemCellTransactionSkeletonBinding.ColorUtilsCompanion((View) obj2) : null;
        Object obj3 = objArr[3];
        if (obj3 != null) {
            int i = ToggleMessage + 91;
            ToggleMessageCompanion = i % 128;
            if (i % 2 == 0) {
                itemCellTransactionSkeletonBindingColorUtilsCompanion = ItemCellTransactionSkeletonBinding.ColorUtilsCompanion((View) obj3);
                int i2 = 77 / 0;
            } else {
                itemCellTransactionSkeletonBindingColorUtilsCompanion = ItemCellTransactionSkeletonBinding.ColorUtilsCompanion((View) obj3);
            }
            int i3 = 2 % 2;
        } else {
            itemCellTransactionSkeletonBindingColorUtilsCompanion = null;
        }
        this.WakelockPlusApi = itemCellTransactionSkeletonBindingColorUtilsCompanion;
        Object obj4 = objArr[4];
        if (obj4 != null) {
            int i4 = ToggleMessageCompanion + 71;
            ToggleMessage = i4 % 128;
            if (i4 % 2 != 0) {
                itemCellTransactionSkeletonBindingColorUtilsCompanion2 = ItemCellTransactionSkeletonBinding.ColorUtilsCompanion((View) obj4);
                int i5 = 18 / 0;
            } else {
                itemCellTransactionSkeletonBindingColorUtilsCompanion2 = ItemCellTransactionSkeletonBinding.ColorUtilsCompanion((View) obj4);
            }
        } else {
            itemCellTransactionSkeletonBindingColorUtilsCompanion2 = null;
        }
        this.WakelockPlusApiCompanion = itemCellTransactionSkeletonBindingColorUtilsCompanion2;
        setRootTag(view);
        invalidateAll();
        int i6 = ToggleMessageCompanion + 5;
        ToggleMessage = i6 % 128;
        if (i6 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.IsEnabledMessageCompanion != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.IsEnabledMessageCompanion = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 49;
        int i4 = i3 % 128;
        ToggleMessage = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 121;
        ToggleMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            return true;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessage + 75;
        int i5 = i4 % 128;
        ToggleMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 101;
        ToggleMessage = i7 % 128;
        if (i7 % 2 != 0) {
            int i8 = 66 / 0;
        }
        return false;
    }
}
