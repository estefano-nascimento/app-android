package androidx.collection;

import com.tencent.youtu.sdkkitframework.common.WeJson;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u000e\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0010\u001a\u00020\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0013\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0016\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017\u0082\u0001\u0001\u0018"}, d2 = {"Landroidx/collection/FloatLongMap;", "", "<init>", "()V", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "FlutterError", "", "IsEnabledMessage", "[F", "", "ColorUtils", "[J", "Landroidx/collection/MutableFloatLongMap;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class FloatLongMap {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public long[] IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public long[] ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public float[] ColorUtilsCompanion;
    public int IsEnabledMessageCompanion;

    private FloatLongMap() {
        this.IsEnabledMessage = ScatterMapKt.IsEnabledMessageCompanion;
        this.ColorUtilsCompanion = FloatSetKt.ColorUtilsCompanion();
        this.ColorUtils = LongSetKt.IsEnabledMessage();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bd, code lost:
    
        r5 = -9187201950435737472L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cb, code lost:
    
        if (((r2 & ((~r2) << 6)) & (-9187201950435737472L)) == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cd, code lost:
    
        r13 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.FloatLongMap.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        float[] fArr = this.ColorUtilsCompanion;
        long[] jArr = this.ColorUtils;
        long[] jArr2 = this.IsEnabledMessage;
        int length = jArr2.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iFloatToIntBits = 0;
            while (true) {
                long j = jArr2[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            iFloatToIntBits += Float.floatToIntBits(fArr[i5]) ^ UByte$$ExternalSyntheticBackport0.m(jArr[i5]);
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return iFloatToIntBits;
                    }
                }
                if (i2 == length) {
                    i = iFloatToIntBits;
                    break;
                }
                i2++;
            }
        }
        return i;
    }

    public String toString() {
        int i;
        int i2;
        if (this.FlutterError == 0) {
            return WeJson.EMPTY_MAP;
        }
        StringBuilder sb = new StringBuilder("{");
        float[] fArr = this.ColorUtilsCompanion;
        long[] jArr = this.ColorUtils;
        long[] jArr2 = this.IsEnabledMessage;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i3 = 0;
            int i4 = 0;
            while (true) {
                long j = jArr2[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            float f = fArr[i7];
                            i2 = i3;
                            long j2 = jArr[i7];
                            sb.append(f);
                            sb.append("=");
                            sb.append(j2);
                            i4++;
                            if (i4 < this.FlutterError) {
                                sb.append(", ");
                            }
                        } else {
                            i2 = i3;
                        }
                        j >>= 8;
                        i6++;
                        i3 = i2;
                    }
                    int i8 = i3;
                    if (i5 != 8) {
                        break;
                    }
                    i = i8;
                } else {
                    i = i3;
                }
                if (i == length) {
                    break;
                }
                i3 = i + 1;
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public /* synthetic */ FloatLongMap(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
