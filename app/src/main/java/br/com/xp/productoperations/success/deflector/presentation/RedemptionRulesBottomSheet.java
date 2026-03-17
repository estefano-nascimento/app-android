package br.com.xp.productoperations.success.deflector.presentation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xp.productoperations.databinding.RedemptionRulesBottomSheetLayoutBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lbr/com/xp/productoperations/success/deflector/presentation/RedemptionRulesBottomSheet;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lkotlin/Function0;", "", "onClose", "Lkotlin/jvm/functions/Function0;", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "setOnClose", "(Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xp/productoperations/databinding/RedemptionRulesBottomSheetLayoutBinding;", "ColorUtils", "Lbr/com/xp/productoperations/databinding/RedemptionRulesBottomSheetLayoutBinding;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RedemptionRulesBottomSheet extends ConstraintLayout {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final RedemptionRulesBottomSheetLayoutBinding ColorUtilsCompanion;
    private Function0<Unit> onClose;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ RedemptionRulesBottomSheet(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessageCompanion + 21;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 5;
            IsEnabledMessageCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 / 5;
            } else {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedemptionRulesBottomSheet(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        RedemptionRulesBottomSheetLayoutBinding redemptionRulesBottomSheetLayoutBindingColorUtils = RedemptionRulesBottomSheetLayoutBinding.ColorUtils(LayoutInflater.from(context), this);
        redemptionRulesBottomSheetLayoutBindingColorUtils.ColorUtils.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.productoperations.success.deflector.presentation.RedemptionRulesBottomSheet$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 1;
            private static int IsEnabledMessageCompanion;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i = 2 % 2;
                int i2 = IsEnabledMessageCompanion + 93;
                ColorUtilsCompanion = i2 % 128;
                int i3 = i2 % 2;
                RedemptionRulesBottomSheet.$r8$lambda$IBOz9oJCVMC5BZLAeFcy_dIA0IE(this.IsEnabledMessage, view);
                int i4 = ColorUtilsCompanion + 45;
                IsEnabledMessageCompanion = i4 % 128;
                if (i4 % 2 == 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        Intrinsics.checkNotNullExpressionValue(redemptionRulesBottomSheetLayoutBindingColorUtils, "");
        this.ColorUtilsCompanion = redemptionRulesBottomSheetLayoutBindingColorUtils;
    }

    private static final void ColorUtils(RedemptionRulesBottomSheet redemptionRulesBottomSheet) {
        int i = 2 % 2;
        int i2 = FlutterError + 87;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(redemptionRulesBottomSheet, "");
            Function0<Unit> function0 = redemptionRulesBottomSheet.onClose;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(redemptionRulesBottomSheet, "");
        Function0<Unit> function02 = redemptionRulesBottomSheet.onClose;
        if (function02 != null) {
            function02.invoke();
            int i3 = IsEnabledMessageCompanion + 101;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
        }
    }

    public final void setOnClose(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError + 15;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.onClose = function0;
        if (i3 != 0) {
            int i4 = 63 / 0;
        }
    }

    public final Function0<Unit> getOnClose() {
        int i = 2 % 2;
        int i2 = FlutterError + 99;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.onClose;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(RedemptionRulesBottomSheet redemptionRulesBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            ColorUtils(redemptionRulesBottomSheet);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 93;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RedemptionRulesBottomSheet(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void $r8$lambda$IBOz9oJCVMC5BZLAeFcy_dIA0IE(RedemptionRulesBottomSheet redemptionRulesBottomSheet, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(redemptionRulesBottomSheet, view);
        if (i3 == 0) {
            int i4 = 96 / 0;
        }
    }
}
