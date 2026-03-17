package br.com.xp.push.databinding;

import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import br.com.xp.push.shoppingCart.presentation.fragment.html.presentation.PushHtmlViewModel;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentPushHtmlBinding extends ViewDataBinding {
    public final TextView ColorUtils;

    @Bindable
    protected PushHtmlViewModel ColorUtilsCompanion;
    public final TextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final WebView IsEnabledMessageCompanion;

    public abstract void FlutterError(PushHtmlViewModel pushHtmlViewModel);

    protected FragmentPushHtmlBinding(Object obj, View view, ConstraintLayout constraintLayout, TextView textView, TextView textView2, WebView webView) {
        super(obj, view, 2);
        this.IsEnabledMessage = constraintLayout;
        this.FlutterError = textView;
        this.ColorUtils = textView2;
        this.IsEnabledMessageCompanion = webView;
    }
}
