package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import br.com.xp.push.R;
import com.google.android.material.tabs.TabLayout;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityApprovalsBinding implements ViewBinding {
    private static int ToggleMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaToolbar ColorUtils;
    public final ViewPager2 ColorUtilsCompanion;
    public final TabLayout FlutterError;
    private final ConstraintLayout IsEnabledMessage;
    public final SomaProgressView IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 37;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = WakelockPlusApiCompanion + 33;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return constraintLayoutIsEnabledMessageCompanion;
        }
        throw null;
    }

    private ActivityApprovalsBinding(ConstraintLayout constraintLayout, SomaProgressView somaProgressView, TabLayout tabLayout, SomaToolbar somaToolbar, ViewPager2 viewPager2) {
        this.IsEnabledMessage = constraintLayout;
        this.IsEnabledMessageCompanion = somaProgressView;
        this.FlutterError = tabLayout;
        this.ColorUtils = somaToolbar;
        this.ColorUtilsCompanion = viewPager2;
    }

    public static ActivityApprovalsBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 67;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityApprovalsBinding activityApprovalsBindingIsEnabledMessage = IsEnabledMessage(layoutInflater);
        int i4 = WakelockPlusApiCompanion + 99;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return activityApprovalsBindingIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static ActivityApprovalsBinding IsEnabledMessage(LayoutInflater layoutInflater) {
        int i;
        boolean z;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApiCompanion + 25;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            i = R.layout.IsEnabledMessage;
            z = true;
        } else {
            i = R.layout.IsEnabledMessage;
            z = false;
        }
        ActivityApprovalsBinding activityApprovalsBindingColorUtilsCompanion = ColorUtilsCompanion(layoutInflater.inflate(i, (ViewGroup) null, z));
        int i4 = WakelockPlusApiCompanion + 105;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return activityApprovalsBindingColorUtilsCompanion;
    }

    private static ActivityApprovalsBinding ColorUtilsCompanion(View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 109;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i3 = R.id.IEngagementSignalsCallbackStub;
        SomaProgressView somaProgressView = (SomaProgressView) ViewBindings.findChildViewById(view, i3);
        if (somaProgressView != null) {
            i3 = R.id.ITrustedWebActivityCallbackDefault;
            TabLayout tabLayout = (TabLayout) ViewBindings.findChildViewById(view, i3);
            if (tabLayout != null) {
                int i4 = WakelockPlusApiCompanion + 101;
                ToggleMessageCompanion = i4 % 128;
                if (i4 % 2 != 0) {
                    throw null;
                }
                i3 = R.id.ITrustedWebActivityServiceStub;
                SomaToolbar somaToolbar = (SomaToolbar) ViewBindings.findChildViewById(view, i3);
                if (somaToolbar != null) {
                    i3 = R.id.IconCompatParcelizer;
                    ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(view, i3);
                    if (viewPager2 != null) {
                        ActivityApprovalsBinding activityApprovalsBinding = new ActivityApprovalsBinding((ConstraintLayout) view, somaProgressView, tabLayout, somaToolbar, viewPager2);
                        int i5 = WakelockPlusApiCompanion + 69;
                        ToggleMessageCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        return activityApprovalsBinding;
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i3)));
    }

    public final ConstraintLayout IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessage;
        int i5 = i3 + 25;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        throw null;
    }
}
