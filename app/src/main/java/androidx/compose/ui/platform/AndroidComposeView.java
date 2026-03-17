package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.os.Trace;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.ViewTranslationCallback;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.ObserverHandle;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.SessionMutex;
import androidx.compose.ui.autofill.AndroidAutofill;
import androidx.compose.ui.autofill.AndroidAutofill_androidKt;
import androidx.compose.ui.autofill.Autofill;
import androidx.compose.ui.autofill.AutofillCallback;
import androidx.compose.ui.autofill.AutofillTree;
import androidx.compose.ui.draganddrop.ComposeDragShadowBuilder;
import androidx.compose.ui.draganddrop.DragAndDropManager;
import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusOwner;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTransactionManager;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Api26Bitmap$$ExternalSyntheticApiModelOutline0;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManager;
import androidx.compose.ui.input.InputModeManagerImpl;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierKt;
import androidx.compose.ui.input.pointer.MotionEventAdapter;
import androidx.compose.ui.input.pointer.PointerIcon;
import androidx.compose.ui.input.pointer.PointerIconService;
import androidx.compose.ui.input.pointer.PointerInputEvent;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import androidx.compose.ui.input.pointer.PointerInputEventProcessor;
import androidx.compose.ui.input.pointer.PointerInputEventProcessorKt;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.ui.input.pointer.PositionCalculator;
import androidx.compose.ui.input.pointer.ProcessResult;
import androidx.compose.ui.input.rotary.RotaryInputModifierKt;
import androidx.compose.ui.input.rotary.RotaryScrollEvent;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.layout.RootMeasurePolicy;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.DepthSortedSetsForDifferentPasses;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LayoutTreeConsistencyChecker;
import androidx.compose.ui.node.MeasureAndLayoutDelegate;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.node.RootForTest;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.ViewLayer;
import androidx.compose.ui.platform.ViewRootForTest;
import androidx.compose.ui.semantics.EmptySemanticsElement;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.text.font.Font;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyResolver_androidKt;
import androidx.compose.ui.text.input.InputEventCallback2;
import androidx.compose.ui.text.input.RecordingInputConnection;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.input.TextInputServiceAndroid_androidKt;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.view.C0311ViewTreeLifecycleOwner;
import androidx.view.C0326ViewTreeSavedStateRegistryOwner;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.SavedStateRegistryOwner;
import com.tencent.youtu.sdkkitframework.common.ErrorCode;
import io.flutter.embedding.android.KeyboardMap;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u009e\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 Þ\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0006ß\u0002Þ\u0002à\u0002B\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u0014\u001a\u00020\u001c2\u0006\u0010\u0007\u001a\u00020\u0015H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u001dJ1\u0010\u001a\u001a\u00020!2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000e0\u001e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000e0 H\u0016¢\u0006\u0004\b\u001a\u0010\"J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020#H\u0014¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020*H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020*H\u0016¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020&H\u0016¢\u0006\u0004\b.\u0010(J!\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020/H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u0004\u0018\u00010/2\u0006\u00102\u001a\u00020\u0015¢\u0006\u0004\b3\u00104J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u0002052\u0006\u0010\t\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0014\u00106J\u001c\u00100\u001a\u0004\u0018\u0001082\u0006\u0010\u0007\u001a\u000207H\u0016ø\u0001\u0000¢\u0006\u0004\b0\u00109J\u0017\u0010;\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u001a\u0010>\u001a\u00020=2\u0006\u0010\u0007\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b>\u0010?J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u000205H\u0002¢\u0006\u0004\b\u001a\u0010@J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u000205H\u0002¢\u0006\u0004\b\u0012\u0010@J\u0017\u0010\u0014\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020&H\u0002¢\u0006\u0004\b\u0014\u0010(J\u0017\u00100\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020&H\u0002¢\u0006\u0004\b0\u0010(J\u0017\u0010\u0012\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020&H\u0002¢\u0006\u0004\b\u0012\u0010(J\u001a\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0013J\u001a\u00100\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020AH\u0016ø\u0001\u0000¢\u0006\u0004\b0\u0010BJ\"\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u0002052\u0006\u0010\t\u001a\u00020CH\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010DJ\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0012\u0010EJ\u001f\u00100\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020!2\u0006\u0010\t\u001a\u00020\u0016H\u0000¢\u0006\u0004\b0\u0010FJ\u000f\u0010G\u001a\u00020\u000eH\u0014¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020\u0016H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020KH\u0014¢\u0006\u0004\bL\u0010MJ\u0019\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010\u0007\u001a\u00020NH\u0016¢\u0006\u0004\bP\u0010QJ/\u0010W\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020R2\u0006\u0010\t\u001a\u00020S2\u000e\u0010V\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010U0TH\u0016¢\u0006\u0004\bW\u0010XJ\u0017\u00100\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u000205H\u0016¢\u0006\u0004\b0\u0010@J\u000f\u0010Y\u001a\u00020\u000eH\u0014¢\u0006\u0004\bY\u0010HJ\u0017\u0010Z\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020#H\u0014¢\u0006\u0004\bZ\u0010%J\u000f\u0010[\u001a\u00020\u000eH\u0016¢\u0006\u0004\b[\u0010HJ)\u0010\\\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u00152\b\u0010V\u001a\u0004\u0018\u00010:H\u0014¢\u0006\u0004\b\\\u0010]J7\u0010`\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010V\u001a\u00020\u00152\u0006\u0010^\u001a\u00020\u00152\u0006\u0010_\u001a\u00020\u0015H\u0014¢\u0006\u0004\b`\u0010aJ\u0017\u0010>\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u000205H\u0016¢\u0006\u0004\b>\u0010@J\u001f\u0010b\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\u0015H\u0014¢\u0006\u0004\bb\u0010cJ!\u0010e\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010d2\u0006\u0010\t\u001a\u00020\u0015H\u0016¢\u0006\u0004\be\u0010fJ/\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u0002052\u0006\u0010\t\u001a\u00020\u00162\u0006\u0010V\u001a\u00020\u00162\u0006\u0010^\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010gJ'\u00100\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u0002052\u0006\u0010\t\u001a\u00020\u00162\u0006\u0010V\u001a\u00020\u0016H\u0016¢\u0006\u0004\b0\u0010hJ\u0017\u0010j\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020iH\u0016¢\u0006\u0004\bj\u0010kJ\u0017\u0010l\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0015H\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u00020\u000eH\u0016¢\u0006\u0004\bn\u0010HJ\u001f\u0010q\u001a\u00020\u000e2\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010p0oH\u0016¢\u0006\u0004\bq\u0010rJ\u0017\u0010s\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0016H\u0016¢\u0006\u0004\bs\u0010EJ\u000f\u0010t\u001a\u00020\u000eH\u0002¢\u0006\u0004\bt\u0010HJ\u000f\u0010u\u001a\u00020\u000eH\u0002¢\u0006\u0004\bu\u0010HJ\u0017\u00100\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020!H\u0000¢\u0006\u0004\b0\u0010vJ\u001d\u0010\u0012\u001a\u00020\u000e2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u000e0 H\u0016¢\u0006\u0004\b\u0012\u0010wJ\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020xH\u0016¢\u0006\u0004\b\u0012\u0010yJ\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u000205H\u0016¢\u0006\u0004\b\u0014\u0010@J\u0019\u0010z\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u000105H\u0002¢\u0006\u0004\bz\u0010@J\u001a\u00100\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0011H\u0016ø\u0001\u0000¢\u0006\u0004\b0\u0010\u0013J\u001a\u0010\u001a\u001a\u00020=2\u0006\u0010\u0007\u001a\u00020&H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010?J/\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020&2\u0006\u0010\t\u001a\u00020\u00152\u0006\u0010V\u001a\u00020{2\u0006\u0010^\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0014\u0010|J\"\u0010\u007f\u001a\u00020\u000e2\u0012\u0010~\u001a\u000e\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u000e0\u001e¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u0011\u0010\u0081\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0081\u0001\u0010JJA\u0010\u0012\u001a\u00030\u0085\u00012-\u0010\u0007\u001a)\b\u0001\u0012\u0005\u0012\u00030\u0083\u0001\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0085\u00010\u0084\u0001\u0012\u0007\u0012\u0005\u0018\u00010\u0086\u00010\u0082\u0001¢\u0006\u0003\b\u0087\u0001H\u0096@¢\u0006\u0005\b\u0012\u0010\u0088\u0001J\u0011\u0010\u0089\u0001\u001a\u00020\u000eH\u0002¢\u0006\u0005\b\u0089\u0001\u0010HR\u001b\u0010\u0012\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u00100\u001a\u0005\u0018\u00010\u008d\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010\u008e\u0001R\u0017\u0010\u0014\u001a\u00030\u008f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R4\u0010\u001a\u001a\u0004\u0018\u00010}2\b\u0010\u0007\u001a\u0004\u0018\u00010}8C@CX\u0082\u008e\u0002¢\u0006\u0017\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0005\b0\u0010\u0096\u0001R\u0017\u0010>\u001a\u00030\u0097\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001f\u0010z\u001a\u00030\u009a\u00018\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0018\u0010¡\u0001\u001a\u00030\u008a\u00018AX\u0080\u0004¢\u0006\b\u001a\u0006\b\u009f\u0001\u0010 \u0001R\u0019\u0010\u008b\u0001\u001a\u0005\u0018\u00010¢\u00018WX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u001a\u0010£\u0001R\u001f\u0010¨\u0001\u001a\u00030¤\u00018\u0017X\u0097\u0004¢\u0006\u000f\n\u0006\b¥\u0001\u0010¦\u0001\u001a\u0005\b0\u0010§\u0001R\u0018\u0010¬\u0001\u001a\u00030©\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R \u0010\u0092\u0001\u001a\u00030\u00ad\u00018\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u0017\u0010\u0090\u0001\u001a\u00030²\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b>\u0010³\u0001R5\u0010´\u0001\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u000e0\u001e8\u0007@\u0007X\u0087\u000e¢\u0006\u0018\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010\u0080\u0001R\u001e\u0010¥\u0001\u001a\u00020\b8\u0017X\u0097\u0004¢\u0006\u000f\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0005\b\u0014\u0010»\u0001R\u0019\u0010\u0098\u0001\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R*\u0010\u009b\u0001\u001a\u00030¾\u00012\u0007\u0010\u0007\u001a\u00030¾\u00018\u0017@RX\u0097\u000e¢\u0006\u000f\n\u0005\b\u001a\u0010¿\u0001\u001a\u0006\b¡\u0001\u0010À\u0001R\u001e\u0010Â\u0001\u001a\t\u0012\u0004\u0012\u00020!0Á\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u001f\u0010¹\u0001\u001a\u00030Ä\u00018\u0017X\u0097\u0004¢\u0006\u000f\n\u0005\b[\u0010Å\u0001\u001a\u0006\b\u008b\u0001\u0010Æ\u0001R\u0018\u0010¼\u0001\u001a\u00030Ç\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R%\u0010®\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010 0Ê\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010Ë\u0001R \u0010ª\u0001\u001a\u00030Ì\u00018\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\b¬\u0001\u0010Ï\u0001R3\u0010È\u0001\u001a\u00030Ð\u00012\u0007\u0010\u0007\u001a\u00030Ð\u00018W@SX\u0097\u008e\u0002¢\u0006\u0017\n\u0006\bÑ\u0001\u0010\u0093\u0001\u001a\u0006\b¨\u0001\u0010Ò\u0001\"\u0005\b>\u0010Ó\u0001R\u001e\u0010[\u001a\u00030Ô\u00018\u0017X\u0097\u0004¢\u0006\u000f\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0005\bz\u0010×\u0001R\u0019\u0010Õ\u0001\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Ù\u0001R\u0017\u0010Ñ\u0001\u001a\u00030Ú\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bn\u0010Û\u0001R\u001d\u0010Í\u0001\u001a\u00030Ü\u00018\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\b\n\u0006\b\u009f\u0001\u0010Ý\u0001R \u0010ß\u0001\u001a\u00030Þ\u00018\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\b\u009b\u0001\u0010á\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010Ù\u0001R\u0018\u0010\u009f\u0001\u001a\u00030â\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\b¥\u0001\u0010ã\u0001R\u0019\u0010Ø\u0001\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bä\u0001\u0010Ù\u0001R\u0017\u0010n\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bt\u0010Ù\u0001R\u0018\u0010\u0094\u0001\u001a\u00030å\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010æ\u0001R\u0019\u0010ç\u0001\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b°\u0001\u0010Ù\u0001R\u001c\u0010ä\u0001\u001a\u00020\u00118\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\b\n\u0006\bç\u0001\u0010Ý\u0001R)\u0010è\u0001\u001a\u00020{8\u0001@\u0001X\u0081\u000e¢\u0006\u0018\n\u0006\bè\u0001\u0010Ý\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R\u001d\u0010t\u001a\t\u0012\u0004\u0012\u00020!0í\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\bî\u0001\u0010ï\u0001R3\u0010°\u0001\u001a\u00030ð\u00012\u0007\u0010\u0007\u001a\u00030ð\u00018W@SX\u0097\u008e\u0002¢\u0006\u0017\n\u0006\bñ\u0001\u0010\u0093\u0001\u001a\u0006\b\u0098\u0001\u0010ò\u0001\"\u0005\b>\u0010ó\u0001R\u0018\u0010õ\u0001\u001a\u00030ô\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\bõ\u0001\u0010ö\u0001R\u0017\u0010î\u0001\u001a\u00030÷\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bu\u0010ø\u0001R\u0018\u0010ñ\u0001\u001a\u00030ù\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010ú\u0001R \u0010\u0089\u0001\u001a\u00030û\u00018\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\b\u0092\u0001\u0010þ\u0001R\u0017\u0010u\u001a\u00030ÿ\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0080\u0002\u0010\u0081\u0002R\u0019\u0010\u0080\u0002\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¬\u0001\u0010Ù\u0001R\u001e\u0010\u0084\u0002\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002R'\u0010\u0085\u0002\u001a\u0010\u0012\u0004\u0012\u00020}\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u001e8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0085\u0002\u0010µ\u0001R\u0018\u0010\u0082\u0002\u001a\u00030\u0086\u00028WX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0087\u0002R \u0010ü\u0001\u001a\u00030\u0088\u00028\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b\u0084\u0002\u0010\u0089\u0002\u001a\u0006\bÂ\u0001\u0010\u008a\u0002R\u0018\u0010\u008e\u0002\u001a\u00030\u008b\u00028\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u008c\u0002\u0010\u008d\u0002R\"\u0010\u0090\u0002\u001a\u000b\u0012\u0004\u0012\u00020!\u0018\u00010Á\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008f\u0002\u0010Ã\u0001R\u001b\u0010\u008f\u0002\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u0091\u0002R\u0019\u0010\u008c\u0002\u001a\u00020{8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0090\u0002\u0010Ý\u0001R\u001d\u0010\u0092\u0002\u001a\b\u0012\u0004\u0012\u00020\u000e0 8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0018\u0010\u0097\u0002\u001a\u00030\u0094\u00028\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0095\u0002\u0010\u0096\u0002R\u001f\u0010\u009b\u0002\u001a\u0002058\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b\u0098\u0002\u0010\u0099\u0002\u001a\u0006\bª\u0001\u0010\u009a\u0002R\u0018\u0010\u0098\u0002\u001a\u00030\u009c\u00028\u0016X\u0097\u0004¢\u0006\b\n\u0006\b\u009b\u0002\u0010\u009d\u0002R\u0018\u0010\u009e\u0002\u001a\u00030å\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u009e\u0002\u0010æ\u0001R\u0018\u0010\u0095\u0002\u001a\u00030\u009f\u00028\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u0097\u0002\u0010 \u0002R\u0018\u0010¤\u0002\u001a\u00030¡\u00028\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¢\u0002\u0010£\u0002R \u0010¨\u0002\u001a\u00030¥\u00028\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b¤\u0002\u0010¦\u0002\u001a\u0006\bä\u0001\u0010§\u0002R\u0018\u0010ª\u0002\u001a\u00030©\u00028\u0002X\u0083\u0004¢\u0006\b\n\u0006\bª\u0002\u0010«\u0002R \u0010\u00ad\u0002\u001a\u00030¬\u00028\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b\u00ad\u0002\u0010®\u0002\u001a\u0006\b¹\u0001\u0010¯\u0002R'\u0010°\u0002\u001a\u00020\u00168\u0017@\u0017X\u0097\u000e¢\u0006\u0016\n\u0006\b°\u0002\u0010Ù\u0001\u001a\u0005\b±\u0002\u0010J\"\u0005\b²\u0002\u0010ER \u0010¢\u0002\u001a\u00030³\u00028\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b¨\u0002\u0010´\u0002\u001a\u0006\b®\u0001\u0010µ\u0002R \u0010º\u0002\u001a\u00030¶\u00028\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b·\u0002\u0010¸\u0002\u001a\u0006\b¼\u0001\u0010¹\u0002R\u0019\u0010»\u0002\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bº\u0002\u0010Ù\u0001R \u0010·\u0002\u001a\u00030¼\u00028\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\bÍ\u0001\u0010¿\u0002R\"\u0010½\u0002\u001a\n\u0012\u0005\u0012\u00030Á\u00020À\u00028\u0002X\u0083\u0004ø\u0001\u0001¢\u0006\b\n\u0006\b»\u0002\u0010Â\u0002R \u0010Ä\u0002\u001a\u00030Ã\u00028\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\bÄ\u0002\u0010Å\u0002\u001a\u0006\bÑ\u0001\u0010Æ\u0002R\u001a\u0010Ç\u0002\u001a\u00020A8\u0002X\u0083\u0004ø\u0001\u0001¢\u0006\b\n\u0006\bÇ\u0002\u0010È\u0002R\u0017\u0010Ë\u0002\u001a\u00020S8\u0002X\u0083\u0004¢\u0006\b\n\u0006\bÉ\u0002\u0010Ê\u0002R\u0018\u0010É\u0002\u001a\u00030Ì\u00028\u0002X\u0083\u0004¢\u0006\b\n\u0006\bÍ\u0002\u0010Î\u0002R \u0010Ð\u0002\u001a\u00030Ï\u00028\u0017X\u0097\u0004¢\u0006\u0010\n\u0006\bÐ\u0002\u0010Ñ\u0002\u001a\u0006\bÈ\u0001\u0010Ò\u0002R\u001c\u0010Í\u0002\u001a\u0005\u0018\u00010Ó\u00028\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bË\u0002\u0010Ô\u0002R\u001a\u0010Ö\u0002\u001a\u00020A8\u0002X\u0083\u0004ø\u0001\u0001¢\u0006\b\n\u0006\bÕ\u0002\u0010È\u0002R\"\u0010Ù\u0002\u001a\u0004\u0018\u00010}8GX\u0087\u0084\u0002¢\u0006\u0010\n\u0006\b×\u0002\u0010Ø\u0002\u001a\u0006\bç\u0001\u0010\u0095\u0001R\u0019\u0010Õ\u0002\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bÚ\u0002\u0010Ù\u0001R\u0018\u0010Ú\u0002\u001a\u00030Û\u00028WX\u0096\u0004¢\u0006\b\u001a\u0006\bÕ\u0001\u0010Ü\u0002R\u001c\u0010×\u0002\u001a\u00020\u00118\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\b\n\u0006\bÙ\u0002\u0010Ý\u0001R\u001a\u0010Ý\u0002\u001a\u00020A8\u0002X\u0083\u0004ø\u0001\u0001¢\u0006\b\n\u0006\bÖ\u0002\u0010È\u0002\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView;", "Landroid/view/ViewGroup;", "Landroidx/compose/ui/node/Owner;", "Landroidx/compose/ui/platform/ViewRootForTest;", "Landroidx/compose/ui/input/pointer/PositionCalculator;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/content/Context;", "p0", "Lkotlin/coroutines/CoroutineContext;", "p1", "<init>", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)V", "Landroid/util/SparseArray;", "Landroid/view/autofill/AutofillValue;", "", "autofill", "(Landroid/util/SparseArray;)V", "Landroidx/compose/ui/geometry/Offset;", "ColorUtilsCompanion", "(J)J", "IsEnabledMessageCompanion", "", "", "canScrollHorizontally", "(I)Z", "canScrollVertically", "IsEnabledMessage", "(Landroid/view/ViewGroup;)V", "Lkotlin/ULong;", "(I)J", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/Canvas;", "Lkotlin/Function0;", "Landroidx/compose/ui/node/OwnedLayer;", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/node/OwnedLayer;", "Landroid/graphics/Canvas;", "dispatchDraw", "(Landroid/graphics/Canvas;)V", "Landroid/view/MotionEvent;", "dispatchGenericMotionEvent", "(Landroid/view/MotionEvent;)Z", "dispatchHoverEvent", "Landroid/view/KeyEvent;", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "dispatchKeyEventPreIme", "dispatchTouchEvent", "Landroid/view/View;", "ColorUtils", "(ILandroid/view/View;)Landroid/view/View;", "accessibilityId", "findViewByAccessibilityIdTraversal", "(I)Landroid/view/View;", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;Z)V", "Landroidx/compose/ui/input/key/KeyEvent;", "Landroidx/compose/ui/focus/FocusDirection;", "(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/FocusDirection;", "Landroid/graphics/Rect;", "getFocusedRect", "(Landroid/graphics/Rect;)V", "Landroidx/compose/ui/input/pointer/ProcessResult;", "FlutterError", "(Landroid/view/MotionEvent;)I", "(Landroidx/compose/ui/node/LayoutNode;)V", "Landroidx/compose/ui/graphics/Matrix;", "([F)V", "Landroidx/compose/ui/unit/Constraints;", "(Landroidx/compose/ui/node/LayoutNode;J)V", "(Z)V", "(Landroidx/compose/ui/node/OwnedLayer;Z)V", "onAttachedToWindow", "()V", "onCheckIsTextEditor", "()Z", "Landroid/content/res/Configuration;", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroid/view/inputmethod/EditorInfo;", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "", "", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "p2", "onCreateVirtualViewTranslationRequests", "([J[ILjava/util/function/Consumer;)V", "onDetachedFromWindow", "onDraw", "ICustomTabsCallback_Parcel", "onFocusChanged", "(ZILandroid/graphics/Rect;)V", "p3", "p4", "onLayout", "(ZIIII)V", "onMeasure", "(II)V", "Landroid/view/ViewStructure;", "onProvideAutofillVirtualStructure", "(Landroid/view/ViewStructure;I)V", "(Landroidx/compose/ui/node/LayoutNode;ZZZ)V", "(Landroidx/compose/ui/node/LayoutNode;ZZ)V", "Landroidx/lifecycle/LifecycleOwner;", "onResume", "(Landroidx/lifecycle/LifecycleOwner;)V", "onRtlPropertiesChanged", "(I)V", "ICustomTabsServiceStub", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "onVirtualViewTranslationResponses", "(Landroid/util/LongSparseArray;)V", "onWindowFocusChanged", "IEngagementSignalsCallbackStubProxy", "IPostMessageService_Parcel", "(Landroidx/compose/ui/node/OwnedLayer;)Z", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "(Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;)V", "WakelockPlusApiCompanion", "", "(Landroid/view/MotionEvent;IJZ)V", "Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "callback", "setOnViewTreeOwnersAvailable", "(Lkotlin/jvm/functions/Function1;)V", "shouldDelayChildPressedState", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/PlatformTextInputSessionScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IPostMessageServiceStubProxy", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "WakelockPlusApi", "Landroidx/compose/ui/platform/AndroidViewsHandler;", "Landroidx/compose/ui/autofill/AndroidAutofill;", "Landroidx/compose/ui/autofill/AndroidAutofill;", "Landroidx/compose/ui/input/InputModeManagerImpl;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/compose/ui/input/InputModeManagerImpl;", "ArtificialStackFrames", "Landroidx/compose/runtime/MutableState;", "IEngagementSignalsCallbackStub", "()Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "(Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;)V", "Landroidx/compose/ui/platform/WindowInfoImpl;", "WakelockPlusApiCodec", "Landroidx/compose/ui/platform/WindowInfoImpl;", "Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "ICustomTabsServiceStubProxy", "()Landroidx/compose/ui/platform/AndroidAccessibilityManager;", "IEngagementSignalsCallback", "()Landroidx/compose/ui/platform/AndroidViewsHandler;", "ToggleMessage", "Landroidx/compose/ui/autofill/Autofill;", "()Landroidx/compose/ui/autofill/Autofill;", "Landroidx/compose/ui/autofill/AutofillTree;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/autofill/AutofillTree;", "()Landroidx/compose/ui/autofill/AutofillTree;", "Messages_gKt", "Landroidx/compose/ui/graphics/CanvasHolder;", "_CREATION", "Landroidx/compose/ui/graphics/CanvasHolder;", "ToggleMessageCompanion", "Landroidx/compose/ui/platform/AndroidClipboardManager;", "ICustomTabsCallback", "Landroidx/compose/ui/platform/AndroidClipboardManager;", "IEngagementSignalsCallback_Parcel", "()Landroidx/compose/ui/platform/AndroidClipboardManager;", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "configurationChangeObserver", "Lkotlin/jvm/functions/Function1;", "getConfigurationChangeObserver", "()Lkotlin/jvm/functions/Function1;", "setConfigurationChangeObserver", "ICustomTabsCallbackDefault", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "CoroutineDebuggingKt", "I", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/unit/Density;", "()Landroidx/compose/ui/unit/Density;", "", "_BOUNDARY", "Ljava/util/List;", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "Landroidx/compose/ui/draganddrop/DragAndDropManager;", "()Landroidx/compose/ui/draganddrop/DragAndDropManager;", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "ICustomTabsServiceDefault", "Landroidx/compose/ui/platform/DragAndDropModifierOnDragListener;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/runtime/collection/MutableVector;", "Landroidx/compose/ui/focus/FocusOwner;", "ICustomTabsCallbackStubProxy", "Landroidx/compose/ui/focus/FocusOwner;", "()Landroidx/compose/ui/focus/FocusOwner;", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "ICustomTabsService", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "ICustomTabsCallbackStub", "Landroidx/compose/ui/text/font/Font$ResourceLoader;", "()Landroidx/compose/ui/text/font/Font$ResourceLoader;", "IEngagementSignalsCallbackDefault", "Z", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "Landroidx/compose/ui/unit/IntOffset;", "J", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "ICustomTabsService_Parcel", "Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "()Landroidx/compose/ui/hapticfeedback/HapticFeedback;", "Landroidx/compose/ui/input/InputModeManager;", "()Landroidx/compose/ui/input/InputModeManager;", "IPostMessageServiceDefault", "Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/Modifier;", "IPostMessageService", "lastMatrixRecalculationAnimationTime", "getLastMatrixRecalculationAnimationTime$ui_release", "()J", "setLastMatrixRecalculationAnimationTime$ui_release", "(J)V", "Landroidx/compose/ui/platform/WeakCache;", "ITrustedWebActivityCallbackDefault", "Landroidx/compose/ui/platform/WeakCache;", "Landroidx/compose/ui/unit/LayoutDirection;", "IPostMessageServiceStub", "()Landroidx/compose/ui/unit/LayoutDirection;", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "Landroidx/compose/ui/text/input/TextInputServiceAndroid;", "ITrustedWebActivityCallback", "Landroidx/compose/ui/text/input/TextInputServiceAndroid;", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "Landroidx/compose/ui/platform/CalculateMatrixToWindow;", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "Landroidx/compose/ui/node/MeasureAndLayoutDelegate;", "Landroidx/compose/ui/modifier/ModifierLocalManager;", "ITrustedWebActivityCallbackStubProxy", "Landroidx/compose/ui/modifier/ModifierLocalManager;", "()Landroidx/compose/ui/modifier/ModifierLocalManager;", "Landroidx/compose/ui/input/pointer/MotionEventAdapter;", "ITrustedWebActivityServiceDefault", "Landroidx/compose/ui/input/pointer/MotionEventAdapter;", "ITrustedWebActivityService", "Landroidx/compose/ui/unit/Constraints;", "ITrustedWebActivityCallbackStub", "ITrustedWebActivityCallback_Parcel", "Landroidx/compose/ui/layout/Placeable$PlacementScope;", "()Landroidx/compose/ui/layout/Placeable$PlacementScope;", "Landroidx/compose/ui/input/pointer/PointerIconService;", "Landroidx/compose/ui/input/pointer/PointerIconService;", "()Landroidx/compose/ui/input/pointer/PointerIconService;", "Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "ITrustedWebActivityService_Parcel", "Landroidx/compose/ui/input/pointer/PointerInputEventProcessor;", "ITrustedWebActivityServiceStubProxy", "INotificationSideChannelDefault", "INotificationSideChannel", "Landroid/view/MotionEvent;", "ITrustedWebActivityServiceStub", "Lkotlin/jvm/functions/Function0;", "Landroidx/compose/ui/platform/AndroidComposeView$resendMotionEventRunnable$1;", "INotificationSideChannelStubProxy", "Landroidx/compose/ui/platform/AndroidComposeView$resendMotionEventRunnable$1;", "INotificationSideChannelStub", "read", "Landroidx/compose/ui/node/LayoutNode;", "()Landroidx/compose/ui/node/LayoutNode;", "INotificationSideChannel_Parcel", "Landroidx/compose/ui/node/RootForTest;", "Landroidx/compose/ui/node/RootForTest;", "RemoteActionCompatParcelizer", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "Landroid/view/ViewTreeObserver$OnScrollChangedListener;", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "write", "Landroidx/compose/ui/semantics/EmptySemanticsElement;", "AudioAttributesImplApi21Parcelizer", "Landroidx/compose/ui/semantics/SemanticsOwner;", "Landroidx/compose/ui/semantics/SemanticsOwner;", "()Landroidx/compose/ui/semantics/SemanticsOwner;", "AudioAttributesCompatParcelizer", "Ljava/lang/Runnable;", "IconCompatParcelizer", "Ljava/lang/Runnable;", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "AudioAttributesImplApi26Parcelizer", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "()Landroidx/compose/ui/node/LayoutNodeDrawScope;", "showLayoutBounds", "getShowLayoutBounds", "setShowLayoutBounds", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "Landroidx/compose/ui/node/OwnerSnapshotObserver;", "()Landroidx/compose/ui/node/OwnerSnapshotObserver;", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "MediaBrowserCompatConnectionCallback", "Landroidx/compose/ui/platform/SoftwareKeyboardController;", "()Landroidx/compose/ui/platform/SoftwareKeyboardController;", "MediaBrowserCompatApi21Impl", "MediaBrowserCompatCallbackHandler", "Landroidx/compose/ui/text/input/TextInputService;", "MediaBrowserCompat", "Landroidx/compose/ui/text/input/TextInputService;", "()Landroidx/compose/ui/text/input/TextInputService;", "Landroidx/compose/ui/SessionMutex;", "Landroidx/compose/ui/platform/AndroidPlatformTextInputSession;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/platform/TextToolbar;", "AudioAttributesImplBaseParcelizer", "Landroidx/compose/ui/platform/TextToolbar;", "()Landroidx/compose/ui/platform/TextToolbar;", "MediaBrowserCompatCustomActionResultReceiver", "[F", "MediaBrowserCompatItemCallback", "[I", "MediaBrowserCompatConnectionCallbackConnectionCallbackInternal", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "MediaBrowserCompatCustomActionCallback", "Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;", "Landroidx/compose/ui/platform/ViewConfiguration;", "MediaBrowserCompatConnectionCallbackConnectionCallbackApi21", "Landroidx/compose/ui/platform/ViewConfiguration;", "()Landroidx/compose/ui/platform/ViewConfiguration;", "Landroidx/compose/ui/platform/DrawChildContainer;", "Landroidx/compose/ui/platform/DrawChildContainer;", "MediaBrowserCompatItemReceiver", "MediaBrowserCompatMediaBrowserImplApi21", "MediaBrowserCompatMediaBrowserImplApi211", "Landroidx/compose/runtime/State;", "MediaBrowserCompatMediaBrowserImpl", "MediaBrowserCompatItemCallbackItemCallbackApi23", "Landroidx/compose/ui/platform/WindowInfo;", "()Landroidx/compose/ui/platform/WindowInfo;", "MediaBrowserCompatMediaBrowserImplApi212", "Companion", "AndroidComposeViewTranslationCallback", "ViewTreeOwners"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidComposeView extends ViewGroup implements Owner, ViewRootForTest, PositionCalculator, DefaultLifecycleObserver {
    private static Method Messages_gKt;
    private static Class<?> ToggleMessage;

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final MutableState IsEnabledMessage;

    /* JADX INFO: renamed from: AudioAttributesCompatParcelizer, reason: from kotlin metadata */
    private final OwnerSnapshotObserver write;

    /* JADX INFO: renamed from: AudioAttributesImplApi21Parcelizer, reason: from kotlin metadata */
    private final SemanticsOwner AudioAttributesCompatParcelizer;
    private final LayoutNodeDrawScope AudioAttributesImplApi26Parcelizer;
    private final TextToolbar AudioAttributesImplBaseParcelizer;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public final MutableVector<Function0<Unit>> ICustomTabsCallback;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private int WakelockPlusApiCodec;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final AndroidComposeViewAccessibilityDelegateCompat WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private final AndroidClipboardManager ArtificialStackFrames;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final CoroutineContext WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final Font.ResourceLoader ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final FocusOwner _CREATION;

    /* JADX INFO: renamed from: ICustomTabsCallback_Parcel, reason: from kotlin metadata */
    private final DragAndDropManager ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private final MutableState ICustomTabsServiceDefault;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private final DragAndDropModifierOnDragListener CoroutineDebuggingKt;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private final ViewTreeObserver.OnGlobalLayoutListener ICustomTabsService;
    private boolean ICustomTabsServiceStubProxy;
    private final HapticFeedback ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private long ICustomTabsCallbackStubProxy;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private boolean ICustomTabsCallbackStub;
    private final Modifier IEngagementSignalsCallbackStub;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private boolean ICustomTabsServiceStub;

    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from kotlin metadata */
    private boolean IPostMessageService;

    /* JADX INFO: renamed from: INotificationSideChannel, reason: from kotlin metadata */
    private long ITrustedWebActivityService_Parcel;

    /* JADX INFO: renamed from: INotificationSideChannelDefault, reason: from kotlin metadata */
    private List<OwnedLayer> INotificationSideChannel;

    /* JADX INFO: renamed from: INotificationSideChannelStub, reason: from kotlin metadata */
    private final ViewTreeObserver.OnScrollChangedListener INotificationSideChannelStubProxy;

    /* JADX INFO: renamed from: INotificationSideChannelStubProxy, reason: from kotlin metadata */
    private final AndroidComposeView$resendMotionEventRunnable$1 INotificationSideChannelStub;

    /* JADX INFO: renamed from: INotificationSideChannel_Parcel, reason: from kotlin metadata */
    private final RootForTest read;

    /* JADX INFO: renamed from: IPostMessageService, reason: from kotlin metadata */
    private long IPostMessageServiceDefault;

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    private boolean IEngagementSignalsCallbackDefault;

    /* JADX INFO: renamed from: IPostMessageServiceStub, reason: from kotlin metadata */
    private final MutableState IEngagementSignalsCallback_Parcel;

    /* JADX INFO: renamed from: IPostMessageServiceStubProxy, reason: from kotlin metadata */
    private final MeasureAndLayoutDelegate IPostMessageServiceStub;

    /* JADX INFO: renamed from: IPostMessageService_Parcel, reason: from kotlin metadata */
    private final CalculateMatrixToWindow ITrustedWebActivityCallbackDefault;
    private final TextInputServiceAndroid ITrustedWebActivityCallback;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackDefault, reason: from kotlin metadata */
    private final WeakCache<OwnedLayer> IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStub, reason: from kotlin metadata */
    private final PointerIconService ITrustedWebActivityCallbackStubProxy;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStubProxy, reason: from kotlin metadata */
    private final ModifierLocalManager IPostMessageServiceStubProxy;
    private Function1<? super ViewTreeOwners, Unit> ITrustedWebActivityCallback_Parcel;

    /* JADX INFO: renamed from: ITrustedWebActivityService, reason: from kotlin metadata */
    private Constraints ITrustedWebActivityCallbackStub;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceDefault, reason: from kotlin metadata */
    private final MotionEventAdapter IPostMessageService_Parcel;
    private final Function0<Unit> ITrustedWebActivityServiceStub;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceStubProxy, reason: from kotlin metadata */
    private MotionEvent INotificationSideChannelDefault;

    /* JADX INFO: renamed from: ITrustedWebActivityService_Parcel, reason: from kotlin metadata */
    private final PointerInputEventProcessor ITrustedWebActivityServiceStubProxy;
    private final Runnable IconCompatParcelizer;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    Density WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: MediaBrowserCompat, reason: from kotlin metadata */
    private final TextInputService MediaBrowserCompatConnectionCallback;

    /* JADX INFO: renamed from: MediaBrowserCompatApi21Impl, reason: from kotlin metadata */
    private boolean MediaBrowserCompatCallbackHandler;

    /* JADX INFO: renamed from: MediaBrowserCompatCallbackHandler, reason: from kotlin metadata */
    private final AtomicReference<SessionMutex.Session<T>> MediaBrowserCompat;

    /* JADX INFO: renamed from: MediaBrowserCompatConnectionCallback, reason: from kotlin metadata */
    private final SoftwareKeyboardController MediaBrowserCompatApi21Impl;
    private final ViewConfiguration MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;

    /* JADX INFO: renamed from: MediaBrowserCompatConnectionCallbackConnectionCallbackInternal, reason: from kotlin metadata */
    private DrawChildContainer MediaBrowserCompatCustomActionCallback;

    /* JADX INFO: renamed from: MediaBrowserCompatCustomActionCallback, reason: from kotlin metadata */
    private final ViewTreeObserver.OnTouchModeChangeListener MediaBrowserCompatItemCallback;
    private final float[] MediaBrowserCompatCustomActionResultReceiver;

    /* JADX INFO: renamed from: MediaBrowserCompatItemCallback, reason: from kotlin metadata */
    private final int[] MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;

    /* JADX INFO: renamed from: MediaBrowserCompatItemCallbackItemCallbackApi23, reason: from kotlin metadata */
    private boolean MediaBrowserCompatItemReceiver;

    /* JADX INFO: renamed from: MediaBrowserCompatItemReceiver, reason: from kotlin metadata */
    private final float[] MediaBrowserCompatMediaBrowserImplApi21;

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImpl, reason: from kotlin metadata */
    private long MediaBrowserCompatMediaBrowserImplApi211;

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi21, reason: from kotlin metadata */
    private final float[] MediaBrowserCompatMediaBrowserImplApi212;

    /* JADX INFO: renamed from: MediaBrowserCompatMediaBrowserImplApi211, reason: from kotlin metadata */
    private final State MediaBrowserCompatMediaBrowserImpl;
    private final Modifier RemoteActionCompatParcelizer;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    boolean ITrustedWebActivityServiceDefault;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private AndroidViewsHandler ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final WindowInfoImpl FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final AndroidAutofill ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final InputModeManagerImpl IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final AutofillTree Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final AndroidAccessibilityManager WakelockPlusApiCompanion;
    private final List<OwnedLayer> _BOUNDARY;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private final CanvasHolder ToggleMessageCompanion;
    private Function1<? super Configuration, Unit> configurationChangeObserver;
    private long lastMatrixRecalculationAnimationTime;

    /* JADX INFO: renamed from: read, reason: from kotlin metadata */
    private final LayoutNode INotificationSideChannel_Parcel;
    private boolean showLayoutBounds;

    /* JADX INFO: renamed from: write, reason: from kotlin metadata */
    private final EmptySemanticsElement AudioAttributesImplApi21Parcelizer;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int ColorUtils = 8;

    @Override // android.view.View
    protected final void onDraw(Canvas p0) {
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public static final /* synthetic */ void ColorUtilsCompanion(AndroidComposeView androidComposeView, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        Integer num;
        if (Intrinsics.areEqual(str, androidComposeView.WakelockPlusApiCompanionExternalSyntheticLambda0.getColorUtilsCompanion())) {
            Integer num2 = androidComposeView.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError().get(Integer.valueOf(i));
            if (num2 != null) {
                accessibilityNodeInfo.getExtras().putInt(str, num2.intValue());
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, androidComposeView.WakelockPlusApiCompanionExternalSyntheticLambda0.getColorUtils()) || (num = androidComposeView.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion().get(Integer.valueOf(i))) == null) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, num.intValue());
    }

    /* JADX WARN: Type inference failed for: r5v22, types: [androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1] */
    public AndroidComposeView(Context context, CoroutineContext coroutineContext) {
        int iColorUtilsCompanion;
        CalculateMatrixToWindowApi21 calculateMatrixToWindowApi21;
        super(context);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = coroutineContext;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        this.IPostMessageServiceDefault = Offset.Companion.ColorUtilsCompanion();
        this.MediaBrowserCompatCallbackHandler = true;
        this.AudioAttributesImplApi26Parcelizer = new LayoutNodeDrawScope((byte) 0);
        this.WakelockPlusApiCompanioncodec2 = AndroidDensity_androidKt.IsEnabledMessageCompanion(context);
        EmptySemanticsElement emptySemanticsElement = EmptySemanticsElement.INSTANCE;
        this.AudioAttributesImplApi21Parcelizer = emptySemanticsElement;
        this._CREATION = new FocusOwnerImpl(new Function1<Function0<? extends Unit>, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$focusOwner$1
            public final void ColorUtils(Function0<Unit> function0) {
                AndroidComposeView androidComposeView = this.FlutterError;
                if (androidComposeView.ICustomTabsCallback.ColorUtils(function0)) {
                    return;
                }
                androidComposeView.ICustomTabsCallback.FlutterError(function0);
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Function0<? extends Unit> function0) {
                ColorUtils(function0);
                return Unit.INSTANCE;
            }

            {
                super(1);
            }
        });
        DragAndDropModifierOnDragListener dragAndDropModifierOnDragListener = new DragAndDropModifierOnDragListener(new AndroidComposeView$dragAndDropModifierOnDragListener$1(this));
        this.CoroutineDebuggingKt = dragAndDropModifierOnDragListener;
        this.ICustomTabsCallbackDefault = dragAndDropModifierOnDragListener;
        this.FlutterError = new WindowInfoImpl();
        Modifier modifierFlutterError = KeyInputModifierKt.FlutterError(Modifier.INSTANCE, new Function1<KeyEvent, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$keyInputModifier$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(KeyEvent keyEvent) {
                return IsEnabledMessage(keyEvent.ColorUtils);
            }

            public final Boolean IsEnabledMessage(android.view.KeyEvent keyEvent) {
                FocusDirection focusDirectionColorUtils = AndroidComposeView.ColorUtils(keyEvent);
                if (focusDirectionColorUtils != null) {
                    int iIsEnabledMessageCompanion = KeyEvent_androidKt.IsEnabledMessageCompanion(keyEvent);
                    KeyEventType.Companion companion2 = KeyEventType.INSTANCE;
                    if (KeyEventType.IsEnabledMessage(iIsEnabledMessageCompanion, KeyEventType.Companion.ColorUtils())) {
                        return Boolean.valueOf(this.ColorUtilsCompanion.get_CREATION().ColorUtilsCompanion(focusDirectionColorUtils.FlutterError));
                    }
                }
                return Boolean.FALSE;
            }

            {
                super(1);
            }
        });
        this.IEngagementSignalsCallbackStub = modifierFlutterError;
        Modifier modifierColorUtilsCompanion = RotaryInputModifierKt.ColorUtilsCompanion(Modifier.INSTANCE, new Function1<RotaryScrollEvent, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$rotaryInputModifier$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(RotaryScrollEvent rotaryScrollEvent) {
                return Boolean.FALSE;
            }
        });
        this.RemoteActionCompatParcelizer = modifierColorUtilsCompanion;
        this.ToggleMessageCompanion = new CanvasHolder();
        DefaultConstructorMarker defaultConstructorMarker = null;
        LayoutNode layoutNode = new LayoutNode(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, defaultConstructorMarker);
        layoutNode.IsEnabledMessageCompanion(RootMeasurePolicy.INSTANCE);
        layoutNode.ColorUtilsCompanion(this.WakelockPlusApiCompanioncodec2);
        Modifier.Companion companion2 = Modifier.INSTANCE;
        layoutNode.ColorUtilsCompanion(emptySemanticsElement.FlutterError(modifierColorUtilsCompanion).FlutterError(get_CREATION().getColorUtils()).FlutterError(modifierFlutterError).FlutterError(dragAndDropModifierOnDragListener.getColorUtils()));
        this.INotificationSideChannel_Parcel = layoutNode;
        this.read = this;
        this.AudioAttributesCompatParcelizer = new SemanticsOwner(getINotificationSideChannel_Parcel());
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = new AndroidComposeViewAccessibilityDelegateCompat(this);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = androidComposeViewAccessibilityDelegateCompat;
        this.Messages_gKt = new AutofillTree();
        this._BOUNDARY = new ArrayList();
        this.IPostMessageService_Parcel = new MotionEventAdapter();
        this.ITrustedWebActivityServiceStubProxy = new PointerInputEventProcessor(getINotificationSideChannel_Parcel());
        this.configurationChangeObserver = new Function1<Configuration, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$configurationChangeObserver$1
            public final void FlutterError(Configuration configuration) {
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Configuration configuration) {
                FlutterError(configuration);
                return Unit.INSTANCE;
            }
        };
        this.ColorUtils = Build.VERSION.SDK_INT >= 26 ? new AndroidAutofill(this, getMessages_gKt()) : null;
        this.ArtificialStackFrames = new AndroidClipboardManager(context);
        this.WakelockPlusApiCompanion = new AndroidAccessibilityManager(context);
        this.write = new OwnerSnapshotObserver(new AndroidComposeView$snapshotObserver$1(this));
        this.IPostMessageServiceStub = new MeasureAndLayoutDelegate(getINotificationSideChannel_Parcel());
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21 = new AndroidViewConfiguration(android.view.ViewConfiguration.get(context));
        this.ICustomTabsCallbackStubProxy = IntOffsetKt.ColorUtilsCompanion(Integer.MAX_VALUE, Integer.MAX_VALUE);
        this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal = new int[]{0, 0};
        float[] fArrIsEnabledMessage = Matrix.IsEnabledMessage();
        this.MediaBrowserCompatCustomActionResultReceiver = fArrIsEnabledMessage;
        this.MediaBrowserCompatMediaBrowserImplApi21 = Matrix.IsEnabledMessage();
        this.MediaBrowserCompatMediaBrowserImplApi212 = Matrix.IsEnabledMessage();
        this.lastMatrixRecalculationAnimationTime = -1L;
        Offset.Companion companion3 = Offset.ColorUtilsCompanion;
        this.MediaBrowserCompatMediaBrowserImplApi211 = Offset.Companion.IsEnabledMessage();
        this.ICustomTabsServiceStub = true;
        this.IsEnabledMessage = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(null, null, 2, null);
        this.MediaBrowserCompatMediaBrowserImpl = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<ViewTreeOwners>() { // from class: androidx.compose.ui.platform.AndroidComposeView$viewTreeOwners$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final AndroidComposeView.ViewTreeOwners invoke() {
                return this.ColorUtilsCompanion.IEngagementSignalsCallbackStub();
            }

            {
                super(0);
            }
        });
        this.ICustomTabsService = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.IsEnabledMessage.IPostMessageServiceStubProxy();
            }
        };
        this.INotificationSideChannelStubProxy = new ViewTreeObserver.OnScrollChangedListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda3
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.ColorUtilsCompanion.IPostMessageServiceStubProxy();
            }
        };
        this.MediaBrowserCompatItemCallback = new ViewTreeObserver.OnTouchModeChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda4
            @Override // android.view.ViewTreeObserver.OnTouchModeChangeListener
            public final void onTouchModeChanged(boolean z) {
                AndroidComposeView.ColorUtils(this.ColorUtils, z);
            }
        };
        AndroidComposeView androidComposeView = this;
        TextInputServiceAndroid textInputServiceAndroid = new TextInputServiceAndroid(androidComposeView, this);
        this.ITrustedWebActivityCallback = textInputServiceAndroid;
        this.MediaBrowserCompatConnectionCallback = new TextInputService(AndroidComposeView_androidKt.ColorUtilsCompanion().invoke(textInputServiceAndroid));
        this.MediaBrowserCompat = SessionMutex.IsEnabledMessageCompanion();
        this.MediaBrowserCompatApi21Impl = new DelegatingSoftwareKeyboardController(getMediaBrowserCompatConnectionCallback());
        this.ICustomTabsCallback_Parcel = new AndroidFontResourceLoader(context);
        this.ICustomTabsServiceDefault = SnapshotStateKt.IsEnabledMessageCompanion(FontFamilyResolver_androidKt.FlutterError(context), (SnapshotMutationPolicy<FontFamily.Resolver>) SnapshotStateKt.ColorUtils());
        this.WakelockPlusApiCodec = Build.VERSION.SDK_INT >= 31 ? context.getResources().getConfiguration().fontWeightAdjustment : 0;
        this.IEngagementSignalsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(AndroidComposeView_androidKt.ColorUtilsCompanion(context.getResources().getConfiguration()), null, 2, null);
        this.ICustomTabsService_Parcel = new PlatformHapticFeedback(androidComposeView);
        if (isInTouchMode()) {
            InputMode.Companion companion4 = InputMode.INSTANCE;
            iColorUtilsCompanion = InputMode.Companion.ColorUtils();
        } else {
            InputMode.Companion companion5 = InputMode.INSTANCE;
            iColorUtilsCompanion = InputMode.Companion.ColorUtilsCompanion();
        }
        this.IsEnabledMessageCompanion = new InputModeManagerImpl(iColorUtilsCompanion, new Function1<InputMode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeView$_inputModeManager$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Boolean invoke(InputMode inputMode) {
                return FlutterError(inputMode.ColorUtilsCompanion);
            }

            public final Boolean FlutterError(int i) {
                boolean zRequestFocusFromTouch;
                InputMode.Companion companion6 = InputMode.INSTANCE;
                if (InputMode.ColorUtils(i, InputMode.Companion.ColorUtils())) {
                    zRequestFocusFromTouch = this.ColorUtils.isInTouchMode();
                } else {
                    InputMode.Companion companion7 = InputMode.INSTANCE;
                    zRequestFocusFromTouch = InputMode.ColorUtils(i, InputMode.Companion.ColorUtilsCompanion()) ? this.ColorUtils.isInTouchMode() ? this.ColorUtils.requestFocusFromTouch() : true : false;
                }
                return Boolean.valueOf(zRequestFocusFromTouch);
            }

            {
                super(1);
            }
        }, defaultConstructorMarker);
        AndroidComposeView androidComposeView2 = this;
        this.IPostMessageServiceStubProxy = new ModifierLocalManager(androidComposeView2);
        this.AudioAttributesImplBaseParcelizer = new AndroidTextToolbar(androidComposeView);
        this.IEngagementSignalsCallbackStubProxy = new WeakCache<>();
        this.ICustomTabsCallback = new MutableVector<>(new Function0[16]);
        this.INotificationSideChannelStub = new Runnable() { // from class: androidx.compose.ui.platform.AndroidComposeView$resendMotionEventRunnable$1
            @Override // java.lang.Runnable
            public final void run() {
                this.ColorUtils.removeCallbacks(this);
                MotionEvent motionEvent = this.ColorUtils.INotificationSideChannelDefault;
                if (motionEvent != null) {
                    boolean z = motionEvent.getToolType(0) == 3;
                    int actionMasked = motionEvent.getActionMasked();
                    if (z) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i = 7;
                    if (actionMasked != 7 && actionMasked != 9) {
                        i = 2;
                    }
                    AndroidComposeView androidComposeView3 = this.ColorUtils;
                    androidComposeView3.IsEnabledMessageCompanion(motionEvent, i, androidComposeView3.ITrustedWebActivityService_Parcel, false);
                }
            }
        };
        this.IconCompatParcelizer = new Runnable() { // from class: androidx.compose.ui.platform.AndroidComposeView$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeView.ColorUtilsCompanion(this.ColorUtilsCompanion);
            }
        };
        this.ITrustedWebActivityServiceStub = new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView$resendMotionEventOnLayout$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                ColorUtils();
                return Unit.INSTANCE;
            }

            public final void ColorUtils() {
                MotionEvent motionEvent = this.FlutterError.INotificationSideChannelDefault;
                if (motionEvent != null) {
                    int actionMasked = motionEvent.getActionMasked();
                    if (actionMasked == 7 || actionMasked == 9) {
                        this.FlutterError.ITrustedWebActivityService_Parcel = SystemClock.uptimeMillis();
                        AndroidComposeView androidComposeView3 = this.FlutterError;
                        androidComposeView3.post(androidComposeView3.INotificationSideChannelStub);
                    }
                }
            }

            {
                super(0);
            }
        };
        if (Build.VERSION.SDK_INT >= 29) {
            calculateMatrixToWindowApi21 = new CalculateMatrixToWindowApi29();
        } else {
            calculateMatrixToWindowApi21 = new CalculateMatrixToWindowApi21(fArrIsEnabledMessage, defaultConstructorMarker);
        }
        this.ITrustedWebActivityCallbackDefault = calculateMatrixToWindowApi21;
        setWillNotDraw(false);
        setFocusable(true);
        if (Build.VERSION.SDK_INT >= 26) {
            AndroidComposeViewVerificationHelperMethodsO androidComposeViewVerificationHelperMethodsO = AndroidComposeViewVerificationHelperMethodsO.INSTANCE;
            AndroidComposeViewVerificationHelperMethodsO.FlutterError(androidComposeView);
        }
        setFocusableInTouchMode(true);
        setClipChildren(false);
        ViewCompat.ColorUtils(androidComposeView, androidComposeViewAccessibilityDelegateCompat);
        Function1<ViewRootForTest, Unit> function1FlutterError = ViewRootForTest.Companion.FlutterError();
        if (function1FlutterError != null) {
            function1FlutterError.invoke(this);
        }
        setOnDragListener(dragAndDropModifierOnDragListener);
        getINotificationSideChannel_Parcel().IsEnabledMessageCompanion(androidComposeView2);
        if (Build.VERSION.SDK_INT >= 29) {
            AndroidComposeViewForceDarkModeQ androidComposeViewForceDarkModeQ = AndroidComposeViewForceDarkModeQ.INSTANCE;
            AndroidComposeViewForceDarkModeQ.ColorUtils(androidComposeView);
        }
        this.ITrustedWebActivityCallbackStubProxy = new PointerIconService() { // from class: androidx.compose.ui.platform.AndroidComposeView$pointerIconService$1
            private PointerIcon IsEnabledMessage;

            {
                PointerIcon.Companion companion6 = PointerIcon.INSTANCE;
                this.IsEnabledMessage = PointerIcon.Companion.IsEnabledMessageCompanion();
            }

            @Override // androidx.compose.ui.input.pointer.PointerIconService
            public final void ColorUtilsCompanion(PointerIcon p0) {
                if (p0 == null) {
                    PointerIcon.Companion companion6 = PointerIcon.INSTANCE;
                    p0 = PointerIcon.Companion.IsEnabledMessageCompanion();
                }
                this.IsEnabledMessage = p0;
                if (Build.VERSION.SDK_INT >= 24) {
                    AndroidComposeViewVerificationHelperMethodsN androidComposeViewVerificationHelperMethodsN = AndroidComposeViewVerificationHelperMethodsN.INSTANCE;
                    AndroidComposeViewVerificationHelperMethodsN.ColorUtils(this.ColorUtils, this.IsEnabledMessage);
                }
            }
        };
    }

    @Override // androidx.compose.ui.node.Owner
    public final WindowInfo ICustomTabsCallbackStub() {
        return this.FlutterError;
    }

    @Override // androidx.compose.ui.node.Owner
    public final Autofill IsEnabledMessage() {
        return this.ColorUtils;
    }

    public final AndroidViewsHandler IEngagementSignalsCallback() {
        if (this.ColorUtilsCompanion == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            this.ColorUtilsCompanion = androidViewsHandler;
            addView(androidViewsHandler);
        }
        AndroidViewsHandler androidViewsHandler2 = this.ColorUtilsCompanion;
        Intrinsics.checkNotNull(androidViewsHandler2);
        return androidViewsHandler2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final ViewTreeOwners IEngagementSignalsCallbackStub() {
        return (ViewTreeOwners) this.IsEnabledMessage.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.Owner
    public final Placeable.PlacementScope WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return PlaceableKt.IsEnabledMessage(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.ui.platform.PlatformTextInputSessionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object ColorUtilsCompanion(kotlin.jvm.functions.Function2<? super androidx.compose.ui.platform.PlatformTextInputSessionScope, ? super kotlin.coroutines.Continuation<?>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<?> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.ui.platform.AndroidComposeView$textInputSession$1
            if (r0 == 0) goto L14
            r0 = r6
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$1 r0 = (androidx.compose.ui.platform.AndroidComposeView$textInputSession$1) r0
            int r1 = r0.IsEnabledMessage
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.IsEnabledMessage
            int r6 = r6 + r2
            r0.IsEnabledMessage = r6
            goto L19
        L14:
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$1 r0 = new androidx.compose.ui.platform.AndroidComposeView$textInputSession$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.IsEnabledMessageCompanion
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.IsEnabledMessage
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2e
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2e:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.concurrent.atomic.AtomicReference<androidx.compose.ui.SessionMutex$Session<T>> r6 = r4.MediaBrowserCompat
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$2 r2 = new androidx.compose.ui.platform.AndroidComposeView$textInputSession$2
            r2.<init>()
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            r0.IsEnabledMessage = r3
            java.lang.Object r5 = androidx.compose.ui.SessionMutex.ColorUtilsCompanion(r6, r2, r5, r0)
            if (r5 != r1) goto L47
            return r1
        L47:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.ColorUtilsCompanion(kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.ui.node.Owner
    public final FontFamily.Resolver Messages_gKt() {
        return (FontFamily.Resolver) this.ICustomTabsServiceDefault.IsEnabledMessage();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.node.Owner
    public final LayoutDirection WakelockPlusApiCodec() {
        return (LayoutDirection) this.IEngagementSignalsCallback_Parcel.IsEnabledMessage();
    }

    @Override // androidx.compose.ui.node.Owner
    public final InputModeManager WakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // android.view.View
    public final void getFocusedRect(Rect p0) {
        Unit unit;
        androidx.compose.ui.geometry.Rect rectIsEnabledMessageCompanion = get_CREATION().IsEnabledMessageCompanion();
        if (rectIsEnabledMessageCompanion != null) {
            p0.left = MathKt.roundToInt(rectIsEnabledMessageCompanion.getColorUtils());
            p0.top = MathKt.roundToInt(rectIsEnabledMessageCompanion.getFlutterError());
            p0.right = MathKt.roundToInt(rectIsEnabledMessageCompanion.getIsEnabledMessageCompanion());
            p0.bottom = MathKt.roundToInt(rectIsEnabledMessageCompanion.getIsEnabledMessage());
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            super.getFocusedRect(p0);
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner p0) {
        setShowLayoutBounds(Companion.IsEnabledMessageCompanion());
    }

    @Override // android.view.View
    protected final void onFocusChanged(final boolean p0, int p1, Rect p2) {
        super.onFocusChanged(p0, p1, p2);
        FocusTransactionManager focusTransactionManagerIsEnabledMessage = get_CREATION().getIsEnabledMessage();
        focusTransactionManagerIsEnabledMessage.IsEnabledMessage.FlutterError(new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeView.onFocusChanged.1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                IsEnabledMessage();
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage() {
                if (p0) {
                    this.clearFocus();
                } else {
                    this.requestFocus();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        if (focusTransactionManagerIsEnabledMessage.ColorUtils) {
            if (p0) {
                get_CREATION().ColorUtilsCompanion();
                return;
            } else {
                get_CREATION().ColorUtils();
                return;
            }
        }
        try {
            focusTransactionManagerIsEnabledMessage.ColorUtils = true;
            if (p0) {
                get_CREATION().ColorUtilsCompanion();
            } else {
                get_CREATION().ColorUtils();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            FocusTransactionManager.FlutterError(focusTransactionManagerIsEnabledMessage);
        }
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean p0) {
        boolean zIsEnabledMessageCompanion;
        this.FlutterError.FlutterError.IsEnabledMessage(Boolean.valueOf(p0));
        this.IPostMessageService = true;
        super.onWindowFocusChanged(p0);
        if (!p0 || getShowLayoutBounds() == (zIsEnabledMessageCompanion = Companion.IsEnabledMessageCompanion())) {
            return;
        }
        setShowLayoutBounds(zIsEnabledMessageCompanion);
        IsEnabledMessage(getINotificationSideChannel_Parcel());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(android.view.KeyEvent p0) {
        if (isFocused()) {
            WindowInfoImpl.IsEnabledMessageCompanion(PointerKeyboardModifiers.FlutterError(p0.getMetaState()));
            return get_CREATION().FlutterError(KeyEvent.ColorUtils(p0)) || super.dispatchKeyEvent(p0);
        }
        return super.dispatchKeyEvent(p0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(android.view.KeyEvent p0) {
        return (isFocused() && get_CREATION().ColorUtilsCompanion(KeyEvent.ColorUtils(p0))) || super.dispatchKeyEventPreIme(p0);
    }

    @Override // androidx.compose.ui.node.Owner
    public final void ColorUtils(LayoutNode p0) {
        this.IPostMessageServiceStub.ToggleMessage.ColorUtilsCompanion(p0);
        this.ITrustedWebActivityServiceDefault = true;
    }

    @Override // androidx.compose.ui.node.Owner
    public final void ICustomTabsCallback_Parcel() {
        if (this.ITrustedWebActivityServiceDefault) {
            getWrite().ColorUtilsCompanion.FlutterError(new Function1<Object, Boolean>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$clearInvalidObservations$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(Object obj) {
                    Intrinsics.checkNotNull(obj, "");
                    return Boolean.valueOf(!((OwnerScope) obj).WakelockPlusApiCompanionExternalSyntheticLambda0());
                }
            });
            this.ITrustedWebActivityServiceDefault = false;
        }
        AndroidViewsHandler androidViewsHandler = this.ColorUtilsCompanion;
        if (androidViewsHandler != null) {
            IsEnabledMessage(androidViewsHandler);
        }
        while (this.ICustomTabsCallback.ColorUtils != 0) {
            int i = this.ICustomTabsCallback.ColorUtils;
            for (int i2 = 0; i2 < i; i2++) {
                Function0<Unit> function0 = this.ICustomTabsCallback.IsEnabledMessage[i2];
                Function0<Unit>[] function0Arr = this.ICustomTabsCallback.IsEnabledMessage;
                Function0<Unit> function02 = function0Arr[i2];
                function0Arr[i2] = null;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.ICustomTabsCallback.IsEnabledMessageCompanion(0, i);
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public final void ColorUtilsCompanion(Function0<Unit> p0) {
        if (this.ICustomTabsCallback.ColorUtils(p0)) {
            return;
        }
        this.ICustomTabsCallback.FlutterError(p0);
    }

    private final void IsEnabledMessage(ViewGroup p0) {
        int childCount = p0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = p0.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).ICustomTabsCallback_Parcel();
            } else if (childAt instanceof ViewGroup) {
                IsEnabledMessage((ViewGroup) childAt);
            }
        }
    }

    private final void WakelockPlusApiCompanion(LayoutNode p0) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (p0 != null) {
            while (p0 != null && p0.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames == LayoutNode.UsageByParent.InMeasureBlock) {
                if (!this.MediaBrowserCompatItemReceiver) {
                    LayoutNode layoutNode = p0.ToggleMessageCompanion;
                    while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                        layoutNode = layoutNode.ToggleMessageCompanion;
                    }
                    if (layoutNode == null) {
                        break;
                    }
                    long jICustomTabsServiceStubProxy = layoutNode.ICustomTabsCallback_Parcel.getIsEnabledMessage().ICustomTabsServiceStubProxy();
                    if (Constraints.ToggleMessageCompanion(jICustomTabsServiceStubProxy) && Constraints.IsEnabledMessage(jICustomTabsServiceStubProxy)) {
                        break;
                    }
                }
                p0 = p0.ToggleMessageCompanion;
                while (p0 != null && p0.CoroutineDebuggingKt) {
                    p0 = p0.ToggleMessageCompanion;
                }
            }
            if (p0 == getINotificationSideChannel_Parcel()) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public final void ColorUtilsCompanion(boolean p0) {
        Function0<Unit> function0;
        if (this.IPostMessageServiceStub.ToggleMessage.FlutterError() || this.IPostMessageServiceStub.ColorUtils.ColorUtils.ColorUtils != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (p0) {
                try {
                    function0 = this.ITrustedWebActivityServiceStub;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            } else {
                function0 = null;
            }
            if (this.IPostMessageServiceStub.ColorUtils(function0)) {
                requestLayout();
            }
            this.IPostMessageServiceStub.ColorUtils.ColorUtils();
            Unit unit = Unit.INSTANCE;
            Trace.endSection();
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public final void IsEnabledMessageCompanion(LayoutNode p0, boolean p1) {
        this.IPostMessageServiceStub.IsEnabledMessageCompanion(p0, p1);
    }

    @Override // androidx.compose.ui.node.Owner
    public final void IsEnabledMessage(LayoutNode p0, boolean p1, boolean p2, boolean p3) {
        if (p1) {
            if (this.IPostMessageServiceStub.IsEnabledMessage(p0, p2) && p3) {
                WakelockPlusApiCompanion(p0);
                return;
            }
            return;
        }
        if (this.IPostMessageServiceStub.Messages_gKt(p0, p2) && p3) {
            WakelockPlusApiCompanion(p0);
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public final void ColorUtils(LayoutNode p0, boolean p1, boolean p2) {
        if (p1) {
            if (this.IPostMessageServiceStub.FlutterError(p0, p2)) {
                WakelockPlusApiCompanion((LayoutNode) null);
            }
        } else if (this.IPostMessageServiceStub.ColorUtils(p0, p2)) {
            WakelockPlusApiCompanion((LayoutNode) null);
        }
    }

    @Override // androidx.compose.ui.node.Owner
    public final void IsEnabledMessageCompanion(LayoutNode p0) {
        this.IPostMessageServiceStub.ColorUtils.ColorUtils.FlutterError(p0);
        p0.ICustomTabsServiceDefault = true;
        WakelockPlusApiCompanion((LayoutNode) null);
    }

    private static long IsEnabledMessageCompanion(int p0) {
        int mode = View.MeasureSpec.getMode(p0);
        int size = View.MeasureSpec.getSize(p0);
        if (mode == Integer.MIN_VALUE) {
            return ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(0L) << 32) | ULong.m2050constructorimpl(size));
        }
        if (mode == 0) {
            return ULong.m2050constructorimpl(ULong.m2050constructorimpl(ULong.m2050constructorimpl(0L) << 32) | ULong.m2050constructorimpl(2147483647L));
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return ULong.m2050constructorimpl(ULong.m2050constructorimpl(j) | ULong.m2050constructorimpl(ULong.m2050constructorimpl(j) << 32));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean p0, int p1, int p2, int p3, int p4) {
        this.IPostMessageServiceStub.ColorUtils(this.ITrustedWebActivityServiceStub);
        this.ITrustedWebActivityCallbackStub = null;
        IPostMessageServiceStubProxy();
        if (this.ColorUtilsCompanion != null) {
            IEngagementSignalsCallback().layout(0, 0, p3 - p1, p4 - p2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IPostMessageServiceStubProxy() {
        getLocationOnScreen(this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
        long j = this.ICustomTabsCallbackStubProxy;
        int iColorUtils = IntOffset.ColorUtils(j);
        int iIsEnabledMessageCompanion = IntOffset.IsEnabledMessageCompanion(j);
        int[] iArr = this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
        boolean z = false;
        int i = iArr[0];
        if (iColorUtils != i || iIsEnabledMessageCompanion != iArr[1]) {
            this.ICustomTabsCallbackStubProxy = IntOffsetKt.ColorUtilsCompanion(i, iArr[1]);
            if (iColorUtils != Integer.MAX_VALUE && iIsEnabledMessageCompanion != Integer.MAX_VALUE) {
                getINotificationSideChannel_Parcel().getICustomTabsCallback().getWakelockPlusApiCompanionExternalSyntheticLambda1().CoroutineDebuggingKt();
                z = true;
            }
        }
        this.IPostMessageServiceStub.IsEnabledMessage(z);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v3 java.lang.ref.Reference<androidx.compose.ui.node.OwnedLayer>
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    public final boolean ColorUtils(androidx.compose.ui.node.OwnedLayer r5) {
        /*
            r4 = this;
            androidx.compose.ui.platform.DrawChildContainer r0 = r4.MediaBrowserCompatCustomActionCallback
            if (r0 == 0) goto L9
            androidx.compose.ui.platform.ViewLayer$Companion r0 = androidx.compose.ui.platform.ViewLayer.INSTANCE
            androidx.compose.ui.platform.ViewLayer.Companion.ColorUtils()
        L9:
            androidx.compose.ui.platform.WeakCache<androidx.compose.ui.node.OwnedLayer> r0 = r4.IEngagementSignalsCallbackStubProxy
        Lb:
            java.lang.ref.ReferenceQueue<T> r1 = r0.IsEnabledMessageCompanion
            java.lang.ref.Reference r1 = r1.poll()
            if (r1 == 0) goto L1e
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r2 = r0.IsEnabledMessage
            int r3 = r2.IsEnabledMessage(r1)
            if (r3 < 0) goto L1e
            r2.IsEnabledMessage(r3)
        L1e:
            if (r1 != 0) goto Lb
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r1 = r0.IsEnabledMessage
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            java.lang.ref.ReferenceQueue<T> r0 = r0.IsEnabledMessageCompanion
            r2.<init>(r5, r0)
            r1.FlutterError(r2)
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.ColorUtils(androidx.compose.ui.node.OwnedLayer):boolean");
    }

    @Override // androidx.compose.ui.node.Owner
    public final void ICustomTabsServiceStub() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ToggleMessage();
    }

    @Override // androidx.compose.ui.node.Owner
    public final void FlutterError(LayoutNode p0) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(p0);
    }

    @Override // androidx.compose.ui.node.Owner
    public final void ColorUtilsCompanion(Owner.OnLayoutCompletedListener p0) {
        this.IPostMessageServiceStub.FlutterError.FlutterError(p0);
        WakelockPlusApiCompanion((LayoutNode) null);
    }

    public static FocusDirection ColorUtils(android.view.KeyEvent p0) {
        int iColorUtilsCompanion;
        long jColorUtils = KeyEvent_androidKt.ColorUtils(p0);
        Key.Companion companion = Key.INSTANCE;
        if (Key.FlutterError(jColorUtils, Key.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0())) {
            if (KeyEvent_androidKt.WakelockPlusApiCompanion(p0)) {
                FocusDirection.Companion companion2 = FocusDirection.INSTANCE;
                iColorUtilsCompanion = FocusDirection.Companion.WakelockPlusApi();
            } else {
                FocusDirection.Companion companion3 = FocusDirection.INSTANCE;
                iColorUtilsCompanion = FocusDirection.Companion.ColorUtilsCompanion();
            }
            return FocusDirection.IsEnabledMessageCompanion(iColorUtilsCompanion);
        }
        Key.Companion companion4 = Key.INSTANCE;
        if (Key.FlutterError(jColorUtils, Key.Companion.ColorUtils())) {
            FocusDirection.Companion companion5 = FocusDirection.INSTANCE;
            return FocusDirection.IsEnabledMessageCompanion(FocusDirection.Companion.WakelockPlusApiCompanion());
        }
        Key.Companion companion6 = Key.INSTANCE;
        if (Key.FlutterError(jColorUtils, Key.Companion.IsEnabledMessage())) {
            FocusDirection.Companion companion7 = FocusDirection.INSTANCE;
            return FocusDirection.IsEnabledMessageCompanion(FocusDirection.Companion.FlutterError());
        }
        Key.Companion companion8 = Key.INSTANCE;
        if (!Key.FlutterError(jColorUtils, Key.Companion.ToggleMessageCompanion())) {
            Key.Companion companion9 = Key.INSTANCE;
            if (!Key.FlutterError(jColorUtils, Key.Companion.WakelockPlusApiCompanioncodec2())) {
                Key.Companion companion10 = Key.INSTANCE;
                if (!Key.FlutterError(jColorUtils, Key.Companion.FlutterError())) {
                    Key.Companion companion11 = Key.INSTANCE;
                    if (!Key.FlutterError(jColorUtils, Key.Companion.WakelockPlusApiCompanion())) {
                        Key.Companion companion12 = Key.INSTANCE;
                        if (!Key.FlutterError(jColorUtils, Key.Companion.ColorUtilsCompanion())) {
                            Key.Companion companion13 = Key.INSTANCE;
                            if (!Key.FlutterError(jColorUtils, Key.Companion.ToggleMessage())) {
                                Key.Companion companion14 = Key.INSTANCE;
                                if (!Key.FlutterError(jColorUtils, Key.Companion.Messages_gKt())) {
                                    Key.Companion companion15 = Key.INSTANCE;
                                    if (!Key.FlutterError(jColorUtils, Key.Companion.IsEnabledMessageCompanion())) {
                                        Key.Companion companion16 = Key.INSTANCE;
                                        if (!Key.FlutterError(jColorUtils, Key.Companion.WakelockPlusApi())) {
                                            return null;
                                        }
                                    }
                                    FocusDirection.Companion companion17 = FocusDirection.INSTANCE;
                                    return FocusDirection.IsEnabledMessageCompanion(FocusDirection.Companion.ColorUtils());
                                }
                            }
                        }
                        FocusDirection.Companion companion18 = FocusDirection.INSTANCE;
                        return FocusDirection.IsEnabledMessageCompanion(FocusDirection.Companion.IsEnabledMessage());
                    }
                }
                FocusDirection.Companion companion19 = FocusDirection.INSTANCE;
                return FocusDirection.IsEnabledMessageCompanion(FocusDirection.Companion.IsEnabledMessageCompanion());
            }
        }
        FocusDirection.Companion companion20 = FocusDirection.INSTANCE;
        return FocusDirection.IsEnabledMessageCompanion(FocusDirection.Companion.Messages_gKt());
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void dispatchDraw(Canvas p0) {
        if (!isAttachedToWindow()) {
            IsEnabledMessage(getINotificationSideChannel_Parcel());
        }
        ColorUtilsCompanion(true);
        Snapshot.Companion companion = Snapshot.INSTANCE;
        Snapshot.Companion.ColorUtils();
        this.IEngagementSignalsCallbackDefault = true;
        CanvasHolder canvasHolder = this.ToggleMessageCompanion;
        Canvas canvas = canvasHolder.getColorUtilsCompanion().IsEnabledMessage;
        canvasHolder.getColorUtilsCompanion().IsEnabledMessage = p0;
        getINotificationSideChannel_Parcel().ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.IsEnabledMessageCompanion(canvasHolder.getColorUtilsCompanion());
        canvasHolder.getColorUtilsCompanion().IsEnabledMessage = canvas;
        if (true ^ this._BOUNDARY.isEmpty()) {
            int size = this._BOUNDARY.size();
            for (int i = 0; i < size; i++) {
                this._BOUNDARY.get(i).IsEnabledMessageCompanion();
            }
        }
        ViewLayer.Companion companion2 = ViewLayer.INSTANCE;
        if (ViewLayer.Companion.ColorUtils()) {
            int iSave = p0.save();
            p0.clipRect(0.0f, 0.0f, 0.0f, 0.0f);
            super.dispatchDraw(p0);
            p0.restoreToCount(iSave);
        }
        this._BOUNDARY.clear();
        this.IEngagementSignalsCallbackDefault = false;
        List<OwnedLayer> list = this.INotificationSideChannel;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            this._BOUNDARY.addAll(list);
            list.clear();
        }
    }

    public final void ColorUtils(OwnedLayer p0, boolean p1) {
        if (!p1) {
            if (this.IEngagementSignalsCallbackDefault) {
                return;
            }
            this._BOUNDARY.remove(p0);
            List<OwnedLayer> list = this.INotificationSideChannel;
            if (list != null) {
                list.remove(p0);
                return;
            }
            return;
        }
        if (!this.IEngagementSignalsCallbackDefault) {
            this._BOUNDARY.add(p0);
            return;
        }
        ArrayList arrayList = this.INotificationSideChannel;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.INotificationSideChannel = arrayList;
        }
        arrayList.add(p0);
    }

    public final void setOnViewTreeOwnersAvailable(Function1<? super ViewTreeOwners, Unit> callback) {
        ViewTreeOwners viewTreeOwnersIPostMessageService = IPostMessageService();
        if (viewTreeOwnersIPostMessageService != null) {
            callback.invoke(viewTreeOwnersIPostMessageService);
        }
        if (isAttachedToWindow()) {
            return;
        }
        this.ITrustedWebActivityCallback_Parcel = callback;
    }

    private final void ColorUtilsCompanion(LayoutNode p0) {
        this.IPostMessageServiceStub.Messages_gKt(p0, false);
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = p0.ICustomTabsCallback();
        int i = mutableVectorICustomTabsCallback.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                ColorUtilsCompanion(layoutNodeArr[i2]);
                i2++;
            } while (i2 < i);
        }
    }

    private final void IsEnabledMessage(LayoutNode p0) {
        p0.ICustomTabsServiceDefault();
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = p0.ICustomTabsCallback();
        int i = mutableVectorICustomTabsCallback.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                IsEnabledMessage(layoutNodeArr[i2]);
                i2++;
            } while (i2 < i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        LifecycleOwner isEnabledMessageCompanion;
        Lifecycle lifecycle;
        int iColorUtilsCompanion;
        AndroidAutofill androidAutofill;
        super.onAttachedToWindow();
        ColorUtilsCompanion(getINotificationSideChannel_Parcel());
        IsEnabledMessage(getINotificationSideChannel_Parcel());
        SnapshotStateObserver snapshotStateObserver = getWrite().ColorUtilsCompanion;
        Snapshot.Companion companion = Snapshot.INSTANCE;
        snapshotStateObserver.IsEnabledMessage = Snapshot.Companion.ColorUtils(snapshotStateObserver.IsEnabledMessageCompanion);
        if (Build.VERSION.SDK_INT >= 26 && (androidAutofill = this.ColorUtils) != null) {
            androidAutofill.getColorUtilsCompanion().registerCallback(Api26Bitmap$$ExternalSyntheticApiModelOutline0.du_(AutofillCallback.INSTANCE));
        }
        AndroidComposeView androidComposeView = this;
        LifecycleOwner lifecycleOwner = C0311ViewTreeLifecycleOwner.get(androidComposeView);
        SavedStateRegistryOwner savedStateRegistryOwnerColorUtils = C0326ViewTreeSavedStateRegistryOwner.ColorUtils(androidComposeView);
        ViewTreeOwners viewTreeOwnersIPostMessageService = IPostMessageService();
        if (viewTreeOwnersIPostMessageService == null || (lifecycleOwner != null && savedStateRegistryOwnerColorUtils != null && (lifecycleOwner != viewTreeOwnersIPostMessageService.getIsEnabledMessageCompanion() || savedStateRegistryOwnerColorUtils != viewTreeOwnersIPostMessageService.getIsEnabledMessageCompanion()))) {
            if (lifecycleOwner == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (savedStateRegistryOwnerColorUtils == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwnersIPostMessageService != null && (isEnabledMessageCompanion = viewTreeOwnersIPostMessageService.getIsEnabledMessageCompanion()) != null && (lifecycle = isEnabledMessageCompanion.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            lifecycleOwner.getLifecycle().addObserver(this);
            ViewTreeOwners viewTreeOwners = new ViewTreeOwners(lifecycleOwner, savedStateRegistryOwnerColorUtils);
            ColorUtils(viewTreeOwners);
            Function1<? super ViewTreeOwners, Unit> function1 = this.ITrustedWebActivityCallback_Parcel;
            if (function1 != null) {
                function1.invoke(viewTreeOwners);
            }
            this.ITrustedWebActivityCallback_Parcel = null;
        }
        InputModeManagerImpl inputModeManagerImpl = this.IsEnabledMessageCompanion;
        if (isInTouchMode()) {
            InputMode.Companion companion2 = InputMode.INSTANCE;
            iColorUtilsCompanion = InputMode.Companion.ColorUtils();
        } else {
            InputMode.Companion companion3 = InputMode.INSTANCE;
            iColorUtilsCompanion = InputMode.Companion.ColorUtilsCompanion();
        }
        inputModeManagerImpl.FlutterError(iColorUtilsCompanion);
        ViewTreeOwners viewTreeOwnersIPostMessageService2 = IPostMessageService();
        Intrinsics.checkNotNull(viewTreeOwnersIPostMessageService2);
        viewTreeOwnersIPostMessageService2.getIsEnabledMessageCompanion().getLifecycle().addObserver(this);
        ViewTreeOwners viewTreeOwnersIPostMessageService3 = IPostMessageService();
        Intrinsics.checkNotNull(viewTreeOwnersIPostMessageService3);
        viewTreeOwnersIPostMessageService3.getIsEnabledMessageCompanion().getLifecycle().addObserver(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        getViewTreeObserver().addOnGlobalLayoutListener(this.ICustomTabsService);
        getViewTreeObserver().addOnScrollChangedListener(this.INotificationSideChannelStubProxy);
        getViewTreeObserver().addOnTouchModeChangeListener(this.MediaBrowserCompatItemCallback);
        if (Build.VERSION.SDK_INT >= 31) {
            AndroidComposeViewTranslationCallbackS androidComposeViewTranslationCallbackS = AndroidComposeViewTranslationCallbackS.INSTANCE;
            AndroidComposeViewTranslationCallbackS.fa_(androidComposeView, RenderNodeApi29$$ExternalSyntheticApiModelOutline0.ft_(new AndroidComposeViewTranslationCallback()));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        AndroidAutofill androidAutofill;
        LifecycleOwner isEnabledMessageCompanion;
        Lifecycle lifecycle;
        LifecycleOwner isEnabledMessageCompanion2;
        Lifecycle lifecycle2;
        super.onDetachedFromWindow();
        OwnerSnapshotObserver write = getWrite();
        ObserverHandle observerHandle = write.ColorUtilsCompanion.IsEnabledMessage;
        if (observerHandle != null) {
            observerHandle.IsEnabledMessageCompanion();
        }
        write.ColorUtilsCompanion.ColorUtilsCompanion();
        ViewTreeOwners viewTreeOwnersIPostMessageService = IPostMessageService();
        if (viewTreeOwnersIPostMessageService != null && (isEnabledMessageCompanion2 = viewTreeOwnersIPostMessageService.getIsEnabledMessageCompanion()) != null && (lifecycle2 = isEnabledMessageCompanion2.getLifecycle()) != null) {
            lifecycle2.removeObserver(this);
        }
        ViewTreeOwners viewTreeOwnersIPostMessageService2 = IPostMessageService();
        if (viewTreeOwnersIPostMessageService2 != null && (isEnabledMessageCompanion = viewTreeOwnersIPostMessageService2.getIsEnabledMessageCompanion()) != null && (lifecycle = isEnabledMessageCompanion.getLifecycle()) != null) {
            lifecycle.removeObserver(this.WakelockPlusApiCompanionExternalSyntheticLambda0);
        }
        if (Build.VERSION.SDK_INT >= 26 && (androidAutofill = this.ColorUtils) != null) {
            androidAutofill.getColorUtilsCompanion().unregisterCallback(Api26Bitmap$$ExternalSyntheticApiModelOutline0.du_(AutofillCallback.INSTANCE));
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.ICustomTabsService);
        getViewTreeObserver().removeOnScrollChangedListener(this.INotificationSideChannelStubProxy);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.MediaBrowserCompatItemCallback);
        if (Build.VERSION.SDK_INT >= 31) {
            AndroidComposeViewTranslationCallbackS androidComposeViewTranslationCallbackS = AndroidComposeViewTranslationCallbackS.INSTANCE;
            AndroidComposeViewTranslationCallbackS.ColorUtilsCompanion(this);
        }
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] p0, int[] p1, Consumer<ViewTranslationRequest> p2) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.eY_(p0, p1, p2);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray<ViewTranslationResponse> p0) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils(p0);
    }

    @Override // android.view.View
    public final boolean dispatchGenericMotionEvent(MotionEvent p0) {
        if (p0.getActionMasked() == 8) {
            if (!p0.isFromSource(ErrorCode.YT_SDK_VERIFY_ERROR)) {
                if (IsEnabledMessageCompanion(p0) || !isAttachedToWindow()) {
                    return super.dispatchGenericMotionEvent(p0);
                }
                return ProcessResult.IsEnabledMessage(FlutterError(p0));
            }
            android.view.ViewConfiguration viewConfiguration = android.view.ViewConfiguration.get(getContext());
            float f = -p0.getAxisValue(26);
            float fColorUtils = ViewConfigurationCompat.ColorUtils(viewConfiguration, getContext());
            return get_CREATION().IsEnabledMessageCompanion(new RotaryScrollEvent(f * fColorUtils, f * ViewConfigurationCompat.IsEnabledMessageCompanion(viewConfiguration, getContext()), p0.getEventTime(), p0.getDeviceId()));
        }
        return super.dispatchGenericMotionEvent(p0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent p0) {
        if (this.ICustomTabsServiceStubProxy) {
            removeCallbacks(this.IconCompatParcelizer);
            MotionEvent motionEvent = this.INotificationSideChannelDefault;
            Intrinsics.checkNotNull(motionEvent);
            if (p0.getActionMasked() == 0 && motionEvent.getSource() == p0.getSource() && motionEvent.getToolType(0) == p0.getToolType(0)) {
                this.ICustomTabsServiceStubProxy = false;
            } else {
                this.IconCompatParcelizer.run();
            }
        }
        if (IsEnabledMessageCompanion(p0) || !isAttachedToWindow()) {
            return false;
        }
        if (p0.getActionMasked() == 2 && !ColorUtilsCompanion(p0)) {
            return false;
        }
        int iFlutterError = FlutterError(p0);
        if (ProcessResult.FlutterError(iFlutterError)) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return ProcessResult.IsEnabledMessage(iFlutterError);
    }

    private final int FlutterError(MotionEvent p0) {
        int actionMasked;
        removeCallbacks(this.INotificationSideChannelStub);
        try {
            this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
            IPostMessageService_Parcel();
            long jIsEnabledMessageCompanion = Matrix.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImplApi21, OffsetKt.ColorUtils(p0.getX(), p0.getY()));
            this.MediaBrowserCompatMediaBrowserImplApi211 = OffsetKt.ColorUtils(p0.getRawX() - Offset.ToggleMessage(jIsEnabledMessageCompanion), p0.getRawY() - Offset.Messages_gKt(jIsEnabledMessageCompanion));
            boolean z = true;
            this.ICustomTabsCallbackStub = true;
            ColorUtilsCompanion(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = p0.getActionMasked();
                MotionEvent motionEvent = this.INotificationSideChannelDefault;
                boolean z2 = motionEvent != null && motionEvent.getToolType(0) == 3;
                if (motionEvent != null && (motionEvent.getSource() != p0.getSource() || motionEvent.getToolType(0) != p0.getToolType(0))) {
                    if (motionEvent.getButtonState() != 0 || (actionMasked = motionEvent.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                        this.ITrustedWebActivityServiceStubProxy.ColorUtilsCompanion();
                    } else if (motionEvent.getActionMasked() != 10 && z2) {
                        IsEnabledMessageCompanion(motionEvent, 10, motionEvent.getEventTime(), true);
                    }
                }
                if (p0.getToolType(0) != 3) {
                    z = false;
                }
                if (!z2 && z && actionMasked2 != 3 && actionMasked2 != 9 && ColorUtils(p0)) {
                    IsEnabledMessageCompanion(p0, 9, p0.getEventTime(), true);
                }
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                this.INotificationSideChannelDefault = MotionEvent.obtainNoHistory(p0);
                return IsEnabledMessage(p0);
            } finally {
                Trace.endSection();
            }
        } finally {
            this.ICustomTabsCallbackStub = false;
        }
    }

    private final int IsEnabledMessage(MotionEvent p0) {
        PointerInputEventData pointerInputEventData;
        if (this.IPostMessageService) {
            this.IPostMessageService = false;
            WindowInfoImpl.IsEnabledMessageCompanion(PointerKeyboardModifiers.FlutterError(p0.getMetaState()));
        }
        AndroidComposeView androidComposeView = this;
        PointerInputEvent pointerInputEventFlutterError = this.IPostMessageService_Parcel.FlutterError(p0, androidComposeView);
        if (pointerInputEventFlutterError != null) {
            List<PointerInputEventData> listFlutterError = pointerInputEventFlutterError.FlutterError();
            int size = listFlutterError.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    pointerInputEventData = listFlutterError.get(size);
                    if (!pointerInputEventData.getFlutterError()) {
                        if (i < 0) {
                            break;
                        }
                        size = i;
                    } else {
                        break;
                    }
                }
                pointerInputEventData = null;
            } else {
                pointerInputEventData = null;
            }
            PointerInputEventData pointerInputEventData2 = pointerInputEventData;
            if (pointerInputEventData2 != null) {
                this.IPostMessageServiceDefault = pointerInputEventData2.getWakelockPlusApiCompanion();
            }
            int iIsEnabledMessageCompanion = this.ITrustedWebActivityServiceStubProxy.IsEnabledMessageCompanion(pointerInputEventFlutterError, androidComposeView, ColorUtils(p0));
            int actionMasked = p0.getActionMasked();
            if ((actionMasked != 0 && actionMasked != 5) || ProcessResult.IsEnabledMessage(iIsEnabledMessageCompanion)) {
                return iIsEnabledMessageCompanion;
            }
            MotionEventAdapter motionEventAdapter = this.IPostMessageService_Parcel;
            int pointerId = p0.getPointerId(p0.getActionIndex());
            motionEventAdapter.ColorUtils.delete(pointerId);
            motionEventAdapter.IsEnabledMessageCompanion.delete(pointerId);
            return iIsEnabledMessageCompanion;
        }
        this.ITrustedWebActivityServiceStubProxy.ColorUtilsCompanion();
        return PointerInputEventProcessorKt.FlutterError(false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion(MotionEvent p0, int p1, long p2, boolean p3) {
        int actionMasked = p0.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = p0.getActionIndex();
            }
        } else if (p1 != 9 && p1 != 10) {
            actionIndex = 0;
        }
        int pointerCount = p0.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i = 0; i < pointerCount; i++) {
            pointerPropertiesArr[i] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerCoordsArr[i2] = new MotionEvent.PointerCoords();
        }
        int i3 = 0;
        while (i3 < pointerCount) {
            int i4 = ((actionIndex < 0 || i3 < actionIndex) ? 0 : 1) + i3;
            p0.getPointerProperties(i4, pointerPropertiesArr[i3]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i3];
            p0.getPointerCoords(i4, pointerCoords);
            long jIsEnabledMessage = IsEnabledMessage(OffsetKt.ColorUtils(pointerCoords.x, pointerCoords.y));
            pointerCoords.x = Offset.ToggleMessage(jIsEnabledMessage);
            pointerCoords.y = Offset.Messages_gKt(jIsEnabledMessage);
            i3++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(p0.getDownTime() == p0.getEventTime() ? p2 : p0.getDownTime(), p2, p1, pointerCount, pointerPropertiesArr, pointerCoordsArr, p0.getMetaState(), p3 ? 0 : p0.getButtonState(), p0.getXPrecision(), p0.getYPrecision(), p0.getDeviceId(), p0.getEdgeFlags(), p0.getSource(), p0.getFlags());
        AndroidComposeView androidComposeView = this;
        PointerInputEvent pointerInputEventFlutterError = this.IPostMessageService_Parcel.FlutterError(motionEventObtain, androidComposeView);
        Intrinsics.checkNotNull(pointerInputEventFlutterError);
        this.ITrustedWebActivityServiceStubProxy.IsEnabledMessageCompanion(pointerInputEventFlutterError, androidComposeView, true);
        motionEventObtain.recycle();
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int p0) {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(false, p0, this.IPostMessageServiceDefault);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int p0) {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(true, p0, this.IPostMessageServiceDefault);
    }

    private final boolean ColorUtils(MotionEvent p0) {
        float x2 = p0.getX();
        float y = p0.getY();
        return 0.0f <= x2 && x2 <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    @Override // androidx.compose.ui.input.pointer.PositionCalculator
    public final long IsEnabledMessage(long p0) {
        IEngagementSignalsCallbackStubProxy();
        long jIsEnabledMessageCompanion = Matrix.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImplApi21, p0);
        return OffsetKt.ColorUtils(Offset.ToggleMessage(jIsEnabledMessageCompanion) + Offset.ToggleMessage(this.MediaBrowserCompatMediaBrowserImplApi211), Offset.Messages_gKt(jIsEnabledMessageCompanion) + Offset.Messages_gKt(this.MediaBrowserCompatMediaBrowserImplApi211));
    }

    @Override // androidx.compose.ui.input.pointer.PositionCalculator
    public final void ColorUtils(float[] p0) {
        IEngagementSignalsCallbackStubProxy();
        Matrix.FlutterError(p0, this.MediaBrowserCompatMediaBrowserImplApi21);
        AndroidComposeView_androidKt.IsEnabledMessageCompanion(p0, Offset.ToggleMessage(this.MediaBrowserCompatMediaBrowserImplApi211), Offset.Messages_gKt(this.MediaBrowserCompatMediaBrowserImplApi211), this.MediaBrowserCompatCustomActionResultReceiver);
    }

    @Override // androidx.compose.ui.input.pointer.PositionCalculator
    public final long ColorUtils(long p0) {
        IEngagementSignalsCallbackStubProxy();
        return Matrix.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImplApi212, OffsetKt.ColorUtils(Offset.ToggleMessage(p0) - Offset.ToggleMessage(this.MediaBrowserCompatMediaBrowserImplApi211), Offset.Messages_gKt(p0) - Offset.Messages_gKt(this.MediaBrowserCompatMediaBrowserImplApi211)));
    }

    private final void IEngagementSignalsCallbackStubProxy() {
        if (this.ICustomTabsCallbackStub) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            IPostMessageService_Parcel();
            ViewParent parent = getParent();
            AndroidComposeView androidComposeView = this;
            while (parent instanceof ViewGroup) {
                androidComposeView = (View) parent;
                parent = ((ViewGroup) androidComposeView).getParent();
            }
            androidComposeView.getLocationOnScreen(this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal);
            int[] iArr = this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
            float f = iArr[0];
            float f2 = iArr[1];
            androidComposeView.getLocationInWindow(iArr);
            int[] iArr2 = this.MediaBrowserCompatConnectionCallbackConnectionCallbackInternal;
            this.MediaBrowserCompatMediaBrowserImplApi211 = OffsetKt.ColorUtils(f - iArr2[0], f2 - iArr2[1]);
        }
    }

    private final void IPostMessageService_Parcel() {
        this.ITrustedWebActivityCallbackDefault.ColorUtilsCompanion(this, this.MediaBrowserCompatMediaBrowserImplApi21);
        InvertMatrixKt.IsEnabledMessage(this.MediaBrowserCompatMediaBrowserImplApi21, this.MediaBrowserCompatMediaBrowserImplApi212);
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) SessionMutex.ColorUtilsCompanion(this.MediaBrowserCompat);
        if (androidPlatformTextInputSession == null) {
            return this.ITrustedWebActivityCallback.FlutterError;
        }
        InputMethodSession inputMethodSession = (InputMethodSession) SessionMutex.ColorUtilsCompanion(androidPlatformTextInputSession.FlutterError);
        return inputMethodSession != null && (inputMethodSession.ColorUtilsCompanion ^ true);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo p0) {
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) SessionMutex.ColorUtilsCompanion(this.MediaBrowserCompat);
        if (androidPlatformTextInputSession == null) {
            final TextInputServiceAndroid textInputServiceAndroid = this.ITrustedWebActivityCallback;
            if (!textInputServiceAndroid.FlutterError) {
                return null;
            }
            TextInputServiceAndroid_androidKt.ColorUtilsCompanion(p0, textInputServiceAndroid.WakelockPlusApi, textInputServiceAndroid.WakelockPlusApiCompanionExternalSyntheticLambda0);
            TextInputServiceAndroid_androidKt.IsEnabledMessageCompanion(p0);
            RecordingInputConnection recordingInputConnection = new RecordingInputConnection(textInputServiceAndroid.WakelockPlusApiCompanionExternalSyntheticLambda0, new InputEventCallback2() { // from class: androidx.compose.ui.text.input.TextInputServiceAndroid$createInputConnection$1
                @Override // androidx.compose.ui.text.input.InputEventCallback2
                public final void ColorUtils(List<? extends EditCommand> p02) {
                    textInputServiceAndroid.ToggleMessage.invoke(p02);
                }

                @Override // androidx.compose.ui.text.input.InputEventCallback2
                public final void IsEnabledMessageCompanion(int p02) {
                    textInputServiceAndroid.WakelockPlusApiCompanioncodec2.invoke(ImeAction.FlutterError(p02));
                }

                @Override // androidx.compose.ui.text.input.InputEventCallback2
                public final void IsEnabledMessageCompanion(android.view.KeyEvent p02) {
                    textInputServiceAndroid.ToggleMessageCompanion().sendKeyEvent(p02);
                }

                @Override // androidx.compose.ui.text.input.InputEventCallback2
                public final void IsEnabledMessage(boolean p02, boolean p1, boolean p2, boolean p3, boolean p4, boolean p5) {
                    CursorAnchorInfoController cursorAnchorInfoController = textInputServiceAndroid.IsEnabledMessage;
                    cursorAnchorInfoController.IsEnabledMessage = p2;
                    cursorAnchorInfoController.ColorUtils = p3;
                    cursorAnchorInfoController.ColorUtilsCompanion = p4;
                    cursorAnchorInfoController.ToggleMessageCompanion = p5;
                    if (p02) {
                        cursorAnchorInfoController.FlutterError = true;
                        if (cursorAnchorInfoController.ArtificialStackFrames != null) {
                            cursorAnchorInfoController.ColorUtilsCompanion();
                        }
                    }
                    cursorAnchorInfoController.WakelockPlusApi = p1;
                }

                @Override // androidx.compose.ui.text.input.InputEventCallback2
                public final void ColorUtilsCompanion(RecordingInputConnection p02) {
                    int size = textInputServiceAndroid.ToggleMessageCompanion.size();
                    for (int i = 0; i < size; i++) {
                        if (Intrinsics.areEqual(((WeakReference) textInputServiceAndroid.ToggleMessageCompanion.get(i)).get(), p02)) {
                            textInputServiceAndroid.ToggleMessageCompanion.remove(i);
                            return;
                        }
                    }
                }
            }, textInputServiceAndroid.WakelockPlusApi.getFlutterError());
            textInputServiceAndroid.ToggleMessageCompanion.add(new WeakReference<>(recordingInputConnection));
            return recordingInputConnection;
        }
        InputMethodSession inputMethodSession = (InputMethodSession) SessionMutex.ColorUtilsCompanion(androidPlatformTextInputSession.FlutterError);
        if (inputMethodSession != null) {
            return inputMethodSession.IsEnabledMessage(p0);
        }
        return null;
    }

    @Override // androidx.compose.ui.node.Owner
    public final long ColorUtilsCompanion(long p0) {
        IEngagementSignalsCallbackStubProxy();
        return Matrix.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImplApi212, p0);
    }

    @Override // androidx.compose.ui.node.Owner
    public final long IsEnabledMessageCompanion(long p0) {
        IEngagementSignalsCallbackStubProxy();
        return Matrix.IsEnabledMessageCompanion(this.MediaBrowserCompatMediaBrowserImplApi21, p0);
    }

    @Override // android.view.View
    protected final void onConfigurationChanged(Configuration p0) {
        super.onConfigurationChanged(p0);
        this.WakelockPlusApiCompanioncodec2 = AndroidDensity_androidKt.IsEnabledMessageCompanion(getContext());
        if ((Build.VERSION.SDK_INT >= 31 ? p0.fontWeightAdjustment : 0) != this.WakelockPlusApiCodec) {
            this.WakelockPlusApiCodec = Build.VERSION.SDK_INT >= 31 ? p0.fontWeightAdjustment : 0;
            FlutterError(FontFamilyResolver_androidKt.FlutterError(getContext()));
        }
        this.configurationChangeObserver.invoke(p0);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int p0) {
        if (this.MediaBrowserCompatCallbackHandler) {
            LayoutDirection layoutDirectionIsEnabledMessage = AndroidComposeView_androidKt.IsEnabledMessage(p0);
            FlutterError(layoutDirectionIsEnabledMessage);
            get_CREATION().ColorUtils(layoutDirectionIsEnabledMessage);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent p0) {
        if (this.ICustomTabsServiceStubProxy) {
            removeCallbacks(this.IconCompatParcelizer);
            this.IconCompatParcelizer.run();
        }
        if (IsEnabledMessageCompanion(p0) || !isAttachedToWindow()) {
            return false;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(p0);
        int actionMasked = p0.getActionMasked();
        if (actionMasked != 7) {
            if (actionMasked == 10 && ColorUtils(p0)) {
                if (p0.getToolType(0) == 3 && p0.getButtonState() != 0) {
                    return false;
                }
                MotionEvent motionEvent = this.INotificationSideChannelDefault;
                if (motionEvent != null) {
                    motionEvent.recycle();
                }
                this.INotificationSideChannelDefault = MotionEvent.obtainNoHistory(p0);
                this.ICustomTabsServiceStubProxy = true;
                post(this.IconCompatParcelizer);
                return false;
            }
        } else if (!ColorUtilsCompanion(p0)) {
            return false;
        }
        return ProcessResult.IsEnabledMessage(FlutterError(p0));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0081 A[LOOP:0: B:22:0x004c->B:38:0x0081, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0084 A[EDGE_INSN: B:40:0x0084->B:39:0x0084 BREAK  A[LOOP:0: B:22:0x004c->B:38:0x0081], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean IsEnabledMessageCompanion(android.view.MotionEvent r6) {
        /*
            float r0 = r6.getX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getRawX()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            float r0 = r6.getRawY()
            boolean r1 = java.lang.Float.isInfinite(r0)
            if (r1 != 0) goto L44
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L44
            r0 = r2
            goto L45
        L44:
            r0 = r3
        L45:
            if (r0 != 0) goto L84
            int r1 = r6.getPointerCount()
            r4 = r3
        L4c:
            if (r4 >= r1) goto L84
            float r0 = r6.getX(r4)
            boolean r5 = java.lang.Float.isInfinite(r0)
            if (r5 != 0) goto L7e
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L7e
            float r0 = r6.getY(r4)
            boolean r5 = java.lang.Float.isInfinite(r0)
            if (r5 != 0) goto L7e
            boolean r0 = java.lang.Float.isNaN(r0)
            if (r0 != 0) goto L7e
            int r0 = android.os.Build.VERSION.SDK_INT
            r5 = 29
            if (r0 < r5) goto L7c
            androidx.compose.ui.platform.MotionEventVerifierApi29 r0 = androidx.compose.ui.platform.MotionEventVerifierApi29.INSTANCE
            boolean r0 = r0.ColorUtils(r6, r4)
            if (r0 == 0) goto L7e
        L7c:
            r0 = r2
            goto L7f
        L7e:
            r0 = r3
        L7f:
            if (r0 != 0) goto L84
            int r4 = r4 + 1
            goto L4c
        L84:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.IsEnabledMessageCompanion(android.view.MotionEvent):boolean");
    }

    private final boolean ColorUtilsCompanion(MotionEvent p0) {
        MotionEvent motionEvent;
        return (p0.getPointerCount() == 1 && (motionEvent = this.INotificationSideChannelDefault) != null && motionEvent.getPointerCount() == p0.getPointerCount() && p0.getRawX() == motionEvent.getRawX() && p0.getRawY() == motionEvent.getRawY()) ? false : true;
    }

    private final View ColorUtils(int p0, View p1) throws NoSuchMethodException {
        if (Build.VERSION.SDK_INT >= 29) {
            return null;
        }
        Method declaredMethod = Class.forName("android.view.View").getDeclaredMethod("getAccessibilityViewId", new Class[0]);
        declaredMethod.setAccessible(true);
        if (Intrinsics.areEqual(declaredMethod.invoke(p1, new Object[0]), Integer.valueOf(p0))) {
            return p1;
        }
        if (!(p1 instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) p1;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewColorUtils = ColorUtils(p0, viewGroup.getChildAt(i));
            if (viewColorUtils != null) {
                return viewColorUtils;
            }
        }
        return null;
    }

    public final View findViewByAccessibilityIdTraversal(int accessibilityId) throws IllegalAccessException, InvocationTargetException {
        View viewColorUtils = null;
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                Method declaredMethod = Class.forName("android.view.View").getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(accessibilityId));
                if (objInvoke instanceof View) {
                    viewColorUtils = (View) objInvoke;
                }
            } else {
                viewColorUtils = ColorUtils(accessibilityId, this);
            }
        } catch (NoSuchMethodException unused) {
        }
        return viewColorUtils;
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u001c\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$Companion;", "", "<init>", "()V", "", "IsEnabledMessageCompanion", "()Z", "Ljava/lang/reflect/Method;", "Messages_gKt", "Ljava/lang/reflect/Method;", "ColorUtilsCompanion", "Ljava/lang/Class;", "ToggleMessage", "Ljava/lang/Class;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean IsEnabledMessageCompanion() {
            try {
                if (AndroidComposeView.ToggleMessage == null) {
                    AndroidComposeView.ToggleMessage = Class.forName("android.os.SystemProperties");
                    Class cls = AndroidComposeView.ToggleMessage;
                    AndroidComposeView.Messages_gKt = cls != null ? cls.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE) : null;
                }
                Method method = AndroidComposeView.Messages_gKt;
                Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
                Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
                if (bool != null) {
                    return bool.booleanValue();
                }
                return false;
            } catch (Exception unused) {
                return false;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\f\u001a\u00020\u00028\u0007¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$ViewTreeOwners;", "", "Landroidx/lifecycle/LifecycleOwner;", "p0", "Landroidx/savedstate/SavedStateRegistryOwner;", "p1", "<init>", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/savedstate/SavedStateRegistryOwner;)V", "ColorUtilsCompanion", "Landroidx/lifecycle/LifecycleOwner;", "ColorUtils", "()Landroidx/lifecycle/LifecycleOwner;", "IsEnabledMessageCompanion", "Landroidx/savedstate/SavedStateRegistryOwner;", "FlutterError", "()Landroidx/savedstate/SavedStateRegistryOwner;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class ViewTreeOwners {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final LifecycleOwner IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SavedStateRegistryOwner FlutterError;

        public ViewTreeOwners(LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner) {
            this.IsEnabledMessageCompanion = lifecycleOwner;
            this.FlutterError = savedStateRegistryOwner;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final SavedStateRegistryOwner getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final LifecycleOwner getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeView$AndroidComposeViewTranslationCallback;", "Landroid/view/translation/ViewTranslationCallback;", "<init>", "()V", "Landroid/view/View;", "p0", "", "onClearTranslation", "(Landroid/view/View;)Z", "onHideTranslation", "onShowTranslation"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class AndroidComposeViewTranslationCallback implements ViewTranslationCallback {
        public final boolean onShowTranslation(View p0) {
            Intrinsics.checkNotNull(p0, "");
            ((AndroidComposeView) p0).WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApiCompanionExternalSyntheticLambda0();
            return true;
        }

        public final boolean onHideTranslation(View p0) {
            Intrinsics.checkNotNull(p0, "");
            ((AndroidComposeView) p0).WakelockPlusApiCompanionExternalSyntheticLambda0.WakelockPlusApi();
            return true;
        }

        public final boolean onClearTranslation(View p0) {
            Intrinsics.checkNotNull(p0, "");
            ((AndroidComposeView) p0).WakelockPlusApiCompanionExternalSyntheticLambda0.Messages_gKt();
            return true;
        }
    }

    private final void ColorUtils(ViewTreeOwners viewTreeOwners) {
        this.IsEnabledMessage.IsEnabledMessage(viewTreeOwners);
    }

    public final ViewTreeOwners IPostMessageService() {
        return (ViewTreeOwners) this.MediaBrowserCompatMediaBrowserImpl.IsEnabledMessage();
    }

    private void FlutterError(FontFamily.Resolver resolver) {
        this.ICustomTabsServiceDefault.IsEnabledMessage(resolver);
    }

    private void FlutterError(LayoutDirection layoutDirection) {
        this.IEngagementSignalsCallback_Parcel.IsEnabledMessage(layoutDirection);
    }

    @Override // androidx.compose.ui.node.Owner
    public final void IsEnabledMessage(LayoutNode p0, long p1) {
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            MeasureAndLayoutDelegate measureAndLayoutDelegate = this.IPostMessageServiceStub;
            if (!p0.WakelockPlusApiCodec) {
                if (!Intrinsics.areEqual(p0, measureAndLayoutDelegate.ToggleMessageCompanion)) {
                    if (measureAndLayoutDelegate.ToggleMessageCompanion.IEngagementSignalsCallback != null) {
                        if (measureAndLayoutDelegate.ToggleMessageCompanion.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
                            if (!measureAndLayoutDelegate.IsEnabledMessage) {
                                if (measureAndLayoutDelegate.Messages_gKt != null) {
                                    measureAndLayoutDelegate.IsEnabledMessage = true;
                                    try {
                                        measureAndLayoutDelegate.ToggleMessage.ColorUtilsCompanion(p0);
                                        boolean zFlutterError = measureAndLayoutDelegate.FlutterError(p0, Constraints.IsEnabledMessageCompanion(p1));
                                        measureAndLayoutDelegate.IsEnabledMessageCompanion(p0, Constraints.IsEnabledMessageCompanion(p1));
                                        if (zFlutterError || p0.ICustomTabsCallback.ToggleMessageCompanion) {
                                            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = p0.ICustomTabsCallback.WakelockPlusApiCodec;
                                            if (Intrinsics.areEqual(lookaheadPassDelegate != null ? Boolean.valueOf(lookaheadPassDelegate.WakelockPlusApi) : null, Boolean.TRUE)) {
                                                p0.ICustomTabsCallbackStubProxy();
                                            }
                                        }
                                        if (p0.ICustomTabsCallback.WakelockPlusApi && p0.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
                                            p0.IEngagementSignalsCallbackDefault();
                                            measureAndLayoutDelegate.ColorUtils.ColorUtils.FlutterError(p0);
                                            p0.ICustomTabsServiceDefault = true;
                                        }
                                        measureAndLayoutDelegate.IsEnabledMessage = false;
                                        LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = measureAndLayoutDelegate.IsEnabledMessageCompanion;
                                        if (layoutTreeConsistencyChecker != null) {
                                            layoutTreeConsistencyChecker.ColorUtils();
                                        }
                                    } catch (Throwable th) {
                                        measureAndLayoutDelegate.IsEnabledMessage = false;
                                        throw th;
                                    }
                                }
                                measureAndLayoutDelegate.FlutterError();
                            } else {
                                throw new IllegalArgumentException("performMeasureAndLayout called during measure layout".toString());
                            }
                        } else {
                            throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root".toString());
                        }
                    } else {
                        throw new IllegalArgumentException("performMeasureAndLayout called with unattached root".toString());
                    }
                } else {
                    throw new IllegalArgumentException("measureAndLayout called on root".toString());
                }
            }
            if (!this.IPostMessageServiceStub.ToggleMessage.FlutterError()) {
                this.IPostMessageServiceStub.ColorUtils.ColorUtils();
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    protected final void onMeasure(int p0, int p1) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                ColorUtilsCompanion(getINotificationSideChannel_Parcel());
            }
            long jIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0);
            int iM2050constructorimpl = (int) ULong.m2050constructorimpl(jIsEnabledMessageCompanion >>> 32);
            int iM2050constructorimpl2 = (int) ULong.m2050constructorimpl(jIsEnabledMessageCompanion & KeyboardMap.kValueMask);
            long jIsEnabledMessageCompanion2 = IsEnabledMessageCompanion(p1);
            long jIsEnabledMessage = ConstraintsKt.IsEnabledMessage(iM2050constructorimpl, iM2050constructorimpl2, (int) ULong.m2050constructorimpl(jIsEnabledMessageCompanion2 >>> 32), (int) ULong.m2050constructorimpl(KeyboardMap.kValueMask & jIsEnabledMessageCompanion2));
            Constraints constraints = this.ITrustedWebActivityCallbackStub;
            if (constraints == null) {
                this.ITrustedWebActivityCallbackStub = Constraints.IsEnabledMessageCompanion(jIsEnabledMessage);
                this.MediaBrowserCompatItemReceiver = false;
            } else if (constraints == null || !Constraints.IsEnabledMessage(constraints.IsEnabledMessage, jIsEnabledMessage)) {
                this.MediaBrowserCompatItemReceiver = true;
            }
            MeasureAndLayoutDelegate measureAndLayoutDelegate = this.IPostMessageServiceStub;
            Constraints constraints2 = measureAndLayoutDelegate.Messages_gKt;
            if (constraints2 == null || !Constraints.IsEnabledMessage(constraints2.IsEnabledMessage, jIsEnabledMessage)) {
                if (!(!measureAndLayoutDelegate.IsEnabledMessage)) {
                    throw new IllegalArgumentException("updateRootConstraints called while measuring".toString());
                }
                measureAndLayoutDelegate.Messages_gKt = Constraints.IsEnabledMessageCompanion(jIsEnabledMessage);
                if (measureAndLayoutDelegate.ToggleMessageCompanion._CREATION != null) {
                    measureAndLayoutDelegate.ToggleMessageCompanion.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0 = true;
                }
                measureAndLayoutDelegate.ToggleMessageCompanion.ICustomTabsCallback.ArtificialStackFrames = true;
                DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = measureAndLayoutDelegate.ToggleMessage;
                LayoutNode layoutNode = measureAndLayoutDelegate.ToggleMessageCompanion;
                depthSortedSetsForDifferentPasses.ColorUtils(layoutNode, layoutNode._CREATION != null);
            }
            MeasureAndLayoutDelegate measureAndLayoutDelegate2 = this.IPostMessageServiceStub;
            if (measureAndLayoutDelegate2.ToggleMessage.FlutterError()) {
                if (measureAndLayoutDelegate2.ToggleMessageCompanion.IEngagementSignalsCallback != null) {
                    if (measureAndLayoutDelegate2.ToggleMessageCompanion.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage) {
                        if (!(!measureAndLayoutDelegate2.IsEnabledMessage)) {
                            throw new IllegalArgumentException("performMeasureAndLayout called during measure layout".toString());
                        }
                        if (measureAndLayoutDelegate2.Messages_gKt != null) {
                            measureAndLayoutDelegate2.IsEnabledMessage = true;
                            try {
                                if (!measureAndLayoutDelegate2.ToggleMessage.IsEnabledMessageCompanion.FlutterError.isEmpty()) {
                                    if (measureAndLayoutDelegate2.ToggleMessageCompanion._CREATION != null) {
                                        measureAndLayoutDelegate2.ColorUtilsCompanion(measureAndLayoutDelegate2.ToggleMessageCompanion, true);
                                    } else {
                                        measureAndLayoutDelegate2.IsEnabledMessageCompanion(measureAndLayoutDelegate2.ToggleMessageCompanion);
                                    }
                                }
                                measureAndLayoutDelegate2.ColorUtilsCompanion(measureAndLayoutDelegate2.ToggleMessageCompanion, false);
                                measureAndLayoutDelegate2.IsEnabledMessage = false;
                                LayoutTreeConsistencyChecker layoutTreeConsistencyChecker = measureAndLayoutDelegate2.IsEnabledMessageCompanion;
                                if (layoutTreeConsistencyChecker != null) {
                                    layoutTreeConsistencyChecker.ColorUtils();
                                }
                            } catch (Throwable th) {
                                measureAndLayoutDelegate2.IsEnabledMessage = false;
                                throw th;
                            }
                        }
                    } else {
                        throw new IllegalArgumentException("performMeasureAndLayout called with unplaced root".toString());
                    }
                } else {
                    throw new IllegalArgumentException("performMeasureAndLayout called with unattached root".toString());
                }
            }
            setMeasuredDimension(getINotificationSideChannel_Parcel().ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt, getINotificationSideChannel_Parcel().ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage);
            if (this.ColorUtilsCompanion != null) {
                IEngagementSignalsCallback().measure(View.MeasureSpec.makeMeasureSpec(getINotificationSideChannel_Parcel().ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1.Messages_gKt, 1073741824), View.MeasureSpec.makeMeasureSpec(getINotificationSideChannel_Parcel().ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage, 1073741824));
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            Trace.endSection();
        }
    }

    public static /* synthetic */ void ColorUtilsCompanion(AndroidComposeView androidComposeView) {
        androidComposeView.ICustomTabsServiceStubProxy = false;
        MotionEvent motionEvent = androidComposeView.INotificationSideChannelDefault;
        Intrinsics.checkNotNull(motionEvent);
        if (motionEvent.getActionMasked() != 10) {
            throw new IllegalStateException("The ACTION_HOVER_EXIT event was not cleared.".toString());
        }
        androidComposeView.IsEnabledMessage(motionEvent);
    }

    public static /* synthetic */ void ColorUtils(AndroidComposeView androidComposeView, boolean z) {
        int iColorUtilsCompanion;
        InputModeManagerImpl inputModeManagerImpl = androidComposeView.IsEnabledMessageCompanion;
        if (z) {
            InputMode.Companion companion = InputMode.INSTANCE;
            iColorUtilsCompanion = InputMode.Companion.ColorUtils();
        } else {
            InputMode.Companion companion2 = InputMode.INSTANCE;
            iColorUtilsCompanion = InputMode.Companion.ColorUtilsCompanion();
        }
        inputModeManagerImpl.FlutterError(iColorUtilsCompanion);
    }

    public static final /* synthetic */ boolean ColorUtils(AndroidComposeView androidComposeView, DragAndDropTransferData dragAndDropTransferData, long j, Function1 function1) {
        Resources resources = androidComposeView.getContext().getResources();
        ComposeDragShadowBuilder composeDragShadowBuilder = new ComposeDragShadowBuilder(DensityKt.ColorUtilsCompanion(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale), j, function1, null);
        if (Build.VERSION.SDK_INT >= 24) {
            AndroidComposeViewStartDragAndDropN androidComposeViewStartDragAndDropN = AndroidComposeViewStartDragAndDropN.INSTANCE;
            return AndroidComposeViewStartDragAndDropN.IsEnabledMessageCompanion(androidComposeView, dragAndDropTransferData, composeDragShadowBuilder);
        }
        return androidComposeView.startDrag(dragAndDropTransferData.getIsEnabledMessageCompanion(), composeDragShadowBuilder, dragAndDropTransferData.getColorUtilsCompanion(), dragAndDropTransferData.getColorUtils());
    }

    @Override // android.view.View
    public final void autofill(SparseArray<AutofillValue> p0) {
        AndroidAutofill androidAutofill;
        if (Build.VERSION.SDK_INT < 26 || (androidAutofill = this.ColorUtils) == null) {
            return;
        }
        AndroidAutofill_androidKt.IsEnabledMessage(androidAutofill, p0);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: FinishTypeInference
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r1v16 java.lang.ref.Reference<androidx.compose.ui.node.OwnedLayer>
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.lambda$visit$0(FinishTypeInference.java:27)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.typeinference.FinishTypeInference.visit(FinishTypeInference.java:22)
        */
    @Override // androidx.compose.ui.node.Owner
    public final androidx.compose.ui.node.OwnedLayer IsEnabledMessage(kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.Canvas, kotlin.Unit> r5, kotlin.jvm.functions.Function0<kotlin.Unit> r6) {
        /*
            r4 = this;
            androidx.compose.ui.platform.WeakCache<androidx.compose.ui.node.OwnedLayer> r0 = r4.IEngagementSignalsCallbackStubProxy
        L2:
            java.lang.ref.ReferenceQueue<T> r1 = r0.IsEnabledMessageCompanion
            java.lang.ref.Reference r1 = r1.poll()
            if (r1 == 0) goto L15
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r2 = r0.IsEnabledMessage
            int r3 = r2.IsEnabledMessage(r1)
            if (r3 < 0) goto L15
            r2.IsEnabledMessage(r3)
        L15:
            if (r1 != 0) goto L2
        L17:
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r1 = r0.IsEnabledMessage
            int r1 = r1.ColorUtils
            if (r1 == 0) goto L30
            androidx.compose.runtime.collection.MutableVector<java.lang.ref.Reference<T>> r1 = r0.IsEnabledMessage
            int r2 = r1.ColorUtils
            int r2 = r2 + (-1)
            java.lang.Object r1 = r1.IsEnabledMessage(r2)
            java.lang.ref.Reference r1 = (java.lang.ref.Reference) r1
            java.lang.Object r1 = r1.get()
            if (r1 == 0) goto L17
            goto L31
        L30:
            r1 = 0
        L31:
            androidx.compose.ui.node.OwnedLayer r1 = (androidx.compose.ui.node.OwnedLayer) r1
            if (r1 == 0) goto L39
            r1.IsEnabledMessage(r5, r6)
            return r1
        L39:
            boolean r0 = r4.isHardwareAccelerated()
            if (r0 == 0) goto L4e
            boolean r0 = r4.ICustomTabsServiceStub
            if (r0 == 0) goto L4e
            androidx.compose.ui.platform.RenderNodeLayer r0 = new androidx.compose.ui.platform.RenderNodeLayer     // Catch: java.lang.Throwable -> L4b
            r0.<init>(r4, r5, r6)     // Catch: java.lang.Throwable -> L4b
            androidx.compose.ui.node.OwnedLayer r0 = (androidx.compose.ui.node.OwnedLayer) r0     // Catch: java.lang.Throwable -> L4b
            return r0
        L4b:
            r0 = 0
            r4.ICustomTabsServiceStub = r0
        L4e:
            androidx.compose.ui.platform.DrawChildContainer r0 = r4.MediaBrowserCompatCustomActionCallback
            if (r0 != 0) goto L8c
            androidx.compose.ui.platform.ViewLayer$Companion r0 = androidx.compose.ui.platform.ViewLayer.INSTANCE
            boolean r0 = androidx.compose.ui.platform.ViewLayer.Companion.FlutterError()
            if (r0 != 0) goto L68
            androidx.compose.ui.platform.ViewLayer$Companion r0 = androidx.compose.ui.platform.ViewLayer.INSTANCE
            android.view.View r0 = new android.view.View
            android.content.Context r1 = r4.getContext()
            r0.<init>(r1)
            androidx.compose.ui.platform.ViewLayer.Companion.ColorUtilsCompanion(r0)
        L68:
            androidx.compose.ui.platform.ViewLayer$Companion r0 = androidx.compose.ui.platform.ViewLayer.INSTANCE
            boolean r0 = androidx.compose.ui.platform.ViewLayer.Companion.ColorUtils()
            if (r0 == 0) goto L7a
            androidx.compose.ui.platform.DrawChildContainer r0 = new androidx.compose.ui.platform.DrawChildContainer
            android.content.Context r1 = r4.getContext()
            r0.<init>(r1)
            goto L85
        L7a:
            androidx.compose.ui.platform.ViewLayerContainer r0 = new androidx.compose.ui.platform.ViewLayerContainer
            android.content.Context r1 = r4.getContext()
            r0.<init>(r1)
            androidx.compose.ui.platform.DrawChildContainer r0 = (androidx.compose.ui.platform.DrawChildContainer) r0
        L85:
            r4.MediaBrowserCompatCustomActionCallback = r0
            android.view.View r0 = (android.view.View) r0
            r4.addView(r0)
        L8c:
            androidx.compose.ui.platform.DrawChildContainer r0 = r4.MediaBrowserCompatCustomActionCallback
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            androidx.compose.ui.platform.ViewLayer r1 = new androidx.compose.ui.platform.ViewLayer
            r1.<init>(r4, r0, r5, r6)
            androidx.compose.ui.node.OwnedLayer r1 = (androidx.compose.ui.node.OwnedLayer) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.IsEnabledMessage(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0):androidx.compose.ui.node.OwnedLayer");
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure p0, int p1) {
        AndroidAutofill androidAutofill;
        if (Build.VERSION.SDK_INT < 26 || p0 == null || (androidAutofill = this.ColorUtils) == null) {
            return;
        }
        AndroidAutofill_androidKt.IsEnabledMessageCompanion(androidAutofill, p0);
    }

    @Override // androidx.compose.ui.node.Owner
    public final void setShowLayoutBounds(boolean z) {
        this.showLayoutBounds = z;
    }

    public final void setLastMatrixRecalculationAnimationTime$ui_release(long j) {
        this.lastMatrixRecalculationAnimationTime = j;
    }

    public final void setConfigurationChangeObserver(Function1<? super Configuration, Unit> function1) {
        this.configurationChangeObserver = function1;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "");
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from getter */
    public final ViewConfiguration getMediaBrowserCompatConnectionCallbackConnectionCallbackApi21() {
        return this.MediaBrowserCompatConnectionCallbackConnectionCallbackApi21;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ICustomTabsService, reason: from getter */
    public final TextToolbar getAudioAttributesImplBaseParcelizer() {
        return this.AudioAttributesImplBaseParcelizer;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from getter */
    public final TextInputService getMediaBrowserCompatConnectionCallback() {
        return this.MediaBrowserCompatConnectionCallback;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from getter */
    public final SoftwareKeyboardController getMediaBrowserCompatApi21Impl() {
        return this.MediaBrowserCompatApi21Impl;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from getter */
    public final OwnerSnapshotObserver getWrite() {
        return this.write;
    }

    @Override // androidx.compose.ui.node.Owner
    public final boolean getShowLayoutBounds() {
        return this.showLayoutBounds;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from getter */
    public final LayoutNodeDrawScope getAudioAttributesImplApi26Parcelizer() {
        return this.AudioAttributesImplApi26Parcelizer;
    }

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from getter */
    public final SemanticsOwner getAudioAttributesCompatParcelizer() {
        return this.AudioAttributesCompatParcelizer;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: _CREATION, reason: from getter */
    public final LayoutNode getINotificationSideChannel_Parcel() {
        return this.INotificationSideChannel_Parcel;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: _BOUNDARY, reason: from getter */
    public final PointerIconService getITrustedWebActivityCallbackStubProxy() {
        return this.ITrustedWebActivityCallbackStubProxy;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from getter */
    public final ModifierLocalManager getIPostMessageServiceStubProxy() {
        return this.IPostMessageServiceStubProxy;
    }

    /* JADX INFO: renamed from: getLastMatrixRecalculationAnimationTime$ui_release, reason: from getter */
    public final long getLastMatrixRecalculationAnimationTime() {
        return this.lastMatrixRecalculationAnimationTime;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from getter */
    public final HapticFeedback getICustomTabsService_Parcel() {
        return this.ICustomTabsService_Parcel;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from getter */
    public final Font.ResourceLoader getICustomTabsCallback_Parcel() {
        return this.ICustomTabsCallback_Parcel;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final FocusOwner get_CREATION() {
        return this._CREATION;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
    public final DragAndDropManager getICustomTabsCallbackDefault() {
        return this.ICustomTabsCallbackDefault;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ToggleMessage, reason: from getter */
    public final Density getWakelockPlusApiCompanioncodec2() {
        return this.WakelockPlusApiCompanioncodec2;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final CoroutineContext getWakelockPlusApiCompanionExternalSyntheticLambda1() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda1;
    }

    public final Function1<Configuration, Unit> getConfigurationChangeObserver() {
        return this.configurationChangeObserver;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: IEngagementSignalsCallback_Parcel, reason: from getter and merged with bridge method [inline-methods] */
    public final AndroidClipboardManager FlutterError() {
        return this.ArtificialStackFrames;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final AutofillTree getMessages_gKt() {
        return this.Messages_gKt;
    }

    @Override // androidx.compose.ui.node.Owner
    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from getter and merged with bridge method [inline-methods] */
    public final AndroidAccessibilityManager ColorUtilsCompanion() {
        return this.WakelockPlusApiCompanion;
    }
}
