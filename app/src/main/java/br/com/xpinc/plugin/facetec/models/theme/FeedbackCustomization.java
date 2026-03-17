package br.com.xpinc.plugin.facetec.models.theme;

import com.facetec.sdk.FaceTecFeedbackCustomization;
import defpackage.ColorUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\t"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/FeedbackCustomization;", "", "<init>", "()V", "Lcom/facetec/sdk/FaceTecFeedbackCustomization;", "toFaceTecClass", "()Lcom/facetec/sdk/FaceTecFeedbackCustomization;", "", "backgroundColors", "Ljava/lang/String;", "", "cornerRadius", "I", "elevation", "", "enablePulsatingText", "Z", "textColor"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FeedbackCustomization {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private int cornerRadius = -1;
    private String backgroundColors = "#417FB2";
    private String textColor = "-1";
    private boolean enablePulsatingText = true;
    private int elevation = 10;

    public final FaceTecFeedbackCustomization toFaceTecClass() {
        int i = 2 % 2;
        FaceTecFeedbackCustomization faceTecFeedbackCustomization = new FaceTecFeedbackCustomization();
        faceTecFeedbackCustomization.cornerRadius = this.cornerRadius;
        ColorUtils.Companion companion = ColorUtils.INSTANCE;
        faceTecFeedbackCustomization.backgroundColors = ColorUtils.Companion.FlutterError(this.backgroundColors, faceTecFeedbackCustomization.backgroundColors);
        ColorUtils.Companion companion2 = ColorUtils.INSTANCE;
        faceTecFeedbackCustomization.textColor = ColorUtils.Companion.FlutterError(this.textColor, faceTecFeedbackCustomization.textColor);
        faceTecFeedbackCustomization.enablePulsatingText = this.enablePulsatingText;
        faceTecFeedbackCustomization.elevation = this.elevation;
        int i2 = IsEnabledMessageCompanion + 125;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return faceTecFeedbackCustomization;
    }
}
