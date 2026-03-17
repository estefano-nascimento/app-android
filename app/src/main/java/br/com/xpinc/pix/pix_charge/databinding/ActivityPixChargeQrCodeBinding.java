package br.com.xpinc.pix.pix_charge.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.pix.pix_charge.qrcode.presentation.PixChargeQrCodeViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ActivityPixChargeQrCodeBinding extends ViewDataBinding {
    public final LayoutQrcodeToShareBinding ColorUtils;
    public final SomaButton ColorUtilsCompanion;

    @Bindable
    protected PixChargeQrCodeViewModel FlutterError;
    public final LinearLayout IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaButton Messages_gKt;
    public final SomaTextView WakelockPlusApi;

    public abstract void ColorUtilsCompanion(PixChargeQrCodeViewModel pixChargeQrCodeViewModel);

    protected ActivityPixChargeQrCodeBinding(Object obj, View view, ImageView imageView, LinearLayout linearLayout, LayoutQrcodeToShareBinding layoutQrcodeToShareBinding, SomaButton somaButton, SomaButton somaButton2, SomaTextView somaTextView) {
        super(obj, view, 2);
        this.IsEnabledMessageCompanion = imageView;
        this.IsEnabledMessage = linearLayout;
        this.ColorUtils = layoutQrcodeToShareBinding;
        this.ColorUtilsCompanion = somaButton;
        this.Messages_gKt = somaButton2;
        this.WakelockPlusApi = somaTextView;
    }
}
