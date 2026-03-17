package com.appsamurai.storyly.verticalfeed;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\u000f\u0010\u000b"}, d2 = {"Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponent;", "", "", "id", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponentType;", "type", "customPayload", "<init>", "(Ljava/lang/String;Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponentType;Ljava/lang/String;)V", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponentType;", "getType", "()Lcom/appsamurai/storyly/verticalfeed/VerticalFeedItemComponentType;", "getCustomPayload"}, k = 1, mv = {1, 5, 1})
public class VerticalFeedItemComponent {
    private final String customPayload;
    private final String id;
    private final VerticalFeedItemComponentType type;

    public VerticalFeedItemComponent(String str, VerticalFeedItemComponentType verticalFeedItemComponentType, String str2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(verticalFeedItemComponentType, "");
        this.id = str;
        this.type = verticalFeedItemComponentType;
        this.customPayload = str2;
    }

    public final VerticalFeedItemComponentType getType() {
        return this.type;
    }

    public String getId() {
        return this.id;
    }

    public String getCustomPayload() {
        return this.customPayload;
    }
}
