package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsDetailsItemBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int ToggleMessageCompanion = 1;
    private final ConstraintLayout ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final View IsEnabledMessage;
    public final RecyclerView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutFlutterError = FlutterError();
        int i4 = FlutterError + 23;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private RotativeLoanContractsDetailsItemBinding(ConstraintLayout constraintLayout, View view, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.ColorUtils = constraintLayout;
        this.IsEnabledMessage = view;
        this.IsEnabledMessageCompanion = recyclerView;
        this.ColorUtilsCompanion = somaTextView;
    }

    public static RotativeLoanContractsDetailsItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanContractsDetailsItemBinding rotativeLoanContractsDetailsItemBindingColorUtils = ColorUtils(layoutInflater);
        int i4 = FlutterError + 23;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanContractsDetailsItemBindingColorUtils;
    }

    private static RotativeLoanContractsDetailsItemBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        RotativeLoanContractsDetailsItemBinding rotativeLoanContractsDetailsItemBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(R.layout.CoroutineDebuggingKt, (ViewGroup) null, false));
        int i4 = ToggleMessageCompanion + 61;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanContractsDetailsItemBindingColorUtilsCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static RotativeLoanContractsDetailsItemBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.ITrustedWebActivityService_Parcel;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            int i3 = FlutterError + 29;
            ToggleMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.MediaBrowserCompatItemCallbackItemCallbackApi23;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i2);
            if (recyclerView != null) {
                int i5 = FlutterError + 89;
                ToggleMessageCompanion = i5 % 128;
                int i6 = i5 % 2;
                i2 = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                if (somaTextView != null) {
                    return new RotativeLoanContractsDetailsItemBinding((ConstraintLayout) view, viewFindChildViewById, recyclerView, somaTextView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 59;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.ColorUtils;
        int i4 = i2 + 73;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayout;
    }
}
