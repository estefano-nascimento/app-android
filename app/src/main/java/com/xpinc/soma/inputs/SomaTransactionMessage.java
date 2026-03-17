package com.xpinc.soma.inputs;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0012\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u00068\u0007¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionMessage;", "", "", "p0", "Lcom/xpinc/soma/inputs/SomaTransactionMessageType;", "p1", "", "p2", "<init>", "(Ljava/lang/String;Lcom/xpinc/soma/inputs/SomaTransactionMessageType;J)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "Ljava/lang/String;", "ColorUtils", "Lcom/xpinc/soma/inputs/SomaTransactionMessageType;", "FlutterError", "J"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaTransactionMessage {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final SomaTransactionMessageType IsEnabledMessageCompanion;
    final long FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final String ColorUtils;

    public SomaTransactionMessage(String str, SomaTransactionMessageType somaTransactionMessageType, long j) {
        Intrinsics.checkNotNullParameter(str, "");
        Intrinsics.checkNotNullParameter(somaTransactionMessageType, "");
        this.ColorUtils = str;
        this.IsEnabledMessageCompanion = somaTransactionMessageType;
        this.FlutterError = j;
    }

    public /* synthetic */ SomaTransactionMessage(String str, SomaTransactionMessageType somaTransactionMessageType, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? SomaTransactionMessageType.IsEnabledMessageCompanion : somaTransactionMessageType, (i & 4) != 0 ? -1L : j);
    }

    public final String toString() {
        String str = this.ColorUtils;
        SomaTransactionMessageType somaTransactionMessageType = this.IsEnabledMessageCompanion;
        long j = this.FlutterError;
        StringBuilder sb = new StringBuilder("SomaTransactionMessage(ColorUtils=");
        sb.append(str);
        sb.append(", IsEnabledMessageCompanion=");
        sb.append(somaTransactionMessageType);
        sb.append(", FlutterError=");
        sb.append(j);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (((this.ColorUtils.hashCode() * 31) + this.IsEnabledMessageCompanion.hashCode()) * 31) + UByte$$ExternalSyntheticBackport0.m(this.FlutterError);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaTransactionMessage)) {
            return false;
        }
        SomaTransactionMessage somaTransactionMessage = (SomaTransactionMessage) p0;
        return Intrinsics.areEqual(this.ColorUtils, somaTransactionMessage.ColorUtils) && this.IsEnabledMessageCompanion == somaTransactionMessage.IsEnabledMessageCompanion && this.FlutterError == somaTransactionMessage.FlutterError;
    }
}
