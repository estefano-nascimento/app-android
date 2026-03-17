package br.com.xpinc.mobile.commons.widgets.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.commons.widgets.R;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewWidgetsListViewBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    public final LinearLayout ColorUtilsCompanion;
    private final NestedScrollView FlutterError;
    public final NestedScrollView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        NestedScrollView nestedScrollViewColorUtils = ColorUtils();
        int i3 = IsEnabledMessage + 1;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return nestedScrollViewColorUtils;
    }

    private ViewWidgetsListViewBinding(NestedScrollView nestedScrollView, LinearLayout linearLayout, NestedScrollView nestedScrollView2) {
        this.FlutterError = nestedScrollView;
        this.ColorUtilsCompanion = linearLayout;
        this.IsEnabledMessageCompanion = nestedScrollView2;
    }

    public static ViewWidgetsListViewBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewWidgetsListViewBinding viewWidgetsListViewBindingColorUtils = ColorUtils(viewInflate);
        int i4 = ColorUtils + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return viewWidgetsListViewBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewWidgetsListViewBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i4);
        if (linearLayout != null) {
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            ViewWidgetsListViewBinding viewWidgetsListViewBinding = new ViewWidgetsListViewBinding(nestedScrollView, linearLayout, nestedScrollView);
            int i5 = ColorUtils + 87;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                return viewWidgetsListViewBinding;
            }
            throw null;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private NestedScrollView ColorUtils() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 9;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        NestedScrollView nestedScrollView = this.FlutterError;
        int i5 = i2 + 19;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return nestedScrollView;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
