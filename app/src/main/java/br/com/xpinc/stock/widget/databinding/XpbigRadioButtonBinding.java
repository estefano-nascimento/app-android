package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;

/* JADX INFO: loaded from: classes9.dex */
public final class XpbigRadioButtonBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int Messages_gKt = 1;
    public final ImageView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 77;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private XpbigRadioButtonBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ImageView imageView, TextView textView) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = constraintLayout2;
        this.ColorUtils = imageView;
        this.IsEnabledMessageCompanion = textView;
    }

    public static XpbigRadioButtonBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.IPostMessageService_Parcel, viewGroup, false);
        viewGroup.addView(viewInflate);
        return FlutterError(viewInflate);
    }

    private static XpbigRadioButtonBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i3 = R.id.read;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
        if (imageView != null) {
            int i4 = Messages_gKt + 19;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            i3 = R.id.IMediaControllerCallbackDefault;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
            if (textView != null) {
                XpbigRadioButtonBinding xpbigRadioButtonBinding = new XpbigRadioButtonBinding(constraintLayout, constraintLayout, imageView, textView);
                int i6 = IsEnabledMessage + 55;
                Messages_gKt = i6 % 128;
                int i7 = i6 % 2;
                return xpbigRadioButtonBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        throw null;
    }
}
