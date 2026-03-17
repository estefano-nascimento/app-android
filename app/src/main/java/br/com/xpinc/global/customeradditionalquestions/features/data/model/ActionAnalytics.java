package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;", "", "", "contentType", "itemId", "itemLabel", "attributionFlow", "taggingVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContentType", "getItemId", "getItemLabel", "getAttributionFlow", "getTaggingVersion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActionAnalytics {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final String attributionFlow;
    private final String contentType;
    private final String itemId;
    private final String itemLabel;
    private final String taggingVersion;

    public ActionAnalytics(@Json(name = FirebaseAnalytics.Param.CONTENT_TYPE) String str, @Json(name = FirebaseAnalytics.Param.ITEM_ID) String str2, @Json(name = "item_label") String str3, @Json(name = "attribution_flow") String str4, @Json(name = "tagging_version") String str5) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(str5, "");
        this.contentType = str;
        this.itemId = str2;
        this.itemLabel = str3;
        this.attributionFlow = str4;
        this.taggingVersion = str5;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.contentType;
        String str2 = this.itemId;
        String str3 = this.itemLabel;
        String str4 = this.attributionFlow;
        String str5 = this.taggingVersion;
        StringBuilder sb = new StringBuilder("ActionAnalytics(contentType=");
        sb.append(str);
        sb.append(", itemId=");
        sb.append(str2);
        sb.append(", itemLabel=");
        sb.append(str3);
        sb.append(", attributionFlow=");
        sb.append(str4);
        sb.append(", taggingVersion=");
        sb.append(str5);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return string;
        }
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 83;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.contentType.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.itemLabel.hashCode()) * 31) + this.attributionFlow.hashCode()) * 31) + this.taggingVersion.hashCode();
        int i4 = ColorUtilsCompanion + 97;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 33;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.taggingVersion;
        int i5 = i2 + 119;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getItemLabel() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.itemLabel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getItemId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 67;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.itemId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getContentType() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.contentType;
        int i5 = i3 + 23;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAttributionFlow() {
        int i = 2 % 2;
        int i2 = ColorUtils + 83;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.attributionFlow;
        int i5 = i3 + 115;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionAnalytics)) {
            return false;
        }
        ActionAnalytics actionAnalytics = (ActionAnalytics) other;
        if (!Intrinsics.areEqual(this.contentType, actionAnalytics.contentType)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.itemId, actionAnalytics.itemId)) {
            int i2 = ColorUtils + 97;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.itemLabel, actionAnalytics.itemLabel)) {
            int i4 = ColorUtils + 125;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.attributionFlow, actionAnalytics.attributionFlow) || !Intrinsics.areEqual(this.taggingVersion, actionAnalytics.taggingVersion)) {
            return false;
        }
        int i6 = ColorUtils + 23;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return true;
        }
        throw null;
    }

    public final ActionAnalytics copy(@Json(name = FirebaseAnalytics.Param.CONTENT_TYPE) String contentType, @Json(name = FirebaseAnalytics.Param.ITEM_ID) String itemId, @Json(name = "item_label") String itemLabel, @Json(name = "attribution_flow") String attributionFlow, @Json(name = "tagging_version") String taggingVersion) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentType, "");
        Intrinsics.checkNotNullParameter(itemId, "");
        Intrinsics.checkNotNullParameter(itemLabel, "");
        Intrinsics.checkNotNullParameter(attributionFlow, "");
        Intrinsics.checkNotNullParameter(taggingVersion, "");
        ActionAnalytics actionAnalytics = new ActionAnalytics(contentType, itemId, itemLabel, attributionFlow, taggingVersion);
        int i2 = ColorUtils + 95;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return actionAnalytics;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.taggingVersion;
        if (i3 != 0) {
            int i4 = 39 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        String str = this.attributionFlow;
        int i5 = i3 + 99;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemLabel;
        int i5 = i2 + 121;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemId;
        int i5 = i2 + 97;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.contentType;
        int i5 = i3 + 53;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 74 / 0;
        }
        return str;
    }

    public static /* synthetic */ ActionAnalytics copy$default(ActionAnalytics actionAnalytics, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 121;
        int i4 = i3 % 128;
        ColorUtils = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            int i6 = i4 + 41;
            ColorUtilsCompanion = i6 % 128;
            int i7 = i6 % 2;
            str = actionAnalytics.contentType;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = actionAnalytics.itemId;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            str3 = actionAnalytics.itemLabel;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = actionAnalytics.attributionFlow;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            int i8 = ColorUtilsCompanion + 25;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str5 = actionAnalytics.taggingVersion;
        }
        ActionAnalytics actionAnalyticsCopy = actionAnalytics.copy(str6, str7, str8, str9, str5);
        int i10 = ColorUtils + 93;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return actionAnalyticsCopy;
    }
}
