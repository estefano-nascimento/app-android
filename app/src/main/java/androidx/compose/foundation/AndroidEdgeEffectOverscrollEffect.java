package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ?\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u000b2\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\fH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00122\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\"\u0010\u000f\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0018J\"\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0018J\"\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0018J\"\u0010\u0015\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0011H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0018J'\u0010\t\u001a\u00020\u001f*\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001c2\n\u0010\u0005\u001a\u00060\u001dj\u0002`\u001eH\u0002¢\u0006\u0004\b\t\u0010 J'\u0010\u000f\u001a\u00020\u001f*\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001c2\n\u0010\u0005\u001a\u00060\u001dj\u0002`\u001eH\u0002¢\u0006\u0004\b\u000f\u0010 J'\u0010\u0015\u001a\u00020\u001f*\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001c2\n\u0010\u0005\u001a\u00060\u001dj\u0002`\u001eH\u0002¢\u0006\u0004\b\u0015\u0010 J'\u0010\u001a\u001a\u00020\u001f*\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u001c2\n\u0010\u0005\u001a\u00060\u001dj\u0002`\u001eH\u0002¢\u0006\u0004\b\u001a\u0010 R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u001c0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u0019\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010$R\u0014\u0010\u001a\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010$R\u0016\u0010\u000f\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010&R\u0019\u0010\u0015\u001a\u00020'8\u0002@\u0002X\u0082\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0019\u0010(R\u001a\u0010-\u001a\u00020)8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u0019\u0010,R+\u00102\u001a\u00020%2\u0006\u0010\u0003\u001a\u00020%8C@CX\u0083\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b\u0015\u00100\"\u0004\b\u001a\u00101R\u0016\u00104\u001a\u00020\u001f8\u0000@\u0000X\u0081\f¢\u0006\u0006\n\u0004\b\u000f\u00103R\u0014\u00106\u001a\u00020\u001f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u00105R\u0014\u00107\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b6\u0010$R\u0014\u0010*\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b7\u0010$R \u0010\"\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\b0\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010=\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001b\u00109\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010.\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0083\u000eø\u0001\u0001¢\u0006\u0006\n\u0004\bA\u0010BR\u0014\u0010A\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b2\u0010$R\u0014\u0010C\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b-\u0010$R\u0016\u0010?\u001a\u00020\u001f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bD\u00103R\u0014\u0010D\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b4\u0010$R\u0014\u0010;\u001a\u00020\u001c8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b=\u0010$\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "Landroidx/compose/foundation/OverscrollEffect;", "Landroid/content/Context;", "p0", "Landroidx/compose/foundation/OverscrollConfiguration;", "p1", "<init>", "(Landroid/content/Context;Landroidx/compose/foundation/OverscrollConfiguration;)V", "", "IsEnabledMessageCompanion", "()V", "Landroidx/compose/ui/unit/Velocity;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "IsEnabledMessage", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/geometry/Offset;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "Lkotlin/Function1;", "p2", "FlutterError", "(JILkotlin/jvm/functions/Function1;)J", "", "(JJ)F", "ColorUtils", "ColorUtilsCompanion", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Landroid/widget/EdgeEffect;", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/ColorUtilsCompanion;", "", "(Landroidx/compose/ui/graphics/drawscope/DrawScope;Landroid/widget/EdgeEffect;Landroid/graphics/Canvas;)Z", "", "WakelockPlusApiCodec", "Ljava/util/List;", "Landroid/widget/EdgeEffect;", "", "I", "Landroidx/compose/ui/geometry/Size;", "J", "Landroidx/compose/ui/Modifier;", "ArtificialStackFrames", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "ToggleMessage", "WakelockPlusApiCompanioncodec2", "Landroidx/compose/runtime/MutableIntState;", "()I", "(I)V", "WakelockPlusApi", "Z", "WakelockPlusApiCompanion", "()Z", "Messages_gKt", "ToggleMessageCompanion", "Landroidx/compose/ui/unit/IntSize;", "WakelockPlusApiCompanionExternalSyntheticLambda0", "Lkotlin/jvm/functions/Function1;", "ICustomTabsCallbackDefault", "Landroidx/compose/foundation/OverscrollConfiguration;", "WakelockPlusApiCompanionExternalSyntheticLambda1", "Landroidx/compose/ui/input/pointer/PointerId;", "_CREATION", "Landroidx/compose/ui/input/pointer/PointerId;", "CoroutineDebuggingKt", "Landroidx/compose/ui/geometry/Offset;", "ICustomTabsCallback", "_BOUNDARY"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AndroidEdgeEffectOverscrollEffect implements OverscrollEffect {

    /* JADX INFO: renamed from: ArtificialStackFrames, reason: from kotlin metadata */
    private final Modifier ToggleMessage;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    long FlutterError;
    final EdgeEffect ColorUtilsCompanion;

    /* JADX INFO: renamed from: CoroutineDebuggingKt, reason: from kotlin metadata */
    private Offset WakelockPlusApiCompanioncodec2;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final EdgeEffect ColorUtils;

    /* JADX INFO: renamed from: ICustomTabsCallbackDefault, reason: from kotlin metadata */
    private final OverscrollConfiguration WakelockPlusApiCompanionExternalSyntheticLambda1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    public boolean WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    int IsEnabledMessage;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    final EdgeEffect ToggleMessageCompanion;

    /* JADX INFO: renamed from: ToggleMessage, reason: from kotlin metadata */
    final EdgeEffect ICustomTabsCallback;

    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: from kotlin metadata */
    final EdgeEffect ArtificialStackFrames;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    final EdgeEffect CoroutineDebuggingKt;

    /* JADX INFO: renamed from: WakelockPlusApiCodec, reason: from kotlin metadata */
    private final List<EdgeEffect> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    final EdgeEffect _BOUNDARY;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda0, reason: from kotlin metadata */
    private final Function1<IntSize, Unit> WakelockPlusApiCodec;

    /* JADX INFO: renamed from: WakelockPlusApiCompanionExternalSyntheticLambda1, reason: from kotlin metadata */
    final EdgeEffect ICustomTabsCallbackDefault;

    /* JADX INFO: renamed from: WakelockPlusApiCompanioncodec2, reason: from kotlin metadata */
    private final MutableIntState WakelockPlusApi;

    /* JADX INFO: renamed from: _BOUNDARY, reason: from kotlin metadata */
    private boolean _CREATION;

    /* JADX INFO: renamed from: _CREATION, reason: from kotlin metadata */
    private PointerId WakelockPlusApiCompanionExternalSyntheticLambda0;

    public AndroidEdgeEffectOverscrollEffect(Context context, OverscrollConfiguration overscrollConfiguration) {
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = overscrollConfiguration;
        EdgeEffect edgeEffectIsEnabledMessage = EdgeEffectCompat.INSTANCE.IsEnabledMessage(context, null);
        this._BOUNDARY = edgeEffectIsEnabledMessage;
        EdgeEffect edgeEffectIsEnabledMessage2 = EdgeEffectCompat.INSTANCE.IsEnabledMessage(context, null);
        this.ColorUtils = edgeEffectIsEnabledMessage2;
        EdgeEffect edgeEffectIsEnabledMessage3 = EdgeEffectCompat.INSTANCE.IsEnabledMessage(context, null);
        this.ToggleMessageCompanion = edgeEffectIsEnabledMessage3;
        EdgeEffect edgeEffectIsEnabledMessage4 = EdgeEffectCompat.INSTANCE.IsEnabledMessage(context, null);
        this.CoroutineDebuggingKt = edgeEffectIsEnabledMessage4;
        List<EdgeEffect> listListOf = CollectionsKt.listOf((Object[]) new EdgeEffect[]{edgeEffectIsEnabledMessage3, edgeEffectIsEnabledMessage, edgeEffectIsEnabledMessage4, edgeEffectIsEnabledMessage2});
        this.IsEnabledMessageCompanion = listListOf;
        this.ICustomTabsCallbackDefault = EdgeEffectCompat.INSTANCE.IsEnabledMessage(context, null);
        this.ColorUtilsCompanion = EdgeEffectCompat.INSTANCE.IsEnabledMessage(context, null);
        this.ArtificialStackFrames = EdgeEffectCompat.INSTANCE.IsEnabledMessage(context, null);
        this.ICustomTabsCallback = EdgeEffectCompat.INSTANCE.IsEnabledMessage(context, null);
        int size = listListOf.size();
        for (int i = 0; i < size; i++) {
            listListOf.get(i).setColor(ColorKt.FlutterError(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessageCompanion()));
        }
        this.IsEnabledMessage = -1;
        this.WakelockPlusApi = SnapshotIntStateKt.ColorUtils(0);
        this.WakelockPlusApiCompanion = true;
        Size.Companion companion = Size.INSTANCE;
        this.FlutterError = Size.Companion.IsEnabledMessageCompanion();
        Function1<IntSize, Unit> function1 = new Function1<IntSize, Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$onNewSize$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(IntSize intSize) {
                ColorUtilsCompanion(intSize.ColorUtils);
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(long j) {
                boolean z = !Size.IsEnabledMessageCompanion(IntSizeKt.IsEnabledMessageCompanion(j), this.ColorUtilsCompanion.FlutterError);
                this.ColorUtilsCompanion.FlutterError = IntSizeKt.IsEnabledMessageCompanion(j);
                if (z) {
                    this.ColorUtilsCompanion._BOUNDARY.setSize(IntSize.ColorUtilsCompanion(j), IntSize.IsEnabledMessageCompanion(j));
                    this.ColorUtilsCompanion.ColorUtils.setSize(IntSize.ColorUtilsCompanion(j), IntSize.IsEnabledMessageCompanion(j));
                    this.ColorUtilsCompanion.ToggleMessageCompanion.setSize(IntSize.IsEnabledMessageCompanion(j), IntSize.ColorUtilsCompanion(j));
                    this.ColorUtilsCompanion.CoroutineDebuggingKt.setSize(IntSize.IsEnabledMessageCompanion(j), IntSize.ColorUtilsCompanion(j));
                    this.ColorUtilsCompanion.ICustomTabsCallbackDefault.setSize(IntSize.ColorUtilsCompanion(j), IntSize.IsEnabledMessageCompanion(j));
                    this.ColorUtilsCompanion.ColorUtilsCompanion.setSize(IntSize.ColorUtilsCompanion(j), IntSize.IsEnabledMessageCompanion(j));
                    this.ColorUtilsCompanion.ArtificialStackFrames.setSize(IntSize.IsEnabledMessageCompanion(j), IntSize.ColorUtilsCompanion(j));
                    this.ColorUtilsCompanion.ICustomTabsCallback.setSize(IntSize.IsEnabledMessageCompanion(j), IntSize.ColorUtilsCompanion(j));
                }
                if (z) {
                    AndroidEdgeEffectOverscrollEffect.WakelockPlusApiCompanionExternalSyntheticLambda1(this.ColorUtilsCompanion);
                    this.ColorUtilsCompanion.IsEnabledMessageCompanion();
                }
            }

            {
                super(1);
            }
        };
        this.WakelockPlusApiCodec = function1;
        Modifier.Companion companion2 = Modifier.INSTANCE;
        this.ToggleMessage = OnRemeasuredModifierKt.IsEnabledMessageCompanion(SuspendingPointerInputFilterKt.ColorUtils(AndroidOverscroll_androidKt.IsEnabledMessageCompanion, Unit.INSTANCE, new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null)), function1).FlutterError(new DrawOverscrollModifier(this, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$special$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "overscroll";
                inspectorInfo.IsEnabledMessage = this.ColorUtilsCompanion;
            }

            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion()));
    }

    public static final /* synthetic */ void WakelockPlusApiCompanionExternalSyntheticLambda1(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect) {
        if (androidEdgeEffectOverscrollEffect.WakelockPlusApiCompanion && androidEdgeEffectOverscrollEffect.IsEnabledMessage == androidEdgeEffectOverscrollEffect.FlutterError()) {
            androidEdgeEffectOverscrollEffect.ColorUtilsCompanion(androidEdgeEffectOverscrollEffect.FlutterError() + 1);
        }
    }

    final int FlutterError() {
        return this.WakelockPlusApi.IsEnabledMessageCompanion();
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01a6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01aa  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long FlutterError(long r19, int r21, kotlin.jvm.functions.Function1<? super androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> r22) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.FlutterError(long, int, kotlin.jvm.functions.Function1):long");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // androidx.compose.foundation.OverscrollEffect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object IsEnabledMessage(long r11, kotlin.jvm.functions.Function2<? super androidx.compose.ui.unit.Velocity, ? super kotlin.coroutines.Continuation<? super androidx.compose.ui.unit.Velocity>, ? extends java.lang.Object> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.IsEnabledMessage(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    final boolean IsEnabledMessage(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-Size.FlutterError(this.FlutterError), drawScope.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessage().ColorUtilsCompanion(drawScope.ToggleMessage())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    final boolean ColorUtilsCompanion(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.translate(0.0f, drawScope.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessage().getFlutterError()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    final boolean FlutterError(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iRoundToInt = MathKt.roundToInt(Size.IsEnabledMessage(this.FlutterError));
        float fIsEnabledMessageCompanion = this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessage().IsEnabledMessageCompanion(drawScope.ToggleMessage());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, (-iRoundToInt) + drawScope.IsEnabledMessageCompanion(fIsEnabledMessageCompanion));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    final boolean IsEnabledMessageCompanion(DrawScope drawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-Size.IsEnabledMessage(this.FlutterError), (-Size.FlutterError(this.FlutterError)) + drawScope.IsEnabledMessageCompanion(this.WakelockPlusApiCompanionExternalSyntheticLambda1.getIsEnabledMessage().getColorUtils()));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    private final float FlutterError(long p0, long p1) {
        return EdgeEffectCompat.INSTANCE.FlutterError(this._BOUNDARY) != 0.0f ? Offset.Messages_gKt(p0) : EdgeEffectCompat.INSTANCE.ColorUtils(this._BOUNDARY, Offset.Messages_gKt(p0) / Size.FlutterError(this.FlutterError), Offset.ToggleMessage(p1) / Size.IsEnabledMessage(this.FlutterError)) * Size.FlutterError(this.FlutterError);
    }

    private final float IsEnabledMessage(long p0, long p1) {
        return EdgeEffectCompat.INSTANCE.FlutterError(this.ColorUtils) != 0.0f ? Offset.Messages_gKt(p0) : (-EdgeEffectCompat.INSTANCE.ColorUtils(this.ColorUtils, -(Offset.Messages_gKt(p0) / Size.FlutterError(this.FlutterError)), 1.0f - (Offset.ToggleMessage(p1) / Size.IsEnabledMessage(this.FlutterError)))) * Size.FlutterError(this.FlutterError);
    }

    private final float ColorUtils(long p0, long p1) {
        return EdgeEffectCompat.INSTANCE.FlutterError(this.ToggleMessageCompanion) != 0.0f ? Offset.ToggleMessage(p0) : EdgeEffectCompat.INSTANCE.ColorUtils(this.ToggleMessageCompanion, Offset.ToggleMessage(p0) / Size.IsEnabledMessage(this.FlutterError), 1.0f - (Offset.Messages_gKt(p1) / Size.FlutterError(this.FlutterError))) * Size.IsEnabledMessage(this.FlutterError);
    }

    private final float ColorUtilsCompanion(long p0, long p1) {
        return EdgeEffectCompat.INSTANCE.FlutterError(this.CoroutineDebuggingKt) != 0.0f ? Offset.ToggleMessage(p0) : (-EdgeEffectCompat.INSTANCE.ColorUtils(this.CoroutineDebuggingKt, -(Offset.ToggleMessage(p0) / Size.IsEnabledMessage(this.FlutterError)), Offset.Messages_gKt(p1) / Size.FlutterError(this.FlutterError))) * Size.IsEnabledMessage(this.FlutterError);
    }

    final void ColorUtilsCompanion(int i) {
        this.WakelockPlusApi.IsEnabledMessageCompanion(i);
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean ColorUtilsCompanion() {
        List<EdgeEffect> list = this.IsEnabledMessageCompanion;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!(EdgeEffectCompat.INSTANCE.FlutterError(list.get(i)) == 0.0f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void IsEnabledMessageCompanion() {
        List<EdgeEffect> list = this.IsEnabledMessageCompanion;
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            EdgeEffect edgeEffect = list.get(i);
            edgeEffect.onRelease();
            z = edgeEffect.isFinished() || z;
        }
        if (z && this.WakelockPlusApiCompanion && this.IsEnabledMessage == FlutterError()) {
            ColorUtilsCompanion(FlutterError() + 1);
        }
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: ColorUtils, reason: from getter */
    public final Modifier getToggleMessage() {
        return this.ToggleMessage;
    }
}
