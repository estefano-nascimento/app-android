package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.IntrinsicKt;
import androidx.compose.foundation.layout.IntrinsicSize;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000 12\u00020\u0001:\u000221B_\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\f\u001a\u00020\n8\u0007¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\r\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR \u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\"R\u001a\u0010\u0014\u001a\u00020\u00138\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010\u0012\u001a\u00020\u00118\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b,\u0010\u001cR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u000b\u001a\u00020\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b0\u0010\u0019"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "cardStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "rootRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "textColumnStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "titleTextStyle", "bodyTextStyle", "buttonRowStyle", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "buttonStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "dismissButtonStyle", "Landroidx/compose/ui/Alignment;", "dismissButtonAlignment", "<init>", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Landroidx/compose/ui/Alignment;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "getBodyTextStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "getButtonRowStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "getButtonStyle", "()[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "getCardStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "Landroidx/compose/ui/Alignment;", "getDismissButtonAlignment", "()Landroidx/compose/ui/Alignment;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "getDismissButtonStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "getImageStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "getRootRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "getTextColumnStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "getTitleTextStyle", "Companion", "Builder"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SmallImageUIStyle {
    private static final AepTextStyle defaultBodyAepTextStyle;
    private static final AepRowStyle defaultButtonRowStyle;
    private static final AepButtonStyle defaultButtonStyle;
    private static final AepTextStyle defaultButtonTextStyle;
    private static final Alignment defaultDismissButtonAlignment;
    private static final AepIconStyle defaultDismissButtonStyle;
    private static final AepImageStyle defaultImageStyle;
    private static final AepRowStyle defaultRootRowStyle;
    private static final AepColumnStyle defaultTextColumnStyle;
    private static final AepTextStyle defaultTitleAepTextStyle;
    private final AepTextStyle bodyTextStyle;
    private final AepRowStyle buttonRowStyle;
    private final AepButtonStyle[] buttonStyle;
    private final AepCardStyle cardStyle;
    private final Alignment dismissButtonAlignment;
    private final AepIconStyle dismissButtonStyle;
    private final AepImageStyle imageStyle;
    private final AepRowStyle rootRowStyle;
    private final AepColumnStyle textColumnStyle;
    private final AepTextStyle titleTextStyle;
    public static final int $stable = 8;
    private static final AepCardStyle defaultCardStyle = new AepCardStyle(PaddingKt.IsEnabledMessage(Modifier.INSTANCE, Dp.FlutterError(8.0f)), null, null, null, null, null, 62, null);

    private SmallImageUIStyle(AepCardStyle aepCardStyle, AepRowStyle aepRowStyle, AepImageStyle aepImageStyle, AepColumnStyle aepColumnStyle, AepTextStyle aepTextStyle, AepTextStyle aepTextStyle2, AepRowStyle aepRowStyle2, AepButtonStyle[] aepButtonStyleArr, AepIconStyle aepIconStyle, Alignment alignment) {
        this.cardStyle = aepCardStyle;
        this.rootRowStyle = aepRowStyle;
        this.imageStyle = aepImageStyle;
        this.textColumnStyle = aepColumnStyle;
        this.titleTextStyle = aepTextStyle;
        this.bodyTextStyle = aepTextStyle2;
        this.buttonRowStyle = aepRowStyle2;
        this.buttonStyle = aepButtonStyleArr;
        this.dismissButtonStyle = aepIconStyle;
        this.dismissButtonAlignment = alignment;
    }

    static {
        Arrangement arrangement = Arrangement.INSTANCE;
        float fFlutterError = Dp.FlutterError(8.0f);
        Alignment.Companion companion = Alignment.INSTANCE;
        Arrangement.Horizontal horizontalFlutterError = Arrangement.FlutterError(fFlutterError, Alignment.Companion.WakelockPlusApiCompanion());
        Alignment.Companion companion2 = Alignment.INSTANCE;
        defaultRootRowStyle = new AepRowStyle(null, horizontalFlutterError, Alignment.Companion.ToggleMessage(), 1, null);
        Modifier modifierWakelockPlusApiCompanion = SizeKt.WakelockPlusApiCompanion(Modifier.INSTANCE, Dp.FlutterError(100.0f));
        ContentScale.Companion companion3 = ContentScale.INSTANCE;
        ContentScale contentScaleColorUtilsCompanion = ContentScale.Companion.ColorUtilsCompanion();
        Alignment.Companion companion4 = Alignment.INSTANCE;
        defaultImageStyle = new AepImageStyle(modifierWakelockPlusApiCompanion, null, Alignment.Companion.IsEnabledMessageCompanion(), contentScaleColorUtilsCompanion, null, null, 50, null);
        Arrangement arrangement2 = Arrangement.INSTANCE;
        float fFlutterError2 = Dp.FlutterError(8.0f);
        Alignment.Companion companion5 = Alignment.INSTANCE;
        Arrangement.Vertical verticalColorUtils = Arrangement.ColorUtils(fFlutterError2, Alignment.Companion.ToggleMessage());
        Alignment.Companion companion6 = Alignment.INSTANCE;
        defaultTextColumnStyle = new AepColumnStyle(null, verticalColorUtils, Alignment.Companion.ArtificialStackFrames(), 1, null);
        Integer num = null;
        DefaultConstructorMarker defaultConstructorMarker = null;
        defaultTitleAepTextStyle = new AepTextStyle(0 == true ? 1 : 0, new TextStyle(0L, TextUnitKt.ColorUtilsCompanion(15), AepUIConstants.DefaultStyle.INSTANCE.getTITLE_FONT_WEIGHT(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null), 0 == true ? 1 : 0, null, null, num, 61, defaultConstructorMarker);
        defaultBodyAepTextStyle = new AepTextStyle(0 == true ? 1 : 0, new TextStyle(0L, TextUnitKt.ColorUtilsCompanion(13), AepUIConstants.DefaultStyle.INSTANCE.getBODY_FONT_WEIGHT(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null), 0 == true ? 1 : 0, null, null, num, 61, defaultConstructorMarker);
        Modifier modifierIsEnabledMessageCompanion = IntrinsicKt.IsEnabledMessageCompanion(Modifier.INSTANCE, IntrinsicSize.Min);
        Arrangement arrangement3 = Arrangement.INSTANCE;
        float fFlutterError3 = Dp.FlutterError(8.0f);
        Alignment.Companion companion7 = Alignment.INSTANCE;
        Arrangement.Horizontal horizontalFlutterError2 = Arrangement.FlutterError(fFlutterError3, Alignment.Companion.WakelockPlusApiCompanion());
        Alignment.Companion companion8 = Alignment.INSTANCE;
        defaultButtonRowStyle = new AepRowStyle(modifierIsEnabledMessageCompanion, horizontalFlutterError2, Alignment.Companion.ToggleMessage());
        byte b = 0 == true ? 1 : 0;
        AepTextStyle aepTextStyle = new AepTextStyle(b, new TextStyle(0L, TextUnitKt.ColorUtilsCompanion(13), AepUIConstants.DefaultStyle.INSTANCE.getBUTTON_FONT_WEIGHT(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777209, null), null, null, null, null, 61, null);
        defaultButtonTextStyle = aepTextStyle;
        defaultButtonStyle = new AepButtonStyle(null, null, null, null, null, null, null, null, aepTextStyle, 255, null);
        defaultDismissButtonStyle = new AepIconStyle(SizeKt.ToggleMessageCompanion(PaddingKt.IsEnabledMessage(Modifier.INSTANCE, Dp.FlutterError(8.0f)), Dp.FlutterError(13.0f)), null, null, 6, null);
        Alignment.Companion companion9 = Alignment.INSTANCE;
        defaultDismissButtonAlignment = Alignment.Companion.WakelockPlusApiCompanioncodec2();
    }

    @Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0010\u001a\u00020\u00002\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u001f\u0010\rJ\u0015\u0010!\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b#\u0010\u0007R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010%R\u001e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010&R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010'R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010(R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010)R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010*R\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010%R\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010+R\u0018\u0010#\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "style", "bodyAepTextStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "buttonRowStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "buttonStyle", "([Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "cardStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "Landroidx/compose/ui/Alignment;", "alignment", "dismissButtonAlignment", "(Landroidx/compose/ui/Alignment;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "dismissButtonStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "imageStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "rootRowStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;", "textColumnStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/SmallImageUIStyle$Builder;", "titleAepTextStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepRowStyle;", "[Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "Landroidx/compose/ui/Alignment;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepColumnStyle;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private AepTextStyle bodyAepTextStyle;
        private AepRowStyle buttonRowStyle;
        private AepButtonStyle[] buttonStyle = new AepButtonStyle[3];
        private AepCardStyle cardStyle;
        private Alignment dismissButtonAlignment;
        private AepIconStyle dismissButtonStyle;
        private AepImageStyle imageStyle;
        private AepRowStyle rootRowStyle;
        private AepColumnStyle textColumnStyle;
        private AepTextStyle titleAepTextStyle;

        public final Builder cardStyle(AepCardStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.cardStyle = style;
            return this;
        }

        public final Builder rootRowStyle(AepRowStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.rootRowStyle = style;
            return this;
        }

        public final Builder imageStyle(AepImageStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.imageStyle = style;
            return this;
        }

        public final Builder textColumnStyle(AepColumnStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.textColumnStyle = style;
            return this;
        }

        public final Builder titleAepTextStyle(AepTextStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.titleAepTextStyle = style;
            return this;
        }

        public final Builder bodyAepTextStyle(AepTextStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.bodyAepTextStyle = style;
            return this;
        }

        public final Builder buttonRowStyle(AepRowStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.buttonRowStyle = style;
            return this;
        }

        public final Builder buttonStyle(AepButtonStyle[] style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.buttonStyle = style;
            return this;
        }

        public final Builder dismissButtonStyle(AepIconStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.dismissButtonStyle = style;
            return this;
        }

        public final Builder dismissButtonAlignment(Alignment alignment) {
            Intrinsics.checkNotNullParameter(alignment, "");
            this.dismissButtonAlignment = alignment;
            return this;
        }

        public final SmallImageUIStyle build() {
            AepCardStyle aepCardStyleMerge$messaging_phoneRelease = AepCardStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultCardStyle, this.cardStyle);
            AepRowStyle aepRowStyleMerge$messaging_phoneRelease = AepRowStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultRootRowStyle, this.rootRowStyle);
            AepImageStyle aepImageStyleMerge$messaging_phoneRelease = AepImageStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultImageStyle, this.imageStyle);
            AepColumnStyle aepColumnStyleMerge$messaging_phoneRelease = AepColumnStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultTextColumnStyle, this.textColumnStyle);
            AepTextStyle aepTextStyleMerge$messaging_phoneRelease = AepTextStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultTitleAepTextStyle, this.titleAepTextStyle);
            AepTextStyle aepTextStyleMerge$messaging_phoneRelease2 = AepTextStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultBodyAepTextStyle, this.bodyAepTextStyle);
            AepRowStyle aepRowStyleMerge$messaging_phoneRelease2 = AepRowStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultButtonRowStyle, this.buttonRowStyle);
            AepButtonStyle[] aepButtonStyleArr = this.buttonStyle;
            ArrayList arrayList = new ArrayList(aepButtonStyleArr.length);
            for (AepButtonStyle aepButtonStyle : aepButtonStyleArr) {
                arrayList.add(AepButtonStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultButtonStyle, aepButtonStyle));
            }
            AepButtonStyle[] aepButtonStyleArr2 = (AepButtonStyle[]) arrayList.toArray(new AepButtonStyle[0]);
            AepIconStyle aepIconStyleMerge$messaging_phoneRelease = AepIconStyle.INSTANCE.merge$messaging_phoneRelease(SmallImageUIStyle.defaultDismissButtonStyle, this.dismissButtonStyle);
            Alignment alignment = this.dismissButtonAlignment;
            if (alignment == null) {
                alignment = SmallImageUIStyle.defaultDismissButtonAlignment;
            }
            return new SmallImageUIStyle(aepCardStyleMerge$messaging_phoneRelease, aepRowStyleMerge$messaging_phoneRelease, aepImageStyleMerge$messaging_phoneRelease, aepColumnStyleMerge$messaging_phoneRelease, aepTextStyleMerge$messaging_phoneRelease, aepTextStyleMerge$messaging_phoneRelease2, aepRowStyleMerge$messaging_phoneRelease2, aepButtonStyleArr2, aepIconStyleMerge$messaging_phoneRelease, alignment, null);
        }
    }

    public final AepTextStyle getTitleTextStyle() {
        return this.titleTextStyle;
    }

    public final AepColumnStyle getTextColumnStyle() {
        return this.textColumnStyle;
    }

    public final AepRowStyle getRootRowStyle() {
        return this.rootRowStyle;
    }

    public final AepImageStyle getImageStyle() {
        return this.imageStyle;
    }

    public final AepIconStyle getDismissButtonStyle() {
        return this.dismissButtonStyle;
    }

    public final Alignment getDismissButtonAlignment() {
        return this.dismissButtonAlignment;
    }

    public final AepCardStyle getCardStyle() {
        return this.cardStyle;
    }

    public final AepButtonStyle[] getButtonStyle() {
        return this.buttonStyle;
    }

    public final AepRowStyle getButtonRowStyle() {
        return this.buttonRowStyle;
    }

    public final AepTextStyle getBodyTextStyle() {
        return this.bodyTextStyle;
    }

    public /* synthetic */ SmallImageUIStyle(AepCardStyle aepCardStyle, AepRowStyle aepRowStyle, AepImageStyle aepImageStyle, AepColumnStyle aepColumnStyle, AepTextStyle aepTextStyle, AepTextStyle aepTextStyle2, AepRowStyle aepRowStyle2, AepButtonStyle[] aepButtonStyleArr, AepIconStyle aepIconStyle, Alignment alignment, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepCardStyle, aepRowStyle, aepImageStyle, aepColumnStyle, aepTextStyle, aepTextStyle2, aepRowStyle2, aepButtonStyleArr, aepIconStyle, alignment);
    }
}
