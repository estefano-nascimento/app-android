package com.xpinc.soma.cells.cell;

import com.xpinc.soma.cells.cell.SomaCellControlType;
import com.xpinc.soma.cells.cell.SomaCellImageType;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\u001d\u001a\u00020\u00078\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0016\u0010!\u001a\u00020\t8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u000b8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b#\u0010$R&\u0010#\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001f\u0010&"}, d2 = {"Lcom/xpinc/soma/cells/cell/SomaCellVO;", "", "", "p0", "p1", "", "p2", "", "p3", "Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "p4", "Lcom/xpinc/soma/cells/cell/SomaCellImageType;", "p5", "Lkotlin/Function1;", "", "p6", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/String;ZLcom/xpinc/soma/cells/cell/SomaCellControlType;Lcom/xpinc/soma/cells/cell/SomaCellImageType;Lkotlin/jvm/functions/Function1;)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "WakelockPlusApiCompanion", "Ljava/lang/CharSequence;", "ColorUtils", "IsEnabledMessageCompanion", "IsEnabledMessage", "Ljava/lang/String;", "ColorUtilsCompanion", "Z", "FlutterError", "Lcom/xpinc/soma/cells/cell/SomaCellControlType;", "ToggleMessageCompanion", "Lcom/xpinc/soma/cells/cell/SomaCellImageType;", "WakelockPlusApi", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaCellVO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    CharSequence IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Function1<? super Boolean, Unit> ToggleMessageCompanion;
    SomaCellControlType FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    String ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    boolean IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    SomaCellImageType WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    CharSequence ColorUtils;

    public SomaCellVO(CharSequence charSequence, CharSequence charSequence2, String str, boolean z, SomaCellControlType somaCellControlType, SomaCellImageType somaCellImageType, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        Intrinsics.checkNotNullParameter(somaCellControlType, "");
        Intrinsics.checkNotNullParameter(somaCellImageType, "");
        this.ColorUtils = charSequence;
        this.IsEnabledMessageCompanion = charSequence2;
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = z;
        this.FlutterError = somaCellControlType;
        this.WakelockPlusApi = somaCellImageType;
        this.ToggleMessageCompanion = function1;
    }

    public /* synthetic */ SomaCellVO(String str, CharSequence charSequence, String str2, boolean z, SomaCellControlType.None none, SomaCellImageType.TextOnly textOnly, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : charSequence, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? SomaCellControlType.None.INSTANCE : none, (i & 32) != 0 ? SomaCellImageType.TextOnly.INSTANCE : textOnly, (i & 64) == 0 ? function1 : null);
    }

    public final String toString() {
        CharSequence charSequence = this.ColorUtils;
        CharSequence charSequence2 = this.IsEnabledMessageCompanion;
        String str = this.ColorUtilsCompanion;
        boolean z = this.IsEnabledMessage;
        SomaCellControlType somaCellControlType = this.FlutterError;
        SomaCellImageType somaCellImageType = this.WakelockPlusApi;
        Function1<? super Boolean, Unit> function1 = this.ToggleMessageCompanion;
        StringBuilder sb = new StringBuilder("SomaCellVO(ColorUtils=");
        sb.append((Object) charSequence);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append((Object) charSequence2);
        sb.append(", ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessage=");
        sb.append(z);
        sb.append(", FlutterError=");
        sb.append(somaCellControlType);
        sb.append(", WakelockPlusApi=");
        sb.append(somaCellImageType);
        sb.append(", ToggleMessageCompanion=");
        sb.append(function1);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtils.hashCode();
        CharSequence charSequence = this.IsEnabledMessageCompanion;
        int iHashCode2 = charSequence == null ? 0 : charSequence.hashCode();
        String str = this.ColorUtilsCompanion;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int iHashCode4 = this.FlutterError.hashCode();
        int iHashCode5 = this.WakelockPlusApi.hashCode();
        Function1<? super Boolean, Unit> function1 = this.ToggleMessageCompanion;
        return (((((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iM) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (function1 != null ? function1.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaCellVO)) {
            return false;
        }
        SomaCellVO somaCellVO = (SomaCellVO) p0;
        return Intrinsics.areEqual(this.ColorUtils, somaCellVO.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaCellVO.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.ColorUtilsCompanion, somaCellVO.ColorUtilsCompanion) && this.IsEnabledMessage == somaCellVO.IsEnabledMessage && Intrinsics.areEqual(this.FlutterError, somaCellVO.FlutterError) && Intrinsics.areEqual(this.WakelockPlusApi, somaCellVO.WakelockPlusApi) && Intrinsics.areEqual(this.ToggleMessageCompanion, somaCellVO.ToggleMessageCompanion);
    }

    public SomaCellVO() {
        this(null, null, null, false, null, null, null, 127, null);
    }
}
