package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import br.com.xp.components.XPCircularProgress;
import br.com.xp.dynamic.data.model.WealthProductHeaderVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicProductHeaderPositionBinding extends ViewDataBinding {
    public final RecyclerView ColorUtils;

    @Bindable
    protected WealthProductHeaderVO ColorUtilsCompanion;
    public final View FlutterError;
    public final TextView IsEnabledMessage;
    public final XPCircularProgress IsEnabledMessageCompanion;

    public abstract void IsEnabledMessageCompanion(WealthProductHeaderVO wealthProductHeaderVO);

    protected ViewDynamicProductHeaderPositionBinding(Object obj, View view, XPCircularProgress xPCircularProgress, View view2, RecyclerView recyclerView, TextView textView) {
        super(obj, view, 0);
        this.IsEnabledMessageCompanion = xPCircularProgress;
        this.FlutterError = view2;
        this.ColorUtils = recyclerView;
        this.IsEnabledMessage = textView;
    }
}
