package br.com.xpinc.stock.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.R;
import br.com.xpinc.stock.widget.xpviewcomponents.XPViewPager;
import com.xpinc.soma.tablayout.SomaTabLayout;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentStockMarketTabBinding extends ViewDataBinding {
    private static int ColorUtilsCompanion = 0;
    private static int ToggleMessage = 1;
    public final SomaXpFeedbackMessageView ColorUtils;
    public final SomaTabLayout FlutterError;
    public final XPViewPager IsEnabledMessage;
    public final SomaToolbar IsEnabledMessageCompanion;

    protected FragmentStockMarketTabBinding(Object obj, View view, SomaXpFeedbackMessageView somaXpFeedbackMessageView, SomaTabLayout somaTabLayout, SomaToolbar somaToolbar, XPViewPager xPViewPager) {
        super(obj, view, 0);
        this.ColorUtils = somaXpFeedbackMessageView;
        this.FlutterError = somaTabLayout;
        this.IsEnabledMessageCompanion = somaToolbar;
        this.IsEnabledMessage = xPViewPager;
    }

    public static FragmentStockMarketTabBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessage(layoutInflater, viewGroup, false, DataBindingUtil.getDefaultComponent());
    }

    @Deprecated
    private static FragmentStockMarketTabBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z, Object obj) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 3;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FragmentStockMarketTabBinding fragmentStockMarketTabBinding = (FragmentStockMarketTabBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.FlutterError, viewGroup, false, obj);
        int i4 = ColorUtilsCompanion + 79;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 0;
        }
        return fragmentStockMarketTabBinding;
    }
}
