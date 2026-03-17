package br.com.xp.dynamic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.dynamic.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ViewDynamicMultiCheckBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final RecyclerView FlutterError;
    public final RecyclerView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewDynamicMultiCheckBinding(RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.FlutterError = recyclerView;
        this.IsEnabledMessage = recyclerView2;
    }

    public static ViewDynamicMultiCheckBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage(layoutInflater);
        }
        IsEnabledMessage(layoutInflater);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewDynamicMultiCheckBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewDynamicMultiCheckBinding viewDynamicMultiCheckBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.IPostMessageServiceDefault, (ViewGroup) null, false));
        int i4 = IsEnabledMessageCompanion + 51;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicMultiCheckBindingIsEnabledMessage;
    }

    private static ViewDynamicMultiCheckBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) view;
        ViewDynamicMultiCheckBinding viewDynamicMultiCheckBinding = new ViewDynamicMultiCheckBinding(recyclerView, recyclerView);
        int i4 = IsEnabledMessageCompanion + 3;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewDynamicMultiCheckBinding;
    }

    public final RecyclerView IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 11;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        RecyclerView recyclerView = this.FlutterError;
        int i5 = i3 + 61;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 34 / 0;
        }
        return recyclerView;
    }
}
