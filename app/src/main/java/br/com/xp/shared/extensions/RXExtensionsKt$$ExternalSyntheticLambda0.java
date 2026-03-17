package br.com.xp.shared.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RXExtensionsKt$$ExternalSyntheticLambda0 implements Function1 {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Ref.BooleanRef ColorUtilsCompanion;
    public final /* synthetic */ Function1 IsEnabledMessage;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Unit unit$r8$lambda$90vEQ6Xm8zPGiejOS1JZPm9SKjI;
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            unit$r8$lambda$90vEQ6Xm8zPGiejOS1JZPm9SKjI = RXExtensionsKt.$r8$lambda$90vEQ6Xm8zPGiejOS1JZPm9SKjI(this.ColorUtilsCompanion, this.IsEnabledMessage, obj);
            int i3 = 68 / 0;
        } else {
            unit$r8$lambda$90vEQ6Xm8zPGiejOS1JZPm9SKjI = RXExtensionsKt.$r8$lambda$90vEQ6Xm8zPGiejOS1JZPm9SKjI(this.ColorUtilsCompanion, this.IsEnabledMessage, obj);
        }
        int i4 = IsEnabledMessageCompanion + 69;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return unit$r8$lambda$90vEQ6Xm8zPGiejOS1JZPm9SKjI;
    }

    public /* synthetic */ RXExtensionsKt$$ExternalSyntheticLambda0(Ref.BooleanRef booleanRef, Function1 function1) {
        this.ColorUtilsCompanion = booleanRef;
        this.IsEnabledMessage = function1;
    }
}
