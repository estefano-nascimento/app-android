package br.com.xpinc.acquisition.components.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.acquisition.components.databinding.SuccessScreenToolbarBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00158\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/AcquisitionSuccessToolbarView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/acquisition/components/databinding/SuccessScreenToolbarBinding;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/components/databinding/SuccessScreenToolbarBinding;", "Lkotlin/Function0;", "", "onClose", "Lkotlin/jvm/functions/Function0;", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "setOnClose", "(Lkotlin/jvm/functions/Function0;)V", "", "value", "toolbarTitle", "Ljava/lang/String;", "getToolbarTitle", "()Ljava/lang/String;", "setToolbarTitle", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionSuccessToolbarView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private SuccessScreenToolbarBinding IsEnabledMessage;
    private Function0<Unit> onClose;
    private String toolbarTitle;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionSuccessToolbarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = FlutterError + 117;
            ColorUtilsCompanion = i3 % 128;
            Object obj = null;
            if (i3 % 2 == 0) {
                obj.hashCode();
                throw null;
            }
            int i4 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i5 = FlutterError + 99;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            i = -1;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionSuccessToolbarView(Context context, AttributeSet attributeSet, int i) {
        ImageView imageView;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.toolbarTitle = "";
        SuccessScreenToolbarBinding successScreenToolbarBindingIsEnabledMessageCompanion = SuccessScreenToolbarBinding.IsEnabledMessageCompanion(LayoutInflater.from(context), this);
        this.IsEnabledMessage = successScreenToolbarBindingIsEnabledMessageCompanion;
        if (successScreenToolbarBindingIsEnabledMessageCompanion != null && (imageView = successScreenToolbarBindingIsEnabledMessageCompanion.ColorUtils) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.toolbar.AcquisitionSuccessToolbarView$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessage = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 91;
                    ColorUtils = i3 % 128;
                    int i4 = i3 % 2;
                    AcquisitionSuccessToolbarView.IsEnabledMessage(this.IsEnabledMessageCompanion, view);
                    int i5 = IsEnabledMessage + 65;
                    ColorUtils = i5 % 128;
                    int i6 = i5 % 2;
                }
            });
            int i2 = FlutterError + 47;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
        }
        int i4 = FlutterError + 57;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setToolbarTitle(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.toolbarTitle = str;
        SuccessScreenToolbarBinding successScreenToolbarBinding = this.IsEnabledMessage;
        if (successScreenToolbarBinding != null && (somaTextView = successScreenToolbarBinding.IsEnabledMessageCompanion) != null) {
            int i2 = FlutterError + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            somaTextView.setText(str);
            if (i3 == 0) {
                int i4 = 79 / 0;
            }
        }
        int i5 = ColorUtilsCompanion + 79;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final void FlutterError(AcquisitionSuccessToolbarView acquisitionSuccessToolbarView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionSuccessToolbarView, "");
        Function0<Unit> function0 = acquisitionSuccessToolbarView.onClose;
        if (function0 != null) {
            int i4 = ColorUtilsCompanion + 29;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
            int i6 = FlutterError + 105;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    public final void setOnClose(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 29;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        this.onClose = function0;
        if (i4 == 0) {
            throw null;
        }
        int i5 = i2 + 5;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            throw null;
        }
    }

    public final String getToolbarTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 109;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.toolbarTitle;
        int i5 = i2 + 25;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Function0<Unit> getOnClose() {
        int i = 2 % 2;
        int i2 = FlutterError + 97;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        Function0<Unit> function0 = this.onClose;
        int i5 = i3 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return function0;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(AcquisitionSuccessToolbarView acquisitionSuccessToolbarView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 55;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(acquisitionSuccessToolbarView);
                Callback.onClick_exit();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            FlutterError(acquisitionSuccessToolbarView);
            Callback.onClick_exit();
            int i4 = ColorUtilsCompanion + 47;
            FlutterError = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 19 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AcquisitionSuccessToolbarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AcquisitionSuccessToolbarView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessage(AcquisitionSuccessToolbarView acquisitionSuccessToolbarView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(acquisitionSuccessToolbarView, view);
        int i4 = ColorUtilsCompanion + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
