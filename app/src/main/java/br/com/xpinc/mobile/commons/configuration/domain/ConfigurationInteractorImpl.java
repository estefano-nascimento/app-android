package br.com.xpinc.mobile.commons.configuration.domain;

import br.com.xpinc.mobile.commons.configuration.data.ConfigRepository;
import br.com.xpinc.mobile.commons.network.mapper.AnyMapperKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007"}, d2 = {"Lbr/com/xpinc/mobile/commons/configuration/domain/ConfigurationInteractorImpl;", "Lbr/com/xpinc/mobile/commons/configuration/domain/ConfigurationInteractor;", "Lbr/com/xpinc/mobile/commons/configuration/data/ConfigRepository;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/configuration/data/ConfigRepository;)V", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/configuration/data/ConfigRepository;", "ColorUtilsCompanion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConfigurationInteractorImpl implements ConfigurationInteractor {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ConfigRepository ColorUtilsCompanion;

    @Inject
    public ConfigurationInteractorImpl(ConfigRepository configRepository) {
        Intrinsics.checkNotNullParameter(configRepository, "");
        this.ColorUtilsCompanion = configRepository;
    }

    private static final List IsEnabledMessage(Class cls, Object obj) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(cls, "");
        Intrinsics.checkNotNullParameter(obj, "");
        Object objConvertValue = new ObjectMapper().convertValue(obj, (Class<Object>) ArrayList.class);
        if (objConvertValue == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.util.ArrayList<*>");
        }
        int i2 = ColorUtilsCompanion + 115;
        IsEnabledMessage = i2 % 128;
        ArrayList arrayList = (ArrayList) objConvertValue;
        if (i2 % 2 == 0) {
            return AnyMapperKt.ColorUtils(arrayList, cls);
        }
        ArrayList arrayListColorUtils = AnyMapperKt.ColorUtils(arrayList, cls);
        int i3 = 30 / 0;
        return arrayListColorUtils;
    }

    public static /* synthetic */ List ColorUtils(Class cls, Object obj) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        List listIsEnabledMessage = IsEnabledMessage(cls, obj);
        int i4 = IsEnabledMessage + 39;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return listIsEnabledMessage;
    }
}
