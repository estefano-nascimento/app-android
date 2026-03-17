package androidx.compose.ui.platform;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.graphics.RectF;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.SpannableString;
import android.util.LongSparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.collection.SparseArrayCompat;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.R;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.HitTestResult;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeKind;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.platform.AccessibilityIterators;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.coreshims.ContentCaptureSessionCompat;
import androidx.compose.ui.platform.coreshims.ViewCompatShims;
import androidx.compose.ui.platform.coreshims.ViewStructureCompat;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.ProgressBarRangeInfo;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.state.ToggleableState;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.platform.AndroidAccessibilitySpannableString_androidKt;
import androidx.compose.ui.text.platform.URLSpanCache;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.core.util.LongSparseArrayKt;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.appsamurai.storyly.exoplayer2.extractor.audio.AacUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.LongIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0090\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0000\u0018\u0000 Ê\u00012\u00020\u00012\u00020\u0002:\u0016Ë\u0001Ì\u0001Ê\u0001Í\u0001Î\u0001Ï\u0001Ð\u0001Ñ\u0001Ò\u0001Ó\u0001Ô\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u00122\u0006\u0010\u0004\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u000f\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000eH\u0080@¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ*\u0010\u0019\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u001b2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001cH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001dJ8\u0010\u0017\u001a\u00020\u001b2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e2\u0006\u0010\t\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u001cH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\u0014\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010!J\u001f\u0010%\u001a\u00020$2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010%\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b%\u0010'J?\u0010\u0017\u001a\u00020$2\u0006\u0010\u0004\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010)\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b\u0017\u0010*J\u0017\u0010\u0019\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020+H\u0000¢\u0006\u0004\b\u0019\u0010,JI\u0010%\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020-0.j\b\u0012\u0004\u0012\u00020-`/2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0100H\u0002¢\u0006\u0004\b%\u00102J\u0017\u00105\u001a\u0002042\u0006\u0010\u0004\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\b\u0017\u00107J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\b%\u00107J\u0017\u0010\u0019\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\b\u0019\u00108J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\b\u0014\u00109J\u0019\u0010\u000f\u001a\u0004\u0018\u00010:2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\b\u000f\u0010;J\u001b\u0010<\u001a\u0004\u0018\u00010\n2\b\u0010\u0004\u001a\u0004\u0018\u00010-H\u0002¢\u0006\u0004\b<\u00109J#\u0010\u0014\u001a\u0004\u0018\u00010=2\b\u0010\u0004\u001a\u0004\u0018\u00010-2\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010>J\u0019\u0010\u0014\u001a\u0004\u0018\u00010@2\u0006\u0010\u0004\u001a\u00020?H\u0002¢\u0006\u0004\b\u0014\u0010AJ\u000f\u0010B\u001a\u00020\u000eH\u0002¢\u0006\u0004\bB\u0010!J\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020C2\u0006\u0010\t\u001a\u00020CH\u0000¢\u0006\u0004\b\u000f\u0010DJ\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0017\u0010EJ\u0017\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\"J\u0017\u0010F\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\bF\u00108J\u0017\u0010G\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\bG\u00108J\u000f\u0010H\u001a\u00020\u000eH\u0002¢\u0006\u0004\bH\u0010!J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020IH\u0002¢\u0006\u0004\b\u0014\u0010JJ\u000f\u0010<\u001a\u00020\u000eH\u0000¢\u0006\u0004\b<\u0010!J/\u0010O\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020K2\u0006\u0010\t\u001a\u00020L2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010N0MH\u0000¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u000eH\u0000¢\u0006\u0004\bQ\u0010!J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020IH\u0000¢\u0006\u0004\b\u0019\u0010JJ\u000f\u0010F\u001a\u00020\u000eH\u0000¢\u0006\u0004\bF\u0010!J\u000f\u0010R\u001a\u00020\u000eH\u0000¢\u0006\u0004\bR\u0010!J\u0017\u0010T\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020SH\u0016¢\u0006\u0004\bV\u0010UJ\u001f\u0010%\u001a\u00020\u000e2\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010X0WH\u0000¢\u0006\u0004\b%\u0010YJ)\u0010\u0014\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0014\u0010ZJ'\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020[2\u0006\u0010\u000b\u001a\u00020-H\u0002¢\u0006\u0004\b\u0019\u0010\\J%\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00072\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020^0]H\u0002¢\u0006\u0004\b\u0017\u0010_J\u0017\u0010\u000f\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\"J\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020^H\u0002¢\u0006\u0004\b\u000f\u0010`J\u0017\u0010F\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\bF\u0010aJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\t\u001a\u00020bH\u0002¢\u0006\u0004\b\u000f\u0010cJ\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\t\u001a\u00020bH\u0002¢\u0006\u0004\b\u0017\u0010cJ\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010dJ\u0017\u0010%\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010eJ=\u0010\u0014\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010]H\u0002¢\u0006\u0004\b\u0014\u0010fJ)\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010gJ\u0017\u0010h\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\bh\u0010\u001aJ#\u0010\u0014\u001a\u00020\u000e2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110iH\u0002¢\u0006\u0004\b\u0014\u0010jJ%\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020I2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070kH\u0002¢\u0006\u0004\b\u0017\u0010lJ\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020IH\u0002¢\u0006\u0004\b\u0017\u0010JJ/\u0010\u0014\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0014\u0010mJ\u001f\u0010%\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\t\u001a\u00020[H\u0002¢\u0006\u0004\b%\u0010nJ\u001f\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\t\u001a\u00020[H\u0002¢\u0006\u0004\b\u0019\u0010nJ\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\t\u001a\u00020[H\u0002¢\u0006\u0004\b\u0014\u0010nJ\u001f\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\t\u001a\u00020[H\u0002¢\u0006\u0004\b\u0017\u0010nJ\u000f\u0010o\u001a\u00020\u000eH\u0002¢\u0006\u0004\bo\u0010!J\u000f\u0010p\u001a\u00020\u000eH\u0002¢\u0006\u0004\bp\u0010!JO\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020-012\u0006\u0010\u0004\u001a\u00020\u001b2\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020-0.j\b\u0012\u0004\u0012\u00020-`/2\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0100H\u0002¢\u0006\u0004\b\u0019\u0010qJ+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020-012\u0006\u0010\u0004\u001a\u00020\u001b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020-01H\u0002¢\u0006\u0004\b\u0019\u0010rJ#\u0010\u0017\u001a\u0004\u0018\u00010t2\b\u0010\u0004\u001a\u0004\u0018\u00010-2\u0006\u0010\t\u001a\u00020sH\u0002¢\u0006\u0004\b\u0017\u0010uJ/\u0010\u0017\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020-2\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u0017\u0010vJ-\u0010\u0019\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010w*\u00020(2\b\u0010\u0004\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010xJ\u0017\u0010Q\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\bQ\u0010yJ\u0017\u0010R\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\bR\u0010yJ\u0017\u0010<\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0007H\u0002¢\u0006\u0004\b<\u0010\u001aJ\u000f\u0010z\u001a\u00020\u000eH\u0002¢\u0006\u0004\bz\u0010!J\u0017\u0010{\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020-H\u0002¢\u0006\u0004\b{\u0010yJ\u0015\u0010%\u001a\u0004\u0018\u00010|*\u000203H\u0002¢\u0006\u0004\b%\u0010}J\u0015\u0010\u000f\u001a\u0004\u0018\u00010~*\u00020?H\u0002¢\u0006\u0004\b\u000f\u0010\u007fJ\u0016\u0010h\u001a\u0004\u0018\u00010\u0016*\u00020-H\u0002¢\u0006\u0005\bh\u0010\u0080\u0001R\u001c\u0010%\u001a\u00020\n8\u0001X\u0080D¢\u0006\u000e\n\u0005\bQ\u0010\u0081\u0001\u001a\u0005\b\u0017\u0010\u0082\u0001R\u001c\u0010\u0019\u001a\u00020\n8\u0001X\u0081D¢\u0006\u000e\n\u0005\bF\u0010\u0081\u0001\u001a\u0005\b%\u0010\u0082\u0001R\u0017\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bG\u0010\u0083\u0001R\u0017\u0010\u0014\u001a\u00020\u001b8\u0000@@X\u0081\f¢\u0006\u0007\n\u0005\b\u0019\u0010\u0084\u0001R\u0016\u0010\u0017\u001a\u00030\u0085\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b<\u0010\u0086\u0001R%\u0010<\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020(0\u0087\u00010\u0087\u00018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bh\u0010\u0088\u0001R\u001c\u0010G\u001a\t\u0012\u0004\u0012\u00020\u000e0\u0089\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b#\u0010\u008a\u0001R\"\u0010h\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u008b\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\b{\u0010\u008c\u0001R\u001b\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00070k8\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bB\u0010\u008d\u0001R\u0017\u0010F\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bR\u0010\u0084\u0001R\u001e\u0010R\u001a\u00020\u001b8\u0001@\u0000X\u0081\f¢\u0006\u000e\n\u0005\b \u0010\u0084\u0001\u001a\u0005\b\u0014\u0010\u008e\u0001R!\u0010 \u001a\u0004\u0018\u00010|8\u0000@\u0001X\u0081\u000e¢\u0006\u000f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0005\b%\u0010\u0091\u0001R+\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110i8C@\u0002X\u0083\u000e¢\u0006\u000f\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0005\b{\u0010\u0094\u0001R\u0018\u0010B\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0084\u0001R\u0019\u0010{\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bo\u0010\u0096\u0001R4\u0010\u0092\u0001\u001a\u001e\u0012\n\u0012\b*\u00030\u0097\u00010\u0097\u0001*\u000e\u0012\n\u0012\b*\u00030\u0097\u00010\u0097\u00010]018\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bH\u0010\u0098\u0001R\u0017\u0010o\u001a\u00030\u0099\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0018\u0010\u0095\u0001\u001a\u00020\u00078\u0002@\u0002X\u0083\u000e¢\u0006\u0007\n\u0005\bz\u0010\u0083\u0001R\u0016\u0010H\u001a\u00030\u009c\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bp\u0010\u009d\u0001R\u0018\u0010\u008f\u0001\u001a\u00020\u00078\u0000@\u0000X\u0081\f¢\u0006\u0007\n\u0005\b\u0014\u0010\u0083\u0001R=\u0010z\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u009e\u0001j\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\u009f\u00018\u0001@\u0000X\u0081\f¢\u0006\u000f\n\u0006\b \u0001\u0010¡\u0001\u001a\u0005\b\u0019\u0010¢\u0001R>\u0010£\u0001\u001a \u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u009e\u0001j\u000f\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007`\u009f\u00018\u0001@\u0000X\u0081\f¢\u0006\u000f\n\u0006\b£\u0001\u0010¡\u0001\u001a\u0005\b\u000f\u0010¢\u0001R\u0017\u0010 \u0001\u001a\u00020\u001b8CX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u008e\u0001R\u0016\u0010\u009a\u0001\u001a\u00020\u001b8AX\u0080\u0004¢\u0006\u0007\u001a\u0005\bG\u0010\u008e\u0001R\u0016\u0010p\u001a\u00020\u001b8CX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008f\u0001\u0010\u008e\u0001R\u0017\u0010¤\u0001\u001a\u00020\u001b8CX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u008e\u0001R,\u0010¦\u0001\u001a\u0015\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00070i0\u0087\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u0088\u0001R\u0019\u0010©\u0001\u001a\u0002048\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R%\u0010¥\u0001\u001a\u000f\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u001b0ª\u00018\u0000@\u0000X\u0081\f¢\u0006\u0007\n\u0005\b\u0017\u0010«\u0001R\u001f\u0010§\u0001\u001a\b\u0012\u0004\u0012\u00020\u00070k8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u008d\u0001R7\u0010\u00ad\u0001\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030¬\u00010\u009e\u0001j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030¬\u0001`\u009f\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b©\u0001\u0010¡\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010®\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010¯\u0001R7\u0010±\u0001\u001a\"\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030¬\u00010\u009e\u0001j\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0005\u0012\u00030¬\u0001`\u009f\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b±\u0001\u0010¡\u0001R%\u0010²\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020b008\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010\u0093\u0001R\u0019\u0010´\u0001\u001a\u00020b8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b²\u0001\u0010³\u0001R\u001b\u0010¶\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b°\u0001\u0010µ\u0001R$\u0010·\u0001\u001a\u000f\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020\u000e0ª\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b´\u0001\u0010«\u0001R\u001d\u0010¸\u0001\u001a\b\u0012\u0004\u0012\u00020^018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¶\u0001\u0010\u0098\u0001R\u0018\u0010º\u0001\u001a\u00030¹\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0019\u0010¼\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010\u0084\u0001R\u001d\u0010½\u0001\u001a\b\u0012\u0004\u0012\u00020I0k8\u0002X\u0083\u0004¢\u0006\b\n\u0006\b·\u0001\u0010\u008d\u0001R\u0018\u0010À\u0001\u001a\u00030¾\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\b¸\u0001\u0010¿\u0001R\u001a\u0010Ä\u0001\u001a\u00030Á\u00018\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010Â\u0001\u001a\u00030Å\u00018\u0002X\u0083\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R\u001e\u0010Æ\u0001\u001a\u00020\u00038\u0007X\u0087\u0004¢\u0006\u000f\n\u0006\b½\u0001\u0010È\u0001\u001a\u0005\bh\u0010É\u0001\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "Landroidx/core/view/AccessibilityDelegateCompat;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroidx/compose/ui/platform/AndroidComposeView;", "p0", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeView;)V", "", "Landroid/view/accessibility/AccessibilityNodeInfo;", "p1", "", "p2", "Landroid/os/Bundle;", "p3", "", "FlutterError", "(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Landroid/os/Bundle;)V", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "Landroid/graphics/Rect;", "(Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;)Landroid/graphics/Rect;", "IsEnabledMessageCompanion", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/platform/coreshims/ViewStructureCompat;", "IsEnabledMessage", "(ILandroidx/compose/ui/platform/coreshims/ViewStructureCompat;)V", "ColorUtilsCompanion", "(I)V", "", "Landroidx/compose/ui/geometry/Offset;", "(ZIJ)Z", "", "(Ljava/util/Collection;ZIJ)Z", "WakelockPlusApiCompanioncodec2", "()V", "(I)Z", "WakelockPlusApiCodec", "Landroid/view/accessibility/AccessibilityEvent;", "ColorUtils", "(II)Landroid/view/accessibility/AccessibilityEvent;", "(I)Landroid/view/accessibility/AccessibilityNodeInfo;", "", "p4", "(ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/CharSequence;)Landroid/view/accessibility/AccessibilityEvent;", "Landroid/view/MotionEvent;", "(Landroid/view/MotionEvent;)Z", "Landroidx/compose/ui/semantics/SemanticsNode;", "Ljava/util/ArrayList;", "Lkotlin/collections/ColorUtilsCompanion;", "", "", "(Landroidx/compose/ui/semantics/SemanticsNode;Ljava/util/ArrayList;Ljava/util/Map;)V", "Landroid/view/View;", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "getAccessibilityNodeProvider", "(Landroid/view/View;)Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "(Landroidx/compose/ui/semantics/SemanticsNode;)I", "(Landroidx/compose/ui/semantics/SemanticsNode;)Z", "(Landroidx/compose/ui/semantics/SemanticsNode;)Ljava/lang/String;", "Landroid/text/SpannableString;", "(Landroidx/compose/ui/semantics/SemanticsNode;)Landroid/text/SpannableString;", "Messages_gKt", "Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "(Landroidx/compose/ui/semantics/SemanticsNode;I)Landroidx/compose/ui/platform/AccessibilityIterators$TextSegmentIterator;", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "Landroidx/compose/ui/text/TextLayoutResult;", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Landroidx/compose/ui/text/TextLayoutResult;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "", "(FF)I", "(Z)V", "ToggleMessage", "WakelockPlusApiCompanion", "ICustomTabsCallbackDefault", "Landroidx/compose/ui/node/LayoutNode;", "(Landroidx/compose/ui/node/LayoutNode;)V", "", "", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "eY_", "([J[ILjava/util/function/Consumer;)V", "WakelockPlusApi", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Landroidx/lifecycle/LifecycleOwner;", "onStart", "(Landroidx/lifecycle/LifecycleOwner;)V", "onStop", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "(Landroid/util/LongSparseArray;)V", "(IILandroid/os/Bundle;)Z", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "(ILandroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/compose/ui/semantics/SemanticsNode;)V", "", "Landroidx/compose/ui/platform/ScrollObservationScope;", "(ILjava/util/List;)Z", "(Landroidx/compose/ui/platform/ScrollObservationScope;)V", "(I)I", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$SemanticsNodeCopy;", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$SemanticsNodeCopy;)V", "(ILjava/lang/String;)V", "(Landroid/view/accessibility/AccessibilityEvent;)Z", "(IILjava/lang/Integer;Ljava/util/List;)Z", "(IILjava/lang/String;)V", "ToggleMessageCompanion", "", "(Ljava/util/Map;)V", "Landroidx/collection/ArraySet;", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/collection/ArraySet;)V", "(Landroidx/compose/ui/semantics/SemanticsNode;IIZ)Z", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V", "_CREATION", "ICustomTabsCallbackStub", "(ZLjava/util/ArrayList;Ljava/util/Map;)Ljava/util/List;", "(ZLjava/util/List;)Ljava/util/List;", "Landroidx/compose/ui/geometry/Rect;", "Landroid/graphics/RectF;", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/geometry/Rect;)Landroid/graphics/RectF;", "(Landroidx/compose/ui/semantics/SemanticsNode;IZZ)Z", "T", "(Ljava/lang/CharSequence;I)Ljava/lang/CharSequence;", "(Landroidx/compose/ui/semantics/SemanticsNode;)V", "ICustomTabsService", "ArtificialStackFrames", "Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "(Landroid/view/View;)Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/semantics/SemanticsConfiguration;)Landroidx/compose/ui/text/AnnotatedString;", "(Landroidx/compose/ui/semantics/SemanticsNode;)Landroidx/compose/ui/platform/coreshims/ViewStructureCompat;", "Ljava/lang/String;", "()Ljava/lang/String;", "I", "Z", "Landroid/view/accessibility/AccessibilityManager;", "Landroid/view/accessibility/AccessibilityManager;", "Landroidx/collection/SparseArrayCompat;", "Landroidx/collection/SparseArrayCompat;", "Lkotlinx/coroutines/channels/Channel;", "Lkotlinx/coroutines/channels/Channel;", "Landroidx/collection/ArrayMap;", "Landroidx/collection/ArrayMap;", "Landroidx/collection/ArraySet;", "()Z", "CoroutineDebuggingKt", "Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;", "(Landroidx/compose/ui/platform/coreshims/ContentCaptureSessionCompat;)V", "_BOUNDARY", "Ljava/util/Map;", "()Ljava/util/Map;", "ICustomTabsCallback", "Landroid/view/accessibility/AccessibilityNodeInfo;", "Landroid/accessibilityservice/AccessibilityServiceInfo;", "Ljava/util/List;", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "ICustomTabsCallbackStubProxy", "Landroid/view/accessibility/AccessibilityManager$AccessibilityStateChangeListener;", "Landroid/os/Handler;", "Landroid/os/Handler;", "Ljava/util/HashMap;", "Lkotlin/collections/IsEnabledMessage;", "ICustomTabsServiceDefault", "Ljava/util/HashMap;", "()Ljava/util/HashMap;", "ICustomTabsCallback_Parcel", "IEngagementSignalsCallbackDefault", "IEngagementSignalsCallback", "ICustomTabsServiceStub", "ICustomTabsService_Parcel", "Landroidx/core/view/accessibility/AccessibilityNodeProviderCompat;", "ICustomTabsServiceStubProxy", "Lkotlin/Function1;", "Lkotlin/jvm/functions/Function1;", "Landroidx/compose/ui/semantics/ScrollAxisRange;", "IPostMessageService", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "IEngagementSignalsCallbackStubProxy", "IEngagementSignalsCallback_Parcel", "IEngagementSignalsCallbackStub", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$SemanticsNodeCopy;", "IPostMessageServiceDefault", "Ljava/lang/Integer;", "ITrustedWebActivityCallbackDefault", "ITrustedWebActivityCallback", "IPostMessageServiceStub", "Ljava/lang/Runnable;", "IPostMessageServiceStubProxy", "Ljava/lang/Runnable;", "IPostMessageService_Parcel", "ITrustedWebActivityServiceDefault", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;", "ITrustedWebActivityCallbackStubProxy", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus;", "ITrustedWebActivityCallbackStub", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus;", "ITrustedWebActivityCallback_Parcel", "Landroidx/compose/ui/text/platform/URLSpanCache;", "ITrustedWebActivityService", "Landroidx/compose/ui/text/platform/URLSpanCache;", "Landroidx/compose/ui/platform/AndroidComposeView;", "()Landroidx/compose/ui/platform/AndroidComposeView;", "Companion", "Api24Impl", "Api29Impl", "ComposeAccessibilityNodeProvider", "LtrBoundsComparator", "PendingTextTraversedEvent", "RtlBoundsComparator", "SemanticsNodeCopy", "TopBottomBoundsComparator", "TranslateStatus", "ViewTranslationHelperMethodsS"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidComposeViewAccessibilityDelegateCompat extends AccessibilityDelegateCompat implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final ArrayMap<Integer, ViewStructureCompat> ToggleMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    public boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private ContentCaptureSessionCompat WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: ICustomTabsCallback, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private List<AccessibilityServiceInfo> _BOUNDARY;

    /* JADX INFO: renamed from: ICustomTabsCallbackStub, reason: from kotlin metadata */
    private final Handler ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: ICustomTabsCallbackStubProxy, reason: from kotlin metadata */
    private final AccessibilityManager.AccessibilityStateChangeListener _CREATION;
    private HashMap<Integer, Integer> ICustomTabsCallback_Parcel;

    /* JADX INFO: renamed from: ICustomTabsService, reason: from kotlin metadata */
    private int ICustomTabsCallback;

    /* JADX INFO: renamed from: ICustomTabsServiceDefault, reason: from kotlin metadata */
    private HashMap<Integer, Integer> ICustomTabsService;

    /* JADX INFO: renamed from: ICustomTabsServiceStub, reason: from kotlin metadata */
    private PendingTextTraversedEvent IEngagementSignalsCallbackStubProxy;

    /* JADX INFO: renamed from: ICustomTabsServiceStubProxy, reason: from kotlin metadata */
    private final HashMap<Integer, ScrollAxisRange> IPostMessageService;

    /* JADX INFO: renamed from: ICustomTabsService_Parcel, reason: from kotlin metadata */
    private AccessibilityNodeProviderCompat ICustomTabsServiceStubProxy;

    /* JADX INFO: renamed from: IEngagementSignalsCallback, reason: from kotlin metadata */
    private SparseArrayCompat<Map<CharSequence, Integer>> ICustomTabsServiceStub;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackDefault, reason: from kotlin metadata */
    private ArraySet<Integer> ICustomTabsService_Parcel;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStub, reason: from kotlin metadata */
    private SemanticsNodeCopy IPostMessageServiceDefault;

    /* JADX INFO: renamed from: IEngagementSignalsCallbackStubProxy, reason: from kotlin metadata */
    private Integer ITrustedWebActivityCallbackDefault;
    private final HashMap<Integer, ScrollAxisRange> IEngagementSignalsCallback_Parcel;

    /* JADX INFO: renamed from: IPostMessageService, reason: from kotlin metadata */
    private Map<Integer, SemanticsNodeCopy> IEngagementSignalsCallbackStub;

    /* JADX INFO: renamed from: IPostMessageServiceDefault, reason: from kotlin metadata */
    private final Function1<ScrollObservationScope, Unit> ITrustedWebActivityCallback;

    /* JADX INFO: renamed from: IPostMessageServiceStub, reason: from kotlin metadata */
    private final AccessibilityManager.TouchExplorationStateChangeListener ITrustedWebActivityCallbackStubProxy;
    private final Runnable IPostMessageServiceStubProxy;
    private boolean IPostMessageService_Parcel;

    /* JADX INFO: renamed from: ITrustedWebActivityCallback, reason: from kotlin metadata */
    private final ArraySet<LayoutNode> ITrustedWebActivityServiceDefault;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackDefault, reason: from kotlin metadata */
    private final List<ScrollObservationScope> IPostMessageServiceStub;

    /* JADX INFO: renamed from: ITrustedWebActivityCallbackStub, reason: from kotlin metadata */
    private TranslateStatus ITrustedWebActivityCallback_Parcel;

    /* JADX INFO: renamed from: ITrustedWebActivityService, reason: from kotlin metadata */
    private final URLSpanCache ITrustedWebActivityCallbackStub;

    /* JADX INFO: renamed from: ITrustedWebActivityServiceDefault, reason: from kotlin metadata */
    private final AndroidComposeView ITrustedWebActivityService;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final android.view.accessibility.AccessibilityManager IsEnabledMessage;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    private final String ColorUtilsCompanion;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    private SparseArrayCompat<SparseArrayCompat<CharSequence>> Messages_gKt;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final String ColorUtils;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final Channel<Unit> WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private int FlutterError;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private boolean ToggleMessage;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    private final ArraySet<Integer> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private boolean WakelockPlusApiCompanionExternalSyntheticLambda0;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private Map<Integer, SemanticsNodeWithAdjustedBounds> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private AccessibilityNodeInfo ArtificialStackFrames;
    public static final int FlutterError = 8;
    private static final int[] ColorUtils = {R.id.ColorUtilsCompanion, R.id.ColorUtils, R.id.WakelockPlusApiCompanioncodec2, R.id.ICustomTabsService, R.id.IEngagementSignalsCallback, R.id.ICustomTabsServiceStubProxy, R.id.IEngagementSignalsCallbackDefault, R.id.ICustomTabsServiceStub, R.id.IPostMessageService, R.id.IEngagementSignalsCallbackStubProxy, R.id.IsEnabledMessage, R.id.FlutterError, R.id.IsEnabledMessageCompanion, R.id.WakelockPlusApiCompanion, R.id.ToggleMessageCompanion, R.id.WakelockPlusApi, R.id.Messages_gKt, R.id.ToggleMessage, R.id.WakelockPlusApiCompanionExternalSyntheticLambda1, R.id.WakelockPlusApiCodec, R.id.WakelockPlusApiCompanionExternalSyntheticLambda0, R.id.ArtificialStackFrames, R.id.ICustomTabsCallbackDefault, R.id.ICustomTabsCallback, R.id._BOUNDARY, R.id.CoroutineDebuggingKt, R.id._CREATION, R.id.ICustomTabsServiceDefault, R.id.ICustomTabsCallback_Parcel, R.id.ICustomTabsCallbackStubProxy, R.id.ICustomTabsCallbackStub, R.id.ICustomTabsService_Parcel};

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    public int CoroutineDebuggingKt = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public Function1<? super AccessibilityEvent, Boolean> IEngagementSignalsCallback = new Function1<AccessibilityEvent, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$onSendAccessibilityEvent$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AccessibilityEvent accessibilityEvent) {
            return Boolean.valueOf(this.IsEnabledMessageCompanion.getITrustedWebActivityService().getParent().requestSendAccessibilityEvent(this.IsEnabledMessageCompanion.getITrustedWebActivityService(), accessibilityEvent));
        }

        {
            super(1);
        }
    };

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$TranslateStatus;", "", "<init>", "(Ljava/lang/String;I)V", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    enum TranslateStatus {
        SHOW_ORIGINAL,
        SHOW_TRANSLATED
    }

    public AndroidComposeViewAccessibilityDelegateCompat(AndroidComposeView androidComposeView) {
        this.ITrustedWebActivityService = androidComposeView;
        Object systemService = androidComposeView.getContext().getSystemService("accessibility");
        Intrinsics.checkNotNull(systemService, "");
        android.view.accessibility.AccessibilityManager accessibilityManager = (android.view.accessibility.AccessibilityManager) systemService;
        this.IsEnabledMessage = accessibilityManager;
        this._CREATION = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda0
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                AndroidComposeViewAccessibilityDelegateCompat.ColorUtilsCompanion(this.ColorUtils, z);
            }
        };
        this.ITrustedWebActivityCallbackStubProxy = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda1
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                AndroidComposeViewAccessibilityDelegateCompat.IsEnabledMessageCompanion(this.IsEnabledMessageCompanion, z);
            }
        };
        this._BOUNDARY = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.ITrustedWebActivityCallback_Parcel = TranslateStatus.SHOW_ORIGINAL;
        this.ICustomTabsCallbackDefault = new Handler(Looper.getMainLooper());
        this.ICustomTabsServiceStubProxy = new AccessibilityNodeProviderCompat(new ComposeAccessibilityNodeProvider());
        this.ICustomTabsCallback = Integer.MIN_VALUE;
        this.IPostMessageService = new HashMap<>();
        this.IEngagementSignalsCallback_Parcel = new HashMap<>();
        this.Messages_gKt = new SparseArrayCompat<>(0, 1, null);
        this.ICustomTabsServiceStub = new SparseArrayCompat<>(0, 1, null);
        this.FlutterError = -1;
        this.ITrustedWebActivityServiceDefault = new ArraySet<>(0, 1, null);
        this.WakelockPlusApiCompanion = ChannelKt.ColorUtilsCompanion(1, null, 6);
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        this.ToggleMessageCompanion = new ArrayMap<>();
        this.WakelockPlusApi = new ArraySet<>(0, 1, null);
        this.WakelockPlusApiCodec = MapsKt.emptyMap();
        this.ICustomTabsService_Parcel = new ArraySet<>(0, 1, null);
        this.ICustomTabsCallback_Parcel = new HashMap<>();
        this.ICustomTabsService = new HashMap<>();
        this.ColorUtilsCompanion = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.ColorUtils = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.ITrustedWebActivityCallbackStub = new URLSpanCache();
        this.IEngagementSignalsCallbackStub = new LinkedHashMap();
        this.IPostMessageServiceDefault = new SemanticsNodeCopy(androidComposeView.getAudioAttributesCompatParcelizer().IsEnabledMessage(), MapsKt.emptyMap());
        androidComposeView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.1
            AnonymousClass1() {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View p0) {
                android.view.accessibility.AccessibilityManager accessibilityManager2 = AndroidComposeViewAccessibilityDelegateCompat.this.IsEnabledMessage;
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
                accessibilityManager2.addAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat._CREATION);
                accessibilityManager2.addTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.ITrustedWebActivityCallbackStubProxy);
                if (AndroidComposeViewAccessibilityDelegateCompat.this.getWakelockPlusApiCompanionExternalSyntheticLambda0()) {
                    return;
                }
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = AndroidComposeViewAccessibilityDelegateCompat.this;
                androidComposeViewAccessibilityDelegateCompat2.ColorUtils(androidComposeViewAccessibilityDelegateCompat2.ColorUtils(p0));
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View p0) {
                AndroidComposeViewAccessibilityDelegateCompat.this.ICustomTabsCallbackDefault.removeCallbacks(AndroidComposeViewAccessibilityDelegateCompat.this.IPostMessageServiceStubProxy);
                android.view.accessibility.AccessibilityManager accessibilityManager2 = AndroidComposeViewAccessibilityDelegateCompat.this.IsEnabledMessage;
                AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
                accessibilityManager2.removeAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat._CREATION);
                accessibilityManager2.removeTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.ITrustedWebActivityCallbackStubProxy);
                AndroidComposeViewAccessibilityDelegateCompat.this.ColorUtils((ContentCaptureSessionCompat) null);
            }
        });
        this.IPostMessageServiceStubProxy = new Runnable() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                AndroidComposeViewAccessibilityDelegateCompat.WakelockPlusApiCompanionExternalSyntheticLambda0(this.ColorUtilsCompanion);
            }
        };
        this.IPostMessageServiceStub = new ArrayList();
        this.ITrustedWebActivityCallback = new Function1<ScrollObservationScope, Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeededLambda$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(ScrollObservationScope scrollObservationScope) {
                IsEnabledMessageCompanion(scrollObservationScope);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(ScrollObservationScope scrollObservationScope) {
                this.IsEnabledMessage.FlutterError(scrollObservationScope);
            }

            {
                super(1);
            }
        };
    }

    public static final void ColorUtilsCompanion(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, boolean z) {
        List<AccessibilityServiceInfo> listEmptyList;
        if (z) {
            listEmptyList = androidComposeViewAccessibilityDelegateCompat.IsEnabledMessage.getEnabledAccessibilityServiceList(-1);
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        androidComposeViewAccessibilityDelegateCompat._BOUNDARY = listEmptyList;
    }

    public static final void IsEnabledMessageCompanion(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, boolean z) {
        androidComposeViewAccessibilityDelegateCompat._BOUNDARY = androidComposeViewAccessibilityDelegateCompat.IsEnabledMessage.getEnabledAccessibilityServiceList(-1);
    }

    private final boolean ICustomTabsCallback() {
        return WakelockPlusApiCompanion() || CoroutineDebuggingKt();
    }

    public final boolean WakelockPlusApiCompanion() {
        if (this.IsEnabledMessageCompanion) {
            return true;
        }
        return this.IsEnabledMessage.isEnabled() && (this._BOUNDARY.isEmpty() ^ true);
    }

    private final boolean CoroutineDebuggingKt() {
        return !AndroidComposeViewAccessibilityDelegateCompat_androidKt.ColorUtilsCompanion() && (this.WakelockPlusApiCompanioncodec2 != null || this.WakelockPlusApiCompanionExternalSyntheticLambda0);
    }

    private final boolean _BOUNDARY() {
        return this.IsEnabledMessageCompanion || (this.IsEnabledMessage.isEnabled() && this.IsEnabledMessage.isTouchExplorationEnabled());
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0011\b\u0002\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0012\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u001a\u0010\u000f\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\r\u0010\u0015R\u001a\u0010\u0013\u001a\u00020\u00048\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u001a\u0010\u001a\u001a\u00020\t8\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$PendingTextTraversedEvent;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "p0", "", "p1", "p2", "p3", "p4", "", "p5", "<init>", "(Landroidx/compose/ui/semantics/SemanticsNode;IIIIJ)V", "IsEnabledMessageCompanion", "I", "ColorUtilsCompanion", "()I", "IsEnabledMessage", "ColorUtils", "FlutterError", "Landroidx/compose/ui/semantics/SemanticsNode;", "()Landroidx/compose/ui/semantics/SemanticsNode;", "Messages_gKt", "J", "WakelockPlusApi", "()J", "ToggleMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class PendingTextTraversedEvent {

        /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
        private final int ColorUtilsCompanion;

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final int FlutterError;

        /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
        private final SemanticsNode IsEnabledMessage;

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final int ColorUtils;
        private final int IsEnabledMessageCompanion;

        /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
        private final long ToggleMessageCompanion;

        public PendingTextTraversedEvent(SemanticsNode semanticsNode, int i, int i2, int i3, int i4, long j) {
            this.IsEnabledMessage = semanticsNode;
            this.IsEnabledMessageCompanion = i;
            this.ColorUtilsCompanion = i2;
            this.ColorUtils = i3;
            this.FlutterError = i4;
            this.ToggleMessageCompanion = j;
        }

        /* JADX INFO: renamed from: WakelockPlusApi, reason: from getter */
        public final long getToggleMessageCompanion() {
            return this.ToggleMessageCompanion;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final int getFlutterError() {
            return this.FlutterError;
        }

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
        public final SemanticsNode getIsEnabledMessage() {
            return this.IsEnabledMessage;
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final int getColorUtilsCompanion() {
            return this.ColorUtilsCompanion;
        }

        /* JADX INFO: renamed from: ColorUtils, reason: from getter */
        public final int getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
        public final int getIsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }

    public final Map<Integer, SemanticsNodeWithAdjustedBounds> ArtificialStackFrames() {
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = false;
            this.WakelockPlusApiCodec = AndroidComposeViewAccessibilityDelegateCompat_androidKt.FlutterError(this.ITrustedWebActivityService.getAudioAttributesCompatParcelizer());
            if (WakelockPlusApiCompanion()) {
                _CREATION();
            }
        }
        return this.WakelockPlusApiCodec;
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\r8\u0007¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\u00168\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$SemanticsNodeCopy;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "p0", "", "", "Landroidx/compose/ui/platform/SemanticsNodeWithAdjustedBounds;", "p1", "<init>", "(Landroidx/compose/ui/semantics/SemanticsNode;Ljava/util/Map;)V", "", "ColorUtils", "()Z", "", "ColorUtilsCompanion", "Ljava/util/Set;", "IsEnabledMessageCompanion", "()Ljava/util/Set;", "IsEnabledMessage", "Landroidx/compose/ui/semantics/SemanticsNode;", "FlutterError", "()Landroidx/compose/ui/semantics/SemanticsNode;", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class SemanticsNodeCopy {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final Set<Integer> IsEnabledMessage = new LinkedHashSet();

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
        private final SemanticsConfiguration ColorUtils;

        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
        private final SemanticsNode FlutterError;

        public SemanticsNodeCopy(SemanticsNode semanticsNode, Map<Integer, SemanticsNodeWithAdjustedBounds> map) {
            this.FlutterError = semanticsNode;
            this.ColorUtils = semanticsNode.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            List<SemanticsNode> listIsEnabledMessage = semanticsNode.IsEnabledMessage(false, true);
            int size = listIsEnabledMessage.size();
            for (int i = 0; i < size; i++) {
                SemanticsNode semanticsNode2 = listIsEnabledMessage.get(i);
                if (map.containsKey(Integer.valueOf(semanticsNode2.getColorUtils()))) {
                    this.IsEnabledMessage.add(Integer.valueOf(semanticsNode2.getColorUtils()));
                }
            }
        }

        public final boolean ColorUtils() {
            SemanticsConfiguration semanticsConfiguration = this.ColorUtils;
            SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
            return semanticsConfiguration.FlutterError.containsKey(SemanticsProperties.ICustomTabsCallback());
        }

        /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
        public final SemanticsConfiguration getColorUtils() {
            return this.ColorUtils;
        }

        /* JADX INFO: renamed from: FlutterError, reason: from getter */
        public final SemanticsNode getFlutterError() {
            return this.FlutterError;
        }

        public final Set<Integer> IsEnabledMessageCompanion() {
            return this.IsEnabledMessage;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$1 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$1;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "p0", "", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        AnonymousClass1() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View p0) {
            android.view.accessibility.AccessibilityManager accessibilityManager2 = AndroidComposeViewAccessibilityDelegateCompat.this.IsEnabledMessage;
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
            accessibilityManager2.addAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat._CREATION);
            accessibilityManager2.addTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.ITrustedWebActivityCallbackStubProxy);
            if (AndroidComposeViewAccessibilityDelegateCompat.this.getWakelockPlusApiCompanionExternalSyntheticLambda0()) {
                return;
            }
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = AndroidComposeViewAccessibilityDelegateCompat.this;
            androidComposeViewAccessibilityDelegateCompat2.ColorUtils(androidComposeViewAccessibilityDelegateCompat2.ColorUtils(p0));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View p0) {
            AndroidComposeViewAccessibilityDelegateCompat.this.ICustomTabsCallbackDefault.removeCallbacks(AndroidComposeViewAccessibilityDelegateCompat.this.IPostMessageServiceStubProxy);
            android.view.accessibility.AccessibilityManager accessibilityManager2 = AndroidComposeViewAccessibilityDelegateCompat.this.IsEnabledMessage;
            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = AndroidComposeViewAccessibilityDelegateCompat.this;
            accessibilityManager2.removeAccessibilityStateChangeListener(androidComposeViewAccessibilityDelegateCompat._CREATION);
            accessibilityManager2.removeTouchExplorationStateChangeListener(androidComposeViewAccessibilityDelegateCompat.ITrustedWebActivityCallbackStubProxy);
            AndroidComposeViewAccessibilityDelegateCompat.this.ColorUtils((ContentCaptureSessionCompat) null);
        }
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner p0) {
        IsEnabledMessage(true);
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner p0) {
        IsEnabledMessage(false);
    }

    public final boolean ColorUtilsCompanion(boolean p0, int p1, long p2) {
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return IsEnabledMessage(ArtificialStackFrames().values(), p0, p1, p2);
        }
        return false;
    }

    private final boolean IsEnabledMessage(Collection<SemanticsNodeWithAdjustedBounds> p0, boolean p1, int p2, long p3) {
        SemanticsPropertyKey<ScrollAxisRange> semanticsPropertyKeyWakelockPlusApiCompanion;
        SemanticsConfiguration semanticsConfigurationFlutterError;
        Offset.Companion companion = Offset.ColorUtilsCompanion;
        if (Offset.FlutterError(p3, Offset.Companion.ColorUtilsCompanion())) {
            return false;
        }
        Offset.WakelockPlusApiCompanion(p3);
        if (p1) {
            SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
            semanticsPropertyKeyWakelockPlusApiCompanion = SemanticsProperties.IEngagementSignalsCallbackStub();
        } else if (!p1) {
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            semanticsPropertyKeyWakelockPlusApiCompanion = SemanticsProperties.WakelockPlusApiCompanion();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Collection<SemanticsNodeWithAdjustedBounds> collection = p0;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return false;
        }
        for (SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds : collection) {
            Rect rectIsEnabledMessageCompanion = RectHelper_androidKt.IsEnabledMessageCompanion(semanticsNodeWithAdjustedBounds.getColorUtilsCompanion());
            if (Offset.ToggleMessage(p3) >= rectIsEnabledMessageCompanion.ColorUtils && Offset.ToggleMessage(p3) < rectIsEnabledMessageCompanion.IsEnabledMessageCompanion && Offset.Messages_gKt(p3) >= rectIsEnabledMessageCompanion.FlutterError && Offset.Messages_gKt(p3) < rectIsEnabledMessageCompanion.IsEnabledMessage) {
                SemanticsNode flutterError = semanticsNodeWithAdjustedBounds.getFlutterError();
                if (flutterError.Messages_gKt && flutterError.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                    semanticsConfigurationFlutterError = flutterError.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                    flutterError.FlutterError(semanticsConfigurationFlutterError);
                } else {
                    semanticsConfigurationFlutterError = flutterError.WakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                ScrollAxisRange scrollAxisRange = (ScrollAxisRange) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfigurationFlutterError, semanticsPropertyKeyWakelockPlusApiCompanion);
                if (scrollAxisRange == null) {
                    continue;
                } else {
                    int i = scrollAxisRange.getColorUtils() ? -p2 : p2;
                    if (!(p2 == 0 && scrollAxisRange.getColorUtils()) && i >= 0) {
                        if (scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() < scrollAxisRange.FlutterError().invoke().floatValue()) {
                            return true;
                        }
                    } else if (scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() > 0.0f) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final AccessibilityNodeInfo ColorUtils(int p0) {
        LifecycleOwner isEnabledMessageCompanion;
        Lifecycle lifecycle;
        AndroidComposeView.ViewTreeOwners viewTreeOwnersIPostMessageService = this.ITrustedWebActivityService.IPostMessageService();
        if (((viewTreeOwnersIPostMessageService == null || (isEnabledMessageCompanion = viewTreeOwnersIPostMessageService.getIsEnabledMessageCompanion()) == null || (lifecycle = isEnabledMessageCompanion.getLifecycle()) == null) ? null : lifecycle.getState()) == Lifecycle.State.DESTROYED) {
            return null;
        }
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompatColorUtilsCompanion = AccessibilityNodeInfoCompat.ColorUtilsCompanion();
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = ArtificialStackFrames().get(Integer.valueOf(p0));
        if (semanticsNodeWithAdjustedBounds == null) {
            return null;
        }
        SemanticsNode flutterError = semanticsNodeWithAdjustedBounds.getFlutterError();
        if (p0 == -1) {
            ViewParent viewParentCoroutineDebuggingKt = ViewCompat.CoroutineDebuggingKt(this.ITrustedWebActivityService);
            accessibilityNodeInfoCompatColorUtilsCompanion.FlutterError(viewParentCoroutineDebuggingKt instanceof View ? (View) viewParentCoroutineDebuggingKt : null);
        } else {
            SemanticsNode semanticsNodeWakelockPlusApi = flutterError.WakelockPlusApi();
            Integer numValueOf = semanticsNodeWakelockPlusApi != null ? Integer.valueOf(semanticsNodeWakelockPlusApi.getColorUtils()) : null;
            if (numValueOf == null) {
                StringBuilder sb = new StringBuilder("semanticsNode ");
                sb.append(p0);
                sb.append(" has null parent");
                throw new IllegalStateException(sb.toString().toString());
            }
            int iIntValue = numValueOf.intValue();
            accessibilityNodeInfoCompatColorUtilsCompanion.FlutterError(this.ITrustedWebActivityService, iIntValue != this.ITrustedWebActivityService.getAudioAttributesCompatParcelizer().IsEnabledMessage().getColorUtils() ? iIntValue : -1);
        }
        accessibilityNodeInfoCompatColorUtilsCompanion.ColorUtilsCompanion(this.ITrustedWebActivityService, p0);
        accessibilityNodeInfoCompatColorUtilsCompanion.IsEnabledMessage(FlutterError(semanticsNodeWithAdjustedBounds));
        ColorUtilsCompanion(p0, accessibilityNodeInfoCompatColorUtilsCompanion, flutterError);
        return accessibilityNodeInfoCompatColorUtilsCompanion.IPostMessageServiceStub();
    }

    public final android.graphics.Rect FlutterError(SemanticsNodeWithAdjustedBounds p0) {
        android.graphics.Rect colorUtilsCompanion = p0.getColorUtilsCompanion();
        long jIsEnabledMessage = this.ITrustedWebActivityService.IsEnabledMessage(OffsetKt.ColorUtils(colorUtilsCompanion.left, colorUtilsCompanion.top));
        long jIsEnabledMessage2 = this.ITrustedWebActivityService.IsEnabledMessage(OffsetKt.ColorUtils(colorUtilsCompanion.right, colorUtilsCompanion.bottom));
        return new android.graphics.Rect((int) Math.floor(Offset.ToggleMessage(jIsEnabledMessage)), (int) Math.floor(Offset.Messages_gKt(jIsEnabledMessage)), (int) Math.ceil(Offset.ToggleMessage(jIsEnabledMessage2)), (int) Math.ceil(Offset.Messages_gKt(jIsEnabledMessage2)));
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u000026\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00020\u0001j\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002`\u0006B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bJC\u0010\f\u001a\u00020\u000b2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002H\u0016¢\u0006\u0004\b\f\u0010\r"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$TopBottomBoundsComparator;", "Ljava/util/Comparator;", "Lkotlin/Pair;", "Landroidx/compose/ui/geometry/Rect;", "", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/ColorUtilsCompanion;", "<init>", "()V", "p0", "p1", "", "ColorUtilsCompanion", "(Lkotlin/Pair;Lkotlin/Pair;)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class TopBottomBoundsComparator implements Comparator<Pair<? extends Rect, ? extends List<SemanticsNode>>> {
        public static final TopBottomBoundsComparator INSTANCE = new TopBottomBoundsComparator();

        private TopBottomBoundsComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final int compare(Pair<Rect, ? extends List<SemanticsNode>> p0, Pair<Rect, ? extends List<SemanticsNode>> p1) {
            int iCompare = Float.compare(p0.getFirst().getFlutterError(), p1.getFirst().getFlutterError());
            return iCompare != 0 ? iCompare : Float.compare(p0.getFirst().getIsEnabledMessage(), p1.getFirst().getIsEnabledMessage());
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$LtrBoundsComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/ColorUtilsCompanion;", "<init>", "()V", "p0", "p1", "", "ColorUtils", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/semantics/SemanticsNode;)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class LtrBoundsComparator implements Comparator<SemanticsNode> {
        public static final LtrBoundsComparator INSTANCE = new LtrBoundsComparator();

        private LtrBoundsComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ColorUtils */
        public final int compare(SemanticsNode p0, SemanticsNode p1) {
            Rect rectIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
            Rect rectIsEnabledMessageCompanion2 = p1.IsEnabledMessageCompanion();
            int iCompare = Float.compare(rectIsEnabledMessageCompanion.getColorUtils(), rectIsEnabledMessageCompanion2.getColorUtils());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(rectIsEnabledMessageCompanion.getFlutterError(), rectIsEnabledMessageCompanion2.getFlutterError());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(rectIsEnabledMessageCompanion.getIsEnabledMessage(), rectIsEnabledMessageCompanion2.getIsEnabledMessage());
            return iCompare3 != 0 ? iCompare3 : Float.compare(rectIsEnabledMessageCompanion.getIsEnabledMessageCompanion(), rectIsEnabledMessageCompanion2.getIsEnabledMessageCompanion());
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$RtlBoundsComparator;", "Ljava/util/Comparator;", "Landroidx/compose/ui/semantics/SemanticsNode;", "Lkotlin/ColorUtilsCompanion;", "<init>", "()V", "p0", "p1", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/semantics/SemanticsNode;Landroidx/compose/ui/semantics/SemanticsNode;)I"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class RtlBoundsComparator implements Comparator<SemanticsNode> {
        public static final RtlBoundsComparator INSTANCE = new RtlBoundsComparator();

        private RtlBoundsComparator() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: ColorUtilsCompanion */
        public final int compare(SemanticsNode p0, SemanticsNode p1) {
            Rect rectIsEnabledMessageCompanion = p0.IsEnabledMessageCompanion();
            Rect rectIsEnabledMessageCompanion2 = p1.IsEnabledMessageCompanion();
            int iCompare = Float.compare(rectIsEnabledMessageCompanion2.getIsEnabledMessageCompanion(), rectIsEnabledMessageCompanion.getIsEnabledMessageCompanion());
            if (iCompare != 0) {
                return iCompare;
            }
            int iCompare2 = Float.compare(rectIsEnabledMessageCompanion.getFlutterError(), rectIsEnabledMessageCompanion2.getFlutterError());
            if (iCompare2 != 0) {
                return iCompare2;
            }
            int iCompare3 = Float.compare(rectIsEnabledMessageCompanion.getIsEnabledMessage(), rectIsEnabledMessageCompanion2.getIsEnabledMessage());
            return iCompare3 != 0 ? iCompare3 : Float.compare(rectIsEnabledMessageCompanion2.getColorUtils(), rectIsEnabledMessageCompanion.getColorUtils());
        }
    }

    private final List<SemanticsNode> ColorUtilsCompanion(boolean p0, ArrayList<SemanticsNode> p1, Map<Integer, List<SemanticsNode>> p2) {
        ArrayList arrayList = new ArrayList();
        int lastIndex = CollectionsKt.getLastIndex(p1);
        int size = 0;
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                SemanticsNode semanticsNode = p1.get(i);
                if (i == 0 || !ColorUtilsCompanion((ArrayList<Pair<Rect, List<SemanticsNode>>>) arrayList, semanticsNode)) {
                    arrayList.add(new Pair(semanticsNode.IsEnabledMessageCompanion(), CollectionsKt.mutableListOf(semanticsNode)));
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        ArrayList arrayList2 = arrayList;
        CollectionsKt.sortWith(arrayList2, TopBottomBoundsComparator.INSTANCE);
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            Pair pair = (Pair) arrayList2.get(i2);
            List list = (List) pair.getSecond();
            final Comparator comparator = p0 ? RtlBoundsComparator.INSTANCE : LtrBoundsComparator.INSTANCE;
            LayoutNode.Companion companion = LayoutNode.ColorUtils;
            final Comparator<LayoutNode> comparatorIsEnabledMessageCompanion = LayoutNode.Companion.IsEnabledMessageCompanion();
            final Comparator comparator2 = new Comparator() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator.compare(t, t2);
                    return iCompare == 0 ? comparatorIsEnabledMessageCompanion.compare(((SemanticsNode) t).getWakelockPlusApiCompanion(), ((SemanticsNode) t2).getWakelockPlusApiCompanion()) : iCompare;
                }
            };
            CollectionsKt.sortWith(list, new Comparator() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$semanticComparator$$inlined$thenBy$2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int iCompare = comparator2.compare(t, t2);
                    return iCompare == 0 ? ComparisonsKt.compareValues(Integer.valueOf(((SemanticsNode) t).getColorUtils()), Integer.valueOf(((SemanticsNode) t2).getColorUtils())) : iCompare;
                }
            });
            arrayList3.addAll((Collection) pair.getSecond());
        }
        ArrayList arrayList4 = arrayList3;
        final AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2 androidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2 = new Function2<SemanticsNode, SemanticsNode, Integer>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(SemanticsNode semanticsNode2, SemanticsNode semanticsNode3) {
                SemanticsConfiguration semanticsConfigurationFlutterError;
                SemanticsConfiguration semanticsConfigurationFlutterError2;
                if (semanticsNode2.Messages_gKt && semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                    semanticsConfigurationFlutterError = semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                    semanticsNode2.FlutterError(semanticsConfigurationFlutterError);
                } else {
                    semanticsConfigurationFlutterError = semanticsNode2.WakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
                SemanticsPropertyKey<Float> semanticsPropertyKeyICustomTabsServiceStubProxy = SemanticsProperties.ICustomTabsServiceStubProxy();
                AndroidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1 androidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1 = new Function0<Float>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(0.0f);
                    }
                };
                Object objInvoke = semanticsConfigurationFlutterError.FlutterError.get(semanticsPropertyKeyICustomTabsServiceStubProxy);
                if (objInvoke == null) {
                    objInvoke = androidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1.invoke();
                }
                float fFloatValue = ((Number) objInvoke).floatValue();
                if (semanticsNode3.Messages_gKt && semanticsNode3.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                    semanticsConfigurationFlutterError2 = semanticsNode3.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                    semanticsNode3.FlutterError(semanticsConfigurationFlutterError2);
                } else {
                    semanticsConfigurationFlutterError2 = semanticsNode3.WakelockPlusApiCompanionExternalSyntheticLambda0;
                }
                SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
                SemanticsPropertyKey<Float> semanticsPropertyKeyICustomTabsServiceStubProxy2 = SemanticsProperties.ICustomTabsServiceStubProxy();
                AndroidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1 androidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$12 = new Function0<Float>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$1
                    @Override // kotlin.jvm.functions.Function0
                    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                    public final Float invoke() {
                        return Float.valueOf(0.0f);
                    }
                };
                Object objInvoke2 = semanticsConfigurationFlutterError2.FlutterError.get(semanticsPropertyKeyICustomTabsServiceStubProxy2);
                if (objInvoke2 == null) {
                    objInvoke2 = androidComposeViewAccessibilityDelegateCompat_androidKt$traversalIndex$12.invoke();
                }
                return Integer.valueOf(Float.compare(fFloatValue, ((Number) objInvoke2).floatValue()));
            }
        };
        CollectionsKt.sortWith(arrayList4, new Comparator() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$$ExternalSyntheticLambda3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AndroidComposeViewAccessibilityDelegateCompat.FlutterError(androidComposeViewAccessibilityDelegateCompat$sortByGeometryGroupings$2, obj, obj2);
            }
        });
        while (size <= CollectionsKt.getLastIndex(arrayList4)) {
            List<SemanticsNode> list2 = p2.get(Integer.valueOf(((SemanticsNode) arrayList3.get(size)).getColorUtils()));
            if (list2 != null) {
                if (WakelockPlusApiCompanion((SemanticsNode) arrayList3.get(size))) {
                    size++;
                } else {
                    arrayList3.remove(size);
                }
                arrayList3.addAll(size, list2);
                size += list2.size();
            } else {
                size++;
            }
        }
        return arrayList4;
    }

    private static final boolean ColorUtilsCompanion(ArrayList<Pair<Rect, List<SemanticsNode>>> arrayList, SemanticsNode semanticsNode) {
        float flutterError = semanticsNode.IsEnabledMessageCompanion().getFlutterError();
        float isEnabledMessage = semanticsNode.IsEnabledMessageCompanion().getIsEnabledMessage();
        boolean z = flutterError >= isEnabledMessage;
        int lastIndex = CollectionsKt.getLastIndex(arrayList);
        if (lastIndex >= 0) {
            int i = 0;
            while (true) {
                Rect first = arrayList.get(i).getFirst();
                boolean z2 = first.getFlutterError() >= first.getIsEnabledMessage();
                if (!z && !z2 && Math.max(flutterError, first.getFlutterError()) < Math.min(isEnabledMessage, first.getIsEnabledMessage())) {
                    arrayList.set(i, new Pair<>(new Rect(Math.max(first.ColorUtils, 0.0f), Math.max(first.FlutterError, flutterError), Math.min(first.IsEnabledMessageCompanion, Float.POSITIVE_INFINITY), Math.min(first.IsEnabledMessage, isEnabledMessage)), arrayList.get(i).getSecond()));
                    arrayList.get(i).getSecond().add(semanticsNode);
                    return true;
                }
                if (i == lastIndex) {
                    break;
                }
                i++;
            }
        }
        return false;
    }

    public static final int FlutterError(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    private final List<SemanticsNode> ColorUtilsCompanion(boolean p0, List<SemanticsNode> p1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList<SemanticsNode> arrayList = new ArrayList<>();
        int size = p1.size();
        for (int i = 0; i < size; i++) {
            ColorUtils(p1.get(i), arrayList, linkedHashMap);
        }
        return ColorUtilsCompanion(p0, arrayList, linkedHashMap);
    }

    private final void _CREATION() {
        this.ICustomTabsCallback_Parcel.clear();
        this.ICustomTabsService.clear();
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = ArtificialStackFrames().get(-1);
        SemanticsNode flutterError = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.getFlutterError() : null;
        Intrinsics.checkNotNull(flutterError);
        int i = 1;
        List<SemanticsNode> listColorUtilsCompanion = ColorUtilsCompanion(flutterError.WakelockPlusApiCompanion.get_BOUNDARY() == LayoutDirection.Rtl, CollectionsKt.mutableListOf(flutterError));
        int lastIndex = CollectionsKt.getLastIndex(listColorUtilsCompanion);
        if (lastIndex <= 0) {
            return;
        }
        while (true) {
            int colorUtils = listColorUtilsCompanion.get(i - 1).getColorUtils();
            int colorUtils2 = listColorUtilsCompanion.get(i).getColorUtils();
            this.ICustomTabsCallback_Parcel.put(Integer.valueOf(colorUtils), Integer.valueOf(colorUtils2));
            this.ICustomTabsService.put(Integer.valueOf(colorUtils2), Integer.valueOf(colorUtils));
            if (i == lastIndex) {
                return;
            } else {
                i++;
            }
        }
    }

    private final boolean WakelockPlusApiCompanion(SemanticsNode p0) {
        boolean z = (AndroidComposeViewAccessibilityDelegateCompat_androidKt.Messages_gKt(p0) == null && FlutterError(p0) == null && IsEnabledMessageCompanion(p0) == null && !ColorUtilsCompanion(p0)) ? false : true;
        if (p0.getWakelockPlusApiCompanionExternalSyntheticLambda0().ColorUtils) {
            return true;
        }
        return p0.Messages_gKt() && z;
    }

    /* JADX WARN: Removed duplicated region for block: B:401:0x02ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void ColorUtilsCompanion(int r17, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r18, androidx.compose.ui.semantics.SemanticsNode r19) {
        /*
            Method dump skipped, instruction units count: 2367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.ColorUtilsCompanion(int, androidx.core.view.accessibility.AccessibilityNodeInfoCompat, androidx.compose.ui.semantics.SemanticsNode):void");
    }

    private static final boolean ColorUtils(ScrollAxisRange scrollAxisRange) {
        return (scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() < scrollAxisRange.FlutterError().invoke().floatValue() && !scrollAxisRange.getColorUtils()) || (scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() > 0.0f && scrollAxisRange.getColorUtils());
    }

    private static final boolean FlutterError(ScrollAxisRange scrollAxisRange) {
        return (scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() > 0.0f && !scrollAxisRange.getColorUtils()) || (scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() < scrollAxisRange.FlutterError().invoke().floatValue() && scrollAxisRange.getColorUtils());
    }

    private final void ColorUtils(SemanticsNode p0, AccessibilityNodeInfoCompat p1) {
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.containsKey(SemanticsProperties.Messages_gKt())) {
            p1.WakelockPlusApiCompanion(true);
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            p1.FlutterError((CharSequence) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda02, SemanticsProperties.Messages_gKt()));
        }
    }

    private final String IsEnabledMessageCompanion(SemanticsNode p0) {
        int iCoerceIn;
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        Object objColorUtilsCompanion = SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.ICustomTabsServiceDefault());
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
        ToggleableState toggleableState = (ToggleableState) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda02, SemanticsProperties.IEngagementSignalsCallbackDefault());
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda03 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties3 = SemanticsProperties.INSTANCE;
        Role role = (Role) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda03, SemanticsProperties.ICustomTabsCallbackStubProxy);
        if (toggleableState != null) {
            int i = WhenMappings.$EnumSwitchMapping$0[toggleableState.ordinal()];
            if (i == 1) {
                Role.Companion companion = Role.INSTANCE;
                int iMessages_gKt = Role.Companion.Messages_gKt();
                if (role != null && Role.IsEnabledMessage(role.ColorUtilsCompanion, iMessages_gKt) && objColorUtilsCompanion == null) {
                    objColorUtilsCompanion = this.ITrustedWebActivityService.getContext().getResources().getString(R.string.WakelockPlusApiCodec);
                }
            } else if (i == 2) {
                Role.Companion companion2 = Role.INSTANCE;
                int iMessages_gKt2 = Role.Companion.Messages_gKt();
                if (role != null && Role.IsEnabledMessage(role.ColorUtilsCompanion, iMessages_gKt2) && objColorUtilsCompanion == null) {
                    objColorUtilsCompanion = this.ITrustedWebActivityService.getContext().getResources().getString(R.string.ToggleMessageCompanion);
                }
            } else if (i == 3 && objColorUtilsCompanion == null) {
                objColorUtilsCompanion = this.ITrustedWebActivityService.getContext().getResources().getString(R.string.Messages_gKt);
            }
        }
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda04 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties4 = SemanticsProperties.INSTANCE;
        Boolean bool = (Boolean) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda04, SemanticsProperties.ICustomTabsCallbackStubProxy());
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            Role.Companion companion3 = Role.INSTANCE;
            int iWakelockPlusApiCompanion = Role.Companion.WakelockPlusApiCompanion();
            if ((role == null || !Role.IsEnabledMessage(role.ColorUtilsCompanion, iWakelockPlusApiCompanion)) && objColorUtilsCompanion == null) {
                if (zBooleanValue) {
                    objColorUtilsCompanion = this.ITrustedWebActivityService.getContext().getResources().getString(R.string.WakelockPlusApiCompanionExternalSyntheticLambda1);
                } else {
                    objColorUtilsCompanion = this.ITrustedWebActivityService.getContext().getResources().getString(R.string.WakelockPlusApiCompanion);
                }
            }
        }
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda05 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties5 = SemanticsProperties.INSTANCE;
        ProgressBarRangeInfo progressBarRangeInfo = (ProgressBarRangeInfo) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda05, SemanticsProperties._CREATION());
        if (progressBarRangeInfo != null) {
            ProgressBarRangeInfo.Companion companion4 = ProgressBarRangeInfo.INSTANCE;
            if (progressBarRangeInfo != ProgressBarRangeInfo.Companion.IsEnabledMessage()) {
                if (objColorUtilsCompanion == null) {
                    ClosedFloatingPointRange<Float> closedFloatingPointRangeColorUtilsCompanion = progressBarRangeInfo.ColorUtilsCompanion();
                    float fCoerceIn = RangesKt.coerceIn(closedFloatingPointRangeColorUtilsCompanion.getEndInclusive().floatValue() - closedFloatingPointRangeColorUtilsCompanion.getStart().floatValue() == 0.0f ? 0.0f : (progressBarRangeInfo.getIsEnabledMessage() - closedFloatingPointRangeColorUtilsCompanion.getStart().floatValue()) / (closedFloatingPointRangeColorUtilsCompanion.getEndInclusive().floatValue() - closedFloatingPointRangeColorUtilsCompanion.getStart().floatValue()), 0.0f, 1.0f);
                    if (fCoerceIn == 0.0f) {
                        iCoerceIn = 0;
                    } else {
                        iCoerceIn = fCoerceIn != 1.0f ? RangesKt.coerceIn(MathKt.roundToInt(fCoerceIn * 100.0f), 1, 99) : 100;
                    }
                    objColorUtilsCompanion = this.ITrustedWebActivityService.getContext().getResources().getString(R.string.ICustomTabsCallback, Integer.valueOf(iCoerceIn));
                }
            } else if (objColorUtilsCompanion == null) {
                objColorUtilsCompanion = this.ITrustedWebActivityService.getContext().getResources().getString(R.string.ToggleMessage);
            }
        }
        return (String) objColorUtilsCompanion;
    }

    private final void IsEnabledMessageCompanion(SemanticsNode p0, AccessibilityNodeInfoCompat p1) {
        p1.Messages_gKt(IsEnabledMessageCompanion(p0));
    }

    private final boolean ColorUtilsCompanion(SemanticsNode p0) {
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        ToggleableState toggleableState = (ToggleableState) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.IEngagementSignalsCallbackDefault());
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
        Role role = (Role) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda02, SemanticsProperties.ICustomTabsCallbackStubProxy);
        boolean z = true;
        boolean z2 = toggleableState != null;
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda03 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties3 = SemanticsProperties.INSTANCE;
        if (((Boolean) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda03, SemanticsProperties.ICustomTabsCallbackStubProxy())) == null) {
            return z2;
        }
        Role.Companion companion = Role.INSTANCE;
        int iWakelockPlusApiCompanion = Role.Companion.WakelockPlusApiCompanion();
        if (role != null && Role.IsEnabledMessage(role.ColorUtilsCompanion, iWakelockPlusApiCompanion)) {
            z = z2;
        }
        return z;
    }

    private final void ColorUtilsCompanion(SemanticsNode p0, AccessibilityNodeInfoCompat p1) {
        p1.ColorUtilsCompanion(ColorUtilsCompanion(p0));
    }

    private final SpannableString FlutterError(SemanticsNode p0) {
        AnnotatedString annotatedString;
        FontFamily.Resolver resolverMessages_gKt = this.ITrustedWebActivityService.Messages_gKt();
        AnnotatedString annotatedStringFlutterError = FlutterError(p0.getWakelockPlusApiCompanionExternalSyntheticLambda0());
        SpannableString spannableStringFlutterError = null;
        SpannableString spannableString = (SpannableString) ColorUtilsCompanion(annotatedStringFlutterError != null ? AndroidAccessibilitySpannableString_androidKt.FlutterError(annotatedStringFlutterError, this.ITrustedWebActivityService.WakelockPlusApiCompanioncodec2, resolverMessages_gKt, this.ITrustedWebActivityCallbackStub) : null, AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND);
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        List list = (List) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.ICustomTabsService_Parcel);
        if (list != null && (annotatedString = (AnnotatedString) CollectionsKt.firstOrNull(list)) != null) {
            spannableStringFlutterError = AndroidAccessibilitySpannableString_androidKt.FlutterError(annotatedString, this.ITrustedWebActivityService.WakelockPlusApiCompanioncodec2, resolverMessages_gKt, this.ITrustedWebActivityCallbackStub);
        }
        return spannableString == null ? (SpannableString) ColorUtilsCompanion(spannableStringFlutterError, AacUtil.AAC_LC_MAX_RATE_BYTES_PER_SECOND) : spannableString;
    }

    private final void IsEnabledMessage(SemanticsNode p0, AccessibilityNodeInfoCompat p1) {
        p1.ToggleMessage(FlutterError(p0));
    }

    private final boolean FlutterError(int p0) {
        if (!_BOUNDARY() || IsEnabledMessage(p0)) {
            return false;
        }
        int i = this.ICustomTabsCallback;
        if (i != Integer.MIN_VALUE) {
            IsEnabledMessageCompanion$default(this, i, C.DEFAULT_BUFFER_SEGMENT_SIZE, null, null, 12, null);
        }
        this.ICustomTabsCallback = p0;
        this.ITrustedWebActivityService.invalidate();
        IsEnabledMessageCompanion$default(this, p0, 32768, null, null, 12, null);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean IsEnabledMessageCompanion$default(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, int i, int i2, Integer num, List list, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        if ((i3 & 8) != 0) {
            list = null;
        }
        return androidComposeViewAccessibilityDelegateCompat.IsEnabledMessageCompanion(i, i2, num, (List<String>) list);
    }

    private final boolean IsEnabledMessageCompanion(int p0, int p1, Integer p2, List<String> p3) {
        if (p0 == Integer.MIN_VALUE || !ICustomTabsCallback()) {
            return false;
        }
        AccessibilityEvent accessibilityEventColorUtils = ColorUtils(p0, p1);
        if (p2 != null) {
            accessibilityEventColorUtils.setContentChangeTypes(p2.intValue());
        }
        if (p3 != null) {
            accessibilityEventColorUtils.setContentDescription(ListUtilsKt.IsEnabledMessageCompanion(p3, ",", null, null, 0, null, null, 62));
        }
        return ColorUtils(accessibilityEventColorUtils);
    }

    private final boolean ColorUtils(AccessibilityEvent p0) {
        if (!WakelockPlusApiCompanion()) {
            return false;
        }
        if (p0.getEventType() == 2048 || p0.getEventType() == 32768) {
            this.IPostMessageService_Parcel = true;
        }
        try {
            return this.IEngagementSignalsCallback.invoke(p0).booleanValue();
        } finally {
            this.IPostMessageService_Parcel = false;
        }
    }

    private final AccessibilityEvent ColorUtils(int p0, int p1) {
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds;
        SemanticsConfiguration semanticsConfigurationFlutterError;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(p1);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        accessibilityEventObtain.setPackageName(this.ITrustedWebActivityService.getContext().getPackageName());
        accessibilityEventObtain.setSource(this.ITrustedWebActivityService, p0);
        if (WakelockPlusApiCompanion() && (semanticsNodeWithAdjustedBounds = ArtificialStackFrames().get(Integer.valueOf(p0))) != null) {
            SemanticsNode flutterError = semanticsNodeWithAdjustedBounds.getFlutterError();
            if (flutterError.Messages_gKt && flutterError.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
                semanticsConfigurationFlutterError = flutterError.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
                flutterError.FlutterError(semanticsConfigurationFlutterError);
            } else {
                semanticsConfigurationFlutterError = flutterError.WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
            SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
            accessibilityEventObtain.setPassword(semanticsConfigurationFlutterError.FlutterError.containsKey(SemanticsProperties.ICustomTabsCallbackDefault()));
        }
        return accessibilityEventObtain;
    }

    private final AccessibilityEvent IsEnabledMessage(int p0, Integer p1, Integer p2, Integer p3, CharSequence p4) {
        AccessibilityEvent accessibilityEventColorUtils = ColorUtils(p0, 8192);
        if (p1 != null) {
            accessibilityEventColorUtils.setFromIndex(p1.intValue());
        }
        if (p2 != null) {
            accessibilityEventColorUtils.setToIndex(p2.intValue());
        }
        if (p3 != null) {
            accessibilityEventColorUtils.setItemCount(p3.intValue());
        }
        if (p4 != null) {
            accessibilityEventColorUtils.getText().add(p4);
        }
        return accessibilityEventColorUtils;
    }

    private final boolean IsEnabledMessageCompanion(int p0) {
        if (!IsEnabledMessage(p0)) {
            return false;
        }
        this.ICustomTabsCallback = Integer.MIN_VALUE;
        this.ArtificialStackFrames = null;
        this.ITrustedWebActivityService.invalidate();
        IsEnabledMessageCompanion$default(this, p0, C.DEFAULT_BUFFER_SEGMENT_SIZE, null, null, 12, null);
        return true;
    }

    private static final boolean IsEnabledMessage(ScrollAxisRange scrollAxisRange, float f) {
        return (f < 0.0f && scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() > 0.0f) || (f > 0.0f && scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() < scrollAxisRange.FlutterError().invoke().floatValue());
    }

    private static final float IsEnabledMessageCompanion(float f, float f2) {
        if (Math.signum(f) == Math.signum(f2)) {
            return Math.abs(f) >= Math.abs(f2) ? f2 : f;
        }
        return 0.0f;
    }

    public final void FlutterError(int p0, AccessibilityNodeInfo p1, String p2, Bundle p3) {
        SemanticsNode flutterError;
        TextLayoutResult textLayoutResultIsEnabledMessageCompanion;
        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = ArtificialStackFrames().get(Integer.valueOf(p0));
        if (semanticsNodeWithAdjustedBounds == null || (flutterError = semanticsNodeWithAdjustedBounds.getFlutterError()) == null) {
            return;
        }
        String strMessages_gKt = Messages_gKt(flutterError);
        if (Intrinsics.areEqual(p2, this.ColorUtilsCompanion)) {
            Integer num = this.ICustomTabsCallback_Parcel.get(Integer.valueOf(p0));
            if (num != null) {
                p1.getExtras().putInt(p2, num.intValue());
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(p2, this.ColorUtils)) {
            Integer num2 = this.ICustomTabsService.get(Integer.valueOf(p0));
            if (num2 != null) {
                p1.getExtras().putInt(p2, num2.intValue());
                return;
            }
            return;
        }
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = flutterError.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.containsKey(SemanticsActions.WakelockPlusApi()) && p3 != null && Intrinsics.areEqual(p2, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            int i = p3.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
            int i2 = p3.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
            if (i2 <= 0 || i < 0) {
                return;
            }
            if (i >= (strMessages_gKt != null ? strMessages_gKt.length() : Integer.MAX_VALUE) || (textLayoutResultIsEnabledMessageCompanion = IsEnabledMessageCompanion(flutterError.getWakelockPlusApiCompanionExternalSyntheticLambda0())) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = i + i3;
                if (i4 >= textLayoutResultIsEnabledMessageCompanion.getIsEnabledMessageCompanion().getWakelockPlusApiCodec().length()) {
                    arrayList.add(null);
                } else {
                    arrayList.add(IsEnabledMessage(flutterError, textLayoutResultIsEnabledMessageCompanion.FlutterError.FlutterError(i4)));
                }
            }
            p1.getExtras().putParcelableArray(p2, (Parcelable[]) arrayList.toArray(new RectF[0]));
            return;
        }
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = flutterError.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (wakelockPlusApiCompanionExternalSyntheticLambda02.FlutterError.containsKey(SemanticsProperties.ICustomTabsService()) && p3 != null && Intrinsics.areEqual(p2, "androidx.compose.ui.semantics.testTag")) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda03 = flutterError.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            String str = (String) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda03, SemanticsProperties.ICustomTabsService());
            if (str != null) {
                p1.getExtras().putCharSequence(p2, str);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(p2, "androidx.compose.ui.semantics.id")) {
            p1.getExtras().putInt(p2, flutterError.getColorUtils());
        }
    }

    private final RectF IsEnabledMessage(SemanticsNode p0, Rect p1) {
        if (p0 == null) {
            return null;
        }
        Rect rectColorUtils = p1.ColorUtils(p0.ToggleMessage());
        Rect rectColorUtils2 = p0.ColorUtils();
        Rect rectIsEnabledMessage = rectColorUtils.FlutterError(rectColorUtils2) ? rectColorUtils.IsEnabledMessage(rectColorUtils2) : null;
        if (rectIsEnabledMessage == null) {
            return null;
        }
        long jIsEnabledMessage = this.ITrustedWebActivityService.IsEnabledMessage(OffsetKt.ColorUtils(rectIsEnabledMessage.getColorUtils(), rectIsEnabledMessage.getFlutterError()));
        long jIsEnabledMessage2 = this.ITrustedWebActivityService.IsEnabledMessage(OffsetKt.ColorUtils(rectIsEnabledMessage.getIsEnabledMessageCompanion(), rectIsEnabledMessage.getIsEnabledMessage()));
        return new RectF(Offset.ToggleMessage(jIsEnabledMessage), Offset.Messages_gKt(jIsEnabledMessage), Offset.ToggleMessage(jIsEnabledMessage2), Offset.Messages_gKt(jIsEnabledMessage2));
    }

    public final boolean ColorUtilsCompanion(MotionEvent p0) {
        if (!_BOUNDARY()) {
            return false;
        }
        int action = p0.getAction();
        if (action == 7 || action == 9) {
            int iFlutterError = FlutterError(p0.getX(), p0.getY());
            boolean zDispatchGenericMotionEvent = this.ITrustedWebActivityService.IEngagementSignalsCallback().dispatchGenericMotionEvent(p0);
            Messages_gKt(iFlutterError);
            if (iFlutterError == Integer.MIN_VALUE) {
                return zDispatchGenericMotionEvent;
            }
            return true;
        }
        if (action != 10) {
            return false;
        }
        if (this.CoroutineDebuggingKt != Integer.MIN_VALUE) {
            Messages_gKt(Integer.MIN_VALUE);
            return true;
        }
        return this.ITrustedWebActivityService.IEngagementSignalsCallback().dispatchGenericMotionEvent(p0);
    }

    public final int FlutterError(float p0, float p1) {
        NodeChain iCustomTabsCallback_Parcel;
        this.ITrustedWebActivityService.ColorUtilsCompanion(true);
        HitTestResult hitTestResult = new HitTestResult();
        this.ITrustedWebActivityService.getINotificationSideChannel_Parcel().FlutterError(OffsetKt.ColorUtils(p0, p1), hitTestResult, true);
        Modifier.Node node = (Modifier.Node) CollectionsKt.lastOrNull((List) hitTestResult);
        LayoutNode layoutNodeIsEnabledMessage = node != null ? DelegatableNodeKt.IsEnabledMessage(node) : null;
        if (layoutNodeIsEnabledMessage != null && (iCustomTabsCallback_Parcel = layoutNodeIsEnabledMessage.getICustomTabsCallback_Parcel()) != null) {
            if ((iCustomTabsCallback_Parcel.ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) != 0 && AndroidComposeViewAccessibilityDelegateCompat_androidKt.WakelockPlusApiCompanionExternalSyntheticLambda0(SemanticsNodeKt.ColorUtils(layoutNodeIsEnabledMessage, false)) && this.ITrustedWebActivityService.IEngagementSignalsCallback().ColorUtilsCompanion().get(layoutNodeIsEnabledMessage) == null) {
                return ToggleMessage(layoutNodeIsEnabledMessage.ICustomTabsService_Parcel);
            }
        }
        return Integer.MIN_VALUE;
    }

    private final void Messages_gKt(int p0) {
        int i = this.CoroutineDebuggingKt;
        if (i == p0) {
            return;
        }
        this.CoroutineDebuggingKt = p0;
        IsEnabledMessageCompanion$default(this, p0, 128, null, null, 12, null);
        IsEnabledMessageCompanion$default(this, i, 256, null, null, 12, null);
    }

    private final <T extends CharSequence> T ColorUtilsCompanion(T p0, int p1) {
        if (p1 <= 0) {
            throw new IllegalArgumentException("size should be greater than 0".toString());
        }
        if (p0 == null || p0.length() == 0 || p0.length() <= p1) {
            return p0;
        }
        int i = p1 - 1;
        if (Character.isHighSurrogate(p0.charAt(i)) && Character.isLowSurrogate(p0.charAt(p1))) {
            p1 = i;
        }
        T t = (T) p0.subSequence(0, p1);
        Intrinsics.checkNotNull(t, "");
        return t;
    }

    public static final void WakelockPlusApiCompanionExternalSyntheticLambda0(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat) {
        androidComposeViewAccessibilityDelegateCompat.ITrustedWebActivityService.ColorUtilsCompanion(true);
        androidComposeViewAccessibilityDelegateCompat.WakelockPlusApiCompanioncodec2();
        androidComposeViewAccessibilityDelegateCompat.ToggleMessage = false;
    }

    public final void ToggleMessage() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        if (!ICustomTabsCallback() || this.ToggleMessage) {
            return;
        }
        this.ToggleMessage = true;
        this.ICustomTabsCallbackDefault.post(this.IPostMessageServiceStubProxy);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0074 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0080 A[Catch: all -> 0x0053, TryCatch #0 {all -> 0x0053, blocks: (B:69:0x0036, B:81:0x0066, B:85:0x0078, B:87:0x0080, B:89:0x0089, B:90:0x008c, B:92:0x0092, B:94:0x009b, B:95:0x00ac, B:97:0x00b3, B:98:0x00bc, B:74:0x004f), top: B:107:0x0024 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:99:0x00d9 -> B:70:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessageCompanion(kotlin.coroutines.Continuation<? super kotlin.Unit> r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.IsEnabledMessageCompanion(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void ColorUtilsCompanion(LayoutNode p0) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
        if (ICustomTabsCallback()) {
            IsEnabledMessageCompanion(p0);
        }
    }

    public final void IsEnabledMessageCompanion(LayoutNode p0) {
        if (this.ITrustedWebActivityServiceDefault.add(p0)) {
            this.WakelockPlusApiCompanion.ColorUtilsCompanion(Unit.INSTANCE);
        }
    }

    private final void WakelockPlusApiCompanioncodec2() {
        if (WakelockPlusApiCompanion()) {
            FlutterError(this.ITrustedWebActivityService.getAudioAttributesCompatParcelizer().IsEnabledMessage(), this.IPostMessageServiceDefault);
        }
        if (CoroutineDebuggingKt()) {
            IsEnabledMessage(this.ITrustedWebActivityService.getAudioAttributesCompatParcelizer().IsEnabledMessage(), this.IPostMessageServiceDefault);
        }
        IsEnabledMessageCompanion(ArtificialStackFrames());
        ICustomTabsService();
    }

    private final void ICustomTabsService() {
        String str;
        SemanticsConfiguration colorUtils;
        ArraySet arraySet = new ArraySet(0, 1, null);
        Iterator<Integer> it = this.ICustomTabsService_Parcel.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = ArtificialStackFrames().get(Integer.valueOf(iIntValue));
            SemanticsNode flutterError = semanticsNodeWithAdjustedBounds != null ? semanticsNodeWithAdjustedBounds.getFlutterError() : null;
            if (flutterError == null || !AndroidComposeViewAccessibilityDelegateCompat_androidKt.WakelockPlusApiCompanioncodec2(flutterError)) {
                arraySet.add(Integer.valueOf(iIntValue));
                SemanticsNodeCopy semanticsNodeCopy = this.IEngagementSignalsCallbackStub.get(Integer.valueOf(iIntValue));
                if (semanticsNodeCopy == null || (colorUtils = semanticsNodeCopy.getColorUtils()) == null) {
                    str = null;
                } else {
                    SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
                    str = (String) SemanticsConfigurationKt.ColorUtilsCompanion(colorUtils, SemanticsProperties.ICustomTabsCallback());
                }
                ColorUtilsCompanion(iIntValue, 32, str);
            }
        }
        ArraySet<Integer> arraySet2 = this.ICustomTabsService_Parcel;
        Intrinsics.checkNotNullParameter(arraySet, "");
        int i = arraySet.IsEnabledMessageCompanion;
        int i2 = arraySet2.IsEnabledMessageCompanion;
        for (int i3 = 0; i3 < i; i3++) {
            arraySet2.remove(arraySet.IsEnabledMessage[i3]);
        }
        int i4 = arraySet2.IsEnabledMessageCompanion;
        this.IEngagementSignalsCallbackStub.clear();
        for (Map.Entry<Integer, SemanticsNodeWithAdjustedBounds> entry : ArtificialStackFrames().entrySet()) {
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.WakelockPlusApiCompanioncodec2(entry.getValue().getFlutterError()) && this.ICustomTabsService_Parcel.add(entry.getKey())) {
                int iIntValue2 = entry.getKey().intValue();
                SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = entry.getValue().getFlutterError().getWakelockPlusApiCompanionExternalSyntheticLambda0();
                SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
                ColorUtilsCompanion(iIntValue2, 16, (String) wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError(SemanticsProperties.ICustomTabsCallback()));
            }
            this.IEngagementSignalsCallbackStub.put(entry.getKey(), new SemanticsNodeCopy(entry.getValue().getFlutterError(), ArtificialStackFrames()));
        }
        this.IPostMessageServiceDefault = new SemanticsNodeCopy(this.ITrustedWebActivityService.getAudioAttributesCompatParcelizer().IsEnabledMessage(), ArtificialStackFrames());
    }

    /* JADX WARN: Removed duplicated region for block: B:298:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x04a9  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x0667  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x069f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void IsEnabledMessageCompanion(java.util.Map<java.lang.Integer, androidx.compose.ui.platform.SemanticsNodeWithAdjustedBounds> r27) {
        /*
            Method dump skipped, instruction units count: 1781
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.IsEnabledMessageCompanion(java.util.Map):void");
    }

    private final void IsEnabledMessage(int p0, String p1) {
        ContentCaptureSessionCompat contentCaptureSessionCompat = this.WakelockPlusApiCompanioncodec2;
        if (contentCaptureSessionCompat != null && Build.VERSION.SDK_INT >= 29) {
            AutofillId autofillIdGn_ = contentCaptureSessionCompat.gn_(p0);
            if (autofillIdGn_ == null) {
                throw new IllegalStateException("Invalid content capture ID".toString());
            }
            contentCaptureSessionCompat.gp_(autofillIdGn_, p1);
        }
    }

    private final boolean IsEnabledMessage(int p0, List<ScrollObservationScope> p1) {
        boolean z;
        ScrollObservationScope scrollObservationScopeIsEnabledMessage = AndroidComposeViewAccessibilityDelegateCompat_androidKt.IsEnabledMessage((List<ScrollObservationScope>) p1, p0);
        if (scrollObservationScopeIsEnabledMessage != null) {
            z = false;
        } else {
            scrollObservationScopeIsEnabledMessage = new ScrollObservationScope(p0, this.IPostMessageServiceStub);
            z = true;
        }
        this.IPostMessageServiceStub.add(scrollObservationScopeIsEnabledMessage);
        return z;
    }

    public final void FlutterError(final ScrollObservationScope p0) {
        if (p0.WakelockPlusApiCompanionExternalSyntheticLambda0()) {
            OwnerSnapshotObserver write = this.ITrustedWebActivityService.getWrite();
            write.ColorUtilsCompanion.ColorUtilsCompanion(p0, this.ITrustedWebActivityCallback, new Function0<Unit>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$scheduleScrollEventIfNeeded$1
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    ColorUtils();
                    return Unit.INSTANCE;
                }

                public final void ColorUtils() {
                    SemanticsNode flutterError;
                    LayoutNode wakelockPlusApiCompanion;
                    ScrollAxisRange scrollAxisRange = p0.IsEnabledMessage;
                    ScrollAxisRange scrollAxisRange2 = p0.WakelockPlusApiCompanion;
                    Float f = p0.ColorUtilsCompanion;
                    Float f2 = p0.FlutterError;
                    float fFloatValue = (scrollAxisRange == null || f == null) ? 0.0f : scrollAxisRange.ColorUtilsCompanion().invoke().floatValue() - f.floatValue();
                    float fFloatValue2 = (scrollAxisRange2 == null || f2 == null) ? 0.0f : scrollAxisRange2.ColorUtilsCompanion().invoke().floatValue() - f2.floatValue();
                    if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                        int iToggleMessage = this.ToggleMessage(p0.getMessages_gKt());
                        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) this.ArtificialStackFrames().get(Integer.valueOf(this.ICustomTabsCallback));
                        if (semanticsNodeWithAdjustedBounds != null) {
                            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this;
                            try {
                                AccessibilityNodeInfo accessibilityNodeInfo = androidComposeViewAccessibilityDelegateCompat.ArtificialStackFrames;
                                if (accessibilityNodeInfo != null) {
                                    accessibilityNodeInfo.setBoundsInScreen(androidComposeViewAccessibilityDelegateCompat.FlutterError(semanticsNodeWithAdjustedBounds));
                                    Unit unit = Unit.INSTANCE;
                                }
                            } catch (IllegalStateException unused) {
                                Unit unit2 = Unit.INSTANCE;
                            }
                        }
                        this.getITrustedWebActivityService().invalidate();
                        SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds2 = (SemanticsNodeWithAdjustedBounds) this.ArtificialStackFrames().get(Integer.valueOf(iToggleMessage));
                        if (semanticsNodeWithAdjustedBounds2 != null && (flutterError = semanticsNodeWithAdjustedBounds2.getFlutterError()) != null && (wakelockPlusApiCompanion = flutterError.getWakelockPlusApiCompanion()) != null) {
                            AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat2 = this;
                            if (scrollAxisRange != null) {
                                androidComposeViewAccessibilityDelegateCompat2.IPostMessageService.put(Integer.valueOf(iToggleMessage), scrollAxisRange);
                            }
                            if (scrollAxisRange2 != null) {
                                androidComposeViewAccessibilityDelegateCompat2.IEngagementSignalsCallback_Parcel.put(Integer.valueOf(iToggleMessage), scrollAxisRange2);
                            }
                            androidComposeViewAccessibilityDelegateCompat2.IsEnabledMessageCompanion(wakelockPlusApiCompanion);
                        }
                    }
                    if (scrollAxisRange != null) {
                        p0.ColorUtilsCompanion = scrollAxisRange.ColorUtilsCompanion().invoke();
                    }
                    if (scrollAxisRange2 != null) {
                        p0.FlutterError = scrollAxisRange2.ColorUtilsCompanion().invoke();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
        }
    }

    private final void ColorUtilsCompanion(int p0, int p1, String p2) {
        AccessibilityEvent accessibilityEventColorUtils = ColorUtils(ToggleMessage(p0), 32);
        accessibilityEventColorUtils.setContentChangeTypes(p1);
        if (p2 != null) {
            accessibilityEventColorUtils.getText().add(p2);
        }
        ColorUtils(accessibilityEventColorUtils);
    }

    public final ContentCaptureSessionCompat ColorUtils(View view) {
        ViewCompatShims.FlutterError(view, 1);
        return ViewCompatShims.ColorUtilsCompanion(view);
    }

    private final TextLayoutResult IsEnabledMessageCompanion(SemanticsConfiguration p0) {
        Function1 function1;
        ArrayList arrayList = new ArrayList();
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(p0, SemanticsActions.WakelockPlusApi());
        if (accessibilityAction == null || (function1 = (Function1) accessibilityAction.ColorUtils()) == null || !((Boolean) function1.invoke(arrayList)).booleanValue()) {
            return null;
        }
        return (TextLayoutResult) arrayList.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0129  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final androidx.compose.ui.platform.coreshims.ViewStructureCompat ToggleMessageCompanion(androidx.compose.ui.semantics.SemanticsNode r14) {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.ToggleMessageCompanion(androidx.compose.ui.semantics.SemanticsNode):androidx.compose.ui.platform.coreshims.ViewStructureCompat");
    }

    private final void IsEnabledMessage(int p0, ViewStructureCompat p1) {
        if (p1 == null) {
            return;
        }
        if (this.WakelockPlusApi.contains(Integer.valueOf(p0))) {
            this.WakelockPlusApi.remove(Integer.valueOf(p0));
        } else {
            this.ToggleMessageCompanion.put(Integer.valueOf(p0), p1);
        }
    }

    private final void ColorUtilsCompanion(int p0) {
        if (this.ToggleMessageCompanion.containsKey(Integer.valueOf(p0))) {
            this.ToggleMessageCompanion.remove(Integer.valueOf(p0));
        } else {
            this.WakelockPlusApi.add(Integer.valueOf(p0));
        }
    }

    private final void ICustomTabsCallbackDefault() {
        ContentCaptureSessionCompat contentCaptureSessionCompat = this.WakelockPlusApiCompanioncodec2;
        if (contentCaptureSessionCompat != null && Build.VERSION.SDK_INT >= 29) {
            if (!this.ToggleMessageCompanion.isEmpty()) {
                List list = CollectionsKt.toList(this.ToggleMessageCompanion.values());
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    arrayList.add(((ViewStructureCompat) list.get(i)).FlutterError());
                }
                contentCaptureSessionCompat.FlutterError(arrayList);
                this.ToggleMessageCompanion.clear();
            }
            if (!this.WakelockPlusApi.isEmpty()) {
                List list2 = CollectionsKt.toList(this.WakelockPlusApi);
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    arrayList2.add(Long.valueOf(((Number) list2.get(i2)).intValue()));
                }
                contentCaptureSessionCompat.IsEnabledMessage(CollectionsKt.toLongArray(arrayList2));
                this.WakelockPlusApi.clear();
            }
        }
    }

    private final void WakelockPlusApi(SemanticsNode p0) {
        if (CoroutineDebuggingKt()) {
            ArtificialStackFrames(p0);
            IsEnabledMessage(p0.getColorUtils(), ToggleMessageCompanion(p0));
            List<SemanticsNode> listIsEnabledMessage = p0.IsEnabledMessage(false, true);
            int size = listIsEnabledMessage.size();
            for (int i = 0; i < size; i++) {
                WakelockPlusApi(listIsEnabledMessage.get(i));
            }
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda0(SemanticsNode p0) {
        if (CoroutineDebuggingKt()) {
            ColorUtilsCompanion(p0.getColorUtils());
            List<SemanticsNode> listIsEnabledMessage = p0.IsEnabledMessage(false, true);
            int size = listIsEnabledMessage.size();
            for (int i = 0; i < size; i++) {
                WakelockPlusApiCompanionExternalSyntheticLambda0(listIsEnabledMessage.get(i));
            }
        }
    }

    private final void ArtificialStackFrames(SemanticsNode p0) {
        Function1 function1;
        Function1 function12;
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        Boolean bool = (Boolean) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.ArtificialStackFrames());
        TranslateStatus translateStatus = this.ITrustedWebActivityCallback_Parcel;
        TranslateStatus translateStatus2 = TranslateStatus.SHOW_ORIGINAL;
        Boolean bool2 = Boolean.FALSE;
        Boolean bool3 = Boolean.TRUE;
        if (translateStatus == translateStatus2 && Intrinsics.areEqual(bool, bool3)) {
            SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
            AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsActions.ICustomTabsCallbackStub());
            if (accessibilityAction == null || (function12 = (Function1) accessibilityAction.ColorUtils()) == null) {
                return;
            }
            return;
        }
        if (this.ITrustedWebActivityCallback_Parcel == TranslateStatus.SHOW_TRANSLATED && Intrinsics.areEqual(bool, bool2)) {
            SemanticsActions semanticsActions2 = SemanticsActions.INSTANCE;
            AccessibilityAction accessibilityAction2 = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsActions.ICustomTabsCallbackStub());
            if (accessibilityAction2 == null || (function1 = (Function1) accessibilityAction2.ColorUtils()) == null) {
                return;
            }
        }
    }

    public final void WakelockPlusApiCompanionExternalSyntheticLambda0() {
        this.ITrustedWebActivityCallback_Parcel = TranslateStatus.SHOW_TRANSLATED;
        ICustomTabsCallbackStub();
    }

    public final void WakelockPlusApi() {
        this.ITrustedWebActivityCallback_Parcel = TranslateStatus.SHOW_ORIGINAL;
        WakelockPlusApiCompanionExternalSyntheticLambda1();
    }

    public final void Messages_gKt() {
        this.ITrustedWebActivityCallback_Parcel = TranslateStatus.SHOW_ORIGINAL;
        WakelockPlusApiCodec();
    }

    private final void ICustomTabsCallbackStub() {
        Function1 function1;
        Iterator<SemanticsNodeWithAdjustedBounds> it = ArtificialStackFrames().values().iterator();
        while (it.hasNext()) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = it.next().getFlutterError().getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
            if (Intrinsics.areEqual(SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.ArtificialStackFrames()), Boolean.FALSE)) {
                SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsActions.ICustomTabsCallbackStub());
                if (accessibilityAction != null && (function1 = (Function1) accessibilityAction.ColorUtils()) != null) {
                }
            }
        }
    }

    private final void WakelockPlusApiCompanionExternalSyntheticLambda1() {
        Function1 function1;
        Iterator<SemanticsNodeWithAdjustedBounds> it = ArtificialStackFrames().values().iterator();
        while (it.hasNext()) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = it.next().getFlutterError().getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
            if (Intrinsics.areEqual(SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.ArtificialStackFrames()), Boolean.TRUE)) {
                SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsActions.ICustomTabsCallbackStub());
                if (accessibilityAction != null && (function1 = (Function1) accessibilityAction.ColorUtils()) != null) {
                }
            }
        }
    }

    private final void WakelockPlusApiCodec() {
        Function0 function0;
        Iterator<SemanticsNodeWithAdjustedBounds> it = ArtificialStackFrames().values().iterator();
        while (it.hasNext()) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = it.next().getFlutterError().getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
            if (SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsProperties.ArtificialStackFrames()) != null) {
                SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsActions.ColorUtilsCompanion());
                if (accessibilityAction != null && (function0 = (Function0) accessibilityAction.ColorUtils()) != null) {
                }
            }
        }
    }

    private final void FlutterError(SemanticsNode p0, SemanticsNodeCopy p1) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List<SemanticsNode> listIsEnabledMessage = p0.IsEnabledMessage(false, true);
        int size = listIsEnabledMessage.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = listIsEnabledMessage.get(i);
            if (ArtificialStackFrames().containsKey(Integer.valueOf(semanticsNode.getColorUtils()))) {
                if (!p1.IsEnabledMessageCompanion().contains(Integer.valueOf(semanticsNode.getColorUtils()))) {
                    IsEnabledMessageCompanion(p0.getWakelockPlusApiCompanion());
                    return;
                }
                linkedHashSet.add(Integer.valueOf(semanticsNode.getColorUtils()));
            }
        }
        Iterator<Integer> it = p1.IsEnabledMessageCompanion().iterator();
        while (it.hasNext()) {
            if (!linkedHashSet.contains(Integer.valueOf(it.next().intValue()))) {
                IsEnabledMessageCompanion(p0.getWakelockPlusApiCompanion());
                return;
            }
        }
        List<SemanticsNode> listIsEnabledMessage2 = p0.IsEnabledMessage(false, true);
        int size2 = listIsEnabledMessage2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            SemanticsNode semanticsNode2 = listIsEnabledMessage2.get(i2);
            if (ArtificialStackFrames().containsKey(Integer.valueOf(semanticsNode2.getColorUtils()))) {
                SemanticsNodeCopy semanticsNodeCopy = this.IEngagementSignalsCallbackStub.get(Integer.valueOf(semanticsNode2.getColorUtils()));
                Intrinsics.checkNotNull(semanticsNodeCopy);
                FlutterError(semanticsNode2, semanticsNodeCopy);
            }
        }
    }

    private final void IsEnabledMessage(boolean p0) {
        if (p0) {
            WakelockPlusApi(this.ITrustedWebActivityService.getAudioAttributesCompatParcelizer().IsEnabledMessage());
        } else {
            WakelockPlusApiCompanionExternalSyntheticLambda0(this.ITrustedWebActivityService.getAudioAttributesCompatParcelizer().IsEnabledMessage());
        }
        ICustomTabsCallbackDefault();
    }

    public final int ToggleMessage(int p0) {
        if (p0 == this.ITrustedWebActivityService.getAudioAttributesCompatParcelizer().IsEnabledMessage().getColorUtils()) {
            return -1;
        }
        return p0;
    }

    private final boolean IsEnabledMessage(SemanticsNode p0, int p1, boolean p2, boolean p3) {
        AccessibilityIterators.TextSegmentIterator textSegmentIteratorIsEnabledMessageCompanion;
        int iColorUtils;
        int i;
        int colorUtils = p0.getColorUtils();
        Integer num = this.ITrustedWebActivityCallbackDefault;
        if (num == null || colorUtils != num.intValue()) {
            this.FlutterError = -1;
            this.ITrustedWebActivityCallbackDefault = Integer.valueOf(p0.getColorUtils());
        }
        String strMessages_gKt = Messages_gKt(p0);
        String str = strMessages_gKt;
        if (str == null || str.length() == 0 || (textSegmentIteratorIsEnabledMessageCompanion = IsEnabledMessageCompanion(p0, p1)) == null) {
            return false;
        }
        int iIsEnabledMessage = IsEnabledMessage(p0);
        if (iIsEnabledMessage == -1) {
            iIsEnabledMessage = p2 ? 0 : strMessages_gKt.length();
        }
        int[] iArrIsEnabledMessageCompanion = p2 ? textSegmentIteratorIsEnabledMessageCompanion.IsEnabledMessageCompanion(iIsEnabledMessage) : textSegmentIteratorIsEnabledMessageCompanion.IsEnabledMessage(iIsEnabledMessage);
        if (iArrIsEnabledMessageCompanion == null) {
            return false;
        }
        int i2 = iArrIsEnabledMessageCompanion[0];
        int i3 = iArrIsEnabledMessageCompanion[1];
        if (p3 && ToggleMessage(p0)) {
            iColorUtils = ColorUtils(p0);
            if (iColorUtils == -1) {
                iColorUtils = p2 ? i2 : i3;
            }
            i = p2 ? i3 : i2;
        } else {
            iColorUtils = p2 ? i3 : i2;
            i = iColorUtils;
        }
        this.IEngagementSignalsCallbackStubProxy = new PendingTextTraversedEvent(p0, p2 ? 256 : 512, p1, i2, i3, SystemClock.uptimeMillis());
        IsEnabledMessageCompanion(p0, iColorUtils, i, true);
        return true;
    }

    private final void ToggleMessageCompanion(int p0) {
        PendingTextTraversedEvent pendingTextTraversedEvent = this.IEngagementSignalsCallbackStubProxy;
        if (pendingTextTraversedEvent != null) {
            if (p0 != pendingTextTraversedEvent.getIsEnabledMessage().getColorUtils()) {
                return;
            }
            if (SystemClock.uptimeMillis() - pendingTextTraversedEvent.getToggleMessageCompanion() <= 1000) {
                AccessibilityEvent accessibilityEventColorUtils = ColorUtils(ToggleMessage(pendingTextTraversedEvent.getIsEnabledMessage().getColorUtils()), 131072);
                accessibilityEventColorUtils.setFromIndex(pendingTextTraversedEvent.getColorUtils());
                accessibilityEventColorUtils.setToIndex(pendingTextTraversedEvent.getFlutterError());
                accessibilityEventColorUtils.setAction(pendingTextTraversedEvent.getIsEnabledMessageCompanion());
                accessibilityEventColorUtils.setMovementGranularity(pendingTextTraversedEvent.getColorUtilsCompanion());
                accessibilityEventColorUtils.getText().add(Messages_gKt(pendingTextTraversedEvent.getIsEnabledMessage()));
                ColorUtils(accessibilityEventColorUtils);
            }
        }
        this.IEngagementSignalsCallbackStubProxy = null;
    }

    private final boolean IsEnabledMessageCompanion(SemanticsNode p0, int p1, int p2, boolean p3) {
        String strMessages_gKt;
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.containsKey(SemanticsActions.ICustomTabsCallbackStubProxy()) && AndroidComposeViewAccessibilityDelegateCompat_androidKt.WakelockPlusApiCompanion(p0)) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsActions semanticsActions2 = SemanticsActions.INSTANCE;
            Function3 function3 = (Function3) ((AccessibilityAction) wakelockPlusApiCompanionExternalSyntheticLambda02.FlutterError(SemanticsActions.ICustomTabsCallbackStubProxy())).ColorUtils();
            if (function3 != null) {
                return ((Boolean) function3.invoke(Integer.valueOf(p1), Integer.valueOf(p2), Boolean.valueOf(p3))).booleanValue();
            }
            return false;
        }
        if ((p1 == p2 && p2 == this.FlutterError) || (strMessages_gKt = Messages_gKt(p0)) == null) {
            return false;
        }
        if (p1 < 0 || p1 != p2 || p2 > strMessages_gKt.length()) {
            p1 = -1;
        }
        this.FlutterError = p1;
        String str = strMessages_gKt;
        boolean z = str.length() > 0;
        ColorUtils(IsEnabledMessage(ToggleMessage(p0.getColorUtils()), z ? Integer.valueOf(this.FlutterError) : null, z ? Integer.valueOf(this.FlutterError) : null, z ? Integer.valueOf(strMessages_gKt.length()) : null, str));
        ToggleMessageCompanion(p0.getColorUtils());
        return true;
    }

    private final int ColorUtils(SemanticsNode p0) {
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (!wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.containsKey(SemanticsProperties.ColorUtils)) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            if (wakelockPlusApiCompanionExternalSyntheticLambda02.FlutterError.containsKey(SemanticsProperties.ICustomTabsService_Parcel())) {
                SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda03 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                SemanticsProperties semanticsProperties3 = SemanticsProperties.INSTANCE;
                return TextRange.Messages_gKt(((TextRange) wakelockPlusApiCompanionExternalSyntheticLambda03.FlutterError(SemanticsProperties.ICustomTabsService_Parcel())).Messages_gKt);
            }
        }
        return this.FlutterError;
    }

    private final int IsEnabledMessage(SemanticsNode p0) {
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (!wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.containsKey(SemanticsProperties.ColorUtils)) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            if (wakelockPlusApiCompanionExternalSyntheticLambda02.FlutterError.containsKey(SemanticsProperties.ICustomTabsService_Parcel())) {
                SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda03 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                SemanticsProperties semanticsProperties3 = SemanticsProperties.INSTANCE;
                return TextRange.IsEnabledMessage(((TextRange) wakelockPlusApiCompanionExternalSyntheticLambda03.FlutterError(SemanticsProperties.ICustomTabsService_Parcel())).Messages_gKt);
            }
        }
        return this.FlutterError;
    }

    private final boolean ToggleMessage(SemanticsNode p0) {
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (!wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.containsKey(SemanticsProperties.ColorUtils)) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            if (wakelockPlusApiCompanionExternalSyntheticLambda02.FlutterError.containsKey(SemanticsProperties.ColorUtils())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator IsEnabledMessageCompanion(androidx.compose.ui.semantics.SemanticsNode r6, int r7) {
        /*
            r5 = this;
            r0 = 0
            if (r6 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = r5.Messages_gKt(r6)
            r2 = r1
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            if (r2 == 0) goto Lab
            int r2 = r2.length()
            if (r2 == 0) goto Lab
            r2 = 1
            if (r7 == r2) goto L8d
            r2 = 2
            if (r7 == r2) goto L71
            r2 = 4
            if (r7 == r2) goto L32
            r3 = 8
            if (r7 == r3) goto L25
            r3 = 16
            if (r7 == r3) goto L32
            return r0
        L25:
            androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator$Companion r6 = androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.INSTANCE
            androidx.compose.ui.platform.AccessibilityIterators$ParagraphTextSegmentIterator r6 = androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator.Companion.ColorUtils()
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r6
            r6.IsEnabledMessage(r1)
            goto La8
        L32:
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r6.getWakelockPlusApiCompanionExternalSyntheticLambda0()
            androidx.compose.ui.semantics.SemanticsActions r4 = androidx.compose.ui.semantics.SemanticsActions.INSTANCE
            androidx.compose.ui.semantics.SemanticsPropertyKey r4 = androidx.compose.ui.semantics.SemanticsActions.WakelockPlusApi()
            java.util.Map<androidx.compose.ui.semantics.SemanticsPropertyKey<?>, java.lang.Object> r3 = r3.FlutterError
            boolean r3 = r3.containsKey(r4)
            if (r3 != 0) goto L45
            return r0
        L45:
            androidx.compose.ui.semantics.SemanticsConfiguration r3 = r6.getWakelockPlusApiCompanionExternalSyntheticLambda0()
            androidx.compose.ui.text.TextLayoutResult r3 = r5.IsEnabledMessageCompanion(r3)
            if (r3 != 0) goto L50
            return r0
        L50:
            if (r7 != r2) goto L61
            androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator$Companion r6 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.INSTANCE
            androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator r6 = androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator.Companion.ColorUtils()
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r6
            r7 = r6
            androidx.compose.ui.platform.AccessibilityIterators$LineTextSegmentIterator r7 = (androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator) r7
            r7.ColorUtils(r1, r3)
            goto La8
        L61:
            androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator$Companion r7 = androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.INSTANCE
            androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator r7 = androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator.Companion.IsEnabledMessage()
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r7 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r7
            r0 = r7
            androidx.compose.ui.platform.AccessibilityIterators$PageTextSegmentIterator r0 = (androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator) r0
            r0.ColorUtils(r1, r3, r6)
            r6 = r7
            goto La8
        L71:
            androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator$Companion r6 = androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.INSTANCE
            androidx.compose.ui.platform.AndroidComposeView r6 = r5.ITrustedWebActivityService
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            java.util.Locale r6 = r6.locale
            androidx.compose.ui.platform.AccessibilityIterators$WordTextSegmentIterator r6 = androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator.Companion.IsEnabledMessage(r6)
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r6
            r6.IsEnabledMessage(r1)
            goto La8
        L8d:
            androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator$Companion r6 = androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.INSTANCE
            androidx.compose.ui.platform.AndroidComposeView r6 = r5.ITrustedWebActivityService
            android.content.Context r6 = r6.getContext()
            android.content.res.Resources r6 = r6.getResources()
            android.content.res.Configuration r6 = r6.getConfiguration()
            java.util.Locale r6 = r6.locale
            androidx.compose.ui.platform.AccessibilityIterators$CharacterTextSegmentIterator r6 = androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator.Companion.IsEnabledMessage(r6)
            androidx.compose.ui.platform.AccessibilityIterators$AbstractTextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.AbstractTextSegmentIterator) r6
            r6.IsEnabledMessage(r1)
        La8:
            androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator r6 = (androidx.compose.ui.platform.AccessibilityIterators.TextSegmentIterator) r6
            return r6
        Lab:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.IsEnabledMessageCompanion(androidx.compose.ui.semantics.SemanticsNode, int):androidx.compose.ui.platform.AccessibilityIterators$TextSegmentIterator");
    }

    private final String Messages_gKt(SemanticsNode p0) {
        AnnotatedString annotatedString;
        if (p0 == null) {
            return null;
        }
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        if (wakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError.containsKey(SemanticsProperties.ColorUtils)) {
            SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
            SemanticsProperties semanticsProperties2 = SemanticsProperties.INSTANCE;
            return ListUtilsKt.IsEnabledMessageCompanion((List) wakelockPlusApiCompanionExternalSyntheticLambda02.FlutterError(SemanticsProperties.ColorUtils), ",", null, null, 0, null, null, 62);
        }
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda03 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
        if (wakelockPlusApiCompanionExternalSyntheticLambda03.FlutterError.containsKey(SemanticsActions.ICustomTabsCallback_Parcel())) {
            AnnotatedString annotatedStringFlutterError = FlutterError(p0.getWakelockPlusApiCompanionExternalSyntheticLambda0());
            if (annotatedStringFlutterError != null) {
                return annotatedStringFlutterError.getColorUtils();
            }
            return null;
        }
        SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda04 = p0.getWakelockPlusApiCompanionExternalSyntheticLambda0();
        SemanticsProperties semanticsProperties3 = SemanticsProperties.INSTANCE;
        List list = (List) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda04, SemanticsProperties.ICustomTabsService_Parcel);
        if (list == null || (annotatedString = (AnnotatedString) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        return annotatedString.getColorUtils();
    }

    private final AnnotatedString FlutterError(SemanticsConfiguration semanticsConfiguration) {
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        return (AnnotatedString) SemanticsConfigurationKt.ColorUtilsCompanion(semanticsConfiguration, SemanticsProperties.ColorUtils());
    }

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J)\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ComposeAccessibilityNodeProvider;", "Landroid/view/accessibility/AccessibilityNodeProvider;", "<init>", "(Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;)V", "", "p0", "Landroid/view/accessibility/AccessibilityNodeInfo;", "p1", "", "p2", "Landroid/os/Bundle;", "p3", "", "addExtraDataToAccessibilityNodeInfo", "(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Landroid/os/Bundle;)V", "createAccessibilityNodeInfo", "(I)Landroid/view/accessibility/AccessibilityNodeInfo;", "findFocus", "", "performAction", "(IILandroid/os/Bundle;)Z"}, k = 1, mv = {1, 8, 0}, xi = 48)
    final class ComposeAccessibilityNodeProvider extends AccessibilityNodeProvider {
        public ComposeAccessibilityNodeProvider() {
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo createAccessibilityNodeInfo(int p0) {
            AccessibilityNodeInfo accessibilityNodeInfoColorUtils = AndroidComposeViewAccessibilityDelegateCompat.this.ColorUtils(p0);
            if (AndroidComposeViewAccessibilityDelegateCompat.this.IPostMessageService_Parcel && p0 == AndroidComposeViewAccessibilityDelegateCompat.this.ICustomTabsCallback) {
                AndroidComposeViewAccessibilityDelegateCompat.this.ArtificialStackFrames = accessibilityNodeInfoColorUtils;
            }
            return accessibilityNodeInfoColorUtils;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final boolean performAction(int p0, int p1, Bundle p2) {
            return AndroidComposeViewAccessibilityDelegateCompat.this.IsEnabledMessageCompanion(p0, p1, p2);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final void addExtraDataToAccessibilityNodeInfo(int p0, AccessibilityNodeInfo p1, String p2, Bundle p3) {
            AndroidComposeViewAccessibilityDelegateCompat.this.FlutterError(p0, p1, p2, p3);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public final AccessibilityNodeInfo findFocus(int p0) {
            return createAccessibilityNodeInfo(AndroidComposeViewAccessibilityDelegateCompat.this.ICustomTabsCallback);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Api24Impl;", "", "<init>", "()V", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "p0", "Landroidx/compose/ui/semantics/SemanticsNode;", "p1", "", "ColorUtils", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/compose/ui/semantics/SemanticsNode;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Api24Impl {
        public static final Api24Impl INSTANCE = new Api24Impl();

        private Api24Impl() {
        }

        @JvmStatic
        public static final void ColorUtils(AccessibilityNodeInfoCompat p0, SemanticsNode p1) {
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.WakelockPlusApiCompanion(p1)) {
                SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p1.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsActions.ICustomTabsServiceDefault());
                if (accessibilityAction != null) {
                    p0.ColorUtilsCompanion(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionSetProgress, accessibilityAction.getIsEnabledMessageCompanion()));
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$Api29Impl;", "", "<init>", "()V", "Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;", "p0", "Landroidx/compose/ui/semantics/SemanticsNode;", "p1", "", "ColorUtilsCompanion", "(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/compose/ui/semantics/SemanticsNode;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class Api29Impl {
        public static final Api29Impl INSTANCE = new Api29Impl();

        private Api29Impl() {
        }

        @JvmStatic
        public static final void ColorUtilsCompanion(AccessibilityNodeInfoCompat p0, SemanticsNode p1) {
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.WakelockPlusApiCompanion(p1)) {
                SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = p1.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsActions.ICustomTabsCallback());
                if (accessibilityAction != null) {
                    p0.ColorUtilsCompanion(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageUp, accessibilityAction.getIsEnabledMessageCompanion()));
                }
                SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda02 = p1.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                SemanticsActions semanticsActions2 = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction2 = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda02, SemanticsActions.ArtificialStackFrames());
                if (accessibilityAction2 != null) {
                    p0.ColorUtilsCompanion(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageDown, accessibilityAction2.getIsEnabledMessageCompanion()));
                }
                SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda03 = p1.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                SemanticsActions semanticsActions3 = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction3 = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda03, SemanticsActions.WakelockPlusApiCodec());
                if (accessibilityAction3 != null) {
                    p0.ColorUtilsCompanion(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageLeft, accessibilityAction3.getIsEnabledMessageCompanion()));
                }
                SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda04 = p1.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                SemanticsActions semanticsActions4 = SemanticsActions.INSTANCE;
                AccessibilityAction accessibilityAction4 = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda04, SemanticsActions.WakelockPlusApiCompanionExternalSyntheticLambda1());
                if (accessibilityAction4 != null) {
                    p0.ColorUtilsCompanion(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(android.R.id.accessibilityActionPageRight, accessibilityAction4.getIsEnabledMessageCompanion()));
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0016\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n¢\u0006\u0004\b\u000e\u0010\u000fJ%\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013"}, d2 = {"Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat$ViewTranslationHelperMethodsS;", "", "<init>", "()V", "Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;", "p0", "", "p1", "", "p2", "Ljava/util/function/Consumer;", "Landroid/view/translation/ViewTranslationRequest;", "p3", "", "eZ_", "(Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;[J[ILjava/util/function/Consumer;)V", "Landroid/util/LongSparseArray;", "Landroid/view/translation/ViewTranslationResponse;", "IsEnabledMessage", "(Landroidx/compose/ui/platform/AndroidComposeViewAccessibilityDelegateCompat;Landroid/util/LongSparseArray;)V"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static final class ViewTranslationHelperMethodsS {
        public static final ViewTranslationHelperMethodsS INSTANCE = new ViewTranslationHelperMethodsS();

        private ViewTranslationHelperMethodsS() {
        }

        public final void IsEnabledMessage(AndroidComposeViewAccessibilityDelegateCompat p0, LongSparseArray<ViewTranslationResponse> p1) {
            TranslationResponseValue value;
            CharSequence text;
            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds;
            SemanticsNode flutterError;
            Function1 function1;
            if (Build.VERSION.SDK_INT < 31) {
                return;
            }
            LongIterator longIteratorIsEnabledMessage = LongSparseArrayKt.IsEnabledMessage(p1);
            while (longIteratorIsEnabledMessage.hasNext()) {
                long jNextLong = longIteratorIsEnabledMessage.nextLong();
                ViewTranslationResponse viewTranslationResponseFx_ = RenderNodeApi29$$ExternalSyntheticApiModelOutline0.fx_(p1.get(jNextLong));
                if (viewTranslationResponseFx_ != null && (value = viewTranslationResponseFx_.getValue("android:text")) != null && (text = value.getText()) != null && (semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) p0.ArtificialStackFrames().get(Integer.valueOf((int) jNextLong))) != null && (flutterError = semanticsNodeWithAdjustedBounds.getFlutterError()) != null) {
                    SemanticsConfiguration wakelockPlusApiCompanionExternalSyntheticLambda0 = flutterError.getWakelockPlusApiCompanionExternalSyntheticLambda0();
                    SemanticsActions semanticsActions = SemanticsActions.INSTANCE;
                    AccessibilityAction accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.ColorUtilsCompanion(wakelockPlusApiCompanionExternalSyntheticLambda0, SemanticsActions.ICustomTabsService());
                    if (accessibilityAction != null && (function1 = (Function1) accessibilityAction.ColorUtils()) != null) {
                    }
                }
            }
        }

        public final void eZ_(AndroidComposeViewAccessibilityDelegateCompat p0, long[] p1, int[] p2, Consumer<ViewTranslationRequest> p3) {
            SemanticsNode flutterError;
            for (long j : p1) {
                SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) p0.ArtificialStackFrames().get(Integer.valueOf((int) j));
                if (semanticsNodeWithAdjustedBounds != null && (flutterError = semanticsNodeWithAdjustedBounds.getFlutterError()) != null) {
                    RenderNodeApi29$$ExternalSyntheticApiModelOutline0.IsEnabledMessageCompanion();
                    ViewTranslationRequest.Builder builderFu_ = RenderNodeApi29$$ExternalSyntheticApiModelOutline0.fu_(p0.getITrustedWebActivityService().getAutofillId(), flutterError.getColorUtils());
                    String strArtificialStackFrames = AndroidComposeViewAccessibilityDelegateCompat_androidKt.ArtificialStackFrames(flutterError);
                    if (strArtificialStackFrames != null) {
                        builderFu_.setValue("android:text", TranslationRequestValue.forText(new AnnotatedString(strArtificialStackFrames, null, null, 6, null)));
                        p3.accept(builderFu_.build());
                    }
                }
            }
        }
    }

    public final void eY_(long[] p0, int[] p1, Consumer<ViewTranslationRequest> p2) {
        ViewTranslationHelperMethodsS.INSTANCE.eZ_(this, p0, p1, p2);
    }

    public final void ColorUtils(LongSparseArray<ViewTranslationResponse> p0) {
        ViewTranslationHelperMethodsS.INSTANCE.IsEnabledMessage(this, p0);
    }

    private final void ColorUtils(SemanticsNode p0, ArrayList<SemanticsNode> p1, Map<Integer, List<SemanticsNode>> p2) {
        SemanticsConfiguration semanticsConfigurationFlutterError;
        boolean z = p0.WakelockPlusApiCompanion.get_BOUNDARY() == LayoutDirection.Rtl;
        if (p0.Messages_gKt && p0.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils) {
            semanticsConfigurationFlutterError = p0.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError();
            p0.FlutterError(semanticsConfigurationFlutterError);
        } else {
            semanticsConfigurationFlutterError = p0.WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        SemanticsProperties semanticsProperties = SemanticsProperties.INSTANCE;
        SemanticsPropertyKey<Boolean> semanticsPropertyKeyCoroutineDebuggingKt = SemanticsProperties.CoroutineDebuggingKt();
        AndroidComposeViewAccessibilityDelegateCompat_androidKt$isTraversalGroup$1 androidComposeViewAccessibilityDelegateCompat_androidKt$isTraversalGroup$1 = new Function0<Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat_androidKt$isTraversalGroup$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        };
        Object objInvoke = semanticsConfigurationFlutterError.FlutterError.get(semanticsPropertyKeyCoroutineDebuggingKt);
        if (objInvoke == null) {
            objInvoke = androidComposeViewAccessibilityDelegateCompat_androidKt$isTraversalGroup$1.invoke();
        }
        boolean zBooleanValue = ((Boolean) objInvoke).booleanValue();
        if ((zBooleanValue || WakelockPlusApiCompanion(p0)) && ArtificialStackFrames().keySet().contains(Integer.valueOf(p0.getColorUtils()))) {
            p1.add(p0);
        }
        if (zBooleanValue) {
            p2.put(Integer.valueOf(p0.getColorUtils()), ColorUtilsCompanion(z, CollectionsKt.toMutableList((Collection) p0.IsEnabledMessage(!p0.Messages_gKt, false))));
            return;
        }
        List<SemanticsNode> listIsEnabledMessage = p0.IsEnabledMessage(!p0.Messages_gKt, false);
        int size = listIsEnabledMessage.size();
        for (int i = 0; i < size; i++) {
            ColorUtils(listIsEnabledMessage.get(i), p1, p2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:450:0x013d, B:442:0x0118], limit reached: 377 */
    /* JADX WARN: Type inference failed for: r0v37, types: [androidx.compose.ui.Modifier$Node, androidx.compose.ui.node.DelegatableNode, androidx.compose.ui.node.SemanticsModifierNode] */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v57 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v35 */
    /* JADX WARN: Type inference failed for: r14v36 */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:450:0x013d -> B:451:0x013e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:451:0x013e
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.addCases(SwitchRegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:71)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final boolean IsEnabledMessageCompanion(int r13, int r14, android.os.Bundle r15) {
        /*
            Method dump skipped, instruction units count: 1786
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.IsEnabledMessageCompanion(int, int, android.os.Bundle):boolean");
    }

    private final void IsEnabledMessage(LayoutNode p0, ArraySet<Integer> p1) {
        SemanticsConfiguration semanticsConfigurationWakelockPlusApiCompanioncodec2;
        LayoutNode layoutNodeIsEnabledMessage;
        if (p0.IEngagementSignalsCallback == null || this.ITrustedWebActivityService.IEngagementSignalsCallback().ColorUtilsCompanion().containsKey(p0)) {
            return;
        }
        int isEnabledMessageCompanion = this.ITrustedWebActivityServiceDefault.getIsEnabledMessageCompanion();
        for (int i = 0; i < isEnabledMessageCompanion; i++) {
            if (AndroidComposeViewAccessibilityDelegateCompat_androidKt.IsEnabledMessage((LayoutNode) this.ITrustedWebActivityServiceDefault.IsEnabledMessage[i], p0)) {
                return;
            }
        }
        if ((p0.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) == 0) {
            p0 = AndroidComposeViewAccessibilityDelegateCompat_androidKt.IsEnabledMessage(p0, (Function1<? super LayoutNode, Boolean>) new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$semanticsNode$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(LayoutNode layoutNode) {
                    return Boolean.valueOf((layoutNode.getICustomTabsCallback_Parcel().ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) != 0);
                }
            });
        }
        if (p0 == null || (semanticsConfigurationWakelockPlusApiCompanioncodec2 = p0.WakelockPlusApiCompanioncodec2()) == null) {
            return;
        }
        if (!semanticsConfigurationWakelockPlusApiCompanioncodec2.ColorUtils && (layoutNodeIsEnabledMessage = AndroidComposeViewAccessibilityDelegateCompat_androidKt.IsEnabledMessage(p0, (Function1<? super LayoutNode, Boolean>) new Function1<LayoutNode, Boolean>() { // from class: androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat$sendSubtreeChangeAccessibilityEvents$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(LayoutNode layoutNode) {
                SemanticsConfiguration semanticsConfigurationWakelockPlusApiCompanioncodec22 = layoutNode.WakelockPlusApiCompanioncodec2();
                boolean z = false;
                if (semanticsConfigurationWakelockPlusApiCompanioncodec22 != null && semanticsConfigurationWakelockPlusApiCompanioncodec22.ColorUtils) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        })) != null) {
            p0 = layoutNodeIsEnabledMessage;
        }
        if (p0 != null) {
            int i2 = p0.ICustomTabsService_Parcel;
            if (p1.add(Integer.valueOf(i2))) {
                IsEnabledMessageCompanion$default(this, ToggleMessage(i2), 2048, 1, null, 8, null);
            }
        }
    }

    private final void IsEnabledMessage(LayoutNode p0) {
        if (p0.IEngagementSignalsCallback == null || this.ITrustedWebActivityService.IEngagementSignalsCallback().ColorUtilsCompanion().containsKey(p0)) {
            return;
        }
        int i = p0.ICustomTabsService_Parcel;
        ScrollAxisRange scrollAxisRange = this.IPostMessageService.get(Integer.valueOf(i));
        ScrollAxisRange scrollAxisRange2 = this.IEngagementSignalsCallback_Parcel.get(Integer.valueOf(i));
        if (scrollAxisRange == null && scrollAxisRange2 == null) {
            return;
        }
        AccessibilityEvent accessibilityEventColorUtils = ColorUtils(i, 4096);
        if (scrollAxisRange != null) {
            accessibilityEventColorUtils.setScrollX((int) scrollAxisRange.ColorUtilsCompanion().invoke().floatValue());
            accessibilityEventColorUtils.setMaxScrollX((int) scrollAxisRange.FlutterError().invoke().floatValue());
        }
        if (scrollAxisRange2 != null) {
            accessibilityEventColorUtils.setScrollY((int) scrollAxisRange2.ColorUtilsCompanion().invoke().floatValue());
            accessibilityEventColorUtils.setMaxScrollY((int) scrollAxisRange2.FlutterError().invoke().floatValue());
        }
        ColorUtils(accessibilityEventColorUtils);
    }

    private final void IsEnabledMessage(SemanticsNode p0, SemanticsNodeCopy p1) {
        List<SemanticsNode> listIsEnabledMessage = p0.IsEnabledMessage(false, true);
        int size = listIsEnabledMessage.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode = listIsEnabledMessage.get(i);
            if (ArtificialStackFrames().containsKey(Integer.valueOf(semanticsNode.getColorUtils())) && !p1.IsEnabledMessageCompanion().contains(Integer.valueOf(semanticsNode.getColorUtils()))) {
                WakelockPlusApi(semanticsNode);
            }
        }
        for (Map.Entry<Integer, SemanticsNodeCopy> entry : this.IEngagementSignalsCallbackStub.entrySet()) {
            if (!ArtificialStackFrames().containsKey(entry.getKey())) {
                ColorUtilsCompanion(entry.getKey().intValue());
            }
        }
        List<SemanticsNode> listIsEnabledMessage2 = p0.IsEnabledMessage(false, true);
        int size2 = listIsEnabledMessage2.size();
        for (int i2 = 0; i2 < size2; i2++) {
            SemanticsNode semanticsNode2 = listIsEnabledMessage2.get(i2);
            if (ArtificialStackFrames().containsKey(Integer.valueOf(semanticsNode2.getColorUtils())) && this.IEngagementSignalsCallbackStub.containsKey(Integer.valueOf(semanticsNode2.getColorUtils()))) {
                SemanticsNodeCopy semanticsNodeCopy = this.IEngagementSignalsCallbackStub.get(Integer.valueOf(semanticsNode2.getColorUtils()));
                Intrinsics.checkNotNull(semanticsNodeCopy);
                IsEnabledMessage(semanticsNode2, semanticsNodeCopy);
            }
        }
    }

    public final void ColorUtils(ContentCaptureSessionCompat contentCaptureSessionCompat) {
        this.WakelockPlusApiCompanioncodec2 = contentCaptureSessionCompat;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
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

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from getter */
    public final AndroidComposeView getITrustedWebActivityService() {
        return this.ITrustedWebActivityService;
    }

    public final HashMap<Integer, Integer> FlutterError() {
        return this.ICustomTabsCallback_Parcel;
    }

    public final HashMap<Integer, Integer> ColorUtilsCompanion() {
        return this.ICustomTabsService;
    }

    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final String getColorUtilsCompanion() {
        return this.ColorUtilsCompanion;
    }

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from getter */
    public final String getColorUtils() {
        return this.ColorUtils;
    }

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final boolean getWakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.WakelockPlusApiCompanionExternalSyntheticLambda0;
    }

    @Override // androidx.core.view.AccessibilityDelegateCompat
    public final AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View p0) {
        return this.ICustomTabsServiceStubProxy;
    }

    private final boolean IsEnabledMessage(int p0) {
        return this.ICustomTabsCallback == p0;
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ToggleableState.values().length];
            try {
                iArr[ToggleableState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ToggleableState.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ToggleableState.Indeterminate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
