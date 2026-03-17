package com.adobe.marketing.mobile.services.ui.message.mapping;

import androidx.compose.foundation.layout.Arrangement;
import com.adobe.marketing.mobile.services.ui.message.InAppMessageSettings;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000e"}, d2 = {"Lcom/adobe/marketing/mobile/services/ui/message/mapping/MessageArrangementMapper;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;", "alignment", "Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "getHorizontalArrangement$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;)Landroidx/compose/foundation/layout/Arrangement$Horizontal;", "Landroidx/compose/foundation/layout/Arrangement$Vertical;", "getVerticalArrangement$core_phoneRelease", "(Lcom/adobe/marketing/mobile/services/ui/message/InAppMessageSettings$MessageAlignment;)Landroidx/compose/foundation/layout/Arrangement$Vertical;", "", "horizontalArrangementMap", "Ljava/util/Map;", "verticalArrangementMap"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class MessageArrangementMapper {
    public static final MessageArrangementMapper INSTANCE = new MessageArrangementMapper();
    private static final Map<InAppMessageSettings.MessageAlignment, Arrangement.Horizontal> horizontalArrangementMap;
    private static final Map<InAppMessageSettings.MessageAlignment, Arrangement.Vertical> verticalArrangementMap;

    private MessageArrangementMapper() {
    }

    static {
        InAppMessageSettings.MessageAlignment messageAlignment = InAppMessageSettings.MessageAlignment.LEFT;
        Arrangement arrangement = Arrangement.INSTANCE;
        Pair pair = TuplesKt.to(messageAlignment, Arrangement.ToggleMessage());
        InAppMessageSettings.MessageAlignment messageAlignment2 = InAppMessageSettings.MessageAlignment.RIGHT;
        Arrangement arrangement2 = Arrangement.INSTANCE;
        Pair pair2 = TuplesKt.to(messageAlignment2, Arrangement.IsEnabledMessageCompanion());
        InAppMessageSettings.MessageAlignment messageAlignment3 = InAppMessageSettings.MessageAlignment.CENTER;
        Arrangement arrangement3 = Arrangement.INSTANCE;
        horizontalArrangementMap = MapsKt.mapOf(pair, pair2, TuplesKt.to(messageAlignment3, Arrangement.IsEnabledMessage()));
        InAppMessageSettings.MessageAlignment messageAlignment4 = InAppMessageSettings.MessageAlignment.TOP;
        Arrangement arrangement4 = Arrangement.INSTANCE;
        Pair pair3 = TuplesKt.to(messageAlignment4, Arrangement.WakelockPlusApi());
        InAppMessageSettings.MessageAlignment messageAlignment5 = InAppMessageSettings.MessageAlignment.BOTTOM;
        Arrangement arrangement5 = Arrangement.INSTANCE;
        Pair pair4 = TuplesKt.to(messageAlignment5, Arrangement.FlutterError());
        InAppMessageSettings.MessageAlignment messageAlignment6 = InAppMessageSettings.MessageAlignment.CENTER;
        Arrangement arrangement6 = Arrangement.INSTANCE;
        verticalArrangementMap = MapsKt.mapOf(pair3, pair4, TuplesKt.to(messageAlignment6, Arrangement.IsEnabledMessage()));
    }

    public final Arrangement.Horizontal getHorizontalArrangement$core_phoneRelease(InAppMessageSettings.MessageAlignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "");
        Arrangement.Horizontal horizontal = horizontalArrangementMap.get(alignment);
        if (horizontal != null) {
            return horizontal;
        }
        Arrangement arrangement = Arrangement.INSTANCE;
        return Arrangement.IsEnabledMessage();
    }

    public final Arrangement.Vertical getVerticalArrangement$core_phoneRelease(InAppMessageSettings.MessageAlignment alignment) {
        Intrinsics.checkNotNullParameter(alignment, "");
        Arrangement.Vertical vertical = verticalArrangementMap.get(alignment);
        if (vertical != null) {
            return vertical;
        }
        Arrangement arrangement = Arrangement.INSTANCE;
        return Arrangement.IsEnabledMessage();
    }
}
