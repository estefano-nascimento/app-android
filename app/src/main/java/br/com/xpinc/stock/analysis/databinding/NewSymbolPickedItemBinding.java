package br.com.xpinc.stock.analysis.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.analysis.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class NewSymbolPickedItemBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int ToggleMessageCompanion = 1;
    public final LinearLayout ColorUtils;
    public final ImageView ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessageCompanion + 51;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private NewSymbolPickedItemBinding(ConstraintLayout constraintLayout, ImageView imageView, LinearLayout linearLayout, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = imageView;
        this.ColorUtils = linearLayout;
        this.FlutterError = somaTextView;
    }

    public static NewSymbolPickedItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        NewSymbolPickedItemBinding newSymbolPickedItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.WakelockPlusApiCompanioncodec2, viewGroup, false));
        int i4 = ToggleMessageCompanion + 43;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 86 / 0;
        }
        return newSymbolPickedItemBindingIsEnabledMessageCompanion;
    }

    private static NewSymbolPickedItemBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ICustomTabsCallback;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            i4 = R.id.ICustomTabsServiceStub;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i4);
            if (linearLayout != null) {
                i4 = R.id.read;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView != null) {
                    NewSymbolPickedItemBinding newSymbolPickedItemBinding = new NewSymbolPickedItemBinding((ConstraintLayout) view, imageView, linearLayout, somaTextView);
                    int i5 = IsEnabledMessage + 39;
                    ToggleMessageCompanion = i5 % 128;
                    int i6 = i5 % 2;
                    return newSymbolPickedItemBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 101;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
