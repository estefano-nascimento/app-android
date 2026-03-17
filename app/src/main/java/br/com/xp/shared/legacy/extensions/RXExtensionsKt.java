package br.com.xp.shared.legacy.extensions;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RXExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    private static final void IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            function1.invoke(obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        Intrinsics.checkNotNullParameter(function1, "");
        function1.invoke(obj);
        int i3 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final Unit IsEnabledMessageCompanion(Ref.BooleanRef booleanRef, Function1 function1, Object obj) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(booleanRef, "");
        Intrinsics.checkNotNullParameter(function1, "");
        if (!(!booleanRef.element)) {
            int i2 = ColorUtilsCompanion + 109;
            IsEnabledMessage = i2 % 128;
            int i3 = i2 % 2;
            function1.invoke(obj);
            booleanRef.element = false;
        }
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtilsCompanion + 55;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0) {
            return unit;
        }
        throw null;
    }

    public static /* synthetic */ void $r8$lambda$EVpGuYvQwLBz9biSPMY51mr6_9w(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 125;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(function1, obj);
        if (i3 != 0) {
            int i4 = 24 / 0;
        }
        int i5 = IsEnabledMessage + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: $r8$lambda$6hNiDvFDN7OX0il-Z6UpUNENVZc, reason: not valid java name */
    public static /* synthetic */ Unit m419$r8$lambda$6hNiDvFDN7OX0ilZ6UpUNENVZc(Ref.BooleanRef booleanRef, Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 91;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        Unit unitIsEnabledMessageCompanion = IsEnabledMessageCompanion(booleanRef, function1, obj);
        int i4 = IsEnabledMessage + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return unitIsEnabledMessageCompanion;
    }
}
