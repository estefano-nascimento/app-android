package br.com.xpinc.acquisition.components.welcomeinfo;

import android.content.Context;
import br.com.xpinc.acquisition.components.welcomeinfo.model.AcquisitionWelcomeInfoVO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b"}, d2 = {"Lbr/com/xpinc/acquisition/components/welcomeinfo/AcquisitionWelcomeInfoBuilder;", "", "Landroid/content/Context;", "p0", "<init>", "(Landroid/content/Context;)V", "Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;", "Lbr/com/xpinc/acquisition/components/welcomeinfo/AcquisitionWelcomeInfoView;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/components/welcomeinfo/model/AcquisitionWelcomeInfoVO;)Lbr/com/xpinc/acquisition/components/welcomeinfo/AcquisitionWelcomeInfoView;", "ColorUtils", "Landroid/content/Context;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AcquisitionWelcomeInfoBuilder {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Context IsEnabledMessageCompanion;

    public AcquisitionWelcomeInfoBuilder(Context context) {
        Intrinsics.checkNotNullParameter(context, "");
        this.IsEnabledMessageCompanion = context;
    }

    public final AcquisitionWelcomeInfoView IsEnabledMessage(AcquisitionWelcomeInfoVO p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        AcquisitionWelcomeInfoView acquisitionWelcomeInfoView = new AcquisitionWelcomeInfoView(this.IsEnabledMessageCompanion, null, 2, null);
        acquisitionWelcomeInfoView.setViewObject(p0);
        int i2 = FlutterError + 93;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return acquisitionWelcomeInfoView;
        }
        throw null;
    }
}
