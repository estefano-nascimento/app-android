package br.com.xpinc.plugin.facetec.models.theme;

import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/CancelButtonCustomization;", "", "<init>", "()V", "Lcom/facetec/sdk/FaceTecCancelButtonCustomization;", "toFaceTecClass", "()Lcom/facetec/sdk/FaceTecCancelButtonCustomization;", "", "customImage", "I", "Lcom/facetec/sdk/FaceTecCancelButtonCustomization$ButtonLocation;", FirebaseAnalytics.Param.LOCATION, "Lcom/facetec/sdk/FaceTecCancelButtonCustomization$ButtonLocation;"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CancelButtonCustomization {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private int customImage;
    private FaceTecCancelButtonCustomization.ButtonLocation location = FaceTecCancelButtonCustomization.ButtonLocation.TOP_LEFT;

    public final FaceTecCancelButtonCustomization toFaceTecClass() {
        int i = 2 % 2;
        FaceTecCancelButtonCustomization faceTecCancelButtonCustomization = new FaceTecCancelButtonCustomization();
        faceTecCancelButtonCustomization.customImage = this.customImage;
        faceTecCancelButtonCustomization.setLocation(this.location);
        int i2 = IsEnabledMessage + 99;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return faceTecCancelButtonCustomization;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
