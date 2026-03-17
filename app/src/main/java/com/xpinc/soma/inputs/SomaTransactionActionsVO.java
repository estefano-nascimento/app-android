package com.xpinc.soma.inputs;

import com.xpinc.soma.buttons.model.Action;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012"}, d2 = {"Lcom/xpinc/soma/inputs/SomaTransactionActionsVO;", "", "Lcom/xpinc/soma/buttons/model/Action;", "p0", "p1", "p2", "<init>", "(Lcom/xpinc/soma/buttons/model/Action;Lcom/xpinc/soma/buttons/model/Action;Lcom/xpinc/soma/buttons/model/Action;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "Lcom/xpinc/soma/buttons/model/Action;", "FlutterError", "ColorUtils"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class SomaTransactionActionsVO {
    final Action ColorUtils;
    final Action ColorUtilsCompanion;
    final Action FlutterError;

    public SomaTransactionActionsVO(Action action, Action action2, Action action3) {
        Intrinsics.checkNotNullParameter(action, "");
        Intrinsics.checkNotNullParameter(action3, "");
        this.ColorUtilsCompanion = action;
        this.FlutterError = action2;
        this.ColorUtils = action3;
    }

    public /* synthetic */ SomaTransactionActionsVO(Action action, Action action2, Action action3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(action, (i & 2) != 0 ? null : action2, action3);
    }

    public final String toString() {
        Action action = this.ColorUtilsCompanion;
        Action action2 = this.FlutterError;
        Action action3 = this.ColorUtils;
        StringBuilder sb = new StringBuilder("SomaTransactionActionsVO(ColorUtilsCompanion=");
        sb.append(action);
        sb.append(", FlutterError=");
        sb.append(action2);
        sb.append(", ColorUtils=");
        sb.append(action3);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        int iHashCode = this.ColorUtilsCompanion.hashCode();
        Action action = this.FlutterError;
        return (((iHashCode * 31) + (action == null ? 0 : action.hashCode())) * 31) + this.ColorUtils.hashCode();
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof SomaTransactionActionsVO)) {
            return false;
        }
        SomaTransactionActionsVO somaTransactionActionsVO = (SomaTransactionActionsVO) p0;
        return Intrinsics.areEqual(this.ColorUtilsCompanion, somaTransactionActionsVO.ColorUtilsCompanion) && Intrinsics.areEqual(this.FlutterError, somaTransactionActionsVO.FlutterError) && Intrinsics.areEqual(this.ColorUtils, somaTransactionActionsVO.ColorUtils);
    }
}
