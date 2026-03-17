package com.adobe.marketing.mobile.aepcomposeui.uimodels;

import com.adobe.marketing.mobile.messaging.MessagingConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ(\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0016\u0010\b"}, d2 = {"Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "", "", "url", MessagingConstants.ContentCard.UIKeys.DARK_URL, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/adobe/marketing/mobile/aepcomposeui/uimodels/AepImage;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getDarkUrl", "getUrl"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AepImage {
    public static final int $stable = 0;
    private final String darkUrl;
    private final String url;

    public AepImage(String str, String str2) {
        this.url = str;
        this.darkUrl = str2;
    }

    public /* synthetic */ AepImage(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AepImage(url=");
        sb.append(this.url);
        sb.append(", darkUrl=");
        sb.append(this.darkUrl);
        sb.append(')');
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.url;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.darkUrl;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getDarkUrl() {
        return this.darkUrl;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AepImage)) {
            return false;
        }
        AepImage aepImage = (AepImage) other;
        return Intrinsics.areEqual(this.url, aepImage.url) && Intrinsics.areEqual(this.darkUrl, aepImage.darkUrl);
    }

    public final AepImage copy(String url, String darkUrl) {
        return new AepImage(url, darkUrl);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDarkUrl() {
        return this.darkUrl;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public static /* synthetic */ AepImage copy$default(AepImage aepImage, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aepImage.url;
        }
        if ((i & 2) != 0) {
            str2 = aepImage.darkUrl;
        }
        return aepImage.copy(str, str2);
    }

    public AepImage() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
