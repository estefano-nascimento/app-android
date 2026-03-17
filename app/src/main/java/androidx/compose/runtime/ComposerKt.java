package androidx.compose.runtime;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.collection.IdentityArraySet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\u0003\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0003\u0010\r\u001a/\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a#\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015*\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0003\u0010\u0017\u001a\u001b\u0010\u001a\u001a\u00020\n*\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c*\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u001e\u001a!\u0010\u0003\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0003\u0010\u001f\u001a+\u0010\u001a\u001a\u0004\u0018\u00010\u001d*\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010 \u001a3\u0010\u0006\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020!2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0006\u0010\"\u001a+\u0010\u000b\u001a\u00020\u000e*\u00020#2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000b\u0010$\u001a\u001b\u0010\u0011\u001a\u00020\n*\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u0011\u0010\u001b\u001a-\u0010\u000b\u001a\u00020\n*\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u000b\u0010%\u001a)\u0010\u0003\u001a\u00020\n*\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u0001\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0003\u0010&\"\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u001d0'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010(\"\u0014\u0010\u0003\u001a\u00020\u00168\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010)\"\u0018\u0010\u000b\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010+\"\u0014\u0010\u001a\u001a\u00020\u00168\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010)\"\u0014\u0010\u0006\u001a\u00020\u00168\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)\"\u0014\u0010,\u001a\u00020\u00168\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b,\u0010)\"\u0014\u0010.\u001a\u00020\u00168\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b-\u0010)\"\u0014\u0010/\u001a\u00020\u00168\u0001X\u0080\u0004¢\u0006\u0006\n\u0004\b/\u0010)"}, d2 = {"", "p0", "", "IsEnabledMessage", "(Ljava/lang/String;)Ljava/lang/Void;", "", "ColorUtilsCompanion", "()Z", "Landroidx/compose/runtime/Composer;", "p1", "", "FlutterError", "(Landroidx/compose/runtime/Composer;Ljava/lang/String;)V", "()V", "", "p2", "p3", "ColorUtils", "(IIILjava/lang/String;)V", "Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/Anchor;", "", "", "(Landroidx/compose/runtime/SlotTable;Landroidx/compose/runtime/Anchor;)Ljava/util/List;", "Landroidx/compose/runtime/SlotWriter;", "Landroidx/compose/runtime/RememberManager;", "IsEnabledMessageCompanion", "(Landroidx/compose/runtime/SlotWriter;Landroidx/compose/runtime/RememberManager;)V", "", "Landroidx/compose/runtime/Invalidation;", "(Ljava/util/List;II)Ljava/util/List;", "(Ljava/util/List;I)I", "(Ljava/util/List;II)Landroidx/compose/runtime/Invalidation;", "Landroidx/compose/runtime/RecomposeScopeImpl;", "(Ljava/util/List;ILandroidx/compose/runtime/RecomposeScopeImpl;Ljava/lang/Object;)V", "Landroidx/compose/runtime/SlotReader;", "(Landroidx/compose/runtime/SlotReader;III)I", "(Landroidx/compose/runtime/SlotWriter;IILjava/lang/Object;)V", "(Ljava/util/List;II)V", "Ljava/util/Comparator;", "Ljava/util/Comparator;", "Ljava/lang/Object;", "Landroidx/compose/runtime/CompositionTracer;", "Landroidx/compose/runtime/CompositionTracer;", "Messages_gKt", "ToggleMessage", "ToggleMessageCompanion", "WakelockPlusApiCompanion"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ComposerKt {
    public static CompositionTracer FlutterError;
    static final Object ColorUtils = new OpaqueKey("provider");
    static final Object IsEnabledMessage = new OpaqueKey("provider");
    static final Object IsEnabledMessageCompanion = new OpaqueKey("compositionLocalMap");
    private static final Object ToggleMessage = new OpaqueKey("providerValues");
    static final Object Messages_gKt = new OpaqueKey("providers");
    static final Object WakelockPlusApiCompanion = new OpaqueKey("reference");
    static final Comparator<Invalidation> ColorUtilsCompanion = new Comparator() { // from class: androidx.compose.runtime.ComposerKt$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Intrinsics.compare(((Invalidation) obj).getFlutterError(), ((Invalidation) obj2).getFlutterError());
        }
    };

    @ComposeCompilerApi
    public static final void ColorUtils(int i, int i2, int i3, String str) {
    }

    @ComposeCompilerApi
    public static final void IsEnabledMessage() {
    }

    @ComposeCompilerApi
    public static final void FlutterError(Composer composer, String str) {
        composer.IsEnabledMessageCompanion(str);
    }

    @ComposeCompilerApi
    public static final boolean ColorUtilsCompanion() {
        CompositionTracer compositionTracer = FlutterError;
        return compositionTracer != null && compositionTracer.ColorUtilsCompanion();
    }

    public static final void ColorUtils(SlotWriter slotWriter, RememberManager rememberManager) {
        int[] iArr = slotWriter.ToggleMessageCompanion;
        int i = slotWriter.IsEnabledMessage;
        if (i >= slotWriter.WakelockPlusApiCompanion) {
            i += slotWriter.ToggleMessage;
        }
        int iIsEnabledMessage = slotWriter.IsEnabledMessage(iArr, i);
        int[] iArr2 = slotWriter.ToggleMessageCompanion;
        int i2 = slotWriter.IsEnabledMessage;
        int iWakelockPlusApi = i2 + SlotTableKt.WakelockPlusApi(slotWriter.ToggleMessageCompanion, i2 >= slotWriter.WakelockPlusApiCompanion ? slotWriter.ToggleMessage + i2 : i2);
        if (iWakelockPlusApi >= slotWriter.WakelockPlusApiCompanion) {
            iWakelockPlusApi += slotWriter.ToggleMessage;
        }
        SlotWriter$groupSlots$1 slotWriter$groupSlots$1 = new SlotWriter$groupSlots$1(iIsEnabledMessage, slotWriter.IsEnabledMessage(iArr2, iWakelockPlusApi), slotWriter);
        while (slotWriter$groupSlots$1.hasNext()) {
            Object next = slotWriter$groupSlots$1.next();
            if (next instanceof ComposeNodeLifecycleCallback) {
                rememberManager.IsEnabledMessageCompanion((ComposeNodeLifecycleCallback) next);
            }
            if (next instanceof RememberObserverHolder) {
                rememberManager.ColorUtilsCompanion(((RememberObserverHolder) next).IsEnabledMessage);
            }
            if (next instanceof RecomposeScopeImpl) {
                ((RecomposeScopeImpl) next).IsEnabledMessage();
            }
        }
        slotWriter.WakelockPlusApiCompanion();
    }

    static final int IsEnabledMessage(List<Invalidation> list, int i) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iCompare = Intrinsics.compare(list.get(i3).getFlutterError(), i);
            if (iCompare < 0) {
                i2 = i3 + 1;
            } else {
                if (iCompare <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    static final void ColorUtilsCompanion(List<Invalidation> list, int i, RecomposeScopeImpl recomposeScopeImpl, Object obj) {
        int iIsEnabledMessage = IsEnabledMessage(list, i);
        IdentityArraySet identityArraySet = null;
        if (iIsEnabledMessage < 0) {
            int i2 = -(iIsEnabledMessage + 1);
            if (obj != null) {
                identityArraySet = new IdentityArraySet();
                identityArraySet.add(obj);
            }
            list.add(i2, new Invalidation(recomposeScopeImpl, i, identityArraySet));
            return;
        }
        if (obj == null) {
            list.get(iIsEnabledMessage).IsEnabledMessageCompanion = null;
            return;
        }
        IdentityArraySet<Object> identityArraySet2 = list.get(iIsEnabledMessage).IsEnabledMessageCompanion;
        if (identityArraySet2 != null) {
            identityArraySet2.add(obj);
        }
    }

    static final List<Invalidation> ColorUtils(List<Invalidation> list, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        int iIsEnabledMessage = IsEnabledMessage(list, i);
        if (iIsEnabledMessage < 0) {
            iIsEnabledMessage = -(iIsEnabledMessage + 1);
        }
        while (iIsEnabledMessage < list.size()) {
            Invalidation invalidation = list.get(iIsEnabledMessage);
            if (invalidation.getFlutterError() >= i2) {
                break;
            }
            arrayList.add(invalidation);
            iIsEnabledMessage++;
        }
        return arrayList;
    }

    static final List<Object> IsEnabledMessage(SlotTable slotTable, Anchor anchor) {
        ArrayList arrayList = new ArrayList();
        SlotReader slotReaderFlutterError = slotTable.FlutterError();
        try {
            IsEnabledMessageCompanion(slotReaderFlutterError, arrayList, slotTable.ColorUtils(anchor));
            Unit unit = Unit.INSTANCE;
            return arrayList;
        } finally {
            slotReaderFlutterError.FlutterError = true;
            slotReaderFlutterError.WakelockPlusApiCodec.ColorUtils(slotReaderFlutterError, slotReaderFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1);
        }
    }

    private static final void IsEnabledMessageCompanion(SlotReader slotReader, List<Object> list, int i) {
        Object obj;
        if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, i)) {
            if (SlotTableKt.Messages_gKt(slotReader.WakelockPlusApi, i)) {
                int[] iArr = slotReader.WakelockPlusApi;
                if (!SlotTableKt.Messages_gKt(iArr, i)) {
                    obj = Composer.Companion.ColorUtils;
                } else {
                    obj = slotReader.WakelockPlusApiCompanioncodec2[SlotTableKt.WakelockPlusApiCodec(iArr, i)];
                }
            } else {
                obj = null;
            }
            list.add(obj);
            return;
        }
        int iWakelockPlusApi = i + 1;
        int iWakelockPlusApi2 = SlotTableKt.WakelockPlusApi(slotReader.WakelockPlusApi, i);
        while (iWakelockPlusApi < i + iWakelockPlusApi2) {
            IsEnabledMessageCompanion(slotReader, list, iWakelockPlusApi);
            iWakelockPlusApi += SlotTableKt.WakelockPlusApi(slotReader.WakelockPlusApi, iWakelockPlusApi);
        }
    }

    static final int FlutterError(SlotReader slotReader, int i, int i2, int i3) {
        if (i == i2) {
            return i;
        }
        if (i == i3 || i2 == i3) {
            return i3;
        }
        if (SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i) == i2) {
            return i2;
        }
        if (SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i2) == i) {
            return i;
        }
        if (SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i) == SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i2)) {
            return SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i);
        }
        int iArtificialStackFrames = i;
        int i4 = 0;
        while (iArtificialStackFrames > 0 && iArtificialStackFrames != i3) {
            iArtificialStackFrames = SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, iArtificialStackFrames);
            i4++;
        }
        int iArtificialStackFrames2 = i2;
        int i5 = 0;
        while (iArtificialStackFrames2 > 0 && iArtificialStackFrames2 != i3) {
            iArtificialStackFrames2 = SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, iArtificialStackFrames2);
            i5++;
        }
        for (int i6 = 0; i6 < i4 - i5; i6++) {
            i = SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i);
        }
        for (int i7 = 0; i7 < i5 - i4; i7++) {
            i2 = SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i2);
        }
        while (i != i2) {
            i = SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i);
            i2 = SlotTableKt.ArtificialStackFrames(slotReader.WakelockPlusApi, i2);
        }
        return i;
    }

    public static final Void IsEnabledMessage(String str) {
        StringBuilder sb = new StringBuilder("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (");
        sb.append(str);
        sb.append("). Please report to Google or use https://goo.gle/compose-feedback");
        throw new ComposeRuntimeError(sb.toString());
    }

    public static final /* synthetic */ Object FlutterError(HashMap map, Object obj) {
        Object objFirstOrNull;
        LinkedHashSet linkedHashSet = (LinkedHashSet) map.get(obj);
        if (linkedHashSet == null || (objFirstOrNull = CollectionsKt.firstOrNull(linkedHashSet)) == null) {
            return null;
        }
        LinkedHashSet linkedHashSet2 = (LinkedHashSet) map.get(obj);
        if (linkedHashSet2 == null) {
            return objFirstOrNull;
        }
        linkedHashSet2.remove(objFirstOrNull);
        if (linkedHashSet2.isEmpty()) {
            map.remove(obj);
        }
        Unit unit = Unit.INSTANCE;
        return objFirstOrNull;
    }

    public static final void IsEnabledMessageCompanion(SlotWriter slotWriter, RememberManager rememberManager) {
        int i = slotWriter.IsEnabledMessage;
        int i2 = slotWriter.ColorUtilsCompanion;
        while (i < i2) {
            Object objWakelockPlusApiCompanionExternalSyntheticLambda0 = slotWriter.WakelockPlusApiCompanionExternalSyntheticLambda0(i);
            if (objWakelockPlusApiCompanionExternalSyntheticLambda0 instanceof ComposeNodeLifecycleCallback) {
                rememberManager.ColorUtilsCompanion((ComposeNodeLifecycleCallback) objWakelockPlusApiCompanionExternalSyntheticLambda0);
            }
            int iColorUtilsCompanion = slotWriter.ColorUtilsCompanion(slotWriter.ToggleMessageCompanion, SlotWriter.FlutterError(slotWriter, i));
            int i3 = i + 1;
            int iIsEnabledMessage = slotWriter.IsEnabledMessage(slotWriter.ToggleMessageCompanion, SlotWriter.FlutterError(slotWriter, i3));
            for (int i4 = iColorUtilsCompanion; i4 < iIsEnabledMessage; i4++) {
                int i5 = i4 - iColorUtilsCompanion;
                Object obj = slotWriter.CoroutineDebuggingKt[SlotWriter.ColorUtils(slotWriter, i4)];
                if (!(obj instanceof RememberObserverHolder)) {
                    if (obj instanceof RecomposeScopeImpl) {
                        FlutterError(slotWriter, i, i5, obj);
                        ((RecomposeScopeImpl) obj).IsEnabledMessage();
                    }
                } else {
                    RememberObserver rememberObserver = ((RememberObserverHolder) obj).IsEnabledMessage;
                    if (!(rememberObserver instanceof ReusableRememberObserver)) {
                        FlutterError(slotWriter, i, i5, obj);
                        rememberManager.ColorUtilsCompanion(rememberObserver);
                    }
                }
            }
            i = i3;
        }
    }

    static final Invalidation IsEnabledMessageCompanion(List<Invalidation> list, int i, int i2) {
        int iIsEnabledMessage = IsEnabledMessage(list, i);
        if (iIsEnabledMessage < 0) {
            iIsEnabledMessage = -(iIsEnabledMessage + 1);
        }
        if (iIsEnabledMessage >= list.size()) {
            return null;
        }
        Invalidation invalidation = list.get(iIsEnabledMessage);
        if (invalidation.getFlutterError() < i2) {
            return invalidation;
        }
        return null;
    }

    private static final void FlutterError(SlotWriter slotWriter, int i, int i2, Object obj) {
        if (obj == slotWriter.IsEnabledMessage(i, i2, Composer.Companion.ColorUtils)) {
            return;
        }
        IsEnabledMessage("Slot table is out of sync".toString());
        throw new KotlinNothingValueException();
    }

    static final void IsEnabledMessage(List<Invalidation> list, int i, int i2) {
        int iIsEnabledMessage = IsEnabledMessage(list, i);
        if (iIsEnabledMessage < 0) {
            iIsEnabledMessage = -(iIsEnabledMessage + 1);
        }
        while (iIsEnabledMessage < list.size() && list.get(iIsEnabledMessage).getFlutterError() < i2) {
            list.remove(iIsEnabledMessage);
        }
    }
}
