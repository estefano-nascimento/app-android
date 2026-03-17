package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.widget.databinding.ViewSimpleFilterBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPSimpleFilter;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "value", "", "setText", "(Ljava/lang/String;)V", "Lbr/com/xpinc/stock/widget/databinding/ViewSimpleFilterBinding;", "IsEnabledMessage", "Lbr/com/xpinc/stock/widget/databinding/ViewSimpleFilterBinding;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPSimpleFilter extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private ViewSimpleFilterBinding ColorUtils;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPSimpleFilter(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSimpleFilterBinding viewSimpleFilterBindingIsEnabledMessage = ViewSimpleFilterBinding.IsEnabledMessage(ExtentionsKt.ColorUtils(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSimpleFilterBindingIsEnabledMessage, "");
        this.ColorUtils = viewSimpleFilterBindingIsEnabledMessage;
    }

    public final void setText(String value) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(value, "");
            this.ColorUtils.IsEnabledMessageCompanion.setText(value);
            throw null;
        }
        Intrinsics.checkNotNullParameter(value, "");
        this.ColorUtils.IsEnabledMessageCompanion.setText(value);
        int i3 = FlutterError + 79;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPSimpleFilter$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/xpviewcomponents/XPSimpleFilter;", "p0", "", "p1", "", "FlutterError", "(Lbr/com/xpinc/stock/widget/xpviewcomponents/XPSimpleFilter;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        @BindingAdapter({"simpleFilterText"})
        @JvmStatic
        public static void FlutterError(XPSimpleFilter p0, String p1) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i2 = IsEnabledMessage + 51;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                p0.setText(p1);
                if (i3 == 0) {
                    int i4 = 97 / 0;
                }
            }
            int i5 = ColorUtils + 65;
            IsEnabledMessage = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 65 / 0;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @BindingAdapter({"simpleFilterText"})
    @JvmStatic
    public static final void setText(XPSimpleFilter xPSimpleFilter, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion.FlutterError(xPSimpleFilter, str);
        if (i3 == 0) {
            int i4 = 11 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 115;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 87;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
