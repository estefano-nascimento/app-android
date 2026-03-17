package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ViewTitleDescriptionRowBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public final TextView ColorUtils;
    private final LinearLayout ColorUtilsCompanion;
    public final TextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion();
            throw null;
        }
        LinearLayout linearLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i3 = FlutterError + 99;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        return linearLayoutColorUtilsCompanion;
    }

    private ViewTitleDescriptionRowBinding(LinearLayout linearLayout, TextView textView, TextView textView2) {
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessageCompanion = textView;
        this.ColorUtils = textView2;
    }

    public static ViewTitleDescriptionRowBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessage = i2 % 128;
        View viewInflate = i2 % 2 == 0 ? layoutInflater.inflate(R.layout.IEngagementSignalsCallbackStubProxy, viewGroup, true) : layoutInflater.inflate(R.layout.IEngagementSignalsCallbackStubProxy, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewTitleDescriptionRowBinding viewTitleDescriptionRowBindingFlutterError = FlutterError(viewInflate);
        int i3 = IsEnabledMessage + 89;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            return viewTitleDescriptionRowBindingFlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewTitleDescriptionRowBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ICustomTabsCallback;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
        if (textView != null) {
            int i5 = IsEnabledMessage + 29;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.MediaBrowserCompatSubscriptionCallback;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
            if (textView2 != null) {
                return new ViewTitleDescriptionRowBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
