package br.com.xpinc.commons.biometric.presentation;

import android.content.Context;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.os.CancellationSignal;
import br.com.xpinc.commons.biometric.R;
import br.com.xpinc.commons.biometric.databinding.BiometricDialogBinding;
import br.com.xpinc.commons.biometric.utils.callback.BiometricCallback;
import com.dynatrace.android.callback.Callback;
import com.google.android.gms.internal.measurement.zzee;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.xpinc.soma.typography.SomaTextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0001\u0019J\u0017\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u001b\u0010\u0011\u001a\u00020\u0010*\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0014R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0016R\u0016\u0010\u000b\u001a\u00020\u00178\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\r\u0010\u0018"}, d2 = {"Lbr/com/xpinc/commons/biometric/presentation/BiometricDialogView;", "Lcom/google/android/material/bottomsheet/BottomSheetDialog;", "Landroid/view/View$OnClickListener;", "", "p0", "", "ColorUtils", "(Ljava/lang/String;)V", "Landroid/view/View;", "onClick", "(Landroid/view/View;)V", "IsEnabledMessage", "()V", "IsEnabledMessageCompanion", "dismiss", "Landroid/content/Context;", "", "ColorUtilsCompanion", "(Landroid/content/Context;I)I", "Lbr/com/xpinc/commons/biometric/utils/callback/BiometricCallback;", "Lbr/com/xpinc/commons/biometric/utils/callback/BiometricCallback;", "Landroidx/core/os/CancellationSignal;", "Landroidx/core/os/CancellationSignal;", "Lbr/com/xpinc/commons/biometric/databinding/BiometricDialogBinding;", "Lbr/com/xpinc/commons/biometric/databinding/BiometricDialogBinding;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BiometricDialogView extends BottomSheetDialog implements View.OnClickListener {
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int Messages_gKt = 0;
    private static int ToggleMessageCompanion = 1;
    private final CancellationSignal ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final BiometricCallback ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private BiometricDialogBinding IsEnabledMessage;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~i5;
        int i9 = (~i2) | i8;
        int i10 = i7 | (~i9);
        int i11 = i2 | i8;
        int i12 = ~(i9 | i4);
        int i13 = i5 + i4 + i3 + (1075552530 * i6) + ((-1519595880) * i);
        int i14 = i13 * i13;
        int i15 = (((-1050772794) * i5) - 1639710720) + ((-2116975300) * i4) + (i10 * (-533101253)) + (533101253 * i11) + ((-533101253) * i12) + ((-1583874048) * i3) + ((-189792256) * i6) + (1111490560 * i) + (1415839744 * i14);
        int i16 = (i5 * 251836610) + 257048825 + (i4 * 251838484) + (i10 * 937) + (i11 * (-937)) + (i12 * 937) + (i3 * 251837547) + (i6 * 1710852742) + (i * (-1855850104)) + (i14 * (-1244921856));
        return i15 + ((i16 * i16) * (-1300496384)) != 1 ? ColorUtilsCompanion(objArr) : ColorUtils(objArr);
    }

    private static final void FlutterError(BiometricDialogView biometricDialogView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 77;
        FlutterError = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(biometricDialogView, "");
            BiometricCallback biometricCallback = biometricDialogView.ColorUtilsCompanion;
            throw null;
        }
        Intrinsics.checkNotNullParameter(biometricDialogView, "");
        BiometricCallback biometricCallback2 = biometricDialogView.ColorUtilsCompanion;
        int i3 = ColorUtilsCompanion + 45;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public final void ColorUtils(String p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 67;
        ColorUtilsCompanion = i2 % 128;
        BiometricDialogBinding biometricDialogBinding = null;
        if (i2 % 2 != 0) {
            throw null;
        }
        BiometricDialogBinding biometricDialogBinding2 = this.IsEnabledMessage;
        if (biometricDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            biometricDialogBinding = biometricDialogBinding2;
        }
        biometricDialogBinding.ColorUtilsCompanion.setText(p0);
        int i3 = FlutterError + 47;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 30 / 0;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View p0) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                Callback.onClick_enter(p0);
                Intrinsics.checkNotNullParameter(p0, "");
                dismiss();
                throw null;
            }
            Callback.onClick_enter(p0);
            Intrinsics.checkNotNullParameter(p0, "");
            dismiss();
            CancellationSignal cancellationSignal = this.ColorUtils;
            if (cancellationSignal != null) {
                int i3 = FlutterError + 19;
                ColorUtilsCompanion = i3 % 128;
                int i4 = i3 % 2;
                cancellationSignal.FlutterError();
            }
            Callback.onClick_exit();
            int i5 = ColorUtilsCompanion + 119;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        final BiometricDialogView biometricDialogView = (BiometricDialogView) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        BiometricDialogBinding biometricDialogBinding = biometricDialogView.IsEnabledMessage;
        if (biometricDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            biometricDialogBinding = null;
        }
        SomaTextView somaTextView = biometricDialogBinding.ColorUtilsCompanion;
        Context context = biometricDialogView.getContext();
        Context context2 = biometricDialogView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        somaTextView.setTextColor(ContextCompat.getColor(context, ColorUtilsCompanion(context2, R.attr.ColorUtils)));
        new Handler().postDelayed(new Runnable() { // from class: br.com.xpinc.commons.biometric.presentation.BiometricDialogView$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // java.lang.Runnable
            public final void run() {
                int i4 = 2 % 2;
                int i5 = ColorUtils + 3;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
                BiometricDialogView.ColorUtils(this.IsEnabledMessageCompanion);
                if (i6 == 0) {
                    throw null;
                }
            }
        }, 600L);
        int i4 = ColorUtilsCompanion + 77;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    private static final void ColorUtilsCompanion(BiometricDialogView biometricDialogView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 45;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(biometricDialogView, "");
            biometricDialogView.IsEnabledMessageCompanion();
        } else {
            Intrinsics.checkNotNullParameter(biometricDialogView, "");
            biometricDialogView.IsEnabledMessageCompanion();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion() {
        /*
            r4 = this;
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.commons.biometric.presentation.BiometricDialogView.ColorUtilsCompanion
            int r1 = r1 + 21
            int r2 = r1 % 128
            br.com.xpinc.commons.biometric.presentation.BiometricDialogView.FlutterError = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 != 0) goto L19
            br.com.xpinc.commons.biometric.databinding.BiometricDialogBinding r1 = r4.IsEnabledMessage
            r3 = 10
            int r3 = r3 / 0
            if (r1 != 0) goto L2a
            goto L1d
        L19:
            br.com.xpinc.commons.biometric.databinding.BiometricDialogBinding r1 = r4.IsEnabledMessage
            if (r1 != 0) goto L2a
        L1d:
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            int r1 = br.com.xpinc.commons.biometric.presentation.BiometricDialogView.ColorUtilsCompanion
            int r1 = r1 + 73
            int r3 = r1 % 128
            br.com.xpinc.commons.biometric.presentation.BiometricDialogView.FlutterError = r3
            int r1 = r1 % r0
            r1 = 0
        L2a:
            com.xpinc.soma.typography.SomaTextView r0 = r1.ColorUtilsCompanion
            android.content.Context r1 = r4.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            int r2 = br.com.xpinc.commons.biometric.R.attr.IsEnabledMessage
            int r1 = com.xpinc.soma.utils.ContextExtensionKt.IsEnabledMessageCompanion(r1, r2)
            r0.setTextColor(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.commons.biometric.presentation.BiometricDialogView.IsEnabledMessageCompanion():void");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        int i = 2 % 2;
        if (!(!isShowing())) {
            int i2 = FlutterError + 71;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                super.dismiss();
                CancellationSignal cancellationSignal = this.ColorUtils;
                if (cancellationSignal != null) {
                    int i3 = ColorUtilsCompanion + 113;
                    FlutterError = i3 % 128;
                    int i4 = i3 % 2;
                    cancellationSignal.FlutterError();
                    return;
                }
                return;
            }
            super.dismiss();
            throw null;
        }
    }

    private static int ColorUtilsCompanion(Context context, int i) {
        int i2 = 2 % 2;
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        int i3 = typedValue.resourceId;
        int i4 = ColorUtilsCompanion + 31;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 75 / 0;
        }
        return i3;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/commons/biometric/presentation/BiometricDialogView$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BiometricDialogView biometricDialogView = (BiometricDialogView) objArr[0];
        int i = 2 % 2;
        int i2 = FlutterError + 75;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(biometricDialogView);
        int i4 = FlutterError + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return null;
    }

    public final void IsEnabledMessage() {
        ColorUtilsCompanion(zzee.ColorUtils(), zzee.ColorUtils(), zzee.ColorUtils(), new Object[]{this}, -1987378258, 1987378259, zzee.ColorUtils());
    }

    static {
        int i = Messages_gKt + 27;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ void ColorUtils(BiometricDialogView biometricDialogView) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(biometricDialogView);
        int i4 = FlutterError + 97;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 81 / 0;
        }
    }
}
