package br.com.xpinc.mobile.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cards.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class SomaXpCardStockLabelValueBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    private final LinearLayout IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 121;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = Messages_gKt + 111;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private SomaXpCardStockLabelValueBinding(LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3) {
        this.IsEnabledMessage = linearLayout;
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
        this.ColorUtils = somaTextView3;
    }

    public static SomaXpCardStockLabelValueBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 29;
        ToggleMessageCompanion = i2 % 128;
        return ColorUtilsCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.WakelockPlusApiCompanioncodec2 : R.layout.WakelockPlusApiCompanioncodec2, viewGroup, false));
    }

    private static SomaXpCardStockLabelValueBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.AudioAttributesCompatParcelizer;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = ToggleMessageCompanion + 45;
            Messages_gKt = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.write;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                int i5 = Messages_gKt + 125;
                ToggleMessageCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    i2 = R.id.MediaBrowserCompat;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView2 != null) {
                        i2 = R.id.MediaBrowserCompatApi21Impl;
                        SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView3 != null) {
                            return new SomaXpCardStockLabelValueBinding((LinearLayout) view, imageView, somaTextView, somaTextView2, somaTextView3);
                        }
                    }
                } else {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 9;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayout = this.IsEnabledMessage;
        int i4 = i3 + 83;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return linearLayout;
    }
}
