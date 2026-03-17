package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.adobe.marketing.mobile.aepcomposeui.style.AepTextStyle;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b1\u0018\u0000 C2\u00020\u0001:\u0001CBs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\r\u001a\u0004\u0018\u00010\f8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\t\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "", "Landroidx/compose/ui/Modifier;", "modifier", "", "enabled", "Landroidx/compose/material3/ButtonElevation;", "elevation", "Landroidx/compose/ui/graphics/Shape;", "shape", "Landroidx/compose/foundation/BorderStroke;", "border", "Landroidx/compose/material3/ButtonColors;", "colors", "Landroidx/compose/foundation/layout/PaddingValues;", "contentPadding", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "interactionSource", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "textStyle", "<init>", "(Landroidx/compose/ui/Modifier;Ljava/lang/Boolean;Landroidx/compose/material3/ButtonElevation;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/material3/ButtonColors;Landroidx/compose/foundation/layout/PaddingValues;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;)V", "Landroidx/compose/foundation/BorderStroke;", "getBorder", "()Landroidx/compose/foundation/BorderStroke;", "setBorder", "(Landroidx/compose/foundation/BorderStroke;)V", "Landroidx/compose/material3/ButtonColors;", "getColors", "()Landroidx/compose/material3/ButtonColors;", "setColors", "(Landroidx/compose/material3/ButtonColors;)V", "Landroidx/compose/foundation/layout/PaddingValues;", "getContentPadding", "()Landroidx/compose/foundation/layout/PaddingValues;", "setContentPadding", "(Landroidx/compose/foundation/layout/PaddingValues;)V", "Landroidx/compose/material3/ButtonElevation;", "getElevation", "()Landroidx/compose/material3/ButtonElevation;", "setElevation", "(Landroidx/compose/material3/ButtonElevation;)V", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "getInteractionSource", "()Landroidx/compose/foundation/interaction/MutableInteractionSource;", "setInteractionSource", "(Landroidx/compose/foundation/interaction/MutableInteractionSource;)V", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "setShape", "(Landroidx/compose/ui/graphics/Shape;)V", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "getTextStyle", "()Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;", "setTextStyle", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepTextStyle;)V", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AepButtonStyle {
    private BorderStroke border;
    private ButtonColors colors;
    private PaddingValues contentPadding;
    private ButtonElevation elevation;
    private Boolean enabled;
    private MutableInteractionSource interactionSource;
    private Modifier modifier;
    private Shape shape;
    private AepTextStyle textStyle;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public AepButtonStyle(Modifier modifier, Boolean bool, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, AepTextStyle aepTextStyle) {
        this.modifier = modifier;
        this.enabled = bool;
        this.elevation = buttonElevation;
        this.shape = shape;
        this.border = borderStroke;
        this.colors = buttonColors;
        this.contentPadding = paddingValues;
        this.interactionSource = mutableInteractionSource;
        this.textStyle = aepTextStyle;
    }

    public /* synthetic */ AepButtonStyle(Modifier modifier, Boolean bool, ButtonElevation buttonElevation, Shape shape, BorderStroke borderStroke, ButtonColors buttonColors, PaddingValues paddingValues, MutableInteractionSource mutableInteractionSource, AepTextStyle aepTextStyle, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : modifier, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : buttonElevation, (i & 8) != 0 ? null : shape, (i & 16) != 0 ? null : borderStroke, (i & 32) != 0 ? null : buttonColors, (i & 64) != 0 ? null : paddingValues, (i & 128) != 0 ? null : mutableInteractionSource, (i & 256) == 0 ? aepTextStyle : null);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle$Companion;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;", "defaultStyle", "overridingStyle", "merge$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/AepButtonStyle;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final AepButtonStyle merge$messaging_phoneRelease(AepButtonStyle defaultStyle, AepButtonStyle overridingStyle) {
            Intrinsics.checkNotNullParameter(defaultStyle, "");
            if (overridingStyle == null) {
                return defaultStyle;
            }
            Modifier modifier = overridingStyle.getModifier();
            if (modifier == null) {
                modifier = defaultStyle.getModifier();
            }
            Modifier modifier2 = modifier;
            Boolean enabled = overridingStyle.getEnabled();
            if (enabled == null) {
                enabled = defaultStyle.getEnabled();
            }
            Boolean bool = enabled;
            ButtonElevation elevation = overridingStyle.getElevation();
            if (elevation == null) {
                elevation = defaultStyle.getElevation();
            }
            ButtonElevation buttonElevation = elevation;
            Shape shape = overridingStyle.getShape();
            if (shape == null) {
                shape = defaultStyle.getShape();
            }
            Shape shape2 = shape;
            BorderStroke border = overridingStyle.getBorder();
            if (border == null) {
                border = defaultStyle.getBorder();
            }
            BorderStroke borderStroke = border;
            ButtonColors colors = overridingStyle.getColors();
            if (colors == null) {
                colors = defaultStyle.getColors();
            }
            ButtonColors buttonColors = colors;
            PaddingValues contentPadding = overridingStyle.getContentPadding();
            if (contentPadding == null) {
                contentPadding = defaultStyle.getContentPadding();
            }
            PaddingValues paddingValues = contentPadding;
            MutableInteractionSource interactionSource = overridingStyle.getInteractionSource();
            if (interactionSource == null) {
                interactionSource = defaultStyle.getInteractionSource();
            }
            MutableInteractionSource mutableInteractionSource = interactionSource;
            AepTextStyle.Companion companion = AepTextStyle.INSTANCE;
            AepTextStyle textStyle = defaultStyle.getTextStyle();
            if (textStyle == null) {
                textStyle = new AepTextStyle(null, null, null, null, null, null, 63, null);
            }
            return new AepButtonStyle(modifier2, bool, buttonElevation, shape2, borderStroke, buttonColors, paddingValues, mutableInteractionSource, companion.merge$messaging_phoneRelease(textStyle, overridingStyle.getTextStyle()));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final void setTextStyle(AepTextStyle aepTextStyle) {
        this.textStyle = aepTextStyle;
    }

    public final void setShape(Shape shape) {
        this.shape = shape;
    }

    public final void setModifier(Modifier modifier) {
        this.modifier = modifier;
    }

    public final void setInteractionSource(MutableInteractionSource mutableInteractionSource) {
        this.interactionSource = mutableInteractionSource;
    }

    public final void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public final void setElevation(ButtonElevation buttonElevation) {
        this.elevation = buttonElevation;
    }

    public final void setContentPadding(PaddingValues paddingValues) {
        this.contentPadding = paddingValues;
    }

    public final void setColors(ButtonColors buttonColors) {
        this.colors = buttonColors;
    }

    public final void setBorder(BorderStroke borderStroke) {
        this.border = borderStroke;
    }

    public final AepTextStyle getTextStyle() {
        return this.textStyle;
    }

    public final Shape getShape() {
        return this.shape;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final MutableInteractionSource getInteractionSource() {
        return this.interactionSource;
    }

    public final Boolean getEnabled() {
        return this.enabled;
    }

    public final ButtonElevation getElevation() {
        return this.elevation;
    }

    public final PaddingValues getContentPadding() {
        return this.contentPadding;
    }

    public final ButtonColors getColors() {
        return this.colors;
    }

    public final BorderStroke getBorder() {
        return this.border;
    }

    public AepButtonStyle() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }
}
