package com.xpinc.soma.cells.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.cells.R;
import com.xpinc.soma.toggles.SomaSwitch;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaCellDraggableBinding implements ViewBinding {
    public final ImageView ColorUtils;
    public final LinearLayoutCompat ColorUtilsCompanion;
    public final FrameLayout FlutterError;
    public final SomaTextView IsEnabledMessage;
    public final ImageView IsEnabledMessageCompanion;
    private final CardView Messages_gKt;
    public final SomaSwitch WakelockPlusApi;

    private SomaCellDraggableBinding(CardView cardView, ImageView imageView, ImageView imageView2, LinearLayoutCompat linearLayoutCompat, FrameLayout frameLayout, SomaTextView somaTextView, SomaSwitch somaSwitch) {
        this.Messages_gKt = cardView;
        this.IsEnabledMessageCompanion = imageView;
        this.ColorUtils = imageView2;
        this.ColorUtilsCompanion = linearLayoutCompat;
        this.FlutterError = frameLayout;
        this.IsEnabledMessage = somaTextView;
        this.WakelockPlusApi = somaSwitch;
    }

    public static SomaCellDraggableBinding ColorUtils(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ColorUtilsCompanion, viewGroup, false);
        viewGroup.addView(viewInflate);
        int i = R.id.WakelockPlusApi;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
        if (imageView != null) {
            i = R.id.ToggleMessageCompanion;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(viewInflate, i);
            if (imageView2 != null) {
                i = R.id.ToggleMessage;
                LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) ViewBindings.findChildViewById(viewInflate, i);
                if (linearLayoutCompat != null) {
                    i = R.id.IPostMessageServiceStub;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(viewInflate, i);
                    if (frameLayout != null) {
                        i = R.id.ITrustedWebActivityCallbackDefault;
                        SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
                        if (somaTextView != null) {
                            i = R.id.ITrustedWebActivityCallback;
                            SomaSwitch somaSwitch = (SomaSwitch) ViewBindings.findChildViewById(viewInflate, i);
                            if (somaSwitch != null) {
                                return new SomaCellDraggableBinding((CardView) viewInflate, imageView, imageView2, linearLayoutCompat, frameLayout, somaTextView, somaSwitch);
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
        return this.Messages_gKt;
    }
}
