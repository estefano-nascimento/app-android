package br.com.xp.shared.extensions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RXExtensionsKt {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 117;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IsEnabledMessageCompanion + 55;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit ColorUtils(Ref.BooleanRef booleanRef, Function1 function1, Object obj) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(booleanRef, "");
        Intrinsics.checkNotNullParameter(function1, "");
        if (booleanRef.element) {
            int i2 = IsEnabledMessageCompanion + 119;
            FlutterError = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(obj);
            booleanRef.element = false;
            int i4 = FlutterError + 9;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        Unit unit = Unit.INSTANCE;
        int i6 = FlutterError + 81;
        IsEnabledMessageCompanion = i6 % 128;
        int i7 = i6 % 2;
        return unit;
    }

    /* JADX INFO: renamed from: $r8$lambda$b9p470iud-6NQh8fyruXsw3k5Z8, reason: not valid java name */
    public static /* synthetic */ void m412$r8$lambda$b9p470iud6NQh8fyruXsw3k5Z8(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 113;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj2 = null;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            obj2.hashCode();
            throw null;
        }
        int i4 = FlutterError + 55;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return;
        }
        obj2.hashCode();
        throw null;
    }

    public static /* synthetic */ Unit $r8$lambda$90vEQ6Xm8zPGiejOS1JZPm9SKjI(Ref.BooleanRef booleanRef, Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Unit unitColorUtils = ColorUtils(booleanRef, function1, obj);
        int i4 = IsEnabledMessageCompanion + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 68 / 0;
        }
        return unitColorUtils;
    }
}
