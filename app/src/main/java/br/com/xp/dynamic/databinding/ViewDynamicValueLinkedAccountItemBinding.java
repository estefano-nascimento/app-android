package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicValueLinkedAccountItemBinding implements ViewBinding {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    public final ImageView ColorUtils;
    public final TextView ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final View IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 73;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewDynamicValueLinkedAccountItemBinding(ConstraintLayout constraintLayout, ImageView imageView, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, View view) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.ColorUtils = imageView;
        this.FlutterError = constraintLayout2;
        this.ColorUtilsCompanion = textView;
        this.IsEnabledMessageCompanion = textView2;
        this.IsEnabledMessage = view;
    }

    public static ViewDynamicValueLinkedAccountItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 95;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicValueLinkedAccountItemBinding viewDynamicValueLinkedAccountItemBindingFlutterError = FlutterError(layoutInflater);
        int i4 = ToggleMessage + 65;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicValueLinkedAccountItemBindingFlutterError;
    }

    private static ViewDynamicValueLinkedAccountItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 29;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicValueLinkedAccountItemBinding viewDynamicValueLinkedAccountItemBindingColorUtils = ColorUtils(layoutInflater.inflate(R.layout.MediaBrowserCompatItemCallback, (ViewGroup) null, false));
        int i4 = ToggleMessage + 83;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicValueLinkedAccountItemBindingColorUtils;
    }

    private static ViewDynamicValueLinkedAccountItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 49;
        ToggleMessageCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        int i3 = R.id.IPostMessageServiceDefault;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
        if (imageView != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            i3 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
            if (textView != null) {
                int i4 = ToggleMessageCompanion + 61;
                ToggleMessage = i4 % 128;
                int i5 = i4 % 2;
                i3 = R.id.MediaBrowserCompatItemReceiver;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i3);
                if (textView2 != null) {
                    int i6 = ToggleMessage + 57;
                    ToggleMessageCompanion = i6 % 128;
                    if (i6 % 2 != 0) {
                        ViewBindings.findChildViewById(view, R.id.MediaDescriptionCompatBuilder);
                        throw null;
                    }
                    i3 = R.id.MediaDescriptionCompatBuilder;
                    View viewFindChildViewById = ViewBindings.findChildViewById(view, i3);
                    if (viewFindChildViewById != null) {
                        return new ViewDynamicValueLinkedAccountItemBinding(constraintLayout, imageView, constraintLayout, textView, textView2, viewFindChildViewById);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 125;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i5 = i2 + 117;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
