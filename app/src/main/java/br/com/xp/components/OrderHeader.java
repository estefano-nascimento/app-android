package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.xpviewcomponents.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\nR*\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0015\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014"}, d2 = {"Lbr/com/xp/components/OrderHeader;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/TextView;", "IsEnabledMessage", "Landroid/widget/TextView;", "ColorUtilsCompanion", "IsEnabledMessageCompanion", "", "value", "labelText", "Ljava/lang/String;", "getLabelText", "()Ljava/lang/String;", "setLabelText", "(Ljava/lang/String;)V", "valueText", "getValueText", "setValueText"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OrderHeader extends LinearLayout {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final TextView ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final TextView IsEnabledMessage;
    private String labelText;
    private String valueText;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OrderHeader(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError;
            int i3 = i2 + 31;
            ColorUtils = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 84 / 0;
            }
            int i5 = i2 + 13;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrderHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.labelText = "";
        this.valueText = "";
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.IEngagementSignalsCallbackStub, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.MediaSessionCompatMediaSessionImplApi19, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.ColorUtilsCompanion = (TextView) findViewById(R.id.AudioAttributesImplBaseParcelizer);
        this.IsEnabledMessage = (TextView) findViewById(R.id.MediaBrowserCompatApi21Impl);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplApi191);
        if (string == null) {
            string = this.labelText;
            int i = FlutterError + 105;
            ColorUtils = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        setLabelText(string);
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.MediaSessionCompatMediaSessionImplBase);
        Object obj = null;
        if (string2 == null) {
            int i4 = ColorUtils + 23;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                obj.hashCode();
                throw null;
            }
            string2 = this.valueText;
        }
        setValueText(string2);
        typedArrayObtainStyledAttributes.recycle();
        int i5 = FlutterError + 63;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void setLabelText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.labelText = str;
            this.ColorUtilsCompanion.setText(str);
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.labelText = str;
        this.ColorUtilsCompanion.setText(str);
        int i3 = FlutterError + 105;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
    }

    public final void setValueText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 77;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.valueText = str;
        this.IsEnabledMessage.setText(str);
        int i4 = FlutterError + 57;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String getValueText() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 121;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        String str = this.valueText;
        int i4 = i2 + 101;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getLabelText() {
        int i = 2 % 2;
        int i2 = FlutterError + 95;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String str = this.labelText;
        if (i3 == 0) {
            int i4 = 19 / 0;
        }
        return str;
    }
}
