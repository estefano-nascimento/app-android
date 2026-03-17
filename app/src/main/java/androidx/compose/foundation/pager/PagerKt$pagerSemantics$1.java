package androidx.compose.foundation.pager;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;", "", "ColorUtilsCompanion", "(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)V"}, k = 3, mv = {1, 8, 0}, xi = 48)
final class PagerKt$pagerSemantics$1 extends Lambda implements Function1<SemanticsPropertyReceiver, Unit> {
    final /* synthetic */ CoroutineScope $FlutterError;
    final /* synthetic */ PagerState $IsEnabledMessage;
    final /* synthetic */ boolean $IsEnabledMessageCompanion;

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        ColorUtilsCompanion(semanticsPropertyReceiver);
        return Unit.INSTANCE;
    }

    public final void ColorUtilsCompanion(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        if (this.$IsEnabledMessageCompanion) {
            final PagerState pagerState = this.$IsEnabledMessage;
            final CoroutineScope coroutineScope = this.$FlutterError;
            SemanticsPropertiesKt.WakelockPlusApiCodec(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt$pagerSemantics$1.1
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() {
                    return Boolean.valueOf(PagerKt.FlutterError(pagerState, coroutineScope));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            final PagerState pagerState2 = this.$IsEnabledMessage;
            final CoroutineScope coroutineScope2 = this.$FlutterError;
            SemanticsPropertiesKt.Messages_gKt(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt$pagerSemantics$1.2
                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke() {
                    return Boolean.valueOf(PagerKt.IsEnabledMessageCompanion(pagerState2, coroutineScope2));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
            return;
        }
        final PagerState pagerState3 = this.$IsEnabledMessage;
        final CoroutineScope coroutineScope3 = this.$FlutterError;
        SemanticsPropertiesKt.ToggleMessage(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt$pagerSemantics$1.3
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: FlutterError, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(PagerKt.FlutterError(pagerState3, coroutineScope3));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
        final PagerState pagerState4 = this.$IsEnabledMessage;
        final CoroutineScope coroutineScope4 = this.$FlutterError;
        SemanticsPropertiesKt.WakelockPlusApiCompanionExternalSyntheticLambda1(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.pager.PagerKt$pagerSemantics$1.4
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: ColorUtils, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(PagerKt.IsEnabledMessageCompanion(pagerState4, coroutineScope4));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }
        });
    }
}
