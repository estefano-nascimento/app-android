package com.xpinc.soma.banners.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.xpinc.soma.banners.R;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes10.dex */
public final class SomaBannerHeroBinding implements ViewBinding {
    public final View ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final SomaTextView FlutterError;
    public final FrameLayout IsEnabledMessage;

    private SomaBannerHeroBinding(FrameLayout frameLayout, FrameLayout frameLayout2, View view, SomaTextView somaTextView) {
        this.ColorUtilsCompanion = frameLayout;
        this.IsEnabledMessage = frameLayout2;
        this.ColorUtils = view;
        this.FlutterError = somaTextView;
    }

    public static SomaBannerHeroBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        View viewInflate = layoutInflater.inflate(R.layout.ToggleMessage, viewGroup, false);
        FrameLayout frameLayout = (FrameLayout) viewInflate;
        int i = R.id.ICustomTabsServiceStub;
        View viewFindChildViewById = ViewBindings.findChildViewById(viewInflate, i);
        if (viewFindChildViewById != null) {
            i = R.id.IPostMessageServiceDefault;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(viewInflate, i);
            if (somaTextView != null) {
                return new SomaBannerHeroBinding(frameLayout, frameLayout, viewFindChildViewById, somaTextView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
    }

    @Override // androidx.viewbinding.ViewBinding
    public final /* bridge */ /* synthetic */ View getRoot() {
        return this.ColorUtilsCompanion;
    }
}
