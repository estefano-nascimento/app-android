package br.com.xpinc.stock.home.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.stock.home.R;
import com.xpinc.soma.banners.expandable.button.SomaBannerExpandableButton;

/* JADX INFO: loaded from: classes3.dex */
public final class HomeFragmentBinding implements ViewBinding {
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2;
    public final SomaBannerExpandableButton ColorUtils;
    public final FrameLayout ColorUtilsCompanion;
    public final FrameLayout FlutterError;
    public final FrameLayout IsEnabledMessage;
    public final FrameLayout IsEnabledMessageCompanion;
    public final FrameLayout Messages_gKt;
    public final FrameLayout ToggleMessage;
    public final FrameLayout ToggleMessageCompanion;
    public final FrameLayout WakelockPlusApi;
    private final ScrollView WakelockPlusApiCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private HomeFragmentBinding(ScrollView scrollView, FrameLayout frameLayout, FrameLayout frameLayout2, FrameLayout frameLayout3, SomaBannerExpandableButton somaBannerExpandableButton, FrameLayout frameLayout4, FrameLayout frameLayout5, FrameLayout frameLayout6, FrameLayout frameLayout7, FrameLayout frameLayout8) {
        this.WakelockPlusApiCompanion = scrollView;
        this.IsEnabledMessage = frameLayout;
        this.FlutterError = frameLayout2;
        this.ColorUtilsCompanion = frameLayout3;
        this.ColorUtils = somaBannerExpandableButton;
        this.IsEnabledMessageCompanion = frameLayout4;
        this.Messages_gKt = frameLayout5;
        this.ToggleMessage = frameLayout6;
        this.WakelockPlusApi = frameLayout7;
        this.ToggleMessageCompanion = frameLayout8;
    }

    public static HomeFragmentBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 1;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        HomeFragmentBinding homeFragmentBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.IsEnabledMessageCompanion, viewGroup, false));
        int i4 = WakelockPlusApiCompanioncodec2 + 95;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 != 0) {
            return homeFragmentBindingIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008b A[PHI: r2
      0x008b: PHI (r2v10 android.widget.FrameLayout) = (r2v9 android.widget.FrameLayout), (r2v14 android.widget.FrameLayout) binds: [B:26:0x0089, B:23:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.home.databinding.HomeFragmentBinding IsEnabledMessageCompanion(android.view.View r14) {
        /*
            Method dump skipped, instruction units count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.home.databinding.HomeFragmentBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.stock.home.databinding.HomeFragmentBinding");
    }

    public final ScrollView ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 111;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        ScrollView scrollView = this.WakelockPlusApiCompanion;
        int i4 = i2 + 61;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return scrollView;
    }
}
