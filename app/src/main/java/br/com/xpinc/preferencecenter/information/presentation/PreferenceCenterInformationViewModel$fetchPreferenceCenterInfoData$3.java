package br.com.xpinc.preferencecenter.information.presentation;

import br.com.xpinc.preferencecenter.information.domain.model.PreferenceCenterInformationVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class PreferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$3 extends FunctionReferenceImpl implements Function1<PreferenceCenterInformationVO, Unit> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;

    public final void IsEnabledMessage(PreferenceCenterInformationVO preferenceCenterInformationVO) {
        int i = 2 % 2;
        int i2 = ColorUtils + 81;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(preferenceCenterInformationVO, "");
            PreferenceCenterInformationViewModel.ColorUtils((PreferenceCenterInformationViewModel) this.receiver, preferenceCenterInformationVO);
        } else {
            Intrinsics.checkNotNullParameter(preferenceCenterInformationVO, "");
            PreferenceCenterInformationViewModel.ColorUtils((PreferenceCenterInformationViewModel) this.receiver, preferenceCenterInformationVO);
            int i3 = 64 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(PreferenceCenterInformationVO preferenceCenterInformationVO) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 27;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessage(preferenceCenterInformationVO);
        Unit unit = Unit.INSTANCE;
        int i4 = ColorUtils + 117;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 18 / 0;
        }
        return unit;
    }

    PreferenceCenterInformationViewModel$fetchPreferenceCenterInfoData$3(Object obj) {
        super(1, obj, PreferenceCenterInformationViewModel.class, "IsEnabledMessageCompanion", "IsEnabledMessageCompanion(Lbr/com/xpinc/preferencecenter/information/domain/model/PreferenceCenterInformationVO;)V", 0);
    }
}
