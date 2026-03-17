package br.com.xpinc.finance.digitalaccount.home.presentation.pattern;

import br.com.xpinc.finance.digitalaccount.home.presentation.recycler.DigitalAccountHomeSections;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/ToHomeSectionMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/DigitalAccountHomeSections;", "<init>", "()V", "p0", "IsEnabledMessageCompanion", "(I)Lbr/com/xpinc/finance/digitalaccount/home/presentation/recycler/DigitalAccountHomeSections;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToHomeSectionMapper implements IMapper<Integer, DigitalAccountHomeSections> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ DigitalAccountHomeSections IsEnabledMessageCompanion(Integer num) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 119;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        DigitalAccountHomeSections digitalAccountHomeSectionsIsEnabledMessageCompanion = IsEnabledMessageCompanion(num.intValue());
        int i4 = IsEnabledMessageCompanion + 41;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return digitalAccountHomeSectionsIsEnabledMessageCompanion;
    }

    private static DigitalAccountHomeSections IsEnabledMessageCompanion(int p0) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        if (p0 == DigitalAccountHomeSections.ToggleMessage.ordinal()) {
            return DigitalAccountHomeSections.ToggleMessage;
        }
        if (p0 == DigitalAccountHomeSections.Messages_gKt.ordinal()) {
            return DigitalAccountHomeSections.Messages_gKt;
        }
        if (p0 == DigitalAccountHomeSections.WakelockPlusApiCompanion.ordinal()) {
            int i4 = IsEnabledMessageCompanion + 103;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
            return DigitalAccountHomeSections.WakelockPlusApiCompanion;
        }
        if (p0 == DigitalAccountHomeSections.WakelockPlusApi.ordinal()) {
            int i6 = ColorUtilsCompanion + 51;
            IsEnabledMessageCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                return DigitalAccountHomeSections.WakelockPlusApi;
            }
            DigitalAccountHomeSections digitalAccountHomeSections = DigitalAccountHomeSections.WakelockPlusApi;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (p0 == DigitalAccountHomeSections.ColorUtils.ordinal()) {
            int i7 = ColorUtilsCompanion + 115;
            IsEnabledMessageCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                return DigitalAccountHomeSections.ColorUtils;
            }
            int i8 = 86 / 0;
            return DigitalAccountHomeSections.ColorUtils;
        }
        if (p0 == DigitalAccountHomeSections.IsEnabledMessageCompanion.ordinal()) {
            return DigitalAccountHomeSections.IsEnabledMessageCompanion;
        }
        if (p0 == DigitalAccountHomeSections.ColorUtilsCompanion.ordinal()) {
            return DigitalAccountHomeSections.ColorUtilsCompanion;
        }
        if (p0 == DigitalAccountHomeSections.FlutterError.ordinal()) {
            return DigitalAccountHomeSections.FlutterError;
        }
        if (p0 == DigitalAccountHomeSections.IsEnabledMessage.ordinal()) {
            return DigitalAccountHomeSections.IsEnabledMessage;
        }
        StringBuilder sb = new StringBuilder("Unknown itemViewType: ");
        sb.append(p0);
        throw new RuntimeException(sb.toString());
    }
}
