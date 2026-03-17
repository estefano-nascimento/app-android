package br.com.xpinc.finance.shared.model;

import br.com.xpinc.finance.digitalaccount.service.model.DebitCardStatusResponse;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0000"}, d2 = {}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class DebitCardStatusKt {

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int IsEnabledMessage = 1;
        private static int IsEnabledMessageCompanion;

        static {
            int[] iArr = new int[DebitCardStatusResponse.values().length];
            try {
                iArr[DebitCardStatusResponse.Inactive.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DebitCardStatusResponse.Ineligible.ordinal()] = 2;
                int i = IsEnabledMessage + 81;
                IsEnabledMessageCompanion = i % 128;
                if (i % 2 == 0) {
                    int i2 = 2 % 2;
                }
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DebitCardStatusResponse.Active.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i3 = IsEnabledMessageCompanion + 65;
            IsEnabledMessage = i3 % 128;
            int i4 = i3 % 2;
        }
    }
}
