package br.com.xpinc.mobile.soma.sliders.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import br.com.xpinc.mobile.soma.sliders.R;
import com.google.android.material.tabs.TabLayout;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class ViewSomaXpPresentationSliderBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda0 = 1;
    public final Group ColorUtils;
    public final SomaTextView ColorUtilsCompanion;
    public final ImageView FlutterError;
    public final ImageView IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final ConstraintLayout Messages_gKt;
    public final ViewPager2 ToggleMessage;
    public final LinkText ToggleMessageCompanion;
    public final TabLayout WakelockPlusApi;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 13;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = WakelockPlusApiCodec + 117;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i4 % 128;
        if (i4 % 2 != 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private ViewSomaXpPresentationSliderBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaTextView somaTextView, Group group, ImageView imageView, ImageView imageView2, LinkText linkText, ConstraintLayout constraintLayout2, TabLayout tabLayout, ViewPager2 viewPager2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessageCompanion = somaButton;
        this.ColorUtilsCompanion = somaTextView;
        this.ColorUtils = group;
        this.FlutterError = imageView;
        this.IsEnabledMessage = imageView2;
        this.ToggleMessageCompanion = linkText;
        this.Messages_gKt = constraintLayout2;
        this.WakelockPlusApi = tabLayout;
        this.ToggleMessage = viewPager2;
    }

    public static ViewSomaXpPresentationSliderBinding IsEnabledMessage(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 49;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        int i3 = i2 % 2;
        View viewInflate = layoutInflater.inflate(R.layout.FlutterError, viewGroup, false);
        viewGroup.addView(viewInflate);
        return ColorUtils(viewInflate);
    }

    private static ViewSomaXpPresentationSliderBinding ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 11;
        WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i3 = R.id.ColorUtils;
        SomaButton somaButton = (SomaButton) ViewBindings.findChildViewById(view, i3);
        if (somaButton != null) {
            i3 = R.id.FlutterError;
            SomaTextView somaTextView = (SomaTextView) ViewBindings.findChildViewById(view, i3);
            if (somaTextView != null) {
                i3 = R.id.ColorUtilsCompanion;
                Group group = (Group) ViewBindings.findChildViewById(view, i3);
                if (group != null) {
                    int i4 = WakelockPlusApiCompanionExternalSyntheticLambda0 + 63;
                    WakelockPlusApiCodec = i4 % 128;
                    int i5 = i4 % 2;
                    i3 = R.id.WakelockPlusApiCompanion;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i3);
                    if (imageView != null) {
                        int i6 = WakelockPlusApiCodec + 55;
                        WakelockPlusApiCompanionExternalSyntheticLambda0 = i6 % 128;
                        if (i6 % 2 == 0) {
                            throw null;
                        }
                        i3 = R.id.ToggleMessageCompanion;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i3);
                        if (imageView2 != null) {
                            i3 = R.id.ToggleMessage;
                            LinkText linkText = (LinkText) ViewBindings.findChildViewById(view, i3);
                            if (linkText != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                i3 = R.id.WakelockPlusApiCompanioncodec2;
                                TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i3);
                                if (tabLayout != null) {
                                    i3 = R.id.WakelockPlusApiCompanionExternalSyntheticLambda0;
                                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i3);
                                    if (viewPager2 != null) {
                                        ViewSomaXpPresentationSliderBinding viewSomaXpPresentationSliderBinding = new ViewSomaXpPresentationSliderBinding(constraintLayout, somaButton, somaTextView, group, imageView, imageView2, linkText, constraintLayout, tabLayout, viewPager2);
                                        int i7 = WakelockPlusApiCodec + 107;
                                        WakelockPlusApiCompanionExternalSyntheticLambda0 = i7 % 128;
                                        if (i7 % 2 != 0) {
                                            return viewSomaXpPresentationSliderBinding;
                                        }
                                        obj.hashCode();
                                        throw null;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    private ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i3 = i2 + 121;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        int i4 = i2 + 29;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return constraintLayout;
    }
}
