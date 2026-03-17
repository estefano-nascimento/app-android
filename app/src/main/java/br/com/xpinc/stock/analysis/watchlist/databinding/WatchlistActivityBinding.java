package br.com.xpinc.stock.analysis.watchlist.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.analysis.watchlist.R;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public final class WatchlistActivityBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final FrameLayout ColorUtils;
    private final ConstraintLayout FlutterError;
    public final SomaToolbar IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = ColorUtilsCompanion + 67;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutColorUtilsCompanion;
    }

    private WatchlistActivityBinding(ConstraintLayout constraintLayout, FrameLayout frameLayout, SomaToolbar somaToolbar) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = frameLayout;
        this.IsEnabledMessage = somaToolbar;
    }

    public static WatchlistActivityBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistActivityBinding watchlistActivityBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return watchlistActivityBindingIsEnabledMessageCompanion;
    }

    private static WatchlistActivityBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        WatchlistActivityBinding watchlistActivityBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, (ViewGroup) null, false));
        int i4 = ColorUtilsCompanion + 53;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return watchlistActivityBindingColorUtilsCompanion;
        }
        throw null;
    }

    private static WatchlistActivityBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.FlutterError;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i4);
        if (frameLayout != null) {
            int i5 = ColorUtilsCompanion + 93;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            i4 = R.id.IsEnabledMessageCompanion;
            SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i4);
            if (somaToolbar != null) {
                WatchlistActivityBinding watchlistActivityBinding = new WatchlistActivityBinding((ConstraintLayout) view, frameLayout, somaToolbar);
                int i7 = ColorUtilsCompanion + 65;
                IsEnabledMessageCompanion = i7 % 128;
                int i8 = i7 % 2;
                return watchlistActivityBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.FlutterError;
        if (i3 == 0) {
            int i4 = 56 / 0;
        }
        return constraintLayout;
    }
}
