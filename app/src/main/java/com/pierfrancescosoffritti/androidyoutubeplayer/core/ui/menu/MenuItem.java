package com.pierfrancescosoffritti.androidyoutubeplayer.core.ui.menu;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u00068\u0007¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\u0012\u001a\u00020\u000f8\u0007¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0011\u0010\f\u001a\u00020\t8\u0007¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013"}, d2 = {"Lcom/pierfrancescosoffritti/androidyoutubeplayer/core/ui/menu/MenuItem;", "", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "Ljava/lang/Integer;", "FlutterError", "Landroid/view/View$OnClickListener;", "IsEnabledMessageCompanion", "Landroid/view/View$OnClickListener;", "ColorUtilsCompanion", "Ljava/lang/String;"}, k = 1, mv = {2, 2, 0})
public final /* data */ class MenuItem {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public final String IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Integer FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public final View.OnClickListener ColorUtilsCompanion;

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuItem(IsEnabledMessage=");
        sb.append(this.IsEnabledMessage);
        sb.append(", FlutterError=");
        sb.append(this.FlutterError);
        sb.append(", ColorUtilsCompanion=");
        sb.append(this.ColorUtilsCompanion);
        sb.append(")");
        return sb.toString();
    }

    public final int hashCode() {
        String str = this.IsEnabledMessage;
        int iHashCode = str != null ? str.hashCode() : 0;
        Integer num = this.FlutterError;
        int iHashCode2 = num != null ? num.hashCode() : 0;
        View.OnClickListener onClickListener = this.ColorUtilsCompanion;
        return (((iHashCode * 31) + iHashCode2) * 31) + (onClickListener != null ? onClickListener.hashCode() : 0);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof MenuItem)) {
            return false;
        }
        MenuItem menuItem = (MenuItem) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, menuItem.IsEnabledMessage) && Intrinsics.areEqual(this.FlutterError, menuItem.FlutterError) && Intrinsics.areEqual(this.ColorUtilsCompanion, menuItem.ColorUtilsCompanion);
    }
}
