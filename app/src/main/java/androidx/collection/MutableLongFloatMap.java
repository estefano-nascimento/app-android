package androidx.collection;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0016\u0010\b\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/collection/MutableLongFloatMap;", "Landroidx/collection/LongFloatMap;", "", "p0", "<init>", "(I)V", "WakelockPlusApi", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableLongFloatMap extends LongFloatMap {

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    public /* synthetic */ MutableLongFloatMap(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 6 : i);
    }

    public MutableLongFloatMap(int i) {
        long[] jArr;
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        int iColorUtils = ScatterMapKt.ColorUtils(i);
        int iMax = iColorUtils > 0 ? Math.max(7, ScatterMapKt.IsEnabledMessage(iColorUtils)) : 0;
        this.IsEnabledMessage = iMax;
        if (iMax == 0) {
            jArr = ScatterMapKt.IsEnabledMessageCompanion;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
        }
        this.IsEnabledMessageCompanion = jArr;
        long[] jArr2 = this.IsEnabledMessageCompanion;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr2[i2] = (jArr2[i2] & (~j)) | j;
        this.IsEnabledMessageCompanion = ScatterMapKt.IsEnabledMessageCompanion(this.IsEnabledMessage) - this.ColorUtilsCompanion;
        this.ColorUtils = new long[iMax];
        this.FlutterError = new float[iMax];
    }

    public MutableLongFloatMap() {
        this(0, 1, null);
    }
}
