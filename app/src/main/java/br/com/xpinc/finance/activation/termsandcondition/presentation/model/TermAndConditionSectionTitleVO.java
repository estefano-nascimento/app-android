package br.com.xpinc.finance.activation.termsandcondition.presentation.model;

import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\tJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b"}, d2 = {"Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionSectionTitleVO;", "Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionListElementVO;", "", "titleRes", "Ljava/util/UUID;", "id", "<init>", "(ILjava/util/UUID;)V", "component1", "()I", "component2", "()Ljava/util/UUID;", "copy", "(ILjava/util/UUID;)Lbr/com/xpinc/finance/activation/termsandcondition/presentation/model/TermAndConditionSectionTitleVO;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "I", "getTitleRes", "Ljava/util/UUID;", "getId"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class TermAndConditionSectionTitleVO implements TermAndConditionListElementVO {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final UUID id;
    private final int titleRes;

    public TermAndConditionSectionTitleVO(int i, UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "");
        this.titleRes = i;
        this.id = uuid;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ TermAndConditionSectionTitleVO(int i, UUID uuid, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i2 & 2) != 0) {
            int i3 = ColorUtils + 93;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                uuid = UUID.randomUUID();
                int i4 = ColorUtils + 51;
                ColorUtilsCompanion = i4 % 128;
                int i5 = i4 % 2;
                int i6 = 2 % 2;
            } else {
                UUID.randomUUID();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        this(i, uuid);
    }

    public final String toString() {
        int i = 2 % 2;
        int i2 = this.titleRes;
        UUID uuid = this.id;
        StringBuilder sb = new StringBuilder("TermAndConditionSectionTitleVO(titleRes=");
        sb.append(i2);
        sb.append(", id=");
        sb.append(uuid);
        sb.append(")");
        String string = sb.toString();
        int i3 = ColorUtilsCompanion + 121;
        ColorUtils = i3 % 128;
        if (i3 % 2 == 0) {
            return string;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 15;
        ColorUtils = i2 % 128;
        int iHashCode = i2 % 2 != 0 ? (this.titleRes / 2) % this.id.hashCode() : (this.titleRes * 31) + this.id.hashCode();
        int i3 = ColorUtils + 93;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return iHashCode;
    }

    public final int getTitleRes() {
        int i = 2 % 2;
        int i2 = ColorUtils;
        int i3 = i2 + 81;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = this.titleRes;
        int i5 = i2 + 111;
        ColorUtilsCompanion = i5 % 128;
        int i6 = i5 % 2;
        return i4;
    }

    @Override // br.com.xpinc.finance.activation.termsandcondition.presentation.model.TermAndConditionListElementVO
    public final UUID getId() {
        int i = 2 % 2;
        int i2 = ColorUtils + 89;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        UUID uuid = this.id;
        int i5 = i3 + 5;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return uuid;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = ColorUtilsCompanion + 39;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (!(other instanceof TermAndConditionSectionTitleVO)) {
            return false;
        }
        TermAndConditionSectionTitleVO termAndConditionSectionTitleVO = (TermAndConditionSectionTitleVO) other;
        if (this.titleRes != termAndConditionSectionTitleVO.titleRes) {
            return false;
        }
        if (Intrinsics.areEqual(this.id, termAndConditionSectionTitleVO.id)) {
            return true;
        }
        int i4 = ColorUtilsCompanion + 39;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return false;
    }

    public final TermAndConditionSectionTitleVO copy(int titleRes, UUID id) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        TermAndConditionSectionTitleVO termAndConditionSectionTitleVO = new TermAndConditionSectionTitleVO(titleRes, id);
        int i2 = ColorUtils + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return termAndConditionSectionTitleVO;
    }

    public final UUID component2() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        int i3 = i2 % 128;
        ColorUtilsCompanion = i3;
        int i4 = i2 % 2;
        UUID uuid = this.id;
        int i5 = i3 + 35;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0) {
            return uuid;
        }
        throw null;
    }

    public final int component1() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 97;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = this.titleRes;
        int i6 = i2 + 89;
        ColorUtils = i6 % 128;
        if (i6 % 2 == 0) {
            return i5;
        }
        throw null;
    }

    public static /* synthetic */ TermAndConditionSectionTitleVO copy$default(TermAndConditionSectionTitleVO termAndConditionSectionTitleVO, int i, UUID uuid, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = ColorUtilsCompanion;
        int i5 = i4 + 23;
        ColorUtils = i5 % 128;
        if (i5 % 2 == 0 && (i2 & 1) != 0) {
            i = termAndConditionSectionTitleVO.titleRes;
        }
        if ((i2 & 2) != 0) {
            int i6 = i4 + 111;
            ColorUtils = i6 % 128;
            int i7 = i6 % 2;
            uuid = termAndConditionSectionTitleVO.id;
        }
        return termAndConditionSectionTitleVO.copy(i, uuid);
    }
}
