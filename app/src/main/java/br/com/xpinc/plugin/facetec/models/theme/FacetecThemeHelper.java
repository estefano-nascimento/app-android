package br.com.xpinc.plugin.facetec.models.theme;

import android.content.Context;
import com.facetec.sdk.FaceTecCustomization;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/FacetecThemeHelper;", "", "<init>", "()V", "Landroid/content/Context;", "p0", "Lbr/com/xpinc/plugin/facetec/models/theme/FacetecTheme;", "p1", "Lcom/facetec/sdk/FaceTecCustomization;", "IsEnabledMessage", "(Landroid/content/Context;Lbr/com/xpinc/plugin/facetec/models/theme/FacetecTheme;)Lcom/facetec/sdk/FaceTecCustomization;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FacetecThemeHelper {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;

    public static FaceTecCustomization IsEnabledMessage(Context p0, FacetecTheme p1) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        FaceTecCustomization faceTecCustomization = new FaceTecCustomization();
        faceTecCustomization.setFrameCustomization(p1.getFrameCustomization().toFaceTecClass());
        faceTecCustomization.setCancelButtonCustomization(p1.getCancelButtonCustomization().toFaceTecClass());
        faceTecCustomization.setFeedbackCustomization(p1.getFeedbackCustomization().toFaceTecClass());
        faceTecCustomization.setGuidanceCustomization(p1.getGuidanceCustomization().toFaceTecClass());
        faceTecCustomization.setIdScanCustomization(p1.getIdScanCustomization().toFaceTecClass());
        faceTecCustomization.setOvalCustomization(p1.getOvalCustomization().toFaceTecClass());
        faceTecCustomization.setOverlayCustomization(p1.getOverlayCustomization().toFaceTecClass(p0));
        faceTecCustomization.setResultScreenCustomization(p1.getResultScreenCustomization().toFaceTecClass());
        faceTecCustomization.securityWatermarkImage = p1.getSecurityWatermarkImage();
        int i2 = ColorUtils + 91;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return faceTecCustomization;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
