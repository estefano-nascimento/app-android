package br.com.xp.components;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ViewFlipper;
import br.com.xp.xpviewcomponents.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lbr/com/xp/components/XPProgressCircle;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "progress", "", "setProgress", "(I)V", "", "indeterminate", "setIndeterminate", "(Z)V", "Landroid/widget/ProgressBar;", "ColorUtils", "Landroid/widget/ProgressBar;", "IsEnabledMessage", "Landroid/widget/ViewFlipper;", "ColorUtilsCompanion", "Landroid/widget/ViewFlipper;", "FlutterError"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPProgressCircle extends LinearLayout {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final ProgressBar IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ViewFlipper FlutterError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPProgressCircle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.IEngagementSignalsCallback_Parcel, (ViewGroup) this, true);
        this.IsEnabledMessage = (ProgressBar) findViewById(R.id.IPostMessageService);
        this.FlutterError = (ViewFlipper) findViewById(R.id.MediaBrowserCompatItemReceiver);
    }

    public final void setProgress(int progress) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            this.IsEnabledMessage.setProgress(progress);
            return;
        }
        this.IsEnabledMessage.setProgress(progress);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void setIndeterminate(boolean indeterminate) {
        int i = 2 % 2;
        if (indeterminate) {
            this.FlutterError.setDisplayedChild(1);
            int i2 = IsEnabledMessage + 19;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            return;
        }
        this.FlutterError.setDisplayedChild(0);
        this.IsEnabledMessage.setProgress(0);
        int i3 = IsEnabledMessage + 9;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }
}
