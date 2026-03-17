package br.com.xpinc.stock.widget.xpviewcomponents;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.ViewTitleDescriptionRowBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPTitleDescriptionRowView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "value", "", "setTitleRow", "(Ljava/lang/String;)V", "setDescriptionRow", "Lbr/com/xpinc/stock/widget/databinding/ViewTitleDescriptionRowBinding;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/stock/widget/databinding/ViewTitleDescriptionRowBinding;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class XPTitleDescriptionRowView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ViewTitleDescriptionRowBinding ColorUtilsCompanion;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XPTitleDescriptionRowView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.style.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullParameter(context, "");
        ViewTitleDescriptionRowBinding viewTitleDescriptionRowBindingIsEnabledMessage = ViewTitleDescriptionRowBinding.IsEnabledMessage(ExtentionsKt.ColorUtils(context), this);
        Intrinsics.checkNotNullExpressionValue(viewTitleDescriptionRowBindingIsEnabledMessage, "");
        this.ColorUtilsCompanion = viewTitleDescriptionRowBindingIsEnabledMessage;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ActivityResultContractsGetMultipleContents, 0, R.style.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        setTitleRow(typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultContractsPickMultipleVisualMediaCompanion));
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.ActivityResultContractsCreateDocument);
        if (string == null) {
            string = "0,00";
            int i = FlutterError + 89;
            ColorUtils = i % 128;
            int i2 = i % 2;
            int i3 = 2 % 2;
        }
        setDescriptionRow(string);
        typedArrayObtainStyledAttributes.recycle();
        int i4 = FlutterError + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setTitleRow(String value) {
        String str;
        int i = 2 % 2;
        TextView textView = this.ColorUtilsCompanion.ColorUtils;
        if (value != null) {
            int i2 = ColorUtils + 113;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            str = value;
        } else {
            int i4 = FlutterError + 57;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
        textView.setText(str);
    }

    public final void setDescriptionRow(String value) {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        TextView textView = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
        if (value != null) {
            int i4 = FlutterError + 51;
            ColorUtils = i4 % 128;
            str = value;
            if (i4 % 2 == 0) {
                throw null;
            }
        }
        textView.setText(str);
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/stock/widget/xpviewcomponents/XPTitleDescriptionRowView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessage + 61;
        ColorUtilsCompanion = i % 128;
        int i2 = i % 2;
    }
}
