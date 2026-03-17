package br.com.xp.dynamic.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.dynamic.data.model.FeedWarningVO;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ViewDynamicFeedWarningsBinding extends ViewDataBinding {
    public final TextView ColorUtils;

    @Bindable
    protected FeedWarningVO IsEnabledMessageCompanion;

    public abstract void ColorUtilsCompanion(FeedWarningVO feedWarningVO);

    protected ViewDynamicFeedWarningsBinding(Object obj, View view, TextView textView) {
        super(obj, view, 0);
        this.ColorUtils = textView;
    }
}
