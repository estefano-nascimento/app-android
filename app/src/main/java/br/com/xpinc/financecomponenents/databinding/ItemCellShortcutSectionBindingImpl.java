package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes3.dex */
public class ItemCellShortcutSectionBindingImpl extends ItemCellShortcutSectionBinding {
    private static final SparseIntArray ColorUtilsCompanion = null;
    private static final ViewDataBinding.IncludedLayouts IsEnabledMessage = null;
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private long FlutterError;

    public ItemCellShortcutSectionBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 1, IsEnabledMessage, ColorUtilsCompanion));
    }

    private ItemCellShortcutSectionBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (RecyclerView) objArr[0]);
        this.FlutterError = -1L;
        this.ColorUtils.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.FlutterError = 1L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.FlutterError != 0;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.FlutterError = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean setVariable(int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 101;
        int i4 = i3 % 128;
        IsEnabledMessageCompanion = i4;
        boolean z = i3 % 2 == 0;
        int i5 = i4 + 41;
        Messages_gKt = i5 % 128;
        if (i5 % 2 != 0) {
            return z;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = Messages_gKt + 35;
        int i5 = i4 % 128;
        IsEnabledMessageCompanion = i5;
        int i6 = i4 % 2;
        int i7 = i5 + 97;
        Messages_gKt = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }
}
