package br.com.xpinc.acquisition.components.riskgenius.bottomsheet;

import android.content.Context;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import br.com.xpinc.acquisition.components.R;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusBottomSheetVO;
import br.com.xpinc.acquisition.components.utils.ComponentDependencyListener;
import br.com.xpinc.acquisition.components.utils.NotifyChangeListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J*\u0010\r\u001a\u00020\u00102\u0019\u0010\u0003\u001a\u0015\u0012\t\u0012\u00070\u000f¢\u0006\u0002\b\u0014\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\r\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\t\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010!R\u0018\u0010#\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\f¢\u0006\u0006\n\u0004\b\r\u0010\""}, d2 = {"Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskGeniusBottomSheetBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "p1", "<init>", "(Landroid/content/Context;Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;)V", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;)Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskGeniusBottomSheetBuilder;", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskGeniusBottomSheetView;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;)Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskGeniusBottomSheetView;", "", "", "ColorUtilsCompanion", "(DLjava/lang/Double;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "ColorUtils", "WakelockPlusApi", "Lbr/com/xpinc/acquisition/components/utils/NotifyChangeListener;", "", "", "Ljava/util/List;", "()Ljava/util/List;", "", "FlutterError", "Z", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "Lbr/com/xpinc/acquisition/components/riskgenius/bottomsheet/AcquisitionRiskBottomSheetListener;", "ToggleMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRiskGeniusBottomSheetBuilder implements ComponentDependencyListener {
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<String> ColorUtilsCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private AcquisitionRiskGeniusBottomSheetVO IsEnabledMessage;
    private boolean FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public AcquisitionRiskBottomSheetListener ToggleMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Context ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final NotifyChangeListener IsEnabledMessageCompanion;

    public AcquisitionRiskGeniusBottomSheetBuilder(Context context, NotifyChangeListener notifyChangeListener) {
        Intrinsics.checkNotNullParameter(context, "");
        Intrinsics.checkNotNullParameter(notifyChangeListener, "");
        this.ColorUtils = context;
        this.IsEnabledMessageCompanion = notifyChangeListener;
        this.ColorUtilsCompanion = new ArrayList();
    }

    public final AcquisitionRiskGeniusBottomSheetBuilder IsEnabledMessageCompanion(AcquisitionRiskBottomSheetListener p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 33;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        this.ToggleMessage = p0;
        if (i3 != 0) {
            return this;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static final Unit IsEnabledMessage(AcquisitionRiskGeniusBottomSheetBuilder acquisitionRiskGeniusBottomSheetBuilder, AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 65;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(acquisitionRiskGeniusBottomSheetBuilder, "");
            Intrinsics.checkNotNullParameter(acquisitionRiskGeniusBottomSheetVO, "");
            AcquisitionRiskBottomSheetListener acquisitionRiskBottomSheetListener = acquisitionRiskGeniusBottomSheetBuilder.ToggleMessage;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(acquisitionRiskGeniusBottomSheetBuilder, "");
        Intrinsics.checkNotNullParameter(acquisitionRiskGeniusBottomSheetVO, "");
        AcquisitionRiskBottomSheetListener acquisitionRiskBottomSheetListener2 = acquisitionRiskGeniusBottomSheetBuilder.ToggleMessage;
        if (acquisitionRiskBottomSheetListener2 != null) {
            acquisitionRiskBottomSheetListener2.ColorUtilsCompanion(z);
        }
        acquisitionRiskGeniusBottomSheetBuilder.IsEnabledMessageCompanion.IsEnabledMessageCompanion(!z, acquisitionRiskGeniusBottomSheetVO.getUniqueId());
        Unit unit = Unit.INSTANCE;
        int i3 = ToggleMessage + 77;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unit;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[PHI: r3
      0x0023: PHI (r3v2 br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener) = 
      (r3v1 br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener)
      (r3v7 br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener)
     binds: [B:8:0x0021, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final kotlin.Unit ColorUtilsCompanion(br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder r3, boolean r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder.ToggleMessageCompanion
            int r1 = r1 + 29
            int r2 = r1 % 128
            br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder.ToggleMessage = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            if (r1 == 0) goto L1c
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener r3 = r3.ToggleMessage
            r1 = 38
            int r1 = r1 / 0
            if (r3 == 0) goto L2f
            goto L23
        L1c:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r2)
            br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskBottomSheetListener r3 = r3.ToggleMessage
            if (r3 == 0) goto L2f
        L23:
            r3.IsEnabledMessageCompanion(r4)
            int r3 = br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder.ToggleMessageCompanion
            int r3 = r3 + 75
            int r4 = r3 % 128
            br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder.ToggleMessage = r4
            int r3 = r3 % r0
        L2f:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder.ColorUtilsCompanion(br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder, boolean):kotlin.Unit");
    }

    public final AcquisitionRiskGeniusBottomSheetView IsEnabledMessage(final AcquisitionRiskGeniusBottomSheetVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionRiskGeniusBottomSheetView acquisitionRiskGeniusBottomSheetView = new AcquisitionRiskGeniusBottomSheetView(this.ColorUtils, null, 2, null);
        acquisitionRiskGeniusBottomSheetView.setLayoutParams(new CoordinatorLayout.LayoutParams(-1));
        acquisitionRiskGeniusBottomSheetView.setId(R.id.WakelockPlusApiCodec);
        this.IsEnabledMessage = p0;
        acquisitionRiskGeniusBottomSheetView.getBinding().ColorUtils.setCanOperateListener(new Function1() { // from class: br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder$$ExternalSyntheticLambda0
            private static int FlutterError = 0;
            private static int IsEnabledMessage = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = IsEnabledMessage + 41;
                FlutterError = i3 % 128;
                int i4 = i3 % 2;
                Unit unitColorUtilsCompanion = AcquisitionRiskGeniusBottomSheetBuilder.ColorUtilsCompanion(this.ColorUtils, p0, ((Boolean) obj).booleanValue());
                int i5 = FlutterError + 99;
                IsEnabledMessage = i5 % 128;
                if (i5 % 2 == 0) {
                    int i6 = 71 / 0;
                }
                return unitColorUtilsCompanion;
            }
        });
        acquisitionRiskGeniusBottomSheetView.getBinding().ColorUtils.setHasStatusOkListener(new Function1() { // from class: br.com.xpinc.acquisition.components.riskgenius.bottomsheet.AcquisitionRiskGeniusBottomSheetBuilder$$ExternalSyntheticLambda1
            private static int ColorUtils = 0;
            private static int ColorUtilsCompanion = 1;

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i2 = 2 % 2;
                int i3 = ColorUtilsCompanion + 51;
                ColorUtils = i3 % 128;
                int i4 = i3 % 2;
                Unit unitIsEnabledMessage = AcquisitionRiskGeniusBottomSheetBuilder.IsEnabledMessage(this.IsEnabledMessageCompanion, ((Boolean) obj).booleanValue());
                int i5 = ColorUtilsCompanion + 7;
                ColorUtils = i5 % 128;
                int i6 = i5 % 2;
                return unitIsEnabledMessage;
            }
        });
        IsEnabledMessageCompanion().addAll(p0.getNotifyIds());
        int i2 = ToggleMessageCompanion + 61;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRiskGeniusBottomSheetView;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void ColorUtilsCompanion(double p0, Double p1) {
        AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 97;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        if (i2 % 2 != 0) {
            this.FlutterError = true;
            acquisitionRiskGeniusBottomSheetVO = this.IsEnabledMessage;
            if (acquisitionRiskGeniusBottomSheetVO == null) {
                return;
            }
        } else {
            this.FlutterError = true;
            acquisitionRiskGeniusBottomSheetVO = this.IsEnabledMessage;
            if (acquisitionRiskGeniusBottomSheetVO == null) {
                return;
            }
        }
        int i4 = i3 + 37;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        AcquisitionRiskBottomSheetListener acquisitionRiskBottomSheetListener = this.ToggleMessage;
        if (acquisitionRiskBottomSheetListener != null) {
            acquisitionRiskBottomSheetListener.ColorUtils(p0 * (p1 != null ? p1.doubleValue() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), acquisitionRiskGeniusBottomSheetVO);
        }
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 35;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        this.FlutterError = i2 % 2 != 0;
        int i4 = i3 + 97;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 77;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit ColorUtilsCompanion(AcquisitionRiskGeniusBottomSheetBuilder acquisitionRiskGeniusBottomSheetBuilder, AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 63;
        ToggleMessage = i2 % 128;
        if (i2 % 2 != 0) {
            IsEnabledMessage(acquisitionRiskGeniusBottomSheetBuilder, acquisitionRiskGeniusBottomSheetVO, z);
            throw null;
        }
        Unit unitIsEnabledMessage = IsEnabledMessage(acquisitionRiskGeniusBottomSheetBuilder, acquisitionRiskGeniusBottomSheetVO, z);
        int i3 = ToggleMessage + 117;
        ToggleMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return unitIsEnabledMessage;
    }

    public static /* synthetic */ Unit IsEnabledMessage(AcquisitionRiskGeniusBottomSheetBuilder acquisitionRiskGeniusBottomSheetBuilder, boolean z) {
        int i = 2 % 2;
        int i2 = ToggleMessage + 69;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtilsCompanion = ColorUtilsCompanion(acquisitionRiskGeniusBottomSheetBuilder, z);
        int i4 = ToggleMessageCompanion + 117;
        ToggleMessage = i4 % 128;
        int i5 = i4 % 2;
        return unitColorUtilsCompanion;
    }
}
