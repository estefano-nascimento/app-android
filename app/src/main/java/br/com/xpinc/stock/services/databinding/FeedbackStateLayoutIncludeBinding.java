package br.com.xpinc.stock.services.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.toolbar.SomaToolbar;

/* JADX INFO: loaded from: classes4.dex */
public final class FeedbackStateLayoutIncludeBinding implements ViewBinding {
    private static int WakelockPlusApi = 1;
    private static int WakelockPlusApiCompanion;
    public final SomaXpFeedbackMessageView ColorUtils;
    public final SomaButton ColorUtilsCompanion;
    public final SomaToolbar FlutterError;
    public final ConstraintLayout IsEnabledMessage;
    private final ConstraintLayout IsEnabledMessageCompanion;

    @Override // androidx.viewbinding.ViewBinding
    public final /* synthetic */ View getRoot() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 77;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ConstraintLayout constraintLayoutIsEnabledMessage = IsEnabledMessage();
        if (i3 == 0) {
            int i4 = 18 / 0;
        }
        return constraintLayoutIsEnabledMessage;
    }

    private FeedbackStateLayoutIncludeBinding(ConstraintLayout constraintLayout, SomaButton somaButton, SomaXpFeedbackMessageView somaXpFeedbackMessageView, ConstraintLayout constraintLayout2, SomaToolbar somaToolbar) {
        this.IsEnabledMessageCompanion = constraintLayout;
        this.ColorUtilsCompanion = somaButton;
        this.ColorUtils = somaXpFeedbackMessageView;
        this.IsEnabledMessage = constraintLayout2;
        this.FlutterError = somaToolbar;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b A[PHI: r0
      0x003b: PHI (r0v4 br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView) = 
      (r0v3 br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView)
      (r0v7 br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView)
     binds: [B:10:0x0039, B:7:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding IsEnabledMessage(android.view.View r9) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding.WakelockPlusApiCompanion
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            int r1 = br.com.xpinc.stock.services.R.id.ToggleMessage
            android.view.View r2 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r5 = r2
            com.xpinc.soma.buttons.SomaButton r5 = (com.xpinc.soma.buttons.SomaButton) r5
            if (r5 == 0) goto L52
            int r1 = br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding.WakelockPlusApiCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding.WakelockPlusApi = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L31
            int r1 = br.com.xpinc.stock.services.R.id._CREATION
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView r0 = (br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView) r0
            r2 = 42
            int r2 = r2 / 0
            if (r0 == 0) goto L52
            goto L3b
        L31:
            int r1 = br.com.xpinc.stock.services.R.id._CREATION
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView r0 = (br.com.xpinc.mobile.soma.feedbackmessage.SomaXpFeedbackMessageView) r0
            if (r0 == 0) goto L52
        L3b:
            r6 = r0
            r7 = r9
            androidx.constraintlayout.widget.ConstraintLayout r7 = (androidx.constraintlayout.widget.ConstraintLayout) r7
            int r1 = br.com.xpinc.stock.services.R.id.INotificationSideChannelStubProxy
            android.view.View r0 = androidx.viewbinding.ViewBindings.findChildViewById(r9, r1)
            r8 = r0
            com.xpinc.soma.toolbar.SomaToolbar r8 = (com.xpinc.soma.toolbar.SomaToolbar) r8
            if (r8 == 0) goto L52
            br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding r9 = new br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding
            r3 = r9
            r4 = r7
            r3.<init>(r4, r5, r6, r7, r8)
            return r9
        L52:
            android.content.res.Resources r9 = r9.getResources()
            java.lang.String r9 = r9.getResourceName(r1)
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Missing required view with ID: "
            java.lang.String r9 = r1.concat(r9)
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding.IsEnabledMessage(android.view.View):br.com.xpinc.stock.services.databinding.FeedbackStateLayoutIncludeBinding");
    }

    private ConstraintLayout IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 77;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        ConstraintLayout constraintLayout = this.IsEnabledMessageCompanion;
        int i5 = i2 + 61;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return constraintLayout;
    }
}
