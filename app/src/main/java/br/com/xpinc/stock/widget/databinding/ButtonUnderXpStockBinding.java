package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;

/* JADX INFO: loaded from: classes9.dex */
public final class ButtonUnderXpStockBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    public final View FlutterError;
    public final TextView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ButtonUnderXpStockBinding(ConstraintLayout constraintLayout, TextView textView, View view) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.IsEnabledMessage = textView;
        this.FlutterError = view;
    }

    public static ButtonUnderXpStockBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 61;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        ButtonUnderXpStockBinding buttonUnderXpStockBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ColorUtils + 73;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return buttonUnderXpStockBindingIsEnabledMessage;
    }

    private static ButtonUnderXpStockBinding IsEnabledMessage(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.MediaBrowserCompatSearchResultReceiver;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
            if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i3 = R.id.MediaControllerCompat))) != null) {
                ButtonUnderXpStockBinding buttonUnderXpStockBinding = new ButtonUnderXpStockBinding((ConstraintLayout) view, textView, viewFindChildViewById);
                int i4 = ColorUtilsCompanion + 51;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                return buttonUnderXpStockBinding;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        if (i3 == 0) {
            int i4 = 95 / 0;
        }
        return constraintLayout;
    }
}
