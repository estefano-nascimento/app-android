package br.com.xpinc.stock.trading.externalorder.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.webkit.WebView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.trading.externalorder.R;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityStockTradingExternalOrderBinding extends ViewDataBinding {
    private static int IsEnabledMessageCompanion = 0;
    private static int ToggleMessage = 1;
    public final SomaXpFeedbackMessageView ColorUtils;
    public final IncludeStockTradingExternalOrderLoadingBinding ColorUtilsCompanion;
    public final SomaToolbar FlutterError;
    public final WebView IsEnabledMessage;

    protected ActivityStockTradingExternalOrderBinding(Object obj, View view, SomaXpFeedbackMessageView somaXpFeedbackMessageView, IncludeStockTradingExternalOrderLoadingBinding includeStockTradingExternalOrderLoadingBinding, SomaToolbar somaToolbar, WebView webView) {
        super(obj, view, 0);
        this.ColorUtils = somaXpFeedbackMessageView;
        this.ColorUtilsCompanion = includeStockTradingExternalOrderLoadingBinding;
        this.FlutterError = somaToolbar;
        this.IsEnabledMessage = webView;
    }

    public static ActivityStockTradingExternalOrderBinding ColorUtils(LayoutInflater layoutInflater) {
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBindingColorUtilsCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            activityStockTradingExternalOrderBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
            int i3 = 62 / 0;
        } else {
            activityStockTradingExternalOrderBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater, DataBindingUtil.getDefaultComponent());
        }
        int i4 = ToggleMessage + 83;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityStockTradingExternalOrderBindingColorUtilsCompanion;
    }

    @Deprecated
    private static ActivityStockTradingExternalOrderBinding ColorUtilsCompanion(LayoutInflater layoutInflater, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ActivityStockTradingExternalOrderBinding activityStockTradingExternalOrderBinding = (ActivityStockTradingExternalOrderBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.ColorUtilsCompanion, null, false, obj);
        int i4 = IsEnabledMessageCompanion + 115;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return activityStockTradingExternalOrderBinding;
    }
}
