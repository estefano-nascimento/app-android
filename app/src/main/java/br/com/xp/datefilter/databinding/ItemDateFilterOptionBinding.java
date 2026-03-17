package br.com.xp.datefilter.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xp.datefilter.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ItemDateFilterOptionBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final TextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    private final LinearLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 53;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        LinearLayout linearLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtils + 63;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutIsEnabledMessageCompanion;
    }

    private ItemDateFilterOptionBinding(LinearLayout linearLayout, ImageView imageView, TextView textView) {
        this.IsEnabledMessageCompanion = linearLayout;
        this.FlutterError = imageView;
        this.ColorUtilsCompanion = textView;
    }

    public static ItemDateFilterOptionBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ItemDateFilterOptionBinding itemDateFilterOptionBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false));
        int i4 = ColorUtils + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return itemDateFilterOptionBindingColorUtilsCompanion;
    }

    private static ItemDateFilterOptionBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = R.id.Messages_gKt;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
            if (imageView != null) {
                i3 = R.id.WakelockPlusApiCompanion;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i3);
                if (textView != null) {
                    ItemDateFilterOptionBinding itemDateFilterOptionBinding = new ItemDateFilterOptionBinding((LinearLayout) view, imageView, textView);
                    int i4 = IsEnabledMessage + 81;
                    ColorUtils = i4 % 128;
                    int i5 = i4 % 2;
                    return itemDateFilterOptionBinding;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final LinearLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 59;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        LinearLayout linearLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return linearLayout;
    }
}
