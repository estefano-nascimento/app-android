package br.com.xpinc.widgets.shared.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.widgets.shared.R;
import com.xpinc.soma.cells.SomaCellDraggable;

/* JADX INFO: loaded from: classes9.dex */
public final class ItemEditBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final LinearLayout ColorUtils;
    public final View IsEnabledMessage;
    public final SomaCellDraggable IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        LinearLayout linearLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = FlutterError + 125;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutIsEnabledMessage;
    }

    private ItemEditBinding(LinearLayout linearLayout, SomaCellDraggable somaCellDraggable, View view) {
        this.ColorUtils = linearLayout;
        this.IsEnabledMessageCompanion = somaCellDraggable;
        this.IsEnabledMessage = view;
    }

    public static ItemEditBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ItemEditBinding itemEditBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = ColorUtilsCompanion + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 31 / 0;
        }
        return itemEditBindingIsEnabledMessage;
    }

    private static ItemEditBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ItemEditBinding itemEditBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtilsCompanion, (ViewGroup) null, false));
        int i4 = ColorUtilsCompanion + 93;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return itemEditBindingIsEnabledMessage;
        }
        throw null;
    }

    private static ItemEditBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessageCompanion;
        SomaCellDraggable somaCellDraggable = (SomaCellDraggable) ViewBindings.findChildViewById(view, i4);
        if (somaCellDraggable != null) {
            int i5 = ColorUtilsCompanion + 107;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.FlutterError;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
            if (viewFindChildViewById != null) {
                ItemEditBinding itemEditBinding = new ItemEditBinding((LinearLayout) view, somaCellDraggable, viewFindChildViewById);
                int i7 = ColorUtilsCompanion + 77;
                FlutterError = i7 % 128;
                int i8 = i7 % 2;
                return itemEditBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final LinearLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 125;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
