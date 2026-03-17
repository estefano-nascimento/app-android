package br.com.xpinc.financecomponenents;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.databinding.BindingAdapter;
import br.com.xpinc.financecomponenents.databinding.MessageViewBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\u0006\n\u0004\b\t\u0010\nR*\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013"}, d2 = {"Lbr/com/xpinc/financecomponenents/MessageView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/financecomponenents/databinding/MessageViewBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/financecomponenents/databinding/MessageViewBinding;", "ColorUtils", "", "value", "labelMessage", "Ljava/lang/String;", "getLabelMessage", "()Ljava/lang/String;", "setLabelMessage", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class MessageView extends LinearLayout {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MessageViewBinding ColorUtils;
    private String labelMessage;
    private String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        MessageViewBinding messageViewBindingColorUtilsCompanion = MessageViewBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(messageViewBindingColorUtilsCompanion, "");
        this.ColorUtils = messageViewBindingColorUtilsCompanion;
        this.labelMessage = "";
        this.message = "";
    }

    public final void setLabelMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 3;
        IsEnabledMessage = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.labelMessage = str;
            this.ColorUtils.IsEnabledMessageCompanion.setText(str);
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(str, "");
        this.labelMessage = str;
        this.ColorUtils.IsEnabledMessageCompanion.setText(str);
        int i3 = ColorUtils + 99;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
    }

    public final void setMessage(String str) {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(str, "");
            this.message = str;
            this.ColorUtils.ColorUtils.setText(str);
        } else {
            Intrinsics.checkNotNullParameter(str, "");
            this.message = str;
            this.ColorUtils.ColorUtils.setText(str);
            int i3 = 25 / 0;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/financecomponenents/MessageView$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/financecomponenents/MessageView;", "p0", "Lbr/com/xpinc/financecomponenents/MessageViewVO;", "p1", "", "ColorUtils", "(Lbr/com/xpinc/financecomponenents/MessageView;Lbr/com/xpinc/financecomponenents/MessageViewVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;

        private Companion() {
        }

        @BindingAdapter({"messageVO"})
        @JvmStatic
        public static void ColorUtils(MessageView p0, MessageViewVO p1) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 91;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            if (p1 == null) {
                p0.setVisibility(8);
                return;
            }
            int i3 = IsEnabledMessage + 53;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            p0.setLabelMessage(p1.getLabel());
            p0.setMessage(p1.getDescription());
            p0.setVisibility(0);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final String getMessage() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.message;
        }
        throw null;
    }

    public final String getLabelMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 77;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.labelMessage;
        int i5 = i2 + 39;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @BindingAdapter({"messageVO"})
    @JvmStatic
    public static final void setHeaderText(MessageView messageView, MessageViewVO messageViewVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 51;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Companion.ColorUtils(messageView, messageViewVO);
        if (i3 == 0) {
            throw null;
        }
        int i4 = ColorUtils + 63;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 21;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
