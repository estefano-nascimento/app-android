package br.com.xpinc.acquisition.components.riskgenius.model;

import br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO;
import br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\\\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u00038\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b%\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b&\u0010\u0010R\u001a\u0010\u0007\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b'\u0010\u0010R\u001a\u0010\t\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b\t\u0010\u0015R\u001a\u0010\n\u001a\u00020\b8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010(\u001a\u0004\b)\u0010\u0015R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b8\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b+\u0010\u0018"}, d2 = {"Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionComponentVO;", "Lbr/com/xpinc/acquisition/components/model/vo/AcquisitionDependencyVO;", "", "uniqueId", "classOrAsset", "ticker", "termClass", "", "isScheduledOrder", "shouldAuthorize", "", "notifyIds", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "component7", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;)Lbr/com/xpinc/acquisition/components/riskgenius/model/AcquisitionRiskGeniusBottomSheetVO;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getUniqueId", "getClassOrAsset", "getTicker", "getTermClass", "Z", "getShouldAuthorize", "Ljava/util/List;", "getNotifyIds"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AcquisitionRiskGeniusBottomSheetVO implements AcquisitionComponentVO, AcquisitionDependencyVO {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;
    private final String classOrAsset;
    private final boolean isScheduledOrder;
    private final List<String> notifyIds;
    private final boolean shouldAuthorize;
    private final String termClass;
    private final String ticker;
    private final String uniqueId;

    public AcquisitionRiskGeniusBottomSheetVO(String str, String str2, String str3, String str4, boolean z, boolean z2, List<String> list) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        this.uniqueId = str;
        this.classOrAsset = str2;
        this.ticker = str3;
        this.termClass = str4;
        this.isScheduledOrder = z;
        this.shouldAuthorize = z2;
        this.notifyIds = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.uniqueId;
        String str2 = this.classOrAsset;
        String str3 = this.ticker;
        String str4 = this.termClass;
        boolean z = this.isScheduledOrder;
        boolean z2 = this.shouldAuthorize;
        List<String> list = this.notifyIds;
        StringBuilder sb = new StringBuilder("AcquisitionRiskGeniusBottomSheetVO(uniqueId=");
        sb.append(str);
        sb.append(", classOrAsset=");
        sb.append(str2);
        sb.append(", ticker=");
        sb.append(str3);
        sb.append(", termClass=");
        sb.append(str4);
        sb.append(", isScheduledOrder=");
        sb.append(z);
        sb.append(", shouldAuthorize=");
        sb.append(z2);
        sb.append(", notifyIds=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 107;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final boolean isScheduledOrder() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 39;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.isScheduledOrder;
        int i5 = i2 + 27;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.uniqueId.hashCode() * 31) + this.classOrAsset.hashCode()) * 31) + this.ticker.hashCode()) * 31) + this.termClass.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.isScheduledOrder)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.shouldAuthorize)) * 31) + this.notifyIds.hashCode();
        int i4 = IsEnabledMessageCompanion + 51;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return iHashCode;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionComponentVO
    public final String getUniqueId() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 61;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.uniqueId;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getTicker() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 29;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.ticker;
        int i5 = i2 + 125;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String getTermClass() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 5;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.termClass;
        int i5 = i2 + 55;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 63 / 0;
        }
        return str;
    }

    public final boolean getShouldAuthorize() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.shouldAuthorize;
        int i4 = i3 + 95;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    @Override // br.com.xpinc.acquisition.components.model.vo.AcquisitionDependencyVO
    public final List<String> getNotifyIds() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.notifyIds;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String getClassOrAsset() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 35;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.classOrAsset;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 47;
            IsEnabledMessage = i2 % 128;
            return i2 % 2 != 0;
        }
        Object obj = null;
        if (!(other instanceof AcquisitionRiskGeniusBottomSheetVO)) {
            int i3 = IsEnabledMessageCompanion + 43;
            IsEnabledMessage = i3 % 128;
            if (i3 % 2 != 0) {
                return false;
            }
            obj.hashCode();
            throw null;
        }
        AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO = (AcquisitionRiskGeniusBottomSheetVO) other;
        if (!Intrinsics.areEqual(this.uniqueId, acquisitionRiskGeniusBottomSheetVO.uniqueId) || !Intrinsics.areEqual(this.classOrAsset, acquisitionRiskGeniusBottomSheetVO.classOrAsset)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.ticker, acquisitionRiskGeniusBottomSheetVO.ticker)) {
            int i4 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i4 % 128;
            return i4 % 2 != 0;
        }
        if (!Intrinsics.areEqual(this.termClass, acquisitionRiskGeniusBottomSheetVO.termClass)) {
            int i5 = IsEnabledMessage + 99;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
            return false;
        }
        if (this.isScheduledOrder == acquisitionRiskGeniusBottomSheetVO.isScheduledOrder) {
            return this.shouldAuthorize == acquisitionRiskGeniusBottomSheetVO.shouldAuthorize && !(Intrinsics.areEqual(this.notifyIds, acquisitionRiskGeniusBottomSheetVO.notifyIds) ^ true);
        }
        int i7 = IsEnabledMessageCompanion + 13;
        IsEnabledMessage = i7 % 128;
        if (i7 % 2 != 0) {
            return false;
        }
        throw null;
    }

    public final AcquisitionRiskGeniusBottomSheetVO copy(String uniqueId, String classOrAsset, String ticker, String termClass, boolean isScheduledOrder, boolean shouldAuthorize, List<String> notifyIds) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(uniqueId, "");
        Intrinsics.checkNotNullParameter(classOrAsset, "");
        Intrinsics.checkNotNullParameter(ticker, "");
        Intrinsics.checkNotNullParameter(termClass, "");
        Intrinsics.checkNotNullParameter(notifyIds, "");
        AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO = new AcquisitionRiskGeniusBottomSheetVO(uniqueId, classOrAsset, ticker, termClass, isScheduledOrder, shouldAuthorize, notifyIds);
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return acquisitionRiskGeniusBottomSheetVO;
    }

    public final List<String> component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 73;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.notifyIds;
        int i5 = i2 + 29;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component6() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 101;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        if (i2 % 2 == 0) {
            z = this.shouldAuthorize;
            int i4 = 97 / 0;
        } else {
            z = this.shouldAuthorize;
        }
        int i5 = i3 + 43;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final boolean component5() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            return this.isScheduledOrder;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 123;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.termClass;
        if (i3 == 0) {
            int i4 = 25 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.ticker;
        int i5 = i3 + 119;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 125;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.classOrAsset;
        int i5 = i2 + 71;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 67;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        String str = this.uniqueId;
        int i5 = i2 + 47;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 99 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AcquisitionRiskGeniusBottomSheetVO copy$default(AcquisitionRiskGeniusBottomSheetVO acquisitionRiskGeniusBottomSheetVO, String str, String str2, String str3, String str4, boolean z, boolean z2, List list, int i, Object obj) {
        String str5;
        boolean z3;
        boolean z4;
        List list2;
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 87;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        Object obj2 = null;
        if ((i & 1) != 0) {
            int i6 = i3 + 57;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                String str6 = acquisitionRiskGeniusBottomSheetVO.uniqueId;
                obj2.hashCode();
                throw null;
            }
            str5 = acquisitionRiskGeniusBottomSheetVO.uniqueId;
        } else {
            str5 = str;
        }
        String str7 = (i & 2) != 0 ? acquisitionRiskGeniusBottomSheetVO.classOrAsset : str2;
        String str8 = (i & 4) != 0 ? acquisitionRiskGeniusBottomSheetVO.ticker : str3;
        String str9 = (i & 8) != 0 ? acquisitionRiskGeniusBottomSheetVO.termClass : str4;
        if ((i & 16) != 0) {
            int i7 = IsEnabledMessage + 89;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                z3 = acquisitionRiskGeniusBottomSheetVO.isScheduledOrder;
                int i8 = 82 / 0;
            } else {
                z3 = acquisitionRiskGeniusBottomSheetVO.isScheduledOrder;
            }
        } else {
            z3 = z;
        }
        if ((i & 32) != 0) {
            int i9 = IsEnabledMessageCompanion + 87;
            IsEnabledMessage = i9 % 128;
            if (i9 % 2 == 0) {
                boolean z5 = acquisitionRiskGeniusBottomSheetVO.shouldAuthorize;
                throw null;
            }
            z4 = acquisitionRiskGeniusBottomSheetVO.shouldAuthorize;
        } else {
            z4 = z2;
        }
        if ((i & 64) != 0) {
            int i10 = IsEnabledMessage + 123;
            IsEnabledMessageCompanion = i10 % 128;
            if (i10 % 2 != 0) {
                List<String> list3 = acquisitionRiskGeniusBottomSheetVO.notifyIds;
                obj2.hashCode();
                throw null;
            }
            list2 = acquisitionRiskGeniusBottomSheetVO.notifyIds;
        } else {
            list2 = list;
        }
        return acquisitionRiskGeniusBottomSheetVO.copy(str5, str7, str8, str9, z3, z4, list2);
    }
}
