package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewImageRiskBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int FlutterError;
    public final TextView ColorUtilsCompanion;
    private final ConstraintLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutColorUtils;
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutColorUtils = ColorUtils();
            int i3 = 33 / 0;
        } else {
            constraintLayoutColorUtils = ColorUtils();
        }
        int i4 = FlutterError + 41;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtils;
    }

    private ViewImageRiskBinding(ConstraintLayout constraintLayout, View view, TextView textView) {
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = textView;
    }

    public static ViewImageRiskBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 107;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ViewImageRiskBinding viewImageRiskBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = FlutterError + 19;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return viewImageRiskBindingColorUtils;
    }

    private static ViewImageRiskBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtils + 9;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        ViewImageRiskBinding viewImageRiskBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.MediaBrowserCompatMediaBrowserImpl, (ViewGroup) null, false));
        int i4 = ColorUtils + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return viewImageRiskBindingColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static ViewImageRiskBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ICustomTabsService_Parcel;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            int i3 = FlutterError + 53;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.MediaBrowserCompatCallbackHandler;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i2);
            if (textView != null) {
                ViewImageRiskBinding viewImageRiskBinding = new ViewImageRiskBinding((ConstraintLayout) view, viewFindChildViewById, textView);
                int i5 = FlutterError + 15;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return viewImageRiskBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        if (i3 != 0) {
            int i4 = 13 / 0;
        }
        return constraintLayout;
    }
}
