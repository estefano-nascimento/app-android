package com.xpinc.soma.donutchart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.donutchart.R;
import com.xpinc.soma.donutchart.SomaDonutChartSimpleLabel;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaDonutCellViewBinding implements ViewBinding {
    private final ConstraintLayout ArtificialStackFrames;
    public final ConstraintLayout ColorUtils;
    public final View ColorUtilsCompanion;
    public final SomaDonutChartSimpleLabel FlutterError;
    public final Group IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final Group Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final SomaTextView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final ConstraintLayout WakelockPlusApiCompanioncodec2;

    private SomaDonutCellViewBinding(ConstraintLayout constraintLayout, SomaDonutChartSimpleLabel somaDonutChartSimpleLabel, ConstraintLayout constraintLayout2, View view, Group group, ImageView imageView, SomaTextView somaTextView, SomaTextView somaTextView2, SomaTextView somaTextView3, Group group2, SomaTextView somaTextView4, SomaTextView somaTextView5, SomaTextView somaTextView6, ConstraintLayout constraintLayout3) {
        this.ArtificialStackFrames = constraintLayout;
        this.FlutterError = somaDonutChartSimpleLabel;
        this.ColorUtils = constraintLayout2;
        this.ColorUtilsCompanion = view;
        this.IsEnabledMessage = group;
        this.IsEnabledMessageCompanion = imageView;
        this.WakelockPlusApiCompanion = somaTextView;
        this.ToggleMessageCompanion = somaTextView2;
        this.ToggleMessage = somaTextView3;
        this.Messages_gKt = group2;
        this.WakelockPlusApi = somaTextView4;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaTextView6;
        this.WakelockPlusApiCompanioncodec2 = constraintLayout3;
    }

    public static SomaDonutCellViewBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ColorUtils;
        SomaDonutChartSimpleLabel somaDonutChartSimpleLabel = (SomaDonutChartSimpleLabel) ViewBindings.findChildViewById(viewInflate, i);
        if (somaDonutChartSimpleLabel != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) viewInflate;
            i = R.id.WakelockPlusApiCompanion;
            View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, i);
            if (viewFindChildViewById != null) {
                i = R.id.Messages_gKt;
                Group group = (Group) ViewBindings.findChildViewById(viewInflate, i);
                if (group != null) {
                    i = R.id.ToggleMessage;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                    if (imageView != null) {
                        i = R.id.WakelockPlusApi;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (somaTextView != null) {
                            i = R.id.ToggleMessageCompanion;
                            SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView2 != null) {
                                i = R.id.WakelockPlusApiCodec;
                                SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView3 != null) {
                                    i = R.id.ArtificialStackFrames;
                                    Group group2 = (Group) ViewBindings.findChildViewById(viewInflate, i);
                                    if (group2 != null) {
                                        i = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                        SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaTextView4 != null) {
                                            i = R.id.ICustomTabsCallbackDefault;
                                            SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                            if (somaTextView5 != null) {
                                                i = R.id.CoroutineDebuggingKt;
                                                SomaTextView somaTextView6 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                if (somaTextView6 != null) {
                                                    i = R.id.ICustomTabsCallbackStubProxy;
                                                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                    if (constraintLayout2 != null) {
                                                        return new SomaDonutCellViewBinding(constraintLayout, somaDonutChartSimpleLabel, constraintLayout, viewFindChildViewById, group, imageView, somaTextView, somaTextView2, somaTextView3, group2, somaTextView4, somaTextView5, somaTextView6, constraintLayout2);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ArtificialStackFrames;
    }
}
