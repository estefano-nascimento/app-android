package br.com.xpinc.acquisition.components.step;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.ViewGroup;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentSpacingVO;
import br.com.xpinc.acquisition.components.step.model.AcquisitionStepVO;
import br.com.xpinc.acquisition.components.utils.AcquisitionViewUiUtilsKt;
import com.xpinc.soma.stepper.models.SomaStepVO;
import com.xpinc.soma.stepper.somastep.SomaStep;
import com.xpinc.soma.utils.ContextExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\u0006\n\u0004\b\b\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/components/step/AcquisitionStepBuilder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/acquisition/components/step/model/AcquisitionStepVO;", "Lcom/xpinc/soma/stepper/somastep/SomaStep;", "ColorUtils", "(Lbr/com/xpinc/acquisition/components/step/model/AcquisitionStepVO;)Lcom/xpinc/soma/stepper/somastep/SomaStep;", "Landroid/content/Context;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionStepBuilder {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Context ColorUtilsCompanion;

    public AcquisitionStepBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.ColorUtilsCompanion = context;
    }

    public final SomaStep ColorUtils(AcquisitionStepVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        SomaStep somaStep = new SomaStep(new ContextThemeWrapper(this.ColorUtilsCompanion, p0.getData().getStatus().getTheme()), null, 0, 0, 14, null);
        SomaStepVO data = p0.getData();
        Context context = somaStep.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "");
        somaStep.setViewObject(data.copy((127 & 1) != 0 ? data.title : null, (127 & 2) != 0 ? data.description : null, (127 & 4) != 0 ? data.date : null, (127 & 8) != 0 ? data.icon : Integer.valueOf(ContextExtensionKt.IsEnabledMessageCompanion(context, p0.getIcon())), (127 & 16) != 0 ? data.status : null, (127 & 32) != 0 ? data.action : null, (127 & 64) != 0 ? data.previousStepStatus : null, (127 & 128) != 0 ? data.nextStepStatus : null));
        somaStep.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, -2));
        AcquisitionViewUiUtilsKt.IsEnabledMessageCompanion(somaStep, new AcquisitionComponentSpacingVO(0, 0, -1, -1, 3, null));
        int i2 = IsEnabledMessage + 17;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return somaStep;
    }
}
