package androidx.collection;

import com.tencent.youtu.sdkkitframework.common.WeJson;
import kotlin.Metadata;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\b6\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0016\u0010\u0010\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0012\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0016\u0010\u000e\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0016\u0010\u0011\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0015\u001a\u00020\u00138\u0000@\u0000X\u0080\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014\u0082\u0001\u0001\u0016"}, d2 = {"Landroidx/collection/LongLongMap;", "", "<init>", "()V", "p0", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "ColorUtilsCompanion", "I", "FlutterError", "IsEnabledMessage", "ColorUtils", "", "[J", "IsEnabledMessageCompanion", "Landroidx/collection/MutableLongLongMap;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class LongLongMap {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    public long[] IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public int FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    public long[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public int ColorUtils;
    public long[] IsEnabledMessageCompanion;

    private LongLongMap() {
        this.IsEnabledMessage = ScatterMapKt.IsEnabledMessageCompanion;
        this.ColorUtilsCompanion = LongSetKt.IsEnabledMessage();
        this.IsEnabledMessageCompanion = LongSetKt.IsEnabledMessage();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c6, code lost:
    
        r5 = -9187201950435737472L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d4, code lost:
    
        if (((r2 & ((~r2) << 6)) & (-9187201950435737472L)) == 0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d6, code lost:
    
        r7 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.collection.LongLongMap.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        long[] jArr = this.ColorUtilsCompanion;
        long[] jArr2 = this.IsEnabledMessageCompanion;
        long[] jArr3 = this.IsEnabledMessage;
        int length = jArr3.length - 2;
        int i = 0;
        if (length >= 0) {
            int i2 = 0;
            int iM = 0;
            while (true) {
                long j = jArr3[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            iM += UByte$$ExternalSyntheticBackport0.m(jArr[i5]) ^ UByte$$ExternalSyntheticBackport0.m(jArr2[i5]);
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return iM;
                    }
                }
                if (i2 == length) {
                    i = iM;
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
        int i3;
        int i4;
        if (this.ColorUtils == 0) {
            return WeJson.EMPTY_MAP;
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.ColorUtilsCompanion;
        long[] jArr2 = this.IsEnabledMessageCompanion;
        long[] jArr3 = this.IsEnabledMessage;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i5 = 0;
            int i6 = 0;
            while (true) {
                long j = jArr3[i5];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i5 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((255 & j) < 128) {
                            int i10 = (i5 << 3) + i9;
                            i2 = i5;
                            long j2 = jArr[i10];
                            i3 = i9;
                            long j3 = jArr2[i10];
                            sb.append(j2);
                            sb.append("=");
                            sb.append(j3);
                            i6++;
                            if (i6 < this.ColorUtils) {
                                sb.append(", ");
                            }
                            i4 = 8;
                        } else {
                            i2 = i5;
                            i3 = i9;
                            i4 = i7;
                        }
                        j >>= i4;
                        i9 = i3 + 1;
                        i7 = i4;
                        i5 = i2;
                    }
                    int i11 = i5;
                    if (i8 != i7) {
                        break;
                    }
                    i = i11;
                } else {
                    i = i5;
                }
                if (i == length) {
                    break;
                }
                i5 = i + 1;
            }
        }
        sb.append('}');
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "");
        return string;
    }

    public /* synthetic */ LongLongMap(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
