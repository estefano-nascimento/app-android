package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList;

import androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.CommonFunctionsKt;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.ListImplementation;
import androidx.compose.runtime.external.kotlinx.collections.immutable.internal.MutabilityOwnership;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableList;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010*\n\u0000\n\u0002\u0010+\n\u0002\b\b\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B?\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u000f\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0012J%\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0016J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001b\u0010\u001cJI\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J]\u0010\u001f\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0016\u0010\u000b\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010\u001e\u001a\u00020\n2\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\"J1\u0010\u001b\u001a\u00020\u00112\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u001b\u0010#J\u0016\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000$H\u0096\u0002¢\u0006\u0004\b%\u0010&J%\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060'2\u0006\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010(J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)H\u0016¢\u0006\u0004\b*\u0010+J\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000)2\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b*\u0010(J)\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u001f\u0010,J/\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010-J7\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010/JA\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0017\u00100J1\u0010\u001f\u001a\u00020\u00112\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u00101JO\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000602H\u0002¢\u0006\u0004\b3\u00104JG\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\n2\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00060\u0006H\u0002¢\u0006\u0004\b3\u00105JA\u0010.\u001a\u00020\u00112\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b.\u00106JA\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u00107Jw\u0010.\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e082\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d2\u0014\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006092\u0014\u0010:\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000609H\u0002¢\u0006\u0004\b.\u0010;J#\u0010\u0017\u001a\u00020\u000e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e08H\u0002¢\u0006\u0004\b\u0017\u0010<JC\u0010\u0017\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e082\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0017\u0010=J\u001d\u0010>\u001a\u00020\u000e2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b>\u0010\u0016J3\u0010.\u001a\u00020\n2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e082\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u001dH\u0002¢\u0006\u0004\b.\u0010?J!\u0010\u001f\u001a\u00020\u000e2\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e08¢\u0006\u0004\b\u001f\u0010<J\u0017\u0010@\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\nH\u0016¢\u0006\u0004\b@\u0010\u001aJ?\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001b\u00100J;\u0010\u001b\u001a\u0004\u0018\u00010\u00072\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010AJ \u0010B\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\n2\u0006\u0010\b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\bB\u0010CJG\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u0017\u0010 Jm\u00103\u001a\u00020\u00112\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\b\u001a\u00020\n2\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0016\u0010\u001e\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00060\u00062\u0006\u0010!\u001a\u00020\n2\u000e\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006H\u0002¢\u0006\u0004\b3\u0010DR\u0016\u0010\u0017\u001a\u00020E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010FR2\u00103\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0001@BX\u0080\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010GR\u0016\u0010\u001f\u001a\u00020\n8\u0001@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b\u001b\u0010HR$\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\n8\u0017@RX\u0096\u000e¢\u0006\f\n\u0004\b3\u0010H\u001a\u0004\bI\u0010\u001cR.\u0010.\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0001@BX\u0081\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010GR\u001c\u0010J\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR \u0010M\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bL\u0010GR\u001e\u0010L\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010G"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/PersistentVectorBuilder;", "E", "Lkotlin/collections/AbstractMutableList;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList$Builder;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "p0", "", "", "p1", "p2", "", "p3", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;[Ljava/lang/Object;[Ljava/lang/Object;I)V", "", ProductAction.ACTION_ADD, "(Ljava/lang/Object;)Z", "", "(ILjava/lang/Object;)V", "", "addAll", "(ILjava/util/Collection;)Z", "(Ljava/util/Collection;)Z", "IsEnabledMessage", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "get", "(I)Ljava/lang/Object;", "ColorUtils", "()I", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;", "p4", "FlutterError", "([Ljava/lang/Object;IILjava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "p5", "(Ljava/util/Collection;II[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "([Ljava/lang/Object;ILjava/lang/Object;)V", "", "iterator", "()Ljava/util/Iterator;", "", "(I)Ljava/util/ListIterator;", "", "listIterator", "()Ljava/util/ListIterator;", "([Ljava/lang/Object;)[Ljava/lang/Object;", "([Ljava/lang/Object;I)[Ljava/lang/Object;", "ColorUtilsCompanion", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "([Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)[Ljava/lang/Object;", "([Ljava/lang/Object;II)V", "", "IsEnabledMessageCompanion", "([Ljava/lang/Object;IILjava/util/Iterator;)[Ljava/lang/Object;", "([Ljava/lang/Object;I[[Ljava/lang/Object;)[Ljava/lang/Object;", "([Ljava/lang/Object;[Ljava/lang/Object;[Ljava/lang/Object;)V", "([Ljava/lang/Object;[Ljava/lang/Object;I)[Ljava/lang/Object;", "Lkotlin/Function1;", "", "p6", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;IILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;Ljava/util/List;Ljava/util/List;)I", "(Lkotlin/jvm/functions/Function1;)Z", "(Lkotlin/jvm/functions/Function1;[Ljava/lang/Object;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)I", "removeAll", "(Lkotlin/jvm/functions/Function1;ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableList/ObjectRef;)I", "removeAt", "([Ljava/lang/Object;III)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "(Ljava/util/Collection;I[Ljava/lang/Object;I[[Ljava/lang/Object;I[Ljava/lang/Object;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/internal/MutabilityOwnership;", "[Ljava/lang/Object;", "I", "getSize", "ToggleMessageCompanion", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/PersistentList;", "Messages_gKt", "ToggleMessage", "WakelockPlusApi"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PersistentVectorBuilder<E> extends AbstractMutableList<E> implements PersistentList.Builder<E> {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    int FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private MutabilityOwnership IsEnabledMessage = new MutabilityOwnership();

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    Object[] IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Object[] ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private int ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private Object[] ToggleMessage;
    private PersistentList<? extends E> ToggleMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private Object[] Messages_gKt;

    public PersistentVectorBuilder(PersistentList<? extends E> persistentList, Object[] objArr, Object[] objArr2, int i) {
        this.ToggleMessageCompanion = persistentList;
        this.ToggleMessage = objArr;
        this.Messages_gKt = objArr2;
        this.FlutterError = i;
        this.IsEnabledMessageCompanion = this.ToggleMessage;
        this.ColorUtilsCompanion = this.Messages_gKt;
        this.ColorUtils = this.ToggleMessageCompanion.size();
    }

    public final int ColorUtils() {
        return this.modCount;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.PersistentList.Builder
    public final PersistentList<E> IsEnabledMessage() {
        PersistentVector persistentVector;
        if (this.IsEnabledMessageCompanion == this.ToggleMessage && this.ColorUtilsCompanion == this.Messages_gKt) {
            persistentVector = this.ToggleMessageCompanion;
        } else {
            this.IsEnabledMessage = new MutabilityOwnership();
            Object[] objArr = this.IsEnabledMessageCompanion;
            this.ToggleMessage = objArr;
            Object[] objArr2 = this.ColorUtilsCompanion;
            this.Messages_gKt = objArr2;
            if (objArr == null) {
                if (objArr2.length == 0) {
                    persistentVector = UtilsKt.IsEnabledMessage();
                } else {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr2, size());
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "");
                    persistentVector = new SmallPersistentVector(objArrCopyOf);
                }
            } else {
                Intrinsics.checkNotNull(objArr);
                persistentVector = new PersistentVector(objArr, this.ColorUtilsCompanion, size(), this.FlutterError);
            }
        }
        this.ToggleMessageCompanion = persistentVector;
        return (PersistentList<E>) persistentVector;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(E p0) {
        this.modCount++;
        int size = size();
        if (size > 32) {
            size -= UtilsKt.IsEnabledMessageCompanion(size);
        }
        if (size < 32) {
            Object[] objArrFlutterError = FlutterError(this.ColorUtilsCompanion);
            objArrFlutterError[size] = p0;
            this.ColorUtilsCompanion = objArrFlutterError;
            this.ColorUtils = size() + 1;
        } else {
            Object[] objArr = new Object[33];
            objArr[0] = p0;
            objArr[32] = this.IsEnabledMessage;
            ColorUtilsCompanion(this.IsEnabledMessageCompanion, this.ColorUtilsCompanion, objArr);
        }
        return true;
    }

    private final void ColorUtilsCompanion(Object[] p0, Object[] p1, Object[] p2) {
        int size = size();
        int i = this.FlutterError;
        if ((size >> 5) > (1 << i)) {
            Object[] objArr = new Object[33];
            objArr[0] = p0;
            objArr[32] = this.IsEnabledMessage;
            this.IsEnabledMessageCompanion = ColorUtils(objArr, p1, i + 5);
            this.ColorUtilsCompanion = p2;
            this.FlutterError += 5;
            this.ColorUtils = size() + 1;
            return;
        }
        if (p0 == null) {
            this.IsEnabledMessageCompanion = p1;
            this.ColorUtilsCompanion = p2;
            this.ColorUtils = size() + 1;
        } else {
            this.IsEnabledMessageCompanion = ColorUtils(p0, p1, i);
            this.ColorUtilsCompanion = p2;
            this.ColorUtils = size() + 1;
        }
    }

    private final Object[] ColorUtils(Object[] p0, Object[] p1, int p2) {
        int iFlutterError = UtilsKt.FlutterError(size() - 1, p2);
        Object[] objArrFlutterError = FlutterError(p0);
        if (p2 == 5) {
            objArrFlutterError[iFlutterError] = p1;
        } else {
            objArrFlutterError[iFlutterError] = ColorUtils((Object[]) objArrFlutterError[iFlutterError], p1, p2 - 5);
        }
        return objArrFlutterError;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends E> p0) {
        if (p0.isEmpty()) {
            return false;
        }
        this.modCount++;
        int size = size();
        if (size > 32) {
            size -= UtilsKt.IsEnabledMessageCompanion(size);
        }
        Iterator<? extends E> it = p0.iterator();
        if (32 - size >= p0.size()) {
            Object[] objArrFlutterError = FlutterError(this.ColorUtilsCompanion);
            while (size < 32 && it.hasNext()) {
                objArrFlutterError[size] = it.next();
                size++;
            }
            this.ColorUtilsCompanion = objArrFlutterError;
            this.ColorUtils = size() + p0.size();
        } else {
            int size2 = ((p0.size() + size) - 1) / 32;
            Object[][] objArr = new Object[size2][];
            Object[] objArrFlutterError2 = FlutterError(this.ColorUtilsCompanion);
            while (size < 32 && it.hasNext()) {
                objArrFlutterError2[size] = it.next();
                size++;
            }
            objArr[0] = objArrFlutterError2;
            for (int i = 1; i < size2; i++) {
                Object[] objArr2 = new Object[33];
                objArr2[32] = this.IsEnabledMessage;
                for (int i2 = 0; i2 < 32 && it.hasNext(); i2++) {
                    objArr2[i2] = it.next();
                }
                objArr[i] = objArr2;
            }
            this.IsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size()), objArr);
            Object[] objArr3 = new Object[33];
            objArr3[32] = this.IsEnabledMessage;
            for (int i3 = 0; i3 < 32 && it.hasNext(); i3++) {
                objArr3[i3] = it.next();
            }
            this.ColorUtilsCompanion = objArr3;
            this.ColorUtils = size() + p0.size();
        }
        return true;
    }

    private final Object[] IsEnabledMessageCompanion(Object[] p0, int p1, Object[][] p2) {
        Object[] objArrFlutterError;
        Iterator<Object[]> it = ArrayIteratorKt.iterator(p2);
        int i = this.FlutterError;
        if ((p1 >> 5) < (1 << i)) {
            objArrFlutterError = IsEnabledMessageCompanion(p0, p1, i, it);
        } else {
            objArrFlutterError = FlutterError(p0);
        }
        while (it.hasNext()) {
            int i2 = this.FlutterError + 5;
            this.FlutterError = i2;
            Object[] objArr = new Object[33];
            objArr[0] = objArrFlutterError;
            objArr[32] = this.IsEnabledMessage;
            IsEnabledMessageCompanion(objArr, 1 << i2, i2, it);
            objArrFlutterError = objArr;
        }
        return objArrFlutterError;
    }

    private final Object[] IsEnabledMessageCompanion(Object[] p0, int p1, int p2, Iterator<Object[]> p3) {
        if (!p3.hasNext()) {
            throw new IllegalArgumentException("invalid buffersIterator".toString());
        }
        if (p2 < 0) {
            throw new IllegalArgumentException("negative shift".toString());
        }
        if (p2 == 0) {
            return p3.next();
        }
        Object[] objArrFlutterError = FlutterError(p0);
        int iFlutterError = UtilsKt.FlutterError(p1, p2);
        int i = p2 - 5;
        objArrFlutterError[iFlutterError] = IsEnabledMessageCompanion((Object[]) objArrFlutterError[iFlutterError], p1, i, p3);
        while (true) {
            iFlutterError++;
            if (iFlutterError >= 32 || !p3.hasNext()) {
                break;
            }
            objArrFlutterError[iFlutterError] = IsEnabledMessageCompanion((Object[]) objArrFlutterError[iFlutterError], 0, i, p3);
        }
        return objArrFlutterError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public final void add(int p0, E p1) {
        ListImplementation.FlutterError(p0, size());
        if (p0 == size()) {
            add(p1);
            return;
        }
        this.modCount++;
        int iIsEnabledMessageCompanion = size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size());
        if (p0 >= iIsEnabledMessageCompanion) {
            ColorUtils(this.IsEnabledMessageCompanion, p0 - iIsEnabledMessageCompanion, p1);
            return;
        }
        ObjectRef objectRef = new ObjectRef(null);
        Object[] objArr = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(objArr);
        ColorUtils(FlutterError(objArr, this.FlutterError, p0, p1, objectRef), 0, objectRef.IsEnabledMessageCompanion);
    }

    private final Object[] FlutterError(Object[] p0, int p1, int p2, Object p3, ObjectRef p4) {
        Object obj;
        int iFlutterError = UtilsKt.FlutterError(p2, p1);
        if (p1 != 0) {
            Object[] objArrFlutterError = FlutterError(p0);
            int i = p1 - 5;
            Object obj2 = objArrFlutterError[iFlutterError];
            Intrinsics.checkNotNull(obj2, "");
            objArrFlutterError[iFlutterError] = FlutterError((Object[]) obj2, i, p2, p3, p4);
            while (true) {
                iFlutterError++;
                if (iFlutterError >= 32 || (obj = objArrFlutterError[iFlutterError]) == null) {
                    break;
                }
                Intrinsics.checkNotNull(obj, "");
                objArrFlutterError[iFlutterError] = FlutterError((Object[]) obj, i, 0, p4.IsEnabledMessageCompanion, p4);
            }
            return objArrFlutterError;
        }
        p4.IsEnabledMessageCompanion = p0[31];
        Object[] objArrCopyInto = ArraysKt.copyInto(p0, FlutterError(p0), iFlutterError + 1, iFlutterError, 31);
        objArrCopyInto[iFlutterError] = p3;
        return objArrCopyInto;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int p0, Collection<? extends E> p1) {
        Object[] objArrCopyInto;
        ListImplementation.FlutterError(p0, size());
        if (p0 == size()) {
            return addAll(p1);
        }
        if (p1.isEmpty()) {
            return false;
        }
        this.modCount++;
        int i = (p0 >> 5) << 5;
        int size = (((size() - i) + p1.size()) - 1) / 32;
        if (size != 0) {
            Object[][] objArr = new Object[size][];
            int size2 = size();
            if (size2 > 32) {
                size2 -= UtilsKt.IsEnabledMessageCompanion(size2);
            }
            int i2 = size2;
            int size3 = size() + p1.size();
            if (size3 > 32) {
                size3 -= UtilsKt.IsEnabledMessageCompanion(size3);
            }
            if (p0 >= (size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size()))) {
                objArrCopyInto = new Object[33];
                objArrCopyInto[32] = this.IsEnabledMessage;
                IsEnabledMessageCompanion(p1, p0, this.ColorUtilsCompanion, i2, objArr, size, objArrCopyInto);
            } else if (size3 > i2) {
                int i3 = size3 - i2;
                objArrCopyInto = ColorUtils(this.ColorUtilsCompanion, i3);
                FlutterError(p1, p0, i3, objArr, size, objArrCopyInto);
            } else {
                Object[] objArr2 = this.ColorUtilsCompanion;
                Object[] objArr3 = new Object[33];
                objArr3[32] = this.IsEnabledMessage;
                int i4 = i2 - size3;
                objArrCopyInto = ArraysKt.copyInto(objArr2, objArr3, 0, i4, i2);
                int i5 = 32 - i4;
                Object[] objArrColorUtils = ColorUtils(this.ColorUtilsCompanion, i5);
                int i6 = size - 1;
                objArr[i6] = objArrColorUtils;
                FlutterError(p1, p0, i5, objArr, i6, objArrColorUtils);
            }
            this.IsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, i, objArr);
            this.ColorUtilsCompanion = objArrCopyInto;
            this.ColorUtils = size() + p1.size();
            return true;
        }
        if (size() > 32) {
            UtilsKt.IsEnabledMessageCompanion(size());
        }
        CommonFunctionsKt.IsEnabledMessage();
        int i7 = p0 & 31;
        int size4 = p1.size();
        Object[] objArr4 = this.ColorUtilsCompanion;
        Object[] objArrFlutterError = FlutterError(objArr4);
        int i8 = (((size4 + p0) - 1) & 31) + 1;
        int size5 = size();
        if (size5 > 32) {
            size5 -= UtilsKt.IsEnabledMessageCompanion(size5);
        }
        Object[] objArrCopyInto2 = ArraysKt.copyInto(objArr4, objArrFlutterError, i8, i7, size5);
        Iterator<? extends E> it = p1.iterator();
        while (i7 < 32 && it.hasNext()) {
            objArrCopyInto2[i7] = it.next();
            i7++;
        }
        this.ColorUtilsCompanion = objArrCopyInto2;
        this.ColorUtils = size() + p1.size();
        return true;
    }

    private final void IsEnabledMessageCompanion(Collection<? extends E> p0, int p1, Object[] p2, int p3, Object[][] p4, int p5, Object[] p6) {
        Object[] objArr;
        if (p5 <= 0) {
            throw new IllegalArgumentException("requires at least one nullBuffer".toString());
        }
        Object[] objArrFlutterError = FlutterError(p2);
        p4[0] = objArrFlutterError;
        int i = p1 & 31;
        int size = ((p1 + p0.size()) - 1) & 31;
        int i2 = (p3 - i) + size;
        if (i2 < 32) {
            ArraysKt.copyInto(objArrFlutterError, p6, size + 1, i, p3);
        } else {
            if (p5 == 1) {
                objArr = objArrFlutterError;
            } else {
                objArr = new Object[33];
                objArr[32] = this.IsEnabledMessage;
                p5--;
                p4[p5] = objArr;
            }
            int i3 = p3 - (i2 - 31);
            ArraysKt.copyInto(objArrFlutterError, p6, 0, i3, p3);
            ArraysKt.copyInto(objArrFlutterError, objArr, size + 1, i, i3);
            p6 = objArr;
        }
        Iterator<? extends E> it = p0.iterator();
        while (i < 32 && it.hasNext()) {
            objArrFlutterError[i] = it.next();
            i++;
        }
        for (int i4 = 1; i4 < p5; i4++) {
            Object[] objArr2 = new Object[33];
            objArr2[32] = this.IsEnabledMessage;
            for (int i5 = 0; i5 < 32 && it.hasNext(); i5++) {
                objArr2[i5] = it.next();
            }
            p4[i4] = objArr2;
        }
        for (int i6 = 0; i6 < 32 && it.hasNext(); i6++) {
            p6[i6] = it.next();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final E get(int p0) {
        Object[] objArr;
        ListImplementation.ColorUtilsCompanion(p0, size());
        if ((size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size())) <= p0) {
            objArr = this.ColorUtilsCompanion;
        } else {
            objArr = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(objArr);
            for (int i = this.FlutterError; i > 0; i -= 5) {
                Object obj = objArr[UtilsKt.FlutterError(p0, i)];
                Intrinsics.checkNotNull(obj, "");
                objArr = (Object[]) obj;
            }
        }
        return (E) objArr[p0 & 31];
    }

    @Override // kotlin.collections.AbstractMutableList
    public final E removeAt(int p0) {
        ListImplementation.ColorUtilsCompanion(p0, size());
        this.modCount++;
        int iIsEnabledMessageCompanion = size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size());
        if (p0 >= iIsEnabledMessageCompanion) {
            return (E) ColorUtils(this.IsEnabledMessageCompanion, iIsEnabledMessageCompanion, this.FlutterError, p0 - iIsEnabledMessageCompanion);
        }
        ObjectRef objectRef = new ObjectRef(this.ColorUtilsCompanion[0]);
        Object[] objArr = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(objArr);
        ColorUtils(ColorUtils(objArr, this.FlutterError, p0, objectRef), iIsEnabledMessageCompanion, this.FlutterError, 0);
        return (E) objectRef.IsEnabledMessageCompanion;
    }

    private final Object ColorUtils(Object[] p0, int p1, int p2, int p3) {
        int size = size() - p1;
        CommonFunctionsKt.IsEnabledMessage();
        if (size == 1) {
            Object obj = this.ColorUtilsCompanion[0];
            FlutterError(p0, p1, p2);
            return obj;
        }
        Object[] objArr = this.ColorUtilsCompanion;
        Object obj2 = objArr[p3];
        Object[] objArrCopyInto = ArraysKt.copyInto(objArr, FlutterError(objArr), p3, p3 + 1, size);
        objArrCopyInto[size - 1] = null;
        this.IsEnabledMessageCompanion = p0;
        this.ColorUtilsCompanion = objArrCopyInto;
        this.ColorUtils = (p1 + size) - 1;
        this.FlutterError = p2;
        return obj2;
    }

    private final Object[] ColorUtils(Object[] p0, int p1, int p2, ObjectRef p3) {
        int iFlutterError = UtilsKt.FlutterError(p2, p1);
        int iFlutterError2 = 31;
        if (p1 == 0) {
            Object obj = p0[iFlutterError];
            Object[] objArrCopyInto = ArraysKt.copyInto(p0, FlutterError(p0), iFlutterError, iFlutterError + 1, 32);
            objArrCopyInto[31] = p3.IsEnabledMessageCompanion;
            p3.IsEnabledMessageCompanion = obj;
            return objArrCopyInto;
        }
        if (p0[31] == null) {
            iFlutterError2 = UtilsKt.FlutterError((size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size())) - 1, p1);
        }
        Object[] objArrFlutterError = FlutterError(p0);
        int i = p1 - 5;
        int i2 = iFlutterError + 1;
        if (i2 <= iFlutterError2) {
            while (true) {
                Object obj2 = objArrFlutterError[iFlutterError2];
                Intrinsics.checkNotNull(obj2, "");
                objArrFlutterError[iFlutterError2] = ColorUtils((Object[]) obj2, i, 0, p3);
                if (iFlutterError2 == i2) {
                    break;
                }
                iFlutterError2--;
            }
        }
        Object obj3 = objArrFlutterError[iFlutterError];
        Intrinsics.checkNotNull(obj3, "");
        objArrFlutterError[iFlutterError] = ColorUtils((Object[]) obj3, i, p2, p3);
        return objArrFlutterError;
    }

    private final void FlutterError(Object[] p0, int p1, int p2) {
        if (p2 == 0) {
            this.IsEnabledMessageCompanion = null;
            if (p0 == null) {
                p0 = new Object[0];
            }
            this.ColorUtilsCompanion = p0;
            this.ColorUtils = p1;
            this.FlutterError = p2;
            return;
        }
        ObjectRef objectRef = new ObjectRef(null);
        Intrinsics.checkNotNull(p0);
        Object[] objArrIsEnabledMessage = IsEnabledMessage(p0, p2, p1, objectRef);
        Intrinsics.checkNotNull(objArrIsEnabledMessage);
        Object obj = objectRef.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(obj, "");
        this.ColorUtilsCompanion = (Object[]) obj;
        this.ColorUtils = p1;
        if (objArrIsEnabledMessage[1] == null) {
            this.IsEnabledMessageCompanion = (Object[]) objArrIsEnabledMessage[0];
            this.FlutterError = p2 - 5;
        } else {
            this.IsEnabledMessageCompanion = objArrIsEnabledMessage;
            this.FlutterError = p2;
        }
    }

    private final Object[] IsEnabledMessage(Object[] p0, int p1, int p2, ObjectRef p3) {
        Object[] objArrIsEnabledMessage;
        int iFlutterError = UtilsKt.FlutterError(p2 - 1, p1);
        if (p1 != 5) {
            Object obj = p0[iFlutterError];
            Intrinsics.checkNotNull(obj, "");
            objArrIsEnabledMessage = IsEnabledMessage((Object[]) obj, p1 - 5, p2, p3);
        } else {
            p3.IsEnabledMessageCompanion = p0[iFlutterError];
            objArrIsEnabledMessage = null;
        }
        if (objArrIsEnabledMessage == null && iFlutterError == 0) {
            return null;
        }
        Object[] objArrFlutterError = FlutterError(p0);
        objArrFlutterError[iFlutterError] = objArrIsEnabledMessage;
        return objArrFlutterError;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(final Collection<? extends Object> p0) {
        boolean zIsEnabledMessage = IsEnabledMessage(new Function1<E, Boolean>() { // from class: androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.PersistentVectorBuilder.removeAll.1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(E e) {
                return Boolean.valueOf(p0.contains(e));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }
        });
        if (zIsEnabledMessage) {
            this.modCount++;
        }
        return zIsEnabledMessage;
    }

    public final boolean FlutterError(Function1<? super E, Boolean> p0) {
        boolean zIsEnabledMessage = IsEnabledMessage(p0);
        if (zIsEnabledMessage) {
            this.modCount++;
        }
        return zIsEnabledMessage;
    }

    private final Object[] ColorUtilsCompanion(Object[] p0, int p1, int p2) {
        if (p2 < 0) {
            throw new IllegalArgumentException("shift should be positive".toString());
        }
        if (p2 == 0) {
            return p0;
        }
        int iFlutterError = UtilsKt.FlutterError(p1, p2);
        Object obj = p0[iFlutterError];
        Intrinsics.checkNotNull(obj, "");
        Object objColorUtilsCompanion = ColorUtilsCompanion((Object[]) obj, p1, p2 - 5);
        if (iFlutterError < 31) {
            int i = iFlutterError + 1;
            if (p0[i] != null) {
                if (p0.length == 33 && p0[32] == this.IsEnabledMessage) {
                    ArraysKt.fill(p0, (Object) null, i, 32);
                }
                Object[] objArr = new Object[33];
                objArr[32] = this.IsEnabledMessage;
                p0 = ArraysKt.copyInto(p0, objArr, 0, 0, i);
            }
        }
        if (objColorUtilsCompanion == p0[iFlutterError]) {
            return p0;
        }
        Object[] objArrFlutterError = FlutterError(p0);
        objArrFlutterError[iFlutterError] = objColorUtilsCompanion;
        return objArrFlutterError;
    }

    private final int ColorUtilsCompanion(Function1<? super E, Boolean> p0, int p1, ObjectRef p2) {
        int iIsEnabledMessage = IsEnabledMessage(p0, this.ColorUtilsCompanion, p1, p2);
        if (iIsEnabledMessage == p1) {
            Object obj = p2.IsEnabledMessageCompanion;
            CommonFunctionsKt.IsEnabledMessage();
            return p1;
        }
        Object obj2 = p2.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(obj2, "");
        Object[] objArr = (Object[]) obj2;
        ArraysKt.fill(objArr, (Object) null, iIsEnabledMessage, p1);
        this.ColorUtilsCompanion = objArr;
        this.ColorUtils = size() - (p1 - iIsEnabledMessage);
        return iIsEnabledMessage;
    }

    private final int IsEnabledMessage(Function1<? super E, Boolean> p0, Object[] p1, int p2, ObjectRef p3) {
        Object[] objArrFlutterError = p1;
        int i = p2;
        boolean z = false;
        for (int i2 = 0; i2 < p2; i2++) {
            Object obj = p1[i2];
            if (p0.invoke(obj).booleanValue()) {
                if (!z) {
                    objArrFlutterError = FlutterError(p1);
                    z = true;
                    i = i2;
                }
            } else if (z) {
                objArrFlutterError[i] = obj;
                i++;
            }
        }
        p3.IsEnabledMessageCompanion = objArrFlutterError;
        return i;
    }

    @Override // kotlin.collections.AbstractMutableList, java.util.AbstractList, java.util.List
    public final E set(int p0, E p1) {
        ListImplementation.ColorUtilsCompanion(p0, size());
        if ((size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size())) <= p0) {
            Object[] objArrFlutterError = FlutterError(this.ColorUtilsCompanion);
            if (objArrFlutterError != this.ColorUtilsCompanion) {
                this.modCount++;
            }
            int i = p0 & 31;
            E e = (E) objArrFlutterError[i];
            objArrFlutterError[i] = p1;
            this.ColorUtilsCompanion = objArrFlutterError;
            return e;
        }
        ObjectRef objectRef = new ObjectRef(null);
        Object[] objArr = this.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(objArr);
        this.IsEnabledMessageCompanion = IsEnabledMessage(objArr, this.FlutterError, p0, p1, objectRef);
        return (E) objectRef.IsEnabledMessageCompanion;
    }

    private final Object[] IsEnabledMessage(Object[] p0, int p1, int p2, E p3, ObjectRef p4) {
        int iFlutterError = UtilsKt.FlutterError(p2, p1);
        Object[] objArrFlutterError = FlutterError(p0);
        if (p1 != 0) {
            Object obj = objArrFlutterError[iFlutterError];
            Intrinsics.checkNotNull(obj, "");
            objArrFlutterError[iFlutterError] = IsEnabledMessage((Object[]) obj, p1 - 5, p2, p3, p4);
            return objArrFlutterError;
        }
        if (objArrFlutterError != p0) {
            this.modCount++;
        }
        p4.IsEnabledMessageCompanion = objArrFlutterError[iFlutterError];
        objArrFlutterError[iFlutterError] = p3;
        return objArrFlutterError;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator<E> iterator() {
        return listIterator();
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator<E> listIterator(int p0) {
        ListImplementation.FlutterError(p0, size());
        return new PersistentVectorMutableIterator(this, p0);
    }

    private final void FlutterError(Collection<? extends E> p0, int p1, int p2, Object[][] p3, int p4, Object[] p5) {
        Object[] objArr;
        Object[] objArr2 = this.IsEnabledMessageCompanion;
        if (objArr2 == null) {
            throw new IllegalStateException("root is null".toString());
        }
        int i = p1 >> 5;
        if (objArr2 == null) {
            throw new IllegalStateException("root is null".toString());
        }
        ListIterator<Object[]> listIteratorIsEnabledMessage = IsEnabledMessage((size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size())) >> 5);
        Object[] objArrColorUtils = p5;
        int i2 = p4;
        while (listIteratorIsEnabledMessage.previousIndex() != i) {
            Object[] objArrPrevious = listIteratorIsEnabledMessage.previous();
            ArraysKt.copyInto(objArrPrevious, objArrColorUtils, 0, 32 - p2, 32);
            objArrColorUtils = ColorUtils(objArrPrevious, p2);
            i2--;
            p3[i2] = objArrColorUtils;
        }
        Object[] objArrPrevious2 = listIteratorIsEnabledMessage.previous();
        int iIsEnabledMessageCompanion = p4 - ((((size() > 32 ? UtilsKt.IsEnabledMessageCompanion(size()) : 0) >> 5) - 1) - i);
        if (iIsEnabledMessageCompanion < p4) {
            Object[] objArr3 = p3[iIsEnabledMessageCompanion];
            Intrinsics.checkNotNull(objArr3);
            objArr = objArr3;
        } else {
            objArr = p5;
        }
        IsEnabledMessageCompanion(p0, p1, objArrPrevious2, 32, p3, iIsEnabledMessageCompanion, objArr);
    }

    private final void ColorUtils(Object[] p0, int p1, E p2) {
        int size = size();
        if (size > 32) {
            size -= UtilsKt.IsEnabledMessageCompanion(size);
        }
        Object[] objArrFlutterError = FlutterError(this.ColorUtilsCompanion);
        if (size < 32) {
            ArraysKt.copyInto(this.ColorUtilsCompanion, objArrFlutterError, p1 + 1, p1, size);
            objArrFlutterError[p1] = p2;
            this.IsEnabledMessageCompanion = p0;
            this.ColorUtilsCompanion = objArrFlutterError;
            this.ColorUtils = size() + 1;
            return;
        }
        Object[] objArr = this.ColorUtilsCompanion;
        Object obj = objArr[31];
        ArraysKt.copyInto(objArr, objArrFlutterError, p1 + 1, p1, 31);
        objArrFlutterError[p1] = p2;
        Object[] objArr2 = new Object[33];
        objArr2[0] = obj;
        objArr2[32] = this.IsEnabledMessage;
        ColorUtilsCompanion(p0, objArrFlutterError, objArr2);
    }

    private final ListIterator<Object[]> IsEnabledMessage(int p0) {
        Object[] objArr = this.IsEnabledMessageCompanion;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root".toString());
        }
        int iIsEnabledMessageCompanion = (size() <= 32 ? 0 : UtilsKt.IsEnabledMessageCompanion(size())) >> 5;
        ListImplementation.FlutterError(p0, iIsEnabledMessageCompanion);
        int i = this.FlutterError;
        if (i == 0) {
            return new SingleElementListIterator(objArr, p0);
        }
        return new TrieIterator(objArr, p0, iIsEnabledMessageCompanion, i / 5);
    }

    private final Object[] FlutterError(Object[] p0) {
        if (p0 == null) {
            Object[] objArr = new Object[33];
            objArr[32] = this.IsEnabledMessage;
            return objArr;
        }
        if (p0.length == 33 && p0[32] == this.IsEnabledMessage) {
            return p0;
        }
        Object[] objArr2 = new Object[33];
        objArr2[32] = this.IsEnabledMessage;
        return ArraysKt.copyInto$default(p0, objArr2, 0, 0, RangesKt.coerceAtMost(p0.length, 32), 6, (Object) null);
    }

    private final Object[] ColorUtils(Object[] p0, int p1) {
        if (p0.length == 33 && p0[32] == this.IsEnabledMessage) {
            return ArraysKt.copyInto(p0, p0, p1, 0, 32 - p1);
        }
        Object[] objArr = new Object[33];
        objArr[32] = this.IsEnabledMessage;
        return ArraysKt.copyInto(p0, objArr, p1, 0, 32 - p1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int ColorUtilsCompanion(Function1<? super E, Boolean> p0, Object[] p1, int p2, int p3, ObjectRef p4, List<Object[]> p5, List<Object[]> p6) {
        Object[] objArrRemove;
        if (p1.length == 33 && p1[32] == this.IsEnabledMessage) {
            p5.add(p1);
        }
        Object obj = p4.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object[] objArr = (Object[]) obj;
        Object[] objArr2 = objArr;
        for (int i = 0; i < p2; i++) {
            Object obj2 = p1[i];
            if (!p0.invoke(obj2).booleanValue()) {
                if (p3 == 32) {
                    if (!p5.isEmpty()) {
                        objArrRemove = p5.remove(p5.size() - 1);
                    } else {
                        objArrRemove = new Object[33];
                        objArrRemove[32] = this.IsEnabledMessage;
                    }
                    objArr2 = objArrRemove;
                    p3 = 0;
                }
                objArr2[p3] = obj2;
                p3++;
            }
        }
        p4.IsEnabledMessageCompanion = objArr2;
        if (objArr != p4.IsEnabledMessageCompanion) {
            p6.add(objArr);
        }
        return p3;
    }

    private final boolean IsEnabledMessage(Function1<? super E, Boolean> p0) {
        Object[] objArrIsEnabledMessageCompanion;
        int i;
        int size = size();
        if (size > 32) {
            size -= UtilsKt.IsEnabledMessageCompanion(size);
        }
        int i2 = size;
        Object[] objArrColorUtilsCompanion = null;
        ObjectRef objectRef = new ObjectRef(null);
        if (this.IsEnabledMessageCompanion == null) {
            return ColorUtilsCompanion(p0, i2, objectRef) != i2;
        }
        ListIterator<Object[]> listIteratorIsEnabledMessage = IsEnabledMessage(0);
        int iIsEnabledMessage = 32;
        while (iIsEnabledMessage == 32 && listIteratorIsEnabledMessage.hasNext()) {
            iIsEnabledMessage = IsEnabledMessage(p0, listIteratorIsEnabledMessage.next(), 32, objectRef);
        }
        if (iIsEnabledMessage == 32) {
            listIteratorIsEnabledMessage.hasNext();
            CommonFunctionsKt.IsEnabledMessage();
            int iColorUtilsCompanion = ColorUtilsCompanion(p0, i2, objectRef);
            if (iColorUtilsCompanion == 0) {
                FlutterError(this.IsEnabledMessageCompanion, size(), this.FlutterError);
            }
            return iColorUtilsCompanion != i2;
        }
        int iPreviousIndex = listIteratorIsEnabledMessage.previousIndex() << 5;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int iColorUtilsCompanion2 = iIsEnabledMessage;
        while (listIteratorIsEnabledMessage.hasNext()) {
            iColorUtilsCompanion2 = ColorUtilsCompanion(p0, listIteratorIsEnabledMessage.next(), 32, iColorUtilsCompanion2, objectRef, arrayList2, arrayList);
            iPreviousIndex = iPreviousIndex;
        }
        int i3 = iPreviousIndex;
        int iColorUtilsCompanion3 = ColorUtilsCompanion(p0, this.ColorUtilsCompanion, i2, iColorUtilsCompanion2, objectRef, arrayList2, arrayList);
        Object obj = objectRef.IsEnabledMessageCompanion;
        Intrinsics.checkNotNull(obj, "");
        Object[] objArr = (Object[]) obj;
        ArraysKt.fill(objArr, (Object) null, iColorUtilsCompanion3, 32);
        if (arrayList.isEmpty()) {
            objArrIsEnabledMessageCompanion = this.IsEnabledMessageCompanion;
            Intrinsics.checkNotNull(objArrIsEnabledMessageCompanion);
        } else {
            objArrIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, i3, this.FlutterError, arrayList.iterator());
        }
        int size2 = i3 + (arrayList.size() << 5);
        if ((size2 & 31) == 0) {
            if (size2 == 0) {
                this.FlutterError = 0;
            } else {
                int i4 = size2 - 1;
                while (true) {
                    i = this.FlutterError;
                    if ((i4 >> i) != 0) {
                        break;
                    }
                    this.FlutterError = i - 5;
                    Object[] objArr2 = objArrIsEnabledMessageCompanion[0];
                    Intrinsics.checkNotNull(objArr2, "");
                    objArrIsEnabledMessageCompanion = objArr2;
                }
                objArrColorUtilsCompanion = ColorUtilsCompanion(objArrIsEnabledMessageCompanion, i4, i);
            }
            this.IsEnabledMessageCompanion = objArrColorUtilsCompanion;
            this.ColorUtilsCompanion = objArr;
            this.ColorUtils = size2 + iColorUtilsCompanion3;
            return true;
        }
        throw new IllegalArgumentException("invalid size".toString());
    }

    @Override // kotlin.collections.AbstractMutableList
    /* JADX INFO: renamed from: getSize, reason: from getter */
    public final int getColorUtils() {
        return this.ColorUtils;
    }
}
