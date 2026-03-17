package br.com.xpinc.acquisition.components.riskgenius.summary;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\t\u001a\u00020\b8\u0001@\u0001X\u0080.¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/acquisition/components/riskgenius/summary/AcquisitionRiskGeniusSummaryView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "data", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "getData$components_release", "()Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "setData$components_release", "(Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRiskGeniusSummaryView extends FrameLayout {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    public AcquisitionRiskGeniusWidgetVO data;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AcquisitionRiskGeniusSummaryView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            int i2 = IsEnabledMessage + 73;
            FlutterError = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            int i3 = 2 % 2;
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AcquisitionRiskGeniusSummaryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "");
        setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
    }

    public final AcquisitionRiskGeniusWidgetVO getData$components_release() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO = this.data;
        if (acquisitionRiskGeniusWidgetVO == null) {
            Intrinsics.throwUninitializedPropertyAccessException("");
            return null;
        }
        int i5 = i3 + 95;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return acquisitionRiskGeniusWidgetVO;
        }
        throw null;
    }

    public final void setData$components_release(AcquisitionRiskGeniusWidgetVO acquisitionRiskGeniusWidgetVO) {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        Intrinsics.checkNotNullParameter(acquisitionRiskGeniusWidgetVO, "");
        this.data = acquisitionRiskGeniusWidgetVO;
        if (i3 == 0) {
            throw null;
        }
        int i4 = IsEnabledMessage + 115;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AcquisitionRiskGeniusSummaryView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "");
    }
}
