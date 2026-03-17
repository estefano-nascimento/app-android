package br.com.xp.push.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import br.com.xp.push.R;
import com.xpinc.soma.buttons.SomaButton;

/* JADX INFO: loaded from: classes3.dex */
public final class ActivityPushSummaryBinding implements ViewBinding {
    private static int Messages_gKt = 0;
    private static int WakelockPlusApiCompanion = 1;
    public final SomaButton ColorUtils;
    public final Button ColorUtilsCompanion;
    public final RecyclerView FlutterError;
    public final ProgressBar IsEnabledMessage;
    public final SomaButton IsEnabledMessageCompanion;
    public final TextView ToggleMessage;
    private final ConstraintLayout ToggleMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 109;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        throw null;
    }

    private ActivityPushSummaryBinding(ConstraintLayout constraintLayout, SomaButton somaButton, Button button, SomaButton somaButton2, ProgressBar progressBar, RecyclerView recyclerView, TextView textView) {
        this.ToggleMessageCompanion = constraintLayout;
        this.ColorUtils = somaButton;
        this.ColorUtilsCompanion = button;
        this.IsEnabledMessageCompanion = somaButton2;
        this.IsEnabledMessage = progressBar;
        this.FlutterError = recyclerView;
        this.ToggleMessage = textView;
    }

    public static ActivityPushSummaryBinding IsEnabledMessageCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 61;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        ActivityPushSummaryBinding activityPushSummaryBindingFlutterError = FlutterError(layoutInflater);
        if (i3 != 0) {
            int i4 = 7 / 0;
        }
        int i5 = Messages_gKt + 17;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            return activityPushSummaryBindingFlutterError;
        }
        throw null;
    }

    private static ActivityPushSummaryBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 69;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ActivityPushSummaryBinding activityPushSummaryBindingIsEnabledMessage = IsEnabledMessage(layoutInflater.inflate(R.layout.ColorUtils, (ViewGroup) null, false));
        int i4 = WakelockPlusApiCompanion + 111;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 62 / 0;
        }
        return activityPushSummaryBindingIsEnabledMessage;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r2 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0071, code lost:
    
        if (r2 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        r1 = new br.com.xp.push.databinding.ActivityPushSummaryBinding((androidx.constraintlayout.widget.ConstraintLayout) r11, r5, r6, r7, r8, r9, r2);
        r11 = br.com.xp.push.databinding.ActivityPushSummaryBinding.WakelockPlusApiCompanion + 97;
        br.com.xp.push.databinding.ActivityPushSummaryBinding.Messages_gKt = r11 % 128;
        r11 = r11 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xp.push.databinding.ActivityPushSummaryBinding IsEnabledMessage(android.view.View r11) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.push.R.id.IsEnabledMessageCompanion
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r5 = r2
            com.xpinc.soma.buttons.SomaButton r5 = (com.xpinc.soma.buttons.SomaButton) r5
            if (r5 == 0) goto L91
            int r1 = br.com.xp.push.databinding.ActivityPushSummaryBinding.Messages_gKt
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xp.push.databinding.ActivityPushSummaryBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xp.push.R.id.Messages_gKt
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r6 = r2
            android.widget.Button r6 = (android.widget.Button) r6
            if (r6 == 0) goto L91
            int r1 = br.com.xp.push.databinding.ActivityPushSummaryBinding.WakelockPlusApiCompanion
            int r1 = r1 + 121
            int r2 = r1 % 128
            br.com.xp.push.databinding.ActivityPushSummaryBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L87
            int r1 = br.com.xp.push.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r7 = r2
            com.xpinc.soma.buttons.SomaButton r7 = (com.xpinc.soma.buttons.SomaButton) r7
            if (r7 == 0) goto L91
            int r1 = br.com.xp.push.R.id.ICustomTabsService_Parcel
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r8 = r2
            android.widget.ProgressBar r8 = (android.widget.ProgressBar) r8
            if (r8 == 0) goto L91
            int r1 = br.com.xp.push.R.id.ICustomTabsServiceStub
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            r9 = r2
            androidx.recyclerview.widget.RecyclerView r9 = (androidx.recyclerview.widget.RecyclerView) r9
            if (r9 == 0) goto L91
            int r1 = br.com.xp.push.databinding.ActivityPushSummaryBinding.Messages_gKt
            int r1 = r1 + 99
            int r2 = r1 % 128
            br.com.xp.push.databinding.ActivityPushSummaryBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L69
            int r1 = br.com.xp.push.R.id.INotificationSideChannelDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            r3 = 43
            int r3 = r3 / 0
            if (r2 == 0) goto L91
        L67:
            r10 = r2
            goto L74
        L69:
            int r1 = br.com.xp.push.R.id.INotificationSideChannelDefault
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r1)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L91
            goto L67
        L74:
            br.com.xp.push.databinding.ActivityPushSummaryBinding r1 = new br.com.xp.push.databinding.ActivityPushSummaryBinding
            r4 = r11
            androidx.constraintlayout.widget.ConstraintLayout r4 = (androidx.constraintlayout.widget.ConstraintLayout) r4
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            int r11 = br.com.xp.push.databinding.ActivityPushSummaryBinding.WakelockPlusApiCompanion
            int r11 = r11 + 97
            int r2 = r11 % 128
            br.com.xp.push.databinding.ActivityPushSummaryBinding.Messages_gKt = r2
            int r11 = r11 % r0
            return r1
        L87:
            int r0 = br.com.xp.push.R.id.ToggleMessage
            android.view.View r11 = androidx.viewbinding.ViewBindings.findChildViewById(r11, r0)
            com.xpinc.soma.buttons.SomaButton r11 = (com.xpinc.soma.buttons.SomaButton) r11
            r11 = 0
            throw r11
        L91:
            android.content.res.Resources r11 = r11.getResources()
            java.lang.String r11 = r11.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r11 = r1.concat(r11)
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.push.databinding.ActivityPushSummaryBinding.IsEnabledMessage(android.view.View):br.com.xp.push.databinding.ActivityPushSummaryBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 59;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessageCompanion;
        int i5 = i3 + 67;
        WakelockPlusApiCompanion = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
