package br.com.xpinc.finance.activation.termsandcondition.presentation.model;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000bJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ8\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001d\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001e\u0010\u000bR\u001a\u0010\u0007\u001a\u00020\u00068\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionVO;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVO;", "", "termId", "title", "subtitle", "Ljava/util/UUID;", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/UUID;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getTermId", "getTitle", "getSubtitle", "Ljava/util/UUID;", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermAndConditionVO implements TermAndConditionListElementVO {
    private static int ColorUtils = 1;
    private static int IsEnabledMessageCompanion;
    private final UUID id;
    private final String subtitle;
    private final String termId;
    private final String title;

    public TermAndConditionVO(String str, String str2, String str3, UUID uuid) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(uuid, "");
        this.termId = str;
        this.title = str2;
        this.subtitle = str3;
        this.id = uuid;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TermAndConditionVO(String str, String str2, String str3, UUID uuid, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 8) != 0) {
            int i2 = IsEnabledMessageCompanion + 19;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            uuid = UUID.randomUUID();
            int i4 = IsEnabledMessageCompanion + 35;
            ColorUtils = i4 % 128;
            if (i4 % 2 != 0) {
                int i5 = 2 % 2;
            }
        }
        this(str, str2, str3, uuid);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.termId;
        String str2 = this.title;
        String str3 = this.subtitle;
        UUID uuid = this.id;
        StringBuilder sb = new StringBuilder("TermAndConditionVO(termId=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", subtitle=");
        sb.append(str3);
        sb.append(", id=");
        sb.append(uuid);
        sb.append(")");
        String string = sb.toString();
        int i2 = ColorUtils + 115;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 63 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 49;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 == 0 ? (((((this.termId.hashCode() / 43) >>> this.title.hashCode()) % 62) % this.subtitle.hashCode()) / 121) >>> this.id.hashCode() : (((((this.termId.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.id.hashCode();
        int i3 = ColorUtils + 63;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 3;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.title;
        int i5 = i3 + 87;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTermId() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 21;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.termId;
        int i5 = i2 + 51;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getSubtitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        ColorUtils = i2 % 128;
        if (i2 % 2 != 0) {
            return this.subtitle;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionListElementVO
    public final UUID getId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        ColorUtils = i3;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        UUID uuid = this.id;
        int i4 = i3 + 113;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return uuid;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtils + 65;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TermAndConditionVO)) {
            return false;
        }
        TermAndConditionVO termAndConditionVO = (TermAndConditionVO) other;
        if (Intrinsics.areEqual(this.termId, termAndConditionVO.termId)) {
            return Intrinsics.areEqual(this.title, termAndConditionVO.title) && !(Intrinsics.areEqual(this.subtitle, termAndConditionVO.subtitle) ^ true) && Intrinsics.areEqual(this.id, termAndConditionVO.id);
        }
        int i4 = IsEnabledMessageCompanion + 29;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final TermAndConditionVO copy(String termId, String title, String subtitle, UUID id) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(termId, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(id, "");
        TermAndConditionVO termAndConditionVO = new TermAndConditionVO(termId, title, subtitle, id);
        int i2 = IsEnabledMessageCompanion + 85;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return termAndConditionVO;
    }

    public final UUID component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 105;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        UUID uuid = this.id;
        int i4 = i2 + 99;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return uuid;
        }
        throw null;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 63;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        String str;
        int i = 2 % 2;
        int i2 = ColorUtils + 11;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            str = this.title;
            int i4 = 75 / 0;
        } else {
            str = this.title;
        }
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = ColorUtils + 75;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.termId;
        int i5 = i3 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public static /* synthetic */ TermAndConditionVO copy$default(TermAndConditionVO termAndConditionVO, String str, String str2, String str3, UUID uuid, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtils;
        int i4 = i3 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0 ? (i & 1) != 0 : (i & 1) != 0) {
            str = termAndConditionVO.termId;
        }
        if ((i & 2) != 0) {
            int i5 = i3 + 57;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            str2 = termAndConditionVO.title;
        }
        if ((i & 4) != 0) {
            str3 = termAndConditionVO.subtitle;
        }
        if ((i & 8) != 0) {
            uuid = termAndConditionVO.id;
        }
        return termAndConditionVO.copy(str, str2, str3, uuid);
    }
}
