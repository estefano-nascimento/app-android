package br.com.xpinc.pix.pix_charge.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.labelvalue.SomaXpInfoSheetView;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class LayoutQrcodeToShareBinding extends ViewDataBinding {
    public final SomaXpInfoSheetView ColorUtils;
    public final SomaXpInfoSheetView ColorUtilsCompanion;
    public final SomaXpInfoSheetView FlutterError;
    public final SomaXpInfoSheetView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final SomaTextView ToggleMessage;

    @Bindable
    protected PixChargeQrCodeViewModel ToggleMessageCompanion;
    public final LinearLayout WakelockPlusApi;

    public abstract void IsEnabledMessage(PixChargeQrCodeViewModel pixChargeQrCodeViewModel);

    protected LayoutQrcodeToShareBinding(Object obj, View view, SomaXpInfoSheetView somaXpInfoSheetView, SomaXpInfoSheetView somaXpInfoSheetView2, SomaXpInfoSheetView somaXpInfoSheetView3, SomaXpInfoSheetView somaXpInfoSheetView4, ImageView imageView, LinearLayout linearLayout, SomaTextView somaTextView, View view2) {
        super(obj, view, 2);
        this.IsEnabledMessage = somaXpInfoSheetView;
        this.ColorUtils = somaXpInfoSheetView2;
        this.FlutterError = somaXpInfoSheetView3;
        this.ColorUtilsCompanion = somaXpInfoSheetView4;
        this.IsEnabledMessageCompanion = imageView;
        this.WakelockPlusApi = linearLayout;
        this.ToggleMessage = somaTextView;
        this.Messages_gKt = view2;
    }
}
