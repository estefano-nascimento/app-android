package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.collection.MutableVector;
import java.util.NoSuchElementException;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0006\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\b\u0010\nR\u0011\u0010\f\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\u000b\u0010\n"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo;", "", "<init>", "()V", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;", "ColorUtilsCompanion", "Landroidx/compose/runtime/collection/MutableVector;", "FlutterError", "", "()I", "IsEnabledMessageCompanion", "ColorUtils", "Interval"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyLayoutBeyondBoundsInfo {
    public static final int IsEnabledMessage = MutableVector.IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final MutableVector<Interval> FlutterError = new MutableVector<>(new Interval[16]);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u000bR\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u0013\u0010\u000b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutBeyondBoundsInfo$Interval;", "", "", "p0", "p1", "<init>", "(II)V", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtils", "I", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class Interval {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int IsEnabledMessageCompanion;

        public Interval(int i, int i2) {
            this.IsEnabledMessageCompanion = i;
            this.ColorUtilsCompanion = i2;
            if (i < 0) {
                throw new IllegalArgumentException("negative start index".toString());
            }
            if (i2 < i) {
                throw new IllegalArgumentException("end index greater than start".toString());
            }
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Interval(IsEnabledMessageCompanion=");
            sb.append(this.IsEnabledMessageCompanion);
            sb.append(", ColorUtilsCompanion=");
            sb.append(this.ColorUtilsCompanion);
            sb.append(')');
            return sb.toString();
        }

        public final int hashCode() {
            return (this.IsEnabledMessageCompanion * 31) + this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        public final boolean equals(Object p0) {
            if (this == p0) {
                return true;
            }
            if (!(p0 instanceof Interval)) {
                return false;
            }
            Interval interval = (Interval) p0;
            return this.IsEnabledMessageCompanion == interval.IsEnabledMessageCompanion && this.ColorUtilsCompanion == interval.ColorUtilsCompanion;
        }
    }

    public final int FlutterError() {
        MutableVector<Interval> mutableVector = this.FlutterError;
        if (mutableVector.ColorUtils != 0) {
            int i = 0;
            int colorUtilsCompanion = mutableVector.IsEnabledMessage[0].getColorUtilsCompanion();
            MutableVector<Interval> mutableVector2 = this.FlutterError;
            int i2 = mutableVector2.ColorUtils;
            if (i2 > 0) {
                Interval[] intervalArr = mutableVector2.IsEnabledMessage;
                do {
                    Interval interval = intervalArr[i];
                    if (interval.getColorUtilsCompanion() > colorUtilsCompanion) {
                        colorUtilsCompanion = interval.getColorUtilsCompanion();
                    }
                    i++;
                } while (i < i2);
            }
            return colorUtilsCompanion;
        }
        throw new NoSuchElementException("MutableVector is empty.");
    }

    public final int IsEnabledMessageCompanion() {
        MutableVector<Interval> mutableVector = this.FlutterError;
        if (mutableVector.ColorUtils != 0) {
            int i = 0;
            int isEnabledMessageCompanion = mutableVector.IsEnabledMessage[0].getIsEnabledMessageCompanion();
            MutableVector<Interval> mutableVector2 = this.FlutterError;
            int i2 = mutableVector2.ColorUtils;
            if (i2 > 0) {
                Interval[] intervalArr = mutableVector2.IsEnabledMessage;
                do {
                    Interval interval = intervalArr[i];
                    if (interval.getIsEnabledMessageCompanion() < isEnabledMessageCompanion) {
                        isEnabledMessageCompanion = interval.getIsEnabledMessageCompanion();
                    }
                    i++;
                } while (i < i2);
            }
            if (isEnabledMessageCompanion >= 0) {
                return isEnabledMessageCompanion;
            }
            throw new IllegalArgumentException("negative minIndex".toString());
        }
        throw new NoSuchElementException("MutableVector is empty.");
    }
}
