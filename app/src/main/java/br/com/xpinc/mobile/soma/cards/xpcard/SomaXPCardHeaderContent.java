package br.com.xpinc.mobile.soma.cards.xpcard;

import com.appsamurai.storyly.exoplayer2.extractor.extractor.BinarySearchSeeker;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000bR\"\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0011\u0010\u000bR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\f\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0016\u0010\u000bR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0018\u0010\u000bR \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\"\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u000f8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardHeaderContent;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderAction;", "IsEnabledMessageCompanion", "Ljava/util/List;", "ColorUtilsCompanion", "()Ljava/util/List;", "ColorUtils", "WakelockPlusApiCompanion", "WakelockPlusApi", "ToggleMessageCompanion", "ToggleMessage", "Messages_gKt", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXPCardIconContent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXPCardHeaderContent {
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanioncodec2 = 1;
    private final String ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final List<SomaXPCardIconContent> ToggleMessage;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final List<SomaXpHeaderAction> ColorUtilsCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final List<SomaXPCardIconContent> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String Messages_gKt;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final String WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final String FlutterError;

    public static /* synthetic */ Object ColorUtils(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i6) {
        int i7 = ~((~i5) | i3 | i2);
        int i8 = i5 | i3 | i2;
        int i9 = (~((~i3) | (~i2))) | i7;
        int i10 = i3 + i2 + i + (1512347918 * i6) + (2033855975 * i4);
        int i11 = i10 * i10;
        int i12 = ((i3 * 1295388527) - 26148864) + (1295388527 * i2) + (2139102940 * i7) + (i8 * 1077932178) + (1077932178 * i9) + ((-1921646592) * i) + (1114898432 * i6) + (1668939776 * i4) + (346619904 * i11);
        int i13 = ((i3 * 1848112433) - 751391395) + (i2 * 1848112433) + (i7 * (-92)) + (i8 * 46) + (i9 * 46) + (i * 1848112479) + (i6 * (-818859470)) + (i4 * (-357164103)) + (i11 * 1740046336);
        return i12 + ((i13 * i13) * 1721171968) != 1 ? ColorUtilsCompanion(objArr) : IsEnabledMessage(objArr);
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXPCardHeaderContent somaXPCardHeaderContent = (SomaXPCardHeaderContent) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 87;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        String str = somaXPCardHeaderContent.IsEnabledMessage;
        int i5 = i3 + 117;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXPCardHeaderContent somaXPCardHeaderContent = (SomaXPCardHeaderContent) objArr[0];
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 119;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        String str = somaXPCardHeaderContent.FlutterError;
        if (i4 != 0) {
            throw null;
        }
        int i5 = i2 + 1;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String toString() {
        int i = 2 % 2;
        String str = this.IsEnabledMessage;
        List<SomaXpHeaderAction> list = this.ColorUtilsCompanion;
        String str2 = this.ColorUtils;
        String str3 = this.IsEnabledMessageCompanion;
        String str4 = this.FlutterError;
        String str5 = this.WakelockPlusApi;
        String str6 = this.Messages_gKt;
        List<SomaXPCardIconContent> list2 = this.ToggleMessage;
        List<SomaXPCardIconContent> list3 = this.WakelockPlusApiCompanion;
        StringBuilder sb = new StringBuilder("SomaXPCardHeaderContent(IsEnabledMessage=");
        sb.append(str);
        sb.append(", ColorUtilsCompanion=");
        sb.append(list);
        sb.append(", ColorUtils=");
        sb.append(str2);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str3);
        sb.append(", FlutterError=");
        sb.append(str4);
        sb.append(", WakelockPlusApi=");
        sb.append(str5);
        sb.append(", Messages_gKt=");
        sb.append(str6);
        sb.append(", ToggleMessage=");
        sb.append(list2);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(list3);
        sb.append(")");
        String string = sb.toString();
        int i2 = WakelockPlusApi + 69;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        return string;
    }

    public final int hashCode() {
        String str;
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i2 = 2 % 2;
        int i3 = WakelockPlusApi + 43;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int iHashCode6 = 1;
        if (i3 % 2 == 0) {
            str = this.IsEnabledMessage;
            if (str == null) {
                i = 1;
                iHashCode = i;
                iHashCode2 = 0;
            } else {
                iHashCode = 1;
                iHashCode2 = str.hashCode();
            }
        } else {
            str = this.IsEnabledMessage;
            if (str == null) {
                i = 0;
                iHashCode = i;
                iHashCode2 = 0;
            } else {
                iHashCode = 0;
                iHashCode2 = str.hashCode();
            }
        }
        List<SomaXpHeaderAction> list = this.ColorUtilsCompanion;
        if (list == null) {
            iHashCode3 = 0;
        } else {
            iHashCode3 = list.hashCode();
            int i4 = WakelockPlusApi + 37;
            WakelockPlusApiCompanioncodec2 = i4 % 128;
            int i5 = i4 % 2;
        }
        String str2 = this.ColorUtils;
        if (str2 == null) {
            int i6 = WakelockPlusApiCompanioncodec2 + 69;
            WakelockPlusApi = i6 % 128;
            int i7 = i6 % 2;
            iHashCode4 = 0;
        } else {
            iHashCode4 = str2.hashCode();
        }
        String str3 = this.IsEnabledMessageCompanion;
        if (str3 == null) {
            int i8 = WakelockPlusApi + 123;
            WakelockPlusApiCompanioncodec2 = i8 % 128;
            if (i8 % 2 != 0) {
                iHashCode6 = 0;
            }
        } else {
            iHashCode6 = str3.hashCode();
        }
        int iHashCode7 = this.FlutterError.hashCode();
        String str4 = this.WakelockPlusApi;
        if (str4 == null) {
            int i9 = WakelockPlusApi + 19;
            WakelockPlusApiCompanioncodec2 = i9 % 128;
            int i10 = i9 % 2;
            iHashCode5 = 0;
        } else {
            iHashCode5 = str4.hashCode();
        }
        String str5 = this.Messages_gKt;
        int iHashCode8 = str5 != null ? str5.hashCode() : 0;
        int iHashCode9 = this.ToggleMessage.hashCode();
        List<SomaXPCardIconContent> list2 = this.WakelockPlusApiCompanion;
        if (list2 != null) {
            iHashCode = list2.hashCode();
        }
        return (((((((((((((((iHashCode2 * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode6) * 31) + iHashCode7) * 31) + iHashCode5) * 31) + iHashCode8) * 31) + iHashCode9) * 31) + iHashCode;
    }

    public final String ToggleMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 25;
        int i3 = i2 % 128;
        WakelockPlusApiCompanioncodec2 = i3;
        int i4 = i2 % 2;
        String str = this.Messages_gKt;
        int i5 = i3 + 53;
        WakelockPlusApi = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }

    public final String WakelockPlusApi() {
        Object[] objArr = {this};
        return (String) ColorUtils(BinarySearchSeeker.ColorUtils(), -1509588208, 1509588208, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), objArr, BinarySearchSeeker.ColorUtils());
    }

    public final String WakelockPlusApiCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2 + 93;
        WakelockPlusApi = i2 % 128;
        if (i2 % 2 == 0) {
            return this.WakelockPlusApi;
        }
        throw null;
    }

    public final List<SomaXPCardIconContent> ToggleMessage() {
        int i = 2 % 2;
        int i2 = WakelockPlusApiCompanioncodec2;
        int i3 = i2 + 37;
        WakelockPlusApi = i3 % 128;
        int i4 = i3 % 2;
        List<SomaXPCardIconContent> list = this.WakelockPlusApiCompanion;
        int i5 = i2 + 77;
        WakelockPlusApi = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 109;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        if (i2 % 2 != 0) {
            return this.ColorUtils;
        }
        throw null;
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 13;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        String str = this.IsEnabledMessageCompanion;
        int i4 = i2 + 119;
        WakelockPlusApiCompanioncodec2 = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    public final List<SomaXPCardIconContent> ColorUtils() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 17;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        List<SomaXPCardIconContent> list = this.ToggleMessage;
        int i5 = i2 + 33;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        int i6 = i5 % 2;
        return list;
    }

    public final List<SomaXpHeaderAction> ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi;
        int i3 = i2 + 111;
        WakelockPlusApiCompanioncodec2 = i3 % 128;
        int i4 = i3 % 2;
        List<SomaXpHeaderAction> list = this.ColorUtilsCompanion;
        int i5 = i2 + 63;
        WakelockPlusApiCompanioncodec2 = i5 % 128;
        if (i5 % 2 != 0) {
            return list;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public final String IsEnabledMessage() {
        Object[] objArr = {this};
        return (String) ColorUtils(BinarySearchSeeker.ColorUtils(), -1257127214, 1257127215, BinarySearchSeeker.ColorUtils(), BinarySearchSeeker.ColorUtils(), objArr, BinarySearchSeeker.ColorUtils());
    }

    public final boolean equals(Object p0) {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 99;
        WakelockPlusApiCompanioncodec2 = i2 % 128;
        int i3 = i2 % 2;
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaXPCardHeaderContent)) {
            return false;
        }
        SomaXPCardHeaderContent somaXPCardHeaderContent = (SomaXPCardHeaderContent) p0;
        if (!(!Intrinsics.areEqual(this.IsEnabledMessage, somaXPCardHeaderContent.IsEnabledMessage))) {
            if (!Intrinsics.areEqual(this.ColorUtilsCompanion, somaXPCardHeaderContent.ColorUtilsCompanion)) {
                int i4 = WakelockPlusApi + 97;
                WakelockPlusApiCompanioncodec2 = i4 % 128;
                int i5 = i4 % 2;
                return false;
            }
            if (!Intrinsics.areEqual(this.ColorUtils, somaXPCardHeaderContent.ColorUtils) || !Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXPCardHeaderContent.IsEnabledMessageCompanion)) {
                return false;
            }
            if (!(!Intrinsics.areEqual(this.FlutterError, somaXPCardHeaderContent.FlutterError))) {
                if (!Intrinsics.areEqual(this.WakelockPlusApi, somaXPCardHeaderContent.WakelockPlusApi) || !Intrinsics.areEqual(this.Messages_gKt, somaXPCardHeaderContent.Messages_gKt)) {
                    return false;
                }
                if (!Intrinsics.areEqual(this.ToggleMessage, somaXPCardHeaderContent.ToggleMessage)) {
                    int i6 = WakelockPlusApi + 121;
                    WakelockPlusApiCompanioncodec2 = i6 % 128;
                    if (i6 % 2 == 0) {
                        int i7 = 33 / 0;
                    }
                    return false;
                }
                if (Intrinsics.areEqual(this.WakelockPlusApiCompanion, somaXPCardHeaderContent.WakelockPlusApiCompanion)) {
                    return true;
                }
                int i8 = WakelockPlusApiCompanioncodec2 + 101;
                WakelockPlusApi = i8 % 128;
                if (i8 % 2 != 0) {
                    int i9 = 69 / 0;
                }
                return false;
            }
            int i10 = WakelockPlusApi + 77;
            WakelockPlusApiCompanioncodec2 = i10 % 128;
            int i11 = i10 % 2;
        }
        return false;
    }
}
