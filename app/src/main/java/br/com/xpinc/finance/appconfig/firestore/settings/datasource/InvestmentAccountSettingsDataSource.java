package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO;
import br.com.xpinc.finance.financecomponents.allowlist.investmentaccount.CanReactivateDigitalAccountFeatureFlag;
import br.com.xpinc.mobile.commons.firestore.IFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/InvestmentAccountSettingsDataSource;", "Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/IInvestmentAccountSettingsDataSource;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p0", "Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/CanReactivateDigitalAccountFeatureFlag;", "p1", "<init>", "(Lbr/com/xpinc/mobile/commons/firestore/IFirestore;Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/CanReactivateDigitalAccountFeatureFlag;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/finance/financecomponents/allowlist/investmentaccount/CanReactivateDigitalAccountFeatureFlag;", "ColorUtils", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class InvestmentAccountSettingsDataSource implements IInvestmentAccountSettingsDataSource {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> FlutterError = CollectionsKt.listOf((Object[]) new String[]{"security", "notifications", "userData"});
    private static int ToggleMessageCompanion = 1;
    private static int WakelockPlusApiCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final CanReactivateDigitalAccountFeatureFlag ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final IFirestore FlutterError;

    @Inject
    public InvestmentAccountSettingsDataSource(IFirestore iFirestore, CanReactivateDigitalAccountFeatureFlag canReactivateDigitalAccountFeatureFlag) {
        Intrinsics.checkNotNullParameter(iFirestore, "");
        Intrinsics.checkNotNullParameter(canReactivateDigitalAccountFeatureFlag, "");
        this.FlutterError = iFirestore;
        this.ColorUtils = canReactivateDigitalAccountFeatureFlag;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/InvestmentAccountSettingsDataSource$Companion;", "", "<init>", "()V", "", "", "FlutterError", "Ljava/util/List;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessageCompanion + 117;
        WakelockPlusApiCompanion = i % 128;
        int i2 = i % 2;
    }

    private static final List FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = ColorUtils + 85;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 4 / 0;
        }
        return list;
    }

    private static final List IsEnabledMessageCompanion(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        List list = (List) function1.invoke(obj);
        int i4 = ColorUtilsCompanion + 113;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return list;
    }

    private static final List IsEnabledMessage(InvestmentAccountSettingsDataSource investmentAccountSettingsDataSource, List list) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(investmentAccountSettingsDataSource, "");
        Intrinsics.checkNotNullParameter(list, "");
        if (!(!investmentAccountSettingsDataSource.ColorUtils.ColorUtils())) {
            int i2 = ColorUtils + 103;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
            list = CollectionsKt.toMutableList((Collection) list);
            list.add(InvestmentSettingDTO.DIGITAL_ACCOUNT_REACTIVATION);
        }
        int i4 = ColorUtils + 51;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 49 / 0;
        }
        return list;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.util.List ColorUtilsCompanion(com.google.firebase.firestore.DocumentSnapshot r5) {
        /*
            r0 = 2
            int r1 = r0 % r0
            int r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtils
            int r1 = r1 + 25
            int r2 = r1 % 128
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtilsCompanion = r2
            int r1 = r1 % r0
            java.lang.String r2 = ""
            r3 = 0
            if (r1 != 0) goto L8e
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.Class<br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO> r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO.class
            java.lang.Object r5 = r5.toObject(r1)
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO r5 = (br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO) r5
            if (r5 == 0) goto L3a
            int r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtilsCompanion
            int r1 = r1 + 111
            int r2 = r1 % 128
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L34
            java.util.List r5 = r5.getOption()
            r1 = 12
            int r1 = r1 / 0
            if (r5 != 0) goto L49
            goto L3a
        L34:
            java.util.List r5 = r5.getOption()
            if (r5 != 0) goto L49
        L3a:
            java.util.List<java.lang.String> r5 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.FlutterError
            int r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtilsCompanion
            int r1 = r1 + 117
            int r2 = r1 % 128
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtils = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L49
            int r1 = r0 / r0
        L49:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO$Companion r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.INSTANCE
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r5 = r5.iterator()
        L5e:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L8b
            int r2 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtils
            int r2 = r2 + 39
            int r4 = r2 % 128
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtilsCompanion = r4
            int r2 = r2 % r0
            if (r2 != 0) goto L7d
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO r2 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.FlutterError(r2)
            r1.add(r2)
            goto L5e
        L7d:
            java.lang.Object r5 = r5.next()
            java.lang.String r5 = (java.lang.String) r5
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO r5 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.InvestmentSettingDTO.Companion.FlutterError(r5)
            r1.add(r5)
            throw r3
        L8b:
            java.util.List r1 = (java.util.List) r1
            return r1
        L8e:
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.lang.Class<br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO> r0 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO.class
            java.lang.Object r5 = r5.toObject(r0)
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO r5 = (br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO) r5
            r3.hashCode()
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.appconfig.firestore.settings.datasource.InvestmentAccountSettingsDataSource.ColorUtilsCompanion(com.google.firebase.firestore.DocumentSnapshot):java.util.List");
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            FlutterError(function1, obj);
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        List listFlutterError = FlutterError(function1, obj);
        int i3 = ColorUtilsCompanion + 61;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return listFlutterError;
    }

    public static /* synthetic */ List IsEnabledMessageCompanion(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listColorUtilsCompanion = ColorUtilsCompanion(documentSnapshot);
        if (i3 == 0) {
            int i4 = 66 / 0;
        }
        return listColorUtilsCompanion;
    }

    public static /* synthetic */ List ColorUtils(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 79;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessageCompanion = IsEnabledMessageCompanion(function1, obj);
        int i4 = ColorUtils + 101;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 99 / 0;
        }
        return listIsEnabledMessageCompanion;
    }

    public static /* synthetic */ List ColorUtils(InvestmentAccountSettingsDataSource investmentAccountSettingsDataSource, List list) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessage = IsEnabledMessage(investmentAccountSettingsDataSource, list);
        int i4 = ColorUtils + 79;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 55 / 0;
        }
        return listIsEnabledMessage;
    }
}
