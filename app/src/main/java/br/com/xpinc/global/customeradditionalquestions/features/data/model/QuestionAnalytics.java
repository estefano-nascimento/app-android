package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.squareup.moshi.Json;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJB\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionAnalytics;", "", "", "contentType", "itemId", "itemLabel", "attributionFlow", "taggingVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/QuestionAnalytics;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getContentType", "getItemId", "getItemLabel", "getAttributionFlow", "getTaggingVersion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class QuestionAnalytics {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final String attributionFlow;
    private final String contentType;
    private final String itemId;
    private final String itemLabel;
    private final String taggingVersion;

    public QuestionAnalytics(@Json(name = FirebaseAnalytics.Param.CONTENT_TYPE) String str, @Json(name = FirebaseAnalytics.Param.ITEM_ID) String str2, @Json(name = "item_label") String str3, @Json(name = "attribution_flow") String str4, @Json(name = "tagging_version") String str5) {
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
        StringBuilder sb = new StringBuilder("QuestionAnalytics(contentType=");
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
        int i2 = ColorUtilsCompanion + 37;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = FlutterError + 31;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((this.contentType.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.itemLabel.hashCode()) * 31) + this.attributionFlow.hashCode()) * 31) + this.taggingVersion.hashCode();
        int i4 = FlutterError + 123;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTaggingVersion() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.taggingVersion;
        int i4 = i3 + 41;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String getItemLabel() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.itemLabel;
        int i5 = i3 + 121;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getItemId() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 105;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemId;
        int i5 = i2 + 77;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        throw null;
    }

    public final String getContentType() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 23;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.contentType;
        int i5 = i2 + 69;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getAttributionFlow() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 43;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            str = this.attributionFlow;
            int i4 = 63 / 0;
        } else {
            str = this.attributionFlow;
        }
        int i5 = i2 + 103;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuestionAnalytics)) {
            return false;
        }
        QuestionAnalytics questionAnalytics = (QuestionAnalytics) other;
        if (!Intrinsics.areEqual(this.contentType, questionAnalytics.contentType)) {
            int i2 = FlutterError + 3;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.itemId, questionAnalytics.itemId)) {
            return !(Intrinsics.areEqual(this.itemLabel, questionAnalytics.itemLabel) ^ true) && Intrinsics.areEqual(this.attributionFlow, questionAnalytics.attributionFlow) && Intrinsics.areEqual(this.taggingVersion, questionAnalytics.taggingVersion);
        }
        int i4 = ColorUtilsCompanion + 115;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final QuestionAnalytics copy(@Json(name = FirebaseAnalytics.Param.CONTENT_TYPE) String contentType, @Json(name = FirebaseAnalytics.Param.ITEM_ID) String itemId, @Json(name = "item_label") String itemLabel, @Json(name = "attribution_flow") String attributionFlow, @Json(name = "tagging_version") String taggingVersion) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(contentType, "");
        Intrinsics.checkNotNullParameter(itemId, "");
        Intrinsics.checkNotNullParameter(itemLabel, "");
        Intrinsics.checkNotNullParameter(attributionFlow, "");
        Intrinsics.checkNotNullParameter(taggingVersion, "");
        QuestionAnalytics questionAnalytics = new QuestionAnalytics(contentType, itemId, itemLabel, attributionFlow, taggingVersion);
        int i2 = FlutterError + 13;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return questionAnalytics;
    }

    public final String component5() {
        int i = 2 % 2;
        int i2 = FlutterError + 5;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.taggingVersion;
        if (i3 != 0) {
            int i4 = 98 / 0;
        }
        return str;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 81;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        String str = this.attributionFlow;
        if (i3 == 0) {
            int i4 = 23 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 95;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.itemLabel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 31;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.itemId;
        int i5 = i2 + 99;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 125;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.contentType;
        int i5 = i3 + 105;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 13 / 0;
        }
        return str;
    }

    public static /* synthetic */ QuestionAnalytics copy$default(QuestionAnalytics questionAnalytics, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion;
        int i4 = i3 + 113;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 && (i & 1) != 0) {
            str = questionAnalytics.contentType;
        }
        String str6 = str;
        if ((i & 2) != 0) {
            str2 = questionAnalytics.itemId;
        }
        String str7 = str2;
        if ((i & 4) != 0) {
            int i5 = i3 + 7;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str3 = questionAnalytics.itemLabel;
        }
        String str8 = str3;
        if ((i & 8) != 0) {
            str4 = questionAnalytics.attributionFlow;
            int i7 = FlutterError + 45;
            ColorUtilsCompanion = i7 % 128;
            int i8 = i7 % 2;
        }
        String str9 = str4;
        if ((i & 16) != 0) {
            str5 = questionAnalytics.taggingVersion;
        }
        return questionAnalytics.copy(str6, str7, str8, str9, str5);
    }
}
