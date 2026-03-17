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
public final class ItemStatusConnectionBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final LinearLayout ColorUtilsCompanion;
    public final TextView FlutterError;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 109;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 43 / 0;
        }
        return linearLayoutFlutterError;
    }

    private ItemStatusConnectionBinding(LinearLayout linearLayout, TextView textView) {
        this.ColorUtilsCompanion = linearLayout;
        this.FlutterError = textView;
    }

    public static ItemStatusConnectionBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsService, viewGroup, false);
        viewGroup.addView(viewInflate);
        ItemStatusConnectionBinding itemStatusConnectionBindingColorUtilsCompanion = ColorUtilsCompanion(viewInflate);
        int i4 = IsEnabledMessageCompanion + 65;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return itemStatusConnectionBindingColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ItemStatusConnectionBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i4);
        if (textView != null) {
            ItemStatusConnectionBinding itemStatusConnectionBinding = new ItemStatusConnectionBinding((LinearLayout) view, textView);
            int i5 = IsEnabledMessageCompanion + 83;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            return itemStatusConnectionBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private LinearLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 53;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.ColorUtilsCompanion;
        int i5 = i2 + 91;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 81 / 0;
        }
        return linearLayout;
    }
}
