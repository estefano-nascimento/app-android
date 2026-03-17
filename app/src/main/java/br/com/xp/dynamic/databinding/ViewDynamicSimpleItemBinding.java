package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicSimpleItemBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    public final TextView ColorUtils;
    public final TextView ColorUtilsCompanion;
    private final RelativeLayout IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ViewDynamicSimpleItemBinding(RelativeLayout relativeLayout, View view, TextView textView, TextView textView2) {
        this.IsEnabledMessage = relativeLayout;
        this.IsEnabledMessageCompanion = view;
        this.ColorUtilsCompanion = textView;
        this.ColorUtils = textView2;
    }

    public static ViewDynamicSimpleItemBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 41;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicSimpleItemBinding viewDynamicSimpleItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater);
        int i4 = FlutterError + 99;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicSimpleItemBindingColorUtilsCompanion;
    }

    private static ViewDynamicSimpleItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessageCompanion + 99;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.INotificationSideChannelStub;
            z = true;
        } else {
            i = R.layout.INotificationSideChannelStub;
            z = false;
        }
        ViewDynamicSimpleItemBinding viewDynamicSimpleItemBindingColorUtils = ColorUtils(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = ToggleMessageCompanion + 89;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return viewDynamicSimpleItemBindingColorUtils;
        }
        throw null;
    }

    private static ViewDynamicSimpleItemBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.MediaBrowserCompat;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            int i5 = ToggleMessageCompanion + 63;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.MediaBrowserCompatMediaBrowserImplApi211;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
            if (textView != null) {
                i4 = R.id.MediaBrowserCompatItemReceiver;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i4);
                if (textView2 != null) {
                    return new ViewDynamicSimpleItemBinding((RelativeLayout) view, viewFindChildViewById, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final RelativeLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 85;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
