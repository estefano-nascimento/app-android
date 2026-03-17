package br.com.xpinc.acquisition.components.bottomsheet;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.button.model.AcquisitionButtonVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import br.com.xpinc.mobile.commons.extensions.DeeplinkExtensionsKt;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.xpinc.soma.bottomnavigation.SomaBottomSheetDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/AcquisitionBottomSheetBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;", "p0", "Landroid/content/Context;", "p1", "Lbr/com/xpinc/acquisition/components/bottomsheet/AcquisitionBottomSheetView;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;Landroid/content/Context;)Lbr/com/xpinc/acquisition/components/bottomsheet/AcquisitionBottomSheetView;", "Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Landroid/view/View;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/bottomsheet/model/AcquisitionBottomSheetVO;Landroid/content/Context;)Lcom/xpinc/soma/bottomnavigation/SomaBottomSheetDialog;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionBottomSheetBuilder {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    private static AcquisitionBottomSheetView IsEnabledMessage(AcquisitionBottomSheetVO p0, final Context p1) {
        final String path;
        int i = 2 % 2;
        AcquisitionBottomSheetView acquisitionBottomSheetView = new AcquisitionBottomSheetView(p1);
        acquisitionBottomSheetView.setVo(p0);
        acquisitionBottomSheetView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(acquisitionBottomSheetView, new AcquisitionComponentSpacingVO(R.dimen.ICustomTabsCallbackDefault, R.dimen.ICustomTabsCallbackDefault, R.dimen._CREATION, R.dimen.ICustomTabsCallbackDefault));
        AcquisitionButtonVO linkButton = p0.getLinkButton();
        if (linkButton != null) {
            int i2 = ColorUtils + 93;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            AcquisitionActionVO action = linkButton.getAction();
            if (action != null && (path = action.getPath()) != null) {
                acquisitionBottomSheetView.setupLinkButtonAction(new Function0() { // from class: br.com.xpinc.acquisition.components.bottomsheet.AcquisitionBottomSheetBuilder$$ExternalSyntheticLambda0
                    private static int ColorUtilsCompanion = 0;
                    private static int IsEnabledMessageCompanion = 1;

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = 2 % 2;
                        int i5 = ColorUtilsCompanion + 47;
                        IsEnabledMessageCompanion = i5 % 128;
                        int i6 = i5 % 2;
                        String str = path;
                        if (i6 != 0) {
                            return AcquisitionBottomSheetBuilder.IsEnabledMessageCompanion(str, p1);
                        }
                        AcquisitionBottomSheetBuilder.IsEnabledMessageCompanion(str, p1);
                        throw null;
                    }
                });
            }
        }
        int i4 = ColorUtils + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return acquisitionBottomSheetView;
    }

    private static final Unit FlutterError(String str, Context context) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(context, "");
        DeeplinkExtensionsKt.IsEnabledMessage(DeeplinkExtensionsKt.ColorUtils(DeeplinkExtensionsKt.IsEnabledMessageCompanion(str)), context);
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 95;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit;
    }

    private static final Unit IsEnabledMessage(SomaBottomSheetDialog somaBottomSheetDialog) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBottomSheetDialog, "");
        SomaBottomSheetDialog somaBottomSheetDialog2 = somaBottomSheetDialog instanceof BottomSheetDialog ? somaBottomSheetDialog : null;
        if (somaBottomSheetDialog2 != null) {
            int i2 = ColorUtils + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            somaBottomSheetDialog2.dismiss();
            int i4 = ColorUtils + 101;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        return Unit.INSTANCE;
    }

    public static SomaBottomSheetDialog<View> IsEnabledMessageCompanion(AcquisitionBottomSheetVO p0, Context p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        SomaBottomSheetDialog.Builder builder = new SomaBottomSheetDialog.Builder();
        AcquisitionBottomSheetView acquisitionBottomSheetViewIsEnabledMessage = IsEnabledMessage(p0, p1);
        String title = p0.getTitle();
        Intrinsics.checkNotNullParameter(title, "");
        builder.IsEnabledMessage = title;
        LinearLayout linearLayout = new LinearLayout(p1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.addView(acquisitionBottomSheetViewIsEnabledMessage);
        LinearLayout linearLayout2 = linearLayout;
        Intrinsics.checkNotNullParameter(linearLayout2, "");
        builder.FlutterError = linearLayout2;
        int i2 = R.style.IEngagementSignalsCallbackDefault;
        Intrinsics.checkNotNullParameter(p1, "");
        Intrinsics.checkNotNullParameter(p1, "");
        builder.ColorUtils = p1;
        final SomaBottomSheetDialog<View> somaBottomSheetDialog = new SomaBottomSheetDialog<>(builder, i2, null);
        somaBottomSheetDialog.FlutterError(0.0f);
        somaBottomSheetDialog.ColorUtilsCompanion(new Function0() { // from class: br.com.xpinc.acquisition.components.bottomsheet.AcquisitionBottomSheetBuilder$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = ColorUtilsCompanion + 3;
                ColorUtils = i4 % 128;
                int i5 = i4 % 2;
                SomaBottomSheetDialog somaBottomSheetDialog2 = somaBottomSheetDialog;
                if (i5 == 0) {
                    return AcquisitionBottomSheetBuilder.ColorUtils(somaBottomSheetDialog2);
                }
                AcquisitionBottomSheetBuilder.ColorUtils(somaBottomSheetDialog2);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        });
        acquisitionBottomSheetViewIsEnabledMessage.setupViewAction(new Function0() { // from class: br.com.xpinc.acquisition.components.bottomsheet.AcquisitionBottomSheetBuilder$$ExternalSyntheticLambda2
            private static int ColorUtils = 1;
            private static int IsEnabledMessageCompanion;

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = 2 % 2;
                int i4 = IsEnabledMessageCompanion + 7;
                ColorUtils = i4 % 128;
                Object obj = null;
                if (i4 % 2 == 0) {
                    AcquisitionBottomSheetBuilder.ColorUtilsCompanion(somaBottomSheetDialog);
                    obj.hashCode();
                    throw null;
                }
                Unit unitColorUtilsCompanion = AcquisitionBottomSheetBuilder.ColorUtilsCompanion(somaBottomSheetDialog);
                int i5 = IsEnabledMessageCompanion + 119;
                ColorUtils = i5 % 128;
                if (i5 % 2 != 0) {
                    return unitColorUtilsCompanion;
                }
                obj.hashCode();
                throw null;
            }
        });
        int i3 = ColorUtils + 3;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return somaBottomSheetDialog;
    }

    private static final Unit FlutterError(SomaBottomSheetDialog somaBottomSheetDialog) {
        SomaBottomSheetDialog somaBottomSheetDialog2;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaBottomSheetDialog, "");
        if (somaBottomSheetDialog instanceof BottomSheetDialog) {
            int i2 = IsEnabledMessageCompanion + 1;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            somaBottomSheetDialog2 = somaBottomSheetDialog;
        } else {
            somaBottomSheetDialog2 = null;
        }
        if (somaBottomSheetDialog2 != null) {
            somaBottomSheetDialog2.dismiss();
        }
        Unit unit = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 65;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 89 / 0;
        }
        return unit;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/acquisition/components/bottomsheet/AcquisitionBottomSheetBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = IsEnabledMessage + 93;
        ColorUtilsCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtils(SomaBottomSheetDialog somaBottomSheetDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 57;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessage = IsEnabledMessage(somaBottomSheetDialog);
        int i4 = IsEnabledMessageCompanion + 21;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(SomaBottomSheetDialog somaBottomSheetDialog) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 87;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(somaBottomSheetDialog);
        int i4 = IsEnabledMessageCompanion + 33;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 14 / 0;
        }
        return unitFlutterError;
    }

    public static /* synthetic */ Unit IsEnabledMessageCompanion(String str, Context context) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Unit unitFlutterError = FlutterError(str, context);
        int i4 = IsEnabledMessageCompanion + 79;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unitFlutterError;
    }
}
