package androidx.compose.runtime.snapshots;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0000\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB+\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0015\u0010\fJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u000eJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u0014\u0010\u0016\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "", "", "", "p0", "p1", "p2", "", "p3", "<init>", "(JJI[I)V", "IsEnabledMessage", "(Landroidx/compose/runtime/snapshots/SnapshotIdSet;)Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "FlutterError", "(I)Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "", "ColorUtils", "(I)Z", "", "iterator", "()Ljava/util/Iterator;", "ToggleMessage", "IsEnabledMessageCompanion", "", "toString", "()Ljava/lang/String;", "[I", "I", "J", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotIdSet implements Iterable<Integer>, KMappedMarker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final SnapshotIdSet IsEnabledMessage = new SnapshotIdSet(0, 0, 0, null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final long IsEnabledMessageCompanion;
    final long ColorUtilsCompanion;
    final int FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final int[] IsEnabledMessage;

    private SnapshotIdSet(long j, long j2, int i, int[] iArr) {
        this.ColorUtilsCompanion = j;
        this.IsEnabledMessageCompanion = j2;
        this.FlutterError = i;
        this.IsEnabledMessage = iArr;
    }

    public final boolean ColorUtils(int p0) {
        int[] iArr;
        int i = p0 - this.FlutterError;
        return (i < 0 || i >= 64) ? (i < 64 || i >= 128) ? i <= 0 && (iArr = this.IsEnabledMessage) != null && SnapshotIdSetKt.IsEnabledMessage(iArr, p0) >= 0 : ((1 << (i - 64)) & this.ColorUtilsCompanion) != 0 : ((1 << i) & this.IsEnabledMessageCompanion) != 0;
    }

    public final SnapshotIdSet IsEnabledMessageCompanion(int p0) {
        int i;
        int[] intArray;
        SnapshotIdSet snapshotIdSet = this;
        while (true) {
            int i2 = snapshotIdSet.FlutterError;
            int i3 = p0 - i2;
            long j = 0;
            if (i3 >= 0 && i3 < 64) {
                long j2 = 1 << i3;
                long j3 = snapshotIdSet.IsEnabledMessageCompanion;
                if ((j3 & j2) == 0) {
                    return new SnapshotIdSet(snapshotIdSet.ColorUtilsCompanion, j3 | j2, i2, snapshotIdSet.IsEnabledMessage);
                }
            } else if (i3 >= 64 && i3 < 128) {
                long j4 = 1 << (i3 - 64);
                long j5 = snapshotIdSet.ColorUtilsCompanion;
                if ((j5 & j4) == 0) {
                    return new SnapshotIdSet(j5 | j4, snapshotIdSet.IsEnabledMessageCompanion, i2, snapshotIdSet.IsEnabledMessage);
                }
            } else if (i3 >= 128) {
                if (snapshotIdSet.ColorUtils(p0)) {
                    break;
                }
                long j6 = snapshotIdSet.ColorUtilsCompanion;
                long j7 = snapshotIdSet.IsEnabledMessageCompanion;
                int i4 = snapshotIdSet.FlutterError;
                int i5 = ((p0 + 1) / 64) * 64;
                ArrayList arrayList = null;
                long j8 = j7;
                long j9 = j6;
                while (true) {
                    if (i4 >= i5) {
                        i = i4;
                        break;
                    }
                    if (j8 != j) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            int[] iArr = snapshotIdSet.IsEnabledMessage;
                            if (iArr != null) {
                                for (int i6 : iArr) {
                                    arrayList.add(Integer.valueOf(i6));
                                }
                            }
                        }
                        for (int i7 = 0; i7 < 64; i7++) {
                            if (((1 << i7) & j8) != 0) {
                                arrayList.add(Integer.valueOf(i7 + i4));
                            }
                        }
                        j = 0;
                    }
                    if (j9 == j) {
                        j8 = j;
                        i = i5;
                        break;
                    }
                    i4 += 64;
                    j8 = j9;
                    j9 = j;
                }
                snapshotIdSet = new SnapshotIdSet(j9, j8, i, (arrayList == null || (intArray = CollectionsKt.toIntArray(arrayList)) == null) ? snapshotIdSet.IsEnabledMessage : intArray);
            } else {
                int[] iArr2 = snapshotIdSet.IsEnabledMessage;
                if (iArr2 == null) {
                    return new SnapshotIdSet(snapshotIdSet.ColorUtilsCompanion, snapshotIdSet.IsEnabledMessageCompanion, i2, new int[]{p0});
                }
                int iIsEnabledMessage = SnapshotIdSetKt.IsEnabledMessage(iArr2, p0);
                if (iIsEnabledMessage < 0) {
                    int i8 = -(iIsEnabledMessage + 1);
                    int length = iArr2.length;
                    int[] iArr3 = new int[length + 1];
                    ArraysKt.copyInto(iArr2, iArr3, 0, 0, i8);
                    ArraysKt.copyInto(iArr2, iArr3, i8 + 1, i8, length);
                    iArr3[i8] = p0;
                    return new SnapshotIdSet(snapshotIdSet.ColorUtilsCompanion, snapshotIdSet.IsEnabledMessageCompanion, snapshotIdSet.FlutterError, iArr3);
                }
            }
        }
        return snapshotIdSet;
    }

    public final SnapshotIdSet FlutterError(int p0) {
        int[] iArr;
        int iIsEnabledMessage;
        int i = this.FlutterError;
        int i2 = p0 - i;
        if (i2 >= 0 && i2 < 64) {
            long j = 1 << i2;
            long j2 = this.IsEnabledMessageCompanion;
            if ((j2 & j) != 0) {
                return new SnapshotIdSet(this.ColorUtilsCompanion, j2 & (~j), i, this.IsEnabledMessage);
            }
        } else if (i2 >= 64 && i2 < 128) {
            long j3 = 1 << (i2 - 64);
            long j4 = this.ColorUtilsCompanion;
            if ((j4 & j3) != 0) {
                return new SnapshotIdSet(j4 & (~j3), this.IsEnabledMessageCompanion, i, this.IsEnabledMessage);
            }
        } else if (i2 < 0 && (iArr = this.IsEnabledMessage) != null && (iIsEnabledMessage = SnapshotIdSetKt.IsEnabledMessage(iArr, p0)) >= 0) {
            int length = iArr.length;
            int i3 = length - 1;
            if (i3 == 0) {
                return new SnapshotIdSet(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, null);
            }
            int[] iArr2 = new int[i3];
            if (iIsEnabledMessage > 0) {
                ArraysKt.copyInto(iArr, iArr2, 0, 0, iIsEnabledMessage);
            }
            if (iIsEnabledMessage < i3) {
                ArraysKt.copyInto(iArr, iArr2, iIsEnabledMessage, iIsEnabledMessage + 1, length);
            }
            return new SnapshotIdSet(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, this.FlutterError, iArr2);
        }
        return this;
    }

    public final SnapshotIdSet IsEnabledMessage(SnapshotIdSet p0) {
        SnapshotIdSet snapshotIdSet = IsEnabledMessage;
        if (p0 == snapshotIdSet) {
            return this;
        }
        if (this == snapshotIdSet) {
            return snapshotIdSet;
        }
        int i = p0.FlutterError;
        int i2 = this.FlutterError;
        if (i == i2) {
            int[] iArr = p0.IsEnabledMessage;
            int[] iArr2 = this.IsEnabledMessage;
            if (iArr == iArr2) {
                return new SnapshotIdSet((~p0.ColorUtilsCompanion) & this.ColorUtilsCompanion, this.IsEnabledMessageCompanion & (~p0.IsEnabledMessageCompanion), i2, iArr2);
            }
        }
        Iterator<Integer> it = p0.iterator();
        SnapshotIdSet snapshotIdSetFlutterError = this;
        while (it.hasNext()) {
            snapshotIdSetFlutterError = snapshotIdSetFlutterError.FlutterError(it.next().intValue());
        }
        return snapshotIdSetFlutterError;
    }

    public final SnapshotIdSet ToggleMessage(SnapshotIdSet p0) {
        SnapshotIdSet snapshotIdSet = IsEnabledMessage;
        if (p0 == snapshotIdSet) {
            return this;
        }
        if (this == snapshotIdSet) {
            return p0;
        }
        int i = p0.FlutterError;
        int i2 = this.FlutterError;
        if (i == i2) {
            int[] iArr = p0.IsEnabledMessage;
            int[] iArr2 = this.IsEnabledMessage;
            if (iArr == iArr2) {
                long j = this.ColorUtilsCompanion;
                return new SnapshotIdSet(p0.ColorUtilsCompanion | j, this.IsEnabledMessageCompanion | p0.IsEnabledMessageCompanion, i2, iArr2);
            }
        }
        if (this.IsEnabledMessage == null) {
            Iterator<Integer> it = iterator();
            while (it.hasNext()) {
                p0 = p0.IsEnabledMessageCompanion(it.next().intValue());
            }
            return p0;
        }
        Iterator<Integer> it2 = p0.iterator();
        SnapshotIdSet snapshotIdSetIsEnabledMessageCompanion = this;
        while (it2.hasNext()) {
            snapshotIdSetIsEnabledMessageCompanion = snapshotIdSetIsEnabledMessageCompanion.IsEnabledMessageCompanion(it2.next().intValue());
        }
        return snapshotIdSetIsEnabledMessageCompanion;
    }

    /* JADX INFO: renamed from: androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lkotlin/sequences/SequenceScope;", "", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "SnapshotIdSet.kt", FlutterError = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", IsEnabledMessage = {0, 0, 1, 1, 2, 2}, IsEnabledMessageCompanion = {295, 300, StatusLine.HTTP_TEMP_REDIRECT}, ToggleMessage = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0"}, ToggleMessageCompanion = {"$this$sequence", "belowBound", "$this$sequence", FirebaseAnalytics.Param.INDEX, "$this$sequence", FirebaseAnalytics.Param.INDEX})
    static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {
        int ColorUtilsCompanion;
        int FlutterError;
        Object IsEnabledMessage;
        int IsEnabledMessageCompanion;
        private /* synthetic */ Object ToggleMessageCompanion;

        /* JADX WARN: Removed duplicated region for block: B:63:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x007c  */
        /* JADX WARN: Removed duplicated region for block: B:70:0x0087  */
        /* JADX WARN: Removed duplicated region for block: B:72:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00b8  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:83:0x00c7  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0076 -> B:66:0x0079). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0097 -> B:77:0x00b6). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x00b3 -> B:77:0x00b6). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r21) {
            /*
                Method dump skipped, instruction units count: 253
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotIdSet.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Object invoke(SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(sequenceScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SnapshotIdSet.this.new AnonymousClass1(continuation);
            anonymousClass1.ToggleMessageCompanion = obj;
            return anonymousClass1;
        }

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<Integer> iterator() {
        return SequencesKt.sequence(new AnonymousClass1(null)).iterator();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        SnapshotIdSet snapshotIdSet = this;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(snapshotIdSet, 10));
        Iterator<Integer> it = snapshotIdSet.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(it.next().intValue()));
        }
        sb.append(ListUtilsKt.ColorUtils(arrayList));
        sb.append(']');
        return sb.toString();
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotIdSet$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "IsEnabledMessage", "Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "ColorUtils", "()Landroidx/compose/runtime/snapshots/SnapshotIdSet;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static SnapshotIdSet ColorUtils() {
            return SnapshotIdSet.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
