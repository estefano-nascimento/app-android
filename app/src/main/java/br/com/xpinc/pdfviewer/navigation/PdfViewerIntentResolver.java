package br.com.xpinc.pdfviewer.navigation;

import android.content.Context;
import android.content.Intent;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver;
import br.com.xpinc.mobile.commons.navigation.internal.domain.model.NavDirection;
import br.com.xpinc.mobile.commons.navigation.pdfviewer.PdfViewerNavDirection;
import br.com.xpinc.pdfviewer.presentation.PDFViewerActivity;
import br.com.xpinc.pdfviewer.presentation.PdfViewerV2Activity;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n"}, d2 = {"Lbr/com/xpinc/pdfviewer/navigation/PdfViewerIntentResolver;", "Lbr/com/xpinc/mobile/commons/navigation/internal/domain/model/IntentResolver;", "Lbr/com/xpinc/mobile/commons/navigation/pdfviewer/PdfViewerNavDirection;", "<init>", "()V", "Landroid/content/Context;", "p0", "p1", "Landroid/content/Intent;", "FlutterError", "(Landroid/content/Context;Lbr/com/xpinc/mobile/commons/navigation/pdfviewer/PdfViewerNavDirection;)Landroid/content/Intent;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerIntentResolver implements IntentResolver<PdfViewerNavDirection> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;

    @Inject
    public PdfViewerIntentResolver() {
    }

    @Override // br.com.xpinc.mobile.commons.navigation.internal.domain.model.IntentResolver
    public final /* synthetic */ Intent ColorUtilsCompanion(Context context, NavDirection navDirection) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessageCompanion = i2 % 128;
        PdfViewerNavDirection pdfViewerNavDirection = (PdfViewerNavDirection) navDirection;
        if (i2 % 2 != 0) {
            return FlutterError(context, pdfViewerNavDirection);
        }
        FlutterError(context, pdfViewerNavDirection);
        throw null;
    }

    private static Intent FlutterError(Context p0, PdfViewerNavDirection p1) {
        Intent intentIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 29;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(p0, "");
        Intrinsics.checkNotNullParameter(p1, "");
        int i4 = WhenMappings.$EnumSwitchMapping$0[p1.IsEnabledMessageCompanion().ordinal()];
        if (i4 != 1) {
            int i5 = ColorUtilsCompanion + 79;
            int i6 = i5 % 128;
            IsEnabledMessageCompanion = i6;
            int i7 = i5 % 2;
            if (i4 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            int i8 = i6 + 1;
            ColorUtilsCompanion = i8 % 128;
            int i9 = i8 % 2;
            PdfViewerV2Activity.Companion companion = PdfViewerV2Activity.INSTANCE;
            intentIsEnabledMessageCompanion = PdfViewerV2Activity.Companion.ColorUtilsCompanion(p0, p1.ColorUtils(), p1.ColorUtilsCompanion());
        } else {
            PDFViewerActivity.Companion companion2 = PDFViewerActivity.INSTANCE;
            intentIsEnabledMessageCompanion = PDFViewerActivity.Companion.IsEnabledMessageCompanion(p0, p1.ColorUtils(), p1.ColorUtilsCompanion());
        }
        int i10 = IsEnabledMessageCompanion + 95;
        ColorUtilsCompanion = i10 % 128;
        int i11 = i10 % 2;
        return intentIsEnabledMessageCompanion;
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        private static int ColorUtils = 1;
        private static int IsEnabledMessage;

        static {
            int[] iArr = new int[PdfViewerNavDirection.Version.values().length];
            try {
                iArr[PdfViewerNavDirection.Version.FlutterError.ordinal()] = 1;
            } catch (Exception e) {
                throw e;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PdfViewerNavDirection.Version.IsEnabledMessageCompanion.ordinal()] = 2;
                int i = ColorUtils + 81;
                IsEnabledMessage = i % 128;
                int i2 = i % 2;
                int i3 = 2 % 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int i4 = IsEnabledMessage + 61;
            ColorUtils = i4 % 128;
            int i5 = i4 % 2;
        }
    }
}
