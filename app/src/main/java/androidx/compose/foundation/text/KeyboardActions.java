package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fBµ\u0001\u0012\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\u0007\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\b\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\t\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\n\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u001b\b\u0002\u0010\u000b\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R*\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0007¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R-\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R-\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0014\u0010\u0017R-\u0010\u0014\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R-\u0010\u001a\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R-\u0010\u001b\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0002\b\u00058\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u0015\u001a\u0004\b\u001e\u0010\u0017"}, d2 = {"Landroidx/compose/foundation/text/KeyboardActions;", "", "Lkotlin/Function1;", "Landroidx/compose/foundation/text/KeyboardActionScope;", "", "Lkotlin/ExtensionFunctionType;", "p0", "p1", "p2", "p3", "p4", "p5", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "FlutterError", "Lkotlin/jvm/functions/Function1;", "ColorUtils", "()Lkotlin/jvm/functions/Function1;", "IsEnabledMessage", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "WakelockPlusApi", "WakelockPlusApiCompanion", "Messages_gKt", "ToggleMessage", "Companion"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class KeyboardActions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final KeyboardActions IsEnabledMessage = new KeyboardActions(null, null, null, null, null, null, 63, null);

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Function1<KeyboardActionScope, Unit> FlutterError;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final Function1<KeyboardActionScope, Unit> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Function1<KeyboardActionScope, Unit> IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Function1<KeyboardActionScope, Unit> ColorUtils;

    /* JADX INFO: renamed from: Messages_gKt, reason: from kotlin metadata */
    private final Function1<KeyboardActionScope, Unit> WakelockPlusApi;

    /* JADX INFO: renamed from: WakelockPlusApi, reason: from kotlin metadata */
    private final Function1<KeyboardActionScope, Unit> ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    public KeyboardActions(Function1<? super KeyboardActionScope, Unit> function1, Function1<? super KeyboardActionScope, Unit> function12, Function1<? super KeyboardActionScope, Unit> function13, Function1<? super KeyboardActionScope, Unit> function14, Function1<? super KeyboardActionScope, Unit> function15, Function1<? super KeyboardActionScope, Unit> function16) {
        this.IsEnabledMessage = function1;
        this.ColorUtils = function12;
        this.IsEnabledMessageCompanion = function13;
        this.FlutterError = function14;
        this.ColorUtilsCompanion = function15;
        this.WakelockPlusApi = function16;
    }

    public /* synthetic */ KeyboardActions(Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function1 function16, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : function12, (i & 4) != 0 ? null : function13, (i & 8) != 0 ? null : function14, (i & 16) != 0 ? null : function15, (i & 32) != 0 ? null : function16);
    }

    public final boolean equals(Object p0) {
        if (this == p0) {
            return true;
        }
        if (!(p0 instanceof KeyboardActions)) {
            return false;
        }
        KeyboardActions keyboardActions = (KeyboardActions) p0;
        return Intrinsics.areEqual(this.IsEnabledMessage, keyboardActions.IsEnabledMessage) && Intrinsics.areEqual(this.ColorUtils, keyboardActions.ColorUtils) && Intrinsics.areEqual(this.IsEnabledMessageCompanion, keyboardActions.IsEnabledMessageCompanion) && Intrinsics.areEqual(this.FlutterError, keyboardActions.FlutterError) && Intrinsics.areEqual(this.ColorUtilsCompanion, keyboardActions.ColorUtilsCompanion) && Intrinsics.areEqual(this.WakelockPlusApi, keyboardActions.WakelockPlusApi);
    }

    public final int hashCode() {
        Function1<KeyboardActionScope, Unit> function1 = this.IsEnabledMessage;
        int iHashCode = function1 != null ? function1.hashCode() : 0;
        Function1<KeyboardActionScope, Unit> function12 = this.ColorUtils;
        int iHashCode2 = function12 != null ? function12.hashCode() : 0;
        Function1<KeyboardActionScope, Unit> function13 = this.IsEnabledMessageCompanion;
        int iHashCode3 = function13 != null ? function13.hashCode() : 0;
        Function1<KeyboardActionScope, Unit> function14 = this.FlutterError;
        int iHashCode4 = function14 != null ? function14.hashCode() : 0;
        Function1<KeyboardActionScope, Unit> function15 = this.ColorUtilsCompanion;
        int iHashCode5 = function15 != null ? function15.hashCode() : 0;
        Function1<KeyboardActionScope, Unit> function16 = this.WakelockPlusApi;
        return (((((((((iHashCode * 31) + iHashCode2) * 31) + iHashCode3) * 31) + iHashCode4) * 31) + iHashCode5) * 31) + (function16 != null ? function16.hashCode() : 0);
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b"}, d2 = {"Landroidx/compose/foundation/text/KeyboardActions$Companion;", "", "<init>", "()V", "Landroidx/compose/foundation/text/KeyboardActions;", "IsEnabledMessage", "Landroidx/compose/foundation/text/KeyboardActions;", "ColorUtils", "()Landroidx/compose/foundation/text/KeyboardActions;", "ColorUtilsCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public static KeyboardActions ColorUtils() {
            return KeyboardActions.IsEnabledMessage;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public final Function1<KeyboardActionScope, Unit> ToggleMessage() {
        return this.WakelockPlusApi;
    }

    public final Function1<KeyboardActionScope, Unit> WakelockPlusApiCompanion() {
        return this.ColorUtilsCompanion;
    }

    public final Function1<KeyboardActionScope, Unit> IsEnabledMessage() {
        return this.FlutterError;
    }

    public final Function1<KeyboardActionScope, Unit> FlutterError() {
        return this.IsEnabledMessageCompanion;
    }

    public final Function1<KeyboardActionScope, Unit> IsEnabledMessageCompanion() {
        return this.ColorUtils;
    }

    public final Function1<KeyboardActionScope, Unit> ColorUtils() {
        return this.IsEnabledMessage;
    }

    public KeyboardActions() {
        this(null, null, null, null, null, null, 63, null);
    }
}
