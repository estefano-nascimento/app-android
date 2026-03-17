package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\fJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\tR\u0016\u0010\u0012\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\u0016\u0010\n\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0014R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0017"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo;", "", "<init>", "()V", "", "p0", "p1", "", "ColorUtils", "(II)V", "IsEnabledMessage", "(I)V", "(II)I", "", "IsEnabledMessageCompanion", "(I)[I", "ColorUtilsCompanion", "(I)I", "FlutterError", "I", "[I", "Lkotlin/collections/ArrayDeque;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo$SpannedItem;", "Lkotlin/collections/ArrayDeque;", "Companion", "SpannedItem"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridLaneInfo {
    public static final int FlutterError = 8;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int[] IsEnabledMessage = new int[16];

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final ArrayDeque<SpannedItem> ColorUtilsCompanion = new ArrayDeque<>();

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int FlutterError;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0015\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00048\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLaneInfo$SpannedItem;", "", "", "p0", "", "p1", "<init>", "(I[I)V", "ColorUtils", "[I", "IsEnabledMessage", "I", "FlutterError", "()I", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SpannedItem {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        int[] IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        public SpannedItem(int i, int[] iArr) {
            this.ColorUtilsCompanion = i;
            this.IsEnabledMessage = iArr;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    public final void FlutterError(int p0, int p1) {
        if (p0 < 0) {
            throw new IllegalArgumentException("Negative lanes are not supported".toString());
        }
        IsEnabledMessage(p0);
        this.IsEnabledMessage[p0 - this.FlutterError] = p1 + 1;
    }

    public final int IsEnabledMessage(int p0, int p1) {
        int length = this.FlutterError + this.IsEnabledMessage.length;
        for (int i = p0 + 1; i < length; i++) {
            int iColorUtilsCompanion = ColorUtilsCompanion(i);
            if (iColorUtilsCompanion == p1 || iColorUtilsCompanion == -1 || iColorUtilsCompanion == -2) {
                return i;
            }
        }
        return this.FlutterError + this.IsEnabledMessage.length;
    }

    public final int[] IsEnabledMessageCompanion(int p0) {
        ArrayDeque<SpannedItem> arrayDeque = this.ColorUtilsCompanion;
        final Integer numValueOf = Integer.valueOf(p0);
        SpannedItem spannedItem = (SpannedItem) CollectionsKt.getOrNull(this.ColorUtilsCompanion, CollectionsKt.binarySearch(arrayDeque, 0, arrayDeque.size(), new Function1<SpannedItem, Integer>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo$getGaps$$inlined$binarySearchBy$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(LazyStaggeredGridLaneInfo.SpannedItem spannedItem2) {
                return Integer.valueOf(ComparisonsKt.compareValues(Integer.valueOf(spannedItem2.getColorUtilsCompanion()), numValueOf));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        }));
        if (spannedItem != null) {
            return spannedItem.IsEnabledMessage;
        }
        return null;
    }

    private final void ColorUtils(int p0, int p1) {
        if (p0 > 131072) {
            StringBuilder sb = new StringBuilder("Requested item capacity ");
            sb.append(p0);
            sb.append(" is larger than max supported: 131072!");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int[] iArr = this.IsEnabledMessage;
        if (iArr.length < p0) {
            int length = iArr.length;
            while (length < p0) {
                length *= 2;
            }
            this.IsEnabledMessage = ArraysKt.copyInto$default(this.IsEnabledMessage, new int[length], p1, 0, 0, 12, (Object) null);
        }
    }

    public final void IsEnabledMessage(int p0) {
        int i = this.FlutterError;
        int i2 = p0 - i;
        if (i2 < 0 || i2 >= 131072) {
            int iMax = Math.max(p0 - (this.IsEnabledMessage.length / 2), 0);
            this.FlutterError = iMax;
            int i3 = iMax - i;
            if (i3 >= 0) {
                int[] iArr = this.IsEnabledMessage;
                if (i3 < iArr.length) {
                    ArraysKt.copyInto(iArr, iArr, 0, i3, iArr.length);
                }
                int[] iArr2 = this.IsEnabledMessage;
                ArraysKt.fill(iArr2, 0, Math.max(0, iArr2.length - i3), this.IsEnabledMessage.length);
            } else {
                int i4 = -i3;
                int[] iArr3 = this.IsEnabledMessage;
                if (iArr3.length + i4 < 131072) {
                    ColorUtils(iArr3.length + i4 + 1, i4);
                } else {
                    if (i4 < iArr3.length) {
                        ArraysKt.copyInto(iArr3, iArr3, i4, 0, iArr3.length - i4);
                    }
                    int[] iArr4 = this.IsEnabledMessage;
                    ArraysKt.fill(iArr4, 0, 0, Math.min(iArr4.length, i4));
                }
            }
        } else {
            ColorUtils(i2 + 1, 0);
        }
        while ((!this.ColorUtilsCompanion.isEmpty()) && this.ColorUtilsCompanion.first().getColorUtilsCompanion() < this.FlutterError) {
            this.ColorUtilsCompanion.removeFirst();
        }
        while ((!this.ColorUtilsCompanion.isEmpty()) && this.ColorUtilsCompanion.last().getColorUtilsCompanion() > this.FlutterError + this.IsEnabledMessage.length) {
            this.ColorUtilsCompanion.removeLast();
        }
    }

    public final int ColorUtilsCompanion(int p0) {
        int i = this.FlutterError;
        if (p0 < i) {
            return -1;
        }
        if (p0 < this.IsEnabledMessage.length + i) {
            return r1[p0 - i] - 1;
        }
        return -1;
    }
}
