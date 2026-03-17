package br.com.xpinc.stock.widget.statuschip;

import android.content.Context;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.commons.extensions.ContextExtensionKt;
import br.com.xpinc.stock.widget.databinding.StatusChipBinding;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u00178\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/stock/widget/statuschip/StatusChipView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/stock/widget/databinding/StatusChipBinding;", "binding", "Lbr/com/xpinc/stock/widget/databinding/StatusChipBinding;", "getBinding", "()Lbr/com/xpinc/stock/widget/databinding/StatusChipBinding;", "setBinding", "(Lbr/com/xpinc/stock/widget/databinding/StatusChipBinding;)V", "", "value", "statusText", "Ljava/lang/String;", "getStatusText", "()Ljava/lang/String;", "setStatusText", "(Ljava/lang/String;)V", "", "statusColor", "Ljava/lang/Integer;", "getStatusColor", "()Ljava/lang/Integer;", "setStatusColor", "(Ljava/lang/Integer;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StatusChipView extends ConstraintLayout {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private StatusChipBinding binding;
    private Integer statusColor;
    private String statusText;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ StatusChipView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ColorUtils + 37;
            int i3 = i2 % 128;
            ColorUtilsCompanion = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 69;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StatusChipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        this.statusText = "";
        this.binding = StatusChipBinding.ColorUtilsCompanion(LayoutInflater.from(context), this);
    }

    public final void setStatusText(String str) {
        int i = 2 % 2;
        this.statusText = str;
        String str2 = str;
        if (str2 == null || StringsKt.isBlank(str2)) {
            SomaTextView somaTextView = this.binding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaTextView, "");
            ExtentionsKt.FlutterError(somaTextView);
            int i2 = ColorUtilsCompanion + 57;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            return;
        }
        int i3 = ColorUtils + 93;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            SomaTextView somaTextView2 = this.binding.FlutterError;
            Intrinsics.checkNotNullExpressionValue(somaTextView2, "");
            ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
            this.binding.FlutterError.setText(this.statusText);
            return;
        }
        SomaTextView somaTextView3 = this.binding.FlutterError;
        Intrinsics.checkNotNullExpressionValue(somaTextView3, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaTextView3}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        this.binding.FlutterError.setText(this.statusText);
        int i4 = 34 / 0;
    }

    public final void setStatusColor(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        this.statusColor = num;
        if (num == null) {
            AppCompatImageView appCompatImageView = this.binding.ColorUtils;
            Intrinsics.checkNotNullExpressionValue(appCompatImageView, "");
            ExtentionsKt.FlutterError(appCompatImageView);
            int i5 = ColorUtilsCompanion + 105;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            return;
        }
        int i7 = i3 + 61;
        ColorUtilsCompanion = i7 % 128;
        int i8 = i7 % 2;
        int iIntValue = num.intValue();
        AppCompatImageView appCompatImageView2 = this.binding.ColorUtils;
        Intrinsics.checkNotNullExpressionValue(appCompatImageView2, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{appCompatImageView2}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        AppCompatImageView appCompatImageView3 = this.binding.ColorUtils;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        appCompatImageView3.setColorFilter(ContextExtensionKt.ColorUtils(context, iIntValue), PorterDuff.Mode.SRC_IN);
    }

    public final void setBinding(StatusChipBinding statusChipBinding) {
        int i = 2 % 2;
        int i2 = ColorUtils + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(statusChipBinding, "");
        this.binding = statusChipBinding;
        if (i3 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getStatusText() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 57;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.statusText;
        int i5 = i2 + 51;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getStatusColor() {
        Integer num;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 85;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            num = this.statusColor;
            int i4 = 26 / 0;
        } else {
            num = this.statusColor;
        }
        int i5 = i2 + 103;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return num;
    }

    public final StatusChipBinding getBinding() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 87;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        StatusChipBinding statusChipBinding = this.binding;
        int i5 = i3 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 27 / 0;
        }
        return statusChipBinding;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StatusChipView(Context context) {
        this(context, null, 2, null);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
