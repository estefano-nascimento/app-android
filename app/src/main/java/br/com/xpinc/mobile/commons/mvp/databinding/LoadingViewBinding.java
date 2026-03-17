package br.com.xpinc.mobile.commons.mvp.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.commons.mvp.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LoadingViewBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final View ColorUtilsCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 95;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 77 / 0;
        }
        return constraintLayoutFlutterError;
    }

    private LoadingViewBinding(ConstraintLayout constraintLayout, View view) {
        this.ColorUtils = constraintLayout;
        this.ColorUtilsCompanion = view;
    }

    public static LoadingViewBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 45;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        LoadingViewBinding loadingViewBindingFlutterError = FlutterError(viewInflate);
        int i4 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return loadingViewBindingFlutterError;
    }

    private static LoadingViewBinding FlutterError(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.IsEnabledMessage;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            LoadingViewBinding loadingViewBinding = new LoadingViewBinding((ConstraintLayout) view, viewFindChildViewById);
            int i5 = IsEnabledMessage + 119;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return loadingViewBinding;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
