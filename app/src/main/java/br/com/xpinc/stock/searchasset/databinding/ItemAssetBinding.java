package br.com.xpinc.stock.searchasset.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.searchasset.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class ItemAssetBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApi = 1;
    public final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final LinearLayoutCompat FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaTextView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 53;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 3;
        WakelockPlusApi = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ItemAssetBinding(ConstraintLayout constraintLayout, LinearLayoutCompat linearLayoutCompat, ImageView imageView, ConstraintLayout constraintLayout2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.ToggleMessage = constraintLayout;
        this.FlutterError = linearLayoutCompat;
        this.IsEnabledMessage = imageView;
        this.ColorUtils = constraintLayout2;
        this.ColorUtilsCompanion = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static ItemAssetBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 45;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ItemAssetBinding itemAssetBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.FlutterError, viewGroup, false));
        int i4 = ToggleMessageCompanion + 7;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            return itemAssetBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ItemAssetBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.IsEnabledMessageCompanion;
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(view, i2);
        if (linearLayoutCompat != null) {
            int i3 = WakelockPlusApi + 65;
            ToggleMessageCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            i2 = R.id.ToggleMessage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
            if (imageView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i2 = R.id.WakelockPlusApiCodec;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    i2 = R.id.ICustomTabsCallbackDefault;
                    SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                    if (somaTextView2 != null) {
                        ItemAssetBinding itemAssetBinding = new ItemAssetBinding(constraintLayout, linearLayoutCompat, imageView, constraintLayout, somaTextView, somaTextView2);
                        int i4 = WakelockPlusApi + 91;
                        ToggleMessageCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        return itemAssetBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 89;
        int i3 = i2 % 128;
        WakelockPlusApi = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i3 + 81;
        ToggleMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 95 / 0;
        }
        return constraintLayout;
    }
}
