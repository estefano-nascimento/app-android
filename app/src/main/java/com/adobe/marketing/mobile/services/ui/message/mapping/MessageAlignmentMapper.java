package com.adobe.marketing.mobile.services.ui.message.mapping;

import androidx.compose.ui.Alignment;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/mapping/MessageAlignmentMapper;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "alignment", "Landroidx/compose/ui/Alignment$Horizontal;", "getHorizontalAlignment$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;)Landroidx/compose/ui/Alignment$Horizontal;", "Landroidx/compose/ui/Alignment$Vertical;", "getVerticalAlignment$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;)Landroidx/compose/ui/Alignment$Vertical;", "", "horizontalAlignmentMap", "Ljava/util/Map;", "verticalAlignmentMap"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MessageAlignmentMapper {
    public static final MessageAlignmentMapper INSTANCE = new MessageAlignmentMapper();
    private static final Map<InAppMessageSettings.MessageAlignment, Alignment.Horizontal> horizontalAlignmentMap;
    private static final Map<InAppMessageSettings.MessageAlignment, Alignment.Vertical> verticalAlignmentMap;

    private MessageAlignmentMapper() {
    }

    static {
        InAppMessageSettings.MessageAlignment messageAlignment = InAppMessageSettings.MessageAlignment.TOP;
        Alignment.Companion companion = Alignment.INSTANCE;
        Pair pair = TuplesKt.to(messageAlignment, Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda1());
        InAppMessageSettings.MessageAlignment messageAlignment2 = InAppMessageSettings.MessageAlignment.BOTTOM;
        Alignment.Companion companion2 = Alignment.INSTANCE;
        Pair pair2 = TuplesKt.to(messageAlignment2, Alignment.Companion.ColorUtils());
        InAppMessageSettings.MessageAlignment messageAlignment3 = InAppMessageSettings.MessageAlignment.CENTER;
        Alignment.Companion companion3 = Alignment.INSTANCE;
        verticalAlignmentMap = MapsKt.mapOf(pair, pair2, TuplesKt.to(messageAlignment3, Alignment.Companion.ToggleMessage()));
        InAppMessageSettings.MessageAlignment messageAlignment4 = InAppMessageSettings.MessageAlignment.LEFT;
        Alignment.Companion companion4 = Alignment.INSTANCE;
        Pair pair3 = TuplesKt.to(messageAlignment4, Alignment.Companion.ArtificialStackFrames());
        InAppMessageSettings.MessageAlignment messageAlignment5 = InAppMessageSettings.MessageAlignment.RIGHT;
        Alignment.Companion companion5 = Alignment.INSTANCE;
        Pair pair4 = TuplesKt.to(messageAlignment5, Alignment.Companion.Messages_gKt());
        InAppMessageSettings.MessageAlignment messageAlignment6 = InAppMessageSettings.MessageAlignment.CENTER;
        Alignment.Companion companion6 = Alignment.INSTANCE;
        horizontalAlignmentMap = MapsKt.mapOf(pair3, pair4, TuplesKt.to(messageAlignment6, Alignment.Companion.WakelockPlusApiCompanion()));
    }

    public final Alignment.Vertical getVerticalAlignment$core_phoneRelease(InAppMessageSettings.MessageAlignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "");
        Alignment.Vertical vertical = verticalAlignmentMap.get(alignment);
        if (vertical != null) {
            return vertical;
        }
        Alignment.Companion companion = Alignment.INSTANCE;
        return Alignment.Companion.ToggleMessage();
    }

    public final Alignment.Horizontal getHorizontalAlignment$core_phoneRelease(InAppMessageSettings.MessageAlignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "");
        Alignment.Horizontal horizontal = horizontalAlignmentMap.get(alignment);
        if (horizontal != null) {
            return horizontal;
        }
        Alignment.Companion companion = Alignment.INSTANCE;
        return Alignment.Companion.WakelockPlusApiCompanion();
    }
}
