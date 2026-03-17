package com.xpinc.soma.stepper.models;

import com.xpinc.soma.stepper.models.SomaStepAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0012J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0019J\u0012\u0010\u001d\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0019Jl\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0012R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u0014R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0012R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u0017R\u001a\u0010\n\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010.\u001a\u0004\b/\u0010\u0019R\u001a\u0010\f\u001a\u00020\u000b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u00100\u001a\u0004\b1\u0010\u001bR\u001c\u0010\r\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010.\u001a\u0004\b2\u0010\u0019R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010.\u001a\u0004\b3\u0010\u0019"}, d2 = {"Lcom/xpinc/soma/stepper/models/SomaStepVO;", "", "", "title", "Lcom/xpinc/soma/stepper/models/SomaStepDescription;", "description", "date", "", "icon", "Lcom/xpinc/soma/stepper/models/SomaStepStatus;", "status", "Lcom/xpinc/soma/stepper/models/SomaStepAction;", "action", "previousStepStatus", "nextStepStatus", "<init>", "(Ljava/lang/String;Lcom/xpinc/soma/stepper/models/SomaStepDescription;Ljava/lang/String;Ljava/lang/Integer;Lcom/xpinc/soma/stepper/models/SomaStepStatus;Lcom/xpinc/soma/stepper/models/SomaStepAction;Lcom/xpinc/soma/stepper/models/SomaStepStatus;Lcom/xpinc/soma/stepper/models/SomaStepStatus;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/xpinc/soma/stepper/models/SomaStepDescription;", "component3", "component4", "()Ljava/lang/Integer;", "component5", "()Lcom/xpinc/soma/stepper/models/SomaStepStatus;", "component6", "()Lcom/xpinc/soma/stepper/models/SomaStepAction;", "component7", "component8", "copy", "(Ljava/lang/String;Lcom/xpinc/soma/stepper/models/SomaStepDescription;Ljava/lang/String;Ljava/lang/Integer;Lcom/xpinc/soma/stepper/models/SomaStepStatus;Lcom/xpinc/soma/stepper/models/SomaStepAction;Lcom/xpinc/soma/stepper/models/SomaStepStatus;Lcom/xpinc/soma/stepper/models/SomaStepStatus;)Lcom/xpinc/soma/stepper/models/SomaStepVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTitle", "Lcom/xpinc/soma/stepper/models/SomaStepDescription;", "getDescription", "getDate", "Ljava/lang/Integer;", "getIcon", "Lcom/xpinc/soma/stepper/models/SomaStepStatus;", "getStatus", "Lcom/xpinc/soma/stepper/models/SomaStepAction;", "getAction", "getPreviousStepStatus", "getNextStepStatus"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaStepVO {
    private final SomaStepAction action;
    private final String date;
    private final SomaStepDescription description;
    private final Integer icon;
    private final SomaStepStatus nextStepStatus;
    private final SomaStepStatus previousStepStatus;
    private final SomaStepStatus status;
    private final String title;

    public SomaStepVO(String str, SomaStepDescription somaStepDescription, String str2, Integer num, SomaStepStatus somaStepStatus, SomaStepAction somaStepAction, SomaStepStatus somaStepStatus2, SomaStepStatus somaStepStatus3) {
        Intrinsics.checkNotNullParameter(somaStepStatus, "");
        Intrinsics.checkNotNullParameter(somaStepAction, "");
        this.title = str;
        this.description = somaStepDescription;
        this.date = str2;
        this.icon = num;
        this.status = somaStepStatus;
        this.action = somaStepAction;
        this.previousStepStatus = somaStepStatus2;
        this.nextStepStatus = somaStepStatus3;
    }

    public /* synthetic */ SomaStepVO(String str, SomaStepDescription somaStepDescription, String str2, Integer num, SomaStepStatus somaStepStatus, SomaStepAction somaStepAction, SomaStepStatus somaStepStatus2, SomaStepStatus somaStepStatus3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : somaStepDescription, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : num, somaStepStatus, (i & 32) != 0 ? SomaStepAction.NoneAction.INSTANCE : somaStepAction, (i & 64) != 0 ? null : somaStepStatus2, (i & 128) != 0 ? null : somaStepStatus3);
    }

    public final String toString() {
        String str = this.title;
        SomaStepDescription somaStepDescription = this.description;
        String str2 = this.date;
        Integer num = this.icon;
        SomaStepStatus somaStepStatus = this.status;
        SomaStepAction somaStepAction = this.action;
        SomaStepStatus somaStepStatus2 = this.previousStepStatus;
        SomaStepStatus somaStepStatus3 = this.nextStepStatus;
        StringBuilder sb = new StringBuilder("SomaStepVO(title=");
        sb.append(str);
        sb.append(", description=");
        sb.append(somaStepDescription);
        sb.append(", date=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(num);
        sb.append(", status=");
        sb.append(somaStepStatus);
        sb.append(", action=");
        sb.append(somaStepAction);
        sb.append(", previousStepStatus=");
        sb.append(somaStepStatus2);
        sb.append(", nextStepStatus=");
        sb.append(somaStepStatus3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.title;
        int iHashCode = str == null ? 0 : str.hashCode();
        SomaStepDescription somaStepDescription = this.description;
        int iHashCode2 = somaStepDescription == null ? 0 : somaStepDescription.hashCode();
        String str2 = this.date;
        int iHashCode3 = str2 == null ? 0 : str2.hashCode();
        Integer num = this.icon;
        int iHashCode4 = num == null ? 0 : num.hashCode();
        int iHashCode5 = this.status.hashCode();
        int iHashCode6 = this.action.hashCode();
        SomaStepStatus somaStepStatus = this.previousStepStatus;
        int iHashCode7 = somaStepStatus == null ? 0 : somaStepStatus.hashCode();
        SomaStepStatus somaStepStatus2 = this.nextStepStatus;
        return (((((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + (somaStepStatus2 != null ? somaStepStatus2.hashCode() : 0);
    }

    public final String getTitle() {
        return this.title;
    }

    public final SomaStepStatus getStatus() {
        return this.status;
    }

    public final SomaStepStatus getPreviousStepStatus() {
        return this.previousStepStatus;
    }

    public final SomaStepStatus getNextStepStatus() {
        return this.nextStepStatus;
    }

    public final Integer getIcon() {
        return this.icon;
    }

    public final SomaStepDescription getDescription() {
        return this.description;
    }

    public final String getDate() {
        return this.date;
    }

    public final SomaStepAction getAction() {
        return this.action;
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaStepVO)) {
            return false;
        }
        SomaStepVO somaStepVO = (SomaStepVO) other;
        return Intrinsics.areEqual(this.title, somaStepVO.title) && Intrinsics.areEqual(this.description, somaStepVO.description) && Intrinsics.areEqual(this.date, somaStepVO.date) && Intrinsics.areEqual(this.icon, somaStepVO.icon) && this.status == somaStepVO.status && Intrinsics.areEqual(this.action, somaStepVO.action) && this.previousStepStatus == somaStepVO.previousStepStatus && this.nextStepStatus == somaStepVO.nextStepStatus;
    }

    public final SomaStepVO copy(String title, SomaStepDescription description, String date, Integer icon, SomaStepStatus status, SomaStepAction action, SomaStepStatus previousStepStatus, SomaStepStatus nextStepStatus) {
        Intrinsics.checkNotNullParameter(status, "");
        Intrinsics.checkNotNullParameter(action, "");
        return new SomaStepVO(title, description, date, icon, status, action, previousStepStatus, nextStepStatus);
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final SomaStepStatus getNextStepStatus() {
        return this.nextStepStatus;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final SomaStepStatus getPreviousStepStatus() {
        return this.previousStepStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SomaStepAction getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final SomaStepStatus getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SomaStepDescription getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }
}
