package com.xpinc.soma.cards.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cards.R;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCardSuitabilityBinding implements ViewBinding {
    public final SomaTextView ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    public final Group IsEnabledMessageCompanion;
    public final SomaTextView Messages_gKt;
    public final ImageView ToggleMessage;
    public final SomaTextView ToggleMessageCompanion;
    public final LinkText WakelockPlusApi;
    public final SomaTextView WakelockPlusApiCompanion;
    private final CardView WakelockPlusApiCompanionExternalSyntheticLambda0;

    private SomaCardSuitabilityBinding(CardView cardView, Group group, SomaTextView somaTextView, SomaTextView somaTextView2, ConstraintLayout constraintLayout, FrameLayout frameLayout, SomaTextView somaTextView3, ImageView imageView, LinkText linkText, SomaTextView somaTextView4, SomaTextView somaTextView5) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = cardView;
        this.IsEnabledMessageCompanion = group;
        this.ColorUtils = somaTextView;
        this.FlutterError = somaTextView2;
        this.IsEnabledMessage = constraintLayout;
        this.ColorUtilsCompanion = frameLayout;
        this.ToggleMessageCompanion = somaTextView3;
        this.ToggleMessage = imageView;
        this.WakelockPlusApi = linkText;
        this.Messages_gKt = somaTextView4;
        this.WakelockPlusApiCompanion = somaTextView5;
    }

    public static SomaCardSuitabilityBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.INotificationSideChannel, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.ToggleMessage;
        Group group = (Group) ViewBindings.findChildViewById(viewInflate, i);
        if (group != null) {
            i = R.id.MediaBrowserCompatMediaBrowserImplApi21;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                i = R.id.MediaBrowserCompatMediaBrowserImplApi212;
                SomaTextView somaTextView2 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                if (somaTextView2 != null) {
                    i = R.id.MediaBrowserCompatMediaBrowserImplApi217;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (constraintLayout != null) {
                        i = R.id.MediaBrowserCompatMediaBrowserImplBase;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                        if (frameLayout != null) {
                            i = R.id.MediaBrowserCompatMediaBrowserImplBase4;
                            SomaTextView somaTextView3 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaTextView3 != null) {
                                i = R.id.MediaBrowserCompatMediaBrowserImplBase2;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
                                if (imageView != null) {
                                    i = R.id.MediaDescriptionCompat;
                                    LinkText linkText = (LinkText) ViewBindings.findChildViewById(viewInflate, i);
                                    if (linkText != null) {
                                        i = R.id.IResultReceiver2_Parcel;
                                        SomaTextView somaTextView4 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                        if (somaTextView4 != null) {
                                            i = R.id.ActivityViewModelLazyKt;
                                            SomaTextView somaTextView5 = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                                            if (somaTextView5 != null) {
                                                return new SomaCardSuitabilityBinding((CardView) viewInflate, group, somaTextView, somaTextView2, constraintLayout, frameLayout, somaTextView3, imageView, linkText, somaTextView4, somaTextView5);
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
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }
}
