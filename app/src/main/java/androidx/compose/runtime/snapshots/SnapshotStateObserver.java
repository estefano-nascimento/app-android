package androidx.compose.runtime.snapshots;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.runtime.ActualJvm_jvmKt;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DerivedState;
import androidx.compose.runtime.DerivedStateObserver;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001.B&\u0012\u001d\u0010\u0006\u001a\u0019\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0001¢\u0006\u0004\b\t\u0010\u000bJ&\u0010\r\u001a\u00020\u00042\u0017\u0010\u0006\u001a\u0013\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\f0\u0002¢\u0006\u0004\b\r\u0010\bJ\u000f\u0010\u000e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0012\u001a\u00020\u0011\"\b\b\u0000\u0010\u0010*\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JA\u0010\t\u001a\u00020\u0004\"\b\b\u0000\u0010\u0010*\u00020\u00012\u0006\u0010\u0006\u001a\u00028\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\t\u0010\u0016R,\u0010\u001b\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0018\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00040\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001aR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\u0016\u0010\u0012\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010 R\u0016\u0010\t\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R+\u0010$\u001a\u0019\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R(\u0010&\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00010(j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'R\u0016\u0010*\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010\""}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "ColorUtilsCompanion", "()V", "(Ljava/lang/Object;)V", "", "FlutterError", "IsEnabledMessage", "()Z", "T", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "ColorUtils", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "p1", "p2", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Function2;", "", "Landroidx/compose/runtime/snapshots/Snapshot;", "Lkotlin/jvm/functions/Function2;", "IsEnabledMessageCompanion", "Landroidx/compose/runtime/snapshots/ObserverHandle;", "Landroidx/compose/runtime/snapshots/ObserverHandle;", "Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "", "J", "Messages_gKt", "Z", "Landroidx/compose/runtime/collection/MutableVector;", "ToggleMessage", "Landroidx/compose/runtime/collection/MutableVector;", "ToggleMessageCompanion", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/IsEnabledMessage;", "WakelockPlusApi", "Ljava/util/concurrent/atomic/AtomicReference;", "WakelockPlusApiCompanion", "WakelockPlusApiCompanionExternalSyntheticLambda1", "ObservedScopeMap"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SnapshotStateObserver {
    public static final int ColorUtils = 8;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public ObserverHandle IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private ObservedScopeMap FlutterError;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final Function1<Function0<Unit>, Unit> ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private boolean WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final AtomicReference<Object> ToggleMessageCompanion = new AtomicReference<>(null);

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public final Function2<Set<? extends Object>, Snapshot, Unit> IsEnabledMessageCompanion = new Function2<Set<? extends Object>, Snapshot, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$applyObserver$1
        @Override // kotlin.jvm.functions.Function2
        public final /* synthetic */ Unit invoke(Set<? extends Object> set, Snapshot snapshot) {
            ColorUtils(set, snapshot);
            return Unit.INSTANCE;
        }

        public final void ColorUtils(Set<? extends Object> set, Snapshot snapshot) {
            SnapshotStateObserver.ColorUtils(this.IsEnabledMessage, set);
            if (this.IsEnabledMessage.IsEnabledMessage()) {
                SnapshotStateObserver snapshotStateObserver = this.IsEnabledMessage;
                snapshotStateObserver.ToggleMessage.invoke(new Function0<Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$sendNotifications$1
                    @Override // kotlin.jvm.functions.Function0
                    public final /* synthetic */ Unit invoke() {
                        ColorUtilsCompanion();
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final void ColorUtilsCompanion() {
                        /*
                            r22 = this;
                            r1 = r22
                        L2:
                            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1
                            androidx.compose.runtime.collection.MutableVector r2 = androidx.compose.runtime.snapshots.SnapshotStateObserver.IsEnabledMessage(r0)
                            androidx.compose.runtime.snapshots.SnapshotStateObserver r3 = r1
                            monitor-enter(r2)
                            boolean r0 = androidx.compose.runtime.snapshots.SnapshotStateObserver.FlutterError(r3)     // Catch: java.lang.Throwable -> L9d
                            if (r0 != 0) goto L91
                            r0 = 1
                            androidx.compose.runtime.snapshots.SnapshotStateObserver.FlutterError(r3, r0)     // Catch: java.lang.Throwable -> L9d
                            androidx.compose.runtime.collection.MutableVector r0 = androidx.compose.runtime.snapshots.SnapshotStateObserver.IsEnabledMessage(r3)     // Catch: java.lang.Throwable -> L8b
                            int r5 = r0.ColorUtils     // Catch: java.lang.Throwable -> L8b
                            if (r5 <= 0) goto L86
                            T[] r0 = r0.IsEnabledMessage     // Catch: java.lang.Throwable -> L8b
                            r6 = 0
                        L20:
                            r7 = r0[r6]     // Catch: java.lang.Throwable -> L8b
                            androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap r7 = (androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap) r7     // Catch: java.lang.Throwable -> L8b
                            androidx.collection.MutableScatterSet<java.lang.Object> r8 = r7.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L8b
                            r9 = r8
                            androidx.collection.ScatterSet r9 = (androidx.collection.ScatterSet) r9     // Catch: java.lang.Throwable -> L8b
                            kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r7 = r7.WakelockPlusApi     // Catch: java.lang.Throwable -> L8b
                            java.lang.Object[] r10 = r9.IsEnabledMessage     // Catch: java.lang.Throwable -> L8b
                            long[] r9 = r9.ColorUtils     // Catch: java.lang.Throwable -> L8b
                            int r11 = r9.length     // Catch: java.lang.Throwable -> L8b
                            int r11 = r11 + (-2)
                            if (r11 < 0) goto L78
                            r12 = 0
                        L35:
                            r13 = r9[r12]     // Catch: java.lang.Throwable -> L8b
                            r16 = r5
                            long r4 = ~r13     // Catch: java.lang.Throwable -> L8b
                            r17 = 7
                            long r4 = r4 << r17
                            long r4 = r4 & r13
                            r17 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                            long r4 = r4 & r17
                            int r4 = (r4 > r17 ? 1 : (r4 == r17 ? 0 : -1))
                            if (r4 == 0) goto L71
                            int r4 = r12 - r11
                            int r4 = ~r4     // Catch: java.lang.Throwable -> L8b
                            int r4 = r4 >>> 31
                            r5 = 8
                            int r4 = 8 - r4
                            r15 = 0
                        L54:
                            if (r15 >= r4) goto L6f
                            r18 = 255(0xff, double:1.26E-321)
                            long r18 = r13 & r18
                            r20 = 128(0x80, double:6.3E-322)
                            int r18 = (r18 > r20 ? 1 : (r18 == r20 ? 0 : -1))
                            if (r18 >= 0) goto L6b
                            int r18 = r12 << 3
                            int r18 = r18 + r15
                            r5 = r10[r18]     // Catch: java.lang.Throwable -> L8b
                            r7.invoke(r5)     // Catch: java.lang.Throwable -> L8b
                            r5 = 8
                        L6b:
                            long r13 = r13 >> r5
                            int r15 = r15 + 1
                            goto L54
                        L6f:
                            if (r4 != r5) goto L7a
                        L71:
                            if (r12 == r11) goto L7a
                            int r12 = r12 + 1
                            r5 = r16
                            goto L35
                        L78:
                            r16 = r5
                        L7a:
                            r8.FlutterError()     // Catch: java.lang.Throwable -> L8b
                            int r6 = r6 + 1
                            r4 = r16
                            if (r6 < r4) goto L84
                            goto L86
                        L84:
                            r5 = r4
                            goto L20
                        L86:
                            r4 = 0
                            androidx.compose.runtime.snapshots.SnapshotStateObserver.FlutterError(r3, r4)     // Catch: java.lang.Throwable -> L9d
                            goto L91
                        L8b:
                            r0 = move-exception
                            r4 = 0
                            androidx.compose.runtime.snapshots.SnapshotStateObserver.FlutterError(r3, r4)     // Catch: java.lang.Throwable -> L9d
                            throw r0     // Catch: java.lang.Throwable -> L9d
                        L91:
                            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9d
                            monitor-exit(r2)
                            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r1
                            boolean r0 = androidx.compose.runtime.snapshots.SnapshotStateObserver.ColorUtils(r0)
                            if (r0 != 0) goto L2
                            return
                        L9d:
                            r0 = move-exception
                            monitor-exit(r2)
                            throw r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver$sendNotifications$1.ColorUtilsCompanion():void");
                    }

                    {
                        super(0);
                    }
                });
            }
        }

        {
            super(2);
        }
    };
    private final Function1<Object, Unit> WakelockPlusApiCompanion = new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$readObserver$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Object obj) {
            IsEnabledMessage(obj);
            return Unit.INSTANCE;
        }

        public final void IsEnabledMessage(Object obj) {
            if (this.ColorUtilsCompanion.ColorUtilsCompanion) {
                return;
            }
            MutableVector mutableVector = this.ColorUtilsCompanion.Messages_gKt;
            SnapshotStateObserver snapshotStateObserver = this.ColorUtilsCompanion;
            synchronized (mutableVector) {
                SnapshotStateObserver.ObservedScopeMap observedScopeMap = snapshotStateObserver.FlutterError;
                Intrinsics.checkNotNull(observedScopeMap);
                Object obj2 = observedScopeMap.ColorUtils;
                Intrinsics.checkNotNull(obj2);
                int i = observedScopeMap.FlutterError;
                MutableObjectIntMap<Object> mutableObjectIntMap = observedScopeMap.ColorUtilsCompanion;
                if (mutableObjectIntMap == null) {
                    mutableObjectIntMap = new MutableObjectIntMap<>(0, 1, null);
                    observedScopeMap.ColorUtilsCompanion = mutableObjectIntMap;
                    observedScopeMap.Messages_gKt.ColorUtilsCompanion(obj2, mutableObjectIntMap);
                    Unit unit = Unit.INSTANCE;
                }
                observedScopeMap.IsEnabledMessageCompanion(obj, i, obj2, mutableObjectIntMap);
                Unit unit2 = Unit.INSTANCE;
            }
        }

        {
            super(1);
        }
    };

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final MutableVector<ObservedScopeMap> Messages_gKt = new MutableVector<>(new ObservedScopeMap[16]);

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private long ColorUtils = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public SnapshotStateObserver(Function1<? super Function0<Unit>, Unit> function1) {
        this.ToggleMessage = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ void ColorUtils(SnapshotStateObserver snapshotStateObserver, Set set) {
        Object obj;
        List listPlus;
        do {
            obj = snapshotStateObserver.ToggleMessageCompanion.get();
            if (obj == null) {
                listPlus = set;
            } else if (obj instanceof Set) {
                listPlus = CollectionsKt.listOf((Object[]) new Set[]{obj, set});
            } else {
                if (!(obj instanceof List)) {
                    ComposerKt.IsEnabledMessage("Unexpected notification");
                    throw new KotlinNothingValueException();
                }
                listPlus = CollectionsKt.plus((Collection) obj, (Iterable) CollectionsKt.listOf(set));
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(snapshotStateObserver.ToggleMessageCompanion, obj, listPlus));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:542:0x02eb A[PHI: r23
      0x02eb: PHI (r23v32 boolean) = (r23v31 boolean), (r23v33 boolean) binds: [B:532:0x02c0, B:541:0x02e9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x0321 A[Catch: all -> 0x0766, TryCatch #0 {all -> 0x0766, blocks: (B:568:0x0372, B:476:0x0121, B:478:0x0138, B:479:0x013c, B:481:0x0150, B:483:0x015a, B:485:0x015e, B:488:0x0170, B:490:0x0180, B:492:0x018c, B:494:0x0192, B:496:0x01a6, B:503:0x01b9, B:510:0x01f7, B:504:0x01c2, B:506:0x01d7, B:516:0x0233, B:547:0x0315, B:549:0x0321, B:551:0x0325, B:554:0x0333, B:556:0x033f, B:558:0x034b, B:560:0x0351, B:562:0x0360, B:566:0x036a, B:567:0x036d, B:519:0x0262, B:521:0x0288, B:522:0x028c, B:524:0x029a, B:526:0x02a4, B:528:0x02a8, B:531:0x02b6, B:533:0x02c2, B:535:0x02ce, B:537:0x02d4, B:539:0x02e3, B:543:0x02ed, B:544:0x02f0, B:545:0x02f6, B:686:0x0634, B:688:0x063a, B:690:0x0640, B:691:0x0643, B:693:0x065d, B:695:0x0661, B:698:0x066f, B:700:0x067b, B:702:0x0687, B:704:0x068d, B:706:0x069b, B:708:0x06bb, B:710:0x06c7, B:716:0x06ef, B:724:0x0728, B:729:0x0736, B:735:0x0746, B:740:0x075e, B:717:0x06fc, B:719:0x070a, B:721:0x071b, B:570:0x039d, B:571:0x03b9, B:573:0x03bf, B:575:0x03c7, B:579:0x03e4, B:581:0x03ee, B:583:0x03f8, B:585:0x03fc, B:588:0x040a, B:590:0x0418, B:592:0x0424, B:594:0x042a, B:596:0x0445, B:597:0x0449, B:599:0x045d, B:601:0x0467, B:603:0x046b, B:606:0x047d, B:608:0x048d, B:610:0x0499, B:612:0x049f, B:614:0x04b1, B:621:0x04c4, B:628:0x04f9, B:622:0x04cd, B:624:0x04dd, B:634:0x0532, B:664:0x05d5, B:666:0x05df, B:668:0x05e3, B:671:0x05f1, B:673:0x05fd, B:675:0x060a, B:677:0x0610, B:678:0x0619, B:682:0x0626, B:683:0x0629, B:637:0x054c, B:639:0x055f, B:640:0x0563, B:642:0x0571, B:644:0x057b, B:646:0x057f, B:649:0x058d, B:651:0x0599, B:653:0x05a6, B:655:0x05ac, B:656:0x05b5, B:660:0x05c2, B:661:0x05c5, B:662:0x05ca), top: B:756:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:565:0x0368 A[PHI: r23
      0x0368: PHI (r23v26 boolean) = (r23v25 boolean), (r23v27 boolean) binds: [B:555:0x033d, B:564:0x0366] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:659:0x05c0 A[PHI: r3
      0x05c0: PHI (r3v16 boolean) = (r3v15 boolean), (r3v19 boolean) binds: [B:650:0x0597, B:658:0x05be] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:666:0x05df A[Catch: all -> 0x0766, TryCatch #0 {all -> 0x0766, blocks: (B:568:0x0372, B:476:0x0121, B:478:0x0138, B:479:0x013c, B:481:0x0150, B:483:0x015a, B:485:0x015e, B:488:0x0170, B:490:0x0180, B:492:0x018c, B:494:0x0192, B:496:0x01a6, B:503:0x01b9, B:510:0x01f7, B:504:0x01c2, B:506:0x01d7, B:516:0x0233, B:547:0x0315, B:549:0x0321, B:551:0x0325, B:554:0x0333, B:556:0x033f, B:558:0x034b, B:560:0x0351, B:562:0x0360, B:566:0x036a, B:567:0x036d, B:519:0x0262, B:521:0x0288, B:522:0x028c, B:524:0x029a, B:526:0x02a4, B:528:0x02a8, B:531:0x02b6, B:533:0x02c2, B:535:0x02ce, B:537:0x02d4, B:539:0x02e3, B:543:0x02ed, B:544:0x02f0, B:545:0x02f6, B:686:0x0634, B:688:0x063a, B:690:0x0640, B:691:0x0643, B:693:0x065d, B:695:0x0661, B:698:0x066f, B:700:0x067b, B:702:0x0687, B:704:0x068d, B:706:0x069b, B:708:0x06bb, B:710:0x06c7, B:716:0x06ef, B:724:0x0728, B:729:0x0736, B:735:0x0746, B:740:0x075e, B:717:0x06fc, B:719:0x070a, B:721:0x071b, B:570:0x039d, B:571:0x03b9, B:573:0x03bf, B:575:0x03c7, B:579:0x03e4, B:581:0x03ee, B:583:0x03f8, B:585:0x03fc, B:588:0x040a, B:590:0x0418, B:592:0x0424, B:594:0x042a, B:596:0x0445, B:597:0x0449, B:599:0x045d, B:601:0x0467, B:603:0x046b, B:606:0x047d, B:608:0x048d, B:610:0x0499, B:612:0x049f, B:614:0x04b1, B:621:0x04c4, B:628:0x04f9, B:622:0x04cd, B:624:0x04dd, B:634:0x0532, B:664:0x05d5, B:666:0x05df, B:668:0x05e3, B:671:0x05f1, B:673:0x05fd, B:675:0x060a, B:677:0x0610, B:678:0x0619, B:682:0x0626, B:683:0x0629, B:637:0x054c, B:639:0x055f, B:640:0x0563, B:642:0x0571, B:644:0x057b, B:646:0x057f, B:649:0x058d, B:651:0x0599, B:653:0x05a6, B:655:0x05ac, B:656:0x05b5, B:660:0x05c2, B:661:0x05c5, B:662:0x05ca), top: B:756:0x0121 }] */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0624 A[EDGE_INSN: B:681:0x0624->B:810:0x062d BREAK  A[LOOP:19: B:671:0x05f1->B:682:0x0626], PHI: r3
      0x0624: PHI (r3v9 boolean) = (r3v8 boolean), (r3v12 boolean) binds: [B:672:0x05fb, B:680:0x0622] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:722:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:727:0x072f A[LOOP:11: B:691:0x0643->B:727:0x072f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:763:0x076d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:766:0x0051 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:774:0x0372 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:798:0x072e A[EDGE_INSN: B:798:0x072e->B:726:0x072e BREAK  A[LOOP:11: B:691:0x0643->B:727:0x072f], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:807:0x062d A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r29v0 */
    /* JADX WARN: Type inference failed for: r29v1 */
    /* JADX WARN: Type inference failed for: r29v2 */
    /* JADX WARN: Type inference failed for: r29v3 */
    /* JADX WARN: Type inference failed for: r29v4 */
    /* JADX WARN: Type inference failed for: r29v5 */
    /* JADX WARN: Type inference failed for: r29v6 */
    /* JADX WARN: Type inference failed for: r29v7 */
    /* JADX WARN: Type inference failed for: r29v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean IsEnabledMessage() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1920
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.IsEnabledMessage():boolean");
    }

    public final <T> void ColorUtilsCompanion(T p0, Function1<? super T, Unit> p1, Function0<Unit> p2) {
        ObservedScopeMap observedScopeMapColorUtils;
        synchronized (this.Messages_gKt) {
            observedScopeMapColorUtils = ColorUtils(p1);
        }
        boolean z = this.ColorUtilsCompanion;
        ObservedScopeMap observedScopeMap = this.FlutterError;
        long j = this.ColorUtils;
        if (j != -1 && j != ActualJvm_jvmKt.IsEnabledMessageCompanion()) {
            StringBuilder sb = new StringBuilder("Detected multithreaded access to SnapshotStateObserver: previousThreadId=");
            sb.append(j);
            sb.append("), currentThread={id=");
            sb.append(ActualJvm_jvmKt.IsEnabledMessageCompanion());
            sb.append(", name=");
            sb.append(ActualJvm_jvmKt.IsEnabledMessage());
            sb.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        try {
            this.ColorUtilsCompanion = false;
            this.FlutterError = observedScopeMapColorUtils;
            this.ColorUtils = Thread.currentThread().getId();
            observedScopeMapColorUtils.IsEnabledMessageCompanion(p0, this.WakelockPlusApiCompanion, p2);
        } finally {
            this.FlutterError = observedScopeMap;
            this.ColorUtilsCompanion = z;
            this.ColorUtils = j;
        }
    }

    @Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\nJ7\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\r¢\u0006\u0004\b\t\u0010\u000fJ5\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0011H\u0002¢\u0006\u0004\b\t\u0010\u0013J\u001f\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u0014\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u001e\u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0016\u0010\t\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0019R\u0011\u0010!\u001a\u00020\u001e8\u0006¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010#R#\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00030\u00028\u0007¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0014\u0010'R<\u0010%\u001a*\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u00010)j\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u0001`*8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b$\u0010+R&\u0010.\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00110,8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b(\u0010-R\u001e\u0010\u001f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001b0/8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b.\u00100R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u001a8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001c"}, d2 = {"Landroidx/compose/runtime/snapshots/SnapshotStateObserver$ObservedScopeMap;", "", "Lkotlin/Function1;", "", "p0", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "IsEnabledMessage", "()V", "IsEnabledMessageCompanion", "(Ljava/lang/Object;)V", "ColorUtilsCompanion", "p1", "Lkotlin/Function0;", "p2", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "", "Landroidx/collection/MutableObjectIntMap;", "p3", "(Ljava/lang/Object;ILjava/lang/Object;Landroidx/collection/MutableObjectIntMap;)V", "FlutterError", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Ljava/lang/Object;", "ColorUtils", "Landroidx/collection/MutableObjectIntMap;", "I", "Landroidx/compose/runtime/collection/ScopeMap;", "Landroidx/compose/runtime/DerivedState;", "Landroidx/compose/runtime/collection/ScopeMap;", "WakelockPlusApiCodec", "Landroidx/compose/runtime/DerivedStateObserver;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/runtime/DerivedStateObserver;", "WakelockPlusApiCompanion", "Landroidx/collection/MutableScatterSet;", "Landroidx/collection/MutableScatterSet;", "ToggleMessageCompanion", "ToggleMessage", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "WakelockPlusApi", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "Ljava/util/HashMap;", "Landroidx/collection/MutableScatterMap;", "Landroidx/collection/MutableScatterMap;", "Messages_gKt", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class ObservedScopeMap {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        Object ColorUtils;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        MutableObjectIntMap<Object> ColorUtilsCompanion;

        /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
        final Function1<Object, Unit> WakelockPlusApi;

        /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
        private int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        int FlutterError = -1;

        /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
        final ScopeMap<Object> WakelockPlusApiCodec = new ScopeMap<>();

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
        final MutableScatterMap<Object, MutableObjectIntMap<Object>> Messages_gKt = new MutableScatterMap<>(0, 1, null);

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        final MutableScatterSet<Object> ToggleMessageCompanion = new MutableScatterSet<>(0, 1, null);

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        final MutableVector<DerivedState<?>> WakelockPlusApiCompanionExternalSyntheticLambda1 = new MutableVector<>(new DerivedState[16]);

        /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
        private final DerivedStateObserver WakelockPlusApiCompanion = new DerivedStateObserver() { // from class: androidx.compose.runtime.snapshots.SnapshotStateObserver$ObservedScopeMap$derivedStateObserver$1
            @Override // androidx.compose.runtime.DerivedStateObserver
            public final void FlutterError() {
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion++;
            }

            @Override // androidx.compose.runtime.DerivedStateObserver
            public final void IsEnabledMessageCompanion() {
                SnapshotStateObserver.ObservedScopeMap observedScopeMap = this.IsEnabledMessageCompanion;
                observedScopeMap.IsEnabledMessageCompanion--;
            }
        };

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        final ScopeMap<DerivedState<?>> IsEnabledMessage = new ScopeMap<>();

        /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
        final HashMap<DerivedState<?>, Object> ToggleMessage = new HashMap<>();

        public ObservedScopeMap(Function1<Object, Unit> function1) {
            this.WakelockPlusApi = function1;
        }

        /* JADX WARN: Removed duplicated region for block: B:66:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0095  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        final void IsEnabledMessageCompanion(java.lang.Object r21, int r22, java.lang.Object r23, androidx.collection.MutableObjectIntMap<java.lang.Object> r24) {
            /*
                r20 = this;
                r0 = r20
                r1 = r21
                r2 = r22
                int r3 = r0.IsEnabledMessageCompanion
                if (r3 <= 0) goto Lb
                return
            Lb:
                r3 = -1
                r4 = r24
                int r4 = r4.FlutterError(r1, r2, r3)
                boolean r5 = r1 instanceof androidx.compose.runtime.DerivedState
                r6 = 2
                if (r5 == 0) goto L95
                if (r4 == r2) goto L95
                r2 = r1
                androidx.compose.runtime.DerivedState r2 = (androidx.compose.runtime.DerivedState) r2
                androidx.compose.runtime.DerivedState$Record r2 = r2.ColorUtilsCompanion()
                java.util.HashMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r5 = r0.ToggleMessage
                java.util.Map r5 = (java.util.Map) r5
                java.lang.Object r7 = r2.FlutterError()
                r5.put(r1, r7)
                androidx.collection.ObjectIntMap r2 = r2.IsEnabledMessageCompanion()
                androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> r5 = r0.IsEnabledMessage
                r5.ColorUtilsCompanion(r1)
                java.lang.Object[] r7 = r2.ColorUtilsCompanion
                long[] r2 = r2.IsEnabledMessageCompanion
                int r8 = r2.length
                int r8 = r8 - r6
                if (r8 < 0) goto L95
                r10 = 0
            L3d:
                r11 = r2[r10]
                long r13 = ~r11
                r15 = 7
                long r13 = r13 << r15
                long r13 = r13 & r11
                r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r13 = r13 & r15
                int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
                if (r13 == 0) goto L8d
                int r13 = r10 - r8
                int r13 = ~r13
                int r13 = r13 >>> 31
                r14 = 8
                int r13 = 8 - r13
                r15 = 0
            L57:
                if (r15 >= r13) goto L8a
                r16 = 255(0xff, double:1.26E-321)
                long r16 = r11 & r16
                r18 = 128(0x80, double:6.3E-322)
                int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
                if (r16 >= 0) goto L83
                int r16 = r10 << 3
                int r16 = r16 + r15
                r16 = r7[r16]
                r9 = r16
                androidx.compose.runtime.snapshots.StateObject r9 = (androidx.compose.runtime.snapshots.StateObject) r9
                boolean r3 = r9 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r3 == 0) goto L7d
                r3 = r9
                androidx.compose.runtime.snapshots.StateObjectImpl r3 = (androidx.compose.runtime.snapshots.StateObjectImpl) r3
                androidx.compose.runtime.snapshots.ReaderKind$Companion r17 = androidx.compose.runtime.snapshots.ReaderKind.INSTANCE
                int r14 = androidx.compose.runtime.snapshots.ReaderKind.ColorUtilsCompanion(r6)
                r3.ColorUtilsCompanion(r14)
            L7d:
                r5.ColorUtilsCompanion(r9, r1)
                r3 = 8
                goto L84
            L83:
                r3 = r14
            L84:
                long r11 = r11 >> r3
                int r15 = r15 + 1
                r14 = r3
                r3 = -1
                goto L57
            L8a:
                r3 = r14
                if (r13 != r3) goto L93
            L8d:
                if (r10 == r8) goto L93
                int r10 = r10 + 1
                r3 = -1
                goto L3d
            L93:
                r2 = -1
                goto L96
            L95:
                r2 = r3
            L96:
                if (r4 != r2) goto Laf
                boolean r2 = r1 instanceof androidx.compose.runtime.snapshots.StateObjectImpl
                if (r2 == 0) goto La8
                r2 = r1
                androidx.compose.runtime.snapshots.StateObjectImpl r2 = (androidx.compose.runtime.snapshots.StateObjectImpl) r2
                androidx.compose.runtime.snapshots.ReaderKind$Companion r3 = androidx.compose.runtime.snapshots.ReaderKind.INSTANCE
                int r3 = androidx.compose.runtime.snapshots.ReaderKind.ColorUtilsCompanion(r6)
                r2.ColorUtilsCompanion(r3)
            La8:
                androidx.compose.runtime.collection.ScopeMap<java.lang.Object> r2 = r0.WakelockPlusApiCodec
                r3 = r23
                r2.ColorUtilsCompanion(r1, r3)
            Laf:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.ObservedScopeMap.IsEnabledMessageCompanion(java.lang.Object, int, java.lang.Object, androidx.collection.MutableObjectIntMap):void");
        }

        public final void IsEnabledMessageCompanion(Object p0, Function1<Object, Unit> p1, Function0<Unit> p2) {
            Object obj = this.ColorUtils;
            MutableObjectIntMap<Object> mutableObjectIntMap = this.ColorUtilsCompanion;
            int i = this.FlutterError;
            this.ColorUtils = p0;
            this.ColorUtilsCompanion = this.Messages_gKt.IsEnabledMessageCompanion(p0);
            if (this.FlutterError == -1) {
                this.FlutterError = SnapshotKt.WakelockPlusApiCompanioncodec2().getColorUtilsCompanion();
            }
            DerivedStateObserver derivedStateObserver = this.WakelockPlusApiCompanion;
            MutableVector<DerivedStateObserver> mutableVectorColorUtilsCompanion = SnapshotStateKt.ColorUtilsCompanion();
            try {
                mutableVectorColorUtilsCompanion.FlutterError(derivedStateObserver);
                Snapshot.Companion companion = Snapshot.INSTANCE;
                Snapshot.Companion.FlutterError(p1, p2);
                mutableVectorColorUtilsCompanion.IsEnabledMessage(mutableVectorColorUtilsCompanion.ColorUtils - 1);
                Object obj2 = this.ColorUtils;
                Intrinsics.checkNotNull(obj2);
                IsEnabledMessageCompanion(obj2);
                this.ColorUtils = obj;
                this.ColorUtilsCompanion = mutableObjectIntMap;
                this.FlutterError = i;
            } catch (Throwable th) {
                mutableVectorColorUtilsCompanion.IsEnabledMessage(mutableVectorColorUtilsCompanion.ColorUtils - 1);
                throw th;
            }
        }

        public final void ColorUtilsCompanion(Object p0) {
            MutableObjectIntMap<Object> mutableObjectIntMapColorUtils = this.Messages_gKt.ColorUtils(p0);
            if (mutableObjectIntMapColorUtils == null) {
                return;
            }
            MutableObjectIntMap<Object> mutableObjectIntMap = mutableObjectIntMapColorUtils;
            Object[] objArr = mutableObjectIntMap.ColorUtilsCompanion;
            int[] iArr = mutableObjectIntMap.IsEnabledMessage;
            long[] jArr = mutableObjectIntMap.IsEnabledMessageCompanion;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            int i5 = iArr[i4];
                            FlutterError(p0, obj);
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        return;
                    }
                }
                if (i == length) {
                    return;
                } else {
                    i++;
                }
            }
        }

        final void FlutterError(Object p0, Object p1) {
            this.WakelockPlusApiCodec.FlutterError(p1, p0);
            if (!(p1 instanceof DerivedState) || this.WakelockPlusApiCodec.IsEnabledMessageCompanion.FlutterError(p1)) {
                return;
            }
            this.IsEnabledMessage.ColorUtilsCompanion(p1);
            this.ToggleMessage.remove(p1);
        }

        public final void IsEnabledMessage() {
            this.WakelockPlusApiCodec.IsEnabledMessageCompanion.ColorUtils();
            this.Messages_gKt.ColorUtils();
            this.IsEnabledMessage.IsEnabledMessageCompanion.ColorUtils();
            this.ToggleMessage.clear();
        }

        private final void IsEnabledMessageCompanion(Object p0) {
            int i = this.FlutterError;
            MutableObjectIntMap<Object> mutableObjectIntMap = this.ColorUtilsCompanion;
            if (mutableObjectIntMap == null) {
                return;
            }
            long[] jArr = mutableObjectIntMap.IsEnabledMessageCompanion;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i2 << 3) + i4;
                            Object obj = mutableObjectIntMap.ColorUtilsCompanion[i5];
                            boolean z = mutableObjectIntMap.IsEnabledMessage[i5] != i;
                            if (z) {
                                FlutterError(p0, obj);
                            }
                            if (z) {
                                mutableObjectIntMap.ColorUtilsCompanion(i5);
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        return;
                    }
                }
                if (i2 == length) {
                    return;
                } else {
                    i2++;
                }
            }
        }

        public final Function1<Object, Unit> FlutterError() {
            return this.WakelockPlusApi;
        }
    }

    public final void ColorUtilsCompanion(Object p0) {
        synchronized (this.Messages_gKt) {
            MutableVector<ObservedScopeMap> mutableVector = this.Messages_gKt;
            int i = mutableVector.ColorUtils;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                ObservedScopeMap observedScopeMap = mutableVector.IsEnabledMessage[i3];
                observedScopeMap.ColorUtilsCompanion(p0);
                if (!(observedScopeMap.Messages_gKt.ColorUtils != 0)) {
                    i2++;
                } else if (i2 > 0) {
                    mutableVector.IsEnabledMessage[i3 - i2] = mutableVector.IsEnabledMessage[i3];
                }
            }
            int i4 = i - i2;
            ArraysKt.fill(mutableVector.IsEnabledMessage, (Object) null, i4, i);
            mutableVector.ColorUtils = i4;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x00dd A[Catch: all -> 0x0187, TryCatch #0 {, blocks: (B:87:0x0005, B:89:0x000d, B:92:0x0020, B:94:0x0033, B:96:0x003f, B:98:0x0049, B:100:0x0069, B:103:0x0081, B:105:0x008f, B:107:0x009b, B:109:0x00a1, B:111:0x00b1, B:117:0x00c4, B:120:0x00d7, B:122:0x00dd, B:125:0x00f4, B:131:0x012e, B:133:0x0146, B:137:0x0150, B:139:0x0153, B:144:0x016b, B:141:0x015a, B:145:0x0173), top: B:151:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(kotlin.jvm.functions.Function1<java.lang.Object, java.lang.Boolean> r37) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.SnapshotStateObserver.FlutterError(kotlin.jvm.functions.Function1):void");
    }

    public final void ColorUtilsCompanion() {
        synchronized (this.Messages_gKt) {
            MutableVector<ObservedScopeMap> mutableVector = this.Messages_gKt;
            int i = mutableVector.ColorUtils;
            if (i > 0) {
                ObservedScopeMap[] observedScopeMapArr = mutableVector.IsEnabledMessage;
                int i2 = 0;
                do {
                    observedScopeMapArr[i2].IsEnabledMessage();
                    i2++;
                } while (i2 < i);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private final <T> ObservedScopeMap ColorUtils(Function1<? super T, Unit> p0) {
        ObservedScopeMap observedScopeMap;
        MutableVector<ObservedScopeMap> mutableVector = this.Messages_gKt;
        int i = mutableVector.ColorUtils;
        if (i > 0) {
            ObservedScopeMap[] observedScopeMapArr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            do {
                observedScopeMap = observedScopeMapArr[i2];
                if (observedScopeMap.FlutterError() == p0) {
                    break;
                }
                i2++;
            } while (i2 < i);
            observedScopeMap = null;
        } else {
            observedScopeMap = null;
        }
        ObservedScopeMap observedScopeMap2 = observedScopeMap;
        if (observedScopeMap2 != null) {
            return observedScopeMap2;
        }
        Intrinsics.checkNotNull(p0, "");
        ObservedScopeMap observedScopeMap3 = new ObservedScopeMap((Function1) TypeIntrinsics.beforeCheckcastToFunctionOfArity(p0, 1));
        this.Messages_gKt.FlutterError(observedScopeMap3);
        return observedScopeMap3;
    }
}
