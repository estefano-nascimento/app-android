package br.com.xpinc.acquisition.components.titlevalue;

import android.content.Context;
import br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter;
import br.com.xpinc.acquisition.commons.formatter.NumberType;
import br.com.xpinc.acquisition.components.bottomsheet.AcquisitionBottomSheetBuilderKt;
import br.com.xpinc.acquisition.components.bottomsheet.model.AcquisitionBottomSheetVO;
import br.com.xpinc.acquisition.components.model.types.AcquisitionComponentActionType;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionActionVO;
import br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView;
import br.com.xpinc.acquisition.components.titlevalue.model.AcquisitionTitleValueVO;
import br.com.xpinc.acquisition.components.utils.ComponentVisibilityListener;
import com.xpinc.soma.utils.ViewExtentionKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0007\u0010\u0013J*\u0010\u0016\u001a\u00020\u000f2\u0019\u0010\u0003\u001a\u0015\u0012\t\u0012\u00070\u0012¢\u0006\u0002\b\u0015\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0010\u0010\u001aR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\"\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0017@\u0016X\u0096\f¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u000b\u0010 R\u0016\u0010\u001e\u001a\u00020!8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\""}, d2 = {"Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentVisibilityListener;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView$Listener;", "ColorUtilsCompanion", "(Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView$Listener;)Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueBuilder;", "Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;", "Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/titlevalue/model/AcquisitionTitleValueVO;)Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView;", "", "p1", "", "FlutterError", "(Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView;Z)V", "", "(DLjava/lang/Double;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)V", "(Z)V", "Landroid/content/Context;", "Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView$Listener;", "Lbr/com/xpinc/acquisition/components/titlevalue/AcquisitionTitleValueView;", "", "", "ColorUtils", "Ljava/util/List;", "()Ljava/util/List;", "Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;", "Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionTitleValueBuilder implements ComponentVisibilityListener {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private List<String> IsEnabledMessage;
    private final Context ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public AcquisitionTitleValueView.Listener IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private CommonsNumberFormatter ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private AcquisitionTitleValueView FlutterError;

    public AcquisitionTitleValueBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
        this.IsEnabledMessage = new ArrayList();
        this.ColorUtils = new CommonsNumberFormatter(NumberType.Currency.INSTANCE, null, 0, 0, 14, null);
    }

    private static final Unit IsEnabledMessageCompanion(AcquisitionTitleValueView acquisitionTitleValueView, AcquisitionTitleValueBuilder acquisitionTitleValueBuilder, AcquisitionTitleValueVO acquisitionTitleValueVO) {
        AcquisitionComponentActionType type;
        AcquisitionActionVO action;
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 65;
        WakelockPlusApi = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionTitleValueView, "");
            Intrinsics.checkNotNullParameter(acquisitionTitleValueBuilder, "");
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionTitleValueView, "");
        Intrinsics.checkNotNullParameter(acquisitionTitleValueBuilder, "");
        if (acquisitionTitleValueVO == null || (action = acquisitionTitleValueVO.getAction()) == null) {
            int i3 = WakelockPlusApi + 17;
            WakelockPlusApiCompanion = i3 % 128;
            int i4 = i3 % 2;
            type = null;
        } else {
            int i5 = WakelockPlusApi + 65;
            WakelockPlusApiCompanion = i5 % 128;
            if (i5 % 2 == 0) {
                action.getType();
                throw null;
            }
            type = action.getType();
        }
        if (type == AcquisitionComponentActionType.BOTTOM_SHEET) {
            int i6 = WakelockPlusApi + 121;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                AcquisitionBottomSheetVO bottomSheet = acquisitionTitleValueVO.getBottomSheet();
                Context context = acquisitionTitleValueView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "");
                AcquisitionBottomSheetBuilderKt.FlutterError(bottomSheet, context);
                obj.hashCode();
                throw null;
            }
            AcquisitionBottomSheetVO bottomSheet2 = acquisitionTitleValueVO.getBottomSheet();
            Context context2 = acquisitionTitleValueView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "");
            AcquisitionBottomSheetBuilderKt.FlutterError(bottomSheet2, context2);
        } else {
            AcquisitionTitleValueView.Listener listener = acquisitionTitleValueBuilder.IsEnabledMessageCompanion;
            if (listener != null) {
                int i7 = WakelockPlusApiCompanion + 25;
                WakelockPlusApi = i7 % 128;
                int i8 = i7 % 2;
                listener.IsEnabledMessageCompanion(acquisitionTitleValueVO);
            }
        }
        return Unit.INSTANCE;
    }

    public final AcquisitionTitleValueView IsEnabledMessageCompanion(AcquisitionTitleValueVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        final AcquisitionTitleValueView acquisitionTitleValueView = new AcquisitionTitleValueView(this.ColorUtilsCompanion, null, 0, p0.getStyles().getTheme(), 6, null);
        IsEnabledMessageCompanion().addAll(p0.getNotifyIds());
        acquisitionTitleValueView.setViewObject(p0);
        String rightIcon = p0.getRightIcon();
        if (rightIcon.length() <= 0) {
            int i2 = WakelockPlusApiCompanion;
            int i3 = i2 + 29;
            WakelockPlusApi = i3 % 128;
            if (i3 % 2 != 0) {
                throw null;
            }
            int i4 = i2 + 65;
            WakelockPlusApi = i4 % 128;
            int i5 = i4 % 2;
            rightIcon = null;
        }
        if (rightIcon != null) {
            acquisitionTitleValueView.setRightIcon(rightIcon, new Function1() { // from class: br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder$$ExternalSyntheticLambda0
                private static int ColorUtils = 1;
                private static int FlutterError;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    int i6 = 2 % 2;
                    int i7 = ColorUtils + 15;
                    FlutterError = i7 % 128;
                    int i8 = i7 % 2;
                    AcquisitionTitleValueView acquisitionTitleValueView2 = acquisitionTitleValueView;
                    if (i8 == 0) {
                        return AcquisitionTitleValueBuilder.IsEnabledMessage(acquisitionTitleValueView2, this, (AcquisitionTitleValueVO) obj);
                    }
                    Unit unitIsEnabledMessage = AcquisitionTitleValueBuilder.IsEnabledMessage(acquisitionTitleValueView2, this, (AcquisitionTitleValueVO) obj);
                    int i9 = 82 / 0;
                    return unitIsEnabledMessage;
                }
            });
        }
        FlutterError(acquisitionTitleValueView, p0.isHidden());
        this.FlutterError = acquisitionTitleValueView;
        Intrinsics.checkNotNull(acquisitionTitleValueView, "");
        return acquisitionTitleValueView;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
    
        com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r3);
        r3 = br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApi + 23;
        br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApiCompanion = r3 % 128;
        r3 = r3 % 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0014, code lost:
    
        if (r4 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r4 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void FlutterError(br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView r3, boolean r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApiCompanion
            int r1 = r1 + 17
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApi = r2
            int r1 = r1 % r0
            android.view.View r3 = (android.view.View) r3
            if (r1 == 0) goto L17
            r1 = 68
            int r1 = r1 / 0
            if (r4 == 0) goto L1d
            goto L19
        L17:
            if (r4 == 0) goto L1d
        L19:
            com.xpinc.soma.utils.ViewExtentionKt.IsEnabledMessageCompanion(r3)
            return
        L1d:
            com.xpinc.soma.utils.ViewExtentionKt.FlutterError(r3)
            int r3 = br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApi
            int r3 = r3 + 23
            int r4 = r3 % 128
            br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApiCompanion = r4
            int r3 = r3 % r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.FlutterError(br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[PHI: r2
      0x001e: PHI (r2v4 br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter) = 
      (r2v3 br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter)
      (r2v7 br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter)
     binds: [B:10:0x001c, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[PHI: r2
      0x0023: PHI (r2v6 br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter) = 
      (r2v3 br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter)
      (r2v7 br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter)
     binds: [B:10:0x001c, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(double r6, java.lang.Double r8) {
        /*
            r5 = this;
            r0 = 2
            int r1 = r0 % r0
            br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueView r1 = r5.FlutterError
            if (r1 == 0) goto L36
            int r2 = br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApi
            r3 = 11
            int r2 = r2 + r3
            int r4 = r2 % 128
            br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApiCompanion = r4
            int r2 = r2 % r0
            if (r2 != 0) goto L1a
            br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter r2 = r5.ColorUtils
            int r3 = r3 / 0
            if (r8 == 0) goto L23
            goto L1e
        L1a:
            br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter r2 = r5.ColorUtils
            if (r8 == 0) goto L23
        L1e:
            double r3 = r8.doubleValue()
            goto L25
        L23:
            r3 = 0
        L25:
            double r3 = r3 * r6
            java.lang.String r6 = br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter.ColorUtils(r2, r3)
            r1.setTextValue(r6)
            int r6 = br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApiCompanion
            int r6 = r6 + 3
            int r7 = r6 % 128
            br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.WakelockPlusApi = r7
            int r6 = r6 % r0
        L36:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.titlevalue.AcquisitionTitleValueBuilder.ColorUtilsCompanion(double, java.lang.Double):void");
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentVisibilityListener
    public final void IsEnabledMessage(boolean p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 9;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        if (p0) {
            AcquisitionTitleValueView acquisitionTitleValueView = this.FlutterError;
            if (acquisitionTitleValueView != null) {
                int i5 = i2 + 73;
                WakelockPlusApi = i5 % 128;
                int i6 = i5 % 2;
                ViewExtentionKt.FlutterError(acquisitionTitleValueView);
                return;
            }
            return;
        }
        AcquisitionTitleValueView acquisitionTitleValueView2 = this.FlutterError;
        if (acquisitionTitleValueView2 != null) {
            ViewExtentionKt.IsEnabledMessageCompanion(acquisitionTitleValueView2);
            int i7 = WakelockPlusApiCompanion + 9;
            WakelockPlusApi = i7 % 128;
            int i8 = i7 % 2;
        }
    }

    public final AcquisitionTitleValueBuilder ColorUtilsCompanion(AcquisitionTitleValueView.Listener p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 105;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        this.IsEnabledMessageCompanion = p0;
        int i5 = i3 + 77;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return this;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 85;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion;
        int i3 = i2 + 45;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.IsEnabledMessage;
        int i5 = i2 + 37;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit IsEnabledMessage(AcquisitionTitleValueView acquisitionTitleValueView, AcquisitionTitleValueBuilder acquisitionTitleValueBuilder, AcquisitionTitleValueVO acquisitionTitleValueVO) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        WakelockPlusApiCompanion = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion(acquisitionTitleValueView, acquisitionTitleValueBuilder, acquisitionTitleValueVO);
            obj.hashCode();
            throw null;
        }
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(acquisitionTitleValueView, acquisitionTitleValueBuilder, acquisitionTitleValueVO);
        int i3 = WakelockPlusApi + 13;
        WakelockPlusApiCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unitIsEnabledMessageCompanion;
        }
        obj.hashCode();
        throw null;
    }
}
