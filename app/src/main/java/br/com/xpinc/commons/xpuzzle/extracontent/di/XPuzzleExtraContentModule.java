package br.com.xpinc.commons.xpuzzle.extracontent.di;

import br.com.xpinc.commons.xpuzzle.extracontent.data.ExtraContentRepository;
import br.com.xpinc.commons.xpuzzle.extracontent.data.ExtraContentRepositoryImpl;
import br.com.xpinc.commons.xpuzzle.extracontent.data.ExtraContentService;
import br.com.xpinc.commons.xpuzzle.extracontent.domain.XPuzzleUseCase;
import br.com.xpinc.commons.xpuzzle.extracontent.domain.XPuzzleUseCaseImpl;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/di/XPuzzleExtraContentModule;", "", "<init>", "()V", "Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCaseImpl;", "p0", "Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCase;", "IsEnabledMessage", "(Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCaseImpl;)Lbr/com/xpinc/commons/xpuzzle/extracontent/domain/XPuzzleUseCase;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepositoryImpl;", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepository;", "FlutterError", "(Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepositoryImpl;)Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentRepository;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class XPuzzleExtraContentModule {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion = 1;

    @Binds
    public abstract ExtraContentRepository FlutterError(ExtraContentRepositoryImpl p0);

    @Binds
    public abstract XPuzzleUseCase IsEnabledMessage(XPuzzleUseCaseImpl p0);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/commons/xpuzzle/extracontent/di/XPuzzleExtraContentModule$Companion;", "", "<init>", "()V", "Lretrofit2/Retrofit;", "p0", "Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentService;", "FlutterError", "(Lretrofit2/Retrofit;)Lbr/com/xpinc/commons/xpuzzle/extracontent/data/ExtraContentService;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtilsCompanion = 1;
        private static int IsEnabledMessageCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        public final ExtraContentService FlutterError(Retrofit p0) {
            int i = 2 % 2;
            int i2 = IsEnabledMessageCompanion + 33;
            ColorUtilsCompanion = i2 % 128;
            if (i2 % 2 != 0) {
                Intrinsics.checkNotNullParameter(p0, "");
                Object objIsEnabledMessage = p0.IsEnabledMessage(ExtraContentService.class);
                Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage, "");
                return (ExtraContentService) objIsEnabledMessage;
            }
            Intrinsics.checkNotNullParameter(p0, "");
            Object objIsEnabledMessage2 = p0.IsEnabledMessage(ExtraContentService.class);
            Intrinsics.checkNotNullExpressionValue(objIsEnabledMessage2, "");
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    public static final ExtraContentService FlutterError(Retrofit retrofit) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 65;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ExtraContentService extraContentServiceFlutterError = INSTANCE.FlutterError(retrofit);
        int i4 = IsEnabledMessageCompanion + 105;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return extraContentServiceFlutterError;
    }

    static {
        int i = ColorUtils + 47;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }
}
