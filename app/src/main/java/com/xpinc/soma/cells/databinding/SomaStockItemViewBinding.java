package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaStockItemViewBinding implements ViewBinding {
    public final CardView ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final ConstraintLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final SomaTextView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;

    private SomaStockItemViewBinding(ConstraintLayout constraintLayout, CardView cardView, ImageView imageView, SomaTextView somaTextView, FrameLayout frameLayout, SomaTextView somaTextView2, SomaTextView somaTextView3, SomaTextView somaTextView4) {
        this.FlutterError = constraintLayout;
        this.ColorUtils = cardView;
        this.IsEnabledMessageCompanion = imageView;
        this.IsEnabledMessage = somaTextView;
        this.ColorUtilsCompanion = frameLayout;
        this.Messages_gKt = somaTextView2;
        this.ToggleMessage = somaTextView3;
        this.ToggleMessageCompanion = somaTextView4;
    }

    public static SomaStockItemViewBinding FlutterError(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ArtificialStackFrames, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.IEngagementSignalsCallbackStub;
        CardView cardView = (CardView) ViewBindings.findChildViewById(viewInflate, i);
        if (cardView != null) {
            i = R.id.IEngagementSignalsCallback_Parcel;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (imageView != null) {
                i = R.id.ITrustedWebActivityCallbackStubProxy;
                SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView != null) {
                    i = R.id.ITrustedWebActivityCallbackStub;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (frameLayout != null) {
                        i = R.id.INotificationSideChannel;
                        SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (somaTextView2 != null) {
                            i = R.id.ITrustedWebActivityService_Parcel;
                            SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView3 != null) {
                                i = R.id.ITrustedWebActivityServiceStub;
                                SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                if (somaTextView4 != null) {
                                    return new SomaStockItemViewBinding((ConstraintLayout) viewInflate, cardView, imageView, somaTextView, frameLayout, somaTextView2, somaTextView3, somaTextView4);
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
        return this.FlutterError;
    }
}
