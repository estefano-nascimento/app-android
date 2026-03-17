package br.com.xpinc.plugin.facetec.models.theme;

import com.facetec.sdk.FaceTecSecurityWatermarkImage;
import com.squareup.moshi.JsonClass;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@JsonClass(generateAdapter = true)
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b&\u0010'Jl\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÆ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b,\u0010-J\u0010\u0010/\u001a\u00020.HÖ\u0001¢\u0006\u0004\b/\u00100J\u0010\u00102\u001a\u000201HÖ\u0001¢\u0006\u0004\b2\u00103R\u0017\u0010\u0005\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010\u0019R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010<\u001a\u0004\b=\u0010\u001fR\u001a\u0010\r\u001a\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010>\u001a\u0004\b?\u0010!R\u001a\u0010\u000f\u001a\u00020\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010@\u001a\u0004\bA\u0010#R\u001a\u0010\u0011\u001a\u00020\u00108\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010B\u001a\u0004\bC\u0010%R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010D\u001a\u0004\bE\u0010'"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/FacetecTheme;", "", "Lbr/com/xpinc/plugin/facetec/models/theme/FrameCustomization;", "frameCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/CancelButtonCustomization;", "cancelButtonCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/FeedbackCustomization;", "feedbackCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/GuidanceCustomization;", "guidanceCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/IDScanCustomization;", "idScanCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/OvalCustomization;", "ovalCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/OverlayCustomization;", "overlayCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/ResultScreenCustomization;", "resultScreenCustomization", "Lcom/facetec/sdk/FaceTecSecurityWatermarkImage;", "securityWatermarkImage", "<init>", "(Lbr/com/xpinc/plugin/facetec/models/theme/FrameCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/CancelButtonCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/FeedbackCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/GuidanceCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/IDScanCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/OvalCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/OverlayCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/ResultScreenCustomization;Lcom/facetec/sdk/FaceTecSecurityWatermarkImage;)V", "component1", "()Lbr/com/xpinc/plugin/facetec/models/theme/FrameCustomization;", "component2", "()Lbr/com/xpinc/plugin/facetec/models/theme/CancelButtonCustomization;", "component3", "()Lbr/com/xpinc/plugin/facetec/models/theme/FeedbackCustomization;", "component4", "()Lbr/com/xpinc/plugin/facetec/models/theme/GuidanceCustomization;", "component5", "()Lbr/com/xpinc/plugin/facetec/models/theme/IDScanCustomization;", "component6", "()Lbr/com/xpinc/plugin/facetec/models/theme/OvalCustomization;", "component7", "()Lbr/com/xpinc/plugin/facetec/models/theme/OverlayCustomization;", "component8", "()Lbr/com/xpinc/plugin/facetec/models/theme/ResultScreenCustomization;", "component9", "()Lcom/facetec/sdk/FaceTecSecurityWatermarkImage;", "copy", "(Lbr/com/xpinc/plugin/facetec/models/theme/FrameCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/CancelButtonCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/FeedbackCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/GuidanceCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/IDScanCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/OvalCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/OverlayCustomization;Lbr/com/xpinc/plugin/facetec/models/theme/ResultScreenCustomization;Lcom/facetec/sdk/FaceTecSecurityWatermarkImage;)Lbr/com/xpinc/plugin/facetec/models/theme/FacetecTheme;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xpinc/plugin/facetec/models/theme/CancelButtonCustomization;", "getCancelButtonCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/FeedbackCustomization;", "getFeedbackCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/FrameCustomization;", "getFrameCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/GuidanceCustomization;", "getGuidanceCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/IDScanCustomization;", "getIdScanCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/OvalCustomization;", "getOvalCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/OverlayCustomization;", "getOverlayCustomization", "Lbr/com/xpinc/plugin/facetec/models/theme/ResultScreenCustomization;", "getResultScreenCustomization", "Lcom/facetec/sdk/FaceTecSecurityWatermarkImage;", "getSecurityWatermarkImage"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class FacetecTheme {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final CancelButtonCustomization cancelButtonCustomization;
    private final FeedbackCustomization feedbackCustomization;
    private final FrameCustomization frameCustomization;
    private final GuidanceCustomization guidanceCustomization;
    private final IDScanCustomization idScanCustomization;
    private final OvalCustomization ovalCustomization;
    private final OverlayCustomization overlayCustomization;
    private final ResultScreenCustomization resultScreenCustomization;
    private final FaceTecSecurityWatermarkImage securityWatermarkImage;

    public FacetecTheme(FrameCustomization frameCustomization, CancelButtonCustomization cancelButtonCustomization, FeedbackCustomization feedbackCustomization, GuidanceCustomization guidanceCustomization, IDScanCustomization iDScanCustomization, OvalCustomization ovalCustomization, OverlayCustomization overlayCustomization, ResultScreenCustomization resultScreenCustomization, FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage) {
        Intrinsics.checkNotNullParameter(frameCustomization, "");
        Intrinsics.checkNotNullParameter(cancelButtonCustomization, "");
        Intrinsics.checkNotNullParameter(feedbackCustomization, "");
        Intrinsics.checkNotNullParameter(guidanceCustomization, "");
        Intrinsics.checkNotNullParameter(iDScanCustomization, "");
        Intrinsics.checkNotNullParameter(ovalCustomization, "");
        Intrinsics.checkNotNullParameter(overlayCustomization, "");
        Intrinsics.checkNotNullParameter(resultScreenCustomization, "");
        this.frameCustomization = frameCustomization;
        this.cancelButtonCustomization = cancelButtonCustomization;
        this.feedbackCustomization = feedbackCustomization;
        this.guidanceCustomization = guidanceCustomization;
        this.idScanCustomization = iDScanCustomization;
        this.ovalCustomization = ovalCustomization;
        this.overlayCustomization = overlayCustomization;
        this.resultScreenCustomization = resultScreenCustomization;
        this.securityWatermarkImage = faceTecSecurityWatermarkImage;
    }

    public /* synthetic */ FacetecTheme(FrameCustomization frameCustomization, CancelButtonCustomization cancelButtonCustomization, FeedbackCustomization feedbackCustomization, GuidanceCustomization guidanceCustomization, IDScanCustomization iDScanCustomization, OvalCustomization ovalCustomization, OverlayCustomization overlayCustomization, ResultScreenCustomization resultScreenCustomization, FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage, int i, DefaultConstructorMarker defaultConstructorMarker) {
        GuidanceCustomization guidanceCustomization2;
        IDScanCustomization iDScanCustomization2;
        OverlayCustomization overlayCustomization2;
        FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage2;
        FrameCustomization frameCustomization2 = (i & 1) != 0 ? new FrameCustomization() : frameCustomization;
        CancelButtonCustomization cancelButtonCustomization2 = (i & 2) != 0 ? new CancelButtonCustomization() : cancelButtonCustomization;
        FeedbackCustomization feedbackCustomization2 = (i & 4) != 0 ? new FeedbackCustomization() : feedbackCustomization;
        if ((i & 8) != 0) {
            guidanceCustomization2 = new GuidanceCustomization();
            int i2 = ColorUtils + 105;
            FlutterError = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
        } else {
            guidanceCustomization2 = guidanceCustomization;
        }
        if ((i & 16) != 0) {
            iDScanCustomization2 = new IDScanCustomization();
            int i4 = FlutterError + 33;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
        } else {
            iDScanCustomization2 = iDScanCustomization;
        }
        OvalCustomization ovalCustomization2 = (i & 32) != 0 ? new OvalCustomization() : ovalCustomization;
        if ((i & 64) != 0) {
            overlayCustomization2 = new OverlayCustomization();
            int i6 = FlutterError + 33;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
        } else {
            overlayCustomization2 = overlayCustomization;
        }
        ResultScreenCustomization resultScreenCustomization2 = (i & 128) != 0 ? new ResultScreenCustomization() : resultScreenCustomization;
        if ((i & 256) != 0) {
            int i9 = 2 % 2;
            faceTecSecurityWatermarkImage2 = null;
        } else {
            faceTecSecurityWatermarkImage2 = faceTecSecurityWatermarkImage;
        }
        this(frameCustomization2, cancelButtonCustomization2, feedbackCustomization2, guidanceCustomization2, iDScanCustomization2, ovalCustomization2, overlayCustomization2, resultScreenCustomization2, faceTecSecurityWatermarkImage2);
    }

    public final String toString() {
        int i = 2 % 2;
        FrameCustomization frameCustomization = this.frameCustomization;
        CancelButtonCustomization cancelButtonCustomization = this.cancelButtonCustomization;
        FeedbackCustomization feedbackCustomization = this.feedbackCustomization;
        GuidanceCustomization guidanceCustomization = this.guidanceCustomization;
        IDScanCustomization iDScanCustomization = this.idScanCustomization;
        OvalCustomization ovalCustomization = this.ovalCustomization;
        OverlayCustomization overlayCustomization = this.overlayCustomization;
        ResultScreenCustomization resultScreenCustomization = this.resultScreenCustomization;
        FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage = this.securityWatermarkImage;
        StringBuilder sb = new StringBuilder("FacetecTheme(frameCustomization=");
        sb.append(frameCustomization);
        sb.append(", cancelButtonCustomization=");
        sb.append(cancelButtonCustomization);
        sb.append(", feedbackCustomization=");
        sb.append(feedbackCustomization);
        sb.append(", guidanceCustomization=");
        sb.append(guidanceCustomization);
        sb.append(", idScanCustomization=");
        sb.append(iDScanCustomization);
        sb.append(", ovalCustomization=");
        sb.append(ovalCustomization);
        sb.append(", overlayCustomization=");
        sb.append(overlayCustomization);
        sb.append(", resultScreenCustomization=");
        sb.append(resultScreenCustomization);
        sb.append(", securityWatermarkImage=");
        sb.append(faceTecSecurityWatermarkImage);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 43;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.frameCustomization.hashCode();
        int iHashCode3 = this.cancelButtonCustomization.hashCode();
        int iHashCode4 = this.feedbackCustomization.hashCode();
        int iHashCode5 = this.guidanceCustomization.hashCode();
        int iHashCode6 = this.idScanCustomization.hashCode();
        int iHashCode7 = this.ovalCustomization.hashCode();
        int iHashCode8 = this.overlayCustomization.hashCode();
        int iHashCode9 = this.resultScreenCustomization.hashCode();
        FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage = this.securityWatermarkImage;
        if (faceTecSecurityWatermarkImage == null) {
            int i4 = FlutterError + 49;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            iHashCode = 0;
        } else {
            iHashCode = faceTecSecurityWatermarkImage.hashCode();
        }
        int i6 = (((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode;
        int i7 = ColorUtils + 63;
        FlutterError = i7 % 128;
        int i8 = i7 % 2;
        return i6;
    }

    public final FaceTecSecurityWatermarkImage getSecurityWatermarkImage() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 39;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage = this.securityWatermarkImage;
        int i5 = i2 + 43;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return faceTecSecurityWatermarkImage;
    }

    public final ResultScreenCustomization getResultScreenCustomization() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        ResultScreenCustomization resultScreenCustomization = this.resultScreenCustomization;
        int i5 = i2 + 77;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return resultScreenCustomization;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OverlayCustomization getOverlayCustomization() {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OverlayCustomization overlayCustomization = this.overlayCustomization;
        if (i3 == 0) {
            int i4 = 10 / 0;
        }
        return overlayCustomization;
    }

    public final OvalCustomization getOvalCustomization() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        OvalCustomization ovalCustomization = this.ovalCustomization;
        if (i3 == 0) {
            int i4 = 63 / 0;
        }
        return ovalCustomization;
    }

    public final IDScanCustomization getIdScanCustomization() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        IDScanCustomization iDScanCustomization = this.idScanCustomization;
        int i5 = i3 + 95;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 36 / 0;
        }
        return iDScanCustomization;
    }

    public final GuidanceCustomization getGuidanceCustomization() {
        int i = 2 % 2;
        int i2 = ColorUtils + 31;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        GuidanceCustomization guidanceCustomization = this.guidanceCustomization;
        int i5 = i3 + 49;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 13 / 0;
        }
        return guidanceCustomization;
    }

    public final FrameCustomization getFrameCustomization() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FrameCustomization frameCustomization = this.frameCustomization;
        if (i3 == 0) {
            int i4 = 36 / 0;
        }
        return frameCustomization;
    }

    public final FeedbackCustomization getFeedbackCustomization() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 75;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        FeedbackCustomization feedbackCustomization = this.feedbackCustomization;
        int i4 = i2 + 11;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return feedbackCustomization;
        }
        throw null;
    }

    public final CancelButtonCustomization getCancelButtonCustomization() {
        int i = 2 % 2;
        int i2 = ColorUtils + 71;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        CancelButtonCustomization cancelButtonCustomization = this.cancelButtonCustomization;
        int i5 = i3 + 61;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return cancelButtonCustomization;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacetecTheme)) {
            return false;
        }
        FacetecTheme facetecTheme = (FacetecTheme) other;
        if (!Intrinsics.areEqual(this.frameCustomization, facetecTheme.frameCustomization)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.cancelButtonCustomization, facetecTheme.cancelButtonCustomization)) {
            int i3 = ColorUtils + 49;
            FlutterError = i3 % 128;
            return i3 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.feedbackCustomization, facetecTheme.feedbackCustomization) || !Intrinsics.areEqual(this.guidanceCustomization, facetecTheme.guidanceCustomization) || (!Intrinsics.areEqual(this.idScanCustomization, facetecTheme.idScanCustomization)) || !Intrinsics.areEqual(this.ovalCustomization, facetecTheme.ovalCustomization)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.overlayCustomization, facetecTheme.overlayCustomization)) {
            int i4 = FlutterError + 55;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.resultScreenCustomization, facetecTheme.resultScreenCustomization)) {
            return false;
        }
        if (this.securityWatermarkImage == facetecTheme.securityWatermarkImage) {
            return true;
        }
        int i6 = FlutterError + 13;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            int i7 = 89 / 0;
        }
        return false;
    }

    public final FacetecTheme copy(FrameCustomization frameCustomization, CancelButtonCustomization cancelButtonCustomization, FeedbackCustomization feedbackCustomization, GuidanceCustomization guidanceCustomization, IDScanCustomization idScanCustomization, OvalCustomization ovalCustomization, OverlayCustomization overlayCustomization, ResultScreenCustomization resultScreenCustomization, FaceTecSecurityWatermarkImage securityWatermarkImage) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(frameCustomization, "");
        Intrinsics.checkNotNullParameter(cancelButtonCustomization, "");
        Intrinsics.checkNotNullParameter(feedbackCustomization, "");
        Intrinsics.checkNotNullParameter(guidanceCustomization, "");
        Intrinsics.checkNotNullParameter(idScanCustomization, "");
        Intrinsics.checkNotNullParameter(ovalCustomization, "");
        Intrinsics.checkNotNullParameter(overlayCustomization, "");
        Intrinsics.checkNotNullParameter(resultScreenCustomization, "");
        FacetecTheme facetecTheme = new FacetecTheme(frameCustomization, cancelButtonCustomization, feedbackCustomization, guidanceCustomization, idScanCustomization, ovalCustomization, overlayCustomization, resultScreenCustomization, securityWatermarkImage);
        int i2 = ColorUtils + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return facetecTheme;
    }

    public final FaceTecSecurityWatermarkImage component9() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 95;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage = this.securityWatermarkImage;
        int i5 = i2 + 3;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return faceTecSecurityWatermarkImage;
        }
        throw null;
    }

    public final ResultScreenCustomization component8() {
        int i = 2 % 2;
        int i2 = ColorUtils + 69;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ResultScreenCustomization resultScreenCustomization = this.resultScreenCustomization;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return resultScreenCustomization;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OverlayCustomization component7() {
        int i = 2 % 2;
        int i2 = FlutterError + 93;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        OverlayCustomization overlayCustomization = this.overlayCustomization;
        int i5 = i3 + 47;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return overlayCustomization;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final OvalCustomization component6() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        OvalCustomization ovalCustomization = this.ovalCustomization;
        int i5 = i3 + 1;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 85 / 0;
        }
        return ovalCustomization;
    }

    public final IDScanCustomization component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return this.idScanCustomization;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final GuidanceCustomization component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 7;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        GuidanceCustomization guidanceCustomization = this.guidanceCustomization;
        int i4 = i2 + 59;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return guidanceCustomization;
        }
        throw null;
    }

    public final FeedbackCustomization component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 107;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        FeedbackCustomization feedbackCustomization = this.feedbackCustomization;
        int i5 = i2 + 9;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return feedbackCustomization;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final CancelButtonCustomization component2() {
        int i = 2 % 2;
        int i2 = FlutterError + 47;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        CancelButtonCustomization cancelButtonCustomization = this.cancelButtonCustomization;
        int i5 = i3 + 73;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            return cancelButtonCustomization;
        }
        throw null;
    }

    public final FrameCustomization component1() {
        FrameCustomization frameCustomization;
        int i = 2 % 2;
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            frameCustomization = this.frameCustomization;
            int i4 = 70 / 0;
        } else {
            frameCustomization = this.frameCustomization;
        }
        int i5 = i3 + 27;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return frameCustomization;
    }

    public static /* synthetic */ FacetecTheme copy$default(FacetecTheme facetecTheme, FrameCustomization frameCustomization, CancelButtonCustomization cancelButtonCustomization, FeedbackCustomization feedbackCustomization, GuidanceCustomization guidanceCustomization, IDScanCustomization iDScanCustomization, OvalCustomization ovalCustomization, OverlayCustomization overlayCustomization, ResultScreenCustomization resultScreenCustomization, FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage, int i, Object obj) {
        FeedbackCustomization feedbackCustomization2;
        GuidanceCustomization guidanceCustomization2;
        OverlayCustomization overlayCustomization2;
        FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage2;
        int i2 = 2 % 2;
        FrameCustomization frameCustomization2 = (i & 1) != 0 ? facetecTheme.frameCustomization : frameCustomization;
        CancelButtonCustomization cancelButtonCustomization2 = (i & 2) != 0 ? facetecTheme.cancelButtonCustomization : cancelButtonCustomization;
        if ((i & 4) != 0) {
            int i3 = ColorUtils + 7;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            feedbackCustomization2 = facetecTheme.feedbackCustomization;
        } else {
            feedbackCustomization2 = feedbackCustomization;
        }
        if ((i & 8) != 0) {
            int i5 = FlutterError + 17;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
            guidanceCustomization2 = facetecTheme.guidanceCustomization;
        } else {
            guidanceCustomization2 = guidanceCustomization;
        }
        IDScanCustomization iDScanCustomization2 = (i & 16) != 0 ? facetecTheme.idScanCustomization : iDScanCustomization;
        OvalCustomization ovalCustomization2 = (i & 32) != 0 ? facetecTheme.ovalCustomization : ovalCustomization;
        if ((i & 64) != 0) {
            int i7 = FlutterError + 87;
            ColorUtils = i7 % 128;
            int i8 = i7 % 2;
            overlayCustomization2 = facetecTheme.overlayCustomization;
        } else {
            overlayCustomization2 = overlayCustomization;
        }
        ResultScreenCustomization resultScreenCustomization2 = (i & 128) != 0 ? facetecTheme.resultScreenCustomization : resultScreenCustomization;
        if ((i & 256) != 0) {
            int i9 = ColorUtils + 37;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                FaceTecSecurityWatermarkImage faceTecSecurityWatermarkImage3 = facetecTheme.securityWatermarkImage;
                Object obj2 = null;
                obj2.hashCode();
                throw null;
            }
            faceTecSecurityWatermarkImage2 = facetecTheme.securityWatermarkImage;
        } else {
            faceTecSecurityWatermarkImage2 = faceTecSecurityWatermarkImage;
        }
        return facetecTheme.copy(frameCustomization2, cancelButtonCustomization2, feedbackCustomization2, guidanceCustomization2, iDScanCustomization2, ovalCustomization2, overlayCustomization2, resultScreenCustomization2, faceTecSecurityWatermarkImage2);
    }

    public FacetecTheme() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
