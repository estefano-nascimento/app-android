package br.com.xpinc.stock.widget.bottomsheet;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CompoundButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.stock.widget.databinding.BottomSheetOutdatedProfileBinding;
import com.dynatrace.android.callback.Callback;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J?\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00128\u0006¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/stock/widget/bottomsheet/OutdatedProfileBottomSheetView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "title", "description", "checkBoxDescription", "button", "Lkotlin/Function0;", "", "callback", "setValues", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "Lbr/com/xpinc/stock/widget/databinding/BottomSheetOutdatedProfileBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/stock/widget/databinding/BottomSheetOutdatedProfileBinding;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class OutdatedProfileBottomSheetView extends ConstraintLayout {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final BottomSheetOutdatedProfileBinding IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ OutdatedProfileBottomSheetView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage;
            int i3 = i2 + 107;
            IsEnabledMessageCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = i2 + 67;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutdatedProfileBottomSheetView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        BottomSheetOutdatedProfileBinding bottomSheetOutdatedProfileBindingIsEnabledMessage = BottomSheetOutdatedProfileBinding.IsEnabledMessage(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(bottomSheetOutdatedProfileBindingIsEnabledMessage, "");
        this.IsEnabledMessage = bottomSheetOutdatedProfileBindingIsEnabledMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setValues$default(OutdatedProfileBottomSheetView outdatedProfileBottomSheetView, String str, String str2, String str3, String str4, Function0 function0, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 16) != 0) {
            int i3 = IsEnabledMessage;
            int i4 = i3 + 29;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            int i6 = i3 + 37;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            function0 = null;
        }
        outdatedProfileBottomSheetView.setValues(str, str2, str3, str4, function0);
    }

    private static final void ColorUtils(Function0 function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 91;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        if (function0 != null) {
            int i5 = i3 + 9;
            IsEnabledMessage = i5 % 128;
            int i6 = i5 % 2;
            function0.invoke();
        }
    }

    public final void setValues(String title, String description, String checkBoxDescription, String button, final Function0<Unit> callback) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(description, "");
        Intrinsics.checkNotNullParameter(checkBoxDescription, "");
        Intrinsics.checkNotNullParameter(button, "");
        this.IsEnabledMessage.IsEnabledMessageCompanion.setText(title);
        this.IsEnabledMessage.ColorUtils.setText(description);
        this.IsEnabledMessage.IsEnabledMessage.setText(button);
        this.IsEnabledMessage.ColorUtilsCompanion.setText(checkBoxDescription);
        this.IsEnabledMessage.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.bottomsheet.OutdatedProfileBottomSheetView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 21;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                OutdatedProfileBottomSheetView.FlutterError(callback, view);
                int i5 = ColorUtils + 47;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        this.IsEnabledMessage.ColorUtilsCompanion.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: br.com.xpinc.stock.widget.bottomsheet.OutdatedProfileBottomSheetView$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                int i2 = 2 % 2;
                int i3 = ColorUtils + 99;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                OutdatedProfileBottomSheetView.ColorUtilsCompanion(this.IsEnabledMessageCompanion, z);
                int i5 = ColorUtils + 71;
                ColorUtilsCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        int i2 = IsEnabledMessageCompanion + 87;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
    }

    private static final void ColorUtils(OutdatedProfileBottomSheetView outdatedProfileBottomSheetView, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(outdatedProfileBottomSheetView, "");
            outdatedProfileBottomSheetView.IsEnabledMessage.IsEnabledMessage.setEnabled(z);
        } else {
            Intrinsics.checkNotNullParameter(outdatedProfileBottomSheetView, "");
            outdatedProfileBottomSheetView.IsEnabledMessage.IsEnabledMessage.setEnabled(z);
            throw null;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessageCompanion(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                ColorUtils(function0);
                Callback.onClick_exit();
                throw null;
            }
            ColorUtils(function0);
            Callback.onClick_exit();
            int i4 = IsEnabledMessageCompanion + 3;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OutdatedProfileBottomSheetView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void ColorUtilsCompanion(OutdatedProfileBottomSheetView outdatedProfileBottomSheetView, boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(outdatedProfileBottomSheetView, z);
        if (i3 != 0) {
            int i4 = 71 / 0;
        }
        int i5 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
    }

    public static /* synthetic */ void FlutterError(Function0 function0, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 79;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(function0, view);
        int i4 = IsEnabledMessage + 11;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
