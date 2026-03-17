package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.DrawModifier;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.InspectorValueInfo;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B(\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u0004\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0007*\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0017\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a"}, d2 = {"Landroidx/compose/foundation/DrawOverscrollModifier;", "Landroidx/compose/ui/draw/DrawModifier;", "Landroidx/compose/ui/platform/InspectorValueInfo;", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "p0", "Lkotlin/Function1;", "Landroidx/compose/ui/platform/InspectorInfo;", "", "Lkotlin/ExtensionFunctionType;", "p1", "<init>", "(Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;Lkotlin/jvm/functions/Function1;)V", "", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "IsEnabledMessage", "(Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;)V", "ColorUtils", "Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class DrawOverscrollModifier extends InspectorValueInfo implements DrawModifier {

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final AndroidEdgeEffectOverscrollEffect IsEnabledMessage;

    public DrawOverscrollModifier(AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect, Function1<? super InspectorInfo, Unit> function1) {
        super(function1);
        this.IsEnabledMessage = androidEdgeEffectOverscrollEffect;
    }

    @Override // androidx.compose.ui.draw.DrawModifier
    public final void IsEnabledMessage(ContentDrawScope contentDrawScope) {
        boolean zIsEnabledMessage;
        contentDrawScope.FlutterError();
        AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.IsEnabledMessage;
        ContentDrawScope contentDrawScope2 = contentDrawScope;
        if (Size.Messages_gKt(androidEdgeEffectOverscrollEffect.FlutterError)) {
            return;
        }
        Canvas canvasIsEnabledMessageCompanion = contentDrawScope2.getFlutterError().IsEnabledMessageCompanion();
        androidEdgeEffectOverscrollEffect.IsEnabledMessage = androidEdgeEffectOverscrollEffect.FlutterError();
        android.graphics.Canvas canvasColorUtilsCompanion = AndroidCanvas_androidKt.ColorUtilsCompanion(canvasIsEnabledMessageCompanion);
        if (EdgeEffectCompat.INSTANCE.FlutterError(androidEdgeEffectOverscrollEffect.ArtificialStackFrames) != 0.0f) {
            androidEdgeEffectOverscrollEffect.FlutterError(contentDrawScope2, androidEdgeEffectOverscrollEffect.ArtificialStackFrames, canvasColorUtilsCompanion);
            androidEdgeEffectOverscrollEffect.ArtificialStackFrames.finish();
        }
        if (androidEdgeEffectOverscrollEffect.ToggleMessageCompanion.isFinished()) {
            zIsEnabledMessage = false;
        } else {
            zIsEnabledMessage = androidEdgeEffectOverscrollEffect.IsEnabledMessage(contentDrawScope2, androidEdgeEffectOverscrollEffect.ToggleMessageCompanion, canvasColorUtilsCompanion);
            EdgeEffectCompat.INSTANCE.ColorUtils(androidEdgeEffectOverscrollEffect.ArtificialStackFrames, EdgeEffectCompat.INSTANCE.FlutterError(androidEdgeEffectOverscrollEffect.ToggleMessageCompanion), 0.0f);
        }
        if (EdgeEffectCompat.INSTANCE.FlutterError(androidEdgeEffectOverscrollEffect.ICustomTabsCallbackDefault) != 0.0f) {
            androidEdgeEffectOverscrollEffect.IsEnabledMessageCompanion(contentDrawScope2, androidEdgeEffectOverscrollEffect.ICustomTabsCallbackDefault, canvasColorUtilsCompanion);
            androidEdgeEffectOverscrollEffect.ICustomTabsCallbackDefault.finish();
        }
        if (!androidEdgeEffectOverscrollEffect._BOUNDARY.isFinished()) {
            zIsEnabledMessage = androidEdgeEffectOverscrollEffect.ColorUtilsCompanion(contentDrawScope2, androidEdgeEffectOverscrollEffect._BOUNDARY, canvasColorUtilsCompanion) || zIsEnabledMessage;
            EdgeEffectCompat.INSTANCE.ColorUtils(androidEdgeEffectOverscrollEffect.ICustomTabsCallbackDefault, EdgeEffectCompat.INSTANCE.FlutterError(androidEdgeEffectOverscrollEffect._BOUNDARY), 0.0f);
        }
        if (EdgeEffectCompat.INSTANCE.FlutterError(androidEdgeEffectOverscrollEffect.ICustomTabsCallback) != 0.0f) {
            androidEdgeEffectOverscrollEffect.IsEnabledMessage(contentDrawScope2, androidEdgeEffectOverscrollEffect.ICustomTabsCallback, canvasColorUtilsCompanion);
            androidEdgeEffectOverscrollEffect.ICustomTabsCallback.finish();
        }
        if (!androidEdgeEffectOverscrollEffect.CoroutineDebuggingKt.isFinished()) {
            zIsEnabledMessage = androidEdgeEffectOverscrollEffect.FlutterError(contentDrawScope2, androidEdgeEffectOverscrollEffect.CoroutineDebuggingKt, canvasColorUtilsCompanion) || zIsEnabledMessage;
            EdgeEffectCompat.INSTANCE.ColorUtils(androidEdgeEffectOverscrollEffect.ICustomTabsCallback, EdgeEffectCompat.INSTANCE.FlutterError(androidEdgeEffectOverscrollEffect.CoroutineDebuggingKt), 0.0f);
        }
        if (EdgeEffectCompat.INSTANCE.FlutterError(androidEdgeEffectOverscrollEffect.ColorUtilsCompanion) != 0.0f) {
            androidEdgeEffectOverscrollEffect.ColorUtilsCompanion(contentDrawScope2, androidEdgeEffectOverscrollEffect.ColorUtilsCompanion, canvasColorUtilsCompanion);
            androidEdgeEffectOverscrollEffect.ColorUtilsCompanion.finish();
        }
        if (!androidEdgeEffectOverscrollEffect.ColorUtils.isFinished()) {
            boolean z = androidEdgeEffectOverscrollEffect.IsEnabledMessageCompanion(contentDrawScope2, androidEdgeEffectOverscrollEffect.ColorUtils, canvasColorUtilsCompanion) || zIsEnabledMessage;
            EdgeEffectCompat.INSTANCE.ColorUtils(androidEdgeEffectOverscrollEffect.ColorUtilsCompanion, EdgeEffectCompat.INSTANCE.FlutterError(androidEdgeEffectOverscrollEffect.ColorUtils), 0.0f);
            zIsEnabledMessage = z;
        }
        if (zIsEnabledMessage && androidEdgeEffectOverscrollEffect.WakelockPlusApiCompanion && androidEdgeEffectOverscrollEffect.IsEnabledMessage == androidEdgeEffectOverscrollEffect.FlutterError()) {
            androidEdgeEffectOverscrollEffect.ColorUtilsCompanion(androidEdgeEffectOverscrollEffect.FlutterError() + 1);
        }
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (p0 instanceof DrawOverscrollModifier) {
            return Intrinsics.areEqual(this.IsEnabledMessage, ((DrawOverscrollModifier) p0).IsEnabledMessage);
        }
        return false;
    }

    public final int hashCode() {
        return this.IsEnabledMessage.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DrawOverscrollModifier(overscrollEffect=");
        sb.append(this.IsEnabledMessage);
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Modifier FlutterError(Modifier modifier) {
        return Modifier.CC.FlutterError(this, modifier);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ Object ColorUtils(Object obj, Function2 function2) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, obj, function2);
    }

    @Override // androidx.compose.ui.Modifier
    public final /* synthetic */ boolean IsEnabledMessageCompanion(Function1 function1) {
        return Modifier.Element.CC.IsEnabledMessageCompanion(this, function1);
    }
}
