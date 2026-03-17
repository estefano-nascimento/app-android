package br.com.xpinc.finance.activation.advertisement.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.finance.activation.advertisement.R;
import br.com.xpinc.finance.financecomponents.components.view.MatchParentFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class FragmentDigitalAccountAdvertisementBottomSheetBinding implements ViewBinding {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;
    private final MatchParentFrameLayout ColorUtils;
    public final MatchParentFrameLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 25;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private FragmentDigitalAccountAdvertisementBottomSheetBinding(MatchParentFrameLayout matchParentFrameLayout, MatchParentFrameLayout matchParentFrameLayout2) {
        this.ColorUtils = matchParentFrameLayout;
        this.IsEnabledMessageCompanion = matchParentFrameLayout2;
    }

    public static FragmentDigitalAccountAdvertisementBottomSheetBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FragmentDigitalAccountAdvertisementBottomSheetBinding fragmentDigitalAccountAdvertisementBottomSheetBindingIsEnabledMessageCompanion = IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.ToggleMessage, viewGroup, false));
        int i4 = IsEnabledMessage + 107;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return fragmentDigitalAccountAdvertisementBottomSheetBindingIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static FragmentDigitalAccountAdvertisementBottomSheetBinding IsEnabledMessageCompanion(View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        MatchParentFrameLayout matchParentFrameLayout = (MatchParentFrameLayout) view;
        FragmentDigitalAccountAdvertisementBottomSheetBinding fragmentDigitalAccountAdvertisementBottomSheetBinding = new FragmentDigitalAccountAdvertisementBottomSheetBinding(matchParentFrameLayout, matchParentFrameLayout);
        int i4 = ColorUtilsCompanion + 73;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return fragmentDigitalAccountAdvertisementBottomSheetBinding;
    }

    public final MatchParentFrameLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            return this.ColorUtils;
        }
        throw null;
    }
}
