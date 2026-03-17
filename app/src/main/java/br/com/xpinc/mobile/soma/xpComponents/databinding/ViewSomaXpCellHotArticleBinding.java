package br.com.xpinc.mobile.soma.xpComponents.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.xpComponents.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCellHotArticleBinding implements ViewBinding {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    public final ConstraintLayout ColorUtilsCompanion;
    private final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 71;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = IsEnabledMessage + 17;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutIsEnabledMessageCompanion;
    }

    private ViewSomaXpCellHotArticleBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, SomaTextView somaTextView, SomaTextView somaTextView2) {
        this.FlutterError = constraintLayout;
        this.ColorUtilsCompanion = constraintLayout2;
        this.ColorUtils = somaTextView;
        this.IsEnabledMessageCompanion = somaTextView2;
    }

    public static ViewSomaXpCellHotArticleBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.CoroutineDebuggingKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCellHotArticleBinding viewSomaXpCellHotArticleBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(viewInflate);
        int i4 = WakelockPlusApiCompanion + 21;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return viewSomaXpCellHotArticleBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    public static ViewSomaXpCellHotArticleBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 123;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ConstraintLayout constraintLayout = (ConstraintLayout) view;
            int i3 = R.id.ITrustedWebActivityCallbackStubProxy;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
            if (somaTextView != null) {
                i3 = R.id.ITrustedWebActivityService_Parcel;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView2 != null) {
                    ViewSomaXpCellHotArticleBinding viewSomaXpCellHotArticleBinding = new ViewSomaXpCellHotArticleBinding(constraintLayout, constraintLayout, somaTextView, somaTextView2);
                    int i4 = IsEnabledMessage + 35;
                    WakelockPlusApiCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 16 / 0;
                    }
                    return viewSomaXpCellHotArticleBinding;
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
