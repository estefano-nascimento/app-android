package br.com.xpinc.mobile.soma.cells.databinding;

import android.view.View;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.viewbinding.ViewBinding;

/* JADX INFO: loaded from: classes8.dex */
public final class ViewSomaXpTrackingBinding implements ViewBinding {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final LinearLayoutCompat IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        LinearLayoutCompat linearLayoutCompatIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 67;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return linearLayoutCompatIsEnabledMessage;
    }

    private LinearLayoutCompat IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        LinearLayoutCompat linearLayoutCompat = this.IsEnabledMessageCompanion;
        int i5 = i3 + 77;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return linearLayoutCompat;
    }
}
