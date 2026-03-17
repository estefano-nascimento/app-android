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
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR*\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/components/XPBadge;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/widget/TextView;", "IsEnabledMessage", "Landroid/widget/TextView;", "", "value", "badge", "I", "getBadge", "()I", "setBadge", "(I)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPBadge extends LinearLayout {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final TextView IsEnabledMessage;
    private int badge;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPBadge(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ((LayoutInflater) systemService).inflate(R.layout.ICustomTabsServiceStubProxy, (ViewGroup) this, true);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.OnBackPressedDispatcherOnBackPressedCancellable, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        this.IsEnabledMessage = (TextView) findViewById(R.id.ITrustedWebActivityServiceStubProxy);
        setBadge(typedArrayObtainStyledAttributes.getInt(R.styleable.OnBackPressedDispatcheraddCallback1, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPBadge(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = FlutterError + 95;
            int i3 = i2 % 128;
            ColorUtils = i3;
            if (i2 % 2 == 0) {
                throw null;
            }
            int i4 = i3 + 85;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 3 / 5;
            } else {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void setBadge(int i) {
        int i2 = 2 % 2;
        int i3 = ColorUtils + 123;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            this.badge = i;
            this.IsEnabledMessage.setText(String.valueOf(i));
            obj.hashCode();
            throw null;
        }
        this.badge = i;
        this.IsEnabledMessage.setText(String.valueOf(i));
        int i4 = ColorUtils + 29;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public final int getBadge() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = this.badge;
        int i6 = i3 + 65;
        FlutterError = i6 % 128;
        if (i6 % 2 != 0) {
            int i7 = 50 / 0;
        }
        return i5;
    }
}
