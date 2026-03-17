package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class SliderDefaults$Track$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ SliderColors ColorUtilsCompanion;
    final /* synthetic */ Modifier FlutterError;
    final /* synthetic */ boolean IsEnabledMessage;
    final /* synthetic */ int IsEnabledMessageCompanion;
    final /* synthetic */ SliderDefaults Messages_gKt;
    final /* synthetic */ SliderPositions WakelockPlusApiCompanion;

    /* JADX WARN: Removed duplicated region for block: B:74:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0147  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer r23, java.lang.Integer r24) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.SliderDefaults$Track$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private SliderDefaults$Track$2(SliderDefaults sliderDefaults, SliderPositions sliderPositions, Modifier modifier, SliderColors sliderColors, boolean z, int i, int i2) {
        super(2);
        this.Messages_gKt = sliderDefaults;
        this.WakelockPlusApiCompanion = sliderPositions;
        this.FlutterError = modifier;
        this.ColorUtilsCompanion = sliderColors;
        this.IsEnabledMessage = z;
        this.IsEnabledMessageCompanion = i;
        this.ColorUtils = i2;
    }
}
