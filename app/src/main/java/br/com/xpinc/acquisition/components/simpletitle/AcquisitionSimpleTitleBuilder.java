package br.com.xpinc.acquisition.components.simpletitle;

import android.content.Context;
import br.com.xpinc.acquisition.components.bottomsheet.AcquisitionBottomSheetBuilderKt;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.simpletitle.AcquisitionSimpleTitleView;
import br.com.xpinc.acquisition.components.simpletitle.model.AcquisitionSimpleTitleVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleBuilder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView$Listener;", "FlutterError", "(Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView$Listener;)Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleBuilder;", "Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;", "Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView;", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/simpletitle/model/AcquisitionSimpleTitleVO;)Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView;", "IsEnabledMessageCompanion", "Landroid/content/Context;", "IsEnabledMessage", "Lbr/com/xpinc/acquisition/components/simpletitle/AcquisitionSimpleTitleView$Listener;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionSimpleTitleBuilder {
    private static int ColorUtils = 1;
    private static int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public AcquisitionSimpleTitleView.Listener FlutterError;
    private final Context IsEnabledMessageCompanion;

    public AcquisitionSimpleTitleBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }

    public final AcquisitionSimpleTitleBuilder FlutterError(AcquisitionSimpleTitleView.Listener p0) {
        int i = 2 % 2;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        this.FlutterError = p0;
        if (i3 == 0) {
            return this;
        }
        throw null;
    }

    public final AcquisitionSimpleTitleView ColorUtils(AcquisitionSimpleTitleVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final AcquisitionSimpleTitleView acquisitionSimpleTitleView = new AcquisitionSimpleTitleView(this.IsEnabledMessageCompanion, null, p0.getStyles().getTheme(), 2, null);
        acquisitionSimpleTitleView.setViewObject(p0);
        String rightIcon = p0.getRightIcon();
        if (rightIcon.length() <= 0) {
            int i2 = ColorUtils + 63;
            int i3 = i2 % 128;
            FlutterError = i3;
            int i4 = i2 % 2;
            int i5 = i3 + 123;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            rightIcon = null;
        }
        if (rightIcon != null) {
            acquisitionSimpleTitleView.setRightIcon(rightIcon, new Function1() { // from class: br.com.xpinc.acquisition.components.simpletitle.AcquisitionSimpleTitleBuilder$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i7 = 2 % 2;
                    int i8 = IsEnabledMessage + 27;
                    ColorUtils = i8 % 128;
                    int i9 = i8 % 2;
                    AcquisitionSimpleTitleView acquisitionSimpleTitleView2 = acquisitionSimpleTitleView;
                    if (i9 != 0) {
                        return AcquisitionSimpleTitleBuilder.IsEnabledMessage(acquisitionSimpleTitleView2, this, (AcquisitionSimpleTitleVO) obj);
                    }
                    AcquisitionSimpleTitleBuilder.IsEnabledMessage(acquisitionSimpleTitleView2, this, (AcquisitionSimpleTitleVO) obj);
                    throw null;
                }
            });
            int i7 = ColorUtils + 85;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
        }
        return acquisitionSimpleTitleView;
    }

    private static final Unit IsEnabledMessageCompanion(AcquisitionSimpleTitleView acquisitionSimpleTitleView, AcquisitionSimpleTitleBuilder acquisitionSimpleTitleBuilder, AcquisitionSimpleTitleVO acquisitionSimpleTitleVO) {
        AcquisitionComponentActionType type;
        AcquisitionActionVO action;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(acquisitionSimpleTitleView, "");
        Intrinsics.checkNotNullParameter(acquisitionSimpleTitleBuilder, "");
        Object obj = null;
        if (acquisitionSimpleTitleVO == null || (action = acquisitionSimpleTitleVO.getAction()) == null) {
            type = null;
        } else {
            int i2 = ColorUtils + 123;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                type = action.getType();
                int i3 = 51 / 0;
            } else {
                type = action.getType();
            }
        }
        if (type == AcquisitionComponentActionType.BOTTOM_SHEET) {
            AcquisitionBottomSheetVO bottomSheet = acquisitionSimpleTitleVO.getBottomSheet();
            Context context = acquisitionSimpleTitleView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "");
            AcquisitionBottomSheetBuilderKt.FlutterError(bottomSheet, context);
        } else {
            AcquisitionSimpleTitleView.Listener listener = acquisitionSimpleTitleBuilder.FlutterError;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = FlutterError + 111;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(AcquisitionSimpleTitleView acquisitionSimpleTitleView, AcquisitionSimpleTitleBuilder acquisitionSimpleTitleBuilder, AcquisitionSimpleTitleVO acquisitionSimpleTitleVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 123;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionSimpleTitleView, acquisitionSimpleTitleBuilder, acquisitionSimpleTitleVO);
        int i4 = ColorUtils + 109;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unitIsEnabledMessageCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
