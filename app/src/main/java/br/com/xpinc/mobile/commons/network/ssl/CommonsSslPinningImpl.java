package br.com.xpinc.mobile.commons.network.ssl;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.CertificatePinner;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u0007\u001a\u00020\f8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e"}, d2 = {"Lbr/com/xpinc/mobile/commons/network/ssl/CommonsSslPinningImpl;", "Lbr/com/xpinc/mobile/commons/network/ssl/CommonsSslPinning;", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;)V", "Lokhttp3/CertificatePinner;", "ColorUtilsCompanion", "()Lokhttp3/CertificatePinner;", "FlutterError", "Lbr/com/xpinc/mobile/commons/environment/SelectedEnvironment;", "ColorUtils", "", "Z", "()Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CommonsSslPinningImpl implements CommonsSslPinning {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final boolean ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final SelectedEnvironment ColorUtils;

    @Inject
    public CommonsSslPinningImpl(SelectedEnvironment selectedEnvironment) {
        Intrinsics.checkNotNullParameter(selectedEnvironment, "");
        this.ColorUtils = selectedEnvironment;
        List<String> listWakelockPlusApi = selectedEnvironment.IsEnabledMessageCompanion().WakelockPlusApi();
        boolean z = false;
        if (listWakelockPlusApi != null) {
            List<String> list = listWakelockPlusApi;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                int i = 2 % 2;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    int i2 = IsEnabledMessage + 55;
                    IsEnabledMessageCompanion = i2 % 128;
                    int i3 = i2 % 2;
                    if (!StringsKt.isBlank((String) it.next())) {
                        int i4 = IsEnabledMessageCompanion + 91;
                        IsEnabledMessage = i4 % 128;
                        int i5 = i4 % 2;
                        z = true;
                        break;
                    }
                }
            }
        }
        this.ColorUtilsCompanion = z;
    }

    @Override // br.com.xpinc.mobile.commons.network.ssl.CommonsSslPinning
    public final CertificatePinner ColorUtilsCompanion() {
        ArrayList arrayListEmptyList;
        int i = 2 % 2;
        List<String> listWakelockPlusApi = this.ColorUtils.IsEnabledMessageCompanion().WakelockPlusApi();
        if (listWakelockPlusApi != null) {
            List<String> list = listWakelockPlusApi;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i2 = IsEnabledMessageCompanion + 11;
                IsEnabledMessage = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add((String) it.next());
            }
            arrayListEmptyList = arrayList;
        } else {
            arrayListEmptyList = null;
        }
        if (arrayListEmptyList == null) {
            int i4 = IsEnabledMessage + 31;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            arrayListEmptyList = CollectionsKt.emptyList();
        }
        CertificatePinner.Builder builder = new CertificatePinner.Builder();
        Iterator it2 = arrayListEmptyList.iterator();
        while (it2.hasNext()) {
            int i6 = IsEnabledMessageCompanion + 31;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                this.ColorUtils.IsEnabledMessageCompanion().ToggleMessageCompanion();
                throw null;
            }
            String str = (String) it2.next();
            List<String> listToggleMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion().ToggleMessageCompanion();
            if (listToggleMessageCompanion != null) {
                for (String str2 : listToggleMessageCompanion) {
                    int i7 = IsEnabledMessageCompanion + 107;
                    IsEnabledMessage = i7 % 128;
                    int i8 = i7 % 2;
                    if (!StringsKt.isBlank(str2)) {
                        StringBuilder sb = new StringBuilder("*.");
                        sb.append(str2);
                        String string = sb.toString();
                        StringBuilder sb2 = new StringBuilder("sha256/");
                        sb2.append(str);
                        builder.add(string, sb2.toString());
                    }
                }
            }
        }
        CertificatePinner certificatePinnerBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(certificatePinnerBuild, "");
        return certificatePinnerBuild;
    }

    @Override // br.com.xpinc.mobile.commons.network.ssl.CommonsSslPinning
    public final boolean FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion;
        int i3 = i2 + 39;
        IsEnabledMessage = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        boolean z = this.ColorUtilsCompanion;
        int i4 = i2 + 93;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return z;
    }
}
