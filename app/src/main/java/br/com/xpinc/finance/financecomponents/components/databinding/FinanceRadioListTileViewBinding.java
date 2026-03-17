package br.com.xpinc.finance.financecomponents.components.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.finance.financecomponents.components.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class FinanceRadioListTileViewBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int Messages_gKt = 1;
    public final SomaTextView ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ImageView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FinanceRadioListTileViewBinding(ConstraintLayout constraintLayout, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = imageView;
        this.ColorUtils = somaTextView;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static FinanceRadioListTileViewBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        FinanceRadioListTileViewBinding financeRadioListTileViewBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = Messages_gKt + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return financeRadioListTileViewBindingColorUtilsCompanion;
    }

    private static FinanceRadioListTileViewBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 25;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i4);
        if (imageView != null) {
            i4 = R.id.ColorUtilsCompanion;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                i4 = R.id.WakelockPlusApi;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView2 != null) {
                    FinanceRadioListTileViewBinding financeRadioListTileViewBinding = new FinanceRadioListTileViewBinding((ConstraintLayout) view, imageView, somaTextView, somaTextView2);
                    int i5 = Messages_gKt + 7;
                    FlutterError = i5 % 128;
                    if (i5 % 2 == 0) {
                        return financeRadioListTileViewBinding;
                    }
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 47;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i3 + 81;
        Messages_gKt = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
