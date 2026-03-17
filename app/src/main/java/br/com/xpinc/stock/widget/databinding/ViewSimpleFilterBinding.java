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
public final class ViewSimpleFilterBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout FlutterError;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 85;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
            int i3 = 68 / 0;
        } else {
            constraintLayoutIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = ColorUtilsCompanion + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private ViewSimpleFilterBinding(ConstraintLayout constraintLayout, TextView textView) {
        this.FlutterError = constraintLayout;
        this.IsEnabledMessageCompanion = textView;
    }

    public static ViewSimpleFilterBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 119;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IPostMessageServiceDefault, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSimpleFilterBinding viewSimpleFilterBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewSimpleFilterBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static ViewSimpleFilterBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 109;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.MediaBrowserCompatMediaItem;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
        if (textView != null) {
            ViewSimpleFilterBinding viewSimpleFilterBinding = new ViewSimpleFilterBinding((ConstraintLayout) view, textView);
            int i5 = ColorUtilsCompanion + 75;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 == 0) {
                return viewSimpleFilterBinding;
            }
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
        return constraintLayout;
    }
}
