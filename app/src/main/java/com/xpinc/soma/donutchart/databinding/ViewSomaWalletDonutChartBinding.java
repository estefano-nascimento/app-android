package com.xpinc.soma.donutchart.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.donutchart.R;
import com.xpinc.soma.donutchart.SomaDonutChart;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaHideableTextView;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class ViewSomaWalletDonutChartBinding implements ViewBinding {
    public final LinearLayout ArtificialStackFrames;
    public final SomaTextView ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    private final ConstraintLayout ICustomTabsCallback;
    public final SomaDonutChart IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final View Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaHideableTextView ToggleMessageCompanion;
    public final ImageView WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCodec;
    public final SomaTextView WakelockPlusApiCompanion;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda0;
    public final SomaTextView WakelockPlusApiCompanionExternalSyntheticLambda1;
    public final SomaHideableTextView WakelockPlusApiCompanioncodec2;

    private ViewSomaWalletDonutChartBinding(ConstraintLayout constraintLayout, SomaDonutChart somaDonutChart, LinkText linkText, LinearLayout linearLayout, SomaTextView somaTextView, LinearLayout linearLayout2, View view, ImageView imageView, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaHideableTextView somaHideableTextView, SomaTextView somaTextView4, LinearLayout linearLayout3, SomaTextView somaTextView5, SomaTextView somaTextView6, SomaHideableTextView somaHideableTextView2) {
        this.ICustomTabsCallback = constraintLayout;
        this.IsEnabledMessage = somaDonutChart;
        this.ColorUtilsCompanion = linkText;
        this.IsEnabledMessageCompanion = linearLayout;
        this.ColorUtils = somaTextView;
        this.FlutterError = linearLayout2;
        this.Messages_gKt = view;
        this.WakelockPlusApi = imageView;
        this.WakelockPlusApiCompanion = somaTextView2;
        this.ToggleMessage = somaTextView3;
        this.ToggleMessageCompanion = somaHideableTextView;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = somaTextView4;
        this.ArtificialStackFrames = linearLayout3;
        this.WakelockPlusApiCodec = somaTextView5;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = somaTextView6;
        this.WakelockPlusApiCompanioncodec2 = somaHideableTextView2;
    }

    public static ViewSomaWalletDonutChartBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewFindChildViewById;
        View viewInflate = layoutInflater.inflate(R.layout.Messages_gKt, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ICustomTabsCallback;
        SomaDonutChart somaDonutChart = (SomaDonutChart) ViewBindings.findChildViewById(viewInflate, i);
        if (somaDonutChart != null) {
            i = R.id.ICustomTabsServiceDefault;
            LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewInflate, i);
            if (linkText != null) {
                i = R.id.ICustomTabsService;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                if (linearLayout != null) {
                    i = R.id.ICustomTabsServiceStub;
                    SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                    if (somaTextView != null) {
                        i = R.id.IEngagementSignalsCallbackDefault;
                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (linearLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, (i = R.id.ICustomTabsServiceStubProxy))) != null) {
                            i = R.id.IEngagementSignalsCallback;
                            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                            if (imageView != null) {
                                i = R.id.IPostMessageServiceDefault;
                                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView2 != null) {
                                    i = R.id.IEngagementSignalsCallbackStub;
                                    SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                    if (somaTextView3 != null) {
                                        i = R.id.IEngagementSignalsCallback_Parcel;
                                        SomaHideableTextView somaHideableTextView = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaHideableTextView != null) {
                                            i = R.id.IEngagementSignalsCallbackStubProxy;
                                            SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                            if (somaTextView4 != null) {
                                                i = R.id.IPostMessageServiceStubProxy;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(viewInflate, i);
                                                if (linearLayout3 != null) {
                                                    i = R.id.ITrustedWebActivityCallbackDefault;
                                                    SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                    if (somaTextView5 != null) {
                                                        i = R.id.IPostMessageServiceStub;
                                                        SomaTextView somaTextView6 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                        if (somaTextView6 != null) {
                                                            i = R.id.IPostMessageService_Parcel;
                                                            SomaHideableTextView somaHideableTextView2 = (SomaHideableTextView) ViewBindings.findChildViewById(viewInflate, i);
                                                            if (somaHideableTextView2 != null) {
                                                                return new ViewSomaWalletDonutChartBinding((ConstraintLayout) viewInflate, somaDonutChart, linkText, linearLayout, somaTextView, linearLayout2, viewFindChildViewById, imageView, somaTextView2, somaTextView3, somaHideableTextView, somaTextView4, linearLayout3, somaTextView5, somaTextView6, somaHideableTextView2);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ICustomTabsCallback;
    }
}
