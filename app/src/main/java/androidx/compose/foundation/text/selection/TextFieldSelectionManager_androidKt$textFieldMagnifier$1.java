package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.PlatformMagnifierFactory;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.CompositionLocal;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "ColorUtils", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class TextFieldSelectionManager_androidKt$textFieldMagnifier$1 extends Lambda implements Function3<Modifier, Composer, Integer, Modifier> {
    final /* synthetic */ TextFieldSelectionManager $ColorUtils;

    @Override // kotlin.jvm.functions.Function3
    public final /* synthetic */ Modifier invoke(Modifier modifier, Composer composer, Integer num) {
        return ColorUtils(modifier, composer, num.intValue());
    }

    public final Modifier ColorUtils(Modifier modifier, Composer composer, int i) {
        composer.IsEnabledMessage(1980580247);
        final Density density = (Density) composer.IsEnabledMessage((CompositionLocal) CompositionLocalsKt.IsEnabledMessage());
        composer.IsEnabledMessage(-492369756);
        Object objICustomTabsCallback_Parcel = composer.ICustomTabsCallback_Parcel();
        if (objICustomTabsCallback_Parcel == Composer.Companion.ColorUtils) {
            IntSize.Companion companion = IntSize.INSTANCE;
            objICustomTabsCallback_Parcel = SnapshotStateKt__SnapshotStateKt.IsEnabledMessageCompanion$default(IntSize.IsEnabledMessage(IntSize.Companion.IsEnabledMessage()), null, 2, null);
            composer.FlutterError(objICustomTabsCallback_Parcel);
        }
        composer.Messages_gKt();
        final MutableState mutableState = (MutableState) objICustomTabsCallback_Parcel;
        final TextFieldSelectionManager textFieldSelectionManager = this.$ColorUtils;
        Function0<Offset> function0 = new Function0<Offset>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1.1
            @Override // kotlin.jvm.functions.Function0
            public final /* synthetic */ Offset invoke() {
                return Offset.ColorUtilsCompanion(IsEnabledMessage());
            }

            public final long IsEnabledMessage() {
                return TextFieldSelectionManagerKt.ColorUtilsCompanion(textFieldSelectionManager, TextFieldSelectionManager_androidKt$textFieldMagnifier$1.IsEnabledMessageCompanion(mutableState));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        };
        composer.IsEnabledMessage(-233457119);
        boolean zIsEnabledMessageCompanion = composer.IsEnabledMessageCompanion(mutableState);
        boolean zIsEnabledMessageCompanion2 = composer.IsEnabledMessageCompanion(density);
        Object objICustomTabsCallback_Parcel2 = composer.ICustomTabsCallback_Parcel();
        if ((zIsEnabledMessageCompanion | zIsEnabledMessageCompanion2) || objICustomTabsCallback_Parcel2 == Composer.Companion.ColorUtils) {
            objICustomTabsCallback_Parcel2 = (Function1) new Function1<Function0<? extends Offset>, Modifier>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Modifier invoke(final Function0<Offset> function02) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    Function1<Density, Offset> function1 = new Function1<Density, Offset>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1.1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Offset invoke(Density density2) {
                            return Offset.ColorUtilsCompanion(IsEnabledMessage(density2));
                        }

                        public final long IsEnabledMessage(Density density2) {
                            return function02.invoke().ColorUtils;
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    final Density density2 = density;
                    final MutableState<IntSize> mutableState2 = mutableState;
                    Function1<DpSize, Unit> function12 = new Function1<DpSize, Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$2$1.2
                        @Override // kotlin.jvm.functions.Function1
                        public final /* synthetic */ Unit invoke(DpSize dpSize) {
                            IsEnabledMessage(dpSize.ColorUtils);
                            return Unit.INSTANCE;
                        }

                        public final void IsEnabledMessage(long j) {
                            MutableState<IntSize> mutableState3 = mutableState2;
                            Density density3 = density2;
                            mutableState3.IsEnabledMessage(IntSize.IsEnabledMessage(IntSizeKt.FlutterError(density3.ColorUtils(DpSize.ColorUtils(j)), density3.ColorUtils(DpSize.IsEnabledMessage(j)))));
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }
                    };
                    PlatformMagnifierFactory.Companion companion3 = PlatformMagnifierFactory.INSTANCE;
                    return Magnifier_androidKt.IsEnabledMessage(companion2, function1, function12, PlatformMagnifierFactory.Companion.FlutterError());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            };
            composer.FlutterError(objICustomTabsCallback_Parcel2);
        }
        composer.Messages_gKt();
        Modifier modifierColorUtilsCompanion = SelectionMagnifierKt.ColorUtilsCompanion(modifier, function0, (Function1) objICustomTabsCallback_Parcel2);
        composer.Messages_gKt();
        return modifierColorUtilsCompanion;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final /* synthetic */ long IsEnabledMessageCompanion(MutableState mutableState) {
        return ((IntSize) mutableState.getIsEnabledMessage()).ColorUtils;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TextFieldSelectionManager_androidKt$textFieldMagnifier$1(TextFieldSelectionManager textFieldSelectionManager) {
        super(3);
        this.$ColorUtils = textFieldSelectionManager;
    }
}
