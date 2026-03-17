package br.com.xpinc.finance.appconfig.firestore.settings.datasource;

import br.com.xpinc.mobile.commons.firestore.IFirestore;
import com.google.firebase.firestore.DocumentSnapshot;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/DigitalAccountSettingsDataSource;", "Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/IDigitalAccountSettingsDataSource;", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/firestore/IFirestore;)V", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/firestore/IFirestore;", "FlutterError", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DigitalAccountSettingsDataSource implements IDigitalAccountSettingsDataSource {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion = 0;
    private static int WakelockPlusApi = 1;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final IFirestore FlutterError;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> ColorUtils = CollectionsKt.listOf((Object[]) new String[]{"security", "myKeys", "myLimits", "notifications", "userData"});

    @Inject
    public DigitalAccountSettingsDataSource(IFirestore iFirestore) {
        Intrinsics.checkNotNullParameter(iFirestore, "");
        this.FlutterError = iFirestore;
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/finance/appconfig/firestore/settings/datasource/DigitalAccountSettingsDataSource$Companion;", "", "<init>", "()V", "", "", "ColorUtils", "Ljava/util/List;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = IsEnabledMessageCompanion + 11;
        WakelockPlusApi = i % 128;
        int i2 = i % 2;
    }

    private static final List FlutterError(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 53;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(function1, "");
            Intrinsics.checkNotNullParameter(obj, "");
            return (List) function1.invoke(obj);
        }
        Intrinsics.checkNotNullParameter(function1, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static final java.util.List ColorUtilsCompanion(com.google.firebase.firestore.DocumentSnapshot r4) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r1)
            java.lang.Class<br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO> r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO.class
            java.lang.Object r4 = r4.toObject(r1)
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO r4 = (br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingsDTO) r4
            if (r4 == 0) goto L2e
            int r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource.ColorUtilsCompanion
            int r1 = r1 + 27
            int r2 = r1 % 128
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource.FlutterError = r2
            int r1 = r1 % r0
            if (r1 != 0) goto L28
            java.util.List r4 = r4.getOption()
            r1 = 39
            int r1 = r1 / 0
            if (r4 != 0) goto L39
            goto L2e
        L28:
            java.util.List r4 = r4.getOption()
            if (r4 != 0) goto L39
        L2e:
            java.util.List<java.lang.String> r4 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource.ColorUtils
            int r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource.ColorUtilsCompanion
            int r1 = r1 + 73
            int r2 = r1 % 128
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource.FlutterError = r2
            int r1 = r1 % r0
        L39:
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingDTO$Companion r1 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingDTO.INSTANCE
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r2)
            r1.<init>(r2)
            java.util.Collection r1 = (java.util.Collection) r1
            java.util.Iterator r4 = r4.iterator()
        L4e:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L6b
            int r2 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource.ColorUtilsCompanion
            int r2 = r2 + 37
            int r3 = r2 % 128
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource.FlutterError = r3
            int r2 = r2 % r0
            java.lang.Object r2 = r4.next()
            java.lang.String r2 = (java.lang.String) r2
            br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingDTO r2 = br.com.xpinc.finance.appconfig.firestore.settings.datasource.model.SettingDTO.Companion.ColorUtils(r2)
            r1.add(r2)
            goto L4e
        L6b:
            java.util.List r1 = (java.util.List) r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.finance.appconfig.firestore.settings.datasource.DigitalAccountSettingsDataSource.ColorUtilsCompanion(com.google.firebase.firestore.DocumentSnapshot):java.util.List");
    }

    public static /* synthetic */ List IsEnabledMessage(DocumentSnapshot documentSnapshot) {
        int i = 2 % 2;
        int i2 = FlutterError + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            ColorUtilsCompanion(documentSnapshot);
            throw null;
        }
        List listColorUtilsCompanion = ColorUtilsCompanion(documentSnapshot);
        int i3 = FlutterError + 29;
        ColorUtilsCompanion = i3 % 128;
        if (i3 % 2 == 0) {
            return listColorUtilsCompanion;
        }
        throw null;
    }

    public static /* synthetic */ List IsEnabledMessage(Function1 function1, Object obj) {
        int i = 2 % 2;
        int i2 = FlutterError + 103;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        List listFlutterError = FlutterError(function1, obj);
        int i4 = ColorUtilsCompanion + 93;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return listFlutterError;
    }
}
