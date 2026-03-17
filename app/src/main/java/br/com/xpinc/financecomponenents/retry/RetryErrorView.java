package br.com.xpinc.financecomponenents.retry;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import br.com.xpinc.financecomponenents.databinding.ViewErrorRetryBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\r\u001a\u00020\n8\u0006¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/financecomponenents/retry/RetryErrorView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrSet", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/financecomponenents/databinding/ViewErrorRetryBinding;", "IsEnabledMessage", "Lbr/com/xpinc/financecomponenents/databinding/ViewErrorRetryBinding;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RetryErrorView extends LinearLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ViewErrorRetryBinding FlutterError;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RetryErrorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 21;
            ColorUtilsCompanion = i3 % 128;
            int i4 = i3 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = ColorUtils + 89;
            int i6 = i5 % 128;
            ColorUtilsCompanion = i6;
            int i7 = i5 % 2;
            int i8 = i6 + 89;
            ColorUtils = i8 % 128;
            if (i8 % 2 != 0) {
                int i9 = 2 % 2;
            }
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryErrorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewErrorRetryBinding viewErrorRetryBindingColorUtilsCompanion = ViewErrorRetryBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewErrorRetryBindingColorUtilsCompanion, "");
        this.FlutterError = viewErrorRetryBindingColorUtilsCompanion;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/financecomponenents/retry/RetryErrorView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        private static final void IsEnabledMessage(Function0 function0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 71;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            if (function0 != null) {
                function0.invoke();
                int i4 = ColorUtilsCompanion + 85;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
            }
        }

        private static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 59;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            Callback.onClick_enter(view);
            try {
                IsEnabledMessage(function0);
                Callback.onClick_exit();
                int i4 = ColorUtils + 71;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable th) {
                Callback.onClick_exit();
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void ColorUtils(Function0 function0, View view) {
            int i = 2 % 2;
            int i2 = ColorUtils + 13;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            IsEnabledMessageCompanion(function0, view);
            if (i3 == 0) {
                int i4 = 33 / 0;
            }
            int i5 = ColorUtils + 83;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RetryErrorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RetryErrorView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    static {
        int i = IsEnabledMessageCompanion + 39;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
