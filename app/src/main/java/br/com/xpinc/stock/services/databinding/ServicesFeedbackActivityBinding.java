package br.com.xpinc.stock.services.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import br.com.xpinc.stock.services.R;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.LinkText;

/* JADX INFO: loaded from: classes4.dex */
public final class ServicesFeedbackActivityBinding implements ViewBinding {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    public final ConstraintLayout ColorUtils;
    public final LinkText ColorUtilsCompanion;
    public final SomaButton FlutterError;
    public final SomaToolbar IsEnabledMessage;
    public final SomaXpFeedbackMessageView IsEnabledMessageCompanion;
    private final ConstraintLayout ToggleMessage;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessage();
            throw null;
        }
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        int i3 = WakelockPlusApiCompanion + 3;
        Messages_gKt = i3 % 128;
        int i4 = i3 % 2;
        return constraintLayoutIsEnabledMessage;
    }

    private ServicesFeedbackActivityBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaXpFeedbackMessageView somaXpFeedbackMessageView, LinkText linkText, ConstraintLayout constraintLayout2, SomaToolbar somaToolbar) {
        this.ToggleMessage = constraintLayout;
        this.FlutterError = somaButton;
        this.IsEnabledMessageCompanion = somaXpFeedbackMessageView;
        this.ColorUtilsCompanion = linkText;
        this.ColorUtils = constraintLayout2;
        this.IsEnabledMessage = somaToolbar;
    }

    public static ServicesFeedbackActivityBinding ColorUtilsCompanion(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 85;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        ServicesFeedbackActivityBinding servicesFeedbackActivityBindingFlutterError = FlutterError(layoutInflater);
        int i4 = Messages_gKt + 39;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return servicesFeedbackActivityBindingFlutterError;
    }

    private static ServicesFeedbackActivityBinding FlutterError(LayoutInflater layoutInflater) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 21;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        return IsEnabledMessageCompanion(layoutInflater.inflate(R.layout.ToggleMessage, (ViewGroup) null, false));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046 A[PHI: r0
      0x0046: PHI (r0v5 com.xpinc.soma.typography.LinkText) = (r0v4 com.xpinc.soma.typography.LinkText), (r0v8 com.xpinc.soma.typography.LinkText) binds: [B:14:0x0050, B:11:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding IsEnabledMessageCompanion(android.view.View r10) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding.Messages_gKt
            int r1 = r1 + 51
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.services.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r5 = r2
            com.xpinc.soma.buttons.SomaButton r5 = (com.xpinc.soma.buttons.SomaButton) r5
            if (r5 == 0) goto L73
            int r1 = br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding.Messages_gKt
            int r1 = r1 + 53
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding.WakelockPlusApiCompanion = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L69
            int r1 = br.com.xpinc.stock.services.R.id._CREATION
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r6 = r2
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView r6 = (br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView) r6
            if (r6 == 0) goto L73
            int r1 = br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding.WakelockPlusApiCompanion
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding.Messages_gKt = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L48
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsCallbackStubProxy
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            com.xpinc.soma.typography.LinkText r0 = (com.xpinc.soma.typography.LinkText) r0
            r2 = 86
            int r2 = r2 / 0
            if (r0 == 0) goto L73
        L46:
            r7 = r0
            goto L53
        L48:
            int r1 = br.com.xpinc.stock.services.R.id.ICustomTabsCallbackStubProxy
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            com.xpinc.soma.typography.LinkText r0 = (com.xpinc.soma.typography.LinkText) r0
            if (r0 == 0) goto L73
            goto L46
        L53:
            r8 = r10
            androidx.constraintlayout.widget.ConstraintLayout r8 = (androidx.constraintlayout.widget.ConstraintLayout) r8
            int r1 = br.com.xpinc.stock.services.R.id.INotificationSideChannelStubProxy
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r1)
            r9 = r0
            com.xpinc.soma.toolbar.SomaToolbar r9 = (com.xpinc.soma.toolbar.SomaToolbar) r9
            if (r9 == 0) goto L73
            br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding r10 = new br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding
            r3 = r10
            r4 = r8
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return r10
        L69:
            int r0 = br.com.xpinc.stock.services.R.id._CREATION
            android.view.View r10 = androidx.viewbinding.ViewBindings.findChildViewById(r10, r0)
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView r10 = (br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView) r10
            r10 = 0
            throw r10
        L73:
            android.content.res.Resources r10 = r10.getResources()
            java.lang.String r10 = r10.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r10 = r1.concat(r10)
            r0.<init>(r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding.IsEnabledMessageCompanion(android.view.View):br.com.xpinc.stock.services.databinding.ServicesFeedbackActivityBinding");
    }

    public final ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 51;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        ConstraintLayout constraintLayout = this.ToggleMessage;
        int i5 = i3 + 101;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return constraintLayout;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
