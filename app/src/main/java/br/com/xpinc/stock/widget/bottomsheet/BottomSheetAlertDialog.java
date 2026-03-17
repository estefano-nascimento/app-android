package br.com.xpinc.stock.widget.bottomsheet;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import br.com.xpinc.mobile.soma.base.ExtentionsKt;
import br.com.xpinc.stock.widget.R;
import br.com.xpinc.stock.widget.databinding.BottomSheetDialogBinding;
import br.com.xpinc.stock.widget.extention.ContextExtensionKt;
import com.dynatrace.android.callback.Callback;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import com.google.android.gms.internal.measurement.zzbd;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.crashlytics.internal.common.CrashlyticsController;
import com.xpinc.soma.buttons.SomaButton;
import com.xpinc.soma.progress.SomaProgressView;
import com.xpinc.soma.typography.LinkText;
import com.xpinc.soma.utils.ViewExtentionKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0002*+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00112\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0003R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001b\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u0019R\u0016\u0010\u001f\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019R\u0016\u0010\u0016\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0019R\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010#R\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010#R\u0016\u0010\"\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0016\u0010 \u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010&R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010("}, d2 = {"Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog;", "Landroidx/appcompat/app/AppCompatDialogFragment;", "<init>", "()V", "Landroid/os/Bundle;", "p0", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "", "p1", "", "setupDialog", "(Landroid/app/Dialog;I)V", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "p2", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "ColorUtilsCompanion", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Ljava/lang/String;", "IsEnabledMessageCompanion", "ColorUtils", "Messages_gKt", "FlutterError", "ToggleMessage", "IsEnabledMessage", "WakelockPlusApiCompanion", "Lkotlin/Function0;", "WakelockPlusApi", "Lkotlin/jvm/functions/Function0;", "ToggleMessageCompanion", "", "Z", "Lbr/com/xpinc/stock/widget/databinding/BottomSheetDialogBinding;", "Lbr/com/xpinc/stock/widget/databinding/BottomSheetDialogBinding;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Companion", "Builder"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class BottomSheetAlertDialog extends AppCompatDialogFragment {
    private static int ArtificialStackFrames = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int WakelockPlusApiCodec = 0;
    private static int WakelockPlusApiCompanionExternalSyntheticLambda1 = 1;
    private static int WakelockPlusApiCompanioncodec2 = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private Function0<Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private BottomSheetDialogBinding WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private String FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private Function0<Unit> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Function0<Unit> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private String IsEnabledMessageCompanion = "";

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private String ColorUtils = "";

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private String IsEnabledMessage = "";

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private String ColorUtilsCompanion = "";

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private boolean WakelockPlusApi = true;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion = true;

    public static /* synthetic */ Object IsEnabledMessageCompanion(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~i3;
        int i8 = ~i4;
        int i9 = i7 | i8;
        int i10 = ~(i9 | i2);
        int i11 = ~i2;
        int i12 = (~(i7 | i4)) | (~(i8 | i11)) | (~(i8 | i3));
        int i13 = ~(i11 | i9);
        int i14 = i3 + i4 + i + (1938118820 * i6) + ((-1869228383) * i5);
        int i15 = i14 * i14;
        int i16 = (i3 * (-1046486968)) + 2037645312 + ((-1046486968) * i4) + (1604861810 * i10) + (i12 * (-1345052743)) + ((-1345052743) * i13) + (1903427584 * i) + ((-1907359744) * i6) + (1374945280 * i5) + (1516044288 * i15);
        int i17 = ((i3 * 647972376) - 1941852458) + (i4 * 647972376) + (i10 * 1702) + (i12 * 851) + (i13 * 851) + (i * 647973227) + (i6 * (-1260466036)) + (i5 * 1557372491) + (i15 * 1239351296);
        int i18 = i16 + (i17 * i17 * 490405888);
        return i18 != 1 ? i18 != 2 ? i18 != 3 ? ColorUtils(objArr) : IsEnabledMessageCompanion(objArr) : FlutterError(objArr) : ColorUtilsCompanion(objArr);
    }

    private static /* synthetic */ Object ColorUtils(Object[] objArr) {
        BottomSheetAlertDialog bottomSheetAlertDialog = (BottomSheetAlertDialog) objArr[0];
        boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 29;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        bottomSheetAlertDialog.WakelockPlusApiCompanion = zBooleanValue;
        if (i3 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void ColorUtils(BottomSheetAlertDialog bottomSheetAlertDialog, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 41;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        bottomSheetAlertDialog.ColorUtilsCompanion = str;
        int i5 = i3 + 33;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(BottomSheetAlertDialog bottomSheetAlertDialog, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 31;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        bottomSheetAlertDialog.IsEnabledMessage = str;
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(BottomSheetAlertDialog bottomSheetAlertDialog, Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 57;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        bottomSheetAlertDialog.ToggleMessage = function0;
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void ColorUtilsCompanion(BottomSheetAlertDialog bottomSheetAlertDialog, boolean z) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 101;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        bottomSheetAlertDialog.WakelockPlusApi = false;
        int i5 = i3 + 75;
        WakelockPlusApiCodec = i5 % 128;
        int i6 = i5 % 2;
    }

    public static final /* synthetic */ void FlutterError(BottomSheetAlertDialog bottomSheetAlertDialog, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 51;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        bottomSheetAlertDialog.ColorUtils = str;
        if (i3 != 0) {
            int i4 = 6 / 0;
        }
    }

    public static final /* synthetic */ void FlutterError(BottomSheetAlertDialog bottomSheetAlertDialog, Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 43;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        bottomSheetAlertDialog.ToggleMessageCompanion = function0;
        if (i3 == 0) {
            throw null;
        }
    }

    public static final /* synthetic */ void IsEnabledMessage(BottomSheetAlertDialog bottomSheetAlertDialog, String str) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 79;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        bottomSheetAlertDialog.IsEnabledMessageCompanion = str;
        int i5 = i3 + 55;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final /* synthetic */ void IsEnabledMessage(BottomSheetAlertDialog bottomSheetAlertDialog, Function0 function0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 65;
        int i3 = i2 % 128;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i3;
        int i4 = i2 % 2;
        bottomSheetAlertDialog.Messages_gKt = function0;
        int i5 = i3 + 53;
        WakelockPlusApiCodec = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 86 / 0;
        }
    }

    private static /* synthetic */ Object IsEnabledMessageCompanion(Object[] objArr) {
        BottomSheetAlertDialog bottomSheetAlertDialog = (BottomSheetAlertDialog) objArr[0];
        String str = (String) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 123;
        int i3 = i2 % 128;
        WakelockPlusApiCodec = i3;
        int i4 = i2 % 2;
        bottomSheetAlertDialog.FlutterError = str;
        int i5 = i3 + 13;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
        Object obj = null;
        if (i5 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle p0) {
        int i = 2 % 2;
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "");
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(contextRequireContext, ContextExtensionKt.ColorUtilsCompanion(contextRequireContext2, R.attr.Messages_gKt).resourceId);
        int i2 = WakelockPlusApiCodec + 5;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        if (i2 % 2 != 0) {
            return bottomSheetDialog;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final void setupDialog(Dialog p0, int p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.setupDialog(p0, p1);
        if (this.WakelockPlusApi) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 39;
            WakelockPlusApiCodec = i2 % 128;
            if (i2 % 2 != 0) {
                p0.getWindow();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Window window = p0.getWindow();
            if (window != null) {
                window.clearFlags(2);
                int i3 = WakelockPlusApiCodec + 63;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
                int i4 = i3 % 2;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater p0, ViewGroup p1, Bundle p2) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 55;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "");
        BottomSheetDialogBinding bottomSheetDialogBindingIsEnabledMessage = BottomSheetDialogBinding.IsEnabledMessage(ExtentionsKt.ColorUtils(contextRequireContext));
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = bottomSheetDialogBindingIsEnabledMessage;
        if (bottomSheetDialogBindingIsEnabledMessage == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCodec + 73;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            int i5 = i4 % 2;
            bottomSheetDialogBindingIsEnabledMessage = null;
        }
        LinearLayout linearLayoutFlutterError = bottomSheetDialogBindingIsEnabledMessage.FlutterError();
        Intrinsics.checkNotNullExpressionValue(linearLayoutFlutterError, "");
        return linearLayoutFlutterError;
    }

    private static final void IsEnabledMessageCompanion(BottomSheetAlertDialog bottomSheetAlertDialog) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bottomSheetAlertDialog, "");
        Function0<Unit> function0 = bottomSheetAlertDialog.Messages_gKt;
        if (function0 != null) {
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 17;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            function0.invoke();
        }
        if (!(!bottomSheetAlertDialog.WakelockPlusApiCompanion)) {
            bottomSheetAlertDialog.dismissAllowingStateLoss();
        }
        int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 11;
        WakelockPlusApiCodec = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 69 / 0;
        }
    }

    private static final void FlutterError(BottomSheetAlertDialog bottomSheetAlertDialog) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(bottomSheetAlertDialog, "");
        Function0<Unit> function0 = bottomSheetAlertDialog.ToggleMessage;
        if (function0 != null) {
            function0.invoke();
            int i2 = WakelockPlusApiCodec + 3;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
            int i3 = i2 % 2;
        }
        bottomSheetAlertDialog.dismissAllowingStateLoss();
        int i4 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View p0, Bundle p1) {
        int i;
        Window window;
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        super.onViewCreated(p0, p1);
        BottomSheetDialogBinding bottomSheetDialogBinding = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        BottomSheetDialogBinding bottomSheetDialogBinding2 = null;
        if (bottomSheetDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialogBinding = null;
        }
        bottomSheetDialogBinding.ToggleMessageCompanion.setText(this.IsEnabledMessageCompanion);
        BottomSheetDialogBinding bottomSheetDialogBinding3 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialogBinding3 = null;
        }
        bottomSheetDialogBinding3.FlutterError.setText(this.ColorUtils);
        BottomSheetDialogBinding bottomSheetDialogBinding4 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding4 == null) {
            int i3 = WakelockPlusApiCodec + 45;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i3 % 128;
            if (i3 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i4 = 21 / 0;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("");
            }
            bottomSheetDialogBinding4 = null;
        }
        LinkText linkText = bottomSheetDialogBinding4.IsEnabledMessage;
        Intrinsics.checkNotNullExpressionValue(linkText, "");
        LinkText linkText2 = linkText;
        if (this.FlutterError != null) {
            int i5 = WakelockPlusApiCodec + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i5 % 128;
            int i6 = i5 % 2;
            i = 0;
        } else {
            i = 8;
        }
        linkText2.setVisibility(i);
        if (this.FlutterError != null) {
            int i7 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 9;
            int i8 = i7 % 128;
            WakelockPlusApiCodec = i8;
            int i9 = i7 % 2;
            BottomSheetDialogBinding bottomSheetDialogBinding5 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (bottomSheetDialogBinding5 == null) {
                int i10 = i8 + 101;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i10 % 128;
                if (i10 % 2 == 0) {
                    Intrinsics.throwUninitializedPropertyAccessException("");
                    bottomSheetDialogBinding2.hashCode();
                    throw null;
                }
                Intrinsics.throwUninitializedPropertyAccessException("");
                bottomSheetDialogBinding5 = null;
            }
            bottomSheetDialogBinding5.IsEnabledMessage.setText(this.FlutterError);
        }
        if (this.ColorUtilsCompanion.length() > 0) {
            int i11 = WakelockPlusApiCodec + 91;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i11 % 128;
            int i12 = i11 % 2;
            BottomSheetDialogBinding bottomSheetDialogBinding6 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (bottomSheetDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                bottomSheetDialogBinding6 = null;
            }
            bottomSheetDialogBinding6.ToggleMessage.setText(this.ColorUtilsCompanion);
            BottomSheetDialogBinding bottomSheetDialogBinding7 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (bottomSheetDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                bottomSheetDialogBinding7 = null;
            }
            bottomSheetDialogBinding7.ToggleMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i13 = 2 % 2;
                    int i14 = ColorUtils + 95;
                    IsEnabledMessageCompanion = i14 % 128;
                    int i15 = i14 % 2;
                    BottomSheetAlertDialog.IsEnabledMessageCompanion(this.ColorUtilsCompanion, view);
                    int i16 = IsEnabledMessageCompanion + 7;
                    ColorUtils = i16 % 128;
                    int i17 = i16 % 2;
                }
            });
            BottomSheetDialogBinding bottomSheetDialogBinding8 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (bottomSheetDialogBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                int i13 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 81;
                WakelockPlusApiCodec = i13 % 128;
                int i14 = i13 % 2;
                bottomSheetDialogBinding8 = null;
            }
            SomaButton somaButton = bottomSheetDialogBinding8.ToggleMessage;
            Intrinsics.checkNotNullExpressionValue(somaButton, "");
            ViewExtentionKt.FlutterError(somaButton);
        }
        if (this.IsEnabledMessage.length() > 0) {
            BottomSheetDialogBinding bottomSheetDialogBinding9 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (bottomSheetDialogBinding9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                bottomSheetDialogBinding9 = null;
            }
            bottomSheetDialogBinding9.IsEnabledMessageCompanion.setText(this.IsEnabledMessage);
            BottomSheetDialogBinding bottomSheetDialogBinding10 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (bottomSheetDialogBinding10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                bottomSheetDialogBinding10 = null;
            }
            bottomSheetDialogBinding10.IsEnabledMessageCompanion.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog$$ExternalSyntheticLambda1
                private static int IsEnabledMessage = 1;
                private static int IsEnabledMessageCompanion;

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i15 = 2 % 2;
                    int i16 = IsEnabledMessage + 107;
                    IsEnabledMessageCompanion = i16 % 128;
                    int i17 = i16 % 2;
                    BottomSheetAlertDialog.ColorUtilsCompanion(this.FlutterError, view);
                    int i18 = IsEnabledMessage + 93;
                    IsEnabledMessageCompanion = i18 % 128;
                    int i19 = i18 % 2;
                }
            });
            BottomSheetDialogBinding bottomSheetDialogBinding11 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (bottomSheetDialogBinding11 == null) {
                int i15 = WakelockPlusApiCodec + 13;
                WakelockPlusApiCompanionExternalSyntheticLambda1 = i15 % 128;
                int i16 = i15 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                bottomSheetDialogBinding11 = null;
            }
            SomaButton somaButton2 = bottomSheetDialogBinding11.IsEnabledMessageCompanion;
            Intrinsics.checkNotNullExpressionValue(somaButton2, "");
            ViewExtentionKt.FlutterError(somaButton2);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            int i17 = WakelockPlusApiCodec + 53;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i17 % 128;
            int i18 = i17 % 2;
            View viewFindViewById = window.findViewById(R.id.IMediaControllerCallback);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(0);
            }
        }
        BottomSheetDialogBinding bottomSheetDialogBinding12 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding12 == null) {
            int i19 = WakelockPlusApiCodec + 39;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i19 % 128;
            if (i19 % 2 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                bottomSheetDialogBinding2.hashCode();
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("");
        } else {
            bottomSheetDialogBinding2 = bottomSheetDialogBinding12;
        }
        bottomSheetDialogBinding2.IsEnabledMessage.setOnClickListener(new View.OnClickListener() { // from class: br.com.xpinc.stock.widget.bottomsheet.BottomSheetAlertDialog$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int FlutterError;

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i20 = 2 % 2;
                int i21 = ColorUtils + 109;
                FlutterError = i21 % 128;
                int i22 = i21 % 2;
                BottomSheetAlertDialog.ColorUtils(this.IsEnabledMessage, view);
                int i23 = FlutterError + 67;
                ColorUtils = i23 % 128;
                if (i23 % 2 != 0) {
                    return;
                }
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
    }

    private static final void ColorUtils(BottomSheetAlertDialog bottomSheetAlertDialog) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 25;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(bottomSheetAlertDialog, "");
        Function0<Unit> function0 = bottomSheetAlertDialog.ToggleMessageCompanion;
        if (function0 != null) {
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 33;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
            function0.invoke();
            if (i5 != 0) {
                throw null;
            }
        }
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        BottomSheetAlertDialog bottomSheetAlertDialog = (BottomSheetAlertDialog) objArr[0];
        int i = 2 % 2;
        BottomSheetDialogBinding bottomSheetDialogBinding = bottomSheetAlertDialog.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialogBinding = null;
        }
        bottomSheetDialogBinding.ToggleMessage.setEnabled(false);
        BottomSheetDialogBinding bottomSheetDialogBinding2 = bottomSheetAlertDialog.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
            WakelockPlusApiCodec = i2 % 128;
            int i3 = i2 % 2;
            bottomSheetDialogBinding2 = null;
        }
        bottomSheetDialogBinding2.IsEnabledMessageCompanion.setEnabled(false);
        BottomSheetDialogBinding bottomSheetDialogBinding3 = bottomSheetAlertDialog.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            int i4 = WakelockPlusApiCodec + 101;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 2 / 4;
            }
            bottomSheetDialogBinding3 = null;
        }
        bottomSheetDialogBinding3.FlutterError.setVisibility(4);
        BottomSheetDialogBinding bottomSheetDialogBinding4 = bottomSheetAlertDialog.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialogBinding4 = null;
        }
        bottomSheetDialogBinding4.ToggleMessageCompanion.setVisibility(4);
        BottomSheetDialogBinding bottomSheetDialogBinding5 = bottomSheetAlertDialog.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding5 == null) {
            int i6 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 55;
            WakelockPlusApiCodec = i6 % 128;
            int i7 = i6 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            bottomSheetDialogBinding5 = null;
        }
        SomaProgressView somaProgressView = bottomSheetDialogBinding5.WakelockPlusApiCompanion;
        Intrinsics.checkNotNullExpressionValue(somaProgressView, "");
        ExtentionsKt.ColorUtils(CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), CrashlyticsController.AnonymousClass5.IsEnabledMessage(), new Object[]{somaProgressView}, -178984740, CrashlyticsController.AnonymousClass5.IsEnabledMessage(), 178984742);
        BottomSheetDialogBinding bottomSheetDialogBinding6 = bottomSheetAlertDialog.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (bottomSheetDialogBinding6 == null) {
            int i8 = WakelockPlusApiCodec + 15;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i8 % 128;
            int i9 = i8 % 2;
            Intrinsics.throwUninitializedPropertyAccessException("");
            if (i9 == 0) {
                throw null;
            }
            bottomSheetDialogBinding6 = null;
        }
        bottomSheetDialogBinding6.WakelockPlusApiCompanion.FlutterError();
        return null;
    }

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog;", "IsEnabledMessage", "()Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessage;

        private Companion() {
        }

        public static BottomSheetAlertDialog IsEnabledMessage() {
            int i = 2 % 2;
            BottomSheetAlertDialog bottomSheetAlertDialog = new BottomSheetAlertDialog();
            int i2 = IsEnabledMessage + 103;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return bottomSheetAlertDialog;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\bJ \u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ \u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\b2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ*\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eJ\u000e\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0014J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0014J\u0006\u0010\u0019\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog$Builder;", "", "<init>", "()V", "dialogFragment", "Lbr/com/xpinc/stock/widget/bottomsheet/BottomSheetAlertDialog;", "setTitle", "titleId", "", "setDescription", "description", "moreInfo", "moreInfoText", "callback", "Lkotlin/Function0;", "", "setNegativeButton", "text", "setPositiveButton", "autoDismiss", "", "setCancelable", "isCancelable", "setOverlayTransparent", "isOverlayTransparent", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "widget_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Builder {
        private static int ColorUtils = 0;
        private static int IsEnabledMessage = 1;
        private final BottomSheetAlertDialog IsEnabledMessageCompanion;

        public Builder() {
            Companion companion = BottomSheetAlertDialog.INSTANCE;
            this.IsEnabledMessageCompanion = Companion.IsEnabledMessage();
        }

        public final Builder ColorUtilsCompanion(String str) {
            int i = 2 % 2;
            int i2 = ColorUtils + 21;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            BottomSheetAlertDialog.IsEnabledMessage(this.IsEnabledMessageCompanion, str);
            int i4 = IsEnabledMessage + 85;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                return this;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public final Builder ColorUtils(String str) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 119;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, "");
                BottomSheetAlertDialog.FlutterError(this.IsEnabledMessageCompanion, str);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            Intrinsics.checkNotNullParameter(str, "");
            BottomSheetAlertDialog.FlutterError(this.IsEnabledMessageCompanion, str);
            int i3 = ColorUtils + 13;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
            return this;
        }

        public final Builder FlutterError(String str, Function0<Unit> function0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 77;
            IsEnabledMessage = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(str, "");
                Object[] objArr = {this.IsEnabledMessageCompanion, str};
                BottomSheetAlertDialog.IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1802305504, -1802305501, zzbd.IsEnabledMessageCompanion(), objArr, zzbd.IsEnabledMessageCompanion());
                BottomSheetAlertDialog.FlutterError(this.IsEnabledMessageCompanion, function0);
                return this;
            }
            Intrinsics.checkNotNullParameter(str, "");
            Object[] objArr2 = {this.IsEnabledMessageCompanion, str};
            BottomSheetAlertDialog.IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), 1802305504, -1802305501, zzbd.IsEnabledMessageCompanion(), objArr2, zzbd.IsEnabledMessageCompanion());
            BottomSheetAlertDialog.FlutterError(this.IsEnabledMessageCompanion, function0);
            throw null;
        }

        public final Builder IsEnabledMessage(String str, Function0<Unit> function0) {
            int i = 2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Object obj = null;
            if (str.length() > 0) {
                int i2 = IsEnabledMessage + 53;
                ColorUtils = i2 % 128;
                if (i2 % 2 != 0) {
                    BottomSheetAlertDialog.ColorUtilsCompanion(this.IsEnabledMessageCompanion, str);
                    BottomSheetAlertDialog.ColorUtilsCompanion(this.IsEnabledMessageCompanion, function0);
                    obj.hashCode();
                    throw null;
                }
                BottomSheetAlertDialog.ColorUtilsCompanion(this.IsEnabledMessageCompanion, str);
                BottomSheetAlertDialog.ColorUtilsCompanion(this.IsEnabledMessageCompanion, function0);
            }
            int i3 = ColorUtils + 3;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return this;
            }
            throw null;
        }

        public static /* synthetic */ Builder ColorUtils(Builder builder, String str, Function0 function0) {
            int i = 2 % 2;
            int i2 = ColorUtils + 41;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            Builder builderIsEnabledMessageCompanion = builder.IsEnabledMessageCompanion(str, true, function0);
            int i4 = IsEnabledMessage + 37;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return builderIsEnabledMessageCompanion;
        }

        public final Builder IsEnabledMessageCompanion(String str, boolean z, Function0<Unit> function0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 83;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(str, "");
            Object[] objArr = {this.IsEnabledMessageCompanion, Boolean.valueOf(z)};
            BottomSheetAlertDialog.IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1391731377, 1391731377, zzbd.IsEnabledMessageCompanion(), objArr, zzbd.IsEnabledMessageCompanion());
            BottomSheetAlertDialog.ColorUtils(this.IsEnabledMessageCompanion, str);
            BottomSheetAlertDialog.IsEnabledMessage(this.IsEnabledMessageCompanion, function0);
            int i4 = IsEnabledMessage + 35;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 44 / 0;
            }
            return this;
        }

        public final Builder IsEnabledMessageCompanion(boolean z) {
            int i = 2 % 2;
            int i2 = IsEnabledMessage + 121;
            ColorUtils = i2 % 128;
            if (i2 % 2 != 0) {
                this.IsEnabledMessageCompanion.setCancelable(z);
                int i3 = 61 / 0;
            } else {
                this.IsEnabledMessageCompanion.setCancelable(z);
            }
            return this;
        }

        public final Builder ColorUtilsCompanion() {
            int i = 2 % 2;
            int i2 = ColorUtils + 99;
            IsEnabledMessage = i2 % 128;
            BottomSheetAlertDialog.ColorUtilsCompanion(i2 % 2 == 0 ? this.IsEnabledMessageCompanion : this.IsEnabledMessageCompanion, false);
            int i3 = IsEnabledMessage + 115;
            ColorUtils = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 57 / 0;
            }
            return this;
        }

        public final BottomSheetAlertDialog ColorUtils() {
            int i = 2 % 2;
            int i2 = IsEnabledMessage;
            int i3 = i2 + 97;
            ColorUtils = i3 % 128;
            int i4 = i3 % 2;
            BottomSheetAlertDialog bottomSheetAlertDialog = this.IsEnabledMessageCompanion;
            int i5 = i2 + 57;
            ColorUtils = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 8 / 0;
            }
            return bottomSheetAlertDialog;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        BottomSheetAlertDialog bottomSheetAlertDialog = (BottomSheetAlertDialog) objArr[0];
        View view = (View) objArr[1];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 87;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            if (i3 != 0) {
                ColorUtils(bottomSheetAlertDialog);
                Callback.onClick_exit();
                return null;
            }
            ColorUtils(bottomSheetAlertDialog);
            Callback.onClick_exit();
            int i4 = 72 / 0;
            return null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public final void ColorUtilsCompanion() {
        int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
        IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 94853241, -94853240, zzbd.IsEnabledMessageCompanion(), new Object[]{this}, zzbd.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void WakelockPlusApiCompanion(BottomSheetAlertDialog bottomSheetAlertDialog, View view) {
        int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
        IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -1972914781, 1972914783, zzbd.IsEnabledMessageCompanion(), new Object[]{bottomSheetAlertDialog, view}, zzbd.IsEnabledMessageCompanion());
    }

    private static /* synthetic */ void FlutterError(BottomSheetAlertDialog bottomSheetAlertDialog, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 63;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Callback.onClick_enter(view);
        try {
            FlutterError(bottomSheetAlertDialog);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 7;
            WakelockPlusApiCodec = i4 % 128;
            int i5 = i4 % 2;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    /* JADX WARN: Finally extract failed */
    private static /* synthetic */ void IsEnabledMessage(BottomSheetAlertDialog bottomSheetAlertDialog, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 71;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Callback.onClick_enter(view);
        try {
            if (i3 == 0) {
                IsEnabledMessageCompanion(bottomSheetAlertDialog);
                Callback.onClick_exit();
                obj.hashCode();
                throw null;
            }
            IsEnabledMessageCompanion(bottomSheetAlertDialog);
            Callback.onClick_exit();
            int i4 = WakelockPlusApiCodec + 97;
            WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
            if (i4 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            Callback.onClick_exit();
            throw th;
        }
    }

    public static final /* synthetic */ void IsEnabledMessageCompanion(BottomSheetAlertDialog bottomSheetAlertDialog, String str) {
        int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
        IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, 1802305504, -1802305501, zzbd.IsEnabledMessageCompanion(), new Object[]{bottomSheetAlertDialog, str}, zzbd.IsEnabledMessageCompanion());
    }

    public static final /* synthetic */ void ColorUtils(BottomSheetAlertDialog bottomSheetAlertDialog, boolean z) {
        Object[] objArr = {bottomSheetAlertDialog, Boolean.valueOf(z)};
        IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), zzbd.IsEnabledMessageCompanion(), -1391731377, 1391731377, zzbd.IsEnabledMessageCompanion(), objArr, zzbd.IsEnabledMessageCompanion());
    }

    static {
        int i = ArtificialStackFrames + 37;
        WakelockPlusApiCompanioncodec2 = i % 128;
        if (i % 2 == 0) {
            int i2 = 41 / 0;
        }
    }

    public static /* synthetic */ void ColorUtils(BottomSheetAlertDialog bottomSheetAlertDialog, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 69;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        int iIsEnabledMessageCompanion = zzbd.IsEnabledMessageCompanion();
        IsEnabledMessageCompanion(zzbd.IsEnabledMessageCompanion(), iIsEnabledMessageCompanion, -1972914781, 1972914783, zzbd.IsEnabledMessageCompanion(), new Object[]{bottomSheetAlertDialog, view}, zzbd.IsEnabledMessageCompanion());
        int i4 = WakelockPlusApiCodec + 123;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 46 / 0;
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(BottomSheetAlertDialog bottomSheetAlertDialog, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanionExternalSyntheticLambda1 + 65;
        WakelockPlusApiCodec = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(bottomSheetAlertDialog, view);
        if (i3 != 0) {
            throw null;
        }
    }

    public static /* synthetic */ void IsEnabledMessageCompanion(BottomSheetAlertDialog bottomSheetAlertDialog, View view) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCodec + 91;
        WakelockPlusApiCompanionExternalSyntheticLambda1 = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(bottomSheetAlertDialog, view);
        if (i3 == 0) {
            int i4 = 34 / 0;
        }
    }
}
