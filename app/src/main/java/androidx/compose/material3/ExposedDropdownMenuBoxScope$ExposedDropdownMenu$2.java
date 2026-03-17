package androidx.compose.material3;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2 extends Lambda implements Function2<Composer, Integer, Unit> {
    final /* synthetic */ int ColorUtils;
    final /* synthetic */ boolean ColorUtilsCompanion;
    final /* synthetic */ Modifier FlutterError;
    final /* synthetic */ Function3<ColumnScope, Composer, Integer, Unit> IsEnabledMessage;
    final /* synthetic */ int IsEnabledMessageCompanion;
    final /* synthetic */ Function0<Unit> Messages_gKt;
    final /* synthetic */ ScrollState ToggleMessageCompanion;
    final /* synthetic */ ExposedDropdownMenuBoxScope WakelockPlusApiCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0176  */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final /* synthetic */ kotlin.Unit invoke(androidx.compose.runtime.Composer r27, java.lang.Integer r28) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    private ExposedDropdownMenuBoxScope$ExposedDropdownMenu$2(ExposedDropdownMenuBoxScope exposedDropdownMenuBoxScope, boolean z, Function0<Unit> function0, Modifier modifier, ScrollState scrollState, Function3<? super ColumnScope, ? super Composer, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.WakelockPlusApiCompanion = exposedDropdownMenuBoxScope;
        this.ColorUtilsCompanion = z;
        this.Messages_gKt = function0;
        this.FlutterError = modifier;
        this.ToggleMessageCompanion = scrollState;
        this.IsEnabledMessage = function3;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = i2;
    }
}
