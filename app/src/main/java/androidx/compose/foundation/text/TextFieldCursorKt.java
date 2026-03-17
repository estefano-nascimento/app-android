package androidx.compose.foundation.text;

import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.animation.core.KeyframesSpec;
import androidx.compose.animation.core.RepeatMode;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.ComposedModifier;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.unit.Dp;
import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a;\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0012\u001a\u00020\r8\u0001X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/TextFieldState;", "p0", "Landroidx/compose/ui/text/input/TextFieldValue;", "p1", "Landroidx/compose/ui/text/input/OffsetMapping;", "p2", "Landroidx/compose/ui/graphics/Brush;", "p3", "", "p4", "ColorUtils", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/TextFieldState;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/OffsetMapping;Landroidx/compose/ui/graphics/Brush;Z)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/unit/Dp;", "ColorUtilsCompanion", CoreConstants.Wrapper.Type.FLUTTER, "IsEnabledMessageCompanion", "()F", "FlutterError", "Landroidx/compose/animation/core/AnimationSpec;", "", "IsEnabledMessage", "Landroidx/compose/animation/core/AnimationSpec;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldCursorKt {
    private static final AnimationSpec<Float> IsEnabledMessage = AnimationSpecKt.ColorUtilsCompanion(AnimationSpecKt.ColorUtilsCompanion(new Function1<KeyframesSpec.KeyframesSpecConfig<Float>, Unit>() { // from class: androidx.compose.foundation.text.TextFieldCursorKt$cursorAnimationSpec$1
        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
            ColorUtils(keyframesSpecConfig);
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
        public final void ColorUtils(KeyframesSpec.KeyframesSpecConfig<Float> keyframesSpecConfig) {
            keyframesSpecConfig.ColorUtils = 1000;
            Float fValueOf = Float.valueOf(1.0f);
            keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(0, keyframesSpecConfig.FlutterError(fValueOf));
            keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(499, keyframesSpecConfig.FlutterError(fValueOf));
            Float fValueOf2 = Float.valueOf(0.0f);
            keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(500, keyframesSpecConfig.FlutterError(fValueOf2));
            keyframesSpecConfig.ColorUtilsCompanion.ColorUtils(999, keyframesSpecConfig.FlutterError(fValueOf2));
        }
    }), (RepeatMode) null, 0, 6);
    private static final float ColorUtilsCompanion = Dp.FlutterError(2.0f);

    public static final Modifier ColorUtils(Modifier modifier, final TextFieldState textFieldState, final TextFieldValue textFieldValue, final OffsetMapping offsetMapping, final Brush brush, boolean z) {
        return z ? modifier.FlutterError(new ComposedModifier(InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.TextFieldCursorKt$cursor$1
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return ColorUtils(modifier2, composer, num.intValue());
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final androidx.compose.ui.Modifier ColorUtils(androidx.compose.ui.Modifier r7, androidx.compose.runtime.Composer r8, int r9) {
                /*
                    r6 = this;
                    r9 = 1634330012(0x6169e59c, float:2.6966478E20)
                    r8.IsEnabledMessage(r9)
                    r9 = -492369756(0xffffffffe2a708a4, float:-1.5406144E21)
                    r8.IsEnabledMessage(r9)
                    java.lang.Object r9 = r8.ICustomTabsCallback_Parcel()
                    java.lang.Object r0 = androidx.compose.runtime.Composer.Companion.ColorUtils
                    if (r9 != r0) goto L1d
                    r9 = 1065353216(0x3f800000, float:1.0)
                    androidx.compose.animation.core.Animatable r9 = androidx.compose.animation.core.AnimatableKt.FlutterError(r9)
                    r8.FlutterError(r9)
                L1d:
                    r8.Messages_gKt()
                    r1 = r9
                    androidx.compose.animation.core.Animatable r1 = (androidx.compose.animation.core.Animatable) r1
                    androidx.compose.ui.graphics.Brush r9 = r1
                    boolean r0 = r9 instanceof androidx.compose.ui.graphics.SolidColor
                    if (r0 == 0) goto L3b
                    androidx.compose.ui.graphics.SolidColor r9 = (androidx.compose.ui.graphics.SolidColor) r9
                    long r2 = r9.getIsEnabledMessage()
                    androidx.compose.ui.graphics.Color$Companion r9 = androidx.compose.ui.graphics.Color.INSTANCE
                    long r4 = androidx.compose.ui.graphics.Color.Companion.FlutterError()
                    int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r9 != 0) goto L3b
                    r9 = 0
                    goto L3c
                L3b:
                    r9 = 1
                L3c:
                    androidx.compose.foundation.text.TextFieldState r0 = r2
                    boolean r0 = r0.ColorUtilsCompanion()
                    if (r0 == 0) goto L82
                    androidx.compose.ui.text.input.TextFieldValue r0 = r3
                    long r2 = r0.getIsEnabledMessage()
                    boolean r0 = androidx.compose.ui.text.TextRange.ColorUtils(r2)
                    if (r0 == 0) goto L82
                    if (r9 == 0) goto L82
                    androidx.compose.ui.text.input.TextFieldValue r9 = r3
                    androidx.compose.ui.text.AnnotatedString r9 = r9.getColorUtilsCompanion()
                    androidx.compose.ui.text.input.TextFieldValue r0 = r3
                    long r2 = r0.getIsEnabledMessage()
                    androidx.compose.ui.text.TextRange r0 = androidx.compose.ui.text.TextRange.ColorUtilsCompanion(r2)
                    androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1 r2 = new androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1
                    r3 = 0
                    r2.<init>(r1, r3)
                    kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
                    androidx.compose.runtime.EffectsKt.IsEnabledMessageCompanion(r9, r0, r2, r8)
                    androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$2 r9 = new androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$2
                    androidx.compose.ui.text.input.OffsetMapping r2 = r4
                    androidx.compose.ui.text.input.TextFieldValue r3 = r3
                    androidx.compose.foundation.text.TextFieldState r4 = r2
                    androidx.compose.ui.graphics.Brush r5 = r1
                    r0 = r9
                    r0.<init>()
                    kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
                    androidx.compose.ui.Modifier r7 = androidx.compose.ui.draw.DrawModifierKt.FlutterError(r7, r9)
                    goto L86
                L82:
                    androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.INSTANCE
                    androidx.compose.ui.Modifier r7 = (androidx.compose.ui.Modifier) r7
                L86:
                    r8.Messages_gKt()
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldCursorKt$cursor$1.ColorUtils(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):androidx.compose.ui.Modifier");
            }

            /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldCursor.kt", FlutterError = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {51}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int ColorUtilsCompanion;
                final /* synthetic */ Animatable<Float, AnimationVector1D> IsEnabledMessage;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.ColorUtilsCompanion;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.ColorUtilsCompanion = 1;
                        if (BuildersKt.IsEnabledMessageCompanion(FixedMotionDurationScale.INSTANCE, new C00281(this.IsEnabledMessage, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1, reason: invalid class name and collision with other inner class name */
                @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "TextFieldCursor.kt", FlutterError = "androidx.compose.foundation.text.TextFieldCursorKt$cursor$1$1$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {53, 55}, ToggleMessage = {}, ToggleMessageCompanion = {})
                static final class C00281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    int ColorUtils;
                    final /* synthetic */ Animatable<Float, AnimationVector1D> IsEnabledMessage;

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.ColorUtils;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            this.ColorUtils = 1;
                            if (this.IsEnabledMessage.ColorUtils(Boxing.boxFloat(1.0f), this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this.ColorUtils = 2;
                        if (Animatable.FlutterError(this.IsEnabledMessage, Boxing.boxFloat(0.0f), TextFieldCursorKt.IsEnabledMessage, null, null, this, 12) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((C00281) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C00281(this.IsEnabledMessage, continuation);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C00281(Animatable<Float, AnimationVector1D> animatable, Continuation<? super C00281> continuation) {
                        super(2, continuation);
                        this.IsEnabledMessage = animatable;
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.IsEnabledMessage, continuation);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(Animatable<Float, AnimationVector1D> animatable, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.IsEnabledMessage = animatable;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        })) : modifier;
    }

    public static final float IsEnabledMessageCompanion() {
        return ColorUtilsCompanion;
    }
}
