package br.com.xpinc.preferencecenter.information.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$4 extends FunctionReferenceImpl implements Function1<Throwable, Unit> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessage(Throwable th) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 71;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(th, "");
        PreferenceCenterInformationViewModel.IsEnabledMessage((PreferenceCenterInformationViewModel) this.receiver, th);
        int i4 = FlutterError + 23;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(Throwable th) {
        int i = 2 % 2;
        int i2 = FlutterError + 115;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object obj = null;
        IsEnabledMessage(th);
        if (i3 == 0) {
            Unit unit = Unit.INSTANCE;
            obj.hashCode();
            throw null;
        }
        Unit unit2 = Unit.INSTANCE;
        int i4 = IsEnabledMessageCompanion + 85;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            return unit2;
        }
        throw null;
    }

    PreferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$4(Object obj) {
        super(1, obj, PreferenceCenterInformationViewModel.class, "handleErrorResponse", "handleErrorResponse(Ljava/lang/Throwable;)V", 0);
    }
}
