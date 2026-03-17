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
public final class RotativeLoanPaymentResumeItemBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final View ColorUtils;
    public final RecyclerView ColorUtilsCompanion;
    public final SomaTextView IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 88 / 0;
        } else {
            constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = WakelockPlusApiCompanion + 43;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanPaymentResumeItemBinding(ConstraintLayout constraintLayout, View view, RecyclerView recyclerView, SomaTextView somaTextView) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtils = view;
        this.ColorUtilsCompanion = recyclerView;
        this.IsEnabledMessage = somaTextView;
    }

    public static RotativeLoanPaymentResumeItemBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeItemBinding rotativeLoanPaymentResumeItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i4 = FlutterError + 83;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return rotativeLoanPaymentResumeItemBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static RotativeLoanPaymentResumeItemBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        RotativeLoanPaymentResumeItemBinding rotativeLoanPaymentResumeItemBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IEngagementSignalsCallback, (ViewGroup) null, false));
        int i4 = FlutterError + 67;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return rotativeLoanPaymentResumeItemBindingIsEnabledMessageCompanion;
    }

    private static RotativeLoanPaymentResumeItemBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = R.id.ITrustedWebActivityService_Parcel;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i4);
        if (viewFindChildViewById != null) {
            int i5 = WakelockPlusApiCompanion + 103;
            FlutterError = i5 % 128;
            Object obj = null;
            if (i5 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            i4 = R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i4);
            if (recyclerView != null) {
                int i6 = WakelockPlusApiCompanion + 73;
                FlutterError = i6 % 128;
                if (i6 % 2 != 0) {
                    throw null;
                }
                i4 = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i4);
                if (somaTextView != null) {
                    RotativeLoanPaymentResumeItemBinding rotativeLoanPaymentResumeItemBinding = new RotativeLoanPaymentResumeItemBinding((ConstraintLayout) view, viewFindChildViewById, recyclerView, somaTextView);
                    int i7 = FlutterError + 45;
                    WakelockPlusApiCompanion = i7 % 128;
                    int i8 = i7 % 2;
                    return rotativeLoanPaymentResumeItemBinding;
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i4)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 53;
        WakelockPlusApiCompanion = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 25;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 55 / 0;
        }
        return constraintLayout;
    }
}
