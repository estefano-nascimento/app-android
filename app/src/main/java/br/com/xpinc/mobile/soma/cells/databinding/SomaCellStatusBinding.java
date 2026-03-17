package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cells.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaCellStatusBinding implements ViewBinding {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final AppCompatImageView FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final AppCompatImageView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtils = ColorUtils();
        int i4 = WakelockPlusApi + 11;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutColorUtils;
        }
        throw null;
    }

    private SomaCellStatusBinding(ConstraintLayout constraintLayout, AppCompatImageView appCompatImageView, SomaTextView somaTextView, AppCompatImageView appCompatImageView2, SomaTextView somaTextView2) {
        this.ColorUtils = constraintLayout;
        this.FlutterError = appCompatImageView;
        this.IsEnabledMessage = somaTextView;
        this.IsEnabledMessageCompanion = appCompatImageView2;
        this.ColorUtilsCompanion = somaTextView2;
    }

    public static SomaCellStatusBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 35;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtils, viewGroup, false);
        viewGroup.addView(viewInflate);
        return IsEnabledMessage(viewInflate);
    }

    private static SomaCellStatusBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 31;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = R.id._CREATION;
            AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
            if (appCompatImageView != null) {
                i3 = R.id.ICustomTabsServiceDefault;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                if (somaTextView != null) {
                    i3 = R.id.ICustomTabsCallbackStub;
                    AppCompatImageView appCompatImageView2 = (AppCompatImageView) ViewBindings.findChildViewById(view, i3);
                    if (appCompatImageView2 != null) {
                        int i4 = WakelockPlusApi + 65;
                        WakelockPlusApiCompanion = i4 % 128;
                        int i5 = i4 % 2;
                        i3 = R.id.ICustomTabsCallbackStubProxy;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i3);
                        if (somaTextView2 != null) {
                            return new SomaCellStatusBinding((ConstraintLayout) view, appCompatImageView, somaTextView, appCompatImageView2, somaTextView2);
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
        }
        throw null;
    }

    private ConstraintLayout ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 103;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
