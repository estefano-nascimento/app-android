package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicSingleCheckBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final RecyclerView ColorUtils;
    public final RecyclerView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        RecyclerView recyclerViewFlutterError = FlutterError();
        int i4 = IsEnabledMessageCompanion + 89;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 33 / 0;
        }
        return recyclerViewFlutterError;
    }

    private ViewDynamicSingleCheckBinding(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.ColorUtils = recyclerView;
        this.IsEnabledMessage = recyclerView2;
    }

    public static ViewDynamicSingleCheckBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(layoutInflater);
        }
        ColorUtils(layoutInflater);
        throw null;
    }

    private static ViewDynamicSingleCheckBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        ViewDynamicSingleCheckBinding viewDynamicSingleCheckBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(i2 % 2 == 0 ? R.layout.AudioAttributesCompatParcelizer : R.layout.AudioAttributesCompatParcelizer, (ViewGroup) null, false));
        int i3 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return viewDynamicSingleCheckBindingIsEnabledMessageCompanion;
    }

    private static ViewDynamicSingleCheckBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        ViewDynamicSingleCheckBinding viewDynamicSingleCheckBinding = new ViewDynamicSingleCheckBinding(recyclerView, recyclerView);
        int i4 = ColorUtilsCompanion + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicSingleCheckBinding;
    }

    public final RecyclerView FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 121;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        RecyclerView recyclerView = this.ColorUtils;
        int i5 = i3 + 3;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return recyclerView;
        }
        throw null;
    }
}
