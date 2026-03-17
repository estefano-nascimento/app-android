package com.xpinc.soma.feedback.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ@\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001e\u0010\u000b"}, d2 = {"Lcom/xpinc/soma/feedback/model/SomaFeedbackVO;", "", "", "title", "message", "", "iconRes", "iconColor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/lang/Integer;", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/xpinc/soma/feedback/model/SomaFeedbackVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "getMessage", "Ljava/lang/Integer;", "getIconRes", "getIconColor"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaFeedbackVO {
    private final String iconColor;
    private final Integer iconRes;
    private final String message;
    private final String title;

    public SomaFeedbackVO(String str, String str2, Integer num, String str3) {
        this.title = str;
        this.message = str2;
        this.iconRes = num;
        this.iconColor = str3;
    }

    public /* synthetic */ SomaFeedbackVO(String str, String str2, Integer num, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : str3);
    }

    public final String toString() {
        String str = this.title;
        String str2 = this.message;
        Integer num = this.iconRes;
        String str3 = this.iconColor;
        StringBuilder sb = new StringBuilder("SomaFeedbackVO(title=");
        sb.append(str);
        sb.append(", message=");
        sb.append(str2);
        sb.append(", iconRes=");
        sb.append(num);
        sb.append(", iconColor=");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.message;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        Integer num = this.iconRes;
        int iHashCode3 = num == null ? 0 : num.hashCode();
        String str3 = this.iconColor;
        return (((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + (str3 != null ? str3.hashCode() : 0);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getMessage() {
        return this.message;
    }

    public final Integer getIconRes() {
        return this.iconRes;
    }

    public final String getIconColor() {
        return this.iconColor;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaFeedbackVO)) {
            return false;
        }
        SomaFeedbackVO somaFeedbackVO = (SomaFeedbackVO) other;
        return Intrinsics.areEqual(this.title, somaFeedbackVO.title) && Intrinsics.areEqual(this.message, somaFeedbackVO.message) && Intrinsics.areEqual(this.iconRes, somaFeedbackVO.iconRes) && Intrinsics.areEqual(this.iconColor, somaFeedbackVO.iconColor);
    }

    public final SomaFeedbackVO copy(String title, String message, Integer iconRes, String iconColor) {
        return new SomaFeedbackVO(title, message, iconRes, iconColor);
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIconColor() {
        return this.iconColor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public static /* synthetic */ SomaFeedbackVO copy$default(SomaFeedbackVO somaFeedbackVO, String str, String str2, Integer num, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = somaFeedbackVO.title;
        }
        if ((i & 2) != 0) {
            str2 = somaFeedbackVO.message;
        }
        if ((i & 4) != 0) {
            num = somaFeedbackVO.iconRes;
        }
        if ((i & 8) != 0) {
            str3 = somaFeedbackVO.iconColor;
        }
        return somaFeedbackVO.copy(str, str2, num, str3);
    }

    public SomaFeedbackVO() {
        this(null, null, null, null, 15, null);
    }
}
