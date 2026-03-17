package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.unit.Dp;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 \u00182\u00020\u0001:\u0002\u0019\u0018B)\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "cardStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "imageStyle", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "dismissButtonStyle", "Landroidx/compose/ui/Alignment;", "dismissButtonAlignment", "<init>", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Landroidx/compose/ui/Alignment;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "getCardStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "Landroidx/compose/ui/Alignment;", "getDismissButtonAlignment", "()Landroidx/compose/ui/Alignment;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "getDismissButtonStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "getImageStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "Companion", "Builder"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ImageOnlyUIStyle {
    private static final Alignment defaultDismissButtonAlignment;
    private static final AepIconStyle defaultDismissButtonStyle;
    private static final AepImageStyle defaultImageStyle;
    private final AepCardStyle cardStyle;
    private final Alignment dismissButtonAlignment;
    private final AepIconStyle dismissButtonStyle;
    private final AepImageStyle imageStyle;
    public static final int $stable = 8;
    private static final AepCardStyle defaultCardStyle = new AepCardStyle(PaddingKt.IsEnabledMessage(Modifier.INSTANCE, Dp.FlutterError(8.0f)), null, RoundedCornerShapeKt.ColorUtilsCompanion(Dp.FlutterError(0.0f)), null, null, null, 58, null);

    private ImageOnlyUIStyle(AepCardStyle aepCardStyle, AepImageStyle aepImageStyle, AepIconStyle aepIconStyle, Alignment alignment) {
        this.cardStyle = aepCardStyle;
        this.imageStyle = aepImageStyle;
        this.dismissButtonStyle = aepIconStyle;
        this.dismissButtonAlignment = alignment;
    }

    static {
        Modifier modifierWakelockPlusApiCompanion = SizeKt.WakelockPlusApiCompanion(Modifier.INSTANCE, Dp.FlutterError(100.0f));
        ContentScale.Companion companion = ContentScale.INSTANCE;
        ContentScale contentScaleColorUtilsCompanion = ContentScale.Companion.ColorUtilsCompanion();
        Alignment.Companion companion2 = Alignment.INSTANCE;
        defaultImageStyle = new AepImageStyle(modifierWakelockPlusApiCompanion, null, Alignment.Companion.IsEnabledMessageCompanion(), contentScaleColorUtilsCompanion, null, null, 50, null);
        defaultDismissButtonStyle = new AepIconStyle(SizeKt.ToggleMessageCompanion(PaddingKt.IsEnabledMessage(Modifier.INSTANCE, Dp.FlutterError(8.0f)), Dp.FlutterError(13.0f)), null, null, 6, null);
        Alignment.Companion companion3 = Alignment.INSTANCE;
        defaultDismissButtonAlignment = Alignment.Companion.WakelockPlusApiCompanioncodec2();
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0015R\u0018\u0010\r\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0017R\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0018"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle$Builder;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", JsonPOJOBuilder.DEFAULT_BUILD_METHOD, "()Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "style", "cardStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle$Builder;", "Landroidx/compose/ui/Alignment;", "alignment", "dismissButtonAlignment", "(Landroidx/compose/ui/Alignment;)Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle$Builder;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "dismissButtonStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle$Builder;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;", "imageStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/ImageOnlyUIStyle$Builder;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepCardStyle;", "Landroidx/compose/ui/Alignment;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepImageStyle;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Builder {
        public static final int $stable = 8;
        private AepCardStyle cardStyle;
        private Alignment dismissButtonAlignment;
        private AepIconStyle dismissButtonStyle;
        private AepImageStyle imageStyle;

        public final Builder cardStyle(AepCardStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.cardStyle = style;
            return this;
        }

        public final Builder imageStyle(AepImageStyle style) {
            Intrinsics.checkNotNullParameter(style, "");
            this.imageStyle = style;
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

        public final ImageOnlyUIStyle build() {
            AepCardStyle aepCardStyleMerge$messaging_phoneRelease = AepCardStyle.INSTANCE.merge$messaging_phoneRelease(ImageOnlyUIStyle.defaultCardStyle, this.cardStyle);
            AepImageStyle aepImageStyleMerge$messaging_phoneRelease = AepImageStyle.INSTANCE.merge$messaging_phoneRelease(ImageOnlyUIStyle.defaultImageStyle, this.imageStyle);
            AepIconStyle aepIconStyleMerge$messaging_phoneRelease = AepIconStyle.INSTANCE.merge$messaging_phoneRelease(ImageOnlyUIStyle.defaultDismissButtonStyle, this.dismissButtonStyle);
            Alignment alignment = this.dismissButtonAlignment;
            if (alignment == null) {
                alignment = ImageOnlyUIStyle.defaultDismissButtonAlignment;
            }
            return new ImageOnlyUIStyle(aepCardStyleMerge$messaging_phoneRelease, aepImageStyleMerge$messaging_phoneRelease, aepIconStyleMerge$messaging_phoneRelease, alignment, null);
        }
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

    public /* synthetic */ ImageOnlyUIStyle(AepCardStyle aepCardStyle, AepImageStyle aepImageStyle, AepIconStyle aepIconStyle, Alignment alignment, DefaultConstructorMarker defaultConstructorMarker) {
        this(aepCardStyle, aepImageStyle, aepIconStyle, alignment);
    }
}
