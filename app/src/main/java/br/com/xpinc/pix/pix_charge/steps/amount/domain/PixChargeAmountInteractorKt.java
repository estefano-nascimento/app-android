package br.com.xpinc.pix.pix_charge.steps.amount.domain;

import android.telephony.PhoneNumberUtils;
import br.com.xpinc.finance.extensions.FinanceStringExtKt;
import br.com.xpinc.pix.pix_charge.steps.amount.domain.model.PixKeyDropdownItem;
import br.com.xpinc.pix.pix_service.model.ClaimDirectionType;
import br.com.xpinc.pix.pix_service.model.KeyOptionTypes;
import br.com.xpinc.pix.pix_service.model.PixKeyClaimResponse;
import br.com.xpinc.pix.pix_service.model.PixKeyResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0003\u001a\u00020\u0005*\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0006"}, d2 = {"", "Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;", "Lbr/com/xpinc/pix/pix_charge/steps/amount/domain/model/PixKeyDropdownItem;", "ColorUtilsCompanion", "(Ljava/util/List;)Ljava/util/List;", "", "(Lbr/com/xpinc/pix/pix_service/model/PixKeyResponse;)Ljava/lang/String;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PixChargeAmountInteractorKt {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;

    private static final String ColorUtilsCompanion(PixKeyResponse pixKeyResponse) {
        String number;
        int i = 2 % 2;
        int i2 = WhenMappings.$EnumSwitchMapping$0[pixKeyResponse.getKeyType().ordinal()];
        Object obj = null;
        if (i2 == 1) {
            number = PhoneNumberUtils.formatNumber(pixKeyResponse.getKeyValue(), "BR");
            Intrinsics.checkNotNull(number);
        } else if (i2 == 2 || i2 == 3) {
            String keyValue = pixKeyResponse.getKeyValue();
            Intrinsics.checkNotNull(keyValue);
            String str = FinanceStringExtKt.ColorUtilsCompanion(keyValue).length() > 11 ? "##.###.###/####-##" : "###.###.###-##";
            String keyValue2 = pixKeyResponse.getKeyValue();
            Intrinsics.checkNotNull(keyValue2);
            number = FinanceStringExtKt.ColorUtils(FinanceStringExtKt.ColorUtilsCompanion(keyValue2), str);
        } else {
            int i3 = IsEnabledMessage + 113;
            ColorUtilsCompanion = i3 % 128;
            if (i3 % 2 != 0) {
                Intrinsics.checkNotNull(pixKeyResponse.getKeyValue());
                throw null;
            }
            number = pixKeyResponse.getKeyValue();
            Intrinsics.checkNotNull(number);
            int i4 = IsEnabledMessage + 49;
            ColorUtilsCompanion = i4 % 128;
            int i5 = i4 % 2;
        }
        int i6 = IsEnabledMessage + 79;
        ColorUtilsCompanion = i6 % 128;
        if (i6 % 2 == 0) {
            return number;
        }
        obj.hashCode();
        throw null;
    }

    public static final List<PixKeyDropdownItem> ColorUtilsCompanion(List<PixKeyResponse> list) {
        ClaimDirectionType direction;
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(list, "");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PixKeyResponse pixKeyResponse = (PixKeyResponse) obj;
            if (pixKeyResponse.getClaim() != null) {
                int i2 = ColorUtilsCompanion + 125;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                PixKeyClaimResponse claim = pixKeyResponse.getClaim();
                if (claim != null) {
                    direction = claim.getDirection();
                    int i4 = ColorUtilsCompanion + 73;
                    IsEnabledMessage = i4 % 128;
                    int i5 = i4 % 2;
                } else {
                    direction = null;
                }
                if (direction == ClaimDirectionType.Donating) {
                }
            }
            arrayList.add(obj);
        }
        ArrayList<PixKeyResponse> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (PixKeyResponse pixKeyResponse2 : arrayList2) {
            String strColorUtilsCompanion = ColorUtilsCompanion(pixKeyResponse2);
            String keyValue = pixKeyResponse2.getKeyValue();
            Intrinsics.checkNotNull(keyValue);
            arrayList3.add(new PixKeyDropdownItem(strColorUtilsCompanion, keyValue));
        }
        return arrayList3;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        static {
            int[] iArr = new int[KeyOptionTypes.values().length];
            try {
                iArr[KeyOptionTypes.PHONE.ordinal()] = 1;
                int i = 2 % 2;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KeyOptionTypes.CPF.ordinal()] = 2;
                int i2 = ColorUtilsCompanion + 49;
                ColorUtils = i2 % 128;
                int i3 = i2 % 2;
                int i4 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KeyOptionTypes.CNPJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i5 = ColorUtilsCompanion + 71;
            ColorUtils = i5 % 128;
            int i6 = i5 % 2;
        }
    }
}
