package br.com.xpinc.financecomponenents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import com.xpinc.soma.cards.SomaCardBankInfo;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ItemPortabilitySectionBinding extends ViewDataBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaCardBankInfo ColorUtils;
    public final LinearLayout ColorUtilsCompanion;
    public final FrameLayout FlutterError;
    public final LinkText IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    protected ItemPortabilitySectionBinding(Object obj, View view, LinkText linkText, LinearLayout linearLayout, SomaCardBankInfo somaCardBankInfo, SomaTextView somaTextView, FrameLayout frameLayout) {
        super(obj, view, 0);
        this.IsEnabledMessage = linkText;
        this.ColorUtilsCompanion = linearLayout;
        this.ColorUtils = somaCardBankInfo;
        this.IsEnabledMessageCompanion = somaTextView;
        this.FlutterError = frameLayout;
    }

    public static ItemPortabilitySectionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 19;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ItemPortabilitySectionBinding itemPortabilitySectionBindingFlutterError = FlutterError(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
        int i4 = WakelockPlusApiCompanion + 115;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return itemPortabilitySectionBindingFlutterError;
    }

    @Deprecated
    private static ItemPortabilitySectionBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 67;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ItemPortabilitySectionBinding itemPortabilitySectionBinding = (ItemPortabilitySectionBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.IEngagementSignalsCallback_Parcel, viewGroup, false, obj);
        int i4 = WakelockPlusApiCompanion + 51;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            return itemPortabilitySectionBinding;
        }
        throw null;
    }
}
