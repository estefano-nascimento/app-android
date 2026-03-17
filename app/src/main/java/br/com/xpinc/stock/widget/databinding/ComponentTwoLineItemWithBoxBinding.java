package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;

/* JADX INFO: loaded from: classes9.dex */
public final class ComponentTwoLineItemWithBoxBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final TextView ColorUtils;
    public final EditText ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError();
            throw null;
        }
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i3 = IsEnabledMessage + 29;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 10 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private ComponentTwoLineItemWithBoxBinding(ConstraintLayout constraintLayout, EditText editText, TextView textView) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = editText;
        this.ColorUtils = textView;
    }

    public static ComponentTwoLineItemWithBoxBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessage + 91;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            i = R.layout.ArtificialStackFrames;
            z = true;
        } else {
            i = R.layout.ArtificialStackFrames;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        return IsEnabledMessage(viewInflate);
    }

    private static ComponentTwoLineItemWithBoxBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id._BOUNDARY;
        EditText editText = (EditText) ViewBindings.findChildViewById(view, i2);
        if (editText != null) {
            int i3 = IsEnabledMessage + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.MediaBrowserCompatMediaItem1;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                ComponentTwoLineItemWithBoxBinding componentTwoLineItemWithBoxBinding = new ComponentTwoLineItemWithBoxBinding((ConstraintLayout) view, editText, textView);
                int i5 = IsEnabledMessageCompanion + 23;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    return componentTwoLineItemWithBoxBinding;
                }
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.FlutterError;
        int i4 = i3 + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
