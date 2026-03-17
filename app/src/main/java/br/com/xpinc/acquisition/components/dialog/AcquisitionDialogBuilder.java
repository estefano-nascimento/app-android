package br.com.xpinc.acquisition.components.dialog;

import android.content.Context;
import android.view.ViewGroup;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.dialog.model.AcquisitionDialogVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentThemeType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionResourcesUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import br.com.xpinc.acquisition.components.utils.ComponentVisibilityListener;
import com.xpinc.soma.dialog.SomaDialog;
import com.xpinc.soma.utils.ContextExtensionKt;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ*\u0010\r\u001a\u00020\b2\u0019\u0010\u0003\u001a\u0015\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\r\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0015R\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R \u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d"}, d2 = {"Lbr/com/xpinc/acquisition/components/dialog/AcquisitionDialogBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentVisibilityListener;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "", "p1", "", "ColorUtilsCompanion", "(DLjava/lang/Double;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)V", "", "(Z)V", "Lcom/xpinc/soma/dialog/SomaDialog;", "Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;", "ColorUtils", "(Lcom/xpinc/soma/dialog/SomaDialog;Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;)V", "(Lbr/com/xpinc/acquisition/components/dialog/model/AcquisitionDialogVO;)Lcom/xpinc/soma/dialog/SomaDialog;", "Landroid/content/Context;", "", "", "Ljava/util/List;", "IsEnabledMessageCompanion", "()Ljava/util/List;", "FlutterError", "Lcom/xpinc/soma/dialog/SomaDialog;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionDialogBuilder implements ComponentVisibilityListener {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<String> FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SomaDialog ColorUtilsCompanion;
    private final Context IsEnabledMessage;

    public AcquisitionDialogBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessage = context;
        this.FlutterError = new ArrayList();
        this.ColorUtilsCompanion = new SomaDialog(context, null, 0, 0, 14, null);
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentVisibilityListener
    public final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        SomaDialog somaDialog = this.ColorUtilsCompanion;
        if (!p0) {
            ViewExtentionKt.IsEnabledMessageCompanion(somaDialog);
            return;
        }
        int i4 = i3 + 41;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            ViewExtentionKt.FlutterError(somaDialog);
        } else {
            ViewExtentionKt.FlutterError(somaDialog);
            int i5 = 94 / 0;
        }
    }

    private static void ColorUtils(SomaDialog p0, AcquisitionDialogVO p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p1.isHidden()) {
            ViewExtentionKt.IsEnabledMessageCompanion(p0);
            return;
        }
        ViewExtentionKt.FlutterError(p0);
        int i4 = ColorUtilsCompanion + 43;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(SomaDialog somaDialog) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(somaDialog, "");
            ViewExtentionKt.IsEnabledMessageCompanion(somaDialog);
            Unit unit = Unit.INSTANCE;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(somaDialog, "");
        ViewExtentionKt.IsEnabledMessageCompanion(somaDialog);
        Unit unit2 = Unit.INSTANCE;
        int i3 = IsEnabledMessageCompanion + 67;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 58 / 0;
        }
        return unit2;
    }

    public final SomaDialog ColorUtils(AcquisitionDialogVO p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final SomaDialog somaDialog = this.ColorUtilsCompanion;
        somaDialog.setTitle(p0.getTitle());
        somaDialog.setMessage(p0.getMessage());
        IsEnabledMessageCompanion().addAll(p0.getNotifyIds());
        Context context = somaDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaDialog.setInfoIconRes(ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getInfoIcon()));
        Context context2 = somaDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "");
        somaDialog.setInfoIconColor(AcquisitionResourcesUiUtilsKt.FlutterError(context2, p0.getInfoIconColor(), "soma_color_neutral_dark_pure"));
        if (p0.getStyles().getTheme() == AcquisitionComponentThemeType.INVERSE) {
            int i4 = IsEnabledMessageCompanion + 113;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            Context context3 = somaDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "");
            somaDialog.setMessageTextColor(AcquisitionResourcesUiUtilsKt.FlutterError(context3, "soma_color_neutral_light_3", "soma_color_neutral_light_3"));
            Context context4 = somaDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "");
            somaDialog.setTitleTextColor(AcquisitionResourcesUiUtilsKt.FlutterError(context4, "soma_color_neutral_light_pure", "soma_color_neutral_light_pure"));
            Context context5 = somaDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "");
            somaDialog.setActionIconColor(AcquisitionResourcesUiUtilsKt.FlutterError(context5, "soma_color_neutral_light_pure", "soma_color_neutral_light_pure"));
            int i6 = ColorUtilsCompanion + 49;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            Context context6 = somaDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "");
            somaDialog.setMessageTextColor(AcquisitionResourcesUiUtilsKt.FlutterError(context6, "soma_color_neutral_dark_2", "soma_color_neutral_dark_2"));
            Context context7 = somaDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "");
            somaDialog.setTitleTextColor(AcquisitionResourcesUiUtilsKt.FlutterError(context7, "soma_color_neutral_dark_pure", "soma_color_neutral_dark_pure"));
            Context context8 = somaDialog.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "");
            somaDialog.setActionIconColor(AcquisitionResourcesUiUtilsKt.FlutterError(context8, "soma_color_neutral_dark_pure", "soma_color_neutral_dark_pure"));
        }
        Context context9 = somaDialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context9, "");
        somaDialog.setActionIcon(ContextExtensionKt.IsEnabledMessageCompanion(context9, p0.getActionIcon()));
        somaDialog.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        somaDialog.setActionListener(new Function0() { // from class: br.com.xpinc.acquisition.components.dialog.AcquisitionDialogBuilder$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = 2 % 2;
                int i9 = ColorUtils + 81;
                FlutterError = i9 % 128;
                int i10 = i9 % 2;
                Unit unitColorUtils = AcquisitionDialogBuilder.ColorUtils(somaDialog);
                int i11 = FlutterError + 31;
                ColorUtils = i11 % 128;
                if (i11 % 2 == 0) {
                    return unitColorUtils;
                }
                throw null;
            }
        });
        ColorUtils(somaDialog, p0);
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(somaDialog, new AcquisitionComponentSpacingVO(0, 0, R.dimen._CREATION, R.dimen.CoroutineDebuggingKt, 3, null));
        return somaDialog;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void ColorUtilsCompanion(double p0, Double p1) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 1;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        List<String> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            list = this.FlutterError;
            int i4 = 65 / 0;
        } else {
            list = this.FlutterError;
        }
        int i5 = i3 + 125;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public static /* synthetic */ Unit ColorUtils(SomaDialog somaDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(somaDialog);
        int i4 = ColorUtilsCompanion + 101;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessage;
    }
}
