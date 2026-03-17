package androidx.compose.runtime;

import androidx.camera.view.PreviewView$1$$ExternalSyntheticBackportWithForwarding0;
import androidx.collection.MutableObjectIntMap;
import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.collection.ObjectIntMap;
import androidx.compose.runtime.changelist.ChangeList;
import androidx.compose.runtime.changelist.ComposerChangeListWriter;
import androidx.compose.runtime.changelist.Operation;
import androidx.compose.runtime.changelist.Operations;
import androidx.compose.runtime.collection.IdentityArrayMap;
import androidx.compose.runtime.collection.IdentityArrayMap$asMap$1;
import androidx.compose.runtime.collection.IdentityArraySet;
import androidx.compose.runtime.collection.IntMap;
import androidx.compose.runtime.collection.ScopeMap;
import androidx.compose.runtime.internal.IntRef;
import androidx.compose.runtime.snapshots.ReaderKind;
import androidx.compose.runtime.snapshots.StateObject;
import androidx.compose.runtime.snapshots.StateObjectImpl;
import androidx.compose.runtime.tooling.CompositionObserver;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001dB'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0013\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0015\u0010\u0017J\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u000fJ\"\u0010\u001c\u001a\u00020\r2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\u0002\b\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u0015\u001a\u00020\r2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\u0002\b\u001bH\u0002¢\u0006\u0004\b\u0015\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u000fJ5\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020 2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0016¢\u0006\u0004\b\u001c\u0010!J\u000f\u0010\"\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020#H\u0016¢\u0006\u0004\b\u0013\u0010$J\u000f\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010\u000fJ\u000f\u0010&\u001a\u00020\rH\u0002¢\u0006\u0004\b&\u0010\u000fJ+\u0010\u0015\u001a\u00020\r2\u001a\u0010\u0006\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020)\u0012\u0006\u0012\u0004\u0018\u00010)0(0'H\u0016¢\u0006\u0004\b\u0015\u0010*J!\u0010\"\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020+2\b\u0010\b\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\"\u0010-J\u000f\u0010.\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010\u000fJ)\u0010\u0015\u001a\u00020,2\u0006\u0010\u0006\u001a\u00020+2\u0006\u0010\b\u001a\u00020/2\b\u0010\n\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0015\u00100J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b3\u00104J\u001d\u0010\u0015\u001a\u00020\u00122\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0015\u00105J\u001d\u0010\u0013\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\r0\u001aH\u0016¢\u0006\u0004\b\u0013\u00106J\u000f\u00107\u001a\u00020\u0012H\u0016¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020+H\u0016¢\u0006\u0004\b9\u0010\u000fJ\u001d\u0010:\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010\"\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u00101J\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001c\u00101J\"\u0010\u0013\u001a\u00020\r2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\u0002\b\u001bH\u0016¢\u0006\u0004\b\u0013\u0010\u001dJ\"\u0010\"\u001a\u00020\r2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\u0002\b\u001bH\u0016¢\u0006\u0004\b\"\u0010\u001dJK\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020+\u0018\u00010<j\n\u0012\u0004\u0012\u00020+\u0018\u0001`=*\u0016\u0012\u0004\u0012\u00020+\u0018\u00010<j\n\u0012\u0004\u0012\u00020+\u0018\u0001`=2\u0006\u0010\u0006\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\"\u0010>R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010?R$\u0010\"\u001a\u0012\u0012\u0004\u0012\u00020@0<j\b\u0012\u0004\u0012\u00020@`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010:\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010CR\u0014\u0010\u0013\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER!\u0010\u001c\u001a\r\u0012\u0004\u0012\u00020\r0\u001a¢\u0006\u0002\b\u001b8\u0006@\u0006X\u0086\f¢\u0006\u0006\n\u0004\b\u001c\u0010FR\u0014\u0010A\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010HR$\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020+0<j\b\u0012\u0004\u0012\u00020+`=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010BR\u001e\u0010D\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010KR\u0016\u0010.\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010LR\u0014\u0010\u0018\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u00108R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b%\u0010MR\u0016\u0010%\u001a\u00020 8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b7\u0010NR*\u00107\u001a\u0016\u0012\u0004\u0012\u00020+\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010P0O8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010QR\u0014\u0010\u0019\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u00108R\u0014\u00109\u001a\u00020\u00128WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00108R\u0014\u0010&\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b3\u0010LR\u0014\u00103\u001a\u00020\u00168\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bR\u0010ER\u0014\u0010S\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020+0I8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010KR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020+0I8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\bU\u0010KR\u001a\u0010Y\u001a\u00020V8\u0001X\u0081\u0004¢\u0006\f\n\u0004\b&\u0010W\u001a\u0004\bA\u0010XR\u0014\u0010[\u001a\u00020\u00058\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\"\u0010ZR\u0016\u0010\\\u001a\u00020\u00128\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b.\u0010LR(\u0010a\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00110]j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0011`^8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\u0014\u0010_\u001a\u00020b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\ba\u0010c"}, d2 = {"Landroidx/compose/runtime/CompositionImpl;", "Landroidx/compose/runtime/ControlledComposition;", "Landroidx/compose/runtime/ReusableComposition;", "Landroidx/compose/runtime/RecomposeScopeOwner;", "Landroidx/compose/runtime/CompositionServices;", "Landroidx/compose/runtime/CompositionContext;", "p0", "Landroidx/compose/runtime/Applier;", "p1", "Lkotlin/coroutines/CoroutineContext;", "p2", "<init>", "(Landroidx/compose/runtime/CompositionContext;Landroidx/compose/runtime/Applier;Lkotlin/coroutines/CoroutineContext;)V", "", "WakelockPlusApiCompanionExternalSyntheticLambda0", "()V", "", "", "", "IsEnabledMessage", "(Ljava/util/Set;Z)V", "ColorUtils", "Landroidx/compose/runtime/changelist/ChangeList;", "(Landroidx/compose/runtime/changelist/ChangeList;)V", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "IsEnabledMessageCompanion", "(Lkotlin/jvm/functions/Function2;)V", "Messages_gKt", CoreConstants.Wrapper.Type.REACT_NATIVE, "", "(Landroidx/compose/runtime/ControlledComposition;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "FlutterError", "Landroidx/compose/runtime/MovableContentState;", "(Landroidx/compose/runtime/MovableContentState;)V", "WakelockPlusApiCompanioncodec2", "CoroutineDebuggingKt", "", "Lkotlin/Pair;", "Landroidx/compose/runtime/MovableContentStateReference;", "(Ljava/util/List;)V", "Landroidx/compose/runtime/RecomposeScopeImpl;", "Landroidx/compose/runtime/InvalidationResult;", "(Landroidx/compose/runtime/RecomposeScopeImpl;Ljava/lang/Object;)Landroidx/compose/runtime/InvalidationResult;", "WakelockPlusApiCompanion", "Landroidx/compose/runtime/Anchor;", "(Landroidx/compose/runtime/RecomposeScopeImpl;Landroidx/compose/runtime/Anchor;Ljava/lang/Object;)Landroidx/compose/runtime/InvalidationResult;", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/tooling/CompositionObserver;", "ICustomTabsCallbackDefault", "()Landroidx/compose/runtime/tooling/CompositionObserver;", "(Ljava/util/Set;)Z", "(Lkotlin/jvm/functions/Function0;)V", "WakelockPlusApiCodec", "()Z", "ArtificialStackFrames", "ColorUtilsCompanion", "(Ljava/util/Set;)V", "Ljava/util/HashSet;", "Lkotlin/collections/ColorUtils;", "(Ljava/util/HashSet;Ljava/lang/Object;Z)Ljava/util/HashSet;", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/compose/runtime/RememberObserver;", "ToggleMessageCompanion", "Ljava/util/HashSet;", "Landroidx/compose/runtime/Applier;", "ToggleMessage", "Landroidx/compose/runtime/changelist/ChangeList;", "Lkotlin/jvm/functions/Function2;", "Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/ComposerImpl;", "Landroidx/compose/runtime/collection/ScopeMap;", "Landroidx/compose/runtime/DerivedState;", "Landroidx/compose/runtime/collection/ScopeMap;", "Z", "Landroidx/compose/runtime/CompositionImpl;", "I", "Landroidx/compose/runtime/collection/IdentityArrayMap;", "Landroidx/compose/runtime/collection/IdentityArraySet;", "Landroidx/compose/runtime/collection/IdentityArrayMap;", "_CREATION", "ICustomTabsCallback", "Ljava/lang/Object;", "_BOUNDARY", "Landroidx/compose/runtime/CompositionObserverHolder;", "Landroidx/compose/runtime/CompositionObserverHolder;", "()Landroidx/compose/runtime/CompositionObserverHolder;", "ICustomTabsServiceDefault", "Landroidx/compose/runtime/CompositionContext;", "ICustomTabsService", "ICustomTabsCallbackStub", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/IsEnabledMessage;", "ICustomTabsCallbackStubProxy", "Ljava/util/concurrent/atomic/AtomicReference;", "ICustomTabsCallback_Parcel", "Landroidx/compose/runtime/SlotTable;", "Landroidx/compose/runtime/SlotTable;", "RememberEventDispatcher"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class CompositionImpl implements ControlledComposition, ReusableComposition, RecomposeScopeOwner, CompositionServices {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanion;
    final CoroutineContext ColorUtils;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final ScopeMap<DerivedState<?>> ToggleMessage;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private final CompositionObserverHolder ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final CompositionContext ICustomTabsService;
    private final Object ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final boolean CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final AtomicReference<Object> ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final SlotTable ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final ScopeMap<RecomposeScopeImpl> _BOUNDARY;
    public Function2<? super Composer, ? super Integer, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final ComposerImpl ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final ChangeList IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private final HashSet<RememberObserver> FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Applier<?> ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private int WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    public boolean ICustomTabsCallbackStub;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private IdentityArrayMap<RecomposeScopeImpl, IdentityArraySet<Object>> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final HashSet<RecomposeScopeImpl> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private CompositionImpl WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private final ScopeMap<RecomposeScopeImpl> _CREATION;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final ChangeList ICustomTabsCallbackDefault;

    private CompositionImpl(CompositionContext compositionContext, Applier<?> applier, CoroutineContext coroutineContext) {
        this.ICustomTabsService = compositionContext;
        this.ColorUtilsCompanion = applier;
        this.ICustomTabsCallback_Parcel = new AtomicReference<>(null);
        this.ICustomTabsCallback = new Object();
        HashSet<RememberObserver> hashSet = new HashSet<>();
        this.FlutterError = hashSet;
        SlotTable slotTable = new SlotTable();
        this.ICustomTabsCallbackStubProxy = slotTable;
        this._BOUNDARY = new ScopeMap<>();
        this.Messages_gKt = new HashSet<>();
        this.ToggleMessage = new ScopeMap<>();
        ChangeList changeList = new ChangeList();
        this.IsEnabledMessage = changeList;
        ChangeList changeList2 = new ChangeList();
        this.ICustomTabsCallbackDefault = changeList2;
        this._CREATION = new ScopeMap<>();
        this.WakelockPlusApiCodec = new IdentityArrayMap<>(0, 1, null);
        this.ICustomTabsServiceDefault = new CompositionObserverHolder(null, false, 3, null);
        ComposerImpl composerImpl = new ComposerImpl(applier, compositionContext, slotTable, hashSet, changeList, changeList2, this);
        compositionContext.IsEnabledMessage(composerImpl);
        this.ToggleMessageCompanion = composerImpl;
        this.ColorUtils = coroutineContext;
        this.CoroutineDebuggingKt = compositionContext instanceof Recomposer;
        ComposableSingletons$CompositionKt composableSingletons$CompositionKt = ComposableSingletons$CompositionKt.ColorUtilsCompanion;
        this.IsEnabledMessageCompanion = ComposableSingletons$CompositionKt.IsEnabledMessageCompanion();
    }

    public /* synthetic */ CompositionImpl(CompositionContext compositionContext, Applier applier, CoroutineContext coroutineContext, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(compositionContext, applier, (i & 4) != 0 ? null : coroutineContext);
    }

    @Override // androidx.compose.runtime.Composition
    public final void IsEnabledMessage(Function2<? super Composer, ? super Integer, Unit> p0) {
        ColorUtils(p0);
    }

    private final void ColorUtils(Function2<? super Composer, ? super Integer, Unit> p0) {
        if (!(!this.WakelockPlusApiCompanion)) {
            throw new IllegalStateException("The composition is disposed".toString());
        }
        this.IsEnabledMessageCompanion = p0;
        this.ICustomTabsService.IsEnabledMessageCompanion(this, p0);
    }

    private final void WakelockPlusApiCompanioncodec2() {
        Object andSet = this.ICustomTabsCallback_Parcel.getAndSet(CompositionKt.ColorUtils);
        if (andSet != null) {
            if (Intrinsics.areEqual(andSet, CompositionKt.ColorUtils)) {
                ComposerKt.IsEnabledMessage("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                IsEnabledMessage((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                StringBuilder sb = new StringBuilder("corrupt pendingModifications drain: ");
                sb.append(this.ICustomTabsCallback_Parcel);
                ComposerKt.IsEnabledMessage(sb.toString());
                throw new KotlinNothingValueException();
            }
            for (Set<? extends Object> set : (Set[]) andSet) {
                IsEnabledMessage(set, true);
            }
        }
    }

    private final void CoroutineDebuggingKt() {
        Object andSet = this.ICustomTabsCallback_Parcel.getAndSet(null);
        if (Intrinsics.areEqual(andSet, CompositionKt.ColorUtils)) {
            return;
        }
        if (andSet instanceof Set) {
            IsEnabledMessage((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set<? extends Object> set : (Set[]) andSet) {
                IsEnabledMessage(set, false);
            }
            return;
        }
        if (andSet == null) {
            ComposerKt.IsEnabledMessage("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new KotlinNothingValueException();
        }
        StringBuilder sb = new StringBuilder("corrupt pendingModifications drain: ");
        sb.append(this.ICustomTabsCallback_Parcel);
        ComposerKt.IsEnabledMessage(sb.toString());
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.ControlledComposition
    public final void ColorUtilsCompanion(Set<? extends Object> p0) {
        Object obj;
        Object objPlus;
        do {
            obj = this.ICustomTabsCallback_Parcel.get();
            if (obj == null || Intrinsics.areEqual(obj, CompositionKt.ColorUtils)) {
                objPlus = p0;
            } else if (obj instanceof Set) {
                objPlus = new Set[]{obj, p0};
            } else {
                if (!(obj instanceof Object[])) {
                    StringBuilder sb = new StringBuilder("corrupt pendingModifications: ");
                    sb.append(this.ICustomTabsCallback_Parcel);
                    throw new IllegalStateException(sb.toString().toString());
                }
                Intrinsics.checkNotNull(obj, "");
                objPlus = ArraysKt.plus((Set<? extends Object>[]) obj, p0);
            }
        } while (!PreviewView$1$$ExternalSyntheticBackportWithForwarding0.IsEnabledMessage(this.ICustomTabsCallback_Parcel, obj, objPlus));
        if (obj == null) {
            synchronized (this.ICustomTabsCallback) {
                CoroutineDebuggingKt();
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final boolean ColorUtils(Set<? extends Object> p0) {
        if (p0 instanceof IdentityArraySet) {
            IdentityArraySet identityArraySet = (IdentityArraySet) p0;
            Object[] objArr = identityArraySet.ColorUtilsCompanion;
            int colorUtils = identityArraySet.getColorUtils();
            for (int i = 0; i < colorUtils; i++) {
                Object obj = objArr[i];
                Intrinsics.checkNotNull(obj, "");
                if (this._BOUNDARY.IsEnabledMessageCompanion.FlutterError(obj) || this.ToggleMessage.IsEnabledMessageCompanion.FlutterError(obj)) {
                    return true;
                }
            }
            return false;
        }
        for (Object obj2 : p0) {
            if (this._BOUNDARY.IsEnabledMessageCompanion.FlutterError(obj2) || this.ToggleMessage.IsEnabledMessageCompanion.FlutterError(obj2)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void IsEnabledMessage(Function0<Unit> p0) {
        ComposerImpl composerImpl = this.ToggleMessageCompanion;
        if (!composerImpl.IEngagementSignalsCallback) {
            composerImpl.IEngagementSignalsCallback = true;
            try {
                p0.invoke();
                return;
            } finally {
                composerImpl.IEngagementSignalsCallback = false;
            }
        }
        ComposerKt.IsEnabledMessage("Preparing a composition while composing is not supported".toString());
        throw new KotlinNothingValueException();
    }

    @Override // androidx.compose.runtime.ControlledComposition, androidx.compose.runtime.RecomposeScopeOwner
    public final void FlutterError(Object p0) {
        RecomposeScopeImpl recomposeScopeImplIEngagementSignalsCallback_Parcel;
        if (this.ToggleMessageCompanion.ToggleMessageCompanion > 0 || (recomposeScopeImplIEngagementSignalsCallback_Parcel = this.ToggleMessageCompanion.IEngagementSignalsCallback_Parcel()) == null) {
            return;
        }
        recomposeScopeImplIEngagementSignalsCallback_Parcel.FlutterError |= 1;
        if ((recomposeScopeImplIEngagementSignalsCallback_Parcel.FlutterError & 32) == 0) {
            MutableObjectIntMap<Object> mutableObjectIntMap = recomposeScopeImplIEngagementSignalsCallback_Parcel.ToggleMessageCompanion;
            if (mutableObjectIntMap == null) {
                mutableObjectIntMap = new MutableObjectIntMap<>(0, 1, null);
                recomposeScopeImplIEngagementSignalsCallback_Parcel.ToggleMessageCompanion = mutableObjectIntMap;
            }
            if (mutableObjectIntMap.FlutterError(p0, recomposeScopeImplIEngagementSignalsCallback_Parcel.IsEnabledMessageCompanion, -1) == recomposeScopeImplIEngagementSignalsCallback_Parcel.IsEnabledMessageCompanion) {
                return;
            }
            if (p0 instanceof DerivedState) {
                MutableScatterMap<DerivedState<?>, Object> mutableScatterMap = recomposeScopeImplIEngagementSignalsCallback_Parcel.WakelockPlusApi;
                if (mutableScatterMap == null) {
                    mutableScatterMap = new MutableScatterMap<>(0, 1, null);
                    recomposeScopeImplIEngagementSignalsCallback_Parcel.WakelockPlusApi = mutableScatterMap;
                }
                mutableScatterMap.ColorUtilsCompanion(p0, ((DerivedState) p0).ColorUtilsCompanion().FlutterError());
            }
        }
        if (p0 instanceof StateObjectImpl) {
            ReaderKind.Companion companion = ReaderKind.INSTANCE;
            ((StateObjectImpl) p0).ColorUtilsCompanion(ReaderKind.ColorUtilsCompanion(1));
        }
        this._BOUNDARY.ColorUtilsCompanion(p0, recomposeScopeImplIEngagementSignalsCallback_Parcel);
        if (!(p0 instanceof DerivedState)) {
            return;
        }
        this.ToggleMessage.ColorUtilsCompanion(p0);
        ObjectIntMap<StateObject> objectIntMapIsEnabledMessageCompanion = ((DerivedState) p0).ColorUtilsCompanion().IsEnabledMessageCompanion();
        Object[] objArr = objectIntMapIsEnabledMessageCompanion.ColorUtilsCompanion;
        long[] jArr = objectIntMapIsEnabledMessageCompanion.IsEnabledMessageCompanion;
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
                        StateObject stateObject = (StateObject) objArr[(i << 3) + i3];
                        if (stateObject instanceof StateObjectImpl) {
                            ReaderKind.Companion companion2 = ReaderKind.INSTANCE;
                            ((StateObjectImpl) stateObject).ColorUtilsCompanion(ReaderKind.ColorUtilsCompanion(1));
                        }
                        this.ToggleMessage.ColorUtilsCompanion(stateObject, p0);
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

    @Override // androidx.compose.runtime.ControlledComposition
    public final void IsEnabledMessage(MovableContentState p0) {
        RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(this.FlutterError);
        SlotWriter slotWriterColorUtils = p0.getIsEnabledMessageCompanion().ColorUtils();
        try {
            ComposerKt.ColorUtils(slotWriterColorUtils, rememberEventDispatcher);
            Unit unit = Unit.INSTANCE;
            slotWriterColorUtils.IsEnabledMessageCompanion();
            rememberEventDispatcher.ColorUtilsCompanion();
        } catch (Throwable th) {
            slotWriterColorUtils.IsEnabledMessageCompanion();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x025b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtils(androidx.compose.runtime.changelist.ChangeList r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 607
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.ColorUtils(androidx.compose.runtime.changelist.ChangeList):void");
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        this.ICustomTabsCallback_Parcel.set(null);
        this.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion();
        this.ICustomTabsCallbackDefault.ColorUtils.IsEnabledMessageCompanion();
        this.FlutterError.clear();
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final <R> R IsEnabledMessageCompanion(ControlledComposition p0, int p1, Function0<? extends R> p2) {
        if (p0 != null && !Intrinsics.areEqual(p0, this) && p1 >= 0) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = (CompositionImpl) p0;
            this.WakelockPlusApiCompanioncodec2 = p1;
            try {
                return p2.invoke();
            } finally {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = null;
                this.WakelockPlusApiCompanioncodec2 = 0;
            }
        }
        return p2.invoke();
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\fJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\rJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\nJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u001d\u0010\u000b\u001a\u00020\b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\b0\u0010H\u0016¢\u0006\u0004\b\u000b\u0010\u0011R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016"}, d2 = {"Landroidx/compose/runtime/CompositionImpl$RememberEventDispatcher;", "Landroidx/compose/runtime/RememberManager;", "", "Landroidx/compose/runtime/RememberObserver;", "p0", "<init>", "(Ljava/util/Set;)V", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "", "ColorUtilsCompanion", "(Landroidx/compose/runtime/ComposeNodeLifecycleCallback;)V", "IsEnabledMessage", "()V", "(Landroidx/compose/runtime/RememberObserver;)V", "IsEnabledMessageCompanion", "ColorUtils", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)V", "FlutterError", "Ljava/util/Set;", "", "", "Ljava/util/List;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class RememberEventDispatcher implements RememberManager {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private List<ComposeNodeLifecycleCallback> IsEnabledMessage;
        private final Set<RememberObserver> FlutterError;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final List<RememberObserver> ColorUtils = new ArrayList();
        private final List<Object> IsEnabledMessageCompanion = new ArrayList();
        final List<Function0<Unit>> ColorUtilsCompanion = new ArrayList();

        public RememberEventDispatcher(Set<RememberObserver> set) {
            this.FlutterError = set;
        }

        @Override // androidx.compose.runtime.RememberManager
        public final void ColorUtils(RememberObserver p0) {
            this.ColorUtils.add(p0);
        }

        @Override // androidx.compose.runtime.RememberManager
        public final void ColorUtilsCompanion(RememberObserver p0) {
            this.IsEnabledMessageCompanion.add(p0);
        }

        @Override // androidx.compose.runtime.RememberManager
        public final void IsEnabledMessage(Function0<Unit> p0) {
            this.ColorUtilsCompanion.add(p0);
        }

        @Override // androidx.compose.runtime.RememberManager
        public final void ColorUtilsCompanion(ComposeNodeLifecycleCallback p0) {
            this.IsEnabledMessageCompanion.add(p0);
        }

        @Override // androidx.compose.runtime.RememberManager
        public final void IsEnabledMessageCompanion(ComposeNodeLifecycleCallback p0) {
            ArrayList arrayList = this.IsEnabledMessage;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.IsEnabledMessage = arrayList;
            }
            arrayList.add(p0);
        }

        public final void ColorUtilsCompanion() {
            if (!this.IsEnabledMessageCompanion.isEmpty()) {
                Trace trace = Trace.INSTANCE;
                Trace.IsEnabledMessageCompanion("Compose:onForgotten");
                try {
                    for (int size = this.IsEnabledMessageCompanion.size() - 1; size >= 0; size--) {
                        Object obj = this.IsEnabledMessageCompanion.get(size);
                        TypeIntrinsics.asMutableCollection(this.FlutterError).remove(obj);
                        if (obj instanceof RememberObserver) {
                            ((RememberObserver) obj).IsEnabledMessageCompanion();
                        }
                        if (obj instanceof ComposeNodeLifecycleCallback) {
                            ((ComposeNodeLifecycleCallback) obj).ColorUtilsCompanion();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
            if (!this.ColorUtils.isEmpty()) {
                Trace trace2 = Trace.INSTANCE;
                Trace.IsEnabledMessageCompanion("Compose:onRemembered");
                try {
                    List<RememberObserver> list = this.ColorUtils;
                    int size2 = list.size();
                    for (int i = 0; i < size2; i++) {
                        RememberObserver rememberObserver = list.get(i);
                        this.FlutterError.remove(rememberObserver);
                        rememberObserver.IsEnabledMessage();
                    }
                    Unit unit2 = Unit.INSTANCE;
                } finally {
                }
            }
            List<ComposeNodeLifecycleCallback> list2 = this.IsEnabledMessage;
            List<ComposeNodeLifecycleCallback> list3 = list2;
            if (list3 == null || list3.isEmpty()) {
                return;
            }
            Trace trace3 = Trace.INSTANCE;
            Trace.IsEnabledMessageCompanion("Compose:releases");
            try {
                for (int size3 = list2.size() - 1; size3 >= 0; size3--) {
                    list2.get(size3).FlutterError();
                }
                Unit unit3 = Unit.INSTANCE;
            } finally {
            }
        }

        public final void IsEnabledMessage() {
            if (!this.FlutterError.isEmpty()) {
                Trace trace = Trace.INSTANCE;
                Trace.IsEnabledMessageCompanion("Compose:abandons");
                try {
                    Iterator<RememberObserver> it = this.FlutterError.iterator();
                    while (it.hasNext()) {
                        RememberObserver next = it.next();
                        it.remove();
                        next.ColorUtilsCompanion();
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                    Trace trace2 = Trace.INSTANCE;
                    Trace.ColorUtilsCompanion();
                }
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void IsEnabledMessageCompanion(Function2<? super Composer, ? super Integer, Unit> p0) {
        try {
            synchronized (this.ICustomTabsCallback) {
                WakelockPlusApiCompanioncodec2();
                IdentityArrayMap<RecomposeScopeImpl, IdentityArraySet<Object>> identityArrayMap = this.WakelockPlusApiCodec;
                this.WakelockPlusApiCodec = new IdentityArrayMap<>(0, 1, null);
                try {
                    CompositionObserver compositionObserverICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
                    if (compositionObserverICustomTabsCallbackDefault != null) {
                        CompositionImpl compositionImpl = this;
                        Intrinsics.checkNotNull(new IdentityArrayMap$asMap$1(identityArrayMap), "");
                    }
                    ComposerImpl composerImpl = this.ToggleMessageCompanion;
                    if (composerImpl.IsEnabledMessageCompanion.ColorUtils.Messages_gKt != 0) {
                        ComposerKt.IsEnabledMessage("Expected applyChanges() to have been called".toString());
                        throw new KotlinNothingValueException();
                    }
                    composerImpl.IsEnabledMessage(identityArrayMap, p0);
                    if (compositionObserverICustomTabsCallbackDefault != null) {
                        CompositionImpl compositionImpl2 = this;
                        Unit unit = Unit.INSTANCE;
                    }
                } catch (Exception e) {
                    this.WakelockPlusApiCodec = identityArrayMap;
                    throw e;
                }
            }
        } finally {
        }
    }

    @Override // androidx.compose.runtime.Composition
    public final void FlutterError() {
        synchronized (this.ICustomTabsCallback) {
            if (!this.ToggleMessageCompanion.IEngagementSignalsCallback) {
                if (!this.WakelockPlusApiCompanion) {
                    this.WakelockPlusApiCompanion = true;
                    ComposableSingletons$CompositionKt composableSingletons$CompositionKt = ComposableSingletons$CompositionKt.ColorUtilsCompanion;
                    this.IsEnabledMessageCompanion = ComposableSingletons$CompositionKt.FlutterError();
                    ChangeList changeList = this.ToggleMessageCompanion.WakelockPlusApiCodec;
                    if (changeList != null) {
                        ColorUtils(changeList);
                    }
                    boolean z = this.ICustomTabsCallbackStubProxy.IsEnabledMessageCompanion > 0;
                    if (z || (!this.FlutterError.isEmpty())) {
                        RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(this.FlutterError);
                        if (z) {
                            this.ColorUtilsCompanion.ColorUtilsCompanion();
                            SlotWriter slotWriterColorUtils = this.ICustomTabsCallbackStubProxy.ColorUtils();
                            try {
                                ComposerKt.ColorUtils(slotWriterColorUtils, rememberEventDispatcher);
                                Unit unit = Unit.INSTANCE;
                                slotWriterColorUtils.IsEnabledMessageCompanion();
                                this.ColorUtilsCompanion.ColorUtils();
                                this.ColorUtilsCompanion.WakelockPlusApiCompanion();
                                rememberEventDispatcher.ColorUtilsCompanion();
                            } catch (Throwable th) {
                                slotWriterColorUtils.IsEnabledMessageCompanion();
                                throw th;
                            }
                        }
                        rememberEventDispatcher.IsEnabledMessage();
                    }
                    ComposerImpl composerImpl = this.ToggleMessageCompanion;
                    Trace trace = Trace.INSTANCE;
                    Trace.IsEnabledMessageCompanion("Compose:Composer.dispose");
                    try {
                        composerImpl.IPostMessageServiceStub.ColorUtils(composerImpl);
                        composerImpl.IEngagementSignalsCallbackStubProxy();
                        composerImpl.WakelockPlusApiCompanionExternalSyntheticLambda0().ColorUtils();
                        composerImpl.ICustomTabsServiceStubProxy = true;
                        Unit unit2 = Unit.INSTANCE;
                        Trace trace2 = Trace.INSTANCE;
                        Trace.ColorUtilsCompanion();
                    } catch (Throwable th2) {
                        Trace trace3 = Trace.INSTANCE;
                        Trace.ColorUtilsCompanion();
                        throw th2;
                    }
                }
                Unit unit3 = Unit.INSTANCE;
            } else {
                throw new IllegalStateException("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.".toString());
            }
        }
        this.ICustomTabsService.IsEnabledMessageCompanion(this);
    }

    @Override // androidx.compose.runtime.Composition
    public final boolean IsEnabledMessageCompanion() {
        boolean z;
        synchronized (this.ICustomTabsCallback) {
            z = this.WakelockPlusApiCodec.IsEnabledMessageCompanion > 0;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0085 A[PHI: r6
      0x0085: PHI (r6v4 java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl>) = 
      (r6v3 java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl>)
      (r6v5 java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl>)
     binds: [B:10:0x0033, B:32:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl> FlutterError(java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl> r18, java.lang.Object r19, boolean r20) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl> r2 = r0._BOUNDARY
            androidx.collection.MutableScatterMap r2 = r2.IsEnabledMessage()
            java.lang.Object r2 = r2.IsEnabledMessageCompanion(r1)
            if (r2 == 0) goto Lc2
            boolean r3 = r2 instanceof androidx.collection.MutableScatterSet
            if (r3 == 0) goto L8e
            androidx.collection.MutableScatterSet r2 = (androidx.collection.MutableScatterSet) r2
            androidx.collection.ScatterSet r2 = (androidx.collection.ScatterSet) r2
            java.lang.Object[] r3 = r2.IsEnabledMessage
            long[] r2 = r2.ColorUtils
            int r4 = r2.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L8a
            r5 = 0
            r6 = r18
            r7 = r5
        L25:
            r8 = r2[r7]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L85
            int r10 = r7 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L3f:
            if (r12 >= r10) goto L83
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L7f
            int r13 = r7 << 3
            int r13 = r13 + r12
            r13 = r3[r13]
            androidx.compose.runtime.RecomposeScopeImpl r13 = (androidx.compose.runtime.RecomposeScopeImpl) r13
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl> r14 = r0._CREATION
            boolean r14 = r14.FlutterError(r1, r13)
            if (r14 != 0) goto L7f
            androidx.compose.runtime.RecomposeScopeOwner r14 = r13.Messages_gKt
            if (r14 == 0) goto L63
            androidx.compose.runtime.InvalidationResult r14 = r14.FlutterError(r13, r1)
            if (r14 != 0) goto L65
        L63:
            androidx.compose.runtime.InvalidationResult r14 = androidx.compose.runtime.InvalidationResult.IGNORED
        L65:
            androidx.compose.runtime.InvalidationResult r15 = androidx.compose.runtime.InvalidationResult.IGNORED
            if (r14 == r15) goto L7f
            androidx.collection.MutableScatterMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r14 = r13.WakelockPlusApi
            if (r14 == 0) goto L75
            if (r20 != 0) goto L75
            java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl> r14 = r0.Messages_gKt
            r14.add(r13)
            goto L7f
        L75:
            if (r6 != 0) goto L7c
            java.util.HashSet r6 = new java.util.HashSet
            r6.<init>()
        L7c:
            r6.add(r13)
        L7f:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L3f
        L83:
            if (r10 != r11) goto L8c
        L85:
            if (r7 == r4) goto L8c
            int r7 = r7 + 1
            goto L25
        L8a:
            r6 = r18
        L8c:
            r1 = r6
            goto Lc4
        L8e:
            androidx.compose.runtime.RecomposeScopeImpl r2 = (androidx.compose.runtime.RecomposeScopeImpl) r2
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.RecomposeScopeImpl> r3 = r0._CREATION
            boolean r3 = r3.FlutterError(r1, r2)
            if (r3 != 0) goto Lc2
            androidx.compose.runtime.RecomposeScopeOwner r3 = r2.Messages_gKt
            if (r3 == 0) goto La2
            androidx.compose.runtime.InvalidationResult r1 = r3.FlutterError(r2, r1)
            if (r1 != 0) goto La4
        La2:
            androidx.compose.runtime.InvalidationResult r1 = androidx.compose.runtime.InvalidationResult.IGNORED
        La4:
            androidx.compose.runtime.InvalidationResult r3 = androidx.compose.runtime.InvalidationResult.IGNORED
            if (r1 == r3) goto Lc2
            androidx.collection.MutableScatterMap<androidx.compose.runtime.DerivedState<?>, java.lang.Object> r1 = r2.WakelockPlusApi
            if (r1 == 0) goto Lb4
            if (r20 != 0) goto Lb4
            java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl> r1 = r0.Messages_gKt
            r1.add(r2)
            goto Lc2
        Lb4:
            if (r18 != 0) goto Lbc
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            goto Lbe
        Lbc:
            r1 = r18
        Lbe:
            r1.add(r2)
            goto Lc4
        Lc2:
            r1 = r18
        Lc4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.FlutterError(java.util.HashSet, java.lang.Object, boolean):java.util.HashSet");
    }

    /* JADX WARN: Code restructure failed: missing block: B:108:0x024b, code lost:
    
        if (r13.IsEnabledMessageCompanion == 0) goto L117;
     */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03d2 A[PHI: r18 r24 r26 r30 r33
      0x03d2: PHI (r18v7 long[]) = (r18v6 long[]), (r18v9 long[]) binds: [B:167:0x03d0, B:164:0x03b1] A[DONT_GENERATE, DONT_INLINE]
      0x03d2: PHI (r24v3 int) = (r24v2 int), (r24v5 int) binds: [B:167:0x03d0, B:164:0x03b1] A[DONT_GENERATE, DONT_INLINE]
      0x03d2: PHI (r26v3 long) = (r26v2 long), (r26v5 long) binds: [B:167:0x03d0, B:164:0x03b1] A[DONT_GENERATE, DONT_INLINE]
      0x03d2: PHI (r30v5 java.lang.String) = (r30v3 java.lang.String), (r30v7 java.lang.String) binds: [B:167:0x03d0, B:164:0x03b1] A[DONT_GENERATE, DONT_INLINE]
      0x03d2: PHI (r33v5 int) = (r33v4 int), (r33v7 int) binds: [B:167:0x03d0, B:164:0x03b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0135 A[PHI: r5
      0x0135: PHI (r5v6 java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl>) = 
      (r5v5 java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl>)
      (r5v7 java.util.HashSet<androidx.compose.runtime.RecomposeScopeImpl>)
     binds: [B:55:0x0108, B:63:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessage(java.util.Set<? extends java.lang.Object> r33, boolean r34) {
        /*
            Method dump skipped, instruction units count: 1071
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.IsEnabledMessage(java.util.Set, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00fc A[PHI: r23 r25 r26 r27 r29
      0x00fc: PHI (r23v3 long) = (r23v2 long), (r23v6 long) binds: [B:38:0x00fa, B:35:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00fc: PHI (r25v6 long[]) = (r25v5 long[]), (r25v8 long[]) binds: [B:38:0x00fa, B:35:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00fc: PHI (r26v4 int) = (r26v3 int), (r26v6 int) binds: [B:38:0x00fa, B:35:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00fc: PHI (r27v3 int) = (r27v2 int), (r27v6 int) binds: [B:38:0x00fa, B:35:0x00e0] A[DONT_GENERATE, DONT_INLINE]
      0x00fc: PHI (r29v4 int) = (r29v3 int), (r29v7 int) binds: [B:38:0x00fa, B:35:0x00e0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.WakelockPlusApiCompanionExternalSyntheticLambda1():void");
    }

    private final void IsEnabledMessage(Object p0) {
        InvalidationResult invalidationResultFlutterError;
        InvalidationResult invalidationResultFlutterError2;
        Object objIsEnabledMessageCompanion = this._BOUNDARY.IsEnabledMessage().IsEnabledMessageCompanion(p0);
        if (objIsEnabledMessageCompanion == null) {
            return;
        }
        if (!(objIsEnabledMessageCompanion instanceof MutableScatterSet)) {
            RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) objIsEnabledMessageCompanion;
            RecomposeScopeOwner recomposeScopeOwner = recomposeScopeImpl.Messages_gKt;
            if (recomposeScopeOwner == null || (invalidationResultFlutterError = recomposeScopeOwner.FlutterError(recomposeScopeImpl, p0)) == null) {
                invalidationResultFlutterError = InvalidationResult.IGNORED;
            }
            if (invalidationResultFlutterError == InvalidationResult.IMMINENT) {
                this._CREATION.ColorUtilsCompanion(p0, recomposeScopeImpl);
                return;
            }
            return;
        }
        MutableScatterSet mutableScatterSet = (MutableScatterSet) objIsEnabledMessageCompanion;
        Object[] objArr = mutableScatterSet.IsEnabledMessage;
        long[] jArr = mutableScatterSet.ColorUtils;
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
                        RecomposeScopeImpl recomposeScopeImpl2 = (RecomposeScopeImpl) objArr[(i << 3) + i3];
                        RecomposeScopeOwner recomposeScopeOwner2 = recomposeScopeImpl2.Messages_gKt;
                        if (recomposeScopeOwner2 == null || (invalidationResultFlutterError2 = recomposeScopeOwner2.FlutterError(recomposeScopeImpl2, p0)) == null) {
                            invalidationResultFlutterError2 = InvalidationResult.IGNORED;
                        }
                        if (invalidationResultFlutterError2 == InvalidationResult.IMMINENT) {
                            this._CREATION.ColorUtilsCompanion(p0, recomposeScopeImpl2);
                        }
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

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    @Override // androidx.compose.runtime.ControlledComposition
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void IsEnabledMessageCompanion(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.ICustomTabsCallback
            monitor-enter(r0)
            r14.IsEnabledMessage(r15)     // Catch: java.lang.Throwable -> L68
            androidx.compose.runtime.collection.ScopeMap<androidx.compose.runtime.DerivedState<?>> r1 = r14.ToggleMessage     // Catch: java.lang.Throwable -> L68
            androidx.collection.MutableScatterMap r1 = r1.IsEnabledMessage()     // Catch: java.lang.Throwable -> L68
            java.lang.Object r15 = r1.IsEnabledMessageCompanion(r15)     // Catch: java.lang.Throwable -> L68
            if (r15 == 0) goto L64
            boolean r1 = r15 instanceof androidx.collection.MutableScatterSet
            if (r1 == 0) goto L5f
            androidx.collection.MutableScatterSet r15 = (androidx.collection.MutableScatterSet) r15     // Catch: java.lang.Throwable -> L68
            androidx.collection.ScatterSet r15 = (androidx.collection.ScatterSet) r15     // Catch: java.lang.Throwable -> L68
            java.lang.Object[] r1 = r15.IsEnabledMessage     // Catch: java.lang.Throwable -> L68
            long[] r15 = r15.ColorUtils     // Catch: java.lang.Throwable -> L68
            int r2 = r15.length     // Catch: java.lang.Throwable -> L68
            int r2 = r2 + (-2)
            if (r2 < 0) goto L64
            r3 = 0
            r4 = r3
        L25:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L68
            long r7 = ~r5     // Catch: java.lang.Throwable -> L68
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L5a
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L68
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L3f:
            if (r9 >= r7) goto L58
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L54
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L68
            androidx.compose.runtime.DerivedState r10 = (androidx.compose.runtime.DerivedState) r10     // Catch: java.lang.Throwable -> L68
            r14.IsEnabledMessage(r10)     // Catch: java.lang.Throwable -> L68
        L54:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L3f
        L58:
            if (r7 != r8) goto L64
        L5a:
            if (r4 == r2) goto L64
            int r4 = r4 + 1
            goto L25
        L5f:
            androidx.compose.runtime.DerivedState r15 = (androidx.compose.runtime.DerivedState) r15     // Catch: java.lang.Throwable -> L68
            r14.IsEnabledMessage(r15)     // Catch: java.lang.Throwable -> L68
        L64:
            kotlin.Unit r15 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L68
            monitor-exit(r0)
            return
        L68:
            r15 = move-exception
            monitor-exit(r0)
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.IsEnabledMessageCompanion(java.lang.Object):void");
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final boolean WakelockPlusApiCodec() {
        boolean zIsEnabledMessage;
        synchronized (this.ICustomTabsCallback) {
            WakelockPlusApiCompanioncodec2();
            try {
                IdentityArrayMap<RecomposeScopeImpl, IdentityArraySet<Object>> identityArrayMap = this.WakelockPlusApiCodec;
                this.WakelockPlusApiCodec = new IdentityArrayMap<>(0, 1, null);
                try {
                    CompositionObserver compositionObserverICustomTabsCallbackDefault = ICustomTabsCallbackDefault();
                    if (compositionObserverICustomTabsCallbackDefault != null) {
                        CompositionImpl compositionImpl = this;
                        Intrinsics.checkNotNull(new IdentityArrayMap$asMap$1(identityArrayMap), "");
                    }
                    zIsEnabledMessage = this.ToggleMessageCompanion.IsEnabledMessage(identityArrayMap);
                    if (!zIsEnabledMessage) {
                        CoroutineDebuggingKt();
                    }
                    if (compositionObserverICustomTabsCallbackDefault != null) {
                        CompositionImpl compositionImpl2 = this;
                    }
                } catch (Exception e) {
                    this.WakelockPlusApiCodec = identityArrayMap;
                    throw e;
                }
            } finally {
            }
        }
        return zIsEnabledMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.compose.runtime.CompositionImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v2 */
    @Override // androidx.compose.runtime.ControlledComposition
    public final void ColorUtils(List<Pair<MovableContentStateReference, MovableContentStateReference>> p0) {
        final ComposerImpl composerImpl;
        ComposerChangeListWriter composerChangeListWriter;
        ChangeList changeList;
        ComposerChangeListWriter composerChangeListWriter2;
        ChangeList changeList2;
        ComposerImpl composerImpl2;
        int i;
        SlotTable toggleMessage;
        Anchor isEnabledMessage;
        MovableContentState movableContentState;
        SlotTable slotTable;
        MovableContentStateReference movableContentStateReference;
        Anchor anchor;
        String str;
        Operations operations;
        SlotReader slotReader;
        boolean z;
        ControlledComposition colorUtilsCompanion;
        ControlledComposition colorUtilsCompanion2;
        int i2;
        int i3;
        SlotTable isEnabledMessageCompanion;
        ComposerImpl composerImpl3 = this;
        List<Pair<MovableContentStateReference, MovableContentStateReference>> list = p0;
        int size = p0.size();
        int i4 = 0;
        for (int i5 = 0; i5 < size; i5++) {
            if (!Intrinsics.areEqual(list.get(i5).getFirst().getColorUtilsCompanion(), (Object) composerImpl3)) {
                ComposerKt.IsEnabledMessage("Check failed".toString());
                throw new KotlinNothingValueException();
            }
        }
        int i6 = 1;
        try {
            composerImpl = composerImpl3.ToggleMessageCompanion;
        } finally {
        }
        try {
            try {
                ComposerChangeListWriter composerChangeListWriter3 = composerImpl.FlutterError;
                ChangeList changeList3 = composerImpl.ICustomTabsService_Parcel;
                ChangeList changeList4 = composerChangeListWriter3.IsEnabledMessage;
                try {
                    composerChangeListWriter3.IsEnabledMessage = changeList3;
                    composerImpl.FlutterError.IsEnabledMessage.ColorUtils.ColorUtils(Operation.ResetSlots.INSTANCE);
                    int size2 = p0.size();
                    int i7 = 0;
                    while (i7 < size2) {
                        try {
                            Pair<MovableContentStateReference, MovableContentStateReference> pair = list.get(i7);
                            final MovableContentStateReference movableContentStateReferenceComponent1 = pair.component1();
                            MovableContentStateReference movableContentStateReferenceComponent2 = pair.component2();
                            Anchor isEnabledMessage2 = movableContentStateReferenceComponent1.getIsEnabledMessage();
                            int iColorUtils = movableContentStateReferenceComponent1.getToggleMessage().ColorUtils(isEnabledMessage2);
                            IntRef intRef = new IntRef(i4, i6, null);
                            ComposerChangeListWriter composerChangeListWriter4 = composerImpl.FlutterError;
                            composerChangeListWriter4.IsEnabledMessage();
                            Operations operations2 = composerChangeListWriter4.IsEnabledMessage.ColorUtils;
                            Operation.DetermineMovableContentNodeIndex determineMovableContentNodeIndex = Operation.DetermineMovableContentNodeIndex.INSTANCE;
                            operations2.IsEnabledMessageCompanion(determineMovableContentNodeIndex);
                            Operations operationsColorUtilsCompanion = Operations.WriteScope.ColorUtilsCompanion(operations2);
                            Operation.DetermineMovableContentNodeIndex determineMovableContentNodeIndex2 = Operation.DetermineMovableContentNodeIndex.INSTANCE;
                            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(i4), intRef);
                            Operation.DetermineMovableContentNodeIndex determineMovableContentNodeIndex3 = Operation.DetermineMovableContentNodeIndex.INSTANCE;
                            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion, Operation.ObjectParameter.FlutterError(1), isEnabledMessage2);
                            int i8 = size2;
                            composerChangeListWriter2 = composerChangeListWriter3;
                            changeList2 = changeList4;
                            int i9 = i7;
                            if (operations2.ToggleMessage == Operations.ColorUtils(determineMovableContentNodeIndex.getColorUtilsCompanion())) {
                                try {
                                    if (operations2.WakelockPlusApi == Operations.ColorUtils(determineMovableContentNodeIndex.getIsEnabledMessage())) {
                                        if (movableContentStateReferenceComponent2 != null) {
                                            MovableContentState movableContentStateIsEnabledMessageCompanion = composerImpl.IPostMessageServiceStub.IsEnabledMessageCompanion(movableContentStateReferenceComponent2);
                                            if (movableContentStateIsEnabledMessageCompanion == null || (toggleMessage = movableContentStateIsEnabledMessageCompanion.getIsEnabledMessageCompanion()) == null) {
                                                toggleMessage = movableContentStateReferenceComponent2.getToggleMessage();
                                            }
                                            if (movableContentStateIsEnabledMessageCompanion == null || (isEnabledMessageCompanion = movableContentStateIsEnabledMessageCompanion.getIsEnabledMessageCompanion()) == null || (isEnabledMessage = isEnabledMessageCompanion.IsEnabledMessageCompanion(0)) == null) {
                                                isEnabledMessage = movableContentStateReferenceComponent2.getIsEnabledMessage();
                                            }
                                            List<Object> listIsEnabledMessage = ComposerKt.IsEnabledMessage(toggleMessage, isEnabledMessage);
                                            if (!listIsEnabledMessage.isEmpty()) {
                                                ChangeList changeList5 = composerImpl.FlutterError.IsEnabledMessage;
                                                if (!listIsEnabledMessage.isEmpty()) {
                                                    Operations operations3 = changeList5.ColorUtils;
                                                    anchor = isEnabledMessage;
                                                    Operation.CopyNodesToNewAnchorLocation copyNodesToNewAnchorLocation = Operation.CopyNodesToNewAnchorLocation.INSTANCE;
                                                    operations3.IsEnabledMessageCompanion(copyNodesToNewAnchorLocation);
                                                    slotTable = toggleMessage;
                                                    Operations operationsColorUtilsCompanion2 = Operations.WriteScope.ColorUtilsCompanion(operations3);
                                                    Operation.CopyNodesToNewAnchorLocation copyNodesToNewAnchorLocation2 = Operation.CopyNodesToNewAnchorLocation.INSTANCE;
                                                    movableContentStateReference = movableContentStateReferenceComponent2;
                                                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, Operation.ObjectParameter.FlutterError(1), listIsEnabledMessage);
                                                    Operation.CopyNodesToNewAnchorLocation copyNodesToNewAnchorLocation3 = Operation.CopyNodesToNewAnchorLocation.INSTANCE;
                                                    movableContentState = movableContentStateIsEnabledMessageCompanion;
                                                    Operations.WriteScope.FlutterError(operationsColorUtilsCompanion2, Operation.ObjectParameter.FlutterError(0), intRef);
                                                    if (operations3.ToggleMessage != Operations.ColorUtils(copyNodesToNewAnchorLocation.getColorUtilsCompanion()) || operations3.WakelockPlusApi != Operations.ColorUtils(copyNodesToNewAnchorLocation.getIsEnabledMessage())) {
                                                        StringBuilder sb = new StringBuilder();
                                                        int colorUtilsCompanion3 = copyNodesToNewAnchorLocation.getColorUtilsCompanion();
                                                        int i10 = 0;
                                                        for (int i11 = 0; i11 < colorUtilsCompanion3; i11++) {
                                                            if ((operations3.ToggleMessage & (1 << i11)) != 0) {
                                                                if (i10 > 0) {
                                                                    sb.append(", ");
                                                                }
                                                                sb.append(copyNodesToNewAnchorLocation.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i11)));
                                                                i10++;
                                                            }
                                                        }
                                                        String string = sb.toString();
                                                        Intrinsics.checkNotNullExpressionValue(string, "");
                                                        StringBuilder sb2 = new StringBuilder();
                                                        int isEnabledMessage3 = copyNodesToNewAnchorLocation.getIsEnabledMessage();
                                                        int i12 = 0;
                                                        int i13 = 0;
                                                        while (i12 < isEnabledMessage3) {
                                                            if (((1 << i12) & operations3.WakelockPlusApi) != 0) {
                                                                if (i10 > 0) {
                                                                    sb2.append(", ");
                                                                }
                                                                i3 = isEnabledMessage3;
                                                                sb2.append(copyNodesToNewAnchorLocation.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i12)));
                                                                i13++;
                                                            } else {
                                                                i3 = isEnabledMessage3;
                                                            }
                                                            i12++;
                                                            isEnabledMessage3 = i3;
                                                        }
                                                        String string2 = sb2.toString();
                                                        Intrinsics.checkNotNullExpressionValue(string2, "");
                                                        StringBuilder sb3 = new StringBuilder("Error while pushing ");
                                                        sb3.append(copyNodesToNewAnchorLocation);
                                                        sb3.append(". Not all arguments were provided. Missing ");
                                                        sb3.append(i10);
                                                        sb3.append(" int arguments (");
                                                        sb3.append(string);
                                                        sb3.append(") and ");
                                                        sb3.append(i13);
                                                        sb3.append(" object arguments (");
                                                        sb3.append(string2);
                                                        sb3.append(").");
                                                        throw new IllegalStateException(sb3.toString().toString());
                                                    }
                                                } else {
                                                    movableContentState = movableContentStateIsEnabledMessageCompanion;
                                                    slotTable = toggleMessage;
                                                    movableContentStateReference = movableContentStateReferenceComponent2;
                                                    anchor = isEnabledMessage;
                                                }
                                                str = ").";
                                                if (Intrinsics.areEqual(movableContentStateReferenceComponent1.getToggleMessage(), composerImpl.INotificationSideChannelDefault)) {
                                                    int iColorUtils2 = composerImpl.INotificationSideChannelDefault.ColorUtils(isEnabledMessage2);
                                                    composerImpl.IsEnabledMessage(iColorUtils2, composerImpl.ColorUtilsCompanion(iColorUtils2) + listIsEnabledMessage.size());
                                                }
                                            } else {
                                                movableContentState = movableContentStateIsEnabledMessageCompanion;
                                                slotTable = toggleMessage;
                                                movableContentStateReference = movableContentStateReferenceComponent2;
                                                anchor = isEnabledMessage;
                                                str = ").";
                                            }
                                            ComposerChangeListWriter composerChangeListWriter5 = composerImpl.FlutterError;
                                            CompositionContext compositionContext = composerImpl.IPostMessageServiceStub;
                                            Operations operations4 = composerChangeListWriter5.IsEnabledMessage.ColorUtils;
                                            Operation.CopySlotTableToAnchorLocation copySlotTableToAnchorLocation = Operation.CopySlotTableToAnchorLocation.INSTANCE;
                                            operations4.IsEnabledMessageCompanion(copySlotTableToAnchorLocation);
                                            Operations operationsColorUtilsCompanion3 = Operations.WriteScope.ColorUtilsCompanion(operations4);
                                            Operation.CopySlotTableToAnchorLocation copySlotTableToAnchorLocation2 = Operation.CopySlotTableToAnchorLocation.INSTANCE;
                                            String str2 = str;
                                            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion3, Operation.ObjectParameter.FlutterError(0), movableContentState);
                                            Operation.CopySlotTableToAnchorLocation copySlotTableToAnchorLocation3 = Operation.CopySlotTableToAnchorLocation.INSTANCE;
                                            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion3, Operation.ObjectParameter.FlutterError(1), compositionContext);
                                            Operation.CopySlotTableToAnchorLocation copySlotTableToAnchorLocation4 = Operation.CopySlotTableToAnchorLocation.INSTANCE;
                                            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion3, Operation.ObjectParameter.FlutterError(3), movableContentStateReferenceComponent1);
                                            Operation.CopySlotTableToAnchorLocation copySlotTableToAnchorLocation5 = Operation.CopySlotTableToAnchorLocation.INSTANCE;
                                            MovableContentStateReference movableContentStateReference2 = movableContentStateReference;
                                            Operations.WriteScope.FlutterError(operationsColorUtilsCompanion3, Operation.ObjectParameter.FlutterError(2), movableContentStateReference2);
                                            if (operations4.ToggleMessage == Operations.ColorUtils(copySlotTableToAnchorLocation.getColorUtilsCompanion()) && operations4.WakelockPlusApi == Operations.ColorUtils(copySlotTableToAnchorLocation.getIsEnabledMessage())) {
                                                SlotReader slotReaderFlutterError = slotTable.FlutterError();
                                                try {
                                                    SlotReader slotReader2 = composerImpl.ITrustedWebActivityService;
                                                    int[] iArr = composerImpl.IEngagementSignalsCallback_Parcel;
                                                    IntMap<PersistentCompositionLocalMap> intMap = composerImpl.ITrustedWebActivityCallback_Parcel;
                                                    composerImpl.IEngagementSignalsCallback_Parcel = null;
                                                    composerImpl.ITrustedWebActivityCallback_Parcel = null;
                                                    try {
                                                        composerImpl.ITrustedWebActivityService = slotReaderFlutterError;
                                                        int iColorUtils3 = slotTable.ColorUtils(anchor);
                                                        slotReaderFlutterError.IsEnabledMessageCompanion(iColorUtils3);
                                                        composerImpl.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 = iColorUtils3;
                                                        ChangeList changeList6 = new ChangeList();
                                                        ComposerChangeListWriter composerChangeListWriter6 = composerImpl.FlutterError;
                                                        ChangeList changeList7 = composerChangeListWriter6.IsEnabledMessage;
                                                        try {
                                                            composerChangeListWriter6.IsEnabledMessage = changeList6;
                                                            ComposerChangeListWriter composerChangeListWriter7 = composerImpl.FlutterError;
                                                            boolean z2 = composerChangeListWriter7.IsEnabledMessageCompanion;
                                                            try {
                                                                composerChangeListWriter7.IsEnabledMessageCompanion = false;
                                                                colorUtilsCompanion = movableContentStateReference2.getColorUtilsCompanion();
                                                                colorUtilsCompanion2 = movableContentStateReferenceComponent1.getColorUtilsCompanion();
                                                                i2 = slotReaderFlutterError.ColorUtils;
                                                                z = z2;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                slotReader = slotReaderFlutterError;
                                                                z = z2;
                                                            }
                                                            try {
                                                                composerImpl.FlutterError(colorUtilsCompanion, colorUtilsCompanion2, Integer.valueOf(i2), movableContentStateReference2.IsEnabledMessageCompanion, new Function0<Unit>() { // from class: androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$2$1$1$1$1
                                                                    @Override // kotlin.jvm.functions.Function0
                                                                    public final /* synthetic */ Unit invoke() {
                                                                        FlutterError();
                                                                        return Unit.INSTANCE;
                                                                    }

                                                                    public final void FlutterError() {
                                                                        composerImpl.IsEnabledMessage(movableContentStateReferenceComponent1.IsEnabledMessageCompanion(), movableContentStateReferenceComponent1.getFlutterError(), movableContentStateReferenceComponent1.getWakelockPlusApi(), true);
                                                                    }

                                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                                    {
                                                                        super(0);
                                                                    }
                                                                });
                                                                try {
                                                                    composerChangeListWriter7.IsEnabledMessageCompanion = z;
                                                                    try {
                                                                        composerChangeListWriter6.IsEnabledMessage = changeList7;
                                                                        composerImpl.FlutterError.IsEnabledMessage.FlutterError(changeList6, intRef);
                                                                        Unit unit = Unit.INSTANCE;
                                                                        try {
                                                                            composerImpl.ITrustedWebActivityService = slotReader2;
                                                                            composerImpl.IEngagementSignalsCallback_Parcel = iArr;
                                                                            composerImpl.ITrustedWebActivityCallback_Parcel = intMap;
                                                                            Unit unit2 = Unit.INSTANCE;
                                                                            slotReaderFlutterError.FlutterError = true;
                                                                            slotReaderFlutterError.WakelockPlusApiCodec.ColorUtils(slotReaderFlutterError, slotReaderFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            slotReader = slotReaderFlutterError;
                                                                            slotReader.FlutterError = true;
                                                                            slotReader.WakelockPlusApiCodec.ColorUtils(slotReader, slotReader.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        slotReader = slotReaderFlutterError;
                                                                        try {
                                                                            composerImpl.ITrustedWebActivityService = slotReader2;
                                                                            composerImpl.IEngagementSignalsCallback_Parcel = iArr;
                                                                            composerImpl.ITrustedWebActivityCallback_Parcel = intMap;
                                                                            throw th;
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            slotReader.FlutterError = true;
                                                                            slotReader.WakelockPlusApiCodec.ColorUtils(slotReader, slotReader.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    slotReader = slotReaderFlutterError;
                                                                    try {
                                                                        composerChangeListWriter6.IsEnabledMessage = changeList7;
                                                                        throw th;
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        composerImpl.ITrustedWebActivityService = slotReader2;
                                                                        composerImpl.IEngagementSignalsCallback_Parcel = iArr;
                                                                        composerImpl.ITrustedWebActivityCallback_Parcel = intMap;
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                slotReader = slotReaderFlutterError;
                                                                try {
                                                                    composerChangeListWriter7.IsEnabledMessageCompanion = z;
                                                                    throw th;
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    composerChangeListWriter6.IsEnabledMessage = changeList7;
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th9) {
                                                            th = th9;
                                                            slotReader = slotReaderFlutterError;
                                                        }
                                                    } catch (Throwable th10) {
                                                        th = th10;
                                                        slotReader = slotReaderFlutterError;
                                                    }
                                                } catch (Throwable th11) {
                                                    th = th11;
                                                    slotReader = slotReaderFlutterError;
                                                }
                                            }
                                            StringBuilder sb4 = new StringBuilder();
                                            int colorUtilsCompanion4 = copySlotTableToAnchorLocation.getColorUtilsCompanion();
                                            int i14 = 0;
                                            for (int i15 = 0; i15 < colorUtilsCompanion4; i15++) {
                                                if ((operations4.ToggleMessage & (1 << i15)) != 0) {
                                                    if (i14 > 0) {
                                                        sb4.append(", ");
                                                    }
                                                    sb4.append(copySlotTableToAnchorLocation.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i15)));
                                                    i14++;
                                                }
                                            }
                                            String string3 = sb4.toString();
                                            Intrinsics.checkNotNullExpressionValue(string3, "");
                                            StringBuilder sb5 = new StringBuilder();
                                            int isEnabledMessage4 = copySlotTableToAnchorLocation.getIsEnabledMessage();
                                            int i16 = 0;
                                            int i17 = 0;
                                            while (i16 < isEnabledMessage4) {
                                                if (((1 << i16) & operations4.WakelockPlusApi) != 0) {
                                                    if (i14 > 0) {
                                                        sb5.append(", ");
                                                    }
                                                    operations = operations4;
                                                    sb5.append(copySlotTableToAnchorLocation.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i16)));
                                                    i17++;
                                                } else {
                                                    operations = operations4;
                                                }
                                                i16++;
                                                operations4 = operations;
                                            }
                                            String string4 = sb5.toString();
                                            Intrinsics.checkNotNullExpressionValue(string4, "");
                                            StringBuilder sb6 = new StringBuilder("Error while pushing ");
                                            sb6.append(copySlotTableToAnchorLocation);
                                            sb6.append(". Not all arguments were provided. Missing ");
                                            sb6.append(i14);
                                            sb6.append(" int arguments (");
                                            sb6.append(string3);
                                            sb6.append(") and ");
                                            sb6.append(i17);
                                            sb6.append(" object arguments (");
                                            sb6.append(string4);
                                            sb6.append(str2);
                                            throw new IllegalStateException(sb6.toString().toString());
                                        }
                                        try {
                                            if (Intrinsics.areEqual(movableContentStateReferenceComponent1.getToggleMessage(), composerImpl.ICustomTabsServiceDefault)) {
                                                composerImpl.ICustomTabsServiceStub();
                                            }
                                            final SlotReader slotReaderFlutterError2 = movableContentStateReferenceComponent1.getToggleMessage().FlutterError();
                                            try {
                                                slotReaderFlutterError2.IsEnabledMessageCompanion(iColorUtils);
                                                composerImpl.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 = iColorUtils;
                                                final ChangeList changeList8 = new ChangeList();
                                                composerImpl.FlutterError(null, null, null, CollectionsKt.emptyList(), new Function0<Unit>() { // from class: androidx.compose.runtime.ComposerImpl$insertMovableContentGuarded$1$1$1$1
                                                    @Override // kotlin.jvm.functions.Function0
                                                    public final /* synthetic */ Unit invoke() {
                                                        ColorUtilsCompanion();
                                                        return Unit.INSTANCE;
                                                    }

                                                    public final void ColorUtilsCompanion() {
                                                        ComposerChangeListWriter composerChangeListWriter8 = composerImpl.FlutterError;
                                                        ChangeList changeList9 = changeList8;
                                                        ComposerImpl composerImpl4 = composerImpl;
                                                        SlotReader slotReader3 = slotReaderFlutterError2;
                                                        MovableContentStateReference movableContentStateReference3 = movableContentStateReferenceComponent1;
                                                        ChangeList changeList10 = composerChangeListWriter8.IsEnabledMessage;
                                                        try {
                                                            composerChangeListWriter8.IsEnabledMessage = changeList9;
                                                            SlotReader slotReader4 = composerImpl4.ITrustedWebActivityService;
                                                            int[] iArr2 = composerImpl4.IEngagementSignalsCallback_Parcel;
                                                            IntMap<PersistentCompositionLocalMap> intMap2 = composerImpl4.ITrustedWebActivityCallback_Parcel;
                                                            composerImpl4.IEngagementSignalsCallback_Parcel = null;
                                                            composerImpl4.ITrustedWebActivityCallback_Parcel = null;
                                                            try {
                                                                composerImpl4.ITrustedWebActivityService = slotReader3;
                                                                ComposerChangeListWriter composerChangeListWriter9 = composerImpl4.FlutterError;
                                                                boolean z3 = composerChangeListWriter9.IsEnabledMessageCompanion;
                                                                try {
                                                                    composerChangeListWriter9.IsEnabledMessageCompanion = false;
                                                                    composerImpl4.IsEnabledMessage(movableContentStateReference3.IsEnabledMessageCompanion(), movableContentStateReference3.getFlutterError(), movableContentStateReference3.getWakelockPlusApi(), true);
                                                                    composerChangeListWriter9.IsEnabledMessageCompanion = z3;
                                                                    Unit unit3 = Unit.INSTANCE;
                                                                } catch (Throwable th12) {
                                                                    composerChangeListWriter9.IsEnabledMessageCompanion = z3;
                                                                    throw th12;
                                                                }
                                                            } finally {
                                                                composerImpl4.ITrustedWebActivityService = slotReader4;
                                                                composerImpl4.IEngagementSignalsCallback_Parcel = iArr2;
                                                                composerImpl4.ITrustedWebActivityCallback_Parcel = intMap2;
                                                            }
                                                        } finally {
                                                            composerChangeListWriter8.IsEnabledMessage = changeList10;
                                                        }
                                                    }

                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }
                                                });
                                                composerImpl.FlutterError.IsEnabledMessage.FlutterError(changeList8, intRef);
                                                Unit unit3 = Unit.INSTANCE;
                                                slotReaderFlutterError2.FlutterError = true;
                                                slotReaderFlutterError2.WakelockPlusApiCodec.ColorUtils(slotReaderFlutterError2, slotReaderFlutterError2.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                            } catch (Throwable th12) {
                                                slotReaderFlutterError2.FlutterError = true;
                                                slotReaderFlutterError2.WakelockPlusApiCodec.ColorUtils(slotReaderFlutterError2, slotReaderFlutterError2.WakelockPlusApiCompanionExternalSyntheticLambda1);
                                                throw th12;
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            composerChangeListWriter = composerChangeListWriter2;
                                            changeList = changeList2;
                                            composerChangeListWriter.IsEnabledMessage = changeList;
                                            throw th;
                                        }
                                        composerImpl.FlutterError.IsEnabledMessage.ColorUtils.ColorUtils(Operation.SkipToEndOfCurrentGroup.INSTANCE);
                                        i7 = i9 + 1;
                                        i6 = 1;
                                        i4 = 0;
                                        list = p0;
                                        size2 = i8;
                                        composerChangeListWriter3 = composerChangeListWriter2;
                                        changeList4 = changeList2;
                                    }
                                } catch (Throwable th14) {
                                    th = th14;
                                    composerImpl2 = composerImpl;
                                    composerChangeListWriter = composerChangeListWriter2;
                                    changeList = changeList2;
                                    composerChangeListWriter.IsEnabledMessage = changeList;
                                    throw th;
                                }
                            }
                            StringBuilder sb7 = new StringBuilder();
                            int colorUtilsCompanion5 = determineMovableContentNodeIndex.getColorUtilsCompanion();
                            int i18 = 0;
                            for (int i19 = 0; i19 < colorUtilsCompanion5; i19++) {
                                if (((1 << i19) & operations2.ToggleMessage) != 0) {
                                    if (i18 > 0) {
                                        sb7.append(", ");
                                    }
                                    sb7.append(determineMovableContentNodeIndex.IsEnabledMessageCompanion(Operation.IntParameter.IsEnabledMessage(i19)));
                                    i18++;
                                }
                            }
                            String string5 = sb7.toString();
                            Intrinsics.checkNotNullExpressionValue(string5, "");
                            StringBuilder sb8 = new StringBuilder();
                            int isEnabledMessage5 = determineMovableContentNodeIndex.getIsEnabledMessage();
                            composerImpl2 = composerImpl;
                            int i20 = 0;
                            int i21 = 0;
                            while (i21 < isEnabledMessage5) {
                                try {
                                    if (((1 << i21) & operations2.WakelockPlusApi) != 0) {
                                        if (i18 > 0) {
                                            sb8.append(", ");
                                        }
                                        i = isEnabledMessage5;
                                        sb8.append(determineMovableContentNodeIndex.ColorUtilsCompanion(Operation.ObjectParameter.FlutterError(i21)));
                                        i20++;
                                    } else {
                                        i = isEnabledMessage5;
                                    }
                                    i21++;
                                    isEnabledMessage5 = i;
                                } catch (Throwable th15) {
                                    th = th15;
                                    composerChangeListWriter = composerChangeListWriter2;
                                    changeList = changeList2;
                                    composerChangeListWriter.IsEnabledMessage = changeList;
                                    throw th;
                                }
                            }
                            String string6 = sb8.toString();
                            Intrinsics.checkNotNullExpressionValue(string6, "");
                            StringBuilder sb9 = new StringBuilder("Error while pushing ");
                            sb9.append(determineMovableContentNodeIndex);
                            sb9.append(". Not all arguments were provided. Missing ");
                            sb9.append(i18);
                            sb9.append(" int arguments (");
                            sb9.append(string5);
                            sb9.append(") and ");
                            sb9.append(i20);
                            sb9.append(" object arguments (");
                            sb9.append(string6);
                            sb9.append(").");
                            throw new IllegalStateException(sb9.toString().toString());
                        } catch (Throwable th16) {
                            th = th16;
                            composerImpl2 = composerImpl;
                            composerChangeListWriter2 = composerChangeListWriter3;
                            changeList2 = changeList4;
                        }
                    }
                    composerChangeListWriter2 = composerChangeListWriter3;
                    changeList2 = changeList4;
                } catch (Throwable th17) {
                    th = th17;
                    composerChangeListWriter = composerChangeListWriter3;
                    changeList = changeList4;
                }
                try {
                    ComposerChangeListWriter composerChangeListWriter8 = composerImpl.FlutterError;
                    composerChangeListWriter8.IsEnabledMessage.ColorUtils.ColorUtils(Operation.EndMovableContentPlacement.INSTANCE);
                    composerChangeListWriter8.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                    composerImpl.FlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1 = 0;
                    composerChangeListWriter2.IsEnabledMessage = changeList2;
                    composerImpl.ICustomTabsService_Parcel();
                    Unit unit4 = Unit.INSTANCE;
                } catch (Throwable th18) {
                    th = th18;
                    composerChangeListWriter = composerChangeListWriter2;
                    changeList = changeList2;
                    composerChangeListWriter.IsEnabledMessage = changeList;
                    throw th;
                }
            } catch (Throwable th19) {
                th = th19;
                composerImpl3 = composerImpl;
                composerImpl3.IEngagementSignalsCallbackDefault();
                throw th;
            }
        } catch (Throwable th20) {
            th = th20;
            composerImpl3.IEngagementSignalsCallbackDefault();
            throw th;
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void ColorUtils() {
        synchronized (this.ICustomTabsCallback) {
            try {
                ColorUtils(this.IsEnabledMessage);
                CoroutineDebuggingKt();
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            } finally {
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void IsEnabledMessage() {
        synchronized (this.ICustomTabsCallback) {
            try {
                if (this.ICustomTabsCallbackDefault.ColorUtils.Messages_gKt != 0) {
                    ColorUtils(this.ICustomTabsCallbackDefault);
                }
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            } finally {
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void WakelockPlusApi() {
        synchronized (this.ICustomTabsCallback) {
            try {
                this.ToggleMessageCompanion.ITrustedWebActivityCallback_Parcel = null;
                if (!this.FlutterError.isEmpty()) {
                    new RememberEventDispatcher(this.FlutterError).IsEnabledMessage();
                }
                Unit unit = Unit.INSTANCE;
                Unit unit2 = Unit.INSTANCE;
            } finally {
            }
        }
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final void WakelockPlusApiCompanion() {
        RecomposeScopeOwner recomposeScopeOwner;
        synchronized (this.ICustomTabsCallback) {
            for (Object obj : this.ICustomTabsCallbackStubProxy.ColorUtils) {
                RecomposeScopeImpl recomposeScopeImpl = obj instanceof RecomposeScopeImpl ? (RecomposeScopeImpl) obj : null;
                if (recomposeScopeImpl != null && (recomposeScopeOwner = recomposeScopeImpl.Messages_gKt) != null) {
                    recomposeScopeOwner.FlutterError(recomposeScopeImpl, null);
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x002d, code lost:
    
        androidx.compose.runtime.ComposerKt.IsEnabledMessage("Invalid group index".toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        throw new kotlin.KotlinNothingValueException();
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final androidx.compose.runtime.InvalidationResult ColorUtils(androidx.compose.runtime.RecomposeScopeImpl r8, androidx.compose.runtime.Anchor r9, java.lang.Object r10) {
        /*
            r7 = this;
            r0 = r7
        L1:
            java.lang.Object r1 = r0.ICustomTabsCallback
            monitor-enter(r1)
            androidx.compose.runtime.CompositionImpl r2 = r0.WakelockPlusApiCompanionExternalSyntheticLambda0     // Catch: java.lang.Throwable -> L86
            r3 = 0
            if (r2 == 0) goto L4b
            androidx.compose.runtime.SlotTable r4 = r0.ICustomTabsCallbackStubProxy     // Catch: java.lang.Throwable -> L86
            int r5 = r0.WakelockPlusApiCompanioncodec2     // Catch: java.lang.Throwable -> L86
            boolean r6 = r4.WakelockPlusApi     // Catch: java.lang.Throwable -> L86
            r6 = r6 ^ 1
            if (r6 == 0) goto L3c
            if (r5 < 0) goto L2d
            int r6 = r4.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L86
            if (r5 >= r6) goto L2d
            boolean r6 = r4.ColorUtilsCompanion(r9)     // Catch: java.lang.Throwable -> L86
            if (r6 == 0) goto L4b
            int[] r4 = r4.IsEnabledMessage     // Catch: java.lang.Throwable -> L86
            int r4 = androidx.compose.runtime.SlotTableKt.WakelockPlusApi(r4, r5)     // Catch: java.lang.Throwable -> L86
            int r6 = r9.ColorUtilsCompanion     // Catch: java.lang.Throwable -> L86
            if (r5 > r6) goto L4b
            int r4 = r4 + r5
            if (r6 < r4) goto L4c
            goto L4b
        L2d:
            java.lang.String r8 = "Invalid group index"
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.ComposerKt.IsEnabledMessage(r8)     // Catch: java.lang.Throwable -> L86
            kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L86
            r8.<init>()     // Catch: java.lang.Throwable -> L86
            throw r8     // Catch: java.lang.Throwable -> L86
        L3c:
            java.lang.String r8 = "Writer is active"
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.ComposerKt.IsEnabledMessage(r8)     // Catch: java.lang.Throwable -> L86
            kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L86
            r8.<init>()     // Catch: java.lang.Throwable -> L86
            throw r8     // Catch: java.lang.Throwable -> L86
        L4b:
            r2 = r3
        L4c:
            if (r2 != 0) goto L6d
            androidx.compose.runtime.ComposerImpl r4 = r0.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L86
            boolean r4 = r4.IEngagementSignalsCallback     // Catch: java.lang.Throwable -> L86
            if (r4 == 0) goto L60
            androidx.compose.runtime.ComposerImpl r4 = r0.ToggleMessageCompanion     // Catch: java.lang.Throwable -> L86
            boolean r4 = r4.ColorUtils(r8, r10)     // Catch: java.lang.Throwable -> L86
            if (r4 == 0) goto L60
            androidx.compose.runtime.InvalidationResult r8 = androidx.compose.runtime.InvalidationResult.IMMINENT     // Catch: java.lang.Throwable -> L86
            monitor-exit(r1)
            return r8
        L60:
            if (r10 != 0) goto L68
            androidx.compose.runtime.collection.IdentityArrayMap<androidx.compose.runtime.RecomposeScopeImpl, androidx.compose.runtime.collection.IdentityArraySet<java.lang.Object>> r4 = r0.WakelockPlusApiCodec     // Catch: java.lang.Throwable -> L86
            r4.IsEnabledMessageCompanion(r8, r3)     // Catch: java.lang.Throwable -> L86
            goto L6d
        L68:
            androidx.compose.runtime.collection.IdentityArrayMap<androidx.compose.runtime.RecomposeScopeImpl, androidx.compose.runtime.collection.IdentityArraySet<java.lang.Object>> r3 = r0.WakelockPlusApiCodec     // Catch: java.lang.Throwable -> L86
            androidx.compose.runtime.CompositionKt.IsEnabledMessage(r3, r8, r10)     // Catch: java.lang.Throwable -> L86
        L6d:
            monitor-exit(r1)
            if (r2 == 0) goto L72
            r0 = r2
            goto L1
        L72:
            androidx.compose.runtime.CompositionContext r8 = r0.ICustomTabsService
            r9 = r0
            androidx.compose.runtime.ControlledComposition r9 = (androidx.compose.runtime.ControlledComposition) r9
            r8.ColorUtils(r9)
            androidx.compose.runtime.ComposerImpl r8 = r0.ToggleMessageCompanion
            boolean r8 = r8.IEngagementSignalsCallback
            if (r8 == 0) goto L83
            androidx.compose.runtime.InvalidationResult r8 = androidx.compose.runtime.InvalidationResult.DEFERRED
            goto L85
        L83:
            androidx.compose.runtime.InvalidationResult r8 = androidx.compose.runtime.InvalidationResult.SCHEDULED
        L85:
            return r8
        L86:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.ColorUtils(androidx.compose.runtime.RecomposeScopeImpl, androidx.compose.runtime.Anchor, java.lang.Object):androidx.compose.runtime.InvalidationResult");
    }

    private final CompositionObserver ICustomTabsCallbackDefault() {
        CompositionObserverHolder compositionObserverHolder = this.ICustomTabsServiceDefault;
        if (!compositionObserverHolder.IsEnabledMessage) {
            CompositionObserverHolder compositionObserverHolderToggleMessage = this.ICustomTabsService.getToggleMessage();
            CompositionObserver compositionObserver = compositionObserverHolderToggleMessage != null ? compositionObserverHolderToggleMessage.FlutterError : null;
            if (!Intrinsics.areEqual(compositionObserver, compositionObserverHolder.FlutterError)) {
                compositionObserverHolder.FlutterError = compositionObserver;
            }
            return compositionObserver;
        }
        return compositionObserverHolder.FlutterError;
    }

    @Override // androidx.compose.runtime.ReusableComposition
    public final void Messages_gKt() {
        boolean z = this.ICustomTabsCallbackStubProxy.IsEnabledMessageCompanion > 0;
        if (z || (true ^ this.FlutterError.isEmpty())) {
            Trace trace = Trace.INSTANCE;
            Trace.IsEnabledMessageCompanion("Compose:deactivate");
            try {
                RememberEventDispatcher rememberEventDispatcher = new RememberEventDispatcher(this.FlutterError);
                if (z) {
                    this.ColorUtilsCompanion.ColorUtilsCompanion();
                    SlotWriter slotWriterColorUtils = this.ICustomTabsCallbackStubProxy.ColorUtils();
                    try {
                        ComposerKt.IsEnabledMessageCompanion(slotWriterColorUtils, rememberEventDispatcher);
                        Unit unit = Unit.INSTANCE;
                        slotWriterColorUtils.IsEnabledMessageCompanion();
                        this.ColorUtilsCompanion.WakelockPlusApiCompanion();
                        rememberEventDispatcher.ColorUtilsCompanion();
                    } catch (Throwable th) {
                        slotWriterColorUtils.IsEnabledMessageCompanion();
                        throw th;
                    }
                }
                rememberEventDispatcher.IsEnabledMessage();
                Unit unit2 = Unit.INSTANCE;
            } finally {
                Trace trace2 = Trace.INSTANCE;
                Trace.ColorUtilsCompanion();
            }
        }
        this._BOUNDARY.IsEnabledMessageCompanion.ColorUtils();
        this.ToggleMessage.IsEnabledMessageCompanion.ColorUtils();
        IdentityArrayMap<RecomposeScopeImpl, IdentityArraySet<Object>> identityArrayMap = this.WakelockPlusApiCodec;
        identityArrayMap.IsEnabledMessageCompanion = 0;
        ArraysKt.fill$default(identityArrayMap.ColorUtils, (Object) null, 0, 0, 6, (Object) null);
        ArraysKt.fill$default(identityArrayMap.FlutterError, (Object) null, 0, 0, 6, (Object) null);
        this.IsEnabledMessage.ColorUtils.IsEnabledMessageCompanion();
        this.ToggleMessageCompanion.IEngagementSignalsCallbackStubProxy();
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final InvalidationResult FlutterError(RecomposeScopeImpl p0, Object p1) {
        CompositionImpl compositionImpl;
        if ((p0.FlutterError & 2) != 0) {
            p0.FlutterError |= 4;
        }
        Anchor anchor = p0.IsEnabledMessage;
        if (anchor == null || anchor.ColorUtilsCompanion == Integer.MIN_VALUE) {
            return InvalidationResult.IGNORED;
        }
        if (!this.ICustomTabsCallbackStubProxy.ColorUtilsCompanion(anchor)) {
            synchronized (this.ICustomTabsCallback) {
                compositionImpl = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            if (compositionImpl != null && compositionImpl.ToggleMessageCompanion.IEngagementSignalsCallback && compositionImpl.ToggleMessageCompanion.ColorUtils(p0, p1)) {
                return InvalidationResult.IMMINENT;
            }
            return InvalidationResult.IGNORED;
        }
        if (p0.ColorUtils == null) {
            return InvalidationResult.IGNORED;
        }
        return ColorUtils(p0, anchor, p1);
    }

    @Override // androidx.compose.runtime.ControlledComposition
    public final boolean ToggleMessage() {
        return this.ToggleMessageCompanion.IEngagementSignalsCallback;
    }

    @Override // androidx.compose.runtime.ReusableComposition
    public final void FlutterError(Function2<? super Composer, ? super Integer, Unit> p0) {
        ComposerImpl composerImpl = this.ToggleMessageCompanion;
        composerImpl.ITrustedWebActivityServiceStubProxy = 100;
        composerImpl.ITrustedWebActivityServiceStub = true;
        ColorUtils(p0);
        ComposerImpl composerImpl2 = this.ToggleMessageCompanion;
        if (composerImpl2.IEngagementSignalsCallback || composerImpl2.ITrustedWebActivityServiceStubProxy != 100) {
            throw new IllegalArgumentException("Cannot disable reuse from root if it was caused by other groups".toString());
        }
        composerImpl2.ITrustedWebActivityServiceStubProxy = -1;
        composerImpl2.ITrustedWebActivityServiceStub = false;
    }

    @Override // androidx.compose.runtime.RecomposeScopeOwner
    public final void ArtificialStackFrames() {
        this.ICustomTabsCallbackStub = true;
    }

    @Override // androidx.compose.runtime.Composition
    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getWakelockPlusApiCompanion() {
        return this.WakelockPlusApiCompanion;
    }

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final CompositionObserverHolder getICustomTabsServiceDefault() {
        return this.ICustomTabsServiceDefault;
    }
}
