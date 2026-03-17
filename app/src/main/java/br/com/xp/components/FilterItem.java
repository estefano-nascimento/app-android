package br.com.xp.components;

import br.com.xp.base.ResponseStatus$$ExternalSyntheticBackport0;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J\t\u0010\"\u001a\u00020\rHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003J[\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\u000b2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\rHÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006)"}, d2 = {"Lbr/com/xp/components/FilterItem;", "", "label", "", "value", "Lkotlin/Pair;", "", "type", "Lbr/com/xp/components/FilterType;", "group", "selected", "", "textColor", "", "selectedColor", "<init>", "(Ljava/lang/String;Lkotlin/Pair;Lbr/com/xp/components/FilterType;Ljava/lang/String;ZII)V", "getLabel", "()Ljava/lang/String;", "getValue", "()Lkotlin/Pair;", "getType", "()Lbr/com/xp/components/FilterType;", "getGroup", "getSelected", "()Z", "getTextColor", "()I", "getSelectedColor", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "xpviewcomponents_ricoRelease"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FilterItem {
    private static int Messages_gKt = 1;
    private static int WakelockPlusApiCompanion;
    private final int ColorUtils;
    private final String ColorUtilsCompanion;
    private final int FlutterError;
    private final boolean IsEnabledMessage;
    private final String IsEnabledMessageCompanion;
    private final FilterType ToggleMessageCompanion;
    private final Pair<String, Double> WakelockPlusApi;

    public static /* synthetic */ Object ColorUtilsCompanion(int i, int i2, int i3, int i4, Object[] objArr, int i5, int i6) {
        int i7 = ~i6;
        int i8 = ~(i7 | i5);
        int i9 = ~i2;
        int i10 = ~(i9 | i5);
        int i11 = i8 | i10;
        int i12 = ~i5;
        int i13 = ~(i12 | i6);
        int i14 = (~(i2 | i7)) | i13 | i10;
        int i15 = (~(i9 | i6)) | (~(i12 | i9)) | i13;
        int i16 = i5 + i6 + i3 + ((-954185507) * i4) + (2055044340 * i);
        int i17 = i16 * i16;
        int i18 = ((1110557339 * i5) - 760807424) + ((-878567756) * i6) + ((-1537228134) * i11) + (i14 * 768614067) + (768614067 * i15) + ((-1647181824) * i3) + (1313472512 * i4) + (606601216 * i) + ((-1232666624) * i17);
        int i19 = (i5 * 1290134917) + 267690129 + (i6 * 1290136780) + (i11 * (-1242)) + (i14 * 621) + (i15 * 621) + (i3 * 1290136159) + (i4 * 826674179) + (i * 1594648204) + (i17 * 572063744);
        return i18 + ((i19 * i19) * 607715328) != 1 ? IsEnabledMessage(objArr) : FlutterError(objArr);
    }

    private FilterItem(String str, Pair<String, Double> pair, FilterType filterType, String str2, boolean z, int i, int i2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(filterType, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtilsCompanion = str;
        this.WakelockPlusApi = pair;
        this.ToggleMessageCompanion = filterType;
        this.IsEnabledMessageCompanion = str2;
        this.IsEnabledMessage = z;
        this.FlutterError = i;
        this.ColorUtils = i2;
    }

    public /* synthetic */ FilterItem(String str, Pair pair, FilterType filterType, String str2, boolean z, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        Pair pair2;
        boolean z2;
        String str3 = "";
        if ((i3 & 2) != 0) {
            pair2 = new Pair("", Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE));
            int i4 = 2 % 2;
        } else {
            pair2 = pair;
        }
        FilterType filterType2 = (i3 & 4) != 0 ? FilterType.WakelockPlusApi : filterType;
        if ((i3 & 8) != 0) {
            int i5 = Messages_gKt + 13;
            WakelockPlusApiCompanion = i5 % 128;
            int i6 = i5 % 2;
            int i7 = 2 % 2;
        } else {
            str3 = str2;
        }
        if ((i3 & 16) != 0) {
            int i8 = WakelockPlusApiCompanion + 11;
            Messages_gKt = i8 % 128;
            int i9 = i8 % 2;
            int i10 = 2 % 2;
            z2 = false;
        } else {
            z2 = z;
        }
        int i11 = -16777216;
        int i12 = (i3 & 32) != 0 ? -16777216 : i;
        if ((i3 & 64) != 0) {
            int i13 = Messages_gKt + 57;
            WakelockPlusApiCompanion = i13 % 128;
            if (i13 % 2 != 0) {
                throw null;
            }
        } else {
            i11 = i2;
        }
        this(str, pair2, filterType2, str3, z2, i12, i11);
    }

    private static /* synthetic */ Object FlutterError(Object[] objArr) {
        String str = (String) objArr[0];
        Pair pair = (Pair) objArr[1];
        FilterType filterType = (FilterType) objArr[2];
        String str2 = (String) objArr[3];
        boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
        int iIntValue = ((Number) objArr[5]).intValue();
        int iIntValue2 = ((Number) objArr[6]).intValue();
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(pair, "");
        Intrinsics.checkNotNullParameter(filterType, "");
        Intrinsics.checkNotNullParameter(str2, "");
        FilterItem filterItem = new FilterItem(str, pair, filterType, str2, zBooleanValue, iIntValue, iIntValue2);
        int i2 = WakelockPlusApiCompanion + 25;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        return filterItem;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        FilterItem filterItem = (FilterItem) objArr[0];
        Object obj = objArr[1];
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 107;
        int i4 = i3 % 128;
        WakelockPlusApiCompanion = i4;
        int i5 = i3 % 2;
        if (filterItem == obj) {
            int i6 = i2 + 27;
            WakelockPlusApiCompanion = i6 % 128;
            if (i6 % 2 == 0) {
                return true;
            }
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        if (!(obj instanceof FilterItem)) {
            int i7 = i4 + 43;
            Messages_gKt = i7 % 128;
            int i8 = i7 % 2;
            return false;
        }
        FilterItem filterItem2 = (FilterItem) obj;
        if (!Intrinsics.areEqual(filterItem.ColorUtilsCompanion, filterItem2.ColorUtilsCompanion) || !Intrinsics.areEqual(filterItem.WakelockPlusApi, filterItem2.WakelockPlusApi) || filterItem.ToggleMessageCompanion != filterItem2.ToggleMessageCompanion || !Intrinsics.areEqual(filterItem.IsEnabledMessageCompanion, filterItem2.IsEnabledMessageCompanion)) {
            return false;
        }
        if (filterItem.IsEnabledMessage == filterItem2.IsEnabledMessage) {
            return filterItem.FlutterError == filterItem2.FlutterError && filterItem.ColorUtils == filterItem2.ColorUtils;
        }
        int i9 = Messages_gKt + 93;
        WakelockPlusApiCompanion = i9 % 128;
        int i10 = i9 % 2;
        return false;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.ColorUtilsCompanion;
        Pair<String, Double> pair = this.WakelockPlusApi;
        FilterType filterType = this.ToggleMessageCompanion;
        String str2 = this.IsEnabledMessageCompanion;
        boolean z = this.IsEnabledMessage;
        int i2 = this.FlutterError;
        int i3 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("FilterItem(label=");
        sb.append(str);
        sb.append(", value=");
        sb.append(pair);
        sb.append(", type=");
        sb.append(filterType);
        sb.append(", group=");
        sb.append(str2);
        sb.append(", selected=");
        sb.append(z);
        sb.append(", textColor=");
        sb.append(i2);
        sb.append(", selectedColor=");
        sb.append(i3);
        sb.append(")");
        String string = sb.toString();
        int i4 = Messages_gKt + 3;
        WakelockPlusApiCompanion = i4 % 128;
        int i5 = i4 % 2;
        return string;
    }

    public final int hashCode() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 93;
        Messages_gKt = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode = (((((((((((this.ColorUtilsCompanion.hashCode() * 31) + this.WakelockPlusApi.hashCode()) * 31) + this.ToggleMessageCompanion.hashCode()) * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + ResponseStatus$$ExternalSyntheticBackport0.m(this.IsEnabledMessage)) * 31) + this.FlutterError) * 31) + this.ColorUtils;
        int i4 = WakelockPlusApiCompanion + 89;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return iHashCode;
    }

    public final Pair<String, Double> WakelockPlusApi() {
        int i = 2 % 2;
        int i2 = Messages_gKt;
        int i3 = i2 + 67;
        WakelockPlusApiCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        Pair<String, Double> pair = this.WakelockPlusApi;
        int i4 = i2 + 67;
        WakelockPlusApiCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return pair;
        }
        obj.hashCode();
        throw null;
    }

    public final FilterType ToggleMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 123;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        FilterType filterType = this.ToggleMessageCompanion;
        int i5 = i3 + 89;
        Messages_gKt = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 92 / 0;
        }
        return filterType;
    }

    public final int FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 5;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.FlutterError;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final int ColorUtils() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 1;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        int i4 = i2 % 2;
        int i5 = this.ColorUtils;
        int i6 = i3 + 49;
        Messages_gKt = i6 % 128;
        if (i6 % 2 != 0) {
            return i5;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final boolean IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 105;
        int i3 = i2 % 128;
        WakelockPlusApiCompanion = i3;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.IsEnabledMessage;
        int i4 = i3 + 85;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 83;
        int i3 = i2 % 128;
        Messages_gKt = i3;
        int i4 = i2 % 2;
        String str = this.ColorUtilsCompanion;
        int i5 = i3 + 45;
        WakelockPlusApiCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanion + 27;
        Messages_gKt = i2 % 128;
        if (i2 % 2 != 0) {
            return this.IsEnabledMessageCompanion;
        }
        throw null;
    }

    public final boolean equals(Object other) {
        return ((Boolean) ColorUtilsCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this, other}, -235866852, 235866852)).booleanValue();
    }

    private static FilterItem IsEnabledMessageCompanion(String str, Pair<String, Double> pair, FilterType filterType, String str2, boolean z, int i, int i2) {
        return (FilterItem) ColorUtilsCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{str, pair, filterType, str2, Boolean.valueOf(z), Integer.valueOf(i), Integer.valueOf(i2)}, -101551859, 101551860);
    }

    public static /* synthetic */ FilterItem copy$default(FilterItem filterItem, String str, Pair pair, FilterType filterType, String str2, boolean z, int i, int i2, int i3, Object obj) {
        Pair pair2;
        String str3;
        boolean z2;
        int i4;
        int i5 = 2 % 2;
        String str4 = (i3 & 1) != 0 ? filterItem.ColorUtilsCompanion : str;
        if ((i3 & 2) != 0) {
            pair2 = filterItem.WakelockPlusApi;
            int i6 = Messages_gKt + 81;
            WakelockPlusApiCompanion = i6 % 128;
            int i7 = i6 % 2;
        } else {
            pair2 = pair;
        }
        FilterType filterType2 = (i3 & 4) != 0 ? filterItem.ToggleMessageCompanion : filterType;
        if ((i3 & 8) != 0) {
            int i8 = Messages_gKt + 21;
            WakelockPlusApiCompanion = i8 % 128;
            if (i8 % 2 != 0) {
                str3 = filterItem.IsEnabledMessageCompanion;
                int i9 = 87 / 0;
            } else {
                str3 = filterItem.IsEnabledMessageCompanion;
            }
        } else {
            str3 = str2;
        }
        if ((i3 & 16) != 0) {
            int i10 = WakelockPlusApiCompanion + 15;
            Messages_gKt = i10 % 128;
            int i11 = i10 % 2;
            z2 = filterItem.IsEnabledMessage;
        } else {
            z2 = z;
        }
        int i12 = (i3 & 32) != 0 ? filterItem.FlutterError : i;
        if ((i3 & 64) != 0) {
            int i13 = WakelockPlusApiCompanion + 123;
            Messages_gKt = i13 % 128;
            int i14 = i13 % 2;
            i4 = filterItem.ColorUtils;
        } else {
            i4 = i2;
        }
        return (FilterItem) ColorUtilsCompanion(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{str4, pair2, filterType2, str3, Boolean.valueOf(z2), Integer.valueOf(i12), Integer.valueOf(i4)}, -101551859, 101551860);
    }
}
