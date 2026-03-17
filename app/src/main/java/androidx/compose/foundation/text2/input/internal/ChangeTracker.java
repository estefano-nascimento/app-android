package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.text2.input.TextFieldBuffer;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.text.TextRangeKt;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001aB\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004J1\u0010\u000b\u001a\u00020\n2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u000b\u001a\u00020\r2\u0006\u0010\u0002\u001a\u00020\u0006H\u0016ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00068WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/ChangeTracker;", "Landroidx/compose/foundation/text2/input/TextFieldBuffer$ChangeList;", "p0", "<init>", "(Landroidx/compose/foundation/text2/input/internal/ChangeTracker;)V", "Landroidx/compose/foundation/text2/input/internal/ChangeTracker$Change;", "", "p1", "p2", "p3", "", "ColorUtils", "(Landroidx/compose/foundation/text2/input/internal/ChangeTracker$Change;III)V", "Landroidx/compose/ui/text/TextRange;", "IsEnabledMessage", "(I)J", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "(III)V", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "ColorUtilsCompanion", "()I", "FlutterError", "Change"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ChangeTracker implements TextFieldBuffer.ChangeList {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private MutableVector<Change> ColorUtilsCompanion;
    public MutableVector<Change> IsEnabledMessage;

    public ChangeTracker(ChangeTracker changeTracker) {
        MutableVector<Change> mutableVector;
        int i;
        this.IsEnabledMessage = new MutableVector<>(new Change[16]);
        this.ColorUtilsCompanion = new MutableVector<>(new Change[16]);
        if (changeTracker == null || (mutableVector = changeTracker.IsEnabledMessage) == null || (i = mutableVector.ColorUtils) <= 0) {
            return;
        }
        Change[] changeArr = mutableVector.IsEnabledMessage;
        int i2 = 0;
        do {
            Change change = changeArr[i2];
            this.IsEnabledMessage.FlutterError(new Change(change.FlutterError, change.ColorUtils, change.ColorUtilsCompanion, change.IsEnabledMessageCompanion));
            i2++;
        } while (i2 < i);
    }

    public /* synthetic */ ChangeTracker(ChangeTracker changeTracker, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : changeTracker);
    }

    public final void IsEnabledMessageCompanion(int p0, int p1, int p2) {
        int i;
        if (p0 == p1 && p2 == 0) {
            return;
        }
        int iMin = Math.min(p0, p1);
        int iMax = Math.max(p0, p1);
        int i2 = p2 - (iMax - iMin);
        Change change = null;
        boolean z = false;
        for (int i3 = 0; i3 < this.IsEnabledMessage.ColorUtils; i3++) {
            Change change2 = this.IsEnabledMessage.IsEnabledMessage[i3];
            int i4 = change2.FlutterError;
            if ((iMin > i4 || i4 > iMax) && (iMin > (i = change2.ColorUtils) || i > iMax)) {
                if (change2.FlutterError > iMax && !z) {
                    ColorUtils(change, iMin, iMax, i2);
                    z = true;
                }
                if (z) {
                    change2.FlutterError += i2;
                    change2.ColorUtils += i2;
                }
                this.ColorUtilsCompanion.FlutterError(change2);
            } else if (change == null) {
                change = change2;
            } else {
                change.ColorUtils = change2.ColorUtils;
                change.IsEnabledMessageCompanion = change2.IsEnabledMessageCompanion;
            }
        }
        if (!z) {
            ColorUtils(change, iMin, iMax, i2);
        }
        MutableVector<Change> mutableVector = this.IsEnabledMessage;
        this.IsEnabledMessage = this.ColorUtilsCompanion;
        this.ColorUtilsCompanion = mutableVector;
        mutableVector.FlutterError();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChangeList(changes=[");
        MutableVector<Change> mutableVector = this.IsEnabledMessage;
        int i = mutableVector.ColorUtils;
        if (i > 0) {
            Change[] changeArr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            do {
                Change change = changeArr[i2];
                StringBuilder sb2 = new StringBuilder("(");
                sb2.append(change.ColorUtilsCompanion);
                sb2.append(',');
                sb2.append(change.IsEnabledMessageCompanion);
                sb2.append(")->(");
                sb2.append(change.FlutterError);
                sb2.append(',');
                sb2.append(change.ColorUtils);
                sb2.append(')');
                sb.append(sb2.toString());
                if (i2 < this.IsEnabledMessage.ColorUtils - 1) {
                    sb.append(", ");
                }
                i2++;
            } while (i2 < i);
        }
        sb.append("])");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u0016\u0010\u0014\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0016\u0010\u0016\u001a\u00020\u00028\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/ChangeTracker$Change;", "", "", "p0", "p1", "p2", "p3", "<init>", "(IIII)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessage", "I", "IsEnabledMessageCompanion", "ColorUtils", "ColorUtilsCompanion", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Change {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        int ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        int ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        int FlutterError;

        public Change(int i, int i2, int i3, int i4) {
            this.FlutterError = i;
            this.ColorUtils = i2;
            this.ColorUtilsCompanion = i3;
            this.IsEnabledMessageCompanion = i4;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Change(FlutterError=");
            sb.append(this.FlutterError);
            sb.append(", ColorUtils=");
            sb.append(this.ColorUtils);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(", IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (((((this.FlutterError * 31) + this.ColorUtils) * 31) + this.ColorUtilsCompanion) * 31) + this.IsEnabledMessageCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Change)) {
                return false;
            }
            Change change = (Change) p0;
            return this.FlutterError == change.FlutterError && this.ColorUtils == change.ColorUtils && this.ColorUtilsCompanion == change.ColorUtilsCompanion && this.IsEnabledMessageCompanion == change.IsEnabledMessageCompanion;
        }
    }

    private final void ColorUtils(Change p0, int p1, int p2, int p3) {
        int i;
        if (this.ColorUtilsCompanion.ColorUtils == 0) {
            i = 0;
        } else {
            MutableVector<Change> mutableVector = this.ColorUtilsCompanion;
            if (mutableVector.ColorUtils == 0) {
                throw new NoSuchElementException("MutableVector is empty.");
            }
            Change change = mutableVector.IsEnabledMessage[mutableVector.ColorUtils - 1];
            i = change.ColorUtils - change.IsEnabledMessageCompanion;
        }
        if (p0 == null) {
            int i2 = p1 - i;
            p0 = new Change(p1, p3 + p2, i2, (p2 - p1) + i2);
        } else {
            if (p0.FlutterError > p1) {
                p0.FlutterError = p1;
                p0.ColorUtilsCompanion = p1;
            }
            if (p2 > p0.ColorUtils) {
                int i3 = p0.ColorUtils;
                int i4 = p0.IsEnabledMessageCompanion;
                p0.ColorUtils = p2;
                p0.IsEnabledMessageCompanion = p2 - (i3 - i4);
            }
            p0.ColorUtils += p3;
        }
        this.ColorUtilsCompanion.FlutterError(p0);
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final int ColorUtilsCompanion() {
        return this.IsEnabledMessage.ColorUtils;
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final long IsEnabledMessage(int p0) {
        Change change = this.IsEnabledMessage.IsEnabledMessage[p0];
        return TextRangeKt.FlutterError(change.ColorUtilsCompanion, change.IsEnabledMessageCompanion);
    }

    @Override // androidx.compose.foundation.text2.input.TextFieldBuffer.ChangeList
    public final long ColorUtils(int p0) {
        Change change = this.IsEnabledMessage.IsEnabledMessage[p0];
        return TextRangeKt.FlutterError(change.FlutterError, change.ColorUtils);
    }

    public ChangeTracker() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
