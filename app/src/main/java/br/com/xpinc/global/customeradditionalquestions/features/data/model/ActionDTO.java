package br.com.xpinc.global.customeradditionalquestions.features.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\r"}, d2 = {"Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;", "", "", "id", "title", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;", "analytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;)Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionDTO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "Lbr/com/xpinc/global/customeradditionalquestions/features/data/model/ActionAnalytics;", "getAnalytics"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ActionDTO {
    private static int ColorUtils = 1;
    private static int FlutterError;
    private final ActionAnalytics analytics;
    private final String id;
    private final String title;

    public ActionDTO(String str, String str2, ActionAnalytics actionAnalytics) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(actionAnalytics, "");
        this.id = str;
        this.title = str2;
        this.analytics = actionAnalytics;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        ActionAnalytics actionAnalytics = this.analytics;
        StringBuilder sb = new StringBuilder("ActionDTO(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", analytics=");
        sb.append(actionAnalytics);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 37;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtils + 99;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((this.id.hashCode() * 31) + this.title.hashCode()) * 31) + this.analytics.hashCode();
        int i4 = FlutterError + 5;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 11;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.title;
            int i4 = 29 / 0;
        } else {
            str = this.title;
        }
        int i5 = i2 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 39;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.id;
        int i5 = i2 + 51;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 2 / 0;
        }
        return str;
    }

    public final ActionAnalytics getAnalytics() {
        int i = 2 % 2;
        int i2 = ColorUtils + 105;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ActionAnalytics actionAnalytics = this.analytics;
        int i5 = i3 + 71;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return actionAnalytics;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ActionDTO)) {
            int i2 = FlutterError + 55;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        ActionDTO actionDTO = (ActionDTO) other;
        if (!Intrinsics.areEqual(this.id, actionDTO.id)) {
            return false;
        }
        if (Intrinsics.areEqual(this.title, actionDTO.title)) {
            return Intrinsics.areEqual(this.analytics, actionDTO.analytics);
        }
        int i4 = ColorUtils + 55;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final ActionDTO copy(String id, String title, ActionAnalytics analytics) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        ActionDTO actionDTO = new ActionDTO(id, title, analytics);
        int i2 = FlutterError + 105;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return actionDTO;
        }
        throw null;
    }

    public final ActionAnalytics component3() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        ActionAnalytics actionAnalytics = this.analytics;
        int i5 = i3 + 45;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return actionAnalytics;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 97;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 81;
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
        int i2 = ColorUtils + 101;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 != 0) {
            throw null;
        }
        String str = this.id;
        int i4 = i3 + 105;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public static /* synthetic */ ActionDTO copy$default(ActionDTO actionDTO, String str, String str2, ActionAnalytics actionAnalytics, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 43;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            int i6 = i3 + 23;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            str = actionDTO.id;
        }
        if ((i & 2) != 0) {
            int i8 = i3 + 111;
            ColorUtils = i8 % 128;
            int i9 = i8 % 2;
            str2 = actionDTO.title;
        }
        if ((i & 4) != 0) {
            int i10 = ColorUtils + 83;
            FlutterError = i10 % 128;
            if (i10 % 2 != 0) {
                actionAnalytics = actionDTO.analytics;
                int i11 = 73 / 0;
            } else {
                actionAnalytics = actionDTO.analytics;
            }
        }
        return actionDTO.copy(str, str2, actionAnalytics);
    }
}
