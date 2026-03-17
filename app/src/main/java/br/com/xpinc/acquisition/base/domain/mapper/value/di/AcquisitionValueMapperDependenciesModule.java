package br.com.xpinc.acquisition.base.domain.mapper.value.di;

import br.com.xpinc.acquisition.base.domain.mapper.value.AcquisitionValueMapper;
import br.com.xpinc.acquisition.commons.formatter.CommonsNumberFormatter;
import br.com.xpinc.acquisition.commons.formatter.NumberType;
import br.com.xpinc.acquisition.commons.mapper.IMapper;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b!\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/value/di/AcquisitionValueMapperDependenciesModule;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;", "p0", "Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Lkotlin/Pair;", "", "IsEnabledMessageCompanion", "(Lbr/com/xpinc/acquisition/base/domain/mapper/value/AcquisitionValueMapper;)Lbr/com/xpinc/acquisition/commons/mapper/IMapper;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class AcquisitionValueMapperDependenciesModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract IMapper<Pair<String, String>, String> IsEnabledMessageCompanion(AcquisitionValueMapper p0);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\u0006"}, d2 = {"Lbr/com/xpinc/acquisition/base/domain/mapper/value/di/AcquisitionValueMapperDependenciesModule$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;", "ColorUtils", "()Lbr/com/xpinc/acquisition/commons/formatter/CommonsNumberFormatter;", "IsEnabledMessage"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 0;
        private static int ColorUtilsCompanion = 1;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final CommonsNumberFormatter ColorUtils() {
            int i = 2 % 2;
            CommonsNumberFormatter commonsNumberFormatter = new CommonsNumberFormatter(NumberType.Currency.INSTANCE, null, 0, 0, 14, null);
            int i2 = ColorUtils + 37;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 39 / 0;
            }
            return commonsNumberFormatter;
        }

        @Provides
        @JvmStatic
        public final CommonsNumberFormatter IsEnabledMessage() {
            int i = 2 % 2;
            CommonsNumberFormatter commonsNumberFormatter = new CommonsNumberFormatter(NumberType.Percent.INSTANCE, null, 0, 0, 14, null);
            int i2 = ColorUtils + 41;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                return commonsNumberFormatter;
            }
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final CommonsNumberFormatter IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 != 0) {
            return companion.IsEnabledMessage();
        }
        companion.IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    @Provides
    @JvmStatic
    public static final CommonsNumberFormatter ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        CommonsNumberFormatter commonsNumberFormatterColorUtils = INSTANCE.ColorUtils();
        int i4 = ColorUtils + 21;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return commonsNumberFormatterColorUtils;
    }

    static {
        int i = IsEnabledMessage + 23;
        IsEnabledMessageCompanion = i % 128;
        int i2 = i % 2;
    }
}
