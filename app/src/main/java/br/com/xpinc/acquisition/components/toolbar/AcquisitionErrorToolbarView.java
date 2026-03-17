package br.com.xpinc.acquisition.components.toolbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.acquisition.components.databinding.ErrorScreenToolbarBinding;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R*\u0010\u0018\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168\u0007@GX\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/components/toolbar/AcquisitionErrorToolbarView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lbr/com/xpinc/acquisition/components/databinding/ErrorScreenToolbarBinding;", "ColorUtilsCompanion", "Lbr/com/xpinc/acquisition/components/databinding/ErrorScreenToolbarBinding;", "ColorUtils", "Lkotlin/Function0;", "", "onClose", "Lkotlin/jvm/functions/Function0;", "getOnClose", "()Lkotlin/jvm/functions/Function0;", "setOnClose", "(Lkotlin/jvm/functions/Function0;)V", "", "value", "toolbarTitle", "Ljava/lang/String;", "getToolbarTitle", "()Ljava/lang/String;", "setToolbarTitle", "(Ljava/lang/String;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionErrorToolbarView extends ConstraintLayout {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private ErrorScreenToolbarBinding ColorUtils;
    private Function0<Unit> onClose;
    private String toolbarTitle;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionErrorToolbarView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 12 / 0;
            }
            int i5 = 2 % 2;
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i6 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            i = -1;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionErrorToolbarView(Context context, AttributeSet attributeSet, int i) {
        ImageView imageView;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        this.toolbarTitle = "";
        ErrorScreenToolbarBinding errorScreenToolbarBindingFlutterError = ErrorScreenToolbarBinding.FlutterError(LayoutInflater.from(context), this);
        this.ColorUtils = errorScreenToolbarBindingFlutterError;
        if (errorScreenToolbarBindingFlutterError != null && (imageView = errorScreenToolbarBindingFlutterError.FlutterError) != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.acquisition.components.toolbar.AcquisitionErrorToolbarView$$ExternalSyntheticLambda0
                private static int ColorUtils = 0;
                private static int IsEnabledMessageCompanion = 1;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessageCompanion + 59;
                    ColorUtils = i3 % 128;
                    if (i3 % 2 != 0) {
                        AcquisitionErrorToolbarView.IsEnabledMessageCompanion(this.FlutterError, view);
                        throw null;
                    }
                    AcquisitionErrorToolbarView.IsEnabledMessageCompanion(this.FlutterError, view);
                    int i4 = ColorUtils + 125;
                    IsEnabledMessageCompanion = i4 % 128;
                    if (i4 % 2 == 0) {
                        int i5 = 15 / 0;
                    }
                }
            });
            int i2 = IsEnabledMessageCompanion + 113;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 2 % 2;
            }
        }
        int i4 = IsEnabledMessage + 27;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setToolbarTitle(String str) {
        SomaTextView somaTextView;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 15;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.toolbarTitle = str;
        ErrorScreenToolbarBinding errorScreenToolbarBinding = this.ColorUtils;
        if (errorScreenToolbarBinding == null || (somaTextView = errorScreenToolbarBinding.ColorUtils) == null) {
            return;
        }
        int i4 = IsEnabledMessage + 107;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        somaTextView.setText(str);
        int i6 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
    }

    private static final void IsEnabledMessageCompanion(AcquisitionErrorToolbarView acquisitionErrorToolbarView) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 67;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionErrorToolbarView, "");
        Function0<Unit> function0 = acquisitionErrorToolbarView.onClose;
        if (function0 != null) {
            function0.invoke();
            int i4 = IsEnabledMessage + 93;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public final void setOnClose(Function0<Unit> function0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        this.onClose = function0;
        int i5 = i3 + 11;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    public final String getToolbarTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.toolbarTitle;
        if (i3 != 0) {
            int i4 = 3 / 0;
        }
        return str;
    }

    public final Function0<Unit> getOnClose() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 117;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        Function0<Unit> function0 = this.onClose;
        int i5 = i2 + 9;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return function0;
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void ColorUtilsCompanion(AcquisitionErrorToolbarView acquisitionErrorToolbarView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(acquisitionErrorToolbarView);
                Callback.onClick_exit();
                throw null;
            }
            IsEnabledMessageCompanion(acquisitionErrorToolbarView);
            Callback.onClick_exit();
            int i4 = IsEnabledMessage + 113;
            IsEnabledMessageCompanion = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 51 / 0;
            }
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AcquisitionErrorToolbarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AcquisitionErrorToolbarView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(AcquisitionErrorToolbarView acquisitionErrorToolbarView, View view) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(acquisitionErrorToolbarView, view);
        if (i3 != 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 17;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
