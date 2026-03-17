package br.com.xpinc.plugin.facetec.models.theme;

import br.com.xpinc.plugin.facetec.R;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.facetec.sdk.FaceTecResultScreenCustomization;
import defpackage.ColorUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0016\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\tR\u0016\u0010\u0018\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\tR\u0016\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\tR\u0016\u0010\u001a\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u0010R\u0016\u0010\u001b\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0010R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\tR\u0016\u0010 \u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\t"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/ResultScreenCustomization;", "", "<init>", "()V", "Lcom/facetec/sdk/FaceTecResultScreenCustomization;", "toFaceTecClass", "()Lcom/facetec/sdk/FaceTecResultScreenCustomization;", "", "activityIndicatorColor", "Ljava/lang/String;", "", "animationRelativeScale", CoreConstants.Wrapper.Type.FLUTTER, "backgroundColors", "", "customActivityIndicatorAnimation", "I", "customActivityIndicatorImage", "customActivityIndicatorRotationInterval", "customResultAnimationSuccess", "customResultAnimationUnsuccess", "customStaticResultAnimationSuccess", "customStaticResultAnimationUnsuccess", "foregroundColor", "resultAnimationBackgroundColor", "resultAnimationForegroundColor", "resultAnimationSuccessBackgroundImage", "resultAnimationUnsuccessBackgroundImage", "", "showUploadProgressBar", "Z", "uploadProgressFillColor", "uploadProgressTrackColor"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class ResultScreenCustomization {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private int customActivityIndicatorAnimation;
    private int customActivityIndicatorImage;
    private int customResultAnimationSuccess;
    private int customResultAnimationUnsuccess;
    private int customStaticResultAnimationSuccess;
    private int customStaticResultAnimationUnsuccess;
    private int resultAnimationSuccessBackgroundImage;
    private int resultAnimationUnsuccessBackgroundImage;
    private float animationRelativeScale = 1.0f;
    private String foregroundColor = "#417FB2";
    private String backgroundColors = "-1";
    private String activityIndicatorColor = "#417FB2";
    private int customActivityIndicatorRotationInterval = 1000;
    private boolean showUploadProgressBar = true;
    private String uploadProgressFillColor = "#417FB2";
    private String uploadProgressTrackColor = "#66000000";
    private String resultAnimationBackgroundColor = "#417FB2";
    private String resultAnimationForegroundColor = "-1";

    public final FaceTecResultScreenCustomization toFaceTecClass() {
        int i = 2 % 2;
        FaceTecResultScreenCustomization faceTecResultScreenCustomization = new FaceTecResultScreenCustomization();
        faceTecResultScreenCustomization.animationRelativeScale = this.animationRelativeScale;
        ColorUtils.Companion companion = ColorUtils.INSTANCE;
        faceTecResultScreenCustomization.foregroundColor = ColorUtils.Companion.FlutterError(this.foregroundColor, faceTecResultScreenCustomization.foregroundColor);
        ColorUtils.Companion companion2 = ColorUtils.INSTANCE;
        faceTecResultScreenCustomization.backgroundColors = ColorUtils.Companion.FlutterError(this.backgroundColors, faceTecResultScreenCustomization.backgroundColors);
        ColorUtils.Companion companion3 = ColorUtils.INSTANCE;
        faceTecResultScreenCustomization.activityIndicatorColor = ColorUtils.Companion.FlutterError(this.activityIndicatorColor, faceTecResultScreenCustomization.activityIndicatorColor);
        faceTecResultScreenCustomization.customActivityIndicatorImage = this.customActivityIndicatorImage;
        faceTecResultScreenCustomization.customActivityIndicatorRotationInterval = this.customActivityIndicatorRotationInterval;
        faceTecResultScreenCustomization.showUploadProgressBar = this.showUploadProgressBar;
        ColorUtils.Companion companion4 = ColorUtils.INSTANCE;
        faceTecResultScreenCustomization.uploadProgressFillColor = ColorUtils.Companion.FlutterError(this.uploadProgressFillColor, faceTecResultScreenCustomization.uploadProgressFillColor);
        ColorUtils.Companion companion5 = ColorUtils.INSTANCE;
        faceTecResultScreenCustomization.uploadProgressTrackColor = ColorUtils.Companion.FlutterError(this.uploadProgressTrackColor, faceTecResultScreenCustomization.uploadProgressTrackColor);
        ColorUtils.Companion companion6 = ColorUtils.INSTANCE;
        faceTecResultScreenCustomization.resultAnimationBackgroundColor = ColorUtils.Companion.FlutterError(this.resultAnimationBackgroundColor, faceTecResultScreenCustomization.resultAnimationBackgroundColor);
        ColorUtils.Companion companion7 = ColorUtils.INSTANCE;
        faceTecResultScreenCustomization.resultAnimationForegroundColor = ColorUtils.Companion.FlutterError(this.resultAnimationForegroundColor, faceTecResultScreenCustomization.resultAnimationForegroundColor);
        faceTecResultScreenCustomization.customResultAnimationSuccess = R.drawable.FlutterError;
        faceTecResultScreenCustomization.customActivityIndicatorAnimation = R.drawable.FlutterError;
        int i2 = IsEnabledMessage + 125;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return faceTecResultScreenCustomization;
        }
        throw null;
    }
}
