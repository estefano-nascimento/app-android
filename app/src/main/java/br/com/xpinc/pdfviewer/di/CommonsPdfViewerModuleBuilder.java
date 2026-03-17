package br.com.xpinc.pdfviewer.di;

import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolverKey;
import br.com.xpinc.pdfviewer.navigation.PdfViewerIntentResolver;
import br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity;
import dagger.Module;
import dagger.Provides;
import dagger.android.ContributesAndroidInjector;
import dagger.multibindings.IntoMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lbr/com/xpinc/pdfviewer/di/CommonsPdfViewerModuleBuilder;", "", "<init>", "()V", "Lbr/com/xpinc/pdfviewer/presentation/PdfViewerV2Activity;", "ColorUtilsCompanion", "()Lbr/com/xpinc/pdfviewer/presentation/PdfViewerV2Activity;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Module
public abstract class CommonsPdfViewerModuleBuilder {
    private static int ColorUtils = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 1;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @ContributesAndroidInjector
    public abstract PdfViewerV2Activity ColorUtilsCompanion();

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lbr/com/xpinc/pdfviewer/di/CommonsPdfViewerModuleBuilder$Companion;", "", "<init>", "()V", "Lbr/com/xpinc/pdfviewer/navigation/PdfViewerIntentResolver;", "p0", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "ColorUtilsCompanion", "(Lbr/com/xpinc/pdfviewer/navigation/PdfViewerIntentResolver;)Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @Module
    public static final class Companion {
        private static int ColorUtils = 1;
        private static int ColorUtilsCompanion;

        private Companion() {
        }

        @Provides
        @JvmStatic
        @IntoMap
        @IntentResolverKey
        public final IntentResolver<?> ColorUtilsCompanion(PdfViewerIntentResolver p0) {
            int i = 2 % 2;
            int i2 = ColorUtilsCompanion + 53;
            ColorUtils = i2 % 128;
            int i3 = i2 % 2;
            Intrinsics.checkNotNullParameter(p0, "");
            PdfViewerIntentResolver pdfViewerIntentResolver = p0;
            int i4 = ColorUtilsCompanion + 53;
            ColorUtils = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 38 / 0;
            }
            return pdfViewerIntentResolver;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Provides
    @JvmStatic
    @IntoMap
    @IntentResolverKey
    public static final IntentResolver<?> FlutterError(PdfViewerIntentResolver pdfViewerIntentResolver) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 31;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Companion companion = INSTANCE;
        if (i3 == 0) {
            return companion.ColorUtilsCompanion(pdfViewerIntentResolver);
        }
        companion.ColorUtilsCompanion(pdfViewerIntentResolver);
        throw null;
    }

    static {
        int i = ColorUtils + 101;
        FlutterError = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }
}
