package androidx.compose.runtime.snapshots;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\fR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\n\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0010R\u001e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\u0006\n\u0004\b\n\u0010\fR\u0016\u0010\u0007\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotDoubleIndexHeap;", "", "<init>", "()V", "", "p0", "", "ColorUtilsCompanion", "(I)V", "p1", "IsEnabledMessageCompanion", "(II)V", "I", "FlutterError", "", "IsEnabledMessage", "[I", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotDoubleIndexHeap {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int[] ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int IsEnabledMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int[] ColorUtilsCompanion = new int[16];

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    int[] IsEnabledMessageCompanion = new int[16];

    public SnapshotDoubleIndexHeap() {
        int[] iArr = new int[16];
        int i = 0;
        while (i < 16) {
            int i2 = i + 1;
            iArr[i] = i2;
            i = i2;
        }
        this.ColorUtils = iArr;
    }

    final void ColorUtilsCompanion(int p0) {
        int[] iArr = this.ColorUtilsCompanion;
        int i = iArr[p0];
        while (p0 > 0) {
            int i2 = ((p0 + 1) >> 1) - 1;
            if (iArr[i2] <= i) {
                return;
            }
            IsEnabledMessageCompanion(i2, p0);
            p0 = i2;
        }
    }

    final void IsEnabledMessageCompanion(int p0, int p1) {
        int[] iArr = this.ColorUtilsCompanion;
        int[] iArr2 = this.IsEnabledMessageCompanion;
        int[] iArr3 = this.ColorUtils;
        int i = iArr[p0];
        iArr[p0] = iArr[p1];
        iArr[p1] = i;
        int i2 = iArr2[p0];
        iArr2[p0] = iArr2[p1];
        iArr2[p1] = i2;
        iArr3[iArr2[p0]] = p0;
        iArr3[iArr2[p1]] = p1;
    }
}
