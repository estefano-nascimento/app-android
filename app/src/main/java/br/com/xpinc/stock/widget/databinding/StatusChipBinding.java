package br.com.xpinc.stock.widget.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.stock.widget.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class StatusChipBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    public final AppCompatImageView ColorUtils;
    public final SomaTextView FlutterError;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 35;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            int i4 = 31 / 0;
        }
        return constraintLayoutIsEnabledMessage;
    }

    private StatusChipBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = appCompatImageView;
        this.FlutterError = somaTextView;
    }

    public static StatusChipBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ICustomTabsServiceStub, viewGroup, false);
        viewGroup.addView(viewInflate);
        StatusChipBinding statusChipBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = ColorUtilsCompanion + 21;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return statusChipBindingIsEnabledMessageCompanion;
    }

    private static StatusChipBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.MediaBrowserCompatMediaBrowserImplBase4;
        AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i4);
        if (appCompatImageView != null) {
            i4 = R.id.MediaBrowserCompatMediaBrowserImplBase3;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
            if (somaTextView != null) {
                StatusChipBinding statusChipBinding = new StatusChipBinding((ConstraintLayout) view, appCompatImageView, somaTextView);
                int i5 = ColorUtilsCompanion + 49;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 66 / 0;
                }
                return statusChipBinding;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 37;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.IsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
