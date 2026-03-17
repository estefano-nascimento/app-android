package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.cells.SomaCellItemView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemTransactionsBinding extends ViewDataBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaCellItemView ColorUtils;
    public final ItemTransactionSkeletonBinding ColorUtilsCompanion;
    public final SomaCellItemView FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final SomaCellItemView ToggleMessage;
    public final FrameLayout ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;

    protected ItemTransactionsBinding(Object obj, View view, ItemTransactionSkeletonBinding itemTransactionSkeletonBinding, LinearLayout linearLayout, LinearLayout linearLayout2, SomaCellItemView somaCellItemView, SomaCellItemView somaCellItemView2, SomaCellItemView somaCellItemView3, SomaTextView somaTextView, FrameLayout frameLayout) {
        super(obj, view, 1);
        this.ColorUtilsCompanion = itemTransactionSkeletonBinding;
        this.IsEnabledMessage = linearLayout;
        this.IsEnabledMessageCompanion = linearLayout2;
        this.FlutterError = somaCellItemView;
        this.ColorUtils = somaCellItemView2;
        this.ToggleMessage = somaCellItemView3;
        this.WakelockPlusApi = somaTextView;
        this.ToggleMessageCompanion = frameLayout;
    }

    public static ItemTransactionsBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 109;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ItemTransactionsBinding itemTransactionsBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = Messages_gKt + 77;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return itemTransactionsBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Deprecated
    private static ItemTransactionsBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i;
        boolean z2;
        int i2 = 2 % 2;
        int i3 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.IEngagementSignalsCallbackStub;
            z2 = true;
        } else {
            i = R.layout.IEngagementSignalsCallbackStub;
            z2 = false;
        }
        ItemTransactionsBinding itemTransactionsBinding = (ItemTransactionsBinding) ViewDataBinding.inflateInternal(layoutInflater, i, viewGroup, z2, obj);
        int i4 = Messages_gKt + 49;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return itemTransactionsBinding;
    }
}
