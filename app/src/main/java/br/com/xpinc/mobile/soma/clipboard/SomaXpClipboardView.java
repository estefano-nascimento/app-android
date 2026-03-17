package br.com.xpinc.mobile.soma.clipboard;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import br.com.xpinc.mobile.soma.ExtentionsKt;
import br.com.xpinc.mobile.soma.xpComponents.R;
import br.com.xpinc.mobile.soma.xpComponents.databinding.ViewSomaXpClipboardBinding;
import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.alerts.SomaAlert;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR \u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R*\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0007@GX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u001a\u001a\u00020\u00128\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\"\u0010\u001d\u001a\u00020\u00128\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017\"\u0004\b\u001f\u0010\u0019R\"\u0010!\u001a\u00020 8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&"}, d2 = {"Lbr/com/xpinc/mobile/soma/clipboard/SomaXpClipboardView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "IsEnabledMessageCompanion", "()V", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpClipboardBinding;", "ColorUtils", "Lbr/com/xpinc/mobile/soma/xpComponents/databinding/ViewSomaXpClipboardBinding;", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "", "value", "text", "Ljava/lang/String;", "getText", "()Ljava/lang/String;", "setText", "(Ljava/lang/String;)V", "textToCopy", "getTextToCopy", "setTextToCopy", "alertMessage", "getAlertMessage", "setAlertMessage", "", "showAlert", "Z", "getShowAlert", "()Z", "setShowAlert", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SomaXpClipboardView extends ConstraintLayout {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private ViewSomaXpClipboardBinding ColorUtils;
    private Function0<Unit> IsEnabledMessageCompanion;
    private String alertMessage;
    private boolean showAlert;
    private String text;
    private String textToCopy;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpClipboardView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtilsCompanion + 109;
            int i4 = i3 % 128;
            FlutterError = i4;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i5 = i4 + 81;
            ColorUtilsCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 3 / 3;
            } else {
                int i7 = 2 % 2;
            }
            attributeSet = null;
        }
        if ((i2 & 4) != 0) {
            int i8 = FlutterError + 43;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            i = 0;
        }
        this(context, attributeSet, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SomaXpClipboardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "");
        ViewSomaXpClipboardBinding viewSomaXpClipboardBindingFlutterError = ViewSomaXpClipboardBinding.FlutterError(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(viewSomaXpClipboardBindingFlutterError, "");
        this.ColorUtils = viewSomaXpClipboardBindingFlutterError;
        this.text = ExtentionsKt.FlutterError(context);
        this.textToCopy = "";
        String string = getResources().getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        this.alertMessage = string;
        this.showAlert = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.startIntentSenderForResult, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "");
        String string2 = typedArrayObtainStyledAttributes.getString(R.styleable.startActivityForResult);
        if (string2 == null) {
            string2 = getResources().getString(R.string.IsEnabledMessage);
            Intrinsics.checkNotNullExpressionValue(string2, "");
            int i2 = 2 % 2;
        }
        this.alertMessage = string2;
        setText(ExtentionsKt.ColorUtilsCompanion(context, attributeSet, this.text));
        String string3 = typedArrayObtainStyledAttributes.getString(R.styleable.ComponentActivityExternalSyntheticLambda4);
        if (string3 == null) {
            int i3 = ColorUtilsCompanion + 107;
            int i4 = i3 % 128;
            FlutterError = i4;
            int i5 = i3 % 2;
            string3 = this.text;
            int i6 = i4 + 119;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                int i7 = 2 % 2;
            }
        }
        this.textToCopy = string3;
        this.showAlert = typedArrayObtainStyledAttributes.getBoolean(R.styleable.reportFullyDrawn, true);
        typedArrayObtainStyledAttributes.recycle();
        setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.mobile.soma.clipboard.SomaXpClipboardView$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 69;
                IsEnabledMessage = i9 % 128;
                int i10 = i9 % 2;
                SomaXpClipboardView.FlutterError(this.FlutterError, view);
                int i11 = IsEnabledMessage + 93;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
            }
        });
    }

    public final void setText(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.text = str;
        this.ColorUtils.ColorUtilsCompanion.setText(str);
        int i4 = FlutterError + 9;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    private static final void IsEnabledMessage(SomaXpClipboardView somaXpClipboardView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(somaXpClipboardView, "");
        String str = somaXpClipboardView.textToCopy;
        Intrinsics.checkNotNull(view);
        String string = somaXpClipboardView.getResources().getString(R.string.IsEnabledMessage);
        Intrinsics.checkNotNullExpressionValue(string, "");
        ExtentionsKt.ColorUtils(str, view, string);
        somaXpClipboardView.IsEnabledMessageCompanion();
        Function0<Unit> function0 = somaXpClipboardView.IsEnabledMessageCompanion;
        if (function0 != null) {
            int i4 = ColorUtilsCompanion + 7;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
        }
    }

    private final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        if (this.showAlert) {
            int i5 = i3 + 71;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(context);
                throw null;
            }
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            Activity activityFlutterError = br.com.xpinc.mobile.soma.base.ExtentionsKt.FlutterError(context2);
            if (activityFlutterError != null) {
                SomaAlert.Companion companion = SomaAlert.INSTANCE;
                SomaAlert.Companion.IsEnabledMessage(activityFlutterError, null, this.alertMessage, SomaAlert.Mode.Type.IsEnabledMessageCompanion, SomaAlert.Gravity.Type.ColorUtils, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, false, 66).show();
            }
        }
    }

    public final void setTextToCopy(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.textToCopy = str;
        int i4 = ColorUtilsCompanion + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public final void setShowAlert(boolean z) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.showAlert = z;
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
    }

    public final void setAlertMessage(String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        this.alertMessage = str;
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 29;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    public final String getTextToCopy() {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        String str = this.textToCopy;
        int i4 = i3 + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getText() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.text;
        int i5 = i2 + 15;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 41 / 0;
        }
        return str;
    }

    public final boolean getShowAlert() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtilsCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        boolean z = this.showAlert;
        int i4 = i2 + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return z;
        }
        obj.hashCode();
        throw null;
    }

    public final String getAlertMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 41;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.alertMessage;
        int i4 = i3 + 61;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 54 / 0;
        }
        return str;
    }

    private static /* synthetic */ void IsEnabledMessageCompanion(SomaXpClipboardView somaXpClipboardView, View view) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            IsEnabledMessage(somaXpClipboardView, view);
            Callback.onClick_exit();
            int i4 = FlutterError + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpClipboardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SomaXpClipboardView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "");
    }

    public static /* synthetic */ void FlutterError(SomaXpClipboardView somaXpClipboardView, View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(somaXpClipboardView, view);
        if (i3 == 0) {
            throw null;
        }
        int i4 = FlutterError + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
    }
}
