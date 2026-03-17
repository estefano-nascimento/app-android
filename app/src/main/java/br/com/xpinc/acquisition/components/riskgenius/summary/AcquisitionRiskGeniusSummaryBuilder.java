package br.com.xpinc.acquisition.components.riskgenius.summary;

import android.content.Context;
import br.com.xpinc.acquisition.components.riskgenius.model.AcquisitionRiskGeniusWidgetVO;
import br.com.xpinc.acquisition.components.utils.ComponentDependencyListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0011\u001a\u00020\f2\u0019\u0010\u0003\u001a\u0015\u0012\t\u0012\u00070\n¢\u0006\u0002\b\u0010\u0012\u0004\u0012\u00020\f\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0013R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\b\u0010\u0019R\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0083.¢\u0006\u0006\n\u0004\b\u0011\u0010\u001a"}, d2 = {"Lbr/com/xpinc/acquisition/components/riskgenius/summary/AcquisitionRiskGeniusSummaryBuilder;", "Lbr/com/xpinc/acquisition/components/utils/ComponentDependencyListener;", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;", "Lbr/com/xpinc/acquisition/components/riskgenius/summary/AcquisitionRiskGeniusSummaryView;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusWidgetVO;)Lbr/com/xpinc/acquisition/components/riskgenius/summary/AcquisitionRiskGeniusSummaryView;", "", "p1", "", "ColorUtilsCompanion", "(DLjava/lang/Double;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "IsEnabledMessage", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/content/Context;", "FlutterError", "", "", "ColorUtils", "Ljava/util/List;", "()Ljava/util/List;", "Lbr/com/xpinc/acquisition/components/riskgenius/summary/AcquisitionRiskGeniusSummaryView;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionRiskGeniusSummaryBuilder implements ComponentDependencyListener {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final List<String> IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Context FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private AcquisitionRiskGeniusSummaryView ColorUtilsCompanion;

    public AcquisitionRiskGeniusSummaryBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.FlutterError = context;
        this.IsEnabledMessage = new ArrayList();
    }

    public final AcquisitionRiskGeniusSummaryView IsEnabledMessageCompanion(AcquisitionRiskGeniusWidgetVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionRiskGeniusSummaryView acquisitionRiskGeniusSummaryView = new AcquisitionRiskGeniusSummaryView(this.FlutterError, null, 2, null);
        acquisitionRiskGeniusSummaryView.setId(p0.hashCode());
        acquisitionRiskGeniusSummaryView.setData$components_release(p0);
        this.ColorUtilsCompanion = acquisitionRiskGeniusSummaryView;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRiskGeniusSummaryView;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void ColorUtilsCompanion(double p0, Double p1) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 39;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final void IsEnabledMessage(Function1<? super Double, Unit> p0) {
        int i = 2 % 2;
        int i2 = FlutterError + 117;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
    }

    @Override // br.com.xpinc.acquisition.components.utils.ComponentDependencyListener
    public final List<String> IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = FlutterError + 3;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        List<String> list = this.IsEnabledMessage;
        int i5 = i3 + 113;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }
}
