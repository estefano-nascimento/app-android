package br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard;

import br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.ClipboardData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0011\u0010\n\u001a\u00020\u000e8\u0006¢\u0006\u0006\n\u0004\b\n\u0010\u000f"}, d2 = {"Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/PixClipboardValidator;", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/IClipboardValidator;", "<init>", "()V", "", "p0", "", "FlutterError", "(Ljava/lang/String;)Z", "Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData$PixCopyAndPaste;", "IsEnabledMessage", "()Lbr/com/xpinc/finance/digitalaccount/home/presentation/pattern/clipboard/ClipboardData$PixCopyAndPaste;", "ColorUtilsCompanion", "Ljava/lang/String;", "Lkotlin/text/Regex;", "Lkotlin/text/Regex;"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PixClipboardValidator implements IClipboardValidator {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private String FlutterError = "";
    private final Regex IsEnabledMessage = new Regex("((^.{14}(?:br.gov.bcb.pix))|(^.{20}(?:br.gov.bcb.pix)))");

    @Inject
    public PixClipboardValidator() {
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.IClipboardValidator
    public final /* synthetic */ ClipboardData FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 19;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ClipboardData.PixCopyAndPaste pixCopyAndPasteIsEnabledMessage = IsEnabledMessage();
        if (i3 != 0) {
            return pixCopyAndPasteIsEnabledMessage;
        }
        throw null;
    }

    @Override // br.com.xpinc.finance.digitalaccount.home.presentation.pattern.clipboard.IClipboardValidator
    public final boolean FlutterError(String p0) {
        boolean zContainsMatchIn;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 107;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0;
            zContainsMatchIn = this.IsEnabledMessage.containsMatchIn(p0);
            int i3 = 34 / 0;
        } else {
            Intrinsics.checkNotNullParameter(p0, "");
            this.FlutterError = p0;
            zContainsMatchIn = this.IsEnabledMessage.containsMatchIn(p0);
        }
        int i4 = FlutterError + 79;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return zContainsMatchIn;
    }

    private ClipboardData.PixCopyAndPaste IsEnabledMessage() {
        int i = 2 % 2;
        ClipboardData.PixCopyAndPaste pixCopyAndPaste = new ClipboardData.PixCopyAndPaste(this.FlutterError);
        int i2 = IsEnabledMessageCompanion + 97;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return pixCopyAndPaste;
    }
}
