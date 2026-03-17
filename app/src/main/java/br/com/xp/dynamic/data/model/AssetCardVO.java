package br.com.xp.dynamic.data.model;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@JsonIgnoreProperties(ignoreUnknown = true)
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b2\b\u0087\b\u0018\u00002\u00020\u0001B\u009f\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0001\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0014\b\u0001\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\f\u0012\u0010\b\u0001\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0016J\u0010\u0010\u001a\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\fHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u001c\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\fHÆ\u0003¢\u0006\u0004\b#\u0010 J\u0018\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b$\u0010 J\u0010\u0010%\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b%\u0010\u001bJ¦\u0001\u0010&\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u00022\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\u000e\b\u0003\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0014\b\u0003\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\f2\u0010\b\u0003\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f2\b\b\u0003\u0010\u0012\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u00072\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b2\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u0010\u001bR\u001a\u0010\t\u001a\u00020\u00078\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\t\u00103\u001a\u0004\b5\u0010\u001bR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u00106\u001a\u0004\b7\u0010\u001eR \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b9\u0010 R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010:\u001a\u0004\b;\u0010\"R&\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\f0\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b<\u0010 R\"\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u00108\u001a\u0004\b=\u0010 R\"\u0010\u0012\u001a\u00020\u00078\u0007@\u0007X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u00103\u001a\u0004\b>\u0010\u001b\"\u0004\b?\u0010@"}, d2 = {"Lbr/com/xp/dynamic/data/model/AssetCardVO;", "", "", "id", "title", "nickname", "subtitle", "", "contractOfSuitability", "hasLocked", "", "risk", "", "mainValue", "Lbr/com/xp/dynamic/data/model/Insurer;", "insurer", PaymentManager.EXTRA_KEY_ADDITIONAL_DATA, "icons", "expanded", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;Ljava/util/List;Lbr/com/xp/dynamic/data/model/Insurer;Ljava/util/List;Ljava/util/List;Z)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Z", "component6", "component7", "()Ljava/lang/Integer;", "component8", "()Ljava/util/List;", "component9", "()Lbr/com/xp/dynamic/data/model/Insurer;", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Integer;Ljava/util/List;Lbr/com/xp/dynamic/data/model/Insurer;Ljava/util/List;Ljava/util/List;Z)Lbr/com/xp/dynamic/data/model/AssetCardVO;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "Ljava/lang/String;", "getId", "getTitle", "getNickname", "getSubtitle", "Z", "getContractOfSuitability", "getHasLocked", "Ljava/lang/Integer;", "getRisk", "Ljava/util/List;", "getMainValue", "Lbr/com/xp/dynamic/data/model/Insurer;", "getInsurer", "getAdditionalData", "getIcons", "getExpanded", "setExpanded", "(Z)V"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class AssetCardVO {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final List<List<String>> additionalData;
    private final boolean contractOfSuitability;
    private boolean expanded;
    private final boolean hasLocked;
    private final List<String> icons;
    private final String id;
    private final Insurer insurer;
    private final List<String> mainValue;
    private final String nickname;
    private final Integer risk;
    private final String subtitle;
    private final String title;

    /* JADX WARN: Multi-variable type inference failed */
    @JsonCreator
    public AssetCardVO(@JsonProperty("id") String str, @JsonProperty("title") String str2, @JsonProperty("nickname") String str3, @JsonProperty("subtitle") String str4, @JsonProperty("contractOfSuitability") boolean z, @JsonProperty("hasLocked") boolean z2, @JsonProperty("risk") Integer num, @JsonProperty("mainValue") List<String> list, @JsonProperty("insurer") Insurer insurer, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> list2, @JsonProperty("icons") List<String> list3, @JsonProperty("expanded") boolean z3) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(str3, "");
        Intrinsics.checkNotNullParameter(str4, "");
        Intrinsics.checkNotNullParameter(list, "");
        Intrinsics.checkNotNullParameter(list2, "");
        this.id = str;
        this.title = str2;
        this.nickname = str3;
        this.subtitle = str4;
        this.contractOfSuitability = z;
        this.hasLocked = z2;
        this.risk = num;
        this.mainValue = list;
        this.insurer = insurer;
        this.additionalData = list2;
        this.icons = list3;
        this.expanded = z3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AssetCardVO(String str, String str2, String str3, String str4, boolean z, boolean z2, Integer num, List list, Insurer insurer, List list2, List list3, boolean z3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Insurer insurer2;
        boolean z4;
        boolean z5 = (i & 16) != 0 ? false : z;
        if ((i & 256) != 0) {
            int i2 = FlutterError + 43;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 93 / 0;
            }
            int i4 = 2 % 2;
            insurer2 = null;
        } else {
            insurer2 = insurer;
        }
        if ((i & 2048) != 0) {
            int i5 = IsEnabledMessageCompanion + 81;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                int i6 = 2 % 2;
            }
            z4 = false;
        } else {
            z4 = z3;
        }
        this(str, str2, str3, str4, z5, z2, num, list, insurer2, list2, list3, z4);
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.id;
        String str2 = this.title;
        String str3 = this.nickname;
        String str4 = this.subtitle;
        boolean z = this.contractOfSuitability;
        boolean z2 = this.hasLocked;
        Integer num = this.risk;
        List<String> list = this.mainValue;
        Insurer insurer = this.insurer;
        List<List<String>> list2 = this.additionalData;
        List<String> list3 = this.icons;
        boolean z3 = this.expanded;
        StringBuilder sb = new StringBuilder("AssetCardVO(id=");
        sb.append(str);
        sb.append(", title=");
        sb.append(str2);
        sb.append(", nickname=");
        sb.append(str3);
        sb.append(", subtitle=");
        sb.append(str4);
        sb.append(", contractOfSuitability=");
        sb.append(z);
        sb.append(", hasLocked=");
        sb.append(z2);
        sb.append(", risk=");
        sb.append(num);
        sb.append(", mainValue=");
        sb.append(list);
        sb.append(", insurer=");
        sb.append(insurer);
        sb.append(", additionalData=");
        sb.append(list2);
        sb.append(", icons=");
        sb.append(list3);
        sb.append(", expanded=");
        sb.append(z3);
        sb.append(")");
        String string = sb.toString();
        int i2 = FlutterError + 109;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 66 / 0;
        }
        return string;
    }

    public final void setExpanded(boolean z) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 119;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        this.expanded = z;
        if (i4 == 0) {
            int i5 = 37 / 0;
        }
        int i6 = i3 + 85;
        IsEnabledMessageCompanion = i6 % 128;
        if (i6 % 2 != 0) {
            throw null;
        }
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int iHashCode2 = this.id.hashCode();
        int iHashCode3 = this.title.hashCode();
        int iHashCode4 = this.nickname.hashCode();
        int iHashCode5 = this.subtitle.hashCode();
        int iM = ResponseStatus$$ExternalSyntheticBackport0.m(this.contractOfSuitability);
        int iM2 = ResponseStatus$$ExternalSyntheticBackport0.m(this.hasLocked);
        Integer num = this.risk;
        int iHashCode6 = 0;
        if (num == null) {
            int i2 = FlutterError + 1;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            iHashCode = 0;
        } else {
            iHashCode = num.hashCode();
        }
        int iHashCode7 = this.mainValue.hashCode();
        Insurer insurer = this.insurer;
        int iHashCode8 = insurer == null ? 0 : insurer.hashCode();
        int iHashCode9 = this.additionalData.hashCode();
        List<String> list = this.icons;
        if (list != null) {
            iHashCode6 = list.hashCode();
            int i4 = IsEnabledMessageCompanion + 83;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
        }
        return (((((((((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + iM) * 31) + iM2) * 31) + iHashCode) * 31) + iHashCode7) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode6) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.expanded);
    }

    public final String getTitle() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 73;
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
        int i2 = FlutterError + 55;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.subtitle;
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final Integer getRisk() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 3;
        FlutterError = i3 % 128;
        if (i3 % 2 == 0) {
            throw null;
        }
        Integer num = this.risk;
        int i4 = i2 + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return num;
    }

    public final String getNickname() {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = this.nickname;
        if (i3 != 0) {
            int i4 = 70 / 0;
        }
        return str;
    }

    public final List<String> getMainValue() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<String> list = this.mainValue;
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return list;
    }

    public final Insurer getInsurer() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Insurer insurer = this.insurer;
        if (i3 == 0) {
            int i4 = 57 / 0;
        }
        return insurer;
    }

    public final String getId() {
        int i = 2 % 2;
        int i2 = FlutterError + 123;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 43;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 66 / 0;
        }
        return str;
    }

    public final List<String> getIcons() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 83;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.icons;
        int i5 = i2 + 109;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final boolean getHasLocked() {
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.hasLocked;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean getExpanded() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            throw null;
        }
        boolean z = this.expanded;
        int i4 = i3 + 61;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return z;
        }
        throw null;
    }

    public final boolean getContractOfSuitability() {
        boolean z;
        int i = 2 % 2;
        int i2 = FlutterError + 71;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        if (i2 % 2 != 0) {
            z = this.contractOfSuitability;
            int i4 = 30 / 0;
        } else {
            z = this.contractOfSuitability;
        }
        int i5 = i3 + 15;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final List<List<String>> getAdditionalData() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return this.additionalData;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof AssetCardVO)) {
            int i2 = FlutterError + 37;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            return false;
        }
        AssetCardVO assetCardVO = (AssetCardVO) other;
        if (!Intrinsics.areEqual(this.id, assetCardVO.id)) {
            int i4 = FlutterError + 77;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.title, assetCardVO.title) || !Intrinsics.areEqual(this.nickname, assetCardVO.nickname)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.subtitle, assetCardVO.subtitle)) {
            int i6 = IsEnabledMessageCompanion;
            int i7 = i6 + 93;
            FlutterError = i7 % 128;
            int i8 = i7 % 2;
            int i9 = i6 + 57;
            FlutterError = i9 % 128;
            if (i9 % 2 != 0) {
                return false;
            }
            throw null;
        }
        if (this.contractOfSuitability != assetCardVO.contractOfSuitability) {
            int i10 = IsEnabledMessageCompanion + 73;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            return false;
        }
        if (this.hasLocked != assetCardVO.hasLocked) {
            int i12 = FlutterError + 83;
            IsEnabledMessageCompanion = i12 % 128;
            int i13 = i12 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.risk, assetCardVO.risk)) {
            int i14 = IsEnabledMessageCompanion + 55;
            FlutterError = i14 % 128;
            int i15 = i14 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.mainValue, assetCardVO.mainValue)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.insurer, assetCardVO.insurer)) {
            int i16 = IsEnabledMessageCompanion + 57;
            FlutterError = i16 % 128;
            int i17 = i16 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.additionalData, assetCardVO.additionalData)) {
            int i18 = IsEnabledMessageCompanion + 45;
            FlutterError = i18 % 128;
            int i19 = i18 % 2;
            return false;
        }
        if (!Intrinsics.areEqual(this.icons, assetCardVO.icons)) {
            return false;
        }
        if (this.expanded == assetCardVO.expanded) {
            return true;
        }
        int i20 = IsEnabledMessageCompanion + 39;
        FlutterError = i20 % 128;
        return i20 % 2 == 0;
    }

    public final AssetCardVO copy(@JsonProperty("id") String id, @JsonProperty("title") String title, @JsonProperty("nickname") String nickname, @JsonProperty("subtitle") String subtitle, @JsonProperty("contractOfSuitability") boolean contractOfSuitability, @JsonProperty("hasLocked") boolean hasLocked, @JsonProperty("risk") Integer risk, @JsonProperty("mainValue") List<String> mainValue, @JsonProperty("insurer") Insurer insurer, @JsonProperty(PaymentManager.EXTRA_KEY_ADDITIONAL_DATA) List<? extends List<String>> additionalData, @JsonProperty("icons") List<String> icons, @JsonProperty("expanded") boolean expanded) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(id, "");
        Intrinsics.checkNotNullParameter(title, "");
        Intrinsics.checkNotNullParameter(nickname, "");
        Intrinsics.checkNotNullParameter(subtitle, "");
        Intrinsics.checkNotNullParameter(mainValue, "");
        Intrinsics.checkNotNullParameter(additionalData, "");
        AssetCardVO assetCardVO = new AssetCardVO(id, title, nickname, subtitle, contractOfSuitability, hasLocked, risk, mainValue, insurer, additionalData, icons, expanded);
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return assetCardVO;
    }

    public final Insurer component9() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 91;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        Insurer insurer = this.insurer;
        int i5 = i3 + 25;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 73 / 0;
        }
        return insurer;
    }

    public final List<String> component8() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 1;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        List<String> list = this.mainValue;
        int i5 = i2 + 39;
        IsEnabledMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final Integer component7() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 57;
        FlutterError = i3 % 128;
        Object obj = null;
        if (i3 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        Integer num = this.risk;
        int i4 = i2 + 37;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return num;
        }
        obj.hashCode();
        throw null;
    }

    public final boolean component6() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 115;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.hasLocked;
        int i5 = i2 + 41;
        FlutterError = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 90 / 0;
        }
        return z;
    }

    public final boolean component5() {
        boolean z;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 93;
        int i3 = i2 % 128;
        FlutterError = i3;
        if (i2 % 2 == 0) {
            z = this.contractOfSuitability;
            int i4 = 51 / 0;
        } else {
            z = this.contractOfSuitability;
        }
        int i5 = i3 + 69;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 61 / 0;
        }
        return z;
    }

    public final String component4() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 71;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
        String str = this.subtitle;
        int i5 = i2 + 45;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 29 / 0;
        }
        return str;
    }

    public final String component3() {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        int i3 = i2 % 128;
        IsEnabledMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.nickname;
        int i5 = i3 + 79;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String component2() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 125;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        String str = this.title;
        int i5 = i2 + 81;
        FlutterError = i5 % 128;
        if (i5 % 2 != 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean component12() {
        int i = 2 % 2;
        int i2 = FlutterError + 49;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return this.expanded;
        }
        throw null;
    }

    public final List<String> component11() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 7;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        List<String> list = this.icons;
        int i4 = i2 + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    public final List<List<String>> component10() {
        int i = 2 % 2;
        int i2 = FlutterError;
        int i3 = i2 + 101;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        List<List<String>> list = this.additionalData;
        int i4 = i2 + 121;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return list;
        }
        throw null;
    }

    public final String component1() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        int i3 = i2 % 128;
        FlutterError = i3;
        int i4 = i2 % 2;
        String str = this.id;
        int i5 = i3 + 29;
        IsEnabledMessageCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AssetCardVO copy$default(AssetCardVO assetCardVO, String str, String str2, String str3, String str4, boolean z, boolean z2, Integer num, List list, Insurer insurer, List list2, List list3, boolean z3, int i, Object obj) {
        boolean z4;
        boolean z5;
        List list4;
        Insurer insurer2;
        List list5;
        List list6;
        int i2 = 2 % 2;
        int i3 = FlutterError;
        int i4 = i3 + 71;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        String str5 = (i & 1) != 0 ? assetCardVO.id : str;
        String str6 = (i & 2) != 0 ? assetCardVO.title : str2;
        String str7 = (i & 4) != 0 ? assetCardVO.nickname : str3;
        String str8 = (i & 8) != 0 ? assetCardVO.subtitle : str4;
        Object obj2 = null;
        if ((i & 16) != 0) {
            int i6 = i3 + 105;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                boolean z6 = assetCardVO.contractOfSuitability;
                throw null;
            }
            z4 = assetCardVO.contractOfSuitability;
        } else {
            z4 = z;
        }
        if ((i & 32) != 0) {
            int i7 = i3 + 33;
            IsEnabledMessageCompanion = i7 % 128;
            int i8 = i7 % 2;
            z5 = assetCardVO.hasLocked;
        } else {
            z5 = z2;
        }
        Integer num2 = (i & 64) != 0 ? assetCardVO.risk : num;
        if ((i & 128) != 0) {
            int i9 = IsEnabledMessageCompanion + 71;
            FlutterError = i9 % 128;
            if (i9 % 2 == 0) {
                List<String> list7 = assetCardVO.mainValue;
                obj2.hashCode();
                throw null;
            }
            list4 = assetCardVO.mainValue;
        } else {
            list4 = list;
        }
        if ((i & 256) != 0) {
            int i10 = IsEnabledMessageCompanion + 71;
            FlutterError = i10 % 128;
            int i11 = i10 % 2;
            insurer2 = assetCardVO.insurer;
        } else {
            insurer2 = insurer;
        }
        if ((i & 512) != 0) {
            int i12 = IsEnabledMessageCompanion + 101;
            int i13 = i12 % 128;
            FlutterError = i13;
            if (i12 % 2 == 0) {
                List<List<String>> list8 = assetCardVO.additionalData;
                obj2.hashCode();
                throw null;
            }
            list5 = assetCardVO.additionalData;
            int i14 = i13 + 123;
            IsEnabledMessageCompanion = i14 % 128;
            int i15 = i14 % 2;
        } else {
            list5 = list2;
        }
        if ((i & 1024) != 0) {
            int i16 = FlutterError + 105;
            IsEnabledMessageCompanion = i16 % 128;
            int i17 = i16 % 2;
            list6 = assetCardVO.icons;
        } else {
            list6 = list3;
        }
        return assetCardVO.copy(str5, str6, str7, str8, z4, z5, num2, list4, insurer2, list5, list6, (i & 2048) != 0 ? assetCardVO.expanded : z3);
    }
}
