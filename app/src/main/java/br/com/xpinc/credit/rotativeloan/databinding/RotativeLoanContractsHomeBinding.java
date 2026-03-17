package br.com.xpinc.credit.rotativeloan.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import br.com.xpinc.credit.rotativeloan.R;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.tablayout.SomaTabLayout;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public final class RotativeLoanContractsHomeBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int ToggleMessage;
    public final SomaTabLayout ColorUtils;
    public final SomaToolbar ColorUtilsCompanion;
    public final ViewPager2 FlutterError;
    public final View IsEnabledMessage;
    public final SomaProgressView IsEnabledMessageCompanion;
    private final ConstraintLayout WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 119;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private RotativeLoanContractsHomeBinding(ConstraintLayout constraintLayout, View view, SomaProgressView somaProgressView, SomaTabLayout somaTabLayout, SomaToolbar somaToolbar, ViewPager2 viewPager2) {
        this.WakelockPlusApiCompanion = constraintLayout;
        this.IsEnabledMessage = view;
        this.IsEnabledMessageCompanion = somaProgressView;
        this.ColorUtils = somaTabLayout;
        this.ColorUtilsCompanion = somaToolbar;
        this.FlutterError = viewPager2;
    }

    public static RotativeLoanContractsHomeBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 33;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessageCompanion(layoutInflater);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        RotativeLoanContractsHomeBinding rotativeLoanContractsHomeBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater);
        int i3 = ToggleMessage + 63;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return rotativeLoanContractsHomeBindingIsEnabledMessageCompanion;
    }

    private static RotativeLoanContractsHomeBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = ToggleMessage + 5;
        Messages_gKt = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            i = R.layout.ICustomTabsCallbackDefault;
            z = true;
        } else {
            i = R.layout.ICustomTabsCallbackDefault;
            z = false;
        }
        RotativeLoanContractsHomeBinding rotativeLoanContractsHomeBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = Messages_gKt + 65;
        ToggleMessage = i4 % 128;
        if (i4 % 2 == 0) {
            return rotativeLoanContractsHomeBindingIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }

    private static RotativeLoanContractsHomeBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = R.id.IEngagementSignalsCallbackDefault;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i2);
        if (viewFindChildViewById != null) {
            int i3 = Messages_gKt + 93;
            ToggleMessage = i3 % 128;
            int i4 = i3 % 2;
            i2 = R.id.AudioAttributesCompatParcelizer;
            SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i2);
            if (somaProgressView != null) {
                int i5 = ToggleMessage + 5;
                Messages_gKt = i5 % 128;
                if (i5 % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                i2 = R.id.MediaBrowserCompatMediaBrowserImplApi214;
                SomaTabLayout somaTabLayout = (SomaTabLayout) ViewBindings.findChildViewById(view, i2);
                if (somaTabLayout != null) {
                    i2 = R.id.MediaBrowserCompatMediaBrowserImplBase3;
                    SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i2);
                    if (somaToolbar != null) {
                        int i6 = ToggleMessage + 105;
                        Messages_gKt = i6 % 128;
                        int i7 = i6 % 2;
                        i2 = R.id.MediaBrowserCompatMediaItem;
                        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i2);
                        if (viewPager2 != null) {
                            return new RotativeLoanContractsHomeBinding((ConstraintLayout) view, viewFindChildViewById, somaProgressView, somaTabLayout, somaToolbar, viewPager2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i2)));
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 79;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanion;
        if (i3 != 0) {
            int i4 = 95 / 0;
        }
        return constraintLayout;
    }
}
