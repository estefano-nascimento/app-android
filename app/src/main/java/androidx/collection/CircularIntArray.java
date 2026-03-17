package androidx.collection;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\r\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\n\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u0016\u0010\u0007\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000bR\u0016\u0010\b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u000b"}, d2 = {"Landroidx/collection/CircularIntArray;", "", "", "p0", "<init>", "(I)V", "", "IsEnabledMessageCompanion", "FlutterError", "()I", "IsEnabledMessage", "I", "ColorUtils", "", "[I", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CircularIntArray {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int[] IsEnabledMessage;

    private CircularIntArray(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("capacity must be >= 1".toString());
        }
        if (i > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30".toString());
        }
        i = Integer.bitCount(i) != 1 ? Integer.highestOneBit(i - 1) << 1 : i;
        this.ColorUtils = i - 1;
        this.IsEnabledMessage = new int[i];
    }

    public /* synthetic */ CircularIntArray(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 8 : i);
    }

    public final void IsEnabledMessageCompanion(int p0) {
        int[] iArr = this.IsEnabledMessage;
        int i = this.FlutterError;
        iArr[i] = p0;
        int i2 = this.ColorUtils & (i + 1);
        this.FlutterError = i2;
        int i3 = this.IsEnabledMessageCompanion;
        if (i2 == i3) {
            int length = iArr.length;
            int i4 = length << 1;
            if (i4 < 0) {
                throw new RuntimeException("Max array capacity exceeded");
            }
            int[] iArr2 = new int[i4];
            ArraysKt.copyInto(iArr, iArr2, 0, i3, length);
            ArraysKt.copyInto(this.IsEnabledMessage, iArr2, length - i3, 0, this.IsEnabledMessageCompanion);
            this.IsEnabledMessage = iArr2;
            this.IsEnabledMessageCompanion = 0;
            this.FlutterError = length;
            this.ColorUtils = i4 - 1;
        }
    }

    public final int FlutterError() {
        int i = this.IsEnabledMessageCompanion;
        if (i == this.FlutterError) {
            CollectionPlatformUtils collectionPlatformUtils = CollectionPlatformUtils.INSTANCE;
            throw new ArrayIndexOutOfBoundsException();
        }
        int i2 = this.IsEnabledMessage[i];
        this.IsEnabledMessageCompanion = (i + 1) & this.ColorUtils;
        return i2;
    }

    public CircularIntArray() {
        this(0, 1, null);
    }
}
