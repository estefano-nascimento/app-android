package br.com.xpinc.plugin.facetec.models.theme;

import com.dynatrace.android.agent.AdkSettings;
import com.facetec.sdk.FaceTecGuidanceCustomization;
import com.google.android.gms.common.ConnectionResult;
import defpackage.ColorUtils;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u0015\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0016\u0010\n\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u0016\u0010\u000b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\tR\u0016\u0010\f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\tR\u0016\u0010\r\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\tR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0012\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\tR\u0016\u0010\u0013\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\tR\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\tR\u0016\u0010\u0015\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0010R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\tR\u0016\u0010\u001a\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\tR\u0016\u0010\u001b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\tR\u0016\u0010\u001c\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\tR\u0016\u0010\u001d\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\tR\u0016\u0010\u001e\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\tR\u0016\u0010\u001f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\tR\u0016\u0010 \u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u0010R\u0016\u0010!\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\tR\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\tR\u0016\u0010#\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u0010R\u0016\u0010$\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\tR\u0016\u0010%\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u0010R\u0016\u0010&\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u0010R\u0016\u0010'\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010\tR\u0016\u0010)\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010\u0010R\u0016\u0010,\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\tR\u0016\u0010-\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\t"}, d2 = {"Lbr/com/xpinc/plugin/facetec/models/theme/GuidanceCustomization;", "", "<init>", "()V", "Lcom/facetec/sdk/FaceTecGuidanceCustomization;", "toFaceTecClass", "()Lcom/facetec/sdk/FaceTecGuidanceCustomization;", "", "backgroundColors", "Ljava/lang/String;", "buttonBackgroundDisabledColor", "buttonBackgroundHighlightColor", "buttonBackgroundNormalColor", "buttonBorderColor", "", "buttonBorderWidth", "I", "buttonCornerRadius", "buttonTextDisabledColor", "buttonTextHighlightColor", "buttonTextNormalColor", "cameraPermissionsScreenImage", "", "enableRetryScreenSlideshowShuffle", "Z", "foregroundColor", "readyScreenHeaderAttributedString", "readyScreenHeaderTextColor", "readyScreenOvalFillColor", "readyScreenSubtextAttributedString", "readyScreenSubtextTextColor", "readyScreenTextBackgroundColor", "readyScreenTextBackgroundCornerRadius", "retryScreenHeaderAttributedString", "retryScreenHeaderTextColor", "retryScreenIdealImage", "retryScreenImageBorderColor", "retryScreenImageBorderWidth", "retryScreenImageCornerRadius", "retryScreenOvalStrokeColor", "", "retryScreenSlideshowImages", "[I", "retryScreenSlideshowInterval", "retryScreenSubtextAttributedString", "retryScreenSubtextTextColor"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class GuidanceCustomization {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private int cameraPermissionsScreenImage;
    private int retryScreenIdealImage;
    private String backgroundColors = "-1";
    private String foregroundColor = "#417FB2";
    private String readyScreenHeaderTextColor = AdkSettings.PLATFORM_TYPE_MOBILE;
    private String readyScreenHeaderAttributedString = "";
    private String readyScreenSubtextTextColor = AdkSettings.PLATFORM_TYPE_MOBILE;
    private String readyScreenSubtextAttributedString = "";
    private String retryScreenHeaderTextColor = AdkSettings.PLATFORM_TYPE_MOBILE;
    private String retryScreenHeaderAttributedString = "";
    private String retryScreenSubtextTextColor = AdkSettings.PLATFORM_TYPE_MOBILE;
    private String retryScreenSubtextAttributedString = "";
    private String buttonTextNormalColor = "-1";
    private String buttonBackgroundNormalColor = "#417FB2";
    private String buttonTextHighlightColor = "-1";
    private String buttonBackgroundHighlightColor = "#396E99";
    private String buttonTextDisabledColor = "-1";
    private String buttonBackgroundDisabledColor = "#66417FB2";
    private String buttonBorderColor = AdkSettings.PLATFORM_TYPE_MOBILE;
    private int buttonBorderWidth = -1;
    private int buttonCornerRadius = -1;
    private String readyScreenOvalFillColor = "#00FFFFFF";
    private String readyScreenTextBackgroundColor = "-1";
    private int readyScreenTextBackgroundCornerRadius = -1;
    private String retryScreenImageBorderColor = "#417FB2";
    private int retryScreenImageBorderWidth = -1;
    private int retryScreenImageCornerRadius = -1;
    private String retryScreenOvalStrokeColor = "-1";
    private int[] retryScreenSlideshowImages = new int[0];
    private int retryScreenSlideshowInterval = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
    private boolean enableRetryScreenSlideshowShuffle = true;

    public final FaceTecGuidanceCustomization toFaceTecClass() {
        int i = 2 % 2;
        FaceTecGuidanceCustomization faceTecGuidanceCustomization = new FaceTecGuidanceCustomization();
        ColorUtils.Companion companion = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.backgroundColors = ColorUtils.Companion.FlutterError(this.backgroundColors, faceTecGuidanceCustomization.backgroundColors);
        ColorUtils.Companion companion2 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.foregroundColor = ColorUtils.Companion.FlutterError(this.foregroundColor, faceTecGuidanceCustomization.foregroundColor);
        ColorUtils.Companion companion3 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonBorderColor = ColorUtils.Companion.FlutterError(this.buttonBorderColor, faceTecGuidanceCustomization.buttonBorderColor);
        ColorUtils.Companion companion4 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonBackgroundDisabledColor = ColorUtils.Companion.FlutterError(this.buttonBackgroundDisabledColor, faceTecGuidanceCustomization.buttonBackgroundDisabledColor);
        ColorUtils.Companion companion5 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.readyScreenHeaderTextColor = ColorUtils.Companion.FlutterError(this.readyScreenHeaderTextColor, faceTecGuidanceCustomization.readyScreenHeaderTextColor);
        faceTecGuidanceCustomization.readyScreenHeaderAttributedString = this.retryScreenHeaderAttributedString;
        faceTecGuidanceCustomization.readyScreenHeaderAttributedString = this.readyScreenHeaderAttributedString;
        ColorUtils.Companion companion6 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.readyScreenSubtextTextColor = ColorUtils.Companion.FlutterError(this.readyScreenSubtextTextColor, faceTecGuidanceCustomization.readyScreenSubtextTextColor);
        faceTecGuidanceCustomization.readyScreenSubtextAttributedString = this.readyScreenSubtextAttributedString;
        ColorUtils.Companion companion7 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.retryScreenHeaderTextColor = ColorUtils.Companion.FlutterError(this.retryScreenHeaderTextColor, faceTecGuidanceCustomization.retryScreenHeaderTextColor);
        ColorUtils.Companion companion8 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.retryScreenSubtextTextColor = ColorUtils.Companion.FlutterError(this.retryScreenSubtextTextColor, faceTecGuidanceCustomization.retryScreenSubtextTextColor);
        faceTecGuidanceCustomization.retryScreenSubtextAttributedString = this.retryScreenSubtextAttributedString;
        ColorUtils.Companion companion9 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonTextNormalColor = ColorUtils.Companion.FlutterError(this.buttonTextNormalColor, faceTecGuidanceCustomization.buttonTextNormalColor);
        ColorUtils.Companion companion10 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonBackgroundNormalColor = ColorUtils.Companion.FlutterError(this.buttonBackgroundNormalColor, faceTecGuidanceCustomization.buttonBackgroundNormalColor);
        ColorUtils.Companion companion11 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonTextHighlightColor = ColorUtils.Companion.FlutterError(this.buttonTextHighlightColor, faceTecGuidanceCustomization.buttonTextHighlightColor);
        ColorUtils.Companion companion12 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonBackgroundHighlightColor = ColorUtils.Companion.FlutterError(this.buttonBackgroundHighlightColor, faceTecGuidanceCustomization.buttonBackgroundHighlightColor);
        ColorUtils.Companion companion13 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonTextDisabledColor = ColorUtils.Companion.FlutterError(this.buttonTextDisabledColor, faceTecGuidanceCustomization.buttonTextDisabledColor);
        ColorUtils.Companion companion14 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonBackgroundDisabledColor = ColorUtils.Companion.FlutterError(this.buttonBackgroundDisabledColor, faceTecGuidanceCustomization.buttonBackgroundDisabledColor);
        ColorUtils.Companion companion15 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.buttonBorderColor = ColorUtils.Companion.FlutterError(this.buttonBorderColor, faceTecGuidanceCustomization.buttonBorderColor);
        faceTecGuidanceCustomization.buttonBorderWidth = this.buttonBorderWidth;
        faceTecGuidanceCustomization.buttonCornerRadius = this.buttonCornerRadius;
        ColorUtils.Companion companion16 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.readyScreenOvalFillColor = ColorUtils.Companion.FlutterError(this.readyScreenOvalFillColor, faceTecGuidanceCustomization.readyScreenOvalFillColor);
        ColorUtils.Companion companion17 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.readyScreenTextBackgroundColor = ColorUtils.Companion.FlutterError(this.readyScreenTextBackgroundColor, faceTecGuidanceCustomization.readyScreenTextBackgroundColor);
        faceTecGuidanceCustomization.readyScreenTextBackgroundCornerRadius = this.readyScreenTextBackgroundCornerRadius;
        ColorUtils.Companion companion18 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.retryScreenImageBorderColor = ColorUtils.Companion.FlutterError(this.retryScreenImageBorderColor, faceTecGuidanceCustomization.retryScreenImageBorderColor);
        faceTecGuidanceCustomization.retryScreenImageBorderWidth = this.retryScreenImageBorderWidth;
        faceTecGuidanceCustomization.retryScreenImageCornerRadius = this.retryScreenImageCornerRadius;
        ColorUtils.Companion companion19 = ColorUtils.INSTANCE;
        faceTecGuidanceCustomization.retryScreenOvalStrokeColor = ColorUtils.Companion.FlutterError(this.retryScreenOvalStrokeColor, faceTecGuidanceCustomization.retryScreenOvalStrokeColor);
        faceTecGuidanceCustomization.retryScreenIdealImage = this.retryScreenIdealImage;
        faceTecGuidanceCustomization.retryScreenSlideshowImages = this.retryScreenSlideshowImages;
        faceTecGuidanceCustomization.retryScreenSlideshowInterval = this.retryScreenSlideshowInterval;
        faceTecGuidanceCustomization.enableRetryScreenSlideshowShuffle = this.enableRetryScreenSlideshowShuffle;
        faceTecGuidanceCustomization.cameraPermissionsScreenImage = this.cameraPermissionsScreenImage;
        int i2 = FlutterError + 87;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 28 / 0;
        }
        return faceTecGuidanceCustomization;
    }
}
