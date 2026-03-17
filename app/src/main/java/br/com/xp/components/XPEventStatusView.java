package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.xpviewcomponents.R;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010\u0011\u001a\u00020\r8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u0010R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u001b\u001a\u0004\b\u001f\u0010\u001d\"\u0004\b \u0010\u0010R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010\f"}, d2 = {"Lbr/com/xp/components/XPEventStatusView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "dotted", "", "setDottedLine", "(Z)V", "", "bodyText", "setTextBody", "(Ljava/lang/String;)V", AlertTestTags.TITLE_TEXT, "setTitle", "Landroid/widget/TextView;", "IsEnabledMessageCompanion", "Landroid/widget/TextView;", "IsEnabledMessage", "ColorUtils", "Landroid/view/View;", "ColorUtilsCompanion", "Landroid/view/View;", "Ljava/lang/String;", "getTitleText", "()Ljava/lang/String;", "setTitleText", "getBodyText", "setBodyText", "Z", "getDotted", "()Z", "setDotted"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPEventStatusView extends LinearLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private final TextView ColorUtils;
    private final View ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TextView IsEnabledMessage;
    private String bodyText;
    private boolean dotted;
    private String titleText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPEventStatusView(Context context, AttributeSet attributeSet) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
        this.titleText = "";
        this.bodyText = "";
        this.dotted = true;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.PredictiveBackHandlerKt, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
            String string = typedArrayObtainStyledAttributes.getString(R.styleable.PredictiveBackHandlerKtPredictiveBackHandler4);
            if (string == null) {
                int i = FlutterError + 57;
                IsEnabledMessage = i % 128;
                if (i % 2 == 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                int i2 = 2 % 2;
                string = "";
            }
            this.titleText = string;
            this.bodyText = typedArrayObtainStyledAttributes.getString(R.styleable.ReportDrawnComposition);
            this.dotted = typedArrayObtainStyledAttributes.getBoolean(R.styleable.PredictiveBackHandlerKtPredictiveBackHandler31, true);
            typedArrayObtainStyledAttributes.recycle();
            int i3 = FlutterError + 85;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 2 % 2;
            }
        }
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.WakelockPlusApiCompanioncodec2, (ViewGroup) this, true);
        setOrientation(0);
        setGravity(17);
        this.IsEnabledMessage = (TextView) getChildAt(0).findViewById(R.id.AudioAttributesImplBaseParcelizer);
        this.ColorUtils = (TextView) getChildAt(0).findViewById(R.id.INotificationSideChannelStubProxy);
        this.ColorUtilsCompanion = getChildAt(0).findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi211);
        setTitle(this.titleText);
        setTextBody(this.bodyText);
        setDottedLine(this.dotted);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0026, code lost:
    
        r4.ColorUtilsCompanion.setVisibility(8);
        r5 = br.com.xp.components.XPEventStatusView.IsEnabledMessage + 25;
        br.com.xp.components.XPEventStatusView.FlutterError = r5 % 128;
        r5 = r5 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0036, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if ((!r5) != false) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r5 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        r1 = r1 + 7;
        br.com.xp.components.XPEventStatusView.FlutterError = r1 % 128;
        r1 = r1 % 2;
        r4.ColorUtilsCompanion.setVisibility(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setDottedLine(boolean r5) {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xp.components.XPEventStatusView.IsEnabledMessage
            int r2 = r1 + 51
            int r3 = r2 % 128
            br.com.xp.components.XPEventStatusView.FlutterError = r3
            int r2 = r2 % r0
            r3 = 0
            if (r2 == 0) goto L17
            r2 = 94
            int r2 = r2 / r3
            r5 = r5 ^ 1
            if (r5 == 0) goto L19
            goto L26
        L17:
            if (r5 == 0) goto L26
        L19:
            int r1 = r1 + 7
            int r5 = r1 % 128
            br.com.xp.components.XPEventStatusView.FlutterError = r5
            int r1 = r1 % r0
            android.view.View r5 = r4.ColorUtilsCompanion
            r5.setVisibility(r3)
            return
        L26:
            android.view.View r5 = r4.ColorUtilsCompanion
            r1 = 8
            r5.setVisibility(r1)
            int r5 = br.com.xp.components.XPEventStatusView.IsEnabledMessage
            int r5 = r5 + 25
            int r1 = r5 % 128
            br.com.xp.components.XPEventStatusView.FlutterError = r1
            int r5 = r5 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xp.components.XPEventStatusView.setDottedLine(boolean):void");
    }

    public final void setTextBody(String bodyText) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (bodyText != null) {
            int i5 = i3 + 45;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            this.ColorUtils.setText(bodyText);
        }
    }

    public final void setTitle(String titleText) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        if (titleText != null) {
            int i5 = i3 + 1;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                this.IsEnabledMessage.setText(titleText);
            } else {
                this.IsEnabledMessage.setText(titleText);
                throw null;
            }
        }
    }

    public final void setTitleText(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 43;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.titleText = str;
        int i4 = IsEnabledMessage + 63;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setDotted(boolean z) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.dotted = z;
        int i5 = i2 + 93;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final void setBodyText(String str) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 43;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        this.bodyText = str;
        int i5 = i2 + 103;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String getTitleText() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 41;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.titleText;
        int i4 = i2 + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final boolean getDotted() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        boolean z = this.dotted;
        int i4 = i3 + 3;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String getBodyText() {
        int i = 2 % 2;
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.bodyText;
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }
}
