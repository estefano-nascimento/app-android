package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cells.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ItemSomaXpValidationBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final LinearLayout ColorUtils;
    public final ImageView FlutterError;
    public final SomaTextView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ItemSomaXpValidationBinding(LinearLayout linearLayout, ImageView imageView, SomaTextView somaTextView) {
        this.ColorUtils = linearLayout;
        this.FlutterError = imageView;
        this.IsEnabledMessage = somaTextView;
    }

    public static ItemSomaXpValidationBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ItemSomaXpValidationBinding itemSomaXpValidationBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false));
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return itemSomaXpValidationBindingIsEnabledMessage;
    }

    private static ItemSomaXpValidationBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ToggleMessage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            i4 = R.id.IEngagementSignalsCallbackStubProxy;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                ItemSomaXpValidationBinding itemSomaXpValidationBinding = new ItemSomaXpValidationBinding((LinearLayout) view, imageView, somaTextView);
                int i5 = IsEnabledMessageCompanion + 33;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return itemSomaXpValidationBinding;
                }
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.ColorUtils;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
