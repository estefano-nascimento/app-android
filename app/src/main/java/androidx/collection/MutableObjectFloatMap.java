package androidx.collection;

import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/collection/MutableObjectFloatMap;", "K", "Landroidx/collection/ObjectFloatMap;", "", "p0", "<init>", "(I)V", "Messages_gKt", "I", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MutableObjectFloatMap<K> extends ObjectFloatMap<K> {

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private int IsEnabledMessageCompanion;

    public /* synthetic */ MutableObjectFloatMap(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 6 : i);
    }

    public MutableObjectFloatMap(int i) {
        long[] jArr;
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("Capacity must be a positive value.".toString());
        }
        int iColorUtils = ScatterMapKt.ColorUtils(i);
        int iMax = iColorUtils > 0 ? Math.max(7, ScatterMapKt.IsEnabledMessage(iColorUtils)) : 0;
        this.FlutterError = iMax;
        if (iMax == 0) {
            jArr = ScatterMapKt.IsEnabledMessageCompanion;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            ArraysKt.fill$default(jArr, -9187201950435737472L, 0, 0, 6, (Object) null);
        }
        this.ColorUtils = jArr;
        long[] jArr2 = this.ColorUtils;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr2[i2] = (jArr2[i2] & (~j)) | j;
        this.IsEnabledMessageCompanion = ScatterMapKt.IsEnabledMessageCompanion(this.FlutterError) - this.IsEnabledMessageCompanion;
        this.IsEnabledMessage = new Object[iMax];
        this.ColorUtilsCompanion = new float[iMax];
    }

    public MutableObjectFloatMap() {
        this(0, 1, null);
    }
}
