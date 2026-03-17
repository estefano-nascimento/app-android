package br.com.xpinc.acquisition.base.faq.di;

import br.com.xpinc.acquisition.base.faq.data.AcquisitionFAQRepository;
import br.com.xpinc.acquisition.base.faq.data.AcquisitionFAQService;
import br.com.xpinc.acquisition.base.faq.data.IAcquisitionFAQRepository;
import br.com.xpinc.acquisition.base.faq.data.model.AcquisitionFAQItemResponse;
import br.com.xpinc.acquisition.base.faq.data.model.AcquisitionFAQResponse;
import br.com.xpinc.acquisition.base.faq.domain.AcquisitionFAQItemMapper;
import br.com.xpinc.acquisition.base.faq.domain.AcquisitionFAQMapper;
import br.com.xpinc.acquisition.base.faq.presentation.model.AcquisitionFAQItemVO;
import br.com.xpinc.acquisition.base.faq.presentation.model.AcquisitionFAQVO;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b!\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0005\u001a\u00020\u000fH'¢\u0006\u0004\b\u0007\u0010\u0012"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/di/AcquisitionFAQDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/faq/data/AcquisitionFAQRepository;", "p0", "Lbr/com/xpinc/acquisition/base/faq/data/IAcquisitionFAQRepository;", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/faq/data/AcquisitionFAQRepository;)Lbr/com/xpinc/acquisition/base/faq/data/IAcquisitionFAQRepository;", "Lbr/com/xpinc/acquisition/base/faq/domain/AcquisitionFAQMapper;", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQResponse;", "Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQVO;", "IsEnabledMessage", "(Lbr/com/xpinc/acquisition/base/faq/domain/AcquisitionFAQMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lbr/com/xpinc/acquisition/base/faq/domain/AcquisitionFAQItemMapper;", "Lbr/com/xpinc/acquisition/base/faq/data/model/AcquisitionFAQItemResponse;", "Lbr/com/xpinc/acquisition/base/faq/presentation/model/AcquisitionFAQItemVO;", "(Lbr/com/xpinc/acquisition/base/faq/domain/AcquisitionFAQItemMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionFAQDependenciesModule {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage;
    private static int IsEnabledMessageCompanion;

    @Binds
    public abstract IMapper<AcquisitionFAQResponse, AcquisitionFAQVO> IsEnabledMessage(AcquisitionFAQMapper p0);

    @Binds
    public abstract IAcquisitionFAQRepository IsEnabledMessageCompanion(AcquisitionFAQRepository p0);

    @Binds
    public abstract IMapper<AcquisitionFAQItemResponse, AcquisitionFAQItemVO> IsEnabledMessageCompanion(AcquisitionFAQItemMapper p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/acquisition/base/faq/di/AcquisitionFAQDependenciesModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/acquisition/base/faq/data/AcquisitionFAQService;", "ColorUtils", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/acquisition/base/faq/data/AcquisitionFAQService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int FlutterError = 0;
        private static int IsEnabledMessageCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final AcquisitionFAQService ColorUtils(Retrofit p0) {
            int i = 2 % 2;
            int i2 = FlutterError + 27;
            IsEnabledMessageCompanion = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage = p0.IsEnabledMessage(AcquisitionFAQService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
            AcquisitionFAQService acquisitionFAQService = (AcquisitionFAQService) objIsEnabledMessage;
            int i4 = IsEnabledMessageCompanion + 107;
            FlutterError = i4 % 128;
            int i5 = i4 % 2;
            return acquisitionFAQService;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final AcquisitionFAQService ColorUtilsCompanion(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = FlutterError + 105;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            INSTANCE.ColorUtils(retrofit);
            throw null;
        }
        AcquisitionFAQService acquisitionFAQServiceColorUtils = INSTANCE.ColorUtils(retrofit);
        int i3 = IsEnabledMessageCompanion + 83;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return acquisitionFAQServiceColorUtils;
    }

    static {
        int i = IsEnabledMessage + 75;
        ColorUtils = i % 128;
        if (i % 2 == 0) {
            int i2 = 43 / 0;
        }
    }
}
