package br.com.xp.main.databinding;

import android.view.View;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public final class FragmentProductsFlutterBinding implements ViewBinding {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final FragmentContainerView IsEnabledMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        throw null;
    }

    private FragmentContainerView IsEnabledMessageCompanion() {
        FragmentContainerView fragmentContainerView;
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 == 0) {
            fragmentContainerView = this.IsEnabledMessage;
            int i4 = 90 / 0;
        } else {
            fragmentContainerView = this.IsEnabledMessage;
        }
        int i5 = i3 + 49;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return fragmentContainerView;
        }
        throw null;
    }
}
