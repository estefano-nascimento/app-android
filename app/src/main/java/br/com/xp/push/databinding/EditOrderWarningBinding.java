package br.com.xp.push.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.push.R;

/* JADX INFO: loaded from: classes3.dex */
public final class EditOrderWarningBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessageCompanion = 1;
    public final TextView ColorUtils;
    public final ImageView FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = ToggleMessageCompanion + 61;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 1 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private EditOrderWarningBinding(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, TextView textView2) {
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = imageView;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtils = textView2;
    }

    public static EditOrderWarningBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsCallbackStub;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i2);
        if (imageView != null) {
            int i3 = ToggleMessageCompanion + 93;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 == 0) {
                i2 = R.id.IPostMessageServiceStub;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
                if (textView != null) {
                    i2 = R.id.INotificationSideChannelDefault;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i2);
                    if (textView2 != null) {
                        EditOrderWarningBinding editOrderWarningBinding = new EditOrderWarningBinding((ConstraintLayout) view, imageView, textView, textView2);
                        int i4 = ToggleMessageCompanion + 33;
                        ColorUtilsCompanion = i4 % 128;
                        if (i4 % 2 == 0) {
                            return editOrderWarningBinding;
                        }
                        throw null;
                    }
                }
            } else {
                throw null;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 123;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i4 = i2 + 35;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
