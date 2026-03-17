package androidx.compose.runtime.collection;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterMapKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\rR#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u000e8\u0007¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011"}, d2 = {"Landroidx/compose/runtime/collection/ScopeMap;", "", "T", "<init>", "()V", "p0", "p1", "", "ColorUtilsCompanion", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "FlutterError", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "(Ljava/lang/Object;)V", "Landroidx/collection/MutableScatterMap;", "Landroidx/collection/MutableScatterMap;", "IsEnabledMessage", "()Landroidx/collection/MutableScatterMap;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ScopeMap<T> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final MutableScatterMap<Object, Object> IsEnabledMessageCompanion = ScatterMapKt.IsEnabledMessageCompanion();

    public final boolean FlutterError(Object p0, T p1) {
        Object objIsEnabledMessageCompanion = this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(p0);
        if (objIsEnabledMessageCompanion == null) {
            return false;
        }
        if (objIsEnabledMessageCompanion instanceof MutableScatterSet) {
            MutableScatterSet mutableScatterSet = (MutableScatterSet) objIsEnabledMessageCompanion;
            boolean zFlutterError = mutableScatterSet.FlutterError(p1);
            if (zFlutterError && mutableScatterSet.IsEnabledMessageCompanion == 0) {
                this.IsEnabledMessageCompanion.ColorUtils(p0);
            }
            return zFlutterError;
        }
        if (!Intrinsics.areEqual(objIsEnabledMessageCompanion, p1)) {
            return false;
        }
        this.IsEnabledMessageCompanion.ColorUtils(p0);
        return true;
    }

    public final void ColorUtilsCompanion(Object p0, T p1) {
        MutableScatterMap<Object, Object> mutableScatterMap = this.IsEnabledMessageCompanion;
        int iColorUtilsCompanion = mutableScatterMap.ColorUtilsCompanion(p0);
        boolean z = iColorUtilsCompanion < 0;
        Object obj = z ? null : mutableScatterMap.IsEnabledMessageCompanion[iColorUtilsCompanion];
        if (obj != null) {
            if (obj instanceof MutableScatterSet) {
                Intrinsics.checkNotNull(obj, "");
                ((MutableScatterSet) obj).IsEnabledMessage(p1);
            } else if (obj != p1) {
                MutableScatterSet mutableScatterSet = new MutableScatterSet(0, 1, null);
                Intrinsics.checkNotNull(obj, "");
                mutableScatterSet.IsEnabledMessage(obj);
                mutableScatterSet.IsEnabledMessage(p1);
                p1 = (T) mutableScatterSet;
            }
            p1 = (T) obj;
        }
        if (z) {
            int i = ~iColorUtilsCompanion;
            mutableScatterMap.IsEnabledMessage[i] = p0;
            mutableScatterMap.IsEnabledMessageCompanion[i] = p1;
            return;
        }
        mutableScatterMap.IsEnabledMessageCompanion[iColorUtilsCompanion] = p1;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cc A[PHI: r22 r24 r25 r26 r27
      0x00cc: PHI (r22v3 long) = (r22v2 long), (r22v6 long) binds: [B:37:0x00ca, B:34:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r24v6 long[]) = (r24v5 long[]), (r24v9 long[]) binds: [B:37:0x00ca, B:34:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r25v4 int) = (r25v3 int), (r25v7 int) binds: [B:37:0x00ca, B:34:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r26v4 int) = (r26v3 int), (r26v7 int) binds: [B:37:0x00ca, B:34:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00cc: PHI (r27v3 long) = (r27v2 long), (r27v6 long) binds: [B:37:0x00ca, B:34:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void ColorUtilsCompanion(T r32) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.collection.ScopeMap.ColorUtilsCompanion(java.lang.Object):void");
    }

    public final MutableScatterMap<Object, Object> IsEnabledMessage() {
        return this.IsEnabledMessageCompanion;
    }
}
