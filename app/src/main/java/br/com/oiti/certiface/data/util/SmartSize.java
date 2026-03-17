package br.com.oiti.certiface.data.util;

import android.util.Size;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\u00028\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0016\u0010\u0010\u001a\u00020\u000e8\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010\u000f"}, d2 = {"Lbr/com/oiti/certiface/data/util/SmartSize;", "", "", "p0", "p1", "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "FlutterError", "I", "IsEnabledMessageCompanion", "IsEnabledMessage", "Landroid/util/Size;", "Landroid/util/Size;", "ColorUtilsCompanion"}, k = 1, mv = {1, 4, 2})
public final class SmartSize {

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int IsEnabledMessageCompanion;
    int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    Size ColorUtilsCompanion;

    public SmartSize(int i, int i2) {
        Size size = new Size(i, i2);
        this.ColorUtilsCompanion = size;
        this.IsEnabledMessageCompanion = Math.max(size.getWidth(), this.ColorUtilsCompanion.getHeight());
        this.IsEnabledMessage = Math.min(this.ColorUtilsCompanion.getWidth(), this.ColorUtilsCompanion.getHeight());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SmartSize(");
        sb.append(this.IsEnabledMessageCompanion);
        sb.append('x');
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }
}
