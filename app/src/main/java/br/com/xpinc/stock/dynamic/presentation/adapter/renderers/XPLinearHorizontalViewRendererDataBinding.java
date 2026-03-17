package br.com.xpinc.stock.dynamic.presentation.adapter.renderers;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import androidx.databinding.DataBindingUtil;
import br.com.xpinc.stock.commons.extensions.ViewExtensionsKt;
import br.com.xpinc.stock.dynamic.R;
import br.com.xpinc.stock.dynamic.databinding.ItemSimpleLinearHorizontalBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/XPLinearHorizontalViewRendererDataBinding;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/dynamic/databinding/ItemSimpleLinearHorizontalBinding;", "binding", "Lbr/com/xpinc/stock/dynamic/databinding/ItemSimpleLinearHorizontalBinding;", "getBinding", "()Lbr/com/xpinc/stock/dynamic/databinding/ItemSimpleLinearHorizontalBinding;", "setBinding", "(Lbr/com/xpinc/stock/dynamic/databinding/ItemSimpleLinearHorizontalBinding;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPLinearHorizontalViewRendererDataBinding extends LinearLayout {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private ItemSimpleLinearHorizontalBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPLinearHorizontalViewRendererDataBinding(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        this.binding = (ItemSimpleLinearHorizontalBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.FlutterError, this, true);
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/stock/dynamic/presentation/adapter/renderers/XPLinearHorizontalViewRendererDataBinding$Companion;", "", "<init>", "()V", "Landroid/widget/TextView;", "p0", "", "p1", "", "IsEnabledMessage", "(Landroid/widget/TextView;Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int FlutterError = 1;

        private Companion() {
        }

        @BindingAdapter({"textColorValue"})
        @JvmStatic
        public static void IsEnabledMessage(TextView p0, Integer p1) {
            int i = 2 % 2;
            int i2 = ColorUtils + 105;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                Context context = p0.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                p0.setTextColor(ViewExtensionsKt.FlutterError(context, android.R.attr.textColorPrimary));
            } else {
                p0.setTextColor(p1.intValue());
                int i3 = ColorUtils + 57;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setBinding(ItemSimpleLinearHorizontalBinding itemSimpleLinearHorizontalBinding) {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(itemSimpleLinearHorizontalBinding, "");
        this.binding = itemSimpleLinearHorizontalBinding;
        int i4 = IsEnabledMessage + 117;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 73 / 0;
        }
    }

    public final ItemSimpleLinearHorizontalBinding getBinding() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ItemSimpleLinearHorizontalBinding itemSimpleLinearHorizontalBinding = this.binding;
        if (i3 != 0) {
            int i4 = 49 / 0;
        }
        return itemSimpleLinearHorizontalBinding;
    }

    @BindingAdapter({"textColorValue"})
    @JvmStatic
    public static final void setTextColor$dynamic_release(TextView textView, Integer num) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Companion.IsEnabledMessage(textView, num);
        int i4 = FlutterError + 67;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    static {
        int i = IsEnabledMessageCompanion + 105;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
