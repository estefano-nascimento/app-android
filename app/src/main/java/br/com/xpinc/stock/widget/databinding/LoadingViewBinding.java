package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;

/* JADX INFO: loaded from: classes4.dex */
public final class LoadingViewBinding implements ViewBinding {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final ConstraintLayout ColorUtils;
    public final View ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 107;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private LoadingViewBinding(ConstraintLayout constraintLayout, View view) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = view;
    }

    public static LoadingViewBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = FlutterError + 45;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.ICustomTabsCallbackStubProxy;
            z = true;
        } else {
            i = R.layout.ICustomTabsCallbackStubProxy;
            z = false;
        }
        View viewInflate = layoutInflater.inflate(i, viewGroup, z);
        viewGroup.addView(viewInflate);
        LoadingViewBinding loadingViewBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = IsEnabledMessageCompanion + 69;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return loadingViewBindingIsEnabledMessageCompanion;
    }

    private static LoadingViewBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.MediaControllerCompatCallback;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            LoadingViewBinding loadingViewBinding = new LoadingViewBinding((ConstraintLayout) view, viewFindChildViewById);
            int i5 = IsEnabledMessageCompanion + 33;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            return loadingViewBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i5 = i3 + 103;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
