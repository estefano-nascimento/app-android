package br.com.xpinc.mobile.commons.dynamiclink.models;

import com.google.firebase.dynamiclinks.DynamicLink;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\rJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013JJ\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b!\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u001c\u0010\t\u001a\u0004\u0018\u00010\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/dynamiclink/models/DynamicLinkModel;", "", "", DynamicLink.Builder.KEY_LINK, "iosBundleId", "domainUrlPrefix", "Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;", "socialMetaTag", "Lbr/com/xpinc/mobile/commons/dynamiclink/models/GoogleAnalyticsModel;", "googleAnalyticsModel", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;Lbr/com/xpinc/mobile/commons/dynamiclink/models/GoogleAnalyticsModel;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;", "component5", "()Lbr/com/xpinc/mobile/commons/dynamiclink/models/GoogleAnalyticsModel;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;Lbr/com/xpinc/mobile/commons/dynamiclink/models/GoogleAnalyticsModel;)Lbr/com/xpinc/mobile/commons/dynamiclink/models/DynamicLinkModel;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getLink", "getIosBundleId", "getDomainUrlPrefix", "Lbr/com/xpinc/mobile/commons/dynamiclink/models/SocialMetaTag;", "getSocialMetaTag", "Lbr/com/xpinc/mobile/commons/dynamiclink/models/GoogleAnalyticsModel;", "getGoogleAnalyticsModel"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DynamicLinkModel {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final String domainUrlPrefix;
    private final GoogleAnalyticsModel googleAnalyticsModel;
    private final String iosBundleId;
    private final String link;
    private final SocialMetaTag socialMetaTag;

    public DynamicLinkModel(String str, String str2, String str3, SocialMetaTag socialMetaTag, GoogleAnalyticsModel googleAnalyticsModel) {
        Intrinsics.checkNotNullParameter(str, "");
        this.link = str;
        this.iosBundleId = str2;
        this.domainUrlPrefix = str3;
        this.socialMetaTag = socialMetaTag;
        this.googleAnalyticsModel = googleAnalyticsModel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DynamicLinkModel(String str, String str2, String str3, SocialMetaTag socialMetaTag, GoogleAnalyticsModel googleAnalyticsModel, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5;
        SocialMetaTag socialMetaTag2;
        GoogleAnalyticsModel googleAnalyticsModel2;
        if ((i & 2) != 0) {
            int i2 = FlutterError + 97;
            ColorUtils = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 2 % 2;
            }
            str4 = null;
        } else {
            str4 = str2;
        }
        if ((i & 4) != 0) {
            int i4 = FlutterError + 101;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 2 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        if ((i & 8) != 0) {
            int i7 = ColorUtils + 37;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            socialMetaTag2 = null;
        } else {
            socialMetaTag2 = socialMetaTag;
        }
        if ((i & 16) != 0) {
            int i9 = 2 % 2;
            googleAnalyticsModel2 = null;
        } else {
            googleAnalyticsModel2 = googleAnalyticsModel;
        }
        this(str, str4, str5, socialMetaTag2, googleAnalyticsModel2);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.link;
        String str2 = this.iosBundleId;
        String str3 = this.domainUrlPrefix;
        SocialMetaTag socialMetaTag = this.socialMetaTag;
        GoogleAnalyticsModel googleAnalyticsModel = this.googleAnalyticsModel;
        StringBuilder sb = new StringBuilder("DynamicLinkModel(link=");
        sb.append(str);
        sb.append(", iosBundleId=");
        sb.append(str2);
        sb.append(", domainUrlPrefix=");
        sb.append(str3);
        sb.append(", socialMetaTag=");
        sb.append(socialMetaTag);
        sb.append(", googleAnalyticsModel=");
        sb.append(googleAnalyticsModel);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 125;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        int iHashCode3 = this.link.hashCode();
        String str = this.iosBundleId;
        int iHashCode4 = str == null ? 0 : str.hashCode();
        String str2 = this.domainUrlPrefix;
        if (str2 == null) {
            int i2 = ColorUtils + 19;
            int i3 = i2 % 128;
            FlutterError = i3;
            iHashCode = i2 % 2 == 0 ? 1 : 0;
            int i4 = i3 + 67;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        } else {
            iHashCode = str2.hashCode();
        }
        SocialMetaTag socialMetaTag = this.socialMetaTag;
        if (socialMetaTag == null) {
            int i6 = FlutterError + 73;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = socialMetaTag.hashCode();
        }
        GoogleAnalyticsModel googleAnalyticsModel = this.googleAnalyticsModel;
        return (((((((iHashCode3 * 31) + iHashCode4) * 31) + iHashCode) * 31) + iHashCode2) * 31) + (googleAnalyticsModel != null ? googleAnalyticsModel.hashCode() : 0);
    }

    public final SocialMetaTag getSocialMetaTag() {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        SocialMetaTag socialMetaTag = this.socialMetaTag;
        if (i3 != 0) {
            int i4 = 36 / 0;
        }
        return socialMetaTag;
    }

    public final String getLink() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 17;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 33;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String getIosBundleId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 111;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.iosBundleId;
        int i5 = i3 + 89;
        ColorUtils = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 3 / 0;
        }
        return str;
    }

    public final GoogleAnalyticsModel getGoogleAnalyticsModel() {
        GoogleAnalyticsModel googleAnalyticsModel;
        int i = 2 % 2;
        int i2 = FlutterError + 59;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            googleAnalyticsModel = this.googleAnalyticsModel;
            int i4 = 38 / 0;
        } else {
            googleAnalyticsModel = this.googleAnalyticsModel;
        }
        int i5 = i3 + 57;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return googleAnalyticsModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getDomainUrlPrefix() {
        int i = 2 % 2;
        int i2 = FlutterError + 109;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.domainUrlPrefix;
        int i5 = i3 + 65;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ColorUtils + 5;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof DynamicLinkModel)) {
            int i4 = i3 + 31;
            ColorUtils = i4 % 128;
            return i4 % 2 != 0;
        }
        DynamicLinkModel dynamicLinkModel = (DynamicLinkModel) other;
        if (!Intrinsics.areEqual(this.link, dynamicLinkModel.link)) {
            int i5 = ColorUtils + 65;
            FlutterError = i5 % 128;
            return i5 % 2 == 0;
        }
        if (!Intrinsics.areEqual(this.iosBundleId, dynamicLinkModel.iosBundleId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.domainUrlPrefix, dynamicLinkModel.domainUrlPrefix)) {
            int i6 = ColorUtils + 75;
            FlutterError = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.socialMetaTag, dynamicLinkModel.socialMetaTag)) {
            return false;
        }
        if (Intrinsics.areEqual(this.googleAnalyticsModel, dynamicLinkModel.googleAnalyticsModel)) {
            return true;
        }
        int i8 = FlutterError + 53;
        ColorUtils = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final DynamicLinkModel copy(String link, String iosBundleId, String domainUrlPrefix, SocialMetaTag socialMetaTag, GoogleAnalyticsModel googleAnalyticsModel) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(link, "");
        DynamicLinkModel dynamicLinkModel = new DynamicLinkModel(link, iosBundleId, domainUrlPrefix, socialMetaTag, googleAnalyticsModel);
        int i2 = ColorUtils + 53;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return dynamicLinkModel;
    }

    public final GoogleAnalyticsModel component5() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 77;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        GoogleAnalyticsModel googleAnalyticsModel = this.googleAnalyticsModel;
        int i5 = i2 + 31;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return googleAnalyticsModel;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final SocialMetaTag component4() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 109;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        SocialMetaTag socialMetaTag = this.socialMetaTag;
        int i4 = i2 + 75;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return socialMetaTag;
        }
        obj.hashCode();
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.domainUrlPrefix;
        int i4 = i3 + 101;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 43;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.iosBundleId;
        }
        int i3 = 2 / 0;
        return this.iosBundleId;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 51;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.link;
        int i5 = i2 + 35;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ DynamicLinkModel copy$default(DynamicLinkModel dynamicLinkModel, String str, String str2, String str3, SocialMetaTag socialMetaTag, GoogleAnalyticsModel googleAnalyticsModel, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 9;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0 ? (i & 1) != 0 : (i & 1) != 0) {
            int i5 = i3 + 101;
            FlutterError = i5 % 128;
            int i6 = i5 % 2;
            str = dynamicLinkModel.link;
            if (i6 == 0) {
                int i7 = 56 / 0;
            }
        }
        String str4 = str;
        if ((i & 2) != 0) {
            str2 = dynamicLinkModel.iosBundleId;
        }
        String str5 = str2;
        if ((i & 4) != 0) {
            str3 = dynamicLinkModel.domainUrlPrefix;
        }
        String str6 = str3;
        if ((i & 8) != 0) {
            socialMetaTag = dynamicLinkModel.socialMetaTag;
        }
        SocialMetaTag socialMetaTag2 = socialMetaTag;
        if ((i & 16) != 0) {
            int i8 = FlutterError + 3;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            googleAnalyticsModel = dynamicLinkModel.googleAnalyticsModel;
        }
        DynamicLinkModel dynamicLinkModelCopy = dynamicLinkModel.copy(str4, str5, str6, socialMetaTag2, googleAnalyticsModel);
        int i10 = FlutterError + 123;
        ColorUtils = i10 % 128;
        int i11 = i10 % 2;
        return dynamicLinkModelCopy;
    }
}
