package br.com.xpinc.financecomponenents.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.buttons.SomaLoadingButton;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.feedback.SomaFeedback;
import com.xpinc.soma.toolbar.SomaToolbar;
import com.xpinc.soma.typography.SomaTextView;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityFeedbackBindingImpl extends ActivityFeedbackBinding {
    private static int ArtificialStackFrames = 1;
    private static int ICustomTabsCallbackDefault = 0;
    private static final ViewDataBinding.IncludedLayouts WakelockPlusApi = null;
    private static int WakelockPlusApiCodec = 0;
    private static final SparseIntArray WakelockPlusApiCompanionExternalSyntheticLambda0;
    private static int _CREATION = 1;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ConstraintLayout WakelockPlusApiCompanioncodec2;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        WakelockPlusApiCompanionExternalSyntheticLambda0 = sparseIntArray;
        sparseIntArray.put(R.id.MediaControllerCompatMediaControllerImplApi21ExtraCallback, 1);
        sparseIntArray.put(R.id.IPostMessageServiceStub, 2);
        sparseIntArray.put(R.id.ICustomTabsCallback, 3);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplBase5, 4);
        sparseIntArray.put(R.id.MediaBrowserCompatMediaBrowserImplApi213, 5);
        sparseIntArray.put(R.id.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21, 6);
        sparseIntArray.put(R.id.MediaBrowserCompatSubscriptionCallback, 7);
        sparseIntArray.put(R.id.MediaBrowserCompatSubscriptionCallbackSubscriptionCallbackApi26, 8);
        int i = WakelockPlusApiCodec + 79;
        ArtificialStackFrames = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public ActivityFeedbackBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        this(dataBindingComponent, view, mapBindings(dataBindingComponent, view, 9, WakelockPlusApi, WakelockPlusApiCompanionExternalSyntheticLambda0));
    }

    private ActivityFeedbackBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, (SomaFeedback) objArr[3], (ImageView) objArr[2], (SomaLoadingButton) objArr[7], (SomaButton) objArr[8], (SomaDialog) objArr[6], (SomaTextView) objArr[5], (SomaTextView) objArr[4], (SomaToolbar) objArr[1]);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArr[0];
        this.WakelockPlusApiCompanioncodec2 = constraintLayout;
        constraintLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    @Override // androidx.databinding.ViewDataBinding
    public void invalidateAll() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 2L;
        }
        requestRebind();
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean hasPendingBindings() {
        synchronized (this) {
            return this.WakelockPlusApiCompanionExternalSyntheticLambda1 != 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        r5 = br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBindingImpl._CREATION + 23;
        br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBindingImpl.ICustomTabsCallbackDefault = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (br.com.xpinc.financecomponenents.BR.FlutterError == r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (br.com.xpinc.financecomponenents.BR.FlutterError == r5) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        ColorUtils((br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel) r6);
     */
    @Override // androidx.databinding.ViewDataBinding
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean setVariable(int r5, java.lang.Object r6) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBindingImpl.ICustomTabsCallbackDefault
            int r1 = r1 + 123
            int r2 = r1 % 128
            br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBindingImpl._CREATION = r2
            int r1 = r1 % r0
            r2 = 0
            if (r1 != 0) goto L17
            int r1 = br.com.xpinc.financecomponenents.BR.FlutterError
            r3 = 13
            int r3 = r3 / r2
            if (r1 != r5) goto L22
            goto L1b
        L17:
            int r1 = br.com.xpinc.financecomponenents.BR.FlutterError
            if (r1 != r5) goto L22
        L1b:
            br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel r6 = (br.com.xpinc.financecomponenents.feedback.FeedbackActivityViewModel) r6
            r4.ColorUtils(r6)
            r2 = 1
            goto L2b
        L22:
            int r5 = br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBindingImpl._CREATION
            int r5 = r5 + 23
            int r6 = r5 % 128
            br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBindingImpl.ICustomTabsCallbackDefault = r6
            int r5 = r5 % r0
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBindingImpl.setVariable(int, java.lang.Object):boolean");
    }

    @Override // br.com.xpinc.financecomponenents.databinding.ActivityFeedbackBinding
    public final void ColorUtils(FeedbackActivityViewModel feedbackActivityViewModel) {
        int i = 2 % 2;
        int i2 = ICustomTabsCallbackDefault + 117;
        _CREATION = i2 % 128;
        int i3 = i2 % 2;
        this.ColorUtilsCompanion = feedbackActivityViewModel;
        int i4 = ICustomTabsCallbackDefault + 85;
        _CREATION = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.databinding.ViewDataBinding
    public void executeBindings() {
        synchronized (this) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0L;
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public boolean onFieldChange(int i, Object obj, int i2) {
        int i3 = 2 % 2;
        int i4 = _CREATION + 73;
        ICustomTabsCallbackDefault = i4 % 128;
        return i4 % 2 != 0;
    }
}
