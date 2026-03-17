package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import br.com.xpinc.mobile.soma.cells.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpCellLabelValueBinding implements ViewBinding {
    private static int ArtificialStackFrames = 1;
    private static int WakelockPlusApi;
    public final Barrier ColorUtils;
    public final Guideline ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final AppCompatImageView IsEnabledMessage;
    public final ConstraintLayout IsEnabledMessageCompanion;
    public final LinearLayout Messages_gKt;
    public final SomaTextView ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ArtificialStackFrames + 81;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpCellLabelValueBinding(ConstraintLayout constraintLayout, Barrier barrier, Guideline guideline, AppCompatImageView appCompatImageView, ConstraintLayout constraintLayout2, LinearLayout linearLayout, SomaTextView somaTextView, SomaTextView somaTextView2, LinearLayout linearLayout2) {
        this.ToggleMessageCompanion = constraintLayout;
        this.ColorUtils = barrier;
        this.ColorUtilsCompanion = guideline;
        this.IsEnabledMessage = appCompatImageView;
        this.IsEnabledMessageCompanion = constraintLayout2;
        this.FlutterError = linearLayout;
        this.WakelockPlusApiCompanion = somaTextView;
        this.ToggleMessage = somaTextView2;
        this.Messages_gKt = linearLayout2;
    }

    public static ViewSomaXpCellLabelValueBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 23;
        ArtificialStackFrames = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.WakelockPlusApi, viewGroup, false);
        viewGroup.addView(viewInflate);
        ViewSomaXpCellLabelValueBinding viewSomaXpCellLabelValueBindingIsEnabledMessage = IsEnabledMessage(viewInflate);
        int i4 = ArtificialStackFrames + 47;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 == 0) {
            return viewSomaXpCellLabelValueBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ViewSomaXpCellLabelValueBinding IsEnabledMessage(View view) {
        int i = 2 % 2;
        int i2 = R.id.FlutterError;
        Barrier barrier = (Barrier) ViewBindings.findChildViewById(view, i2);
        if (barrier != null) {
            int i3 = WakelockPlusApi + 57;
            ArtificialStackFrames = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.ColorUtils;
            Guideline guideline = (Guideline) ViewBindings.findChildViewById(view, i2);
            if (guideline != null) {
                int i5 = ArtificialStackFrames + 65;
                WakelockPlusApi = i5 % 128;
                if (i5 % 2 != 0) {
                    throw null;
                }
                i2 = R.id.WakelockPlusApi;
                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(view, i2);
                if (appCompatImageView != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i2 = R.id.IPostMessageService_Parcel;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                    if (linearLayout != null) {
                        i2 = R.id.ITrustedWebActivityCallbackDefault;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                        if (somaTextView != null) {
                            i2 = R.id.ITrustedWebActivityCallback;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(view, i2);
                            if (somaTextView2 != null) {
                                int i6 = ArtificialStackFrames + 105;
                                WakelockPlusApi = i6 % 128;
                                int i7 = i6 % 2;
                                i2 = R.id.IPostMessageServiceStub;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i2);
                                if (linearLayout2 != null) {
                                    ViewSomaXpCellLabelValueBinding viewSomaXpCellLabelValueBinding = new ViewSomaXpCellLabelValueBinding(constraintLayout, barrier, guideline, appCompatImageView, constraintLayout, linearLayout, somaTextView, somaTextView2, linearLayout2);
                                    int i8 = ArtificialStackFrames + 85;
                                    WakelockPlusApi = i8 % 128;
                                    if (i8 % 2 != 0) {
                                        int i9 = 16 / 0;
                                    }
                                    return viewSomaXpCellLabelValueBinding;
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 9;
        ArtificialStackFrames = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ToggleMessageCompanion;
        }
        throw null;
    }
}
