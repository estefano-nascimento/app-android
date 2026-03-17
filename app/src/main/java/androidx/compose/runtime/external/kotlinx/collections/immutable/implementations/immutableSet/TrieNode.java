package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 .*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001.B!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0007\u0010\u000bJ+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ%\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\f\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0011J\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0012\u0010\u0011J%\u0010\u000f\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0014J#\u0010\u0012\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0015J\u001d\u0010\u0016\u001a\u00020\u00132\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u0016\u0010\u0017JG\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00028\u00002\u0006\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\u001bJ?\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u00032\b\u0010\u0019\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u001eJ7\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00032\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u001f¢\u0006\u0004\b\f\u0010 J=\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020!2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u001f¢\u0006\u0004\b\u001c\u0010\"J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010#J)\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00028\u00002\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0002¢\u0006\u0004\b\f\u0010$J3\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010%J)\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00028\u00002\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u001fH\u0002¢\u0006\u0004\b\u0016\u0010$J/\u0010\u000f\u001a\u0004\u0018\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010&J/\u0010\u0012\u001a\u0004\u0018\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020!2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010&J=\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u001dJ7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u00032\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u001f¢\u0006\u0004\b\u000f\u0010 J9\u0010\u0012\u001a\u0004\u0018\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020!2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u001f¢\u0006\u0004\b\u0012\u0010'J-\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010(J9\u0010\u000f\u001a\u0004\u0018\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020!2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u001f¢\u0006\u0004\b\u000f\u0010'J3\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0012\u0010)J+\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\rJ+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\f\u0010*R\u0016\u0010\u000f\u001a\u00020\u00038\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u0012\u0010+R\u001e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0007@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\f\u0010,R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010-"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "E", "", "", "p0", "", "p1", "<init>", "(I[Ljava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "p2", "(I[Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)V", "ColorUtilsCompanion", "(ILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "FlutterError", "()I", "(Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "IsEnabledMessage", "", "(ILjava/lang/Object;I)Z", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;I)Z", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;)Z", "p3", "p4", "p5", "(ILjava/lang/Object;ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "ColorUtils", "(IILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(IILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;", "(ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(ILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Ljava/lang/Object;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/PersistentHashSetBuilder;)Ljava/lang/Object;", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "I", "[Ljava/lang/Object;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TrieNode<E> {
    public MutabilityOwnership ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Object[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessageCompanion = 8;
    private static final TrieNode FlutterError = new TrieNode(0, new Object[0]);

    private TrieNode(int i, Object[] objArr, MutabilityOwnership mutabilityOwnership) {
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = objArr;
        this.ColorUtils = mutabilityOwnership;
    }

    private TrieNode(int i, Object[] objArr) {
        this(i, objArr, null);
    }

    private final TrieNode<E> ColorUtilsCompanion(int p0, E p1) {
        return new TrieNode<>(p0 | this.FlutterError, TrieNodeKt.ColorUtils(this.IsEnabledMessageCompanion, Integer.bitCount(this.FlutterError & (p0 - 1)), p1));
    }

    private final TrieNode<E> IsEnabledMessage(int p0, E p1, MutabilityOwnership p2) {
        int iBitCount = Integer.bitCount(this.FlutterError & (p0 - 1));
        if (this.ColorUtils == p2) {
            this.IsEnabledMessageCompanion = TrieNodeKt.ColorUtils(this.IsEnabledMessageCompanion, iBitCount, p1);
            this.FlutterError = p0 | this.FlutterError;
            return this;
        }
        return new TrieNode<>(p0 | this.FlutterError, TrieNodeKt.ColorUtils(this.IsEnabledMessageCompanion, iBitCount, p1), p2);
    }

    private final TrieNode<E> ColorUtilsCompanion(int p0, TrieNode<E> p1) {
        Object[] objArr = p1.IsEnabledMessageCompanion;
        if (objArr.length == 1) {
            Object obj = objArr[0];
            if (!(obj instanceof TrieNode)) {
                if (this.IsEnabledMessageCompanion.length == 1) {
                    p1.FlutterError = this.FlutterError;
                    return p1;
                }
                p1 = (TrieNode<E>) obj;
            }
        }
        Object[] objArr2 = this.IsEnabledMessageCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0] = p1;
        return new TrieNode<>(this.FlutterError, objArrCopyOf);
    }

    private final TrieNode<E> IsEnabledMessage(int p0, TrieNode<E> p1, MutabilityOwnership p2) {
        Object[] objArr = p1.IsEnabledMessageCompanion;
        if (objArr.length == 1) {
            Object obj = objArr[0];
            if (!(obj instanceof TrieNode)) {
                if (this.IsEnabledMessageCompanion.length == 1) {
                    p1.FlutterError = this.FlutterError;
                    return p1;
                }
                p1 = (TrieNode<E>) obj;
            }
        }
        if (this.ColorUtils == p2) {
            this.IsEnabledMessageCompanion[p0] = p1;
            return this;
        }
        Object[] objArr2 = this.IsEnabledMessageCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0] = p1;
        return new TrieNode<>(this.FlutterError, objArrCopyOf, p2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TrieNode<E> ColorUtils(int p0, int p1, E p2, int p3, MutabilityOwnership p4) {
        Object obj = this.IsEnabledMessageCompanion[p0];
        return ColorUtilsCompanion(obj != null ? obj.hashCode() : 0, obj, p1, p2, p3 + 5, p4);
    }

    private final TrieNode<E> IsEnabledMessage(int p0, int p1, E p2, int p3) {
        Object[] objArr = this.IsEnabledMessageCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0] = ColorUtils(p0, p1, p2, p3, null);
        return new TrieNode<>(this.FlutterError, objArrCopyOf);
    }

    private final TrieNode<E> ColorUtilsCompanion(int p0, int p1, E p2, int p3, MutabilityOwnership p4) {
        if (this.ColorUtils == p4) {
            this.IsEnabledMessageCompanion[p0] = ColorUtils(p0, p1, p2, p3, p4);
            return this;
        }
        Object[] objArr = this.IsEnabledMessageCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0] = ColorUtils(p0, p1, p2, p3, p4);
        return new TrieNode<>(this.FlutterError, objArrCopyOf, p4);
    }

    private final TrieNode<E> ColorUtilsCompanion(int p0, E p1, int p2, E p3, int p4, MutabilityOwnership p5) {
        if (p4 > 30) {
            return new TrieNode<>(0, new Object[]{p1, p3}, p5);
        }
        int iIsEnabledMessage = TrieNodeKt.IsEnabledMessage(p0, p4);
        int iIsEnabledMessage2 = TrieNodeKt.IsEnabledMessage(p2, p4);
        if (iIsEnabledMessage == iIsEnabledMessage2) {
            return new TrieNode<>(1 << iIsEnabledMessage, new Object[]{ColorUtilsCompanion(p0, p1, p2, p3, p4 + 5, p5)}, p5);
        }
        Object[] objArr = new Object[2];
        if (iIsEnabledMessage < iIsEnabledMessage2) {
            objArr[0] = p1;
            objArr[1] = p3;
        } else {
            objArr[0] = p3;
            objArr[1] = p1;
        }
        return new TrieNode<>((1 << iIsEnabledMessage) | (1 << iIsEnabledMessage2), objArr, p5);
    }

    private final TrieNode<E> ColorUtilsCompanion(int p0, int p1, MutabilityOwnership p2) {
        if (this.ColorUtils == p2) {
            this.IsEnabledMessageCompanion = TrieNodeKt.FlutterError(this.IsEnabledMessageCompanion, p0);
            this.FlutterError ^= p1;
            return this;
        }
        return new TrieNode<>(p1 ^ this.FlutterError, TrieNodeKt.FlutterError(this.IsEnabledMessageCompanion, p0), p2);
    }

    private final TrieNode<E> FlutterError(E p0) {
        return ArraysKt.contains((E[]) this.IsEnabledMessageCompanion, p0) ? this : new TrieNode<>(0, TrieNodeKt.ColorUtils(this.IsEnabledMessageCompanion, 0, p0));
    }

    private final TrieNode<E> ColorUtilsCompanion(E p0, PersistentHashSetBuilder<?> p1) {
        if (ArraysKt.contains((E[]) this.IsEnabledMessageCompanion, p0)) {
            return this;
        }
        p1.IsEnabledMessage = p1.size() + 1;
        p1.ColorUtils++;
        if (this.ColorUtils == p1.ColorUtilsCompanion) {
            this.IsEnabledMessageCompanion = TrieNodeKt.ColorUtils(this.IsEnabledMessageCompanion, 0, p0);
            return this;
        }
        return new TrieNode<>(0, TrieNodeKt.ColorUtils(this.IsEnabledMessageCompanion, 0, p0), p1.ColorUtilsCompanion);
    }

    private final TrieNode<E> IsEnabledMessage(E p0) {
        int iIndexOf = ArraysKt.indexOf((E[]) this.IsEnabledMessageCompanion, p0);
        return iIndexOf != -1 ? new TrieNode<>(0, TrieNodeKt.FlutterError(this.IsEnabledMessageCompanion, iIndexOf)) : this;
    }

    private final TrieNode<E> IsEnabledMessageCompanion(E p0, PersistentHashSetBuilder<?> p1) {
        int iIndexOf = ArraysKt.indexOf((E[]) this.IsEnabledMessageCompanion, p0);
        if (iIndexOf == -1) {
            return this;
        }
        p1.IsEnabledMessage = p1.size() - 1;
        p1.ColorUtils++;
        MutabilityOwnership mutabilityOwnership = p1.ColorUtilsCompanion;
        if (this.ColorUtils == mutabilityOwnership) {
            this.IsEnabledMessageCompanion = TrieNodeKt.FlutterError(this.IsEnabledMessageCompanion, iIndexOf);
            return this;
        }
        return new TrieNode<>(0, TrieNodeKt.FlutterError(this.IsEnabledMessageCompanion, iIndexOf), mutabilityOwnership);
    }

    private final TrieNode<E> ColorUtils(TrieNode<E> p0, DeltaCounter p1, MutabilityOwnership p2) {
        if (this == p0) {
            p1.ColorUtilsCompanion += this.IsEnabledMessageCompanion.length;
            return this;
        }
        Object[] objArr = this.IsEnabledMessageCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + p0.IsEnabledMessageCompanion.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        Object[] objArr2 = p0.IsEnabledMessageCompanion;
        int length = this.IsEnabledMessageCompanion.length;
        int i = 0;
        for (int i2 = 0; i2 < objArr2.length; i2++) {
            CommonFunctionsKt.IsEnabledMessage();
            if (!ArraysKt.contains(this.IsEnabledMessageCompanion, objArr2[i2])) {
                objArrCopyOf[length + i] = objArr2[i2];
                i++;
                int length2 = objArrCopyOf.length;
                CommonFunctionsKt.IsEnabledMessage();
            }
        }
        int length3 = i + this.IsEnabledMessageCompanion.length;
        p1.ColorUtilsCompanion += objArrCopyOf.length - length3;
        if (length3 == this.IsEnabledMessageCompanion.length) {
            return this;
        }
        if (length3 == p0.IsEnabledMessageCompanion.length) {
            return p0;
        }
        if (length3 != objArrCopyOf.length) {
            objArrCopyOf = Arrays.copyOf(objArrCopyOf, length3);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        }
        if (!Intrinsics.areEqual(this.ColorUtils, p2)) {
            return new TrieNode<>(0, objArrCopyOf, p2);
        }
        this.IsEnabledMessageCompanion = objArrCopyOf;
        return this;
    }

    private final Object IsEnabledMessage(TrieNode<E> p0, DeltaCounter p1, MutabilityOwnership p2) {
        if (this != p0) {
            Object[] objArr = Intrinsics.areEqual(p2, this.ColorUtils) ? this.IsEnabledMessageCompanion : new Object[Math.min(this.IsEnabledMessageCompanion.length, p0.IsEnabledMessageCompanion.length)];
            Object[] objArr2 = this.IsEnabledMessageCompanion;
            int i = 0;
            for (int i2 = 0; i2 < objArr2.length; i2++) {
                CommonFunctionsKt.IsEnabledMessage();
                if (ArraysKt.contains(p0.IsEnabledMessageCompanion, objArr2[i2])) {
                    objArr[i] = objArr2[i2];
                    i++;
                    int length = objArr.length;
                    CommonFunctionsKt.IsEnabledMessage();
                }
            }
            p1.ColorUtilsCompanion += i;
            if (i == 0) {
                return FlutterError;
            }
            if (i == 1) {
                return objArr[0];
            }
            if (i == this.IsEnabledMessageCompanion.length) {
                return this;
            }
            if (i == p0.IsEnabledMessageCompanion.length) {
                return p0;
            }
            if (i == objArr.length) {
                return new TrieNode(0, objArr, p2);
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            return new TrieNode(0, objArrCopyOf, p2);
        }
        p1.ColorUtilsCompanion += this.IsEnabledMessageCompanion.length;
        return this;
    }

    private final Object FlutterError(TrieNode<E> p0, DeltaCounter p1, MutabilityOwnership p2) {
        if (this != p0) {
            Object[] objArr = Intrinsics.areEqual(p2, this.ColorUtils) ? this.IsEnabledMessageCompanion : new Object[this.IsEnabledMessageCompanion.length];
            Object[] objArr2 = this.IsEnabledMessageCompanion;
            int i = 0;
            for (int i2 = 0; i2 < objArr2.length; i2++) {
                CommonFunctionsKt.IsEnabledMessage();
                if (!ArraysKt.contains(p0.IsEnabledMessageCompanion, objArr2[i2])) {
                    objArr[i] = objArr2[i2];
                    i++;
                    int length = objArr.length;
                    CommonFunctionsKt.IsEnabledMessage();
                }
            }
            p1.ColorUtilsCompanion += this.IsEnabledMessageCompanion.length - i;
            if (i == 0) {
                return FlutterError;
            }
            if (i == 1) {
                return objArr[0];
            }
            if (i == this.IsEnabledMessageCompanion.length) {
                return this;
            }
            if (i == objArr.length) {
                return new TrieNode(0, objArr, p2);
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, i);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            return new TrieNode(0, objArrCopyOf, p2);
        }
        p1.ColorUtilsCompanion += this.IsEnabledMessageCompanion.length;
        return FlutterError;
    }

    private final int FlutterError() {
        if (this.FlutterError == 0) {
            return this.IsEnabledMessageCompanion.length;
        }
        int iFlutterError = 0;
        for (Object obj : this.IsEnabledMessageCompanion) {
            iFlutterError += obj instanceof TrieNode ? ((TrieNode) obj).FlutterError() : 1;
        }
        return iFlutterError;
    }

    private final boolean IsEnabledMessageCompanion(TrieNode<E> p0) {
        if (this == p0) {
            return true;
        }
        if (this.FlutterError != p0.FlutterError) {
            return false;
        }
        int length = this.IsEnabledMessageCompanion.length;
        for (int i = 0; i < length; i++) {
            if (this.IsEnabledMessageCompanion[i] != p0.IsEnabledMessageCompanion[i]) {
                return false;
            }
        }
        return true;
    }

    public final boolean FlutterError(int p0, E p1, int p2) {
        TrieNode<E> trieNode = this;
        while (true) {
            int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
            int i = trieNode.FlutterError;
            if ((iIsEnabledMessage & i) == 0) {
                return false;
            }
            Object obj = trieNode.IsEnabledMessageCompanion[Integer.bitCount((iIsEnabledMessage - 1) & i)];
            if (!(obj instanceof TrieNode)) {
                return Intrinsics.areEqual(p1, obj);
            }
            Intrinsics.checkNotNull(obj, "");
            trieNode = (TrieNode) obj;
            if (p2 == 30) {
                return ArraysKt.contains((E[]) trieNode.IsEnabledMessageCompanion, p1);
            }
            p2 += 5;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object FlutterError(TrieNode<E> p0, int p1, DeltaCounter p2, PersistentHashSetBuilder<?> p3) {
        TrieNode<E> trieNode = p0;
        if (this == trieNode) {
            p2.ColorUtilsCompanion += FlutterError();
            return this;
        }
        if (p1 > 30) {
            return IsEnabledMessage(trieNode, p2, p3.ColorUtilsCompanion);
        }
        int i = this.FlutterError & trieNode.FlutterError;
        if (i == 0) {
            return FlutterError;
        }
        TrieNode<E> trieNode2 = (Intrinsics.areEqual(this.ColorUtils, p3.ColorUtilsCompanion) && i == this.FlutterError) ? this : new TrieNode<>(i, new Object[Integer.bitCount(i)], p3.ColorUtilsCompanion);
        int i2 = i;
        int i3 = 0;
        int i4 = 0;
        while (i2 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i2);
            int i5 = iLowestOneBit - 1;
            int iBitCount = Integer.bitCount(this.FlutterError & i5);
            int iBitCount2 = Integer.bitCount(i5 & trieNode.FlutterError);
            Object objFlutterError = this.IsEnabledMessageCompanion[iBitCount];
            Object obj = trieNode.IsEnabledMessageCompanion[iBitCount2];
            boolean z = objFlutterError instanceof TrieNode;
            boolean z2 = obj instanceof TrieNode;
            if (z && z2) {
                Intrinsics.checkNotNull(objFlutterError, "");
                Intrinsics.checkNotNull(obj, "");
                objFlutterError = ((TrieNode) objFlutterError).FlutterError((TrieNode) obj, p1 + 5, p2, p3);
            } else if (z) {
                Intrinsics.checkNotNull(objFlutterError, "");
                if (((TrieNode) objFlutterError).FlutterError(obj != null ? obj.hashCode() : 0, obj, p1 + 5)) {
                    p2.ColorUtilsCompanion++;
                    objFlutterError = obj;
                } else {
                    objFlutterError = FlutterError;
                }
            } else if (z2) {
                Intrinsics.checkNotNull(obj, "");
                if (((TrieNode) obj).FlutterError(objFlutterError != null ? objFlutterError.hashCode() : 0, objFlutterError, p1 + 5)) {
                    p2.ColorUtilsCompanion++;
                } else {
                    objFlutterError = FlutterError;
                }
            } else if (Intrinsics.areEqual(objFlutterError, obj)) {
                p2.ColorUtilsCompanion++;
            } else {
                objFlutterError = FlutterError;
            }
            if (objFlutterError != FlutterError) {
                i3 |= iLowestOneBit;
            }
            trieNode2.IsEnabledMessageCompanion[i4] = objFlutterError;
            i4++;
            i2 ^= iLowestOneBit;
        }
        int iBitCount3 = Integer.bitCount(i3);
        if (i3 == 0) {
            trieNode = FlutterError;
        } else {
            if (i3 != i) {
                if (iBitCount3 == 1 && p1 != 0) {
                    Object obj2 = trieNode2.IsEnabledMessageCompanion[Integer.bitCount(trieNode2.FlutterError & (i3 - 1))];
                    return obj2 instanceof TrieNode ? new TrieNode(i3, new Object[]{obj2}, p3.ColorUtilsCompanion) : obj2;
                }
                int i6 = 0;
                Object[] objArr = new Object[iBitCount3];
                Object[] objArr2 = trieNode2.IsEnabledMessageCompanion;
                for (int i7 = 0; i7 < objArr2.length; i7++) {
                    CommonFunctionsKt.IsEnabledMessage();
                    if (objArr2[i7] != Companion.IsEnabledMessageCompanion()) {
                        objArr[i6] = objArr2[i7];
                        i6++;
                        CommonFunctionsKt.IsEnabledMessage();
                    }
                }
                return new TrieNode(i3, objArr, p3.ColorUtilsCompanion);
            }
            if (trieNode2.IsEnabledMessageCompanion(this)) {
                return this;
            }
            if (!trieNode2.IsEnabledMessageCompanion(trieNode)) {
                return trieNode2;
            }
        }
        return trieNode;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E> r18, int r19, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter r20, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder<?> r21) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode.IsEnabledMessage(androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode, int, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter, androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean IsEnabledMessage(TrieNode<E> p0, int p1) {
        if (this == p0) {
            return true;
        }
        if (p1 > 30) {
            for (Object obj : p0.IsEnabledMessageCompanion) {
                if (!ArraysKt.contains(this.IsEnabledMessageCompanion, obj)) {
                    return false;
                }
            }
            return true;
        }
        int i = this.FlutterError;
        int i2 = p0.FlutterError;
        int i3 = i & i2;
        if (i3 != i2) {
            return false;
        }
        while (i3 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i3);
            int i4 = iLowestOneBit - 1;
            int iBitCount = Integer.bitCount(this.FlutterError & i4);
            int iBitCount2 = Integer.bitCount(i4 & p0.FlutterError);
            Object obj2 = this.IsEnabledMessageCompanion[iBitCount];
            Object obj3 = p0.IsEnabledMessageCompanion[iBitCount2];
            boolean z = obj2 instanceof TrieNode;
            boolean z2 = obj3 instanceof TrieNode;
            if (z && z2) {
                Intrinsics.checkNotNull(obj2, "");
                Intrinsics.checkNotNull(obj3, "");
                if (!((TrieNode) obj2).IsEnabledMessage((TrieNode) obj3, p1 + 5)) {
                    return false;
                }
            } else if (z) {
                Intrinsics.checkNotNull(obj2, "");
                if (!((TrieNode) obj2).FlutterError(obj3 != null ? obj3.hashCode() : 0, obj3, p1 + 5)) {
                    return false;
                }
            } else if (z2 || !Intrinsics.areEqual(obj2, obj3)) {
                return false;
            }
            i3 ^= iLowestOneBit;
        }
        return true;
    }

    public final TrieNode<E> ColorUtilsCompanion(int p0, E p1, int p2) {
        TrieNode<E> trieNodeColorUtilsCompanion;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            return ColorUtilsCompanion(iIsEnabledMessage, p1);
        }
        int iBitCount = Integer.bitCount((iIsEnabledMessage - 1) & i);
        Object obj = this.IsEnabledMessageCompanion[iBitCount];
        if (!(obj instanceof TrieNode)) {
            return Intrinsics.areEqual(p1, obj) ? this : IsEnabledMessage(iBitCount, p0, p1, p2);
        }
        Intrinsics.checkNotNull(obj, "");
        TrieNode<E> trieNode = (TrieNode) obj;
        if (p2 == 30) {
            trieNodeColorUtilsCompanion = trieNode.FlutterError(p1);
        } else {
            trieNodeColorUtilsCompanion = trieNode.ColorUtilsCompanion(p0, p1, p2 + 5);
        }
        return trieNode == trieNodeColorUtilsCompanion ? this : ColorUtilsCompanion(iBitCount, (TrieNode) trieNodeColorUtilsCompanion);
    }

    public final TrieNode<E> ColorUtilsCompanion(int p0, E p1, int p2, PersistentHashSetBuilder<?> p3) {
        TrieNode<E> trieNodeColorUtilsCompanion;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            p3.IsEnabledMessage = p3.size() + 1;
            p3.ColorUtils++;
            return IsEnabledMessage(iIsEnabledMessage, p1, p3.ColorUtilsCompanion);
        }
        int iBitCount = Integer.bitCount((iIsEnabledMessage - 1) & i);
        Object obj = this.IsEnabledMessageCompanion[iBitCount];
        if (!(obj instanceof TrieNode)) {
            if (Intrinsics.areEqual(p1, obj)) {
                return this;
            }
            p3.IsEnabledMessage = p3.size() + 1;
            p3.ColorUtils++;
            return ColorUtilsCompanion(iBitCount, p0, p1, p2, p3.ColorUtilsCompanion);
        }
        Intrinsics.checkNotNull(obj, "");
        TrieNode<E> trieNode = (TrieNode) obj;
        if (p2 == 30) {
            trieNodeColorUtilsCompanion = trieNode.ColorUtilsCompanion(p1, p3);
        } else {
            trieNodeColorUtilsCompanion = trieNode.ColorUtilsCompanion(p0, p1, p2 + 5, p3);
        }
        return trieNode == trieNodeColorUtilsCompanion ? this : IsEnabledMessage(iBitCount, (TrieNode) trieNodeColorUtilsCompanion, p3.ColorUtilsCompanion);
    }

    public final TrieNode<E> ColorUtils(int p0, E p1, int p2) {
        TrieNode<E> trieNodeColorUtils;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            return this;
        }
        int iBitCount = Integer.bitCount(i & (iIsEnabledMessage - 1));
        Object obj = this.IsEnabledMessageCompanion[iBitCount];
        if (!(obj instanceof TrieNode)) {
            if (Intrinsics.areEqual(p1, obj)) {
                return new TrieNode<>(this.FlutterError ^ iIsEnabledMessage, TrieNodeKt.FlutterError(this.IsEnabledMessageCompanion, iBitCount));
            }
            return this;
        }
        Intrinsics.checkNotNull(obj, "");
        TrieNode<E> trieNode = (TrieNode) obj;
        if (p2 == 30) {
            trieNodeColorUtils = trieNode.IsEnabledMessage(p1);
        } else {
            trieNodeColorUtils = trieNode.ColorUtils(p0, p1, p2 + 5);
        }
        return trieNode == trieNodeColorUtils ? this : ColorUtilsCompanion(iBitCount, (TrieNode) trieNodeColorUtils);
    }

    public final TrieNode<E> FlutterError(int p0, E p1, int p2, PersistentHashSetBuilder<?> p3) {
        TrieNode<E> trieNodeFlutterError;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            return this;
        }
        int iBitCount = Integer.bitCount(i & (iIsEnabledMessage - 1));
        Object obj = this.IsEnabledMessageCompanion[iBitCount];
        if (!(obj instanceof TrieNode)) {
            if (!Intrinsics.areEqual(p1, obj)) {
                return this;
            }
            p3.IsEnabledMessage = p3.size() - 1;
            p3.ColorUtils++;
            return ColorUtilsCompanion(iBitCount, iIsEnabledMessage, p3.ColorUtilsCompanion);
        }
        Intrinsics.checkNotNull(obj, "");
        TrieNode<E> trieNode = (TrieNode) obj;
        if (p2 == 30) {
            trieNodeFlutterError = trieNode.IsEnabledMessageCompanion(p1, p3);
        } else {
            trieNodeFlutterError = trieNode.FlutterError(p0, p1, p2 + 5, p3);
        }
        return (this.ColorUtils == p3.ColorUtilsCompanion || trieNode != trieNodeFlutterError) ? IsEnabledMessage(iBitCount, (TrieNode) trieNodeFlutterError, p3.ColorUtilsCompanion) : this;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "", "FlutterError", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "IsEnabledMessageCompanion", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/TrieNode;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static TrieNode IsEnabledMessageCompanion() {
            return TrieNode.FlutterError;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TrieNode<E> ColorUtils(TrieNode<E> p0, int p1, DeltaCounter p2, PersistentHashSetBuilder<?> p3) {
        Object[] objArr;
        Object objColorUtilsCompanion;
        TrieNode trieNodeColorUtilsCompanion;
        if (this == p0) {
            p2.ColorUtilsCompanion += FlutterError();
            return this;
        }
        if (p1 > 30) {
            return ColorUtils(p0, p2, p3.ColorUtilsCompanion);
        }
        int i = this.FlutterError;
        int i2 = p0.FlutterError | i;
        TrieNode<E> trieNode = (i2 == i && Intrinsics.areEqual(this.ColorUtils, p3.ColorUtilsCompanion)) ? this : new TrieNode<>(i2, new Object[Integer.bitCount(i2)], p3.ColorUtilsCompanion);
        int i3 = i2;
        int i4 = 0;
        while (i3 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i3);
            int i5 = iLowestOneBit - 1;
            int iBitCount = Integer.bitCount(this.FlutterError & i5);
            int iBitCount2 = Integer.bitCount(i5 & p0.FlutterError);
            Object[] objArr2 = trieNode.IsEnabledMessageCompanion;
            if ((iLowestOneBit & this.FlutterError) == 0) {
                objColorUtilsCompanion = p0.IsEnabledMessageCompanion[iBitCount2];
            } else if ((iLowestOneBit & p0.FlutterError) == 0) {
                objColorUtilsCompanion = this.IsEnabledMessageCompanion[iBitCount];
            } else {
                Object obj = this.IsEnabledMessageCompanion[iBitCount];
                Object obj2 = p0.IsEnabledMessageCompanion[iBitCount2];
                boolean z = obj instanceof TrieNode;
                boolean z2 = obj2 instanceof TrieNode;
                if (z && z2) {
                    Intrinsics.checkNotNull(obj, "");
                    Intrinsics.checkNotNull(obj2, "");
                    objColorUtilsCompanion = ((TrieNode) obj).ColorUtils((TrieNode) obj2, p1 + 5, p2, p3);
                } else {
                    if (z) {
                        Intrinsics.checkNotNull(obj, "");
                        TrieNode trieNode2 = (TrieNode) obj;
                        int size = p3.size();
                        trieNodeColorUtilsCompanion = trieNode2.ColorUtilsCompanion(obj2 != null ? obj2.hashCode() : 0, obj2, p1 + 5, p3);
                        if (p3.size() == size) {
                            p2.ColorUtilsCompanion++;
                        }
                        Unit unit = Unit.INSTANCE;
                    } else if (z2) {
                        Intrinsics.checkNotNull(obj2, "");
                        TrieNode trieNode3 = (TrieNode) obj2;
                        int size2 = p3.size();
                        trieNodeColorUtilsCompanion = trieNode3.ColorUtilsCompanion(obj != null ? obj.hashCode() : 0, obj, p1 + 5, p3);
                        if (p3.size() == size2) {
                            p2.ColorUtilsCompanion++;
                        }
                        Unit unit2 = Unit.INSTANCE;
                    } else if (!Intrinsics.areEqual(obj, obj2)) {
                        objArr = objArr2;
                        objColorUtilsCompanion = ColorUtilsCompanion(obj != null ? obj.hashCode() : 0, obj, obj2 != null ? obj2.hashCode() : 0, obj2, p1 + 5, p3.ColorUtilsCompanion);
                        objArr[i4] = objColorUtilsCompanion;
                        i4++;
                        i3 ^= iLowestOneBit;
                    } else {
                        p2.ColorUtilsCompanion++;
                        Unit unit3 = Unit.INSTANCE;
                        objColorUtilsCompanion = obj;
                    }
                    objColorUtilsCompanion = trieNodeColorUtilsCompanion;
                }
            }
            objArr = objArr2;
            objArr[i4] = objColorUtilsCompanion;
            i4++;
            i3 ^= iLowestOneBit;
        }
        return IsEnabledMessageCompanion(trieNode) ? this : p0.IsEnabledMessageCompanion(trieNode) ? p0 : trieNode;
    }
}
