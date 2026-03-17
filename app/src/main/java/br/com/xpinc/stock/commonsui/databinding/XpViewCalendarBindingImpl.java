package br.com.xpinc.stock.commonsui.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.stock.commonsui.R;

/* JADX INFO: loaded from: classes3.dex */
public class XpViewCalendarBindingImpl extends XpViewCalendarBinding {
    private static final ViewDataBinding.IncludedLayouts ColorUtils = null;
    private static final SparseIntArray ColorUtilsCompanion;
    private static int Messages_gKt = 1;
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    private long FlutterError;
    private final LinearLayout ToggleMessage;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        ColorUtilsCompanion = sparseIntArray;
        sparseIntArray.put(R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, 1);
        sparseIntArray.put(R.id.ColorUtils, 2);
        int i = WakelockPlusApi + 115;
        WakelockPlusApiCompanion = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    public XpViewCalendarBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 3, ColorUtils, ColorUtilsCompanion));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private XpViewCalendarBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        ItemDaysHeaderBinding itemDaysHeaderBindingFlutterError;
        RecyclerView recyclerView = (RecyclerView) objArr[2];
        Object obj = objArr[1];
        if (obj != null) {
            int i = ToggleMessageCompanion + 97;
            Messages_gKt = i % 128;
            if (i % 2 != 0) {
                itemDaysHeaderBindingFlutterError = ItemDaysHeaderBinding.FlutterError((View) obj);
            } else {
                ItemDaysHeaderBinding.FlutterError((View) obj);
                throw null;
            }
        } else {
            int i2 = ToggleMessageCompanion + 49;
            Messages_gKt = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
            itemDaysHeaderBindingFlutterError = null;
        }
        super(dataBindingComponent, view, recyclerView, itemDaysHeaderBindingFlutterError);
        this.FlutterError = -1L;
        LinearLayout linearLayout = (LinearLayout) objArr[0];
        this.ToggleMessage = linearLayout;
        linearLayout.setTag(null);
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
        int i3 = ToggleMessageCompanion + 41;
        int i4 = i3 % 128;
        Messages_gKt = i4;
        int i5 = i3 % 2;
        int i6 = i4 + 15;
        ToggleMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return true;
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = ToggleMessageCompanion + 79;
        Messages_gKt = i4 % 128;
        return i4 % 2 == 0;
    }
}
