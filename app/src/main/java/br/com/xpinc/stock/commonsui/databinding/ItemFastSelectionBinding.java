package br.com.xpinc.stock.commonsui.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.commonsui.R;

/* JADX INFO: loaded from: classes3.dex */
public final class ItemFastSelectionBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final ConstraintLayout ColorUtils;
    public final TextView FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ItemFastSelectionBinding(ConstraintLayout constraintLayout, TextView textView) {
        this.ColorUtils = constraintLayout;
        this.FlutterError = textView;
    }

    public static ItemFastSelectionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 15;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ItemFastSelectionBinding itemFastSelectionBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false));
        int i4 = ColorUtilsCompanion + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return itemFastSelectionBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ItemFastSelectionBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = R.id.ICustomTabsCallbackStubProxy;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
            if (textView != null) {
                ItemFastSelectionBinding itemFastSelectionBinding = new ItemFastSelectionBinding((ConstraintLayout) view, textView);
                int i4 = IsEnabledMessage + 13;
                ColorUtilsCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    return itemFastSelectionBinding;
                }
                obj.hashCode();
                throw null;
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        obj.hashCode();
        throw null;
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
