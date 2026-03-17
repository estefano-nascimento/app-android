package br.com.xpinc.mobile.soma.cards.xpcard;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.collections.ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\bHÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J?\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001e"}, d2 = {"Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderAction;", "", "icon", "Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderActionIcon;", "action", "", "actionType", "isSelected", "", "contentDescription", "<init>", "(Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderActionIcon;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getIcon", "()Lbr/com/xpinc/mobile/soma/cards/xpcard/SomaXpHeaderActionIcon;", "getAction", "()Ljava/lang/String;", "getActionType", "()Z", "getContentDescription", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "cards_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaXpHeaderAction {
    private static int ToggleMessage = 1;
    private static int ToggleMessageCompanion;
    private final String ColorUtils;
    private final SomaXpHeaderActionIcon ColorUtilsCompanion;
    private final String FlutterError;
    private final boolean IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    public static /* synthetic */ Object ColorUtils(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~((~i) | i2);
        int i8 = ~((~i2) | i5);
        int i9 = i8 | i7;
        int i10 = i8 | (~((~i5) | i2));
        int i11 = i2 + i5 + i3 + (762724209 * i4) + (1201824936 * i6);
        int i12 = i11 * i11;
        int i13 = ((-126223985) * i2) + 43253760 + (1339426419 * i5) + ((-1465650404) * i7) + (1465650404 * i9) + (1414658446 * i10) + ((-1540882432) * i3) + (1302855680 * i4) + (1514143744 * i6) + (1905524736 * i12);
        int i14 = ((i2 * 162561953) - 555857873) + (i5 * 162559997) + (i7 * 1956) + (i9 * (-1956)) + (i10 * 978) + (i3 * 162560975) + (i4 * 701011807) + (i6 * 237771736) + (i12 * (-223608832));
        return i13 + ((i14 * i14) * 703332352) != 1 ? IsEnabledMessage(objArr) : ColorUtilsCompanion(objArr);
    }

    private SomaXpHeaderAction(SomaXpHeaderActionIcon somaXpHeaderActionIcon, String str, String str2, boolean z, String str3) {
        Intrinsics.checkNotNullParameter(somaXpHeaderActionIcon, "");
        Intrinsics.checkNotNullParameter(str2, "");
        this.ColorUtilsCompanion = somaXpHeaderActionIcon;
        this.FlutterError = str;
        this.ColorUtils = str2;
        this.IsEnabledMessage = z;
        this.IsEnabledMessageCompanion = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SomaXpHeaderAction(SomaXpHeaderActionIcon somaXpHeaderActionIcon, String str, String str2, boolean z, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        String str5;
        if ((i & 2) != 0) {
            int i2 = ToggleMessageCompanion + 119;
            ToggleMessage = i2 % 128;
            int i3 = i2 % 2;
            str4 = null;
        } else {
            str4 = str;
        }
        if ((i & 8) != 0) {
            int i4 = ToggleMessageCompanion + 29;
            ToggleMessage = i4 % 128;
            int i5 = i4 % 2;
            z = false;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            int i6 = ToggleMessage + 117;
            ToggleMessageCompanion = i6 % 128;
            int i7 = i6 % 2;
            int i8 = 2 % 2;
            str5 = null;
        } else {
            str5 = str3;
        }
        this(somaXpHeaderActionIcon, str4, str2, z2, str5);
    }

    private static /* synthetic */ Object ColorUtilsCompanion(Object[] objArr) {
        SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) objArr[0];
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 77;
        int i3 = i2 % 128;
        ToggleMessage = i3;
        int i4 = i2 % 2;
        String str = somaXpHeaderAction.ColorUtils;
        if (i4 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i5 = i3 + 33;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    private static /* synthetic */ Object IsEnabledMessage(Object[] objArr) {
        SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) objArr[0];
        int i = 2 % 2;
        SomaXpHeaderActionIcon somaXpHeaderActionIcon = somaXpHeaderAction.ColorUtilsCompanion;
        String str = somaXpHeaderAction.FlutterError;
        String str2 = somaXpHeaderAction.ColorUtils;
        boolean z = somaXpHeaderAction.IsEnabledMessage;
        String str3 = somaXpHeaderAction.IsEnabledMessageCompanion;
        StringBuilder sb = new StringBuilder("SomaXpHeaderAction(icon=");
        sb.append(somaXpHeaderActionIcon);
        sb.append(", action=");
        sb.append(str);
        sb.append(", actionType=");
        sb.append(str2);
        sb.append(", isSelected=");
        sb.append(z);
        sb.append(", contentDescription=");
        sb.append(str3);
        sb.append(")");
        String string = sb.toString();
        int i2 = ToggleMessage + 19;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 70 / 0;
        }
        return string;
    }

    public final String toString() {
        return (String) ColorUtils(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, -864173049, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), 864173049, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    public final boolean IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion;
        int i3 = i2 + 59;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        boolean z = this.IsEnabledMessage;
        int i5 = i2 + 19;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return z;
    }

    public final int hashCode() {
        int iHashCode;
        int i = 2 % 2;
        int i2 = ToggleMessage + 71;
        ToggleMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        int iHashCode2 = this.ColorUtilsCompanion.hashCode();
        String str = this.FlutterError;
        int iHashCode3 = 0;
        if (str == null) {
            int i4 = ToggleMessageCompanion + 55;
            ToggleMessage = i4 % 128;
            iHashCode = i4 % 2 == 0 ? 1 : 0;
        } else {
            iHashCode = str.hashCode();
        }
        int iHashCode4 = this.ColorUtils.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        String str2 = this.IsEnabledMessageCompanion;
        if (str2 != null) {
            int i5 = ToggleMessageCompanion + 11;
            ToggleMessage = i5 % 128;
            int i6 = i5 % 2;
            iHashCode3 = str2.hashCode();
        }
        return (((((((iHashCode2 * 31) + iHashCode) * 31) + iHashCode4) * 31) + iM) * 31) + iHashCode3;
    }

    public final SomaXpHeaderActionIcon ColorUtils() {
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 107;
        ToggleMessageCompanion = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            throw null;
        }
        SomaXpHeaderActionIcon somaXpHeaderActionIcon = this.ColorUtilsCompanion;
        int i4 = i2 + 77;
        ToggleMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return somaXpHeaderActionIcon;
        }
        obj.hashCode();
        throw null;
    }

    public final String ColorUtilsCompanion() {
        String str;
        int i = 2 % 2;
        int i2 = ToggleMessage;
        int i3 = i2 + 115;
        ToggleMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            str = this.IsEnabledMessageCompanion;
            int i4 = 98 / 0;
        } else {
            str = this.IsEnabledMessageCompanion;
        }
        int i5 = i2 + 109;
        ToggleMessageCompanion = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final String IsEnabledMessage() {
        return (String) ColorUtils(ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), new Object[]{this}, 790073385, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils(), -790073384, ArraysKt___ArraysKt$asIterable$$inlined$Iterable$9.ColorUtils());
    }

    public final String FlutterError() {
        int i = 2 % 2;
        int i2 = ToggleMessage + 89;
        int i3 = i2 % 128;
        ToggleMessageCompanion = i3;
        int i4 = i2 % 2;
        String str = this.FlutterError;
        int i5 = i3 + 121;
        ToggleMessage = i5 % 128;
        int i6 = i5 % 2;
        return str;
    }

    public final boolean equals(Object other) {
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 23;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof SomaXpHeaderAction)) {
            return false;
        }
        SomaXpHeaderAction somaXpHeaderAction = (SomaXpHeaderAction) other;
        if (!Intrinsics.areEqual(this.ColorUtilsCompanion, somaXpHeaderAction.ColorUtilsCompanion) || !Intrinsics.areEqual(this.FlutterError, somaXpHeaderAction.FlutterError) || !Intrinsics.areEqual(this.ColorUtils, somaXpHeaderAction.ColorUtils) || this.IsEnabledMessage != somaXpHeaderAction.IsEnabledMessage) {
            return false;
        }
        if (Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaXpHeaderAction.IsEnabledMessageCompanion)) {
            return true;
        }
        int i3 = ToggleMessageCompanion + 43;
        ToggleMessage = i3 % 128;
        int i4 = i3 % 2;
        return false;
    }

    private static SomaXpHeaderAction FlutterError(SomaXpHeaderActionIcon somaXpHeaderActionIcon, String str, String str2, boolean z, String str3) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(somaXpHeaderActionIcon, "");
        Intrinsics.checkNotNullParameter(str2, "");
        SomaXpHeaderAction somaXpHeaderAction = new SomaXpHeaderAction(somaXpHeaderActionIcon, str, str2, z, str3);
        int i2 = ToggleMessage + 31;
        ToggleMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 4 / 0;
        }
        return somaXpHeaderAction;
    }

    public static /* synthetic */ SomaXpHeaderAction ColorUtilsCompanion(SomaXpHeaderAction somaXpHeaderAction, boolean z) {
        SomaXpHeaderAction somaXpHeaderActionFlutterError;
        int i = 2 % 2;
        int i2 = ToggleMessageCompanion + 115;
        ToggleMessage = i2 % 128;
        if (i2 % 2 == 0) {
            somaXpHeaderActionFlutterError = FlutterError(somaXpHeaderAction.ColorUtilsCompanion, somaXpHeaderAction.FlutterError, somaXpHeaderAction.ColorUtils, z, somaXpHeaderAction.IsEnabledMessageCompanion);
            int i3 = 60 / 0;
        } else {
            somaXpHeaderActionFlutterError = FlutterError(somaXpHeaderAction.ColorUtilsCompanion, somaXpHeaderAction.FlutterError, somaXpHeaderAction.ColorUtils, z, somaXpHeaderAction.IsEnabledMessageCompanion);
        }
        int i4 = ToggleMessage + 23;
        ToggleMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return somaXpHeaderActionFlutterError;
    }
}
