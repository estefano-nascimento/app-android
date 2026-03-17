package br.com.xpinc.plugin.facetec.models.theme;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.facetec.sdk.FaceTecFrameCustomization;
import defpackage.ColorUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\rR\u0016\u0010\u000f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\r"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/FrameCustomization;", "", "<init>", "()V", "Lcom/facetec/sdk/FaceTecFrameCustomization;", "toFaceTecClass", "()Lcom/facetec/sdk/FaceTecFrameCustomization;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Ljava/lang/String;", "borderColor", "", "borderWidth", "I", "cornerRadius", "elevation"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class FrameCustomization {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private int elevation;
    private int borderWidth = -1;
    private int cornerRadius = -1;
    private String borderColor = "#417FB2";
    private String backgroundColor = "-1";

    public final FaceTecFrameCustomization toFaceTecClass() {
        int i = 2 % 2;
        FaceTecFrameCustomization faceTecFrameCustomization = new FaceTecFrameCustomization();
        faceTecFrameCustomization.cornerRadius = this.cornerRadius;
        faceTecFrameCustomization.borderWidth = this.borderWidth;
        faceTecFrameCustomization.elevation = this.elevation;
        ColorUtils.Companion companion = ColorUtils.INSTANCE;
        faceTecFrameCustomization.backgroundColor = ColorUtils.Companion.FlutterError(this.backgroundColor, faceTecFrameCustomization.backgroundColor);
        ColorUtils.Companion companion2 = ColorUtils.INSTANCE;
        faceTecFrameCustomization.borderColor = ColorUtils.Companion.FlutterError(this.borderColor, faceTecFrameCustomization.borderColor);
        int i2 = ColorUtils + 121;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return faceTecFrameCustomization;
        }
        throw null;
    }
}
