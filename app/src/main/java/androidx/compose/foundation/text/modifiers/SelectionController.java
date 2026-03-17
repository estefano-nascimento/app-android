package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.BasicText_androidKt;
import androidx.compose.foundation.text.modifiers.StaticTextSelectionParams;
import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.Selectable;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0010\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u000f\u001a\u00020\u00138\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016R\u0016\u0010\r\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001b\u0082\u0002\u0004\n\u0002\b!"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectionController;", "Landroidx/compose/runtime/RememberObserver;", "", "p0", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "p1", "Landroidx/compose/ui/graphics/Color;", "p2", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "p3", "<init>", "(JLandroidx/compose/foundation/text/selection/SelectionRegistrar;JLandroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "ColorUtilsCompanion", "()V", "IsEnabledMessageCompanion", "IsEnabledMessage", "FlutterError", "J", "Landroidx/compose/ui/Modifier;", "WakelockPlusApiCompanion", "Landroidx/compose/ui/Modifier;", "()Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/modifiers/StaticTextSelectionParams;", "Landroidx/compose/foundation/text/selection/Selectable;", "Landroidx/compose/foundation/text/selection/Selectable;", "ColorUtils", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SelectionController implements RememberObserver {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    final long FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    Selectable ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    final long IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final SelectionRegistrar WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    StaticTextSelectionParams ColorUtilsCompanion;

    /* JADX INFO: renamed from: WakelockPlusApiCompanion, reason: from kotlin metadata */
    private final Modifier IsEnabledMessageCompanion;

    private SelectionController(long j, SelectionRegistrar selectionRegistrar, long j2, StaticTextSelectionParams staticTextSelectionParams) {
        this.FlutterError = j;
        this.WakelockPlusApiCompanion = selectionRegistrar;
        this.IsEnabledMessage = j2;
        this.ColorUtilsCompanion = staticTextSelectionParams;
        this.IsEnabledMessageCompanion = BasicText_androidKt.IsEnabledMessageCompanion(SelectionControllerKt.ColorUtils(selectionRegistrar, j, new Function0<LayoutCoordinates>() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$modifier$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: IsEnabledMessage, reason: merged with bridge method [inline-methods] */
            public final LayoutCoordinates invoke() {
                return this.IsEnabledMessage.ColorUtilsCompanion.getColorUtilsCompanion();
            }

            {
                super(0);
            }
        }), selectionRegistrar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ SelectionController(long j, SelectionRegistrar selectionRegistrar, long j2, StaticTextSelectionParams staticTextSelectionParams, int i, DefaultConstructorMarker defaultConstructorMarker) {
        StaticTextSelectionParams staticTextSelectionParamsColorUtils;
        if ((i & 8) != 0) {
            StaticTextSelectionParams.Companion companion = StaticTextSelectionParams.INSTANCE;
            staticTextSelectionParamsColorUtils = StaticTextSelectionParams.Companion.ColorUtils();
        } else {
            staticTextSelectionParamsColorUtils = staticTextSelectionParams;
        }
        this(j, selectionRegistrar, j2, staticTextSelectionParamsColorUtils, null);
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessage() {
        this.ColorUtils = this.WakelockPlusApiCompanion.ColorUtilsCompanion(new MultiWidgetSelectionDelegate(this.FlutterError, new Function0<LayoutCoordinates>() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final LayoutCoordinates invoke() {
                return this.ColorUtils.ColorUtilsCompanion.getColorUtilsCompanion();
            }

            {
                super(0);
            }
        }, new Function0<TextLayoutResult>() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
            public final TextLayoutResult invoke() {
                return this.FlutterError.ColorUtilsCompanion.getIsEnabledMessageCompanion();
            }

            {
                super(0);
            }
        }));
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void IsEnabledMessageCompanion() {
        Selectable selectable = this.ColorUtils;
        if (selectable != null) {
            this.WakelockPlusApiCompanion.IsEnabledMessage(selectable);
            this.ColorUtils = null;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void ColorUtilsCompanion() {
        Selectable selectable = this.ColorUtils;
        if (selectable != null) {
            this.WakelockPlusApiCompanion.IsEnabledMessage(selectable);
            this.ColorUtils = null;
        }
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final Modifier getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    public /* synthetic */ SelectionController(long j, SelectionRegistrar selectionRegistrar, long j2, StaticTextSelectionParams staticTextSelectionParams, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, selectionRegistrar, j2, staticTextSelectionParams);
    }
}
