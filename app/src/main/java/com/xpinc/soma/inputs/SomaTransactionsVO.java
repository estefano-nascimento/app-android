package com.xpinc.soma.inputs;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.xpinc.soma.buttons.model.Action;
import com.xpinc.soma.inputs.SomaTransactionType;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0011\u0010!\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0011\u0010\"\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0011\u0010%\u001a\u00020\u00078\u0007¢\u0006\u0006\n\u0004\b#\u0010$R\u0011\u0010'\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0011\u0010#\u001a\u00020\n8\u0007¢\u0006\u0006\n\u0004\b%\u0010(R\u0013\u0010*\u001a\u0004\u0018\u00010\f8\u0007¢\u0006\u0006\n\u0004\b'\u0010)R\u001f\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000e8\u0007¢\u0006\u0006\n\u0004\b\"\u0010+R\u0011\u0010\u001f\u001a\u00020\n8\u0007¢\u0006\u0006\n\u0004\b\u001e\u0010("}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionsVO;", "", "", "p0", "", "p1", "p2", "Lcom/xpinc/soma/inputs/SomaTransactionType;", "p3", "p4", "", "p5", "Lcom/xpinc/soma/inputs/SomaTransactionActionsVO;", "p6", "Lkotlin/Function1;", "Lcom/xpinc/soma/buttons/model/Action;", "", "p7", "p8", "<init>", "(Ljava/lang/String;DLjava/lang/String;Lcom/xpinc/soma/inputs/SomaTransactionType;Ljava/lang/String;ZLcom/xpinc/soma/inputs/SomaTransactionActionsVO;Lkotlin/jvm/functions/Function1;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "ToggleMessageCompanion", "Ljava/lang/String;", "ColorUtilsCompanion", "WakelockPlusApiCompanion", "D", "IsEnabledMessage", "IsEnabledMessageCompanion", "Messages_gKt", "Lcom/xpinc/soma/inputs/SomaTransactionType;", "FlutterError", "ToggleMessage", "ColorUtils", "Z", "Lcom/xpinc/soma/inputs/SomaTransactionActionsVO;", "WakelockPlusApi", "Lkotlin/jvm/functions/Function1;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaTransactionsVO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final SomaTransactionActionsVO WakelockPlusApi;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final boolean Messages_gKt;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final String IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final Function1<Action, Unit> ToggleMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final SomaTransactionType FlutterError;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    final String ColorUtils;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final double IsEnabledMessage;

    /* JADX WARN: Multi-variable type inference failed */
    private SomaTransactionsVO(String str, double d, String str2, SomaTransactionType somaTransactionType, String str3, boolean z, SomaTransactionActionsVO somaTransactionActionsVO, Function1<? super Action, Unit> function1, boolean z2) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(str2, "");
        Intrinsics.checkNotNullParameter(somaTransactionType, "");
        Intrinsics.checkNotNullParameter(str3, "");
        this.ColorUtilsCompanion = str;
        this.IsEnabledMessage = d;
        this.IsEnabledMessageCompanion = str2;
        this.FlutterError = somaTransactionType;
        this.ColorUtils = str3;
        this.Messages_gKt = z;
        this.WakelockPlusApi = somaTransactionActionsVO;
        this.ToggleMessageCompanion = function1;
        this.WakelockPlusApiCompanion = z2;
    }

    public /* synthetic */ SomaTransactionsVO(String str, double d, String str2, SomaTransactionType somaTransactionType, String str3, boolean z, SomaTransactionActionsVO somaTransactionActionsVO, Function1 function1, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : d, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? SomaTransactionType.Value.INSTANCE : somaTransactionType, (i & 16) == 0 ? str3 : "", (i & 32) != 0 ? true : z, (i & 64) != 0 ? null : somaTransactionActionsVO, (i & 128) == 0 ? function1 : null, (i & 256) != 0 ? false : z2);
    }

    public final String toString() {
        String str = this.ColorUtilsCompanion;
        double d = this.IsEnabledMessage;
        String str2 = this.IsEnabledMessageCompanion;
        SomaTransactionType somaTransactionType = this.FlutterError;
        String str3 = this.ColorUtils;
        boolean z = this.Messages_gKt;
        SomaTransactionActionsVO somaTransactionActionsVO = this.WakelockPlusApi;
        Function1<Action, Unit> function1 = this.ToggleMessageCompanion;
        boolean z2 = this.WakelockPlusApiCompanion;
        StringBuilder sb = new StringBuilder("SomaTransactionsVO(ColorUtilsCompanion=");
        sb.append(str);
        sb.append(", IsEnabledMessage=");
        sb.append(d);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(str2);
        sb.append(", FlutterError=");
        sb.append(somaTransactionType);
        sb.append(", ColorUtils=");
        sb.append(str3);
        sb.append(", Messages_gKt=");
        sb.append(z);
        sb.append(", WakelockPlusApi=");
        sb.append(somaTransactionActionsVO);
        sb.append(", ToggleMessageCompanion=");
        sb.append(function1);
        sb.append(", WakelockPlusApiCompanion=");
        sb.append(z2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        int iM = UByte$$ExternalSyntheticBackport0.m(this.IsEnabledMessage);
        int iHashCode2 = this.IsEnabledMessageCompanion.hashCode();
        int iHashCode3 = this.FlutterError.hashCode();
        int iHashCode4 = this.ColorUtils.hashCode();
        int iM2 = UByte$$ExternalSyntheticBackport0.m(this.Messages_gKt);
        SomaTransactionActionsVO somaTransactionActionsVO = this.WakelockPlusApi;
        int iHashCode5 = somaTransactionActionsVO == null ? 0 : somaTransactionActionsVO.hashCode();
        Function1<Action, Unit> function1 = this.ToggleMessageCompanion;
        return (((((((((((((((iHashCode * 31) + iM) * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iM2) * 31) + iHashCode5) * 31) + (function1 != null ? function1.hashCode() : 0)) * 31) + UByte$$ExternalSyntheticBackport0.m(this.WakelockPlusApiCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaTransactionsVO)) {
            return false;
        }
        SomaTransactionsVO somaTransactionsVO = (SomaTransactionsVO) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, somaTransactionsVO.ColorUtilsCompanion) && Double.compare(this.IsEnabledMessage, somaTransactionsVO.IsEnabledMessage) == 0 && Intrinsics.areEqual(this.IsEnabledMessageCompanion, somaTransactionsVO.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, somaTransactionsVO.FlutterError) && Intrinsics.areEqual(this.ColorUtils, somaTransactionsVO.ColorUtils) && this.Messages_gKt == somaTransactionsVO.Messages_gKt && Intrinsics.areEqual(this.WakelockPlusApi, somaTransactionsVO.WakelockPlusApi) && Intrinsics.areEqual(this.ToggleMessageCompanion, somaTransactionsVO.ToggleMessageCompanion) && this.WakelockPlusApiCompanion == somaTransactionsVO.WakelockPlusApiCompanion;
    }

    public SomaTransactionsVO() {
        this(null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, null, null, false, null, null, false, 511, null);
    }
}
