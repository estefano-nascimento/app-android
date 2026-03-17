package br.com.xpinc.preferencecenter.information.domain.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ:\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\u000bR\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u000e"}, d2 = {"Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationVO;", "", "", "screenTitle", "analyticsScreenName", "", "Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationItemVO;", FirebaseAnalytics.Param.ITEMS, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationVO;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getScreenTitle", "getAnalyticsScreenName", "Ljava/util/List;", "getItems"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PreferenceCenterInformationVO {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final String analyticsScreenName;
    private final List<PreferenceCenterInformationItemVO> items;
    private final String screenTitle;

    public PreferenceCenterInformationVO(String str, String str2, List<PreferenceCenterInformationItemVO> list) {
        this.screenTitle = str;
        this.analyticsScreenName = str2;
        this.items = list;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.screenTitle;
        String str2 = this.analyticsScreenName;
        List<PreferenceCenterInformationItemVO> list = this.items;
        StringBuilder sb = new StringBuilder("PreferenceCenterInformationVO(screenTitle=");
        sb.append(str);
        sb.append(", analyticsScreenName=");
        sb.append(str2);
        sb.append(", items=");
        sb.append(list);
        sb.append(")");
        String string = sb.toString();
        int i2 = IsEnabledMessageCompanion + 105;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 74 / 0;
        }
        return string;
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = 2 % 2;
        String str = this.screenTitle;
        int iHashCode3 = 0;
        if (str == null) {
            int i2 = IsEnabledMessageCompanion + 63;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = str.hashCode();
        }
        String str2 = this.analyticsScreenName;
        if (str2 == null) {
            int i4 = IsEnabledMessageCompanion + 115;
            IsEnabledMessage = i4 % 128;
            int i5 = i4 % 2;
            iHashCode2 = 0;
        } else {
            iHashCode2 = str2.hashCode();
        }
        List<PreferenceCenterInformationItemVO> list = this.items;
        if (list != null) {
            int i6 = IsEnabledMessageCompanion + 21;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            iHashCode3 = list.hashCode();
        }
        return (((iHashCode * 31) + iHashCode2) * 31) + iHashCode3;
    }

    public final String getScreenTitle() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.screenTitle;
        if (i3 != 0) {
            int i4 = 27 / 0;
        }
        return str;
    }

    public final List<PreferenceCenterInformationItemVO> getItems() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        List<PreferenceCenterInformationItemVO> list = this.items;
        int i5 = i3 + 5;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 86 / 0;
        }
        return list;
    }

    public final String getAnalyticsScreenName() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        String str = this.analyticsScreenName;
        if (i3 != 0) {
            int i4 = 88 / 0;
        }
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            int i2 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return true;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!(other instanceof PreferenceCenterInformationVO)) {
            int i3 = IsEnabledMessageCompanion + 23;
            IsEnabledMessage = i3 % 128;
            return i3 % 2 != 0;
        }
        PreferenceCenterInformationVO preferenceCenterInformationVO = (PreferenceCenterInformationVO) other;
        if (!Intrinsics.areEqual(this.screenTitle, preferenceCenterInformationVO.screenTitle)) {
            int i4 = IsEnabledMessage + 29;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.analyticsScreenName, preferenceCenterInformationVO.analyticsScreenName)) {
            int i6 = IsEnabledMessageCompanion + 49;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
            return false;
        }
        if (Intrinsics.areEqual(this.items, preferenceCenterInformationVO.items)) {
            return true;
        }
        int i8 = IsEnabledMessageCompanion + 31;
        IsEnabledMessage = i8 % 128;
        int i9 = i8 % 2;
        return false;
    }

    public final PreferenceCenterInformationVO copy(String screenTitle, String analyticsScreenName, List<PreferenceCenterInformationItemVO> items) {
        int i = 2 % 2;
        PreferenceCenterInformationVO preferenceCenterInformationVO = new PreferenceCenterInformationVO(screenTitle, analyticsScreenName, items);
        int i2 = IsEnabledMessage + 25;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 2 / 0;
        }
        return preferenceCenterInformationVO;
    }

    public final List<PreferenceCenterInformationItemVO> component3() {
        List<PreferenceCenterInformationItemVO> list;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 61;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 != 0) {
            list = this.items;
            int i4 = 42 / 0;
        } else {
            list = this.items;
        }
        int i5 = i2 + 1;
        IsEnabledMessage = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        int i3 = i2 % 128;
        IsEnabledMessage = i3;
        int i4 = i2 % 2;
        String str = this.analyticsScreenName;
        int i5 = i3 + 111;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.screenTitle;
        if (i3 == 0) {
            int i4 = 20 / 0;
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceCenterInformationVO copy$default(PreferenceCenterInformationVO preferenceCenterInformationVO, String str, String str2, List list, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion + 39;
        int i4 = i3 % 128;
        IsEnabledMessage = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            str = preferenceCenterInformationVO.screenTitle;
            int i6 = i4 + 5;
            IsEnabledMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 2) != 0) {
            str2 = preferenceCenterInformationVO.analyticsScreenName;
        }
        if ((i & 4) != 0) {
            int i8 = i4 + 101;
            IsEnabledMessageCompanion = i8 % 128;
            int i9 = i8 % 2;
            list = preferenceCenterInformationVO.items;
            if (i9 == 0) {
                int i10 = 24 / 0;
            }
        }
        return preferenceCenterInformationVO.copy(str, str2, list);
    }
}
