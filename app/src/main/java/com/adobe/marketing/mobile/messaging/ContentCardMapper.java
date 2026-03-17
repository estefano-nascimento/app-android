package com.adobe.marketing.mobile.messaging;

import com.adobe.marketing.mobile.util.StringUtils;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\b\u0003\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "", "<init>", "()V", "", "clear$messaging_phoneRelease", "", "propositionId", "Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;", "getContentCardSchemaData", "(Ljava/lang/String;)Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;", "removeContentCardSchemaData", "(Ljava/lang/String;)V", "contentCardSchemaData", "storeContentCardSchemaData", "(Lcom/adobe/marketing/mobile/messaging/ContentCardSchemaData;)V", "", "contentCardSchemaDataMap", "Ljava/util/Map;", "Companion"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class ContentCardMapper {
    private final Map<String, ContentCardSchemaData> contentCardSchemaDataMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final Lazy<ContentCardMapper> instance$delegate = LazyKt.lazy(new Function0<ContentCardMapper>() { // from class: com.adobe.marketing.mobile.messaging.ContentCardMapper$Companion$instance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ContentCardMapper invoke() {
            return new ContentCardMapper(null);
        }
    });

    private ContentCardMapper() {
        this.contentCardSchemaDataMap = new HashMap();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001a\u00020\u00048GX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/messaging/ContentCardMapper$Companion;", "", "<init>", "()V", "Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "instance$delegate", "Lkotlin/Lazy;", "getInstance", "()Lcom/adobe/marketing/mobile/messaging/ContentCardMapper;", "getInstance$annotations", "instance"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getInstance$annotations() {
        }

        private Companion() {
        }

        public final ContentCardMapper getInstance() {
            return (ContentCardMapper) ContentCardMapper.instance$delegate.getValue();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final ContentCardSchemaData getContentCardSchemaData(String propositionId) {
        Intrinsics.checkNotNullParameter(propositionId, "");
        if (StringUtils.isNullOrEmpty(propositionId)) {
            return null;
        }
        return this.contentCardSchemaDataMap.get(propositionId);
    }

    public final void storeContentCardSchemaData(ContentCardSchemaData contentCardSchemaData) {
        Intrinsics.checkNotNullParameter(contentCardSchemaData, "");
        if (contentCardSchemaData.parent.propositionReference == null) {
            return;
        }
        Map<String, ContentCardSchemaData> map = this.contentCardSchemaDataMap;
        String uniqueId = contentCardSchemaData.parent.getProposition().getUniqueId();
        Intrinsics.checkNotNullExpressionValue(uniqueId, "");
        map.put(uniqueId, contentCardSchemaData);
    }

    public final void removeContentCardSchemaData(String propositionId) {
        Intrinsics.checkNotNullParameter(propositionId, "");
        this.contentCardSchemaDataMap.remove(propositionId);
    }

    public final void clear$messaging_phoneRelease() {
        this.contentCardSchemaDataMap.clear();
    }

    public static final ContentCardMapper getInstance() {
        return INSTANCE.getInstance();
    }

    public /* synthetic */ ContentCardMapper(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
