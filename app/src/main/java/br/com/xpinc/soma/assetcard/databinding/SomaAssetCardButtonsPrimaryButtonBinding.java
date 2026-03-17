package br.com.xpinc.soma.assetcard.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.soma.assetcard.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class SomaAssetCardButtonsPrimaryButtonBinding implements ViewBinding {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final SomaButton FlutterError;
    public final SomaButton IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SomaButton somaButtonColorUtils = ColorUtils();
        int i4 = ColorUtils + 103;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaButtonColorUtils;
        }
        throw null;
    }

    private SomaAssetCardButtonsPrimaryButtonBinding(SomaButton somaButton, SomaButton somaButton2) {
        this.FlutterError = somaButton;
        this.IsEnabledMessageCompanion = somaButton2;
    }

    public static SomaAssetCardButtonsPrimaryButtonBinding ColorUtilsCompanion(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        ColorUtilsCompanion = i2 % 128;
        SomaAssetCardButtonsPrimaryButtonBinding somaAssetCardButtonsPrimaryButtonBindingColorUtils = ColorUtils(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.IsEnabledMessageCompanion : R.layout.IsEnabledMessageCompanion, viewGroup, false));
        int i3 = ColorUtils + 97;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 1 / 0;
        }
        return somaAssetCardButtonsPrimaryButtonBindingColorUtils;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002f, code lost:
    
        throw new java.lang.NullPointerException("rootView");
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (r3 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
    
        if (r3 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r3 = (com.xpinc.soma.buttons.SomaButton) r3;
        r1 = new br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding(r3, r3);
        r3 = br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding.ColorUtils + 95;
        br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding.ColorUtilsCompanion = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0027, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding ColorUtils(android.view.View r3) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding.ColorUtils
            int r1 = r1 + 95
            int r2 = r1 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            if (r1 == 0) goto L15
            r1 = 41
            int r1 = r1 / 0
            if (r3 == 0) goto L28
            goto L17
        L15:
            if (r3 == 0) goto L28
        L17:
            com.xpinc.soma.buttons.SomaButton r3 = (com.xpinc.soma.buttons.SomaButton) r3
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding r1 = new br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding
            r1.<init>(r3, r3)
            int r3 = br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding.ColorUtils
            int r3 = r3 + 95
            int r2 = r3 % 128
            br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding.ColorUtilsCompanion = r2
            int r3 = r3 % r0
            return r1
        L28:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            java.lang.String r0 = "rootView"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding.ColorUtils(android.view.View):br.com.xpinc.soma.assetcard.databinding.SomaAssetCardButtonsPrimaryButtonBinding");
    }

    private SomaButton ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 101;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        throw null;
    }
}
