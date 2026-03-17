package androidx.compose.ui.node;

import androidx.compose.runtime.ComposeNodeLifecycleCallback;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutInfo;
import androidx.compose.ui.layout.LayoutNodeSubcompositionsState;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.Remeasurement;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate.LookaheadPassDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.JvmActuals_jvmKt;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.viewinterop.AndroidViewHolder;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ì\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b?\b\u0000\u0018\u0000 á\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\bá\u0002â\u0002ã\u0002ä\u0002B\u0019\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u001a\u0010å\u0001\u001a\u00030¶\u00012\b\u0010À\u0001\u001a\u00030µ\u0001H\u0000¢\u0006\u0003\bæ\u0001J\u0010\u0010ç\u0001\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\bè\u0001J\n\u0010é\u0001\u001a\u00030¶\u0001H\u0002J\u0014\u0010ê\u0001\u001a\u00030ë\u00012\b\b\u0002\u0010G\u001a\u00020\u000bH\u0002J\u0010\u0010ì\u0001\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\bí\u0001J\u0010\u0010î\u0001\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\bï\u0001J\u001a\u0010ð\u0001\u001a\u00030¶\u00012\b\u0010ñ\u0001\u001a\u00030ò\u0001H\u0000¢\u0006\u0003\bó\u0001J\"\u0010ô\u0001\u001a\u00030¶\u00012\u0015\u0010õ\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0005\u0012\u00030¶\u00010´\u0001H\u0086\bJ(\u0010ö\u0001\u001a\u00030¶\u00012\u001b\u0010õ\u0001\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0000\u0012\u0005\u0012\u00030¶\u00010÷\u0001H\u0086\bJ)\u0010ø\u0001\u001a\u00030¶\u00012\u0016\u0010õ\u0001\u001a\u0011\u0012\u0005\u0012\u00030ù\u0001\u0012\u0005\u0012\u00030¶\u00010´\u0001H\u0080\b¢\u0006\u0003\bú\u0001J(\u0010û\u0001\u001a\u00030¶\u00012\u0015\u0010õ\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0005\u0012\u00030¶\u00010´\u0001H\u0080\b¢\u0006\u0003\bü\u0001J\n\u0010ý\u0001\u001a\u00030¶\u0001H\u0016J\u0013\u0010þ\u0001\u001a\f\u0018\u00010ÿ\u0001j\u0005\u0018\u0001`\u0080\u0002H\u0017J\u0010\u0010\u0081\u0002\u001a\t\u0012\u0005\u0012\u00030\u0082\u00020$H\u0016J@\u0010\u0083\u0002\u001a\u00030¶\u00012\b\u0010\u0084\u0002\u001a\u00030\u0085\u00022\b\u0010\u0086\u0002\u001a\u00030\u0087\u00022\t\b\u0002\u0010\u0088\u0002\u001a\u00020\t2\t\b\u0002\u0010\u0089\u0002\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0006\b\u008a\u0002\u0010\u008b\u0002J@\u0010\u008c\u0002\u001a\u00030¶\u00012\b\u0010\u0084\u0002\u001a\u00030\u0085\u00022\b\u0010\u008d\u0002\u001a\u00030\u0087\u00022\t\b\u0002\u0010\u0088\u0002\u001a\u00020\t2\t\b\u0002\u0010\u0089\u0002\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0006\b\u008e\u0002\u0010\u008b\u0002J!\u0010P\u001a\u00030¶\u00012\u000f\u0010õ\u0001\u001a\n\u0012\u0005\u0012\u00030¶\u00010\u008f\u0002H\u0080\b¢\u0006\u0003\b\u0090\u0002J\"\u0010\u0091\u0002\u001a\u00030¶\u00012\u0007\u0010\u0092\u0002\u001a\u00020\u000b2\u0007\u0010\u0093\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0003\b\u0094\u0002J\n\u0010\u0095\u0002\u001a\u00030¶\u0001H\u0002J\n\u0010\u0096\u0002\u001a\u00030¶\u0001H\u0002J\u0010\u0010\u0097\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b\u0098\u0002J\u0010\u0010\u0099\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b\u009a\u0002J\u0010\u0010\u009b\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b\u009c\u0002J\u0010\u0010\u009d\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b\u009e\u0002J\u0010\u0010\u009f\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b \u0002J\u0013\u0010¡\u0002\u001a\u00030¶\u00012\t\b\u0002\u0010¢\u0002\u001a\u00020\tJ\n\u0010£\u0002\u001a\u00030¶\u0001H\u0002J \u0010¤\u0002\u001a\u00020\t2\f\b\u0002\u0010¥\u0002\u001a\u0005\u0018\u00010¦\u0002H\u0000ø\u0001\u0000¢\u0006\u0003\b§\u0002J\u0010\u0010¨\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b©\u0002J\u0010\u0010ª\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b«\u0002J\u0010\u0010¬\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b\u00ad\u0002J\u0010\u0010®\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b¯\u0002J\u0010\u0010°\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b±\u0002J+\u0010²\u0002\u001a\u00030¶\u00012\u0007\u0010³\u0002\u001a\u00020\u000b2\u0007\u0010´\u0002\u001a\u00020\u000b2\u0007\u0010µ\u0002\u001a\u00020\u000bH\u0000¢\u0006\u0003\b¶\u0002J\u0013\u0010·\u0002\u001a\u00030¶\u00012\u0007\u0010¸\u0002\u001a\u00020\u0000H\u0002J\n\u0010¹\u0002\u001a\u00030¶\u0001H\u0016J\n\u0010º\u0002\u001a\u00030¶\u0001H\u0002J\n\u0010»\u0002\u001a\u00030¶\u0001H\u0016J\n\u0010¼\u0002\u001a\u00030¶\u0001H\u0016J\n\u0010½\u0002\u001a\u00030¶\u0001H\u0016J\u0010\u0010¾\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\b¿\u0002J\"\u0010À\u0002\u001a\u00030¶\u00012\u0007\u0010Á\u0002\u001a\u00020\u000b2\u0007\u0010Â\u0002\u001a\u00020\u000bH\u0000¢\u0006\u0003\bÃ\u0002J\n\u0010Ä\u0002\u001a\u00030¶\u0001H\u0002J \u0010Å\u0002\u001a\u00020\t2\f\b\u0002\u0010¥\u0002\u001a\u0005\u0018\u00010¦\u0002H\u0000ø\u0001\u0000¢\u0006\u0003\bÆ\u0002J\u0010\u0010Ç\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\bÈ\u0002J\"\u0010É\u0002\u001a\u00030¶\u00012\u0007\u0010\u0092\u0002\u001a\u00020\u000b2\u0007\u0010µ\u0002\u001a\u00020\u000bH\u0000¢\u0006\u0003\bÊ\u0002J\u0010\u0010Ë\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\bÌ\u0002J\u001b\u0010Í\u0002\u001a\u00030¶\u00012\t\b\u0002\u0010Î\u0002\u001a\u00020\tH\u0000¢\u0006\u0003\bÏ\u0002J&\u0010Ð\u0002\u001a\u00030¶\u00012\t\b\u0002\u0010Î\u0002\u001a\u00020\t2\t\b\u0002\u0010Ñ\u0002\u001a\u00020\tH\u0000¢\u0006\u0003\bÒ\u0002J\u001b\u0010Ó\u0002\u001a\u00030¶\u00012\t\b\u0002\u0010Î\u0002\u001a\u00020\tH\u0000¢\u0006\u0003\bÔ\u0002J&\u0010Õ\u0002\u001a\u00030¶\u00012\t\b\u0002\u0010Î\u0002\u001a\u00020\t2\t\b\u0002\u0010Ñ\u0002\u001a\u00020\tH\u0000¢\u0006\u0003\bÖ\u0002J\u0019\u0010×\u0002\u001a\u00030¶\u00012\u0007\u0010Ø\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0003\bÙ\u0002J\n\u0010Ú\u0002\u001a\u00030¶\u0001H\u0002J\u0010\u0010Û\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\bÜ\u0002J\t\u0010Ý\u0002\u001a\u00020\tH\u0002J\n\u0010Þ\u0002\u001a\u00030ë\u0001H\u0016J\u0010\u0010ß\u0002\u001a\u00030¶\u0001H\u0000¢\u0006\u0003\bà\u0002R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00000\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR$\u0010\u001d\u001a\u00020\t8\u0000@\u0000X\u0081\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\"R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020%0$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00000$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'R\u0016\u0010,\u001a\u0004\u0018\u00010\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R,\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u000b8W@WX\u0097\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b1\u0010\u001f\u001a\u0004\b2\u00103\"\u0004\b4\u00105R$\u00108\u001a\u0002072\u0006\u00106\u001a\u000207@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0014\u0010=\u001a\u00020>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R$\u0010B\u001a\u00020A2\u0006\u00106\u001a\u00020A@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001a\u0010G\u001a\u00020\u000bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u00103\"\u0004\bI\u00105R\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00000$8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bK\u0010'R\u0014\u0010L\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bM\u0010\u001cR\u0014\u0010N\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bO\u00103R\u000e\u0010P\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010Q\u001a\u00020\u00178@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bR\u0010SR\u0016\u0010T\u001a\u0004\u0018\u00010\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bU\u0010SR\u001a\u0010V\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u001c\"\u0004\bX\u0010\"R\"\u0010Y\u001a\n\u0018\u00010Zj\u0004\u0018\u0001`[X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0014\u0010`\u001a\u00020aX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bb\u0010cR\u001a\u0010d\u001a\u00020eX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\u0014\u0010j\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bj\u0010\u001cR\u001e\u0010k\u001a\u00020\t2\u0006\u0010/\u001a\u00020\t@RX\u0096\u000e¢\u0006\b\n\u0000\u001a\u0004\bk\u0010\u001cR\u0014\u0010l\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\u001cR\u0011\u0010m\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\bm\u0010\u001cR\u0013\u0010n\u001a\u0004\u0018\u00010\t8F¢\u0006\u0006\u001a\u0004\bn\u0010oR\u0014\u0010p\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bp\u0010\u001cR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010q\u001a\u00020\tX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u001c\"\u0004\bs\u0010\"R\u0014\u0010t\u001a\u00020uX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\bv\u0010wR$\u0010y\u001a\u00020x2\u0006\u00106\u001a\u00020x@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0014\u0010~\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u007f\u0010\u001cR\u0018\u0010\u0080\u0001\u001a\u00030\u0081\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0016\u0010\u0084\u0001\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0001\u0010\u001cR\u0016\u0010\u0086\u0001\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0001\u0010\u001cR\u001e\u0010\u0088\u0001\u001a\t\u0018\u00010\u0089\u0001R\u00020u8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R.\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00002\t\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u0000@BX\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0093\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001c\u0010\u0096\u0001\u001a\u00070\u0097\u0001R\u00020u8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0016\u0010\u009a\u0001\u001a\u00020\t8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u009b\u0001\u0010\u001cR+\u0010\u009d\u0001\u001a\u00030\u009c\u00012\u0007\u00106\u001a\u00030\u009c\u0001@VX\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R\u0016\u0010¢\u0001\u001a\u00020e8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b£\u0001\u0010gR\u0016\u0010¤\u0001\u001a\u00020e8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010gR+\u0010§\u0001\u001a\u00030¦\u00012\u0007\u00106\u001a\u00030¦\u0001@VX\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R\u001d\u0010¬\u0001\u001a\u00020\tX\u0080\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010\u001c\"\u0005\b®\u0001\u0010\"R\u0018\u0010¯\u0001\u001a\u00030°\u0001X\u0080\u0004¢\u0006\n\n\u0000\u001a\u0006\b±\u0001\u0010²\u0001R0\u0010³\u0001\u001a\u0013\u0012\u0005\u0012\u00030µ\u0001\u0012\u0005\u0012\u00030¶\u0001\u0018\u00010´\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b·\u0001\u0010¸\u0001\"\u0006\b¹\u0001\u0010º\u0001R0\u0010»\u0001\u001a\u0013\u0012\u0005\u0012\u00030µ\u0001\u0012\u0005\u0012\u00030¶\u0001\u0018\u00010´\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¼\u0001\u0010¸\u0001\"\u0006\b½\u0001\u0010º\u0001R\u0016\u0010¾\u0001\u001a\u00020\u00178@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b¿\u0001\u0010SR'\u0010À\u0001\u001a\u0005\u0018\u00010µ\u00012\t\u0010/\u001a\u0005\u0018\u00010µ\u0001@BX\u0080\u000e¢\u0006\n\n\u0000\u001a\u0006\bÁ\u0001\u0010Â\u0001R\u0019\u0010Ã\u0001\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\bÄ\u0001\u0010\u008f\u0001R\u0019\u0010Å\u0001\u001a\u0004\u0018\u00010\u00048VX\u0096\u0004¢\u0006\b\u001a\u0006\bÆ\u0001\u0010Ç\u0001R\u0016\u0010È\u0001\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bÉ\u0001\u00103R\u000f\u0010Ê\u0001\u001a\u00020eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u00020\u000bX\u0096\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bË\u0001\u00103\"\u0005\bÌ\u0001\u00105R\"\u0010Í\u0001\u001a\u0005\u0018\u00010Î\u0001X\u0080\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R\u000f\u0010Ó\u0001\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010Õ\u0001\u001a\u00030Ô\u00012\u0007\u00106\u001a\u00030Ô\u0001@VX\u0096\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R\u000f\u0010Ú\u0001\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010Û\u0001\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÜ\u0001\u00103R\u0018\u0010Ý\u0001\u001a\u00030Þ\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\bß\u0001\u0010à\u0001R#\u0010á\u0001\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e8@X\u0081\u0004¢\u0006\u000e\u0012\u0005\bâ\u0001\u0010\u001f\u001a\u0005\bã\u0001\u0010\u0010R\u000f\u0010ä\u0001\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006å\u0002"}, d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/runtime/ComposeNodeLifecycleCallback;", "Landroidx/compose/ui/layout/Remeasurement;", "Landroidx/compose/ui/node/OwnerScope;", "Landroidx/compose/ui/layout/LayoutInfo;", "Landroidx/compose/ui/node/ComposeUiNode;", "Landroidx/compose/ui/node/InteroperableComposeUiNode;", "Landroidx/compose/ui/node/Owner$OnLayoutCompletedListener;", "isVirtual", "", "semanticsId", "", "(ZI)V", "_children", "Landroidx/compose/runtime/collection/MutableVector;", "get_children$ui_release", "()Landroidx/compose/runtime/collection/MutableVector;", "_collapsedSemantics", "Landroidx/compose/ui/semantics/SemanticsConfiguration;", "_foldedChildren", "Landroidx/compose/ui/node/MutableVectorWithMutationTracking;", "_foldedParent", "_innerLayerCoordinator", "Landroidx/compose/ui/node/NodeCoordinator;", "_unfoldedChildren", "_zSortedChildren", "alignmentLinesRequired", "getAlignmentLinesRequired$ui_release", "()Z", "canMultiMeasure", "getCanMultiMeasure$ui_release$annotations", "()V", "getCanMultiMeasure$ui_release", "setCanMultiMeasure$ui_release", "(Z)V", "childLookaheadMeasurables", "", "Landroidx/compose/ui/layout/Measurable;", "getChildLookaheadMeasurables$ui_release", "()Ljava/util/List;", "childMeasurables", "getChildMeasurables$ui_release", "children", "getChildren$ui_release", "collapsedSemantics", "getCollapsedSemantics$ui_release", "()Landroidx/compose/ui/semantics/SemanticsConfiguration;", "<set-?>", "compositeKeyHash", "getCompositeKeyHash$annotations", "getCompositeKeyHash", "()I", "setCompositeKeyHash", "(I)V", "value", "Landroidx/compose/runtime/CompositionLocalMap;", "compositionLocalMap", "getCompositionLocalMap", "()Landroidx/compose/runtime/CompositionLocalMap;", "setCompositionLocalMap", "(Landroidx/compose/runtime/CompositionLocalMap;)V", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "getCoordinates", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "Landroidx/compose/ui/unit/Density;", "density", "getDensity", "()Landroidx/compose/ui/unit/Density;", "setDensity", "(Landroidx/compose/ui/unit/Density;)V", "depth", "getDepth$ui_release", "setDepth$ui_release", "foldedChildren", "getFoldedChildren$ui_release", "hasFixedInnerContentConstraints", "getHasFixedInnerContentConstraints$ui_release", "height", "getHeight", "ignoreRemeasureRequests", "innerCoordinator", "getInnerCoordinator$ui_release", "()Landroidx/compose/ui/node/NodeCoordinator;", "innerLayerCoordinator", "getInnerLayerCoordinator", "innerLayerCoordinatorIsDirty", "getInnerLayerCoordinatorIsDirty$ui_release", "setInnerLayerCoordinatorIsDirty$ui_release", "interopViewFactoryHolder", "Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "Landroidx/compose/ui/viewinterop/InteropViewFactoryHolder;", "getInteropViewFactoryHolder$ui_release", "()Landroidx/compose/ui/viewinterop/AndroidViewHolder;", "setInteropViewFactoryHolder$ui_release", "(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V", "intrinsicsPolicy", "Landroidx/compose/ui/node/IntrinsicsPolicy;", "getIntrinsicsPolicy$ui_release", "()Landroidx/compose/ui/node/IntrinsicsPolicy;", "intrinsicsUsageByParent", "Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "getIntrinsicsUsageByParent$ui_release", "()Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "setIntrinsicsUsageByParent$ui_release", "(Landroidx/compose/ui/node/LayoutNode$UsageByParent;)V", "isAttached", "isDeactivated", "isPlaced", "isPlacedByParent", "isPlacedInLookahead", "()Ljava/lang/Boolean;", "isValidOwnerScope", "isVirtualLookaheadRoot", "isVirtualLookaheadRoot$ui_release", "setVirtualLookaheadRoot$ui_release", "layoutDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "getLayoutDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate;", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutPending", "getLayoutPending$ui_release", "layoutState", "Landroidx/compose/ui/node/LayoutNode$LayoutState;", "getLayoutState$ui_release", "()Landroidx/compose/ui/node/LayoutNode$LayoutState;", "lookaheadLayoutPending", "getLookaheadLayoutPending$ui_release", "lookaheadMeasurePending", "getLookaheadMeasurePending$ui_release", "lookaheadPassDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "getLookaheadPassDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$LookaheadPassDelegate;", "newRoot", "lookaheadRoot", "getLookaheadRoot$ui_release", "()Landroidx/compose/ui/node/LayoutNode;", "setLookaheadRoot", "(Landroidx/compose/ui/node/LayoutNode;)V", "mDrawScope", "Landroidx/compose/ui/node/LayoutNodeDrawScope;", "getMDrawScope$ui_release", "()Landroidx/compose/ui/node/LayoutNodeDrawScope;", "measurePassDelegate", "Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "getMeasurePassDelegate$ui_release", "()Landroidx/compose/ui/node/LayoutNodeLayoutDelegate$MeasurePassDelegate;", "measurePending", "getMeasurePending$ui_release", "Landroidx/compose/ui/layout/MeasurePolicy;", "measurePolicy", "getMeasurePolicy", "()Landroidx/compose/ui/layout/MeasurePolicy;", "setMeasurePolicy", "(Landroidx/compose/ui/layout/MeasurePolicy;)V", "measuredByParent", "getMeasuredByParent$ui_release", "measuredByParentInLookahead", "getMeasuredByParentInLookahead$ui_release", "Landroidx/compose/ui/Modifier;", "modifier", "getModifier", "()Landroidx/compose/ui/Modifier;", "setModifier", "(Landroidx/compose/ui/Modifier;)V", "needsOnPositionedDispatch", "getNeedsOnPositionedDispatch$ui_release", "setNeedsOnPositionedDispatch$ui_release", "nodes", "Landroidx/compose/ui/node/NodeChain;", "getNodes$ui_release", "()Landroidx/compose/ui/node/NodeChain;", "onAttach", "Lkotlin/Function1;", "Landroidx/compose/ui/node/Owner;", "", "getOnAttach$ui_release", "()Lkotlin/jvm/functions/Function1;", "setOnAttach$ui_release", "(Lkotlin/jvm/functions/Function1;)V", "onDetach", "getOnDetach$ui_release", "setOnDetach$ui_release", "outerCoordinator", "getOuterCoordinator$ui_release", "owner", "getOwner$ui_release", "()Landroidx/compose/ui/node/Owner;", "parent", "getParent$ui_release", "parentInfo", "getParentInfo", "()Landroidx/compose/ui/layout/LayoutInfo;", "placeOrder", "getPlaceOrder$ui_release", "previousIntrinsicsUsageByParent", "getSemanticsId", "setSemanticsId", "subcompositionsState", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "getSubcompositionsState$ui_release", "()Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "setSubcompositionsState$ui_release", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "unfoldedVirtualChildrenListDirty", "Landroidx/compose/ui/platform/ViewConfiguration;", "viewConfiguration", "getViewConfiguration", "()Landroidx/compose/ui/platform/ViewConfiguration;", "setViewConfiguration", "(Landroidx/compose/ui/platform/ViewConfiguration;)V", "virtualChildrenCount", "width", "getWidth", "zIndex", "", "getZIndex", "()F", "zSortedChildren", "getZSortedChildren$annotations", "getZSortedChildren", "zSortedChildrenInvalidated", "attach", "attach$ui_release", "clearSubtreeIntrinsicsUsage", "clearSubtreeIntrinsicsUsage$ui_release", "clearSubtreePlacementIntrinsicsUsage", "debugTreeToString", "", "detach", "detach$ui_release", "dispatchOnPositionedCallbacks", "dispatchOnPositionedCallbacks$ui_release", "draw", "canvas", "Landroidx/compose/ui/graphics/Canvas;", "draw$ui_release", "forEachChild", "block", "forEachChildIndexed", "Lkotlin/Function2;", "forEachCoordinator", "Landroidx/compose/ui/node/LayoutModifierNodeCoordinator;", "forEachCoordinator$ui_release", "forEachCoordinatorIncludingInner", "forEachCoordinatorIncludingInner$ui_release", "forceRemeasure", "getInteropView", "Landroid/view/View;", "Landroidx/compose/ui/viewinterop/InteropView;", "getModifierInfo", "Landroidx/compose/ui/layout/ModifierInfo;", "hitTest", "pointerPosition", "Landroidx/compose/ui/geometry/Offset;", "hitTestResult", "Landroidx/compose/ui/node/HitTestResult;", "isTouchEvent", "isInLayer", "hitTest-M_7yMNQ$ui_release", "(JLandroidx/compose/ui/node/HitTestResult;ZZ)V", "hitTestSemantics", "hitSemanticsEntities", "hitTestSemantics-M_7yMNQ$ui_release", "Lkotlin/Function0;", "ignoreRemeasureRequests$ui_release", "insertAt", FirebaseAnalytics.Param.INDEX, "instance", "insertAt$ui_release", "invalidateFocusOnAttach", "invalidateFocusOnDetach", "invalidateLayer", "invalidateLayer$ui_release", "invalidateLayers", "invalidateLayers$ui_release", "invalidateMeasurements", "invalidateMeasurements$ui_release", "invalidateParentData", "invalidateParentData$ui_release", "invalidateSemantics", "invalidateSemantics$ui_release", "invalidateSubtree", "isRootOfInvalidation", "invalidateUnfoldedVirtualChildren", "lookaheadRemeasure", "constraints", "Landroidx/compose/ui/unit/Constraints;", "lookaheadRemeasure-_Sx5XlM$ui_release", "lookaheadReplace", "lookaheadReplace$ui_release", "markLayoutPending", "markLayoutPending$ui_release", "markLookaheadLayoutPending", "markLookaheadLayoutPending$ui_release", "markLookaheadMeasurePending", "markLookaheadMeasurePending$ui_release", "markMeasurePending", "markMeasurePending$ui_release", "move", Constants.MessagePayloadKeys.FROM, "to", "count", "move$ui_release", "onChildRemoved", "child", "onDeactivate", "onDensityOrLayoutDirectionChanged", "onLayoutComplete", "onRelease", "onReuse", "onZSortedChildrenInvalidated", "onZSortedChildrenInvalidated$ui_release", "place", "x", "y", "place$ui_release", "recreateUnfoldedChildrenIfDirty", "remeasure", "remeasure-_Sx5XlM$ui_release", "removeAll", "removeAll$ui_release", "removeAt", "removeAt$ui_release", "replace", "replace$ui_release", "requestLookaheadRelayout", "forceRequest", "requestLookaheadRelayout$ui_release", "requestLookaheadRemeasure", "scheduleMeasureAndLayout", "requestLookaheadRemeasure$ui_release", "requestRelayout", "requestRelayout$ui_release", "requestRemeasure", "requestRemeasure$ui_release", "rescheduleRemeasureOrRelayout", "it", "rescheduleRemeasureOrRelayout$ui_release", "resetModifierState", "resetSubtreeIntrinsicsUsage", "resetSubtreeIntrinsicsUsage$ui_release", "shouldInvalidateParentLayer", "toString", "updateChildrenIfDirty", "updateChildrenIfDirty$ui_release", "Companion", "LayoutState", "NoIntrinsicsMeasurePolicy", "UsageByParent", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LayoutNode implements ComposeNodeLifecycleCallback, Remeasurement, OwnerScope, LayoutInfo, ComposeUiNode, InteroperableComposeUiNode, Owner.OnLayoutCompletedListener {
    int ArtificialStackFrames;
    public final MutableVectorWithMutationTracking<LayoutNode> ColorUtilsCompanion;
    public final boolean CoroutineDebuggingKt;
    public final LayoutNodeLayoutDelegate ICustomTabsCallback;
    public boolean ICustomTabsCallbackDefault;
    public Function1<? super Owner, Unit> ICustomTabsCallbackStub;
    public Function1<? super Owner, Unit> ICustomTabsCallbackStubProxy;
    public final NodeChain ICustomTabsCallback_Parcel;
    MeasurePolicy ICustomTabsService;
    public boolean ICustomTabsServiceDefault;
    public LayoutNodeSubcompositionsState ICustomTabsServiceStub;
    int ICustomTabsServiceStubProxy;
    public int ICustomTabsService_Parcel;
    public Owner IEngagementSignalsCallback;
    public ViewConfiguration IEngagementSignalsCallbackDefault;
    private NodeCoordinator IEngagementSignalsCallbackStub;
    private final IntrinsicsPolicy IPostMessageServiceStub;
    private final MutableVector<LayoutNode> IPostMessageServiceStubProxy;
    private Modifier IPostMessageService_Parcel;
    private MutableVector<LayoutNode> ITrustedWebActivityCallback;
    private boolean ITrustedWebActivityCallbackDefault;
    private boolean ITrustedWebActivityCallbackStubProxy;
    private UsageByParent ITrustedWebActivityService;
    private boolean ITrustedWebActivityServiceDefault;
    SemanticsConfiguration IsEnabledMessageCompanion;
    public int Messages_gKt;
    public CompositionLocalMap ToggleMessage;
    public LayoutNode ToggleMessageCompanion;
    public Density WakelockPlusApi;
    public boolean WakelockPlusApiCodec;
    public boolean WakelockPlusApiCompanion;
    UsageByParent WakelockPlusApiCompanionExternalSyntheticLambda0;
    public AndroidViewHolder WakelockPlusApiCompanionExternalSyntheticLambda1;
    boolean WakelockPlusApiCompanioncodec2;
    LayoutDirection _BOUNDARY;
    public LayoutNode _CREATION;
    public static final Companion ColorUtils = new Companion(null);
    public static final int FlutterError = 8;
    private static final NoIntrinsicsMeasurePolicy IPostMessageService = new NoIntrinsicsMeasurePolicy() { // from class: androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1
        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final /* synthetic */ MeasureResult IsEnabledMessage(MeasureScope measureScope, List list, long j) {
            throw new IllegalStateException("Undefined measure and it is required".toString());
        }
    };
    private static final Function0<LayoutNode> IEngagementSignalsCallbackStubProxy = new Function0<LayoutNode>() { // from class: androidx.compose.ui.node.LayoutNode$Companion$Constructor$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
        public final LayoutNode invoke() {
            return new LayoutNode(false, 0, 3, null);
        }
    };
    private static final ViewConfiguration IPostMessageServiceDefault = new ViewConfiguration() { // from class: androidx.compose.ui.node.LayoutNode$Companion$DummyViewConfiguration$1
        @Override // androidx.compose.ui.platform.ViewConfiguration
        public final long ColorUtils() {
            return 400L;
        }

        @Override // androidx.compose.ui.platform.ViewConfiguration
        public final float IsEnabledMessage() {
            return 16.0f;
        }

        @Override // androidx.compose.ui.platform.ViewConfiguration
        public final long IsEnabledMessageCompanion() {
            return 300L;
        }

        @Override // androidx.compose.ui.platform.ViewConfiguration
        public final long FlutterError() {
            DpSize.Companion companion = DpSize.INSTANCE;
            return DpSize.Companion.IsEnabledMessageCompanion();
        }

        @Override // androidx.compose.ui.platform.ViewConfiguration
        public final /* synthetic */ float ColorUtilsCompanion() {
            return ViewConfiguration.CC.ColorUtilsCompanion();
        }
    };
    private static final Comparator<LayoutNode> IEngagementSignalsCallback_Parcel = new Comparator() { // from class: androidx.compose.ui.node.LayoutNode$$ExternalSyntheticLambda0
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return LayoutNode.IsEnabledMessage((LayoutNode) obj, (LayoutNode) obj2);
        }
    };

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$LayoutState;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessageCompanion", "FlutterError", "ColorUtils", "ColorUtilsCompanion", "IsEnabledMessage"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum LayoutState {
        Measuring,
        LookaheadMeasuring,
        LayingOut,
        LookaheadLayingOut,
        Idle
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$UsageByParent;", "", "<init>", "(Ljava/lang/String;I)V", "IsEnabledMessage", "FlutterError", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum UsageByParent {
        InMeasureBlock,
        InLayoutBlock,
        NotUsed
    }

    private final void IEngagementSignalsCallbackStubProxy() {
        LayoutNode layoutNode = this;
        do {
            if (layoutNode.ICustomTabsServiceStubProxy > 0) {
                layoutNode.ITrustedWebActivityCallbackStubProxy = true;
            }
            if (!layoutNode.CoroutineDebuggingKt) {
                return;
            } else {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
        } while (layoutNode != null);
    }

    public LayoutNode(boolean z, int i) {
        this.CoroutineDebuggingKt = z;
        this.ICustomTabsService_Parcel = i;
        this.ColorUtilsCompanion = new MutableVectorWithMutationTracking<>(new MutableVector(new LayoutNode[16]), new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNode$_foldedChildren$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }

            public final void FlutterError() {
                LayoutNodeLayoutDelegate iCustomTabsCallback = this.IsEnabledMessage.getICustomTabsCallback();
                iCustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils = true;
                LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = iCustomTabsCallback.WakelockPlusApiCodec;
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.FlutterError = true;
                }
            }

            {
                super(0);
            }
        });
        this.IPostMessageServiceStubProxy = new MutableVector<>(new LayoutNode[16]);
        this.ITrustedWebActivityServiceDefault = true;
        this.ICustomTabsService = IPostMessageService;
        this.IPostMessageServiceStub = new IntrinsicsPolicy(this);
        this.WakelockPlusApi = LayoutNodeKt.IsEnabledMessage;
        this._BOUNDARY = LayoutDirection.Ltr;
        this.IEngagementSignalsCallbackDefault = IPostMessageServiceDefault;
        CompositionLocalMap.Companion companion = CompositionLocalMap.INSTANCE;
        this.ToggleMessage = CompositionLocalMap.Companion.IsEnabledMessage();
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = UsageByParent.NotUsed;
        this.ITrustedWebActivityService = UsageByParent.NotUsed;
        this.ICustomTabsCallback_Parcel = new NodeChain(this);
        this.ICustomTabsCallback = new LayoutNodeLayoutDelegate(this);
        this.WakelockPlusApiCompanioncodec2 = true;
        this.IPostMessageService_Parcel = Modifier.INSTANCE;
    }

    public /* synthetic */ LayoutNode(boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, (i2 & 2) != 0 ? SemanticsModifierKt.IsEnabledMessageCompanion() : i);
    }

    private final void WakelockPlusApiCompanion(LayoutNode layoutNode) {
        if (Intrinsics.areEqual(layoutNode, this._CREATION)) {
            return;
        }
        this._CREATION = layoutNode;
        if (layoutNode != null) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.ICustomTabsCallback;
            if (layoutNodeLayoutDelegate.WakelockPlusApiCodec == null) {
                layoutNodeLayoutDelegate.WakelockPlusApiCodec = layoutNodeLayoutDelegate.new LookaheadPassDelegate();
            }
            NodeCoordinator nodeCoordinator = this.ICustomTabsCallback_Parcel.getIsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda1;
            for (NodeCoordinator nodeCoordinator2 = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion; !Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                nodeCoordinator2.WakelockPlusApiCompanionExternalSyntheticLambda1();
            }
        }
        if (this._CREATION == null) {
            ColorUtils(false, true);
        } else {
            FlutterError(this, false, false, 3);
        }
    }

    public final MutableVector<LayoutNode> ICustomTabsCallback() {
        if (this.ICustomTabsServiceStubProxy > 0) {
            ToggleMessageCompanion();
        }
        if (this.ICustomTabsServiceStubProxy == 0) {
            return this.ColorUtilsCompanion.ColorUtils();
        }
        MutableVector<LayoutNode> mutableVector = this.ITrustedWebActivityCallback;
        Intrinsics.checkNotNull(mutableVector);
        return mutableVector;
    }

    public final List<LayoutNode> WakelockPlusApiCompanionExternalSyntheticLambda1() {
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = ICustomTabsCallback();
        List<LayoutNode> list = mutableVectorICustomTabsCallback.ColorUtilsCompanion;
        if (list != null) {
            return list;
        }
        MutableVector.MutableVectorList mutableVectorList = new MutableVector.MutableVectorList(mutableVectorICustomTabsCallback);
        mutableVectorICustomTabsCallback.ColorUtilsCompanion = mutableVectorList;
        return mutableVectorList;
    }

    public final void ColorUtils(int i, LayoutNode layoutNode) {
        if (layoutNode.ToggleMessageCompanion != null) {
            StringBuilder sb = new StringBuilder("Cannot insert ");
            sb.append(layoutNode);
            sb.append(" because it already has a parent. This tree: ");
            sb.append(IsEnabledMessage(0));
            sb.append(" Other tree: ");
            LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
            sb.append(layoutNode2 != null ? layoutNode2.IsEnabledMessage(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        if (layoutNode.IEngagementSignalsCallback != null) {
            StringBuilder sb2 = new StringBuilder("Cannot insert ");
            sb2.append(layoutNode);
            sb2.append(" because it already has an owner. This tree: ");
            sb2.append(IsEnabledMessage(0));
            sb2.append(" Other tree: ");
            sb2.append(layoutNode.IsEnabledMessage(0));
            throw new IllegalStateException(sb2.toString().toString());
        }
        layoutNode.ToggleMessageCompanion = this;
        MutableVectorWithMutationTracking<LayoutNode> mutableVectorWithMutationTracking = this.ColorUtilsCompanion;
        mutableVectorWithMutationTracking.FlutterError.IsEnabledMessageCompanion(i, layoutNode);
        mutableVectorWithMutationTracking.IsEnabledMessageCompanion.invoke();
        if (this.CoroutineDebuggingKt) {
            LayoutNode layoutNode3 = this.ToggleMessageCompanion;
            while (layoutNode3 != null && layoutNode3.CoroutineDebuggingKt) {
                layoutNode3 = layoutNode3.ToggleMessageCompanion;
            }
            if (layoutNode3 != null) {
                layoutNode3.ICustomTabsCallbackStub();
            }
        } else {
            this.ITrustedWebActivityServiceDefault = true;
        }
        if (layoutNode.CoroutineDebuggingKt) {
            this.ICustomTabsServiceStubProxy++;
        }
        IEngagementSignalsCallbackStubProxy();
        Owner owner = this.IEngagementSignalsCallback;
        if (owner != null) {
            layoutNode.IsEnabledMessageCompanion(owner);
        }
        if (layoutNode.ICustomTabsCallback.ColorUtilsCompanion > 0) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.ICustomTabsCallback;
            layoutNodeLayoutDelegate.IsEnabledMessage(layoutNodeLayoutDelegate.ColorUtilsCompanion + 1);
        }
    }

    public final void ICustomTabsCallbackStub() {
        LayoutNode layoutNode = this;
        while (layoutNode.CoroutineDebuggingKt) {
            layoutNode = layoutNode.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if (layoutNode == null) {
                return;
            }
        }
        layoutNode.ITrustedWebActivityServiceDefault = true;
    }

    public final void IsEnabledMessageCompanion(int i, int i2) {
        if (i2 < 0) {
            StringBuilder sb = new StringBuilder("count (");
            sb.append(i2);
            sb.append(") must be greater than 0");
            throw new IllegalArgumentException(sb.toString().toString());
        }
        int i3 = (i2 + i) - 1;
        if (i > i3) {
            return;
        }
        while (true) {
            MutableVectorWithMutationTracking<LayoutNode> mutableVectorWithMutationTracking = this.ColorUtilsCompanion;
            LayoutNode layoutNodeIsEnabledMessage = mutableVectorWithMutationTracking.FlutterError.IsEnabledMessage(i3);
            mutableVectorWithMutationTracking.IsEnabledMessageCompanion.invoke();
            Messages_gKt(layoutNodeIsEnabledMessage);
            if (i3 == i) {
                return;
            } else {
                i3--;
            }
        }
    }

    public final void ICustomTabsServiceStub() {
        for (int i = this.ColorUtilsCompanion.FlutterError.ColorUtils - 1; i >= 0; i--) {
            Messages_gKt(this.ColorUtilsCompanion.FlutterError.IsEnabledMessage[i]);
        }
        MutableVectorWithMutationTracking<LayoutNode> mutableVectorWithMutationTracking = this.ColorUtilsCompanion;
        mutableVectorWithMutationTracking.FlutterError.FlutterError();
        mutableVectorWithMutationTracking.IsEnabledMessageCompanion.invoke();
    }

    private final void Messages_gKt(LayoutNode layoutNode) {
        if (layoutNode.ICustomTabsCallback.ColorUtilsCompanion > 0) {
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.ICustomTabsCallback;
            layoutNodeLayoutDelegate.IsEnabledMessage(layoutNodeLayoutDelegate.ColorUtilsCompanion - 1);
        }
        if (this.IEngagementSignalsCallback != null) {
            layoutNode.IEngagementSignalsCallbackStub();
        }
        layoutNode.ToggleMessageCompanion = null;
        layoutNode.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.WakelockPlusApiCodec = null;
        if (layoutNode.CoroutineDebuggingKt) {
            this.ICustomTabsServiceStubProxy--;
            MutableVector<LayoutNode> mutableVectorColorUtils = layoutNode.ColorUtilsCompanion.ColorUtils();
            int i = mutableVectorColorUtils.ColorUtils;
            if (i > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorColorUtils.IsEnabledMessage;
                int i2 = 0;
                do {
                    layoutNodeArr[i2].ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.WakelockPlusApiCodec = null;
                    i2++;
                } while (i2 < i);
            }
        }
        IEngagementSignalsCallbackStubProxy();
        if (!this.CoroutineDebuggingKt) {
            this.ITrustedWebActivityServiceDefault = true;
            return;
        }
        LayoutNode layoutNode2 = this.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        if (layoutNode2 != null) {
            layoutNode2.ICustomTabsCallbackStub();
        }
    }

    public final void ColorUtilsCompanion(int i, int i2, int i3) {
        if (i == i2) {
            return;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = i > i2 ? i + i4 : i;
            int i6 = i > i2 ? i2 + i4 : (i2 + i3) - 2;
            MutableVectorWithMutationTracking<LayoutNode> mutableVectorWithMutationTracking = this.ColorUtilsCompanion;
            LayoutNode layoutNodeIsEnabledMessage = mutableVectorWithMutationTracking.FlutterError.IsEnabledMessage(i5);
            mutableVectorWithMutationTracking.IsEnabledMessageCompanion.invoke();
            MutableVectorWithMutationTracking<LayoutNode> mutableVectorWithMutationTracking2 = this.ColorUtilsCompanion;
            mutableVectorWithMutationTracking2.FlutterError.IsEnabledMessageCompanion(i6, layoutNodeIsEnabledMessage);
            mutableVectorWithMutationTracking2.IsEnabledMessageCompanion.invoke();
        }
        if (this.CoroutineDebuggingKt) {
            LayoutNode layoutNode = this.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            if (layoutNode != null) {
                layoutNode.ICustomTabsCallbackStub();
            }
        } else {
            this.ITrustedWebActivityServiceDefault = true;
        }
        IEngagementSignalsCallbackStubProxy();
        if (this._CREATION == null) {
            ColorUtils(false, true);
        } else {
            FlutterError(this, false, false, 3);
        }
    }

    public final void IsEnabledMessageCompanion(Owner owner) {
        LayoutNode layoutNode;
        if (this.IEngagementSignalsCallback != null) {
            StringBuilder sb = new StringBuilder("Cannot attach ");
            sb.append(this);
            sb.append(" as it already is attached.  Tree: ");
            sb.append(IsEnabledMessage(0));
            throw new IllegalStateException(sb.toString().toString());
        }
        LayoutNode layoutNode2 = this.ToggleMessageCompanion;
        if (layoutNode2 != null) {
            if (!Intrinsics.areEqual(layoutNode2 != null ? layoutNode2.IEngagementSignalsCallback : null, owner)) {
                StringBuilder sb2 = new StringBuilder("Attaching to a different owner(");
                sb2.append(owner);
                sb2.append(") than the parent's owner(");
                LayoutNode layoutNode3 = this.ToggleMessageCompanion;
                while (layoutNode3 != null && layoutNode3.CoroutineDebuggingKt) {
                    layoutNode3 = layoutNode3.ToggleMessageCompanion;
                }
                sb2.append(layoutNode3 != null ? layoutNode3.IEngagementSignalsCallback : null);
                sb2.append("). This tree: ");
                sb2.append(IsEnabledMessage(0));
                sb2.append(" Parent tree: ");
                LayoutNode layoutNode4 = this.ToggleMessageCompanion;
                sb2.append(layoutNode4 != null ? layoutNode4.IsEnabledMessage(0) : null);
                throw new IllegalStateException(sb2.toString().toString());
            }
        }
        LayoutNode layoutNode5 = this.ToggleMessageCompanion;
        while (layoutNode5 != null && layoutNode5.CoroutineDebuggingKt) {
            layoutNode5 = layoutNode5.ToggleMessageCompanion;
        }
        if (layoutNode5 == null) {
            this.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage = true;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.ICustomTabsCallback.WakelockPlusApiCodec;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.WakelockPlusApi = true;
            }
        }
        this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.WakelockPlusApiCodec = layoutNode5 != null ? layoutNode5.ICustomTabsCallback_Parcel.getIsEnabledMessage() : null;
        this.IEngagementSignalsCallback = owner;
        this.ArtificialStackFrames = (layoutNode5 != null ? layoutNode5.ArtificialStackFrames : -1) + 1;
        if ((this.ICustomTabsCallback_Parcel.ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) != 0) {
            this.IsEnabledMessageCompanion = null;
            LayoutNodeKt.IsEnabledMessage(this).ICustomTabsServiceStub();
        }
        if (this.ICustomTabsCallbackDefault) {
            WakelockPlusApiCompanion(this);
        } else {
            LayoutNode layoutNode6 = this.ToggleMessageCompanion;
            if (layoutNode6 == null || (layoutNode = layoutNode6._CREATION) == null) {
                layoutNode = this._CREATION;
            }
            WakelockPlusApiCompanion(layoutNode);
        }
        if (!this.WakelockPlusApiCodec) {
            for (Modifier.Node isEnabledMessageCompanion = this.ICustomTabsCallback_Parcel.ColorUtils; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                isEnabledMessageCompanion.IEngagementSignalsCallback();
            }
        }
        MutableVector<LayoutNode> mutableVectorColorUtils = this.ColorUtilsCompanion.ColorUtils();
        int i = mutableVectorColorUtils.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorColorUtils.IsEnabledMessage;
            int i2 = 0;
            do {
                layoutNodeArr[i2].IsEnabledMessageCompanion(owner);
                i2++;
            } while (i2 < i);
        }
        if (!this.WakelockPlusApiCodec) {
            this.ICustomTabsCallback_Parcel.ColorUtils();
        }
        if (this._CREATION != null) {
            FlutterError(this, false, false, 3);
        } else {
            ColorUtils(false, true);
        }
        if (layoutNode5 != null) {
            if (layoutNode5._CREATION != null) {
                FlutterError(layoutNode5, false, false, 3);
            } else {
                layoutNode5.ColorUtils(false, true);
            }
        }
        NodeCoordinator nodeCoordinator = this.ICustomTabsCallback_Parcel.getIsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda1;
        for (NodeCoordinator nodeCoordinator2 = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion; !Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            nodeCoordinator2.IEngagementSignalsCallbackStub();
        }
        Function1<? super Owner, Unit> function1 = this.ICustomTabsCallbackStub;
        if (function1 != null) {
            function1.invoke(owner);
        }
        this.ICustomTabsCallback.FlutterError();
        if (this.WakelockPlusApiCodec) {
            return;
        }
        if ((this.ICustomTabsCallback_Parcel.ColorUtils.getColorUtils() & (NodeKind.IsEnabledMessageCompanion(1024) | NodeKind.IsEnabledMessageCompanion(2048) | NodeKind.IsEnabledMessageCompanion(4096))) != 0) {
            for (Modifier.Node isEnabledMessageCompanion2 = this.ICustomTabsCallback_Parcel.ColorUtils; isEnabledMessageCompanion2 != null; isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion()) {
                if (((NodeKind.IsEnabledMessageCompanion(1024) & isEnabledMessageCompanion2.getToggleMessageCompanion()) != 0) | ((NodeKind.IsEnabledMessageCompanion(2048) & isEnabledMessageCompanion2.getToggleMessageCompanion()) != 0) | ((NodeKind.IsEnabledMessageCompanion(4096) & isEnabledMessageCompanion2.getToggleMessageCompanion()) != 0)) {
                    NodeKindKt.ColorUtils(isEnabledMessageCompanion2);
                }
            }
        }
    }

    private void IEngagementSignalsCallbackStub() {
        Owner owner = this.IEngagementSignalsCallback;
        if (owner == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            LayoutNode layoutNode = this.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
            sb.append(layoutNode != null ? layoutNode.IsEnabledMessage(0) : null);
            throw new IllegalStateException(sb.toString().toString());
        }
        IPostMessageService();
        LayoutNode layoutNode2 = this.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        if (layoutNode2 != null) {
            NodeCoordinator nodeCoordinatorIEngagementSignalsCallback = layoutNode2.IEngagementSignalsCallback();
            if (nodeCoordinatorIEngagementSignalsCallback != null) {
                OwnedLayer ownedLayer = nodeCoordinatorIEngagementSignalsCallback.Messages_gKt;
                if (ownedLayer != null) {
                    ownedLayer.invalidate();
                } else {
                    NodeCoordinator nodeCoordinator = nodeCoordinatorIEngagementSignalsCallback.WakelockPlusApiCodec;
                    if (nodeCoordinator != null) {
                        while (true) {
                            OwnedLayer ownedLayer2 = nodeCoordinator.Messages_gKt;
                            if (ownedLayer2 != null) {
                                ownedLayer2.invalidate();
                                break;
                            } else {
                                nodeCoordinator = nodeCoordinator.WakelockPlusApiCodec;
                                if (nodeCoordinator == null) {
                                    break;
                                }
                            }
                        }
                    }
                }
            } else {
                LayoutNode layoutNode3 = layoutNode2.ToggleMessageCompanion;
                while (layoutNode3 != null && layoutNode3.CoroutineDebuggingKt) {
                    layoutNode3 = layoutNode3.ToggleMessageCompanion;
                }
                if (layoutNode3 != null) {
                    layoutNode3.ICustomTabsService();
                }
            }
            if (layoutNode2._CREATION == null) {
                layoutNode2.ColorUtils(false, true);
            } else {
                FlutterError(layoutNode2, false, false, 3);
            }
            this.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ArtificialStackFrames = UsageByParent.NotUsed;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.ICustomTabsCallback.WakelockPlusApiCodec;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.ArtificialStackFrames = UsageByParent.NotUsed;
            }
        }
        this.ICustomTabsCallback.IsEnabledMessage();
        Function1<? super Owner, Unit> function1 = this.ICustomTabsCallbackStubProxy;
        if (function1 != null) {
            function1.invoke(owner);
        }
        if ((this.ICustomTabsCallback_Parcel.ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) != 0) {
            this.IsEnabledMessageCompanion = null;
            LayoutNodeKt.IsEnabledMessage(this).ICustomTabsServiceStub();
        }
        for (Modifier.Node toggleMessage = this.ICustomTabsCallback_Parcel.getToggleMessage(); toggleMessage != null; toggleMessage = toggleMessage.getWakelockPlusApiCodec()) {
            if (toggleMessage.getToggleMessage()) {
                toggleMessage.ICustomTabsService_Parcel();
            }
        }
        this.ITrustedWebActivityCallbackDefault = true;
        MutableVector<LayoutNode> mutableVectorColorUtils = this.ColorUtilsCompanion.ColorUtils();
        int i = mutableVectorColorUtils.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorColorUtils.IsEnabledMessage;
            int i2 = 0;
            do {
                layoutNodeArr[i2].IEngagementSignalsCallbackStub();
                i2++;
            } while (i2 < i);
        }
        this.ITrustedWebActivityCallbackDefault = false;
        for (Modifier.Node toggleMessage2 = this.ICustomTabsCallback_Parcel.getToggleMessage(); toggleMessage2 != null; toggleMessage2 = toggleMessage2.getWakelockPlusApiCodec()) {
            if (toggleMessage2.getToggleMessage()) {
                toggleMessage2.ICustomTabsServiceStubProxy();
            }
        }
        owner.ColorUtils(this);
        this.IEngagementSignalsCallback = null;
        WakelockPlusApiCompanion(null);
        this.ArtificialStackFrames = 0;
        LayoutNodeLayoutDelegate.MeasurePassDelegate wakelockPlusApiCompanionExternalSyntheticLambda1 = this.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        wakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsCallbackStubProxy = Integer.MAX_VALUE;
        wakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsServiceStub = Integer.MAX_VALUE;
        wakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessage = false;
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate2 = this.ICustomTabsCallback.WakelockPlusApiCodec;
        if (lookaheadPassDelegate2 != null) {
            lookaheadPassDelegate2.ICustomTabsCallback_Parcel = Integer.MAX_VALUE;
            lookaheadPassDelegate2.ICustomTabsCallbackStubProxy = Integer.MAX_VALUE;
            lookaheadPassDelegate2.WakelockPlusApi = false;
        }
    }

    public final MutableVector<LayoutNode> ICustomTabsCallbackDefault() {
        if (this.ITrustedWebActivityServiceDefault) {
            this.IPostMessageServiceStubProxy.FlutterError();
            MutableVector<LayoutNode> mutableVector = this.IPostMessageServiceStubProxy;
            mutableVector.IsEnabledMessage(mutableVector.ColorUtils, ICustomTabsCallback());
            MutableVector<LayoutNode> mutableVector2 = this.IPostMessageServiceStubProxy;
            ArraysKt.sortWith(mutableVector2.IsEnabledMessage, IEngagementSignalsCallback_Parcel, 0, mutableVector2.ColorUtils);
            this.ITrustedWebActivityServiceDefault = false;
        }
        return this.IPostMessageServiceStubProxy;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(JvmActuals_jvmKt.ColorUtils(this));
        sb.append(" children: ");
        sb.append(WakelockPlusApiCompanionExternalSyntheticLambda1().size());
        sb.append(" measurePolicy: ");
        sb.append(this.ICustomTabsService);
        return sb.toString();
    }

    private final String IsEnabledMessage(int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = ICustomTabsCallback();
        int i3 = mutableVectorICustomTabsCallback.ColorUtils;
        if (i3 > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i4 = 0;
            do {
                sb.append(layoutNodeArr[i4].IsEnabledMessage(i + 1));
                i4++;
            } while (i4 < i3);
        }
        String string = sb.toString();
        if (i != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "");
        return strSubstring;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "Landroidx/compose/ui/layout/MeasurePolicy;", "", "p0", "<init>", "(Ljava/lang/String;)V", "ColorUtilsCompanion", "Ljava/lang/String;", "FlutterError"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static abstract class NoIntrinsicsMeasurePolicy implements MeasurePolicy {

        /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
        private final String FlutterError;

        public NoIntrinsicsMeasurePolicy(String str) {
            this.FlutterError = str;
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final /* synthetic */ int ColorUtils(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
            throw new IllegalStateException(this.FlutterError.toString());
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final /* synthetic */ int ColorUtilsCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
            throw new IllegalStateException(this.FlutterError.toString());
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final /* synthetic */ int FlutterError(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
            throw new IllegalStateException(this.FlutterError.toString());
        }

        @Override // androidx.compose.ui.layout.MeasurePolicy
        public final /* synthetic */ int IsEnabledMessageCompanion(IntrinsicMeasureScope intrinsicMeasureScope, List list, int i) {
            throw new IllegalStateException(this.FlutterError.toString());
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void IsEnabledMessageCompanion(MeasurePolicy measurePolicy) {
        if (Intrinsics.areEqual(this.ICustomTabsService, measurePolicy)) {
            return;
        }
        this.ICustomTabsService = measurePolicy;
        this.IPostMessageServiceStub.IsEnabledMessageCompanion(measurePolicy);
        if (this._CREATION == null) {
            ColorUtils(false, true);
        } else {
            FlutterError(this, false, false, 3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void ColorUtilsCompanion(Density density) {
        if (Intrinsics.areEqual(this.WakelockPlusApi, density)) {
            return;
        }
        this.WakelockPlusApi = density;
        IEngagementSignalsCallback_Parcel();
        NodeChain nodeChain = this.ICustomTabsCallback_Parcel;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(16);
        if ((nodeChain.ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
            for (Modifier.Node isEnabledMessageCompanion = nodeChain.ColorUtils; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                    Modifier.Node nodeColorUtilsCompanion = isEnabledMessageCompanion;
                    MutableVector mutableVector = null;
                    while (nodeColorUtilsCompanion != 0) {
                        if (nodeColorUtilsCompanion instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) nodeColorUtilsCompanion).Messages_gKt();
                        } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                            Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                            int i = 0;
                            nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                            while (isEnabledMessageCompanion2 != null) {
                                if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodeColorUtilsCompanion != 0) {
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(nodeColorUtilsCompanion);
                                            }
                                            nodeColorUtilsCompanion = 0;
                                        }
                                        if (mutableVector != null) {
                                            mutableVector.FlutterError(isEnabledMessageCompanion2);
                                        }
                                    }
                                }
                                isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion();
                                nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                            }
                            if (i != 1) {
                            }
                        }
                        nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                    }
                }
                if ((isEnabledMessageCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                    return;
                }
            }
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void FlutterError(LayoutDirection layoutDirection) {
        if (this._BOUNDARY != layoutDirection) {
            this._BOUNDARY = layoutDirection;
            IEngagementSignalsCallback_Parcel();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6 */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void ColorUtils(ViewConfiguration viewConfiguration) {
        if (Intrinsics.areEqual(this.IEngagementSignalsCallbackDefault, viewConfiguration)) {
            return;
        }
        this.IEngagementSignalsCallbackDefault = viewConfiguration;
        NodeChain nodeChain = this.ICustomTabsCallback_Parcel;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(16);
        if ((nodeChain.ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
            for (Modifier.Node isEnabledMessageCompanion = nodeChain.ColorUtils; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                    Modifier.Node nodeColorUtilsCompanion = isEnabledMessageCompanion;
                    MutableVector mutableVector = null;
                    while (nodeColorUtilsCompanion != 0) {
                        if (nodeColorUtilsCompanion instanceof PointerInputModifierNode) {
                            ((PointerInputModifierNode) nodeColorUtilsCompanion).WakelockPlusApiCompanion();
                        } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                            Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                            int i = 0;
                            nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                            while (isEnabledMessageCompanion2 != null) {
                                if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodeColorUtilsCompanion != 0) {
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(nodeColorUtilsCompanion);
                                            }
                                            nodeColorUtilsCompanion = 0;
                                        }
                                        if (mutableVector != null) {
                                            mutableVector.FlutterError(isEnabledMessageCompanion2);
                                        }
                                    }
                                }
                                isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion();
                                nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                            }
                            if (i != 1) {
                            }
                        }
                        nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                    }
                }
                if ((isEnabledMessageCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7 */
    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void ColorUtilsCompanion(CompositionLocalMap compositionLocalMap) {
        this.ToggleMessage = compositionLocalMap;
        ColorUtilsCompanion((Density) compositionLocalMap.FlutterError(CompositionLocalsKt.IsEnabledMessage()));
        LayoutDirection layoutDirection = (LayoutDirection) compositionLocalMap.FlutterError(CompositionLocalsKt.WakelockPlusApi());
        if (this._BOUNDARY != layoutDirection) {
            this._BOUNDARY = layoutDirection;
            IEngagementSignalsCallback_Parcel();
        }
        ColorUtils((ViewConfiguration) compositionLocalMap.FlutterError(CompositionLocalsKt.WakelockPlusApiCompanionExternalSyntheticLambda1()));
        NodeChain nodeChain = this.ICustomTabsCallback_Parcel;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(32768);
        if ((nodeChain.ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
            for (Modifier.Node isEnabledMessageCompanion = nodeChain.ColorUtils; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                    Modifier.Node nodeColorUtilsCompanion = isEnabledMessageCompanion;
                    MutableVector mutableVector = null;
                    while (nodeColorUtilsCompanion != 0) {
                        if (nodeColorUtilsCompanion instanceof CompositionLocalConsumerModifierNode) {
                            Modifier.Node nodeICustomTabsService = ((CompositionLocalConsumerModifierNode) nodeColorUtilsCompanion).getWakelockPlusApiCompanion();
                            if (nodeICustomTabsService.getToggleMessage()) {
                                NodeKindKt.ColorUtilsCompanion(nodeICustomTabsService);
                            } else {
                                nodeICustomTabsService.ColorUtilsCompanion(true);
                            }
                        } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                            Modifier.Node isEnabledMessageCompanion2 = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                            int i = 0;
                            nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                            while (isEnabledMessageCompanion2 != null) {
                                if ((isEnabledMessageCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodeColorUtilsCompanion = isEnabledMessageCompanion2;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodeColorUtilsCompanion != 0) {
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(nodeColorUtilsCompanion);
                                            }
                                            nodeColorUtilsCompanion = 0;
                                        }
                                        if (mutableVector != null) {
                                            mutableVector.FlutterError(isEnabledMessageCompanion2);
                                        }
                                    }
                                }
                                isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion();
                                nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                            }
                            if (i != 1) {
                            }
                        }
                        nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                    }
                }
                if ((isEnabledMessageCompanion.getColorUtils() & iIsEnabledMessageCompanion) == 0) {
                    return;
                }
            }
        }
    }

    private final void IEngagementSignalsCallback_Parcel() {
        if (this._CREATION != null) {
            FlutterError(this, false, false, 3);
        } else {
            ColorUtils(false, true);
        }
        LayoutNode layoutNode = this.ToggleMessageCompanion;
        while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
            layoutNode = layoutNode.ToggleMessageCompanion;
        }
        if (layoutNode != null) {
            NodeCoordinator nodeCoordinatorIEngagementSignalsCallback = layoutNode.IEngagementSignalsCallback();
            if (nodeCoordinatorIEngagementSignalsCallback != null) {
                OwnedLayer ownedLayer = nodeCoordinatorIEngagementSignalsCallback.Messages_gKt;
                if (ownedLayer != null) {
                    ownedLayer.invalidate();
                } else {
                    NodeCoordinator nodeCoordinator = nodeCoordinatorIEngagementSignalsCallback.WakelockPlusApiCodec;
                    if (nodeCoordinator != null) {
                        while (true) {
                            OwnedLayer ownedLayer2 = nodeCoordinator.Messages_gKt;
                            if (ownedLayer2 == null) {
                                nodeCoordinator = nodeCoordinator.WakelockPlusApiCodec;
                                if (nodeCoordinator == null) {
                                    break;
                                }
                            } else {
                                ownedLayer2.invalidate();
                                break;
                            }
                        }
                    }
                }
            } else {
                LayoutNode layoutNode2 = layoutNode.ToggleMessageCompanion;
                while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
                    layoutNode2 = layoutNode2.ToggleMessageCompanion;
                }
                if (layoutNode2 != null) {
                    layoutNode2.ICustomTabsService();
                }
            }
        }
        ICustomTabsServiceDefault();
    }

    public final boolean WakelockPlusApiCodec() {
        AlignmentLines colorUtilsCompanion;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.ICustomTabsCallback;
        AlignmentLines colorUtilsCompanion2 = layoutNodeLayoutDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1.getColorUtilsCompanion();
        colorUtilsCompanion2.ColorUtilsCompanion();
        if (!(colorUtilsCompanion2.WakelockPlusApiCompanion != null)) {
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.WakelockPlusApiCodec;
            if (lookaheadPassDelegate == null || (colorUtilsCompanion = lookaheadPassDelegate.getColorUtilsCompanion()) == null) {
                return false;
            }
            colorUtilsCompanion.ColorUtilsCompanion();
            if (colorUtilsCompanion.WakelockPlusApiCompanion == null) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public final boolean WakelockPlusApiCompanion() {
        return this.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ToggleMessage;
    }

    private final NodeCoordinator IEngagementSignalsCallback() {
        if (this.WakelockPlusApiCompanioncodec2) {
            InnerNodeCoordinator isEnabledMessage = this.ICustomTabsCallback_Parcel.getIsEnabledMessage();
            NodeCoordinator nodeCoordinator = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.WakelockPlusApiCodec;
            this.IEngagementSignalsCallbackStub = null;
            while (true) {
                if (Intrinsics.areEqual(isEnabledMessage, nodeCoordinator)) {
                    break;
                }
                if ((isEnabledMessage != null ? isEnabledMessage.Messages_gKt : null) != null) {
                    this.IEngagementSignalsCallbackStub = isEnabledMessage;
                    break;
                }
                isEnabledMessage = isEnabledMessage != null ? isEnabledMessage.WakelockPlusApiCodec : null;
            }
        }
        NodeCoordinator nodeCoordinator2 = this.IEngagementSignalsCallbackStub;
        if (nodeCoordinator2 == null || nodeCoordinator2.Messages_gKt != null) {
            return nodeCoordinator2;
        }
        throw new IllegalStateException("layer was not set".toString());
    }

    public final void ICustomTabsService() {
        LayoutNode layoutNode = this;
        do {
            NodeCoordinator nodeCoordinatorIEngagementSignalsCallback = layoutNode.IEngagementSignalsCallback();
            if (nodeCoordinatorIEngagementSignalsCallback != null) {
                OwnedLayer ownedLayer = nodeCoordinatorIEngagementSignalsCallback.Messages_gKt;
                if (ownedLayer != null) {
                    ownedLayer.invalidate();
                    return;
                }
                NodeCoordinator nodeCoordinator = nodeCoordinatorIEngagementSignalsCallback.WakelockPlusApiCodec;
                if (nodeCoordinator != null) {
                    do {
                        OwnedLayer ownedLayer2 = nodeCoordinator.Messages_gKt;
                        if (ownedLayer2 != null) {
                            ownedLayer2.invalidate();
                            return;
                        }
                        nodeCoordinator = nodeCoordinator.WakelockPlusApiCodec;
                    } while (nodeCoordinator != null);
                    return;
                }
                return;
            }
            layoutNode = layoutNode.ToggleMessageCompanion;
            while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                layoutNode = layoutNode.ToggleMessageCompanion;
            }
        } while (layoutNode != null);
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    public final LayoutCoordinates IsEnabledMessage() {
        return this.ICustomTabsCallback_Parcel.getIsEnabledMessage();
    }

    public final void ICustomTabsCallback_Parcel() {
        Placeable.PlacementScope placementScopeWakelockPlusApiCompanionExternalSyntheticLambda0;
        InnerNodeCoordinator isEnabledMessage;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == UsageByParent.NotUsed) {
            ICustomTabsService_Parcel();
        }
        LayoutNode layoutNode = this.ToggleMessageCompanion;
        while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
            layoutNode = layoutNode.ToggleMessageCompanion;
        }
        if (layoutNode == null || (isEnabledMessage = layoutNode.ICustomTabsCallback_Parcel.getIsEnabledMessage()) == null || (placementScopeWakelockPlusApiCompanionExternalSyntheticLambda0 = isEnabledMessage.getMessages_gKt()) == null) {
            placementScopeWakelockPlusApiCompanionExternalSyntheticLambda0 = LayoutNodeKt.IsEnabledMessage(this).WakelockPlusApiCompanionExternalSyntheticLambda0();
        }
        Placeable.PlacementScope.IsEnabledMessage(placementScopeWakelockPlusApiCompanionExternalSyntheticLambda0, this.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1(), 0, 0);
    }

    public final void IEngagementSignalsCallbackDefault() {
        Owner owner;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == UsageByParent.NotUsed) {
            ICustomTabsService_Parcel();
        }
        LayoutNodeLayoutDelegate.MeasurePassDelegate wakelockPlusApiCompanionExternalSyntheticLambda1 = this.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1();
        try {
            wakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsService_Parcel = true;
            if (wakelockPlusApiCompanionExternalSyntheticLambda1.IEngagementSignalsCallbackDefault) {
                boolean z = wakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessage;
                wakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils(wakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCompanioncodec2, wakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCodec, wakelockPlusApiCompanionExternalSyntheticLambda1.ToggleMessageCompanion);
                if (z && !wakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsCallbackDefault) {
                    LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
                    while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                        layoutNode = layoutNode.ToggleMessageCompanion;
                    }
                    if (layoutNode != null && !layoutNode.CoroutineDebuggingKt && (owner = layoutNode.IEngagementSignalsCallback) != null) {
                        owner.ColorUtils(layoutNode, false, false);
                    }
                }
                return;
            }
            throw new IllegalStateException("replace called on unplaced item".toString());
        } finally {
            wakelockPlusApiCompanionExternalSyntheticLambda1.ICustomTabsService_Parcel = false;
        }
    }

    public final void ICustomTabsCallbackStubProxy() {
        Owner owner;
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == UsageByParent.NotUsed) {
            ICustomTabsService_Parcel();
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.ICustomTabsCallback.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(lookaheadPassDelegate);
        try {
            lookaheadPassDelegate.ICustomTabsCallbackStub = true;
            if (lookaheadPassDelegate.ICustomTabsService) {
                lookaheadPassDelegate._BOUNDARY = false;
                boolean z = lookaheadPassDelegate.WakelockPlusApi;
                lookaheadPassDelegate.FlutterError(lookaheadPassDelegate.WakelockPlusApiCompanion, 0.0f, null);
                if (z && !lookaheadPassDelegate._BOUNDARY) {
                    LayoutNode layoutNode = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
                    while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                        layoutNode = layoutNode.ToggleMessageCompanion;
                    }
                    if (layoutNode != null && !layoutNode.CoroutineDebuggingKt && (owner = layoutNode.IEngagementSignalsCallback) != null) {
                        owner.ColorUtils(layoutNode, true, false);
                    }
                }
                return;
            }
            throw new IllegalStateException("replace() called on item that was not placed".toString());
        } finally {
            lookaheadPassDelegate.ICustomTabsCallbackStub = false;
        }
    }

    public final void FlutterError(long j, HitTestResult hitTestResult, boolean z, boolean z2) {
        long jToggleMessage = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.ToggleMessage(j);
        NodeCoordinator nodeCoordinator = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
        NodeCoordinator.Companion companion = NodeCoordinator.ColorUtilsCompanion;
        nodeCoordinator.FlutterError(NodeCoordinator.Companion.IsEnabledMessageCompanion(), jToggleMessage, hitTestResult, z, z2);
    }

    public final void FlutterError(long j, HitTestResult hitTestResult, boolean z) {
        long jToggleMessage = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion.ToggleMessage(j);
        NodeCoordinator nodeCoordinator = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
        NodeCoordinator.Companion companion = NodeCoordinator.ColorUtilsCompanion;
        nodeCoordinator.FlutterError(NodeCoordinator.Companion.ColorUtils(), jToggleMessage, hitTestResult, true, z);
    }

    public static void ColorUtilsCompanion(LayoutNode layoutNode) {
        Owner owner;
        Owner owner2;
        if (WhenMappings.$EnumSwitchMapping$0[layoutNode.ICustomTabsCallback.Messages_gKt.ordinal()] != 1) {
            StringBuilder sb = new StringBuilder("Unexpected state ");
            sb.append(layoutNode.ICustomTabsCallback.Messages_gKt);
            throw new IllegalStateException(sb.toString());
        }
        if (layoutNode.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda0) {
            FlutterError(layoutNode, true, false, 2);
            return;
        }
        if (layoutNode.ICustomTabsCallback.ToggleMessageCompanion && !layoutNode.CoroutineDebuggingKt && (owner2 = layoutNode.IEngagementSignalsCallback) != null) {
            owner2.ColorUtils(layoutNode, true, true);
        }
        if (!layoutNode.ICustomTabsCallback.ArtificialStackFrames) {
            if (!layoutNode.ICustomTabsCallback.WakelockPlusApi || layoutNode.CoroutineDebuggingKt || (owner = layoutNode.IEngagementSignalsCallback) == null) {
                return;
            }
            owner.ColorUtils(layoutNode, false, true);
            return;
        }
        layoutNode.ColorUtils(true, true);
    }

    public static /* synthetic */ void IsEnabledMessage(LayoutNode layoutNode, boolean z, boolean z2, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        layoutNode.ColorUtils(z, z2);
    }

    void ColorUtils(boolean z, boolean z2) {
        Owner owner;
        if (this.ITrustedWebActivityCallbackDefault || this.CoroutineDebuggingKt || (owner = this.IEngagementSignalsCallback) == null) {
            return;
        }
        owner.IsEnabledMessage(this, false, z, z2);
        this.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ColorUtilsCompanion(z);
    }

    public static /* synthetic */ void FlutterError(LayoutNode layoutNode, boolean z, boolean z2, int i) {
        Owner owner;
        Owner owner2;
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            z2 = true;
        }
        if (layoutNode._CREATION == null) {
            throw new IllegalStateException("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope".toString());
        }
        Owner owner3 = layoutNode.IEngagementSignalsCallback;
        if (owner3 == null || layoutNode.ITrustedWebActivityCallbackDefault || layoutNode.CoroutineDebuggingKt) {
            return;
        }
        owner3.IsEnabledMessage(layoutNode, true, z, z2);
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(lookaheadPassDelegate);
        LayoutNode layoutNode2 = LayoutNodeLayoutDelegate.this.IsEnabledMessage.ToggleMessageCompanion;
        while (layoutNode2 != null && layoutNode2.CoroutineDebuggingKt) {
            layoutNode2 = layoutNode2.ToggleMessageCompanion;
        }
        UsageByParent usageByParent = LayoutNodeLayoutDelegate.this.IsEnabledMessage.WakelockPlusApiCompanionExternalSyntheticLambda0;
        if (layoutNode2 == null || usageByParent == UsageByParent.NotUsed) {
            return;
        }
        while (layoutNode2.WakelockPlusApiCompanionExternalSyntheticLambda0 == usageByParent) {
            LayoutNode layoutNode3 = layoutNode2.ToggleMessageCompanion;
            while (layoutNode3 != null && layoutNode3.CoroutineDebuggingKt) {
                layoutNode3 = layoutNode3.ToggleMessageCompanion;
            }
            if (layoutNode3 == null) {
                break;
            } else {
                layoutNode2 = layoutNode3;
            }
        }
        int i2 = LayoutNodeLayoutDelegate.LookaheadPassDelegate.WhenMappings.$EnumSwitchMapping$1[usageByParent.ordinal()];
        if (i2 == 1) {
            if (layoutNode2._CREATION == null) {
                layoutNode2.ColorUtils(z, true);
                return;
            } else {
                FlutterError(layoutNode2, z, false, 2);
                return;
            }
        }
        if (i2 == 2) {
            if (layoutNode2._CREATION != null) {
                if (layoutNode2.CoroutineDebuggingKt || (owner2 = layoutNode2.IEngagementSignalsCallback) == null) {
                    return;
                }
                owner2.ColorUtils(layoutNode2, true, z);
                return;
            }
            if (layoutNode2.CoroutineDebuggingKt || (owner = layoutNode2.IEngagementSignalsCallback) == null) {
                return;
            }
            owner.ColorUtils(layoutNode2, false, z);
            return;
        }
        throw new IllegalStateException("Intrinsics isn't used by the parent".toString());
    }

    public static /* synthetic */ void ColorUtils(LayoutNode layoutNode) {
        Owner owner;
        if (layoutNode.CoroutineDebuggingKt || (owner = layoutNode.IEngagementSignalsCallback) == null) {
            return;
        }
        owner.ColorUtils(layoutNode, false, false);
    }

    public static /* synthetic */ void IsEnabledMessage(LayoutNode layoutNode) {
        Owner owner;
        if (layoutNode.CoroutineDebuggingKt || (owner = layoutNode.IEngagementSignalsCallback) == null) {
            return;
        }
        owner.ColorUtils(layoutNode, true, false);
    }

    public static /* synthetic */ boolean IsEnabledMessageCompanion(LayoutNode layoutNode) {
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNode.ICustomTabsCallback.WakelockPlusApiCodec;
        return layoutNode.IsEnabledMessage(lookaheadPassDelegate != null ? lookaheadPassDelegate.WakelockPlusApiCodec : null);
    }

    public final boolean IsEnabledMessage(Constraints constraints) {
        if (constraints == null || this._CREATION == null) {
            return false;
        }
        LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = this.ICustomTabsCallback.WakelockPlusApiCodec;
        Intrinsics.checkNotNull(lookaheadPassDelegate);
        return lookaheadPassDelegate.FlutterError(constraints.IsEnabledMessage);
    }

    public static /* synthetic */ boolean FlutterError(LayoutNode layoutNode) {
        return layoutNode.ColorUtils(layoutNode.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCodec());
    }

    public final boolean ColorUtils(Constraints constraints) {
        if (constraints == null) {
            return false;
        }
        if (this.WakelockPlusApiCompanionExternalSyntheticLambda0 == UsageByParent.NotUsed) {
            ArtificialStackFrames();
        }
        return this.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().FlutterError(constraints.IsEnabledMessage);
    }

    @Override // androidx.compose.ui.layout.Remeasurement
    public final void ToggleMessage() {
        if (this._CREATION != null) {
            FlutterError(this, false, false, 1);
        } else {
            ColorUtils(false, false);
        }
        Constraints constraintsWakelockPlusApiCodec = this.ICustomTabsCallback.WakelockPlusApiCompanionExternalSyntheticLambda1.WakelockPlusApiCodec();
        if (constraintsWakelockPlusApiCodec != null) {
            Owner owner = this.IEngagementSignalsCallback;
            if (owner != null) {
                owner.IsEnabledMessage(this, constraintsWakelockPlusApiCodec.IsEnabledMessage);
                return;
            }
            return;
        }
        Owner owner2 = this.IEngagementSignalsCallback;
        if (owner2 != null) {
            owner2.ColorUtilsCompanion(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // androidx.compose.ui.node.Owner.OnLayoutCompletedListener
    public final void ColorUtils() {
        InnerNodeCoordinator isEnabledMessage = this.ICustomTabsCallback_Parcel.getIsEnabledMessage();
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(128);
        boolean zColorUtils = NodeKindKt.ColorUtils(iIsEnabledMessageCompanion);
        Modifier.Node nodeICustomTabsCallbackDefault = isEnabledMessage.getColorUtils();
        if (zColorUtils || (nodeICustomTabsCallbackDefault = nodeICustomTabsCallbackDefault.getWakelockPlusApiCodec()) != null) {
            for (Modifier.Node nodeColorUtilsCompanion = isEnabledMessage.ColorUtilsCompanion(zColorUtils); nodeColorUtilsCompanion != null && (nodeColorUtilsCompanion.getColorUtils() & iIsEnabledMessageCompanion) != 0; nodeColorUtilsCompanion = nodeColorUtilsCompanion.getIsEnabledMessageCompanion()) {
                if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                    Modifier.Node nodeColorUtilsCompanion2 = nodeColorUtilsCompanion;
                    MutableVector mutableVector = null;
                    while (nodeColorUtilsCompanion2 != 0) {
                        if (nodeColorUtilsCompanion2 instanceof LayoutAwareModifierNode) {
                            ((LayoutAwareModifierNode) nodeColorUtilsCompanion2).ColorUtilsCompanion(this.ICustomTabsCallback_Parcel.getIsEnabledMessage());
                        } else if ((nodeColorUtilsCompanion2.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion2 instanceof DelegatingNode)) {
                            Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion2).IsEnabledMessage;
                            int i = 0;
                            nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                            while (isEnabledMessageCompanion != null) {
                                if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodeColorUtilsCompanion2 = isEnabledMessageCompanion;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodeColorUtilsCompanion2 != 0) {
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(nodeColorUtilsCompanion2);
                                            }
                                            nodeColorUtilsCompanion2 = 0;
                                        }
                                        if (mutableVector != null) {
                                            mutableVector.FlutterError(isEnabledMessageCompanion);
                                        }
                                    }
                                }
                                isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                nodeColorUtilsCompanion2 = nodeColorUtilsCompanion2;
                            }
                            if (i != 1) {
                            }
                        }
                        nodeColorUtilsCompanion2 = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                    }
                }
                if (nodeColorUtilsCompanion == nodeICustomTabsCallbackDefault) {
                    return;
                }
            }
        }
    }

    public final void ArtificialStackFrames() {
        this.ITrustedWebActivityService = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = UsageByParent.NotUsed;
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = ICustomTabsCallback();
        int i = mutableVectorICustomTabsCallback.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0 != UsageByParent.NotUsed) {
                    layoutNode.ArtificialStackFrames();
                }
                i2++;
            } while (i2 < i);
        }
    }

    private final void ICustomTabsService_Parcel() {
        this.ITrustedWebActivityService = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = UsageByParent.NotUsed;
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = ICustomTabsCallback();
        int i = mutableVectorICustomTabsCallback.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                if (layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0 == UsageByParent.InLayoutBlock) {
                    layoutNode.ICustomTabsService_Parcel();
                }
                i2++;
            } while (i2 < i);
        }
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void ColorUtilsCompanion() {
        AndroidViewHolder androidViewHolder = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (androidViewHolder != null) {
            androidViewHolder.ColorUtilsCompanion.invoke();
            androidViewHolder.removeAllViewsInLayout();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.ICustomTabsServiceStub;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.IsEnabledMessage(true);
        }
        this.WakelockPlusApiCodec = true;
        IPostMessageServiceDefault();
        if (this.IEngagementSignalsCallback != null) {
            this.IsEnabledMessageCompanion = null;
            LayoutNodeKt.IsEnabledMessage(this).ICustomTabsServiceStub();
        }
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void FlutterError() {
        AndroidViewHolder androidViewHolder = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (androidViewHolder != null) {
            androidViewHolder.FlutterError.invoke();
        }
        LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.ICustomTabsServiceStub;
        if (layoutNodeSubcompositionsState != null) {
            layoutNodeSubcompositionsState.FlutterError();
        }
        NodeCoordinator nodeCoordinator = this.ICustomTabsCallback_Parcel.getIsEnabledMessage().WakelockPlusApiCompanionExternalSyntheticLambda1;
        for (NodeCoordinator nodeCoordinator2 = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion; !Intrinsics.areEqual(nodeCoordinator2, nodeCoordinator) && nodeCoordinator2 != null; nodeCoordinator2 = nodeCoordinator2.WakelockPlusApiCompanionExternalSyntheticLambda1) {
            nodeCoordinator2.IPostMessageService();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00138\u0001X\u0081\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u000e\u0010\u0016"}, d2 = {"Landroidx/compose/ui/node/LayoutNode$Companion;", "", "<init>", "()V", "Lkotlin/Function0;", "Landroidx/compose/ui/node/LayoutNode;", "IEngagementSignalsCallbackStubProxy", "Lkotlin/jvm/functions/Function0;", "ColorUtils", "()Lkotlin/jvm/functions/Function0;", "IsEnabledMessage", "Landroidx/compose/ui/platform/ViewConfiguration;", "IPostMessageServiceDefault", "Landroidx/compose/ui/platform/ViewConfiguration;", "IsEnabledMessageCompanion", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "IPostMessageService", "Landroidx/compose/ui/node/LayoutNode$NoIntrinsicsMeasurePolicy;", "ColorUtilsCompanion", "Ljava/util/Comparator;", "IEngagementSignalsCallback_Parcel", "Ljava/util/Comparator;", "()Ljava/util/Comparator;"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static Function0<LayoutNode> ColorUtils() {
            return LayoutNode.IEngagementSignalsCallbackStubProxy;
        }

        public static Comparator<LayoutNode> IsEnabledMessageCompanion() {
            return LayoutNode.IEngagementSignalsCallback_Parcel;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    final void ToggleMessageCompanion() {
        if (this.ITrustedWebActivityCallbackStubProxy) {
            int i = 0;
            this.ITrustedWebActivityCallbackStubProxy = false;
            MutableVector<LayoutNode> mutableVector = this.ITrustedWebActivityCallback;
            if (mutableVector == null) {
                mutableVector = new MutableVector<>(new LayoutNode[16]);
                this.ITrustedWebActivityCallback = mutableVector;
            }
            mutableVector.FlutterError();
            MutableVector<LayoutNode> mutableVectorColorUtils = this.ColorUtilsCompanion.ColorUtils();
            int i2 = mutableVectorColorUtils.ColorUtils;
            if (i2 > 0) {
                LayoutNode[] layoutNodeArr = mutableVectorColorUtils.IsEnabledMessage;
                do {
                    LayoutNode layoutNode = layoutNodeArr[i];
                    if (layoutNode.CoroutineDebuggingKt) {
                        mutableVector.IsEnabledMessage(mutableVector.ColorUtils, layoutNode.ICustomTabsCallback());
                    } else {
                        mutableVector.FlutterError(layoutNode);
                    }
                    i++;
                } while (i < i2);
            }
            LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = this.ICustomTabsCallback;
            layoutNodeLayoutDelegate.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils = true;
            LayoutNodeLayoutDelegate.LookaheadPassDelegate lookaheadPassDelegate = layoutNodeLayoutDelegate.WakelockPlusApiCodec;
            if (lookaheadPassDelegate != null) {
                lookaheadPassDelegate.FlutterError = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.compose.ui.semantics.SemanticsConfiguration] */
    public final SemanticsConfiguration WakelockPlusApiCompanioncodec2() {
        NodeChain nodeChain = this.ICustomTabsCallback_Parcel;
        if ((nodeChain.ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(8)) == 0 || this.IsEnabledMessageCompanion != null) {
            return this.IsEnabledMessageCompanion;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new SemanticsConfiguration();
        OwnerSnapshotObserver write = LayoutNodeKt.IsEnabledMessage(this).getWrite();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.ui.node.LayoutNode$collapsedSemantics$1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Unit invoke() {
                FlutterError();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v6 */
            /* JADX WARN: Type inference failed for: r6v8, types: [T, androidx.compose.ui.semantics.SemanticsConfiguration] */
            public final void FlutterError() {
                NodeChain iCustomTabsCallback_Parcel = this.ColorUtilsCompanion.getICustomTabsCallback_Parcel();
                int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(8);
                Ref.ObjectRef<SemanticsConfiguration> objectRef2 = objectRef;
                if ((iCustomTabsCallback_Parcel.ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
                    for (Modifier.Node toggleMessage = iCustomTabsCallback_Parcel.getToggleMessage(); toggleMessage != null; toggleMessage = toggleMessage.getWakelockPlusApiCodec()) {
                        if ((toggleMessage.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                            Modifier.Node nodeColorUtilsCompanion = toggleMessage;
                            MutableVector mutableVector = null;
                            while (nodeColorUtilsCompanion != 0) {
                                if (nodeColorUtilsCompanion instanceof SemanticsModifierNode) {
                                    SemanticsModifierNode semanticsModifierNode = (SemanticsModifierNode) nodeColorUtilsCompanion;
                                    if (semanticsModifierNode.getColorUtils()) {
                                        objectRef2.element = new SemanticsConfiguration();
                                        objectRef2.element.ColorUtilsCompanion = true;
                                    }
                                    if (semanticsModifierNode.getFlutterError()) {
                                        objectRef2.element.ColorUtils = true;
                                    }
                                    semanticsModifierNode.IsEnabledMessageCompanion(objectRef2.element);
                                } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                                    Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage;
                                    int i = 0;
                                    nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                    while (isEnabledMessageCompanion != null) {
                                        if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                            i++;
                                            if (i == 1) {
                                                nodeColorUtilsCompanion = isEnabledMessageCompanion;
                                            } else {
                                                if (mutableVector == null) {
                                                    mutableVector = new MutableVector(new Modifier.Node[16]);
                                                }
                                                if (nodeColorUtilsCompanion != 0) {
                                                    if (mutableVector != null) {
                                                        mutableVector.FlutterError(nodeColorUtilsCompanion);
                                                    }
                                                    nodeColorUtilsCompanion = 0;
                                                }
                                                if (mutableVector != null) {
                                                    mutableVector.FlutterError(isEnabledMessageCompanion);
                                                }
                                            }
                                        }
                                        isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion();
                                        nodeColorUtilsCompanion = nodeColorUtilsCompanion;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                            }
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        Function1<LayoutNode, Unit> function1 = write.FlutterError;
        write.ColorUtilsCompanion.ColorUtilsCompanion(this, function1, function0);
        this.IsEnabledMessageCompanion = (SemanticsConfiguration) objectRef.element;
        return (SemanticsConfiguration) objectRef.element;
    }

    private final void IPostMessageService() {
        NodeChain nodeChain = this.ICustomTabsCallback_Parcel;
        int iIsEnabledMessageCompanion = NodeKind.IsEnabledMessageCompanion(1024);
        if ((nodeChain.ColorUtils.getColorUtils() & iIsEnabledMessageCompanion) != 0) {
            for (Modifier.Node toggleMessage = nodeChain.getToggleMessage(); toggleMessage != null; toggleMessage = toggleMessage.getWakelockPlusApiCodec()) {
                if ((toggleMessage.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                    Modifier.Node nodeColorUtilsCompanion = toggleMessage;
                    MutableVector mutableVector = null;
                    while (nodeColorUtilsCompanion != null) {
                        int i = 0;
                        if (nodeColorUtilsCompanion instanceof FocusTargetNode) {
                            FocusTargetNode focusTargetNode = (FocusTargetNode) nodeColorUtilsCompanion;
                            if (focusTargetNode.WakelockPlusApiCompanion().IsEnabledMessage()) {
                                LayoutNodeKt.IsEnabledMessage(this).get_CREATION().FlutterError(true, false);
                                focusTargetNode.WakelockPlusApi();
                            }
                        } else if ((nodeColorUtilsCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0 && (nodeColorUtilsCompanion instanceof DelegatingNode)) {
                            for (Modifier.Node isEnabledMessageCompanion = ((DelegatingNode) nodeColorUtilsCompanion).IsEnabledMessage; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                                if ((isEnabledMessageCompanion.getToggleMessageCompanion() & iIsEnabledMessageCompanion) != 0) {
                                    i++;
                                    if (i == 1) {
                                        nodeColorUtilsCompanion = isEnabledMessageCompanion;
                                    } else {
                                        if (mutableVector == null) {
                                            mutableVector = new MutableVector(new Modifier.Node[16]);
                                        }
                                        if (nodeColorUtilsCompanion != null) {
                                            if (mutableVector != null) {
                                                mutableVector.FlutterError(nodeColorUtilsCompanion);
                                            }
                                            nodeColorUtilsCompanion = null;
                                        }
                                        if (mutableVector != null) {
                                            mutableVector.FlutterError(isEnabledMessageCompanion);
                                        }
                                    }
                                }
                            }
                            if (i != 1) {
                            }
                        }
                        nodeColorUtilsCompanion = DelegatableNodeKt.ColorUtilsCompanion(mutableVector);
                    }
                }
            }
        }
    }

    public final void ICustomTabsServiceDefault() {
        NodeCoordinator nodeCoordinator = this.ICustomTabsCallback_Parcel.WakelockPlusApiCompanion;
        InnerNodeCoordinator isEnabledMessage = this.ICustomTabsCallback_Parcel.getIsEnabledMessage();
        while (nodeCoordinator != isEnabledMessage) {
            Intrinsics.checkNotNull(nodeCoordinator, "");
            LayoutModifierNodeCoordinator layoutModifierNodeCoordinator = (LayoutModifierNodeCoordinator) nodeCoordinator;
            OwnedLayer ownedLayer = layoutModifierNodeCoordinator.Messages_gKt;
            if (ownedLayer != null) {
                ownedLayer.invalidate();
            }
            nodeCoordinator = layoutModifierNodeCoordinator.WakelockPlusApiCompanionExternalSyntheticLambda1;
        }
        OwnedLayer ownedLayer2 = this.ICustomTabsCallback_Parcel.getIsEnabledMessage().Messages_gKt;
        if (ownedLayer2 != null) {
            ownedLayer2.invalidate();
        }
    }

    public final void ICustomTabsServiceStubProxy() {
        MutableVector<LayoutNode> mutableVectorICustomTabsCallback = ICustomTabsCallback();
        int i = mutableVectorICustomTabsCallback.ColorUtils;
        if (i > 0) {
            LayoutNode[] layoutNodeArr = mutableVectorICustomTabsCallback.IsEnabledMessage;
            int i2 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArr[i2];
                UsageByParent usageByParent = layoutNode.ITrustedWebActivityService;
                layoutNode.WakelockPlusApiCompanionExternalSyntheticLambda0 = usageByParent;
                if (usageByParent != UsageByParent.NotUsed) {
                    layoutNode.ICustomTabsServiceStubProxy();
                }
                i2++;
            } while (i2 < i);
        }
    }

    public static /* synthetic */ int IsEnabledMessage(LayoutNode layoutNode, LayoutNode layoutNode2) {
        if (layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().IEngagementSignalsCallback_Parcel == layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().IEngagementSignalsCallback_Parcel) {
            return Intrinsics.compare(layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy, layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().ICustomTabsCallbackStubProxy);
        }
        return Float.compare(layoutNode.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().IEngagementSignalsCallback_Parcel, layoutNode2.ICustomTabsCallback.getWakelockPlusApiCompanionExternalSyntheticLambda1().IEngagementSignalsCallback_Parcel);
    }

    @Override // androidx.compose.ui.node.OwnerScope
    public final boolean WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IEngagementSignalsCallback != null;
    }

    @Override // androidx.compose.runtime.ComposeNodeLifecycleCallback
    public final void s_() {
        if (this.IEngagementSignalsCallback != null) {
            AndroidViewHolder androidViewHolder = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            if (androidViewHolder != null) {
                androidViewHolder.s_();
            }
            LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.ICustomTabsServiceStub;
            if (layoutNodeSubcompositionsState != null) {
                layoutNodeSubcompositionsState.IsEnabledMessage(false);
            }
            if (this.WakelockPlusApiCodec) {
                this.WakelockPlusApiCodec = false;
                this.IsEnabledMessageCompanion = null;
                LayoutNodeKt.IsEnabledMessage(this).ICustomTabsServiceStub();
            } else {
                IPostMessageServiceDefault();
            }
            this.ICustomTabsService_Parcel = SemanticsModifierKt.IsEnabledMessageCompanion();
            for (Modifier.Node isEnabledMessageCompanion = this.ICustomTabsCallback_Parcel.ColorUtils; isEnabledMessageCompanion != null; isEnabledMessageCompanion = isEnabledMessageCompanion.getIsEnabledMessageCompanion()) {
                isEnabledMessageCompanion.IEngagementSignalsCallback();
            }
            this.ICustomTabsCallback_Parcel.ColorUtils();
            ColorUtilsCompanion(this);
            return;
        }
        throw new IllegalArgumentException("onReuse is only expected on attached node".toString());
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void ColorUtilsCompanion(Modifier modifier) {
        if (this.CoroutineDebuggingKt && this.IPostMessageService_Parcel != Modifier.INSTANCE) {
            throw new IllegalArgumentException("Modifiers are not supported on virtual LayoutNodes".toString());
        }
        boolean z = true;
        if (!this.WakelockPlusApiCodec) {
            this.IPostMessageService_Parcel = modifier;
            NodeChain nodeChain = this.ICustomTabsCallback_Parcel;
            if (nodeChain.ColorUtils == NodeChainKt.ColorUtils) {
                throw new IllegalStateException("padChain called on already padded chain".toString());
            }
            Modifier.Node node = nodeChain.ColorUtils;
            node.IsEnabledMessageCompanion(NodeChainKt.ColorUtils);
            NodeChainKt.ColorUtils.ColorUtils(node);
            NodeChainKt$SentinelHead$1 nodeChainKt$SentinelHead$1 = NodeChainKt.ColorUtils;
            MutableVector<Modifier.Element> mutableVector = nodeChain.IsEnabledMessageCompanion;
            int i = mutableVector != null ? mutableVector.ColorUtils : 0;
            MutableVector<Modifier.Element> mutableVector2 = nodeChain.ColorUtilsCompanion;
            if (mutableVector2 == null) {
                mutableVector2 = new MutableVector<>(new Modifier.Element[16]);
            }
            MutableVector<Modifier.Element> mutableVectorColorUtilsCompanion = NodeChainKt.ColorUtilsCompanion(modifier, mutableVector2);
            if (mutableVectorColorUtilsCompanion.ColorUtils != i) {
                if (nodeChain.Messages_gKt.IEngagementSignalsCallback == null && i == 0) {
                    Modifier.Node nodeColorUtilsCompanion = nodeChainKt$SentinelHead$1;
                    for (int i2 = 0; i2 < mutableVectorColorUtilsCompanion.ColorUtils; i2++) {
                        nodeColorUtilsCompanion = NodeChain.ColorUtilsCompanion(mutableVectorColorUtilsCompanion.IsEnabledMessage[i2], nodeColorUtilsCompanion);
                        NodeChain.Logger logger = nodeChain.WakelockPlusApi;
                    }
                    nodeChain.ColorUtilsCompanion();
                } else if (mutableVectorColorUtilsCompanion.ColorUtils == 0) {
                    if (mutableVector == null) {
                        throw new IllegalStateException("expected prior modifier list to be non-empty".toString());
                    }
                    Modifier.Node isEnabledMessageCompanion = nodeChainKt$SentinelHead$1.getIsEnabledMessageCompanion();
                    for (int i3 = 0; isEnabledMessageCompanion != null && i3 < mutableVector.ColorUtils; i3++) {
                        if (nodeChain.WakelockPlusApi != null) {
                            Modifier.Element element = mutableVector.IsEnabledMessage[i3];
                        }
                        if (isEnabledMessageCompanion.getToggleMessage()) {
                            NodeKindKt.IsEnabledMessageCompanion(isEnabledMessageCompanion);
                            isEnabledMessageCompanion.ICustomTabsService_Parcel();
                            isEnabledMessageCompanion.ICustomTabsServiceStubProxy();
                        }
                        isEnabledMessageCompanion = NodeChain.ColorUtils(isEnabledMessageCompanion).getIsEnabledMessageCompanion();
                    }
                    InnerNodeCoordinator innerNodeCoordinator = nodeChain.IsEnabledMessage;
                    LayoutNode layoutNode = nodeChain.Messages_gKt.ToggleMessageCompanion;
                    while (layoutNode != null && layoutNode.CoroutineDebuggingKt) {
                        layoutNode = layoutNode.ToggleMessageCompanion;
                    }
                    innerNodeCoordinator.WakelockPlusApiCodec = layoutNode != null ? layoutNode.ICustomTabsCallback_Parcel.getIsEnabledMessage() : null;
                    nodeChain.WakelockPlusApiCompanion = nodeChain.IsEnabledMessage;
                    z = false;
                } else {
                    if (mutableVector == null) {
                        mutableVector = new MutableVector<>(new Modifier.Element[16]);
                    }
                    nodeChain.ColorUtilsCompanion(0, mutableVector, mutableVectorColorUtilsCompanion, nodeChainKt$SentinelHead$1, nodeChain.Messages_gKt.IEngagementSignalsCallback != null);
                }
            } else {
                Modifier.Node isEnabledMessageCompanion2 = nodeChainKt$SentinelHead$1.getIsEnabledMessageCompanion();
                int i4 = 0;
                while (true) {
                    if (isEnabledMessageCompanion2 == null || i4 >= i) {
                        break;
                    }
                    if (mutableVector == null) {
                        throw new IllegalStateException("expected prior modifier list to be non-empty".toString());
                    }
                    Modifier.Element element2 = mutableVector.IsEnabledMessage[i4];
                    Modifier.Element element3 = mutableVectorColorUtilsCompanion.IsEnabledMessage[i4];
                    int iFlutterError = NodeChainKt.FlutterError(element2, element3);
                    if (iFlutterError == 0) {
                        NodeChain.Logger logger2 = nodeChain.WakelockPlusApi;
                        isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getWakelockPlusApiCodec();
                        break;
                    }
                    if (iFlutterError == 1) {
                        NodeChain.ColorUtilsCompanion(element2, element3, isEnabledMessageCompanion2);
                        NodeChain.Logger logger3 = nodeChain.WakelockPlusApi;
                    } else if (iFlutterError == 2) {
                        NodeChain.Logger logger4 = nodeChain.WakelockPlusApi;
                    }
                    isEnabledMessageCompanion2 = isEnabledMessageCompanion2.getIsEnabledMessageCompanion();
                    i4++;
                }
                Modifier.Node node2 = isEnabledMessageCompanion2;
                if (i4 >= i) {
                    z = false;
                } else {
                    if (mutableVector == null) {
                        throw new IllegalStateException("expected prior modifier list to be non-empty".toString());
                    }
                    if (node2 == null) {
                        throw new IllegalStateException("structuralUpdate requires a non-null tail".toString());
                    }
                    nodeChain.ColorUtilsCompanion(i4, mutableVector, mutableVectorColorUtilsCompanion, node2, nodeChain.Messages_gKt.IEngagementSignalsCallback != null);
                }
            }
            nodeChain.IsEnabledMessageCompanion = mutableVectorColorUtilsCompanion;
            if (mutableVector != null) {
                mutableVector.FlutterError();
            } else {
                mutableVector = null;
            }
            nodeChain.ColorUtilsCompanion = mutableVector;
            if (nodeChainKt$SentinelHead$1 != NodeChainKt.ColorUtils) {
                throw new IllegalStateException("trimChain called on already trimmed chain".toString());
            }
            Modifier.Node isEnabledMessageCompanion3 = NodeChainKt.ColorUtils.getIsEnabledMessageCompanion();
            if (isEnabledMessageCompanion3 == null) {
                isEnabledMessageCompanion3 = nodeChain.ToggleMessage;
            }
            isEnabledMessageCompanion3.IsEnabledMessageCompanion((Modifier.Node) null);
            NodeChainKt.ColorUtils.ColorUtils((Modifier.Node) null);
            NodeChainKt.ColorUtils.IsEnabledMessageCompanion(-1);
            NodeChainKt.ColorUtils.IsEnabledMessageCompanion((NodeCoordinator) null);
            if (isEnabledMessageCompanion3 == NodeChainKt.ColorUtils) {
                throw new IllegalStateException("trimChain did not update the head".toString());
            }
            nodeChain.ColorUtils = isEnabledMessageCompanion3;
            if (z) {
                nodeChain.ToggleMessageCompanion();
            }
            this.ICustomTabsCallback.FlutterError();
            if ((this.ICustomTabsCallback_Parcel.ColorUtils.getColorUtils() & NodeKind.IsEnabledMessageCompanion(512)) == 0 || this._CREATION != null) {
                return;
            }
            WakelockPlusApiCompanion(this);
            return;
        }
        throw new IllegalArgumentException("modifier is updated when deactivated".toString());
    }

    private final void IPostMessageServiceDefault() {
        int i;
        NodeChain nodeChain = this.ICustomTabsCallback_Parcel;
        for (Modifier.Node toggleMessage = nodeChain.getToggleMessage(); toggleMessage != null; toggleMessage = toggleMessage.getWakelockPlusApiCodec()) {
            if (toggleMessage.getToggleMessage()) {
                toggleMessage.IEngagementSignalsCallbackDefault();
            }
        }
        MutableVector<Modifier.Element> mutableVector = nodeChain.IsEnabledMessageCompanion;
        if (mutableVector != null && (i = mutableVector.ColorUtils) > 0) {
            Modifier.Element[] elementArr = mutableVector.IsEnabledMessage;
            int i2 = 0;
            do {
                Modifier.Element element = elementArr[i2];
                if (element instanceof SuspendPointerInputElement) {
                    ForceUpdateElement forceUpdateElement = new ForceUpdateElement((ModifierNodeElement) element);
                    Modifier.Element[] elementArr2 = mutableVector.IsEnabledMessage;
                    Modifier.Element element2 = elementArr2[i2];
                    elementArr2[i2] = forceUpdateElement;
                }
                i2++;
            } while (i2 < i);
        }
        for (Modifier.Node toggleMessage2 = nodeChain.getToggleMessage(); toggleMessage2 != null; toggleMessage2 = toggleMessage2.getWakelockPlusApiCodec()) {
            if (toggleMessage2.getToggleMessage()) {
                toggleMessage2.ICustomTabsService_Parcel();
            }
        }
        for (Modifier.Node toggleMessage3 = nodeChain.getToggleMessage(); toggleMessage3 != null; toggleMessage3 = toggleMessage3.getWakelockPlusApiCodec()) {
            if (toggleMessage3.getToggleMessage()) {
                toggleMessage3.ICustomTabsServiceStubProxy();
            }
        }
    }

    @Override // androidx.compose.ui.node.ComposeUiNode
    public final void FlutterError(int i) {
        this.Messages_gKt = i;
    }

    /* JADX INFO: renamed from: _CREATION, reason: from getter */
    public final NodeChain getICustomTabsCallback_Parcel() {
        return this.ICustomTabsCallback_Parcel;
    }

    @Override // androidx.compose.ui.layout.LayoutInfo
    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from getter */
    public final LayoutDirection get_BOUNDARY() {
        return this._BOUNDARY;
    }

    /* JADX INFO: renamed from: _BOUNDARY, reason: from getter */
    public final LayoutNodeLayoutDelegate getICustomTabsCallback() {
        return this.ICustomTabsCallback;
    }

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from getter */
    public final IntrinsicsPolicy getIPostMessageServiceStub() {
        return this.IPostMessageServiceStub;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LayoutState.values().length];
            try {
                iArr[LayoutState.Idle.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public LayoutNode() {
        this(false, 0, 3, null);
    }
}
