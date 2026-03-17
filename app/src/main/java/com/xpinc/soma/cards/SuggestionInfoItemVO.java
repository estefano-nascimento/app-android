package com.xpinc.soma.cards;

import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0015\u001a\u00020\u00048\u0007¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lcom/xpinc/soma/cards/SuggestionInfoItemVO;", "", "", "p0", "", "p1", "<init>", "(Ljava/lang/CharSequence;Z)V", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "Ljava/lang/CharSequence;", "IsEnabledMessageCompanion", "FlutterError", "Z", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SuggestionInfoItemVO {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final CharSequence IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final boolean ColorUtilsCompanion;

    private SuggestionInfoItemVO(CharSequence charSequence, boolean z) {
        Intrinsics.checkNotNullParameter(charSequence, "");
        this.IsEnabledMessageCompanion = charSequence;
        this.ColorUtilsCompanion = z;
    }

    public /* synthetic */ SuggestionInfoItemVO(CharSequence charSequence, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(charSequence, (i & 2) != 0 ? false : z);
    }

    public final String toString() {
        CharSequence charSequence = this.IsEnabledMessageCompanion;
        boolean z = this.ColorUtilsCompanion;
        StringBuilder sb = new StringBuilder("SuggestionInfoItemVO(IsEnabledMessageCompanion=");
        sb.append((Object) charSequence);
        sb.append(", ColorUtilsCompanion=");
        sb.append(z);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        return (this.IsEnabledMessageCompanion.hashCode() * 31) + UByte$$ExternalSyntheticBackport0.m(this.ColorUtilsCompanion);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SuggestionInfoItemVO)) {
            return false;
        }
        SuggestionInfoItemVO suggestionInfoItemVO = (SuggestionInfoItemVO) p0;
        return Intrinsics.areEqual(this.IsEnabledMessageCompanion, suggestionInfoItemVO.IsEnabledMessageCompanion) && this.ColorUtilsCompanion == suggestionInfoItemVO.ColorUtilsCompanion;
    }
}
