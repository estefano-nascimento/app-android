package br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.mapper;

import android.content.res.Resources;
import br.com.xpinc.finance.transference.service.model.TEDBankResponse;
import br.com.xpinc.finance.transference.service.model.TEDBanksResponse;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankLabel;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankListable;
import br.com.xpinc.finance.transference.ted.presentation.steps.select_bank.domain.model.BankOption;
import br.com.xpinc.financecomponenents.R;
import br.com.xpinc.financecomponenents.patterns.IMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \u00172\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u000f\u0012\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00050\u0001:\u0001\u0017B\u0011\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0010\u001a\u00020\u0012*\u00020\u0012H\u0002¢\u0006\u0004\b\u0010\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/mapper/ToBankListableMapper;", "Lbr/com/xpinc/financecomponenents/patterns/IMapper;", "Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;", "", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankListable;", "Lkotlin/jvm/JvmSuppressWildcards;", "Landroid/content/res/Resources;", "p0", "<init>", "(Landroid/content/res/Resources;)V", "FlutterError", "(Lbr/com/xpinc/finance/transference/service/model/TEDBanksResponse;)Ljava/util/List;", "Lbr/com/xpinc/finance/transference/service/model/TEDBankResponse;", "", "p1", "Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "IsEnabledMessage", "(Lbr/com/xpinc/finance/transference/service/model/TEDBankResponse;Z)Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/model/BankOption;", "", "(Ljava/lang/String;)Ljava/lang/String;", "ColorUtils", "Landroid/content/res/Resources;", "IsEnabledMessageCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ToBankListableMapper implements IMapper<TEDBanksResponse, List<BankListable>> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final Resources IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final HashMap<String, Integer> IsEnabledMessage = MapsKt.hashMapOf(TuplesKt.to("348", Integer.valueOf(R.drawable.ICustomTabsCallbackStubProxy)), TuplesKt.to("102", Integer.valueOf(R.drawable.ICustomTabsCallbackStubProxy)), TuplesKt.to("001", Integer.valueOf(R.drawable.FlutterError)), TuplesKt.to("033", Integer.valueOf(R.drawable.ICustomTabsCallback)), TuplesKt.to("104", Integer.valueOf(R.drawable.IsEnabledMessage)), TuplesKt.to("237", Integer.valueOf(R.drawable.ColorUtils)), TuplesKt.to("260", Integer.valueOf(R.drawable._CREATION)), TuplesKt.to("341", Integer.valueOf(R.drawable.ToggleMessageCompanion)));

    @Inject
    public ToBankListableMapper(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "");
        this.IsEnabledMessageCompanion = resources;
    }

    @Override // br.com.xpinc.financecomponenents.patterns.IMapper
    public final /* synthetic */ List<BankListable> IsEnabledMessageCompanion(TEDBanksResponse tEDBanksResponse) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 33;
        WakelockPlusApiCompanion = i2 % 128;
        int i3 = i2 % 2;
        List<BankListable> listFlutterError = FlutterError(tEDBanksResponse);
        int i4 = WakelockPlusApiCompanion + 125;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return listFlutterError;
        }
        throw null;
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/finance/transference/ted/presentation/steps/select_bank/domain/mapper/ToBankListableMapper$Companion;", "", "<init>", "()V", "Ljava/util/HashMap;", "", "", "IsEnabledMessage", "Ljava/util/HashMap;", "IsEnabledMessageCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ColorUtilsCompanion + 101;
        FlutterError = i % 128;
        if (i % 2 != 0) {
            int i2 = 1 / 0;
        }
    }

    private List<BankListable> FlutterError(TEDBanksResponse p0) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        ArrayList arrayList = new ArrayList();
        String string = this.IsEnabledMessageCompanion.getString(br.com.xpinc.finance.transference.ted.R.string.IPostMessageServiceStubProxy);
        Intrinsics.checkNotNullExpressionValue(string, "");
        arrayList.add(new BankLabel(string, null, 2, null));
        List<TEDBankResponse> mainBanks = p0.getMainBanks();
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(mainBanks, 10));
        Iterator<T> it = mainBanks.iterator();
        while (it.hasNext()) {
            int i2 = WakelockPlusApiCompanion + 23;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            arrayList2.add(IsEnabledMessage((TEDBankResponse) it.next(), true));
        }
        arrayList.addAll(1, arrayList2);
        arrayList.add(new BankLabel(null, null, 3, null));
        List<TEDBankResponse> banks = p0.getBanks();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(banks, 10));
        Iterator<T> it2 = banks.iterator();
        while (it2.hasNext()) {
            int i4 = WakelockPlusApiCompanion + 115;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayList3.add(IsEnabledMessage((TEDBankResponse) it2.next(), false));
        }
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    private static BankOption IsEnabledMessage(TEDBankResponse p0, boolean p1) {
        String strIsEnabledMessage;
        Integer num;
        int i = 2 % 2;
        String bankCode = p0.getBankCode();
        String name = p0.getName();
        StringBuilder sb = new StringBuilder();
        sb.append(bankCode);
        sb.append(" ");
        sb.append(name);
        String string = sb.toString();
        String bankCode2 = p0.getBankCode();
        if (p1) {
            int i2 = WakelockPlusApiCompanion + 27;
            IsEnabledMessageCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
            strIsEnabledMessage = null;
        } else {
            strIsEnabledMessage = IsEnabledMessage(p0.getName());
        }
        if (p1) {
            Integer num2 = IsEnabledMessage.get(p0.getBankCode());
            int i3 = WakelockPlusApiCompanion + 25;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            num = num2;
        } else {
            num = null;
        }
        return new BankOption(string, bankCode2, strIsEnabledMessage, num, null, 16, null);
    }

    private static String IsEnabledMessage(String str) {
        String string;
        int i = 2 % 2;
        try {
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
            char cCharAt = ((String) listSplit$default.get(0)).charAt(0);
            char cCharAt2 = ((String) listSplit$default.get(1)).charAt(0);
            StringBuilder sb = new StringBuilder();
            sb.append(cCharAt);
            sb.append(cCharAt2);
            string = sb.toString();
        } catch (Exception unused) {
            string = "--";
        }
        int i2 = IsEnabledMessageCompanion + 57;
        WakelockPlusApiCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 65 / 0;
        }
        return string;
    }
}
