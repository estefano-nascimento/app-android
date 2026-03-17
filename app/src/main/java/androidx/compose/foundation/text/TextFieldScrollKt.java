package androidx.compose.foundation.text;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableState;
import androidx.compose.foundation.gestures.ScrollableStateKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.platform.InspectorInfo;
import androidx.compose.ui.platform.ValueElement;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u001a;\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\rH\u0000¢\u0006\u0004\b\n\u0010\u000e"}, d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/text/TextFieldScrollerPosition;", "p0", "Landroidx/compose/ui/text/input/TextFieldValue;", "p1", "Landroidx/compose/ui/text/input/VisualTransformation;", "p2", "Lkotlin/Function0;", "Landroidx/compose/foundation/text/TextLayoutResultProxy;", "p3", "ColorUtils", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/TextFieldScrollerPosition;Landroidx/compose/ui/text/input/TextFieldValue;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/text/TextFieldScrollerPosition;Landroidx/compose/foundation/interaction/MutableInteractionSource;Z)Landroidx/compose/ui/Modifier;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class TextFieldScrollKt {
    public static final Modifier ColorUtils(Modifier modifier, TextFieldScrollerPosition textFieldScrollerPosition, TextFieldValue textFieldValue, VisualTransformation visualTransformation, Function0<TextLayoutResultProxy> function0) {
        int iIsEnabledMessage;
        VerticalScrollLayoutModifier verticalScrollLayoutModifier;
        Orientation orientationIsEnabledMessage = textFieldScrollerPosition.IsEnabledMessage();
        long isEnabledMessage = textFieldValue.getIsEnabledMessage();
        if (TextRange.Messages_gKt(isEnabledMessage) != TextRange.Messages_gKt(textFieldScrollerPosition.IsEnabledMessageCompanion)) {
            iIsEnabledMessage = TextRange.Messages_gKt(isEnabledMessage);
        } else {
            iIsEnabledMessage = TextRange.IsEnabledMessage(isEnabledMessage) != TextRange.IsEnabledMessage(textFieldScrollerPosition.IsEnabledMessageCompanion) ? TextRange.IsEnabledMessage(isEnabledMessage) : TextRange.ToggleMessageCompanion(isEnabledMessage);
        }
        textFieldScrollerPosition.IsEnabledMessageCompanion = textFieldValue.getIsEnabledMessage();
        TransformedText transformedTextFlutterError = ValidatingOffsetMappingKt.FlutterError(visualTransformation, textFieldValue.getColorUtilsCompanion());
        int i = WhenMappings.$EnumSwitchMapping$0[orientationIsEnabledMessage.ordinal()];
        if (i == 1) {
            verticalScrollLayoutModifier = new VerticalScrollLayoutModifier(textFieldScrollerPosition, iIsEnabledMessage, transformedTextFlutterError, function0);
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            verticalScrollLayoutModifier = new HorizontalScrollLayoutModifier(textFieldScrollerPosition, iIsEnabledMessage, transformedTextFlutterError, function0);
        }
        return ClipKt.IsEnabledMessageCompanion(modifier).FlutterError(verticalScrollLayoutModifier);
    }

    public static final Modifier ColorUtils(Modifier modifier, final TextFieldScrollerPosition textFieldScrollerPosition, final MutableInteractionSource mutableInteractionSource, final boolean z) {
        return ComposedModifierKt.ColorUtilsCompanion(modifier, InspectableValueKt.ColorUtils() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$$inlined$debugInspectorInfo$1
            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(InspectorInfo inspectorInfo) {
                IsEnabledMessage(inspectorInfo);
                return Unit.INSTANCE;
            }

            public final void IsEnabledMessage(InspectorInfo inspectorInfo) {
                inspectorInfo.ColorUtilsCompanion = "textFieldScrollable";
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("scrollerPosition", textFieldScrollerPosition));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("interactionSource", mutableInteractionSource));
                inspectorInfo.getColorUtils().ColorUtils.add(new ValueElement("enabled", Boolean.valueOf(z)));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }
        } : InspectableValueKt.IsEnabledMessageCompanion(), new Function3<Modifier, Composer, Integer, Modifier>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2
            @Override // kotlin.jvm.functions.Function3
            public final /* synthetic */ Modifier invoke(Modifier modifier2, Composer composer, Integer num) {
                return ColorUtilsCompanion(modifier2, composer, num.intValue());
            }

            public final Modifier ColorUtilsCompanion(Modifier modifier2, Composer composer, int i) {
                composer.IsEnabledMessage(805428266);
                boolean z2 = textFieldScrollerPosition.IsEnabledMessage() == Orientation.Vertical || !(composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.WakelockPlusApi()) == LayoutDirection.Rtl);
                composer.IsEnabledMessage(1235672980);
                boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(textFieldScrollerPosition);
                final TextFieldScrollerPosition textFieldScrollerPosition2 = textFieldScrollerPosition;
                Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
                if (zIsEnabledMessageCompanion || objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel = (Function1) new Function1<Float, Float>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$scrollableState$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Float invoke(Float f) {
                            return IsEnabledMessage(f.floatValue());
                        }

                        public final Float IsEnabledMessage(float f) {
                            float fFlutterError = textFieldScrollerPosition2.FlutterError() + f;
                            if (fFlutterError > textFieldScrollerPosition2.ColorUtils()) {
                                f = textFieldScrollerPosition2.ColorUtils() - textFieldScrollerPosition2.FlutterError();
                            } else if (fFlutterError < 0.0f) {
                                f = -textFieldScrollerPosition2.FlutterError();
                            }
                            TextFieldScrollerPosition textFieldScrollerPosition3 = textFieldScrollerPosition2;
                            textFieldScrollerPosition3.IsEnabledMessageCompanion(textFieldScrollerPosition3.FlutterError() + f);
                            return Float.valueOf(f);
                        }

                        {
                            super(1);
                        }
                    };
                    composer.FlutterError(objICustomTabsCallback_Parcel);
                }
                composer.Messages_gKt();
                final ScrollableState scrollableStateIsEnabledMessage = ScrollableStateKt.IsEnabledMessage((Function1) objICustomTabsCallback_Parcel, composer);
                final TextFieldScrollerPosition textFieldScrollerPosition3 = textFieldScrollerPosition;
                composer.IsEnabledMessage(511388516);
                boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(scrollableStateIsEnabledMessage);
                boolean zIsEnabledMessageCompanion3 = composer.IsEnabledMessageCompanion(textFieldScrollerPosition3);
                Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
                if ((zIsEnabledMessageCompanion2 | zIsEnabledMessageCompanion3) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
                    objICustomTabsCallback_Parcel2 = new ScrollableState(textFieldScrollerPosition3) { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1
                        private final State ColorUtils;
                        private final State IsEnabledMessage;

                        {
                            this.IsEnabledMessage = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke() {
                                    return Boolean.valueOf(textFieldScrollerPosition3.FlutterError() < textFieldScrollerPosition3.ColorUtils());
                                }

                                {
                                    super(0);
                                }
                            });
                            this.ColorUtils = SnapshotStateKt.IsEnabledMessageCompanion(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollBackward$2
                                @Override // kotlin.jvm.functions.Function0
                                /* JADX INFO: renamed from: ColorUtilsCompanion, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke() {
                                    return Boolean.valueOf(textFieldScrollerPosition3.FlutterError() > 0.0f);
                                }

                                {
                                    super(0);
                                }
                            });
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        public final boolean ColorUtils() {
                            return ((Boolean) this.IsEnabledMessage.getIsEnabledMessage()).booleanValue();
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        public final boolean FlutterError() {
                            return ((Boolean) this.ColorUtils.getIsEnabledMessage()).booleanValue();
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        public final Object ColorUtilsCompanion(MutatePriority mutatePriority, Function2<? super ScrollScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
                            return this.ColorUtilsCompanion.ColorUtilsCompanion(mutatePriority, function2, continuation);
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        public final boolean ToggleMessage() {
                            return this.ColorUtilsCompanion.ToggleMessage();
                        }

                        @Override // androidx.compose.foundation.gestures.ScrollableState
                        public final float IsEnabledMessage(float f) {
                            return this.ColorUtilsCompanion.IsEnabledMessage(f);
                        }
                    };
                    composer.FlutterError(objICustomTabsCallback_Parcel2);
                }
                composer.Messages_gKt();
                Modifier modifierColorUtils = ScrollableKt.ColorUtils(Modifier.INSTANCE, (TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1) objICustomTabsCallback_Parcel2, textFieldScrollerPosition.IsEnabledMessage(), null, z && textFieldScrollerPosition.ColorUtils() != 0.0f, z2, null, mutableInteractionSource);
                composer.Messages_gKt();
                return modifierColorUtils;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final /* synthetic */ androidx.compose.ui.geometry.Rect IsEnabledMessage(androidx.compose.ui.unit.Density r6, int r7, androidx.compose.ui.text.input.TransformedText r8, androidx.compose.ui.text.TextLayoutResult r9, boolean r10, int r11) {
        /*
            if (r9 == 0) goto L12
            androidx.compose.ui.text.input.OffsetMapping r8 = r8.getIsEnabledMessageCompanion()
            int r7 = r8.IsEnabledMessageCompanion(r7)
            androidx.compose.ui.text.MultiParagraph r8 = r9.FlutterError
            androidx.compose.ui.geometry.Rect r7 = r8.IsEnabledMessageCompanion(r7)
            if (r7 != 0) goto L18
        L12:
            androidx.compose.ui.geometry.Rect$Companion r7 = androidx.compose.ui.geometry.Rect.INSTANCE
            androidx.compose.ui.geometry.Rect r7 = androidx.compose.ui.geometry.Rect.Companion.ColorUtilsCompanion()
        L18:
            r0 = r7
            float r7 = androidx.compose.foundation.text.TextFieldCursorKt.IsEnabledMessageCompanion()
            int r6 = r6.ColorUtils(r7)
            if (r10 == 0) goto L2c
            float r7 = (float) r11
            float r8 = r0.getColorUtils()
            float r7 = r7 - r8
            float r8 = (float) r6
            float r7 = r7 - r8
            goto L30
        L2c:
            float r7 = r0.getColorUtils()
        L30:
            r1 = r7
            if (r10 == 0) goto L3b
            float r6 = (float) r11
            float r7 = r0.getColorUtils()
            float r6 = r6 - r7
            r3 = r6
            goto L42
        L3b:
            float r7 = r0.getColorUtils()
            float r6 = (float) r6
            float r7 = r7 + r6
            r3 = r7
        L42:
            r2 = 0
            r4 = 0
            r5 = 10
            androidx.compose.ui.geometry.Rect r6 = androidx.compose.ui.geometry.Rect.IsEnabledMessageCompanion(r0, r1, r2, r3, r4, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldScrollKt.IsEnabledMessage(androidx.compose.ui.unit.Density, int, androidx.compose.ui.text.input.TransformedText, androidx.compose.ui.text.TextLayoutResult, boolean, int):androidx.compose.ui.geometry.Rect");
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Orientation.values().length];
            try {
                iArr[Orientation.Vertical.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Orientation.Horizontal.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }
}
