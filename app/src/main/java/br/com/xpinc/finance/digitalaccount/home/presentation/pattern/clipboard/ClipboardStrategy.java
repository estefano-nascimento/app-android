package br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard;

import android.content.ClipData;
import android.content.ClipboardManager;
import br.com.xpinc.finance.digitalaccount.home.domain.pattern.IClipboardStrategy;
import br.com.xpinc.mobile.commons.cache.ICache;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B,\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0011\u0010\u0007\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u001f\u0010\u0013\u001a\r\u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardStrategy;", "Lbr/com/xpinc/finance/digitalaccount/home/domain/pattern/IClipboardStrategy;", "Landroid/content/ClipboardManager;", "p0", "", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/IClipboardValidator;", "Lkotlin/jvm/JvmSuppressWildcards;", "p1", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "p2", "<init>", "(Landroid/content/ClipboardManager;Ljava/util/Set;Lbr/com/xpinc/mobile/commons/cache/ICache;)V", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "ColorUtilsCompanion", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData;", "Landroid/content/ClipboardManager;", "ColorUtils", "FlutterError", "Ljava/util/Set;", "IsEnabledMessageCompanion", "Lbr/com/xpinc/mobile/commons/cache/ICache;", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ClipboardStrategy implements IClipboardStrategy {
    private static int ColorUtils = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 0;
    private static int WakelockPlusApiCompanion = 1;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final ClipboardManager ColorUtils;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final Set<IClipboardValidator> IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final ICache ColorUtilsCompanion;

    @Inject
    public ClipboardStrategy(ClipboardManager clipboardManager, Set<IClipboardValidator> set, ICache iCache) {
        Intrinsics.checkNotNullParameter(clipboardManager, "");
        Intrinsics.checkNotNullParameter(set, "");
        Intrinsics.checkNotNullParameter(iCache, "");
        this.ColorUtils = clipboardManager;
        this.IsEnabledMessageCompanion = set;
        this.ColorUtilsCompanion = iCache;
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardStrategy$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.domain.pattern.IClipboardStrategy
    public final ClipboardData ColorUtilsCompanion() {
        ClipboardData clipboardDataFlutterError;
        int i = 2 % 2;
        ClipData primaryClip = this.ColorUtils.getPrimaryClip();
        Object obj = null;
        if (primaryClip == null) {
            return null;
        }
        int i2 = WakelockPlusApiCompanion + 45;
        WakelockPlusApi = i2 % 128;
        int i3 = i2 % 2;
        String string = primaryClip.getItemAt(0).getText().toString();
        Iterator<T> it = this.IsEnabledMessageCompanion.iterator();
        while (it.hasNext()) {
            int i4 = WakelockPlusApi + 47;
            WakelockPlusApiCompanion = i4 % 128;
            if (i4 % 2 == 0) {
                ((IClipboardValidator) it.next()).FlutterError(string);
                obj.hashCode();
                throw null;
            }
            Object next = it.next();
            if (((IClipboardValidator) next).FlutterError(string)) {
                if (Intrinsics.areEqual(this.ColorUtilsCompanion.ColorUtils("CLIPBOARD_DATA"), string)) {
                    next = null;
                }
                IClipboardValidator iClipboardValidator = (IClipboardValidator) next;
                if (iClipboardValidator == null || (clipboardDataFlutterError = iClipboardValidator.FlutterError()) == null) {
                    return null;
                }
                int i5 = WakelockPlusApi + 83;
                WakelockPlusApiCompanion = i5 % 128;
                if (i5 % 2 != 0) {
                    this.ColorUtilsCompanion.ColorUtils("CLIPBOARD_DATA", string);
                    return clipboardDataFlutterError;
                }
                this.ColorUtilsCompanion.ColorUtils("CLIPBOARD_DATA", string);
                obj.hashCode();
                throw null;
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        INSTANCE = new Companion(defaultConstructorMarker);
        int i = ColorUtils + 27;
        IsEnabledMessage = i % 128;
        if (i % 2 == 0) {
            return;
        }
        defaultConstructorMarker.hashCode();
        throw null;
    }
}
