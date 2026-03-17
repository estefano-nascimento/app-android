package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.saveable.Saver;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverScope;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 =2\u00020\u0001:\u0001=B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u0006JB\u0010\u0007\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J2\u0010\u0007\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0016J\u001b\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0015\u0010\u001cR \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00180\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00180\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010!8\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b\u0015\u0010\"R\u001a\u0010\u0019\u001a\u00060$j\u0002`%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R$\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010!8\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b#\u0010\"R$\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u00010!8\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b(\u0010\"RB\u0010-\u001a.\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f\u0018\u00010*8\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b+\u0010,R\u001e\u00100\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010.8\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b)\u0010/R*\u0010+\u001a\u0016\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t\u0018\u0001018\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b-\u00102R6\u0010(\u001a\"\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t\u0018\u0001038\u0000@\u0001X\u0080\f¢\u0006\u0006\n\u0004\b0\u00104R\u0016\u0010&\u001a\u00020\u000f8\u0000@\u0000X\u0080\f¢\u0006\u0006\n\u0004\b5\u00106RC\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000208072\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000208078W@WX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b\n\u0010;\"\u0004\b\u0015\u0010<\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "<init>", "()V", "", "p0", "(J)V", "FlutterError", "()J", "", "IsEnabledMessageCompanion", "Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/geometry/Offset;", "p1", "p2", "", "p3", "Landroidx/compose/foundation/text/selection/SelectionAdjustment;", "p4", "p5", "(Landroidx/compose/ui/layout/LayoutCoordinates;JJLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)Z", "IsEnabledMessage", "(Landroidx/compose/ui/layout/LayoutCoordinates;JLandroidx/compose/foundation/text/selection/SelectionAdjustment;Z)V", "", "Landroidx/compose/foundation/text/selection/Selectable;", "ColorUtilsCompanion", "(Landroidx/compose/ui/layout/LayoutCoordinates;)Ljava/util/List;", "(Landroidx/compose/foundation/text/selection/Selectable;)Landroidx/compose/foundation/text/selection/Selectable;", "(Landroidx/compose/foundation/text/selection/Selectable;)V", "", "Ljava/util/Map;", "", "Ljava/util/List;", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "Ljava/util/concurrent/atomic/AtomicLong;", "Landroidx/compose/foundation/FlutterError;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Ljava/util/concurrent/atomic/AtomicLong;", "WakelockPlusApiCompanion", "WakelockPlusApi", "Lkotlin/Function6;", "ToggleMessage", "Lkotlin/jvm/functions/Function6;", "ToggleMessageCompanion", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "Messages_gKt", "Lkotlin/Function2;", "Lkotlin/jvm/functions/Function2;", "Lkotlin/Function4;", "Lkotlin/jvm/functions/Function4;", "WakelockPlusApiCompanioncodec2", "Z", "", "Landroidx/compose/foundation/text/selection/Selection;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/runtime/MutableState;", "()Ljava/util/Map;", "(Ljava/util/Map;)V", "Companion_"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectionRegistrarImpl implements SelectionRegistrar {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    Function1<? super Long, Unit> IsEnabledMessageCompanion;
    final List<Selectable> FlutterError;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Function1<? super Long, Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    final Map<Long, Selectable> IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    Function4<? super Boolean, ? super LayoutCoordinates, ? super Offset, ? super SelectionAdjustment, Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    Function6<? super Boolean, ? super LayoutCoordinates, ? super Offset, ? super Offset, ? super Boolean, ? super SelectionAdjustment, Boolean> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    Function2<? super Boolean, ? super Long, Unit> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    Function0<Unit> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    Function1<? super Long, Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final MutableState WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private AtomicLong ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    public boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: Companion_, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ColorUtilsCompanion = 8;
    private static final Saver<SelectionRegistrarImpl, Long> ArtificialStackFrames = SaverKt.ColorUtilsCompanion(new Function2<SaverScope, SelectionRegistrarImpl, Long>() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final Long invoke(SaverScope saverScope, SelectionRegistrarImpl selectionRegistrarImpl) {
            return Long.valueOf(selectionRegistrarImpl.ColorUtilsCompanion.get());
        }
    }, new Function1<Long, SelectionRegistrarImpl>() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ SelectionRegistrarImpl invoke(Long l) {
            return IsEnabledMessageCompanion(l.longValue());
        }

        public final SelectionRegistrarImpl IsEnabledMessageCompanion(long j) {
            return new SelectionRegistrarImpl(j, null);
        }
    });

    private SelectionRegistrarImpl(long j) {
        this.FlutterError = new ArrayList();
        this.IsEnabledMessage = new LinkedHashMap();
        this.ColorUtilsCompanion = new AtomicLong(j);
        this.WakelockPlusApiCompanioncodec2 = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(MapsKt.emptyMap(), null, 2, null);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$Companion_, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0007¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl$Companion_;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/Saver;", "Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "", "ArtificialStackFrames", "Landroidx/compose/runtime/saveable/Saver;", "FlutterError", "()Landroidx/compose/runtime/saveable/Saver;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Saver<SelectionRegistrarImpl, Long> FlutterError() {
            return SelectionRegistrarImpl.ArtificialStackFrames;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SelectionRegistrarImpl() {
        this(1L);
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final Map<Long, Selection> IsEnabledMessageCompanion() {
        return (Map) this.WakelockPlusApiCompanioncodec2.getIsEnabledMessage();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final Selectable ColorUtilsCompanion(Selectable p0) {
        if (p0.IsEnabledMessage() == 0) {
            StringBuilder sb = new StringBuilder("The selectable contains an invalid id: ");
            sb.append(p0.IsEnabledMessage());
            throw new IllegalArgumentException(sb.toString().toString());
        }
        if (!(!this.IsEnabledMessage.containsKey(Long.valueOf(p0.IsEnabledMessage())))) {
            StringBuilder sb2 = new StringBuilder("Another selectable with the id: ");
            sb2.append(p0);
            sb2.append(".selectableId has already subscribed.");
            throw new IllegalArgumentException(sb2.toString().toString());
        }
        this.IsEnabledMessage.put(Long.valueOf(p0.IsEnabledMessage()), p0);
        this.FlutterError.add(p0);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        return p0;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final void IsEnabledMessage(Selectable p0) {
        if (this.IsEnabledMessage.containsKey(Long.valueOf(p0.IsEnabledMessage()))) {
            this.FlutterError.remove(p0);
            this.IsEnabledMessage.remove(Long.valueOf(p0.IsEnabledMessage()));
            Function1<? super Long, Unit> function1 = this.ColorUtils;
            if (function1 != null) {
                function1.invoke(Long.valueOf(p0.IsEnabledMessage()));
            }
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final long FlutterError() {
        long andIncrement = this.ColorUtilsCompanion.getAndIncrement();
        while (andIncrement == 0) {
            andIncrement = this.ColorUtilsCompanion.getAndIncrement();
        }
        return andIncrement;
    }

    public final List<Selectable> ColorUtilsCompanion(final LayoutCoordinates p0) {
        if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            List<Selectable> list = this.FlutterError;
            final Function2<Selectable, Selectable, Integer> function2 = new Function2<Selectable, Selectable, Integer>() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$sort$1
                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(Selectable selectable, Selectable selectable2) {
                    long jIsEnabledMessageCompanion;
                    long jIsEnabledMessageCompanion2;
                    int iCompareValues;
                    LayoutCoordinates layoutCoordinatesColorUtilsCompanion = selectable.ColorUtilsCompanion();
                    LayoutCoordinates layoutCoordinatesColorUtilsCompanion2 = selectable2.ColorUtilsCompanion();
                    if (layoutCoordinatesColorUtilsCompanion != null) {
                        LayoutCoordinates layoutCoordinates = p0;
                        Offset.Companion companion = Offset.ColorUtilsCompanion;
                        jIsEnabledMessageCompanion = layoutCoordinates.IsEnabledMessage(layoutCoordinatesColorUtilsCompanion, Offset.Companion.IsEnabledMessageCompanion());
                    } else {
                        Offset.Companion companion2 = Offset.ColorUtilsCompanion;
                        jIsEnabledMessageCompanion = Offset.Companion.IsEnabledMessageCompanion();
                    }
                    if (layoutCoordinatesColorUtilsCompanion2 != null) {
                        LayoutCoordinates layoutCoordinates2 = p0;
                        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
                        jIsEnabledMessageCompanion2 = layoutCoordinates2.IsEnabledMessage(layoutCoordinatesColorUtilsCompanion2, Offset.Companion.IsEnabledMessageCompanion());
                    } else {
                        Offset.Companion companion4 = Offset.ColorUtilsCompanion;
                        jIsEnabledMessageCompanion2 = Offset.Companion.IsEnabledMessageCompanion();
                    }
                    if (Offset.Messages_gKt(jIsEnabledMessageCompanion) == Offset.Messages_gKt(jIsEnabledMessageCompanion2)) {
                        iCompareValues = ComparisonsKt.compareValues(Float.valueOf(Offset.ToggleMessage(jIsEnabledMessageCompanion)), Float.valueOf(Offset.ToggleMessage(jIsEnabledMessageCompanion2)));
                    } else {
                        iCompareValues = ComparisonsKt.compareValues(Float.valueOf(Offset.Messages_gKt(jIsEnabledMessageCompanion)), Float.valueOf(Offset.Messages_gKt(jIsEnabledMessageCompanion2)));
                    }
                    return Integer.valueOf(iCompareValues);
                }

                {
                    super(2);
                }
            };
            CollectionsKt.sortWith(list, new Comparator() { // from class: androidx.compose.foundation.text.selection.SelectionRegistrarImpl$$ExternalSyntheticLambda0
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return ((Number) function2.invoke(obj, obj2)).intValue();
                }
            });
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        }
        return this.FlutterError;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final void IsEnabledMessageCompanion(long p0) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
        Function1<? super Long, Unit> function1 = this.IsEnabledMessageCompanion;
        if (function1 != null) {
            function1.invoke(Long.valueOf(p0));
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final void FlutterError(LayoutCoordinates p0, long p1, SelectionAdjustment p2, boolean p3) {
        Function4<? super Boolean, ? super LayoutCoordinates, ? super Offset, ? super SelectionAdjustment, Unit> function4 = this.WakelockPlusApiCompanion;
        if (function4 != null) {
            function4.invoke(Boolean.valueOf(p3), p0, Offset.ColorUtilsCompanion(p1), p2);
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final boolean FlutterError(LayoutCoordinates layoutCoordinates, long j, long j2, SelectionAdjustment selectionAdjustment, boolean z) {
        Function6<? super Boolean, ? super LayoutCoordinates, ? super Offset, ? super Offset, ? super Boolean, ? super SelectionAdjustment, Boolean> function6 = this.ToggleMessageCompanion;
        if (function6 == null) {
            return true;
        }
        return function6.invoke(Boolean.valueOf(z), layoutCoordinates, Offset.ColorUtilsCompanion(j), Offset.ColorUtilsCompanion(j2), Boolean.FALSE, selectionAdjustment).booleanValue();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final void IsEnabledMessage() {
        Function0<Unit> function0 = this.Messages_gKt;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void IsEnabledMessage(Map<Long, Selection> map) {
        this.WakelockPlusApiCompanioncodec2.IsEnabledMessage(map);
    }

    public /* synthetic */ SelectionRegistrarImpl(long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(j);
    }
}
