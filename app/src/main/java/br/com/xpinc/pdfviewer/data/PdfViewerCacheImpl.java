package br.com.xpinc.pdfviewer.data;

import br.com.xpinc.mobile.commons.cache.ICache;
import br.com.xpinc.pdfviewer.presentation.model.ButtonNavigation;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\tR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u000f8W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\n\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118W@VX\u0096\f¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/pdfviewer/data/PdfViewerCacheImpl;", "Lbr/com/xpinc/pdfviewer/data/PdfViewerCache;", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p0", "<init>", "(Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "", "IsEnabledMessageCompanion", "()V", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "ColorUtils", "", "ColorUtilsCompanion", "()Ljava/lang/Boolean;", "IsEnabledMessage", "", "()Ljava/lang/String;", "Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "FlutterError", "()Lbr/com/xpinc/pdfviewer/presentation/model/ButtonNavigation;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfViewerCacheImpl implements PdfViewerCache {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ICache ColorUtils;

    @Inject
    public PdfViewerCacheImpl(ICache iCache) {
        Intrinsics.checkNotNullParameter(iCache, "");
        this.ColorUtils = iCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/pdfviewer/data/PdfViewerCacheImpl$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.pdfviewer.data.PdfViewerCache
    public final Boolean ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 21;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Boolean bool = (Boolean) this.ColorUtils.ColorUtils("top_progress_bar");
        int i4 = ColorUtilsCompanion + 83;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return bool;
    }

    @Override // br.com.xpinc.pdfviewer.data.PdfViewerCache
    public final String ColorUtils() {
        String str;
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 41;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            str = (String) this.ColorUtils.ColorUtils("button_text");
            int i3 = 73 / 0;
        } else {
            str = (String) this.ColorUtils.ColorUtils("button_text");
        }
        int i4 = ColorUtilsCompanion + 45;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return str;
    }

    @Override // br.com.xpinc.pdfviewer.data.PdfViewerCache
    public final ButtonNavigation FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 47;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        ButtonNavigation buttonNavigation = (ButtonNavigation) this.ColorUtils.ColorUtils("button_navigation");
        int i4 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return buttonNavigation;
    }

    @Override // br.com.xpinc.pdfviewer.data.PdfViewerCache
    public final void IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 121;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            ICache iCache = this.ColorUtils;
            iCache.IsEnabledMessageCompanion("top_progress_bar");
            iCache.IsEnabledMessageCompanion("button_navigation");
            iCache.IsEnabledMessageCompanion("button_text");
            return;
        }
        ICache iCache2 = this.ColorUtils;
        iCache2.IsEnabledMessageCompanion("top_progress_bar");
        iCache2.IsEnabledMessageCompanion("button_navigation");
        iCache2.IsEnabledMessageCompanion("button_text");
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = ColorUtils + 55;
        FlutterError = i % 128;
        int i2 = i % 2;
    }
}
