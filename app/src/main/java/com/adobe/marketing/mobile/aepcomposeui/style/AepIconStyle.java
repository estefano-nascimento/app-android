package com.adobe.marketing.mobile.aepcomposeui.style;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B.\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007@\u0007X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R'\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007@\u0007X\u0087\u000eø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018\u0082\u0002\b\n\u0002\b\u0019\n\u0002\b!"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "", "Landroidx/compose/ui/Modifier;", "modifier", "", "contentDescription", "Landroidx/compose/ui/graphics/Color;", "tint", "<init>", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/ui/graphics/Color;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Ljava/lang/String;", "getContentDescription", "()Ljava/lang/String;", "setContentDescription", "(Ljava/lang/String;)V", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "Landroidx/compose/ui/graphics/Color;", "getTint-QN2ZGVo", "()Landroidx/compose/ui/graphics/Color;", "setTint-Y2TPw74", "(Landroidx/compose/ui/graphics/Color;)V", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class AepIconStyle {
    private String contentDescription;
    private Modifier modifier;
    private Color tint;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    private AepIconStyle(Modifier modifier, String str, Color color) {
        this.modifier = modifier;
        this.contentDescription = str;
        this.tint = color;
    }

    public /* synthetic */ AepIconStyle(Modifier modifier, String str, Color color, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : modifier, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : color, null);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle$Companion;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;", "defaultStyle", "overridingStyle", "merge$messaging_phoneRelease", "(Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;)Lcom/adobe/marketing/mobile/aepcomposeui/style/AepIconStyle;"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static /* synthetic */ AepIconStyle merge$messaging_phoneRelease$default(Companion companion, AepIconStyle aepIconStyle, AepIconStyle aepIconStyle2, int i, Object obj) {
            if ((i & 1) != 0) {
                aepIconStyle = new AepIconStyle(null, null, null, 7, null);
            }
            if ((i & 2) != 0) {
                aepIconStyle2 = null;
            }
            return companion.merge$messaging_phoneRelease(aepIconStyle, aepIconStyle2);
        }

        public final AepIconStyle merge$messaging_phoneRelease(AepIconStyle defaultStyle, AepIconStyle overridingStyle) {
            Intrinsics.checkNotNullParameter(defaultStyle, "");
            if (overridingStyle == null) {
                return defaultStyle;
            }
            Modifier modifier = overridingStyle.getModifier();
            if (modifier == null) {
                modifier = defaultStyle.getModifier();
            }
            String contentDescription = overridingStyle.getContentDescription();
            if (contentDescription == null) {
                contentDescription = defaultStyle.getContentDescription();
            }
            Color tint = overridingStyle.getTint();
            if (tint == null) {
                tint = defaultStyle.getTint();
            }
            return new AepIconStyle(modifier, contentDescription, tint, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: setTint-Y2TPw74, reason: not valid java name */
    public final void m477setTintY2TPw74(Color color) {
        this.tint = color;
    }

    public final void setModifier(Modifier modifier) {
        this.modifier = modifier;
    }

    public final void setContentDescription(String str) {
        this.contentDescription = str;
    }

    /* JADX INFO: renamed from: getTint-QN2ZGVo, reason: not valid java name and from getter */
    public final Color getTint() {
        return this.tint;
    }

    public final Modifier getModifier() {
        return this.modifier;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public /* synthetic */ AepIconStyle(Modifier modifier, String str, Color color, DefaultConstructorMarker defaultConstructorMarker) {
        this(modifier, str, color);
    }
}
