package com.xpinc.soma.shortcuts.lg;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u00048\u0007¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0007¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011"}, d2 = {"Lcom/xpinc/soma/shortcuts/lg/SomaShortcutLGVO;", "", "", "p0", "", "p1", "p2", "<init>", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "FlutterError", "Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/Integer;", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaShortcutLGVO {
    final String ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final Integer FlutterError;

    public SomaShortcutLGVO(String str, Integer num, String str2) {
        this.IsEnabledMessage = str;
        this.FlutterError = num;
        this.ColorUtils = str2;
    }

    public /* synthetic */ SomaShortcutLGVO(String str, Integer num, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2);
    }

    public final String toString() {
        String str = this.IsEnabledMessage;
        Integer num = this.FlutterError;
        String str2 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("SomaShortcutLGVO(IsEnabledMessage=");
        sb.append(str);
        sb.append(", FlutterError=");
        sb.append(num);
        sb.append(", ColorUtils=");
        sb.append(str2);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.IsEnabledMessage;
        int iHashCode = str == null ? 0 : str.hashCode();
        Integer num = this.FlutterError;
        int iHashCode2 = num == null ? 0 : num.hashCode();
        String str2 = this.ColorUtils;
        return (((iHashCode * 31) + iHashCode2) * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaShortcutLGVO)) {
            return false;
        }
        SomaShortcutLGVO somaShortcutLGVO = (SomaShortcutLGVO) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, somaShortcutLGVO.IsEnabledMessage) && Intrinsics.areEqual(this.FlutterError, somaShortcutLGVO.FlutterError) && Intrinsics.areEqual(this.ColorUtils, somaShortcutLGVO.ColorUtils);
    }

    public SomaShortcutLGVO() {
        this(null, null, null, 7, null);
    }
}
