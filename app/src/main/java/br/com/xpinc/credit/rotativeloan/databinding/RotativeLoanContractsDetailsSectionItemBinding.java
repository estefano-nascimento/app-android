package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsDetailsSectionItemBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaTextView ColorUtils;
    private final ConstraintLayout ColorUtilsCompanion;
    public final Guideline FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final View IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = WakelockPlusApiCompanion + 63;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 42 / 0;
        }
        return constraintLayoutColorUtilsCompanion;
    }

    private RotativeLoanContractsDetailsSectionItemBinding(ConstraintLayout constraintLayout, Guideline guideline, SomaTextView somaTextView, SomaTextView somaTextView2, View view) {
        this.ColorUtilsCompanion = constraintLayout;
        this.FlutterError = guideline;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtils = somaTextView2;
        this.IsEnabledMessageCompanion = view;
    }

    public static RotativeLoanContractsDetailsSectionItemBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 91;
        WakelockPlusApiCompanion = i2 % 128;
        RotativeLoanContractsDetailsSectionItemBinding rotativeLoanContractsDetailsSectionItemBindingColorUtils = ColorUtils(layoutInflater.inflate(i2 % 2 == 0 ? R.layout._BOUNDARY : R.layout._BOUNDARY, viewGroup, false));
        int i3 = Messages_gKt + 95;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return rotativeLoanContractsDetailsSectionItemBindingColorUtils;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static RotativeLoanContractsDetailsSectionItemBinding ColorUtils(View view) {
        View viewFindChildViewById;
        int i = 2 % 2;
        int i2 = R.id.IPostMessageServiceDefault;
        Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
        if (guideline != null) {
            int i3 = Messages_gKt + 113;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ITrustedWebActivityService;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
            if (somaTextView != null) {
                int i5 = Messages_gKt + 107;
                WakelockPlusApiCompanion = i5 % 128;
                int i6 = i5 % 2;
                i2 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection2;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i2 = R.id.MediaBrowserCompatMediaBrowserImplBaseMediaServiceConnection))) != null) {
                    RotativeLoanContractsDetailsSectionItemBinding rotativeLoanContractsDetailsSectionItemBinding = new RotativeLoanContractsDetailsSectionItemBinding((ConstraintLayout) view, guideline, somaTextView, somaTextView2, viewFindChildViewById);
                    int i7 = WakelockPlusApiCompanion + 63;
                    Messages_gKt = i7 % 128;
                    if (i7 % 2 == 0) {
                        return rotativeLoanContractsDetailsSectionItemBinding;
                    }
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 73;
        WakelockPlusApiCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtilsCompanion;
        int i4 = i2 + 43;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
