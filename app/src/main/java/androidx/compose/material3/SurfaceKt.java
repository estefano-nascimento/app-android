package androidx.compose.material3;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.selection.ToggleableKt;
import androidx.compose.material.ripple.RippleKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.SkippableUpdater;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u008f\u0001\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001am\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0097\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\f2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u009d\u0001\u0010\u0005\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\f2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060#2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00022\b\b\u0002\u0010\u0013\u001a\u00020\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\u0011\u0010\u0018\u001a\r\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0002\b\u0019H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010$\u001a\"\u0010%\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u0002H\u0003ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a8\u0010)\u001a\u00020\n*\u00020\n2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0013\u001a\u00020+H\u0003ø\u0001\u0000¢\u0006\u0004\b,\u0010-\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006."}, d2 = {"LocalAbsoluteTonalElevation", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/ui/unit/Dp;", "getLocalAbsoluteTonalElevation", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "Surface", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "", "shape", "Landroidx/compose/ui/graphics/Shape;", TtmlNode.ATTR_TTS_COLOR, "Landroidx/compose/ui/graphics/Color;", "contentColor", "tonalElevation", "shadowElevation", "border", "Landroidx/compose/foundation/BorderStroke;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "content", "Landroidx/compose/runtime/Composable;", "Surface-o_FOJdg", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "Surface-T9BRK9s", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "selected", "Surface-d85dljk", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "checked", "onCheckedChange", "Lkotlin/Function1;", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/Shape;JJFFLandroidx/compose/foundation/BorderStroke;Landroidx/compose/foundation/interaction/MutableInteractionSource;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "surfaceColorAtElevation", "elevation", "surfaceColorAtElevation-CLU3JFs", "(JFLandroidx/compose/runtime/Composer;I)J", "surface", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "", "surface-XO-JAsU", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/Shape;JLandroidx/compose/foundation/BorderStroke;F)Landroidx/compose/ui/Modifier;", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SurfaceKt {
    private static final ProvidableCompositionLocal<Dp> IsEnabledMessageCompanion = CompositionLocalKt.ColorUtils(new Function0<Dp>() { // from class: androidx.compose.material3.SurfaceKt$LocalAbsoluteTonalElevation$1
        @Override // kotlin.jvm.functions.Function0
        public final /* synthetic */ Dp invoke() {
            return Dp.IsEnabledMessageCompanion(ColorUtils());
        }

        public final float ColorUtils() {
            return Dp.FlutterError(0.0f);
        }
    });

    public static final /* synthetic */ long ColorUtilsCompanion(long j, float f, Composer composer) {
        composer.IsEnabledMessage(-2079918090);
        MaterialTheme materialTheme = MaterialTheme.INSTANCE;
        long jColorUtils = ColorSchemeKt.ColorUtils(MaterialTheme.FlutterError(composer), j, f, composer);
        composer.Messages_gKt();
        return jColorUtils;
    }

    public static final void ColorUtils(Modifier modifier, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i, int i2) {
        long write;
        composer.IsEnabledMessage(-513881741);
        Modifier.Companion companion = (i2 & 1) != 0 ? Modifier.INSTANCE : modifier;
        Shape shapeColorUtilsCompanion = (i2 & 2) != 0 ? RectangleShapeKt.ColorUtilsCompanion() : shape;
        if ((i2 & 4) != 0) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            write = MaterialTheme.FlutterError(composer).getWrite();
        } else {
            write = j;
        }
        long jFlutterError = (i2 & 8) != 0 ? ColorSchemeKt.FlutterError(write, composer) : j2;
        float fFlutterError = (i2 & 16) != 0 ? Dp.FlutterError(0.0f) : f;
        float fFlutterError2 = (i2 & 32) != 0 ? Dp.FlutterError(0.0f) : f2;
        BorderStroke borderStroke2 = (i2 & 64) != 0 ? null : borderStroke;
        ProvidableCompositionLocal<Dp> providableCompositionLocal = IsEnabledMessageCompanion;
        final float fFlutterError3 = Dp.FlutterError(((Dp) composer.IsEnabledMessage((CompositionLocal) providableCompositionLocal)).FlutterError + fFlutterError);
        final Modifier modifier2 = companion;
        final Shape shape2 = shapeColorUtilsCompanion;
        final long j3 = write;
        final BorderStroke borderStroke3 = borderStroke2;
        final float f3 = fFlutterError2;
        CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(jFlutterError), true), new ProvidedValue(providableCompositionLocal, Dp.IsEnabledMessageCompanion(fFlutterError3), true)}, ComposableLambdaKt.ColorUtilsCompanion(composer, -70914509, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$1
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                IsEnabledMessageCompanion(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessageCompanion(Composer composer2, int i3) {
                if ((i3 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    Modifier modifierColorUtils = SuspendingPointerInputFilterKt.ColorUtils(SemanticsModifierKt.IsEnabledMessage(SurfaceKt.ColorUtilsCompanion(modifier2, shape2, SurfaceKt.ColorUtilsCompanion(j3, fFlutterError3, composer2), borderStroke3, ((Density) composer2.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage())).IsEnabledMessageCompanion(f3)), false, new Function1<SemanticsPropertyReceiver, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$1.2
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            IsEnabledMessageCompanion(semanticsPropertyReceiver);
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessageCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
                            SemanticsPropertiesKt.Messages_gKt(semanticsPropertyReceiver);
                        }
                    }), Unit.INSTANCE, new AnonymousClass3(null));
                    Function2<Composer, Integer, Unit> function22 = function2;
                    composer2.IsEnabledMessage(733328855);
                    Alignment.Companion companion2 = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), true, composer2);
                    composer2.IsEnabledMessage(-1323940314);
                    int iFlutterError = ComposablesKt.FlutterError(composer2);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierColorUtils);
                    if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer2.ICustomTabsServiceStubProxy();
                    if (composer2.getICustomTabsCallbackStub()) {
                        composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                    } else {
                        composer2.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils = Updater.ColorUtils(composer2);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                    ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                    ComposeUiNode.Companion companion6 = ComposeUiNode.IsEnabledMessage;
                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                    if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                        composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                        composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                    }
                    function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                    composer2.IsEnabledMessage(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    function22.invoke(composer2, 0);
                    composer2.Messages_gKt();
                    composer2.ToggleMessageCompanion();
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                    return;
                }
                composer2.ICustomTabsCallbackStub();
            }

            /* JADX INFO: renamed from: androidx.compose.material3.SurfaceKt$Surface$1$3, reason: invalid class name */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Surface.kt", FlutterError = "androidx.compose.material3.SurfaceKt$Surface$1$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
            static final class AnonymousClass3 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
                int IsEnabledMessage;

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.IsEnabledMessage != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass3) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass3(continuation);
                }

                AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }
        }), composer, 48);
        composer.Messages_gKt();
    }

    public static final void FlutterError(final Function0<Unit> function0, Modifier modifier, boolean z, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i, int i2) {
        final long write;
        MutableInteractionSource mutableInteractionSource2;
        composer.IsEnabledMessage(-789752804);
        final Modifier modifier2 = (i2 & 2) != 0 ? Modifier.INSTANCE : modifier;
        final boolean z2 = (i2 & 4) != 0 ? true : z;
        final Shape shapeColorUtilsCompanion = (i2 & 8) != 0 ? RectangleShapeKt.ColorUtilsCompanion() : shape;
        if ((i2 & 16) != 0) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            write = MaterialTheme.FlutterError(composer).getWrite();
        } else {
            write = j;
        }
        long jFlutterError = (i2 & 32) != 0 ? ColorSchemeKt.FlutterError(write, composer) : j2;
        float fFlutterError = (i2 & 64) != 0 ? Dp.FlutterError(0.0f) : f;
        final float fFlutterError2 = (i2 & 128) != 0 ? Dp.FlutterError(0.0f) : f2;
        BorderStroke borderStroke2 = (i2 & 256) != 0 ? null : borderStroke;
        if ((i2 & 512) != 0) {
            composer.IsEnabledMessage(-746940902);
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
                composer.FlutterError(objICustomTabsCallback_Parcel);
            }
            mutableInteractionSource2 = (MutableInteractionSource) objICustomTabsCallback_Parcel;
            composer.Messages_gKt();
        } else {
            mutableInteractionSource2 = mutableInteractionSource;
        }
        ProvidableCompositionLocal<Dp> providableCompositionLocal = IsEnabledMessageCompanion;
        final float fFlutterError3 = Dp.FlutterError(((Dp) composer.IsEnabledMessage((CompositionLocal) providableCompositionLocal)).FlutterError + fFlutterError);
        final BorderStroke borderStroke3 = borderStroke2;
        final MutableInteractionSource mutableInteractionSource3 = mutableInteractionSource2;
        CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(jFlutterError), true), new ProvidedValue(providableCompositionLocal, Dp.IsEnabledMessageCompanion(fFlutterError3), true)}, ComposableLambdaKt.ColorUtilsCompanion(composer, 1279702876, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$3
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                ColorUtils(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtils(Composer composer2, int i3) {
                if ((i3 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    Modifier modifierIsEnabledMessage = ClickableKt.IsEnabledMessage(SurfaceKt.ColorUtilsCompanion(InteractiveComponentSizeKt.IsEnabledMessageCompanion(modifier2), shapeColorUtilsCompanion, SurfaceKt.ColorUtilsCompanion(write, fFlutterError3, composer2), borderStroke3, ((Density) composer2.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage())).IsEnabledMessageCompanion(fFlutterError2)), mutableInteractionSource3, RippleKt.IsEnabledMessageCompanion(false, 0.0f, 0L, composer2, 0, 7), z2, null, function0, 24);
                    Function2<Composer, Integer, Unit> function22 = function2;
                    composer2.IsEnabledMessage(733328855);
                    Alignment.Companion companion = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), true, composer2);
                    composer2.IsEnabledMessage(-1323940314);
                    int iFlutterError = ComposablesKt.FlutterError(composer2);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierIsEnabledMessage);
                    if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer2.ICustomTabsServiceStubProxy();
                    if (composer2.getICustomTabsCallbackStub()) {
                        composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                    } else {
                        composer2.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils = Updater.ColorUtils(composer2);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                    ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                    ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                    if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                        composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                        composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                    }
                    function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                    composer2.IsEnabledMessage(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    function22.invoke(composer2, 0);
                    composer2.Messages_gKt();
                    composer2.ToggleMessageCompanion();
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                    return;
                }
                composer2.ICustomTabsCallbackStub();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }
        }), composer, 48);
        composer.Messages_gKt();
    }

    public static final void FlutterError(final boolean z, final Function0<Unit> function0, Modifier modifier, boolean z2, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i, int i2) {
        final long write;
        final MutableInteractionSource mutableInteractionSource2;
        composer.IsEnabledMessage(540296512);
        final Modifier modifier2 = (i2 & 4) != 0 ? Modifier.INSTANCE : modifier;
        final boolean z3 = (i2 & 8) != 0 ? true : z2;
        final Shape shapeColorUtilsCompanion = (i2 & 16) != 0 ? RectangleShapeKt.ColorUtilsCompanion() : shape;
        if ((i2 & 32) != 0) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            write = MaterialTheme.FlutterError(composer).getWrite();
        } else {
            write = j;
        }
        long jFlutterError = (i2 & 64) != 0 ? ColorSchemeKt.FlutterError(write, composer) : j2;
        float fFlutterError = (i2 & 128) != 0 ? Dp.FlutterError(0.0f) : f;
        final float fFlutterError2 = (i2 & 256) != 0 ? Dp.FlutterError(0.0f) : f2;
        BorderStroke borderStroke2 = (i2 & 512) != 0 ? null : borderStroke;
        if ((i2 & 1024) != 0) {
            composer.IsEnabledMessage(-746935250);
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
                composer.FlutterError(objICustomTabsCallback_Parcel);
            }
            composer.Messages_gKt();
            mutableInteractionSource2 = (MutableInteractionSource) objICustomTabsCallback_Parcel;
        } else {
            mutableInteractionSource2 = mutableInteractionSource;
        }
        ProvidableCompositionLocal<Dp> providableCompositionLocal = IsEnabledMessageCompanion;
        final float fFlutterError3 = Dp.FlutterError(((Dp) composer.IsEnabledMessage((CompositionLocal) providableCompositionLocal)).FlutterError + fFlutterError);
        final BorderStroke borderStroke3 = borderStroke2;
        CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(jFlutterError), true), new ProvidedValue(providableCompositionLocal, Dp.IsEnabledMessageCompanion(fFlutterError3), true)}, ComposableLambdaKt.ColorUtilsCompanion(composer, -1164547968, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$5
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                ColorUtils(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtils(Composer composer2, int i3) {
                if ((i3 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    Modifier modifierFlutterError = SelectableKt.FlutterError(SurfaceKt.ColorUtilsCompanion(InteractiveComponentSizeKt.IsEnabledMessageCompanion(modifier2), shapeColorUtilsCompanion, SurfaceKt.ColorUtilsCompanion(write, fFlutterError3, composer2), borderStroke3, ((Density) composer2.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage())).IsEnabledMessageCompanion(fFlutterError2)), z, mutableInteractionSource2, RippleKt.IsEnabledMessageCompanion(false, 0.0f, 0L, composer2, 0, 7), z3, null, function0);
                    Function2<Composer, Integer, Unit> function22 = function2;
                    composer2.IsEnabledMessage(733328855);
                    Alignment.Companion companion = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), true, composer2);
                    composer2.IsEnabledMessage(-1323940314);
                    int iFlutterError = ComposablesKt.FlutterError(composer2);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError);
                    if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer2.ICustomTabsServiceStubProxy();
                    if (composer2.getICustomTabsCallbackStub()) {
                        composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                    } else {
                        composer2.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils = Updater.ColorUtils(composer2);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                    ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                    ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                    if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                        composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                        composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                    }
                    function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                    composer2.IsEnabledMessage(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    function22.invoke(composer2, 0);
                    composer2.Messages_gKt();
                    composer2.ToggleMessageCompanion();
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                    return;
                }
                composer2.ICustomTabsCallbackStub();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }
        }), composer, 48);
        composer.Messages_gKt();
    }

    public static final void ColorUtils(final boolean z, final Function1<? super Boolean, Unit> function1, Modifier modifier, boolean z2, Shape shape, long j, long j2, float f, float f2, BorderStroke borderStroke, MutableInteractionSource mutableInteractionSource, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, int i, int i2) {
        final long write;
        final MutableInteractionSource mutableInteractionSource2;
        composer.IsEnabledMessage(-1877401889);
        final Modifier modifier2 = (i2 & 4) != 0 ? Modifier.INSTANCE : modifier;
        final boolean z3 = (i2 & 8) != 0 ? true : z2;
        final Shape shapeColorUtilsCompanion = (i2 & 16) != 0 ? RectangleShapeKt.ColorUtilsCompanion() : shape;
        if ((i2 & 32) != 0) {
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            write = MaterialTheme.FlutterError(composer).getWrite();
        } else {
            write = j;
        }
        long jFlutterError = (i2 & 64) != 0 ? ColorSchemeKt.FlutterError(write, composer) : j2;
        float fFlutterError = (i2 & 128) != 0 ? Dp.FlutterError(0.0f) : f;
        final float fFlutterError2 = (i2 & 256) != 0 ? Dp.FlutterError(0.0f) : f2;
        BorderStroke borderStroke2 = (i2 & 512) != 0 ? null : borderStroke;
        if ((i2 & 1024) != 0) {
            composer.IsEnabledMessage(-746929488);
            Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
            if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                objICustomTabsCallback_Parcel = InteractionSourceKt.FlutterError();
                composer.FlutterError(objICustomTabsCallback_Parcel);
            }
            composer.Messages_gKt();
            mutableInteractionSource2 = (MutableInteractionSource) objICustomTabsCallback_Parcel;
        } else {
            mutableInteractionSource2 = mutableInteractionSource;
        }
        ProvidableCompositionLocal<Dp> providableCompositionLocal = IsEnabledMessageCompanion;
        final float fFlutterError3 = Dp.FlutterError(((Dp) composer.IsEnabledMessage((CompositionLocal) providableCompositionLocal)).FlutterError + fFlutterError);
        final BorderStroke borderStroke3 = borderStroke2;
        CompositionLocalKt.IsEnabledMessageCompanion((ProvidedValue<?>[]) new ProvidedValue[]{new ProvidedValue(ContentColorKt.ColorUtils(), Color.ColorUtilsCompanion(jFlutterError), true), new ProvidedValue(providableCompositionLocal, Dp.IsEnabledMessageCompanion(fFlutterError3), true)}, ComposableLambdaKt.ColorUtilsCompanion(composer, 712720927, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.SurfaceKt$Surface$7
            @Override // kotlin.jvm.functions.Function2
            public final /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                ColorUtilsCompanion(composer2, num.intValue());
                return Unit.INSTANCE;
            }

            public final void ColorUtilsCompanion(Composer composer2, int i3) {
                if ((i3 & 3) != 2 || !composer2.ICustomTabsServiceDefault()) {
                    Modifier modifierFlutterError = ToggleableKt.FlutterError(SurfaceKt.ColorUtilsCompanion(InteractiveComponentSizeKt.IsEnabledMessageCompanion(modifier2), shapeColorUtilsCompanion, SurfaceKt.ColorUtilsCompanion(write, fFlutterError3, composer2), borderStroke3, ((Density) composer2.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage())).IsEnabledMessageCompanion(fFlutterError2)), z, mutableInteractionSource2, RippleKt.IsEnabledMessageCompanion(false, 0.0f, 0L, composer2, 0, 7), z3, null, function1);
                    Function2<Composer, Integer, Unit> function22 = function2;
                    composer2.IsEnabledMessage(733328855);
                    Alignment.Companion companion = Alignment.INSTANCE;
                    MeasurePolicy measurePolicyColorUtilsCompanion = BoxKt.ColorUtilsCompanion(Alignment.Companion.WakelockPlusApiCompanionExternalSyntheticLambda0(), true, composer2);
                    composer2.IsEnabledMessage(-1323940314);
                    int iFlutterError = ComposablesKt.FlutterError(composer2);
                    CompositionLocalMap compositionLocalMapCoroutineDebuggingKt = composer2.CoroutineDebuggingKt();
                    ComposeUiNode.Companion companion2 = ComposeUiNode.IsEnabledMessage;
                    Function0<ComposeUiNode> function0IsEnabledMessageCompanion = ComposeUiNode.Companion.IsEnabledMessageCompanion();
                    Function3<SkippableUpdater<ComposeUiNode>, Composer, Integer, Unit> function3ColorUtils = LayoutKt.ColorUtils(modifierFlutterError);
                    if (!(composer2.WakelockPlusApiCompanionExternalSyntheticLambda0() instanceof Applier)) {
                        ComposablesKt.IsEnabledMessageCompanion();
                    }
                    composer2.ICustomTabsServiceStubProxy();
                    if (composer2.getICustomTabsCallbackStub()) {
                        composer2.IsEnabledMessage((Function0) function0IsEnabledMessageCompanion);
                    } else {
                        composer2.IEngagementSignalsCallback();
                    }
                    Composer composerColorUtils = Updater.ColorUtils(composer2);
                    ComposeUiNode.Companion companion3 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, measurePolicyColorUtilsCompanion, ComposeUiNode.Companion.ColorUtilsCompanion());
                    ComposeUiNode.Companion companion4 = ComposeUiNode.IsEnabledMessage;
                    Updater.ColorUtilsCompanion(composerColorUtils, compositionLocalMapCoroutineDebuggingKt, ComposeUiNode.Companion.ToggleMessageCompanion());
                    ComposeUiNode.Companion companion5 = ComposeUiNode.IsEnabledMessage;
                    Function2<ComposeUiNode, Integer, Unit> function2FlutterError = ComposeUiNode.Companion.FlutterError();
                    if (composerColorUtils.getICustomTabsCallbackStub() || !Intrinsics.areEqual(composerColorUtils.ICustomTabsCallback_Parcel(), Integer.valueOf(iFlutterError))) {
                        composerColorUtils.FlutterError(Integer.valueOf(iFlutterError));
                        composerColorUtils.ColorUtilsCompanion(Integer.valueOf(iFlutterError), function2FlutterError);
                    }
                    function3ColorUtils.invoke(SkippableUpdater.FlutterError(SkippableUpdater.ColorUtilsCompanion(composer2)), composer2, 0);
                    composer2.IsEnabledMessage(2058660585);
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    function22.invoke(composer2, 0);
                    composer2.Messages_gKt();
                    composer2.ToggleMessageCompanion();
                    composer2.Messages_gKt();
                    composer2.Messages_gKt();
                    return;
                }
                composer2.ICustomTabsCallbackStub();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }
        }), composer, 48);
        composer.Messages_gKt();
    }

    public static final /* synthetic */ Modifier ColorUtilsCompanion(Modifier modifier, Shape shape, long j, BorderStroke borderStroke, float f) {
        Shape shape2;
        Modifier.Companion companionColorUtilsCompanion;
        Modifier modifierFlutterError = GraphicsLayerModifierKt.FlutterError(modifier, 0.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 0L, shape, false, 0L, 0L, 0, 124895);
        if (borderStroke != null) {
            shape2 = shape;
            companionColorUtilsCompanion = BorderKt.ColorUtilsCompanion(Modifier.INSTANCE, borderStroke, shape2);
        } else {
            shape2 = shape;
            companionColorUtilsCompanion = Modifier.INSTANCE;
        }
        return ClipKt.IsEnabledMessage(BackgroundKt.IsEnabledMessage(modifierFlutterError.FlutterError(companionColorUtilsCompanion), j, shape2), shape2);
    }

    public static final ProvidableCompositionLocal<Dp> IsEnabledMessage() {
        return IsEnabledMessageCompanion;
    }
}
