package br.com.xp.components;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xp.shared.extensions.KotlinExtensionsKt;
import br.com.xp.xpviewcomponents.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018"}, d2 = {"Lbr/com/xp/components/XPCheckItemView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "value", "", "setTitle", "(Ljava/lang/String;)V", "", "selected", "setSelectedRadio", "(Z)V", "Landroid/widget/TextView;", "FlutterError", "Landroid/widget/TextView;", "ColorUtilsCompanion", "Lbr/com/xp/components/XPCheckboxButton;", "Lbr/com/xp/components/XPCheckboxButton;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPCheckItemView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final XPCheckboxButton ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final TextView ColorUtilsCompanion;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPCheckItemView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessage + 3;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = IsEnabledMessage;
            int i6 = i5 + 11;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = i5 + 49;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPCheckItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultRegistryKtrememberLauncherForActivityResult11ExternalSyntheticLambda0, i, i);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.IEngagementSignalsCallback, (ViewGroup) this, true);
        this.ColorUtilsCompanion = (TextView) findViewById(R.id.MediaBrowserCompatCustomActionResultReceiver);
        this.ColorUtils = (XPCheckboxButton) findViewById(R.id.ITrustedWebActivityCallbackDefault);
        try {
            setTitle(typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultRegistryKtrememberLauncherForActivityResult11invokeinlinedonDispose1));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void setTitle(String value) {
        int i = 2 % 2;
        int i2 = ColorUtils + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        if (KotlinExtensionsKt.ColorUtilsCompanion(value)) {
            this.ColorUtilsCompanion.setText(value);
            int i4 = IsEnabledMessage + 91;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setSelectedRadio(boolean selected) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            this.ColorUtils.setButtonChecked(selected);
            return;
        }
        this.ColorUtils.setButtonChecked(selected);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XPCheckItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public XPCheckItemView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
