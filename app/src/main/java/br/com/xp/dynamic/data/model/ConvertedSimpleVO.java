package br.com.xp.dynamic.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0004\u001a\u00020\u00028\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u001a\u0010\b\"\u0004\b\u001b\u0010\u0019"}, d2 = {"Lbr/com/xp/dynamic/data/model/ConvertedSimpleVO;", "", "Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;", "regularConvertedList", "favoriteConvertedList", "<init>", "(Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;)V", "component1", "()Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;", "component2", "copy", "(Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;)Lbr/com/xp/dynamic/data/model/ConvertedSimpleVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;", "getRegularConvertedList", "setRegularConvertedList", "(Lbr/com/xp/dynamic/data/model/FilteredConvertedVO;)V", "getFavoriteConvertedList", "setFavoriteConvertedList"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConvertedSimpleVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private FilteredConvertedVO favoriteConvertedList;
    private FilteredConvertedVO regularConvertedList;

    public ConvertedSimpleVO(FilteredConvertedVO filteredConvertedVO, FilteredConvertedVO filteredConvertedVO2) {
        Intrinsics.checkNotNullParameter(filteredConvertedVO, "");
        Intrinsics.checkNotNullParameter(filteredConvertedVO2, "");
        this.regularConvertedList = filteredConvertedVO;
        this.favoriteConvertedList = filteredConvertedVO2;
    }

    public final String toString() {
        int i = 2 % 2;
        FilteredConvertedVO filteredConvertedVO = this.regularConvertedList;
        FilteredConvertedVO filteredConvertedVO2 = this.favoriteConvertedList;
        StringBuilder sb = new StringBuilder("ConvertedSimpleVO(regularConvertedList=");
        sb.append(filteredConvertedVO);
        sb.append(", favoriteConvertedList=");
        sb.append(filteredConvertedVO2);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final void setRegularConvertedList(FilteredConvertedVO filteredConvertedVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(filteredConvertedVO, "");
        this.regularConvertedList = filteredConvertedVO;
        if (i3 == 0) {
            throw null;
        }
    }

    public final void setFavoriteConvertedList(FilteredConvertedVO filteredConvertedVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 41;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(filteredConvertedVO, "");
        this.favoriteConvertedList = filteredConvertedVO;
        if (i3 != 0) {
            int i4 = 58 / 0;
        }
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (this.regularConvertedList.hashCode() * 31) + this.favoriteConvertedList.hashCode();
        int i4 = IsEnabledMessageCompanion + 109;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final FilteredConvertedVO getRegularConvertedList() {
        FilteredConvertedVO filteredConvertedVO;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 21;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            filteredConvertedVO = this.regularConvertedList;
            int i4 = 94 / 0;
        } else {
            filteredConvertedVO = this.regularConvertedList;
        }
        int i5 = i2 + 33;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return filteredConvertedVO;
    }

    public final FilteredConvertedVO getFavoriteConvertedList() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return this.favoriteConvertedList;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessageCompanion + 89;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            return true;
        }
        if (other instanceof ConvertedSimpleVO) {
            ConvertedSimpleVO convertedSimpleVO = (ConvertedSimpleVO) other;
            if (Intrinsics.areEqual(this.regularConvertedList, convertedSimpleVO.regularConvertedList)) {
                return !(Intrinsics.areEqual(this.favoriteConvertedList, convertedSimpleVO.favoriteConvertedList) ^ true);
            }
            int i4 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        int i6 = IsEnabledMessageCompanion + 23;
        int i7 = i6 % 128;
        IsEnabledMessage = i7;
        int i8 = i6 % 2;
        int i9 = i7 + 101;
        IsEnabledMessageCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final ConvertedSimpleVO copy(FilteredConvertedVO regularConvertedList, FilteredConvertedVO favoriteConvertedList) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(regularConvertedList, "");
        Intrinsics.checkNotNullParameter(favoriteConvertedList, "");
        ConvertedSimpleVO convertedSimpleVO = new ConvertedSimpleVO(regularConvertedList, favoriteConvertedList);
        int i2 = IsEnabledMessage + 97;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return convertedSimpleVO;
    }

    public final FilteredConvertedVO component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
        FilteredConvertedVO filteredConvertedVO = this.favoriteConvertedList;
        int i5 = i2 + 73;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return filteredConvertedVO;
    }

    public final FilteredConvertedVO component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage;
        int i3 = i2 + 81;
        IsEnabledMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            throw null;
        }
        FilteredConvertedVO filteredConvertedVO = this.regularConvertedList;
        int i4 = i2 + 59;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return filteredConvertedVO;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ ConvertedSimpleVO copy$default(ConvertedSimpleVO convertedSimpleVO, FilteredConvertedVO filteredConvertedVO, FilteredConvertedVO filteredConvertedVO2, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            filteredConvertedVO = convertedSimpleVO.regularConvertedList;
        }
        if ((i & 2) != 0) {
            int i3 = IsEnabledMessageCompanion + 31;
            int i4 = i3 % 128;
            IsEnabledMessage = i4;
            int i5 = i3 % 2;
            filteredConvertedVO2 = convertedSimpleVO.favoriteConvertedList;
            int i6 = i4 + 63;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        return convertedSimpleVO.copy(filteredConvertedVO, filteredConvertedVO2);
    }
}
