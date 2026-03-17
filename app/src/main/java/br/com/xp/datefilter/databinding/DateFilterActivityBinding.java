package br.com.xp.datefilter.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xp.components.XPPeriodicView;
import br.com.xp.datefilter.R;
import br.com.xp.xpviewcomponents.databinding.ToolbarBlackBinding;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes6.dex */
public final class DateFilterActivityBinding implements ViewBinding {
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    public final SomaButton ColorUtils;
    public final ListView ColorUtilsCompanion;
    public final LinearLayout FlutterError;
    public final SomaButton IsEnabledMessage;
    public final LinearLayout IsEnabledMessageCompanion;
    public final TextView Messages_gKt;
    public final XPPeriodicView ToggleMessage;
    public final TextView ToggleMessageCompanion;
    public final ToolbarBlackBinding WakelockPlusApi;
    public final ImageView WakelockPlusApiCompanion;
    private final ConstraintLayout WakelockPlusApiCompanionExternalSyntheticLambda0;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        ConstraintLayout constraintLayoutFlutterError;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 101;
        WakelockPlusApiCodec = i2 % 128;
        if (i2 % 2 != 0) {
            constraintLayoutFlutterError = FlutterError();
            int i3 = 7 / 0;
        } else {
            constraintLayoutFlutterError = FlutterError();
        }
        int i4 = WakelockPlusApiCodec + 25;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
        return constraintLayoutFlutterError;
    }

    private DateFilterActivityBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaButton somaButton2, LinearLayout linearLayout, ListView listView, LinearLayout linearLayout2, XPPeriodicView xPPeriodicView, ImageView imageView, TextView textView, TextView textView2, ToolbarBlackBinding toolbarBlackBinding) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = constraintLayout;
        this.ColorUtils = somaButton;
        this.IsEnabledMessage = somaButton2;
        this.FlutterError = linearLayout;
        this.ColorUtilsCompanion = listView;
        this.IsEnabledMessageCompanion = linearLayout2;
        this.ToggleMessage = xPPeriodicView;
        this.WakelockPlusApiCompanion = imageView;
        this.ToggleMessageCompanion = textView;
        this.Messages_gKt = textView2;
        this.WakelockPlusApi = toolbarBlackBinding;
    }

    public static DateFilterActivityBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 15;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(layoutInflater);
            throw null;
        }
        DateFilterActivityBinding dateFilterActivityBindingColorUtils = ColorUtils(layoutInflater);
        int i3 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 77;
        WakelockPlusApiCodec = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 45 / 0;
        }
        return dateFilterActivityBindingColorUtils;
    }

    private static DateFilterActivityBinding ColorUtils(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 103;
        WakelockPlusApiCodec = i2 % 128;
        return IsEnabledMessage(layoutInflater.inflate(i2 % 2 != 0 ? R.layout.ColorUtils : R.layout.ColorUtils, (ViewGroup) null, false));
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ad, code lost:
    
        if (r0 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        if (r0 != null) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c5, code lost:
    
        return new br.com.xp.datefilter.databinding.DateFilterActivityBinding((androidx.constraintlayout.widget.ConstraintLayout) r15, r5, r6, r7, r8, r9, r10, r11, r12, r13, br.com.xp.xpviewcomponents.databinding.ToolbarBlackBinding.FlutterError(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.datefilter.databinding.DateFilterActivityBinding IsEnabledMessage(android.view.View r15) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.datefilter.databinding.DateFilterActivityBinding.IsEnabledMessage(android.view.View):br.com.xp.datefilter.databinding.DateFilterActivityBinding");
    }

    public final ConstraintLayout FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 121;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        int i5 = i3 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        if (i5 % 2 != 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
