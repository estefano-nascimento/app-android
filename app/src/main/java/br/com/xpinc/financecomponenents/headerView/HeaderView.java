package br.com.xpinc.financecomponenents.headerView;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.financecomponenents.databinding.HeaderViewBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\t\u0010\nR*\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financecomponenents/headerView/HeaderView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/financecomponenents/databinding/HeaderViewBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/financecomponenents/databinding/HeaderViewBinding;", "FlutterError", "", "value", "headerViewText", "Ljava/lang/String;", "getHeaderViewText", "()Ljava/lang/String;", "setHeaderViewText", "(Ljava/lang/String;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class HeaderView extends LinearLayout {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final HeaderViewBinding FlutterError;
    private String headerViewText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeaderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        HeaderViewBinding headerViewBindingColorUtilsCompanion = HeaderViewBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(headerViewBindingColorUtilsCompanion, "");
        this.FlutterError = headerViewBindingColorUtilsCompanion;
        this.headerViewText = "";
    }

    public final void setHeaderViewText(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 99;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.headerViewText = str;
        this.FlutterError.IsEnabledMessage.setText(str);
        int i4 = ColorUtils + 119;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 84 / 0;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/headerView/HeaderView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/headerView/HeaderView;", "p0", "", "p1", "", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/headerView/HeaderView;Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int FlutterError;

        private Companion() {
        }

        @BindingAdapter({"headerText"})
        @JvmStatic
        public static void ColorUtils(HeaderView p0, String p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 117;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 != null) {
                int i4 = FlutterError + 125;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                p0.setHeaderViewText(p1);
                if (i5 == 0) {
                    int i6 = 63 / 0;
                }
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String getHeaderViewText() {
        int i = 2 % 2;
        int i2 = ColorUtils + 13;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.headerViewText;
        int i4 = i3 + 13;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @BindingAdapter({"headerText"})
    @JvmStatic
    public static final void setHeaderText(HeaderView headerView, String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(headerView, str);
        int i4 = ColorUtils + 11;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 51;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
