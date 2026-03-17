package br.com.xp.dynamic.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.DataBindingUtil;
import br.com.xp.dynamic.R;
import br.com.xp.dynamic.databinding.ViewDynamicTitleItemBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeItemDataBindingView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getMinimumHeight", "()I", "Lbr/com/xp/dynamic/databinding/ViewDynamicTitleItemBinding;", "viewDynamicTitleItemBinding", "Lbr/com/xp/dynamic/databinding/ViewDynamicTitleItemBinding;", "getViewDynamicTitleItemBinding", "()Lbr/com/xp/dynamic/databinding/ViewDynamicTitleItemBinding;", "setViewDynamicTitleItemBinding", "(Lbr/com/xp/dynamic/databinding/ViewDynamicTitleItemBinding;)V", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPDynamicHomeItemDataBindingView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 0;
    public static final int MINIMUM_HEIGTH = 55;
    private ViewDynamicTitleItemBinding viewDynamicTitleItemBinding;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ XPDynamicHomeItemDataBindingView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 47;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            int i5 = i2 + 123;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPDynamicHomeItemDataBindingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        Object systemService = context.getSystemService("layout_inflater");
        Intrinsics.checkNotNull(systemService, "");
        ViewDynamicTitleItemBinding viewDynamicTitleItemBinding = (ViewDynamicTitleItemBinding) DataBindingUtil.inflate((LayoutInflater) systemService, R.layout.MediaBrowserCompatApi21Impl, this, true);
        this.viewDynamicTitleItemBinding = viewDynamicTitleItemBinding;
        viewDynamicTitleItemBinding.WakelockPlusApiCompanion.setOutAnimation(context, R.anim.ColorUtils);
        this.viewDynamicTitleItemBinding.WakelockPlusApiCompanion.setInAnimation(context, R.anim.FlutterError);
    }

    @Override // android.view.View
    public final int getMinimumHeight() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int i4 = (int) (getResources().getDisplayMetrics().density * 55.0f);
        int i5 = IsEnabledMessage + 19;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 87 / 0;
        }
        return i4;
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xp/dynamic/component/XPDynamicHomeItemDataBindingView$Companion;", "", "<init>", "()V", "", "MINIMUM_HEIGTH", "I"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setViewDynamicTitleItemBinding(ViewDynamicTitleItemBinding viewDynamicTitleItemBinding) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(viewDynamicTitleItemBinding, "");
        this.viewDynamicTitleItemBinding = viewDynamicTitleItemBinding;
        if (i3 != 0) {
            int i4 = 32 / 0;
        }
        int i5 = IsEnabledMessage + 123;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final ViewDynamicTitleItemBinding getViewDynamicTitleItemBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.viewDynamicTitleItemBinding;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = IsEnabledMessageCompanion + 77;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
