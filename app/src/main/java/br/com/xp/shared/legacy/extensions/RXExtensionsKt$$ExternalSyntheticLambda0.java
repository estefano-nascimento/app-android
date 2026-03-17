package br.com.xp.shared.legacy.extensions;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class RXExtensionsKt$$ExternalSyntheticLambda0 implements Function1 {
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;
    public final /* synthetic */ Function1 ColorUtils;
    public final /* synthetic */ Ref.BooleanRef FlutterError;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 53;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            RXExtensionsKt.m419$r8$lambda$6hNiDvFDN7OX0ilZ6UpUNENVZc(this.FlutterError, this.ColorUtils, obj);
            throw null;
        }
        Unit unitM419$r8$lambda$6hNiDvFDN7OX0ilZ6UpUNENVZc = RXExtensionsKt.m419$r8$lambda$6hNiDvFDN7OX0ilZ6UpUNENVZc(this.FlutterError, this.ColorUtils, obj);
        int i3 = IsEnabledMessage + 69;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            return unitM419$r8$lambda$6hNiDvFDN7OX0ilZ6UpUNENVZc;
        }
        throw null;
    }

    public /* synthetic */ RXExtensionsKt$$ExternalSyntheticLambda0(Ref.BooleanRef booleanRef, Function1 function1) {
        this.FlutterError = booleanRef;
        this.ColorUtils = function1;
    }
}
