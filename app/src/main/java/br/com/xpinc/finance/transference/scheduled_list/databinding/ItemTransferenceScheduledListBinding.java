package br.com.xpinc.finance.transference.scheduled_list.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.finance.transference.scheduled_list.R;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemTransferenceScheduledListBinding extends ViewDataBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaXpInfoSheetView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final SomaXpInfoSheetView FlutterError;
    public final SomaXpInfoSheetView IsEnabledMessage;
    public final SomaXpInfoSheetView IsEnabledMessageCompanion;

    protected ItemTransferenceScheduledListBinding(Object obj, View view, SomaButton somaButton, SomaXpInfoSheetView somaXpInfoSheetView, SomaXpInfoSheetView somaXpInfoSheetView2, SomaXpInfoSheetView somaXpInfoSheetView3, SomaXpInfoSheetView somaXpInfoSheetView4) {
        super(obj, view, 0);
        this.ColorUtilsCompanion = somaButton;
        this.FlutterError = somaXpInfoSheetView;
        this.IsEnabledMessageCompanion = somaXpInfoSheetView2;
        this.ColorUtils = somaXpInfoSheetView3;
        this.IsEnabledMessage = somaXpInfoSheetView4;
    }

    public static ItemTransferenceScheduledListBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 91;
        Messages_gKt = i2 % 128;
        ItemTransferenceScheduledListBinding itemTransferenceScheduledListBindingFlutterError = FlutterError(layoutInflater, viewGroup, i2 % 2 == 0, DataBindingUtil.getDefaultComponent());
        int i3 = Messages_gKt + 83;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return itemTransferenceScheduledListBindingFlutterError;
        }
        throw null;
    }

    @Deprecated
    private static ItemTransferenceScheduledListBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 117;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ItemTransferenceScheduledListBinding itemTransferenceScheduledListBinding = (ItemTransferenceScheduledListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IsEnabledMessageCompanion, viewGroup, false, obj);
        int i4 = WakelockPlusApiCompanion + 45;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return itemTransferenceScheduledListBinding;
        }
        throw null;
    }
}
