package br.com.xp.components;

import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import br.com.xp.xpviewcomponents.R;
import com.dynatrace.android.callback.Callback;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.textfield.SomaEditText;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0015R\u0014\u0010\r\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017"}, d2 = {"Lbr/com/xp/components/CustomDescriptionDialog;", "Landroid/app/Dialog;", "Landroidx/appcompat/app/AppCompatActivity;", "p0", "", "p1", "Lbr/com/xp/components/ResultListener;", "p2", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Ljava/lang/String;Lbr/com/xp/components/ResultListener;)V", "", "ColorUtils", "()V", "IsEnabledMessageCompanion", "Landroidx/appcompat/app/AppCompatActivity;", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "Lbr/com/xp/components/ResultListener;", "FlutterError", "Lcom/xpinc/soma/textfield/SomaEditText;", "Lcom/xpinc/soma/textfield/SomaEditText;", "Lcom/xpinc/soma/buttons/SomaButton;", "Lcom/xpinc/soma/buttons/SomaButton;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomDescriptionDialog extends Dialog {
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final SomaButton IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaEditText ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final ResultListener FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public AppCompatActivity IsEnabledMessage;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CustomDescriptionDialog(AppCompatActivity appCompatActivity, String str, ResultListener resultListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = ToggleMessageCompanion + 97;
            WakelockPlusApi = i2 % 128;
            int i3 = i2 % 2;
            str = "";
        }
        if ((i & 4) != 0) {
            int i4 = WakelockPlusApi + 29;
            ToggleMessageCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            int i5 = 2 % 2;
            resultListener = null;
        }
        this(appCompatActivity, str, resultListener);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private CustomDescriptionDialog(AppCompatActivity appCompatActivity, String str, ResultListener resultListener) {
        super(appCompatActivity, R.style.FlutterError);
        Intrinsics.checkNotNullParameter(appCompatActivity, "");
        Intrinsics.checkNotNullParameter(str, "");
        this.IsEnabledMessage = appCompatActivity;
        this.ColorUtilsCompanion = str;
        this.FlutterError = resultListener;
        setContentView(R.layout.Messages_gKt);
        this.ColorUtils = (SomaEditText) findViewById(R.id.ArtificialStackFrames);
        this.IsEnabledMessageCompanion = (SomaButton) findViewById(R.id.MediaBrowserCompatMediaBrowserImplApi212);
        ColorUtils();
    }

    private static final void FlutterError(CustomDescriptionDialog customDescriptionDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(customDescriptionDialog, "");
            ResultListener resultListener = customDescriptionDialog.FlutterError;
            throw null;
        }
        Intrinsics.checkNotNullParameter(customDescriptionDialog, "");
        if (customDescriptionDialog.FlutterError != null) {
            customDescriptionDialog.ColorUtils.getText();
            int i3 = ToggleMessageCompanion + 65;
            WakelockPlusApi = i3 % 128;
            int i4 = i3 % 2;
        }
        customDescriptionDialog.dismiss();
        int i5 = WakelockPlusApi + 21;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
    }

    private final void ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 123;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window != null ? window.getAttributes() : null;
        if (attributes != null) {
            attributes.width = -1;
        }
        if (attributes != null) {
            attributes.height = -2;
            int i4 = ToggleMessageCompanion + 91;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
        }
        if (attributes != null) {
            attributes.gravity = 80;
        }
        Window window2 = getWindow();
        if (window2 != null) {
            int i6 = WakelockPlusApi + 53;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            window2.setAttributes(attributes);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(16);
        }
        this.ColorUtils.setText(this.ColorUtilsCompanion);
        this.ColorUtils.setSelection(this.ColorUtilsCompanion.length());
        this.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xp.components.CustomDescriptionDialog$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 67;
                ColorUtils = i9 % 128;
                int i10 = i9 % 2;
                CustomDescriptionDialog.$r8$lambda$OkwhLHtd_8zMETMZcaURSwUw1GE(this.FlutterError, view);
                int i11 = IsEnabledMessage + 123;
                ColorUtils = i11 % 128;
                int i12 = i11 % 2;
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: br.com.xp.components.CustomDescriptionDialog$$ExternalSyntheticLambda1
            private static int FlutterError = 1;
            private static int IsEnabledMessage;

            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                int i8 = 2 % 2;
                int i9 = IsEnabledMessage + 33;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                CustomDescriptionDialog.m104$r8$lambda$zmTpNIBNdjBsq406ED3vomnuTo(this.IsEnabledMessageCompanion, dialogInterface);
                int i11 = FlutterError + 53;
                IsEnabledMessage = i11 % 128;
                int i12 = i11 % 2;
            }
        });
    }

    private static final void ColorUtilsCompanion(CustomDescriptionDialog customDescriptionDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 33;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(customDescriptionDialog, "");
            int i3 = 71 / 0;
            if (customDescriptionDialog.FlutterError == null) {
                return;
            }
        } else {
            Intrinsics.checkNotNullParameter(customDescriptionDialog, "");
            if (customDescriptionDialog.FlutterError == null) {
                return;
            }
        }
        customDescriptionDialog.ColorUtils.getText();
        int i4 = WakelockPlusApi + 41;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 5 / 2;
        }
    }

    private static /* synthetic */ void ColorUtils(CustomDescriptionDialog customDescriptionDialog, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 51;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                FlutterError(customDescriptionDialog);
            } else {
                FlutterError(customDescriptionDialog);
                Callback.onClick_exit();
                throw null;
            }
        } finally {
            Callback.onClick_exit();
        }
    }

    /* JADX INFO: renamed from: $r8$lambda$zmTpNIBNdjBsq406ED3vomn-uTo, reason: not valid java name */
    public static /* synthetic */ void m104$r8$lambda$zmTpNIBNdjBsq406ED3vomnuTo(CustomDescriptionDialog customDescriptionDialog, DialogInterface dialogInterface) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 29;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(customDescriptionDialog);
        if (i3 != 0) {
            throw null;
        }
        int i4 = ToggleMessageCompanion + 9;
        WakelockPlusApi = i4 % 128;
        if (i4 % 2 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$OkwhLHtd_8zMETMZcaURSwUw1GE(CustomDescriptionDialog customDescriptionDialog, View view) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 31;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(customDescriptionDialog, view);
        if (i3 != 0) {
            throw null;
        }
    }
}
