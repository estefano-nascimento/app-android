package androidx.compose.foundation.text2.input.internal;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\"\u0014\u0010\u0001\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/unit/Dp;", "IsEnabledMessage", CoreConstants.Wrapper.Type.FLUTTER, "Landroidx/compose/animation/core/AnimationSpec;", "", "ColorUtils", "Landroidx/compose/animation/core/AnimationSpec;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldCoreModifierKt {
    private static final AnimationSpec<Float> ColorUtils = AnimationSpecKt.ColorUtilsCompanion(AnimationSpecKt.ColorUtilsCompanion(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierKt$cursorAnimationSpec$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
            IsEnabledMessage(keyframesSpecConfig);
            return Unit.INSTANCE;
        }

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
        public final void IsEnabledMessage(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
            keyframesSpecConfig.ColorUtils = 1000;
            Float fValueOf = Float.valueOf(1.0f);
            keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(0, keyframesSpecConfig.FlutterError(fValueOf));
            keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(499, keyframesSpecConfig.FlutterError(fValueOf));
            Float fValueOf2 = Float.valueOf(0.0f);
            keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(500, keyframesSpecConfig.FlutterError(fValueOf2));
            keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(999, keyframesSpecConfig.FlutterError(fValueOf2));
        }
    }), (RepeatMode) null, 0, 6);
    private static final float IsEnabledMessage = Dp.FlutterError(2.0f);

    /* JADX WARN: Removed duplicated region for block: B:5:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ androidx.compose.ui.geometry.Rect IsEnabledMessage(androidx.compose.ui.unit.Density r6, int r7, androidx.compose.ui.text.TextLayoutResult r8, boolean r9, int r10) {
        /*
            if (r8 == 0) goto L22
            kotlin.ranges.IntRange r0 = new kotlin.ranges.IntRange
            androidx.compose.ui.text.TextLayoutInput r1 = r8.getIsEnabledMessageCompanion()
            androidx.compose.ui.text.AnnotatedString r1 = r1.getWakelockPlusApiCodec()
            int r1 = r1.length()
            r2 = 0
            r0.<init>(r2, r1)
            kotlin.ranges.ClosedRange r0 = (kotlin.ranges.ClosedRange) r0
            int r7 = kotlin.ranges.RangesKt.coerceIn(r7, r0)
            androidx.compose.ui.text.MultiParagraph r8 = r8.FlutterError
            androidx.compose.ui.geometry.Rect r7 = r8.IsEnabledMessageCompanion(r7)
            if (r7 != 0) goto L28
        L22:
            androidx.compose.ui.geometry.Rect$Companion r7 = androidx.compose.ui.geometry.Rect.INSTANCE
            androidx.compose.ui.geometry.Rect r7 = androidx.compose.ui.geometry.Rect.Companion.ColorUtilsCompanion()
        L28:
            r0 = r7
            float r7 = androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierKt.IsEnabledMessage
            int r6 = r6.ColorUtils(r7)
            if (r9 == 0) goto L3a
            float r7 = (float) r10
            float r8 = r0.getColorUtils()
            float r7 = r7 - r8
            float r8 = (float) r6
            float r7 = r7 - r8
            goto L3e
        L3a:
            float r7 = r0.getColorUtils()
        L3e:
            r1 = r7
            if (r9 == 0) goto L49
            float r6 = (float) r10
            float r7 = r0.getColorUtils()
            float r6 = r6 - r7
            r3 = r6
            goto L50
        L49:
            float r7 = r0.getColorUtils()
            float r6 = (float) r6
            float r7 = r7 + r6
            r3 = r7
        L50:
            r2 = 0
            r4 = 0
            r5 = 10
            androidx.compose.ui.geometry.Rect r6 = androidx.compose.ui.geometry.Rect.IsEnabledMessageCompanion(r0, r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text2.input.internal.TextFieldCoreModifierKt.IsEnabledMessage(androidx.compose.ui.unit.Density, int, androidx.compose.ui.text.TextLayoutResult, boolean, int):androidx.compose.ui.geometry.Rect");
    }

    public static final /* synthetic */ boolean ColorUtilsCompanion(Brush brush) {
        if (brush instanceof SolidColor) {
            long isEnabledMessage = ((SolidColor) brush).getIsEnabledMessage();
            Color.Companion companion = Color.INSTANCE;
            if (isEnabledMessage == Color.Companion.FlutterError()) {
                return false;
            }
        }
        return true;
    }

    public static final /* synthetic */ float ColorUtilsCompanion(float f) {
        double dFloor;
        if (Float.isNaN(f) || Float.isInfinite(f)) {
            return f;
        }
        if (f > 0.0f) {
            dFloor = Math.ceil(f);
        } else {
            dFloor = Math.floor(f);
        }
        return (float) dFloor;
    }
}
