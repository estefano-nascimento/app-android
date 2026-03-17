package br.com.xpinc.mobile.facialbiometrics.shared;

import android.content.Context;
import android.content.res.Resources;
import androidx.fragment.app.FragmentManager;
import br.com.xpinc.mobile.facialbiometrics.R;
import com.xpinc.soma.modals.SomaModalDialog;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda0;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda13;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda23;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda29;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda32;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda38;
import com.xpinc.soma.modals.SomaModalDialog$$ExternalSyntheticLambda8;
import com.xpinc.soma.modals.databinding.SomaModalDialogBinding;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010"}, d2 = {"Lbr/com/xpinc/mobile/facialbiometrics/shared/ModalDialogBuilder;", "", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "Landroid/content/Context;", "Landroidx/fragment/app/FragmentManager;", "p1", "Lkotlin/Function0;", "", "p2", "p3", "FlutterError", "(Landroid/content/Context;Landroidx/fragment/app/FragmentManager;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "Ljava/lang/String;", "ColorUtilsCompanion", "ColorUtils", "IsEnabledMessage", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ModalDialogBuilder {
    private static int IsEnabledMessageCompanion = 0;
    private static int Messages_gKt = 1;
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    public ModalDialogBuilder(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        String string = resources.getString(R.string.WakelockPlusApi);
        Intrinsics.checkNotNullExpressionValue(string, "");
        this.ColorUtilsCompanion = string;
        String string2 = resources.getString(R.string.FlutterError);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        this.ColorUtils = string2;
        String string3 = resources.getString(R.string.IsEnabledMessageCompanion);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        this.IsEnabledMessage = string3;
        String string4 = resources.getString(R.string.WakelockPlusApiCompanion);
        Intrinsics.checkNotNullExpressionValue(string4, "");
        this.IsEnabledMessageCompanion = string4;
    }

    private static final Unit IsEnabledMessageCompanion(Function0 function0, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        function0.invoke();
        somaModalDialog.dismiss();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 117;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit FlutterError(Function0 function0, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function0, "");
        Intrinsics.checkNotNullParameter(somaModalDialog, "");
        function0.invoke();
        somaModalDialog.dismiss();
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 115;
        Messages_gKt = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final void FlutterError(Context p0, FragmentManager p1, final Function0<Unit> p2, final Function0<Unit> p3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p2, "");
        Intrinsics.checkNotNullParameter(p3, "");
        final SomaModalDialog somaModalDialog = new SomaModalDialog(p0, 0, 0, 6, null);
        somaModalDialog.IEngagementSignalsCallback = false;
        SomaModalDialog$$ExternalSyntheticLambda32 somaModalDialog$$ExternalSyntheticLambda32 = new SomaModalDialog$$ExternalSyntheticLambda32(false);
        SomaModalDialogBinding somaModalDialogBinding = somaModalDialog.ColorUtilsCompanion;
        SomaModalDialogBinding somaModalDialogBinding2 = null;
        if (somaModalDialogBinding != null) {
            if (somaModalDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding = null;
            }
            somaModalDialog$$ExternalSyntheticLambda32.invoke(somaModalDialogBinding);
        }
        String str = this.ColorUtilsCompanion;
        somaModalDialog.ICustomTabsService = str;
        SomaModalDialog$$ExternalSyntheticLambda0 somaModalDialog$$ExternalSyntheticLambda0 = new SomaModalDialog$$ExternalSyntheticLambda0(str);
        SomaModalDialogBinding somaModalDialogBinding3 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding3 != null) {
            if (somaModalDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding3 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda0.invoke(somaModalDialogBinding3);
        }
        String str2 = this.ColorUtils;
        somaModalDialog.ICustomTabsCallback_Parcel = str2;
        SomaModalDialog$$ExternalSyntheticLambda8 somaModalDialog$$ExternalSyntheticLambda8 = new SomaModalDialog$$ExternalSyntheticLambda8(str2);
        SomaModalDialogBinding somaModalDialogBinding4 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding4 != null) {
            if (somaModalDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding4 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda8.invoke(somaModalDialogBinding4);
        }
        String str3 = this.IsEnabledMessage;
        somaModalDialog.ICustomTabsServiceDefault = str3;
        SomaModalDialog$$ExternalSyntheticLambda23 somaModalDialog$$ExternalSyntheticLambda23 = new SomaModalDialog$$ExternalSyntheticLambda23(str3);
        SomaModalDialogBinding somaModalDialogBinding5 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding5 != null) {
            if (somaModalDialogBinding5 == null) {
                int i2 = Messages_gKt + 101;
                IsEnabledMessageCompanion = i2 % 128;
                int i3 = i2 % 2;
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding5 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda23.invoke(somaModalDialogBinding5);
        }
        Function0<Unit> function0 = new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.ModalDialogBuilder$$ExternalSyntheticLambda0
            private static int ColorUtilsCompanion = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = 2 % 2;
                int i5 = IsEnabledMessage + 81;
                ColorUtilsCompanion = i5 % 128;
                int i6 = i5 % 2;
                Function0 function02 = p3;
                if (i6 == 0) {
                    return ModalDialogBuilder.ColorUtilsCompanion(function02, somaModalDialog);
                }
                int i7 = 25 / 0;
                return ModalDialogBuilder.ColorUtilsCompanion(function02, somaModalDialog);
            }
        };
        somaModalDialog.ICustomTabsServiceStub = function0;
        SomaModalDialog$$ExternalSyntheticLambda29 somaModalDialog$$ExternalSyntheticLambda29 = new SomaModalDialog$$ExternalSyntheticLambda29(function0);
        SomaModalDialogBinding somaModalDialogBinding6 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding6 != null) {
            int i4 = IsEnabledMessageCompanion + 113;
            Messages_gKt = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            if (somaModalDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding6 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda29.invoke(somaModalDialogBinding6);
        }
        String str4 = this.IsEnabledMessageCompanion;
        somaModalDialog.IEngagementSignalsCallbackDefault = str4;
        SomaModalDialog$$ExternalSyntheticLambda38 somaModalDialog$$ExternalSyntheticLambda38 = new SomaModalDialog$$ExternalSyntheticLambda38(str4);
        SomaModalDialogBinding somaModalDialogBinding7 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding7 != null) {
            if (somaModalDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
                somaModalDialogBinding7 = null;
            }
            somaModalDialog$$ExternalSyntheticLambda38.invoke(somaModalDialogBinding7);
        }
        Function0<Unit> function02 = new Function0() { // from class: br.com.xpinc.mobile.facialbiometrics.shared.ModalDialogBuilder$$ExternalSyntheticLambda1
            private static int ColorUtils = 1;
            private static int ColorUtilsCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = 2 % 2;
                int i6 = ColorUtilsCompanion + 77;
                ColorUtils = i6 % 128;
                int i7 = i6 % 2;
                Unit unitColorUtils = ModalDialogBuilder.ColorUtils(p2, somaModalDialog);
                int i8 = ColorUtilsCompanion + 71;
                ColorUtils = i8 % 128;
                if (i8 % 2 != 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        };
        somaModalDialog.ICustomTabsServiceStubProxy = function02;
        SomaModalDialog$$ExternalSyntheticLambda13 somaModalDialog$$ExternalSyntheticLambda13 = new SomaModalDialog$$ExternalSyntheticLambda13(function02);
        SomaModalDialogBinding somaModalDialogBinding8 = somaModalDialog.ColorUtilsCompanion;
        if (somaModalDialogBinding8 != null) {
            int i5 = IsEnabledMessageCompanion + 65;
            Messages_gKt = i5 % 128;
            int i6 = i5 % 2;
            if (somaModalDialogBinding8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("");
            } else {
                somaModalDialogBinding2 = somaModalDialogBinding8;
            }
            somaModalDialog$$ExternalSyntheticLambda13.invoke(somaModalDialogBinding2);
        }
        Intrinsics.checkNotNullParameter(p1, "");
        somaModalDialog.show(p1, "SomaModalDialog");
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(Function0 function0, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = Messages_gKt + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return IsEnabledMessageCompanion(function0, somaModalDialog);
        }
        IsEnabledMessageCompanion(function0, somaModalDialog);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(Function0 function0, SomaModalDialog somaModalDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(function0, somaModalDialog);
        int i4 = IsEnabledMessageCompanion + 121;
        Messages_gKt = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 66 / 0;
        }
        return unitFlutterError;
    }
}
