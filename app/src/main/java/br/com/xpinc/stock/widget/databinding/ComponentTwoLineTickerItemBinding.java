package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ComponentTwoLineTickerItemBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final ConstraintLayout ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        if (i3 != 0) {
            int i4 = 53 / 0;
        }
        return constraintLayoutColorUtils;
    }

    private ComponentTwoLineTickerItemBinding(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtilsCompanion = textView2;
    }

    public static ComponentTwoLineTickerItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 111;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApiCompanionExternalSyntheticLambda0, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtilsCompanion(viewInflate);
    }

    private static ComponentTwoLineTickerItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id._BOUNDARY;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
        if (textView != null) {
            i4 = R.id.MediaBrowserCompatMediaItem1;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
            if (textView2 != null) {
                ComponentTwoLineTickerItemBinding componentTwoLineTickerItemBinding = new ComponentTwoLineTickerItemBinding((ConstraintLayout) view, textView, textView2);
                int i5 = FlutterError + 109;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 49 / 0;
                }
                return componentTwoLineTickerItemBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
