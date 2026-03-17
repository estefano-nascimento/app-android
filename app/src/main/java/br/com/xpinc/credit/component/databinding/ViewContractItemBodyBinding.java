package br.com.xpinc.credit.component.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xpinc.credit.component.R;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ViewContractItemBodyBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    public final ConstraintLayout ColorUtils;
    public final RecyclerView IsEnabledMessage;

    protected ViewContractItemBodyBinding(Object obj, View view, ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        super(obj, view, 0);
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = recyclerView;
    }

    public static ViewContractItemBodyBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        return ColorUtils(layoutInflater, viewGroup, i2 % 2 == 0, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static ViewContractItemBodyBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 37;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ViewContractItemBodyBinding viewContractItemBodyBinding = (ViewContractItemBodyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtils, viewGroup, false, obj);
        int i4 = FlutterError + 115;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return viewContractItemBodyBinding;
    }
}
