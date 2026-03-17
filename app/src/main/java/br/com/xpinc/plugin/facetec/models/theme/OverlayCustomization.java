package br.com.xpinc.plugin.facetec.models.theme;

import android.content.Context;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.facetec.sdk.FaceTecOverlayCustomization;
import defpackage.ColorUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/OverlayCustomization;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/facetec/sdk/FaceTecOverlayCustomization;", "toFaceTecClass", "(Landroid/content/Context;)Lcom/facetec/sdk/FaceTecOverlayCustomization;", "", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "Ljava/lang/String;", "", "showBrandingImage", "Z"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OverlayCustomization {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private String backgroundColor = "-1";
    private boolean showBrandingImage;

    public final FaceTecOverlayCustomization toFaceTecClass(Context context) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(context, "");
        FaceTecOverlayCustomization faceTecOverlayCustomization = new FaceTecOverlayCustomization();
        ColorUtils.Companion companion = ColorUtils.INSTANCE;
        faceTecOverlayCustomization.backgroundColor = ColorUtils.Companion.FlutterError(this.backgroundColor, faceTecOverlayCustomization.backgroundColor);
        faceTecOverlayCustomization.showBrandingImage = this.showBrandingImage;
        int i2 = IsEnabledMessageCompanion + 13;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            return faceTecOverlayCustomization;
        }
        throw null;
    }
}
