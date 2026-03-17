package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.DeltaCounter;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0000\u0018\u0000 <*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003:\u0002<=B)\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007¢\u0006\u0004\b\t\u0010\nB1\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\t\u0010\rJQ\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00192\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u001aJ%\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ#\u0010\u001b\u001a\u00020\u00142\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\b\u001b\u0010\u001dJ'\u0010\u0017\u001a\u0004\u0018\u00018\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u001eJ3\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0011\u0010\u001fJ]\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010!JK\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\"J?\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b$\u0010%J?\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0006\u001a\u00020&2\u0006\u0010\b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010'JA\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b\u0015\u0010%J9\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00028\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b\u0015\u0010(J9\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b\u001b\u0010)J;\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010*JS\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00012\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010+JM\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0004\b\u0017\u0010,JQ\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020&2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0004\b\u001b\u0010-J[\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020&2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b$\u0010.JO\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0004\b\u0015\u0010,JG\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#¢\u0006\u0004\b\u0015\u0010/JA\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b\u001b\u00100J_\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u00101J?\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u00102J?\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010#H\u0002¢\u0006\u0004\b$\u00103J;\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00192\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00028\u00012\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u00104J3\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u00105J?\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0000H\u0002¢\u0006\u0004\b\u0015\u00106J+\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u0001H\u0002¢\u0006\u0004\b\u0017\u00107R.\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00078\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\u0015\u00108R\u0016\u0010\u001b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u00109R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00109R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "K", "V", "", "", "p0", "p1", "", "p2", "<init>", "(II[Ljava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "p3", "(II[Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)V", "p4", "p5", "p6", "IsEnabledMessage", "(IIILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)[Ljava/lang/Object;", "()I", "", "ColorUtilsCompanion", "(Ljava/lang/Object;)Z", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)Ljava/lang/Object;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "FlutterError", "(ILjava/lang/Object;I)Z", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;)Z", "(ILjava/lang/Object;I)Ljava/lang/Object;", "(ILjava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "p7", "(ILjava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(IIILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;", "ColorUtils", "(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILjava/lang/Object;Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(IIILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILjava/lang/Object;Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/DeltaCounter;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILjava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/PersistentHashMapBuilder;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILjava/lang/Object;Ljava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "(ILjava/lang/Object;I)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "(ILjava/lang/Object;)Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "[Ljava/lang/Object;", "I", "ToggleMessageCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "Companion", "ModificationResult"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TrieNode<K, V> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int IsEnabledMessage = 8;
    private static final TrieNode IsEnabledMessageCompanion = new TrieNode(0, 0, new Object[0]);
    int ColorUtils;
    Object[] ColorUtilsCompanion;
    int FlutterError;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final MutabilityOwnership IsEnabledMessage;

    private TrieNode(int i, int i2, Object[] objArr, MutabilityOwnership mutabilityOwnership) {
        this.FlutterError = i;
        this.ColorUtils = i2;
        this.IsEnabledMessage = mutabilityOwnership;
        this.ColorUtilsCompanion = objArr;
    }

    private TrieNode(int i, int i2, Object[] objArr) {
        this(i, i2, objArr, null);
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u00020\u0003B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00048\u0007@\u0007X\u0086\f¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00068\u0007¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$ModificationResult;", "K", "V", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "p0", "", "p1", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;I)V", "FlutterError", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "ColorUtils", "I", "()I", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ModificationResult<K, V> {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        public TrieNode<K, V> ColorUtils;

        public ModificationResult(TrieNode<K, V> trieNode, int i) {
            this.ColorUtils = trieNode;
            this.ColorUtilsCompanion = i;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }
    }

    private final TrieNode<K, V> IsEnabledMessage(int p0, K p1, V p2) {
        return new TrieNode<>(p0 | this.FlutterError, this.ColorUtils, TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, Integer.bitCount(this.FlutterError & (p0 - 1)) * 2, p1, p2));
    }

    private final TrieNode<K, V> ColorUtilsCompanion(int p0, K p1, V p2, MutabilityOwnership p3) {
        int iBitCount = Integer.bitCount(this.FlutterError & (p0 - 1)) * 2;
        if (this.IsEnabledMessage == p3) {
            this.ColorUtilsCompanion = TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, iBitCount, p1, p2);
            this.FlutterError = p0 | this.FlutterError;
            return this;
        }
        return new TrieNode<>(p0 | this.FlutterError, this.ColorUtils, TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, iBitCount, p1, p2), p3);
    }

    private final TrieNode<K, V> IsEnabledMessageCompanion(int p0, V p1) {
        Object[] objArr = this.ColorUtilsCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0 + 1] = p1;
        return new TrieNode<>(this.FlutterError, this.ColorUtils, objArrCopyOf);
    }

    private final TrieNode<K, V> ColorUtilsCompanion(int p0, int p1, TrieNode<K, V> p2) {
        Object[] objArr = p2.ColorUtilsCompanion;
        if (objArr.length == 2 && p2.ColorUtils == 0) {
            if (this.ColorUtilsCompanion.length == 1) {
                p2.FlutterError = this.ColorUtils;
                return p2;
            }
            return new TrieNode<>(this.FlutterError ^ p1, p1 ^ this.ColorUtils, TrieNodeKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0, Integer.bitCount(this.FlutterError & (p1 - 1)) * 2, objArr[0], objArr[1]));
        }
        Object[] objArr2 = this.ColorUtilsCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0] = p2;
        return new TrieNode<>(this.FlutterError, this.ColorUtils, objArrCopyOf);
    }

    private final TrieNode<K, V> IsEnabledMessage(int p0, TrieNode<K, V> p1, MutabilityOwnership p2) {
        Object[] objArr = this.ColorUtilsCompanion;
        if (objArr.length == 1 && p1.ColorUtilsCompanion.length == 2 && p1.ColorUtils == 0) {
            p1.FlutterError = this.ColorUtils;
            return p1;
        }
        if (this.IsEnabledMessage == p2) {
            objArr[p0] = p1;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0] = p1;
        return new TrieNode<>(this.FlutterError, this.ColorUtils, objArrCopyOf, p2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object[] IsEnabledMessage(int p0, int p1, int p2, K p3, V p4, int p5, MutabilityOwnership p6) {
        Object obj = this.ColorUtilsCompanion[p0];
        return TrieNodeKt.IsEnabledMessageCompanion(this.ColorUtilsCompanion, p0, ((this.ColorUtilsCompanion.length - 1) - Integer.bitCount((p1 - 1) & this.ColorUtils)) + 1, IsEnabledMessage(obj != null ? obj.hashCode() : 0, obj, this.ColorUtilsCompanion[p0 + 1], p2, p3, p4, p5 + 5, p6));
    }

    private final TrieNode<K, V> ColorUtilsCompanion(int p0, int p1, int p2, K p3, V p4, int p5) {
        return new TrieNode<>(this.FlutterError ^ p1, p1 | this.ColorUtils, IsEnabledMessage(p0, p1, p2, p3, p4, p5, null));
    }

    private final TrieNode<K, V> ColorUtils(int p0, int p1, int p2, K p3, V p4, int p5, MutabilityOwnership p6) {
        if (this.IsEnabledMessage == p6) {
            this.ColorUtilsCompanion = IsEnabledMessage(p0, p1, p2, p3, p4, p5, p6);
            this.FlutterError ^= p1;
            this.ColorUtils |= p1;
            return this;
        }
        return new TrieNode<>(this.FlutterError ^ p1, p1 | this.ColorUtils, IsEnabledMessage(p0, p1, p2, p3, p4, p5, p6), p6);
    }

    private final TrieNode<K, V> IsEnabledMessage(int p0, K p1, V p2, int p3, K p4, V p5, int p6, MutabilityOwnership p7) {
        if (p6 > 30) {
            return new TrieNode<>(0, 0, new Object[]{p1, p2, p4, p5}, p7);
        }
        int iIsEnabledMessage = TrieNodeKt.IsEnabledMessage(p0, p6);
        int iIsEnabledMessage2 = TrieNodeKt.IsEnabledMessage(p3, p6);
        if (iIsEnabledMessage == iIsEnabledMessage2) {
            return new TrieNode<>(0, 1 << iIsEnabledMessage, new Object[]{IsEnabledMessage(p0, p1, p2, p3, p4, p5, p6 + 5, p7)}, p7);
        }
        Object[] objArr = new Object[4];
        if (iIsEnabledMessage < iIsEnabledMessage2) {
            objArr[0] = p1;
            objArr[1] = p2;
            objArr[2] = p4;
            objArr[3] = p5;
        } else {
            objArr[0] = p4;
            objArr[1] = p5;
            objArr[2] = p1;
            objArr[3] = p2;
        }
        return new TrieNode<>((1 << iIsEnabledMessage) | (1 << iIsEnabledMessage2), 0, objArr, p7);
    }

    private final TrieNode<K, V> FlutterError(int p0, int p1, PersistentHashMapBuilder<K, V> p2) {
        p2.WakelockPlusApiCompanion = p2.size() - 1;
        p2.IsEnabledMessage++;
        p2.WakelockPlusApi = (V) this.ColorUtilsCompanion[p0 + 1];
        if (this.ColorUtilsCompanion.length == 2) {
            return null;
        }
        if (this.IsEnabledMessage == p2.Messages_gKt) {
            this.ColorUtilsCompanion = TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, p0);
            this.FlutterError ^= p1;
            return this;
        }
        return new TrieNode<>(p1 ^ this.FlutterError, this.ColorUtils, TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, p0), p2.Messages_gKt);
    }

    private final TrieNode<K, V> FlutterError(int p0, PersistentHashMapBuilder<K, V> p1) {
        p1.WakelockPlusApiCompanion = p1.size() - 1;
        p1.IsEnabledMessage++;
        p1.WakelockPlusApi = (V) this.ColorUtilsCompanion[p0 + 1];
        if (this.ColorUtilsCompanion.length == 2) {
            return null;
        }
        if (this.IsEnabledMessage == p1.Messages_gKt) {
            this.ColorUtilsCompanion = TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, p0);
            return this;
        }
        return new TrieNode<>(0, 0, TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, p0), p1.Messages_gKt);
    }

    private final boolean ColorUtilsCompanion(K p0) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.ColorUtilsCompanion.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(p0, this.ColorUtilsCompanion[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return true;
        }
        return false;
    }

    private final V IsEnabledMessageCompanion(K p0) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.ColorUtilsCompanion.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (!Intrinsics.areEqual(p0, this.ColorUtilsCompanion[first])) {
            if (first == last) {
                return null;
            }
            first += step;
        }
        return (V) this.ColorUtilsCompanion[first + 1];
    }

    private final ModificationResult<K, V> IsEnabledMessage(K p0, V p1) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.ColorUtilsCompanion.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(p0, this.ColorUtilsCompanion[first])) {
                if (first != last) {
                    first += step;
                }
            }
            Object[] objArr = this.ColorUtilsCompanion;
            int i = first + 1;
            if (p1 == objArr[i]) {
                return null;
            }
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            objArrCopyOf[i] = p1;
            return new ModificationResult<>(new TrieNode(0, 0, objArrCopyOf), 0);
        }
        return new ModificationResult<>(new TrieNode(0, 0, TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, 0, p0, p1)), 1);
    }

    private final TrieNode<K, V> ColorUtils(K p0, V p1, PersistentHashMapBuilder<K, V> p2) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.ColorUtilsCompanion.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(p0, this.ColorUtilsCompanion[first])) {
                if (first != last) {
                    first += step;
                }
            }
            int i = first + 1;
            p2.WakelockPlusApi = (V) this.ColorUtilsCompanion[i];
            if (this.IsEnabledMessage == p2.Messages_gKt) {
                this.ColorUtilsCompanion[i] = p1;
                return this;
            }
            p2.IsEnabledMessage++;
            Object[] objArr = this.ColorUtilsCompanion;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
            objArrCopyOf[i] = p1;
            return new TrieNode<>(0, 0, objArrCopyOf, p2.Messages_gKt);
        }
        p2.WakelockPlusApiCompanion = p2.size() + 1;
        p2.IsEnabledMessage++;
        return new TrieNode<>(0, 0, TrieNodeKt.IsEnabledMessage(this.ColorUtilsCompanion, 0, p0, p1), p2.Messages_gKt);
    }

    private final TrieNode<K, V> ColorUtilsCompanion(K p0, PersistentHashMapBuilder<K, V> p1) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.ColorUtilsCompanion.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (!Intrinsics.areEqual(p0, this.ColorUtilsCompanion[first])) {
                if (first != last) {
                    first += step;
                }
            }
            return FlutterError(first, p1);
        }
        return this;
    }

    private final TrieNode<K, V> ColorUtilsCompanion(K p0, V p1, PersistentHashMapBuilder<K, V> p2) {
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, this.ColorUtilsCompanion.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (!Intrinsics.areEqual(p0, this.ColorUtilsCompanion[first]) || !Intrinsics.areEqual(p1, this.ColorUtilsCompanion[first + 1])) {
                    if (first == last) {
                        break;
                    }
                    first += step;
                } else {
                    return FlutterError(first, p2);
                }
            }
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TrieNode<K, V> ColorUtilsCompanion(TrieNode<K, V> p0, DeltaCounter p1, MutabilityOwnership p2) {
        CommonFunctionsKt.IsEnabledMessage();
        CommonFunctionsKt.IsEnabledMessage();
        int i = p0.ColorUtils;
        CommonFunctionsKt.IsEnabledMessage();
        int i2 = p0.FlutterError;
        CommonFunctionsKt.IsEnabledMessage();
        Object[] objArr = this.ColorUtilsCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + p0.ColorUtilsCompanion.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        int length = this.ColorUtilsCompanion.length;
        IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, p0.ColorUtilsCompanion.length), 2);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if ((step > 0 && first <= last) || (step < 0 && last <= first)) {
            while (true) {
                if (!ColorUtilsCompanion(p0.ColorUtilsCompanion[first])) {
                    Object[] objArr2 = p0.ColorUtilsCompanion;
                    objArrCopyOf[length] = objArr2[first];
                    objArrCopyOf[length + 1] = objArr2[first + 1];
                    length += 2;
                } else {
                    p1.ColorUtilsCompanion++;
                }
                if (first == last) {
                    break;
                }
                first += step;
            }
        }
        if (length == this.ColorUtilsCompanion.length) {
            return this;
        }
        if (length == p0.ColorUtilsCompanion.length) {
            return p0;
        }
        if (length == objArrCopyOf.length) {
            return new TrieNode<>(0, 0, objArrCopyOf, p2);
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf2, "");
        return new TrieNode<>(0, 0, objArrCopyOf2, p2);
    }

    private final int IsEnabledMessage() {
        if (this.ColorUtils == 0) {
            return this.ColorUtilsCompanion.length / 2;
        }
        int iBitCount = Integer.bitCount(this.FlutterError);
        int length = this.ColorUtilsCompanion.length;
        for (int i = iBitCount * 2; i < length; i++) {
            Object obj = this.ColorUtilsCompanion[i];
            Intrinsics.checkNotNull(obj, "");
            iBitCount += ((TrieNode) obj).IsEnabledMessage();
        }
        return iBitCount;
    }

    private final boolean FlutterError(TrieNode<K, V> p0) {
        if (this == p0) {
            return true;
        }
        if (this.ColorUtils != p0.ColorUtils || this.FlutterError != p0.FlutterError) {
            return false;
        }
        int length = this.ColorUtilsCompanion.length;
        for (int i = 0; i < length; i++) {
            if (this.ColorUtilsCompanion[i] != p0.ColorUtilsCompanion[i]) {
                return false;
            }
        }
        return true;
    }

    public final boolean FlutterError(int p0, K p1, int p2) {
        TrieNode<K, V> trieNode = this;
        while (true) {
            int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
            int i = trieNode.FlutterError;
            if ((iIsEnabledMessage & i) == 0) {
                int i2 = trieNode.ColorUtils;
                if ((iIsEnabledMessage & i2) == 0) {
                    return false;
                }
                Object obj = trieNode.ColorUtilsCompanion[(trieNode.ColorUtilsCompanion.length - 1) - Integer.bitCount((iIsEnabledMessage - 1) & i2)];
                Intrinsics.checkNotNull(obj, "");
                trieNode = (TrieNode) obj;
                if (p2 == 30) {
                    return trieNode.ColorUtilsCompanion(p1);
                }
                p2 += 5;
            } else {
                return Intrinsics.areEqual(p1, trieNode.ColorUtilsCompanion[Integer.bitCount((iIsEnabledMessage - 1) & i) * 2]);
            }
        }
    }

    public final V IsEnabledMessageCompanion(int p0, K p1, int p2) {
        TrieNode<K, V> trieNode = this;
        while (true) {
            int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
            int i = trieNode.FlutterError;
            if ((iIsEnabledMessage & i) == 0) {
                int i2 = trieNode.ColorUtils;
                if ((iIsEnabledMessage & i2) == 0) {
                    return null;
                }
                Object obj = trieNode.ColorUtilsCompanion[(trieNode.ColorUtilsCompanion.length - 1) - Integer.bitCount((iIsEnabledMessage - 1) & i2)];
                Intrinsics.checkNotNull(obj, "");
                trieNode = (TrieNode) obj;
                if (p2 == 30) {
                    return trieNode.IsEnabledMessageCompanion(p1);
                }
                p2 += 5;
            } else {
                int iBitCount = Integer.bitCount((iIsEnabledMessage - 1) & i) * 2;
                if (Intrinsics.areEqual(p1, trieNode.ColorUtilsCompanion[iBitCount])) {
                    return (V) trieNode.ColorUtilsCompanion[iBitCount + 1];
                }
                return null;
            }
        }
    }

    public final TrieNode<K, V> FlutterError(TrieNode<K, V> p0, int p1, DeltaCounter p2, PersistentHashMapBuilder<K, V> p3) {
        if (this == p0) {
            p2.ColorUtilsCompanion += IsEnabledMessage();
            return this;
        }
        if (p1 > 30) {
            return ColorUtilsCompanion(p0, p2, p3.Messages_gKt);
        }
        int i = this.ColorUtils | p0.ColorUtils;
        int i2 = this.FlutterError;
        int i3 = p0.FlutterError;
        int i4 = i2 & i3;
        int i5 = (i2 ^ i3) & (~i);
        while (i4 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i4);
            int i6 = iLowestOneBit - 1;
            if (Intrinsics.areEqual(this.ColorUtilsCompanion[Integer.bitCount(this.FlutterError & i6) * 2], p0.ColorUtilsCompanion[Integer.bitCount(i6 & p0.FlutterError) * 2])) {
                i5 |= iLowestOneBit;
            } else {
                i |= iLowestOneBit;
            }
            i4 ^= iLowestOneBit;
        }
        if ((i & i5) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
        TrieNode<K, V> trieNode = (Intrinsics.areEqual(this.IsEnabledMessage, p3.Messages_gKt) && this.FlutterError == i5 && this.ColorUtils == i) ? this : new TrieNode<>(i5, i, new Object[(Integer.bitCount(i5) * 2) + Integer.bitCount(i)]);
        int i7 = 0;
        int i8 = i;
        int i9 = 0;
        while (i8 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i8);
            trieNode.ColorUtilsCompanion[(r5.length - 1) - i9] = ColorUtils(p0, iLowestOneBit2, p1, p2, p3);
            i9++;
            i8 ^= iLowestOneBit2;
        }
        while (i5 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i5);
            int i10 = i7 * 2;
            int i11 = p0.FlutterError;
            if ((iLowestOneBit3 & i11) == 0) {
                int iBitCount = Integer.bitCount(this.FlutterError & (iLowestOneBit3 - 1)) * 2;
                Object[] objArr = trieNode.ColorUtilsCompanion;
                Object[] objArr2 = this.ColorUtilsCompanion;
                objArr[i10] = objArr2[iBitCount];
                objArr[i10 + 1] = objArr2[iBitCount + 1];
            } else {
                int iBitCount2 = Integer.bitCount(i11 & (iLowestOneBit3 - 1)) * 2;
                Object[] objArr3 = trieNode.ColorUtilsCompanion;
                Object[] objArr4 = p0.ColorUtilsCompanion;
                objArr3[i10] = objArr4[iBitCount2];
                objArr3[i10 + 1] = objArr4[iBitCount2 + 1];
                if ((this.FlutterError & iLowestOneBit3) != 0) {
                    p2.ColorUtilsCompanion++;
                }
            }
            i7++;
            i5 ^= iLowestOneBit3;
        }
        return FlutterError(trieNode) ? this : p0.FlutterError(trieNode) ? p0 : trieNode;
    }

    public final ModificationResult<K, V> FlutterError(int p0, K p1, V p2, int p3) {
        ModificationResult<K, V> modificationResultFlutterError;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p3);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            int i2 = this.ColorUtils;
            if ((iIsEnabledMessage & i2) == 0) {
                return new ModificationResult<>(IsEnabledMessage(iIsEnabledMessage, p1, p2), 1);
            }
            int length = (this.ColorUtilsCompanion.length - 1) - Integer.bitCount(i2 & (iIsEnabledMessage - 1));
            Object obj = this.ColorUtilsCompanion[length];
            Intrinsics.checkNotNull(obj, "");
            TrieNode trieNode = (TrieNode) obj;
            if (p3 == 30) {
                modificationResultFlutterError = trieNode.IsEnabledMessage(p1, p2);
                if (modificationResultFlutterError == null) {
                    return null;
                }
            } else {
                modificationResultFlutterError = trieNode.FlutterError(p0, p1, p2, p3 + 5);
                if (modificationResultFlutterError == null) {
                    return null;
                }
            }
            modificationResultFlutterError.ColorUtils = ColorUtilsCompanion(length, iIsEnabledMessage, modificationResultFlutterError.ColorUtils);
            return modificationResultFlutterError;
        }
        int iBitCount = Integer.bitCount(i & (iIsEnabledMessage - 1)) * 2;
        if (!Intrinsics.areEqual(p1, this.ColorUtilsCompanion[iBitCount])) {
            return new ModificationResult<>(ColorUtilsCompanion(iBitCount, iIsEnabledMessage, p0, p1, p2, p3), 1);
        }
        if (this.ColorUtilsCompanion[iBitCount + 1] == p2) {
            return null;
        }
        return new ModificationResult<>(IsEnabledMessageCompanion(iBitCount, p2), 0);
    }

    public final TrieNode<K, V> IsEnabledMessageCompanion(int p0, K p1, V p2, int p3, PersistentHashMapBuilder<K, V> p4) {
        TrieNode<K, V> trieNodeIsEnabledMessageCompanion;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p3);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            int i2 = this.ColorUtils;
            if ((iIsEnabledMessage & i2) == 0) {
                p4.WakelockPlusApiCompanion = p4.size() + 1;
                p4.IsEnabledMessage++;
                return ColorUtilsCompanion(iIsEnabledMessage, p1, p2, p4.Messages_gKt);
            }
            int length = (this.ColorUtilsCompanion.length - 1) - Integer.bitCount(i2 & (iIsEnabledMessage - 1));
            Object obj = this.ColorUtilsCompanion[length];
            Intrinsics.checkNotNull(obj, "");
            TrieNode<K, V> trieNode = (TrieNode) obj;
            if (p3 == 30) {
                trieNodeIsEnabledMessageCompanion = trieNode.ColorUtils(p1, p2, p4);
            } else {
                trieNodeIsEnabledMessageCompanion = trieNode.IsEnabledMessageCompanion(p0, p1, p2, p3 + 5, p4);
            }
            return trieNode == trieNodeIsEnabledMessageCompanion ? this : IsEnabledMessage(length, (TrieNode) trieNodeIsEnabledMessageCompanion, p4.Messages_gKt);
        }
        int iBitCount = Integer.bitCount(i & (iIsEnabledMessage - 1)) * 2;
        if (Intrinsics.areEqual(p1, this.ColorUtilsCompanion[iBitCount])) {
            int i3 = iBitCount + 1;
            p4.WakelockPlusApi = (V) this.ColorUtilsCompanion[i3];
            return this.ColorUtilsCompanion[i3] == p2 ? this : ColorUtils(iBitCount, p2, p4);
        }
        p4.WakelockPlusApiCompanion = p4.size() + 1;
        p4.IsEnabledMessage++;
        return ColorUtils(iBitCount, iIsEnabledMessage, p0, p1, p2, p3, p4.Messages_gKt);
    }

    public final TrieNode<K, V> IsEnabledMessage(int p0, K p1, int p2) {
        TrieNode<K, V> trieNodeIsEnabledMessage;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            int i2 = this.ColorUtils;
            if ((iIsEnabledMessage & i2) == 0) {
                return this;
            }
            int length = (this.ColorUtilsCompanion.length - 1) - Integer.bitCount(i2 & (iIsEnabledMessage - 1));
            Object obj = this.ColorUtilsCompanion[length];
            Intrinsics.checkNotNull(obj, "");
            TrieNode<K, V> trieNode = (TrieNode) obj;
            if (p2 != 30) {
                trieNodeIsEnabledMessage = trieNode.IsEnabledMessage(p0, p1, p2 + 5);
            } else {
                IntProgression intProgressionStep = RangesKt.step(RangesKt.until(0, trieNode.ColorUtilsCompanion.length), 2);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
                    trieNodeIsEnabledMessage = trieNode;
                    break;
                }
                while (!Intrinsics.areEqual(p1, trieNode.ColorUtilsCompanion[first])) {
                    if (first == last) {
                        trieNodeIsEnabledMessage = trieNode;
                        break;
                    }
                    first += step;
                }
                Object[] objArr = trieNode.ColorUtilsCompanion;
                trieNodeIsEnabledMessage = objArr.length == 2 ? null : new TrieNode<>(0, 0, TrieNodeKt.IsEnabledMessage(objArr, first));
            }
            if (trieNodeIsEnabledMessage != null) {
                return trieNode != trieNodeIsEnabledMessage ? ColorUtilsCompanion(length, iIsEnabledMessage, trieNodeIsEnabledMessage) : this;
            }
            Object[] objArr2 = this.ColorUtilsCompanion;
            if (objArr2.length == 1) {
                return null;
            }
            return new TrieNode<>(this.FlutterError, this.ColorUtils ^ iIsEnabledMessage, TrieNodeKt.ColorUtils(objArr2, length));
        }
        int iBitCount = Integer.bitCount((iIsEnabledMessage - 1) & i) * 2;
        if (!Intrinsics.areEqual(p1, this.ColorUtilsCompanion[iBitCount])) {
            return this;
        }
        Object[] objArr3 = this.ColorUtilsCompanion;
        if (objArr3.length == 2) {
            return null;
        }
        return new TrieNode<>(this.FlutterError ^ iIsEnabledMessage, this.ColorUtils, TrieNodeKt.IsEnabledMessage(objArr3, iBitCount));
    }

    public final TrieNode<K, V> ColorUtilsCompanion(int p0, K p1, int p2, PersistentHashMapBuilder<K, V> p3) {
        TrieNode<K, V> trieNodeColorUtilsCompanion;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p2);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            int i2 = this.ColorUtils;
            if ((iIsEnabledMessage & i2) == 0) {
                return this;
            }
            int length = (this.ColorUtilsCompanion.length - 1) - Integer.bitCount(i2 & (iIsEnabledMessage - 1));
            Object obj = this.ColorUtilsCompanion[length];
            Intrinsics.checkNotNull(obj, "");
            TrieNode<K, V> trieNode = (TrieNode) obj;
            if (p2 == 30) {
                trieNodeColorUtilsCompanion = trieNode.ColorUtilsCompanion(p1, p3);
            } else {
                trieNodeColorUtilsCompanion = trieNode.ColorUtilsCompanion(p0, p1, p2 + 5, p3);
            }
            return FlutterError(trieNode, trieNodeColorUtilsCompanion, length, iIsEnabledMessage, p3.Messages_gKt);
        }
        int iBitCount = Integer.bitCount((iIsEnabledMessage - 1) & i) * 2;
        return Intrinsics.areEqual(p1, this.ColorUtilsCompanion[iBitCount]) ? FlutterError(iBitCount, iIsEnabledMessage, p3) : this;
    }

    private final TrieNode<K, V> FlutterError(TrieNode<K, V> p0, TrieNode<K, V> p1, int p2, int p3, MutabilityOwnership p4) {
        if (p1 == null) {
            Object[] objArr = this.ColorUtilsCompanion;
            if (objArr.length == 1) {
                return null;
            }
            if (this.IsEnabledMessage == p4) {
                this.ColorUtilsCompanion = TrieNodeKt.ColorUtils(objArr, p2);
                this.ColorUtils ^= p3;
            } else {
                return new TrieNode<>(this.FlutterError, p3 ^ this.ColorUtils, TrieNodeKt.ColorUtils(objArr, p2), p4);
            }
        } else if (this.IsEnabledMessage == p4 || p0 != p1) {
            return IsEnabledMessage(p2, (TrieNode) p1, p4);
        }
        return this;
    }

    public final TrieNode<K, V> ColorUtilsCompanion(int p0, K p1, V p2, int p3, PersistentHashMapBuilder<K, V> p4) {
        TrieNode<K, V> trieNodeColorUtilsCompanion;
        int iIsEnabledMessage = 1 << TrieNodeKt.IsEnabledMessage(p0, p3);
        int i = this.FlutterError;
        if ((iIsEnabledMessage & i) == 0) {
            int i2 = this.ColorUtils;
            if ((iIsEnabledMessage & i2) == 0) {
                return this;
            }
            int length = (this.ColorUtilsCompanion.length - 1) - Integer.bitCount(i2 & (iIsEnabledMessage - 1));
            Object obj = this.ColorUtilsCompanion[length];
            Intrinsics.checkNotNull(obj, "");
            TrieNode<K, V> trieNode = (TrieNode) obj;
            if (p3 == 30) {
                trieNodeColorUtilsCompanion = trieNode.ColorUtilsCompanion(p1, p2, p4);
            } else {
                trieNodeColorUtilsCompanion = trieNode.ColorUtilsCompanion(p0, p1, p2, p3 + 5, p4);
            }
            return FlutterError(trieNode, trieNodeColorUtilsCompanion, length, iIsEnabledMessage, p4.Messages_gKt);
        }
        int iBitCount = Integer.bitCount((iIsEnabledMessage - 1) & i) * 2;
        return (Intrinsics.areEqual(p1, this.ColorUtilsCompanion[iBitCount]) && Intrinsics.areEqual(p2, this.ColorUtilsCompanion[iBitCount + 1])) ? FlutterError(iBitCount, iIsEnabledMessage, p4) : this;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode$Companion;", "", "<init>", "()V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/TrieNode;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static TrieNode IsEnabledMessageCompanion() {
            return TrieNode.IsEnabledMessageCompanion;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TrieNode<K, V> ColorUtils(TrieNode<K, V> p0, int p1, int p2, DeltaCounter p3, PersistentHashMapBuilder<K, V> p4) {
        int i = this.ColorUtils;
        if ((p1 & i) != 0) {
            int i2 = p1 - 1;
            Object obj = this.ColorUtilsCompanion[(this.ColorUtilsCompanion.length - 1) - Integer.bitCount(i & i2)];
            Intrinsics.checkNotNull(obj, "");
            TrieNode<K, V> trieNode = (TrieNode<K, V>) ((TrieNode) obj);
            int i3 = p0.ColorUtils;
            if ((p1 & i3) != 0) {
                Object obj2 = p0.ColorUtilsCompanion[(p0.ColorUtilsCompanion.length - 1) - Integer.bitCount(i3 & i2)];
                Intrinsics.checkNotNull(obj2, "");
                return trieNode.FlutterError((TrieNode) obj2, p2 + 5, p3, p4);
            }
            int i4 = p0.FlutterError;
            if ((p1 & i4) == 0) {
                return trieNode;
            }
            int iBitCount = Integer.bitCount(i4 & i2) * 2;
            Object[] objArr = p0.ColorUtilsCompanion;
            Object obj3 = objArr[iBitCount];
            Object obj4 = objArr[iBitCount + 1];
            int size = p4.size();
            TrieNode<K, V> trieNodeIsEnabledMessageCompanion = trieNode.IsEnabledMessageCompanion(obj3 != null ? obj3.hashCode() : 0, obj3, obj4, p2 + 5, p4);
            if (p4.size() != size) {
                return trieNodeIsEnabledMessageCompanion;
            }
            p3.ColorUtilsCompanion++;
            return trieNodeIsEnabledMessageCompanion;
        }
        int i5 = p0.ColorUtils;
        if ((p1 & i5) != 0) {
            int i6 = p1 - 1;
            Object obj5 = p0.ColorUtilsCompanion[(p0.ColorUtilsCompanion.length - 1) - Integer.bitCount(i5 & i6)];
            Intrinsics.checkNotNull(obj5, "");
            TrieNode<K, V> trieNode2 = (TrieNode<K, V>) ((TrieNode) obj5);
            int i7 = this.FlutterError;
            if ((p1 & i7) != 0) {
                int iBitCount2 = Integer.bitCount(i7 & i6) * 2;
                Object obj6 = this.ColorUtilsCompanion[iBitCount2];
                int i8 = p2 + 5;
                if (trieNode2.FlutterError(obj6 != null ? obj6.hashCode() : 0, obj6, i8)) {
                    p3.ColorUtilsCompanion++;
                } else {
                    return trieNode2.IsEnabledMessageCompanion(obj6 != null ? obj6.hashCode() : 0, obj6, this.ColorUtilsCompanion[iBitCount2 + 1], i8, p4);
                }
            }
            return trieNode2;
        }
        int i9 = p1 - 1;
        int iBitCount3 = Integer.bitCount(this.FlutterError & i9) * 2;
        Object[] objArr2 = this.ColorUtilsCompanion;
        Object obj7 = objArr2[iBitCount3];
        Object obj8 = objArr2[iBitCount3 + 1];
        int iBitCount4 = Integer.bitCount(p0.FlutterError & i9) * 2;
        Object[] objArr3 = p0.ColorUtilsCompanion;
        Object obj9 = objArr3[iBitCount4];
        return IsEnabledMessage(obj7 != null ? obj7.hashCode() : 0, obj7, obj8, obj9 != null ? obj9.hashCode() : 0, obj9, objArr3[iBitCount4 + 1], p2 + 5, p4.Messages_gKt);
    }

    private final TrieNode<K, V> ColorUtils(int p0, V p1, PersistentHashMapBuilder<K, V> p2) {
        if (this.IsEnabledMessage == p2.Messages_gKt) {
            this.ColorUtilsCompanion[p0 + 1] = p1;
            return this;
        }
        p2.IsEnabledMessage++;
        Object[] objArr = this.ColorUtilsCompanion;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
        objArrCopyOf[p0 + 1] = p1;
        return new TrieNode<>(this.FlutterError, this.ColorUtils, objArrCopyOf, p2.Messages_gKt);
    }
}
