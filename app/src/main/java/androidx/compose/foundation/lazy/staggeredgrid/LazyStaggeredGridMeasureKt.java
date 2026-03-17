package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.runtime.snapshots.Snapshot;
import io.flutter.embedding.android.KeyboardMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a#\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\u0004\u001a\u00020\u0001*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\f\u001a3\u0010\u0004\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0004\u0010\u0011\u001a\u0084\u0001\u0010\u0004\u001a\u00020\u0010*\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00132\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u00012\u0006\u0010\"\u001a\u00020!H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "", "p0", "p1", "FlutterError", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;II)I", "", "IsEnabledMessage", "([I)I", "IsEnabledMessageCompanion", "([II)I", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "([IJ)I", "p2", "", "p3", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;I[I[IZ)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "Landroidx/compose/ui/unit/Constraints;", "p4", "p5", "p6", "Landroidx/compose/ui/unit/IntOffset;", "p7", "p8", "p9", "p10", "p11", "Lkotlinx/coroutines/CoroutineScope;", "p12", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LazyStaggeredGridMeasureKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final LazyStaggeredGridMeasureResult FlutterError(LazyLayoutMeasureScope lazyLayoutMeasureScope, LazyStaggeredGridState lazyStaggeredGridState, List<Integer> list, LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, LazyStaggeredGridSlots lazyStaggeredGridSlots, long j, boolean z, boolean z2, long j2, int i, int i2, int i3, int i4, CoroutineScope coroutineScope) {
        T t;
        int iFlutterError;
        T t2;
        int i5;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext = new LazyStaggeredGridMeasureContext(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j, z, lazyLayoutMeasureScope, i, j2, i3, i4, z2, i2, coroutineScope, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot snapshotFlutterError = Snapshot.Companion.FlutterError();
        try {
            Snapshot snapshot_CREATION = snapshotFlutterError._CREATION();
            try {
                LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider2 = lazyStaggeredGridItemProvider;
                int[] iArrIsEnabledMessage = lazyStaggeredGridState.getWakelockPlusApi().IsEnabledMessage();
                LazyStaggeredGridScrollPosition lazyStaggeredGridScrollPosition = lazyStaggeredGridState.WakelockPlusApi;
                Object obj = lazyStaggeredGridScrollPosition.IsEnabledMessageCompanion;
                Integer orNull = ArraysKt.getOrNull(iArrIsEnabledMessage, 0);
                int iColorUtilsCompanion = LazyLayoutItemProviderKt.ColorUtilsCompanion(lazyStaggeredGridItemProvider2, obj, orNull != null ? orNull.intValue() : 0);
                boolean zContains = ArraysKt.contains(iArrIsEnabledMessage, iColorUtilsCompanion);
                int[] iArr = iArrIsEnabledMessage;
                if (!zContains) {
                    lazyStaggeredGridScrollPosition.Messages_gKt.IsEnabledMessage(iColorUtilsCompanion);
                    int[] iArrInvoke = lazyStaggeredGridScrollPosition.FlutterError.invoke(Integer.valueOf(iColorUtilsCompanion), Integer.valueOf(iArrIsEnabledMessage.length));
                    lazyStaggeredGridScrollPosition.IsEnabledMessageCompanion(iArrInvoke);
                    lazyStaggeredGridScrollPosition.ColorUtilsCompanion(LazyStaggeredGridScrollPosition.FlutterError(iArrInvoke));
                    iArr = iArrInvoke;
                }
                int[] iArrFlutterError = lazyStaggeredGridState.getWakelockPlusApi().FlutterError();
                if (iArr.length == lazyStaggeredGridMeasureContext.getToggleMessageCompanion()) {
                    t = iArr;
                } else {
                    LazyStaggeredGridLaneInfo wakelockPlusApiCompanion = lazyStaggeredGridMeasureContext.getWakelockPlusApiCompanion();
                    ArraysKt.fill$default(wakelockPlusApiCompanion.IsEnabledMessage, 0, 0, 0, 6, (Object) null);
                    wakelockPlusApiCompanion.ColorUtilsCompanion.clear();
                    int toggleMessageCompanion = lazyStaggeredGridMeasureContext.getToggleMessageCompanion();
                    int[] iArr2 = new int[toggleMessageCompanion];
                    int i6 = 0;
                    while (i6 < toggleMessageCompanion) {
                        if (i6 >= iArr.length || (iFlutterError = iArr[i6]) == -1) {
                            iFlutterError = i6 == 0 ? 0 : FlutterError(iArr2, SpanRange.FlutterError(0, i6)) + 1;
                        }
                        iArr2[i6] = iFlutterError;
                        lazyStaggeredGridMeasureContext.getWakelockPlusApiCompanion().FlutterError(iArr2[i6], i6);
                        i6++;
                    }
                    t = iArr2;
                }
                objectRef.element = t;
                if (iArrFlutterError.length == lazyStaggeredGridMeasureContext.getToggleMessageCompanion()) {
                    t2 = iArrFlutterError;
                } else {
                    int toggleMessageCompanion2 = lazyStaggeredGridMeasureContext.getToggleMessageCompanion();
                    int[] iArr3 = new int[toggleMessageCompanion2];
                    int i7 = 0;
                    while (i7 < toggleMessageCompanion2) {
                        if (i7 < iArrFlutterError.length) {
                            i5 = iArrFlutterError[i7];
                        } else {
                            i5 = i7 == 0 ? 0 : iArr3[i7 - 1];
                        }
                        iArr3[i7] = i5;
                        i7++;
                    }
                    t2 = iArr3;
                }
                objectRef2.element = t2;
                Unit unit = Unit.INSTANCE;
                snapshotFlutterError.ColorUtilsCompanion();
                return FlutterError(lazyStaggeredGridMeasureContext, MathKt.roundToInt(lazyStaggeredGridState.ToggleMessageCompanion), (int[]) objectRef.element, (int[]) objectRef2.element, true);
            } finally {
                Snapshot.ColorUtilsCompanion(snapshot_CREATION);
            }
        } catch (Throwable th) {
            snapshotFlutterError.ColorUtilsCompanion();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0392, code lost:
    
        r3 = IsEnabledMessageCompanion(r5, Integer.MIN_VALUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x039c, code lost:
    
        if (r3 == IsEnabledMessage(r29)) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x039e, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x039f, code lost:
    
        r6 = r29[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x03a2, code lost:
    
        if (r6 != (-1)) goto L189;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x03a4, code lost:
    
        r6 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x03a5, code lost:
    
        r6 = FlutterError(r0, r6, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x03a9, code lost:
    
        if (r6 >= 0) goto L204;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x03ab, code lost:
    
        r8 = r29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x03ad, code lost:
    
        if (r1 != false) goto L195;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x03b3, code lost:
    
        if (FlutterError(r8, r0, r5, r3) == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x03b5, code lost:
    
        if (r31 == false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x03b7, code lost:
    
        r1 = r51.getWakelockPlusApiCompanion();
        kotlin.collections.ArraysKt.fill$default(r1.IsEnabledMessage, 0, 0, 0, 6, (java.lang.Object) null);
        r1.ColorUtilsCompanion.clear();
        r1 = r8.length;
        r2 = new int[r1];
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x03ce, code lost:
    
        if (r4 >= r1) goto L714;
     */
    /* JADX WARN: Code restructure failed: missing block: B:198:0x03d0, code lost:
    
        r2[r4] = -1;
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x03d6, code lost:
    
        r1 = r5.length;
        r4 = new int[r1];
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x03da, code lost:
    
        if (r6 >= r1) goto L715;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03dc, code lost:
    
        r4[r6] = r5[r3];
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03e3, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x03e6, code lost:
    
        r23 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x03ea, code lost:
    
        r8 = r29;
        r13 = r0.ColorUtils(r51.getMessages_gKt(), r6, r3);
        r3 = r51.getWakelockPlusApiCompanion();
        r23 = r10;
        r9 = (int) (r13 & io.flutter.embedding.android.KeyboardMap.kValueMask);
        r10 = r1;
        r0 = (int) (r13 >> 32);
        r1 = r9 - r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x0406, code lost:
    
        if (r1 == 1) goto L207;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0408, code lost:
    
        r0 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:207:0x040a, code lost:
    
        r0 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x040c, code lost:
    
        r3.FlutterError(r6, r0);
        r0 = r51.getWakelockPlusApiCodec().ColorUtils(r6, r13);
        r3 = FlutterError(r5, r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x041c, code lost:
    
        if (r1 == 1) goto L211;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x041e, code lost:
    
        r13 = r51.getWakelockPlusApiCompanion().IsEnabledMessageCompanion(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0428, code lost:
    
        r13 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x042a, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x042c, code lost:
    
        if (r1 >= r9) goto L709;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x0430, code lost:
    
        if (r5[r1] == r3) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x0432, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0433, code lost:
    
        r21[r1].addFirst(r0);
        r8[r1] = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x043a, code lost:
    
        if (r13 != null) goto L220;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x043c, code lost:
    
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x043e, code lost:
    
        r14 = r13[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x0440, code lost:
    
        r5[r1] = (r3 + r0.getICustomTabsCallbackDefault()) + r14;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0464, code lost:
    
        if (r1 == false) goto L579;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0466, code lost:
    
        if (r31 == false) goto L580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0468, code lost:
    
        r0 = r51.getWakelockPlusApiCompanion();
        kotlin.collections.ArraysKt.fill$default(r0.IsEnabledMessage, 0, 0, 0, 6, (java.lang.Object) null);
        r0.ColorUtilsCompanion.clear();
        r0 = r51;
        r4 = r5;
        r3 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c9, code lost:
    
        r4 = IsEnabledMessage(r8);
        r7 = r8[r4];
        r10 = r9.length;
        r11 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d1, code lost:
    
        if (r11 >= r10) goto L597;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d3, code lost:
    
        r20 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00d9, code lost:
    
        if (r8[r11] == r8[r4]) goto L599;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00db, code lost:
    
        r3 = r9[r11];
        r12 = r9[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00df, code lost:
    
        if (r3 >= r12) goto L600;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e1, code lost:
    
        r9[r11] = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        r11 = r11 + 1;
        r3 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e9, code lost:
    
        r20 = r3;
        r3 = FlutterError(r0, r7, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00ef, code lost:
    
        if (r3 >= 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00f1, code lost:
    
        r7 = r13;
        r21 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f6, code lost:
    
        r10 = r0.ColorUtils(r51.getMessages_gKt(), r3, r4);
        r4 = r51.getWakelockPlusApiCompanion();
        r7 = r13;
        r12 = (int) (r10 & io.flutter.embedding.android.KeyboardMap.kValueMask);
        r21 = r14;
        r13 = (int) (r10 >> 32);
        r14 = r12 - r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0110, code lost:
    
        if (r14 == 1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0112, code lost:
    
        r13 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0114, code lost:
    
        r13 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        r4.FlutterError(r3, r13);
        r4 = r51.getWakelockPlusApiCodec().ColorUtils(r3, r10);
        r10 = FlutterError(r9, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x0e55, code lost:
    
        return new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult(r3, r4, 0.0f, r5.IsEnabledMessage(androidx.compose.ui.unit.Constraints.WakelockPlusApi(r51.getColorUtilsCompanion()), androidx.compose.ui.unit.Constraints.ToggleMessage(r51.getColorUtilsCompanion()), kotlin.collections.MapsKt.emptyMap(), androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$1.IsEnabledMessageCompanion), false, r51.getWakelockPlusApi(), false, r15, kotlin.collections.CollectionsKt.emptyList(), androidx.compose.ui.unit.IntSizeKt.FlutterError(androidx.compose.ui.unit.Constraints.WakelockPlusApi(r51.getColorUtilsCompanion()), androidx.compose.ui.unit.Constraints.ToggleMessage(r51.getColorUtilsCompanion())), -r51.getColorUtils(), r51.getToggleMessage() + r51.getFlutterError(), r51.getColorUtils(), r51.getFlutterError(), r51.getWakelockPlusApiCompanionExternalSyntheticLambda0(), null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0126, code lost:
    
        if (r14 == 1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0128, code lost:
    
        r19 = r51.getWakelockPlusApiCompanion().IsEnabledMessageCompanion(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0130, code lost:
    
        r13 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0132, code lost:
    
        if (r13 >= r12) goto L601;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0134, code lost:
    
        r8[r13] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0136, code lost:
    
        if (r19 != null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0138, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x013a, code lost:
    
        r11 = r19[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x013c, code lost:
    
        r14 = (r4.getICustomTabsCallbackDefault() + r10) + r11;
        r9[r13] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0149, code lost:
    
        if ((r51.getToggleMessage() + r14) > 0) goto L603;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x014b, code lost:
    
        r20 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x014d, code lost:
    
        r13 = r13 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0601  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult FlutterError(final androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext r51, int r52, int[] r53, int[] r54, boolean r55) {
        /*
            Method dump skipped, instruction units count: 3670
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt.FlutterError(androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureContext, int, int[], int[], boolean):androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResult");
    }

    private static final boolean FlutterError(int[] iArr, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr2, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (FlutterError(lazyStaggeredGridMeasureContext, iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (FlutterError(lazyStaggeredGridMeasureContext, iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int iColorUtilsCompanion = lazyStaggeredGridMeasureContext.getWakelockPlusApiCompanion().ColorUtilsCompanion(0);
        return (iColorUtilsCompanion == 0 || iColorUtilsCompanion == -1 || iColorUtilsCompanion == -2) ? false : true;
    }

    private static final int FlutterError(int[] iArr, long j) {
        int i = (int) (j & KeyboardMap.kValueMask);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    private static int IsEnabledMessageCompanion(int[] iArr, int i) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = iArr[i4];
            if (i + 1 <= i5 && i5 < i3) {
                i2 = i4;
                i3 = i5;
            }
        }
        return i2;
    }

    private static final int IsEnabledMessage(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    private static final int FlutterError(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int i2) {
        LazyStaggeredGridLaneInfo wakelockPlusApiCompanion = lazyStaggeredGridMeasureContext.getWakelockPlusApiCompanion();
        for (int i3 = i - 1; i3 >= 0; i3--) {
            int iColorUtilsCompanion = wakelockPlusApiCompanion.ColorUtilsCompanion(i3);
            if (iColorUtilsCompanion == i2 || iColorUtilsCompanion == -1 || iColorUtilsCompanion == -2) {
                return i3;
            }
        }
        return -1;
    }
}
