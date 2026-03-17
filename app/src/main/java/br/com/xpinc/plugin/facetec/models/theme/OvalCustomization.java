package br.com.xpinc.plugin.facetec.models.theme;

import com.facetec.sdk.FaceTecOvalCustomization;
import defpackage.ColorUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\tR\u0016\u0010\u0010\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\r"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/OvalCustomization;", "", "<init>", "()V", "Lcom/facetec/sdk/FaceTecOvalCustomization;", "toFaceTecClass", "()Lcom/facetec/sdk/FaceTecOvalCustomization;", "", "progressColor1", "Ljava/lang/String;", "progressColor2", "", "progressRadialOffset", "I", "progressStrokeWidth", "strokeColor", "strokeWidth"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OvalCustomization {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private int strokeWidth = -1;
    private String strokeColor = "#417FB2";
    private int progressStrokeWidth = -1;
    private String progressColor1 = "#B3417FB2";
    private String progressColor2 = "#B3417FB2";
    private int progressRadialOffset = -1;

    public final FaceTecOvalCustomization toFaceTecClass() {
        int i = 2 % 2;
        FaceTecOvalCustomization faceTecOvalCustomization = new FaceTecOvalCustomization();
        faceTecOvalCustomization.strokeWidth = this.strokeWidth;
        ColorUtils.Companion companion = ColorUtils.INSTANCE;
        faceTecOvalCustomization.strokeColor = ColorUtils.Companion.FlutterError(this.strokeColor, faceTecOvalCustomization.strokeColor);
        faceTecOvalCustomization.progressStrokeWidth = this.progressStrokeWidth;
        ColorUtils.Companion companion2 = ColorUtils.INSTANCE;
        faceTecOvalCustomization.progressColor1 = ColorUtils.Companion.FlutterError(this.progressColor1, faceTecOvalCustomization.progressColor1);
        ColorUtils.Companion companion3 = ColorUtils.INSTANCE;
        faceTecOvalCustomization.progressColor2 = ColorUtils.Companion.FlutterError(this.progressColor2, faceTecOvalCustomization.progressColor2);
        faceTecOvalCustomization.progressRadialOffset = this.progressRadialOffset;
        int i2 = ColorUtils + 17;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return faceTecOvalCustomization;
    }
}
